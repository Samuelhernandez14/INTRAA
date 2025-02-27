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
@Table(name = "pqe_casos_log")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqeCasosLog.findAll", query = "SELECT p FROM PqeCasosLog p"),
    @NamedQuery(name = "PqeCasosLog.findByIdPqeCasoLog", query = "SELECT p FROM PqeCasosLog p WHERE p.idPqeCasoLog = :idPqeCasoLog"),
    @NamedQuery(name = "PqeCasosLog.findByIdLogCaso", query = "SELECT p FROM PqeCasosLog p WHERE p.idLogCaso = :idLogCaso"),
    @NamedQuery(name = "PqeCasosLog.findByNumCaso", query = "SELECT p FROM PqeCasosLog p WHERE p.numCaso = :numCaso"),
    @NamedQuery(name = "PqeCasosLog.findByNomCampo", query = "SELECT p FROM PqeCasosLog p WHERE p.nomCampo = :nomCampo"),
    @NamedQuery(name = "PqeCasosLog.findByDatoAnterior", query = "SELECT p FROM PqeCasosLog p WHERE p.datoAnterior = :datoAnterior"),
    @NamedQuery(name = "PqeCasosLog.findByDatoNuevo", query = "SELECT p FROM PqeCasosLog p WHERE p.datoNuevo = :datoNuevo"),
    @NamedQuery(name = "PqeCasosLog.findByNomUsuario", query = "SELECT p FROM PqeCasosLog p WHERE p.nomUsuario = :nomUsuario"),
    @NamedQuery(name = "PqeCasosLog.findByFecProceso", query = "SELECT p FROM PqeCasosLog p WHERE p.fecProceso = :fecProceso")})
public class PqeCasosLog implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_pqe_caso_log")
    private Integer idPqeCasoLog;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_log_caso")
    private int idLogCaso;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_caso")
    private int numCaso;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_campo")
    private String nomCampo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8000)
    @Column(name = "dato_anterior")
    private String datoAnterior;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8000)
    @Column(name = "dato_nuevo")
    private String datoNuevo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_usuario")
    private String nomUsuario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_proceso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecProceso;
    @JoinColumn(name = "id_pqe_caso", referencedColumnName = "id_pqe_caso")
    @ManyToOne(fetch = FetchType.LAZY)
    private PqeCasos idPqeCaso;

    public PqeCasosLog() {
    }

    public PqeCasosLog(Integer idPqeCasoLog) {
        this.idPqeCasoLog = idPqeCasoLog;
    }

    public PqeCasosLog(Integer idPqeCasoLog, int idLogCaso, int numCaso, String nomCampo, String datoAnterior, String datoNuevo, String nomUsuario, Date fecProceso) {
        this.idPqeCasoLog = idPqeCasoLog;
        this.idLogCaso = idLogCaso;
        this.numCaso = numCaso;
        this.nomCampo = nomCampo;
        this.datoAnterior = datoAnterior;
        this.datoNuevo = datoNuevo;
        this.nomUsuario = nomUsuario;
        this.fecProceso = fecProceso;
    }

    public Integer getIdPqeCasoLog() {
        return idPqeCasoLog;
    }

    public void setIdPqeCasoLog(Integer idPqeCasoLog) {
        this.idPqeCasoLog = idPqeCasoLog;
    }

    public int getIdLogCaso() {
        return idLogCaso;
    }

    public void setIdLogCaso(int idLogCaso) {
        this.idLogCaso = idLogCaso;
    }

    public int getNumCaso() {
        return numCaso;
    }

    public void setNumCaso(int numCaso) {
        this.numCaso = numCaso;
    }

    public String getNomCampo() {
        return nomCampo;
    }

    public void setNomCampo(String nomCampo) {
        this.nomCampo = nomCampo;
    }

    public String getDatoAnterior() {
        return datoAnterior;
    }

    public void setDatoAnterior(String datoAnterior) {
        this.datoAnterior = datoAnterior;
    }

    public String getDatoNuevo() {
        return datoNuevo;
    }

    public void setDatoNuevo(String datoNuevo) {
        this.datoNuevo = datoNuevo;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public Date getFecProceso() {
        return fecProceso;
    }

    public void setFecProceso(Date fecProceso) {
        this.fecProceso = fecProceso;
    }

    public PqeCasos getIdPqeCaso() {
        return idPqeCaso;
    }

    public void setIdPqeCaso(PqeCasos idPqeCaso) {
        this.idPqeCaso = idPqeCaso;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPqeCasoLog != null ? idPqeCasoLog.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqeCasosLog)) {
            return false;
        }
        PqeCasosLog other = (PqeCasosLog) object;
        if ((this.idPqeCasoLog == null && other.idPqeCasoLog != null) || (this.idPqeCasoLog != null && !this.idPqeCasoLog.equals(other.idPqeCasoLog))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.PqeCasosLog[ idPqeCasoLog=" + idPqeCasoLog + " ]";
    }
    
}
