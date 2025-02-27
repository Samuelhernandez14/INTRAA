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
@Table(name = "gr_cargas_archivos_4505")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GrCargasArchivos4505.findAll", query = "SELECT g FROM GrCargasArchivos4505 g"),
    @NamedQuery(name = "GrCargasArchivos4505.findByIdCargaArchivo4505", query = "SELECT g FROM GrCargasArchivos4505 g WHERE g.idCargaArchivo4505 = :idCargaArchivo4505"),
    @NamedQuery(name = "GrCargasArchivos4505.findByIdCarga", query = "SELECT g FROM GrCargasArchivos4505 g WHERE g.idCarga = :idCarga"),
    @NamedQuery(name = "GrCargasArchivos4505.findByRegimen", query = "SELECT g FROM GrCargasArchivos4505 g WHERE g.regimen = :regimen"),
    @NamedQuery(name = "GrCargasArchivos4505.findByPeriodoInicial", query = "SELECT g FROM GrCargasArchivos4505 g WHERE g.periodoInicial = :periodoInicial"),
    @NamedQuery(name = "GrCargasArchivos4505.findByPeriodoFinal", query = "SELECT g FROM GrCargasArchivos4505 g WHERE g.periodoFinal = :periodoFinal"),
    @NamedQuery(name = "GrCargasArchivos4505.findByFecInicialValidacion", query = "SELECT g FROM GrCargasArchivos4505 g WHERE g.fecInicialValidacion = :fecInicialValidacion"),
    @NamedQuery(name = "GrCargasArchivos4505.findByFecFinalValidacion", query = "SELECT g FROM GrCargasArchivos4505 g WHERE g.fecFinalValidacion = :fecFinalValidacion"),
    @NamedQuery(name = "GrCargasArchivos4505.findByFecCarga", query = "SELECT g FROM GrCargasArchivos4505 g WHERE g.fecCarga = :fecCarga"),
    @NamedQuery(name = "GrCargasArchivos4505.findByEstadoCarga", query = "SELECT g FROM GrCargasArchivos4505 g WHERE g.estadoCarga = :estadoCarga"),
    @NamedQuery(name = "GrCargasArchivos4505.findByDesCargue", query = "SELECT g FROM GrCargasArchivos4505 g WHERE g.desCargue = :desCargue"),
    @NamedQuery(name = "GrCargasArchivos4505.findByNomArchivo", query = "SELECT g FROM GrCargasArchivos4505 g WHERE g.nomArchivo = :nomArchivo"),
    @NamedQuery(name = "GrCargasArchivos4505.findByRutaArchivo", query = "SELECT g FROM GrCargasArchivos4505 g WHERE g.rutaArchivo = :rutaArchivo")})
public class GrCargasArchivos4505 implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_carga_archivo_4505")
    private Integer idCargaArchivo4505;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_carga")
    private int idCarga;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 12)
    @Column(name = "regimen")
    private String regimen;
    @Basic(optional = false)
    @NotNull
    @Column(name = "periodo_inicial")
    @Temporal(TemporalType.DATE)
    private Date periodoInicial;
    @Basic(optional = false)
    @NotNull
    @Column(name = "periodo_final")
    @Temporal(TemporalType.DATE)
    private Date periodoFinal;
    @Column(name = "fec_inicial_validacion")
    @Temporal(TemporalType.DATE)
    private Date fecInicialValidacion;
    @Column(name = "fec_final_validacion")
    @Temporal(TemporalType.DATE)
    private Date fecFinalValidacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_carga")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecCarga;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "estado_carga")
    private String estadoCarga;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "des_cargue")
    private String desCargue;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 250)
    @Column(name = "nom_archivo")
    private String nomArchivo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1000)
    @Column(name = "ruta_archivo")
    private String rutaArchivo;
    @OneToMany(mappedBy = "idCargaArchivo4505", fetch = FetchType.LAZY)
    private List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList;
    @OneToMany(mappedBy = "idCargaArchivo4505", fetch = FetchType.LAZY)
    private List<GrCargasArchivos4505Errores> grCargasArchivos4505ErroresList;

    public GrCargasArchivos4505() {
    }

    public GrCargasArchivos4505(Integer idCargaArchivo4505) {
        this.idCargaArchivo4505 = idCargaArchivo4505;
    }

    public GrCargasArchivos4505(Integer idCargaArchivo4505, int idCarga, String regimen, Date periodoInicial, Date periodoFinal, Date fecCarga, String estadoCarga, String desCargue, String nomArchivo, String rutaArchivo) {
        this.idCargaArchivo4505 = idCargaArchivo4505;
        this.idCarga = idCarga;
        this.regimen = regimen;
        this.periodoInicial = periodoInicial;
        this.periodoFinal = periodoFinal;
        this.fecCarga = fecCarga;
        this.estadoCarga = estadoCarga;
        this.desCargue = desCargue;
        this.nomArchivo = nomArchivo;
        this.rutaArchivo = rutaArchivo;
    }

    public Integer getIdCargaArchivo4505() {
        return idCargaArchivo4505;
    }

    public void setIdCargaArchivo4505(Integer idCargaArchivo4505) {
        this.idCargaArchivo4505 = idCargaArchivo4505;
    }

    public int getIdCarga() {
        return idCarga;
    }

    public void setIdCarga(int idCarga) {
        this.idCarga = idCarga;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public Date getPeriodoInicial() {
        return periodoInicial;
    }

    public void setPeriodoInicial(Date periodoInicial) {
        this.periodoInicial = periodoInicial;
    }

    public Date getPeriodoFinal() {
        return periodoFinal;
    }

    public void setPeriodoFinal(Date periodoFinal) {
        this.periodoFinal = periodoFinal;
    }

    public Date getFecInicialValidacion() {
        return fecInicialValidacion;
    }

    public void setFecInicialValidacion(Date fecInicialValidacion) {
        this.fecInicialValidacion = fecInicialValidacion;
    }

    public Date getFecFinalValidacion() {
        return fecFinalValidacion;
    }

    public void setFecFinalValidacion(Date fecFinalValidacion) {
        this.fecFinalValidacion = fecFinalValidacion;
    }

    public Date getFecCarga() {
        return fecCarga;
    }

    public void setFecCarga(Date fecCarga) {
        this.fecCarga = fecCarga;
    }

    public String getEstadoCarga() {
        return estadoCarga;
    }

    public void setEstadoCarga(String estadoCarga) {
        this.estadoCarga = estadoCarga;
    }

    public String getDesCargue() {
        return desCargue;
    }

    public void setDesCargue(String desCargue) {
        this.desCargue = desCargue;
    }

    public String getNomArchivo() {
        return nomArchivo;
    }

    public void setNomArchivo(String nomArchivo) {
        this.nomArchivo = nomArchivo;
    }

    public String getRutaArchivo() {
        return rutaArchivo;
    }

    public void setRutaArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @XmlTransient
    public List<GrCargasArchivos4505Detalles> getGrCargasArchivos4505DetallesList() {
        return grCargasArchivos4505DetallesList;
    }

    public void setGrCargasArchivos4505DetallesList(List<GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList) {
        this.grCargasArchivos4505DetallesList = grCargasArchivos4505DetallesList;
    }

    @XmlTransient
    public List<GrCargasArchivos4505Errores> getGrCargasArchivos4505ErroresList() {
        return grCargasArchivos4505ErroresList;
    }

    public void setGrCargasArchivos4505ErroresList(List<GrCargasArchivos4505Errores> grCargasArchivos4505ErroresList) {
        this.grCargasArchivos4505ErroresList = grCargasArchivos4505ErroresList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCargaArchivo4505 != null ? idCargaArchivo4505.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof GrCargasArchivos4505)) {
            return false;
        }
        GrCargasArchivos4505 other = (GrCargasArchivos4505) object;
        if ((this.idCargaArchivo4505 == null && other.idCargaArchivo4505 != null) || (this.idCargaArchivo4505 != null && !this.idCargaArchivo4505.equals(other.idCargaArchivo4505))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.GrCargasArchivos4505[ idCargaArchivo4505=" + idCargaArchivo4505 + " ]";
    }
    
}
