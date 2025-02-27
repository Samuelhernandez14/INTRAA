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
@Table(name = "cm_conciliaciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmConciliaciones.findAll", query = "SELECT c FROM CmConciliaciones c"),
    @NamedQuery(name = "CmConciliaciones.findByIdCmConciliacion", query = "SELECT c FROM CmConciliaciones c WHERE c.idCmConciliacion = :idCmConciliacion"),
    @NamedQuery(name = "CmConciliaciones.findByNumConciliacion", query = "SELECT c FROM CmConciliaciones c WHERE c.numConciliacion = :numConciliacion"),
    @NamedQuery(name = "CmConciliaciones.findByNitIps", query = "SELECT c FROM CmConciliaciones c WHERE c.nitIps = :nitIps"),
    @NamedQuery(name = "CmConciliaciones.findByRazonSocial", query = "SELECT c FROM CmConciliaciones c WHERE c.razonSocial = :razonSocial"),
    @NamedQuery(name = "CmConciliaciones.findByNomSede", query = "SELECT c FROM CmConciliaciones c WHERE c.nomSede = :nomSede"),
    @NamedQuery(name = "CmConciliaciones.findByFecCorte", query = "SELECT c FROM CmConciliaciones c WHERE c.fecCorte = :fecCorte"),
    @NamedQuery(name = "CmConciliaciones.findByFecProceso", query = "SELECT c FROM CmConciliaciones c WHERE c.fecProceso = :fecProceso"),
    @NamedQuery(name = "CmConciliaciones.findByRepresentanteIps", query = "SELECT c FROM CmConciliaciones c WHERE c.representanteIps = :representanteIps"),
    @NamedQuery(name = "CmConciliaciones.findByRepresentanteEps", query = "SELECT c FROM CmConciliaciones c WHERE c.representanteEps = :representanteEps"),
    @NamedQuery(name = "CmConciliaciones.findByMunicipioConciliacion", query = "SELECT c FROM CmConciliaciones c WHERE c.municipioConciliacion = :municipioConciliacion"),
    @NamedQuery(name = "CmConciliaciones.findByNomUsuarioConcilia", query = "SELECT c FROM CmConciliaciones c WHERE c.nomUsuarioConcilia = :nomUsuarioConcilia"),
    @NamedQuery(name = "CmConciliaciones.findByObservacionConciliacion", query = "SELECT c FROM CmConciliaciones c WHERE c.observacionConciliacion = :observacionConciliacion"),
    @NamedQuery(name = "CmConciliaciones.findByFecInicioVigencia", query = "SELECT c FROM CmConciliaciones c WHERE c.fecInicioVigencia = :fecInicioVigencia"),
    @NamedQuery(name = "CmConciliaciones.findByFecFinVigencia", query = "SELECT c FROM CmConciliaciones c WHERE c.fecFinVigencia = :fecFinVigencia"),
    @NamedQuery(name = "CmConciliaciones.findByEstConciliacion", query = "SELECT c FROM CmConciliaciones c WHERE c.estConciliacion = :estConciliacion"),
    @NamedQuery(name = "CmConciliaciones.findByFecAnulacion", query = "SELECT c FROM CmConciliaciones c WHERE c.fecAnulacion = :fecAnulacion"),
    @NamedQuery(name = "CmConciliaciones.findByNomUsuarioAnula", query = "SELECT c FROM CmConciliaciones c WHERE c.nomUsuarioAnula = :nomUsuarioAnula"),
    @NamedQuery(name = "CmConciliaciones.findByMotivoAnulacion", query = "SELECT c FROM CmConciliaciones c WHERE c.motivoAnulacion = :motivoAnulacion"),
    @NamedQuery(name = "CmConciliaciones.findByObsAnulacion", query = "SELECT c FROM CmConciliaciones c WHERE c.obsAnulacion = :obsAnulacion")})
public class CmConciliaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_cm_conciliacion")
    private Integer idCmConciliacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_conciliacion")
    private long numConciliacion;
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
    @Size(min = 1, max = 250)
    @Column(name = "nom_sede")
    private String nomSede;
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
    @Column(name = "nom_usuario_concilia")
    private String nomUsuarioConcilia;
    @Size(max = 5000)
    @Column(name = "observacion_conciliacion")
    private String observacionConciliacion;
    @Column(name = "fec_inicio_vigencia")
    @Temporal(TemporalType.DATE)
    private Date fecInicioVigencia;
    @Column(name = "fec_fin_vigencia")
    @Temporal(TemporalType.DATE)
    private Date fecFinVigencia;
    @Size(max = 50)
    @Column(name = "est_conciliacion")
    private String estConciliacion;
    @Column(name = "fec_anulacion")
    @Temporal(TemporalType.DATE)
    private Date fecAnulacion;
    @Size(max = 50)
    @Column(name = "nom_usuario_anula")
    private String nomUsuarioAnula;
    @Size(max = 50)
    @Column(name = "motivo_anulacion")
    private String motivoAnulacion;
    @Size(max = 5000)
    @Column(name = "obs_anulacion")
    private String obsAnulacion;
    @OneToMany(mappedBy = "idCmConciliacion", fetch = FetchType.LAZY)
    private List<CmConciliacionesDetalles> cmConciliacionesDetallesList;
    @JoinColumn(name = "id_ips", referencedColumnName = "id_ips")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIps idIps;

    public CmConciliaciones() {
    }

    public CmConciliaciones(Integer idCmConciliacion) {
        this.idCmConciliacion = idCmConciliacion;
    }

    public CmConciliaciones(Integer idCmConciliacion, long numConciliacion, String nitIps, String razonSocial, String nomSede, Date fecCorte, Date fecProceso, String nomUsuarioConcilia) {
        this.idCmConciliacion = idCmConciliacion;
        this.numConciliacion = numConciliacion;
        this.nitIps = nitIps;
        this.razonSocial = razonSocial;
        this.nomSede = nomSede;
        this.fecCorte = fecCorte;
        this.fecProceso = fecProceso;
        this.nomUsuarioConcilia = nomUsuarioConcilia;
    }

    public Integer getIdCmConciliacion() {
        return idCmConciliacion;
    }

    public void setIdCmConciliacion(Integer idCmConciliacion) {
        this.idCmConciliacion = idCmConciliacion;
    }

    public long getNumConciliacion() {
        return numConciliacion;
    }

    public void setNumConciliacion(long numConciliacion) {
        this.numConciliacion = numConciliacion;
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

    public String getNomSede() {
        return nomSede;
    }

    public void setNomSede(String nomSede) {
        this.nomSede = nomSede;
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

    public String getNomUsuarioConcilia() {
        return nomUsuarioConcilia;
    }

    public void setNomUsuarioConcilia(String nomUsuarioConcilia) {
        this.nomUsuarioConcilia = nomUsuarioConcilia;
    }

    public String getObservacionConciliacion() {
        return observacionConciliacion;
    }

    public void setObservacionConciliacion(String observacionConciliacion) {
        this.observacionConciliacion = observacionConciliacion;
    }

    public Date getFecInicioVigencia() {
        return fecInicioVigencia;
    }

    public void setFecInicioVigencia(Date fecInicioVigencia) {
        this.fecInicioVigencia = fecInicioVigencia;
    }

    public Date getFecFinVigencia() {
        return fecFinVigencia;
    }

    public void setFecFinVigencia(Date fecFinVigencia) {
        this.fecFinVigencia = fecFinVigencia;
    }

    public String getEstConciliacion() {
        return estConciliacion;
    }

    public void setEstConciliacion(String estConciliacion) {
        this.estConciliacion = estConciliacion;
    }

    public Date getFecAnulacion() {
        return fecAnulacion;
    }

    public void setFecAnulacion(Date fecAnulacion) {
        this.fecAnulacion = fecAnulacion;
    }

    public String getNomUsuarioAnula() {
        return nomUsuarioAnula;
    }

    public void setNomUsuarioAnula(String nomUsuarioAnula) {
        this.nomUsuarioAnula = nomUsuarioAnula;
    }

    public String getMotivoAnulacion() {
        return motivoAnulacion;
    }

    public void setMotivoAnulacion(String motivoAnulacion) {
        this.motivoAnulacion = motivoAnulacion;
    }

    public String getObsAnulacion() {
        return obsAnulacion;
    }

    public void setObsAnulacion(String obsAnulacion) {
        this.obsAnulacion = obsAnulacion;
    }

    @XmlTransient
    public List<CmConciliacionesDetalles> getCmConciliacionesDetallesList() {
        return cmConciliacionesDetallesList;
    }

    public void setCmConciliacionesDetallesList(List<CmConciliacionesDetalles> cmConciliacionesDetallesList) {
        this.cmConciliacionesDetallesList = cmConciliacionesDetallesList;
    }

    public CoIps getIdIps() {
        return idIps;
    }

    public void setIdIps(CoIps idIps) {
        this.idIps = idIps;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCmConciliacion != null ? idCmConciliacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmConciliaciones)) {
            return false;
        }
        CmConciliaciones other = (CmConciliaciones) object;
        if ((this.idCmConciliacion == null && other.idCmConciliacion != null) || (this.idCmConciliacion != null && !this.idCmConciliacion.equals(other.idCmConciliacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmConciliaciones[ idCmConciliacion=" + idCmConciliacion + " ]";
    }
    
}
