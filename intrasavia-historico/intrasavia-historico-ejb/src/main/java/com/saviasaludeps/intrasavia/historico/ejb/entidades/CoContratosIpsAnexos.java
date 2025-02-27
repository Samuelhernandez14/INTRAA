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
@Table(name = "co_contratos_ips_anexos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CoContratosIpsAnexos.findAll", query = "SELECT c FROM CoContratosIpsAnexos c"),
    @NamedQuery(name = "CoContratosIpsAnexos.findByIdCoAnexos", query = "SELECT c FROM CoContratosIpsAnexos c WHERE c.idCoAnexos = :idCoAnexos"),
    @NamedQuery(name = "CoContratosIpsAnexos.findByNumContrato", query = "SELECT c FROM CoContratosIpsAnexos c WHERE c.numContrato = :numContrato"),
    @NamedQuery(name = "CoContratosIpsAnexos.findByRutAnexo", query = "SELECT c FROM CoContratosIpsAnexos c WHERE c.rutAnexo = :rutAnexo"),
    @NamedQuery(name = "CoContratosIpsAnexos.findByRutAnexoOri", query = "SELECT c FROM CoContratosIpsAnexos c WHERE c.rutAnexoOri = :rutAnexoOri"),
    @NamedQuery(name = "CoContratosIpsAnexos.findByNomAnexo", query = "SELECT c FROM CoContratosIpsAnexos c WHERE c.nomAnexo = :nomAnexo"),
    @NamedQuery(name = "CoContratosIpsAnexos.findByFecAnexo", query = "SELECT c FROM CoContratosIpsAnexos c WHERE c.fecAnexo = :fecAnexo"),
    @NamedQuery(name = "CoContratosIpsAnexos.findByObsAnexo", query = "SELECT c FROM CoContratosIpsAnexos c WHERE c.obsAnexo = :obsAnexo")})
public class CoContratosIpsAnexos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_co_anexos")
    private Integer idCoAnexos;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "num_contrato")
    private String numContrato;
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
    @JoinColumn(name = "id_contrato_ips", referencedColumnName = "id_contrato_ips")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoContratosIps idContratoIps;
    @JoinColumn(name = "id_tipo_anexo", referencedColumnName = "id_tipo_anexo")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MaTiposAnexos idTipoAnexo;

    public CoContratosIpsAnexos() {
    }

    public CoContratosIpsAnexos(Integer idCoAnexos) {
        this.idCoAnexos = idCoAnexos;
    }

    public CoContratosIpsAnexos(Integer idCoAnexos, String numContrato, String rutAnexo, String nomAnexo, Date fecAnexo) {
        this.idCoAnexos = idCoAnexos;
        this.numContrato = numContrato;
        this.rutAnexo = rutAnexo;
        this.nomAnexo = nomAnexo;
        this.fecAnexo = fecAnexo;
    }

    public Integer getIdCoAnexos() {
        return idCoAnexos;
    }

    public void setIdCoAnexos(Integer idCoAnexos) {
        this.idCoAnexos = idCoAnexos;
    }

    public String getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(String numContrato) {
        this.numContrato = numContrato;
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

    public CoContratosIps getIdContratoIps() {
        return idContratoIps;
    }

    public void setIdContratoIps(CoContratosIps idContratoIps) {
        this.idContratoIps = idContratoIps;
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
        hash += (idCoAnexos != null ? idCoAnexos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CoContratosIpsAnexos)) {
            return false;
        }
        CoContratosIpsAnexos other = (CoContratosIpsAnexos) object;
        if ((this.idCoAnexos == null && other.idCoAnexos != null) || (this.idCoAnexos != null && !this.idCoAnexos.equals(other.idCoAnexos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CoContratosIpsAnexos[ idCoAnexos=" + idCoAnexos + " ]";
    }
    
}
