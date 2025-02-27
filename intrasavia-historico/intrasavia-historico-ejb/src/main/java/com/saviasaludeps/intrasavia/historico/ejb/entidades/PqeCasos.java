/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
@Table(name = "pqe_casos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqeCasos.findAll", query = "SELECT p FROM PqeCasos p"),
    @NamedQuery(name = "PqeCasos.findByIdPqeCaso", query = "SELECT p FROM PqeCasos p WHERE p.idPqeCaso = :idPqeCaso"),
    @NamedQuery(name = "PqeCasos.findByNumCaso", query = "SELECT p FROM PqeCasos p WHERE p.numCaso = :numCaso"),
    @NamedQuery(name = "PqeCasos.findByContratoNoafil", query = "SELECT p FROM PqeCasos p WHERE p.contratoNoafil = :contratoNoafil"),
    @NamedQuery(name = "PqeCasos.findByContratoAfil", query = "SELECT p FROM PqeCasos p WHERE p.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "PqeCasos.findByDirAfiliado", query = "SELECT p FROM PqeCasos p WHERE p.dirAfiliado = :dirAfiliado"),
    @NamedQuery(name = "PqeCasos.findByTelAfiliado", query = "SELECT p FROM PqeCasos p WHERE p.telAfiliado = :telAfiliado"),
    @NamedQuery(name = "PqeCasos.findByEmailAfiliado", query = "SELECT p FROM PqeCasos p WHERE p.emailAfiliado = :emailAfiliado"),
    @NamedQuery(name = "PqeCasos.findByCodMunicipio", query = "SELECT p FROM PqeCasos p WHERE p.codMunicipio = :codMunicipio"),
    @NamedQuery(name = "PqeCasos.findByFecOcurrencia", query = "SELECT p FROM PqeCasos p WHERE p.fecOcurrencia = :fecOcurrencia"),
    @NamedQuery(name = "PqeCasos.findByLugarOcurrencia", query = "SELECT p FROM PqeCasos p WHERE p.lugarOcurrencia = :lugarOcurrencia"),
    @NamedQuery(name = "PqeCasos.findByPrioridad", query = "SELECT p FROM PqeCasos p WHERE p.prioridad = :prioridad"),
    @NamedQuery(name = "PqeCasos.findByClaAfiliado", query = "SELECT p FROM PqeCasos p WHERE p.claAfiliado = :claAfiliado"),
    @NamedQuery(name = "PqeCasos.findByDesEvento", query = "SELECT p FROM PqeCasos p WHERE p.desEvento = :desEvento"),
    @NamedQuery(name = "PqeCasos.findByFecVenceResponsable", query = "SELECT p FROM PqeCasos p WHERE p.fecVenceResponsable = :fecVenceResponsable"),
    @NamedQuery(name = "PqeCasos.findByFecVenceDefinitiva", query = "SELECT p FROM PqeCasos p WHERE p.fecVenceDefinitiva = :fecVenceDefinitiva"),
    @NamedQuery(name = "PqeCasos.findByNomUsuario", query = "SELECT p FROM PqeCasos p WHERE p.nomUsuario = :nomUsuario"),
    @NamedQuery(name = "PqeCasos.findByNitIpsCausante", query = "SELECT p FROM PqeCasos p WHERE p.nitIpsCausante = :nitIpsCausante"),
    @NamedQuery(name = "PqeCasos.findByNomIpsCausante", query = "SELECT p FROM PqeCasos p WHERE p.nomIpsCausante = :nomIpsCausante"),
    @NamedQuery(name = "PqeCasos.findByNomSedeCausante", query = "SELECT p FROM PqeCasos p WHERE p.nomSedeCausante = :nomSedeCausante"),
    @NamedQuery(name = "PqeCasos.findByObsIpsCausante", query = "SELECT p FROM PqeCasos p WHERE p.obsIpsCausante = :obsIpsCausante"),
    @NamedQuery(name = "PqeCasos.findByUnidadNegocio", query = "SELECT p FROM PqeCasos p WHERE p.unidadNegocio = :unidadNegocio"),
    @NamedQuery(name = "PqeCasos.findByNivelSisben", query = "SELECT p FROM PqeCasos p WHERE p.nivelSisben = :nivelSisben"),
    @NamedQuery(name = "PqeCasos.findByEsGestante", query = "SELECT p FROM PqeCasos p WHERE p.esGestante = :esGestante"),
    @NamedQuery(name = "PqeCasos.findByNomUsuarioRegistro", query = "SELECT p FROM PqeCasos p WHERE p.nomUsuarioRegistro = :nomUsuarioRegistro"),
    @NamedQuery(name = "PqeCasos.findByMotivoCaso", query = "SELECT p FROM PqeCasos p WHERE p.motivoCaso = :motivoCaso"),
    @NamedQuery(name = "PqeCasos.findByMotivoOrigen", query = "SELECT p FROM PqeCasos p WHERE p.motivoOrigen = :motivoOrigen")})
public class PqeCasos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_pqe_caso")
    private Integer idPqeCaso;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_caso")
    private int numCaso;
    @Basic(optional = false)
    @NotNull
    @Column(name = "contrato_noafil")
    private int contratoNoafil;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "dir_afiliado")
    private String dirAfiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "tel_afiliado")
    private String telAfiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "email_afiliado")
    private String emailAfiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "cod_municipio")
    private String codMunicipio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_ocurrencia")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecOcurrencia;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "lugar_ocurrencia")
    private String lugarOcurrencia;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "prioridad")
    private String prioridad;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "cla_afiliado")
    private String claAfiliado;
    @Size(max = 5000)
    @Column(name = "des_evento")
    private String desEvento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_vence_responsable")
    @Temporal(TemporalType.DATE)
    private Date fecVenceResponsable;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_vence_definitiva")
    @Temporal(TemporalType.DATE)
    private Date fecVenceDefinitiva;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nom_usuario")
    private String nomUsuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 13)
    @Column(name = "nit_ips_causante")
    private String nitIpsCausante;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "nom_ips_causante")
    private String nomIpsCausante;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 250)
    @Column(name = "nom_sede_causante")
    private String nomSedeCausante;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 120)
    @Column(name = "obs_ips_causante")
    private String obsIpsCausante;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "unidad_negocio")
    private String unidadNegocio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "nivel_sisben")
    private String nivelSisben;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2)
    @Column(name = "es_gestante")
    private String esGestante;
    @Size(max = 40)
    @Column(name = "nom_usuario_registro")
    private String nomUsuarioRegistro;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1024)
    @Column(name = "motivo_caso")
    private String motivoCaso;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1024)
    @Column(name = "motivo_origen")
    private String motivoOrigen;
    @OneToMany(mappedBy = "idPqeCaso", fetch = FetchType.LAZY)
    private List<PqeCasosSeguimiento> pqeCasosSeguimientoList;
    @JoinColumn(name = "id_clase_comunicacion", referencedColumnName = "id_clase_comunicacion")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MaClasesComunicaciones idClaseComunicacion;
    @JoinColumn(name = "id_pqe_noafiliado", referencedColumnName = "id_pqe_noafiliado")
    @ManyToOne(fetch = FetchType.LAZY)
    private PqeNoafiliados idPqeNoafiliado;
    @JoinColumn(name = "id_estado_pqrsf", referencedColumnName = "id_estado_pqrsf")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MaEstadosPqrsf idEstadoPqrsf;
    @JoinColumn(name = "id_motivo_pqrsf", referencedColumnName = "id_motivo_pqrsf")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MaMotivosPqrsf idMotivoPqrsf;
    @JoinColumn(name = "id_origen_caso", referencedColumnName = "id_origen_caso")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MaOrigenCaso idOrigenCaso;
    @JoinColumn(name = "id_area_causante", referencedColumnName = "id_area_causante")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaAreasCausantes idAreaCausante;
    @JoinColumn(name = "id_ente_control", referencedColumnName = "id_ente_control")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MaEntesControl idEnteControl;
    @JoinColumn(name = "id_medio_contacto", referencedColumnName = "id_medio_contacto")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private MaMediosContacto idMedioContacto;
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idMunicipio;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne(fetch = FetchType.LAZY)
    private AfAfiliados idAfiliado;
    @OneToMany(mappedBy = "idPqeCaso", fetch = FetchType.LAZY)
    private List<PqeCasosLog> pqeCasosLogList;

    public PqeCasos() {
    }

    public PqeCasos(Integer idPqeCaso) {
        this.idPqeCaso = idPqeCaso;
    }

    public PqeCasos(Integer idPqeCaso, int numCaso, int contratoNoafil, String contratoAfil, String dirAfiliado, String telAfiliado, String emailAfiliado, String codMunicipio, Date fecOcurrencia, String lugarOcurrencia, String prioridad, String claAfiliado, Date fecVenceResponsable, Date fecVenceDefinitiva, String nomUsuario, String nitIpsCausante, String nomIpsCausante, String nomSedeCausante, String obsIpsCausante, String unidadNegocio, String nivelSisben, String esGestante, String motivoCaso, String motivoOrigen) {
        this.idPqeCaso = idPqeCaso;
        this.numCaso = numCaso;
        this.contratoNoafil = contratoNoafil;
        this.contratoAfil = contratoAfil;
        this.dirAfiliado = dirAfiliado;
        this.telAfiliado = telAfiliado;
        this.emailAfiliado = emailAfiliado;
        this.codMunicipio = codMunicipio;
        this.fecOcurrencia = fecOcurrencia;
        this.lugarOcurrencia = lugarOcurrencia;
        this.prioridad = prioridad;
        this.claAfiliado = claAfiliado;
        this.fecVenceResponsable = fecVenceResponsable;
        this.fecVenceDefinitiva = fecVenceDefinitiva;
        this.nomUsuario = nomUsuario;
        this.nitIpsCausante = nitIpsCausante;
        this.nomIpsCausante = nomIpsCausante;
        this.nomSedeCausante = nomSedeCausante;
        this.obsIpsCausante = obsIpsCausante;
        this.unidadNegocio = unidadNegocio;
        this.nivelSisben = nivelSisben;
        this.esGestante = esGestante;
        this.motivoCaso = motivoCaso;
        this.motivoOrigen = motivoOrigen;
    }

    public Integer getIdPqeCaso() {
        return idPqeCaso;
    }

    public void setIdPqeCaso(Integer idPqeCaso) {
        this.idPqeCaso = idPqeCaso;
    }

    public int getNumCaso() {
        return numCaso;
    }

    public void setNumCaso(int numCaso) {
        this.numCaso = numCaso;
    }

    public int getContratoNoafil() {
        return contratoNoafil;
    }

    public void setContratoNoafil(int contratoNoafil) {
        this.contratoNoafil = contratoNoafil;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getDirAfiliado() {
        return dirAfiliado;
    }

    public void setDirAfiliado(String dirAfiliado) {
        this.dirAfiliado = dirAfiliado;
    }

    public String getTelAfiliado() {
        return telAfiliado;
    }

    public void setTelAfiliado(String telAfiliado) {
        this.telAfiliado = telAfiliado;
    }

    public String getEmailAfiliado() {
        return emailAfiliado;
    }

    public void setEmailAfiliado(String emailAfiliado) {
        this.emailAfiliado = emailAfiliado;
    }

    public String getCodMunicipio() {
        return codMunicipio;
    }

    public void setCodMunicipio(String codMunicipio) {
        this.codMunicipio = codMunicipio;
    }

    public Date getFecOcurrencia() {
        return fecOcurrencia;
    }

    public void setFecOcurrencia(Date fecOcurrencia) {
        this.fecOcurrencia = fecOcurrencia;
    }

    public String getLugarOcurrencia() {
        return lugarOcurrencia;
    }

    public void setLugarOcurrencia(String lugarOcurrencia) {
        this.lugarOcurrencia = lugarOcurrencia;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getClaAfiliado() {
        return claAfiliado;
    }

    public void setClaAfiliado(String claAfiliado) {
        this.claAfiliado = claAfiliado;
    }

    public String getDesEvento() {
        return desEvento;
    }

    public void setDesEvento(String desEvento) {
        this.desEvento = desEvento;
    }

    public Date getFecVenceResponsable() {
        return fecVenceResponsable;
    }

    public void setFecVenceResponsable(Date fecVenceResponsable) {
        this.fecVenceResponsable = fecVenceResponsable;
    }

    public Date getFecVenceDefinitiva() {
        return fecVenceDefinitiva;
    }

    public void setFecVenceDefinitiva(Date fecVenceDefinitiva) {
        this.fecVenceDefinitiva = fecVenceDefinitiva;
    }

    public String getNomUsuario() {
        return nomUsuario;
    }

    public void setNomUsuario(String nomUsuario) {
        this.nomUsuario = nomUsuario;
    }

    public String getNitIpsCausante() {
        return nitIpsCausante;
    }

    public void setNitIpsCausante(String nitIpsCausante) {
        this.nitIpsCausante = nitIpsCausante;
    }

    public String getNomIpsCausante() {
        return nomIpsCausante;
    }

    public void setNomIpsCausante(String nomIpsCausante) {
        this.nomIpsCausante = nomIpsCausante;
    }

    public String getNomSedeCausante() {
        return nomSedeCausante;
    }

    public void setNomSedeCausante(String nomSedeCausante) {
        this.nomSedeCausante = nomSedeCausante;
    }

    public String getObsIpsCausante() {
        return obsIpsCausante;
    }

    public void setObsIpsCausante(String obsIpsCausante) {
        this.obsIpsCausante = obsIpsCausante;
    }

    public String getUnidadNegocio() {
        return unidadNegocio;
    }

    public void setUnidadNegocio(String unidadNegocio) {
        this.unidadNegocio = unidadNegocio;
    }

    public String getNivelSisben() {
        return nivelSisben;
    }

    public void setNivelSisben(String nivelSisben) {
        this.nivelSisben = nivelSisben;
    }

    public String getEsGestante() {
        return esGestante;
    }

    public void setEsGestante(String esGestante) {
        this.esGestante = esGestante;
    }

    public String getNomUsuarioRegistro() {
        return nomUsuarioRegistro;
    }

    public void setNomUsuarioRegistro(String nomUsuarioRegistro) {
        this.nomUsuarioRegistro = nomUsuarioRegistro;
    }

    public String getMotivoCaso() {
        return motivoCaso;
    }

    public void setMotivoCaso(String motivoCaso) {
        this.motivoCaso = motivoCaso;
    }

    public String getMotivoOrigen() {
        return motivoOrigen;
    }

    public void setMotivoOrigen(String motivoOrigen) {
        this.motivoOrigen = motivoOrigen;
    }

    @XmlTransient
    public List<PqeCasosSeguimiento> getPqeCasosSeguimientoList() {
        return pqeCasosSeguimientoList;
    }

    public void setPqeCasosSeguimientoList(List<PqeCasosSeguimiento> pqeCasosSeguimientoList) {
        this.pqeCasosSeguimientoList = pqeCasosSeguimientoList;
    }

    public MaClasesComunicaciones getIdClaseComunicacion() {
        return idClaseComunicacion;
    }

    public void setIdClaseComunicacion(MaClasesComunicaciones idClaseComunicacion) {
        this.idClaseComunicacion = idClaseComunicacion;
    }

    public PqeNoafiliados getIdPqeNoafiliado() {
        return idPqeNoafiliado;
    }

    public void setIdPqeNoafiliado(PqeNoafiliados idPqeNoafiliado) {
        this.idPqeNoafiliado = idPqeNoafiliado;
    }

    public MaEstadosPqrsf getIdEstadoPqrsf() {
        return idEstadoPqrsf;
    }

    public void setIdEstadoPqrsf(MaEstadosPqrsf idEstadoPqrsf) {
        this.idEstadoPqrsf = idEstadoPqrsf;
    }

    public MaMotivosPqrsf getIdMotivoPqrsf() {
        return idMotivoPqrsf;
    }

    public void setIdMotivoPqrsf(MaMotivosPqrsf idMotivoPqrsf) {
        this.idMotivoPqrsf = idMotivoPqrsf;
    }

    public MaOrigenCaso getIdOrigenCaso() {
        return idOrigenCaso;
    }

    public void setIdOrigenCaso(MaOrigenCaso idOrigenCaso) {
        this.idOrigenCaso = idOrigenCaso;
    }

    public MaAreasCausantes getIdAreaCausante() {
        return idAreaCausante;
    }

    public void setIdAreaCausante(MaAreasCausantes idAreaCausante) {
        this.idAreaCausante = idAreaCausante;
    }

    public MaEntesControl getIdEnteControl() {
        return idEnteControl;
    }

    public void setIdEnteControl(MaEntesControl idEnteControl) {
        this.idEnteControl = idEnteControl;
    }

    public MaMediosContacto getIdMedioContacto() {
        return idMedioContacto;
    }

    public void setIdMedioContacto(MaMediosContacto idMedioContacto) {
        this.idMedioContacto = idMedioContacto;
    }

    public MaMunicipios getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(MaMunicipios idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public AfAfiliados getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(AfAfiliados idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    @XmlTransient
    public List<PqeCasosLog> getPqeCasosLogList() {
        return pqeCasosLogList;
    }

    public void setPqeCasosLogList(List<PqeCasosLog> pqeCasosLogList) {
        this.pqeCasosLogList = pqeCasosLogList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPqeCaso != null ? idPqeCaso.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqeCasos)) {
            return false;
        }
        PqeCasos other = (PqeCasos) object;
        if ((this.idPqeCaso == null && other.idPqeCaso != null) || (this.idPqeCaso != null && !this.idPqeCaso.equals(other.idPqeCaso))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.PqeCasos[ idPqeCaso=" + idPqeCaso + " ]";
    }
    
}
