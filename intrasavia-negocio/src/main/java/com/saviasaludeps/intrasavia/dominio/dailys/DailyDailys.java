/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.dominio.dailys;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author AYPUERTA03-0347
 */
public class DailyDailys extends Auditoria implements Serializable {

    private Integer id;
    private String periodicidad;
    private String dias;
    private Area area;
    private String nombre;
    private List<DailyDia> dailyDiasList;

    private transient boolean registros = false;

    public DailyDailys() {
    }

    public DailyDailys(Integer id) {
        this.id = id;
    }

    public DailyDailys(Integer id, String periodicidad) {
        this.id = id;
        this.periodicidad = periodicidad;
    }

    public DailyDailys(Integer id, String periodicidad, String dias) {
        this.id = id;
        this.periodicidad = periodicidad;
        this.dias = dias;
    }

    public DailyDailys(Integer id, String periodicidad, String dias, Area area) {
        this.id = id;
        this.periodicidad = periodicidad;
        this.dias = dias;
        this.area = area;
    }

    public DailyDailys(Integer id, String periodicidad, String dias, Area area, String nombre, List<DailyDia> dailyDiasList) {
        this.id = id;
        this.periodicidad = periodicidad;
        this.dias = dias;
        this.area = area;
        this.nombre = nombre;
        this.dailyDiasList = dailyDiasList;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(String periodicidad) {
        this.periodicidad = periodicidad;
    }

    public String getDias() {
        return dias;
    }

    public void setDias(String dias) {
        this.dias = dias;
    }

    public Area getArea() {
        return area;
    }

    public void setArea(Area area) {
        this.area = area;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isRegistros() {
        return registros;
    }

    public void setRegistros(boolean registros) {
        this.registros = registros;
    }

    public List<DailyDia> getDailyDiasList() {
        return dailyDiasList;
    }

    public void setDailyDiasList(List<DailyDia> dailyDiasList) {
        this.dailyDiasList = dailyDiasList;
    }

    @Override
    public String toString() {
        return "DailyDailys{" + "id=" + id + ", periodicidad=" + periodicidad + ", dias=" + dias + ", area=" + area + ", nombre=" + nombre + ", dailyDiasList=" + dailyDiasList + ", registros=" + registros + '}';
    }

}
