/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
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
@Table(name = "af_afiliados_plan")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfAfiliadosPlan.findAll", query = "SELECT a FROM AfAfiliadosPlan a"),
    @NamedQuery(name = "AfAfiliadosPlan.findByIdAfiliadosPlan", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.idAfiliadosPlan = :idAfiliadosPlan"),
    @NamedQuery(name = "AfAfiliadosPlan.findByContratoAfil", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfAfiliadosPlan.findByNomRegional", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.nomRegional = :nomRegional"),
    @NamedQuery(name = "AfAfiliadosPlan.findByEqu1149Estadoafil", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.equ1149Estadoafil = :equ1149Estadoafil"),
    @NamedQuery(name = "AfAfiliadosPlan.findByDescEstadoAfiliado", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.descEstadoAfiliado = :descEstadoAfiliado"),
    @NamedQuery(name = "AfAfiliadosPlan.findByCodHabilitacionIpsPrimaria", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.codHabilitacionIpsPrimaria = :codHabilitacionIpsPrimaria"),
    @NamedQuery(name = "AfAfiliadosPlan.findByDescCausa", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.descCausa = :descCausa"),
    @NamedQuery(name = "AfAfiliadosPlan.findByCodEps", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.codEps = :codEps"),
    @NamedQuery(name = "AfAfiliadosPlan.findByEntidadPensional", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.entidadPensional = :entidadPensional"),
    @NamedQuery(name = "AfAfiliadosPlan.findByEntidadAnterior", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.entidadAnterior = :entidadAnterior"),
    @NamedQuery(name = "AfAfiliadosPlan.findByTipoUsuario", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.tipoUsuario = :tipoUsuario"),
    @NamedQuery(name = "AfAfiliadosPlan.findByTipoContratoAfiliado", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.tipoContratoAfiliado = :tipoContratoAfiliado"),
    @NamedQuery(name = "AfAfiliadosPlan.findByTipoAfiliado", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.tipoAfiliado = :tipoAfiliado"),
    @NamedQuery(name = "AfAfiliadosPlan.findByIngBaseCotizacion", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.ingBaseCotizacion = :ingBaseCotizacion"),
    @NamedQuery(name = "AfAfiliadosPlan.findByParentesco", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.parentesco = :parentesco"),
    @NamedQuery(name = "AfAfiliadosPlan.findByFechaAfiliacionEps", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.fechaAfiliacionEps = :fechaAfiliacionEps"),
    @NamedQuery(name = "AfAfiliadosPlan.findByTiempoAfil", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.tiempoAfil = :tiempoAfil"),
    @NamedQuery(name = "AfAfiliadosPlan.findByDescuentoAfil", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.descuentoAfil = :descuentoAfil"),
    @NamedQuery(name = "AfAfiliadosPlan.findByOrigenAfiliado", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.origenAfiliado = :origenAfiliado"),
    @NamedQuery(name = "AfAfiliadosPlan.findByAfiliadoMayor18Anios", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.afiliadoMayor18Anios = :afiliadoMayor18Anios"),
    @NamedQuery(name = "AfAfiliadosPlan.findByModeloLiquidacion", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.modeloLiquidacion = :modeloLiquidacion"),
    @NamedQuery(name = "AfAfiliadosPlan.findByModalidadDeCobro", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.modalidadDeCobro = :modalidadDeCobro"),
    @NamedQuery(name = "AfAfiliadosPlan.findBySubsidioParcial", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.subsidioParcial = :subsidioParcial"),
    @NamedQuery(name = "AfAfiliadosPlan.findByObs", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.obs = :obs"),
    @NamedQuery(name = "AfAfiliadosPlan.findByExisteEnBdua", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.existeEnBdua = :existeEnBdua"),
    @NamedQuery(name = "AfAfiliadosPlan.findByAfiliadoAsociado", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.afiliadoAsociado = :afiliadoAsociado"),
    @NamedQuery(name = "AfAfiliadosPlan.findByFecVencimiento", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.fecVencimiento = :fecVencimiento"),
    @NamedQuery(name = "AfAfiliadosPlan.findByFecRegistroSistema", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.fecRegistroSistema = :fecRegistroSistema"),
    @NamedQuery(name = "AfAfiliadosPlan.findByFecRetiro", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.fecRetiro = :fecRetiro"),
    @NamedQuery(name = "AfAfiliadosPlan.findByFecActivacion", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.fecActivacion = :fecActivacion"),
    @NamedQuery(name = "AfAfiliadosPlan.findByFecVerificacion", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.fecVerificacion = :fecVerificacion"),
    @NamedQuery(name = "AfAfiliadosPlan.findByRegimen", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.regimen = :regimen"),
    @NamedQuery(name = "AfAfiliadosPlan.findByIdDescCausa", query = "SELECT a FROM AfAfiliadosPlan a WHERE a.idDescCausa = :idDescCausa")})
public class AfAfiliadosPlan implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_afiliados_plan")
    private Integer idAfiliadosPlan;
    @Size(max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 30)
    @Column(name = "nom_regional")
    private String nomRegional;
    @Size(max = 2)
    @Column(name = "equ1149_estadoafil")
    private String equ1149Estadoafil;
    @Size(max = 40)
    @Column(name = "desc_estado_afiliado")
    private String descEstadoAfiliado;
    @Size(max = 13)
    @Column(name = "cod_habilitacion_ips_primaria")
    private String codHabilitacionIpsPrimaria;
    @Size(max = 80)
    @Column(name = "desc_causa")
    private String descCausa;
    @Size(max = 10)
    @Column(name = "cod_eps")
    private String codEps;
    @Size(max = 40)
    @Column(name = "entidad_pensional")
    private String entidadPensional;
    @Size(max = 10)
    @Column(name = "entidad_anterior")
    private String entidadAnterior;
    @Size(max = 40)
    @Column(name = "tipo_usuario")
    private String tipoUsuario;
    @Size(max = 40)
    @Column(name = "tipo_contrato_afiliado")
    private String tipoContratoAfiliado;
    @Size(max = 40)
    @Column(name = "tipo_afiliado")
    private String tipoAfiliado;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "ing_base_cotizacion")
    private Double ingBaseCotizacion;
    @Size(max = 50)
    @Column(name = "parentesco")
    private String parentesco;
    @Size(max = 10)
    @Column(name = "fecha_afiliacion_eps")
    private String fechaAfiliacionEps;
    @Column(name = "tiempo_afil")
    private Long tiempoAfil;
    @Column(name = "descuento_afil")
    private Long descuentoAfil;
    @Size(max = 50)
    @Column(name = "origen_afiliado")
    private String origenAfiliado;
    @Size(max = 50)
    @Column(name = "afiliado_mayor_18_anios")
    private String afiliadoMayor18Anios;
    @Size(max = 50)
    @Column(name = "modelo_liquidacion")
    private String modeloLiquidacion;
    @Size(max = 10)
    @Column(name = "modalidad_de_cobro")
    private String modalidadDeCobro;
    @Size(max = 2)
    @Column(name = "subsidio_parcial")
    private String subsidioParcial;
    @Size(max = 250)
    @Column(name = "obs")
    private String obs;
    @Size(max = 2)
    @Column(name = "existe_en_bdua")
    private String existeEnBdua;
    @Size(max = 50)
    @Column(name = "afiliado_asociado")
    private String afiliadoAsociado;
    @Column(name = "fec_vencimiento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecVencimiento;
    @Column(name = "fec_registro_sistema")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecRegistroSistema;
    @Column(name = "fec_retiro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecRetiro;
    @Column(name = "fec_activacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecActivacion;
    @Column(name = "fec_verificacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecVerificacion;
    @Size(max = 20)
    @Column(name = "regimen")
    private String regimen;
    @Column(name = "id_desc_causa")
    private Integer idDescCausa;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne(fetch = FetchType.LAZY)
    private AfAfiliados idAfiliado;
    @JoinColumn(name = "id_ips_sede", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSede;

    public AfAfiliadosPlan() {
    }

    public AfAfiliadosPlan(Integer idAfiliadosPlan) {
        this.idAfiliadosPlan = idAfiliadosPlan;
    }

    public Integer getIdAfiliadosPlan() {
        return idAfiliadosPlan;
    }

    public void setIdAfiliadosPlan(Integer idAfiliadosPlan) {
        this.idAfiliadosPlan = idAfiliadosPlan;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getNomRegional() {
        return nomRegional;
    }

    public void setNomRegional(String nomRegional) {
        this.nomRegional = nomRegional;
    }

    public String getEqu1149Estadoafil() {
        return equ1149Estadoafil;
    }

    public void setEqu1149Estadoafil(String equ1149Estadoafil) {
        this.equ1149Estadoafil = equ1149Estadoafil;
    }

    public String getDescEstadoAfiliado() {
        return descEstadoAfiliado;
    }

    public void setDescEstadoAfiliado(String descEstadoAfiliado) {
        this.descEstadoAfiliado = descEstadoAfiliado;
    }

    public String getCodHabilitacionIpsPrimaria() {
        return codHabilitacionIpsPrimaria;
    }

    public void setCodHabilitacionIpsPrimaria(String codHabilitacionIpsPrimaria) {
        this.codHabilitacionIpsPrimaria = codHabilitacionIpsPrimaria;
    }

    public String getDescCausa() {
        return descCausa;
    }

    public void setDescCausa(String descCausa) {
        this.descCausa = descCausa;
    }

    public String getCodEps() {
        return codEps;
    }

    public void setCodEps(String codEps) {
        this.codEps = codEps;
    }

    public String getEntidadPensional() {
        return entidadPensional;
    }

    public void setEntidadPensional(String entidadPensional) {
        this.entidadPensional = entidadPensional;
    }

    public String getEntidadAnterior() {
        return entidadAnterior;
    }

    public void setEntidadAnterior(String entidadAnterior) {
        this.entidadAnterior = entidadAnterior;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public String getTipoContratoAfiliado() {
        return tipoContratoAfiliado;
    }

    public void setTipoContratoAfiliado(String tipoContratoAfiliado) {
        this.tipoContratoAfiliado = tipoContratoAfiliado;
    }

    public String getTipoAfiliado() {
        return tipoAfiliado;
    }

    public void setTipoAfiliado(String tipoAfiliado) {
        this.tipoAfiliado = tipoAfiliado;
    }

    public Double getIngBaseCotizacion() {
        return ingBaseCotizacion;
    }

    public void setIngBaseCotizacion(Double ingBaseCotizacion) {
        this.ingBaseCotizacion = ingBaseCotizacion;
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }

    public String getFechaAfiliacionEps() {
        return fechaAfiliacionEps;
    }

    public void setFechaAfiliacionEps(String fechaAfiliacionEps) {
        this.fechaAfiliacionEps = fechaAfiliacionEps;
    }

    public Long getTiempoAfil() {
        return tiempoAfil;
    }

    public void setTiempoAfil(Long tiempoAfil) {
        this.tiempoAfil = tiempoAfil;
    }

    public Long getDescuentoAfil() {
        return descuentoAfil;
    }

    public void setDescuentoAfil(Long descuentoAfil) {
        this.descuentoAfil = descuentoAfil;
    }

    public String getOrigenAfiliado() {
        return origenAfiliado;
    }

    public void setOrigenAfiliado(String origenAfiliado) {
        this.origenAfiliado = origenAfiliado;
    }

    public String getAfiliadoMayor18Anios() {
        return afiliadoMayor18Anios;
    }

    public void setAfiliadoMayor18Anios(String afiliadoMayor18Anios) {
        this.afiliadoMayor18Anios = afiliadoMayor18Anios;
    }

    public String getModeloLiquidacion() {
        return modeloLiquidacion;
    }

    public void setModeloLiquidacion(String modeloLiquidacion) {
        this.modeloLiquidacion = modeloLiquidacion;
    }

    public String getModalidadDeCobro() {
        return modalidadDeCobro;
    }

    public void setModalidadDeCobro(String modalidadDeCobro) {
        this.modalidadDeCobro = modalidadDeCobro;
    }

    public String getSubsidioParcial() {
        return subsidioParcial;
    }

    public void setSubsidioParcial(String subsidioParcial) {
        this.subsidioParcial = subsidioParcial;
    }

    public String getObs() {
        return obs;
    }

    public void setObs(String obs) {
        this.obs = obs;
    }

    public String getExisteEnBdua() {
        return existeEnBdua;
    }

    public void setExisteEnBdua(String existeEnBdua) {
        this.existeEnBdua = existeEnBdua;
    }

    public String getAfiliadoAsociado() {
        return afiliadoAsociado;
    }

    public void setAfiliadoAsociado(String afiliadoAsociado) {
        this.afiliadoAsociado = afiliadoAsociado;
    }

    public Date getFecVencimiento() {
        return fecVencimiento;
    }

    public void setFecVencimiento(Date fecVencimiento) {
        this.fecVencimiento = fecVencimiento;
    }

    public Date getFecRegistroSistema() {
        return fecRegistroSistema;
    }

    public void setFecRegistroSistema(Date fecRegistroSistema) {
        this.fecRegistroSistema = fecRegistroSistema;
    }

    public Date getFecRetiro() {
        return fecRetiro;
    }

    public void setFecRetiro(Date fecRetiro) {
        this.fecRetiro = fecRetiro;
    }

    public Date getFecActivacion() {
        return fecActivacion;
    }

    public void setFecActivacion(Date fecActivacion) {
        this.fecActivacion = fecActivacion;
    }

    public Date getFecVerificacion() {
        return fecVerificacion;
    }

    public void setFecVerificacion(Date fecVerificacion) {
        this.fecVerificacion = fecVerificacion;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public Integer getIdDescCausa() {
        return idDescCausa;
    }

    public void setIdDescCausa(Integer idDescCausa) {
        this.idDescCausa = idDescCausa;
    }

    public AfAfiliados getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(AfAfiliados idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public CoIpsSedes getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(CoIpsSedes idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAfiliadosPlan != null ? idAfiliadosPlan.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfAfiliadosPlan)) {
            return false;
        }
        AfAfiliadosPlan other = (AfAfiliadosPlan) object;
        if ((this.idAfiliadosPlan == null && other.idAfiliadosPlan != null) || (this.idAfiliadosPlan != null && !this.idAfiliadosPlan.equals(other.idAfiliadosPlan))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliadosPlan[ idAfiliadosPlan=" + idAfiliadosPlan + " ]";
    }
    
}
