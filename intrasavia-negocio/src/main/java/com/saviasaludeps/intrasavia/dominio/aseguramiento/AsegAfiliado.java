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
public class AsegAfiliado extends Auditoria {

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
    private CntPrestadorSede primariaPrestadorSede;
    private CntPrestadorSede portabilidadPrestadorSede;
    private Ubicacion nacimientoUbicacion;
    private Ubicacion afiliacionUbicacion;
    private List<AsegPortabilidad> listaAsegPortabilidades;
    private List<AsegReporteNovedad> listaAsegReporteNovedades;
    private List<AsegRadicadoNovedad> listaAsegRadicadoNovedades;
    private List<AsegTabulacionEncuesta> listaAsegTabulacionEncuestas;
    private List<AsegTraslado> listaAsegTraslados;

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

    public AsegAfiliado() {
    }

    public AsegAfiliado(Integer id) {
        this.id = id;
    }

    public AsegAfiliado(Integer id, String idAfiliado, boolean registroBdua, String primerNombre, String primerApellido, Date fechaNacimiento, String genero, int maeTipoDocumentoId, String numeroDocumento, Date fechaAfiliacionSgsss, Date fechaAfiliacionEps, String tipoBeneficiario, int maeEstadoAfiliacionId, int maeOrigenAfiliadoId, String zona, String direccionResidencia, String regimen, String nivelSisben, boolean discapacidad, int maeGrupoPoblacionalId, String etnia, int maeCausaNovedadId, String estadoCivil, String modeloLiquidacion) {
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
    }

    public AsegAfiliado(Integer id, String idAfiliado, String primerNombre, String segundoNombre, String primerApellido, String segundoApellido, String genero, int maeTipoDocumentoId, String numeroDocumento) {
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

    public boolean isRegistroBdua() {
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

    public boolean isDiscapacidad() {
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

    public CntPrestadorSede getPrimariaPrestadorSede() {
        return primariaPrestadorSede;
    }

    public void setPrimariaPrestadorSede(CntPrestadorSede primariaPrestadorSede) {
        this.primariaPrestadorSede = primariaPrestadorSede;
    }

    public CntPrestadorSede getPortabilidadPrestadorSede() {
        return portabilidadPrestadorSede;
    }

    public void setPortabilidadPrestadorSede(CntPrestadorSede portabilidadPrestadorSede) {
        this.portabilidadPrestadorSede = portabilidadPrestadorSede;
    }

    public Ubicacion getNacimientoUbicacion() {
        return nacimientoUbicacion;
    }

    public void setNacimientoUbicacion(Ubicacion nacimientoUbicacion) {
        this.nacimientoUbicacion = nacimientoUbicacion;
    }

    public Ubicacion getAfiliacionUbicacion() {
        return afiliacionUbicacion;
    }

    public void setAfiliacionUbicacion(Ubicacion afiliacionUbicacion) {
        this.afiliacionUbicacion = afiliacionUbicacion;
    }

    public List<AsegPortabilidad> getListaAsegPortabilidades() {
        return listaAsegPortabilidades;
    }

    public void setListaAsegPortabilidades(List<AsegPortabilidad> listaAsegPortabilidades) {
        this.listaAsegPortabilidades = listaAsegPortabilidades;
    }

    public List<AsegReporteNovedad> getListaAsegReporteNovedades() {
        return listaAsegReporteNovedades;
    }

    public void setListaAsegReporteNovedades(List<AsegReporteNovedad> listaAsegReporteNovedades) {
        this.listaAsegReporteNovedades = listaAsegReporteNovedades;
    }

    public List<AsegRadicadoNovedad> getListaAsegRadicadoNovedades() {
        return listaAsegRadicadoNovedades;
    }

    public void setListaAsegRadicadoNovedades(List<AsegRadicadoNovedad> listaAsegRadicadoNovedades) {
        this.listaAsegRadicadoNovedades = listaAsegRadicadoNovedades;
    }

    public List<AsegTabulacionEncuesta> getListaAsegTabulacionEncuestas() {
        return listaAsegTabulacionEncuestas;
    }

    public void setListaAsegTabulacionEncuestas(List<AsegTabulacionEncuesta> listaAsegTabulacionEncuestas) {
        this.listaAsegTabulacionEncuestas = listaAsegTabulacionEncuestas;
    }

    public List<AsegTraslado> getListaAsegTraslados() {
        return listaAsegTraslados;
    }

    public void setListaAsegTraslados(List<AsegTraslado> listaAsegTraslados) {
        this.listaAsegTraslados = listaAsegTraslados;
    }

    public String getDireccionVia() {
        return direccionVia;
    }

    public void setDireccionVia(String direccionVia) {
        this.direccionVia = direccionVia;
    }

    public String getDireccionNro() {
        return direccionNro;
    }

    public void setDireccionNro(String direccionNro) {
        this.direccionNro = direccionNro;
    }

    public String getDireccionOrd1() {
        return direccionOrd1;
    }

    public void setDireccionOrd1(String direccionOrd1) {
        this.direccionOrd1 = direccionOrd1;
    }

    public String getDireccionOrientacion() {
        return direccionOrientacion;
    }

    public void setDireccionOrientacion(String direccionOrientacion) {
        this.direccionOrientacion = direccionOrientacion;
    }

    public String getDireccionPlaca1() {
        return direccionPlaca1;
    }

    public void setDireccionPlaca1(String direccionPlaca1) {
        this.direccionPlaca1 = direccionPlaca1;
    }

    public String getDireccionOrd2() {
        return direccionOrd2;
    }

    public void setDireccionOrd2(String direccionOrd2) {
        this.direccionOrd2 = direccionOrd2;
    }

    public String getDireccionPlaca2() {
        return direccionPlaca2;
    }

    public void setDireccionPlaca2(String direccionPlaca2) {
        this.direccionPlaca2 = direccionPlaca2;
    }

    public String getDireccionDescripcion() {
        return direccionDescripcion;
    }

    public void setDireccionDescripcion(String direccionDescripcion) {
        this.direccionDescripcion = direccionDescripcion;
    }

    public String getObservacionNovedad() {
        return observacionNovedad;
    }

    public void setObservacionNovedad(String observacionNovedad) {
        this.observacionNovedad = observacionNovedad;
    }

    public Date getFechaNovedad() {
        return fechaNovedad;
    }

    public void setFechaNovedad(Date fechaNovedad) {
        this.fechaNovedad = fechaNovedad;
    }

    @Override
    public String toString() {
        return "AsegAfiliado{" + "id=" + id + ", idAfiliado=" + idAfiliado + ", serialBdua=" + serialBdua + ", registroBdua=" + registroBdua + ", primerNombre=" + primerNombre + ", segundoNombre=" + segundoNombre + ", primerApellido=" + primerApellido + ", segundoApellido=" + segundoApellido + ", fechaNacimiento=" + fechaNacimiento + ", genero=" + genero + ", fechaExpedicionCedula=" + fechaExpedicionCedula + ", maeTipoDocumentoId=" + maeTipoDocumentoId + ", numeroDocumento=" + numeroDocumento + ", maeTipoDocumentoCfId=" + maeTipoDocumentoCfId + ", numeroDocumentoCf=" + numeroDocumentoCf + ", fechaAfiliacionSgsss=" + fechaAfiliacionSgsss + ", fechaAfiliacionEps=" + fechaAfiliacionEps + ", fechaEgresoEps=" + fechaEgresoEps + ", fechaCambioEstadoEps=" + fechaCambioEstadoEps + ", tipoBeneficiario=" + tipoBeneficiario + ", maeEstadoAfiliacionId=" + maeEstadoAfiliacionId + ", maeOrigenAfiliadoId=" + maeOrigenAfiliadoId + ", parentescoCotizante=" + parentescoCotizante + ", autorizaEnvioSms=" + autorizaEnvioSms + ", autorizaEnvioEmail=" + autorizaEnvioEmail + ", telefonoFijo=" + telefonoFijo + ", telefonoMovil=" + telefonoMovil + ", email=" + email + ", zona=" + zona + ", direccionResidencia=" + direccionResidencia + ", barrio=" + barrio + ", regimen=" + regimen + ", nivelSisben=" + nivelSisben + ", puntajeSisben=" + puntajeSisben + ", fichaSisben=" + fichaSisben + ", fechaSisben=" + fechaSisben + ", categoriaIbc=" + categoriaIbc + ", tienePortabilidad=" + tienePortabilidad + ", fechaPortabilidad=" + fechaPortabilidad + ", tipoCotizante=" + tipoCotizante + ", discapacidad=" + discapacidad + ", tipoDiscapacidad=" + tipoDiscapacidad + ", condicionDiscapacidad=" + condicionDiscapacidad + ", fechaIniciodiscapacidad=" + fechaIniciodiscapacidad + ", fechaFinDiscapacidad=" + fechaFinDiscapacidad + ", maeGrupoPoblacionalId=" + maeGrupoPoblacionalId + ", victima=" + victima + ", etnia=" + etnia + ", maeCausaNovedadId=" + maeCausaNovedadId + ", fechaReactivacion=" + fechaReactivacion + ", estadoCivil=" + estadoCivil + ", fechaMovilidad=" + fechaMovilidad + ", modeloLiquidacion=" + modeloLiquidacion + ", maeTipoDocumentoAportanteId=" + maeTipoDocumentoAportanteId + ", numeroDocumentoAportante=" + numeroDocumentoAportante + ", maeActividadEconomicaId=" + maeActividadEconomicaId + ", maeArlId=" + maeArlId + ", maeAfpId=" + maeAfpId + ", maeCajaCompensacionId=" + maeCajaCompensacionId + ", primariaPrestadorSede=" + primariaPrestadorSede + ", portabilidadPrestadorSede=" + portabilidadPrestadorSede + ", nacimientoUbicacion=" + nacimientoUbicacion + ", afiliacionUbicacion=" + afiliacionUbicacion + ", observacionNovedad=" + observacionNovedad + ", fechaNovedad=" + fechaNovedad + '}';
    }

}
