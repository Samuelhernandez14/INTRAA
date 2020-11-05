/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author drgiraldo
 */
@Entity
@Table(name = "evde_pregunta_selecciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "EvdePreguntaSelecciones.findAll", query = "SELECT e FROM EvdePreguntaSelecciones e")
    , @NamedQuery(name = "EvdePreguntaSelecciones.findById", query = "SELECT e FROM EvdePreguntaSelecciones e WHERE e.id = :id")
    , @NamedQuery(name = "EvdePreguntaSelecciones.findByNombre", query = "SELECT e FROM EvdePreguntaSelecciones e WHERE e.nombre = :nombre")
    , @NamedQuery(name = "EvdePreguntaSelecciones.findByValor", query = "SELECT e FROM EvdePreguntaSelecciones e WHERE e.valor = :valor")})
public class EvdePreguntaSelecciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 256)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "valor")
    private int valor;
    @JoinColumn(name = "evde_preguntas_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private EvdePreguntas evdePreguntasId;

    public EvdePreguntaSelecciones() {
    }

    public EvdePreguntaSelecciones(Integer id) {
        this.id = id;
    }

    public EvdePreguntaSelecciones(Integer id, String nombre, int valor) {
        this.id = id;
        this.nombre = nombre;
        this.valor = valor;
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

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public EvdePreguntas getEvdePreguntasId() {
        return evdePreguntasId;
    }

    public void setEvdePreguntasId(EvdePreguntas evdePreguntasId) {
        this.evdePreguntasId = evdePreguntasId;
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
        if (!(object instanceof EvdePreguntaSelecciones)) {
            return false;
        }
        EvdePreguntaSelecciones other = (EvdePreguntaSelecciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.EvdePreguntaSelecciones[ id=" + id + " ]";
    }
    
}
