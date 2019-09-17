/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class AcAuditoriaEvolucion extends Auditoria {

    private Integer id;
    private String obsEvolucion;
    private long numAuditoria;
    private String codServicioEvolucion;
    private String codGrupoEvolucion;
    private String servicioEvolucion;
    private String codDiagonosticoEvolucion;
    private String diagnosticoPrincipal;
    private Date fecProcesoEvolucion;
    private String usuarioRegistraEvolucion;
    private Date fecRegistroEvolucion;
    private BigDecimal valorServicioEvolucion;
    private AcAuditoria auditoria;
    private MaDiagnostico diagnostico;
    private MaGrupoServicio grupoServicio;
    private MaServicio servicio;
    private MaUsuarioSistema usuarioSistema;

    public AcAuditoriaEvolucion() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getObsEvolucion() {
        return obsEvolucion;
    }

    public void setObsEvolucion(String obsEvolucion) {
        this.obsEvolucion = obsEvolucion;
    }

    public long getNumAuditoria() {
        return numAuditoria;
    }

    public void setNumAuditoria(long numAuditoria) {
        this.numAuditoria = numAuditoria;
    }

    public String getCodServicioEvolucion() {
        return codServicioEvolucion;
    }

    public void setCodServicioEvolucion(String codServicioEvolucion) {
        this.codServicioEvolucion = codServicioEvolucion;
    }

    public String getCodGrupoEvolucion() {
        return codGrupoEvolucion;
    }

    public void setCodGrupoEvolucion(String codGrupoEvolucion) {
        this.codGrupoEvolucion = codGrupoEvolucion;
    }

    public String getServicioEvolucion() {
        return servicioEvolucion;
    }

    public void setServicioEvolucion(String servicioEvolucion) {
        this.servicioEvolucion = servicioEvolucion;
    }

    public String getCodDiagonosticoEvolucion() {
        return codDiagonosticoEvolucion;
    }

    public void setCodDiagonosticoEvolucion(String codDiagonosticoEvolucion) {
        this.codDiagonosticoEvolucion = codDiagonosticoEvolucion;
    }

    public String getDiagnosticoPrincipal() {
        return diagnosticoPrincipal;
    }

    public void setDiagnosticoPrincipal(String diagnosticoPrincipal) {
        this.diagnosticoPrincipal = diagnosticoPrincipal;
    }

    public Date getFecProcesoEvolucion() {
        return fecProcesoEvolucion;
    }

    public void setFecProcesoEvolucion(Date fecProcesoEvolucion) {
        this.fecProcesoEvolucion = fecProcesoEvolucion;
    }

    public String getUsuarioRegistraEvolucion() {
        return usuarioRegistraEvolucion;
    }

    public void setUsuarioRegistraEvolucion(String usuarioRegistraEvolucion) {
        this.usuarioRegistraEvolucion = usuarioRegistraEvolucion;
    }

    public Date getFecRegistroEvolucion() {
        return fecRegistroEvolucion;
    }

    public void setFecRegistroEvolucion(Date fecRegistroEvolucion) {
        this.fecRegistroEvolucion = fecRegistroEvolucion;
    }

    public BigDecimal getValorServicioEvolucion() {
        return valorServicioEvolucion;
    }

    public void setValorServicioEvolucion(BigDecimal valorServicioEvolucion) {
        this.valorServicioEvolucion = valorServicioEvolucion;
    }

    public AcAuditoria getAuditoria() {
        return auditoria;
    }

    public void setAuditoria(AcAuditoria auditoria) {
        this.auditoria = auditoria;
    }

    public MaDiagnostico getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(MaDiagnostico diagnostico) {
        this.diagnostico = diagnostico;
    }

    public MaGrupoServicio getGrupoServicio() {
        return grupoServicio;
    }

    public void setGrupoServicio(MaGrupoServicio grupoServicio) {
        this.grupoServicio = grupoServicio;
    }

    public MaServicio getServicio() {
        return servicio;
    }

    public void setServicio(MaServicio servicio) {
        this.servicio = servicio;
    }

    public MaUsuarioSistema getUsuarioSistema() {
        return usuarioSistema;
    }

    public void setUsuarioSistema(MaUsuarioSistema usuarioSistema) {
        this.usuarioSistema = usuarioSistema;
    }

    @Override
    public String toString() {
        return "AcAuditoriasEvoluciones{" + "id=" + id + ", obsEvolucion=" + obsEvolucion + ", numAuditoria=" + numAuditoria + ", codServicioEvolucion=" + codServicioEvolucion + ", codGrupoEvolucion=" + codGrupoEvolucion + ", servicioEvolucion=" + servicioEvolucion + ", codDiagonosticoEvolucion=" + codDiagonosticoEvolucion + ", diagnosticoPrincipal=" + diagnosticoPrincipal + ", fecProcesoEvolucion=" + fecProcesoEvolucion + ", usuarioRegistraEvolucion=" + usuarioRegistraEvolucion + ", fecRegistroEvolucion=" + fecRegistroEvolucion + ", valorServicioEvolucion=" + valorServicioEvolucion + ", auditoria=" + auditoria + ", diagnostico=" + diagnostico + ", grupoServicio=" + grupoServicio + ", servicio=" + servicio + ", usuarioSistema=" + usuarioSistema + '}';
    }

}
