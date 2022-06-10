/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.contrato;

import com.saviasaludeps.intrasavia.dominio.administracion.GnEmpresa;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.gestion.ContratoObligacion;
import com.saviasaludeps.intrasavia.dominio.gestion.ContratoPago;
import com.saviasaludeps.intrasavia.dominio.gestion.ContratoSupervision;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import java.util.Date;
import java.util.List;

public class Contrato extends Auditoria {

    public static final int ESTADO_REGISTRADO = 0;
    public static final int ESTADO_EJECUCION = 1;
    public static final int ESTADO_SUSPENDIDO = 2;
    public static final int ESTADO_CIERRE = 3;
    public static final int ESTADO_FINALIZADO = 4;

    private Integer id;
    private GnEmpresa empresa;
    private Persona persona;
    private Proveedor proveedor;
    private String numero;
    private String tipoContrato;
    private String objeto;
    private Date fechaInicio;
    private Date fechaFin;
    private double valorTotal;
    private String descripcion;
    private int estado;
    private List<ContratoObligacion> listaContratoObligaciones;
    private List<ContratoSupervision> listaContratoSeguimientos;
    private List<ContratoPago> listaContratoPagos;

    public Contrato() {
    }

    public Contrato(Integer id) {
        this.id = id;
    }

    public Contrato(Integer id, String numero, String tipoContrato) {
        this.id = id;
        this.numero = numero;
        this.tipoContrato = tipoContrato;
    }

    public Contrato(Integer id, Proveedor proveedor, String numero, String tipoContrato) {
        this.id = id;
        this.proveedor = proveedor;
        this.numero = numero;
        this.tipoContrato = tipoContrato;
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

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public String getTipoContratoCorto() {
        if (tipoContrato != null) {
            return (tipoContrato.length() <= 20) ? tipoContrato : tipoContrato.substring(0, 20) + "...";
        } else {
            return "";
        }
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public String getObjeto() {
        return objeto;
    }

    public void setObjeto(String objeto) {
        this.objeto = objeto;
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

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getEstado() {
        return estado;
    }

    public String getEstadoStr() {
        switch (estado) {
            case ESTADO_REGISTRADO:
                return "Registrado";
            case ESTADO_EJECUCION:
                return "En Ejecucion";
            case ESTADO_SUSPENDIDO:
                return "Suspendido";
            case ESTADO_CIERRE:
                return "En Cierre";
            case ESTADO_FINALIZADO:
                return "Finalizado";
            default:
                return "";
        }
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public List<ContratoObligacion> getListaContratoObligaciones() {
        return listaContratoObligaciones;
    }

    public void setListaContratoObligaciones(List<ContratoObligacion> listaContratoObligaciones) {
        this.listaContratoObligaciones = listaContratoObligaciones;
    }

    public List<ContratoSupervision> getListaContratoSeguimientos() {
        return listaContratoSeguimientos;
    }

    public void setListaContratoSeguimientos(List<ContratoSupervision> listaContratoSeguimientos) {
        this.listaContratoSeguimientos = listaContratoSeguimientos;
    }

    public List<ContratoPago> getListaContratoPagos() {
        return listaContratoPagos;
    }

    public void setListaContratoPagos(List<ContratoPago> listaContratoPagos) {
        this.listaContratoPagos = listaContratoPagos;
    }

    @Override
    public String toString() {
        return "Contrato{" + "id=" + id + ", empresa=" + empresa + ", persona=" + persona + ", proveedor=" + proveedor + ", numero=" + numero + ", tipoContrato=" + tipoContrato + ", objeto=" + objeto + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", valorTotal=" + valorTotal + ", descripcion=" + descripcion + ", estado=" + getEstadoStr() + ", listaContratoObligaciones=" + listaContratoObligaciones + ", listaContratoSeguimientos=" + listaContratoSeguimientos + ", listaContratoPagos=" + listaContratoPagos + '}';
    }

}
