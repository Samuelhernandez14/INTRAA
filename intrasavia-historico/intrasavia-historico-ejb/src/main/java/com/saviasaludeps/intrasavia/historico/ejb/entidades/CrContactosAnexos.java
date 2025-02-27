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
@Table(name = "cr_contactos_anexos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CrContactosAnexos.findAll", query = "SELECT c FROM CrContactosAnexos c"),
    @NamedQuery(name = "CrContactosAnexos.findByIdContactoAnexo", query = "SELECT c FROM CrContactosAnexos c WHERE c.idContactoAnexo = :idContactoAnexo"),
    @NamedQuery(name = "CrContactosAnexos.findByNumContacto", query = "SELECT c FROM CrContactosAnexos c WHERE c.numContacto = :numContacto"),
    @NamedQuery(name = "CrContactosAnexos.findByNomUsuario", query = "SELECT c FROM CrContactosAnexos c WHERE c.nomUsuario = :nomUsuario"),
    @NamedQuery(name = "CrContactosAnexos.findByTipoAnexo", query = "SELECT c FROM CrContactosAnexos c WHERE c.tipoAnexo = :tipoAnexo"),
    @NamedQuery(name = "CrContactosAnexos.findByRutAnexo", query = "SELECT c FROM CrContactosAnexos c WHERE c.rutAnexo = :rutAnexo"),
    @NamedQuery(name = "CrContactosAnexos.findByRutAnexoOri", query = "SELECT c FROM CrContactosAnexos c WHERE c.rutAnexoOri = :rutAnexoOri"),
    @NamedQuery(name = "CrContactosAnexos.findByNomAnexo", query = "SELECT c FROM CrContactosAnexos c WHERE c.nomAnexo = :nomAnexo"),
    @NamedQuery(name = "CrContactosAnexos.findByFecAnexo", query = "SELECT c FROM CrContactosAnexos c WHERE c.fecAnexo = :fecAnexo"),
    @NamedQuery(name = "CrContactosAnexos.findByObsAnexo", query = "SELECT c FROM CrContactosAnexos c WHERE c.obsAnexo = :obsAnexo")})
public class CrContactosAnexos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_contacto_anexo")
    private Integer idContactoAnexo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_contacto")
    private long numContacto;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_usuario")
    private String nomUsuario;
    @Size(max = 100)
    @Column(name = "tipo_anexo")
    private String tipoAnexo;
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
    @JoinColumn(name = "id_contacto", referencedColumnName = "id_contacto")
    @ManyToOne(fetch = FetchType.LAZY)
    private CrContactos idContacto;
    @JoinColumn(name = "id_tipo_anexo", referencedColumnName = "id_tipo_anexo")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaTiposAnexos idTipoAnexo;

    public CrContactosAnexos() {
    }

    public CrContactosAnexos(Integer idContactoAnexo) {
        this.idContactoAnexo = idContactoAnexo;
    }

    public CrContactosAnexos(Integer idContactoAnexo, long numContacto, String nomUsuario, String rutAnexo, String nomAnexo, Date fecAnexo) {
        this.idContactoAnexo = idContactoAnexo;
        this.numContacto = numContacto;
        this.nomUsuario = nomUsuario;
        this.rutAnexo = rutAnexo;
        this.nomAnexo = nomAnexo;
        this.fecAnexo = fecAnexo;
    }

    public Integer getIdContactoAnexo() {
        return idContactoAnexo;
    }

    public void setIdContactoAnexo(Integer idContactoAnexo) {
        this.idContactoAnexo = idContactoAnexo;
    }

    public long getNumContacto() {
        return numContacto;
    }

    public void setNumContacto(long numContacto) {
        this.numContacto = numContacto;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public String getTipoAnexo() {
        return tipoAnexo;
    }

    public void setTipoAnexo(String tipoAnexo) {
        this.tipoAnexo = tipoAnexo;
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

    public CrContactos getIdContacto() {
        return idContacto;
    }

    public void setIdContacto(CrContactos idContacto) {
        this.idContacto = idContacto;
    }

    public MaTiposAnexos getIdTipoAnexo() {
        return idTipoAnexo;
    }

    public void setIdTipoAnexo(MaTiposAnexos idTipoAnexo) {
        this.idTipoAnexo = idTipoAnexo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idContactoAnexo != null ? idContactoAnexo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CrContactosAnexos)) {
            return false;
        }
        CrContactosAnexos other = (CrContactosAnexos) object;
        if ((this.idContactoAnexo == null && other.idContactoAnexo != null) || (this.idContactoAnexo != null && !this.idContactoAnexo.equals(other.idContactoAnexo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CrContactosAnexos[ idContactoAnexo=" + idContactoAnexo + " ]";
    }
    
}
