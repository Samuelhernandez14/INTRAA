package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import java.util.Date;
import java.util.List;

public class Tarea extends Auditoria {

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
    private Proyecto proyecto;
    private int tipo;
    private int estado;
    private String nombre;
    private String descripcion;
    private int recurrencia;
    private int priorizacion;
    private int maeEstado;
    private Date fechaInicio;
    private Date fechaFin;
    private Date fechaInicioReal;
    private Date fechaFinReal;
    private int avance;
    private List<Actividad> listaActividades;
    private List<Adjunto> listaAdjuntos;
    private Persona persona;
    private Agrupador agrupador;
    private Agrupador agrupadorHijo;
    private Persona personaCrea;
    private Area area;
    private int recurrenciaDuracionTarea;
    //Solicitudes
    private Solicitud solicitud;
    private String solicitudId;

    public Tarea() {
    }

    public Tarea(Integer id) {
        this.id = id;
    }

    public Tarea(Integer id, String nombre, String descripcion) {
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

    public Proyecto getProyecto() {
        return proyecto;
    }

    public void setProyecto(Proyecto proyecto) {
        this.proyecto = proyecto;
    }

    public String getTipoStr() {
        String str;
        switch (tipo) {
            case TIPO_PROYECTO:
                str = "Proyecto";
                break;
            case TIPO_RESUMEN:
                str = "Resumen";
                break;
            case TIPO_TAREA:
                str = "Tarea";
                break;
            case TIPO_HITO:
                str = "Hito";
                break;
            default:
                str = " -- ";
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
                return "Finalizada";
            case ESTADO_SUSPENDIDO:
                return "Suspendida";
            case ESTADO_CANCELADO:
                return "Cancelada";
            default:
                return "";
        }
    }

    public void setEstado(int estado) {
        this.estado = estado;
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

    public int getRecurrencia() {
        return recurrencia;
    }

    public String getRecurrenciaStr() {
        switch (recurrencia) {
            case RECURRENCIA_NO_RECURRENTE:
                return "No Recurrente";
            case RECURRENCIA_UNICO:
                return "Unica";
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
                return "";
        }
    }

    public void setRecurrencia(int recurrencia) {
        this.recurrencia = recurrencia;
    }

    public int getPriorizacion() {
        return priorizacion;
    }

    public void setPriorizacion(int priorizacion) {
        this.priorizacion = priorizacion;
    }

    public int getMaeEstado() {
        return maeEstado;
    }

    public void setMaeEstado(int maeEstado) {
        this.maeEstado = maeEstado;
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

    public List<Actividad> getListaActividades() {
        return listaActividades;
    }

    public void setListaActividades(List<Actividad> listaActividades) {
        this.listaActividades = listaActividades;
    }

    public List<Adjunto> getListaAdjuntos() {
        return listaAdjuntos;
    }

    public void setListaAdjuntos(List<Adjunto> listaAdjuntos) {
        this.listaAdjuntos = listaAdjuntos;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public Agrupador getAgrupadorHijo() {
        if (agrupadorHijo == null) {
            agrupadorHijo = new Agrupador();
        }
        return agrupadorHijo;
    }

    public void setAgrupadorHijo(Agrupador agrupadorHijo) {
        this.agrupadorHijo = agrupadorHijo;
    }

    public Agrupador getAgrupador() {
        if (agrupador == null) {
            agrupador = new Agrupador();
        }
        return agrupador;
    }

    public void setAgrupador(Agrupador agrupador) {
        this.agrupador = agrupador;
    }

    @Override
    public String toString() {
        return "Tarea{" + "id=" + id + ", proyecto=" + proyecto + ", tipo=" + tipo + ", estado=" + estado + ", nombre=" + nombre + ", descripcion=" + descripcion + ", recurrencia=" + recurrencia + ", priorizacion=" + priorizacion + ", maeEstado=" + maeEstado + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", fechaInicioReal=" + fechaInicioReal + ", fechaFinReal=" + fechaFinReal + ", avance=" + avance + ", listaActividades=" + listaActividades + ", listaAdjuntos=" + listaAdjuntos + ", persona=" + persona + ", agrupador=" + agrupador + ", agrupadorHijo=" + agrupadorHijo + '}';
    }

    public Persona getPersonaCrea() {
        return personaCrea;
    }

    public void setPersonaCrea(Persona personaCrea) {
        this.personaCrea = personaCrea;
    }

    public Area getArea() {
        return area;
    }

    public void setArea(Area area) {
        this.area = area;
    }

    public int getRecurrenciaDuracionTarea() {
        return recurrenciaDuracionTarea;
    }

    public void setRecurrenciaDuracionTarea(int recurrenciaDuracionTarea) {
        this.recurrenciaDuracionTarea = recurrenciaDuracionTarea;
    }

    public Solicitud getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(Solicitud solicitud) {
        this.solicitud = solicitud;
    }

    public String getSolicitudId() {
        return solicitudId;
    }

    public void setSolicitudId(String solicitudId) {
        this.solicitudId = solicitudId;
    }

    public String getProyectoCorto() {
        String proyectoCorto = "";
        if (getProyecto() != null) {
            proyectoCorto = getProyecto().getNombre();
            if (getProyecto().getNombre().length() >= LONGITUD_CAMPO_CORTO) {
                return proyectoCorto.substring(0, LONGITUD_CAMPO_CORTO) + "...";
            }
        }
        return proyectoCorto;
    }

    public String getNombreCorto() {
        String nombreCorto = "";
        if (getNombre() != null) {
            nombreCorto = getNombre();
            if (getNombre().length() >= LONGITUD_CAMPO_CORTO) {
                return nombreCorto.substring(0, LONGITUD_CAMPO_CORTO) + "...";
            }
        }
        return nombreCorto;
    }

}
