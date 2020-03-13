/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.validacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.validacion.CmRevAutorizacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.validacion.CmRevEntrega;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.validacion.CmRevTecnologia;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.CmRevAutorizaciones;
import com.saviasaludeps.intrasavia.ejb.entidades.CmRevEntregas;
import com.saviasaludeps.intrasavia.ejb.entidades.CmRevTecnologias;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.validacion.CmRevAutorizacionRemoto;
import javax.persistence.Query;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(CmRevAutorizacionRemoto.class)
@Local(CmRevAutorizacionLocal.class)
public class CmRevAutorizacionServicio extends GenericoServicio implements CmRevAutorizacionLocal, CmRevAutorizacionRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(a) FROM CmRevAutorizaciones a "
                    //                    + "WHERE a.empresasId.id = :empresa_id "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "ipsNit":
                            strQuery += "AND a.ipsNit LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "ipsRazonSocial":
                            strQuery += "AND a.ipsRazonSocial LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "afiliadoDocumento":
                            strQuery += "AND a.afiliadoDocumento LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "afiliadoNombresApellidos":
                            strQuery += "AND a.afiliadoNombresApellidos LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "nua":
                            strQuery += "AND a.nua LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaSolicitud":
                            strQuery += "AND a.fechaSolicitud LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaAutorizacion":
                            strQuery += "AND a.fechaAutorizacion LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    //                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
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
    public List<CmRevAutorizacion> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<CmRevAutorizacion> listResult = new ArrayList();
        try {
            String strQuery = "FROM CmRevAutorizaciones a "
                    //                    + "WHERE a.empresasId.id = :empresa_id "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "ipsNit":
                            strQuery += "AND a.ipsNit LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "ipsRazonSocial":
                            strQuery += "AND a.ipsRazonSocial LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "afiliadoDocumento":
                            strQuery += "AND a.afiliadoDocumento LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "afiliadoNombresApellidos":
                            strQuery += "AND a.afiliadoNombresApellidos LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "nua":
                            strQuery += "AND a.nua LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaSolicitud":
                            strQuery += "AND a.fechaSolicitud LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaAutorizacion":
                            strQuery += "AND a.fechaAutorizacion LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "a." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "a.fechaAutorizacion DESC";
            }
            List<CmRevAutorizaciones> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (CmRevAutorizaciones per : list) {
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
    public CmRevAutorizacion consultar(int id) throws Exception {
        CmRevAutorizacion objRes = null;
        try {
            CmRevAutorizaciones per = (CmRevAutorizaciones) getEntityManager().find(CmRevAutorizaciones.class, id);
            objRes = castEntidadNegocio(per);
            List<CmRevEntrega> listaEnt = new ArrayList();
            for (CmRevEntregas perEnt : per.getCmRevEntregasList()) {
                listaEnt.add(castEntidadNegocio(perEnt));
            }
            objRes.setListacmRevEntregas(listaEnt);
            List<CmRevTecnologia> listaTec = new ArrayList();
            for (CmRevTecnologias perTec : per.getCmRevTecnologiasList()) {
                listaTec.add(castEntidadNegocio(perTec));
            }
            objRes.setListaRevTecnologias(listaTec);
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
    public void actualizarEntrega(CmRevAutorizacion obj, CmRevEntrega objEntrega) throws Exception {
        try {
            objEntrega.setCmRevAutorizacion(obj);
            CmRevEntregas perEntrega = castNegocioEntidad(objEntrega);
            int idEntr = (int) getEntityManager().merge(perEntrega).getId();
            objEntrega.setId(idEntr);
            String hql = "UPDATE CmRevAutorizaciones SET"
                    + " cantidadRecibida = :cantidadRecibida"
                    + " WHERE id = :id";
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("cantidadRecibida", obj.getCantidadRecibida());
            query.setParameter("id", obj.getId());
            query.executeUpdate();
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public void borrarUltimaEntrega(CmRevAutorizacion obj) throws Exception {
        try {
            CmRevAutorizaciones per = (CmRevAutorizaciones) getEntityManager().find(CmRevAutorizaciones.class, obj.getId());
            per.setCantidadRecibida(obj.getCantidadRecibida());
            if(per.getDiagnostico() == null || per.getDiagnostico().equals("")){
                per.setDiagnostico("Sin diagnostico");
            }
            if (per.getCmRevEntregasList().isEmpty()) {
                throw new Exception("No hay Entrega para borrar");
            } else {
                CmRevEntregas entrega = per.getCmRevEntregasList().get(per.getCmRevEntregasList().size() - 1);
                getEntityManager().remove(entrega);
                String hql = "UPDATE CmRevAutorizaciones SET"
                        + " cantidadRecibida = :cantidadRecibida"
                        + "  WHERE id = :id";
                Query query = getEntityManager().createQuery(hql);
                query.setParameter("cantidadRecibida", obj.getCantidadRecibida());
                query.setParameter("id", obj.getId());
                query.executeUpdate();
            }
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ELIMINAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    /**
     * Cast de Autorizaciones
     *
     * @param per
     * @return
     */
    public static CmRevAutorizacion castEntidadNegocio(CmRevAutorizaciones per) {
        CmRevAutorizacion obj = new CmRevAutorizacion();
        obj.setId(per.getId());
        obj.setAfiliadoDocumento(per.getAfiliadoDocumento());
        obj.setAfiliadoNombresApellidos(per.getAfiliadoNombresApellidos());
        obj.setAfiliadoTipoDocumento(per.getAfiliadoTipoDocumento());
        obj.setCantidadPermitida(per.getCantidadPermitida());
        obj.setCantidadRecibida(per.getCantidadRecibida());
        obj.setCausa(per.getCausa());
        obj.setDiagnostico(per.getDiagnostico());
        obj.setFechaAutorizacion(per.getFechaAutorizacion());
        obj.setFechaSolicitud(per.getFechaSolicitud());
        obj.setIpsContrato(per.getIpsContrato());
        obj.setIpsHabilitacion(per.getIpsHabilitacion());
        obj.setIpsNit(per.getIpsNit());
        obj.setIpsRazonSocial(per.getIpsRazonSocial());
        obj.setIpsSede(per.getIpsSede());
        obj.setIpsTipoContrato(per.getIpsTipoContrato());
        obj.setNua(per.getNua());
        obj.setRegimen(per.getRegimen());
        obj.setUbicacion(per.getUbicacion());
        return obj;
    }

    /**
     * Cast de autorizaciones
     *
     * @param obj
     * @return
     */
    public static CmRevAutorizaciones castNegocioEntidad(CmRevAutorizacion obj) {
        CmRevAutorizaciones per = new CmRevAutorizaciones();
        per.setId(obj.getId());
        per.setAfiliadoDocumento(obj.getAfiliadoDocumento());
        per.setAfiliadoNombresApellidos(obj.getAfiliadoNombresApellidos());
        per.setAfiliadoTipoDocumento(obj.getAfiliadoTipoDocumento());
        per.setCantidadPermitida(obj.getCantidadPermitida());
        per.setCantidadRecibida(obj.getCantidadRecibida());
        per.setCausa(obj.getCausa());
        per.setDiagnostico(obj.getDiagnostico());
        per.setFechaAutorizacion(obj.getFechaAutorizacion());
        per.setFechaSolicitud(obj.getFechaSolicitud());
        per.setIpsContrato(obj.getIpsContrato());
        per.setIpsHabilitacion(obj.getIpsHabilitacion());
        per.setIpsNit(obj.getIpsNit());
        per.setIpsRazonSocial(obj.getIpsRazonSocial());
        per.setIpsSede(obj.getIpsSede());
        per.setIpsTipoContrato(obj.getIpsTipoContrato());
        per.setNua(obj.getNua());
        per.setRegimen(obj.getRegimen());
        per.setUbicacion(obj.getUbicacion());
        return per;
    }

    /**
     * Cast de Tecnologisas
     *
     * @param per
     * @return
     */
    public static CmRevTecnologia castEntidadNegocio(CmRevTecnologias per) {
        CmRevTecnologia obj = new CmRevTecnologia();
        obj.setId(per.getId());
        obj.setAmbito(per.getAmbito());
        obj.setCmRevAutorizacion(new CmRevAutorizacion(per.getCmRevAutorizacionesId().getId()));
        obj.setCantidadAprobada(per.getCantidadAprobada());
        obj.setCantidadSolicitada(per.getCantidadSolicitada());
        obj.setDuracionTratamiento(per.getDuracionTratamiento());
        obj.setServicioCodigo(per.getServicioCodigo());
        obj.setServiciosNombre(per.getServiciosNombre());
        obj.setTecnologiaCodigo(per.getTecnologiaCodigo());
        obj.setTecnologiaNombre(per.getTecnologiaNombre());
        return obj;
    }

    public static CmRevTecnologias castNegocioEntidad(CmRevTecnologia obj) {
        CmRevTecnologias per = new CmRevTecnologias();
        per.setId(obj.getId());
        per.setAmbito(obj.getAmbito());
        per.setCmRevAutorizacionesId(new CmRevAutorizaciones(obj.getCmRevAutorizacion().getId()));
        per.setCantidadAprobada(obj.getCantidadAprobada());
        per.setCantidadSolicitada(obj.getCantidadSolicitada());
        per.setDuracionTratamiento(obj.getDuracionTratamiento());
        per.setServicioCodigo(obj.getServicioCodigo());
        per.setServiciosNombre(obj.getServiciosNombre());
        per.setTecnologiaCodigo(obj.getTecnologiaCodigo());
        per.setTecnologiaNombre(obj.getTecnologiaNombre());
        return per;
    }

    /**
     * Cast de Entregas
     *
     * @param per
     * @return
     */
    public static CmRevEntrega castEntidadNegocio(CmRevEntregas per) {
        CmRevEntrega obj = new CmRevEntrega();
        obj.setId(per.getId());
        obj.setCmRevAutorizacion(new CmRevAutorizacion(per.getCmRevAutorizacionesId().getId()));
        obj.setEntrega(per.getEntrega());
        obj.setFactura(per.getFactura());
        //Auditoria
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());

        return obj;
    }

    public static CmRevEntregas castNegocioEntidad(CmRevEntrega obj) {
        CmRevEntregas per = new CmRevEntregas();
        per.setId(obj.getId());
        if (obj.getCmRevAutorizacion() != null) {
            per.setCmRevAutorizacionesId(new CmRevAutorizaciones(obj.getCmRevAutorizacion().getId()));
        }
        per.setEntrega(obj.getEntrega());
        per.setFactura(obj.getFactura());
        //Auditoria
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());

        return per;
    }
}
