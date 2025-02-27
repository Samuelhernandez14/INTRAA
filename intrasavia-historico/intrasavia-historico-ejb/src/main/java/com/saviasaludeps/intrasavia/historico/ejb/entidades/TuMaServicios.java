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
@Table(name = "tu_ma_servicios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TuMaServicios.findAll", query = "SELECT t FROM TuMaServicios t"),
    @NamedQuery(name = "TuMaServicios.findById", query = "SELECT t FROM TuMaServicios t WHERE t.id = :id"),
    @NamedQuery(name = "TuMaServicios.findByIdMaServicio", query = "SELECT t FROM TuMaServicios t WHERE t.idMaServicio = :idMaServicio"),
    @NamedQuery(name = "TuMaServicios.findByNombre", query = "SELECT t FROM TuMaServicios t WHERE t.nombre = :nombre"),
    @NamedQuery(name = "TuMaServicios.findByCodigo", query = "SELECT t FROM TuMaServicios t WHERE t.codigo = :codigo"),
    @NamedQuery(name = "TuMaServicios.findByMedicamentoMarca", query = "SELECT t FROM TuMaServicios t WHERE t.medicamentoMarca = :medicamentoMarca"),
    @NamedQuery(name = "TuMaServicios.findByPresentacion", query = "SELECT t FROM TuMaServicios t WHERE t.presentacion = :presentacion"),
    @NamedQuery(name = "TuMaServicios.findByDescripcion", query = "SELECT t FROM TuMaServicios t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TuMaServicios.findByIpsDestino", query = "SELECT t FROM TuMaServicios t WHERE t.ipsDestino = :ipsDestino"),
    @NamedQuery(name = "TuMaServicios.findByCantidad", query = "SELECT t FROM TuMaServicios t WHERE t.cantidad = :cantidad"),
    @NamedQuery(name = "TuMaServicios.findByUsuarioCrea", query = "SELECT t FROM TuMaServicios t WHERE t.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "TuMaServicios.findByTerminalIp", query = "SELECT t FROM TuMaServicios t WHERE t.terminalIp = :terminalIp"),
    @NamedQuery(name = "TuMaServicios.findByFechaHoraCrea", query = "SELECT t FROM TuMaServicios t WHERE t.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "TuMaServicios.findByUsuarioModifica", query = "SELECT t FROM TuMaServicios t WHERE t.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "TuMaServicios.findByTerminalModifica", query = "SELECT t FROM TuMaServicios t WHERE t.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "TuMaServicios.findByFechaHoraModifica", query = "SELECT t FROM TuMaServicios t WHERE t.fechaHoraModifica = :fechaHoraModifica")})
public class TuMaServicios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_ma_servicio")
    private int idMaServicio;
    @Size(max = 512)
    @Column(name = "nombre")
    private String nombre;
    @Size(max = 64)
    @Column(name = "codigo")
    private String codigo;
    @Column(name = "medicamento_marca")
    private Boolean medicamentoMarca;
    @Column(name = "presentacion")
    private Boolean presentacion;
    @Size(max = 512)
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "ips_destino")
    private Boolean ipsDestino;
    @Column(name = "cantidad")
    private Boolean cantidad;
    @Size(max = 100)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @Size(max = 100)
    @Column(name = "terminal_ip")
    private String terminalIp;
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

    public TuMaServicios() {
    }

    public TuMaServicios(Integer id) {
        this.id = id;
    }

    public TuMaServicios(Integer id, int idMaServicio) {
        this.id = id;
        this.idMaServicio = idMaServicio;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getIdMaServicio() {
        return idMaServicio;
    }

    public void setIdMaServicio(int idMaServicio) {
        this.idMaServicio = idMaServicio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Boolean getMedicamentoMarca() {
        return medicamentoMarca;
    }

    public void setMedicamentoMarca(Boolean medicamentoMarca) {
        this.medicamentoMarca = medicamentoMarca;
    }

    public Boolean getPresentacion() {
        return presentacion;
    }

    public void setPresentacion(Boolean presentacion) {
        this.presentacion = presentacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getIpsDestino() {
        return ipsDestino;
    }

    public void setIpsDestino(Boolean ipsDestino) {
        this.ipsDestino = ipsDestino;
    }

    public Boolean getCantidad() {
        return cantidad;
    }

    public void setCantidad(Boolean cantidad) {
        this.cantidad = cantidad;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getTerminalIp() {
        return terminalIp;
    }

    public void setTerminalIp(String terminalIp) {
        this.terminalIp = terminalIp;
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
        if (!(object instanceof TuMaServicios)) {
            return false;
        }
        TuMaServicios other = (TuMaServicios) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.TuMaServicios[ id=" + id + " ]";
    }
    
}
