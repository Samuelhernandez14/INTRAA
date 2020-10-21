/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author Jaime Andres Olarte
 */
public class CmSincronizacionEncabezado extends Auditoria {

    public static final int ESTADO_PROCESO    = 0;
    public static final int ESTADO_FINALIZADO  = 1;
    public static final int ESTADO_SIN_CONCEPTOS_CANTABLES  = 2;
    public static final int ESTADO_SIN_VALORES_EPS = 3;
    
    private Integer id;
    private int estado;
    private String proveedorNit;
    private String numeroDocumento;
    private String numeroRadicado;
    private String regimen;
    private BigDecimal valorDocumento;
    private Date fechaHoraDocumento;
    private Date fechaHoraProceso;
    private String usuarioCrea;
    private String terminalCrea;
    private Date fechaHoraCrea;
    private CmRadicado cmRadicadosId;
    private boolean poseeConceptosContables;

    public CmSincronizacionEncabezado() {
    }

    public CmSincronizacionEncabezado(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public String getProveedorNit() {
        return proveedorNit;
    }

    public void setProveedorNit(String proveedorNit) {
        this.proveedorNit = proveedorNit;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getNumeroRadicado() {
        return numeroRadicado;
    }

    public void setNumeroRadicado(String numeroRadicado) {
        this.numeroRadicado = numeroRadicado;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public BigDecimal getValorDocumento() {
        return valorDocumento;
    }

    public void setValorDocumento(BigDecimal valorDocumento) {
        this.valorDocumento = valorDocumento;
    }

    public Date getFechaHoraDocumento() {
        return fechaHoraDocumento;
    }

    public void setFechaHoraDocumento(Date fechaHoraDocumento) {
        this.fechaHoraDocumento = fechaHoraDocumento;
    }

    public Date getFechaHoraProceso() {
        return fechaHoraProceso;
    }

    public void setFechaHoraProceso(Date fechaHoraProceso) {
        this.fechaHoraProceso = fechaHoraProceso;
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

    public CmRadicado getCmRadicadosId() {
        return cmRadicadosId;
    }

    public void setCmRadicadosId(CmRadicado cmRadicadosId) {
        this.cmRadicadosId = cmRadicadosId;
    }

    public String getRegimenInicial() {
        switch (regimen) {
            case "SUBSIDIADO":
                return "S";
            case "CONTRIBUTIVO":
                return "C";
            default:
                return "";
        }
    }
    
      public String getEstadoStr() {
        switch (estado) {
            case ESTADO_PROCESO:
                return "En proceso";
            case ESTADO_FINALIZADO:
                return "Finalizado";
            case ESTADO_SIN_CONCEPTOS_CANTABLES:
                return "Sin conceptos contables";
            case ESTADO_SIN_VALORES_EPS:
                return "Sin valores EPS";
            default:
                return "";
        }
    }
      
    public static String getEstadoStr(int estado) {
        switch (estado) {
            case ESTADO_PROCESO:
                return "En proceso";
            case ESTADO_FINALIZADO:
                return "Finalizado";
            case ESTADO_SIN_CONCEPTOS_CANTABLES:
                return "Sin conceptos contables";
            case ESTADO_SIN_VALORES_EPS:
                return "Sin valores EPS";
            default:
                return "";
        }
    }

    public boolean isPoseeConceptosContables() {
        if(this.getEstado() != ESTADO_SIN_VALORES_EPS){
            poseeConceptosContables = true;
        }
        return poseeConceptosContables;
    }

    public void setPoseeConceptosContables(boolean poseeConceptosContables) {
        this.poseeConceptosContables = poseeConceptosContables;
    }

}
