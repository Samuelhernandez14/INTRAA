/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.contratos;

import com.saviasaludeps.intrasavia.dominio.administracion.GnConfiguracionObj;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.CoContratoIps;
import com.saviasaludeps.intrasavia.dominio.historico.CoContratoIpsAnexo;
import com.saviasaludeps.intrasavia.dominio.historico.CoContratoIpsCobertura;
import com.saviasaludeps.intrasavia.dominio.historico.CoContratoIpsDetalle;
import com.saviasaludeps.intrasavia.dominio.historico.CoContratoIpsServicioHabilitado;
import com.saviasaludeps.intrasavia.dominio.historico.CoIpsObj;
import com.saviasaludeps.intrasavia.dominio.historico.CoIpsSede;
import com.saviasaludeps.intrasavia.dominio.historico.HistDescarga;
import com.saviasaludeps.intrasavia.dominio.historico.MaActividadeEconomica;
import com.saviasaludeps.intrasavia.dominio.historico.MaConceptoContable;
import com.saviasaludeps.intrasavia.dominio.historico.MaDepartamento;
import com.saviasaludeps.intrasavia.dominio.historico.MaManualTarifario;
import com.saviasaludeps.intrasavia.dominio.historico.MaMunicipio;
import com.saviasaludeps.intrasavia.dominio.historico.MaServicio;
import com.saviasaludeps.intrasavia.dominio.historico.MaServicioHabilitado;
import com.saviasaludeps.intrasavia.dominio.historico.MaTipoAnexo;
import com.saviasaludeps.intrasavia.dominio.historico.MaUsuarioSistema;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoContratosIps;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoContratosIpsAnexos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoContratosIpsCobertura;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoContratosIpsDetalle;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoContratosIpsServiciosHabilitados;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoIps;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoIpsSedes;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaActividadesEconomicas;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaConceptosContables;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaDepartamentos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaManualesTarifarios;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaMunicipios;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaServicios;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposAnexos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaUsuariosSistema;
import com.saviasaludeps.intrasavia.historico.ejb.servicios.autorizacion.AutorizacionServicio;
import static com.saviasaludeps.intrasavia.historico.ejb.servicios.centroregulador.CentroReguladorServicio.castEntidadNegocio;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.negocio.administracion.GnConfiguracionObjRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.HistDescargasRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import com.saviasaludeps.intrasavia.negocio.historico.ContratoIpsRemoto;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

/**
 *
 * @author Fabian Coronel
 */
@Stateless
@Remote(ContratoIpsRemoto.class)
@Local(ContratoIpsLocal.class)
public class ContratoIpsServicio extends GenericoServicio implements ContratoIpsLocal, ContratoIpsRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(c) FROM CoContratosIps c "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numContrato":
                            strQuery += "AND c.numContrato LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "modeloContratado":
                            strQuery += "AND c.modeloContratado LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "regimen":
                            strQuery += "AND c.regimen LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "nit":
                            strQuery += "AND c.nit LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "digitoVerificacion":
                            strQuery += "AND c.digitoVerificacion LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "sedeContratada":
                            strQuery += "AND c.sedeContratada LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "codHabilitacion":
                            strQuery += "AND c.codHabilitacion LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "tipoContrato":
                            strQuery += "AND c.tipoContrato LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "claseContrato":
                            strQuery += "AND c.claseContrato LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "tipoMinuta":
                            strQuery += "AND c.tipoMinuta LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "nivelComplejidadContrato":
                            strQuery += "AND c.nivelComplejidadContrato LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "estadoContrato":
                            strQuery += "AND c.estadoContrato LIKE '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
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
    public List<CoContratoIps> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<CoContratoIps> listResult = new ArrayList();
        try {
            String strQuery = "FROM CoContratosIps c "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numContrato":
                            strQuery += "AND c.numContrato LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "modeloContratado":
                            strQuery += "AND c.modeloContratado LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "regimen":
                            strQuery += "AND c.regimen LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "nit":
                            strQuery += "AND c.nit LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "digitoVerificacion":
                            strQuery += "AND c.digitoVerificacion LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "sedeContratada":
                            strQuery += "AND c.sedeContratada LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "codHabilitacion":
                            strQuery += "AND c.codHabilitacion LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "tipoContrato":
                            strQuery += "AND c.tipoContrato LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "claseContrato":
                            strQuery += "AND c.claseContrato LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "tipoMinuta":
                            strQuery += "AND c.tipoMinuta LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "nivelComplejidadContrato":
                            strQuery += "AND c.nivelComplejidadContrato LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "estadoContrato":
                            strQuery += "AND c.estadoContrato LIKE '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            if (paramConsulta.getOrden() != null) {
                strQuery += "ORDER BY  c." + paramConsulta.getOrden().replace("reConciliacionRecobro", "idReConciliacionRecobro") + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            }
            List<CoContratosIps> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (CoContratosIps coContratoIps : list) {
                coContratoIps.getCoContratosIpsServiciosHabilitadosList().toString();
                listResult.add(castEntidadNegocio(coContratoIps));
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

    public List<CoContratoIpsDetalle> consultarListaExtraccion(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<CoContratoIpsDetalle> listResult = new ArrayList();
        try {
            String strQuery = "FROM CoContratosIpsDetalle c "
                    + "WHERE 1 = 1 ";
            List<CoContratosIpsDetalle> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (CoContratosIpsDetalle coContratoIps : list) {
                listResult.add(castEntidadNegocio(coContratoIps));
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

    public static CoContratoIpsDetalle castEntidadNegocio(CoContratosIpsDetalle ent) {
        CoContratoIpsDetalle obj = new CoContratoIpsDetalle();
        obj.setId(ent.getIdContratoIpsDetalle());
        obj.setNumContrato(ent.getNumContrato());
        obj.setRegional(ent.getRegional());
        obj.setModeloContratado(ent.getModeloContratado());
        obj.setCodServicio(ent.getCodServicio());
        obj.setGrupoServicio(ent.getGrupoServicio());
        obj.setFecInicial(ent.getFecInicial());
        obj.setFecFinal(ent.getFecFinal());
        obj.setPeriodoTarifa(ent.getPeriodoTarifa());
        obj.setValorContratado(ent.getValorContratado());
        obj.setPorcVariacion(ent.getPorcVariacion());
        obj.setObsServicio(ent.getObsServicio());
        obj.setEstado(ent.getEstado());
        obj.setContratoIps(castEntidadNegocio(ent.getIdContratoIps()));
        obj.setManualTarifario(castEntidadNegocio(ent.getIdManualTarifario()));
        obj.setServicio(castEntidadNegocio(ent.getIdServicio()));
        return obj;
    }

    public static CoIpsSede castEntidadNegocio(CoIpsSedes ent) {
        CoIpsSede obj = new CoIpsSede();
        if (null != ent) {
            obj.setId(ent.getIdIpsSede());
            obj.setCodHabilitacionSede(ent.getCodHabilitacionSede());
            obj.setCodHabilitacionIps(ent.getCodHabilitacionIps());
            obj.setNomSede(ent.getNomSede());
            obj.setTipoPrestador(ent.getTipoPrestador());
            obj.setLocalidad(ent.getLocalidad());
//            obj.setMunicipio(castEntidadNegocio(ent.getIdMunicipio()));
            obj.setCodMunicipioSede(ent.getCodMunicipioSede());
            obj.setBarrioSede(ent.getBarrioSede());
            obj.setDireccionSede(ent.getDireccionSede());
            obj.setTelefonoSede(ent.getTelefonoSede());
            obj.setFaxSede(ent.getFaxSede());
            obj.setEmailSede(ent.getEmailSede());
            obj.setNumSede(ent.getNumSede());
            obj.setActividadEconomica(ent.getActividadEconomica());
            obj.setDirector(ent.getDirector());
            obj.setFecIncripcion(ent.getFecIncripcion());
            obj.setFecVencimiento(ent.getFecVencimiento());
            obj.setNumActo(ent.getNumActo());
            obj.setFechaActo(ent.getFechaActo());
            obj.setFecRenovacion(ent.getFecRenovacion());
            obj.setInterrupcionVoluntariaEmbarazo(ent.getInterrupcionVoluntariaEmbarazo());
            obj.setSedePrincipal(ent.getSedePrincipal());
            obj.setCodZonaGeografica(ent.getCodZonaGeografica());
            obj.setAutorizaSinContrato(ent.getAutorizaSinContrato());
            obj.setEstadoSedeIps(ent.getEstadoSedeIps());
            obj.setEmailAlterno1(ent.getEmailAlterno1());
            obj.setEmailAlterno2(ent.getEmailAlterno2());
            obj.setPrefijoFacturacionDian(ent.getPrefijoFacturacionDian());
            obj.setObsIpsSede(ent.getObsIpsSede());
        }
        return obj;
    }

    public static CoContratoIps castEntidadNegocio2(CoContratosIps ent) {
        CoContratoIps obj = new CoContratoIps();
        obj.setId(ent.getIdContratoIps());
        obj.setNumContrato(ent.getNumContrato());
        obj.setRegional(ent.getRegional());
        obj.setCodEps(ent.getCodEps());
        obj.setRegimen(ent.getRegimen());
        obj.setCodHabilitacion(ent.getCodHabilitacion());
        obj.setComplejidad(ent.getComplejidad());
        obj.setIpsPrimaria(ent.getIpsPrimaria());
        obj.setAplicaAuditoriaConcurrente(ent.getAplicaAuditoriaConcurrente());
        obj.setRecaudoCopago(ent.getRecaudoCopago());
        obj.setValEjecutado(ent.getValEjecutado());
        obj.setValAutorizado(ent.getValAutorizado());
        obj.setDiasLimitePago(ent.getDiasLimitePago());
        obj.setTipoAutorizacion(ent.getTipoAutorizacion());
        obj.setEstadoContrato(ent.getEstadoContrato());
        obj.setContratoLegalizado(ent.getContratoLegalizado());
        obj.setDescuentoCopagoFactura(ent.getDescuentoCopagoFactura());
        obj.setClaseContrato(ent.getClaseContrato());
        obj.setMecanismoVerificacion(ent.getMecanismoVerificacion());
        obj.setObjetoContractual(ent.getObjetoContractual());
        obj.setEstadoCaratulaContrato(ent.getEstadoCaratulaContrato());
        obj.setTipoMinuta(ent.getTipoMinuta());
        obj.setNivelAtencioninred(ent.getNivelAtencioninred());
        obj.setNivelComplejidadContrato(ent.getNivelComplejidadContrato());
        obj.setAplicaPortabilidad(ent.getAplicaPortabilidad());
        obj.setModeloContratado(ent.getModeloContratado());
        obj.setNit(ent.getNit());
        obj.setDigitoVerificacion(ent.getDigitoVerificacion());
        obj.setRazonSocial(ent.getRazonSocial());
        obj.setSedeContratada(ent.getSedeContratada());
        obj.setDireccionSede(ent.getDireccionSede());
        obj.setTelefonoSede(ent.getTelefonoSede());
        obj.setFaxSede(ent.getFaxSede());
        obj.setDireccionIps(ent.getDireccionIps());
        obj.setTelefonoIps(ent.getTelefonoIps());
        obj.setFaxIps(ent.getFaxIps());
        obj.setContacto(ent.getContacto());
        obj.setEmail(ent.getEmail());
        obj.setTipoIdentificacion(ent.getTipoIdentificacion());
        obj.setNumeroAdicion(ent.getNumeroAdicion());
        obj.setFecInicio(ent.getFecInicio());
        obj.setFecFinal(ent.getFecFinal());
        obj.setNumAfiliados(ent.getNumAfiliados());
        obj.setMonto(ent.getMonto());
        obj.setCuantia(ent.getCuantia());
        obj.setRegistroPresupuestal(ent.getRegistroPresupuestal());
        obj.setCertPresupuestal(ent.getCertPresupuestal());
        obj.setSupervisor(ent.getSupervisor());
        obj.setObservacion(ent.getObservacion());
        obj.setCuentaIps(ent.getCuentaIps());
        obj.setEntidadFinanciera(ent.getEntidadFinanciera());
        obj.setNumeroCta(ent.getNumeroCta());
        obj.setCuentaEps(ent.getCuentaEps());
        obj.setEntidadFinancieraEps(ent.getEntidadFinancieraEps());
        obj.setNumCtaEps(ent.getNumCtaEps());
        obj.setRepreLegalAdmin(ent.getRepreLegalAdmin());
        obj.setTipoDocRepreLegalAdmin(ent.getTipoDocRepreLegalAdmin());
        obj.setNumDocRepreLegalAdmin(ent.getNumDocRepreLegalAdmin());
        obj.setRepreLegalIps(ent.getRepreLegalIps());
        obj.setTipoDocRepreLegalIps(ent.getTipoDocRepreLegalIps());
        obj.setNumDocRepreLegalIps(ent.getNumDocRepreLegalIps());
        obj.setCargoRepreLegalEps(ent.getCargoRepreLegalEps());
        obj.setEmailResponsableEps(ent.getEmailResponsableEps());
        obj.setCargoRepreLegalIps(ent.getCargoRepreLegalIps());
        obj.setEmailResponsableIps(ent.getEmailResponsableIps());
        obj.setTipoContrato(ent.getTipoContrato());
        obj.setManualTarifario(ent.getManualTarifario());
        obj.setAplicaGlosaExtemporanea(ent.getAplicaGlosaExtemporanea());
        obj.setObsModelo(ent.getObsModelo());
        obj.setCoContratoIpsCoberturaList(castEntidadNegocio(ent.getCoContratosIpsCoberturaList()));
        obj.setIpsSede(castEntidadNegocio(ent.getIdIpsSede(), false));
        obj.setCoContratoIpsAnexoList(castEntidadNegocio3(ent.getCoContratosIpsAnexosList()));
        obj.setCoContratoIpsServicioHabilitadoList(castEntidadNegocio4(ent.getCoContratosIpsServiciosHabilitadosList()));
        return obj;
    }

    public static CoContratoIps castEntidadNegocio3(CoContratosIps ent) {
        CoContratoIps obj = new CoContratoIps();
        obj.setId(ent.getIdContratoIps());
        obj.setNumContrato(ent.getNumContrato());
        obj.setRegional(ent.getRegional());
        obj.setCodEps(ent.getCodEps());
        obj.setRegimen(ent.getRegimen());
        obj.setCodHabilitacion(ent.getCodHabilitacion());
        obj.setComplejidad(ent.getComplejidad());
        obj.setIpsPrimaria(ent.getIpsPrimaria());
        obj.setAplicaAuditoriaConcurrente(ent.getAplicaAuditoriaConcurrente());
        obj.setRecaudoCopago(ent.getRecaudoCopago());
        obj.setValEjecutado(ent.getValEjecutado());
        obj.setValAutorizado(ent.getValAutorizado());
        obj.setDiasLimitePago(ent.getDiasLimitePago());
        obj.setTipoAutorizacion(ent.getTipoAutorizacion());
        obj.setEstadoContrato(ent.getEstadoContrato());
        obj.setContratoLegalizado(ent.getContratoLegalizado());
        obj.setDescuentoCopagoFactura(ent.getDescuentoCopagoFactura());
        obj.setClaseContrato(ent.getClaseContrato());
        obj.setMecanismoVerificacion(ent.getMecanismoVerificacion());
        obj.setObjetoContractual(ent.getObjetoContractual());
        obj.setEstadoCaratulaContrato(ent.getEstadoCaratulaContrato());
        obj.setTipoMinuta(ent.getTipoMinuta());
        obj.setNivelAtencioninred(ent.getNivelAtencioninred());
        obj.setNivelComplejidadContrato(ent.getNivelComplejidadContrato());
        obj.setAplicaPortabilidad(ent.getAplicaPortabilidad());
        obj.setModeloContratado(ent.getModeloContratado());
        obj.setNit(ent.getNit());
        obj.setDigitoVerificacion(ent.getDigitoVerificacion());
        obj.setRazonSocial(ent.getRazonSocial());
        obj.setSedeContratada(ent.getSedeContratada());
        obj.setDireccionSede(ent.getDireccionSede());
        obj.setTelefonoSede(ent.getTelefonoSede());
        obj.setFaxSede(ent.getFaxSede());
        obj.setDireccionIps(ent.getDireccionIps());
        obj.setTelefonoIps(ent.getTelefonoIps());
        obj.setFaxIps(ent.getFaxIps());
        obj.setContacto(ent.getContacto());
        obj.setEmail(ent.getEmail());
        obj.setTipoIdentificacion(ent.getTipoIdentificacion());
        obj.setNumeroAdicion(ent.getNumeroAdicion());
        obj.setFecInicio(ent.getFecInicio());
        obj.setFecFinal(ent.getFecFinal());
        obj.setNumAfiliados(ent.getNumAfiliados());
        obj.setMonto(ent.getMonto());
        obj.setCuantia(ent.getCuantia());
        obj.setRegistroPresupuestal(ent.getRegistroPresupuestal());
        obj.setCertPresupuestal(ent.getCertPresupuestal());
        obj.setSupervisor(ent.getSupervisor());
        obj.setObservacion(ent.getObservacion());
        obj.setCuentaIps(ent.getCuentaIps());
        obj.setEntidadFinanciera(ent.getEntidadFinanciera());
        obj.setNumeroCta(ent.getNumeroCta());
        obj.setCuentaEps(ent.getCuentaEps());
        obj.setEntidadFinancieraEps(ent.getEntidadFinancieraEps());
        obj.setNumCtaEps(ent.getNumCtaEps());
        obj.setRepreLegalAdmin(ent.getRepreLegalAdmin());
        obj.setTipoDocRepreLegalAdmin(ent.getTipoDocRepreLegalAdmin());
        obj.setNumDocRepreLegalAdmin(ent.getNumDocRepreLegalAdmin());
        obj.setRepreLegalIps(ent.getRepreLegalIps());
        obj.setTipoDocRepreLegalIps(ent.getTipoDocRepreLegalIps());
        obj.setNumDocRepreLegalIps(ent.getNumDocRepreLegalIps());
        obj.setCargoRepreLegalEps(ent.getCargoRepreLegalEps());
        obj.setEmailResponsableEps(ent.getEmailResponsableEps());
        obj.setCargoRepreLegalIps(ent.getCargoRepreLegalIps());
        obj.setEmailResponsableIps(ent.getEmailResponsableIps());
        obj.setTipoContrato(ent.getTipoContrato());
        obj.setManualTarifario(ent.getManualTarifario());
        obj.setAplicaGlosaExtemporanea(ent.getAplicaGlosaExtemporanea());
        obj.setObsModelo(ent.getObsModelo());
        obj.setIpsSede(castEntidadNegocio(ent.getIdIpsSede(), false));
        obj.setCoContratosIpsDetalleList(castEntidadNegocio2(ent.getCoContratosIpsDetalleList()));
        return obj;
    }

    public static CoContratoIps castEntidadNegocio(CoContratosIps ent) {
        CoContratoIps obj = new CoContratoIps();
        obj.setId(ent.getIdContratoIps());
        obj.setNumContrato(ent.getNumContrato());
        obj.setRegional(ent.getRegional());
        obj.setCodEps(ent.getCodEps());
        obj.setRegimen(ent.getRegimen());
        obj.setCodHabilitacion(ent.getCodHabilitacion());
        obj.setComplejidad(ent.getComplejidad());
        obj.setIpsPrimaria(ent.getIpsPrimaria());
        obj.setAplicaAuditoriaConcurrente(ent.getAplicaAuditoriaConcurrente());
        obj.setRecaudoCopago(ent.getRecaudoCopago());
        obj.setValEjecutado(ent.getValEjecutado());
        obj.setValAutorizado(ent.getValAutorizado());
        obj.setDiasLimitePago(ent.getDiasLimitePago());
        obj.setTipoAutorizacion(ent.getTipoAutorizacion());
        obj.setEstadoContrato(ent.getEstadoContrato());
        obj.setContratoLegalizado(ent.getContratoLegalizado());
        obj.setDescuentoCopagoFactura(ent.getDescuentoCopagoFactura());
        obj.setClaseContrato(ent.getClaseContrato());
        obj.setMecanismoVerificacion(ent.getMecanismoVerificacion());
        obj.setObjetoContractual(ent.getObjetoContractual());
        obj.setEstadoCaratulaContrato(ent.getEstadoCaratulaContrato());
        obj.setTipoMinuta(ent.getTipoMinuta());
        obj.setNivelAtencioninred(ent.getNivelAtencioninred());
        obj.setNivelComplejidadContrato(ent.getNivelComplejidadContrato());
        obj.setAplicaPortabilidad(ent.getAplicaPortabilidad());
        obj.setModeloContratado(ent.getModeloContratado());
        obj.setNit(ent.getNit());
        obj.setDigitoVerificacion(ent.getDigitoVerificacion());
        obj.setRazonSocial(ent.getRazonSocial());
        obj.setSedeContratada(ent.getSedeContratada());
        obj.setDireccionSede(ent.getDireccionSede());
        obj.setTelefonoSede(ent.getTelefonoSede());
        obj.setFaxSede(ent.getFaxSede());
        obj.setDireccionIps(ent.getDireccionIps());
        obj.setTelefonoIps(ent.getTelefonoIps());
        obj.setFaxIps(ent.getFaxIps());
        obj.setContacto(ent.getContacto());
        obj.setEmail(ent.getEmail());
        obj.setTipoIdentificacion(ent.getTipoIdentificacion());
        obj.setNumeroAdicion(ent.getNumeroAdicion());
        obj.setFecInicio(ent.getFecInicio());
        obj.setFecFinal(ent.getFecFinal());
        obj.setNumAfiliados(ent.getNumAfiliados());
        obj.setMonto(ent.getMonto());
        obj.setCuantia(ent.getCuantia());
        obj.setRegistroPresupuestal(ent.getRegistroPresupuestal());
        obj.setCertPresupuestal(ent.getCertPresupuestal());
        obj.setSupervisor(ent.getSupervisor());
        obj.setObservacion(ent.getObservacion());
        obj.setCuentaIps(ent.getCuentaIps());
        obj.setEntidadFinanciera(ent.getEntidadFinanciera());
        obj.setNumeroCta(ent.getNumeroCta());
        obj.setCuentaEps(ent.getCuentaEps());
        obj.setEntidadFinancieraEps(ent.getEntidadFinancieraEps());
        obj.setNumCtaEps(ent.getNumCtaEps());
        obj.setRepreLegalAdmin(ent.getRepreLegalAdmin());
        obj.setTipoDocRepreLegalAdmin(ent.getTipoDocRepreLegalAdmin());
        obj.setNumDocRepreLegalAdmin(ent.getNumDocRepreLegalAdmin());
        obj.setRepreLegalIps(ent.getRepreLegalIps());
        obj.setTipoDocRepreLegalIps(ent.getTipoDocRepreLegalIps());
        obj.setNumDocRepreLegalIps(ent.getNumDocRepreLegalIps());
        obj.setCargoRepreLegalEps(ent.getCargoRepreLegalEps());
        obj.setEmailResponsableEps(ent.getEmailResponsableEps());
        obj.setCargoRepreLegalIps(ent.getCargoRepreLegalIps());
        obj.setEmailResponsableIps(ent.getEmailResponsableIps());
        obj.setTipoContrato(ent.getTipoContrato());
        obj.setManualTarifario(ent.getManualTarifario());
        obj.setAplicaGlosaExtemporanea(ent.getAplicaGlosaExtemporanea());
        obj.setObsModelo(ent.getObsModelo());
//        obj.setCoContratoIpsCoberturaList(castEntidadNegocio(ent.getCoContratosIpsCoberturaList()));
//        obj.setIpsSede(castEntidadNegocio(ent.getIdIpsSede()));
//        obj.setCoContratosIpsDetalleList(castEntidadNegocio2(ent.getCoContratosIpsDetalleList()));
//        obj.setCoContratoIpsAnexoList(castEntidadNegocio3(ent.getCoContratosIpsAnexosList()));
//        obj.setCoContratoIpsServicioHabilitadoList(castEntidadNegocio4(ent.getCoContratosIpsServiciosHabilitadosList()));
        return obj;
    }

    public static List<CoContratoIpsCobertura> castEntidadNegocio(List<CoContratosIpsCobertura> entList) {
        List<CoContratoIpsCobertura> objList = new ArrayList();
        for (CoContratosIpsCobertura ent : entList) {
            CoContratoIpsCobertura obj = new CoContratoIpsCobertura();
            obj.setId(ent.getIdContratoCobertura());
            obj.setNumContrato(ent.getNumContrato());
            obj.setNumAdicion(ent.getNumAdicion());
            obj.setRegional(ent.getRegional());
            obj.setMunicipio(castEntidadNegocio(ent.getIdMunicipio()));
            obj.setIpsSede(castEntidadNegocio(ent.getIdIpsSede()));
            obj.setCodMunicipio(ent.getCodMunicipio());
            obj.setModeloContrata(ent.getModeloContrata());
            obj.setFecInicio(ent.getFecInicio());
            obj.setFecFinal(ent.getFecFinal());
            obj.setCodHabilitacionSede(ent.getCodHabilitacionSede());
            objList.add(obj);
        }

        return objList;
    }

    public static CoIpsSede castEntidadNegocio(CoIpsSedes ent, boolean list) {
        CoIpsSede obj = new CoIpsSede();
        obj.setId(ent.getIdIpsSede());
        obj.setCodHabilitacionSede(ent.getCodHabilitacionSede());
        obj.setCodHabilitacionIps(ent.getCodHabilitacionIps());
        obj.setNomSede(ent.getNomSede());
        obj.setTipoPrestador(ent.getTipoPrestador());
        obj.setLocalidad(ent.getLocalidad());
        obj.setMunicipio(castEntidadNegocio(ent.getIdMunicipio()));
        obj.setCodMunicipioSede(ent.getCodMunicipioSede());
        obj.setBarrioSede(ent.getBarrioSede());
        obj.setDireccionSede(ent.getDireccionSede());
        obj.setTelefonoSede(ent.getTelefonoSede());
        obj.setFaxSede(ent.getFaxSede());
        obj.setEmailSede(ent.getEmailSede());
        obj.setNumSede(ent.getNumSede());
        obj.setActividadEconomica(ent.getActividadEconomica());
        obj.setDirector(ent.getDirector());
        obj.setFecIncripcion(ent.getFecIncripcion());
        obj.setFecVencimiento(ent.getFecVencimiento());
        obj.setNumActo(ent.getNumActo());
        obj.setFechaActo(ent.getFechaActo());
        obj.setFecRenovacion(ent.getFecRenovacion());
        obj.setInterrupcionVoluntariaEmbarazo(ent.getInterrupcionVoluntariaEmbarazo());
        obj.setSedePrincipal(ent.getSedePrincipal());
        obj.setCodZonaGeografica(ent.getCodZonaGeografica());
        obj.setAutorizaSinContrato(ent.getAutorizaSinContrato());
        obj.setEstadoSedeIps(ent.getEstadoSedeIps());
        obj.setEmailAlterno1(ent.getEmailAlterno1());
        obj.setEmailAlterno2(ent.getEmailAlterno2());
        obj.setPrefijoFacturacionDian(ent.getPrefijoFacturacionDian());
        obj.setObsIpsSede(ent.getObsIpsSede());
        obj.setIdIps(castEntidadNegocio(ent.getIdIps(), list));
        return obj;
    }

    public static CoIpsObj castEntidadNegocio(CoIps ent, boolean list) {
        CoIpsObj obj = new CoIpsObj();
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
        if (!list) {
            obj.setCoIpsSedesList(castEntidadNegocio5(ent.getCoIpsSedesList()));
        }

        return obj;
    }

    public static MaActividadeEconomica castEntidadNegocio(MaActividadesEconomicas ent) {
        MaActividadeEconomica obj = new MaActividadeEconomica();
        obj.setId(ent.getIdActividadEconomica());
        obj.setCodActividadEconomica(ent.getCodActividadEconomica());
        obj.setNomActividadEconomica(ent.getNomActividadEconomica());
//        obj.setCoIpsList(ent.getCoIpsList());
        return obj;
    }

    public static MaMunicipio castEntidadNegocio(MaMunicipios ent) {
        MaMunicipio obj = new MaMunicipio();
        obj.setId(ent.getIdMunicipio());
        obj.setCodMunicipio(ent.getCodMunicipio());
        obj.setNomMunicipio(ent.getNomMunicipio());
        obj.setDescRegion(ent.getDescRegion());
        obj.setCodDepartamento(ent.getCodDepartamento());
        obj.setDepartamento(castEntidadNegocio(ent.getIdDepartamento()));
        return obj;
    }

    public static List<CoIpsSede> castEntidadNegocio5(List<CoIpsSedes> entList) {
        List<CoIpsSede> objList = new ArrayList();
        for (CoIpsSedes ent : entList) {
            objList.add(castEntidadNegocio(ent, true));
        }
        return objList;
    }

    public static MaDepartamento castEntidadNegocio(MaDepartamentos ent) {
        MaDepartamento obj = new MaDepartamento();
        obj.setId(ent.getIdDepartamento());
        obj.setCodDepartamento(ent.getCodDepartamento());
        obj.setNomDepartamento(ent.getNomDepartamento());
        return obj;
    }

    public static List<CoContratoIpsDetalle> castEntidadNegocio2(List<CoContratosIpsDetalle> entList) {
        List<CoContratoIpsDetalle> objList = new ArrayList();
        for (CoContratosIpsDetalle ent : entList) {
            CoContratoIpsDetalle obj = new CoContratoIpsDetalle();
            obj.setId(ent.getIdContratoIpsDetalle());
            obj.setNumContrato(ent.getNumContrato());
            obj.setRegional(ent.getRegional());
            obj.setModeloContratado(ent.getModeloContratado());
            obj.setCodServicio(ent.getCodServicio());
            if (ent.getGrupoServicio().equals("MANUAL MEDICAMENTOS")) {
                obj.setGrupoServicio("Medicamentos");
            } else {
                obj.setGrupoServicio("Procedimientos");
            }
            obj.setFecInicial(ent.getFecInicial());
            obj.setFecFinal(ent.getFecFinal());
            obj.setPeriodoTarifa(ent.getPeriodoTarifa());
            obj.setValorBase( ent.getValorBase() );
            obj.setValorContratado(ent.getValorContratado());
            obj.setPorcVariacion(ent.getPorcVariacion());
            obj.setObsServicio(ent.getObsServicio());
            obj.setEstado(ent.getEstado());
            try {
                Long res = ent.getValorContratado() * ent.getPorcVariacion().longValue() ;
                res = res != 0 ? res / 100 : res;
                obj.setValorTotal(ent.getValorContratado() + res);
            } catch (Exception e) {
                obj.setValorTotal(new Long(0));
            }
            obj.setManualTarifario(castEntidadNegocio(ent.getIdManualTarifario()));
            if (ent.getIdServicio() != null) {
                obj.setServicio(castEntidadNegocio(ent.getIdServicio()));
            }
            objList.add(obj);
        }

        return objList;
    }

    public static MaManualTarifario castEntidadNegocio(MaManualesTarifarios ent) {
        MaManualTarifario obj = new MaManualTarifario();
        obj.setId(ent.getIdManualTarifario());
        obj.setNomManualTarifario(ent.getNomManualTarifario());
        return obj;
    }

    public static MaServicio castEntidadNegocio(MaServicios ent) {
        MaServicio obj = new MaServicio();
        if (ent != null) {
            obj.setId(ent.getIdServicio());
            obj.setCodServicio(ent.getCodServicio());
            obj.setCodGrupo(ent.getCodGrupo());
            obj.setNomServicio(ent.getNomServicio());
            obj.setAbreviatura(ent.getAbreviatura());
            obj.setCodEntidad(ent.getCodEntidad());
            obj.setClasificacionContable(ent.getClasificacionContable());
            obj.setAplicaEspecialidad(ent.getAplicaEspecialidad());
            obj.setCodEntidadSinPuntos(ent.getCodEntidadSinPuntos());
            obj.setComplejidad(ent.getComplejidad());
            obj.setRegistroSanitario(ent.getRegistroSanitario());
            obj.setTipoServicio(ent.getTipoServicio());
            obj.setEstadoServicio(ent.getEstadoServicio());
            obj.setCum(ent.getCum());
            obj.setObsServicio(ent.getObsServicio());
            obj.setFormulaMagistral(ent.getFormulaMagistral());
            obj.setVitalDisponible(ent.getVitalDisponible());
            obj.setDescTecnologia(ent.getDescTecnologia());
            obj.setIdConceptoContableEvento(castEntidadNegocio(ent.getIdConceptoContableEvento()));
            obj.setIdConceptoContableCapita(castEntidadNegocio(ent.getIdConceptoContableCapita()));
        }
        return obj;
    }

    public static MaConceptoContable castEntidadNegocio(MaConceptosContables ent) {
        MaConceptoContable obj = new MaConceptoContable();
        obj.setId(ent.getIdConceptoContable());
        obj.setCodConceptoContable(ent.getCodConceptoContable());
        obj.setNomConceptoContable(ent.getNomConceptoContable());
        return obj;
    }

    public static List<CoContratoIpsAnexo> castEntidadNegocio3(List<CoContratosIpsAnexos> entList) {
        List<CoContratoIpsAnexo> objList = new ArrayList();
        for (CoContratosIpsAnexos ent : entList) {
            CoContratoIpsAnexo obj = new CoContratoIpsAnexo();
            obj.setId(ent.getIdCoAnexos());
            obj.setNumContrato(ent.getNumContrato());
            obj.setRutAnexo(ent.getRutAnexo());
            obj.setNomAnexo(ent.getNomAnexo());
            obj.setFecAnexo(ent.getFecAnexo());
            obj.setObsAnexo(ent.getObsAnexo());
            //obj.setContratoIps(ent.getIdContratoIps());
            obj.setTipoAnexo(castEntidadNegocio(ent.getIdTipoAnexo()));
            obj.setUsuarioSistema(castEntidadNegocio(ent.getIdUsuarioSistema()));
            objList.add(obj);
        }
        return objList;
    }

    public static MaTipoAnexo castEntidadNegocio(MaTiposAnexos ent) {
        MaTipoAnexo obj = new MaTipoAnexo();
        obj.setId(ent.getIdTipoAnexo());
        obj.setCodTipoAnexo(ent.getCodTipoAnexo());
        obj.setNomTipoAnexo(ent.getNomTipoAnexo());
        obj.setAltTipoAnexo(ent.getAltTipoAnexo());
        return obj;
    }

    public static MaUsuarioSistema castEntidadNegocio(MaUsuariosSistema ent) {
        MaUsuarioSistema obj = new MaUsuarioSistema();
        obj.setId(ent.getIdUsuarioSistema());
        obj.setCodUsuarioSistema(ent.getCodUsuarioSistema());
        obj.setNomUsuarioSistema(ent.getNomUsuarioSistema());
        return obj;
    }

    public static List<CoContratoIpsServicioHabilitado> castEntidadNegocio4(List<CoContratosIpsServiciosHabilitados> entList) {

        List<CoContratoIpsServicioHabilitado> objlist = new ArrayList();
        for (CoContratosIpsServiciosHabilitados ent : entList) {
            //if (ent.getIdMaServicioHabilitado() != null) {
                CoContratoIpsServicioHabilitado obj = new CoContratoIpsServicioHabilitado();
                obj.setId(ent.getIdServiciosHabilitados());
                obj.setCodServicio(ent.getCodServicio());
                obj.setServHabilitadoContratado(ent.getServHabilitadoContratado());
                obj.setNumContrato(ent.getNumContrato());
                obj.setRegional(ent.getRegional());
                obj.setModeloContratado(ent.getModeloContratado());
                obj.setComplejidad(ent.getComplejidad());
                //Codigo comentado por desarrollador de contrato desde 2019.
//                obj.setIdMaServicioHabilitado(new MaServicioHabilitado(ent.getIdMaServicioHabilitado().getIdServicioHabilitado(), ent.getIdMaServicioHabilitado().getNomServicioHabilitado()));
                objlist.add(obj);
            /*
            } else {
                System.out.println("error");
             }
             */
        }
        return objlist;
    }

    @Override
    public CoContratoIps consultar(int id) throws java.lang.Exception {
        CoContratoIps objRes = null;
        try {
            objRes = castEntidadNegocio2((CoContratosIps) getEntityManager().find(CoContratosIps.class, id));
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
    public CoContratoIps consultarDetalle(int id) throws java.lang.Exception {
        CoContratoIps objRes = null;
        try {
            objRes = castEntidadNegocio3((CoContratosIps) getEntityManager().find(CoContratosIps.class, id));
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
    public int insertar(CoContratoIps obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void actualizar(CoContratoIps obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public CoContratoIps eliminar(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<CoContratoIps> consultarTodos(int empresaId) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void extracion(ParamConsulta paramConsulta) throws java.lang.Exception {
        MiThread miThread = new MiThread(paramConsulta);
    }

    public class MiThread extends Thread {

        private ParamConsulta paramConsulta;
        private Thread hilo;

        public MiThread(ParamConsulta paramConsulta) {
            this.paramConsulta = paramConsulta;
            hilo = new Thread(this);
            hilo.setName("hiloPing-" + paramConsulta.getUsuarioId()); // Puedes hacer un 'Profile' por ejemplo con NetBeans y ver como se comporto tu hilo.
            hilo.start();
        }

        public void run() {
            try {
                extracionRun(this.paramConsulta);
            } catch (java.lang.Exception ex) {
                Logger.getLogger(AutorizacionServicio.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    private HistDescargasRemoto getHistDescargasRemoto() throws Exception {
        return (HistDescargasRemoto) RemotoEJB.getEJBRemoto("HistDescargasServicio", HistDescargasRemoto.class.getName());
    }

    private GnConfiguracionObjRemoto getGnConfiguracionObjRemoto() throws Exception {
        return (GnConfiguracionObjRemoto) RemotoEJB.getEJBRemoto("ConfiguracionServicio", GnConfiguracionObjRemoto.class.getName());
    }

    public void extracionRun(ParamConsulta paramConsulta) throws java.lang.Exception {
        int segmento = 2000;
        HistDescarga histDescarga = (HistDescarga) paramConsulta.getParametroConsulta4();
        int cantidad = histDescarga.getResgistrosTotal();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String nombre = "Contratos" + sdf.format(new Date()) + "_.xls";
        GnConfiguracionObj configuracionObj = getGnConfiguracionObjRemoto().consultar(GnConfiguracionObj.RUTA_HISTORICO);
        String ruta = configuracionObj.getValor();
        boolean finalizo = true;
        try {
            paramConsulta.setCantidadRegistros(cantidad);
            int ciclos = cantidad / segmento;
            Workbook wb = new HSSFWorkbook();
            Cell dataNumeroContrato;
            Cell dataModelo;
            Cell dataTipoServicio;
            Cell dataCodigoServicio;
            Cell dataNombreServicio;
            Cell dataValorBase;
            Cell dataPorcentajeVariacion;
            Cell dataValorContratado;
            Cell dataObservacionServicio;
            Cell dataEstadoServicio;
            for (int i = 0; i <= ciclos; i++) {
                paramConsulta.setPrimerRegistro(segmento * i);
                paramConsulta.setRegistrosPagina(segmento);
                List<CoContratoIpsDetalle> contratoIpsDetalles = consultarListaExtraccion(paramConsulta);
                int page = i + 1;
                int row = 1;
                Sheet informeSheet = wb.createSheet("Pagina " + page);
                Row headerRow = informeSheet.createRow(0);
                dataNumeroContrato = headerRow.createCell(0);
                dataNumeroContrato.setCellValue("Número contrato");
                dataModelo = headerRow.createCell(1);
                dataModelo.setCellValue("Modelo");
                dataTipoServicio = headerRow.createCell(2);
                dataTipoServicio.setCellValue("Tipo servicio");
                dataCodigoServicio = headerRow.createCell(3);
                dataCodigoServicio.setCellValue("Código servicio");
                dataNombreServicio = headerRow.createCell(4);
                dataNombreServicio.setCellValue("Nombre servicio");
                dataValorBase = headerRow.createCell(5);
                dataValorBase.setCellValue("Valor base");
                dataPorcentajeVariacion = headerRow.createCell(6);
                dataPorcentajeVariacion.setCellValue("Porcentaje variación");
                dataValorContratado = headerRow.createCell(7);
                dataValorContratado.setCellValue("Valor contratado");
                dataObservacionServicio = headerRow.createCell(8);
                dataObservacionServicio.setCellValue("Observación servicio");
                dataEstadoServicio = headerRow.createCell(9);
                dataEstadoServicio.setCellValue("Estado servicio");

                for (CoContratoIpsDetalle contratoIpsDetalle : contratoIpsDetalles) {
                    Row dataRow = informeSheet.createRow(row);
                    dataNumeroContrato = dataRow.createCell(0);
                    dataNumeroContrato.setCellValue(contratoIpsDetalle.getNumContrato());
                    dataModelo = dataRow.createCell(1);
                    dataModelo.setCellValue(contratoIpsDetalle.getModeloContratado());
                    dataTipoServicio = dataRow.createCell(2);
                    dataTipoServicio.setCellValue(contratoIpsDetalle.getGrupoServicio());
                    dataCodigoServicio = dataRow.createCell(3);
                    dataCodigoServicio.setCellValue(contratoIpsDetalle.getCodServicio());
                    dataNombreServicio = dataRow.createCell(4);
                    dataNombreServicio.setCellValue(contratoIpsDetalle.getServicio().getNomServicio());
                    dataValorBase = dataRow.createCell(5);
                    dataValorBase.setCellValue(contratoIpsDetalle.getValorContratado());
                    dataPorcentajeVariacion = dataRow.createCell(6);
                    dataPorcentajeVariacion.setCellValue(contratoIpsDetalle.getPorcVariacion().toString());
                    dataValorContratado = dataRow.createCell(7);
                    dataValorContratado.setCellValue(contratoIpsDetalle.getValorTotal() != null? contratoIpsDetalle.getValorTotal().toString() : "" );
                    dataObservacionServicio = dataRow.createCell(8);
                    dataObservacionServicio.setCellValue(contratoIpsDetalle.getObsServicio());
                    dataEstadoServicio = dataRow.createCell(9);
                    dataEstadoServicio.setCellValue(contratoIpsDetalle.getEstado());

                    row++;
                }
                if (getHistDescargasRemoto().consultar(histDescarga.getId()).getEstado() == 3) {
                    finalizo = false;
                    break;
                }
                histDescarga.setRegistrosProceso(page * segmento);
                getHistDescargasRemoto().actualizar(histDescarga);
            }
            if (finalizo) {
                FileOutputStream fileOut = new FileOutputStream(ruta + nombre);
                wb.write(fileOut);
                fileOut.close();
            }
        } catch (Exception e) {
            finalizo = false;
            histDescarga.setMensaje(e.getMessage());
            histDescarga.setEstado(2);
            getHistDescargasRemoto().actualizar(histDescarga);
        } finally {
            if (finalizo) {
                histDescarga.setEstado(0);
                histDescarga.setRuta(ruta);
                histDescarga.setNombre(nombre);
                histDescarga.setRegistrosProceso(cantidad);
                StringBuilder filtros = new StringBuilder("");
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    filtros.append(e.getKey() + ":" + e.getValue() + "|");
                }
                histDescarga.setFiltros(filtros.toString());
                getHistDescargasRemoto().actualizar(histDescarga);
            }
        }
    }

}
