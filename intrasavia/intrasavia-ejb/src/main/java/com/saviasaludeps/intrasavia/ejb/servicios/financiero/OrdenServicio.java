/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.financiero;

import com.saviasaludeps.intrasavia.dominio.administracion.Empresa;
import com.saviasaludeps.intrasavia.dominio.financiero.Orden;
import com.saviasaludeps.intrasavia.dominio.financiero.OrdenDetalle;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.ejb.entidades.Areas;
import com.saviasaludeps.intrasavia.ejb.entidades.FiOrdenes;
import com.saviasaludeps.intrasavia.ejb.entidades.Empresas;
import com.saviasaludeps.intrasavia.ejb.entidades.FiOrdenDetalles;
import com.saviasaludeps.intrasavia.ejb.entidades.Proveedores;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.financiero.OrdenRemoto;
import java.math.BigDecimal;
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
@Remote(OrdenRemoto.class)
@Local(OrdenLocal.class)
public class OrdenServicio extends GenericoServicio implements OrdenLocal, OrdenRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(o) FROM FiOrdenes o "
                    + "WHERE o.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numero":
                            strQuery += "AND o.numero LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "estado":
                            strQuery += "AND o.estado = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            strQuery += "AND o.personasId.id = " + e.getValue() + " ";
                            break;
                        case "proveedor.id":
                            strQuery += "AND o.proveedoresId.id = " + e.getValue() + " ";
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
    public List<Orden> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Orden> listResult = new ArrayList();
        try {
            String strQuery = "FROM FiOrdenes o "
                    + "WHERE o.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numero":
                            strQuery += "AND o.numero LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "estado":
                            strQuery += "AND o.estado = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            strQuery += "AND o.personasId.id = " + e.getValue() + " ";
                            break;
                        case "proveedor.id":
                            strQuery += "AND o.proveedoresId.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "o." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "o.fechaOrden DESC";
            }
            List<FiOrdenes> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (FiOrdenes per : list) {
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
    public Orden consultar(int id) throws Exception {
        Orden objRes = null;
        try {
            FiOrdenes per = (FiOrdenes) getEntityManager().find(FiOrdenes.class, id);
            objRes = castEntidadNegocio(per);
            List<OrdenDetalle> lista = new ArrayList();
            for (FiOrdenDetalles perDet : per.getFiOrdenDetallesList()) {
                lista.add(castEntidadNegocio(perDet));
            }
            objRes.setListaOrdenDetalles(lista);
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
    public int insertar(Orden obj) throws Exception {
        int id = 0;
        try {
            FiOrdenes per = castNegocioEntidad(obj);
            id = (int) getEntityManager().merge(per).getId();
            obj.setId(id);
            List<OrdenDetalle> listaOrdenes = new ArrayList();
            for (OrdenDetalle objDet : obj.getListaOrdenDetalles()) {
                objDet.setOrden(new Orden(id));
                objDet.setUsuarioCrea(obj.getUsuarioCrea());
                objDet.setTerminalCrea(obj.getTerminalCrea());
                objDet.setFechaHoraCrea(obj.getFechaHoraCrea());
                FiOrdenDetalles perDet = castNegocioEntidad(objDet);
                int idDet = (int) getEntityManager().merge(perDet).getId();
                objDet.setId(idDet);
                listaOrdenes.add(objDet);
            }
            obj.setListaOrdenDetalles(listaOrdenes);
        } catch (NoResultException e) {
            id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return id;
    }

    @Override
    public void actualizar(Orden obj) throws Exception {
        try {
            FiOrdenes per = castNegocioEntidad(obj);
            int id = (int) getEntityManager().merge(per).getId();
            obj.setId(id);
            List<OrdenDetalle> listaOrdenes = new ArrayList();
            for (OrdenDetalle objDet : obj.getListaOrdenDetalles()) {
                if (objDet.getAccion() == OrdenDetalle.ACCION_INSERTAR) {
                    objDet.setOrden(new Orden(id));
                    objDet.setUsuarioCrea(obj.getUsuarioModifica());
                    objDet.setTerminalCrea(obj.getTerminalModifica());
                    objDet.setFechaHoraCrea(obj.getFechaHoraModifica());
                    FiOrdenDetalles perDet = castNegocioEntidad(objDet);
                    int idDet = (int) getEntityManager().merge(perDet).getId();
                    objDet.setId(idDet);
                    listaOrdenes.add(objDet);
                } else if (objDet.getAccion() == OrdenDetalle.ACCION_BORRAR) {
                    FiOrdenDetalles ent = getEntityManager().find(FiOrdenDetalles.class, objDet.getId());
                    if (ent != null) {
                        getEntityManager().remove(ent);
                    }
                }
            }
            obj.setListaOrdenDetalles(listaOrdenes);
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public Orden eliminar(int id) throws Exception {
        Orden obj = null;
        try {
            FiOrdenes ent = getEntityManager().find(FiOrdenes.class, id);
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
    public List<Orden> consultarTodos(int empresaId) throws Exception {
        List<Orden> listResult = new ArrayList();
        try {
            String strQuery = "FROM FiOrdenes o "
                    + "WHERE o.empresasId.id = :empresa_id "
                    + "ORDER BY o.fechaHoraCrea DESC";
            List<FiOrdenes> list = getEntityManager().createQuery(strQuery)
                    .setParameter("empresa_id", empresaId)
                    .getResultList();
            for (FiOrdenes per : list) {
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

    public static Orden castEntidadNegocio(FiOrdenes per) {
        Orden obj = new Orden();
        obj.setId(per.getId());
        obj.setEstado(per.getEstado());
        obj.setEstadoAnt(per.getEstado());
        obj.setEmpresa(new Empresa(per.getEmpresasId().getId()));
        obj.setMaeTipoOrden(per.getMaeTipoOrden());
        obj.setFechaOrden(per.getFechaOrden());
        obj.setArea(new Area(per.getAreasId().getId(), per.getAreasId().getNombre(), per.getAreasId().getDescripcion()));
        obj.setProveedor(new Proveedor(per.getProveedoresId().getId(), per.getProveedoresId().getRazonSocial(), per.getProveedoresId().getNombreComercial()));
        obj.setMaeActaTipo(per.getMaeActaTipo());
        obj.setActaNumero(per.getActaNumero());
        obj.setActaFecha(per.getActaFecha());
        obj.setObjeto(per.getObjeto());
        obj.setObservacion(per.getObservacion());
        //Valores finales
        obj.setSubTotal(per.getSubTotal().doubleValue());
        obj.setValorDescuento(per.getValorDescuento().doubleValue());
        obj.setSubTotalSinIva(per.getSubTotalSinIva().doubleValue());
        obj.setPorcentajeRetefuente(per.getPorcentajeRetefuente());
        obj.setValorRetefuente(per.getValorRetefuente().doubleValue());
        obj.setPorcentajeImpuestoConsumo(per.getPorcentajeImpuestoConsumo());
        obj.setValorImpuestoConsumo(per.getValorImpuestoConsumo().doubleValue());
        obj.setValorIva(per.getValorIva().doubleValue());
        obj.setTotal(per.getTotal().doubleValue());
        obj.setAnticipo(per.getAnticipo().doubleValue());
        obj.setPlazo(per.getPlazo());
        obj.setSolicito(per.getSolicito());
        obj.setReviso(per.getReviso());
        obj.setAprobo(per.getAprobo());
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static FiOrdenes castNegocioEntidad(Orden obj) {
        FiOrdenes per = new FiOrdenes();
        per.setId(obj.getId());
        per.setEstado(obj.getEstado());
        per.setEmpresasId(new Empresas(obj.getEmpresa().getId()));
        per.setMaeTipoOrden(obj.getMaeTipoOrden());
        per.setFechaOrden(obj.getFechaOrden());
        per.setAreasId(new Areas(obj.getArea().getId()));
        per.setProveedoresId(new Proveedores(obj.getProveedor().getId()));
        per.setMaeActaTipo(obj.getMaeActaTipo());
        per.setActaNumero(obj.getActaNumero());
        per.setActaFecha(obj.getActaFecha());
        per.setObjeto(obj.getObjeto());
        per.setObservacion(obj.getObservacion());
        //Valores finales
        per.setSubTotal(BigDecimal.valueOf(obj.getSubTotal()));
        per.setValorDescuento(BigDecimal.valueOf(obj.getValorDescuento()));
        per.setSubTotalSinIva(BigDecimal.valueOf(obj.getSubTotalSinIva()));
        per.setPorcentajeRetefuente(obj.getPorcentajeRetefuente());
        per.setValorRetefuente(BigDecimal.valueOf(obj.getValorRetefuente()));
        per.setPorcentajeImpuestoConsumo(obj.getPorcentajeImpuestoConsumo());
        per.setValorImpuestoConsumo(BigDecimal.valueOf(obj.getValorImpuestoConsumo()));
        per.setValorIva(BigDecimal.valueOf(obj.getValorIva()));
        per.setTotal(BigDecimal.valueOf(obj.getTotal()));
        per.setAnticipo(BigDecimal.valueOf(obj.getAnticipo()));
        per.setPlazo(obj.getPlazo());
        per.setSolicito(obj.getSolicito());
        per.setReviso(obj.getReviso());
        per.setAprobo(obj.getAprobo());
        //Auditoria
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        return per;
    }

    public static OrdenDetalle castEntidadNegocio(FiOrdenDetalles per) {
        OrdenDetalle obj = new OrdenDetalle();
        obj.setId(per.getId());
        obj.setDescripcion(per.getDescripcion());
        obj.setMaeUnidadMedida(per.getMaeUnidadMedida());
        //Valores finales
        obj.setCantidad(per.getCantidad());
        obj.setValorUnitario(per.getValorUnitario().doubleValue());
        obj.setSubTotal(per.getSubTotal().doubleValue());
        obj.setPorcentajeIva(per.getPorcentajeIva());
        obj.setValorIva(per.getValorIva().doubleValue());
        obj.setTotal(per.getTotal().doubleValue());
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        return obj;
    }

    public static FiOrdenDetalles castNegocioEntidad(OrdenDetalle obj) {
        FiOrdenDetalles per = new FiOrdenDetalles();
        per.setFiOrdenesId(new FiOrdenes(obj.getOrden().getId()));
        per.setId(obj.getId());
        per.setDescripcion(obj.getDescripcion());
        per.setMaeUnidadMedida(obj.getMaeUnidadMedida());
        //Valores finales
        per.setCantidad(obj.getCantidad());
        per.setValorUnitario(BigDecimal.valueOf(obj.getValorUnitario()));
        per.setSubTotal(BigDecimal.valueOf(obj.getSubTotal()));
        per.setPorcentajeIva(obj.getPorcentajeIva());
        per.setValorIva(BigDecimal.valueOf(obj.getValorIva()));
        per.setTotal(BigDecimal.valueOf(obj.getTotal()));
        //Auditoria
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        return per;
    }

}
