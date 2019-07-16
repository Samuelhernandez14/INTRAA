/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.reporteador;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author rpalacic
 */
public class HistoricoInforme extends Auditoria {
    
    public static final int ESTADO_PROGRAMADO = 0;
    public static final int ESTADO_LANZADO = 1;
    public static final int ESTADO_PROCESANDO = 2;
    public static final int ESTADO_FINALIZADO = 3;
    public static final int ESTADO_ERROR = 4;
    
    private Integer id;
    private Informe informe;
    private String nombreInforme;
    private int estado;
    private int registrosTotal;
    private int registrosProcesados;
    private Date fechaHoraInicio;
    private Date fechaHoraFin;
    private int registros;
    private String descripcionProceso;

    public HistoricoInforme() {
    }

    public HistoricoInforme(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Informe getInforme() {
        return informe;
    }

    public void setInforme(Informe informe) {
        this.informe = informe;
    }

    public String getNombreInforme() {
        return nombreInforme;
    }

    public void setNombreInforme(String nombreInforme) {
        this.nombreInforme = nombreInforme;
    }

    public int getEstado() {
        return estado;
    }

    public String getEstadoStr() {
        switch(estado){
            case ESTADO_PROGRAMADO:
                return "Programado";
            case ESTADO_LANZADO:
                return "Lanzado";
            case ESTADO_PROCESANDO:
                return "Procesando";
            case ESTADO_FINALIZADO:
                return "Finalizado";
            case ESTADO_ERROR:
                return "Error";
            default:
                return "";
        }
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public int getRegistrosTotal() {
        return registrosTotal;
    }

    public void setRegistrosTotal(int registrosTotal) {
        this.registrosTotal = registrosTotal;
    }

    public int getRegistrosProcesados() {
        return registrosProcesados;
    }

    public void setRegistrosProcesados(int registrosProcesados) {
        this.registrosProcesados = registrosProcesados;
    }

    public Date getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(Date fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public Date getFechaHoraFin() {
        return fechaHoraFin;
    }

    public void setFechaHoraFin(Date fechaHoraFin) {
        this.fechaHoraFin = fechaHoraFin;
    }

    public int getRegistros() {
        return registros;
    }

    public void setRegistros(int registros) {
        this.registros = registros;
    }

    public String getDescripcionProceso() {
        return descripcionProceso;
    }

    public void setDescripcionProceso(String descripcionProceso) {
        this.descripcionProceso = descripcionProceso;
    }

    @Override
    public String toString() {
        return "HistoricoInforme{" + "id=" + id + ", informe=" + informe + ", nombreInforme=" + nombreInforme + ", estado=" + getEstadoStr() + ", registrosTotal=" + registrosTotal + ", registrosProcesados=" + registrosProcesados + ", fechaHoraInicio=" + fechaHoraInicio + ", fechaHoraFin=" + fechaHoraFin + ", registros=" + registros + ", descripcionProceso=" + descripcionProceso + '}';
    }
    
    
}
