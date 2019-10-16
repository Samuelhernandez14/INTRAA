/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author Fabian Coronel
 */
@Entity
@Table(name = "cm_cuentas_medicas_lote")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmCuentasMedicasLote.findAll", query = "SELECT c FROM CmCuentasMedicasLote c"),
    @NamedQuery(name = "CmCuentasMedicasLote.findByIdLoteCuentaMedica", query = "SELECT c FROM CmCuentasMedicasLote c WHERE c.idLoteCuentaMedica = :idLoteCuentaMedica"),
    @NamedQuery(name = "CmCuentasMedicasLote.findByLote", query = "SELECT c FROM CmCuentasMedicasLote c WHERE c.lote = :lote"),
    @NamedQuery(name = "CmCuentasMedicasLote.findByNumRadica", query = "SELECT c FROM CmCuentasMedicasLote c WHERE c.numRadica = :numRadica"),
    @NamedQuery(name = "CmCuentasMedicasLote.findByFecLote", query = "SELECT c FROM CmCuentasMedicasLote c WHERE c.fecLote = :fecLote"),
    @NamedQuery(name = "CmCuentasMedicasLote.findByNomUsuario", query = "SELECT c FROM CmCuentasMedicasLote c WHERE c.nomUsuario = :nomUsuario"),
    @NamedQuery(name = "CmCuentasMedicasLote.findByUsuarioRadicaRespuestaGlosa", query = "SELECT c FROM CmCuentasMedicasLote c WHERE c.usuarioRadicaRespuestaGlosa = :usuarioRadicaRespuestaGlosa"),
    @NamedQuery(name = "CmCuentasMedicasLote.findByValorGlosaRadicada", query = "SELECT c FROM CmCuentasMedicasLote c WHERE c.valorGlosaRadicada = :valorGlosaRadicada"),
    @NamedQuery(name = "CmCuentasMedicasLote.findByDocumentoRespuestaGlosa", query = "SELECT c FROM CmCuentasMedicasLote c WHERE c.documentoRespuestaGlosa = :documentoRespuestaGlosa"),
    @NamedQuery(name = "CmCuentasMedicasLote.findByFecRadicacionGlosa", query = "SELECT c FROM CmCuentasMedicasLote c WHERE c.fecRadicacionGlosa = :fecRadicacionGlosa"),
    @NamedQuery(name = "CmCuentasMedicasLote.findByRegimen", query = "SELECT c FROM CmCuentasMedicasLote c WHERE c.regimen = :regimen"),
    @NamedQuery(name = "CmCuentasMedicasLote.findByObsLoteCuentaMedica", query = "SELECT c FROM CmCuentasMedicasLote c WHERE c.obsLoteCuentaMedica = :obsLoteCuentaMedica")})
public class CmCuentasMedicasLote implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_lote_cuenta_medica")
    private Integer idLoteCuentaMedica;
    @Basic(optional = false)
    @NotNull
    @Column(name = "lote")
    private long lote;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_radica")
    private BigInteger numRadica;
    @Column(name = "fec_lote")
    @Temporal(TemporalType.DATE)
    private Date fecLote;
    @Size(max = 50)
    @Column(name = "nom_usuario")
    private String nomUsuario;
    @Size(max = 50)
    @Column(name = "usuario_radica_respuesta_glosa")
    private String usuarioRadicaRespuestaGlosa;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "valor_glosa_radicada")
    private BigDecimal valorGlosaRadicada;
    @Size(max = 20)
    @Column(name = "documento_respuesta_glosa")
    private String documentoRespuestaGlosa;
    @Column(name = "fec_radicacion_glosa")
    @Temporal(TemporalType.DATE)
    private Date fecRadicacionGlosa;
    @Size(max = 50)
    @Column(name = "regimen")
    private String regimen;
    @Size(max = 2147483647)
    @Column(name = "obs_lote_cuenta_medica")
    private String obsLoteCuentaMedica;
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_usuario_sistema")
    @ManyToOne
    private MaUsuariosSistema idUsuario;

    public CmCuentasMedicasLote() {
    }

    public CmCuentasMedicasLote(Integer idLoteCuentaMedica) {
        this.idLoteCuentaMedica = idLoteCuentaMedica;
    }

    public CmCuentasMedicasLote(Integer idLoteCuentaMedica, long lote, BigInteger numRadica) {
        this.idLoteCuentaMedica = idLoteCuentaMedica;
        this.lote = lote;
        this.numRadica = numRadica;
    }

    public Integer getIdLoteCuentaMedica() {
        return idLoteCuentaMedica;
    }

    public void setIdLoteCuentaMedica(Integer idLoteCuentaMedica) {
        this.idLoteCuentaMedica = idLoteCuentaMedica;
    }

    public long getLote() {
        return lote;
    }

    public void setLote(long lote) {
        this.lote = lote;
    }

    public BigInteger getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(BigInteger numRadica) {
        this.numRadica = numRadica;
    }

    public Date getFecLote() {
        return fecLote;
    }

    public void setFecLote(Date fecLote) {
        this.fecLote = fecLote;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public String getUsuarioRadicaRespuestaGlosa() {
        return usuarioRadicaRespuestaGlosa;
    }

    public void setUsuarioRadicaRespuestaGlosa(String usuarioRadicaRespuestaGlosa) {
        this.usuarioRadicaRespuestaGlosa = usuarioRadicaRespuestaGlosa;
    }

    public BigDecimal getValorGlosaRadicada() {
        return valorGlosaRadicada;
    }

    public void setValorGlosaRadicada(BigDecimal valorGlosaRadicada) {
        this.valorGlosaRadicada = valorGlosaRadicada;
    }

    public String getDocumentoRespuestaGlosa() {
        return documentoRespuestaGlosa;
    }

    public void setDocumentoRespuestaGlosa(String documentoRespuestaGlosa) {
        this.documentoRespuestaGlosa = documentoRespuestaGlosa;
    }

    public Date getFecRadicacionGlosa() {
        return fecRadicacionGlosa;
    }

    public void setFecRadicacionGlosa(Date fecRadicacionGlosa) {
        this.fecRadicacionGlosa = fecRadicacionGlosa;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public String getObsLoteCuentaMedica() {
        return obsLoteCuentaMedica;
    }

    public void setObsLoteCuentaMedica(String obsLoteCuentaMedica) {
        this.obsLoteCuentaMedica = obsLoteCuentaMedica;
    }

    public MaUsuariosSistema getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(MaUsuariosSistema idUsuario) {
        this.idUsuario = idUsuario;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idLoteCuentaMedica != null ? idLoteCuentaMedica.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmCuentasMedicasLote)) {
            return false;
        }
        CmCuentasMedicasLote other = (CmCuentasMedicasLote) object;
        if ((this.idLoteCuentaMedica == null && other.idLoteCuentaMedica != null) || (this.idLoteCuentaMedica != null && !this.idLoteCuentaMedica.equals(other.idLoteCuentaMedica))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmCuentasMedicasLote[ idLoteCuentaMedica=" + idLoteCuentaMedica + " ]";
    }
    
}
