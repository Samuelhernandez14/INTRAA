/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class CoContratoIps extends Auditoria{

    private Integer id;
    private String numContrato;
    private String regional;
    private String codEps;
    private String regimen;
    private String codHabilitacion;
    private String complejidad;
    private String ipsPrimaria;
    private String aplicaAuditoriaConcurrente;
    private String recaudoCopago;
    private BigDecimal valEjecutado;
    private BigDecimal valAutorizado;
    private Integer diasLimitePago;
    private String tipoAutorizacion;
    private String estadoContrato;
    private String contratoLegalizado;
    private String descuentoCopagoFactura;
    private String claseContrato;
    private String mecanismoVerificacion;
    private String objetoContractual;
    private String estadoCaratulaContrato;
    private String tipoMinuta;
    private String nivelAtencioninred;
    private String nivelComplejidadContrato;
    private String aplicaPortabilidad;
    private Integer modeloContratado;
    private String nit;
    private String digitoVerificacion;
    private String razonSocial;
    private String sedeContratada;
    private String direccionSede;
    private String telefonoSede;
    private String faxSede;
    private String direccionIps;
    private String telefonoIps;
    private String faxIps;
    private String contacto;
    private String email;
    private String tipoIdentificacion;
    private Integer numeroAdicion;
    private Date fecInicio;
    private Date fecFinal;
    private Long numAfiliados;
    private BigDecimal monto;
    private String cuantia;
    private String registroPresupuestal;
    private String certPresupuestal;
    private String supervisor;
    private String observacion;
    private String cuentaIps;
    private String entidadFinanciera;
    private String numeroCta;
    private String cuentaEps;
    private String entidadFinancieraEps;
    private String numCtaEps;
    private String repreLegalAdmin;
    private String tipoDocRepreLegalAdmin;
    private String numDocRepreLegalAdmin;
    private String repreLegalIps;
    private String tipoDocRepreLegalIps;
    private String numDocRepreLegalIps;
    private String cargoRepreLegalEps;
    private String emailResponsableEps;
    private String cargoRepreLegalIps;
    private String emailResponsableIps;
    private String tipoContrato;
    private String manualTarifario;
    private String aplicaGlosaExtemporanea;
    private String obsModelo;
    private List<CoContratoIpsCobertura> coContratoIpsCoberturaList;
    private CoIpsSede idIpsSede;
    private List<CoContratoIpsDetalle> coContratosIpsDetalleList;
    private List<CoContratoIpsAnexo> coContratoIpsAnexoList;
    private List<CoContratoIpsServicioHabilitado> coContratoIpsServicioHabilitadoList;

    public CoContratoIps() {
    }

    public CoContratoIps(Integer id) {
        this.id = id;
    }
    
    public CoContratoIps(Integer id, String numContrato, String regional, String codEps, String regimen, String codHabilitacion, String complejidad, String ipsPrimaria, String aplicaAuditoriaConcurrente, String recaudoCopago, BigDecimal valEjecutado, BigDecimal valAutorizado, Integer diasLimitePago, String tipoAutorizacion, String estadoContrato, String contratoLegalizado, String descuentoCopagoFactura, String claseContrato, String mecanismoVerificacion, String objetoContractual, String estadoCaratulaContrato, String tipoMinuta, String nivelAtencioninred, String nivelComplejidadContrato, String aplicaPortabilidad, Integer modeloContratado, String nit, String digitoVerificacion, String razonSocial, String sedeContratada, String direccionSede, String telefonoSede, String faxSede, String direccionIps, String telefonoIps, String faxIps, String contacto, String email, String tipoIdentificacion, Integer numeroAdicion, Date fecInicio, Date fecFinal, Long numAfiliados, BigDecimal monto, String cuantia, String registroPresupuestal, String certPresupuestal, String supervisor, String observacion, String cuentaIps, String entidadFinanciera, String numeroCta, String cuentaEps, String entidadFinancieraEps, String numCtaEps, String repreLegalAdmin, String tipoDocRepreLegalAdmin, String numDocRepreLegalAdmin, String repreLegalIps, String tipoDocRepreLegalIps, String numDocRepreLegalIps, String cargoRepreLegalEps, String emailResponsableEps, String cargoRepreLegalIps, String emailResponsableIps, String tipoContrato, String manualTarifario, String aplicaGlosaExtemporanea, String obsModelo, List<CoContratoIpsCobertura> coContratoIpsCoberturaList, CoIpsSede idIpsSede) {
        this.id = id;
        this.numContrato = numContrato;
        this.regional = regional;
        this.codEps = codEps;
        this.regimen = regimen;
        this.codHabilitacion = codHabilitacion;
        this.complejidad = complejidad;
        this.ipsPrimaria = ipsPrimaria;
        this.aplicaAuditoriaConcurrente = aplicaAuditoriaConcurrente;
        this.recaudoCopago = recaudoCopago;
        this.valEjecutado = valEjecutado;
        this.valAutorizado = valAutorizado;
        this.diasLimitePago = diasLimitePago;
        this.tipoAutorizacion = tipoAutorizacion;
        this.estadoContrato = estadoContrato;
        this.contratoLegalizado = contratoLegalizado;
        this.descuentoCopagoFactura = descuentoCopagoFactura;
        this.claseContrato = claseContrato;
        this.mecanismoVerificacion = mecanismoVerificacion;
        this.objetoContractual = objetoContractual;
        this.estadoCaratulaContrato = estadoCaratulaContrato;
        this.tipoMinuta = tipoMinuta;
        this.nivelAtencioninred = nivelAtencioninred;
        this.nivelComplejidadContrato = nivelComplejidadContrato;
        this.aplicaPortabilidad = aplicaPortabilidad;
        this.modeloContratado = modeloContratado;
        this.nit = nit;
        this.digitoVerificacion = digitoVerificacion;
        this.razonSocial = razonSocial;
        this.sedeContratada = sedeContratada;
        this.direccionSede = direccionSede;
        this.telefonoSede = telefonoSede;
        this.faxSede = faxSede;
        this.direccionIps = direccionIps;
        this.telefonoIps = telefonoIps;
        this.faxIps = faxIps;
        this.contacto = contacto;
        this.email = email;
        this.tipoIdentificacion = tipoIdentificacion;
        this.numeroAdicion = numeroAdicion;
        this.fecInicio = fecInicio;
        this.fecFinal = fecFinal;
        this.numAfiliados = numAfiliados;
        this.monto = monto;
        this.cuantia = cuantia;
        this.registroPresupuestal = registroPresupuestal;
        this.certPresupuestal = certPresupuestal;
        this.supervisor = supervisor;
        this.observacion = observacion;
        this.cuentaIps = cuentaIps;
        this.entidadFinanciera = entidadFinanciera;
        this.numeroCta = numeroCta;
        this.cuentaEps = cuentaEps;
        this.entidadFinancieraEps = entidadFinancieraEps;
        this.numCtaEps = numCtaEps;
        this.repreLegalAdmin = repreLegalAdmin;
        this.tipoDocRepreLegalAdmin = tipoDocRepreLegalAdmin;
        this.numDocRepreLegalAdmin = numDocRepreLegalAdmin;
        this.repreLegalIps = repreLegalIps;
        this.tipoDocRepreLegalIps = tipoDocRepreLegalIps;
        this.numDocRepreLegalIps = numDocRepreLegalIps;
        this.cargoRepreLegalEps = cargoRepreLegalEps;
        this.emailResponsableEps = emailResponsableEps;
        this.cargoRepreLegalIps = cargoRepreLegalIps;
        this.emailResponsableIps = emailResponsableIps;
        this.tipoContrato = tipoContrato;
        this.manualTarifario = manualTarifario;
        this.aplicaGlosaExtemporanea = aplicaGlosaExtemporanea;
        this.obsModelo = obsModelo;
        this.coContratoIpsCoberturaList = coContratoIpsCoberturaList;
        this.idIpsSede = idIpsSede;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(String numContrato) {
        this.numContrato = numContrato;
    }

    public String getRegional() {
        return regional;
    }

    public void setRegional(String regional) {
        this.regional = regional;
    }

    public String getCodEps() {
        return codEps;
    }

    public void setCodEps(String codEps) {
        this.codEps = codEps;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public String getCodHabilitacion() {
        return codHabilitacion;
    }

    public void setCodHabilitacion(String codHabilitacion) {
        this.codHabilitacion = codHabilitacion;
    }

    public String getComplejidad() {
        return complejidad;
    }

    public void setComplejidad(String complejidad) {
        this.complejidad = complejidad;
    }

    public String getIpsPrimaria() {
        return ipsPrimaria;
    }

    public void setIpsPrimaria(String ipsPrimaria) {
        this.ipsPrimaria = ipsPrimaria;
    }

    public String getAplicaAuditoriaConcurrente() {
        return aplicaAuditoriaConcurrente;
    }

    public void setAplicaAuditoriaConcurrente(String aplicaAuditoriaConcurrente) {
        this.aplicaAuditoriaConcurrente = aplicaAuditoriaConcurrente;
    }

    public String getRecaudoCopago() {
        return recaudoCopago;
    }

    public void setRecaudoCopago(String recaudoCopago) {
        this.recaudoCopago = recaudoCopago;
    }

    public BigDecimal getValEjecutado() {
        return valEjecutado;
    }

    public void setValEjecutado(BigDecimal valEjecutado) {
        this.valEjecutado = valEjecutado;
    }

    public BigDecimal getValAutorizado() {
        return valAutorizado;
    }

    public void setValAutorizado(BigDecimal valAutorizado) {
        this.valAutorizado = valAutorizado;
    }

    public Integer getDiasLimitePago() {
        return diasLimitePago;
    }

    public void setDiasLimitePago(Integer diasLimitePago) {
        this.diasLimitePago = diasLimitePago;
    }

    public String getTipoAutorizacion() {
        return tipoAutorizacion;
    }

    public void setTipoAutorizacion(String tipoAutorizacion) {
        this.tipoAutorizacion = tipoAutorizacion;
    }

    public String getEstadoContrato() {
        return estadoContrato;
    }

    public void setEstadoContrato(String estadoContrato) {
        this.estadoContrato = estadoContrato;
    }

    public String getContratoLegalizado() {
        return contratoLegalizado;
    }

    public void setContratoLegalizado(String contratoLegalizado) {
        this.contratoLegalizado = contratoLegalizado;
    }

    public String getDescuentoCopagoFactura() {
        return descuentoCopagoFactura;
    }

    public void setDescuentoCopagoFactura(String descuentoCopagoFactura) {
        this.descuentoCopagoFactura = descuentoCopagoFactura;
    }

    public String getClaseContrato() {
        return claseContrato;
    }

    public void setClaseContrato(String claseContrato) {
        this.claseContrato = claseContrato;
    }

    public String getMecanismoVerificacion() {
        return mecanismoVerificacion;
    }

    public void setMecanismoVerificacion(String mecanismoVerificacion) {
        this.mecanismoVerificacion = mecanismoVerificacion;
    }

    public String getObjetoContractual() {
        return objetoContractual;
    }

    public void setObjetoContractual(String objetoContractual) {
        this.objetoContractual = objetoContractual;
    }

    public String getEstadoCaratulaContrato() {
        return estadoCaratulaContrato;
    }

    public void setEstadoCaratulaContrato(String estadoCaratulaContrato) {
        this.estadoCaratulaContrato = estadoCaratulaContrato;
    }

    public String getTipoMinuta() {
        return tipoMinuta;
    }

    public void setTipoMinuta(String tipoMinuta) {
        this.tipoMinuta = tipoMinuta;
    }

    public String getNivelAtencioninred() {
        return nivelAtencioninred;
    }

    public void setNivelAtencioninred(String nivelAtencioninred) {
        this.nivelAtencioninred = nivelAtencioninred;
    }

    public String getNivelComplejidadContrato() {
        return nivelComplejidadContrato;
    }

    public void setNivelComplejidadContrato(String nivelComplejidadContrato) {
        this.nivelComplejidadContrato = nivelComplejidadContrato;
    }

    public String getAplicaPortabilidad() {
        return aplicaPortabilidad;
    }

    public void setAplicaPortabilidad(String aplicaPortabilidad) {
        this.aplicaPortabilidad = aplicaPortabilidad;
    }

    public Integer getModeloContratado() {
        return modeloContratado;
    }

    public void setModeloContratado(Integer modeloContratado) {
        this.modeloContratado = modeloContratado;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getDigitoVerificacion() {
        return digitoVerificacion;
    }

    public void setDigitoVerificacion(String digitoVerificacion) {
        this.digitoVerificacion = digitoVerificacion;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getSedeContratada() {
        return sedeContratada;
    }

    public void setSedeContratada(String sedeContratada) {
        this.sedeContratada = sedeContratada;
    }

    public String getDireccionSede() {
        return direccionSede;
    }

    public void setDireccionSede(String direccionSede) {
        this.direccionSede = direccionSede;
    }

    public String getTelefonoSede() {
        return telefonoSede;
    }

    public void setTelefonoSede(String telefonoSede) {
        this.telefonoSede = telefonoSede;
    }

    public String getFaxSede() {
        return faxSede;
    }

    public void setFaxSede(String faxSede) {
        this.faxSede = faxSede;
    }

    public String getDireccionIps() {
        return direccionIps;
    }

    public void setDireccionIps(String direccionIps) {
        this.direccionIps = direccionIps;
    }

    public String getTelefonoIps() {
        return telefonoIps;
    }

    public void setTelefonoIps(String telefonoIps) {
        this.telefonoIps = telefonoIps;
    }

    public String getFaxIps() {
        return faxIps;
    }

    public void setFaxIps(String faxIps) {
        this.faxIps = faxIps;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public Integer getNumeroAdicion() {
        return numeroAdicion;
    }

    public void setNumeroAdicion(Integer numeroAdicion) {
        this.numeroAdicion = numeroAdicion;
    }

    public Date getFecInicio() {
        return fecInicio;
    }

    public void setFecInicio(Date fecInicio) {
        this.fecInicio = fecInicio;
    }

    public Date getFecFinal() {
        return fecFinal;
    }

    public void setFecFinal(Date fecFinal) {
        this.fecFinal = fecFinal;
    }

    public Long getNumAfiliados() {
        return numAfiliados;
    }

    public void setNumAfiliados(Long numAfiliados) {
        this.numAfiliados = numAfiliados;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getCuantia() {
        return cuantia;
    }

    public void setCuantia(String cuantia) {
        this.cuantia = cuantia;
    }

    public String getRegistroPresupuestal() {
        return registroPresupuestal;
    }

    public void setRegistroPresupuestal(String registroPresupuestal) {
        this.registroPresupuestal = registroPresupuestal;
    }

    public String getCertPresupuestal() {
        return certPresupuestal;
    }

    public void setCertPresupuestal(String certPresupuestal) {
        this.certPresupuestal = certPresupuestal;
    }

    public String getSupervisor() {
        return supervisor;
    }

    public void setSupervisor(String supervisor) {
        this.supervisor = supervisor;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getCuentaIps() {
        return cuentaIps;
    }

    public void setCuentaIps(String cuentaIps) {
        this.cuentaIps = cuentaIps;
    }

    public String getEntidadFinanciera() {
        return entidadFinanciera;
    }

    public void setEntidadFinanciera(String entidadFinanciera) {
        this.entidadFinanciera = entidadFinanciera;
    }

    public String getNumeroCta() {
        return numeroCta;
    }

    public void setNumeroCta(String numeroCta) {
        this.numeroCta = numeroCta;
    }

    public String getCuentaEps() {
        return cuentaEps;
    }

    public void setCuentaEps(String cuentaEps) {
        this.cuentaEps = cuentaEps;
    }

    public String getEntidadFinancieraEps() {
        return entidadFinancieraEps;
    }

    public void setEntidadFinancieraEps(String entidadFinancieraEps) {
        this.entidadFinancieraEps = entidadFinancieraEps;
    }

    public String getNumCtaEps() {
        return numCtaEps;
    }

    public void setNumCtaEps(String numCtaEps) {
        this.numCtaEps = numCtaEps;
    }

    public String getRepreLegalAdmin() {
        return repreLegalAdmin;
    }

    public void setRepreLegalAdmin(String repreLegalAdmin) {
        this.repreLegalAdmin = repreLegalAdmin;
    }

    public String getTipoDocRepreLegalAdmin() {
        return tipoDocRepreLegalAdmin;
    }

    public void setTipoDocRepreLegalAdmin(String tipoDocRepreLegalAdmin) {
        this.tipoDocRepreLegalAdmin = tipoDocRepreLegalAdmin;
    }

    public String getNumDocRepreLegalAdmin() {
        return numDocRepreLegalAdmin;
    }

    public void setNumDocRepreLegalAdmin(String numDocRepreLegalAdmin) {
        this.numDocRepreLegalAdmin = numDocRepreLegalAdmin;
    }

    public String getRepreLegalIps() {
        return repreLegalIps;
    }

    public void setRepreLegalIps(String repreLegalIps) {
        this.repreLegalIps = repreLegalIps;
    }

    public String getTipoDocRepreLegalIps() {
        return tipoDocRepreLegalIps;
    }

    public void setTipoDocRepreLegalIps(String tipoDocRepreLegalIps) {
        this.tipoDocRepreLegalIps = tipoDocRepreLegalIps;
    }

    public String getNumDocRepreLegalIps() {
        return numDocRepreLegalIps;
    }

    public void setNumDocRepreLegalIps(String numDocRepreLegalIps) {
        this.numDocRepreLegalIps = numDocRepreLegalIps;
    }

    public String getCargoRepreLegalEps() {
        return cargoRepreLegalEps;
    }

    public void setCargoRepreLegalEps(String cargoRepreLegalEps) {
        this.cargoRepreLegalEps = cargoRepreLegalEps;
    }

    public String getEmailResponsableEps() {
        return emailResponsableEps;
    }

    public void setEmailResponsableEps(String emailResponsableEps) {
        this.emailResponsableEps = emailResponsableEps;
    }

    public String getCargoRepreLegalIps() {
        return cargoRepreLegalIps;
    }

    public void setCargoRepreLegalIps(String cargoRepreLegalIps) {
        this.cargoRepreLegalIps = cargoRepreLegalIps;
    }

    public String getEmailResponsableIps() {
        return emailResponsableIps;
    }

    public void setEmailResponsableIps(String emailResponsableIps) {
        this.emailResponsableIps = emailResponsableIps;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public String getManualTarifario() {
        return manualTarifario;
    }

    public void setManualTarifario(String manualTarifario) {
        this.manualTarifario = manualTarifario;
    }

    public String getAplicaGlosaExtemporanea() {
        return aplicaGlosaExtemporanea;
    }

    public void setAplicaGlosaExtemporanea(String aplicaGlosaExtemporanea) {
        this.aplicaGlosaExtemporanea = aplicaGlosaExtemporanea;
    }

    public String getObsModelo() {
        return obsModelo;
    }

    public void setObsModelo(String obsModelo) {
        this.obsModelo = obsModelo;
    }

    public List<CoContratoIpsCobertura> getCoContratoIpsCoberturaList() {
        return coContratoIpsCoberturaList;
    }

    public void setCoContratoIpsCoberturaList(List<CoContratoIpsCobertura> coContratoIpsCoberturaList) {
        this.coContratoIpsCoberturaList = coContratoIpsCoberturaList;
    }

    public CoIpsSede getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(CoIpsSede idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    public List<CoContratoIpsDetalle> getCoContratosIpsDetalleList() {
        return coContratosIpsDetalleList;
    }

    public void setCoContratosIpsDetalleList(List<CoContratoIpsDetalle> coContratosIpsDetalleList) {
        this.coContratosIpsDetalleList = coContratosIpsDetalleList;
    }

    public List<CoContratoIpsAnexo> getCoContratoIpsAnexoList() {
        return coContratoIpsAnexoList;
    }

    public void setCoContratoIpsAnexoList(List<CoContratoIpsAnexo> coContratoIpsAnexoList) {
        this.coContratoIpsAnexoList = coContratoIpsAnexoList;
    }

    public List<CoContratoIpsServicioHabilitado> getCoContratoIpsServicioHabilitadoList() {
        return coContratoIpsServicioHabilitadoList;
    }

    public void setCoContratoIpsServicioHabilitadoList(List<CoContratoIpsServicioHabilitado> coContratoIpsServicioHabilitadoList) {
        this.coContratoIpsServicioHabilitadoList = coContratoIpsServicioHabilitadoList;
    }

    @Override
    public String toString() {
        return "CoContratoIps{" + "id=" + id + ", numContrato=" + numContrato + ", regional=" + regional + ", codEps=" + codEps + ", regimen=" + regimen + ", codHabilitacion=" + codHabilitacion + ", complejidad=" + complejidad + ", ipsPrimaria=" + ipsPrimaria + ", aplicaAuditoriaConcurrente=" + aplicaAuditoriaConcurrente + ", recaudoCopago=" + recaudoCopago + ", valEjecutado=" + valEjecutado + ", valAutorizado=" + valAutorizado + ", diasLimitePago=" + diasLimitePago + ", tipoAutorizacion=" + tipoAutorizacion + ", estadoContrato=" + estadoContrato + ", contratoLegalizado=" + contratoLegalizado + ", descuentoCopagoFactura=" + descuentoCopagoFactura + ", claseContrato=" + claseContrato + ", mecanismoVerificacion=" + mecanismoVerificacion + ", objetoContractual=" + objetoContractual + ", estadoCaratulaContrato=" + estadoCaratulaContrato + ", tipoMinuta=" + tipoMinuta + ", nivelAtencioninred=" + nivelAtencioninred + ", nivelComplejidadContrato=" + nivelComplejidadContrato + ", aplicaPortabilidad=" + aplicaPortabilidad + ", modeloContratado=" + modeloContratado + ", nit=" + nit + ", digitoVerificacion=" + digitoVerificacion + ", razonSocial=" + razonSocial + ", sedeContratada=" + sedeContratada + ", direccionSede=" + direccionSede + ", telefonoSede=" + telefonoSede + ", faxSede=" + faxSede + ", direccionIps=" + direccionIps + ", telefonoIps=" + telefonoIps + ", faxIps=" + faxIps + ", contacto=" + contacto + ", email=" + email + ", tipoIdentificacion=" + tipoIdentificacion + ", numeroAdicion=" + numeroAdicion + ", fecInicio=" + fecInicio + ", fecFinal=" + fecFinal + ", numAfiliados=" + numAfiliados + ", monto=" + monto + ", cuantia=" + cuantia + ", registroPresupuestal=" + registroPresupuestal + ", certPresupuestal=" + certPresupuestal + ", supervisor=" + supervisor + ", observacion=" + observacion + ", cuentaIps=" + cuentaIps + ", entidadFinanciera=" + entidadFinanciera + ", numeroCta=" + numeroCta + ", cuentaEps=" + cuentaEps + ", entidadFinancieraEps=" + entidadFinancieraEps + ", numCtaEps=" + numCtaEps + ", repreLegalAdmin=" + repreLegalAdmin + ", tipoDocRepreLegalAdmin=" + tipoDocRepreLegalAdmin + ", numDocRepreLegalAdmin=" + numDocRepreLegalAdmin + ", repreLegalIps=" + repreLegalIps + ", tipoDocRepreLegalIps=" + tipoDocRepreLegalIps + ", numDocRepreLegalIps=" + numDocRepreLegalIps + ", cargoRepreLegalEps=" + cargoRepreLegalEps + ", emailResponsableEps=" + emailResponsableEps + ", cargoRepreLegalIps=" + cargoRepreLegalIps + ", emailResponsableIps=" + emailResponsableIps + ", tipoContrato=" + tipoContrato + ", manualTarifario=" + manualTarifario + ", aplicaGlosaExtemporanea=" + aplicaGlosaExtemporanea + ", obsModelo=" + obsModelo + ", coContratoIpsCoberturaList=" + coContratoIpsCoberturaList + ", idIpsSede=" + idIpsSede + ", coContratosIpsDetalleList=" + coContratosIpsDetalleList + ", coContratoIpsAnexoList=" + coContratoIpsAnexoList + ", coContratoIpsServicioHabilitadoList=" + coContratoIpsServicioHabilitadoList + '}';
    }

}
