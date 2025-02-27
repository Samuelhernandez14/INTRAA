/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "re_conciliacion_recobros")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ReConciliacionRecobros.findAll", query = "SELECT r FROM ReConciliacionRecobros r"),
    @NamedQuery(name = "ReConciliacionRecobros.findByIdReConciliacionRecobros", query = "SELECT r FROM ReConciliacionRecobros r WHERE r.idReConciliacionRecobros = :idReConciliacionRecobros"),
    @NamedQuery(name = "ReConciliacionRecobros.findByNumConciliacion", query = "SELECT r FROM ReConciliacionRecobros r WHERE r.numConciliacion = :numConciliacion"),
    @NamedQuery(name = "ReConciliacionRecobros.findByTipoRecobro", query = "SELECT r FROM ReConciliacionRecobros r WHERE r.tipoRecobro = :tipoRecobro"),
    @NamedQuery(name = "ReConciliacionRecobros.findByNitIps", query = "SELECT r FROM ReConciliacionRecobros r WHERE r.nitIps = :nitIps"),
    @NamedQuery(name = "ReConciliacionRecobros.findByRazonSocial", query = "SELECT r FROM ReConciliacionRecobros r WHERE r.razonSocial = :razonSocial"),
    @NamedQuery(name = "ReConciliacionRecobros.findByFecCorte", query = "SELECT r FROM ReConciliacionRecobros r WHERE r.fecCorte = :fecCorte"),
    @NamedQuery(name = "ReConciliacionRecobros.findByFecProceso", query = "SELECT r FROM ReConciliacionRecobros r WHERE r.fecProceso = :fecProceso"),
    @NamedQuery(name = "ReConciliacionRecobros.findByFecReunion", query = "SELECT r FROM ReConciliacionRecobros r WHERE r.fecReunion = :fecReunion"),
    @NamedQuery(name = "ReConciliacionRecobros.findByHorReunion", query = "SELECT r FROM ReConciliacionRecobros r WHERE r.horReunion = :horReunion"),
    @NamedQuery(name = "ReConciliacionRecobros.findByRepresentanteIps", query = "SELECT r FROM ReConciliacionRecobros r WHERE r.representanteIps = :representanteIps"),
    @NamedQuery(name = "ReConciliacionRecobros.findByRepresentanteEps", query = "SELECT r FROM ReConciliacionRecobros r WHERE r.representanteEps = :representanteEps"),
    @NamedQuery(name = "ReConciliacionRecobros.findByMunicipioConciliacion", query = "SELECT r FROM ReConciliacionRecobros r WHERE r.municipioConciliacion = :municipioConciliacion"),
    @NamedQuery(name = "ReConciliacionRecobros.findByNomUsuario", query = "SELECT r FROM ReConciliacionRecobros r WHERE r.nomUsuario = :nomUsuario"),
    @NamedQuery(name = "ReConciliacionRecobros.findByObservacion", query = "SELECT r FROM ReConciliacionRecobros r WHERE r.observacion = :observacion")})
public class ReConciliacionRecobros implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_re_conciliacion_recobros")
    private Integer idReConciliacionRecobros;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_conciliacion")
    private long numConciliacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "tipo_recobro")
    private String tipoRecobro;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 15)
    @Column(name = "nit_ips")
    private String nitIps;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 250)
    @Column(name = "razon_social")
    private String razonSocial;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_corte")
    @Temporal(TemporalType.DATE)
    private Date fecCorte;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_proceso")
    @Temporal(TemporalType.DATE)
    private Date fecProceso;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_reunion")
    @Temporal(TemporalType.DATE)
    private Date fecReunion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "hor_reunion")
    @Temporal(TemporalType.TIME)
    private Date horReunion;
    @Size(max = 100)
    @Column(name = "representante_ips")
    private String representanteIps;
    @Size(max = 100)
    @Column(name = "representante_eps")
    private String representanteEps;
    @Size(max = 50)
    @Column(name = "municipio_conciliacion")
    private String municipioConciliacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_usuario")
    private String nomUsuario;
    @Size(max = 1024)
    @Column(name = "observacion")
    private String observacion;
    @JoinColumn(name = "id_usuario_sistema", referencedColumnName = "id_usuario_sistema")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaUsuariosSistema idUsuarioSistema;
    @OneToMany(mappedBy = "idReConciliacionRecobro", fetch = FetchType.LAZY)
    private List<ReConciliacionRecobrosDetalles> reConciliacionRecobrosDetallesList;

    public ReConciliacionRecobros() {
    }

    public ReConciliacionRecobros(Integer idReConciliacionRecobros) {
        this.idReConciliacionRecobros = idReConciliacionRecobros;
    }

    public ReConciliacionRecobros(Integer idReConciliacionRecobros, long numConciliacion, String tipoRecobro, String nitIps, String razonSocial, Date fecCorte, Date fecProceso, Date fecReunion, Date horReunion, String nomUsuario) {
        this.idReConciliacionRecobros = idReConciliacionRecobros;
        this.numConciliacion = numConciliacion;
        this.tipoRecobro = tipoRecobro;
        this.nitIps = nitIps;
        this.razonSocial = razonSocial;
        this.fecCorte = fecCorte;
        this.fecProceso = fecProceso;
        this.fecReunion = fecReunion;
        this.horReunion = horReunion;
        this.nomUsuario = nomUsuario;
    }

    public Integer getIdReConciliacionRecobros() {
        return idReConciliacionRecobros;
    }

    public void setIdReConciliacionRecobros(Integer idReConciliacionRecobros) {
        this.idReConciliacionRecobros = idReConciliacionRecobros;
    }

    public long getNumConciliacion() {
        return numConciliacion;
    }

    public void setNumConciliacion(long numConciliacion) {
        this.numConciliacion = numConciliacion;
    }

    public String getTipoRecobro() {
        return tipoRecobro;
    }

    public void setTipoRecobro(String tipoRecobro) {
        this.tipoRecobro = tipoRecobro;
    }

    public String getNitIps() {
        return nitIps;
    }

    public void setNitIps(String nitIps) {
        this.nitIps = nitIps;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public Date getFecCorte() {
        return fecCorte;
    }

    public void setFecCorte(Date fecCorte) {
        this.fecCorte = fecCorte;
    }

    public Date getFecProceso() {
        return fecProceso;
    }

    public void setFecProceso(Date fecProceso) {
        this.fecProceso = fecProceso;
    }

    public Date getFecReunion() {
        return fecReunion;
    }

    public void setFecReunion(Date fecReunion) {
        this.fecReunion = fecReunion;
    }

    public Date getHorReunion() {
        return horReunion;
    }

    public void setHorReunion(Date horReunion) {
        this.horReunion = horReunion;
    }

    public String getRepresentanteIps() {
        return representanteIps;
    }

    public void setRepresentanteIps(String representanteIps) {
        this.representanteIps = representanteIps;
    }

    public String getRepresentanteEps() {
        return representanteEps;
    }

    public void setRepresentanteEps(String representanteEps) {
        this.representanteEps = representanteEps;
    }

    public String getMunicipioConciliacion() {
        return municipioConciliacion;
    }

    public void setMunicipioConciliacion(String municipioConciliacion) {
        this.municipioConciliacion = municipioConciliacion;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public MaUsuariosSistema getIdUsuarioSistema() {
        return idUsuarioSistema;
    }

    public void setIdUsuarioSistema(MaUsuariosSistema idUsuarioSistema) {
        this.idUsuarioSistema = idUsuarioSistema;
    }

    @XmlTransient
    public List<ReConciliacionRecobrosDetalles> getReConciliacionRecobrosDetallesList() {
        return reConciliacionRecobrosDetallesList;
    }

    public void setReConciliacionRecobrosDetallesList(List<ReConciliacionRecobrosDetalles> reConciliacionRecobrosDetallesList) {
        this.reConciliacionRecobrosDetallesList = reConciliacionRecobrosDetallesList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idReConciliacionRecobros != null ? idReConciliacionRecobros.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ReConciliacionRecobros)) {
            return false;
        }
        ReConciliacionRecobros other = (ReConciliacionRecobros) object;
        if ((this.idReConciliacionRecobros == null && other.idReConciliacionRecobros != null) || (this.idReConciliacionRecobros != null && !this.idReConciliacionRecobros.equals(other.idReConciliacionRecobros))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.ReConciliacionRecobros[ idReConciliacionRecobros=" + idReConciliacionRecobros + " ]";
    }
    
}
