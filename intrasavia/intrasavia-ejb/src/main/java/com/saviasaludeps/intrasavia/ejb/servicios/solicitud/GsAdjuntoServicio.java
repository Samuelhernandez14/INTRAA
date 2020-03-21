/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.solicitud;


import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsAdjunto;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsAfiliado;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsSolicitud;
import com.saviasaludeps.intrasavia.ejb.entidades.GsAdjuntos;
import com.saviasaludeps.intrasavia.ejb.entidades.GsAfiliados;
import com.saviasaludeps.intrasavia.ejb.entidades.GsSolicitudes;
import com.saviasaludeps.intrasavia.ejb.entidades.Ubicaciones;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsAdjuntoRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsAfiliadoRemoto;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(GsAdjuntoRemoto.class)
@Local(GsAdjuntoLocal.class)
public class GsAdjuntoServicio extends GenericoServicio implements GsAdjuntoLocal, GsAdjuntoRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(c) FROM GsAfiliados c "
                    + " WHERE c.empresasId.id = :empresaid  ";
            boolean consultaConFechas = false;
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                strQuery += " AND c.fechaHoraCrea BETWEEN :fh_inicio AND :fh_fin ";
                consultaConFechas = true;
            }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {

                        case "id":
                            strQuery += "AND c.id LIKE '%" + e.getValue() + "%' ";
                            break;
                    }
                }
            }
            if (paramConsulta.getParametroConsulta3() != null && paramConsulta.getFiltros().isEmpty()) {
                strQuery += "AND c.responsableUsuariosId.id = " + (int) paramConsulta.getParametroConsulta3() + " ";
            }
            if (consultaConFechas) {
//                Calendar calIni = GenericoServicio.addHourToParam1(paramConsulta.getParametroConsulta1());
//                Calendar calFin = GenericoServicio.addHourToParam2(paramConsulta.getParametroConsulta2());
                cant = (int) (long) getEntityManager().createQuery(strQuery)
                        //                        .setParameter("fh_inicio", (calIni), TemporalType.TIMESTAMP)
                        //                        .setParameter("fh_fin", (calFin), TemporalType.TIMESTAMP)
                        .getSingleResult();
            } else {
                cant = (int) (long) getEntityManager().createQuery(strQuery)
                        .setParameter("empresaid", paramConsulta.getEmpresaId())
                        .getSingleResult();
            }

        } catch (NoResultException e) {
            cant = 0;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return cant;
    }

    @Override
    public List<GsAdjunto> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<GsAdjunto> listResult = new ArrayList();
        try {
            String strQuery = "FROM GsAfiliados c "
                    + " WHERE c.empresasId.id = :empresaid ";
            boolean consultaConFechas = false;
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                strQuery += " AND c.fechaHoraCrea BETWEEN :fh_inicio AND :fh_fin ";
                consultaConFechas = true;
            }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND c.id LIKE '%" + e.getValue() + "%' ";
                            break;
                    }
                }
            }
            if (paramConsulta.getParametroConsulta3() != null && paramConsulta.getFiltros().isEmpty()) {
                strQuery += "AND c.responsableUsuariosId.id = " + (int) paramConsulta.getParametroConsulta3() + " ";
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "c." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "c.fechaHoraCrea DESC";
            }
            List<GsAdjuntos> list;
            if (consultaConFechas) {
//                Calendar calIni = GenericoServicio.addHourToParam1(paramConsulta.getParametroConsulta1());
//                Calendar calFin = GenericoServicio.addHourToParam2(paramConsulta.getParametroConsulta2());
                list = getEntityManager().createQuery(strQuery)
                        .setFirstResult(paramConsulta.getPrimerRegistro())
                        .setMaxResults(paramConsulta.getRegistrosPagina())
                        //                        .setParameter("fh_inicio", (calIni), TemporalType.TIMESTAMP)
                        //                        .setParameter("fh_fin", (calFin), TemporalType.TIMESTAMP)
                        .getResultList();
            } else {
                list = getEntityManager().createQuery(strQuery)
                        .setFirstResult(paramConsulta.getPrimerRegistro())
                        .setMaxResults(paramConsulta.getRegistrosPagina())
                        .setParameter("empresaid", paramConsulta.getEmpresaId())
                        .getResultList();
            }
            for (GsAdjuntos casoNegocion : list) {
                listResult.add(castEntidadNegocio(casoNegocion));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    @Override
    public List<GsAdjunto> consultarPorFiltros(ParamConsulta paramConsulta) throws Exception {
        List<GsAdjunto> listResult = new ArrayList();
        try {
            String strQuery = "FROM GsAfiliados c "
                    + " WHERE 1 = 1 ";

            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "tipoDocumento":
                            strQuery += " AND c.personasId.maeTipoDocumento= " + e.getValue() + " ";
                            break;
                        case "documento":
                            strQuery += " AND c.personasId.documento = " + e.getValue() + " ";
                            break;
                        case "idGsSolicitud":
                            strQuery += " AND c.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }

            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "c." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "c.fechaHoraCrea DESC";
            }
            List<GsAdjuntos> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();

            for (GsAdjuntos casoNegocion : list) {
                listResult.add(castEntidadNegocio(casoNegocion));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    @Override
    public int insertar(GsAdjunto caso) throws Exception {
        int id = 0;
        try {
            id = (int) getEntityManager().merge(castNegocioEntidad(caso)).getId();
            caso.setId(id);
        } catch (NoResultException e) {
            id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e, "Error al insertar un afiliado en solicitudes");
        } finally {
            cerrarEntityManager();
        }
        return id;
    }

    @Override
    public void actualizar(GsAdjunto obj) throws Exception {
        try {
            int id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(id);
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public GsAdjunto eliminar(int id) throws Exception {
        GsAdjunto obj = null;
        try {
            GsAdjuntos ent = getEntityManager().find(GsAdjuntos.class, id);
            if (ent != null) {
                obj = castEntidadNegocio(ent);
                getEntityManager().remove(ent);
            }
        } catch (NoResultException e) {
            obj = null;
        } catch (Exception e) {
            Exception(ELIMINAR, e);
        } finally {
            cerrarEntityManager();
        }
        return obj;
    }

    @Override
    public GsAdjunto consultar(int id) throws Exception {
        GsAdjunto objRes = null;
        try {
            GsAdjuntos casoNegocio = (GsAdjuntos) getEntityManager().find(GsAdjuntos.class, id);
            objRes = castEntidadNegocio(casoNegocio);
        } catch (NoResultException e) {
            objRes = null;
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return objRes;
    }

    public static GsAdjunto castEntidadNegocio(GsAdjuntos per) {
        GsAdjunto obj = new GsAdjunto();
        obj.setId(per.getId());
        obj.setGsSolicitud(new GsSolicitud(per.getGsSolicitudesId().getId()));
        obj.setTipo(per.getTipo());
        obj.setNombre(per.getNombre());
        obj.setTipo(per.getTipo());
        obj.setArchivo(per.getArchivo());
        return obj;
    }


    public static GsAdjuntos castNegocioEntidad(GsAdjunto obj) {
        GsAdjuntos per = new GsAdjuntos();
        per.setId(obj.getId());
        per.setGsSolicitudesId(new GsSolicitudes(obj.getGsSolicitud().getId()));
        per.setTipo(per.getTipo());
        per.setNombre(per.getNombre());
        per.setTipo(per.getTipo());
        per.setArchivo(per.getArchivo());
        return per;
    }

}
