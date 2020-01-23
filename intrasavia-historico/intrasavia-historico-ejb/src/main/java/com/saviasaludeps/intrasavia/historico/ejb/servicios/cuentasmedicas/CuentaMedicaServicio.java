/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.cuentasmedicas;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.CmConceptoContable;
import com.saviasaludeps.intrasavia.dominio.historico.CmCuentaMedica;
import com.saviasaludeps.intrasavia.dominio.historico.CmCuentaMedicaDetalle;
import com.saviasaludeps.intrasavia.dominio.historico.CmDetalleDiagnostico;
import com.saviasaludeps.intrasavia.dominio.historico.CmDetalleGlosa;
import com.saviasaludeps.intrasavia.dominio.historico.CmRespuestaGlosa;
import com.saviasaludeps.intrasavia.dominio.historico.CmRespuestaGlosaDetalle;
import com.saviasaludeps.intrasavia.dominio.historico.CoIpsObj;
import com.saviasaludeps.intrasavia.dominio.historico.MaActividadeEconomica;
import com.saviasaludeps.intrasavia.dominio.historico.MaConceptoContable;
import com.saviasaludeps.intrasavia.dominio.historico.MaMunicipio;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CmConceptosContables;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CmCuentasMedicas;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CmCuentasMedicasDetalles;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CmDetallesDiagnosticos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CmDetallesGlosas;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CmRespuestasGlosas;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CmRespuestasGlosasDetalles;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoIps;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaActividadesEconomicas;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaConceptosContables;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaMunicipios;
import com.saviasaludeps.intrasavia.negocio.historico.CuentaMedicaRemoto;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.TemporalType;

/**
 *
 * @author Fabian Coronel
 */
@Stateless
@Remote(CuentaMedicaRemoto.class)
@Local(CuentaMedicaLocal.class)
public class CuentaMedicaServicio extends GenericoServicio implements CuentaMedicaLocal, CuentaMedicaRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(c) FROM CmCuentasMedicas c "
                    + "WHERE 1 = 1 ";
            boolean whereDate = true;
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numRadica":
                            whereDate = false;
                            strQuery += "AND c.numRadica = '" + (String) e.getValue() + "' ";
                            break;
                        case "nit":
                            whereDate = false;
                            strQuery += "AND c.nit = '" + (String) e.getValue() + "' ";
                            break;
                        case "ips.razonSocial":
                            whereDate = false;
                            strQuery += "AND c.idIps.razonSocial LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numFactura":
                            whereDate = false;
                            strQuery += "AND c.numFactura = '" + (String) e.getValue() + "' ";
                            break;
                        case "tipoContrato":
                            strQuery += "AND c.tipoContrato LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "regimen":
                            strQuery += "AND c.regimen LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "estadoFactura":
                            strQuery += "AND c.estadoFactura LIKE '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            
            if (whereDate) {
                strQuery += " AND c.fecRadicacion BETWEEN :fh_inicio AND :fh_fin ";
                cant = (int) (long) getEntityManager().createQuery(strQuery)
                        .setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP)
                        .setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP)
                        .getSingleResult();
            } else {
                cant = (int) (long) getEntityManager().createQuery(strQuery)
                        .getSingleResult();
            }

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
    public List<CmCuentaMedica> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<CmCuentaMedica> listResult = new ArrayList();
        try {
            String strQuery = " FROM CmCuentasMedicas c "
                    + "WHERE 1 = 1 ";
            boolean whereDate = true;
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numRadica":
                            whereDate = false;
                            strQuery += "AND c.numRadica = '" + (String) e.getValue() + "' ";
                            break;
                        case "nit":
                            whereDate = false;
                            strQuery += "AND c.nit = '" + (String) e.getValue() + "' ";
                            break;
                        case "ips.razonSocial":
                            whereDate = false;
                            strQuery += "AND c.idIps.razonSocial LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numFactura":
                            whereDate = false;
                            strQuery += "AND c.numFactura = '" + (String) e.getValue() + "' ";
                            break;
                        case "tipoContrato":
                            strQuery += "AND c.tipoContrato LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "regimen":
                            strQuery += "AND c.regimen LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "estadoFactura":
                            strQuery += "AND c.estadoFactura LIKE '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }

            }
            if(whereDate)
                 strQuery += " AND c.fecRadicacion BETWEEN :fh_inicio AND :fh_fin ";
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "c." + paramConsulta.getOrden().replace("ips", "idIps") + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "c.fecRadicacion DESC";
            }
            List<CmCuentasMedicas> list = new ArrayList<>();
            if(whereDate){
                list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP)
                    .setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP)
                    .getResultList();
            }else{
                list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            }
            
            for (CmCuentasMedicas cmCuentasMedicas : list) {
                listResult.add(castEntidadNegocio(cmCuentasMedicas, 0));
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
    public CmCuentaMedica consultar(int id) throws java.lang.Exception {
        CmCuentaMedica objRes = null;
        try {
            objRes = castEntidadNegocio((CmCuentasMedicas) getEntityManager().find(CmCuentasMedicas.class, id), 1);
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
    public CmCuentaMedica consultarGlosas(int id) throws java.lang.Exception {
        CmCuentaMedica objRes = null;
        try {
            objRes = castEntidadNegocio((CmCuentasMedicas) getEntityManager().find(CmCuentasMedicas.class, id), 2);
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
    public int insertar(CmCuentaMedica obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void actualizar(CmCuentaMedica obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public CmCuentaMedica eliminar(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<CmCuentaMedica> consultarTodos(int empresaId) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean filtoXconciliacion(ParamConsulta paramConsulta) throws java.lang.Exception {
        boolean res = false;
        List<CmCuentaMedica> listResult = new ArrayList();
        try {
            String strQuery = "";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    if ("numConciliacion".equals((String) e.getKey())) {
                        strQuery += "FROM CmCuentasMedicas rd "
                                + "WHERE rd.idReConciliacionRecobro.fecProceso BETWEEN :fh_inicio AND :fh_fin AND rd.numConciliacion = '" + (String) e.getValue() + "' ";
                        List<CmCuentasMedicas> list = getEntityManager().createQuery(strQuery)
                                .setFirstResult(paramConsulta.getPrimerRegistro())
                                .setMaxResults(paramConsulta.getRegistrosPagina())
                                .setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP)
                                .setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP)
                                .getResultList();
                        if (list.size() > 0) {
                            res = true;
                        }
                    }
                }
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return res;
    }

    public static CmCuentaMedica castEntidadNegocio(CmCuentasMedicas ent, int tipo) {
        CmCuentaMedica obj = new CmCuentaMedica();
        obj.setId(ent.getIdCuentaMedica());
        obj.setNumRadica(ent.getNumRadica());
        obj.setNumFactura(ent.getNumFactura());
        obj.setNit(ent.getNit());
        obj.setCodHabilitacionIps(ent.getCodHabilitacionIps());
        obj.setFecFactura(ent.getFecFactura());
        obj.setValorFactura(ent.getValorFactura());
        obj.setValorPagado(ent.getValorPagado());
        obj.setValorGlosa(ent.getValorGlosa());
        obj.setValorRegistrado(ent.getValorRegistrado());
        obj.setValorCopago(ent.getValorCopago());
        obj.setValorDescuento(ent.getValorDescuento());
        obj.setObservacionRadicacion(ent.getObservacionRadicacion());
        obj.setTipoCuenta(ent.getTipoCuenta());
        obj.setFecRadicacion(ent.getFecRadicacion());
        obj.setFecProcesoRadica(ent.getFecProcesoRadica());
        obj.setFecContable(ent.getFecContable());
        obj.setValorIva(ent.getValorIva());
        obj.setValorRetefuente(ent.getValorRetefuente());
        obj.setPeriodoCobro(ent.getPeriodoCobro());
        obj.setEstadoFactura(ent.getEstadoFactura());
        obj.setValorGlosaAceptadaEps(ent.getValorGlosaAceptadaEps());
        obj.setValorGlosaAceptadaIps(ent.getValorGlosaAceptadaIps());
        obj.setDocumentoSigic(ent.getDocumentoSigic());
        obj.setMotivoDevolucion(ent.getMotivoDevolucion());
        obj.setValorBaseGravable(ent.getValorBaseGravable());
        obj.setCodEps(ent.getCodEps());
        obj.setRegimen(ent.getRegimen());
        obj.setRegional(ent.getRegional());
        obj.setContratoIps(ent.getContratoIps());
        obj.setValorNotaDebito(ent.getValorNotaDebito());
        obj.setValorNotaCredito(ent.getValorNotaCredito());
        obj.setTipoContrato(ent.getTipoContrato());
        obj.setIps(castEntidadNegocio(ent.getIdIps()));
        if (tipo == 1) {
            List<CmCuentaMedicaDetalle> cmCuentasMedicasDetallesList = castEntidadNegocio(ent.getCmCuentasMedicasDetallesList());
            cmCuentasMedicasDetallesList.sort(Comparator.comparing(CmCuentaMedicaDetalle::getItem));
            obj.setCmCuentasMedicasDetallesList(cmCuentasMedicasDetallesList);
        } else if (tipo == 2) {
            obj.setCmRespuestasGlosasList(castEntidadNegocio4(ent.getCmRespuestasGlosasList()));
        }

        return obj;
    }

    public static CoIpsObj castEntidadNegocio(CoIps ent) {
        CoIpsObj obj = new CoIpsObj();
        if (ent != null) {
            obj.setId(ent.getIdIps());
            obj.setCodHabilitacionIps(ent.getCodHabilitacionIps());
            obj.setRazonSocial(ent.getRazonSocial());
            if (ent.getIdActividadEconomica() != null) {
                obj.setActividadEconomica(castEntidadNegocio(ent.getIdActividadEconomica()));
            }
            obj.setDireccion(ent.getDireccion());
            obj.setTelefono(ent.getTelefono());
            obj.setFax(ent.getFax());
            obj.setContacto(ent.getContacto());
            obj.setEmail(ent.getEmail());
            obj.setNit(ent.getNit());
            obj.setTipoIdentificacion(ent.getTipoIdentificacion());
            obj.setDigitoChequeo(ent.getDigitoChequeo());
            obj.setEstadoIps(ent.getEstadoIps());
            obj.setSectorEmpresa(ent.getSectorEmpresa());
            obj.setRelacionIps(ent.getRelacionIps());
            obj.setRepresentanteLegal(ent.getRepresentanteLegal());
            obj.setDocumentoRepresentanteLegal(ent.getDocumentoRepresentanteLegal());
            obj.setTipoDocumentoRepresentanteLegal(ent.getTipoDocumentoRepresentanteLegal());
            obj.setClasePrestador(ent.getClasePrestador());
            obj.setAuditoriaConcurrente(ent.getAuditoriaConcurrente());
            obj.setNivelComplejidad(ent.getNivelComplejidad());
            obj.setCaracterTerritorial(ent.getCaracterTerritorial());
            obj.setCodMunicipioIps(ent.getCodMunicipioIps());
            obj.setPrefijoIps(ent.getPrefijoIps());
            obj.setTipoPersona(ent.getTipoPersona());
            obj.setFormaVinculacion(ent.getFormaVinculacion());
            obj.setPrimerNombreRepresentanteLegal(ent.getPrimerNombreRepresentanteLegal());
            obj.setSegundoNombreRepresentanteLegal(ent.getSegundoNombreRepresentanteLegal());
            obj.setPrimerApellidoRepresentanteLegal(ent.getPrimerApellidoRepresentanteLegal());
            obj.setSegundoApellidoRepresentanteLegal(ent.getSegundoApellidoRepresentanteLegal());
            obj.setNombreCompletoRepresentanteLegal(ent.getPrimerNombreRepresentanteLegal() + " " + ent.getSegundoNombreRepresentanteLegal() + " " + ent.getPrimerApellidoRepresentanteLegal() + " " + ent.getSegundoApellidoRepresentanteLegal());
            obj.setSitioWeb(ent.getSitioWeb());
            obj.setCargoRepresentanteLegal(ent.getCargoRepresentanteLegal());
            obj.setIpsCertificadaMinistroGiroDirecto(ent.getIpsCertificadaMinistroGiroDirecto());
            obj.setMunicipio(castEntidadNegocio(ent.getIdMunicipio()));
//        obj.setCoIpsSedesList(castEntidadNegocio5(ent.getCoIpsSedesList()));
        }
        return obj;
    }

    public static List<CmCuentaMedicaDetalle> castEntidadNegocio(List<CmCuentasMedicasDetalles> entList) {
        List<CmCuentaMedicaDetalle> objList = new ArrayList<>();
        for (CmCuentasMedicasDetalles ent : entList) {
            CmCuentaMedicaDetalle obj = new CmCuentaMedicaDetalle();
            obj.setId(ent.getIdCuentaMedicaDetalle());
            obj.setNumRadica(ent.getNumRadica());
            obj.setItem(ent.getItem());
            obj.setNumFactura(ent.getNumFactura());
            obj.setOrden(ent.getOrden());
            obj.setContratoAfil(ent.getContratoAfil());
            obj.setCodGrupo(ent.getCodGrupo());
            obj.setCodServicio(ent.getCodServicio());
            obj.setFecPrestacion(ent.getFecPrestacion());
            obj.setCostoServicio(ent.getCostoServicio());
            obj.setValorUnitario(ent.getValorUnitario());
            obj.setValorCobradoIps(ent.getValorCobradoIps());
            obj.setValorCopago(ent.getValorCopago());
            obj.setValorCopagoSistema(ent.getValorCopagoSistema());
            obj.setValorAPagar(ent.getValorAPagar());
            obj.setCantServicio(ent.getCantServicio());
            obj.setAutorizacionSistema(ent.getAutorizacionSistema());
            obj.setAutorizacionRegistrada(ent.getAutorizacionRegistrada());
            obj.setCodAmbitoAtencion(ent.getCodAmbitoAtencion());
            obj.setCrefi(ent.getCrefi());
            obj.setPagoGlosas(ent.getPagoGlosas());
            obj.setUsuario(ent.getUsuario());
            obj.setNoPagoGlosa(ent.getNoPagoGlosa());
            obj.setCodFinalidad(ent.getCodFinalidad());
            obj.setValorIva(ent.getValorIva());
            obj.setValorGravable(ent.getValorGravable());
            obj.setDocAfiliadoItem(ent.getDocAfiliadoItem());
            obj.setIdTipoDocAfiliadoItem(ent.getIdTipoDocAfiliadoItem());
            obj.setCodTipoDocAfiliadoItem(ent.getCodTipoDocAfiliadoItem());
            obj.setArchivoRips(ent.getArchivoRips());
            obj.setDescServicioRips(ent.getDescServicioRips());
            obj.setDescripcionServicio(ent.getDescripcionServicio());
            obj.setCmDetallesGlosasList(castEntidadNegocio2(ent.getCmDetallesGlosasList()));
            obj.setCmDetallesDiagnosticosList(castEntidadNegocio3(ent.getCmDetallesDiagnosticosList()));
            obj.setConceptoContable(castEntidadNegocio(ent.getIdConceptoContable()));
            objList.add(obj);
        }
        return objList;
    }

    public static List<CmDetalleGlosa> castEntidadNegocio2(List<CmDetallesGlosas> entList) {
        List<CmDetalleGlosa> objList = new ArrayList<>();
        for (CmDetallesGlosas ent : entList) {
            CmDetalleGlosa obj = new CmDetalleGlosa();
            obj.setId(ent.getIdDetalleGlosa());
            obj.setNumRadica(ent.getNumRadica());
            obj.setItem(ent.getItem());
            obj.setGlosa(ent.getGlosa());
            obj.setCodGlosa(ent.getCodGlosa());
            obj.setClaseGlosa(ent.getClaseGlosa());
            obj.setValorGlosa(ent.getValorGlosa());
            obj.setValorPorcentajeGlosa(ent.getValorPorcentajeGlosa());
            obj.setObsGlosa(ent.getObsGlosa());
            obj.setObsGlosa1(ent.getObsGlosa1());
            obj.setObsGlosa2(ent.getObsGlosa2());
            obj.setObsGlosa3(ent.getObsGlosa3());
            obj.setObsGlosa4(ent.getObsGlosa4());
            obj.setObsGlosa5(ent.getObsGlosa5());
            obj.setObsGlosa6(ent.getObsGlosa6());
            obj.setObsGlosaParcial(ent.getObsGlosaParcial());
            
            StringBuffer ObsGlosTotal = new StringBuffer();
            
            concatenarObservacionGlosas(ObsGlosTotal, "  =>Clase Glosa : ", ent.getClaseGlosa(), "");
            concatenarObservacionGlosas(ObsGlosTotal, "  =>Observación Glosa : ", ent.getObsGlosa(), "  ");
            concatenarObservacionGlosas(ObsGlosTotal, "  =>Observación Glosa 1 : ", ent.getObsGlosa1(), "  ");
            concatenarObservacionGlosas(ObsGlosTotal, "  =>Observación Glosa 2 : ", ent.getObsGlosa2(), "  ");
            concatenarObservacionGlosas(ObsGlosTotal, "  =>Observación Glosa 3 : ", ent.getObsGlosa3(), "  ");
            concatenarObservacionGlosas(ObsGlosTotal, "  =>Observación Glosa 4 : ", ent.getObsGlosa4(), "  ");
            concatenarObservacionGlosas(ObsGlosTotal, "  =>Observación Glosa 5 : ", ent.getObsGlosa5(), "  ");
            concatenarObservacionGlosas(ObsGlosTotal, "  =>Observación Glosa 6 : ", ent.getObsGlosa6(), "  ");
            
            obj.setObsGlosaTotal( ObsGlosTotal.toString() );
            
            objList.add(obj);
        }
        return objList;
    }
    
    public static void concatenarObservacionGlosas(StringBuffer bufferFinal, String seccion,
            String valor, String separador) {
        if ( valor != null && !"".equals(valor) ) {
            bufferFinal.append(separador);
            bufferFinal.append(seccion);
            bufferFinal.append(valor);
        }
    }

    public static List<CmDetalleDiagnostico> castEntidadNegocio3(List<CmDetallesDiagnosticos> entList) {
        List<CmDetalleDiagnostico> objList = new ArrayList<>();
        for (CmDetallesDiagnosticos ent : entList) {
            CmDetalleDiagnostico obj = new CmDetalleDiagnostico();
            obj.setId(ent.getIdDetalleDiagnostico());
            obj.setNumRadica(ent.getNumRadica());
            obj.setItem(ent.getItem());
            obj.setCodDiagnostico(ent.getCodDiagnostico());
            objList.add(obj);
        }
        return objList;
    }

    public static MaActividadeEconomica castEntidadNegocio(MaActividadesEconomicas ent) {
        MaActividadeEconomica obj = new MaActividadeEconomica();
        obj.setId(ent.getIdActividadEconomica());
        obj.setCodActividadEconomica(ent.getCodActividadEconomica());
        obj.setNomActividadEconomica(ent.getNomActividadEconomica());
        return obj;
    }

    public static MaMunicipio castEntidadNegocio(MaMunicipios ent) {
        MaMunicipio obj = new MaMunicipio();
        obj.setId(ent.getIdMunicipio());
        obj.setCodMunicipio(ent.getCodMunicipio());
        obj.setNomMunicipio(ent.getNomMunicipio());
        obj.setDescRegion(ent.getDescRegion());
        obj.setCodDepartamento(ent.getCodDepartamento());
        return obj;
    }

    public static CmConceptoContable castEntidadNegocio(CmConceptosContables ent) {
        CmConceptoContable obj = new CmConceptoContable();
        obj.setId(ent.getIdConceptoContable());
        obj.setCodConcepto(ent.getCodConcepto());
        obj.setNumRadica(ent.getNumRadica());
        obj.setItem(ent.getItem());
        obj.setPorcentaje(ent.getPorcentaje());
        obj.setMaConceptoContable(castEntidadNegocio(ent.getIdMaConceptoContable()));
        return obj;
    }

    public static MaConceptoContable castEntidadNegocio(MaConceptosContables ent) {
        MaConceptoContable obj = new MaConceptoContable();
        obj.setId(ent.getIdConceptoContable());
        obj.setCodConceptoContable(ent.getCodConceptoContable());
        obj.setNomConceptoContable(ent.getNomConceptoContable());
        return obj;
    }

    public static List<CmRespuestaGlosa> castEntidadNegocio4(List<CmRespuestasGlosas> entList) {
        List<CmRespuestaGlosa> objList = new ArrayList<>();
        for (CmRespuestasGlosas ent : entList) {
            CmRespuestaGlosa obj = new CmRespuestaGlosa();
            obj.setId(ent.getIdRespuestasGlosas());
            obj.setNumRadicaGlosa(ent.getNumRadicaGlosa());
            obj.setNumRadica(ent.getNumRadica());
            obj.setValorRespuestaGlosa(ent.getValorRespuestaGlosa());
            obj.setValorAceptadoEpsRespuestaGlosa(ent.getValorAceptadoEpsRespuestaGlosa());
            obj.setValorAceptadoIpsRespuestaGlosa(ent.getValorAceptadoIpsRespuestaGlosa());
            obj.setFecCobroGlosa(ent.getFecCobroGlosa());
            obj.setFecRadicacionRespuestaGlosa(ent.getFecRadicacionRespuestaGlosa());
            obj.setFecProcesoRespuestaGlosa(ent.getFecProcesoRespuestaGlosa());
            obj.setFecContableRespuestaGlosa(ent.getFecContableRespuestaGlosa());
            obj.setDocumentoRespuestaGlosa(ent.getDocumentoRespuestaGlosa());
            obj.setEstadoRespuestaGlosa(ent.getEstadoRespuestaGlosa());
            obj.setObsRespuestaGlosa(ent.getObsRespuestaGlosa());
            List<CmRespuestaGlosaDetalle> cmRespuestaGlosaDetalles = castEntidadNegocio5(ent.getCmRespuestasGlosasDetallesList());
            cmRespuestaGlosaDetalles.sort(Comparator.comparing(CmRespuestaGlosaDetalle::getItem));
            obj.setCmRespuestasGlosasDetallesList(cmRespuestaGlosaDetalles);
            objList.add(obj);
        }
        return objList;
    }

    public static List<CmRespuestaGlosaDetalle> castEntidadNegocio5(List<CmRespuestasGlosasDetalles> entList) {
        List<CmRespuestaGlosaDetalle> objList = new ArrayList<>();
        for (CmRespuestasGlosasDetalles ent : entList) {
            CmRespuestaGlosaDetalle obj = new CmRespuestaGlosaDetalle();
            obj.setId(ent.getIdRespuestaGlosaDetalle());
            obj.setNumRadicaGlosa(ent.getNumRadicaGlosa());
            obj.setItemGlosa(ent.getItemGlosa());
            obj.setItem(ent.getItem());
            obj.setContratoAfil(ent.getContratoAfil());
            obj.setCodGrupo(ent.getCodGrupo());
            obj.setCodServicio(ent.getCodServicio());
            obj.setDescServicio(ent.getDescServicio());
            obj.setFecPrestacion(ent.getFecPrestacion());
            obj.setValorAceptadoEpsRespuestaGlosa(ent.getValorAceptadoEpsRespuestaGlosa());
            obj.setValorAceptadoIpsRespuestaGlosa(ent.getValorAceptadoIpsRespuestaGlosa());
            obj.setCantServicio(ent.getCantServicio());
            obj.setNumFactura(ent.getNumFactura());
            obj.setAutorizacionDetectadaSistema(ent.getAutorizacionDetectadaSistema());
            obj.setAutorizacionRegistrada(ent.getAutorizacionRegistrada());
            obj.setCrefi(ent.getCrefi());
            obj.setIdUsuario(ent.getIdUsuario());
            obj.setNomUsuario(ent.getNomUsuario());
            obj.setEstadoItem(ent.getEstadoItem());
            obj.setObsGlosaDetalle(ent.getObsGlosaDetalle());
            objList.add(obj);
        }
        return objList;
    }

}
