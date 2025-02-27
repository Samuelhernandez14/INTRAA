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
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Table(name = "ac_auditorias_eventos_adversos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AcAuditoriasEventosAdversos.findAll", query = "SELECT a FROM AcAuditoriasEventosAdversos a"),
    @NamedQuery(name = "AcAuditoriasEventosAdversos.findByIdEventoAdverso", query = "SELECT a FROM AcAuditoriasEventosAdversos a WHERE a.idEventoAdverso = :idEventoAdverso"),
    @NamedQuery(name = "AcAuditoriasEventosAdversos.findByEventoAdverso", query = "SELECT a FROM AcAuditoriasEventosAdversos a WHERE a.eventoAdverso = :eventoAdverso"),
    @NamedQuery(name = "AcAuditoriasEventosAdversos.findByClasificacionEvento", query = "SELECT a FROM AcAuditoriasEventosAdversos a WHERE a.clasificacionEvento = :clasificacionEvento"),
    @NamedQuery(name = "AcAuditoriasEventosAdversos.findByNumAuditoria", query = "SELECT a FROM AcAuditoriasEventosAdversos a WHERE a.numAuditoria = :numAuditoria"),
    @NamedQuery(name = "AcAuditoriasEventosAdversos.findByGravedad", query = "SELECT a FROM AcAuditoriasEventosAdversos a WHERE a.gravedad = :gravedad"),
    @NamedQuery(name = "AcAuditoriasEventosAdversos.findByInfeccion", query = "SELECT a FROM AcAuditoriasEventosAdversos a WHERE a.infeccion = :infeccion"),
    @NamedQuery(name = "AcAuditoriasEventosAdversos.findByAccionAdministrativa", query = "SELECT a FROM AcAuditoriasEventosAdversos a WHERE a.accionAdministrativa = :accionAdministrativa"),
    @NamedQuery(name = "AcAuditoriasEventosAdversos.findByFecEvento", query = "SELECT a FROM AcAuditoriasEventosAdversos a WHERE a.fecEvento = :fecEvento"),
    @NamedQuery(name = "AcAuditoriasEventosAdversos.findByRespuestaIps", query = "SELECT a FROM AcAuditoriasEventosAdversos a WHERE a.respuestaIps = :respuestaIps"),
    @NamedQuery(name = "AcAuditoriasEventosAdversos.findByFecRespuestaIps", query = "SELECT a FROM AcAuditoriasEventosAdversos a WHERE a.fecRespuestaIps = :fecRespuestaIps"),
    @NamedQuery(name = "AcAuditoriasEventosAdversos.findByFecProceso", query = "SELECT a FROM AcAuditoriasEventosAdversos a WHERE a.fecProceso = :fecProceso"),
    @NamedQuery(name = "AcAuditoriasEventosAdversos.findByUsuarioSistema", query = "SELECT a FROM AcAuditoriasEventosAdversos a WHERE a.usuarioSistema = :usuarioSistema")})
public class AcAuditoriasEventosAdversos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_evento_adverso")
    private Integer idEventoAdverso;
    @Size(max = 100)
    @Column(name = "evento_adverso")
    private String eventoAdverso;
    @Size(max = 200)
    @Column(name = "clasificacion_evento")
    private String clasificacionEvento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_auditoria")
    private long numAuditoria;
    @Size(max = 300)
    @Column(name = "gravedad")
    private String gravedad;
    @Size(max = 200)
    @Column(name = "infeccion")
    private String infeccion;
    @Size(max = 100)
    @Column(name = "accion_administrativa")
    private String accionAdministrativa;
    @Column(name = "fec_evento")
    @Temporal(TemporalType.DATE)
    private Date fecEvento;
    @Size(max = 2)
    @Column(name = "respuesta_ips")
    private String respuestaIps;
    @Column(name = "fec_respuesta_ips")
    @Temporal(TemporalType.DATE)
    private Date fecRespuestaIps;
    @Column(name = "fec_proceso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecProceso;
    @Size(max = 50)
    @Column(name = "usuario_sistema")
    private String usuarioSistema;
    @JoinColumn(name = "id_auditoria", referencedColumnName = "id_auditoria")
    @ManyToOne(fetch = FetchType.LAZY)
    private AcAuditorias idAuditoria;
    @JoinColumn(name = "id_usuario_sistema", referencedColumnName = "id_usuario_sistema")
    @ManyToOne(fetch = FetchType.LAZY)
    private MaUsuariosSistema idUsuarioSistema;

    public AcAuditoriasEventosAdversos() {
    }

    public AcAuditoriasEventosAdversos(Integer idEventoAdverso) {
        this.idEventoAdverso = idEventoAdverso;
    }

    public AcAuditoriasEventosAdversos(Integer idEventoAdverso, long numAuditoria) {
        this.idEventoAdverso = idEventoAdverso;
        this.numAuditoria = numAuditoria;
    }

    public Integer getIdEventoAdverso() {
        return idEventoAdverso;
    }

    public void setIdEventoAdverso(Integer idEventoAdverso) {
        this.idEventoAdverso = idEventoAdverso;
    }

    public String getEventoAdverso() {
        return eventoAdverso;
    }

    public void setEventoAdverso(String eventoAdverso) {
        this.eventoAdverso = eventoAdverso;
    }

    public String getClasificacionEvento() {
        return clasificacionEvento;
    }

    public void setClasificacionEvento(String clasificacionEvento) {
        this.clasificacionEvento = clasificacionEvento;
    }

    public long getNumAuditoria() {
        return numAuditoria;
    }

    public void setNumAuditoria(long numAuditoria) {
        this.numAuditoria = numAuditoria;
    }

    public String getGravedad() {
        return gravedad;
    }

    public void setGravedad(String gravedad) {
        this.gravedad = gravedad;
    }

    public String getInfeccion() {
        return infeccion;
    }

    public void setInfeccion(String infeccion) {
        this.infeccion = infeccion;
    }

    public String getAccionAdministrativa() {
        return accionAdministrativa;
    }

    public void setAccionAdministrativa(String accionAdministrativa) {
        this.accionAdministrativa = accionAdministrativa;
    }

    public Date getFecEvento() {
        return fecEvento;
    }

    public void setFecEvento(Date fecEvento) {
        this.fecEvento = fecEvento;
    }

    public String getRespuestaIps() {
        return respuestaIps;
    }

    public void setRespuestaIps(String respuestaIps) {
        this.respuestaIps = respuestaIps;
    }

    public Date getFecRespuestaIps() {
        return fecRespuestaIps;
    }

    public void setFecRespuestaIps(Date fecRespuestaIps) {
        this.fecRespuestaIps = fecRespuestaIps;
    }

    public Date getFecProceso() {
        return fecProceso;
    }

    public void setFecProceso(Date fecProceso) {
        this.fecProceso = fecProceso;
    }

    public String getUsuarioSistema() {
        return usuarioSistema;
    }

    public void setUsuarioSistema(String usuarioSistema) {
        this.usuarioSistema = usuarioSistema;
    }

    public AcAuditorias getIdAuditoria() {
        return idAuditoria;
    }

    public void setIdAuditoria(AcAuditorias idAuditoria) {
        this.idAuditoria = idAuditoria;
    }

    public MaUsuariosSistema getIdUsuarioSistema() {
        return idUsuarioSistema;
    }

    public void setIdUsuarioSistema(MaUsuariosSistema idUsuarioSistema) {
        this.idUsuarioSistema = idUsuarioSistema;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEventoAdverso != null ? idEventoAdverso.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AcAuditoriasEventosAdversos)) {
            return false;
        }
        AcAuditoriasEventosAdversos other = (AcAuditoriasEventosAdversos) object;
        if ((this.idEventoAdverso == null && other.idEventoAdverso != null) || (this.idEventoAdverso != null && !this.idEventoAdverso.equals(other.idEventoAdverso))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AcAuditoriasEventosAdversos[ idEventoAdverso=" + idEventoAdverso + " ]";
    }
    
}
