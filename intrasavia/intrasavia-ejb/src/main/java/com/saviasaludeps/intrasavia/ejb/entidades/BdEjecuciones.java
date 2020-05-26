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
 * @author drgiraldo
 */
@Entity
@Table(name = "bd_ejecuciones", catalog = "intra_savia", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "BdEjecuciones.findAll", query = "SELECT b FROM BdEjecuciones b")
    , @NamedQuery(name = "BdEjecuciones.findById", query = "SELECT b FROM BdEjecuciones b WHERE b.id = :id")
    , @NamedQuery(name = "BdEjecuciones.findByBasesDatosId", query = "SELECT b FROM BdEjecuciones b WHERE b.basesDatosId = :basesDatosId")
    , @NamedQuery(name = "BdEjecuciones.findByTiket", query = "SELECT b FROM BdEjecuciones b WHERE b.tiket = :tiket")
    , @NamedQuery(name = "BdEjecuciones.findByMotivo", query = "SELECT b FROM BdEjecuciones b WHERE b.motivo = :motivo")
    , @NamedQuery(name = "BdEjecuciones.findByScript1", query = "SELECT b FROM BdEjecuciones b WHERE b.script1 = :script1")
    , @NamedQuery(name = "BdEjecuciones.findByTiempoScript2", query = "SELECT b FROM BdEjecuciones b WHERE b.tiempoScript2 = :tiempoScript2")
    , @NamedQuery(name = "BdEjecuciones.findByScript2", query = "SELECT b FROM BdEjecuciones b WHERE b.script2 = :script2")
    , @NamedQuery(name = "BdEjecuciones.findByUsuarioCrea", query = "SELECT b FROM BdEjecuciones b WHERE b.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "BdEjecuciones.findByTerminalCrea", query = "SELECT b FROM BdEjecuciones b WHERE b.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "BdEjecuciones.findByFechaHoraCrea", query = "SELECT b FROM BdEjecuciones b WHERE b.fechaHoraCrea = :fechaHoraCrea")})
public class BdEjecuciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "bases_datos_id")
    private int basesDatosId;
    @Size(max = 45)
    @Column(name = "tiket")
    private String tiket;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20148)
    @Column(name = "motivo")
    private String motivo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2048)
    @Column(name = "script_1")
    private String script1;
    @Column(name = "tiempo_script_2")
    private Integer tiempoScript2;
    @Size(max = 2048)
    @Column(name = "script_2")
    private String script2;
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

    public BdEjecuciones() {
    }

    public BdEjecuciones(Integer id) {
        this.id = id;
    }

    public BdEjecuciones(Integer id, int basesDatosId, String motivo, String script1, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.basesDatosId = basesDatosId;
        this.motivo = motivo;
        this.script1 = script1;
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

    public String getTiket() {
        return tiket;
    }

    public void setTiket(String tiket) {
        this.tiket = tiket;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getScript1() {
        return script1;
    }

    public void setScript1(String script1) {
        this.script1 = script1;
    }

    public Integer getTiempoScript2() {
        return tiempoScript2;
    }

    public void setTiempoScript2(Integer tiempoScript2) {
        this.tiempoScript2 = tiempoScript2;
    }

    public String getScript2() {
        return script2;
    }

    public void setScript2(String script2) {
        this.script2 = script2;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof BdEjecuciones)) {
            return false;
        }
        BdEjecuciones other = (BdEjecuciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.BdEjecuciones[ id=" + id + " ]";
    }
    
}
