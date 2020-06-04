/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmConceptoContable;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmFactura;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuestaDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmRadicado;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmReintento;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionEncabezado;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.CmConceptosContables;
import com.saviasaludeps.intrasavia.ejb.entidades.CmDetalles;
import com.saviasaludeps.intrasavia.ejb.entidades.CmGlosaRespuestaDetalles;
import com.saviasaludeps.intrasavia.ejb.entidades.CmGlosaRespuestas;
import com.saviasaludeps.intrasavia.ejb.entidades.CmRadicados;
import com.saviasaludeps.intrasavia.ejb.entidades.CmSincronizacionDetalles;
import com.saviasaludeps.intrasavia.ejb.entidades.CmSincronizacionEncabezados;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmEnviosGlosaRemoto;
import java.text.SimpleDateFormat;

@Stateless
@Remote(CmEnviosGlosaRemoto.class)
@Local(CmEnviosGlosasLocal.class)
public class CmEnviosGlosasServicio extends GenericoServicio implements CmEnviosGlosasLocal, CmEnviosGlosaRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            StringBuilder strQuery = new StringBuilder();
            strQuery.append("SELECT COUNT(a) FROM CmGlosaRespuestas a WHERE 1 = 1 AND a.estadoSincronizacion = '3'");
            if (paramConsulta.getFiltros() != null && !paramConsulta.getFiltros().isEmpty()) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "cmFactura.id":
                            strQuery.append("AND a.cmFacturasId.id = ");
                            strQuery.append(e.getValue());
                            strQuery.append(" ");
                            break;
                        case "cmFactura.numeroRadicado":
                            strQuery.append("AND a.cmFacturasId.numeroRadicado = ");
                            strQuery.append(e.getValue());
                            strQuery.append(" ");
                            break;
                        case "cmFactura.nit":
                            strQuery.append("AND a.cmFacturasId.nit = ");
                            strQuery.append(e.getValue());
                            strQuery.append(" ");
                            break;
                        case "cmFactura.ips":
                            strQuery.append("AND a.cmFacturasId.ips LIKE '%");
                            strQuery.append(e.getValue());
                            strQuery.append("%' ");
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery.toString()).getSingleResult();
        } catch (NoResultException e) {
            cant = 0;
        } catch (NumberFormatException e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return cant;
    }

    @Override
    public List<CmGlosaRespuesta> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<CmGlosaRespuesta> listResult = new ArrayList();

        StringBuilder strQuery = new StringBuilder();
        strQuery.append("SELECT a FROM CmGlosaRespuestas a WHERE 1 = 1 AND a.estadoSincronizacion = '3' ");

        if (paramConsulta.getFiltros() != null && !paramConsulta.getFiltros().isEmpty()) {
            for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                switch ((String) e.getKey()) {
                    case "cmFactura.id":
                        strQuery.append("AND a.cmFacturasId.id = ");
                        strQuery.append(e.getValue());
                        strQuery.append(" ");
                        break;
                    case "cmFactura.numeroRadicado":
                        strQuery.append("AND a.cmFacturasId.numeroRadicado = ");
                        strQuery.append(e.getValue());
                        strQuery.append(" ");
                        break;
                    case "cmFactura.nit":
                        strQuery.append("AND a.cmFacturasId.nit = ");
                        strQuery.append(e.getValue());
                        strQuery.append(" ");
                        break;
                    case "cmFactura.ips":
                        strQuery.append("AND a.cmFacturasId.ips LIKE '%");
                        strQuery.append(e.getValue());
                        strQuery.append("%' ");
                        break;
                }
            }
        }
        strQuery.append(" ORDER BY ");
        if (paramConsulta.getOrden() != null) {
            if (paramConsulta.getOrden().contains("cmFactura.id")) {
                strQuery.append(" a.cmFacturasId.id ");
            } else if (paramConsulta.getOrden().contains("estadoSincronizacion")) {
                strQuery.append(" a.estadoSincronizacion ");
            } else if (paramConsulta.getOrden().contains("cmFactura.numeroRadicado")) {
                strQuery.append(" a.cmFacturasId.numeroRadicado ");
            } else if (paramConsulta.getOrden().contains("cmFactura.nit")) {
                strQuery.append(" a.cmFacturasId.nit ");
            } else if (paramConsulta.getOrden().contains("cmFactura.ips")) {
                strQuery.append(" a.cmFacturasId.ips ");
            } else if (paramConsulta.getOrden().contains("valorPagadoEps")) {
                strQuery.append(" a.vaorPagadoEps ");
            } else if (paramConsulta.getOrden().contains("valorAceptadoIps")) {
                strQuery.append(" a.valorAceptadoIps ");
            }
            strQuery.append((paramConsulta.isAscendente() ? "ASC" : "DESC"));
        } else {
            strQuery.append(" a.fechaHoraCrea DESC ");
        }

        List<CmGlosaRespuestas> list = getEntityManager().createQuery(strQuery.toString())
                .setFirstResult(paramConsulta.getPrimerRegistro())
                .setMaxResults(paramConsulta.getRegistrosPagina())
                .getResultList();
        for (CmGlosaRespuestas per : list) {
            listResult.add(castEntidadNegocioLista(per));
        }

        return listResult;
    }

    @Override
    public CmGlosaRespuesta consultar(int id) throws Exception {
        CmGlosaRespuesta objRes = null;
        try {
            objRes = castEntidadNegocio((CmGlosaRespuestas) getEntityManager().find(CmGlosaRespuestas.class, id));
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
    public int insertarRadicado(CmRadicado obj) throws Exception {
        int _id = 0;
        try {
            _id = (int) getEntityManager().merge(castRadicadosNegocioEntidad(obj)).getId();
            obj.setId(_id);
        } catch (NoResultException e) {
            _id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return _id;
    }

    @Override
    public int insertarEncabezado(CmSincronizacionEncabezado obj) throws Exception {
        int _id = 0;
        try {
            _id = (int) getEntityManager().merge(castEncabezadosNegocioEntidad(obj)).getId();
            obj.setId(_id);
        } catch (NoResultException e) {
            _id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return _id;
    }

    @Override
    public int insertDetalle(CmSincronizacionDetalle obj) throws Exception {
        int _id = 0;
        try {
            _id = (int) getEntityManager().merge(castDetallesNegocioEntidad(obj)).getId();
            obj.setId(_id);
        } catch (NoResultException e) {
            _id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return _id;
    }

    @Override
    public List<CmGlosaRespuesta> consultarGlosaRespuestasConciliaciones(int cm_conciliaciones_id) throws Exception {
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
    public List<CmGlosaRespuesta> consultarGlosaRespuestasFacturas(int cm_facturas_id) throws Exception {
        List<CmGlosaRespuesta> listaResultado = new ArrayList<>();

        try {
            String strQuery = " FROM CmGlosaRespuestas cg WHERE cg.cmFacturasId.id = :id ";
            List<CmGlosaRespuestas> lista = getEntityManager().createQuery(strQuery).setParameter("id", cm_facturas_id).getResultList();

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

    public static CmGlosaRespuesta castEntidadNegocioLista(CmGlosaRespuestas per) {
        CmGlosaRespuesta obj = new CmGlosaRespuesta();
        obj.setId(per.getId());
        obj.setEstadoSincronizacion(per.getEstadoSincronizacion());
        if (per.getCmFacturasId() != null) {
            obj.setCmFactura(new CmFactura(per.getCmFacturasId().getId(),
                    per.getCmFacturasId().getEstadoFactura(),
                    per.getCmFacturasId().getNumeroRadicado(),
                    per.getCmFacturasId().getNit(),
                    per.getCmFacturasId().getIps()
            )
            );
        }
        obj.setValorPagadoEps(per.getVaorPagadoEps());
        obj.setValorAceptadoIps(per.getValorAceptadoIps());

        return obj;
    }

    public static CmGlosaRespuesta castEntidadNegocioLargo(CmGlosaRespuestas per) {
        CmGlosaRespuesta obj = new CmGlosaRespuesta();
        obj.setListaGlosaRespuestaDetalle(new ArrayList<>());
        obj.setId(per.getId());
        obj.setEstadoSincronizacion(per.getEstadoSincronizacion());
        if (per.getCmFacturasId() != null) {
            obj.setCmFactura(new CmFactura(per.getCmFacturasId().getId(),
                    per.getCmFacturasId().getEstadoFactura(),
                    per.getCmFacturasId().getNumeroRadicado(),
                    per.getCmFacturasId().getNit(),
                    per.getCmFacturasId().getIps(),
                    per.getCmFacturasId().getRegimen(),
                    per.getCmFacturasId().getFechaRadicacion(),
                    per.getCmFacturasId().getFechaPrestacion()));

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

    public static CmGlosaRespuesta castEntidadNegocio(CmGlosaRespuestas per) {
        CmGlosaRespuesta obj = new CmGlosaRespuesta();
        obj.setId(per.getId());
        obj.setEstadoSincronizacion(per.getEstadoSincronizacion());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
//        obj.setFechaHoraModifica(per.get);
        obj.setObservacion(per.getObservacion());
        obj.setTerminalCrea(per.getTerminalCrea());
//        obj.setTerminalModifica(per.getter);
        obj.setTipoRespuesta(per.getTipoRespuesta());
        obj.setUsuarioCrea(per.getUsuarioCrea());
//        obj.setUsuarioModifica(per.getu);
        obj.setValorAceptadoIps(per.getValorAceptadoIps());
        obj.setValorCobroDetalle(per.getValorCobroDetalle());
        obj.setValorFacturado(per.getValorFacturado());
        obj.setValorPagado(per.getValorPagado());
        obj.setValorPagadoEps(per.getVaorPagadoEps());
        obj.setValorPendiente(per.getValorPendiente());
        return obj;
    }

    public static CmRadicados castRadicadosNegocioEntidad(CmRadicado obj) {
        CmRadicados per = new CmRadicados();
        per.setId(obj.getId());
        per.setEstadoRadicado(obj.getEstado_radicado());
        per.setRadicado(obj.getRadicado());
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        return per;
    }

    public static CmSincronizacionEncabezados castEncabezadosNegocioEntidad(CmSincronizacionEncabezado obj) {
        CmSincronizacionEncabezados per = new CmSincronizacionEncabezados();
        per.setId(obj.getId());
        per.setCmRadicadosId(new CmRadicados(obj.getCmRadicadosId().getId()));
        per.setEstado(obj.getEstado());
        per.setProveedorNit(obj.getProveedorNit());
        per.setNumeroDocumento(obj.getNumeroDocumento());
        per.setNumeroRadicado(obj.getNumeroRadicado());
        per.setRegimen(obj.getRegimen());
        per.setValorDocumento(obj.getValorDocumento());
        per.setFechaHoraDocumento(obj.getFechaHoraDocumento());
        per.setFechaHoraProceso(obj.getFechaHoraProceso());
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        return per;
    }

    public static CmSincronizacionDetalles castDetallesNegocioEntidad(CmSincronizacionDetalle obj) {
        CmSincronizacionDetalles per = new CmSincronizacionDetalles();
        per.setId(obj.getId());
        per.setCmSincronizacionEncabezadosId(new CmSincronizacionEncabezados(obj.getCmSincronizacionEncabezadosId().getId()));
        per.setConsecutivo(obj.getConsecutivo());
        per.setCodigoMunicipio(obj.getCodigoMunicipio());
        per.setConceptoContable(obj.getConceptoContable());
        per.setValorOperacion(obj.getValorOperacion());
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        return per;
    }

    @Override
    public List<CmReintento> consultarListaReintentos(ParamConsulta paramConsulta) throws Exception {
        List<CmReintento> listResult = new ArrayList();
        CmReintento resultado = new CmReintento();

        StringBuilder strQuery = new StringBuilder();
        strQuery.append("SELECT cr FROM CmRadicados cr WHERE cr.estadoRadicado = 0 ");

        if (paramConsulta.getFiltros() != null && !paramConsulta.getFiltros().isEmpty()) {
            for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                switch ((String) e.getKey()) {
                    case "id":
                        strQuery.append("AND cr.id = ");
                        strQuery.append(e.getValue());
                        strQuery.append(" ");
                        break;
                    case "radicado":
                        strQuery.append("AND cr.radicado = ");
                        strQuery.append(e.getValue());
                        strQuery.append(" ");
                        break;
                    case "usuarioCrea":
                        strQuery.append("AND cr.usuarioCrea LIKE '%");
                        strQuery.append(e.getValue());
                        strQuery.append("%' ");
                        break;
                }
            }
        }
        strQuery.append(" ORDER BY ");
        if (paramConsulta.getOrden() != null) {
            if (paramConsulta.getOrden().contains("id")) {
                strQuery.append(" cr.id ");                
            } else if (paramConsulta.getOrden().contains("radicado")) {
                strQuery.append(" cr.radicado ");
            } else if (paramConsulta.getOrden().contains("estado")) {
                strQuery.append(" cr.estadoRadicado ");
            } else if (paramConsulta.getOrden().contains("usuarioCrea")) {
                strQuery.append(" cr.usuarioCrea ");
            } else if (paramConsulta.getOrden().contains("fechaCreacion")) {
                strQuery.append(" cr.fechaHoraCrea ");
            } 
            strQuery.append((paramConsulta.isAscendente() ? "ASC" : "DESC"));
        } else {
            strQuery.append(" cr.fechaHoraCrea DESC ");
        }
        
        List<CmRadicados> list = getEntityManager().createQuery(strQuery.toString())
                .setFirstResult(paramConsulta.getPrimerRegistro())
                .setMaxResults(paramConsulta.getRegistrosPagina())
                .getResultList();
        for (CmRadicados per : list) {
            resultado.setId(per.getId());
            resultado.setRadicado(per.getRadicado());
            resultado.setEstado(per.getEstadoRadicado().toString());
            resultado.setUsuario(per.getUsuarioCrea());
            resultado.setFechaCreacion(per.getFechaHoraCrea());
            resultado.setProveedor(per.getCmSincronizacionEncabezadosList().get(0).getProveedorNit());
            
            listResult.add(resultado);
            resultado = new CmReintento();

        }

        return listResult;
    }

    @Override
    public List<CmSincronizacionEncabezado> consultarDetalles(int id) throws Exception {
        List<CmSincronizacionEncabezado> lista = new ArrayList();
        
        try {
            String query = "SELECT csr FROM CmSincronizacionEncabezados csr WHERE csr.cmRadicadosId='"+id+"' AND csr.estado='0'";
            
            List<CmSincronizacionEncabezados> resultado = getEntityManager().createQuery(query.toString()).getResultList();
            
            for(CmSincronizacionEncabezados enca : resultado){
                lista.add(castEncabezadoEntidadNegocio(enca));
            }
            
        } catch (NoResultException e) {
            lista = new ArrayList();
        } catch (Exception e) {
            lista = new ArrayList();
        }finally {
            cerrarEntityManager();
        }
        
        return lista;
    }

    private CmSincronizacionEncabezado castEncabezadoEntidadNegocio(CmSincronizacionEncabezados enca) {
        CmSincronizacionEncabezado encabezado = new CmSincronizacionEncabezado();
        encabezado.setId(enca.getId());
        encabezado.setEstado(enca.getEstado());
        encabezado.setProveedorNit(enca.getProveedorNit());
        encabezado.setNumeroDocumento(enca.getNumeroDocumento());
        encabezado.setNumeroRadicado(enca.getNumeroRadicado());
        encabezado.setRegimen(enca.getRegimen());
        encabezado.setValorDocumento(enca.getValorDocumento());
        encabezado.setFechaHoraDocumento(enca.getFechaHoraDocumento());
        encabezado.setFechaHoraProceso(enca.getFechaHoraProceso());
        encabezado.setUsuarioCrea(enca.getUsuarioCrea());
        encabezado.setFechaHoraCrea(enca.getFechaHoraCrea());
        encabezado.setTerminalCrea(enca.getTerminalCrea());
        return encabezado;
    }

    @Override
    public int consultarCantidadRadicado(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            StringBuilder strQuery = new StringBuilder();
            strQuery.append("SELECT COUNT(cr) FROM CmRadicados cr WHERE 1 = 1 AND cr.estadoRadicado = '0'");
            if (paramConsulta.getFiltros() != null && !paramConsulta.getFiltros().isEmpty()) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery.append("AND cr.id = ");
                            strQuery.append(e.getValue());
                            strQuery.append(" ");
                            break;
                        case "radicado":
                            strQuery.append("AND cr.radicado = ");
                            strQuery.append(e.getValue());
                            strQuery.append(" ");
                            break;
                        case "usuarioCrea":
                            strQuery.append("AND cr.usuarioCrea LIKE '%");
                            strQuery.append(e.getValue());
                            strQuery.append("%' ");
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery.toString()).getSingleResult();
        } catch (NoResultException e) {
            cant = 0;
        } catch (NumberFormatException e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return cant;
    }
    

}
