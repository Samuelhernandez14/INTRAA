/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;


import com.saviasaludeps.intrasavia.dominio.administracion.Empresa;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmFactura;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CntPrestador;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.ejb.entidades.CmFacturas;
import com.saviasaludeps.intrasavia.ejb.entidades.CmGlosaRespuestas;
import com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores;
import com.saviasaludeps.intrasavia.ejb.entidades.Empresas;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmFacturaRemoto;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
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
@Remote(CmFacturaRemoto.class)
@Local(CmFacturaLocal.class)
public class CmFacturaServicio extends GenericoServicio implements CmFacturaLocal, CmFacturaRemoto {
    
    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(cmf) FROM CmFacturas cmf ";         
            strQuery += " WHERE 1 = 1 ";
            
                        
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numeroRadicado":
                            strQuery += " AND cmf.numeroRadicado LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "nit":
                            strQuery += " AND cmf.nit LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "ips":
                            strQuery += " AND cmf.ips LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "numeroFacturado":
                            strQuery += " AND cmf.numeroFacturado LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "fechaPrestacion":
                            strQuery += " AND cmf.fechaPrestacion = " + e.getValue() + " ";
                            break;
                        case "tipoContrato":
                            strQuery += " AND cmf.tipoContrato = '" + e.getValue() + "' ";
                            break;
                        case "regimen":
                            strQuery += " AND cmf.regimen = '" + e.getValue() + "' ";
                            break;
                        case "valorFactura":
                            strQuery += " AND cmf.valorFactura  LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "valorInicialGlosa":
                            strQuery += " AND cmf.valorInicialGlosa LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "valorPendienteActual":
                            strQuery += " AND cmf.valorPendienteActual LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "valorPendienteGlosa":
                            strQuery += " AND cmf.cmGlosasList.valorPendiente LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "estadoFactura":
                            strQuery += " AND cmf.estadoFactura = '" + e.getValue() + "' ";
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
    public List<CmFactura> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<CmFactura> listResult = new ArrayList();
        try {
            String strQuery = "FROM CmFacturas cmf ";        
            strQuery += " WHERE 1= 1  ";
            
              
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                     switch ((String) e.getKey()) {
                        case "numeroRadicado":
                            strQuery += " AND cmf.numeroRadicado LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "nit":
                            strQuery += " AND cmf.nit LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "ips":
                            strQuery += " AND cmf.ips LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "numeroFacturado":
                            strQuery += " AND cmf.numeroFacturado LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "fechaPrestacion":
                            strQuery += " AND cmf.fechaPrestacion = " + e.getValue() + " ";
                            break;
                        case "tipoContrato":
                            strQuery += " AND cmf.tipoContrato = '" + e.getValue() + "' ";
                            break;
                        case "regimen":
                            strQuery += " AND cmf.regimen = '" + e.getValue() + "' ";
                            break;
                        case "valorFactura":
                            strQuery += " AND cmf.valorFactura LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "valorInicialGlosa":
                            strQuery += " AND cmf.valorInicialGlosa LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "valorPendienteGlosa":
                            strQuery += " AND cmf.cmGlosasList.valorPendiente LIKE '%" + e.getValue() + "%' ";
                             break;
                         case "valorPendienteActual":
                             strQuery += " AND cmf.valorPendienteActual LIKE '%" + e.getValue() + "%' ";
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

                strQuery += " cmf." + order + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += " cmf.fechaHoraCrea DESC , cmf.id DESC ";
            }
            Query query = getEntityManager().createQuery(strQuery);          
           
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fhInicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
                query.setParameter("fhFin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            }
            
            List<CmFacturas> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (CmFacturas neg : list) {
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
    public CmFactura consultar(int id) throws Exception {
        CmFactura obj = null;
        try {
            CmFacturas per = (CmFacturas) getEntityManager().find(CmFacturas.class, id);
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
    public int insertar(CmFactura obj) throws Exception {
        int id = 0;
        try {
            id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(id);
        } catch (NoResultException e) {
            id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e, "Error al insertar la factura");
        } finally {
            cerrarEntityManager();
        }
        return id;
    }

    @Override
    public void actualizar(CmFactura obj) throws Exception {
        try {
            //obj.setId((int) getEntityManager().merge(castNegocioEntidad(obj)).getId());
            CmFacturas facturas = castNegocioEntidad(obj);
            String hql = "UPDATE CmFacturas SET"
                    + " empresasId.id = :empresasId,"
                    + " cntPrestadoresId.id  = :cntPrestadoresId,"
                    + " nit = :nit,"
                    + " ips  = :ips,"       
                    + " numeroRadicado = :numeroRadicado,"
                    + " fechaRadicacion = :fechaRadicacion,"
                    + " numeroFacturado = :numeroFacturado,"
                    + " fechaPrestacion = :fechaPrestacion,"   
                    + " tipoContrato = :tipoContrato,"
                    + " regimen = :regimen,"
                    + " valorFactura = :valorFactura,"
                    + " estadoFactura = :estadoFactura,"
                    + " multiusuario = :multiusuario,"
                    + " valorInicialGlosa = :valorInicialGlosa,"
                    + " valorPendienteActual = :valorPendienteActual,"
                    + " usuarioGestiona = :usuarioGestiona,"   
                    + " marcacion = :marcacion,"  
                    + " fechaMarcacion = :fechaMarcacion,"  
                    + " fechaVencimiento = :fechaVencimiento,"  
                    + " tipoAuditoria = :tipoAuditoria,"      
                    + " usuarioModifica = :usuarioModifica,"
                    + " terminalModifica = :terminalModifica,"
                    + " fechaHoraModifica = :fechaHoraModifica"
                    + " WHERE id = :id";
            
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("empresasId", facturas.getEmpresasId().getId());
            query.setParameter("cntPrestadoresId", facturas.getCntPrestadoresId().getId());
            query.setParameter("nit", facturas.getNit());
            query.setParameter("ips", facturas.getIps());
            query.setParameter("numeroRadicado", facturas.getNumeroRadicado());
            query.setParameter("fechaRadicacion", facturas.getFechaRadicacion());
            query.setParameter("numeroFacturado", facturas.getNumeroFacturado());
            query.setParameter("fechaPrestacion", facturas.getFechaPrestacion());
            query.setParameter("tipoContrato",facturas.getTipoContrato());
            query.setParameter("regimen", facturas.getRegimen());
            query.setParameter("valorFactura", facturas.getValorFactura());
            query.setParameter("estadoFactura", facturas.getEstadoFactura());
            query.setParameter("multiusuario", facturas.getMultiusuario());
            query.setParameter("valorInicialGlosa", facturas.getValorInicialGlosa());
            query.setParameter("valorPendienteActual", facturas.getValorPendienteActual());
            query.setParameter("usuarioGestiona", facturas.getUsuarioGestiona());
            query.setParameter("marcacion", facturas.getMarcacion()); 
            query.setParameter("fechaMarcacion", facturas.getFechaMarcacion()); 
            query.setParameter("fechaVencimiento", facturas.getFechaVencimiento()); 
            query.setParameter("tipoAuditoria", facturas.getTipoAuditoria());    
            query.setParameter("usuarioModifica", facturas.getUsuarioModifica());
            query.setParameter("terminalModifica", facturas.getTerminalModifica());
            query.setParameter("fechaHoraModifica", facturas.getFechaHoraModifica());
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
    public CmFactura eliminar(int id) throws Exception {
        CmFactura obj = null;
        try {
            CmFacturas per = getEntityManager().find(CmFacturas.class, id);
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

    public static CmFactura castEntidadNegocio(CmFacturas neg) {
         CmFactura ent = new CmFactura();
        ent.setId(neg.getId());
        if (neg.getEmpresasId() != null) {
            ent.setEmpresa(new Empresa(neg.getEmpresasId().getId()));
        }
        if (neg.getCntPrestadoresId() != null) {
            ent.setCntPrestador(new CntPrestador(neg.getCntPrestadoresId().getId()));
        }
         ent.setNit(neg.getNit());
         ent.setIps(neg.getIps());
         ent.setNumeroRadicado(neg.getNumeroRadicado());
         ent.setFechaRadicacion(neg.getFechaRadicacion());
         ent.setNumeroFacturado(neg.getNumeroFacturado());
         ent.setFechaPrestacion(neg.getFechaPrestacion());
         ent.setTipoContrato(neg.getTipoContrato());
         ent.setRegimen(neg.getRegimen());
         ent.setValorFactura(neg.getValorFactura());
         ent.setEstadoFactura(neg.getEstadoFactura());
         ent.setMultiUsuario(neg.getMultiusuario());
         ent.setValorInicialGlosa(neg.getValorInicialGlosa());
         ent.setValorPendienteActual(neg.getValorPendienteActual());
         ent.setUsuarioGestiona(neg.getUsuarioGestiona());
         ent.setMarcacion(neg.getMarcacion());
         ent.setFechaMarcacion(neg.getFechaMarcacion());
         ent.setFechaVencimiento(neg.getFechaVencimiento());
         ent.setHistorialProceso(neg.getHistorialProceso());
         ent.setTipoAuditoria(neg.getTipoAuditoria());
         ent.setUsuarioCrea(neg.getUsuarioCrea());
         ent.setTerminalCrea(neg.getTerminalCrea());
         ent.setFechaHoraCrea(neg.getFechaHoraCrea());
         ent.setUsuarioModifica(neg.getUsuarioModifica());
         ent.setTerminalModifica(neg.getTerminalModifica());
         ent.setFechaHoraModifica(neg.getFechaHoraModifica());
         int cantidaProcesosEjecutdos = neg.getCmGlosaRespuestasList() != null ?
                                        neg.getCmGlosaRespuestasList().size() : 0;
         ent.setCantidadProcesosEjecutados(cantidaProcesosEjecutdos);
         return ent;
     }
     
     public static CmFacturas castNegocioEntidad(CmFactura ent) {
         CmFacturas neg = new CmFacturas();
         neg.setId(ent.getId());
         if (ent.getEmpresa() != null) {
             neg.setEmpresasId(new Empresas(ent.getEmpresa().getId()));
         }
         if (ent.getCntPrestador() != null) {
             neg.setCntPrestadoresId(new CntPrestadores(ent.getCntPrestador().getId()));
         }
         
         String Nit = ent.getNit().equals("")? " " : ent.getNit();
         neg.setNit(Nit);
         String ips = ent.getIps().equals("")? " " : ent.getIps();
         neg.setIps(ips);
         neg.setNumeroRadicado(ent.getNumeroRadicado());
         neg.setFechaRadicacion(ent.getFechaRadicacion());
         String numeroFacturado = ent.getNumeroFacturado().equals("")? " " : ent.getNumeroFacturado();
         neg.setNumeroFacturado(numeroFacturado);
         neg.setFechaPrestacion(ent.getFechaPrestacion());
         String tipoContrato = ent.getTipoContrato().equals("")? " " : ent.getTipoContrato();
         neg.setTipoContrato(tipoContrato);
         String regimen = ent.getRegimen().equals("")? " " : ent.getRegimen();
         neg.setRegimen(regimen);
         neg.setValorFactura(ent.getValorFactura());
         String estadoFactura = ent.getEstadoFactura().equals("")? " " : ent.getEstadoFactura();
         neg.setEstadoFactura(estadoFactura);
         neg.setMultiusuario(ent.isMultiUsuario());
         neg.setValorInicialGlosa(ent.getValorInicialGlosa());
         neg.setValorPendienteActual(ent.getValorPendienteActual());
         neg.setUsuarioGestiona(ent.getUsuarioGestiona());
         neg.setHistorialProceso(ent.getHistorialProceso());
         neg.setMarcacion(ent.getMarcacion());
         neg.setFechaMarcacion(ent.getFechaMarcacion());
         neg.setFechaVencimiento(ent.getFechaVencimiento());
         neg.setTipoAuditoria(ent.getTipoAuditoria());
         neg.setUsuarioCrea(ent.getUsuarioCrea());
         neg.setTerminalCrea(ent.getTerminalCrea());
         neg.setFechaHoraCrea(ent.getFechaHoraCrea());
         neg.setUsuarioModifica(ent.getUsuarioModifica());
         neg.setTerminalModifica(ent.getTerminalModifica());
         neg.setFechaHoraModifica(ent.getFechaHoraModifica());
        return neg;
     }
     
    @Override
    public void actualizarEstadoGestion(ParamConsulta paramConsulta) throws java.lang.Exception {
       try {         
           if (paramConsulta.getParametroConsulta1() != null
                   && paramConsulta.getParametroConsulta2() != null
                    && paramConsulta.getParametroConsulta3() != null) {

               String hql = "UPDATE CmFacturas f SET"
                       + " f.usuarioGestiona =:valor"
                       + " WHERE f.id IN (" + paramConsulta.getParametroConsulta3() + ") and (f.usuarioGestiona = :usuarioGestionaIn or "+
                         " f.usuarioGestiona = '' or  f.usuarioGestiona = 'NULL'  or f.usuarioGestiona IS NULL ) ";
               Query query = getEntityManager().createQuery(hql);
               query.setParameter("valor", paramConsulta.getParametroConsulta1());
               query.setParameter("usuarioGestionaIn", paramConsulta.getParametroConsulta2());
               query.executeUpdate();
           }
        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }
    
     @Override
    public String consultarFacturasBloquedas(ParamConsulta paramConsulta) throws java.lang.Exception {
        String facturasBloquedas = "";
       try {    
           
           if (paramConsulta.getParametroConsulta1() != null
                   && paramConsulta.getParametroConsulta2() != null) {
               String Idfacturas = (String) paramConsulta.getParametroConsulta1();
               String strQuery = "FROM CmFacturas cmf ";
               strQuery += " WHERE cmf.id IN (" + Idfacturas + ") AND "+
                          "( cmf.usuarioGestiona != :usuarioGestionaIn  AND "+
                           " cmf.usuarioGestiona != '' AND cmf.usuarioGestiona != 'NULL'  "+
                           " AND cmf.usuarioGestiona IS NOT NULL )";
               Query query = getEntityManager().createQuery(strQuery);
               query.setParameter("usuarioGestionaIn", paramConsulta.getParametroConsulta2());
                
               List<CmFacturas> list = query.getResultList();
               StringBuilder sb = new StringBuilder();
               for (CmFacturas neg : list) {
                   sb.append(" Número Radicado : ");
                   sb.append(neg.getNumeroRadicado());
                   sb.append(" Usuario Bloquea : ");
                   sb.append(neg.getUsuarioGestiona());
                   sb.append("-");
               }
               if (sb.length() > 0) {
                   facturasBloquedas = sb.deleteCharAt(sb.length() - 1).toString();
               }
           } 
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
       return facturasBloquedas;
    }
    
    @Override
    public Map<String, String> consultarIps(ParamConsulta paramConsulta) throws java.lang.Exception {
        Map<String, String> ips = new HashMap<>();
         try {
             if ( ( paramConsulta.getParametroConsulta1() != null && !paramConsulta.getParametroConsulta1().equals("") ) || 
                  ( paramConsulta.getParametroConsulta2() != null && !paramConsulta.getParametroConsulta2().equals(""))) {
                 String strQuery = "FROM CmFacturas cmf WHERE 1 = 1 ";

                 if (paramConsulta.getParametroConsulta1() != null) {
                     strQuery += " AND cmf.nit LIKE '%"+paramConsulta.getParametroConsulta1()+"%' ";
                 }

                 if (paramConsulta.getParametroConsulta2() != null) {
                     strQuery += " AND cmf.ips LIKE '%"+paramConsulta.getParametroConsulta2()+"%' ";
                 }
                 
                Query query = getEntityManager().createQuery(strQuery);
                List<CmFacturas> list = query.getResultList();

                 for (CmFacturas neg : list) {
                     if( ips.get(neg.getNit()) == null ){
                         ips.put(neg.getNit(), neg.getIps());
                     }  
                 }
             }
         } catch (Exception e) {
             Exception(CONSULTAR, e);
         } finally {
             cerrarEntityManager();
        }
       return ips;
    }
    
    @Override
    public List<CmFactura> consultarPorRadicado(ParamConsulta paramConsulta) throws Exception {
         List<CmFactura> listaFacturas = new ArrayList();
        try {
            if (paramConsulta.getParametroConsulta1() != null) {
                String idRadicacion = (String) paramConsulta.getParametroConsulta1();
                String strQuery = "FROM CmFacturas cmf WHERE 1 = 1 AND cmf.numeroRadicado IN (" + idRadicacion + ") ";
                Query query = getEntityManager().createQuery(strQuery);
                List<CmFacturas> list = query.getResultList();
                for (CmFacturas neg : list) {
                    CmFactura ent = castEntidadNegocio(neg);
                    if (neg.getCmGlosaRespuestasList() != null
                            && !neg.getCmGlosaRespuestasList().isEmpty()) {
                        CmGlosaRespuestas ultimaRespuesta = neg.getCmGlosaRespuestasList().
                                get(neg.getCmGlosaRespuestasList().size() - 1);
                        ent.setTipoRespuesta(ultimaRespuesta.getTipoRespuesta());
                    }
                    listaFacturas.add(ent);
                }
            }
         } catch (Exception e) {
             Exception(CONSULTAR, e);
         } finally {
             cerrarEntityManager();
         }
         return listaFacturas;
    }
    
    @Override
    public Map<String, CmFactura> hashCosultarPorRadicado(ParamConsulta paramConsulta) throws java.lang.Exception {
        Map<String, CmFactura> mapFacturasEncontradas = new HashMap<>();
        try {
             List<CmFactura> listaFacturas =  consultarPorRadicado(paramConsulta);
             for (CmFactura factura : listaFacturas) {
                mapFacturasEncontradas.put(String.valueOf(factura.getNumeroRadicado()), factura);
            }
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return mapFacturasEncontradas;
    }
    @Override
    public void actualizarHistorialProcesoFactura(ParamConsulta paramConsulta) throws java.lang.Exception {
       try {         
           if (paramConsulta.getParametroConsulta1() != null
                   && paramConsulta.getParametroConsulta2() != null) {

               String hql = "UPDATE CmFacturas f SET"
                       + " f.historialProceso =:historialProceso"
                       + " WHERE f.id = :id ";
               Query query = getEntityManager().createQuery(hql);
               query.setParameter("historialProceso", paramConsulta.getParametroConsulta1());
               query.setParameter("id", paramConsulta.getParametroConsulta2());
               query.executeUpdate();
           }
        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }
    
}
