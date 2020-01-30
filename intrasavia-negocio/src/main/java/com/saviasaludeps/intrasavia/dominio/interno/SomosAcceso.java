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

    public static final int TIPO_ACCESOS = 0;
    public static final int TIPO_ACTIVO = 1;
    public static final int TIPO_INACTIVO = 2;

    private Integer id;
    private int tipo;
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

    public int getTipo() {
        return tipo;
    }

    public String getTipoStr() {
        switch (tipo) {
            case TIPO_ACCESOS:
                return "Acceso";
            case TIPO_ACTIVO:
                return "Activo";
            case TIPO_INACTIVO:
                return "Inactivo";
            default:
                return "";
        }
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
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
