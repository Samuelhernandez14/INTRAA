/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.dominio.dailys;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;

/**
 *
 * @author AYPUERTA03-0347
 */
public class DailyTareaHistorico extends Auditoria implements Serializable {
    
    private Integer id;
    private DailyTarea dailyTarea;
    private DailyRegistro dailyRegistro;
    private String descripcion;

    public DailyTareaHistorico() {
    }

    
    public DailyTareaHistorico(Integer id, DailyTarea dailyTarea, DailyRegistro dailyRegistro, String descripcion) {
        this.id = id;
        this.dailyTarea = dailyTarea;
        this.dailyRegistro = dailyRegistro;
        this.descripcion = descripcion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public DailyTarea getDailyTarea() {
        return dailyTarea;
    }

    public void setDailyTarea(DailyTarea dailyTarea) {
        this.dailyTarea = dailyTarea;
    }

    public DailyRegistro getDailyRegistro() {
        return dailyRegistro;
    }

    public void setDailyRegistro(DailyRegistro dailyRegistro) {
        this.dailyRegistro = dailyRegistro;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "DailyTareaHistorico{" + "id=" + id + ", dailyTarea=" + dailyTarea + ", dailyRegistro=" + dailyRegistro + ", descripcion=" + descripcion + '}';
    }
    
    
    
    
}
