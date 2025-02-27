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
@Table(name = "au_anexo4_log_anulaciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AuAnexo4LogAnulaciones.findAll", query = "SELECT a FROM AuAnexo4LogAnulaciones a"),
    @NamedQuery(name = "AuAnexo4LogAnulaciones.findByIdAnexo4LogAnulacion", query = "SELECT a FROM AuAnexo4LogAnulaciones a WHERE a.idAnexo4LogAnulacion = :idAnexo4LogAnulacion"),
    @NamedQuery(name = "AuAnexo4LogAnulaciones.findByIdGrupoServicio", query = "SELECT a FROM AuAnexo4LogAnulaciones a WHERE a.idGrupoServicio = :idGrupoServicio"),
    @NamedQuery(name = "AuAnexo4LogAnulaciones.findByNumAutorizacion", query = "SELECT a FROM AuAnexo4LogAnulaciones a WHERE a.numAutorizacion = :numAutorizacion"),
    @NamedQuery(name = "AuAnexo4LogAnulaciones.findByCodGrupo", query = "SELECT a FROM AuAnexo4LogAnulaciones a WHERE a.codGrupo = :codGrupo"),
    @NamedQuery(name = "AuAnexo4LogAnulaciones.findByCodServicio", query = "SELECT a FROM AuAnexo4LogAnulaciones a WHERE a.codServicio = :codServicio"),
    @NamedQuery(name = "AuAnexo4LogAnulaciones.findByCausaLog", query = "SELECT a FROM AuAnexo4LogAnulaciones a WHERE a.causaLog = :causaLog"),
    @NamedQuery(name = "AuAnexo4LogAnulaciones.findByFecModificacion", query = "SELECT a FROM AuAnexo4LogAnulaciones a WHERE a.fecModificacion = :fecModificacion"),
    @NamedQuery(name = "AuAnexo4LogAnulaciones.findByObservacion", query = "SELECT a FROM AuAnexo4LogAnulaciones a WHERE a.observacion = :observacion")})
public class AuAnexo4LogAnulaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_anexo4_log_anulacion")
    private Integer idAnexo4LogAnulacion;
    @Column(name = "id_grupo_servicio")
    private Integer idGrupoServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "num_autorizacion")
    private String numAutorizacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "cod_grupo")
    private String codGrupo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Size(max = 100)
    @Column(name = "causa_log")
    private String causaLog;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_modificacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecModificacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "observacion")
    private String observacion;
    @JoinColumn(name = "id_anexo4", referencedColumnName = "id_anexo4")
    @ManyToOne(fetch = FetchType.LAZY)
    private AuAnexo4 idAnexo4;
    @JoinColumn(name = "id_servicio", referencedColumnName = "id_servicio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaServicios idServicio;

    public AuAnexo4LogAnulaciones() {
    }

    public AuAnexo4LogAnulaciones(Integer idAnexo4LogAnulacion) {
        this.idAnexo4LogAnulacion = idAnexo4LogAnulacion;
    }

    public AuAnexo4LogAnulaciones(Integer idAnexo4LogAnulacion, String numAutorizacion, String codGrupo, String codServicio, Date fecModificacion, String observacion) {
        this.idAnexo4LogAnulacion = idAnexo4LogAnulacion;
        this.numAutorizacion = numAutorizacion;
        this.codGrupo = codGrupo;
        this.codServicio = codServicio;
        this.fecModificacion = fecModificacion;
        this.observacion = observacion;
    }

    public Integer getIdAnexo4LogAnulacion() {
        return idAnexo4LogAnulacion;
    }

    public void setIdAnexo4LogAnulacion(Integer idAnexo4LogAnulacion) {
        this.idAnexo4LogAnulacion = idAnexo4LogAnulacion;
    }

    public Integer getIdGrupoServicio() {
        return idGrupoServicio;
    }

    public void setIdGrupoServicio(Integer idGrupoServicio) {
        this.idGrupoServicio = idGrupoServicio;
    }

    public String getNumAutorizacion() {
        return numAutorizacion;
    }

    public void setNumAutorizacion(String numAutorizacion) {
        this.numAutorizacion = numAutorizacion;
    }

    public String getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(String codGrupo) {
        this.codGrupo = codGrupo;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getCausaLog() {
        return causaLog;
    }

    public void setCausaLog(String causaLog) {
        this.causaLog = causaLog;
    }

    public Date getFecModificacion() {
        return fecModificacion;
    }

    public void setFecModificacion(Date fecModificacion) {
        this.fecModificacion = fecModificacion;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public AuAnexo4 getIdAnexo4() {
        return idAnexo4;
    }

    public void setIdAnexo4(AuAnexo4 idAnexo4) {
        this.idAnexo4 = idAnexo4;
    }

    public MaServicios getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(MaServicios idServicio) {
        this.idServicio = idServicio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAnexo4LogAnulacion != null ? idAnexo4LogAnulacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AuAnexo4LogAnulaciones)) {
            return false;
        }
        AuAnexo4LogAnulaciones other = (AuAnexo4LogAnulaciones) object;
        if ((this.idAnexo4LogAnulacion == null && other.idAnexo4LogAnulacion != null) || (this.idAnexo4LogAnulacion != null && !this.idAnexo4LogAnulacion.equals(other.idAnexo4LogAnulacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AuAnexo4LogAnulaciones[ idAnexo4LogAnulacion=" + idAnexo4LogAnulacion + " ]";
    }
    
}
