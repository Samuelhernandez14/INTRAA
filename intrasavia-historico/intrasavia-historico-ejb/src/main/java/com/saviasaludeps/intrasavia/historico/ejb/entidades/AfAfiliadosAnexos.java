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
@Table(name = "af_afiliados_anexos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfAfiliadosAnexos.findAll", query = "SELECT a FROM AfAfiliadosAnexos a"),
    @NamedQuery(name = "AfAfiliadosAnexos.findByIdAfAfiliadosAnexos", query = "SELECT a FROM AfAfiliadosAnexos a WHERE a.idAfAfiliadosAnexos = :idAfAfiliadosAnexos"),
    @NamedQuery(name = "AfAfiliadosAnexos.findByContratoAfil", query = "SELECT a FROM AfAfiliadosAnexos a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfAfiliadosAnexos.findByRutAnexo", query = "SELECT a FROM AfAfiliadosAnexos a WHERE a.rutAnexo = :rutAnexo"),
    @NamedQuery(name = "AfAfiliadosAnexos.findByRutAnexoOri", query = "SELECT a FROM AfAfiliadosAnexos a WHERE a.rutAnexoOri = :rutAnexoOri"),
    @NamedQuery(name = "AfAfiliadosAnexos.findByNomAnexo", query = "SELECT a FROM AfAfiliadosAnexos a WHERE a.nomAnexo = :nomAnexo"),
    @NamedQuery(name = "AfAfiliadosAnexos.findByFecAnexo", query = "SELECT a FROM AfAfiliadosAnexos a WHERE a.fecAnexo = :fecAnexo"),
    @NamedQuery(name = "AfAfiliadosAnexos.findByObsAnexo", query = "SELECT a FROM AfAfiliadosAnexos a WHERE a.obsAnexo = :obsAnexo")})
public class AfAfiliadosAnexos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_af_afiliados_anexos")
    private Integer idAfAfiliadosAnexos;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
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
    @Temporal(TemporalType.DATE)
    private Date fecAnexo;
    @Size(max = 300)
    @Column(name = "obs_anexo")
    private String obsAnexo;
    @JoinColumn(name = "id_usuario_sistema", referencedColumnName = "id_usuario_sistema")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaUsuariosSistema idUsuarioSistema;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne(fetch = FetchType.LAZY)
    private AfAfiliados idAfiliado;
    @JoinColumn(name = "id_tipo_anexo", referencedColumnName = "id_tipo_anexo")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaTiposAnexos idTipoAnexo;

    public AfAfiliadosAnexos() {
    }

    public AfAfiliadosAnexos(Integer idAfAfiliadosAnexos) {
        this.idAfAfiliadosAnexos = idAfAfiliadosAnexos;
    }

    public AfAfiliadosAnexos(Integer idAfAfiliadosAnexos, String contratoAfil, String rutAnexo, String nomAnexo, Date fecAnexo) {
        this.idAfAfiliadosAnexos = idAfAfiliadosAnexos;
        this.contratoAfil = contratoAfil;
        this.rutAnexo = rutAnexo;
        this.nomAnexo = nomAnexo;
        this.fecAnexo = fecAnexo;
    }

    public Integer getIdAfAfiliadosAnexos() {
        return idAfAfiliadosAnexos;
    }

    public void setIdAfAfiliadosAnexos(Integer idAfAfiliadosAnexos) {
        this.idAfAfiliadosAnexos = idAfAfiliadosAnexos;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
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

    public AfAfiliados getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(AfAfiliados idAfiliado) {
        this.idAfiliado = idAfiliado;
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
        hash += (idAfAfiliadosAnexos != null ? idAfAfiliadosAnexos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfAfiliadosAnexos)) {
            return false;
        }
        AfAfiliadosAnexos other = (AfAfiliadosAnexos) object;
        if ((this.idAfAfiliadosAnexos == null && other.idAfAfiliadosAnexos != null) || (this.idAfAfiliadosAnexos != null && !this.idAfAfiliadosAnexos.equals(other.idAfAfiliadosAnexos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliadosAnexos[ idAfAfiliadosAnexos=" + idAfAfiliadosAnexos + " ]";
    }
    
}
