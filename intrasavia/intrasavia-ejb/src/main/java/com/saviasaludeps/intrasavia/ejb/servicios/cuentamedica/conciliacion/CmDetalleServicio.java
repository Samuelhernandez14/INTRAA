/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;



import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmFactura;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.CmDetalles;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.ejb.entidades.CmFacturas;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmDetalleRemoto;
import java.math.BigDecimal;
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
@Remote(CmDetalleRemoto.class)
@Local(CmDetalleLocal.class)
public class CmDetalleServicio extends GenericoServicio implements CmDetalleLocal, CmDetalleRemoto {
    
    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(cmf) FROM CmDetalles cmd ";         
            strQuery += " WHERE 1 = 1 ";
            
                        
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numeroRadicado":
                            strQuery += " AND cmd.numeroRadicado LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "nit":
                            strQuery += " AND cmd.nit LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "ips":
                            strQuery += " AND cmd.ips LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "numeroFacturado":
                            strQuery += " AND cmd.numeroFacturado LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "fechaPrestacion":
                            strQuery += " AND cmd.fechaPrestacion = " + e.getValue() + " ";
                            break;
                        case "tipoContrato":
                            strQuery += " AND cmd.tipoContrato = '" + e.getValue() + "' ";
                            break;
                        case "regimen":
                            strQuery += " AND cmd.regimen = '" + e.getValue() + "' ";
                            break;
                        case "valorFactura":
                            strQuery += " AND cmd.valorFactura  LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "valorInicialGlosa":
                            strQuery += " AND cmd.valorInicialGlosa LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "valorPendienteActual":
                            strQuery += " AND cmd.valorPendienteActual LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "valorPendienteGlosa":
                            strQuery += " AND cmd.cmGlosasList.valorPendiente LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "estadoFactura":
                            strQuery += " AND cmd.estadoFactura = '" + e.getValue() + "' ";
                            break;
                        case "cmDetalleFactura.nombreCompletoAfiliado":
                            strQuery += "";
                            break;
                        case "cmDetalleFactura.documento":
                            strQuery += "";
                            break;
                    }
                }
            }
      
            Query query = getEntityManager().createQuery(strQuery);   
            
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fhInicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
                query.setParameter("fhFin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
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
    public List<CmDetalle> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<CmDetalle> listResult = new ArrayList();
        try {
            String strQuery = "FROM CmDetalles cmd ";        
            strQuery += " WHERE 1= 1  ";
            
              
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                     switch ((String) e.getKey()) {
                        case "numeroRadicado":
                            strQuery += " AND cmd.numeroRadicado LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "nit":
                            strQuery += " AND cmd.nit LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "ips":
                            strQuery += " AND cmd.ips LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "numeroFacturado":
                            strQuery += " AND cmd.numeroFacturado LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "fechaPrestacion":
                            strQuery += " AND cmd.fechaPrestacion = " + e.getValue() + " ";
                            break;
                        case "tipoContrato":
                            strQuery += " AND cmd.tipoContrato = '" + e.getValue() + "' ";
                            break;
                        case "regimen":
                            strQuery += " AND cmd.regimen = '" + e.getValue() + "' ";
                            break;
                        case "valorFactura":
                            strQuery += " AND cmd.valorFactura LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "valorInicialGlosa":
                            strQuery += " AND cmd.valorInicialGlosa LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "valorPendienteGlosa":
                            strQuery += " AND cmd.cmGlosasList.valorPendiente LIKE '%" + e.getValue() + "%' ";
                             break;
                         case "valorPendienteActual":
                             strQuery += " AND cmd.valorPendienteActual LIKE '%" + e.getValue() + "%' ";
                             break;
                        case "estadoFactura":
                            strQuery += " AND cmd.estadoFactura = '" + e.getValue() + "' ";
                            break;
                        case "cmDetalleFactura.nombreCompletoAfiliado":
                            strQuery += "";
                            break;
                        case "cmDetalleFactura.documento":
                            strQuery += "";
                            break;
                    }
                }
            }
            
                           
            strQuery += " ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                
                String order = paramConsulta.getOrden().replace("gsAfiliado", "gsAfiliadosId").
                                                        replace("gsZona", "gsZonasId");

                strQuery += " cmd." + order + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += " cmd.fechaHoraCrea DESC,  cmd.id DESC ";
            }
            Query query = getEntityManager().createQuery(strQuery);          
           
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fhInicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
                query.setParameter("fhFin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            }
            
            List<CmDetalles> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (CmDetalles neg : list) {
                listResult.add(castEntidadNegocio(neg));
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
    public int consultarCantidadListaDetallesPorFactura(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(cmd) FROM CmDetalles cmd ";         
            strQuery += " WHERE cmd.cmFacturasId.id = :facuturaId ";

            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "codigoServicio":
                            strQuery += " AND cmd.codigoServicio LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "nombreServicio":
                            strQuery += " AND cmd.nombreServicio LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "documento":
                            strQuery += " AND cmd.documento LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "radicadoGlosa":
                            strQuery += " AND cmd.radicadoGlosa LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "motivoGlosa":
                            strQuery += " AND cmd.motivoGlosa LIKE '%" + e.getValue() + "%' ";
                            break;
                    }
                }
            } 
            
            if (paramConsulta.getParametroConsulta3() != null ) {
                strQuery += " AND cmd.valorPendienteActual > 0 ";
            }
            
            cant = (int) (long)  getEntityManager().createQuery(strQuery).
                          setParameter("facuturaId", paramConsulta.getParametroConsulta1()).getSingleResult();                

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
    public List<CmDetalle> consultarListaDetallesPorFactura(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<CmDetalle> listResult = new ArrayList();
        try {
            String strQuery = "FROM CmDetalles cmd ";
            strQuery += " WHERE cmd.cmFacturasId.id = :facuturaId";
            
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "codigoServicio":
                            strQuery += " AND cmd.codigoServicio LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "nombreServicio":
                            strQuery += " AND cmd.nombreServicio LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "documento":
                            strQuery += " AND cmd.documento LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "radicadoGlosa":
                            strQuery += " AND cmd.radicadoGlosa LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "motivoGlosa":
                            strQuery += " AND cmd.motivoGlosa LIKE '%" + e.getValue() + "%' ";
                            break;
                    }
                }
            }
            
            if (paramConsulta.getParametroConsulta3() != null ) {
                strQuery += " AND cmd.valorPendienteActual > 0 ";
            }
            
            strQuery += " ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                
                String order = paramConsulta.getOrden().replace("cmGlosas", "cmGlosasId").
                                                        replace("gsZona", "gsZonasId");
                strQuery += " cmd." + order + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += " cmd.fechaHoraCrea DESC , cmd.id DESC";
            }
            Query query = getEntityManager().createQuery(strQuery);
         
            query.setParameter("facuturaId", paramConsulta.getParametroConsulta1());
           
            List<CmDetalles> list;

            if (paramConsulta.getParametroConsulta2() != null) {
                list = query
                        .getResultList();
            } else {
                list = query
                        .setFirstResult(paramConsulta.getPrimerRegistro())
                        .setMaxResults(paramConsulta.getRegistrosPagina())
                        .getResultList();
            }
            
            for (CmDetalles per : list) {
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
    public CmDetalle consultar(int id) throws Exception {
        CmDetalle obj = null;
        try {
            CmDetalles per = (CmDetalles) getEntityManager().find(CmDetalles.class, id);
            obj = castEntidadNegocio(per);
        } catch (NoResultException e) {
            obj = null;
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return obj;
    }

    @Override
    public int insertar(CmDetalle obj) throws Exception {
        int id = 0;
        try {
            id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(id);
        } catch (NoResultException e) {
            id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e, "Error al insertar la detalle");
        } finally {
            cerrarEntityManager();
        }
        return id;
    }

    @Override
    public void actualizar(CmDetalle obj) throws Exception {
        try {
            //obj.setId((int) getEntityManager().merge(castNegocioEntidad(obj)).getId());
            
            CmDetalles detalles = castNegocioEntidad(obj);
            
            String hql = "UPDATE CmDetalles SET"
                    + " cmFacturasId.id = :cmFacturasId,"
                    + " tipoDocumento = :tipoDocumento,"
                    + " documento  = :documento,"
                    + " nombreCompletoAfiliado = :nombreCompletoAfiliado,"
                    + " codigoServicio = :codigoServicio,"
                    + " nombreServicio = :nombreServicio,"
                    + " radicadoGlosa = :radicadoGlosa,"
                    + " motivoGlosa = :motivoGlosa,"
                    + " valorTotalDetalle = :valorTotalDetalle,"
                    + " valorCopago = :valorCopago,"
                    + " valorFacturado = :valorFacturado,"
                    + " valorPagado = :valorPagado,"
                    + " valorPendiente = :valorPendiente,"
                    + " valorPendienteActual = :valorPendienteActual,"
                    + " observacion = :observacion,"
                    + " usuarioModifica = :usuarioModifica,"
                    + " terminalModifica = :terminalModifica,"
                    + " fechaHoraModifica = :fechaHoraModifica"
                    + " WHERE id = :id";
            
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("cmFacturasId", detalles.getCmFacturasId().getId());
            query.setParameter("tipoDocumento", detalles.getTipoDocumento());
            query.setParameter("documento", detalles.getDocumento());
            query.setParameter("nombreCompletoAfiliado", detalles.getNombreCompletoAfiliado());
            query.setParameter("codigoServicio", detalles.getCodigoServicio());
            query.setParameter("nombreServicio", detalles.getNombreServicio());
            query.setParameter("radicadoGlosa", detalles.getRadicadoGlosa());
            query.setParameter("motivoGlosa", detalles.getMotivoGlosa());
            query.setParameter("valorTotalDetalle", detalles.getValorTotalDetalle());
            query.setParameter("valorCopago", detalles.getValorCopago());
            query.setParameter("valorFacturado", detalles.getValorFacturado());
            query.setParameter("valorPagado", detalles.getValorPagado());
            query.setParameter("valorPendiente", detalles.getValorPendiente());
            query.setParameter("valorPendienteActual", detalles.getValorPendienteActual());
            query.setParameter("observacion", detalles.getObservacion());
            query.setParameter("usuarioModifica", detalles.getUsuarioModifica());
            query.setParameter("terminalModifica", detalles.getTerminalModifica());
            query.setParameter("fechaHoraModifica", detalles.getFechaHoraModifica());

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
    public CmDetalle eliminar(int id) throws Exception {
        CmDetalle obj = null;
        try {
            CmDetalles per = getEntityManager().find(CmDetalles.class, id);
            if (per != null) {
                obj = castEntidadNegocio(per);
                getEntityManager().remove(per);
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


    
    public static CmDetalle castEntidadNegocio(CmDetalles neg) {
         CmDetalle ent = new CmDetalle();
         ent.setId(neg.getId());
         if(neg.getCmFacturasId() != null){
              ent.setCmFacturas(new CmFactura(neg.getCmFacturasId().getId()));
         }
         ent.setDocumento(neg.getDocumento());
         ent.setTipoDocumento(neg.getTipoDocumento());
         ent.setNombreCompletoAfiliado(neg.getNombreCompletoAfiliado());
         ent.setCodigoServicio(neg.getCodigoServicio());
         ent.setNombreServicio(neg.getNombreServicio());
         ent.setRadicadoGlosa(neg.getRadicadoGlosa());
         ent.setMotivoGlosa(neg.getMotivoGlosa());
         ent.setValorTotalDetalle(neg.getValorTotalDetalle());
         ent.setValorCopago(neg.getValorCopago());
         ent.setValorFacturado(neg.getValorFacturado());
         ent.setValorPendiente(neg.getValorPendiente());
         ent.setValorAceptadoIps(neg.getValorAceptadoIps());
         ent.setValorPagado(neg.getValorPagado());
         ent.setValorPendienteActual(neg.getValorPendienteActual());
         ent.setObservacion(neg.getObservacion());
         ent.setValorPagadoEPS(neg.getValorPagadoEps());
         ent.setPorcentajePagadoEPS(neg.getPorcentajePagadoEps());
         BigDecimal valorAceptadoIps = neg.getValorAceptadoIps() != null && 
                                       neg.getValorAceptadoIps().compareTo(new BigDecimal("0.0000")) == 0 ? null: neg.getValorAceptadoIps() ; 
         ent.setValorAceptadoIPS(valorAceptadoIps);
         ent.setPorcentajeAceptadoIPS(neg.getPorcentajeAceptadoIps());
         ent.setObservacionRespuestaDetalles(neg.getObservacionRespuestaDetalles());
         ent.setUsuarioCrea(neg.getUsuarioCrea());
         ent.setTerminalCrea(neg.getTerminalCrea());
         ent.setFechaHoraCrea(neg.getFechaHoraCrea());
         ent.setUsuarioModifica(neg.getUsuarioModifica());
         ent.setTerminalModifica(neg.getTerminalModifica());
         ent.setFechaHoraModifica(neg.getFechaHoraModifica());
         return ent;
     }
     
     public static CmDetalles castNegocioEntidad(CmDetalle ent) {
         CmDetalles neg = new CmDetalles();
         neg.setId(ent.getId());
         if(ent.getCmFacturas() != null){
             neg.setCmFacturasId( new CmFacturas(ent.getCmFacturas().getId()) );
         }
         String documento = ent.getDocumento().equals("")? " " : 
                            ent.getDocumento();
         neg.setDocumento(documento);
         String tipoDocumento = ent.getTipoDocumento().equals("")? " " :
                                ent.getTipoDocumento();
         neg.setTipoDocumento(tipoDocumento);
         String nombreCompleto = ent.getNombreCompletoAfiliado().equals("")? " " : 
                                 ent.getNombreCompletoAfiliado();
         neg.setNombreCompletoAfiliado(nombreCompleto);
         String codigoServicio = ent.getCodigoServicio().equals("")? " " : 
                                 ent.getCodigoServicio();
         neg.setCodigoServicio(codigoServicio);
         String nombreServicio = ent.getNombreServicio().equals("")? " " : 
                                 ent.getNombreServicio();
         neg.setNombreServicio(nombreServicio);
         neg.setRadicadoGlosa(ent.getRadicadoGlosa());
         neg.setMotivoGlosa(ent.getMotivoGlosa());
         neg.setValorTotalDetalle(ent.getValorTotalDetalle());
         neg.setValorCopago(ent.getValorCopago());
         neg.setValorFacturado(ent.getValorFacturado());
         neg.setValorPendiente(ent.getValorPendiente());
         neg.setValorAceptadoIps(ent.getValorAceptadoIps());
         neg.setValorPagado(ent.getValorPagado());
         neg.setValorPendienteActual(ent.getValorPendienteActual());
         String observacion = ent.getObservacion().equals("")? " " : ent.getObservacion();
         neg.setValorPagadoEps(ent.getValorPagadoEPS());
         neg.setPorcentajePagadoEps(ent.getPorcentajePagadoEPS());
         neg.setValorAceptadoIps(ent.getValorAceptadoIPS());
         neg.setPorcentajeAceptadoIps(ent.getPorcentajeAceptadoIPS());
         neg.setObservacion(observacion);
         neg.setUsuarioCrea(ent.getUsuarioCrea());
         neg.setTerminalCrea(ent.getTerminalCrea());
         neg.setFechaHoraCrea(ent.getFechaHoraCrea());
         neg.setUsuarioModifica(ent.getUsuarioModifica());
         neg.setTerminalModifica(ent.getTerminalModifica());
         neg.setFechaHoraModifica(ent.getFechaHoraModifica());
        return neg;
     }
     

}
