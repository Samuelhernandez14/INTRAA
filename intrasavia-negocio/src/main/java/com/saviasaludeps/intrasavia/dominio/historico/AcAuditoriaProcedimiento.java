/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class AcAuditoriaProcedimiento extends Auditoria {

    private Integer id;
    private BigInteger consecutivoProcedimiento;
    private long numAuditoria;
    private String codServicio;
    private String codGrupo;
    private String patologia;
    private String tratamiento;
    private String estanciaProlongada;
    private String obsProcedimiento;
    private String descProcedimiento;
    private Date fecProcesoProcedimiento;
    private Date fecProcedimiento;
    private String procedimientoPrincipal;
    private BigDecimal valorServicio;
    private AcAuditoria auditoria;
    private MaGrupoServicio grupoServicio;
    private MaServicio servicio;
    private List<AcAuditoriaObjecioneGlosa> acAuditoriasObjecionesGlosasList;

    public AcAuditoriaProcedimiento() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigInteger getConsecutivoProcedimiento() {
        return consecutivoProcedimiento;
    }

    public void setConsecutivoProcedimiento(BigInteger consecutivoProcedimiento) {
        this.consecutivoProcedimiento = consecutivoProcedimiento;
    }

    public long getNumAuditoria() {
        return numAuditoria;
    }

    public void setNumAuditoria(long numAuditoria) {
        this.numAuditoria = numAuditoria;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(String codGrupo) {
        this.codGrupo = codGrupo;
    }

    public String getPatologia() {
        return patologia;
    }

    public void setPatologia(String patologia) {
        this.patologia = patologia;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getEstanciaProlongada() {
        return estanciaProlongada;
    }

    public void setEstanciaProlongada(String estanciaProlongada) {
        this.estanciaProlongada = estanciaProlongada;
    }

    public String getObsProcedimiento() {
        return obsProcedimiento;
    }

    public void setObsProcedimiento(String obsProcedimiento) {
        this.obsProcedimiento = obsProcedimiento;
    }

    public String getDescProcedimiento() {
        return descProcedimiento;
    }

    public void setDescProcedimiento(String descProcedimiento) {
        this.descProcedimiento = descProcedimiento;
    }

    public Date getFecProcesoProcedimiento() {
        return fecProcesoProcedimiento;
    }

    public void setFecProcesoProcedimiento(Date fecProcesoProcedimiento) {
        this.fecProcesoProcedimiento = fecProcesoProcedimiento;
    }

    public Date getFecProcedimiento() {
        return fecProcedimiento;
    }

    public void setFecProcedimiento(Date fecProcedimiento) {
        this.fecProcedimiento = fecProcedimiento;
    }

    public String getProcedimientoPrincipal() {
        return procedimientoPrincipal;
    }

    public void setProcedimientoPrincipal(String procedimientoPrincipal) {
        this.procedimientoPrincipal = procedimientoPrincipal;
    }

    public BigDecimal getValorServicio() {
        return valorServicio;
    }

    public void setValorServicio(BigDecimal valorServicio) {
        this.valorServicio = valorServicio;
    }

    public AcAuditoria getAuditoria() {
        return auditoria;
    }

    public void setAuditoria(AcAuditoria auditoria) {
        this.auditoria = auditoria;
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

    public List<AcAuditoriaObjecioneGlosa> getAcAuditoriasObjecionesGlosasList() {
        return acAuditoriasObjecionesGlosasList;
    }

    public void setAcAuditoriasObjecionesGlosasList(List<AcAuditoriaObjecioneGlosa> acAuditoriasObjecionesGlosasList) {
        this.acAuditoriasObjecionesGlosasList = acAuditoriasObjecionesGlosasList;
    }

    @Override
    public String toString() {
        return "AcAuditoriasProcedimientos{" + "id=" + id + ", consecutivoProcedimiento=" + consecutivoProcedimiento + ", numAuditoria=" + numAuditoria + ", codServicio=" + codServicio + ", codGrupo=" + codGrupo + ", patologia=" + patologia + ", tratamiento=" + tratamiento + ", estanciaProlongada=" + estanciaProlongada + ", obsProcedimiento=" + obsProcedimiento + ", descProcedimiento=" + descProcedimiento + ", fecProcesoProcedimiento=" + fecProcesoProcedimiento + ", fecProcedimiento=" + fecProcedimiento + ", procedimientoPrincipal=" + procedimientoPrincipal + ", valorServicio=" + valorServicio + ", auditoria=" + auditoria + ", grupoServicio=" + grupoServicio + ", servicio=" + servicio + ", acAuditoriasObjecionesGlosasList=" + acAuditoriasObjecionesGlosasList + '}';
    }
    
}
