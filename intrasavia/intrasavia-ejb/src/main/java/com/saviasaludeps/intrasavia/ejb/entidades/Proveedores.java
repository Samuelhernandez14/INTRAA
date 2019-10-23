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
 * @author rpalacios
 */
@Entity
@Table(name = "proveedores")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Proveedores.findAll", query = "SELECT p FROM Proveedores p")
    , @NamedQuery(name = "Proveedores.findById", query = "SELECT p FROM Proveedores p WHERE p.id = :id")
    , @NamedQuery(name = "Proveedores.findByMaeTipoDocumento", query = "SELECT p FROM Proveedores p WHERE p.maeTipoDocumento = :maeTipoDocumento")
    , @NamedQuery(name = "Proveedores.findByDocumento", query = "SELECT p FROM Proveedores p WHERE p.documento = :documento")
    , @NamedQuery(name = "Proveedores.findByRazonSocial", query = "SELECT p FROM Proveedores p WHERE p.razonSocial = :razonSocial")
    , @NamedQuery(name = "Proveedores.findByNombreComercial", query = "SELECT p FROM Proveedores p WHERE p.nombreComercial = :nombreComercial")
    , @NamedQuery(name = "Proveedores.findByTelefono", query = "SELECT p FROM Proveedores p WHERE p.telefono = :telefono")
    , @NamedQuery(name = "Proveedores.findByDireccion", query = "SELECT p FROM Proveedores p WHERE p.direccion = :direccion")
    , @NamedQuery(name = "Proveedores.findByContactoNombre", query = "SELECT p FROM Proveedores p WHERE p.contactoNombre = :contactoNombre")
    , @NamedQuery(name = "Proveedores.findByContactoCorreoElectronico", query = "SELECT p FROM Proveedores p WHERE p.contactoCorreoElectronico = :contactoCorreoElectronico")
    , @NamedQuery(name = "Proveedores.findByContactoTelefono", query = "SELECT p FROM Proveedores p WHERE p.contactoTelefono = :contactoTelefono")
    , @NamedQuery(name = "Proveedores.findByMaeTipoDocumentoRepresentante", query = "SELECT p FROM Proveedores p WHERE p.maeTipoDocumentoRepresentante = :maeTipoDocumentoRepresentante")
    , @NamedQuery(name = "Proveedores.findByDocumentoRepresentante", query = "SELECT p FROM Proveedores p WHERE p.documentoRepresentante = :documentoRepresentante")
    , @NamedQuery(name = "Proveedores.findByNombreRepresentante", query = "SELECT p FROM Proveedores p WHERE p.nombreRepresentante = :nombreRepresentante")
    , @NamedQuery(name = "Proveedores.findByUsuarioCrea", query = "SELECT p FROM Proveedores p WHERE p.usuarioCrea = :usuarioCrea")
    , @NamedQuery(name = "Proveedores.findByTerminalCrea", query = "SELECT p FROM Proveedores p WHERE p.terminalCrea = :terminalCrea")
    , @NamedQuery(name = "Proveedores.findByFechaHoraCrea", query = "SELECT p FROM Proveedores p WHERE p.fechaHoraCrea = :fechaHoraCrea")
    , @NamedQuery(name = "Proveedores.findByUsuarioModifica", query = "SELECT p FROM Proveedores p WHERE p.usuarioModifica = :usuarioModifica")
    , @NamedQuery(name = "Proveedores.findByTerminalModifica", query = "SELECT p FROM Proveedores p WHERE p.terminalModifica = :terminalModifica")
    , @NamedQuery(name = "Proveedores.findByFechaHoraModifica", query = "SELECT p FROM Proveedores p WHERE p.fechaHoraModifica = :fechaHoraModifica")})
public class Proveedores implements Serializable {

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
    @Column(name = "mae_tipo_documento_representante")
    private int maeTipoDocumentoRepresentante;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 16)
    @Column(name = "documento_representante")
    private String documentoRepresentante;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "nombre_representante")
    private String nombreRepresentante;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "proveedoresId")
    private List<FiOrdenes> fiOrdenesList;
    @JoinColumn(name = "empresas_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Empresas empresasId;
    @JoinColumn(name = "ubicaciones_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Ubicaciones ubicacionesId;
    @OneToMany(mappedBy = "proveedoresId")
    private List<GpProyectos> gpProyectosList;
    @OneToMany(mappedBy = "proveedoresId")
    private List<Proyectos> proyectosList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "proveedoresId")
    private List<PcContratos> pcContratosList;

    public Proveedores() {
    }

    public Proveedores(Integer id) {
        this.id = id;
    }

    public Proveedores(Integer id, int maeTipoDocumento, String documento, String razonSocial, String nombreComercial, String telefono, String direccion, int maeTipoDocumentoRepresentante, String documentoRepresentante, String nombreRepresentante, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeTipoDocumento = maeTipoDocumento;
        this.documento = documento;
        this.razonSocial = razonSocial;
        this.nombreComercial = nombreComercial;
        this.telefono = telefono;
        this.direccion = direccion;
        this.maeTipoDocumentoRepresentante = maeTipoDocumentoRepresentante;
        this.documentoRepresentante = documentoRepresentante;
        this.nombreRepresentante = nombreRepresentante;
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

    public int getMaeTipoDocumentoRepresentante() {
        return maeTipoDocumentoRepresentante;
    }

    public void setMaeTipoDocumentoRepresentante(int maeTipoDocumentoRepresentante) {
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
    public List<FiOrdenes> getFiOrdenesList() {
        return fiOrdenesList;
    }

    public void setFiOrdenesList(List<FiOrdenes> fiOrdenesList) {
        this.fiOrdenesList = fiOrdenesList;
    }

    public Empresas getEmpresasId() {
        return empresasId;
    }

    public void setEmpresasId(Empresas empresasId) {
        this.empresasId = empresasId;
    }

    public Ubicaciones getUbicacionesId() {
        return ubicacionesId;
    }

    public void setUbicacionesId(Ubicaciones ubicacionesId) {
        this.ubicacionesId = ubicacionesId;
    }

    @XmlTransient
    public List<GpProyectos> getGpProyectosList() {
        return gpProyectosList;
    }

    public void setGpProyectosList(List<GpProyectos> gpProyectosList) {
        this.gpProyectosList = gpProyectosList;
    }

    @XmlTransient
    public List<Proyectos> getProyectosList() {
        return proyectosList;
    }

    public void setProyectosList(List<Proyectos> proyectosList) {
        this.proyectosList = proyectosList;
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
        if (!(object instanceof Proveedores)) {
            return false;
        }
        Proveedores other = (Proveedores) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.Proveedores[ id=" + id + " ]";
    }
    
}
