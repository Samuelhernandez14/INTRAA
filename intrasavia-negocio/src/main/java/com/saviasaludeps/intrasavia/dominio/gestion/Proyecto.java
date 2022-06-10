/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.administracion.GnEmpresa;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import java.util.Date;
import java.util.List;

public class Proyecto extends Auditoria {

    public static final int ESTADO_PENDIENTE = 0;
    public static final int ESTADO_EN_PROCESO = 1;
    public static final int ESTADO_SUSPENDIDO = 2;
    public static final int ESTADO_FINALIZADO = 3;
    public static final int ESTADO_CANCELADO = 4;

    private Integer id;
    private GnEmpresa empresa;
    private Contrato contrato;
    private Area area;
    private Persona persona;
    private Persona personaCrea;
    private Proveedor proveedor;
    private boolean tipoGenerico;
    private String nombre;
    private String descripcion;
    private Date fechaInicio;
    private Date fechaFin;
    private Date fechaInicioReal;
    private Date fechaFinReal;
    private int avance;
    private double costo;
    private int estado;
    private List<Tarea> listaTareas;
    private List<Agrupador> listaAgrupadores;

    public Proyecto() {
    }

    public Proyecto(Integer id) {
        this.id = id;
    }

    public Proyecto(Integer id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public GnEmpresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(GnEmpresa empresa) {
        this.empresa = empresa;
    }

    public Contrato getContrato() {
        return contrato;
    }

    public void setContrato(Contrato contrato) {
        this.contrato = contrato;
    }

    public Area getArea() {
        return area;
    }

    public void setArea(Area area) {
        this.area = area;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public boolean isTipoGenerico() {
        return tipoGenerico;
    }
    
    public String getTipoGenericoStr() {
        return (tipoGenerico)?"SI":"NO";
    }


    public void setTipoGenerico(boolean tipoGenerico) {
        this.tipoGenerico = tipoGenerico;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Date getFechaInicioReal() {
        return fechaInicioReal;
    }

    public void setFechaInicioReal(Date fechaInicioReal) {
        this.fechaInicioReal = fechaInicioReal;
    }

    public Date getFechaFinReal() {
        return fechaFinReal;
    }

    public void setFechaFinReal(Date fechaFinReal) {
        this.fechaFinReal = fechaFinReal;
    }

    public int getAvance() {
        return avance;
    }

    public void setAvance(int avance) {
        this.avance = avance;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public int getEstado() {
        return estado;
    }

    public String getEstadoStr() {
        switch (estado) {
            case ESTADO_PENDIENTE:
                return "Pendiente";
            case ESTADO_EN_PROCESO:
                return "En Proceso";
            case ESTADO_FINALIZADO:
                return "Finalizado";
            case ESTADO_SUSPENDIDO:
                return "Suspendido";
            case ESTADO_CANCELADO:
                return "Cancelado";
            default:
                return "N/A";
        }
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public List<Tarea> getListaTareas() {
        return listaTareas;
    }

    public void setListaTareas(List<Tarea> listaTareas) {
        this.listaTareas = listaTareas;
    }

    public List<Agrupador> getListaAgrupadores() {
        return listaAgrupadores;
    }

    public void setListaAgrupadores(List<Agrupador> listaAgrupadores) {
        this.listaAgrupadores = listaAgrupadores;
    }

    public Persona getPersonaCrea() {
        return personaCrea;
    }

    public void setPersonaCrea(Persona personaCrea) {
        this.personaCrea = personaCrea;
    }
    
    

}
