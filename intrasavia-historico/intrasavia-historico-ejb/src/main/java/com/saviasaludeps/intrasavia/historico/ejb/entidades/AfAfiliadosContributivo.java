/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "af_afiliados_contributivo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfAfiliadosContributivo.findAll", query = "SELECT a FROM AfAfiliadosContributivo a"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByIdAfiliadosContributivo", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.idAfiliadosContributivo = :idAfiliadosContributivo"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByContratoAfil", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByTipoAfiliado", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.tipoAfiliado = :tipoAfiliado"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByTipoTraslado", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.tipoTraslado = :tipoTraslado"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByTipoCotizante", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.tipoCotizante = :tipoCotizante"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByCotizantePrincipal", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.cotizantePrincipal = :cotizantePrincipal"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByCodTipoDocumentoAportante", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.codTipoDocumentoAportante = :codTipoDocumentoAportante"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByDocumentoAportante", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.documentoAportante = :documentoAportante"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByDigitoVerificacion", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.digitoVerificacion = :digitoVerificacion"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByActividadEconomica", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.actividadEconomica = :actividadEconomica"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByCodTipoDocumentoCotizante", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.codTipoDocumentoCotizante = :codTipoDocumentoCotizante"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByDocumentoCotizante", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.documentoCotizante = :documentoCotizante"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByParentesco", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.parentesco = :parentesco"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByFecMovilidadContributivo", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.fecMovilidadContributivo = :fecMovilidadContributivo"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByCondicionBeneficiarioMayor18", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.condicionBeneficiarioMayor18 = :condicionBeneficiarioMayor18"),
    @NamedQuery(name = "AfAfiliadosContributivo.findBySalario", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.salario = :salario"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByEstadoRegimenContributivo", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.estadoRegimenContributivo = :estadoRegimenContributivo"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByPorcDiscapacidadContributivo", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.porcDiscapacidadContributivo = :porcDiscapacidadContributivo"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByFecMovilidadSubsidiado", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.fecMovilidadSubsidiado = :fecMovilidadSubsidiado"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByObsContributivo", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.obsContributivo = :obsContributivo"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByCargo", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.cargo = :cargo"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByTipoContrato", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.tipoContrato = :tipoContrato"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByAdministradoraRiesgoLaboral", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.administradoraRiesgoLaboral = :administradoraRiesgoLaboral"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByFondoPension", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.fondoPension = :fondoPension"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByCodMunicipioDesempenaCargo", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.codMunicipioDesempenaCargo = :codMunicipioDesempenaCargo"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByProductorAgropecuario", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.productorAgropecuario = :productorAgropecuario"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByViviendaPropia", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.viviendaPropia = :viviendaPropia"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByNivelEducativo", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.nivelEducativo = :nivelEducativo"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByUltimoAnoAprobado", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.ultimoAnoAprobado = :ultimoAnoAprobado"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByFecInicioLaboral", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.fecInicioLaboral = :fecInicioLaboral"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByUpcAdicional", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.upcAdicional = :upcAdicional"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByValorIbc", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.valorIbc = :valorIbc"),
    @NamedQuery(name = "AfAfiliadosContributivo.findByValorCotizacion", query = "SELECT a FROM AfAfiliadosContributivo a WHERE a.valorCotizacion = :valorCotizacion")})
public class AfAfiliadosContributivo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_afiliados_contributivo")
    private Integer idAfiliadosContributivo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 100)
    @Column(name = "tipo_afiliado")
    private String tipoAfiliado;
    @Size(max = 500)
    @Column(name = "tipo_traslado")
    private String tipoTraslado;
    @Size(max = 200)
    @Column(name = "tipo_cotizante")
    private String tipoCotizante;
    @Size(max = 2)
    @Column(name = "cotizante_principal")
    private String cotizantePrincipal;
    @Size(max = 3)
    @Column(name = "cod_tipo_documento_aportante")
    private String codTipoDocumentoAportante;
    @Size(max = 20)
    @Column(name = "documento_aportante")
    private String documentoAportante;
    @Column(name = "digito_verificacion")
    private Character digitoVerificacion;
    @Size(max = 500)
    @Column(name = "actividad_economica")
    private String actividadEconomica;
    @Size(max = 3)
    @Column(name = "cod_tipo_documento_cotizante")
    private String codTipoDocumentoCotizante;
    @Size(max = 20)
    @Column(name = "documento_cotizante")
    private String documentoCotizante;
    @Size(max = 50)
    @Column(name = "parentesco")
    private String parentesco;
    @Column(name = "fec_movilidad_contributivo")
    @Temporal(TemporalType.DATE)
    private Date fecMovilidadContributivo;
    @Size(max = 100)
    @Column(name = "condicion_beneficiario_mayor_18")
    private String condicionBeneficiarioMayor18;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "salario")
    private BigDecimal salario;
    @Size(max = 10)
    @Column(name = "estado_regimen_contributivo")
    private String estadoRegimenContributivo;
    @Column(name = "porc_discapacidad_contributivo")
    private Double porcDiscapacidadContributivo;
    @Column(name = "fec_movilidad_subsidiado")
    @Temporal(TemporalType.DATE)
    private Date fecMovilidadSubsidiado;
    @Size(max = 1000)
    @Column(name = "obs_contributivo")
    private String obsContributivo;
    @Size(max = 100)
    @Column(name = "cargo")
    private String cargo;
    @Size(max = 50)
    @Column(name = "tipo_contrato")
    private String tipoContrato;
    @Size(max = 100)
    @Column(name = "administradora_riesgo_laboral")
    private String administradoraRiesgoLaboral;
    @Size(max = 100)
    @Column(name = "fondo_pension")
    private String fondoPension;
    @Size(max = 5)
    @Column(name = "cod_municipio_desempena_cargo")
    private String codMunicipioDesempenaCargo;
    @Size(max = 2)
    @Column(name = "productor_agropecuario")
    private String productorAgropecuario;
    @Size(max = 2)
    @Column(name = "vivienda_propia")
    private String viviendaPropia;
    @Size(max = 50)
    @Column(name = "nivel_educativo")
    private String nivelEducativo;
    @Size(max = 100)
    @Column(name = "ultimo_ano_aprobado")
    private String ultimoAnoAprobado;
    @Column(name = "fec_inicio_laboral")
    @Temporal(TemporalType.DATE)
    private Date fecInicioLaboral;
    @Column(name = "upc_adicional")
    private BigDecimal upcAdicional;
    @Column(name = "valor_ibc")
    private BigDecimal valorIbc;
    @Column(name = "valor_cotizacion")
    private BigDecimal valorCotizacion;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne(fetch = FetchType.LAZY)
    private AfAfiliados idAfiliado;
    @JoinColumn(name = "id_tipo_discapacidad", referencedColumnName = "id_tipo_discapacidad")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaTiposDiscapacidades idTipoDiscapacidad;

    public AfAfiliadosContributivo() {
    }

    public AfAfiliadosContributivo(Integer idAfiliadosContributivo) {
        this.idAfiliadosContributivo = idAfiliadosContributivo;
    }

    public AfAfiliadosContributivo(Integer idAfiliadosContributivo, String contratoAfil) {
        this.idAfiliadosContributivo = idAfiliadosContributivo;
        this.contratoAfil = contratoAfil;
    }

    public Integer getIdAfiliadosContributivo() {
        return idAfiliadosContributivo;
    }

    public void setIdAfiliadosContributivo(Integer idAfiliadosContributivo) {
        this.idAfiliadosContributivo = idAfiliadosContributivo;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getTipoAfiliado() {
        return tipoAfiliado;
    }

    public void setTipoAfiliado(String tipoAfiliado) {
        this.tipoAfiliado = tipoAfiliado;
    }

    public String getTipoTraslado() {
        return tipoTraslado;
    }

    public void setTipoTraslado(String tipoTraslado) {
        this.tipoTraslado = tipoTraslado;
    }

    public String getTipoCotizante() {
        return tipoCotizante;
    }

    public void setTipoCotizante(String tipoCotizante) {
        this.tipoCotizante = tipoCotizante;
    }

    public String getCotizantePrincipal() {
        return cotizantePrincipal;
    }

    public void setCotizantePrincipal(String cotizantePrincipal) {
        this.cotizantePrincipal = cotizantePrincipal;
    }

    public String getCodTipoDocumentoAportante() {
        return codTipoDocumentoAportante;
    }

    public void setCodTipoDocumentoAportante(String codTipoDocumentoAportante) {
        this.codTipoDocumentoAportante = codTipoDocumentoAportante;
    }

    public String getDocumentoAportante() {
        return documentoAportante;
    }

    public void setDocumentoAportante(String documentoAportante) {
        this.documentoAportante = documentoAportante;
    }

    public Character getDigitoVerificacion() {
        return digitoVerificacion;
    }

    public void setDigitoVerificacion(Character digitoVerificacion) {
        this.digitoVerificacion = digitoVerificacion;
    }

    public String getActividadEconomica() {
        return actividadEconomica;
    }

    public void setActividadEconomica(String actividadEconomica) {
        this.actividadEconomica = actividadEconomica;
    }

    public String getCodTipoDocumentoCotizante() {
        return codTipoDocumentoCotizante;
    }

    public void setCodTipoDocumentoCotizante(String codTipoDocumentoCotizante) {
        this.codTipoDocumentoCotizante = codTipoDocumentoCotizante;
    }

    public String getDocumentoCotizante() {
        return documentoCotizante;
    }

    public void setDocumentoCotizante(String documentoCotizante) {
        this.documentoCotizante = documentoCotizante;
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }

    public Date getFecMovilidadContributivo() {
        return fecMovilidadContributivo;
    }

    public void setFecMovilidadContributivo(Date fecMovilidadContributivo) {
        this.fecMovilidadContributivo = fecMovilidadContributivo;
    }

    public String getCondicionBeneficiarioMayor18() {
        return condicionBeneficiarioMayor18;
    }

    public void setCondicionBeneficiarioMayor18(String condicionBeneficiarioMayor18) {
        this.condicionBeneficiarioMayor18 = condicionBeneficiarioMayor18;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getEstadoRegimenContributivo() {
        return estadoRegimenContributivo;
    }

    public void setEstadoRegimenContributivo(String estadoRegimenContributivo) {
        this.estadoRegimenContributivo = estadoRegimenContributivo;
    }

    public Double getPorcDiscapacidadContributivo() {
        return porcDiscapacidadContributivo;
    }

    public void setPorcDiscapacidadContributivo(Double porcDiscapacidadContributivo) {
        this.porcDiscapacidadContributivo = porcDiscapacidadContributivo;
    }

    public Date getFecMovilidadSubsidiado() {
        return fecMovilidadSubsidiado;
    }

    public void setFecMovilidadSubsidiado(Date fecMovilidadSubsidiado) {
        this.fecMovilidadSubsidiado = fecMovilidadSubsidiado;
    }

    public String getObsContributivo() {
        return obsContributivo;
    }

    public void setObsContributivo(String obsContributivo) {
        this.obsContributivo = obsContributivo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public String getAdministradoraRiesgoLaboral() {
        return administradoraRiesgoLaboral;
    }

    public void setAdministradoraRiesgoLaboral(String administradoraRiesgoLaboral) {
        this.administradoraRiesgoLaboral = administradoraRiesgoLaboral;
    }

    public String getFondoPension() {
        return fondoPension;
    }

    public void setFondoPension(String fondoPension) {
        this.fondoPension = fondoPension;
    }

    public String getCodMunicipioDesempenaCargo() {
        return codMunicipioDesempenaCargo;
    }

    public void setCodMunicipioDesempenaCargo(String codMunicipioDesempenaCargo) {
        this.codMunicipioDesempenaCargo = codMunicipioDesempenaCargo;
    }

    public String getProductorAgropecuario() {
        return productorAgropecuario;
    }

    public void setProductorAgropecuario(String productorAgropecuario) {
        this.productorAgropecuario = productorAgropecuario;
    }

    public String getViviendaPropia() {
        return viviendaPropia;
    }

    public void setViviendaPropia(String viviendaPropia) {
        this.viviendaPropia = viviendaPropia;
    }

    public String getNivelEducativo() {
        return nivelEducativo;
    }

    public void setNivelEducativo(String nivelEducativo) {
        this.nivelEducativo = nivelEducativo;
    }

    public String getUltimoAnoAprobado() {
        return ultimoAnoAprobado;
    }

    public void setUltimoAnoAprobado(String ultimoAnoAprobado) {
        this.ultimoAnoAprobado = ultimoAnoAprobado;
    }

    public Date getFecInicioLaboral() {
        return fecInicioLaboral;
    }

    public void setFecInicioLaboral(Date fecInicioLaboral) {
        this.fecInicioLaboral = fecInicioLaboral;
    }

    public BigDecimal getUpcAdicional() {
        return upcAdicional;
    }

    public void setUpcAdicional(BigDecimal upcAdicional) {
        this.upcAdicional = upcAdicional;
    }

    public BigDecimal getValorIbc() {
        return valorIbc;
    }

    public void setValorIbc(BigDecimal valorIbc) {
        this.valorIbc = valorIbc;
    }

    public BigDecimal getValorCotizacion() {
        return valorCotizacion;
    }

    public void setValorCotizacion(BigDecimal valorCotizacion) {
        this.valorCotizacion = valorCotizacion;
    }

    public AfAfiliados getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(AfAfiliados idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public MaTiposDiscapacidades getIdTipoDiscapacidad() {
        return idTipoDiscapacidad;
    }

    public void setIdTipoDiscapacidad(MaTiposDiscapacidades idTipoDiscapacidad) {
        this.idTipoDiscapacidad = idTipoDiscapacidad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAfiliadosContributivo != null ? idAfiliadosContributivo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfAfiliadosContributivo)) {
            return false;
        }
        AfAfiliadosContributivo other = (AfAfiliadosContributivo) object;
        if ((this.idAfiliadosContributivo == null && other.idAfiliadosContributivo != null) || (this.idAfiliadosContributivo != null && !this.idAfiliadosContributivo.equals(other.idAfiliadosContributivo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliadosContributivo[ idAfiliadosContributivo=" + idAfiliadosContributivo + " ]";
    }
    
}
