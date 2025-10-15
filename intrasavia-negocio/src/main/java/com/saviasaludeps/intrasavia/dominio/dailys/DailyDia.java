/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.dominio.dailys;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author AYPUERTA03-0347
 */
public class DailyDia extends Auditoria implements Serializable {
    private Integer id;
    private DailyDailys dailyDaily;
    private Area area;
    private Date fecha;
    private transient boolean pendienteGuardar = false;
    private transient boolean pendienteModificar = false;

    public DailyDia() {
    }

    public DailyDia(Integer id) {
        this.id = id;
    }

    public DailyDia(Integer id, DailyDailys dailyDaily, Area area, Date fecha) {
        this.id = id;
        this.dailyDaily = dailyDaily;
        this.area = area;
        this.fecha = fecha;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public DailyDailys getDailyDaily() {
        return dailyDaily;
    }

    public void setDailyDaily(DailyDailys dailyDaily) {
        this.dailyDaily = dailyDaily;
    }

    public Area getArea() {
        return area;
    }

    public void setArea(Area area) {
        this.area = area;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public boolean isPendienteGuardar() {
        return pendienteGuardar;
    }

    public void setPendienteGuardar(boolean pendienteGuardar) {
        this.pendienteGuardar = pendienteGuardar;
    }

    public boolean isPendienteModificar() {
        return pendienteModificar;
    }

    public void setPendienteModificar(boolean pendienteModificar) {
        this.pendienteModificar = pendienteModificar;
    }

    @Override
    public String toString() {
        return "DailyDia{" + "id=" + id + ", dailyDaily=" + dailyDaily + ", area=" + area + ", fecha=" + fecha + '}';
    }

}
