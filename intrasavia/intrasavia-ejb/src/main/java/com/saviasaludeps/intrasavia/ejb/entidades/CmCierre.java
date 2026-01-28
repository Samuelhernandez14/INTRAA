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
@Table(name = "cm_cierre")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CmCierre.findAll", query = "SELECT c FROM CmCierre c"),
    @NamedQuery(name = "CmCierre.findById", query = "SELECT c FROM CmCierre c WHERE c.id = :id"),
    @NamedQuery(name = "CmCierre.findByBasesDatosId", query = "SELECT c FROM CmCierre c WHERE c.basesDatosId = :basesDatosId"),
    @NamedQuery(name = "CmCierre.findByFechaDesde", query = "SELECT c FROM CmCierre c WHERE c.fechaDesde = :fechaDesde"),
    @NamedQuery(name = "CmCierre.findByFechaHasta", query = "SELECT c FROM CmCierre c WHERE c.fechaHasta = :fechaHasta"),
    @NamedQuery(name = "CmCierre.findByEstado", query = "SELECT c FROM CmCierre c WHERE c.estado = :estado"),
    @NamedQuery(name = "CmCierre.findByRegistros", query = "SELECT c FROM CmCierre c WHERE c.registros = :registros"),
    @NamedQuery(name = "CmCierre.findByFechaHoraInicioBk", query = "SELECT c FROM CmCierre c WHERE c.fechaHoraInicioBk = :fechaHoraInicioBk"),
    @NamedQuery(name = "CmCierre.findByFechaHoraFinBk", query = "SELECT c FROM CmCierre c WHERE c.fechaHoraFinBk = :fechaHoraFinBk"),
    @NamedQuery(name = "CmCierre.findByFechaHoraInicioActualiza", query = "SELECT c FROM CmCierre c WHERE c.fechaHoraInicioActualiza = :fechaHoraInicioActualiza"),
    @NamedQuery(name = "CmCierre.findByFechaHoraFinActualiza", query = "SELECT c FROM CmCierre c WHERE c.fechaHoraFinActualiza = :fechaHoraFinActualiza"),
    @NamedQuery(name = "CmCierre.findByUsuarioCrea", query = "SELECT c FROM CmCierre c WHERE c.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "CmCierre.findByTerminalCrea", query = "SELECT c FROM CmCierre c WHERE c.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "CmCierre.findByFechaHoraCrea", query = "SELECT c FROM CmCierre c WHERE c.fechaHoraCrea = :fechaHoraCrea")})
public class CmCierre implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "bases_datos_id")
    private int basesDatosId;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_desde")
    @Temporal(TemporalType.DATE)
    private Date fechaDesde;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hasta")
    @Temporal(TemporalType.DATE)
    private Date fechaHasta;
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado")
    private int estado;
    @Column(name = "registros")
    private Integer registros;
    @Column(name = "fecha_hora_inicio_bk")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInicioBk;
    @Column(name = "fecha_hora_fin_bk")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraFinBk;
    @Column(name = "fecha_hora_inicio_actualiza")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInicioActualiza;
    @Column(name = "fecha_hora_fin_actualiza")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraFinActualiza;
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
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Empresas empresasId;

    public CmCierre() {
    }

    public CmCierre(Integer id) {
        this.id = id;
    }

    public CmCierre(Integer id, int basesDatosId, Date fechaDesde, Date fechaHasta, int estado, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.basesDatosId = basesDatosId;
        this.fechaDesde = fechaDesde;
        this.fechaHasta = fechaHasta;
        this.estado = estado;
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

    public int getBasesDatosId() {
        return basesDatosId;
    }

    public void setBasesDatosId(int basesDatosId) {
        this.basesDatosId = basesDatosId;
    }

    public Date getFechaDesde() {
        return fechaDesde;
    }

    public void setFechaDesde(Date fechaDesde) {
        this.fechaDesde = fechaDesde;
    }

    public Date getFechaHasta() {
        return fechaHasta;
    }

    public void setFechaHasta(Date fechaHasta) {
        this.fechaHasta = fechaHasta;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public Integer getRegistros() {
        return registros;
    }

    public void setRegistros(Integer registros) {
        this.registros = registros;
    }

    public Date getFechaHoraInicioBk() {
        return fechaHoraInicioBk;
    }

    public void setFechaHoraInicioBk(Date fechaHoraInicioBk) {
        this.fechaHoraInicioBk = fechaHoraInicioBk;
    }

    public Date getFechaHoraFinBk() {
        return fechaHoraFinBk;
    }

    public void setFechaHoraFinBk(Date fechaHoraFinBk) {
        this.fechaHoraFinBk = fechaHoraFinBk;
    }

    public Date getFechaHoraInicioActualiza() {
        return fechaHoraInicioActualiza;
    }

    public void setFechaHoraInicioActualiza(Date fechaHoraInicioActualiza) {
        this.fechaHoraInicioActualiza = fechaHoraInicioActualiza;
    }

    public Date getFechaHoraFinActualiza() {
        return fechaHoraFinActualiza;
    }

    public void setFechaHoraFinActualiza(Date fechaHoraFinActualiza) {
        this.fechaHoraFinActualiza = fechaHoraFinActualiza;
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

    public Empresas getEmpresasId() {
        return empresasId;
    }

    public void setEmpresasId(Empresas empresasId) {
        this.empresasId = empresasId;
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
        if (!(object instanceof CmCierre)) {
            return false;
        }
        CmCierre other = (CmCierre) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.CmCierre[ id=" + id + " ]";
    }
    
}
