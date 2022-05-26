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
@Table(name = "ms_solicitantes")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MsSolicitantes.findAll", query = "SELECT m FROM MsSolicitantes m"),
    @NamedQuery(name = "MsSolicitantes.findById", query = "SELECT m FROM MsSolicitantes m WHERE m.id = :id"),
    @NamedQuery(name = "MsSolicitantes.findByMaeTipoDocumentoId", query = "SELECT m FROM MsSolicitantes m WHERE m.maeTipoDocumentoId = :maeTipoDocumentoId"),
    @NamedQuery(name = "MsSolicitantes.findByMaeTipoDocumentoNombre", query = "SELECT m FROM MsSolicitantes m WHERE m.maeTipoDocumentoNombre = :maeTipoDocumentoNombre"),
    @NamedQuery(name = "MsSolicitantes.findByMaeTipoDocumentoValor", query = "SELECT m FROM MsSolicitantes m WHERE m.maeTipoDocumentoValor = :maeTipoDocumentoValor"),
    @NamedQuery(name = "MsSolicitantes.findByMaeCargoId", query = "SELECT m FROM MsSolicitantes m WHERE m.maeCargoId = :maeCargoId"),
    @NamedQuery(name = "MsSolicitantes.findByMaeCargoNombre", query = "SELECT m FROM MsSolicitantes m WHERE m.maeCargoNombre = :maeCargoNombre"),
    @NamedQuery(name = "MsSolicitantes.findByMaeCargoValor", query = "SELECT m FROM MsSolicitantes m WHERE m.maeCargoValor = :maeCargoValor"),
    @NamedQuery(name = "MsSolicitantes.findByNumeroDocumento", query = "SELECT m FROM MsSolicitantes m WHERE m.numeroDocumento = :numeroDocumento"),
    @NamedQuery(name = "MsSolicitantes.findByNombres", query = "SELECT m FROM MsSolicitantes m WHERE m.nombres = :nombres"),
    @NamedQuery(name = "MsSolicitantes.findByApellidos", query = "SELECT m FROM MsSolicitantes m WHERE m.apellidos = :apellidos"),
    @NamedQuery(name = "MsSolicitantes.findByCorreoElectronico", query = "SELECT m FROM MsSolicitantes m WHERE m.correoElectronico = :correoElectronico"),
    @NamedQuery(name = "MsSolicitantes.findByTelefono", query = "SELECT m FROM MsSolicitantes m WHERE m.telefono = :telefono"),
    @NamedQuery(name = "MsSolicitantes.findByCelular", query = "SELECT m FROM MsSolicitantes m WHERE m.celular = :celular"),
    @NamedQuery(name = "MsSolicitantes.findByUsuarioCrea", query = "SELECT m FROM MsSolicitantes m WHERE m.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "MsSolicitantes.findByTerminalCrea", query = "SELECT m FROM MsSolicitantes m WHERE m.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "MsSolicitantes.findByFechaHoraCrea", query = "SELECT m FROM MsSolicitantes m WHERE m.fechaHoraCrea = :fechaHoraCrea")})
public class MsSolicitantes implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo_documento_id")
    private int maeTipoDocumentoId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "mae_tipo_documento_nombre")
    private String maeTipoDocumentoNombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "mae_tipo_documento_valor")
    private String maeTipoDocumentoValor;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_cargo_id")
    private int maeCargoId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "mae_cargo_nombre")
    private String maeCargoNombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "mae_cargo_valor")
    private String maeCargoValor;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "numero_documento")
    private String numeroDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "nombres")
    private String nombres;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "apellidos")
    private String apellidos;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "correo_electronico")
    private String correoElectronico;
    @Size(max = 16)
    @Column(name = "telefono")
    private String telefono;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "celular")
    private String celular;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "msSolicitantesId")
    private List<MsSolicitudes> msSolicitudesList;

    public MsSolicitantes() {
    }

    public MsSolicitantes(Integer id) {
        this.id = id;
    }

    public MsSolicitantes(Integer id, int maeTipoDocumentoId, String maeTipoDocumentoNombre, String maeTipoDocumentoValor, int maeCargoId, String maeCargoNombre, String maeCargoValor, String numeroDocumento, String nombres, String apellidos, String correoElectronico, String celular, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeTipoDocumentoId = maeTipoDocumentoId;
        this.maeTipoDocumentoNombre = maeTipoDocumentoNombre;
        this.maeTipoDocumentoValor = maeTipoDocumentoValor;
        this.maeCargoId = maeCargoId;
        this.maeCargoNombre = maeCargoNombre;
        this.maeCargoValor = maeCargoValor;
        this.numeroDocumento = numeroDocumento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correoElectronico = correoElectronico;
        this.celular = celular;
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

    public int getMaeTipoDocumentoId() {
        return maeTipoDocumentoId;
    }

    public void setMaeTipoDocumentoId(int maeTipoDocumentoId) {
        this.maeTipoDocumentoId = maeTipoDocumentoId;
    }

    public String getMaeTipoDocumentoNombre() {
        return maeTipoDocumentoNombre;
    }

    public void setMaeTipoDocumentoNombre(String maeTipoDocumentoNombre) {
        this.maeTipoDocumentoNombre = maeTipoDocumentoNombre;
    }

    public String getMaeTipoDocumentoValor() {
        return maeTipoDocumentoValor;
    }

    public void setMaeTipoDocumentoValor(String maeTipoDocumentoValor) {
        this.maeTipoDocumentoValor = maeTipoDocumentoValor;
    }

    public int getMaeCargoId() {
        return maeCargoId;
    }

    public void setMaeCargoId(int maeCargoId) {
        this.maeCargoId = maeCargoId;
    }

    public String getMaeCargoNombre() {
        return maeCargoNombre;
    }

    public void setMaeCargoNombre(String maeCargoNombre) {
        this.maeCargoNombre = maeCargoNombre;
    }

    public String getMaeCargoValor() {
        return maeCargoValor;
    }

    public void setMaeCargoValor(String maeCargoValor) {
        this.maeCargoValor = maeCargoValor;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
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

    @XmlTransient
    public List<MsSolicitudes> getMsSolicitudesList() {
        return msSolicitudesList;
    }

    public void setMsSolicitudesList(List<MsSolicitudes> msSolicitudesList) {
        this.msSolicitudesList = msSolicitudesList;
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
        if (!(object instanceof MsSolicitantes)) {
            return false;
        }
        MsSolicitantes other = (MsSolicitantes) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.MsSolicitantes[ id=" + id + " ]";
    }
    
}
