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
@Table(name = "fe_proveedores")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "FeProveedores.findAll", query = "SELECT f FROM FeProveedores f"),
    @NamedQuery(name = "FeProveedores.findById", query = "SELECT f FROM FeProveedores f WHERE f.id = :id"),
    @NamedQuery(name = "FeProveedores.findByMaeTipoDocumento", query = "SELECT f FROM FeProveedores f WHERE f.maeTipoDocumento = :maeTipoDocumento"),
    @NamedQuery(name = "FeProveedores.findByDocumento", query = "SELECT f FROM FeProveedores f WHERE f.documento = :documento"),
    @NamedQuery(name = "FeProveedores.findByRazonSocial", query = "SELECT f FROM FeProveedores f WHERE f.razonSocial = :razonSocial"),
    @NamedQuery(name = "FeProveedores.findByNombreComercial", query = "SELECT f FROM FeProveedores f WHERE f.nombreComercial = :nombreComercial"),
    @NamedQuery(name = "FeProveedores.findByCodigoPrestador", query = "SELECT f FROM FeProveedores f WHERE f.codigoPrestador = :codigoPrestador"),
    @NamedQuery(name = "FeProveedores.findBySalud", query = "SELECT f FROM FeProveedores f WHERE f.salud = :salud"),
    @NamedQuery(name = "FeProveedores.findByAdmin", query = "SELECT f FROM FeProveedores f WHERE f.admin = :admin"),
    @NamedQuery(name = "FeProveedores.findByCorreoElectronico", query = "SELECT f FROM FeProveedores f WHERE f.correoElectronico = :correoElectronico"),
    @NamedQuery(name = "FeProveedores.findByTelefono", query = "SELECT f FROM FeProveedores f WHERE f.telefono = :telefono"),
    @NamedQuery(name = "FeProveedores.findByDireccion", query = "SELECT f FROM FeProveedores f WHERE f.direccion = :direccion"),
    @NamedQuery(name = "FeProveedores.findByUsuarioCrea", query = "SELECT f FROM FeProveedores f WHERE f.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "FeProveedores.findByTerminalCrea", query = "SELECT f FROM FeProveedores f WHERE f.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "FeProveedores.findByFechaHoraCrea", query = "SELECT f FROM FeProveedores f WHERE f.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "FeProveedores.findByUsuarioModifica", query = "SELECT f FROM FeProveedores f WHERE f.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "FeProveedores.findByTerminalModifica", query = "SELECT f FROM FeProveedores f WHERE f.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "FeProveedores.findByFechaHoraModifica", query = "SELECT f FROM FeProveedores f WHERE f.fechaHoraModifica = :fechaHoraModifica")})
public class FeProveedores implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "mae_tipo_documento")
    private int maeTipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "documento")
    private String documento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "razon_social")
    private String razonSocial;
    @Size(max = 128)
    @Column(name = "nombre_comercial")
    private String nombreComercial;
    @Size(max = 12)
    @Column(name = "codigo_prestador")
    private String codigoPrestador;
    @Basic(optional = false)
    @NotNull
    @Column(name = "salud")
    private boolean salud;
    @Basic(optional = false)
    @NotNull
    @Column(name = "admin")
    private boolean admin;
    @Size(max = 128)
    @Column(name = "correo_electronico")
    private String correoElectronico;
    @Size(max = 32)
    @Column(name = "telefono")
    private String telefono;
    @Size(max = 256)
    @Column(name = "direccion")
    private String direccion;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "feProveedoresId", fetch = FetchType.LAZY)
    private List<FeFacturas> feFacturasList;
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Empresas empresasId;
    @JoinColumn(name = "perfiles_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Perfiles perfilesId;
    @JoinColumn(name = "ubicaciones_id", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Ubicaciones ubicacionesId;

    public FeProveedores() {
    }

    public FeProveedores(Integer id) {
        this.id = id;
    }

    public FeProveedores(Integer id, int maeTipoDocumento, String documento, String razonSocial, boolean salud, boolean admin, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeTipoDocumento = maeTipoDocumento;
        this.documento = documento;
        this.razonSocial = razonSocial;
        this.salud = salud;
        this.admin = admin;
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

    public int getMaeTipoDocumento() {
        return maeTipoDocumento;
    }

    public void setMaeTipoDocumento(int maeTipoDocumento) {
        this.maeTipoDocumento = maeTipoDocumento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getCodigoPrestador() {
        return codigoPrestador;
    }

    public void setCodigoPrestador(String codigoPrestador) {
        this.codigoPrestador = codigoPrestador;
    }

    public boolean getSalud() {
        return salud;
    }

    public void setSalud(boolean salud) {
        this.salud = salud;
    }

    public boolean getAdmin() {
        return admin;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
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

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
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
    public List<FeFacturas> getFeFacturasList() {
        return feFacturasList;
    }

    public void setFeFacturasList(List<FeFacturas> feFacturasList) {
        this.feFacturasList = feFacturasList;
    }

    public Empresas getEmpresasId() {
        return empresasId;
    }

    public void setEmpresasId(Empresas empresasId) {
        this.empresasId = empresasId;
    }

    public Perfiles getPerfilesId() {
        return perfilesId;
    }

    public void setPerfilesId(Perfiles perfilesId) {
        this.perfilesId = perfilesId;
    }

    public Ubicaciones getUbicacionesId() {
        return ubicacionesId;
    }

    public void setUbicacionesId(Ubicaciones ubicacionesId) {
        this.ubicacionesId = ubicacionesId;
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
        if (!(object instanceof FeProveedores)) {
            return false;
        }
        FeProveedores other = (FeProveedores) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.FeProveedores[ id=" + id + " ]";
    }
    
}
