/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.webservices;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author rpalacic
 */
public class Afiliado extends Auditoria {
    
    public static int ESTADO_ACTIVO = 0;

    public Afiliado() {
    }
    
    private String contratoAfiliado;
    private String tipoDocumento;
    private String tipoDocumentoDescripcion;
    private String documento;
    private String fichaSisben;
    private String nucleo;
    private String persona;
    private Date fechaSisben;
    private String puntajeSisben;
    private String primerNombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    private String codigoSexo;
    private String sexoDescripcion;
    private Date fechaNacimiento;
    private String direccion;
    private String telefono;
    private String celular;
    private String estadoCivilDescripcion;
    private int planCodigo;
    private boolean carnetizado;
    private int grupoEtnicoCodigo;
    private boolean discapacidad;
    private int estadoCivilCodigo;
    private String consecutivo;
    private int codigoBarrio;
    private int localCodigo;
    private int codigoCiudad;
    private int codigoDepartamento;
    private String codigoZona;
    private Date fechaCarnetizado;
    private String municipioContrato;
    private String cabezaFamiliaTipoDocumento;
    private String cabezaFamiliaDocumento;
    private String poblacionGrupo;
    private Date fechaAfilSGSS;
    private String discapacidadTipo;
    private String email2;
    private String nivelSisben;
    private int tipoAfiliadoCodigo;
    private Date fechaAfiliadoAdministradora;
    private Date fechaRetiro;
    private String beneficiarioMayor18;
    private String origenAfiliadoCodigo;
    private int estadoAfiliadoCodigo;
    private int causaEstadoCodigo;
    private int parentescoCodigo;
    private String modeloLiquidacion;
    private String subsidioParcial;
    private String observaciones;
    private String entidadPensionalCodigo;
    private String entidadAnteriorCodigo;
    private Date fechaRegistroSistema;
    private Date fechaActivacion;
    private String epsCodigo;
    private int regionalCodigo;
    private String ipsCodigo;
    private int ipsSedeCodigo;
    private String contratoMunicipioLegal;
    private int ciudadCXMCodigo;
    private int departamentoCXMCodigo;
    private String crecfi;
    private int categoriaCodigo;
    private String ciudadCXMNombre;
    private int regionalCXMCodigo;
    private String ciudadDescripcion;
    private String razonSocial;
    private boolean tipoIdentificacion;
    private int ipsCiudadCodigo;
    private String sedeNombre;
    private int ipsDepartamentoCodigo;
    private String departamentoCXMNombre;
    private String barrioDescripcion;
    private String localDescripcion;
    private String regionCodigo;
    private String ciudadResidencia;
    private String departamentoResidencia;
    private String estadoAfiliadoDescripcion;
    private String causaDescripcion;
    private String parentescoDescripcion;
    private String estadoCarnetDescripcion;
    private String estadoCarnet;
    private String ipsTipoDocumento;
    private String ipsTipoDocumentoDescripcion;
    private String planDescripcion;
    private String epsNombre;
    private String zonaDescripcion;
    private String origenAfiliadioDescripcion;
    private String categoriaDescripcion;
    private String aplicaSubsidioParcial;
    private String entidadPencionalDescripcion;
    private String discapacidadDescripcion;
    private String discapacidad2Descripcion;
    private String nivelSisbenEs;
    private String nivelSisbenDescripcion;
    private boolean afiliadoAsociado;
    private String tipoAfiliadoDescripcion;
    private boolean BDUA;
    private String BDUADescripcion;
    private int departamentoNacimientoCodigo;
    private int ciudadNacimientoCodigo;
    private String cabildo;
    private String comunidad;
    private String ipsPortabilidad;
    private String emigracionDescripcion;
    private Date fechaSistemaPortabilidad;
    private String carnetizadoEs;
    private String grupoEtnico;
    private String grupoPoblacionalEs;
    private String departamentoEs;
    private String victima;
    private boolean consecutivoHistoria;
    private String prefijoMunicipio;
    private String prefijoDepartamento;
    
    private int codigoMunicipioAfiliacion;
    private String prefijoMunicipioAfiliacion;
    private int codigoDepartamentoAfiliacion;
    private String prefijoDepartamentoAfiliacion;

    public String getContratoAfiliado() {
        return contratoAfiliado;
    }

    public void setContratoAfiliado(String contratoAfiliado) {
        this.contratoAfiliado = contratoAfiliado;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getTipoDocumentoDescripcion() {
        return tipoDocumentoDescripcion;
    }

    public void setTipoDocumentoDescripcion(String tipoDocumentoDescripcion) {
        this.tipoDocumentoDescripcion = tipoDocumentoDescripcion;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getFichaSisben() {
        return fichaSisben;
    }

    public void setFichaSisben(String fichaSisben) {
        this.fichaSisben = fichaSisben;
    }

    public String getNucleo() {
        return nucleo;
    }

    public void setNucleo(String nucleo) {
        this.nucleo = nucleo;
    }

    public String getPersona() {
        return persona;
    }

    public void setPersona(String persona) {
        this.persona = persona;
    }

    public Date getFechaSisben() {
        return fechaSisben;
    }

    public void setFechaSisben(Date fechaSisben) {
        this.fechaSisben = fechaSisben;
    }

    public String getPuntajeSisben() {
        return puntajeSisben;
    }

    public void setPuntajeSisben(String puntajeSisben) {
        this.puntajeSisben = puntajeSisben;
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

    public String getCodigoSexo() {
        return codigoSexo;
    }

    public void setCodigoSexo(String codigoSexo) {
        this.codigoSexo = codigoSexo;
    }

    public String getSexoDescripcion() {
        return sexoDescripcion;
    }

    public void setSexoDescripcion(String sexoDescripcion) {
        this.sexoDescripcion = sexoDescripcion;
    }

   

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getEstadoCivilDescripcion() {
        return estadoCivilDescripcion;
    }

    public void setEstadoCivilDescripcion(String estadoCivilDescripcion) {
        this.estadoCivilDescripcion = estadoCivilDescripcion;
    }

    public int getPlanCodigo() {
        return planCodigo;
    }

    public void setPlanCodigo(int planCodigo) {
        this.planCodigo = planCodigo;
    }

    public boolean isCarnetizado() {
        return carnetizado;
    }

    public void setCarnetizado(boolean carnetizado) {
        this.carnetizado = carnetizado;
    }

    public int getGrupoEtnicoCodigo() {
        return grupoEtnicoCodigo;
    }

    public void setGrupoEtnicoCodigo(int grupoEtnicoCodigo) {
        this.grupoEtnicoCodigo = grupoEtnicoCodigo;
    }

    public boolean isDiscapacidad() {
        return discapacidad;
    }

    public void setDiscapacidad(boolean discapacidad) {
        this.discapacidad = discapacidad;
    }

    public int getEstadoCivilCodigo() {
        return estadoCivilCodigo;
    }

    public void setEstadoCivilCodigo(int estadoCivilCodigo) {
        this.estadoCivilCodigo = estadoCivilCodigo;
    }

    public String getConsecutivo() {
        return consecutivo;
    }

    public void setConsecutivo(String consecutivo) {
        this.consecutivo = consecutivo;
    }

    public int getCodigoBarrio() {
        return codigoBarrio;
    }

    public void setCodigoBarrio(int codigoBarrio) {
        this.codigoBarrio = codigoBarrio;
    }

    public int getLocalCodigo() {
        return localCodigo;
    }

    public void setLocalCodigo(int localCodigo) {
        this.localCodigo = localCodigo;
    }

    public int getCodigoCiudad() {
        return codigoCiudad;
    }

    public void setCodigoCiudad(int codigoCiudad) {
        this.codigoCiudad = codigoCiudad;
    }

    public int getCodigoDepartamento() {
        return codigoDepartamento;
    }

    public void setCodigoDepartamento(int codigoDepartamento) {
        this.codigoDepartamento = codigoDepartamento;
    }

    public String getCodigoZona() {
        return codigoZona;
    }

    public void setCodigoZona(String codigoZona) {
        this.codigoZona = codigoZona;
    }

    public Date getFechaCarnetizado() {
        return fechaCarnetizado;
    }

    public void setFechaCarnetizado(Date fechaCarnetizado) {
        this.fechaCarnetizado = fechaCarnetizado;
    }

  
  
   
  
    public String getMunicipioContrato() {
        return municipioContrato;
    }

    public void setMunicipioContrato(String municipioContrato) {
        this.municipioContrato = municipioContrato;
    }

    public String getCabezaFamiliaTipoDocumento() {
        return cabezaFamiliaTipoDocumento;
    }

    public void setCabezaFamiliaTipoDocumento(String cabezaFamiliaTipoDocumento) {
        this.cabezaFamiliaTipoDocumento = cabezaFamiliaTipoDocumento;
    }

    public String getCabezaFamiliaDocumento() {
        return cabezaFamiliaDocumento;
    }

    public void setCabezaFamiliaDocumento(String cabezaFamiliaDocumento) {
        this.cabezaFamiliaDocumento = cabezaFamiliaDocumento;
    }

    public String getPoblacionGrupo() {
        return poblacionGrupo;
    }

    public void setPoblacionGrupo(String poblacionGrupo) {
        this.poblacionGrupo = poblacionGrupo;
    }

    public Date getFechaAfilSGSS() {
        return fechaAfilSGSS;
    }

    public void setFechaAfilSGSS(Date fechaAfilSGSS) {
        this.fechaAfilSGSS = fechaAfilSGSS;
    }

    public String getDiscapacidadTipo() {
        return discapacidadTipo;
    }

    public void setDiscapacidadTipo(String discapacidadTipo) {
        this.discapacidadTipo = discapacidadTipo;
    }

    public String getEmail2() {
        return email2;
    }

    public void setEmail2(String email2) {
        this.email2 = email2;
    }

    public String getNivelSisben() {
        return nivelSisben;
    }

    public void setNivelSisben(String nivelSisben) {
        this.nivelSisben = nivelSisben;
    }

    public int getTipoAfiliadoCodigo() {
        return tipoAfiliadoCodigo;
    }

    public void setTipoAfiliadoCodigo(int tipoAfiliadoCodigo) {
        this.tipoAfiliadoCodigo = tipoAfiliadoCodigo;
    }

    public Date getFechaAfiliadoAdministradora() {
        return fechaAfiliadoAdministradora;
    }

    public void setFechaAfiliadoAdministradora(Date fechaAfiliadoAdministradora) {
        this.fechaAfiliadoAdministradora = fechaAfiliadoAdministradora;
    }

    public Date getFechaRetiro() {
        return fechaRetiro;
    }

    public void setFechaRetiro(Date fechaRetiro) {
        this.fechaRetiro = fechaRetiro;
    }

    public String getBeneficiarioMayor18() {
        return beneficiarioMayor18;
    }

    public void setBeneficiarioMayor18(String beneficiarioMayor18) {
        this.beneficiarioMayor18 = beneficiarioMayor18;
    }

    public String getOrigenAfiliadoCodigo() {
        return origenAfiliadoCodigo;
    }

    public void setOrigenAfiliadoCodigo(String origenAfiliadoCodigo) {
        this.origenAfiliadoCodigo = origenAfiliadoCodigo;
    }

    public int getEstadoAfiliadoCodigo() {
        return estadoAfiliadoCodigo;
    }

    public void setEstadoAfiliadoCodigo(int estadoAfiliadoCodigo) {
        this.estadoAfiliadoCodigo = estadoAfiliadoCodigo;
    }

    public int getCausaEstadoCodigo() {
        return causaEstadoCodigo;
    }

    public void setCausaEstadoCodigo(int causaEstadoCodigo) {
        this.causaEstadoCodigo = causaEstadoCodigo;
    }

    public int getParentescoCodigo() {
        return parentescoCodigo;
    }

    public void setParentescoCodigo(int parentescoCodigo) {
        this.parentescoCodigo = parentescoCodigo;
    }

    public String getModeloLiquidacion() {
        return modeloLiquidacion;
    }

    public void setModeloLiquidacion(String modeloLiquidacion) {
        this.modeloLiquidacion = modeloLiquidacion;
    }

    public String getSubsidioParcial() {
        return subsidioParcial;
    }

    public void setSubsidioParcial(String subsidioParcial) {
        this.subsidioParcial = subsidioParcial;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

      public void setEntidadAnteriorCodigo(String entidadAnteriorCodigo) {
        this.entidadAnteriorCodigo = entidadAnteriorCodigo;
    }

    public String getEntidadAnteriorCodigo() {
        return entidadAnteriorCodigo;
    }

    public String getEntidadPensionalCodigo() {
        return entidadPensionalCodigo;
    }

    public void setEntidadPensionalCodigo(String entidadPensionalCodigo) {
        this.entidadPensionalCodigo = entidadPensionalCodigo;
    }

    public Date getFechaRegistroSistema() {
        return fechaRegistroSistema;
    }

    public void setFechaRegistroSistema(Date fechaRegistroSistema) {
        this.fechaRegistroSistema = fechaRegistroSistema;
    }

    public Date getFechaActivacion() {
        return fechaActivacion;
    }

    public void setFechaActivacion(Date fechaActivacion) {
        this.fechaActivacion = fechaActivacion;
    }

    public String getEpsCodigo() {
        return epsCodigo;
    }

    public void setEpsCodigo(String epsCodigo) {
        this.epsCodigo = epsCodigo;
    }

    public int getRegionalCodigo() {
        return regionalCodigo;
    }

    public void setRegionalCodigo(int regionalCodigo) {
        this.regionalCodigo = regionalCodigo;
    }

    public String getIpsCodigo() {
        return ipsCodigo;
    }

    public void setIpsCodigo(String ipsCodigo) {
        this.ipsCodigo = ipsCodigo;
    }

    public int getIpsSedeCodigo() {
        return ipsSedeCodigo;
    }

    public void setIpsSedeCodigo(int ipsSedeCodigo) {
        this.ipsSedeCodigo = ipsSedeCodigo;
    }

    public String getContratoMunicipioLegal() {
        return contratoMunicipioLegal;
    }

    public void setContratoMunicipioLegal(String contratoMunicipioLegal) {
        this.contratoMunicipioLegal = contratoMunicipioLegal;
    }

    public int getCiudadCXMCodigo() {
        return ciudadCXMCodigo;
    }

    public void setCiudadCXMCodigo(int ciudadCXMCodigo) {
        this.ciudadCXMCodigo = ciudadCXMCodigo;
    }

    public int getDepartamentoCXMCodigo() {
        return departamentoCXMCodigo;
    }

    public void setDepartamentoCXMCodigo(int departamentoCXMCodigo) {
        this.departamentoCXMCodigo = departamentoCXMCodigo;
    }

    public String getCrecfi() {
        return crecfi;
    }

    public void setCrecfi(String crecfi) {
        this.crecfi = crecfi;
    }

    public int getCategoriaCodigo() {
        return categoriaCodigo;
    }

    public void setCategoriaCodigo(int categoriaCodigo) {
        this.categoriaCodigo = categoriaCodigo;
    }

    public String getCiudadCXMNombre() {
        return ciudadCXMNombre;
    }

    public void setCiudadCXMNombre(String ciudadCXMNombre) {
        this.ciudadCXMNombre = ciudadCXMNombre;
    }

    public int getRegionalCXMCodigo() {
        return regionalCXMCodigo;
    }

    public void setRegionalCXMCodigo(int regionalCXMCodigo) {
        this.regionalCXMCodigo = regionalCXMCodigo;
    }

    public String getCiudadDescripcion() {
        return ciudadDescripcion;
    }

    public void setCiudadDescripcion(String ciudadDescripcion) {
        this.ciudadDescripcion = ciudadDescripcion;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public boolean isTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(boolean tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public int getIpsCiudadCodigo() {
        return ipsCiudadCodigo;
    }

    public void setIpsCiudadCodigo(int ipsCiudadCodigo) {
        this.ipsCiudadCodigo = ipsCiudadCodigo;
    }

    public String getSedeNombre() {
        return sedeNombre;
    }

    public void setSedeNombre(String sedeNombre) {
        this.sedeNombre = sedeNombre;
    }

    public int getIpsDepartamentoCodigo() {
        return ipsDepartamentoCodigo;
    }

    public void setIpsDepartamentoCodigo(int ipsDepartamentoCodigo) {
        this.ipsDepartamentoCodigo = ipsDepartamentoCodigo;
    }

    public String getDepartamentoCXMNombre() {
        return departamentoCXMNombre;
    }

    public void setDepartamentoCXMNombre(String departamentoCXMNombre) {
        this.departamentoCXMNombre = departamentoCXMNombre;
    }

    public String getBarrioDescripcion() {
        return barrioDescripcion;
    }

    public void setBarrioDescripcion(String barrioDescripcion) {
        this.barrioDescripcion = barrioDescripcion;
    }

    public String getLocalDescripcion() {
        return localDescripcion;
    }

    public void setLocalDescripcion(String localDescripcion) {
        this.localDescripcion = localDescripcion;
    }

    public String getRegionCodigo() {
        return regionCodigo;
    }

    public void setRegionCodigo(String regionCodigo) {
        this.regionCodigo = regionCodigo;
    }

    public String getCiudadResidencia() {
        return ciudadResidencia;
    }

    public void setCiudadResidencia(String ciudadResidencia) {
        this.ciudadResidencia = ciudadResidencia;
    }

    public String getDepartamentoResidencia() {
        return departamentoResidencia;
    }

    public void setDepartamentoResidencia(String departamentoResidencia) {
        this.departamentoResidencia = departamentoResidencia;
    }

    public String getEstadoAfiliadoDescripcion() {
        return estadoAfiliadoDescripcion;
    }

    public void setEstadoAfiliadoDescripcion(String estadoAfiliadoDescripcion) {
        this.estadoAfiliadoDescripcion = estadoAfiliadoDescripcion;
    }

    public String getCausaDescripcion() {
        return causaDescripcion;
    }

    public void setCausaDescripcion(String causaDescripcion) {
        this.causaDescripcion = causaDescripcion;
    }

    public String getParentescoDescripcion() {
        return parentescoDescripcion;
    }

    public void setParentescoDescripcion(String parentescoDescripcion) {
        this.parentescoDescripcion = parentescoDescripcion;
    }

    public String getEstadoCarnetDescripcion() {
        return estadoCarnetDescripcion;
    }

    public void setEstadoCarnetDescripcion(String estadoCarnetDescripcion) {
        this.estadoCarnetDescripcion = estadoCarnetDescripcion;
    }

    public String getEstadoCarnet() {
        return estadoCarnet;
    }

    public void setEstadoCarnet(String estadoCarnet) {
        this.estadoCarnet = estadoCarnet;
    }

    public String getIpsTipoDocumento() {
        return ipsTipoDocumento;
    }

    public void setIpsTipoDocumento(String ipsTipoDocumento) {
        this.ipsTipoDocumento = ipsTipoDocumento;
    }

    public String getIpsTipoDocumentoDescripcion() {
        return ipsTipoDocumentoDescripcion;
    }

    public void setIpsTipoDocumentoDescripcion(String ipsTipoDocumentoDescripcion) {
        this.ipsTipoDocumentoDescripcion = ipsTipoDocumentoDescripcion;
    }

    public String getPlanDescripcion() {
        return planDescripcion;
    }

    public void setPlanDescripcion(String planDescripcion) {
        this.planDescripcion = planDescripcion;
    }

    public String getEpsNombre() {
        return epsNombre;
    }

    public void setEpsNombre(String epsNombre) {
        this.epsNombre = epsNombre;
    }

    public String getZonaDescripcion() {
        return zonaDescripcion;
    }

    public void setZonaDescripcion(String zonaDescripcion) {
        this.zonaDescripcion = zonaDescripcion;
    }

    public String getOrigenAfiliadioDescripcion() {
        return origenAfiliadioDescripcion;
    }

    public void setOrigenAfiliadioDescripcion(String origenAfiliadioDescripcion) {
        this.origenAfiliadioDescripcion = origenAfiliadioDescripcion;
    }

    public String getCategoriaDescripcion() {
        return categoriaDescripcion;
    }

    public void setCategoriaDescripcion(String categoriaDescripcion) {
        this.categoriaDescripcion = categoriaDescripcion;
    }

    public String getAplicaSubsidioParcial() {
        return aplicaSubsidioParcial;
    }

    public void setAplicaSubsidioParcial(String aplicaSubsidioParcial) {
        this.aplicaSubsidioParcial = aplicaSubsidioParcial;
    }

    public String getEntidadPencionalDescripcion() {
        return entidadPencionalDescripcion;
    }

    public void setEntidadPencionalDescripcion(String entidadPencionalDescripcion) {
        this.entidadPencionalDescripcion = entidadPencionalDescripcion;
    }

    public String getDiscapacidadDescripcion() {
        return discapacidadDescripcion;
    }

    public void setDiscapacidadDescripcion(String discapacidadDescripcion) {
        this.discapacidadDescripcion = discapacidadDescripcion;
    }

    public String getDiscapacidad2Descripcion() {
        return discapacidad2Descripcion;
    }

    public void setDiscapacidad2Descripcion(String discapacidad2Descripcion) {
        this.discapacidad2Descripcion = discapacidad2Descripcion;
    }

    public String getNivelSisbenEs() {
        return nivelSisbenEs;
    }

    public void setNivelSisbenEs(String nivelSisbenEs) {
        this.nivelSisbenEs = nivelSisbenEs;
    }

    public String getNivelSisbenDescripcion() {
        return nivelSisbenDescripcion;
    }

    public void setNivelSisbenDescripcion(String nivelSisbenDescripcion) {
        this.nivelSisbenDescripcion = nivelSisbenDescripcion;
    }

    public boolean isAfiliadoAsociado() {
        return afiliadoAsociado;
    }

    public void setAfiliadoAsociado(boolean afiliadoAsociado) {
        this.afiliadoAsociado = afiliadoAsociado;
    }

    public String getTipoAfiliadoDescripcion() {
        return tipoAfiliadoDescripcion;
    }

    public void setTipoAfiliadoDescripcion(String tipoAfiliadoDescripcion) {
        this.tipoAfiliadoDescripcion = tipoAfiliadoDescripcion;
    }

    public boolean isBDUA() {
        return BDUA;
    }

    public void setBDUA(boolean BDUA) {
        this.BDUA = BDUA;
    }

    public String getBDUADescripcion() {
        return BDUADescripcion;
    }

    public void setBDUADescripcion(String BDUADescripcion) {
        this.BDUADescripcion = BDUADescripcion;
    }

    public int getDepartamentoNacimientoCodigo() {
        return departamentoNacimientoCodigo;
    }

    public void setDepartamentoNacimientoCodigo(int departamentoNacimientoCodigo) {
        this.departamentoNacimientoCodigo = departamentoNacimientoCodigo;
    }

    public int getCiudadNacimientoCodigo() {
        return ciudadNacimientoCodigo;
    }

    public void setCiudadNacimientoCodigo(int ciudadNacimientoCodigo) {
        this.ciudadNacimientoCodigo = ciudadNacimientoCodigo;
    }

    public String getCabildo() {
        return cabildo;
    }

    public void setCabildo(String cabildo) {
        this.cabildo = cabildo;
    }

    public String getComunidad() {
        return comunidad;
    }

    public void setComunidad(String comunidad) {
        this.comunidad = comunidad;
    }

    public String getIpsPortabilidad() {
        return ipsPortabilidad;
    }

    public void setIpsPortabilidad(String ipsPortabilidad) {
        this.ipsPortabilidad = ipsPortabilidad;
    }

    public String getEmigracionDescripcion() {
        return emigracionDescripcion;
    }

    public void setEmigracionDescripcion(String emigracionDescripcion) {
        this.emigracionDescripcion = emigracionDescripcion;
    }

    public Date getFechaSistemaPortabilidad() {
        return fechaSistemaPortabilidad;
    }

    public void setFechaSistemaPortabilidad(Date fechaSistemaPortabilidad) {
        this.fechaSistemaPortabilidad = fechaSistemaPortabilidad;
    }

    public String getCarnetizadoEs() {
        return carnetizadoEs;
    }

    public void setCarnetizadoEs(String carnetizadoEs) {
        this.carnetizadoEs = carnetizadoEs;
    }

    public String getGrupoEtnico() {
        return grupoEtnico;
    }

    public void setGrupoEtnico(String grupoEtnico) {
        this.grupoEtnico = grupoEtnico;
    }

    public String getGrupoPoblacionalEs() {
        return grupoPoblacionalEs;
    }

    public void setGrupoPoblacionalEs(String grupoPoblacionalEs) {
        this.grupoPoblacionalEs = grupoPoblacionalEs;
    }

    public String getDepartamentoEs() {
        return departamentoEs;
    }

    public void setDepartamentoEs(String departamentoEs) {
        this.departamentoEs = departamentoEs;
    }

    public String getVictima() {
        return victima;
    }

    public void setVictima(String victima) {
        this.victima = victima;
    }

    public boolean isConsecutivoHistoria() {
        return consecutivoHistoria;
    }

    public void setConsecutivoHistoria(boolean consecutivoHistoria) {
        this.consecutivoHistoria = consecutivoHistoria;
    }

    public String getPrefijoMunicipio() {
        return prefijoMunicipio;
    }

    public void setPrefijoMunicipio(String prefijoMunicipio) {
        this.prefijoMunicipio = prefijoMunicipio;
    }

    public String getPrefijoDepartamento() {
        return prefijoDepartamento;
    }

    public void setPrefijoDepartamento(String prefijoDepartamento) {
        this.prefijoDepartamento = prefijoDepartamento;
    }

    public int getCodigoMunicipioAfiliacion() {
        return codigoMunicipioAfiliacion;
    }

    public void setCodigoMunicipioAfiliacion(int codigoMunicipioAfiliacion) {
        this.codigoMunicipioAfiliacion = codigoMunicipioAfiliacion;
    }

    public String getPrefijoMunicipioAfiliacion() {
        return prefijoMunicipioAfiliacion;
    }

    public void setPrefijoMunicipioAfiliacion(String prefijoMunicipioAfiliacion) {
        this.prefijoMunicipioAfiliacion = prefijoMunicipioAfiliacion;
    }

    public int getCodigoDepartamentoAfiliacion() {
        return codigoDepartamentoAfiliacion;
    }

    public void setCodigoDepartamentoAfiliacion(int codigoDepartamentoAfiliacion) {
        this.codigoDepartamentoAfiliacion = codigoDepartamentoAfiliacion;
    }

    public String getPrefijoDepartamentoAfiliacion() {
        return prefijoDepartamentoAfiliacion;
    }

    public void setPrefijoDepartamentoAfiliacion(String prefijoDepartamentoAfiliacion) {
        this.prefijoDepartamentoAfiliacion = prefijoDepartamentoAfiliacion;
    }
}
