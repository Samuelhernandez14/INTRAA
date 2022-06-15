/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.mesa;

import java.io.Serializable;

/**
 *
 * @author sgiraldov
 */
public class MsAdjuntoPK implements Serializable {
    
    private int id;
    private boolean existe;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public MsAdjuntoPK(int id, boolean existe) {
        this.id = id;
        this.existe = existe;
    }

    public boolean isExiste() {
        return existe;
    }

    public void setExiste(boolean existe) {
        this.existe = existe;
    }
    
}
