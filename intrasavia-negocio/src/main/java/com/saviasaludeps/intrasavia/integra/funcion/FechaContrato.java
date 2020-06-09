/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.integra.funcion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author Jaime Andres Olarte
 */
public class FechaContrato extends Auditoria {
    private String numeroContrato;
    private Date fechaContrato;

    public String getNumeroContrato() {
        return numeroContrato;
    }

    public void setNumeroContrato(String numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    public Date getFechaContrato() {
        return fechaContrato;
    }

    public void setFechaContrato(Date fechaContrato) {
        this.fechaContrato = fechaContrato;
    }
    
    @Override
    public String toString() {
        return "db_savia.intercambio.fn_actualizar_fecha_fin_contrato{" + "numeroContrato=" + numeroContrato + ", fechaContrato=" + fechaContrato + '}';
    }
}
