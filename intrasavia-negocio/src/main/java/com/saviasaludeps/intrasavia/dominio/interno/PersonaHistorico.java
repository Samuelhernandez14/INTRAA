/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.interno;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import java.util.Date;

/**
 *
 * @author rpalacic
 */
public class PersonaHistorico extends Auditoria {

    private Integer id;
    private int maeTipoHistorico;
    private String descripcion;
    private Date fecha;
    private Persona persona;

    public PersonaHistorico() {
    }

    public PersonaHistorico(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getMaeTipoHistorico() {
        return maeTipoHistorico;
    }

    public void setMaeTipoHistorico(int maeTipoHistorico) {
        this.maeTipoHistorico = maeTipoHistorico;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    @Override
    public String toString() {
        return "PersonaHistorico{" + "id=" + id + ", maeTipoHistorico=" + maeTipoHistorico + ", descripcion=" + descripcion + ", fecha=" + fecha + ", persona=" + persona + '}';
    }
    
}
