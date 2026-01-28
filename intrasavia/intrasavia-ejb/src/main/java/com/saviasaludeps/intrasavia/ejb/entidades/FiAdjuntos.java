/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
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
@Table(name = "fi_adjuntos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "FiAdjuntos.findAll", query = "SELECT f FROM FiAdjuntos f"),
    @NamedQuery(name = "FiAdjuntos.findById", query = "SELECT f FROM FiAdjuntos f WHERE f.id = :id"),
    @NamedQuery(name = "FiAdjuntos.findByMaeTipo", query = "SELECT f FROM FiAdjuntos f WHERE f.maeTipo = :maeTipo"),
    @NamedQuery(name = "FiAdjuntos.findByNombre", query = "SELECT f FROM FiAdjuntos f WHERE f.nombre = :nombre"),
    @NamedQuery(name = "FiAdjuntos.findByRuta", query = "SELECT f FROM FiAdjuntos f WHERE f.ruta = :ruta"),
    @NamedQuery(name = "FiAdjuntos.findByArchivo", query = "SELECT f FROM FiAdjuntos f WHERE f.archivo = :archivo"),
    @NamedQuery(name = "FiAdjuntos.findByUsuarioCrea", query = "SELECT f FROM FiAdjuntos f WHERE f.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "FiAdjuntos.findByTerminalCrea", query = "SELECT f FROM FiAdjuntos f WHERE f.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "FiAdjuntos.findByFechaHoraCrea", query = "SELECT f FROM FiAdjuntos f WHERE f.fechaHoraCrea = :fechaHoraCrea")})
public class FiAdjuntos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo")
    private int maeTipo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "ruta")
    private String ruta;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "archivo")
    private String archivo;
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
    @JoinColumn(name = "fi_ordenes_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private FiOrdenes fiOrdenesId;

    public FiAdjuntos() {
    }

    public FiAdjuntos(Integer id) {
        this.id = id;
    }

    public FiAdjuntos(Integer id, int maeTipo, String nombre, String ruta, String archivo, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeTipo = maeTipo;
        this.nombre = nombre;
        this.ruta = ruta;
        this.archivo = archivo;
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

    public int getMaeTipo() {
        return maeTipo;
    }

    public void setMaeTipo(int maeTipo) {
        this.maeTipo = maeTipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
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

    public FiOrdenes getFiOrdenesId() {
        return fiOrdenesId;
    }

    public void setFiOrdenesId(FiOrdenes fiOrdenesId) {
        this.fiOrdenesId = fiOrdenesId;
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
        if (!(object instanceof FiAdjuntos)) {
            return false;
        }
        FiAdjuntos other = (FiAdjuntos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.FiAdjuntos[ id=" + id + " ]";
    }
    
}
