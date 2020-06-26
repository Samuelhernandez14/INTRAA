/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;


import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmConciliacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CntPrestador;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.ReporteConciliacion;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.CmConciliaciones;
import com.saviasaludeps.intrasavia.ejb.entidades.CmFacturas;
import com.saviasaludeps.intrasavia.ejb.entidades.CmGlosaRespuestaDetalles;
import com.saviasaludeps.intrasavia.ejb.entidades.CmGlosaRespuestas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmConciliacionRemoto;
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
@Remote(CmConciliacionRemoto.class)
@Local(CmConciliacionLocal.class)
public class CmConciliacionServicio extends GenericoServicio implements CmConciliacionLocal, CmConciliacionRemoto {
    
    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(cmd) FROM CmConciliaciones cmd ";         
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
    public List<CmConciliacion> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<CmConciliacion> listResult = new ArrayList();
        try {
            String strQuery = "FROM CmConciliaciones cmd ";        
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
                strQuery += " cmd.fechaHoraCrea DESC";
            }
            Query query = getEntityManager().createQuery(strQuery);          
           
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fhInicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
                query.setParameter("fhFin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            }
            
            List<CmConciliaciones> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (CmConciliaciones neg : list) {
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
    public CmConciliacion consultar(int id) throws Exception {
        CmConciliacion obj = null;
        try {
            CmConciliaciones per = (CmConciliaciones) getEntityManager().find(CmConciliaciones.class, id);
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
    public int insertar(CmConciliacion obj) throws Exception {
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
    public void actualizar(CmConciliacion obj) throws Exception {
        try {
            obj.setId((int) getEntityManager().merge(castNegocioEntidad(obj)).getId());
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public CmConciliacion eliminar(int id) throws Exception {
        CmConciliacion obj = null;
        try {
            CmConciliaciones per = getEntityManager().find(CmConciliaciones.class, id);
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

    public static CmConciliacion castEntidadNegocio(CmConciliaciones neg) {
         CmConciliacion ent = new CmConciliacion();
         ent.setId(neg.getId());   
         ent.setCntPrestadores(new CntPrestador(neg.getCntPrestadoresId().getId()));
         ent.setValor(neg.getValor());
         ent.setPorcentaje(neg.getPorcentaje());
         ent.setValorPagadoEps(neg.getValorPagadoEps());
         ent.setPorcentajePagadoEps(neg.getPorcentajePagadoEps());
         ent.setPorcentajeAceptadoIps(neg.getPorcentajeAceptadoIps());
         ent.setValorAceptadoIps(neg.getValorAceptadoIps());
         ent.setUsuarioCrea(neg.getUsuarioCrea());
         ent.setTerminalCrea(neg.getTerminalCrea());
         ent.setFechaHoraCrea(neg.getFechaHoraCrea());
         return ent;
     }
     
     public static CmConciliaciones castNegocioEntidad(CmConciliacion ent) {
         CmConciliaciones neg = new CmConciliaciones();
         neg.setId(ent.getId());      
         neg.setCntPrestadoresId(new CntPrestadores(ent.getCntPrestadores().getId()));
         neg.setValor(ent.getValor());
         neg.setPorcentaje(ent.getPorcentaje());
         neg.setValorPagadoEps(ent.getValorPagadoEps());
         neg.setPorcentajePagadoEps(ent.getPorcentajePagadoEps());
         neg.setValorAceptadoIps(ent.getValorAceptadoIps());
         neg.setPorcentajeAceptadoIps(ent.getPorcentajeAceptadoIps());
         neg.setUsuarioCrea(ent.getUsuarioCrea());
         neg.setTerminalCrea(ent.getTerminalCrea());
         neg.setFechaHoraCrea(ent.getFechaHoraCrea());
        return neg;
     }

    @Override
    public List<ReporteConciliacion> reporteConciliacion(int id) throws java.lang.Exception {
        List<ReporteConciliacion> listaReporteConciliacion = new ArrayList();
        
        try {
            String strQuery = "FROM CmConciliaciones cmd WHERE cmd.id = "+id;        
            
            List<CmConciliaciones> listaResultado = getEntityManager().createQuery(strQuery).getResultList();
            
            if(listaResultado.size()>0){
                for(CmConciliaciones conciliacion : listaResultado){
                    if(conciliacion.getCmGlosaRespuestasList().size() > 0){
                        List<CmGlosaRespuestas> listaRespuestaGlosa = conciliacion.getCmGlosaRespuestasList();
                        for(CmGlosaRespuestas glosaRespuesta : listaRespuestaGlosa){
                            CmFacturas factura = glosaRespuesta.getCmFacturasId();
                            int idFactura = factura.getId();
                            String institucion = factura.getIps() != null ? factura.getIps() : "";
                            Date fecha = factura.getFechaHoraCrea();
                            String representanteIps = glosaRespuesta.getRepresentanteIps();
                            String representanteEps = glosaRespuesta.getRepresentanteEps();
                            //BigDecimal valorTotalGlosa = conciliacion.getValor();
                            //BigDecimal valorAceptadoEps = conciliacion.getValorPagadoEps();
                            //BigDecimal valorAceptadoIps = conciliacion.getValorAceptadoIps();
                            int radicado = factura.getNumeroRadicado();
                            String numeroFactura = factura.getNumeroFacturado();
                            String documento = glosaRespuesta.getCmGlosaRespuestaDetallesList().size()>0 ? glosaRespuesta.getCmGlosaRespuestaDetallesList().get(0).getCmDetallesId().getDocumento() : "";
                            BigDecimal valorFacturado = glosaRespuesta.getValorFacturado();
                            BigDecimal valorGlosa = glosaRespuesta.getCmGlosaRespuestaDetallesList().size()>0 ? glosaRespuesta.getCmGlosaRespuestaDetallesList().get(0).getCmDetallesId().getValorPendienteActual() : new BigDecimal("0");;
                            String observacion = glosaRespuesta.getCmGlosaRespuestaDetallesList().size()>0 ? glosaRespuesta.getCmGlosaRespuestaDetallesList().get(0).getObservacion() : "";
                            BigDecimal valorConciliado = glosaRespuesta.getCmGlosaRespuestaDetallesList().size()>0 ? glosaRespuesta.getCmGlosaRespuestaDetallesList().get(0).getValorPagado() : new BigDecimal("0");
                            BigDecimal valorEps = glosaRespuesta.getVaorPagadoEps();
                            BigDecimal valorIps = glosaRespuesta.getValorAceptadoIps();
                            String rangoFechas = "";
                            
                            ReporteConciliacion reporte = new ReporteConciliacion();
                            reporte.setId(idFactura);
                            reporte.setIntIdFactura(idFactura);
                            reporte.setStrInstitucion(institucion);
                            reporte.setDtmFecha(fecha);
                            reporte.setStrRepresentanteIPS(representanteIps);
                            reporte.setStrRepresentanteSAVIA(representanteEps);
                            reporte.setIntRadicacion(radicado);
                            reporte.setStrFactura(numeroFactura);
                            reporte.setStrDocumentoPaciente(documento);
                            reporte.setDblValorFactura(valorFacturado);
                            reporte.setDblValorGlosa(valorGlosa);
                            reporte.setStrObservacion(observacion);
                            reporte.setDblValorConsolidado(valorConciliado);
                            reporte.setDblValorAceptadoEPS(valorEps);
                            reporte.setDblValorAceptadoIPS(valorIps);
                            reporte.setStrRangoConciliacion(rangoFechas);
                            reporte.setIntNumeroActa(id);
                            listaReporteConciliacion.add(reporte);
                            
                        }
                    }
                }
            }
            
            
        } catch (NoResultException e) {
            listaReporteConciliacion = new ArrayList();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        
        return listaReporteConciliacion;
    }
     
     
}
