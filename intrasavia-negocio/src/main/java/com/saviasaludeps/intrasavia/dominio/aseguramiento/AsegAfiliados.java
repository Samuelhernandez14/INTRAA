/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;
import java.util.List;

/**
 *
 * @author jyperez
 */
public class AsegAfiliados extends Auditoria {

    private Integer id;
    private String idAfiliado;
    private Integer serialBdua;
    private boolean registroBdua;
    private String primerNombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    private Date fechaNacimiento;
    private String genero;
    private Date fechaExpedicionCedula;
    private int maeTipoDocumentoId;
    private String numeroDocumento;
    private Integer maeTipoDocumentoCfId;
    private String numeroDocumentoCf;
    private Date fechaAfiliacionSgsss;
    private Date fechaAfiliacionEps;
    private Date fechaEgresoEps;
    private Date fechaCambioEstadoEps;
    private String tipoBeneficiario;
    private int maeEstadoAfiliacionId;
    private int maeOrigenAfiliadoId;
    private String parentescoCotizante;
    private Boolean autorizaEnvioSms;
    private Boolean autorizaEnvioEmail;
    private String telefonoFijo;
    private String telefonoMovil;
    private String email;
    private String zona;
    private String direccionResidencia;
    private String barrio;
    private String regimen;
    private String nivelSisben;
    private Double puntajeSisben;
    private String fichaSisben;
    private Date fechaSisben;
    private String categoriaIbc;
    private Boolean tienePortabilidad;
    private Date fechaPortabilidad;
    private String tipoCotizante;
    private boolean discapacidad;
    private String tipoDiscapacidad;
    private String condicionDiscapacidad;
    private Date fechaIniciodiscapacidad;
    private Date fechaFinDiscapacidad;
    private int maeGrupoPoblacionalId;
    private Boolean victima;
    private String etnia;
    private int maeCausaNovedadId;
    private Date fechaReactivacion;
    private String estadoCivil;
    private Date fechaMovilidad;
    private String modeloLiquidacion;
    private Integer maeTipoDocumentoAportanteId;
    private String numeroDocumentoAportante;
    private Integer maeActividadEconomicaId;
    private Integer maeArlId;
    private Integer maeAfpId;
    private Integer maeCajaCompensacionId;
    private String usuarioCrea;
    private Date fechaHoraCrea;
    private String terminalCrea;
    private String usuarioModifica;
    private Date fechaHoraModifica;
    private String terminalModifica;
    private List<AsegPortabilidad> asegPortabilidadList;
    private List<AsegReporteNovedades> asegReporteNovedadesList;
    private CntPrestadorSedes primariaPrestadorSedesId;
    private CntPrestadorSedes portabilidadPrestadorSedesId;
    private Ubicacion nacimientoUbicacionesId;
    private Ubicacion afiliacionUbicacionesId;
    private List<AsegRadicadoNovedades> asegRadicadoNovedadesList;
    private List<AsegTabulacionEncuestas> asegTabulacionEncuestasList;
    private List<AsegTraslados> asegTrasladosList;

    // CAMPOS ADICIONALES
    // Campos para Manejo de Dirección
    private String direccionVia;
    private String direccionNro;
    private String direccionOrd1;
    private String direccionOrientacion;
    private String direccionPlaca1;
    private String direccionOrd2;
    private String direccionPlaca2;
    private String direccionDescripcion;
    private String observacionNovedad;
    private Date fechaNovedad;

    public AsegAfiliados() {
    }

    public AsegAfiliados(Integer id) {
        this.id = id;
    }

    public AsegAfiliados(Integer id, String idAfiliado, boolean registroBdua, String primerNombre, String primerApellido, Date fechaNacimiento, String genero, int maeTipoDocumentoId, String numeroDocumento, Date fechaAfiliacionSgsss, Date fechaAfiliacionEps, String tipoBeneficiario, int maeEstadoAfiliacionId, int maeOrigenAfiliadoId, String zona, String direccionResidencia, String regimen, String nivelSisben, boolean discapacidad, int maeGrupoPoblacionalId, String etnia, int maeCausaNovedadId, String estadoCivil, String modeloLiquidacion, String usuarioCrea, Date fechaHoraCrea, String terminalCrea) {
        this.id = id;
        this.idAfiliado = idAfiliado;
        this.registroBdua = registroBdua;
        this.primerNombre = primerNombre;
        this.primerApellido = primerApellido;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
        this.maeTipoDocumentoId = maeTipoDocumentoId;
        this.numeroDocumento = numeroDocumento;
        this.fechaAfiliacionSgsss = fechaAfiliacionSgsss;
        this.fechaAfiliacionEps = fechaAfiliacionEps;
        this.tipoBeneficiario = tipoBeneficiario;
        this.maeEstadoAfiliacionId = maeEstadoAfiliacionId;
        this.maeOrigenAfiliadoId = maeOrigenAfiliadoId;
        this.zona = zona;
        this.direccionResidencia = direccionResidencia;
        this.regimen = regimen;
        this.nivelSisben = nivelSisben;
        this.discapacidad = discapacidad;
        this.maeGrupoPoblacionalId = maeGrupoPoblacionalId;
        this.etnia = etnia;
        this.maeCausaNovedadId = maeCausaNovedadId;
        this.estadoCivil = estadoCivil;
        this.modeloLiquidacion = modeloLiquidacion;
        this.usuarioCrea = usuarioCrea;
        this.fechaHoraCrea = fechaHoraCrea;
        this.terminalCrea = terminalCrea;
    }

    public AsegAfiliados(Integer id, String idAfiliado, String primerNombre, String segundoNombre, String primerApellido, String segundoApellido, String genero, int maeTipoDocumentoId, String numeroDocumento) {
        this.id = id;
        this.idAfiliado = idAfiliado;
        this.primerNombre = primerNombre;
        this.primerApellido = primerApellido;
        this.genero = genero;
        this.maeTipoDocumentoId = maeTipoDocumentoId;
        this.numeroDocumento = numeroDocumento;
        this.segundoApellido = segundoApellido;
        this.segundoNombre = segundoNombre;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(String idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public Integer getSerialBdua() {
        return serialBdua;
    }

    public void setSerialBdua(Integer serialBdua) {
        this.serialBdua = serialBdua;
    }

    public boolean getRegistroBdua() {
        return registroBdua;
    }

    public void setRegistroBdua(boolean registroBdua) {
        this.registroBdua = registroBdua;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getNombreCompleto() {
        String str = "";
        str += (primerNombre == null) ? "" : primerNombre;
        str += (segundoNombre == null) ? "" : " " + segundoNombre;
        str += (primerApellido == null) ? "" : " " + primerApellido;
        str += (segundoApellido == null) ? "" : " " + segundoApellido;
        return str;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Date getFechaExpedicionCedula() {
        return fechaExpedicionCedula;
    }

    public void setFechaExpedicionCedula(Date fechaExpedicionCedula) {
        this.fechaExpedicionCedula = fechaExpedicionCedula;
    }

    public int getMaeTipoDocumentoId() {
        return maeTipoDocumentoId;
    }

    public void setMaeTipoDocumentoId(int maeTipoDocumentoId) {
        this.maeTipoDocumentoId = maeTipoDocumentoId;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public Integer getMaeTipoDocumentoCfId() {
        return maeTipoDocumentoCfId;
    }

    public void setMaeTipoDocumentoCfId(Integer maeTipoDocumentoCfId) {
        this.maeTipoDocumentoCfId = maeTipoDocumentoCfId;
    }

    public String getNumeroDocumentoCf() {
        return numeroDocumentoCf;
    }

    public void setNumeroDocumentoCf(String numeroDocumentoCf) {
        this.numeroDocumentoCf = numeroDocumentoCf;
    }

    public Date getFechaAfiliacionSgsss() {
        return fechaAfiliacionSgsss;
    }

    public void setFechaAfiliacionSgsss(Date fechaAfiliacionSgsss) {
        this.fechaAfiliacionSgsss = fechaAfiliacionSgsss;
    }

    public Date getFechaAfiliacionEps() {
        return fechaAfiliacionEps;
    }

    public void setFechaAfiliacionEps(Date fechaAfiliacionEps) {
        this.fechaAfiliacionEps = fechaAfiliacionEps;
    }

    public Date getFechaEgresoEps() {
        return fechaEgresoEps;
    }

    public void setFechaEgresoEps(Date fechaEgresoEps) {
        this.fechaEgresoEps = fechaEgresoEps;
    }

    public Date getFechaCambioEstadoEps() {
        return fechaCambioEstadoEps;
    }

    public void setFechaCambioEstadoEps(Date fechaCambioEstadoEps) {
        this.fechaCambioEstadoEps = fechaCambioEstadoEps;
    }

    public String getTipoBeneficiario() {
        return tipoBeneficiario;
    }

    public void setTipoBeneficiario(String tipoBeneficiario) {
        this.tipoBeneficiario = tipoBeneficiario;
    }

    public int getMaeEstadoAfiliacionId() {
        return maeEstadoAfiliacionId;
    }

    public void setMaeEstadoAfiliacionId(int maeEstadoAfiliacionId) {
        this.maeEstadoAfiliacionId = maeEstadoAfiliacionId;
    }

    public int getMaeOrigenAfiliadoId() {
        return maeOrigenAfiliadoId;
    }

    public void setMaeOrigenAfiliadoId(int maeOrigenAfiliadoId) {
        this.maeOrigenAfiliadoId = maeOrigenAfiliadoId;
    }

    public String getParentescoCotizante() {
        return parentescoCotizante;
    }

    public void setParentescoCotizante(String parentescoCotizante) {
        this.parentescoCotizante = parentescoCotizante;
    }

    public Boolean getAutorizaEnvioSms() {
        return autorizaEnvioSms;
    }

    public void setAutorizaEnvioSms(Boolean autorizaEnvioSms) {
        this.autorizaEnvioSms = autorizaEnvioSms;
    }

    public Boolean getAutorizaEnvioEmail() {
        return autorizaEnvioEmail;
    }

    public void setAutorizaEnvioEmail(Boolean autorizaEnvioEmail) {
        this.autorizaEnvioEmail = autorizaEnvioEmail;
    }

    public String getTelefonoFijo() {
        return telefonoFijo;
    }

    public void setTelefonoFijo(String telefonoFijo) {
        this.telefonoFijo = telefonoFijo;
    }

    public String getTelefonoMovil() {
        return telefonoMovil;
    }

    public void setTelefonoMovil(String telefonoMovil) {
        this.telefonoMovil = telefonoMovil;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getDireccionResidencia() {
        return direccionResidencia;
    }

    public void setDireccionResidencia(String direccionResidencia) {
        this.direccionResidencia = direccionResidencia;
    }

    public String getBarrio() {
        return barrio;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public String getNivelSisben() {
        return nivelSisben;
    }

    public void setNivelSisben(String nivelSisben) {
        this.nivelSisben = nivelSisben;
    }

    public Double getPuntajeSisben() {
        return puntajeSisben;
    }

    public void setPuntajeSisben(Double puntajeSisben) {
        this.puntajeSisben = puntajeSisben;
    }

    public String getFichaSisben() {
        return fichaSisben;
    }

    public void setFichaSisben(String fichaSisben) {
        this.fichaSisben = fichaSisben;
    }

    public Date getFechaSisben() {
        return fechaSisben;
    }

    public void setFechaSisben(Date fechaSisben) {
        this.fechaSisben = fechaSisben;
    }

    public String getCategoriaIbc() {
        return categoriaIbc;
    }

    public void setCategoriaIbc(String categoriaIbc) {
        this.categoriaIbc = categoriaIbc;
    }

    public Boolean getTienePortabilidad() {
        return tienePortabilidad;
    }

    public void setTienePortabilidad(Boolean tienePortabilidad) {
        this.tienePortabilidad = tienePortabilidad;
    }

    public Date getFechaPortabilidad() {
        return fechaPortabilidad;
    }

    public void setFechaPortabilidad(Date fechaPortabilidad) {
        this.fechaPortabilidad = fechaPortabilidad;
    }

    public String getTipoCotizante() {
        return tipoCotizante;
    }

    public void setTipoCotizante(String tipoCotizante) {
        this.tipoCotizante = tipoCotizante;
    }

    public boolean getDiscapacidad() {
        return discapacidad;
    }

    public void setDiscapacidad(boolean discapacidad) {
        this.discapacidad = discapacidad;
    }

    public String getTipoDiscapacidad() {
        return tipoDiscapacidad;
    }

    public void setTipoDiscapacidad(String tipoDiscapacidad) {
        this.tipoDiscapacidad = tipoDiscapacidad;
    }

    public String getCondicionDiscapacidad() {
        return condicionDiscapacidad;
    }

    public void setCondicionDiscapacidad(String condicionDiscapacidad) {
        this.condicionDiscapacidad = condicionDiscapacidad;
    }

    public Date getFechaIniciodiscapacidad() {
        return fechaIniciodiscapacidad;
    }

    public void setFechaIniciodiscapacidad(Date fechaIniciodiscapacidad) {
        this.fechaIniciodiscapacidad = fechaIniciodiscapacidad;
    }

    public Date getFechaFinDiscapacidad() {
        return fechaFinDiscapacidad;
    }

    public void setFechaFinDiscapacidad(Date fechaFinDiscapacidad) {
        this.fechaFinDiscapacidad = fechaFinDiscapacidad;
    }

    public int getMaeGrupoPoblacionalId() {
        return maeGrupoPoblacionalId;
    }

    public void setMaeGrupoPoblacionalId(int maeGrupoPoblacionalId) {
        this.maeGrupoPoblacionalId = maeGrupoPoblacionalId;
    }

    public Boolean getVictima() {
        return victima;
    }

    public void setVictima(Boolean victima) {
        this.victima = victima;
    }

    public String getEtnia() {
        return etnia;
    }

    public void setEtnia(String etnia) {
        this.etnia = etnia;
    }

    public int getMaeCausaNovedadId() {
        return maeCausaNovedadId;
    }

    public void setMaeCausaNovedadId(int maeCausaNovedadId) {
        this.maeCausaNovedadId = maeCausaNovedadId;
    }

    public Date getFechaReactivacion() {
        return fechaReactivacion;
    }

    public void setFechaReactivacion(Date fechaReactivacion) {
        this.fechaReactivacion = fechaReactivacion;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public Date getFechaMovilidad() {
        return fechaMovilidad;
    }

    public void setFechaMovilidad(Date fechaMovilidad) {
        this.fechaMovilidad = fechaMovilidad;
    }

    public String getModeloLiquidacion() {
        return modeloLiquidacion;
    }

    public void setModeloLiquidacion(String modeloLiquidacion) {
        this.modeloLiquidacion = modeloLiquidacion;
    }

    public Integer getMaeTipoDocumentoAportanteId() {
        return maeTipoDocumentoAportanteId;
    }

    public void setMaeTipoDocumentoAportanteId(Integer maeTipoDocumentoAportanteId) {
        this.maeTipoDocumentoAportanteId = maeTipoDocumentoAportanteId;
    }

    public String getNumeroDocumentoAportante() {
        return numeroDocumentoAportante;
    }

    public void setNumeroDocumentoAportante(String numeroDocumentoAportante) {
        this.numeroDocumentoAportante = numeroDocumentoAportante;
    }

    public Integer getMaeActividadEconomicaId() {
        return maeActividadEconomicaId;
    }

    public void setMaeActividadEconomicaId(Integer maeActividadEconomicaId) {
        this.maeActividadEconomicaId = maeActividadEconomicaId;
    }

    public Integer getMaeArlId() {
        return maeArlId;
    }

    public void setMaeArlId(Integer maeArlId) {
        this.maeArlId = maeArlId;
    }

    public Integer getMaeAfpId() {
        return maeAfpId;
    }

    public void setMaeAfpId(Integer maeAfpId) {
        this.maeAfpId = maeAfpId;
    }

    public Integer getMaeCajaCompensacionId() {
        return maeCajaCompensacionId;
    }

    public void setMaeCajaCompensacionId(Integer maeCajaCompensacionId) {
        this.maeCajaCompensacionId = maeCajaCompensacionId;
    }

    @Override
    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    @Override
    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    @Override
    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    @Override
    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    @Override
    public String getTerminalCrea() {
        return terminalCrea;
    }

    @Override
    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    @Override
    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    @Override
    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    @Override
    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    @Override
    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
    }

    @Override
    public String getTerminalModifica() {
        return terminalModifica;
    }

    @Override
    public void setTerminalModifica(String terminalModifica) {
        this.terminalModifica = terminalModifica;
    }

    public List<AsegPortabilidad> getAsegPortabilidadList() {
        return asegPortabilidadList;
    }

    public void setAsegPortabilidadList(List<AsegPortabilidad> asegPortabilidadList) {
        this.asegPortabilidadList = asegPortabilidadList;
    }

    public List<AsegReporteNovedades> getAsegReporteNovedadesList() {
        return asegReporteNovedadesList;
    }

    public void setAsegReporteNovedadesList(List<AsegReporteNovedades> asegReporteNovedadesList) {
        this.asegReporteNovedadesList = asegReporteNovedadesList;
    }

    public CntPrestadorSedes getPortabilidadPrestadorSedesId() {
        return portabilidadPrestadorSedesId;
    }

    public void setPortabilidadPrestadorSedesId(CntPrestadorSedes portabilidadPrestadorSedesId) {
        this.portabilidadPrestadorSedesId = portabilidadPrestadorSedesId;
    }

    public Ubicacion getNacimientoUbicacionesId() {
        return nacimientoUbicacionesId;
    }

    public void setNacimientoUbicacionesId(Ubicacion nacimientoUbicacionesId) {
        this.nacimientoUbicacionesId = nacimientoUbicacionesId;
    }

    public Ubicacion getAfiliacionUbicacionesId() {
        return afiliacionUbicacionesId;
    }

    public void setAfiliacionUbicacionesId(Ubicacion afiliacionUbicacionesId) {
        this.afiliacionUbicacionesId = afiliacionUbicacionesId;
    }

    public List<AsegRadicadoNovedades> getAsegRadicadoNovedadesList() {
        return asegRadicadoNovedadesList;
    }

    public void setAsegRadicadoNovedadesList(List<AsegRadicadoNovedades> asegRadicadoNovedadesList) {
        this.asegRadicadoNovedadesList = asegRadicadoNovedadesList;
    }

    public List<AsegTabulacionEncuestas> getAsegTabulacionEncuestasList() {
        return asegTabulacionEncuestasList;
    }

    public void setAsegTabulacionEncuestasList(List<AsegTabulacionEncuestas> asegTabulacionEncuestasList) {
        this.asegTabulacionEncuestasList = asegTabulacionEncuestasList;
    }

    public List<AsegTraslados> getAsegTrasladosList() {
        return asegTrasladosList;
    }

    public void setAsegTrasladosList(List<AsegTraslados> asegTrasladosList) {
        this.asegTrasladosList = asegTrasladosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AsegAfiliados)) {
            return false;
        }
        AsegAfiliados other = (AsegAfiliados) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados[ id=" + id + " ]";
    }

    /**
     * @return the direccionVia
     */
    public String getDireccionVia() {
        return direccionVia;
    }

    /**
     * @param direccionVia the direccionVia to set
     */
    public void setDireccionVia(String direccionVia) {
        this.direccionVia = direccionVia;
    }

    /**
     * @return the direccionNro
     */
    public String getDireccionNro() {
        return direccionNro;
    }

    /**
     * @param direccionNro the direccionNro to set
     */
    public void setDireccionNro(String direccionNro) {
        this.direccionNro = direccionNro;
    }

    /**
     * @return the direccionOrd1
     */
    public String getDireccionOrd1() {
        return direccionOrd1;
    }

    /**
     * @param direccionOrd1 the direccionOrd1 to set
     */
    public void setDireccionOrd1(String direccionOrd1) {
        this.direccionOrd1 = direccionOrd1;
    }

    /**
     * @return the direccionOrientacion
     */
    public String getDireccionOrientacion() {
        return direccionOrientacion;
    }

    /**
     * @param direccionOrientacion the direccionOrientacion to set
     */
    public void setDireccionOrientacion(String direccionOrientacion) {
        this.direccionOrientacion = direccionOrientacion;
    }

    /**
     * @return the direccionPlaca1
     */
    public String getDireccionPlaca1() {
        return direccionPlaca1;
    }

    /**
     * @param direccionPlaca1 the direccionPlaca1 to set
     */
    public void setDireccionPlaca1(String direccionPlaca1) {
        this.direccionPlaca1 = direccionPlaca1;
    }

    /**
     * @return the direccionOrd2
     */
    public String getDireccionOrd2() {
        return direccionOrd2;
    }

    /**
     * @param direccionOrd2 the direccionOrd2 to set
     */
    public void setDireccionOrd2(String direccionOrd2) {
        this.direccionOrd2 = direccionOrd2;
    }

    /**
     * @return the direccionPlaca2
     */
    public String getDireccionPlaca2() {
        return direccionPlaca2;
    }

    /**
     * @param direccionPlaca2 the direccionPlaca2 to set
     */
    public void setDireccionPlaca2(String direccionPlaca2) {
        this.direccionPlaca2 = direccionPlaca2;
    }

    /**
     * @return the direccionDescripcion
     */
    public String getDireccionDescripcion() {
        return direccionDescripcion;
    }

    /**
     * @param direccionDescripcion the direccionDescripcion to set
     */
    public void setDireccionDescripcion(String direccionDescripcion) {
        this.direccionDescripcion = direccionDescripcion;
    }

    /**
     * @return the observacionNovedad
     */
    public String getObservacionNovedad() {
        return observacionNovedad;
    }

    /**
     * @param observacionNovedad the observacionNovedad to set
     */
    public void setObservacionNovedad(String observacionNovedad) {
        this.observacionNovedad = observacionNovedad;
    }

    /**
     * @return the fechaNovedad
     */
    public Date getFechaNovedad() {
        return fechaNovedad;
    }

    /**
     * @param fechaNovedad the fechaNovedad to set
     */
    public void setFechaNovedad(Date fechaNovedad) {
        this.fechaNovedad = fechaNovedad;
    }

    /**
     * @return the primariaPrestadorSedesId
     */
    public CntPrestadorSedes getPrimariaPrestadorSedesId() {
        return primariaPrestadorSedesId;
    }

    /**
     * @param primariaPrestadorSedesId the primariaPrestadorSedesId to set
     */
    public void setPrimariaPrestadorSedesId(CntPrestadorSedes primariaPrestadorSedesId) {
        this.primariaPrestadorSedesId = primariaPrestadorSedesId;
    }

}
