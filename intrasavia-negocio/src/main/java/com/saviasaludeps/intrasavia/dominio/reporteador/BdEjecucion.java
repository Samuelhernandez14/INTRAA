/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.reporteador;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

public class BdEjecucion extends Auditoria {

    private Integer id;
    private BaseDatos baseDatos;
    private String tiket;
    private String motivo;
    private String script1;
    private Integer tiempoScript2;
    private String script2;
    

    public BdEjecucion() {
    }

    public BdEjecucion(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BaseDatos getBaseDatos() {
        return baseDatos;
    }

    public void setBaseDatos(BaseDatos baseDatos) {
        this.baseDatos = baseDatos;
    }

    public String getTiket() {
        return tiket;
    }

    public void setTiket(String tiket) {
        this.tiket = tiket;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getScript1() {
        return script1;
    }

    public void setScript1(String script1) {
        this.script1 = script1;
    }

    public Integer getTiempoScript2() {
        return tiempoScript2;
    }

    public void setTiempoScript2(Integer tiempoScript2) {
        this.tiempoScript2 = tiempoScript2;
    }

    public String getScript2() {
        return script2;
    }

    public void setScript2(String script2) {
        this.script2 = script2;
    }

    @Override
    public String toString() {
        return "BdEjecucion{" + "id=" + id + ", baseDatos=" + baseDatos + ", tiket=" + tiket + ", motivo=" + motivo + ", script1=" + script1 + ", tiempoScript2=" + tiempoScript2 + ", script2=" + script2 + '}';
    }
    
}
