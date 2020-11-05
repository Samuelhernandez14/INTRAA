/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author drgiraldo
 */
@Entity
@Table(name = "evde_formulario_preguntas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "EvdeFormularioPreguntas.findAll", query = "SELECT e FROM EvdeFormularioPreguntas e")
    , @NamedQuery(name = "EvdeFormularioPreguntas.findById", query = "SELECT e FROM EvdeFormularioPreguntas e WHERE e.id = :id")
    , @NamedQuery(name = "EvdeFormularioPreguntas.findByTipo", query = "SELECT e FROM EvdeFormularioPreguntas e WHERE e.tipo = :tipo")
    , @NamedQuery(name = "EvdeFormularioPreguntas.findByPregunta", query = "SELECT e FROM EvdeFormularioPreguntas e WHERE e.pregunta = :pregunta")
    , @NamedQuery(name = "EvdeFormularioPreguntas.findByAyuda", query = "SELECT e FROM EvdeFormularioPreguntas e WHERE e.ayuda = :ayuda")
    , @NamedQuery(name = "EvdeFormularioPreguntas.findByRespuestaNombre", query = "SELECT e FROM EvdeFormularioPreguntas e WHERE e.respuestaNombre = :respuestaNombre")
    , @NamedQuery(name = "EvdeFormularioPreguntas.findByRespuestaValor", query = "SELECT e FROM EvdeFormularioPreguntas e WHERE e.respuestaValor = :respuestaValor")})
public class EvdeFormularioPreguntas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo")
    private int tipo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1024)
    @Column(name = "pregunta")
    private String pregunta;
    @Size(max = 4096)
    @Column(name = "ayuda")
    private String ayuda;
    @Size(max = 1024)
    @Column(name = "respuesta_nombre")
    private String respuestaNombre;
    @Column(name = "respuesta_valor")
    private Integer respuestaValor;
    @JoinColumn(name = "evde_formulario_asignaciones_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private EvdeFormularioAsignaciones evdeFormularioAsignacionesId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "evdeFormularioPreguntasId")
    private List<EvdeFormularioPreguntaSelecciones> evdeFormularioPreguntaSeleccionesList;

    public EvdeFormularioPreguntas() {
    }

    public EvdeFormularioPreguntas(Integer id) {
        this.id = id;
    }

    public EvdeFormularioPreguntas(Integer id, int tipo, String pregunta) {
        this.id = id;
        this.tipo = tipo;
        this.pregunta = pregunta;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public String getPregunta() {
        return pregunta;
    }

    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    public String getAyuda() {
        return ayuda;
    }

    public void setAyuda(String ayuda) {
        this.ayuda = ayuda;
    }

    public String getRespuestaNombre() {
        return respuestaNombre;
    }

    public void setRespuestaNombre(String respuestaNombre) {
        this.respuestaNombre = respuestaNombre;
    }

    public Integer getRespuestaValor() {
        return respuestaValor;
    }

    public void setRespuestaValor(Integer respuestaValor) {
        this.respuestaValor = respuestaValor;
    }

    public EvdeFormularioAsignaciones getEvdeFormularioAsignacionesId() {
        return evdeFormularioAsignacionesId;
    }

    public void setEvdeFormularioAsignacionesId(EvdeFormularioAsignaciones evdeFormularioAsignacionesId) {
        this.evdeFormularioAsignacionesId = evdeFormularioAsignacionesId;
    }

    @XmlTransient
    public List<EvdeFormularioPreguntaSelecciones> getEvdeFormularioPreguntaSeleccionesList() {
        return evdeFormularioPreguntaSeleccionesList;
    }

    public void setEvdeFormularioPreguntaSeleccionesList(List<EvdeFormularioPreguntaSelecciones> evdeFormularioPreguntaSeleccionesList) {
        this.evdeFormularioPreguntaSeleccionesList = evdeFormularioPreguntaSeleccionesList;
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
        if (!(object instanceof EvdeFormularioPreguntas)) {
            return false;
        }
        EvdeFormularioPreguntas other = (EvdeFormularioPreguntas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.EvdeFormularioPreguntas[ id=" + id + " ]";
    }
    
}
