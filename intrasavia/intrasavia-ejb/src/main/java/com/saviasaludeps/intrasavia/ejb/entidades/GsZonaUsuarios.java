/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author rpalacios
 */
@Entity
@Table(name = "gs_zona_usuarios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GsZonaUsuarios.findAll", query = "SELECT g FROM GsZonaUsuarios g")
    , @NamedQuery(name = "GsZonaUsuarios.findById", query = "SELECT g FROM GsZonaUsuarios g WHERE g.id = :id")
    , @NamedQuery(name = "GsZonaUsuarios.findByMaeSala", query = "SELECT g FROM GsZonaUsuarios g WHERE g.maeSala = :maeSala")
    , @NamedQuery(name = "GsZonaUsuarios.findByActivo", query = "SELECT g FROM GsZonaUsuarios g WHERE g.activo = :activo")
    , @NamedQuery(name = "GsZonaUsuarios.findByGestiones", query = "SELECT g FROM GsZonaUsuarios g WHERE g.gestiones = :gestiones")
    , @NamedQuery(name = "GsZonaUsuarios.findByUsuarioCrea", query = "SELECT g FROM GsZonaUsuarios g WHERE g.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "GsZonaUsuarios.findByTerminalCrea", query = "SELECT g FROM GsZonaUsuarios g WHERE g.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "GsZonaUsuarios.findByFechaHoraCrea", query = "SELECT g FROM GsZonaUsuarios g WHERE g.fechaHoraCrea = :fechaHoraCrea")
    , @NamedQuery(name = "GsZonaUsuarios.findByUsuarioModifica", query = "SELECT g FROM GsZonaUsuarios g WHERE g.usuarioModifica = :usuarioModifica")
    , @NamedQuery(name = "GsZonaUsuarios.findByTerminalModifica", query = "SELECT g FROM GsZonaUsuarios g WHERE g.terminalModifica = :terminalModifica")
    , @NamedQuery(name = "GsZonaUsuarios.findByFechaHoraModifica", query = "SELECT g FROM GsZonaUsuarios g WHERE g.fechaHoraModifica = :fechaHoraModifica")})
public class GsZonaUsuarios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_sala")
    private int maeSala;
    @Basic(optional = false)
    @NotNull
    @Column(name = "activo")
    private boolean activo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "gestiones")
    private String gestiones;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @Size(max = 128)
    @Column(name = "usuario_modifica")
    private String usuarioModifica;
    @Size(max = 16)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;
    @JoinColumn(name = "gs_zonas_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private GsZonas gsZonasId;
    @JoinColumn(name = "usuarios_id", referencedColumnName = "id")
    @OneToOne(optional = false)
    private Usuarios usuariosId;

    public GsZonaUsuarios() {
    }

    public GsZonaUsuarios(Integer id) {
        this.id = id;
    }

    public GsZonaUsuarios(Integer id, int maeSala, boolean activo, String gestiones, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeSala = maeSala;
        this.activo = activo;
        this.gestiones = gestiones;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrea = terminalCrea;
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getMaeSala() {
        return maeSala;
    }

    public void setMaeSala(int maeSala) {
        this.maeSala = maeSala;
    }

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String getGestiones() {
        return gestiones;
    }

    public void setGestiones(String gestiones) {
        this.gestiones = gestiones;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getTerminalCrea() {
        return terminalCrea;
    }

    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public String getTerminalModifica() {
        return terminalModifica;
    }

    public void setTerminalModifica(String terminalModifica) {
        this.terminalModifica = terminalModifica;
    }

    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
    }

    public GsZonas getGsZonasId() {
        return gsZonasId;
    }

    public void setGsZonasId(GsZonas gsZonasId) {
        this.gsZonasId = gsZonasId;
    }

    public Usuarios getUsuariosId() {
        return usuariosId;
    }

    public void setUsuariosId(Usuarios usuariosId) {
        this.usuariosId = usuariosId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof GsZonaUsuarios)) {
            return false;
        }
        GsZonaUsuarios other = (GsZonaUsuarios) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.GsZonaUsuarios[ id=" + id + " ]";
    }
    
}
