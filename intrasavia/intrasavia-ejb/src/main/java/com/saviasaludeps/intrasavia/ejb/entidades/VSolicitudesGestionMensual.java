/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author ccmartinez
 */
@Entity
@Table(name = "v_solicitudes_gestion_mensual")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VSolicitudesGestionMensual.findAll", query = "SELECT v FROM VSolicitudesGestionMensual v"),
    @NamedQuery(name = "VSolicitudesGestionMensual.findByAnio", query = "SELECT v FROM VSolicitudesGestionMensual v WHERE v.anio = :anio"),
    @NamedQuery(name = "VSolicitudesGestionMensual.findByMes", query = "SELECT v FROM VSolicitudesGestionMensual v WHERE v.mes = :mes"),
    @NamedQuery(name = "VSolicitudesGestionMensual.findByCreados", query = "SELECT v FROM VSolicitudesGestionMensual v WHERE v.creados = :creados"),
    @NamedQuery(name = "VSolicitudesGestionMensual.findByAtendidos", query = "SELECT v FROM VSolicitudesGestionMensual v WHERE v.atendidos = :atendidos"),
    @NamedQuery(name = "VSolicitudesGestionMensual.findByFinalizados", query = "SELECT v FROM VSolicitudesGestionMensual v WHERE v.finalizados = :finalizados")})
public class VSolicitudesGestionMensual implements Serializable {

    private static final long serialVersionUID = 1L;
    @Column(name = "anio")
    private Integer anio;
    @Column(name = "mes")
    private Integer mes;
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

    public VSolicitudesGestionMensual() {
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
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
