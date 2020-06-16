/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.integra.funcion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

/**
 *
 * @author Jaime Andres Olarte
 */
public class RestaurarPrescripcion extends Auditoria {

    private String numeroPrescripcion;
    private Integer consecutivo;
    private Integer tipoTecnologia;

    public String getNumeroPrescripcion() {
        return numeroPrescripcion;
    }

    public void setNumeroPrescripcion(String numeroPrescripcion) {
        this.numeroPrescripcion = numeroPrescripcion;
    }

    public Integer getConsecutivo() {
        return consecutivo;
    }

    public void setConsecutivo(Integer consecutivo) {
        this.consecutivo = consecutivo;
    }

    public Integer getTipoTecnologia() {
        return tipoTecnologia;
    }

    public void setTipoTecnologia(Integer tipoTecnologia) {
        this.tipoTecnologia = tipoTecnologia;
    }

    

    @Override
    public String toString() {
        return "db_savia.intercambio.fn_restaurar_prescripcion{" + "numeroPrescripcion=" + numeroPrescripcion + ", consecutivo=" + consecutivo + ", tipoTecnologia=" + tipoTecnologia + '}';
    }
}
