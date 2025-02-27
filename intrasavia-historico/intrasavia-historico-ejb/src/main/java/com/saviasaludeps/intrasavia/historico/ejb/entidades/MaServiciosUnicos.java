/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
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
@Table(name = "ma_servicios_unicos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MaServiciosUnicos.findAll", query = "SELECT m FROM MaServiciosUnicos m"),
    @NamedQuery(name = "MaServiciosUnicos.findByIdServicioUnico", query = "SELECT m FROM MaServiciosUnicos m WHERE m.idServicioUnico = :idServicioUnico"),
    @NamedQuery(name = "MaServiciosUnicos.findByCodServicio", query = "SELECT m FROM MaServiciosUnicos m WHERE m.codServicio = :codServicio"),
    @NamedQuery(name = "MaServiciosUnicos.findByNomServicio", query = "SELECT m FROM MaServiciosUnicos m WHERE m.nomServicio = :nomServicio"),
    @NamedQuery(name = "MaServiciosUnicos.findByCupsActual", query = "SELECT m FROM MaServiciosUnicos m WHERE m.cupsActual = :cupsActual")})
public class MaServiciosUnicos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_servicio_unico")
    private Integer idServicioUnico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "cod_servicio")
    private String codServicio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "nom_servicio")
    private String nomServicio;
    @Size(max = 6)
    @Column(name = "cups_actual")
    private String cupsActual;

    public MaServiciosUnicos() {
    }

    public MaServiciosUnicos(Integer idServicioUnico) {
        this.idServicioUnico = idServicioUnico;
    }

    public MaServiciosUnicos(Integer idServicioUnico, String codServicio, String nomServicio) {
        this.idServicioUnico = idServicioUnico;
        this.codServicio = codServicio;
        this.nomServicio = nomServicio;
    }

    public Integer getIdServicioUnico() {
        return idServicioUnico;
    }

    public void setIdServicioUnico(Integer idServicioUnico) {
        this.idServicioUnico = idServicioUnico;
    }

    public String getCodServicio() {
        return codServicio;
    }

    public void setCodServicio(String codServicio) {
        this.codServicio = codServicio;
    }

    public String getNomServicio() {
        return nomServicio;
    }

    public void setNomServicio(String nomServicio) {
        this.nomServicio = nomServicio;
    }

    public String getCupsActual() {
        return cupsActual;
    }

    public void setCupsActual(String cupsActual) {
        this.cupsActual = cupsActual;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idServicioUnico != null ? idServicioUnico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MaServiciosUnicos)) {
            return false;
        }
        MaServiciosUnicos other = (MaServiciosUnicos) object;
        if ((this.idServicioUnico == null && other.idServicioUnico != null) || (this.idServicioUnico != null && !this.idServicioUnico.equals(other.idServicioUnico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.MaServiciosUnicos[ idServicioUnico=" + idServicioUnico + " ]";
    }
    
}
