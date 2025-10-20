/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.dominio.dailys;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author AYPUERTA03-0347
 */
public class DailyTarea extends Auditoria implements Serializable {

    public static final int TIPO_PROYECTO = 0;
    public static final int TIPO_RESUMEN = 1;
    public static final int TIPO_TAREA = 2;
    public static final int TIPO_HITO = 3;

    public static final int RECURRENCIA_NO_RECURRENTE = 0;
    public static final int RECURRENCIA_UNICO = 1;
    public static final int RECURRENCIA_DIARIO = 2;
    public static final int RECURRENCIA_SEMANAL = 3;
    public static final int RECURRENCIA_QUINCENAL = 4;
    public static final int RECURRENCIA_MENSUAL = 5;
    public static final int RECURRENCIA_BIMENSUAL = 6;
    public static final int RECURRENCIA_TRIMESTRAL = 7;
    public static final int RECURRENCIA_SEMESTRAL = 8;
    public static final int RECURRENCIA_ANUAL = 9;

    public static final int ESTADO_PENDIENTE = 0;
    public static final int ESTADO_EN_PROCESO = 1;
    public static final int ESTADO_SUSPENDIDO = 2;
    public static final int ESTADO_FINALIZADO = 3;
    public static final int ESTADO_CANCELADO = 4;

    public static final int LONGITUD_CAMPO_CORTO = 20;
    private Integer id;
    private Persona persona;
    private Persona personaCrea;
    private Integer estado;
    private String nombre;
    private Integer recurrencia;
    private Integer recurrenciaDuracion;
    private String descripcion;
    private Date fechaInicio;
    private Date fechaFin;
    private Date fechaInicioReal;
    private Date fechaFinReal;
    private Integer avance;
    private Integer priorizacion;
    private int maeEstado;

    public DailyTarea() {
    }

    public DailyTarea(Integer id, Persona persona, Persona personaCrea, Integer estado, String nombre, Integer recurrencia, Integer recurrenciaDuracion, String descripcion, Date fechaInicio, Date fechaFin, Date fechaInicioReal, Date fechaFinReal, Integer avance, Integer priorizacion) {
        this.id = id;
        this.persona = persona;
        this.personaCrea = personaCrea;
        this.estado = estado;
        this.nombre = nombre;
        this.recurrencia = recurrencia;
        this.recurrenciaDuracion = recurrenciaDuracion;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.fechaInicioReal = fechaInicioReal;
        this.fechaFinReal = fechaFinReal;
        this.avance = avance;
        this.priorizacion = priorizacion;
    }

    public static String getEstadoString(Integer estado) {
        if (estado == null) {
            return "Sin estado";
        }

        switch (estado) {
            case ESTADO_PENDIENTE:
                return "Pendiente";
            case ESTADO_EN_PROCESO:
                return "En proceso";
            case ESTADO_SUSPENDIDO:
                return "Suspendido";
            case ESTADO_FINALIZADO:
                return "Finalizado";
            case ESTADO_CANCELADO:
                return "Anulado";
            default:
                return "Desconocido";
        }
    }

    public String getEstadoString() {
        return getEstadoString(this.estado);
    }

    public static String getRecurrenciaString(Integer recurrencia) {
        if (recurrencia == null) {
            return "Sin recurrencia";

        }

        switch (recurrencia) {
            case RECURRENCIA_NO_RECURRENTE:
                return "No recurrente";
            case RECURRENCIA_UNICO:
                return "Única";
            case RECURRENCIA_DIARIO:
                return "Diaria";
            case RECURRENCIA_SEMANAL:
                return "Semanal";
            case RECURRENCIA_QUINCENAL:
                return "Quincenal";
            case RECURRENCIA_MENSUAL:
                return "Mensual";
            case RECURRENCIA_BIMENSUAL:
                return "Bimensual";
            case RECURRENCIA_TRIMESTRAL:
                return "Trimestral";
            case RECURRENCIA_SEMESTRAL:
                return "Semestral";
            case RECURRENCIA_ANUAL:
                return "Anual";
            default:
                return "desconocido";
        }
    }

    public String getRecurrenciaString() {
        return getRecurrenciaString(this.recurrencia);

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public Persona getPersonaCrea() {
        return personaCrea;
    }

    public void setPersonaCrea(Persona personaCrea) {
        this.personaCrea = personaCrea;
    }

    public Integer getEstado() {
        return estado;
    }

    public void setEstado(Integer estado) {
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getRecurrencia() {
        return recurrencia;
    }

    public void setRecurrencia(Integer recurrencia) {
        this.recurrencia = recurrencia;
    }

    public Integer getRecurrenciaDuracion() {
        return recurrenciaDuracion;
    }

    public void setRecurrenciaDuracion(Integer recurrenciaDuracion) {
        this.recurrenciaDuracion = recurrenciaDuracion;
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

    public Integer getAvance() {
        return avance;
    }

    public void setAvance(Integer avance) {
        this.avance = avance;
    }

    public Integer getPriorizacion() {
        return priorizacion;
    }

    public void setPriorizacion(Integer priorizacion) {
        this.priorizacion = priorizacion;
    }

    public static int getTIPO_PROYECTO() {
        return TIPO_PROYECTO;
    }

    public static int getTIPO_RESUMEN() {
        return TIPO_RESUMEN;
    }

    public static int getTIPO_TAREA() {
        return TIPO_TAREA;
    }

    public static int getTIPO_HITO() {
        return TIPO_HITO;
    }

    public static int getRECURRENCIA_NO_RECURRENTE() {
        return RECURRENCIA_NO_RECURRENTE;
    }

    public static int getRECURRENCIA_UNICO() {
        return RECURRENCIA_UNICO;
    }

    public static int getRECURRENCIA_DIARIO() {
        return RECURRENCIA_DIARIO;
    }

    public static int getRECURRENCIA_SEMANAL() {
        return RECURRENCIA_SEMANAL;
    }

    public static int getRECURRENCIA_QUINCENAL() {
        return RECURRENCIA_QUINCENAL;
    }

    public static int getRECURRENCIA_MENSUAL() {
        return RECURRENCIA_MENSUAL;
    }

    public static int getRECURRENCIA_BIMENSUAL() {
        return RECURRENCIA_BIMENSUAL;
    }

    public static int getRECURRENCIA_TRIMESTRAL() {
        return RECURRENCIA_TRIMESTRAL;
    }

    public static int getRECURRENCIA_SEMESTRAL() {
        return RECURRENCIA_SEMESTRAL;
    }

    public static int getRECURRENCIA_ANUAL() {
        return RECURRENCIA_ANUAL;
    }

    public static int getESTADO_PENDIENTE() {
        return ESTADO_PENDIENTE;
    }

    public static int getESTADO_EN_PROCESO() {
        return ESTADO_EN_PROCESO;
    }

    public static int getESTADO_SUSPENDIDO() {
        return ESTADO_SUSPENDIDO;
    }

    public static int getESTADO_FINALIZADO() {
        return ESTADO_FINALIZADO;
    }

    public static int getESTADO_CANCELADO() {
        return ESTADO_CANCELADO;
    }

    public static int getLONGITUD_CAMPO_CORTO() {
        return LONGITUD_CAMPO_CORTO;
    }

    public int getMaeEstado() {
        return maeEstado;
    }

    public void setMaeEstado(int maeEstado) {
        this.maeEstado = maeEstado;
    }

    @Override
    public String toString() {
        return "DailyTarea{" + "id=" + id + ", persona=" + persona + ", personaCrea=" + personaCrea + ", estado=" + estado + ", nombre=" + nombre + ", recurrencia=" + recurrencia + ", recurrenciaDuracion=" + recurrenciaDuracion + ", descripcion=" + descripcion + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", fechaInicioReal=" + fechaInicioReal + ", fechaFinReal=" + fechaFinReal + ", avance=" + avance + ", priorizacion=" + priorizacion + '}';
    }

}
