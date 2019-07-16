/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.reporteador;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

/**
 *
 * @author rpalacic
 */
public class Campo extends Auditoria {

    public final static int TIPO_DATO_CADENA = 1;
    public final static int TIPO_DATO_ENTERO = 2;
    public final static int TIPO_DATO_DECIMAL = 3;
    public final static int TIPO_DATO_BOOLEANO = 4;
    public final static int TIPO_DATO_FECHA = 5;
    public final static int TIPO_DATO_HORA = 6;
    public final static int TIPO_DATO_FECHA_HORA = 7;

    public final static int OPERACION_NINGUNO = 0;
    public final static int OPERACION_DATO = 1;
    public final static int OPERACION_FILTRO = 2;
    public final static int OPERACION_AMBOS = 3;
    
    public final static int ORDEN_NINGUNO = 0;
    public final static int ORDEN_ASCENDENTE = 1;
    public final static int ORDEN_DESCENDENTE = 2;

    private Integer id;
    private Informe informe;
    private int operacion;
    private String nombre;
    private String visual;
    private int tipoDato;
    private int orden;
    private boolean activo;
    private boolean cambio = false;

    public Campo() {
    }

    public Campo(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Informe getInforme() {
        return informe;
    }

    public void setInforme(Informe informe) {
        this.informe = informe;
    }

    public int getOperacion() {
        return operacion;
    }

    public String getOperacionStr() {
        switch (operacion) {
            case OPERACION_NINGUNO:
                return "NINGUNO";
            case OPERACION_DATO:
                return "DATO";
            case OPERACION_FILTRO:
                return "FILTRO";
            case OPERACION_AMBOS:
                return "AMBOS";
            default:
                return "";
        }
    }

    public void setOperacion(int operacion) {
        this.operacion = operacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getVisual() {
        return visual;
    }

    public void setVisual(String visual) {
        this.visual = visual;
    }

    public int getTipoDato() {
        return tipoDato;
    }

    public String getTipoDatoStr() {
        String str = "";
        switch (tipoDato) {
            case TIPO_DATO_CADENA:
                str = "Cadena";
                break;
            case TIPO_DATO_ENTERO:
                str = "Entero";
                break;
            case TIPO_DATO_DECIMAL:
                str = "Decimal";
                break;
            case TIPO_DATO_BOOLEANO:
                str = "Booleano";
                break;
            case TIPO_DATO_FECHA:
                str = "Fecha";
                break;
            case TIPO_DATO_HORA:
                str = "Hora";
                break;
            case TIPO_DATO_FECHA_HORA:
                str = "Fecha Hora";
                break;
        }
        return str;
    }

    public void setTipoDato(int tipoDato) {
        this.tipoDato = tipoDato;
    }

    public int getOrden() {
        return orden;
    }

    public String getOrdenStr() {
        switch (orden) {
            case ORDEN_NINGUNO:
                return "N/A";
            case ORDEN_ASCENDENTE:
                return "ASC";
            case ORDEN_DESCENDENTE:
                return "DESC";
            default:
                return "";
        }
    }

    public void setOrden(int orden) {
        this.orden = orden;
    }

    public boolean isActivo() {
        return activo;
    }

    public String getActivoStr() {
        return (activo) ? "SI" : "NO";
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public boolean isCambio() {
        return cambio;
    }

    public void setCambio(boolean cambio) {
        this.cambio = cambio;
    }

    @Override
    public String toString() {
        return "Campo{" + "id=" + id + ", informe=" + informe + ", operacion=" + operacion + ", nombre=" + nombre + ", visual=" + visual + ", tipoDato=" + getTipoDatoStr() + ", orden=" + orden + ", activo=" + activo + '}';
    }

}
