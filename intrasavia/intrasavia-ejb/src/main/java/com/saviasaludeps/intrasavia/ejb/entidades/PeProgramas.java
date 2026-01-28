/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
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
@Table(name = "pe_programas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PeProgramas.findAll", query = "SELECT p FROM PeProgramas p"),
    @NamedQuery(name = "PeProgramas.findById", query = "SELECT p FROM PeProgramas p WHERE p.id = :id"),
    @NamedQuery(name = "PeProgramas.findByCodigoPrograma", query = "SELECT p FROM PeProgramas p WHERE p.codigoPrograma = :codigoPrograma"),
    @NamedQuery(name = "PeProgramas.findByDescripcionPrograma", query = "SELECT p FROM PeProgramas p WHERE p.descripcionPrograma = :descripcionPrograma"),
    @NamedQuery(name = "PeProgramas.findByTipo", query = "SELECT p FROM PeProgramas p WHERE p.tipo = :tipo"),
    @NamedQuery(name = "PeProgramas.findByActivo", query = "SELECT p FROM PeProgramas p WHERE p.activo = :activo"),
    @NamedQuery(name = "PeProgramas.findByUsuarioCrea", query = "SELECT p FROM PeProgramas p WHERE p.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "PeProgramas.findByTerminalCrea", query = "SELECT p FROM PeProgramas p WHERE p.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "PeProgramas.findByFechaHoraCrea", query = "SELECT p FROM PeProgramas p WHERE p.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "PeProgramas.findByUsuarioModifica", query = "SELECT p FROM PeProgramas p WHERE p.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "PeProgramas.findByTerminalModifica", query = "SELECT p FROM PeProgramas p WHERE p.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "PeProgramas.findByFechaHoraModifica", query = "SELECT p FROM PeProgramas p WHERE p.fechaHoraModifica = :fechaHoraModifica")})
public class PeProgramas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "codigo_programa")
    private String codigoPrograma;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "descripcion_programa")
    private String descripcionPrograma;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo")
    private int tipo;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "peProgramasId", fetch = FetchType.LAZY)
    private List<PeUsuariosProgramas> peUsuariosProgramasList;
    @JoinColumn(name = "usuarios_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Usuarios usuariosId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "peProgramasId", fetch = FetchType.LAZY)
    private List<PeIpsProgramas> peIpsProgramasList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "peProgramasId", fetch = FetchType.LAZY)
    private List<PeAfiliadosProgramas> peAfiliadosProgramasList;

    public PeProgramas() {
    }

    public PeProgramas(Integer id) {
        this.id = id;
    }

    public PeProgramas(Integer id, String codigoPrograma, String descripcionPrograma, int tipo, boolean activo, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.codigoPrograma = codigoPrograma;
        this.descripcionPrograma = descripcionPrograma;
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

    public String getCodigoPrograma() {
        return codigoPrograma;
    }

    public void setCodigoPrograma(String codigoPrograma) {
        this.codigoPrograma = codigoPrograma;
    }

    public String getDescripcionPrograma() {
        return descripcionPrograma;
    }

    public void setDescripcionPrograma(String descripcionPrograma) {
        this.descripcionPrograma = descripcionPrograma;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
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

    @XmlTransient
    public List<PeUsuariosProgramas> getPeUsuariosProgramasList() {
        return peUsuariosProgramasList;
    }

    public void setPeUsuariosProgramasList(List<PeUsuariosProgramas> peUsuariosProgramasList) {
        this.peUsuariosProgramasList = peUsuariosProgramasList;
    }

    public Usuarios getUsuariosId() {
        return usuariosId;
    }

    public void setUsuariosId(Usuarios usuariosId) {
        this.usuariosId = usuariosId;
    }

    @XmlTransient
    public List<PeIpsProgramas> getPeIpsProgramasList() {
        return peIpsProgramasList;
    }

    public void setPeIpsProgramasList(List<PeIpsProgramas> peIpsProgramasList) {
        this.peIpsProgramasList = peIpsProgramasList;
    }

    @XmlTransient
    public List<PeAfiliadosProgramas> getPeAfiliadosProgramasList() {
        return peAfiliadosProgramasList;
    }

    public void setPeAfiliadosProgramasList(List<PeAfiliadosProgramas> peAfiliadosProgramasList) {
        this.peAfiliadosProgramasList = peAfiliadosProgramasList;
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
        if (!(object instanceof PeProgramas)) {
            return false;
        }
        PeProgramas other = (PeProgramas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.PeProgramas[ id=" + id + " ]";
    }
    
}
