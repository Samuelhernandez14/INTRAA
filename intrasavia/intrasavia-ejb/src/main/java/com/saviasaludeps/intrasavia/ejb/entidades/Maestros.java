/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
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
@Table(name = "maestros")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Maestros.findAll", query = "SELECT m FROM Maestros m"),
    @NamedQuery(name = "Maestros.findById", query = "SELECT m FROM Maestros m WHERE m.id = :id"),
    @NamedQuery(name = "Maestros.findByNombre", query = "SELECT m FROM Maestros m WHERE m.nombre = :nombre"),
    @NamedQuery(name = "Maestros.findByTipo", query = "SELECT m FROM Maestros m WHERE m.tipo = :tipo"),
    @NamedQuery(name = "Maestros.findByValor", query = "SELECT m FROM Maestros m WHERE m.valor = :valor"),
    @NamedQuery(name = "Maestros.findByDescripcion", query = "SELECT m FROM Maestros m WHERE m.descripcion = :descripcion"),
    @NamedQuery(name = "Maestros.findByOrden", query = "SELECT m FROM Maestros m WHERE m.orden = :orden"),
    @NamedQuery(name = "Maestros.findByActivo", query = "SELECT m FROM Maestros m WHERE m.activo = :activo"),
    @NamedQuery(name = "Maestros.findByUsuarioCrea", query = "SELECT m FROM Maestros m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "Maestros.findByTerminalCrea", query = "SELECT m FROM Maestros m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "Maestros.findByFechaHoraCrea", query = "SELECT m FROM Maestros m WHERE m.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "Maestros.findByUsuarioModifica", query = "SELECT m FROM Maestros m WHERE m.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "Maestros.findByTerminalModifica", query = "SELECT m FROM Maestros m WHERE m.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "Maestros.findByFechaHoraModifica", query = "SELECT m FROM Maestros m WHERE m.fechaHoraModifica = :fechaHoraModifica")})
public class Maestros implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 512)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "tipo")
    private String tipo;
    @Size(max = 16)
    @Column(name = "valor")
    private String valor;
    @Size(max = 512)
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "orden")
    private Integer orden;
    @Basic(optional = false)
    @NotNull
    @Column(name = "activo")
    private boolean activo;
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
    @JoinColumn(name = "maestro_acciones_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaestroAcciones maestroAccionesId;
    @OneToMany(mappedBy = "maestrosId", fetch = FetchType.LAZY)
    private List<Maestros> maestrosList;
    @JoinColumn(name = "maestros_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Maestros maestrosId;

    public Maestros() {
    }

    public Maestros(Integer id) {
        this.id = id;
    }

    public Maestros(Integer id, String nombre, String tipo, boolean activo, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.activo = activo;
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

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getOrden() {
        return orden;
    }

    public void setOrden(Integer orden) {
        this.orden = orden;
    }

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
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

    public MaestroAcciones getMaestroAccionesId() {
        return maestroAccionesId;
    }

    public void setMaestroAccionesId(MaestroAcciones maestroAccionesId) {
        this.maestroAccionesId = maestroAccionesId;
    }

    @XmlTransient
    public List<Maestros> getMaestrosList() {
        return maestrosList;
    }

    public void setMaestrosList(List<Maestros> maestrosList) {
        this.maestrosList = maestrosList;
    }

    public Maestros getMaestrosId() {
        return maestrosId;
    }

    public void setMaestrosId(Maestros maestrosId) {
        this.maestrosId = maestrosId;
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
        if (!(object instanceof Maestros)) {
            return false;
        }
        Maestros other = (Maestros) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.Maestros[ id=" + id + " ]";
    }
    
}
