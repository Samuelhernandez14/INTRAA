/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.interno;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.interno.SomosAcceso;
import com.saviasaludeps.intrasavia.dominio.interno.SomosOperacion;
import com.saviasaludeps.intrasavia.dominio.interno.SomosUsuario;
import com.saviasaludeps.intrasavia.ejb.entidades.SomosAccesos;
import com.saviasaludeps.intrasavia.ejb.entidades.SomosUsuarios;
import com.saviasaludeps.intrasavia.ejb.entidades.SomosUsuariosOperaciones;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.externo.negocio.integra.SomosUsuarioRemoto;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TemporalType;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(SomosUsuarioRemoto.class)
@Local(SomosUsuarioLocal.class)
public class SomosUsuarioServicio extends GenericoServicio implements SomosUsuarioLocal, SomosUsuarioRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(su) "
                    + "FROM SomosUsuarios su "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                strQuery += "AND su.fechaHoraUltimoAcceso BETWEEN :fh_inicio AND :fh_fin ";
            } else if (paramConsulta.getParametroConsulta1() != null) {
                strQuery += "AND su.fechaHoraUltimoAcceso >= :fh_inicio ";
            } else if (paramConsulta.getParametroConsulta2() != null) {
                strQuery += "AND su.fechaHoraUltimoAcceso <= :fh_fin ";
            }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "usuario":
                            strQuery += "AND su.usuario LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "tipoUsuario":
                            strQuery += "AND su.tipoUsuario LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "tipoDocumento":
                            strQuery += "AND su.tipoDocumento LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "documento":
                            strQuery += "AND su.documento LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "nombre":
                            strQuery += "AND su.nombre LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "activo":
                            strQuery += "AND su.activo = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            Query query = getEntityManager().createQuery(strQuery);
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
                query.setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            } else if (paramConsulta.getParametroConsulta1() != null) {
                query.setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
            } else if (paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            }
            cant = (int) (long) query.getSingleResult();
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
    public List<SomosUsuario> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<SomosUsuario> listResult = new ArrayList();
        try {
            String strQuery = "FROM SomosUsuarios su "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                strQuery += "AND s.fechaHoraUltimoAcceso BETWEEN :fh_inicio AND :fh_fin ";
            } else if (paramConsulta.getParametroConsulta1() != null) {
                strQuery += "AND s.fechaHoraUltimoAcceso >= :fh_inicio ";
            } else if (paramConsulta.getParametroConsulta2() != null) {
                strQuery += "AND s.fechaHoraUltimoAcceso <= :fh_fin ";
            }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "usuario":
                            strQuery += "AND su.usuario LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "tipoUsuario":
                            strQuery += "AND su.tipoUsuario LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "tipoDocumento":
                            strQuery += "AND su.tipoDocumento LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "documento":
                            strQuery += "AND su.documento LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "nombre":
                            strQuery += "AND su.nombre LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "activo":
                            strQuery += "AND su.activo = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "su." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "su.fechaHoraRegistro ASC";
            }
            Query query = getEntityManager().createQuery(strQuery);
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
                query.setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            } else if (paramConsulta.getParametroConsulta1() != null) {
                query.setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
            } else if (paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            }
            List<SomosUsuarios> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (SomosUsuarios per : list) {
                listResult.add(castEntidadNegocio(per));
            }
//            query.setFirstResult(paramConsulta.getPrimerRegistro());
//            query.setMaxResults(paramConsulta.getRegistrosPagina());
//            List<SomosUsuarios> list = query.getResultList();
//            for (SomosUsuarios per : list) {
//                listResult.add(castEntidadNegocio(per));
//            }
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
    public SomosUsuario consultar(int id) throws Exception {
        SomosUsuario objRes = null;
        try {
            objRes = castEntidadNegocio((SomosUsuarios) getEntityManager().find(SomosUsuarios.class, id));
            if (objRes != null) {
                String strQuery = "FROM SomosUsuariosOperaciones suo "
                        + "WHERE suo.somosUsuariosId.id = :usuariosId ";
                Query query = getEntityManager().createQuery(strQuery);
                query.setParameter("usuariosId", objRes.getId());
                List<SomosOperacion> listaOperaciones = new ArrayList();
                for (SomosUsuariosOperaciones per2 : (List<SomosUsuariosOperaciones>) query.getResultList()) {
                    listaOperaciones.add(castEntidadNegocio(per2));
                }
                objRes.setListaOperaciones(listaOperaciones);
            }
        } catch (NoResultException e) {
            objRes = null;
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return objRes;
    }

    @Override
    public List<SomosOperacion> consultarOperaciones(int usuarioId) throws Exception {
        List<SomosOperacion> listResult = new ArrayList();
        try {
            String strQuery = "FROM SomosUsuariosOperaciones suo "
                    + "WHERE suo.somosUsuariosId.id = :usuariosId "
                    + "ORDER BY suo.activo DESC, suo.fechaHoraActivo DESC";
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("usuariosId", usuarioId);
            for (SomosUsuariosOperaciones per2 : (List<SomosUsuariosOperaciones>) query.getResultList()) {
                listResult.add(castEntidadNegocio(per2));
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
    public List<SomosAcceso> consultarAccesos(int usuarioId) throws Exception {
        List<SomosAcceso> listResult = new ArrayList();
        try {
            String strQuery = "FROM SomosAccesos sa "
                    + "WHERE sa.somosUsuariosId.id = :usuariosId "
                    + "ORDER BY sa.fechaHoraAcceso DESC";
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("usuariosId", usuarioId);
            for (SomosAccesos per : (List<SomosAccesos>) query.getResultList()) {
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
    public List<String> consultarTiposUsuario() throws Exception {
        List<String> listResult = new ArrayList();
        try {
            String strQuery = "SELECT DISTINCT su.tipoUsuario FROM SomosUsuarios su "
                    + "ORDER BY su.tipoUsuario";
            List<String> list = getEntityManager().createQuery(strQuery).getResultList();
            for (String str : list) {
                listResult.add(str);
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
    public List<String> consultarTiposDocumeto() throws Exception {
        List<String> listResult = new ArrayList();
        try {
            String strQuery = "SELECT DISTINCT su.tipoDocumento FROM SomosUsuarios su "
                    + "ORDER BY su.tipoDocumento";
            List<String> list = getEntityManager().createQuery(strQuery).getResultList();
            for (String str : list) {
                listResult.add(str);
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

    public static SomosUsuario castEntidadNegocio(SomosUsuarios per) {
        SomosUsuario obj = new SomosUsuario();
        obj.setId(per.getId());
        obj.setUsuario(per.getUsuario());
        obj.setTipoUsuario(per.getTipoUsuario());
        obj.setTipoDocumento(per.getTipoDocumento());
        obj.setDocumento(per.getDocumento());
        obj.setNombre(per.getNombre());
        obj.setActivo(per.getActivo());
        obj.setFechaHoraUltimoAcceso(per.getFechaHoraUltimoAcceso());
        obj.setFechaHoraRegistro(per.getFechaHoraRegistro());
        return obj;
    }

    public static SomosOperacion castEntidadNegocio(SomosUsuariosOperaciones per) {
        SomosOperacion obj = new SomosOperacion();
        obj.setId(per.getId());
        obj.setOperacion(per.getSomosOperacionesId().getOperacion());
        obj.setRol(per.getSomosOperacionesId().getRol());
        obj.setMenu(per.getSomosOperacionesId().getMenu());
        obj.setPadre(per.getSomosOperacionesId().getPadre());
        obj.setFechaHoraCrea(per.getSomosOperacionesId().getFechaHoraCrea());
        obj.setActivo(per.getActivo());
        obj.setFechaHoraActivo(per.getFechaHoraActivo());
        obj.setFechaHoraInactivo(per.getFechaHoraInactivo());
        return obj;
    }

    public static SomosAcceso castEntidadNegocio(SomosAccesos per) {
        SomosAcceso obj = new SomosAcceso();
        obj.setId(per.getId());
        obj.setTipo(per.getTipo());
        obj.setFechaHoraAcceso(per.getFechaHoraAcceso());
        return obj;
    }

}
