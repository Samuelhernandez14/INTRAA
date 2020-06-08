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
public class HabilitarContrato extends Auditoria {

    private String numeroContrato;

    public String getNumeroContrato() {
        return numeroContrato;
    }

    public void setNumeroContrato(String numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    @Override
    public String toString() {
        return "db_savia.intercambio.fn_habilitar_contrato{" + "numeroContrato=" + numeroContrato + '}';
    }
}
