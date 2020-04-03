/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jyperez
 */
@Entity
@Table(name = "encuesta_preguntas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "EncuestaPreguntas.findAll", query = "SELECT e FROM EncuestaPreguntas e"),
    @NamedQuery(name = "EncuestaPreguntas.findById", query = "SELECT e FROM EncuestaPreguntas e WHERE e.id = :id"),
    @NamedQuery(name = "EncuestaPreguntas.findByPregunta", query = "SELECT e FROM EncuestaPreguntas e WHERE e.pregunta = :pregunta"),
    @NamedQuery(name = "EncuestaPreguntas.findByNorma", query = "SELECT e FROM EncuestaPreguntas e WHERE e.norma = :norma"),
    @NamedQuery(name = "EncuestaPreguntas.findByEstado", query = "SELECT e FROM EncuestaPreguntas e WHERE e.estado = :estado"),
    @NamedQuery(name = "EncuestaPreguntas.findByFechaHoraCrea", query = "SELECT e FROM EncuestaPreguntas e WHERE e.fechaHoraCrea = :fechaHoraCrea"),
    @NamedQuery(name = "EncuestaPreguntas.findByTerminalCrea", query = "SELECT e FROM EncuestaPreguntas e WHERE e.terminalCrea = :terminalCrea"),
    @NamedQuery(name = "EncuestaPreguntas.findByUsuarioCrea", query = "SELECT e FROM EncuestaPreguntas e WHERE e.usuarioCrea = :usuarioCrea")})
public class EncuestaPreguntas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1024)
    @Column(name = "pregunta")
    private String pregunta;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 32)
    @Column(name = "norma")
    private String norma;
    @Basic(optional = false)
    @NotNull
    @Column(name = "estado")
    private boolean estado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.DATE)
    private Date fechaHoraCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "terminal_crea")
    private String terminalCrea;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "usuario_crea")
    private String usuarioCrea;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "encuestaPreguntasId")
    private List<AsegTabulacionEncuestas> asegTabulacionEncuestasList;

    public EncuestaPreguntas() {
    }

    public EncuestaPreguntas(Integer id) {
        this.id = id;
    }

    public EncuestaPreguntas(Integer id, String pregunta, String norma, boolean estado, Date fechaHoraCrea, String terminalCrea, String usuarioCrea) {
        this.id = id;
        this.pregunta = pregunta;
        this.norma = norma;
        this.estado = estado;
        this.fechaHoraCrea = fechaHoraCrea;
        this.terminalCrea = terminalCrea;
        this.usuarioCrea = usuarioCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPregunta() {
        return pregunta;
    }

    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    public String getNorma() {
        return norma;
    }

    public void setNorma(String norma) {
        this.norma = norma;
    }

    public boolean getEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public String getTerminalCrea() {
        return terminalCrea;
    }

    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    @XmlTransient
    public List<AsegTabulacionEncuestas> getAsegTabulacionEncuestasList() {
        return asegTabulacionEncuestasList;
    }

    public void setAsegTabulacionEncuestasList(List<AsegTabulacionEncuestas> asegTabulacionEncuestasList) {
        this.asegTabulacionEncuestasList = asegTabulacionEncuestasList;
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
        if (!(object instanceof EncuestaPreguntas)) {
            return false;
        }
        EncuestaPreguntas other = (EncuestaPreguntas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.EncuestaPreguntas[ id=" + id + " ]";
    }
    
}
