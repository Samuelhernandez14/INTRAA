/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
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
 * @author sgiraldov
 */
@Entity
@Table(name = "evde_formulario_pregunta_selecciones")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "EvdeFormularioPreguntaSelecciones.findAll", query = "SELECT e FROM EvdeFormularioPreguntaSelecciones e"),
    @NamedQuery(name = "EvdeFormularioPreguntaSelecciones.findById", query = "SELECT e FROM EvdeFormularioPreguntaSelecciones e WHERE e.id = :id"),
    @NamedQuery(name = "EvdeFormularioPreguntaSelecciones.findByNombre", query = "SELECT e FROM EvdeFormularioPreguntaSelecciones e WHERE e.nombre = :nombre"),
    @NamedQuery(name = "EvdeFormularioPreguntaSelecciones.findByValor", query = "SELECT e FROM EvdeFormularioPreguntaSelecciones e WHERE e.valor = :valor")})
public class EvdeFormularioPreguntaSelecciones implements Serializable {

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
    @JoinColumn(name = "evde_formulario_preguntas_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private EvdeFormularioPreguntas evdeFormularioPreguntasId;

    public EvdeFormularioPreguntaSelecciones() {
    }

    public EvdeFormularioPreguntaSelecciones(Integer id) {
        this.id = id;
    }

    public EvdeFormularioPreguntaSelecciones(Integer id, String nombre, int valor) {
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

    public EvdeFormularioPreguntas getEvdeFormularioPreguntasId() {
        return evdeFormularioPreguntasId;
    }

    public void setEvdeFormularioPreguntasId(EvdeFormularioPreguntas evdeFormularioPreguntasId) {
        this.evdeFormularioPreguntasId = evdeFormularioPreguntasId;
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
        if (!(object instanceof EvdeFormularioPreguntaSelecciones)) {
            return false;
        }
        EvdeFormularioPreguntaSelecciones other = (EvdeFormularioPreguntaSelecciones) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.EvdeFormularioPreguntaSelecciones[ id=" + id + " ]";
    }
    
}
