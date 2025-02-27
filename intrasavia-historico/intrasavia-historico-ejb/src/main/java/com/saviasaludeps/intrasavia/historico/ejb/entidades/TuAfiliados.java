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
@Table(name = "tu_afiliados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TuAfiliados.findAll", query = "SELECT t FROM TuAfiliados t"),
    @NamedQuery(name = "TuAfiliados.findById", query = "SELECT t FROM TuAfiliados t WHERE t.id = :id"),
    @NamedQuery(name = "TuAfiliados.findByIdAfiliado", query = "SELECT t FROM TuAfiliados t WHERE t.idAfiliado = :idAfiliado"),
    @NamedQuery(name = "TuAfiliados.findByEstado", query = "SELECT t FROM TuAfiliados t WHERE t.estado = :estado"),
    @NamedQuery(name = "TuAfiliados.findByIdTipoIdentificacion", query = "SELECT t FROM TuAfiliados t WHERE t.idTipoIdentificacion = :idTipoIdentificacion"),
    @NamedQuery(name = "TuAfiliados.findByIdentificacion", query = "SELECT t FROM TuAfiliados t WHERE t.identificacion = :identificacion"),
    @NamedQuery(name = "TuAfiliados.findByPrimerNombre", query = "SELECT t FROM TuAfiliados t WHERE t.primerNombre = :primerNombre"),
    @NamedQuery(name = "TuAfiliados.findBySegundoNombre", query = "SELECT t FROM TuAfiliados t WHERE t.segundoNombre = :segundoNombre"),
    @NamedQuery(name = "TuAfiliados.findByPrimerApellido", query = "SELECT t FROM TuAfiliados t WHERE t.primerApellido = :primerApellido"),
    @NamedQuery(name = "TuAfiliados.findBySegundoApellido", query = "SELECT t FROM TuAfiliados t WHERE t.segundoApellido = :segundoApellido"),
    @NamedQuery(name = "TuAfiliados.findByFechaNacimiento", query = "SELECT t FROM TuAfiliados t WHERE t.fechaNacimiento = :fechaNacimiento"),
    @NamedQuery(name = "TuAfiliados.findByGenero", query = "SELECT t FROM TuAfiliados t WHERE t.genero = :genero"),
    @NamedQuery(name = "TuAfiliados.findByEmail", query = "SELECT t FROM TuAfiliados t WHERE t.email = :email"),
    @NamedQuery(name = "TuAfiliados.findByDireccion", query = "SELECT t FROM TuAfiliados t WHERE t.direccion = :direccion"),
    @NamedQuery(name = "TuAfiliados.findByIdPais", query = "SELECT t FROM TuAfiliados t WHERE t.idPais = :idPais"),
    @NamedQuery(name = "TuAfiliados.findByIdDepartamento", query = "SELECT t FROM TuAfiliados t WHERE t.idDepartamento = :idDepartamento"),
    @NamedQuery(name = "TuAfiliados.findByIdMunicipio", query = "SELECT t FROM TuAfiliados t WHERE t.idMunicipio = :idMunicipio"),
    @NamedQuery(name = "TuAfiliados.findByContratoAfiliacion", query = "SELECT t FROM TuAfiliados t WHERE t.contratoAfiliacion = :contratoAfiliacion"),
    @NamedQuery(name = "TuAfiliados.findByUsuarioCrea", query = "SELECT t FROM TuAfiliados t WHERE t.usuarioCrea = :usuarioCrea"),
    @NamedQuery(name = "TuAfiliados.findByTerminalCrea", query = "SELECT t FROM TuAfiliados t WHERE t.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "TuAfiliados.findByFechaHoraCrea", query = "SELECT t FROM TuAfiliados t WHERE t.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "TuAfiliados.findByUsuarioModifica", query = "SELECT t FROM TuAfiliados t WHERE t.usuarioModifica = :usuarioModifica"),
    @NamedQuery(name = "TuAfiliados.findByTerminalModifica", query = "SELECT t FROM TuAfiliados t WHERE t.terminalModifica = :terminalModifica"),
    @NamedQuery(name = "TuAfiliados.findByFechaHoraModifica", query = "SELECT t FROM TuAfiliados t WHERE t.fechaHoraModifica = :fechaHoraModifica")})
public class TuAfiliados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private int id;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_afiliado")
    private Integer idAfiliado;
    @Size(max = 64)
    @Column(name = "estado")
    private String estado;
    @Column(name = "id_tipo_identificacion")
    private Integer idTipoIdentificacion;
    @Size(max = 32)
    @Column(name = "identificacion")
    private String identificacion;
    @Size(max = 64)
    @Column(name = "primer_nombre")
    private String primerNombre;
    @Size(max = 64)
    @Column(name = "segundo_nombre")
    private String segundoNombre;
    @Size(max = 64)
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Size(max = 64)
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Column(name = "fecha_nacimiento")
    @Temporal(TemporalType.DATE)
    private Date fechaNacimiento;
    @Size(max = 6)
    @Column(name = "genero")
    private String genero;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Size(max = 100)
    @Column(name = "email")
    private String email;
    @Size(max = 200)
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "id_pais")
    private Integer idPais;
    @Column(name = "id_departamento")
    private Integer idDepartamento;
    @Column(name = "id_municipio")
    private Integer idMunicipio;
    @Size(max = 256)
    @Column(name = "contrato_afiliacion")
    private String contratoAfiliacion;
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

    public TuAfiliados() {
    }

    public TuAfiliados(Integer idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public TuAfiliados(Integer idAfiliado, int id) {
        this.idAfiliado = idAfiliado;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Integer getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(Integer idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Integer getIdTipoIdentificacion() {
        return idTipoIdentificacion;
    }

    public void setIdTipoIdentificacion(Integer idTipoIdentificacion) {
        this.idTipoIdentificacion = idTipoIdentificacion;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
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

    public String getContratoAfiliacion() {
        return contratoAfiliacion;
    }

    public void setContratoAfiliacion(String contratoAfiliacion) {
        this.contratoAfiliacion = contratoAfiliacion;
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
        hash += (idAfiliado != null ? idAfiliado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TuAfiliados)) {
            return false;
        }
        TuAfiliados other = (TuAfiliados) object;
        if ((this.idAfiliado == null && other.idAfiliado != null) || (this.idAfiliado != null && !this.idAfiliado.equals(other.idAfiliado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.TuAfiliados[ idAfiliado=" + idAfiliado + " ]";
    }
    
}
