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
@Table(name = "tu_tutelas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TuTutelas.findAll", query = "SELECT t FROM TuTutelas t"),
    @NamedQuery(name = "TuTutelas.findById", query = "SELECT t FROM TuTutelas t WHERE t.id = :id"),
    @NamedQuery(name = "TuTutelas.findByIdTutela", query = "SELECT t FROM TuTutelas t WHERE t.idTutela = :idTutela"),
    @NamedQuery(name = "TuTutelas.findByIdAfiliado", query = "SELECT t FROM TuTutelas t WHERE t.idAfiliado = :idAfiliado"),
    @NamedQuery(name = "TuTutelas.findByIdEstadoActual", query = "SELECT t FROM TuTutelas t WHERE t.idEstadoActual = :idEstadoActual"),
    @NamedQuery(name = "TuTutelas.findByIdEstadoTutelaActual", query = "SELECT t FROM TuTutelas t WHERE t.idEstadoTutelaActual = :idEstadoTutelaActual"),
    @NamedQuery(name = "TuTutelas.findByIdPais", query = "SELECT t FROM TuTutelas t WHERE t.idPais = :idPais"),
    @NamedQuery(name = "TuTutelas.findByIdDepartamento", query = "SELECT t FROM TuTutelas t WHERE t.idDepartamento = :idDepartamento"),
    @NamedQuery(name = "TuTutelas.findByIdMunicipio", query = "SELECT t FROM TuTutelas t WHERE t.idMunicipio = :idMunicipio"),
    @NamedQuery(name = "TuTutelas.findByNumeroRadicado", query = "SELECT t FROM TuTutelas t WHERE t.numeroRadicado = :numeroRadicado"),
    @NamedQuery(name = "TuTutelas.findByUsuarioCrea", query = "SELECT t FROM TuTutelas t WHERE t.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "TuTutelas.findByTerminalCrea", query = "SELECT t FROM TuTutelas t WHERE t.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "TuTutelas.findByFechaHoraCrea", query = "SELECT t FROM TuTutelas t WHERE t.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "TuTutelas.findByUsuarioModifica", query = "SELECT t FROM TuTutelas t WHERE t.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "TuTutelas.findByTerminalModifica", query = "SELECT t FROM TuTutelas t WHERE t.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "TuTutelas.findByFechaHoraModifica", query = "SELECT t FROM TuTutelas t WHERE t.fechaHoraModifica = :fechaHoraModifica")})
public class TuTutelas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private int id;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_tutela")
    private Integer idTutela;
    @Column(name = "id_afiliado")
    private Integer idAfiliado;
    @Column(name = "id_estado_actual")
    private Integer idEstadoActual;
    @Column(name = "id_estado_tutela_actual")
    private Integer idEstadoTutelaActual;
    @Column(name = "id_pais")
    private Integer idPais;
    @Column(name = "id_departamento")
    private Integer idDepartamento;
    @Column(name = "id_municipio")
    private Integer idMunicipio;
    @Size(max = 32)
    @Column(name = "numero_radicado")
    private String numeroRadicado;
    @Size(max = 100)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Size(max = 100)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @Size(max = 20)
    @Column(name = "usuario_modifica")
    private String usuarioModifica;
    @Size(max = 15)
    @Column(name = "terminal_modifica")
    private String terminalModifica;
    @Column(name = "fecha_hora_modifica")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraModifica;

    public TuTutelas() {
    }

    public TuTutelas(Integer idTutela) {
        this.idTutela = idTutela;
    }

    public TuTutelas(Integer idTutela, int id) {
        this.idTutela = idTutela;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Integer getIdTutela() {
        return idTutela;
    }

    public void setIdTutela(Integer idTutela) {
        this.idTutela = idTutela;
    }

    public Integer getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(Integer idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public Integer getIdEstadoActual() {
        return idEstadoActual;
    }

    public void setIdEstadoActual(Integer idEstadoActual) {
        this.idEstadoActual = idEstadoActual;
    }

    public Integer getIdEstadoTutelaActual() {
        return idEstadoTutelaActual;
    }

    public void setIdEstadoTutelaActual(Integer idEstadoTutelaActual) {
        this.idEstadoTutelaActual = idEstadoTutelaActual;
    }

    public Integer getIdPais() {
        return idPais;
    }

    public void setIdPais(Integer idPais) {
        this.idPais = idPais;
    }

    public Integer getIdDepartamento() {
        return idDepartamento;
    }

    public void setIdDepartamento(Integer idDepartamento) {
        this.idDepartamento = idDepartamento;
    }

    public Integer getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(Integer idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public String getNumeroRadicado() {
        return numeroRadicado;
    }

    public void setNumeroRadicado(String numeroRadicado) {
        this.numeroRadicado = numeroRadicado;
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
        hash += (idTutela != null ? idTutela.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TuTutelas)) {
            return false;
        }
        TuTutelas other = (TuTutelas) object;
        if ((this.idTutela == null && other.idTutela != null) || (this.idTutela != null && !this.idTutela.equals(other.idTutela))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.TuTutelas[ idTutela=" + idTutela + " ]";
    }
    
}
