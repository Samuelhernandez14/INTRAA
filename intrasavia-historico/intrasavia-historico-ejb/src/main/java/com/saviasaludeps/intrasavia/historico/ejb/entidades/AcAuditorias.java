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
@Table(name = "ac_auditorias")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AcAuditorias.findAll", query = "SELECT a FROM AcAuditorias a"),
    @NamedQuery(name = "AcAuditorias.findByIdAuditoria", query = "SELECT a FROM AcAuditorias a WHERE a.idAuditoria = :idAuditoria"),
    @NamedQuery(name = "AcAuditorias.findByNumAuditoria", query = "SELECT a FROM AcAuditorias a WHERE a.numAuditoria = :numAuditoria"),
    @NamedQuery(name = "AcAuditorias.findByContratoAfil", query = "SELECT a FROM AcAuditorias a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AcAuditorias.findByFecAuditoria", query = "SELECT a FROM AcAuditorias a WHERE a.fecAuditoria = :fecAuditoria"),
    @NamedQuery(name = "AcAuditorias.findByEstadoAuditoria", query = "SELECT a FROM AcAuditorias a WHERE a.estadoAuditoria = :estadoAuditoria"),
    @NamedQuery(name = "AcAuditorias.findByDireccionRegistradaAuditoria", query = "SELECT a FROM AcAuditorias a WHERE a.direccionRegistradaAuditoria = :direccionRegistradaAuditoria"),
    @NamedQuery(name = "AcAuditorias.findByTelefonoRegistradoAuditoria", query = "SELECT a FROM AcAuditorias a WHERE a.telefonoRegistradoAuditoria = :telefonoRegistradoAuditoria"),
    @NamedQuery(name = "AcAuditorias.findByUsuarioRegistraAuditoria", query = "SELECT a FROM AcAuditorias a WHERE a.usuarioRegistraAuditoria = :usuarioRegistraAuditoria"),
    @NamedQuery(name = "AcAuditorias.findByCodMunicipioAuditoria", query = "SELECT a FROM AcAuditorias a WHERE a.codMunicipioAuditoria = :codMunicipioAuditoria"),
    @NamedQuery(name = "AcAuditorias.findByNomDepartamentoAuditoria", query = "SELECT a FROM AcAuditorias a WHERE a.nomDepartamentoAuditoria = :nomDepartamentoAuditoria"),
    @NamedQuery(name = "AcAuditorias.findByNomCiudadAuditoria", query = "SELECT a FROM AcAuditorias a WHERE a.nomCiudadAuditoria = :nomCiudadAuditoria"),
    @NamedQuery(name = "AcAuditorias.findByFecCierreAuditoria", query = "SELECT a FROM AcAuditorias a WHERE a.fecCierreAuditoria = :fecCierreAuditoria"),
    @NamedQuery(name = "AcAuditorias.findByFecProceso", query = "SELECT a FROM AcAuditorias a WHERE a.fecProceso = :fecProceso"),
    @NamedQuery(name = "AcAuditorias.findByUltimoUsuarioActualizaAuditoria", query = "SELECT a FROM AcAuditorias a WHERE a.ultimoUsuarioActualizaAuditoria = :ultimoUsuarioActualizaAuditoria"),
    @NamedQuery(name = "AcAuditorias.findByFecEgreso", query = "SELECT a FROM AcAuditorias a WHERE a.fecEgreso = :fecEgreso"),
    @NamedQuery(name = "AcAuditorias.findByAuditoriaReabierta", query = "SELECT a FROM AcAuditorias a WHERE a.auditoriaReabierta = :auditoriaReabierta")})
public class AcAuditorias implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_auditoria")
    private Integer idAuditoria;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_auditoria")
    private long numAuditoria;
    @Size(max = 20)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Column(name = "fec_auditoria")
    @Temporal(TemporalType.DATE)
    private Date fecAuditoria;
    @Size(max = 200)
    @Column(name = "estado_auditoria")
    private String estadoAuditoria;
    @Size(max = 200)
    @Column(name = "direccion_registrada_auditoria")
    private String direccionRegistradaAuditoria;
    @Size(max = 20)
    @Column(name = "telefono_registrado_auditoria")
    private String telefonoRegistradoAuditoria;
    @Size(max = 50)
    @Column(name = "usuario_registra_auditoria")
    private String usuarioRegistraAuditoria;
    @Size(max = 5)
    @Column(name = "cod_municipio_auditoria")
    private String codMunicipioAuditoria;
    @Size(max = 30)
    @Column(name = "nom_departamento_auditoria")
    private String nomDepartamentoAuditoria;
    @Size(max = 30)
    @Column(name = "nom_ciudad_auditoria")
    private String nomCiudadAuditoria;
    @Column(name = "fec_cierre_auditoria")
    @Temporal(TemporalType.DATE)
    private Date fecCierreAuditoria;
    @Column(name = "fec_proceso")
    @Temporal(TemporalType.DATE)
    private Date fecProceso;
    @Size(max = 50)
    @Column(name = "ultimo_usuario_actualiza_auditoria")
    private String ultimoUsuarioActualizaAuditoria;
    @Column(name = "fec_egreso")
    @Temporal(TemporalType.DATE)
    private Date fecEgreso;
    @Size(max = 2)
    @Column(name = "auditoria_reabierta")
    private String auditoriaReabierta;
    @OneToMany(mappedBy = "idAuditoria", fetch = FetchType.LAZY)
    private List<AcAuditoriasCambiosUbicaciones> acAuditoriasCambiosUbicacionesList;
    @JoinColumn(name = "id_municipio", referencedColumnName = "id_municipio")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaMunicipios idMunicipio;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne(fetch = FetchType.LAZY)
    private AfAfiliados idAfiliado;
    @JoinColumn(name = "id_usuario_sistema_ultreg", referencedColumnName = "id_usuario_sistema")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaUsuariosSistema idUsuarioSistemaUltreg;
    @JoinColumn(name = "id_usuario_sistema", referencedColumnName = "id_usuario_sistema")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaUsuariosSistema idUsuarioSistema;
    @OneToMany(mappedBy = "idAuditoria", fetch = FetchType.LAZY)
    private List<AcAuditoriasProcedimientos> acAuditoriasProcedimientosList;
    @OneToMany(mappedBy = "idAuditoria", fetch = FetchType.LAZY)
    private List<AcAuditoriasEvoluciones> acAuditoriasEvolucionesList;
    @OneToMany(mappedBy = "idAuditoria", fetch = FetchType.LAZY)
    private List<AcAuditoriasAtenciones> acAuditoriasAtencionesList;
    @OneToMany(mappedBy = "idAuditoria", fetch = FetchType.LAZY)
    private List<AcAuditoriasEventosAdversos> acAuditoriasEventosAdversosList;
    @OneToMany(mappedBy = "idAuditoria", fetch = FetchType.LAZY)
    private List<AcAuditoriasObjecionesGlosas> acAuditoriasObjecionesGlosasList;

    public AcAuditorias() {
    }

    public AcAuditorias(Integer idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public AcAuditorias(Integer idAuditoria, long numAuditoria) {
        this.idAuditoria = idAuditoria;
        this.numAuditoria = numAuditoria;
    }

    public Integer getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(Integer idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public long getNumAuditoria() {
        return numAuditoria;
    }

    public void setNumAuditoria(long numAuditoria) {
        this.numAuditoria = numAuditoria;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public Date getFecAuditoria() {
        return fecAuditoria;
    }

    public void setFecAuditoria(Date fecAuditoria) {
        this.fecAuditoria = fecAuditoria;
    }

    public String getEstadoAuditoria() {
        return estadoAuditoria;
    }

    public void setEstadoAuditoria(String estadoAuditoria) {
        this.estadoAuditoria = estadoAuditoria;
    }

    public String getDireccionRegistradaAuditoria() {
        return direccionRegistradaAuditoria;
    }

    public void setDireccionRegistradaAuditoria(String direccionRegistradaAuditoria) {
        this.direccionRegistradaAuditoria = direccionRegistradaAuditoria;
    }

    public String getTelefonoRegistradoAuditoria() {
        return telefonoRegistradoAuditoria;
    }

    public void setTelefonoRegistradoAuditoria(String telefonoRegistradoAuditoria) {
        this.telefonoRegistradoAuditoria = telefonoRegistradoAuditoria;
    }

    public String getUsuarioRegistraAuditoria() {
        return usuarioRegistraAuditoria;
    }

    public void setUsuarioRegistraAuditoria(String usuarioRegistraAuditoria) {
        this.usuarioRegistraAuditoria = usuarioRegistraAuditoria;
    }

    public String getCodMunicipioAuditoria() {
        return codMunicipioAuditoria;
    }

    public void setCodMunicipioAuditoria(String codMunicipioAuditoria) {
        this.codMunicipioAuditoria = codMunicipioAuditoria;
    }

    public String getNomDepartamentoAuditoria() {
        return nomDepartamentoAuditoria;
    }

    public void setNomDepartamentoAuditoria(String nomDepartamentoAuditoria) {
        this.nomDepartamentoAuditoria = nomDepartamentoAuditoria;
    }

    public String getNomCiudadAuditoria() {
        return nomCiudadAuditoria;
    }

    public void setNomCiudadAuditoria(String nomCiudadAuditoria) {
        this.nomCiudadAuditoria = nomCiudadAuditoria;
    }

    public Date getFecCierreAuditoria() {
        return fecCierreAuditoria;
    }

    public void setFecCierreAuditoria(Date fecCierreAuditoria) {
        this.fecCierreAuditoria = fecCierreAuditoria;
    }

    public Date getFecProceso() {
        return fecProceso;
    }

    public void setFecProceso(Date fecProceso) {
        this.fecProceso = fecProceso;
    }

    public String getUltimoUsuarioActualizaAuditoria() {
        return ultimoUsuarioActualizaAuditoria;
    }

    public void setUltimoUsuarioActualizaAuditoria(String ultimoUsuarioActualizaAuditoria) {
        this.ultimoUsuarioActualizaAuditoria = ultimoUsuarioActualizaAuditoria;
    }

    public Date getFecEgreso() {
        return fecEgreso;
    }

    public void setFecEgreso(Date fecEgreso) {
        this.fecEgreso = fecEgreso;
    }

    public String getAuditoriaReabierta() {
        return auditoriaReabierta;
    }

    public void setAuditoriaReabierta(String auditoriaReabierta) {
        this.auditoriaReabierta = auditoriaReabierta;
    }

    @XmlTransient
    public List<AcAuditoriasCambiosUbicaciones> getAcAuditoriasCambiosUbicacionesList() {
        return acAuditoriasCambiosUbicacionesList;
    }

    public void setAcAuditoriasCambiosUbicacionesList(List<AcAuditoriasCambiosUbicaciones> acAuditoriasCambiosUbicacionesList) {
        this.acAuditoriasCambiosUbicacionesList = acAuditoriasCambiosUbicacionesList;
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

    public MaUsuariosSistema getIdUsuarioSistemaUltreg() {
        return idUsuarioSistemaUltreg;
    }

    public void setIdUsuarioSistemaUltreg(MaUsuariosSistema idUsuarioSistemaUltreg) {
        this.idUsuarioSistemaUltreg = idUsuarioSistemaUltreg;
    }

    public MaUsuariosSistema getIdUsuarioSistema() {
        return idUsuarioSistema;
    }

    public void setIdUsuarioSistema(MaUsuariosSistema idUsuarioSistema) {
        this.idUsuarioSistema = idUsuarioSistema;
    }

    @XmlTransient
    public List<AcAuditoriasProcedimientos> getAcAuditoriasProcedimientosList() {
        return acAuditoriasProcedimientosList;
    }

    public void setAcAuditoriasProcedimientosList(List<AcAuditoriasProcedimientos> acAuditoriasProcedimientosList) {
        this.acAuditoriasProcedimientosList = acAuditoriasProcedimientosList;
    }

    @XmlTransient
    public List<AcAuditoriasEvoluciones> getAcAuditoriasEvolucionesList() {
        return acAuditoriasEvolucionesList;
    }

    public void setAcAuditoriasEvolucionesList(List<AcAuditoriasEvoluciones> acAuditoriasEvolucionesList) {
        this.acAuditoriasEvolucionesList = acAuditoriasEvolucionesList;
    }

    @XmlTransient
    public List<AcAuditoriasAtenciones> getAcAuditoriasAtencionesList() {
        return acAuditoriasAtencionesList;
    }

    public void setAcAuditoriasAtencionesList(List<AcAuditoriasAtenciones> acAuditoriasAtencionesList) {
        this.acAuditoriasAtencionesList = acAuditoriasAtencionesList;
    }

    @XmlTransient
    public List<AcAuditoriasEventosAdversos> getAcAuditoriasEventosAdversosList() {
        return acAuditoriasEventosAdversosList;
    }

    public void setAcAuditoriasEventosAdversosList(List<AcAuditoriasEventosAdversos> acAuditoriasEventosAdversosList) {
        this.acAuditoriasEventosAdversosList = acAuditoriasEventosAdversosList;
    }

    @XmlTransient
    public List<AcAuditoriasObjecionesGlosas> getAcAuditoriasObjecionesGlosasList() {
        return acAuditoriasObjecionesGlosasList;
    }

    public void setAcAuditoriasObjecionesGlosasList(List<AcAuditoriasObjecionesGlosas> acAuditoriasObjecionesGlosasList) {
        this.acAuditoriasObjecionesGlosasList = acAuditoriasObjecionesGlosasList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAuditoria != null ? idAuditoria.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AcAuditorias)) {
            return false;
        }
        AcAuditorias other = (AcAuditorias) object;
        if ((this.idAuditoria == null && other.idAuditoria != null) || (this.idAuditoria != null && !this.idAuditoria.equals(other.idAuditoria))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AcAuditorias[ idAuditoria=" + idAuditoria + " ]";
    }
    
}
