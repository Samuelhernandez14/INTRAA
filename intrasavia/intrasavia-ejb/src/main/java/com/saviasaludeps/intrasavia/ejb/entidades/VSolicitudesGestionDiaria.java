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
 * @author ccmartinez
 */
@Entity
@Table(name = "v_solicitudes_gestion_diaria")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VSolicitudesGestionDiaria.findAll", query = "SELECT v FROM VSolicitudesGestionDiaria v"),
    @NamedQuery(name = "VSolicitudesGestionDiaria.findByDia", query = "SELECT v FROM VSolicitudesGestionDiaria v WHERE v.dia = :dia"),
    @NamedQuery(name = "VSolicitudesGestionDiaria.findByFecha", query = "SELECT v FROM VSolicitudesGestionDiaria v WHERE v.fecha = :fecha"),
    @NamedQuery(name = "VSolicitudesGestionDiaria.findByCreados", query = "SELECT v FROM VSolicitudesGestionDiaria v WHERE v.creados = :creados"),
    @NamedQuery(name = "VSolicitudesGestionDiaria.findByAtendidos", query = "SELECT v FROM VSolicitudesGestionDiaria v WHERE v.atendidos = :atendidos"),
    @NamedQuery(name = "VSolicitudesGestionDiaria.findByFinalizados", query = "SELECT v FROM VSolicitudesGestionDiaria v WHERE v.finalizados = :finalizados")})
public class VSolicitudesGestionDiaria implements Serializable {

    private static final long serialVersionUID = 1L;
    @Size(max = 9)
    @Column(name = "dia")
    private String dia;
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Basic(optional = false)
    @NotNull
    @Column(name = "creados")
    private long creados;
    @Basic(optional = false)
    @NotNull
    @Column(name = "atendidos")
    private long atendidos;
    @Basic(optional = false)
    @NotNull
    @Column(name = "finalizados")
    private long finalizados;

    public VSolicitudesGestionDiaria() {
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public long getCreados() {
        return creados;
    }

    public void setCreados(long creados) {
        this.creados = creados;
    }

    public long getAtendidos() {
        return atendidos;
    }

    public void setAtendidos(long atendidos) {
        this.atendidos = atendidos;
    }

    public long getFinalizados() {
        return finalizados;
    }

    public void setFinalizados(long finalizados) {
        this.finalizados = finalizados;
    }
    
}
