/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.reporteador;

import com.saviasaludeps.intrasavia.dominio.administracion.Empresa;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.registro.Zona;
import java.util.Date;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public class Informe extends Auditoria{
    
    public static final int ESTADO_SIN_PROBAR = 0;
    public static final int ESTADO_EXITOSO = 1;
    public static final int ESTADO_ERROR = 2;
    
    public static final int TIPO_GENERADO = 0;
    public static final int TIPO_PROGRAMADO = 1;
    public static final int TIPO_PERIODICO = 2;
    
    private Integer id;
    private Empresa empresa;
    private String nombre;
    private String descripcion;
    private boolean activo;
    private BaseDatos baseDatos;
    private int tipo = TIPO_GENERADO;
    private boolean grafico;
    private Date fechaHoraProgramado;
    private String diasPeriodicidad;
    private Date horasPeriodicidad;
    private String tablas;
    private int estado = ESTADO_SIN_PROBAR;
    private List<Zona> listaZonas;
    private List<Campo> listaCampos;
    
    public Informe() {
    }

    public Informe(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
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

    public boolean isActivo() {
        return activo;
    }
    
    public String getActivoStr() {
        return (activo)?"SI":"NO";
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public BaseDatos getBaseDatos() {
        return baseDatos;
    }

    public void setBaseDatos(BaseDatos baseDatos) {
        this.baseDatos = baseDatos;
    }

    public String getTipoStr() {
        String str = "";
        switch(tipo){
            case TIPO_GENERADO:
                str = "Generado";
                break;
            case TIPO_PERIODICO:
                str = "Periodico";
                break;
            case TIPO_PROGRAMADO:
                str = "Programado";
                break;
        }
        return str;
    }
    
    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }
    
    public boolean isTipoGenerado(){
        return tipo == TIPO_GENERADO;
    }
    
    public boolean isTipoProgramado(){
        return tipo == TIPO_PROGRAMADO;
    }
    
    public boolean isTipoPeriodico(){
        return tipo == TIPO_PERIODICO;
    }

    public boolean isGrafico() {
        return grafico;
    }

    public void setGrafico(boolean grafico) {
        this.grafico = grafico;
    }
    
    public String getGraficoStr() {
        return (grafico)?"SI":"NO";
    }

    public Date getFechaHoraProgramado() {
        return fechaHoraProgramado;
    }

    public void setFechaHoraProgramado(Date fechaHoraProgramado) {
        this.fechaHoraProgramado = fechaHoraProgramado;
    }

    public String getDiasPeriodicidad() {
        return diasPeriodicidad;
    }

    public void setDiasPeriodicidad(String diasPeriodicidad) {
        this.diasPeriodicidad = diasPeriodicidad;
    }

    public String[] getDiasPeriodicidadArreglo() {
        return interpretarDiasSemana(diasPeriodicidad);
    }

    public void setDiasPeriodicidadArreglo(String[] diasPeriodicidadArreglo) {
        this.diasPeriodicidad = interpretarDiasSemana(diasPeriodicidadArreglo);
    }

    public Date getHorasPeriodicidad() {
        return horasPeriodicidad;
    }

    public void setHorasPeriodicidad(Date horasPeriodicidad) {
        this.horasPeriodicidad = horasPeriodicidad;
    }

    public String getTablas() {
        return tablas;
    }

    public void setTablas(String tablas) {
        this.tablas = tablas;
    }

    public int getEstado() {
        return estado;
    }

    public String getEstadoStr() {
        String str = "";
        switch(estado){
            case ESTADO_SIN_PROBAR:
                str = "Sin Probar";
                break;
            case ESTADO_EXITOSO:
                str = "Exitoso";
                break;
            case ESTADO_ERROR:
                str = "Error";
                break;
        }
        return str;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public List<Zona> getListaZonas() {
        return listaZonas;
    }

    public void setListaZonas(List<Zona> listaZonas) {
        this.listaZonas = listaZonas;
    }

    public List<Campo> getListaCampos() {
        return listaCampos;
    }

    public void setListaCampos(List<Campo> listaCampos) {
        this.listaCampos = listaCampos;
    }
    
    public void addCampo(Campo campo) {
        this.listaCampos.add(campo);
    }
    
    private static String interpretarDiasSemana(String[] dias) {
        String str = "0000000";
        if (dias != null) {
            for (String dia : dias) {
                switch (dia) {
                    case "L":
                        str = "1" + str.substring(1, 7);
                        break;
                    case "M":
                        str = str.substring(0, 1) + "1" + str.substring(2, 7);
                        break;
                    case "W":
                        str = str.substring(0, 2) + "1" + str.substring(3, 7);
                        break;
                    case "J":
                        str = str.substring(0, 3) + "1" + str.substring(4, 7);
                        break;
                    case "V":
                        str = str.substring(0, 4) + "1" + str.substring(5, 7);
                        break;
                    case "S":
                        str = str.substring(0, 5) + "1" + str.substring(6, 7);
                        break;
                    case "D":
                        str = str.substring(0, 6) + "1";
                        break;
                }
            }
        }
        return str;
    }
    
    private static String[] interpretarDiasSemana(String dias) {
        String[] str = {"0","0","0","0","0","0","0"};
        if (dias != null) {
            if(dias.charAt(0)=='1'){
                str[0]="L";
            }
            if(dias.charAt(1)=='1'){
                str[1]="M";
            }
            if(dias.charAt(2)=='1'){
                str[2]="W";
            }
            if(dias.charAt(3)=='1'){
                str[3]="J";
            }
            if(dias.charAt(4)=='1'){
                str[4]="V";
            }
            if(dias.charAt(5)=='1'){
                str[5]="S";
            }
            if(dias.charAt(6)=='1'){
                str[6]="D";
            }
        }
        return str;
    }

    @Override
    public String toString() {
        return "Informe{" + "id=" + id + ", empresa=" + empresa + ", nombre=" + nombre + ", descripcion=" + descripcion + ", activo=" + activo + ", baseDatos=" + baseDatos + ", tipo=" + tipo + ", grafico=" + grafico + ", fechaHoraProgramado=" + fechaHoraProgramado + ", diasPeriodicidad=" + diasPeriodicidad + ", horasPeriodicidad=" + horasPeriodicidad + ", tablas=" + tablas + ", estado=" + estado + ", listaZonas=" + listaZonas + ", listaCampos=" + listaCampos + '}';
    }
    
}
