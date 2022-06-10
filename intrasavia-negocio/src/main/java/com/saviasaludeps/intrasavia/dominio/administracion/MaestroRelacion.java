/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.administracion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

/**
 *
 * @author sgiraldov
 */
public class MaestroRelacion extends Auditoria {
    
    private int id;
    Maestro maestroPadre;
    Maestro maestroHijo;

    public MaestroRelacion() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Maestro getMaestroPadre() {
        return maestroPadre;
    }

    public void setMaestroPadre(Maestro maestroPadre) {
        this.maestroPadre = maestroPadre;
    }

    public Maestro getMaestroHijo() {
        return maestroHijo;
    }

    public void setMaestroHijo(Maestro maestroHijo) {
        this.maestroHijo = maestroHijo;
    }

        
    @Override
    public String toString() {
        return "MaestroTipoRelacion{" + "id=" + id + ", maestroTipoPadre=" + maestroPadre + ", maestroTipoHijo=" + maestroHijo + '}';
    }
    
}
