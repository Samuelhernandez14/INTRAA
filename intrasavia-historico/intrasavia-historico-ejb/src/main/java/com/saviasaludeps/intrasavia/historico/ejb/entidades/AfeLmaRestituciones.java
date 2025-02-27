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
import javax.persistence.Id;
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
@Table(name = "afe_lma_restituciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfeLmaRestituciones.findAll", query = "SELECT a FROM AfeLmaRestituciones a"),
    @NamedQuery(name = "AfeLmaRestituciones.findByIdLmaRestitucion", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.idLmaRestitucion = :idLmaRestitucion"),
    @NamedQuery(name = "AfeLmaRestituciones.findBySerial", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.serial = :serial"),
    @NamedQuery(name = "AfeLmaRestituciones.findByTipoDoc", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.tipoDoc = :tipoDoc"),
    @NamedQuery(name = "AfeLmaRestituciones.findByDocumento", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.documento = :documento"),
    @NamedQuery(name = "AfeLmaRestituciones.findByPrimerApellido", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.primerApellido = :primerApellido"),
    @NamedQuery(name = "AfeLmaRestituciones.findBySegudoApellido", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.segudoApellido = :segudoApellido"),
    @NamedQuery(name = "AfeLmaRestituciones.findByPrimerNombre", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.primerNombre = :primerNombre"),
    @NamedQuery(name = "AfeLmaRestituciones.findBySegudoNombre", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.segudoNombre = :segudoNombre"),
    @NamedQuery(name = "AfeLmaRestituciones.findByFecNacimiento", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.fecNacimiento = :fecNacimiento"),
    @NamedQuery(name = "AfeLmaRestituciones.findBySexo", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.sexo = :sexo"),
    @NamedQuery(name = "AfeLmaRestituciones.findByFecAfilEps", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.fecAfilEps = :fecAfilEps"),
    @NamedQuery(name = "AfeLmaRestituciones.findByEps", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.eps = :eps"),
    @NamedQuery(name = "AfeLmaRestituciones.findByCodDepto", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.codDepto = :codDepto"),
    @NamedQuery(name = "AfeLmaRestituciones.findByCodMunicipio", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.codMunicipio = :codMunicipio"),
    @NamedQuery(name = "AfeLmaRestituciones.findByTipoSubsidio", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.tipoSubsidio = :tipoSubsidio"),
    @NamedQuery(name = "AfeLmaRestituciones.findByMesRestitucion", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.mesRestitucion = :mesRestitucion"),
    @NamedQuery(name = "AfeLmaRestituciones.findByDias", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.dias = :dias"),
    @NamedQuery(name = "AfeLmaRestituciones.findByUpcsRestituida", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.upcsRestituida = :upcsRestituida"),
    @NamedQuery(name = "AfeLmaRestituciones.findByTipoNovedadBdua", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.tipoNovedadBdua = :tipoNovedadBdua"),
    @NamedQuery(name = "AfeLmaRestituciones.findByMesLma", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.mesLma = :mesLma"),
    @NamedQuery(name = "AfeLmaRestituciones.findByCodEps", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.codEps = :codEps"),
    @NamedQuery(name = "AfeLmaRestituciones.findByNovedadNuevaBdua", query = "SELECT a FROM AfeLmaRestituciones a WHERE a.novedadNuevaBdua = :novedadNuevaBdua")})
public class AfeLmaRestituciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_lma_restitucion")
    private Integer idLmaRestitucion;
    @Column(name = "serial")
    private Long serial;
    @Size(max = 3)
    @Column(name = "tipo_doc")
    private String tipoDoc;
    @Size(max = 18)
    @Column(name = "documento")
    private String documento;
    @Size(max = 30)
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Size(max = 30)
    @Column(name = "segudo_apellido")
    private String segudoApellido;
    @Size(max = 30)
    @Column(name = "primer_nombre")
    private String primerNombre;
    @Size(max = 30)
    @Column(name = "segudo_nombre")
    private String segudoNombre;
    @Column(name = "fec_nacimiento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecNacimiento;
    @Size(max = 1)
    @Column(name = "sexo")
    private String sexo;
    @Column(name = "fec_afil_eps")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecAfilEps;
    @Size(max = 6)
    @Column(name = "eps")
    private String eps;
    @Column(name = "cod_depto")
    private Short codDepto;
    @Column(name = "cod_municipio")
    private Short codMunicipio;
    @Size(max = 2)
    @Column(name = "tipo_subsidio")
    private String tipoSubsidio;
    @Column(name = "mes_restitucion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date mesRestitucion;
    @Column(name = "dias")
    private Short dias;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "upcs_restituida")
    private Double upcsRestituida;
    @Size(max = 35)
    @Column(name = "tipo_novedad_bdua")
    private String tipoNovedadBdua;
    @Size(max = 18)
    @Column(name = "mes_lma")
    private String mesLma;
    @Size(max = 6)
    @Column(name = "cod_eps")
    private String codEps;
    @Size(max = 100)
    @Column(name = "novedad_nueva_bdua")
    private String novedadNuevaBdua;

    public AfeLmaRestituciones() {
    }

    public AfeLmaRestituciones(Integer idLmaRestitucion) {
        this.idLmaRestitucion = idLmaRestitucion;
    }

    public Integer getIdLmaRestitucion() {
        return idLmaRestitucion;
    }

    public void setIdLmaRestitucion(Integer idLmaRestitucion) {
        this.idLmaRestitucion = idLmaRestitucion;
    }

    public Long getSerial() {
        return serial;
    }

    public void setSerial(Long serial) {
        this.serial = serial;
    }

    public String getTipoDoc() {
        return tipoDoc;
    }

    public void setTipoDoc(String tipoDoc) {
        this.tipoDoc = tipoDoc;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegudoApellido() {
        return segudoApellido;
    }

    public void setSegudoApellido(String segudoApellido) {
        this.segudoApellido = segudoApellido;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegudoNombre() {
        return segudoNombre;
    }

    public void setSegudoNombre(String segudoNombre) {
        this.segudoNombre = segudoNombre;
    }

    public Date getFecNacimiento() {
        return fecNacimiento;
    }

    public void setFecNacimiento(Date fecNacimiento) {
        this.fecNacimiento = fecNacimiento;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public Date getFecAfilEps() {
        return fecAfilEps;
    }

    public void setFecAfilEps(Date fecAfilEps) {
        this.fecAfilEps = fecAfilEps;
    }

    public String getEps() {
        return eps;
    }

    public void setEps(String eps) {
        this.eps = eps;
    }

    public Short getCodDepto() {
        return codDepto;
    }

    public void setCodDepto(Short codDepto) {
        this.codDepto = codDepto;
    }

    public Short getCodMunicipio() {
        return codMunicipio;
    }

    public void setCodMunicipio(Short codMunicipio) {
        this.codMunicipio = codMunicipio;
    }

    public String getTipoSubsidio() {
        return tipoSubsidio;
    }

    public void setTipoSubsidio(String tipoSubsidio) {
        this.tipoSubsidio = tipoSubsidio;
    }

    public Date getMesRestitucion() {
        return mesRestitucion;
    }

    public void setMesRestitucion(Date mesRestitucion) {
        this.mesRestitucion = mesRestitucion;
    }

    public Short getDias() {
        return dias;
    }

    public void setDias(Short dias) {
        this.dias = dias;
    }

    public Double getUpcsRestituida() {
        return upcsRestituida;
    }

    public void setUpcsRestituida(Double upcsRestituida) {
        this.upcsRestituida = upcsRestituida;
    }

    public String getTipoNovedadBdua() {
        return tipoNovedadBdua;
    }

    public void setTipoNovedadBdua(String tipoNovedadBdua) {
        this.tipoNovedadBdua = tipoNovedadBdua;
    }

    public String getMesLma() {
        return mesLma;
    }

    public void setMesLma(String mesLma) {
        this.mesLma = mesLma;
    }

    public String getCodEps() {
        return codEps;
    }

    public void setCodEps(String codEps) {
        this.codEps = codEps;
    }

    public String getNovedadNuevaBdua() {
        return novedadNuevaBdua;
    }

    public void setNovedadNuevaBdua(String novedadNuevaBdua) {
        this.novedadNuevaBdua = novedadNuevaBdua;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idLmaRestitucion != null ? idLmaRestitucion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfeLmaRestituciones)) {
            return false;
        }
        AfeLmaRestituciones other = (AfeLmaRestituciones) object;
        if ((this.idLmaRestitucion == null && other.idLmaRestitucion != null) || (this.idLmaRestitucion != null && !this.idLmaRestitucion.equals(other.idLmaRestitucion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfeLmaRestituciones[ idLmaRestitucion=" + idLmaRestitucion + " ]";
    }
    
}
