/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.administracion.bean;

import java.io.Serializable;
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
@Table(name = "af_afiliados_anexos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfAfiliadosAnexos.findAll", query = "SELECT a FROM AfAfiliadosAnexos a"),
    @NamedQuery(name = "AfAfiliadosAnexos.findByIdAfAfiliadosAnexos", query = "SELECT a FROM AfAfiliadosAnexos a WHERE a.idAfAfiliadosAnexos = :idAfAfiliadosAnexos"),
    @NamedQuery(name = "AfAfiliadosAnexos.findByContratoAfil", query = "SELECT a FROM AfAfiliadosAnexos a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfAfiliadosAnexos.findByIdTipoAnexo", query = "SELECT a FROM AfAfiliadosAnexos a WHERE a.idTipoAnexo = :idTipoAnexo"),
    @NamedQuery(name = "AfAfiliadosAnexos.findByRutAnexo", query = "SELECT a FROM AfAfiliadosAnexos a WHERE a.rutAnexo = :rutAnexo"),
    @NamedQuery(name = "AfAfiliadosAnexos.findByNomAnexo", query = "SELECT a FROM AfAfiliadosAnexos a WHERE a.nomAnexo = :nomAnexo"),
    @NamedQuery(name = "AfAfiliadosAnexos.findByFecAnexo", query = "SELECT a FROM AfAfiliadosAnexos a WHERE a.fecAnexo = :fecAnexo"),
    @NamedQuery(name = "AfAfiliadosAnexos.findByIdUsuarioSistema", query = "SELECT a FROM AfAfiliadosAnexos a WHERE a.idUsuarioSistema = :idUsuarioSistema"),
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
    @Column(name = "id_tipo_anexo")
    private Integer idTipoAnexo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 300)
    @Column(name = "rut_anexo")
    private String rutAnexo;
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
    @Column(name = "id_usuario_sistema")
    private Integer idUsuarioSistema;
    @Size(max = 300)
    @Column(name = "obs_anexo")
    private String obsAnexo;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne
    private AfAfiliados idAfiliado;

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

    public Integer getIdTipoAnexo() {
        return idTipoAnexo;
    }

    public void setIdTipoAnexo(Integer idTipoAnexo) {
        this.idTipoAnexo = idTipoAnexo;
    }

    public String getRutAnexo() {
        return rutAnexo;
    }

    public void setRutAnexo(String rutAnexo) {
        this.rutAnexo = rutAnexo;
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

    public Integer getIdUsuarioSistema() {
        return idUsuarioSistema;
    }

    public void setIdUsuarioSistema(Integer idUsuarioSistema) {
        this.idUsuarioSistema = idUsuarioSistema;
    }

    public String getObsAnexo() {
        return obsAnexo;
    }

    public void setObsAnexo(String obsAnexo) {
        this.obsAnexo = obsAnexo;
    }

    public AfAfiliados getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(AfAfiliados idAfiliado) {
        this.idAfiliado = idAfiliado;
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
        return "com.saviasaludeps.intrasavia.web.administracion.bean.AfAfiliadosAnexos[ idAfAfiliadosAnexos=" + idAfAfiliadosAnexos + " ]";
    }
    
}
