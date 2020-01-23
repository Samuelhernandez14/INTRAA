/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.interno;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author rpalacios
 */
public class SomosAcceso implements Serializable {

    private Integer id;
    private SomosUsuario somosUsuariosId;
    private Date fechaHoraAcceso;

    public SomosAcceso() {
    }

    public SomosAcceso(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public SomosUsuario getSomosUsuariosId() {
        return somosUsuariosId;
    }

    public void setSomosUsuariosId(SomosUsuario somosUsuariosId) {
        this.somosUsuariosId = somosUsuariosId;
    }

    public Date getFechaHoraAcceso() {
        return fechaHoraAcceso;
    }

    public void setFechaHoraAcceso(Date fechaHoraAcceso) {
        this.fechaHoraAcceso = fechaHoraAcceso;
    }
    
}
