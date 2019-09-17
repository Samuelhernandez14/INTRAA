/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class AcAuditoriaEventoAdverso extends Auditoria {

    private Integer id;
    private String eventoAdverso;
    private String clasificacionEvento;
    private long numAuditoria;
    private String gravedad;
    private String infeccion;
    private String accionAdministrativa;
    private Date fecEvento;
    private String respuestaIps;
    private Date fecRespuestaIps;
    private Date fecProceso;
    private String usuarioSistema;
    private AcAuditoria auditoria;
    private MaUsuarioSistema maUsuarioSistema;

    public AcAuditoriaEventoAdverso() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public AcAuditoria getAuditoria() {
        return auditoria;
    }

    public void setAuditoria(AcAuditoria auditoria) {
        this.auditoria = auditoria;
    }

    public MaUsuarioSistema getMaUsuarioSistema() {
        return maUsuarioSistema;
    }

    public void setMaUsuarioSistema(MaUsuarioSistema maUsuarioSistema) {
        this.maUsuarioSistema = maUsuarioSistema;
    }

    @Override
    public String toString() {
        return "AcAuditoriasEventosAdversos{" + "id=" + id + ", eventoAdverso=" + eventoAdverso + ", clasificacionEvento=" + clasificacionEvento + ", numAuditoria=" + numAuditoria + ", gravedad=" + gravedad + ", infeccion=" + infeccion + ", accionAdministrativa=" + accionAdministrativa + ", fecEvento=" + fecEvento + ", respuestaIps=" + respuestaIps + ", fecRespuestaIps=" + fecRespuestaIps + ", fecProceso=" + fecProceso + ", usuarioSistema=" + usuarioSistema + ", auditoria=" + auditoria + ", maUsuarioSistema=" + maUsuarioSistema + '}';
    }

}
