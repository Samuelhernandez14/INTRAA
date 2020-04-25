/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;


import com.saviasaludeps.intrasavia.dominio.administracion.Empresa;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmFactura;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CntPrestador;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.CmDetalles;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.ejb.entidades.CmFacturas;
import com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores;
import com.saviasaludeps.intrasavia.ejb.entidades.Empresas;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmFacturaConciliacionRemoto;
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
@Remote(CmFacturaConciliacionRemoto.class)
@Local(CmFacturaConciliacionLocal.class)
public class CmFacturaConciliacionServicio extends GenericoServicio implements CmFacturaConciliacionLocal, CmFacturaConciliacionRemoto {

    private Map<Integer, Integer> hashFacturasMonoUsuario;

    public Map<Integer, Integer> getHashFacturasMonoUsuario() {
        if (hashFacturasMonoUsuario == null) {
            hashFacturasMonoUsuario = new HashMap<>();
        }
        return hashFacturasMonoUsuario;
    }

    public void setHashFacturasMonoUsuario(HashMap<Integer, Integer> hashFacturasMonoUsuario) {
        this.hashFacturasMonoUsuario = hashFacturasMonoUsuario;
    }
    
    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT  COUNT(cmf)  FROM CmFacturas cmf  ";         
                   strQuery += " WHERE cmf.empresasId.id = :empresaid and 0 = "+ 
                                "( SELECT COUNT(cmg) FROM CmGlosaRespuestas cmg WHERE cmg.cmFacturasId.id = cmf.id "+
                                    " AND cmg.cmConciliacionesId IS NOT EMPTY "+
                                "  ) ";
               
            if (paramConsulta.getParametroConsulta1() != null && 
                paramConsulta.getParametroConsulta2() != null) {
                strQuery += " AND cmf.fechaRadicacion BETWEEN :fhInicio AND :fhFin ";
            }
                        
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
            
            //validar al menos una glosa en la consulta 
            strQuery += " AND cmf.cmDetallesList IS NOT EMPTY ";
                  
            Query query = getEntityManager().createQuery(strQuery).setParameter("empresaid", paramConsulta.getEmpresaId());   
            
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
            String strQuery = "SELECT cmf FROM CmFacturas cmf ";  
            strQuery += " WHERE cmf.empresasId.id = :empresaid AND 0 = ";
            strQuery += "( SELECT COUNT(cmg) FROM CmGlosaRespuestas cmg WHERE cmg.cmFacturasId.id = cmf.id "+
                                    " AND cmg.cmConciliacionesId IS NOT EMPTY ) ";
               
            
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                strQuery += " AND cmf.fechaRadicacion BETWEEN :fhInicio AND :fhFin ";
            }
            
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
            
            //validar al menos una glosa en la consulta 
            strQuery += " AND cmf.cmDetallesList IS NOT EMPTY ";
          
            obtenerIdFacturasMonoUsuario(paramConsulta);
              
            strQuery += " ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                
                String order = paramConsulta.getOrden().replace("gsAfiliado", "gsAfiliadosId").
                                                        replace("gsZona", "gsZonasId");

                strQuery += " cmf." + order + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += " cmf.fechaHoraCrea DESC";
            }
            Query query = getEntityManager().createQuery(strQuery).setParameter("empresaid", paramConsulta.getEmpresaId());          
           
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
                CmFactura ent = castEntidadNegocio(neg);
                asignarMonoUsuario( neg, ent );
                listResult.add(ent);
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
    public int consultarCantidadListaDetalles(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(cmd) FROM CmDetalles cmd ";         
            strQuery += " WHERE cmd.cmFacturasId.id = :facuturaId ";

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
                            strQuery += " AND cmd.tipoContrato = " + e.getValue() + " ";
                            break;
                        case "regimen":
                            strQuery += " AND cmd.regimen = " + e.getValue() + " ";
                            break;
                        case "valorFactura":
                            strQuery += " AND cmd.valorFactura = " + e.getValue() + " ";
                            break;
                        case "valorInicialGlosa":
                            strQuery += " AND cmd.valorInicialGlosa = " + e.getValue() + " ";
                            break;
                        case "valorPendienteGlosa":
                            strQuery += " AND cmd.cmGlosasList.valorPendiente = " + e.getValue() + " ";
                            break;
                        case "valorPendienteActual":
                            strQuery += " AND cmd.valorPendienteActual = " + e.getValue() + " ";
                            break;
                        case "estadoFactura":
                            strQuery += " AND cmd.estado.estadoFactura = " + e.getValue() + " ";
                            break;           
                        case "idGlosa":
                            strQuery += " AND cmd.cmGlosasList.id = " + e.getValue() + " ";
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
            
            cant = (int) (long)  getEntityManager().createQuery(strQuery).
                          setParameter("facuturaId", paramConsulta.getParametroConsulta3()).getSingleResult();                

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
    public List<CmDetalle> consultarListaDetalles(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<CmDetalle> listResult = new ArrayList();
        try {
            String strQuery = "FROM CmDetalles cmd ";
            strQuery += " WHERE cmd.cmFacturasId.id = :facuturaId";
            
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
                            strQuery += " AND cmd.tipoContrato = " + e.getValue() + " ";
                            break;
                        case "regimen":
                            strQuery += " AND cmd.regimen = " + e.getValue() + " ";
                            break;
                        case "valorFactura":
                            strQuery += " AND cmd.valorFactura = " + e.getValue() + " ";
                            break;
                        case "valorInicialGlosa":
                            strQuery += " AND cmd.valorInicialGlosa = " + e.getValue() + " ";
                            break;
                        case "valorPendienteGlosa":
                            strQuery += " AND cmd.cmGlosasList.valorPendiente = " + e.getValue() + " ";
                            break;
                         case "valorPendienteActual":
                            strQuery += " AND cmd.valorPendienteActual = " + e.getValue() + " ";
                            break;
                        case "estadoFactura":
                            strQuery += " AND cmd.estado.estadoFactura = " + e.getValue() + " ";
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
                
                String order = paramConsulta.getOrden().replace("cmGlosas", "cmGlosasId").
                                                        replace("gsZona", "gsZonasId");
                strQuery += " cmd." + order + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += " cmd.fechaHoraCrea DESC";
            }
            Query query = getEntityManager().createQuery(strQuery);
         
            query.setParameter("facuturaId", paramConsulta.getParametroConsulta3());
             
            List<CmDetalles> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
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
            Exception(INSERTAR, e, "Error al insertar la solicitud");
        } finally {
            cerrarEntityManager();
        }
        return id;
    }

    @Override
    public void actualizar(CmFactura obj) throws Exception {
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
        if(neg.getEmpresasId() != null){
             ent.setEmpresa(new Empresa(neg.getEmpresasId().getId()));
        }
        if(neg.getCntPrestadoresId() != null){
            ent.setCntPrestador(new CntPrestador(neg.getCntPrestadoresId().getId(),
                                  neg.getCntPrestadoresId().getNombreRazonSocial(),
                                  neg.getCntPrestadoresId().getNombreRepresentanteLegal() 
                            ));
        }
        ent.setNumeroRadicado(neg.getNumeroRadicado());
        ent.setNit(neg.getNit());
        ent.setIps(neg.getIps());
        ent.setNumeroFacturado(neg.getNumeroFacturado());
        ent.setFechaRadicacion(neg.getFechaRadicacion());
        ent.setFechaPrestacion(neg.getFechaPrestacion());
        ent.setTipoContrato(neg.getTipoContrato());
        ent.setRegimen(neg.getRegimen());
        ent.setValorFactura(neg.getValorFactura());
        ent.setEstadoFactura(neg.getEstadoFactura());
        ent.setMultiUsuario(neg.getMultiusuario());
        ent.setValorInicialGlosa(neg.getValorInicialGlosa());   
        ent.setValorPendienteActual(neg.getValorPendienteActual());
        ent.setUsuarioGestiona(neg.getUsuarioGestiona());
        
        ArrayList<CmDetalle> listaDetalle= new ArrayList<>();
        for ( CmDetalles detalle : neg.getCmDetallesList() ) {
            listaDetalle.add(castEntidadNegocio(detalle));
        }
        ent.setListaCmDetalles(listaDetalle);
              
        ent.setUsuarioCrea(neg.getUsuarioCrea());
        ent.setTerminalCrea(neg.getTerminalCrea());
        ent.setFechaHoraCrea(neg.getFechaHoraCrea());
        ent.setUsuarioModifica(neg.getUsuarioModifica());
        ent.setTerminalModifica(neg.getTerminalModifica());
        ent.setFechaHoraModifica(neg.getFechaHoraModifica());
        return ent;
    }

    public static CmFacturas castNegocioEntidad(CmFactura ent) {
        CmFacturas neg = new CmFacturas();
        neg.setId(ent.getId());
        if(ent.getEmpresa() != null){
            neg.setEmpresasId(new Empresas(ent.getEmpresa().getId()));
        }
        if(ent.getCntPrestador() != null){
            neg.setCntPrestadoresId(new CntPrestadores(ent.getCntPrestador().getId()));
        }
        neg.setNumeroRadicado(ent.getNumeroRadicado());
        neg.setNit(ent.getNit());
        neg.setIps(ent.getIps());
        neg.setNumeroFacturado(ent.getNumeroFacturado());
        neg.setFechaRadicacion(ent.getFechaRadicacion());
        neg.setFechaPrestacion(ent.getFechaPrestacion());
        neg.setTipoContrato(ent.getTipoContrato());
        neg.setRegimen(ent.getRegimen());
        neg.setValorFactura(ent.getValorFactura());
        neg.setEstadoFactura(ent.getEstadoFactura());
        neg.setMultiusuario(ent.isMultiUsuario());
        neg.setValorInicialGlosa(ent.getValorInicialGlosa());
        neg.setValorPendienteActual(ent.getValorPendienteActual());
        neg.setUsuarioGestiona(ent.getUsuarioGestiona());
        neg.setUsuarioCrea(ent.getUsuarioCrea());
        neg.setTerminalCrea(ent.getTerminalCrea());
        neg.setFechaHoraCrea(ent.getFechaHoraCrea());
        neg.setUsuarioModifica(ent.getUsuarioModifica());
        neg.setTerminalModifica(ent.getTerminalModifica());
        neg.setFechaHoraModifica(ent.getFechaHoraModifica());
        return neg;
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
         neg.setDocumento(ent.getDocumento());
         neg.setTipoDocumento(ent.getTipoDocumento());
         neg.setNombreCompletoAfiliado(ent.getNombreCompletoAfiliado());
         neg.setCodigoServicio(ent.getCodigoServicio());
         neg.setNombreServicio(ent.getNombreServicio());
         neg.setRadicadoGlosa(ent.getRadicadoGlosa());
         neg.setMotivoGlosa(ent.getMotivoGlosa());
         neg.setValorTotalDetalle(ent.getValorTotalDetalle());
         neg.setValorCopago(ent.getValorCopago());
         neg.setValorFacturado(ent.getValorFacturado());
         neg.setValorPendiente(ent.getValorPendiente());
         neg.setValorAceptadoIps(ent.getValorAceptadoIps());
         neg.setValorPagado(ent.getValorPagado());
         neg.setValorPendienteActual(ent.getValorPendienteActual());
         neg.setObservacion(ent.getObservacion());
         neg.setUsuarioCrea(ent.getUsuarioCrea());
         neg.setTerminalCrea(ent.getTerminalCrea());
         neg.setFechaHoraCrea(ent.getFechaHoraCrea());
         neg.setUsuarioModifica(ent.getUsuarioModifica());
         neg.setTerminalModifica(ent.getTerminalModifica());
         neg.setFechaHoraModifica(ent.getFechaHoraModifica());
         return neg;
     }

    private void obtenerIdFacturasMonoUsuario(ParamConsulta paramConsulta) throws Exception {
        try {
             getHashFacturasMonoUsuario().clear();
            if (paramConsulta.getParametroConsulta4() != null && 
                paramConsulta.getParametroConsulta4().equals(true)) {
                
                String strQuery = " SELECT cmd.cmFacturasId.id , "
                        + " count( distinct cmd.documento ) FROM CmDetalles "
                        + " cmd group by cmd.cmFacturasId.id "
                        + " HAVING COUNT( distinct cmd.documento ) = 1 ";
                Query query = getEntityManager().createQuery(strQuery);
                List<Object> list = query.getResultList();
                for (Object list1 : list) {
                    Integer idFactura = (Integer) ((Object[]) list1)[0];
                    getHashFacturasMonoUsuario().put(idFactura, idFactura);
                }
            }
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        }
    }
      
    private void asignarMonoUsuario(CmFacturas neg , CmFactura ent){
       String nombre = null, documento = null; 
       if ( getHashFacturasMonoUsuario().get(ent.getId()) != null ) {
           for (CmDetalles cmDetalles : neg.getCmDetallesList()) {
               nombre = cmDetalles.getNombreCompletoAfiliado();
               documento = cmDetalles.getDocumento();
               break;
           }
           ent.setDocumentoMonoUsuario(documento);
           ent.setNombreMonoUsuario(nombre);
       }  
   }


}
