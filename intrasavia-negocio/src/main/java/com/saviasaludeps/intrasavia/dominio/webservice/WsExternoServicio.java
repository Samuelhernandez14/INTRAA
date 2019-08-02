/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.webservice;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import java.io.Serializable;
import java.util.List;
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
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author Fabian Coronel
 */
public class WsExternoServicio extends Auditoria{
    
    public static final int TIPO_WEB_SERVICES = 0;
    public static final int TIPO_BASE_DATOS = 1;

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String nombre;
    private int tipo;
    private List<WsServicio> wsServiciosList;
    private List<WsServicio> wsServiciosList1;
    private BaseDatos basesDatos;
    private WsExternoUsuario wsExternoUsuario;

    public WsExternoServicio() {
    }

    public WsExternoServicio(Integer id, String nombre, int tipo, BaseDatos basesDatos) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.basesDatos = basesDatos;
    }

    public WsExternoServicio(Integer id, String nombre, int tipo, BaseDatos basesDatos, WsExternoUsuario wsExternoUsuario) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.basesDatos = basesDatos;
        this.wsExternoUsuario = wsExternoUsuario;
    }
    
    

    public WsExternoServicio(Integer id) {
        this.id = id;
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

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public List<WsServicio> getWsServiciosList() {
        return wsServiciosList;
    }

    public void setWsServiciosList(List<WsServicio> wsServiciosList) {
        this.wsServiciosList = wsServiciosList;
    }

    public List<WsServicio> getWsServiciosList1() {
        return wsServiciosList1;
    }

    public void setWsServiciosList1(List<WsServicio> wsServiciosList1) {
        this.wsServiciosList1 = wsServiciosList1;
    }

    public BaseDatos getBasesDatos() {
        return basesDatos;
    }

    public void setBasesDatos(BaseDatos basesDatos) {
        this.basesDatos = basesDatos;
    }

    public WsExternoUsuario getWsExternoUsuario() {
        return wsExternoUsuario;
    }

    public void setWsExternoUsuarios(WsExternoUsuario wsExternoUsuario) {
        this.wsExternoUsuario = wsExternoUsuario;
    }

    @Override
    public String toString() {
        return "WsExternoServicio{" + "id=" + id + ", nombre=" + nombre + ", tipo=" + tipo + ", wsServiciosList=" + wsServiciosList + ", wsServiciosList1=" + wsServiciosList1 + ", basesDatos=" + basesDatos + ", wsExternoUsuario=" + wsExternoUsuario + '}';
    }

    
    
}
