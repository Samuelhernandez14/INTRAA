/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;


import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmConciliacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmFactura;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.ReporteRespuestaGlosa;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.CmConciliaciones;
import com.saviasaludeps.intrasavia.ejb.entidades.CmFacturas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.ejb.entidades.CmGlosaRespuestas;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmGlosaRespuestaRemoto;
import java.util.ArrayList;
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
       
            Query query = getEntityManager().createQuery(strQuery).setParameter("facuturaId", paramConsulta.getParametroConsulta3());   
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
                          setParameter("facuturaId", paramConsulta.getParametroConsulta3());          
           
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
            query.setParameter("valorPendiente", respuestasGlosa.getValorPagado());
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
        neg.setUsuarioCrea(ent.getUsuarioCrea());
        neg.setTerminalCrea(ent.getTerminalCrea());
        neg.setFechaHoraCrea(ent.getFechaHoraCrea());
        return neg;
    }

    @Override
    public ReporteRespuestaGlosa reporteRespuestaGlosa(int id) {
        ReporteRespuestaGlosa reporte = new ReporteRespuestaGlosa();
        try {
            String strQuery = "SELECT "
                        +  "en.primerNombre , "
                        +  "en.segundoNombre , "
                        +  "en.primerApellido , "
                        +  "en.segundoApellido , "
                        +  "af.numeroDocumento , "
                        +  "DATE_FORMAT(en.fechaHoraCrea, '%d-%m-%Y') , "
                        +  "ub.nombre , "
                        +  "en.observacion , "
                        +  "(SELECT respuesta FROM AsegTabulacionEncuestas p1 "
                        +  "WHERE p1.asegEncuestaPreguntasId = 8 AND p1.asegAfiliadosId = en.asegAfiliadosId), "
                        +  "(SELECT respuesta FROM AsegTabulacionEncuestas p2 "
                        +  "WHERE p2.asegEncuestaPreguntasId = 9 AND p2.asegAfiliadosId = en.asegAfiliadosId), "
                        +  "(SELECT respuesta FROM AsegTabulacionEncuestas p3 "
                        +  "WHERE p3.asegEncuestaPreguntasId = 10 AND p3.asegAfiliadosId = en.asegAfiliadosId), "
                        +  "(SELECT respuesta FROM AsegTabulacionEncuestas p4 "
                        +  "WHERE p4.asegEncuestaPreguntasId = 11 AND p4.asegAfiliadosId = en.asegAfiliadosId), "
                        +  "(SELECT respuesta FROM AsegTabulacionEncuestas p5 "
                        +  "WHERE p5.asegEncuestaPreguntasId = 12 AND p5.asegAfiliadosId = en.asegAfiliadosId) "
                        +  "FROM AsegTabulacionEncuestas en "
                        +  "INNER JOIN en.asegAfiliadosId af "
                        +  "INNER JOIN af.afiliacionUbicacionesId ub "
                        +  "WHERE en.asegAfiliadosId = "+id+" ";
            
            Query q = getEntityManager().createQuery(strQuery);
            List<Object[]> lista = q.getResultList();
            if(lista.size()>0){
                Object[] objeto = lista.get(0);
                
            }
            
        }catch (NoResultException e) {
            reporte = new ReporteRespuestaGlosa();
        } catch (Exception e) {
            reporte = new ReporteRespuestaGlosa();
        }finally {
            cerrarEntityManager();
        }
        
        return reporte;
    }
    

}
