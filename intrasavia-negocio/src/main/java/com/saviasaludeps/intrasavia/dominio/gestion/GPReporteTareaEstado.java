package com.saviasaludeps.intrasavia.dominio.gestion;

import java.io.Serializable;
import java.util.Date;


public class GPReporteTareaEstado implements Serializable{
    private String tareaNombre;
    private Date tareaFecha;
    private String tareaEstado;
    private String tareaSede;

    public String getTareaNombre() {
        return tareaNombre;
    }

    public void setTareaNombre(String tareaNombre) {
        this.tareaNombre = tareaNombre;
    }

    public Date getTareaFecha() {
        return tareaFecha;
    }

    public void setTareaFecha(Date tareaFecha) {
        this.tareaFecha = tareaFecha;
    }

    public String getTareaEstado() {
        return tareaEstado;
    }

    public void setTareaEstado(String tareaEstado) {
        this.tareaEstado = tareaEstado;
    }

    public String getTareaSede() {
        return tareaSede;
    }

    public void setTareaSede(String tareaSede) {
        this.tareaSede = tareaSede;
    }
    
    
}
