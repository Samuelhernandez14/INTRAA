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
@Table(name = "tu_ma_estados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TuMaEstados.findAll", query = "SELECT t FROM TuMaEstados t"),
    @NamedQuery(name = "TuMaEstados.findById", query = "SELECT t FROM TuMaEstados t WHERE t.id = :id"),
    @NamedQuery(name = "TuMaEstados.findByIdMaEstado", query = "SELECT t FROM TuMaEstados t WHERE t.idMaEstado = :idMaEstado"),
    @NamedQuery(name = "TuMaEstados.findByNombre", query = "SELECT t FROM TuMaEstados t WHERE t.nombre = :nombre"),
    @NamedQuery(name = "TuMaEstados.findByActivo", query = "SELECT t FROM TuMaEstados t WHERE t.activo = :activo"),
    @NamedQuery(name = "TuMaEstados.findByRepartoAutomatico", query = "SELECT t FROM TuMaEstados t WHERE t.repartoAutomatico = :repartoAutomatico"),
    @NamedQuery(name = "TuMaEstados.findByIdRolResponsable", query = "SELECT t FROM TuMaEstados t WHERE t.idRolResponsable = :idRolResponsable"),
    @NamedQuery(name = "TuMaEstados.findByEstadosAsociados", query = "SELECT t FROM TuMaEstados t WHERE t.estadosAsociados = :estadosAsociados"),
    @NamedQuery(name = "TuMaEstados.findByIdGrupo", query = "SELECT t FROM TuMaEstados t WHERE t.idGrupo = :idGrupo"),
    @NamedQuery(name = "TuMaEstados.findByUsuarioCrea", query = "SELECT t FROM TuMaEstados t WHERE t.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "TuMaEstados.findByTerminalCrea", query = "SELECT t FROM TuMaEstados t WHERE t.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "TuMaEstados.findByFechaHoraCrea", query = "SELECT t FROM TuMaEstados t WHERE t.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "TuMaEstados.findByUsuarioModifica", query = "SELECT t FROM TuMaEstados t WHERE t.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "TuMaEstados.findByTerminalModifica", query = "SELECT t FROM TuMaEstados t WHERE t.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "TuMaEstados.findByFechaHoraModifica", query = "SELECT t FROM TuMaEstados t WHERE t.fechaHoraModifica = :fechaHoraModifica")})
public class TuMaEstados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private Integer id;
    @Column(name = "id_ma_estado")
    private Integer idMaEstado;
    @Size(max = 50)
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "activo")
    private Boolean activo;
    @Column(name = "reparto_automatico")
    private Boolean repartoAutomatico;
    @Column(name = "id_rol_responsable")
    private Integer idRolResponsable;
    @Size(max = 100)
    @Column(name = "estados_asociados")
    private String estadosAsociados;
    @Column(name = "id_grupo")
    private Integer idGrupo;
    @Size(max = 100)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Size(max = 100)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @Size(max = 100)
    @Column(name = "usuario_modifica")
    private String usuarioModifica;
    @Size(max = 100)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;

    public TuMaEstados() {
    }

    public TuMaEstados(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdMaEstado() {
        return idMaEstado;
    }

    public void setIdMaEstado(Integer idMaEstado) {
        this.idMaEstado = idMaEstado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Boolean getRepartoAutomatico() {
        return repartoAutomatico;
    }

    public void setRepartoAutomatico(Boolean repartoAutomatico) {
        this.repartoAutomatico = repartoAutomatico;
    }

    public Integer getIdRolResponsable() {
        return idRolResponsable;
    }

    public void setIdRolResponsable(Integer idRolResponsable) {
        this.idRolResponsable = idRolResponsable;
    }

    public String getEstadosAsociados() {
        return estadosAsociados;
    }

    public void setEstadosAsociados(String estadosAsociados) {
        this.estadosAsociados = estadosAsociados;
    }

    public Integer getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(Integer idGrupo) {
        this.idGrupo = idGrupo;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TuMaEstados)) {
            return false;
        }
        TuMaEstados other = (TuMaEstados) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.TuMaEstados[ id=" + id + " ]";
    }
    
}
