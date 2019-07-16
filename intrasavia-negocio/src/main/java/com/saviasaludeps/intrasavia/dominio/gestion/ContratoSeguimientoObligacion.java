/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

public class ContratoSeguimientoObligacion extends Auditoria{

    private Integer id;
    private String descripcion;
    private String usuarioCrea;
    private String terminalCrea;
    private Date fechaHoraCrea;
    private ContratoObligacion contratoObligacion;
    private ContratoSupervision contratoSeguimiento;

    public ContratoSeguimientoObligacion() {
    }

    public ContratoSeguimientoObligacion(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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

    public ContratoObligacion getContratoObligacion() {
        return contratoObligacion;
    }

    public void setContratoObligacion(ContratoObligacion contratoObligacion) {
        this.contratoObligacion = contratoObligacion;
    }

    public ContratoSupervision getContratoSeguimiento() {
        return contratoSeguimiento;
    }

    public void setContratoSeguimiento(ContratoSupervision contratoSeguimiento) {
        this.contratoSeguimiento = contratoSeguimiento;
    }

    @Override
    public String toString() {
        return "ContratoSeguimientoObligacion{" + "id=" + id + ", descripcion=" + descripcion + ", usuarioCrea=" + usuarioCrea + ", terminalCrea=" + terminalCrea + ", fechaHoraCrea=" + fechaHoraCrea + ", contratoObligacion=" + contratoObligacion + ", contratoSeguimiento=" + contratoSeguimiento + '}';
    }
    
}
