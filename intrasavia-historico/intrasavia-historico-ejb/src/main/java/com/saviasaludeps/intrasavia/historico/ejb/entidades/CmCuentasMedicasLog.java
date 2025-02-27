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
@Table(name = "cm_cuentas_medicas_log")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmCuentasMedicasLog.findAll", query = "SELECT c FROM CmCuentasMedicasLog c"),
    @NamedQuery(name = "CmCuentasMedicasLog.findByIdCmCuentaMedicaLog", query = "SELECT c FROM CmCuentasMedicasLog c WHERE c.idCmCuentaMedicaLog = :idCmCuentaMedicaLog"),
    @NamedQuery(name = "CmCuentasMedicasLog.findByNumRadica", query = "SELECT c FROM CmCuentasMedicasLog c WHERE c.numRadica = :numRadica"),
    @NamedQuery(name = "CmCuentasMedicasLog.findByFecModificacion", query = "SELECT c FROM CmCuentasMedicasLog c WHERE c.fecModificacion = :fecModificacion"),
    @NamedQuery(name = "CmCuentasMedicasLog.findByEstNuevo", query = "SELECT c FROM CmCuentasMedicasLog c WHERE c.estNuevo = :estNuevo"),
    @NamedQuery(name = "CmCuentasMedicasLog.findByEstAnterior", query = "SELECT c FROM CmCuentasMedicasLog c WHERE c.estAnterior = :estAnterior"),
    @NamedQuery(name = "CmCuentasMedicasLog.findByNomUsuario", query = "SELECT c FROM CmCuentasMedicasLog c WHERE c.nomUsuario = :nomUsuario")})
public class CmCuentasMedicasLog implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_cm_cuenta_medica_log")
    private Integer idCmCuentaMedicaLog;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_radica")
    private long numRadica;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_modificacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecModificacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "est_nuevo")
    private String estNuevo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "est_anterior")
    private String estAnterior;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_usuario")
    private String nomUsuario;
    @JoinColumn(name = "id_cuenta_medica", referencedColumnName = "id_cuenta_medica")
    @ManyToOne(fetch = FetchType.LAZY)
    private CmCuentasMedicas idCuentaMedica;

    public CmCuentasMedicasLog() {
    }

    public CmCuentasMedicasLog(Integer idCmCuentaMedicaLog) {
        this.idCmCuentaMedicaLog = idCmCuentaMedicaLog;
    }

    public CmCuentasMedicasLog(Integer idCmCuentaMedicaLog, long numRadica, Date fecModificacion, String estNuevo, String estAnterior, String nomUsuario) {
        this.idCmCuentaMedicaLog = idCmCuentaMedicaLog;
        this.numRadica = numRadica;
        this.fecModificacion = fecModificacion;
        this.estNuevo = estNuevo;
        this.estAnterior = estAnterior;
        this.nomUsuario = nomUsuario;
    }

    public Integer getIdCmCuentaMedicaLog() {
        return idCmCuentaMedicaLog;
    }

    public void setIdCmCuentaMedicaLog(Integer idCmCuentaMedicaLog) {
        this.idCmCuentaMedicaLog = idCmCuentaMedicaLog;
    }

    public long getNumRadica() {
        return numRadica;
    }

    public void setNumRadica(long numRadica) {
        this.numRadica = numRadica;
    }

    public Date getFecModificacion() {
        return fecModificacion;
    }

    public void setFecModificacion(Date fecModificacion) {
        this.fecModificacion = fecModificacion;
    }

    public String getEstNuevo() {
        return estNuevo;
    }

    public void setEstNuevo(String estNuevo) {
        this.estNuevo = estNuevo;
    }

    public String getEstAnterior() {
        return estAnterior;
    }

    public void setEstAnterior(String estAnterior) {
        this.estAnterior = estAnterior;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public CmCuentasMedicas getIdCuentaMedica() {
        return idCuentaMedica;
    }

    public void setIdCuentaMedica(CmCuentasMedicas idCuentaMedica) {
        this.idCuentaMedica = idCuentaMedica;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCmCuentaMedicaLog != null ? idCmCuentaMedicaLog.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmCuentasMedicasLog)) {
            return false;
        }
        CmCuentasMedicasLog other = (CmCuentasMedicasLog) object;
        if ((this.idCmCuentaMedicaLog == null && other.idCmCuentaMedicaLog != null) || (this.idCmCuentaMedicaLog != null && !this.idCmCuentaMedicaLog.equals(other.idCmCuentaMedicaLog))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.CmCuentasMedicasLog[ idCmCuentaMedicaLog=" + idCmCuentaMedicaLog + " ]";
    }
    
}
