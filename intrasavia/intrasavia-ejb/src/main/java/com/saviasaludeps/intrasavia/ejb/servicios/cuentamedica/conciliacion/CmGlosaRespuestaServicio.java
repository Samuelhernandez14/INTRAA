/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;


import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmConceptoContable;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmConciliacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmFactura;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuestaDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.ReporteRespuestaGlosa;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.CmConceptosContables;
import com.saviasaludeps.intrasavia.ejb.entidades.CmConciliaciones;
import com.saviasaludeps.intrasavia.ejb.entidades.CmFacturas;
import com.saviasaludeps.intrasavia.ejb.entidades.CmGlosaRespuestaDetalles;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.ejb.entidades.CmGlosaRespuestas;
import com.saviasaludeps.intrasavia.ejb.entidades.CmRadicados;
import com.saviasaludeps.intrasavia.ejb.entidades.CmSincronizacionEncabezados;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmGlosaRespuestaRemoto;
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

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(CmGlosaRespuestaRemoto.class)
@Local(CmGlosaRespuestaLocal.class)
public class CmGlosaRespuestaServicio extends GenericoServicio implements CmGlosaRespuestaLocal, CmGlosaRespuestaRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(cms) FROM CmGlosaRespuestas cms ";         
            strQuery += " WHERE cms.cmFacturasId.id = :facuturaId ";
          
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                       case "tipoRespuesta":
                            strQuery += " AND cms.tipoRespuesta LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "id":
                            strQuery += " AND cms.nit LIKE '%" + e.getValue() + "%' ";
                            break;
                    }
                }
            }
       
            Query query = getEntityManager().createQuery(strQuery).setParameter("facuturaId", paramConsulta.getParametroConsulta1());   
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
    public List<CmGlosaRespuesta> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<CmGlosaRespuesta> listResult = new ArrayList();
        try {
            String strQuery = "FROM CmGlosaRespuestas cms ";         
            strQuery += " WHERE cms.cmFacturasId.id = :facuturaId ";
            
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                     switch ((String) e.getKey()) {
                         case "id":
                             strQuery += " AND cms.id = '" + e.getValue() + "' ";
                             break;
                             
                         case "cmFactura.id":
                             strQuery += " AND cms.cmFacturasId = '" + e.getValue() + "' ";
                             break;
                         case "tipoRespuesta":
                             strQuery += " AND cms.tipoRespuesta LIKE '%" + e.getValue() + "%' ";
                             break;

                         case "valorCobroDetalle":
                             strQuery += " AND cms.valorCobroDetalle LIKE '%" + e.getValue() + "%' ";
                             break;

                         case "cmConciliacion.id":
                             strQuery += " AND cms.cmConciliacionesId = '" + e.getValue() + "' ";
                             break;

                         case "valorFacturado":
                             strQuery += " AND cms.valorFacturado LIKE '%" + e.getValue() + "%' ";
                             break;

                         case "valorPagado":
                             strQuery += " AND cms.valorPagado LIKE '%" + e.getValue() + "%' ";
                             break;

                         case "vaorPagadoEps":
                             strQuery += " AND cms.vaorPagadoEps LIKE '%" + e.getValue() + "%' ";
                             break;

                         case "valorPendiente":
                             strQuery += " AND cms.valorPendiente LIKE '%" + e.getValue() + "%' ";
                             break;

                         case "valorAceptadoIps":
                             strQuery += " AND cms.valorAceptadoIps LIKE '%" + e.getValue() + "%' ";
                             break;

                         case "estadoSincronizacion":
                             strQuery += " AND cms.estadoSincronizacion = '%" + e.getValue() + "%' ";
                             break;

                         case "fechaHoraCrea":
                             strQuery += " AND cms.fechaHoraCrea LIKE '%" + e.getValue() + "%' ";
                             break;
  
                    }
                }
            }
                 
            strQuery += " ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                String order = paramConsulta.getOrden().replace("cmConciliacion", "cmConciliacionesId").
                                                        replace("cmFactura", "cmFacturasId").
                                                        replace("valorPagadoEps", "vaorPagadoEps");
                strQuery += " cms." + order + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += " cms.fechaHoraCrea DESC";
            }
            Query query = getEntityManager().createQuery(strQuery).
                          setParameter("facuturaId", paramConsulta.getParametroConsulta1());          
           
            List<CmGlosaRespuestas> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (CmGlosaRespuestas neg : list) {
                listResult.add( castEntidadNegocio(neg) );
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
    public CmGlosaRespuesta consultar(int id) throws Exception {
        CmGlosaRespuesta obj = null;
        try {
            CmGlosaRespuestas per = (CmGlosaRespuestas) getEntityManager().find(CmGlosaRespuestas.class, id);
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
    public int insertar(CmGlosaRespuesta obj) throws Exception {
        int id = 0;
        try {
            id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(id);
        } catch (NoResultException e) {
            id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e, "Error al insertar la solicitud");
        } finally {
            cerrarEntityManager();
        }
        return id;
    }

    @Override
    public void actualizar(CmGlosaRespuesta obj) throws Exception {
        try {
            //obj.setId((int) getEntityManager().merge(castNegocioEntidad(obj)).getId());
            
            CmGlosaRespuestas respuestasGlosa  = castNegocioEntidad(obj);
            
             String hql = "UPDATE CmGlosaRespuestas SET"
                    + " cmFacturasId.id = :cmFacturasId,"
                      + ((respuestasGlosa.getCmConciliacionesId() != null &&
                        respuestasGlosa.getCmConciliacionesId().getId() != null &&
                        respuestasGlosa.getCmConciliacionesId().getId() > 0) ? 
                       " cmConciliacionesId.id = :cmConciliacionesId," : "")
                    + " tipoRespuesta  = :tipoRespuesta,"
                    + " valorCobroDetalle = :valorCobroDetalle,"           
                    + " valorFacturado = :valorFacturado,"               
                    + " valorPagado = :valorPagado,"      
                    + " vaorPagadoEps = :vaorPagadoEps,"            
                    + " valorPendiente = :valorPendiente,"
                    + " valorAceptadoIps = :valorAceptadoIps,"     
                    + " observacion = :observacion,"
                    + " estadoSincronizacion = :estadoSincronizacion"
                    + " WHERE id = :id";
            
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("cmFacturasId", respuestasGlosa.getCmFacturasId().getId());
            if ( respuestasGlosa.getCmConciliacionesId() != null && respuestasGlosa.getCmConciliacionesId().getId() != null &&
                 respuestasGlosa.getCmConciliacionesId().getId() > 0) {
                 query.setParameter("cmConciliacionesId", respuestasGlosa.getCmConciliacionesId().getId());
            }   
            query.setParameter("tipoRespuesta", respuestasGlosa.getTipoRespuesta());
            query.setParameter("valorCobroDetalle", respuestasGlosa.getValorCobroDetalle());
            query.setParameter("valorFacturado", respuestasGlosa.getValorFacturado());
            query.setParameter("valorPagado", respuestasGlosa.getValorPagado());
            query.setParameter("vaorPagadoEps",respuestasGlosa.getVaorPagadoEps());
            query.setParameter("valorPendiente", respuestasGlosa.getValorPendiente());
            query.setParameter("valorAceptadoIps", respuestasGlosa.getValorAceptadoIps());
            query.setParameter("observacion", respuestasGlosa.getObservacion());
            query.setParameter("estadoSincronizacion", respuestasGlosa.getEstadoSincronizacion());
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
    public CmGlosaRespuesta eliminar(int id) throws Exception {
        CmGlosaRespuesta obj = null;
        try {
            CmGlosaRespuestas per = getEntityManager().find(CmGlosaRespuestas.class, id);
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

    @Override
    public List<CmGlosaRespuesta> consultarXCmConciliacionesId(int cm_conciliaciones_id) throws Exception {
        List<CmGlosaRespuesta> listaResultado = new ArrayList<>();

        try {
            String strQuery = " FROM CmGlosaRespuestas cg WHERE cg.cmConciliacionesId.id = :id ";
            List<CmGlosaRespuestas> lista = getEntityManager().createQuery(strQuery).setParameter("id", cm_conciliaciones_id).getResultList();

            for (CmGlosaRespuestas cmGlosaRespuestas : lista) {
                listaResultado.add(castEntidadNegocioLargo(cmGlosaRespuestas));
            }

        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }

        return listaResultado;
    }
    
    @Override
    public List<CmGlosaRespuesta> consultarXCmFacturasId(int cm_facturas_id, int tipoRespuesta) throws Exception {
        List<CmGlosaRespuesta> listaResultado = new ArrayList<>();

        try {
            String strQuery = " FROM CmGlosaRespuestas cg WHERE cg.cmFacturasId.id = :id AND cg.tipoRespuesta = :tipoRespuesta ";
            List<CmGlosaRespuestas> lista = getEntityManager().createQuery(strQuery)
                    .setParameter("id", cm_facturas_id)
                    .setParameter("tipoRespuesta", tipoRespuesta)
                    .getResultList();

            for (CmGlosaRespuestas cmGlosaRespuestas : lista) {
                listaResultado.add(castEntidadNegocioLargo(cmGlosaRespuestas));
            }

        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }

        return listaResultado;
    }
    
    @Override
    public List<CmGlosaRespuesta> consultarXCmGlosaRta(int cm_glosa_respuestas_id) throws Exception {
        List<CmGlosaRespuesta> listaResultado = new ArrayList<>();

        try {
            String strQuery = " FROM CmGlosaRespuestas cg WHERE cg.id = :id ";
            List<CmGlosaRespuestas> lista = getEntityManager().createQuery(strQuery)
                    .setParameter("id", cm_glosa_respuestas_id)
                    .getResultList();

            for (CmGlosaRespuestas cmGlosaRespuestas : lista) {
                listaResultado.add(castEntidadNegocioLargo(cmGlosaRespuestas));
            }

        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }

        return listaResultado;
    }

    public static CmGlosaRespuesta castEntidadNegocio(CmGlosaRespuestas neg) {
        CmGlosaRespuesta ent = new CmGlosaRespuesta();
        ent.setId(neg.getId());
        if(neg.getCmFacturasId() != null){
            ent.setCmFactura(new CmFactura(neg.getCmFacturasId().getId()));
        }
        ent.setTipoRespuesta(neg.getTipoRespuesta());
        if(neg.getCmConciliacionesId() != null){
             ent.setCmConciliacion(new CmConciliacion(neg.getCmConciliacionesId().getId()));
        }
        ent.setValorCobroDetalle(neg.getValorCobroDetalle());
        ent.setValorFacturado(neg.getValorFacturado());
        ent.setValorPagado(neg.getValorPagado());
        ent.setValorPagadoEps(neg.getVaorPagadoEps());
        ent.setValorPendiente(neg.getValorPendiente());
        ent.setValorAceptadoIps(neg.getValorAceptadoIps());
        ent.setObservacion(neg.getObservacion());
        ent.setEstadoSincronizacion(neg.getEstadoSincronizacion());
        ent.setRepresentanteEps(neg.getRepresentanteEps());
        ent.setRepresentanteIps(neg.getRepresentanteIps());
        ent.setUsuarioCrea(neg.getUsuarioCrea());
        ent.setTerminalCrea(neg.getTerminalCrea());
        ent.setFechaHoraCrea(neg.getFechaHoraCrea());
        return ent;
    }

    public static CmGlosaRespuestas castNegocioEntidad(CmGlosaRespuesta ent) {
        CmGlosaRespuestas neg = new CmGlosaRespuestas();
        neg.setId(ent.getId());
        if (ent.getCmFactura() != null) {
            neg.setCmFacturasId(new CmFacturas(ent.getCmFactura().getId()));
        }
        if (ent.getCmConciliacion() != null) {
            neg.setCmConciliacionesId(new CmConciliaciones(ent.getCmConciliacion().getId()));
        }
        neg.setTipoRespuesta(ent.getTipoRespuesta());
        neg.setValorCobroDetalle(ent.getValorCobroDetalle());
        neg.setValorFacturado(ent.getValorFacturado());
        neg.setValorPagado(ent.getValorPagado());
        neg.setVaorPagadoEps(ent.getValorPagadoEps());
        neg.setValorPendiente(ent.getValorPendiente());
        neg.setValorAceptadoIps(ent.getValorAceptadoIps());
        neg.setObservacion(ent.getObservacion());
        neg.setEstadoSincronizacion(ent.getEstadoSincronizacion());
        neg.setRepresentanteEps(ent.getRepresentanteEps());
        neg.setRepresentanteIps(ent.getRepresentanteIps());
        neg.setUsuarioCrea(ent.getUsuarioCrea());
        neg.setTerminalCrea(ent.getTerminalCrea());
        neg.setFechaHoraCrea(ent.getFechaHoraCrea());
        return neg;
    }
    
    public static CmGlosaRespuesta castEntidadNegocioLargo(CmGlosaRespuestas per) {
        CmGlosaRespuesta obj = new CmGlosaRespuesta();
        obj.setListaGlosaRespuestaDetalle(new ArrayList<>());
        obj.setId(per.getId());
        obj.setEstadoSincronizacion(per.getEstadoSincronizacion());
        if (per.getCmFacturasId() != null) {
            CmFactura factura = new CmFactura(per.getCmFacturasId().getId(),
                    per.getCmFacturasId().getEstadoFactura(),
                    per.getCmFacturasId().getNumeroRadicado(),
                    per.getCmFacturasId().getNit(),
                    per.getCmFacturasId().getIps(),
                    per.getCmFacturasId().getRegimen(),
                    per.getCmFacturasId().getFechaRadicacion(),
                    per.getCmFacturasId().getFechaPrestacion());
            factura.setNumeroFacturado(per.getCmFacturasId().getNumeroFacturado());
            obj.setCmFactura(factura);

            for (CmGlosaRespuestaDetalles glosaDetalles : per.getCmGlosaRespuestaDetallesList()) {

                List<CmConceptoContable> cmConceptoContables = new ArrayList<>();
                for (CmConceptosContables contable : glosaDetalles.getCmDetallesId().getCmConceptosContablesList()) {
                    cmConceptoContables.add(new CmConceptoContable(contable.getId(), contable.getIdConcepto(),
                            contable.getNombreConcepto(), contable.getPorcentaje(), contable.getCodigoMunicipio(),
                            contable.getMunicipioAfiliado(), contable.getUsuarioCrea(), contable.getTerminalCrea(),
                            contable.getFechaHoraCrea(), new CmDetalle(contable.getCmDetallesId().getId())));
                }

                obj.getListaGlosaRespuestaDetalle().add(new CmGlosaRespuestaDetalle(glosaDetalles.getId(), glosaDetalles.getDocumento(),
                        new CmGlosaRespuesta(glosaDetalles.getCmGlosaRespuestasId().getId()),
                        new CmDetalle(glosaDetalles.getCmDetallesId().getId(),
                                glosaDetalles.getCmDetallesId().getDocumento(),
                                glosaDetalles.getCmDetallesId().getNombreCompletoAfiliado(),
                                cmConceptoContables),
                         glosaDetalles.getValorPagadoEps()
                ));
            }

        }
        obj.setValorPagadoEps(per.getVaorPagadoEps());
        obj.setValorAceptadoIps(per.getValorAceptadoIps());

        return obj;
    }

    @Override
    public List<ReporteRespuestaGlosa> reporteRespuestaGlosa(int idGlosa) {
        List<ReporteRespuestaGlosa> listaReportes = new ArrayList();
        try {
            String strQuery = "FROM CmGlosaRespuestas cgr WHERE cgr.id = "+ idGlosa;
            List<CmGlosaRespuestas> respuesta = getEntityManager().createQuery(strQuery).getResultList();
            for(CmGlosaRespuestas glosa : respuesta){
                CmFacturas factura = glosa.getCmFacturasId() != null ? glosa.getCmFacturasId() : null;
                List<CmGlosaRespuestaDetalles> glosaDetalles = glosa.getCmGlosaRespuestaDetallesList() != null ?
                                                               glosa.getCmGlosaRespuestaDetallesList() : new ArrayList();
                
                int id = idGlosa;
                String strNumeroDocumento = factura != null ? factura.getNumeroFacturado() : "";
                String strFactura = factura != null ? factura.getNumeroFacturado() : "";
                String strRadicacionRG = ""+id;
                Date dtmFechaFactura = factura != null ? factura.getFechaPrestacion() : null;
                String strProveedor = factura != null ? factura.getIps() : "";
                String strRadicacion = factura != null ? ""+factura.getNumeroRadicado() : "";
                Date dtmFechaRadicacion = factura != null ? factura.getFechaRadicacion() : null;
                String strNit = factura != null ? factura.getNit() : "";
                String strItem = "";
                for(CmGlosaRespuestaDetalles glosaDetalle : glosaDetalles){
                    String strDocumento = glosaDetalle.getDocumento();
                    String strServicio = glosaDetalle.getCmDetallesId() != null? glosaDetalle.getCmDetallesId().getCodigoServicio() : "";
                    BigDecimal dblValorFacturado = glosaDetalle.getCmDetallesId() != null? glosaDetalle.getCmDetallesId().getValorFacturado() : new BigDecimal("0");
                    BigDecimal dblValorPagado = glosaDetalle.getValorPagadoEps();
                    BigDecimal dblValorAceptado = glosaDetalle.getValorAceptadoIps();
                    BigDecimal dblValorPendiente = glosaDetalle.getValorPendiente();
                    String strObservacion = glosaDetalle.getObservacion();
                    String strGlosa = glosaDetalle.getCmDetallesId().getMotivoGlosa();
                    String strDetalleGlosa = glosaDetalle.getObservacion() != null ? glosaDetalle.getObservacion() : "";
                    
                    //LLenado del reporte
                    ReporteRespuestaGlosa reporte = new ReporteRespuestaGlosa();
                    reporte.setId(id);
                    reporte.setStrNumeroDocumento(strNumeroDocumento);
                    reporte.setStrFactura(strFactura);
                    reporte.setStrRadicacionRG(strRadicacionRG);
                    reporte.setDtmFechaFactura(dtmFechaFactura);
                    reporte.setStrProveedor(strProveedor);
                    reporte.setStrRadicacion(strRadicacion);
                    reporte.setDtmFechaRadicacion(dtmFechaRadicacion);
                    reporte.setStrNit(strNit);
                    reporte.setStrItem(strItem);
                    reporte.setStrDocumento(strDocumento);
                    reporte.setStrServicio(strServicio);
                    reporte.setDblValorFacturado(dblValorFacturado);
                    reporte.setDblValorPagado(dblValorPagado);
                    reporte.setDblValorAceptado(dblValorAceptado);
                    reporte.setDblValorPendiente(dblValorPendiente);
                    reporte.setStrObservacion(strObservacion);
                    reporte.setStrGlosa(strGlosa);
                    reporte.setStrDetalleGlosa(strDetalleGlosa);
                    
                    listaReportes.add(reporte);
                }
            }
        }catch (NoResultException e) {
            listaReportes = new ArrayList();
        } catch (Exception e) {
            listaReportes = new ArrayList();
        }finally {
            cerrarEntityManager();
        }
        
        return listaReportes;
    }
     @Override
    public int verificacionEnvioSapExitoso(int idGlosa) {
        int estadoProceso = -1;
        try {
            String strQuery = "FROM CmGlosaRespuestas cgr WHERE cgr.id = "+ idGlosa;
            List<CmGlosaRespuestas> respuesta = getEntityManager().createQuery(strQuery).getResultList();
            for(CmGlosaRespuestas glosa : respuesta){
                CmRadicados radicadoConciliacion = glosa.getCmRadicadosList() != null && !glosa.getCmRadicadosList().isEmpty() ?
                                                   glosa.getCmRadicadosList().get(0) : new CmRadicados();
                
                CmFacturas factura = glosa.getCmFacturasId() != null ? glosa.getCmFacturasId() : null;
                
                 List<CmSincronizacionEncabezados> encabezados = radicadoConciliacion.getCmSincronizacionEncabezadosList() != null ? 
                                                   radicadoConciliacion.getCmSincronizacionEncabezadosList() : new ArrayList<>();
                 
                if(factura != null && radicadoConciliacion.getId() == null ){
                  String numeroFacturado = factura.getNumeroFacturado();
                  int numeroRadicado  = factura.getNumeroRadicado();
                  String strQuery2 = "FROM CmSincronizacionEncabezados cse WHERE cse.numeroDocumento = '"+ numeroFacturado+"' AND cse.numeroRadicado = "+numeroRadicado;
                  encabezados = getEntityManager().createQuery(strQuery2).getResultList();
                }
                
                for (CmSincronizacionEncabezados encabezado : encabezados) {
                    estadoProceso = encabezado.getEstado();
                }
      
            }
        }catch (NoResultException e) {
            estadoProceso = -1;
        } catch (Exception e) {
            estadoProceso = -1;
        }finally {
            cerrarEntityManager();
        }
        
        return estadoProceso;
    }
    
    @Override
    public int consultarCantidadPorConciliacion(int cm_conciliaciones_id) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(cmg) FROM CmGlosaRespuestas cmg ";         
            strQuery += " WHERE cmg.cmConciliacionesId.id = :idConciliacion";
            Query query = getEntityManager().createQuery(strQuery).setParameter("idConciliacion",cm_conciliaciones_id);   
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
    
    
}
