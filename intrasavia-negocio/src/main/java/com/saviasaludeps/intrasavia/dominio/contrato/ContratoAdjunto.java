/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.contrato;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

/**
 *
 * @author Jaime Andres Olarte
 */
public class ContratoAdjunto extends Auditoria {
    
    private static final int TIPO_ADJU_COMPLETO = 0;
    private static final int TIPO_ADJU_ACO = 2;
    private static final int TIPO_ADJU_CONTRATO = 3;
    private static final int TIPO_ADJU_INICIO = 4;
    private static final int TIPO_ADJU_SUSPENCION = 5;
    private static final int TIPO_ADJU_CIERRE = 6;
    
    private Integer id;
    private Integer tipoAdjunto;
    private String adjunto;
    private String nombreAdjunto;
    private Contrato contrato;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    
    public Integer getTipoAdjunto() {
        return tipoAdjunto;
    }

    public String getTipoAdjuntoStr() {
        switch (tipoAdjunto) {
            case TIPO_ADJU_COMPLETO:
                return "Completo";
            case TIPO_ADJU_ACO:
                return "ACO";
            case TIPO_ADJU_CONTRATO:
                return "Contrato";
            case TIPO_ADJU_INICIO:
                return "Acta de Inicio";
            case TIPO_ADJU_SUSPENCION:
                return "Acta Suspención";
            case TIPO_ADJU_CIERRE:
                return "Acta de Cierre";
            default:
                return "";    
        }
    }

    public void setTipoAdjunto(int tipoAdjunto) {
        this.tipoAdjunto = tipoAdjunto;
    }

    public String getAdjunto() {
        return adjunto;
    }

    public void setAdjunto(String adjunto) {
        this.adjunto = adjunto;
    }

    public Contrato getContrato() {
        return contrato;
    }

    public void setContrato(Contrato contrato) {
        this.contrato = contrato;
    }

    public String getNombreAdjunto() {
        return nombreAdjunto;
    }

    public void setNombreAdjunto(String nombreAdjunto) {
        this.nombreAdjunto = nombreAdjunto;
    }
    
}
