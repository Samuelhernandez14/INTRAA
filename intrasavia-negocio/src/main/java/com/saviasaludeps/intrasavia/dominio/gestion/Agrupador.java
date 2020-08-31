/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 *
 * @author admin
 */

public class Agrupador extends Auditoria implements Serializable{

    private static final long serialVersionUID = 1L;
    private Integer id;
    private Integer idInsertar;
    private String nombre;
    private String descripcion;
    private Agrupador agrupadorPadre;
    private List<Agrupador> agrupadoresHijos;
    private Proyecto proyecto;

    public Agrupador() {
    }

    public Agrupador(Integer id) {
        this.id = id;
    }
    
    public Agrupador(Integer id, String nombre, Integer idProyecto ,String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.proyecto = new Proyecto(idProyecto);
    }

    public Agrupador(Integer id, String nombre, String descripcion, Proyecto proyecto) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.proyecto = proyecto;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdInsertar() {
        return idInsertar;
    }

    public void setIdInsertar(Integer idInsertar) {
        this.idInsertar = idInsertar;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Agrupador getAgrupadorPadre() {
        if (agrupadorPadre == null) {
            agrupadorPadre = new Agrupador();
        }
        return agrupadorPadre;
    }

    public void setAgrupadorPadre(Agrupador agrupadorPadre) {
        this.agrupadorPadre = agrupadorPadre;
    }

    public List<Agrupador> getAgrupadoresHijos() {
        return agrupadoresHijos;
    }

    public void setAgrupadoresHijos(List<Agrupador> agrupadoresHijos) {
        this.agrupadoresHijos = agrupadoresHijos;
    }

    public Proyecto getProyecto() {
        return proyecto;
    }

    public void setProyecto(Proyecto proyecto) {
        this.proyecto = proyecto;
    }
    


    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Agrupador)) {
            return false;
        }
        Agrupador other = (Agrupador) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }
   
    
}
