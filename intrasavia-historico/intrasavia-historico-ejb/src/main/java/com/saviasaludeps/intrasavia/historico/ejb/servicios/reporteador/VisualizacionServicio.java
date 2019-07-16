/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.reporteador;

import com.saviasaludeps.intrasavia.dominio.administracion.Empresa;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.reporteador.Campo;
import com.saviasaludeps.intrasavia.dominio.reporteador.Informe;
import com.saviasaludeps.intrasavia.ejb.entidades.BasesDatos;
import com.saviasaludeps.intrasavia.ejb.entidades.Campos;
import com.saviasaludeps.intrasavia.ejb.entidades.Empresas;
import com.saviasaludeps.intrasavia.ejb.entidades.Informes;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.reporteador.VisualizacionRemoto;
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
@Remote(VisualizacionRemoto.class)
@Local(VisualizacionLocal.class)
public class VisualizacionServicio extends GenericoServicio implements VisualizacionLocal, VisualizacionRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "";
            if ((boolean) paramConsulta.getParametroConsulta1() == true) {//Si tiene permiso adicional (Ver todos)
                strQuery = "SELECT COUNT(i) FROM Informes i ";
            } else {
                strQuery = "SELECT COUNT(i) FROM InformesZonas iz "
                    + "INNER JOIN Informes i "
                    + "INNER JOIN Zonas z ";
            }
            strQuery += "WHERE i.activo = true "
                    + "AND i.estado = 1 "
                    + "AND i.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "nombre":
                            strQuery += "AND i.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "tipo":
                            strQuery += "AND i.tipo = " + (String) e.getValue() + " ";
                            break;
                        case "grafico":
                            strQuery += "AND i.grafico = " + (String) e.getValue() + " ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getSingleResult();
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
    public List<Informe> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Informe> listResult = new ArrayList();
        try {
            String strQuery = "";
            if ((boolean) paramConsulta.getParametroConsulta1() == true) {//Si tiene permiso adicional (Ver todos)
                strQuery = "SELECT i FROM Informes i ";
            } else {
                strQuery = "SELECT i FROM InformesZonas iz "
                    + "INNER JOIN Informes i "
                    + "INNER JOIN Zonas z ";
            }
            strQuery += "WHERE i.activo = true "
                    + "AND i.estado = 1 "
                    + "AND i.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "nombre":
                            strQuery += "AND i.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "tipo":
                            strQuery += "AND i.tipo = " + (String) e.getValue() + " ";
                            break;
                        case "grafico":
                            strQuery += "AND i.grafico = " + (String) e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "i." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "i.fechaHoraCrea DESC";
            }
            List<Informes> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (Informes per : list) {
                listResult.add(castEntidadNegocio(per));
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
    public Informe consultar(int id) throws Exception {
        Informe objRes = null;
        try {
            objRes = castEntidadNegocio((Informes) getEntityManager().find(Informes.class, id));
        } catch (NoResultException e) {
            objRes = null;
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return objRes;
    }

    public static Informe castEntidadNegocio(Informes per) {
        Informe obj = new Informe();
        obj.setEmpresa(new Empresa(per.getEmpresasId().getId()));
        obj.setId(per.getId());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        obj.setActivo(per.getActivo());
        obj.setBaseDatos(BaseDatosServicio.castEntidadNegocio(per.getBasesDatosId()));
        obj.setTipo(per.getTipo());
        obj.setGrafico(per.getGrafico());
        obj.setFechaHoraProgramado(per.getFechaHoraProgramado());
        obj.setDiasPeriodicidad(per.getDiasPeriodicidad());
        obj.setHorasPeriodicidad(per.getHorasPeriodicidad());
        obj.setTablas(per.getTablas());
        obj.setEstado(per.getEstado());
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static Informes castNegocioEntidad(Informe obj) {
        Informes per = new Informes();
        per.setEmpresasId(new Empresas(obj.getEmpresa().getId()));
        per.setId(obj.getId());
        per.setNombre(obj.getNombre());
        per.setDescripcion(obj.getDescripcion());
        per.setActivo(obj.isActivo());
        per.setBasesDatosId(new BasesDatos(obj.getBaseDatos().getId()));
        per.setTipo(obj.getTipo());
        per.setGrafico(obj.isGrafico());
        per.setFechaHoraProgramado(obj.getFechaHoraProgramado());
        per.setDiasPeriodicidad(obj.getDiasPeriodicidad());
        per.setHorasPeriodicidad(obj.getHorasPeriodicidad());
        per.setTablas(obj.getTablas());
        per.setEstado(obj.getEstado());
        //Auditoria
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        return per;
    }

    @Override
    public List<Campo> consultarListaCampos(int informeId) throws Exception {
        List<Campo> listResult = new ArrayList();
        try {
            String strQuery = "FROM Campos c "
                    + "WHERE c.informesId.id = :informe_id "
                    + "ORDER BY c.fechaHoraCrea DESC";
            List<Campos> list = getEntityManager()
                    .createQuery(strQuery)
                    .setParameter("informe_id", informeId)
                    .getResultList();
            for (Campos per : list) {
                listResult.add(campoCastEntidadNegocio(per));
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

    public static Campo campoCastEntidadNegocio(Campos per) {
        Campo obj = new Campo();
        obj.setInforme(new Informe(per.getInformesId().getId()));
        obj.setId(per.getId());
        obj.setOperacion(per.getOperacion());
        obj.setNombre(per.getNombre());
        obj.setVisual(per.getVisual());
        obj.setTipoDato(per.getTipoDato());
        obj.setOrden(per.getOrden());
        obj.setActivo(per.getActivo());
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static Campos campoCastNegocioEntidad(Campo obj) {
        Campos per = new Campos();
        per.setInformesId(new Informes(obj.getInforme().getId()));
        per.setId(obj.getId());
        per.setOperacion(obj.getOperacion());
        per.setNombre(obj.getNombre());
        per.setVisual(obj.getVisual());
        per.setTipoDato(obj.getTipoDato());
        per.setOrden(obj.getOrden());
        obj.setActivo(obj.isActivo());
        //Auditoria
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        return per;
    }

}
