/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "archivos_informe")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ArchivosInforme.findAll", query = "SELECT a FROM ArchivosInforme a"),
    @NamedQuery(name = "ArchivosInforme.findById", query = "SELECT a FROM ArchivosInforme a WHERE a.id = :id"),
    @NamedQuery(name = "ArchivosInforme.findByTipo", query = "SELECT a FROM ArchivosInforme a WHERE a.tipo = :tipo"),
    @NamedQuery(name = "ArchivosInforme.findByRuta", query = "SELECT a FROM ArchivosInforme a WHERE a.ruta = :ruta"),
    @NamedQuery(name = "ArchivosInforme.findByArchivo", query = "SELECT a FROM ArchivosInforme a WHERE a.archivo = :archivo"),
    @NamedQuery(name = "ArchivosInforme.findByFechaHoraCrea", query = "SELECT a FROM ArchivosInforme a WHERE a.fechaHoraCrea = :fechaHoraCrea")})
public class ArchivosInforme implements Serializable {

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
    @Size(min = 1, max = 128)
    @Column(name = "ruta")
    private String ruta;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 64)
    @Column(name = "archivo")
    private String archivo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_hora_crea")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraCrea;
    @JoinColumn(name = "historicos_informe_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private HistoricosInforme historicosInformeId;

    public ArchivosInforme() {
    }

    public ArchivosInforme(Integer id) {
        this.id = id;
    }

    public ArchivosInforme(Integer id, int tipo, String ruta, String archivo, Date fechaHoraCrea) {
        this.id = id;
        this.tipo = tipo;
        this.ruta = ruta;
        this.archivo = archivo;
        this.fechaHoraCrea = fechaHoraCrea;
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

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public HistoricosInforme getHistoricosInformeId() {
        return historicosInformeId;
    }

    public void setHistoricosInformeId(HistoricosInforme historicosInformeId) {
        this.historicosInformeId = historicosInformeId;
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
        if (!(object instanceof ArchivosInforme)) {
            return false;
        }
        ArchivosInforme other = (ArchivosInforme) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.ArchivosInforme[ id=" + id + " ]";
    }
    
}
