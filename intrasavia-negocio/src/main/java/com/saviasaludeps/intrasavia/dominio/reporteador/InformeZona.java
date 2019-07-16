/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.reporteador;

import com.saviasaludeps.intrasavia.dominio.registro.Zona;
import java.io.Serializable;

/**
 *
 * @author rpalacic
 */
public class InformeZona implements Serializable {
    
    private Integer id;
    private Informe informe;
    private Zona zona;

    public InformeZona() {
    }

    public InformeZona(Integer id) {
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

    public Zona getZona() {
        return zona;
    }

    public void setZona(Zona zona) {
        this.zona = zona;
    }
    
}
