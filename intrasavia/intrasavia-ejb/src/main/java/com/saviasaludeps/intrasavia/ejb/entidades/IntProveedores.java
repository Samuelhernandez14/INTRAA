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
@Table(name = "int_proveedores")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "IntProveedores.findAll", query = "SELECT i FROM IntProveedores i"),
    @NamedQuery(name = "IntProveedores.findById", query = "SELECT i FROM IntProveedores i WHERE i.id = :id"),
    @NamedQuery(name = "IntProveedores.findByMaeTipoDocumento", query = "SELECT i FROM IntProveedores i WHERE i.maeTipoDocumento = :maeTipoDocumento"),
    @NamedQuery(name = "IntProveedores.findByDocumento", query = "SELECT i FROM IntProveedores i WHERE i.documento = :documento"),
    @NamedQuery(name = "IntProveedores.findByRazonSocial", query = "SELECT i FROM IntProveedores i WHERE i.razonSocial = :razonSocial"),
    @NamedQuery(name = "IntProveedores.findByNombreComercial", query = "SELECT i FROM IntProveedores i WHERE i.nombreComercial = :nombreComercial"),
    @NamedQuery(name = "IntProveedores.findByTelefono", query = "SELECT i FROM IntProveedores i WHERE i.telefono = :telefono"),
    @NamedQuery(name = "IntProveedores.findByDireccion", query = "SELECT i FROM IntProveedores i WHERE i.direccion = :direccion"),
    @NamedQuery(name = "IntProveedores.findByMaeTipoDocumentoRepresentante", query = "SELECT i FROM IntProveedores i WHERE i.maeTipoDocumentoRepresentante = :maeTipoDocumentoRepresentante"),
    @NamedQuery(name = "IntProveedores.findByDocumentoRepresentante", query = "SELECT i FROM IntProveedores i WHERE i.documentoRepresentante = :documentoRepresentante"),
    @NamedQuery(name = "IntProveedores.findByNombreRepresentante", query = "SELECT i FROM IntProveedores i WHERE i.nombreRepresentante = :nombreRepresentante"),
    @NamedQuery(name = "IntProveedores.findByContactoNombre", query = "SELECT i FROM IntProveedores i WHERE i.contactoNombre = :contactoNombre"),
    @NamedQuery(name = "IntProveedores.findByContactoCorreoElectronico", query = "SELECT i FROM IntProveedores i WHERE i.contactoCorreoElectronico = :contactoCorreoElectronico"),
    @NamedQuery(name = "IntProveedores.findByContactoTelefono", query = "SELECT i FROM IntProveedores i WHERE i.contactoTelefono = :contactoTelefono"),
    @NamedQuery(name = "IntProveedores.findByUsuarioCrea", query = "SELECT i FROM IntProveedores i WHERE i.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "IntProveedores.findByTerminalCrea", query = "SELECT i FROM IntProveedores i WHERE i.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "IntProveedores.findByFechaHoraCrea", query = "SELECT i FROM IntProveedores i WHERE i.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "IntProveedores.findByUsuarioModifica", query = "SELECT i FROM IntProveedores i WHERE i.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "IntProveedores.findByTerminalModifica", query = "SELECT i FROM IntProveedores i WHERE i.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "IntProveedores.findByFechaHoraModifica", query = "SELECT i FROM IntProveedores i WHERE i.fechaHoraModifica = :fechaHoraModifica")})
public class IntProveedores implements Serializable {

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
    @Size(min = 1, max = 256)
    @Column(name = "razon_social")
    private String razonSocial;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 128)
    @Column(name = "nombre_comercial")
    private String nombreComercial;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "telefono")
    private String telefono;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "mae_tipo_documento_representante")
    private Integer maeTipoDocumentoRepresentante;
    @Size(max = 16)
    @Column(name = "documento_representante")
    private String documentoRepresentante;
    @Size(max = 256)
    @Column(name = "nombre_representante")
    private String nombreRepresentante;
    @Size(max = 128)
    @Column(name = "contacto_nombre")
    private String contactoNombre;
    @Size(max = 128)
    @Column(name = "contacto_correo_electronico")
    private String contactoCorreoElectronico;
    @Size(max = 32)
    @Column(name = "contacto_telefono")
    private String contactoTelefono;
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
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GnEmpresas empresasId;
    @JoinColumn(name = "ubicaciones_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private GnUbicaciones ubicacionesId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "proveedoresId", fetch = FetchType.LAZY)
    private List<FiOrdenes> fiOrdenesList;
    @OneToMany(mappedBy = "proveedoresId", fetch = FetchType.LAZY)
    private List<GpProyectos> gpProyectosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "intProveedoresId", fetch = FetchType.LAZY)
    private List<PcContratos> pcContratosList;

    public IntProveedores() {
    }

    public IntProveedores(Integer id) {
        this.id = id;
    }

    public IntProveedores(Integer id, int maeTipoDocumento, String documento, String razonSocial, String nombreComercial, String telefono, String direccion, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeTipoDocumento = maeTipoDocumento;
        this.documento = documento;
        this.razonSocial = razonSocial;
        this.nombreComercial = nombreComercial;
        this.telefono = telefono;
        this.direccion = direccion;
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

    public Integer getMaeTipoDocumentoRepresentante() {
        return maeTipoDocumentoRepresentante;
    }

    public void setMaeTipoDocumentoRepresentante(Integer maeTipoDocumentoRepresentante) {
        this.maeTipoDocumentoRepresentante = maeTipoDocumentoRepresentante;
    }

    public String getDocumentoRepresentante() {
        return documentoRepresentante;
    }

    public void setDocumentoRepresentante(String documentoRepresentante) {
        this.documentoRepresentante = documentoRepresentante;
    }

    public String getNombreRepresentante() {
        return nombreRepresentante;
    }

    public void setNombreRepresentante(String nombreRepresentante) {
        this.nombreRepresentante = nombreRepresentante;
    }

    public String getContactoNombre() {
        return contactoNombre;
    }

    public void setContactoNombre(String contactoNombre) {
        this.contactoNombre = contactoNombre;
    }

    public String getContactoCorreoElectronico() {
        return contactoCorreoElectronico;
    }

    public void setContactoCorreoElectronico(String contactoCorreoElectronico) {
        this.contactoCorreoElectronico = contactoCorreoElectronico;
    }

    public String getContactoTelefono() {
        return contactoTelefono;
    }

    public void setContactoTelefono(String contactoTelefono) {
        this.contactoTelefono = contactoTelefono;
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

    public GnEmpresas getEmpresasId() {
        return empresasId;
    }

    public void setEmpresasId(GnEmpresas empresasId) {
        this.empresasId = empresasId;
    }

    public GnUbicaciones getUbicacionesId() {
        return ubicacionesId;
    }

    public void setUbicacionesId(GnUbicaciones ubicacionesId) {
        this.ubicacionesId = ubicacionesId;
    }

    @XmlTransient
    public List<FiOrdenes> getFiOrdenesList() {
        return fiOrdenesList;
    }

    public void setFiOrdenesList(List<FiOrdenes> fiOrdenesList) {
        this.fiOrdenesList = fiOrdenesList;
    }

    @XmlTransient
    public List<GpProyectos> getGpProyectosList() {
        return gpProyectosList;
    }

    public void setGpProyectosList(List<GpProyectos> gpProyectosList) {
        this.gpProyectosList = gpProyectosList;
    }

    @XmlTransient
    public List<PcContratos> getPcContratosList() {
        return pcContratosList;
    }

    public void setPcContratosList(List<PcContratos> pcContratosList) {
        this.pcContratosList = pcContratosList;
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
        if (!(object instanceof IntProveedores)) {
            return false;
        }
        IntProveedores other = (IntProveedores) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.IntProveedores[ id=" + id + " ]";
    }
    
}
