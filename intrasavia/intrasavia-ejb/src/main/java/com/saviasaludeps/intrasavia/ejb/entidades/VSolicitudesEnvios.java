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
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author ccmartinez
 */
@Entity
@Table(name = "v_solicitudes_envios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VSolicitudesEnvios.findAll", query = "SELECT v FROM VSolicitudesEnvios v"),
    @NamedQuery(name = "VSolicitudesEnvios.findByTipoSolicitud", query = "SELECT v FROM VSolicitudesEnvios v WHERE v.tipoSolicitud = :tipoSolicitud"),
    @NamedQuery(name = "VSolicitudesEnvios.findByNombre", query = "SELECT v FROM VSolicitudesEnvios v WHERE v.nombre = :nombre"),
    @NamedQuery(name = "VSolicitudesEnvios.findByMes", query = "SELECT v FROM VSolicitudesEnvios v WHERE v.mes = :mes"),
    @NamedQuery(name = "VSolicitudesEnvios.findByEnvios", query = "SELECT v FROM VSolicitudesEnvios v WHERE v.envios = :envios"),
    @NamedQuery(name = "VSolicitudesEnvios.findByTipo", query = "SELECT v FROM VSolicitudesEnvios v WHERE v.tipo = :tipo")})
public class VSolicitudesEnvios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo_solicitud")
    private int tipoSolicitud;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 12)
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "mes")
    private Integer mes;
    @Basic(optional = false)
    @NotNull
    @Column(name = "envios")
    private long envios;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 6)
    @Column(name = "tipo")
    private String tipo;

    public VSolicitudesEnvios() {
    }

    public int getTipoSolicitud() {
        return tipoSolicitud;
    }

    public void setTipoSolicitud(int tipoSolicitud) {
        this.tipoSolicitud = tipoSolicitud;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
    }

    public long getEnvios() {
        return envios;
    }

    public void setEnvios(long envios) {
        this.envios = envios;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
}
