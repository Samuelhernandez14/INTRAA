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
@Table(name = "gr_cargas_consolidados_4505")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GrCargasConsolidados4505.findAll", query = "SELECT g FROM GrCargasConsolidados4505 g"),
    @NamedQuery(name = "GrCargasConsolidados4505.findByIdCargaConsolidado4505", query = "SELECT g FROM GrCargasConsolidados4505 g WHERE g.idCargaConsolidado4505 = :idCargaConsolidado4505"),
    @NamedQuery(name = "GrCargasConsolidados4505.findByIdConsolidado", query = "SELECT g FROM GrCargasConsolidados4505 g WHERE g.idConsolidado = :idConsolidado"),
    @NamedQuery(name = "GrCargasConsolidados4505.findByRegimen", query = "SELECT g FROM GrCargasConsolidados4505 g WHERE g.regimen = :regimen"),
    @NamedQuery(name = "GrCargasConsolidados4505.findByAnualidad", query = "SELECT g FROM GrCargasConsolidados4505 g WHERE g.anualidad = :anualidad"),
    @NamedQuery(name = "GrCargasConsolidados4505.findByTrimestre", query = "SELECT g FROM GrCargasConsolidados4505 g WHERE g.trimestre = :trimestre"),
    @NamedQuery(name = "GrCargasConsolidados4505.findByTipoReporte", query = "SELECT g FROM GrCargasConsolidados4505 g WHERE g.tipoReporte = :tipoReporte"),
    @NamedQuery(name = "GrCargasConsolidados4505.findByFecProgramacion", query = "SELECT g FROM GrCargasConsolidados4505 g WHERE g.fecProgramacion = :fecProgramacion"),
    @NamedQuery(name = "GrCargasConsolidados4505.findByEstadoCarga", query = "SELECT g FROM GrCargasConsolidados4505 g WHERE g.estadoCarga = :estadoCarga")})
public class GrCargasConsolidados4505 implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_carga_consolidado_4505")
    private Integer idCargaConsolidado4505;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_consolidado")
    private int idConsolidado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "regimen")
    private String regimen;
    @Basic(optional = false)
    @NotNull
    @Column(name = "anualidad")
    private int anualidad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "trimestre")
    private String trimestre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "tipo_reporte")
    private String tipoReporte;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_programacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecProgramacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "estado_carga")
    private String estadoCarga;

    public GrCargasConsolidados4505() {
    }

    public GrCargasConsolidados4505(Integer idCargaConsolidado4505) {
        this.idCargaConsolidado4505 = idCargaConsolidado4505;
    }

    public GrCargasConsolidados4505(Integer idCargaConsolidado4505, int idConsolidado, String regimen, int anualidad, String trimestre, String tipoReporte, Date fecProgramacion, String estadoCarga) {
        this.idCargaConsolidado4505 = idCargaConsolidado4505;
        this.idConsolidado = idConsolidado;
        this.regimen = regimen;
        this.anualidad = anualidad;
        this.trimestre = trimestre;
        this.tipoReporte = tipoReporte;
        this.fecProgramacion = fecProgramacion;
        this.estadoCarga = estadoCarga;
    }

    public Integer getIdCargaConsolidado4505() {
        return idCargaConsolidado4505;
    }

    public void setIdCargaConsolidado4505(Integer idCargaConsolidado4505) {
        this.idCargaConsolidado4505 = idCargaConsolidado4505;
    }

    public int getIdConsolidado() {
        return idConsolidado;
    }

    public void setIdConsolidado(int idConsolidado) {
        this.idConsolidado = idConsolidado;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public int getAnualidad() {
        return anualidad;
    }

    public void setAnualidad(int anualidad) {
        this.anualidad = anualidad;
    }

    public String getTrimestre() {
        return trimestre;
    }

    public void setTrimestre(String trimestre) {
        this.trimestre = trimestre;
    }

    public String getTipoReporte() {
        return tipoReporte;
    }

    public void setTipoReporte(String tipoReporte) {
        this.tipoReporte = tipoReporte;
    }

    public Date getFecProgramacion() {
        return fecProgramacion;
    }

    public void setFecProgramacion(Date fecProgramacion) {
        this.fecProgramacion = fecProgramacion;
    }

    public String getEstadoCarga() {
        return estadoCarga;
    }

    public void setEstadoCarga(String estadoCarga) {
        this.estadoCarga = estadoCarga;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCargaConsolidado4505 != null ? idCargaConsolidado4505.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof GrCargasConsolidados4505)) {
            return false;
        }
        GrCargasConsolidados4505 other = (GrCargasConsolidados4505) object;
        if ((this.idCargaConsolidado4505 == null && other.idCargaConsolidado4505 != null) || (this.idCargaConsolidado4505 != null && !this.idCargaConsolidado4505.equals(other.idCargaConsolidado4505))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.GrCargasConsolidados4505[ idCargaConsolidado4505=" + idCargaConsolidado4505 + " ]";
    }
    
}
