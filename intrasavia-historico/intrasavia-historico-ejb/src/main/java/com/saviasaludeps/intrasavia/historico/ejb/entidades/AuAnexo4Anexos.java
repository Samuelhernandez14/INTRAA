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
@Table(name = "au_anexo4_anexos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AuAnexo4Anexos.findAll", query = "SELECT a FROM AuAnexo4Anexos a"),
    @NamedQuery(name = "AuAnexo4Anexos.findByIdAnexo4Anexo", query = "SELECT a FROM AuAnexo4Anexos a WHERE a.idAnexo4Anexo = :idAnexo4Anexo"),
    @NamedQuery(name = "AuAnexo4Anexos.findByNumAutorizacion", query = "SELECT a FROM AuAnexo4Anexos a WHERE a.numAutorizacion = :numAutorizacion"),
    @NamedQuery(name = "AuAnexo4Anexos.findByRutAnexo", query = "SELECT a FROM AuAnexo4Anexos a WHERE a.rutAnexo = :rutAnexo"),
    @NamedQuery(name = "AuAnexo4Anexos.findByRutAnexoOri", query = "SELECT a FROM AuAnexo4Anexos a WHERE a.rutAnexoOri = :rutAnexoOri"),
    @NamedQuery(name = "AuAnexo4Anexos.findByNomAnexo", query = "SELECT a FROM AuAnexo4Anexos a WHERE a.nomAnexo = :nomAnexo"),
    @NamedQuery(name = "AuAnexo4Anexos.findByFecAnexo", query = "SELECT a FROM AuAnexo4Anexos a WHERE a.fecAnexo = :fecAnexo"),
    @NamedQuery(name = "AuAnexo4Anexos.findByObsAnexo", query = "SELECT a FROM AuAnexo4Anexos a WHERE a.obsAnexo = :obsAnexo")})
public class AuAnexo4Anexos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_anexo4_anexo")
    private Integer idAnexo4Anexo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "num_autorizacion")
    private String numAutorizacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 300)
    @Column(name = "rut_anexo")
    private String rutAnexo;
    @Size(max = 300)
    @Column(name = "rut_anexo_ori")
    private String rutAnexoOri;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "nom_anexo")
    private String nomAnexo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_anexo")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecAnexo;
    @Size(max = 300)
    @Column(name = "obs_anexo")
    private String obsAnexo;
    @JoinColumn(name = "id_usuario_sistema", referencedColumnName = "id_usuario_sistema")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaUsuariosSistema idUsuarioSistema;
    @JoinColumn(name = "id_tipo_anexo", referencedColumnName = "id_tipo_anexo")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MaTiposAnexos idTipoAnexo;
    @JoinColumn(name = "id_anexo4", referencedColumnName = "id_anexo4")
    @ManyToOne(fetch = FetchType.LAZY)
    private AuAnexo4 idAnexo4;

    public AuAnexo4Anexos() {
    }

    public AuAnexo4Anexos(Integer idAnexo4Anexo) {
        this.idAnexo4Anexo = idAnexo4Anexo;
    }

    public AuAnexo4Anexos(Integer idAnexo4Anexo, String numAutorizacion, String rutAnexo, String nomAnexo, Date fecAnexo) {
        this.idAnexo4Anexo = idAnexo4Anexo;
        this.numAutorizacion = numAutorizacion;
        this.rutAnexo = rutAnexo;
        this.nomAnexo = nomAnexo;
        this.fecAnexo = fecAnexo;
    }

    public Integer getIdAnexo4Anexo() {
        return idAnexo4Anexo;
    }

    public void setIdAnexo4Anexo(Integer idAnexo4Anexo) {
        this.idAnexo4Anexo = idAnexo4Anexo;
    }

    public String getNumAutorizacion() {
        return numAutorizacion;
    }

    public void setNumAutorizacion(String numAutorizacion) {
        this.numAutorizacion = numAutorizacion;
    }

    public String getRutAnexo() {
        return rutAnexo;
    }

    public void setRutAnexo(String rutAnexo) {
        this.rutAnexo = rutAnexo;
    }

    public String getRutAnexoOri() {
        return rutAnexoOri;
    }

    public void setRutAnexoOri(String rutAnexoOri) {
        this.rutAnexoOri = rutAnexoOri;
    }

    public String getNomAnexo() {
        return nomAnexo;
    }

    public void setNomAnexo(String nomAnexo) {
        this.nomAnexo = nomAnexo;
    }

    public Date getFecAnexo() {
        return fecAnexo;
    }

    public void setFecAnexo(Date fecAnexo) {
        this.fecAnexo = fecAnexo;
    }

    public String getObsAnexo() {
        return obsAnexo;
    }

    public void setObsAnexo(String obsAnexo) {
        this.obsAnexo = obsAnexo;
    }

    public MaUsuariosSistema getIdUsuarioSistema() {
        return idUsuarioSistema;
    }

    public void setIdUsuarioSistema(MaUsuariosSistema idUsuarioSistema) {
        this.idUsuarioSistema = idUsuarioSistema;
    }

    public MaTiposAnexos getIdTipoAnexo() {
        return idTipoAnexo;
    }

    public void setIdTipoAnexo(MaTiposAnexos idTipoAnexo) {
        this.idTipoAnexo = idTipoAnexo;
    }

    public AuAnexo4 getIdAnexo4() {
        return idAnexo4;
    }

    public void setIdAnexo4(AuAnexo4 idAnexo4) {
        this.idAnexo4 = idAnexo4;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAnexo4Anexo != null ? idAnexo4Anexo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AuAnexo4Anexos)) {
            return false;
        }
        AuAnexo4Anexos other = (AuAnexo4Anexos) object;
        if ((this.idAnexo4Anexo == null && other.idAnexo4Anexo != null) || (this.idAnexo4Anexo != null && !this.idAnexo4Anexo.equals(other.idAnexo4Anexo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AuAnexo4Anexos[ idAnexo4Anexo=" + idAnexo4Anexo + " ]";
    }
    
}
