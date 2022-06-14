/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.mesa;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author sgiraldov
 */
public class MsHorario extends Auditoria {
    
    private Integer id;
    private String nombre;
    private Character dia;
    private Date horaDesde;
    private Date horaHasta;

    public MsHorario() {
    }

    public MsHorario(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Character getDia() {
        return dia;
    }

    public void setDia(Character dia) {
        this.dia = dia;
    }

    public Date getHoraDesde() {
        return horaDesde;
    }

    public void setHoraDesde(Date horaDesde) {
        this.horaDesde = horaDesde;
    }

    public Date getHoraHasta() {
        return horaHasta;
    }

    public void setHoraHasta(Date horaHasta) {
        this.horaHasta = horaHasta;
    }

    @Override
    public String toString() {
        return "MsHorario{" + "id=" + id + ", nombre=" + nombre + ", dia=" + dia + ", horaDesde=" + horaDesde + ", horaHasta=" + horaHasta + '}';
    }
    
}
