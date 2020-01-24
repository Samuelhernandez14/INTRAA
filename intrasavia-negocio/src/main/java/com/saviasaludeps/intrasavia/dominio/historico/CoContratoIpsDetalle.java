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
public class CoContratoIpsDetalle extends Auditoria{

    private Integer id;
    private String numContrato;
    private String regional;
    private int modeloContratado;
    private String codServicio;
    private String grupoServicio;
    private Date fecInicial;
    private Date fecFinal;
    private short periodoTarifa;
    private Long valorContratado;
    private BigDecimal porcVariacion;
    private Long valorTotal;
    private String obsServicio;
    private String estado;
    private CoContratoIps contratoIps;
    private MaManualTarifario manualTarifario;
    private MaServicio servicio;
    private Long valorBase;

    public CoContratoIpsDetalle() {
    }

    public CoContratoIpsDetalle(Integer id) {
        this.id = id;
    }

    public CoContratoIpsDetalle(Integer id, String numContrato, String regional, int modeloContratado, String codServicio, String grupoServicio, Date fecInicial, Date fecFinal, short periodoTarifa, Long valorContratado, BigDecimal porcVariacion, String obsServicio, String estado, CoContratoIps contratoIps, MaManualTarifario manualTarifario, MaServicio servicio) {
        this.id = id;
        this.numContrato = numContrato;
        this.regional = regional;
        this.modeloContratado = modeloContratado;
        this.codServicio = codServicio;
        this.grupoServicio = grupoServicio;
        this.fecInicial = fecInicial;
        this.fecFinal = fecFinal;
        this.periodoTarifa = periodoTarifa;
        this.valorContratado = valorContratado;
        this.porcVariacion = porcVariacion;
        this.obsServicio = obsServicio;
        this.estado = estado;
        this.contratoIps = contratoIps;
        this.manualTarifario = manualTarifario;
        this.servicio = servicio;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(String numContrato) {
        this.numContrato = numContrato;
    }

    public String getRegional() {
        return regional;
    }

    public void setRegional(String regional) {
        this.regional = regional;
    }

    public int getModeloContratado() {
        return modeloContratado;
    }

    public void setModeloContratado(int modeloContratado) {
        this.modeloContratado = modeloContratado;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getGrupoServicio() {
        return grupoServicio;
    }

    public void setGrupoServicio(String grupoServicio) {
        this.grupoServicio = grupoServicio;
    }

    public Date getFecInicial() {
        return fecInicial;
    }

    public void setFecInicial(Date fecInicial) {
        this.fecInicial = fecInicial;
    }

    public Date getFecFinal() {
        return fecFinal;
    }

    public void setFecFinal(Date fecFinal) {
        this.fecFinal = fecFinal;
    }

    public short getPeriodoTarifa() {
        return periodoTarifa;
    }

    public void setPeriodoTarifa(short periodoTarifa) {
        this.periodoTarifa = periodoTarifa;
    }

    public Long getValorContratado() {
        return valorContratado;
    }

    public void setValorContratado(Long valorContratado) {
        this.valorContratado = valorContratado;
    }

    public BigDecimal getPorcVariacion() {
        return porcVariacion;
    }

    public void setPorcVariacion(BigDecimal porcVariacion) {
        this.porcVariacion = porcVariacion;
    }

    public String getObsServicio() {
        return obsServicio;
    }

    public void setObsServicio(String obsServicio) {
        this.obsServicio = obsServicio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public CoContratoIps getContratoIps() {
        return contratoIps;
    }

    public void setContratoIps(CoContratoIps contratoIps) {
        this.contratoIps = contratoIps;
    }

    public MaManualTarifario getManualTarifario() {
        return manualTarifario;
    }

    public void setManualTarifario(MaManualTarifario manualTarifario) {
        this.manualTarifario = manualTarifario;
    }

    public MaServicio getServicio() {
        return servicio;
    }

    public void setServicio(MaServicio servicio) {
        this.servicio = servicio;
    }

    public Long getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Long valorTotal) {
        this.valorTotal = valorTotal;
    }
    
    public Long getValorBase() {
        return valorBase;
    }

    public void setValorBase(Long valorBase) {
        this.valorBase = valorBase;
    }
    
    @Override
    public String toString() {
        return "CoContratoIpsDetalle{" + "id=" + id + ", numContrato=" + numContrato + ", regional=" + regional + ", modeloContratado=" + modeloContratado + ", codServicio=" + codServicio + ", grupoServicio=" + grupoServicio + ", fecInicial=" + fecInicial + ", fecFinal=" + fecFinal + ", periodoTarifa=" + periodoTarifa + ", valorContratado=" + valorContratado + ", porcVariacion=" + porcVariacion + ", obsServicio=" + obsServicio + ", estado=" + estado + ", contratoIps=" + contratoIps + ", manualTarifario=" + manualTarifario + ", servicio=" + servicio + '}';
    }
    
}
