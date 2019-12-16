/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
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
 * @author jgramirez
 */
@Entity
@Table(name = "maestros")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Maestros.findAll", query = "SELECT m FROM Maestros m")
    , @NamedQuery(name = "Maestros.findById", query = "SELECT m FROM Maestros m WHERE m.id = :id")
    , @NamedQuery(name = "Maestros.findByNombre", query = "SELECT m FROM Maestros m WHERE m.nombre = :nombre")
    , @NamedQuery(name = "Maestros.findByTipo", query = "SELECT m FROM Maestros m WHERE m.tipo = :tipo")
    , @NamedQuery(name = "Maestros.findByValor", query = "SELECT m FROM Maestros m WHERE m.valor = :valor")
    , @NamedQuery(name = "Maestros.findByDescripcion", query = "SELECT m FROM Maestros m WHERE m.descripcion = :descripcion")
    , @NamedQuery(name = "Maestros.findByActivo", query = "SELECT m FROM Maestros m WHERE m.activo = :activo")
    , @NamedQuery(name = "Maestros.findByUsuarioCrea", query = "SELECT m FROM Maestros m WHERE m.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "Maestros.findByTerminalCrea", query = "SELECT m FROM Maestros m WHERE m.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "Maestros.findByFechaHoraCrea", query = "SELECT m FROM Maestros m WHERE m.fechaHoraCrea = :fechaHoraCrea")
    , @NamedQuery(name = "Maestros.findByUsuarioModifica", query = "SELECT m FROM Maestros m WHERE m.usuarioModifica = :usuarioModifica")
    , @NamedQuery(name = "Maestros.findByTerminalModifica", query = "SELECT m FROM Maestros m WHERE m.terminalModifica = :terminalModifica")
    , @NamedQuery(name = "Maestros.findByFechaHoraModifica", query = "SELECT m FROM Maestros m WHERE m.fechaHoraModifica = :fechaHoraModifica")})
public class Maestros implements Serializable {

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "grupoRiesgo")
    private List<RecobrosTutela> recobrosTutelaList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tecnologiaSolicitada")
    private List<RecobrosTutela> recobrosTutelaList1;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "decisionRecobro")
    private List<RecobrosTutela> recobrosTutelaList2;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "controlGestion")
    private List<RecobrosTutela> recobrosTutelaList3;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "ambito")
    private List<RecobrosTutela> recobrosTutelaList4;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "falloPlataforma")
    private List<RecobrosTutela> recobrosTutelaList5;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tecnologiaCubiertaFallo")
    private List<RecobrosTutela> recobrosTutelaList6;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "estadoTecnologiaFallo")
    private List<RecobrosTutela> recobrosTutelaList7;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tecnologiaRecobrable")
    private List<RecobrosTutela> recobrosTutelaList8;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "prescripcionFormula")
    private List<RecobrosTutela> recobrosTutelaList9;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "decisionEvaluadorIntegra")
    private List<RecobrosTutela> recobrosTutelaList10;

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
    @ManyToOne
    private MaestroAcciones maestroAccionesId;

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

    @XmlTransient
    public List<RecobrosTutela> getRecobrosTutelaList() {
        return recobrosTutelaList;
    }

    public void setRecobrosTutelaList(List<RecobrosTutela> recobrosTutelaList) {
        this.recobrosTutelaList = recobrosTutelaList;
    }

    @XmlTransient
    public List<RecobrosTutela> getRecobrosTutelaList1() {
        return recobrosTutelaList1;
    }

    public void setRecobrosTutelaList1(List<RecobrosTutela> recobrosTutelaList1) {
        this.recobrosTutelaList1 = recobrosTutelaList1;
    }

    @XmlTransient
    public List<RecobrosTutela> getRecobrosTutelaList2() {
        return recobrosTutelaList2;
    }

    public void setRecobrosTutelaList2(List<RecobrosTutela> recobrosTutelaList2) {
        this.recobrosTutelaList2 = recobrosTutelaList2;
    }

    @XmlTransient
    public List<RecobrosTutela> getRecobrosTutelaList3() {
        return recobrosTutelaList3;
    }

    public void setRecobrosTutelaList3(List<RecobrosTutela> recobrosTutelaList3) {
        this.recobrosTutelaList3 = recobrosTutelaList3;
    }

    @XmlTransient
    public List<RecobrosTutela> getRecobrosTutelaList4() {
        return recobrosTutelaList4;
    }

    public void setRecobrosTutelaList4(List<RecobrosTutela> recobrosTutelaList4) {
        this.recobrosTutelaList4 = recobrosTutelaList4;
    }

    @XmlTransient
    public List<RecobrosTutela> getRecobrosTutelaList5() {
        return recobrosTutelaList5;
    }

    public void setRecobrosTutelaList5(List<RecobrosTutela> recobrosTutelaList5) {
        this.recobrosTutelaList5 = recobrosTutelaList5;
    }

    @XmlTransient
    public List<RecobrosTutela> getRecobrosTutelaList6() {
        return recobrosTutelaList6;
    }

    public void setRecobrosTutelaList6(List<RecobrosTutela> recobrosTutelaList6) {
        this.recobrosTutelaList6 = recobrosTutelaList6;
    }

    @XmlTransient
    public List<RecobrosTutela> getRecobrosTutelaList7() {
        return recobrosTutelaList7;
    }

    public void setRecobrosTutelaList7(List<RecobrosTutela> recobrosTutelaList7) {
        this.recobrosTutelaList7 = recobrosTutelaList7;
    }

    @XmlTransient
    public List<RecobrosTutela> getRecobrosTutelaList8() {
        return recobrosTutelaList8;
    }

    public void setRecobrosTutelaList8(List<RecobrosTutela> recobrosTutelaList8) {
        this.recobrosTutelaList8 = recobrosTutelaList8;
    }

    @XmlTransient
    public List<RecobrosTutela> getRecobrosTutelaList9() {
        return recobrosTutelaList9;
    }

    public void setRecobrosTutelaList9(List<RecobrosTutela> recobrosTutelaList9) {
        this.recobrosTutelaList9 = recobrosTutelaList9;
    }

    @XmlTransient
    public List<RecobrosTutela> getRecobrosTutelaList10() {
        return recobrosTutelaList10;
    }

    public void setRecobrosTutelaList10(List<RecobrosTutela> recobrosTutelaList10) {
        this.recobrosTutelaList10 = recobrosTutelaList10;
    }
    
}
