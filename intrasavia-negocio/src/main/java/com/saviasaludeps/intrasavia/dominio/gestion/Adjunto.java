
package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.InputStream;
import java.text.SimpleDateFormat;

/**
 *
 * @author rpalacios
 */
public class Adjunto extends Auditoria{
    
    public static final int TIPO_CREACION = 0;
    public static final int TIPO_GESTION = 2;

    public Adjunto() {
    }

    public Adjunto(Integer id) {
        this.id = id;
    }

    public Adjunto(int tipo, String nombre, String ruta, InputStream inputStream) {
        this.tipo = tipo;
        this.nombre = nombre;
        this.ruta = ruta;
        this.inputStream = inputStream;
    }

    private Integer id;
    private Integer idInsertar;
    private Tarea tarea;
    private int tipo;
    private String nombre;
    private String ruta;
    private String archivo;
    private transient InputStream inputStream;
    private Boolean guardado;
    private String rutaArchivoGuardado;
    
    public String getGenerarArchivo() {
       SimpleDateFormat df = new SimpleDateFormat("YYYYMMddHHmmss");
       int indiceExtension = getNombre().lastIndexOf(".");
       String ext = getNombre().substring(indiceExtension, getNombre().length());
       archivo = "mantenimiento_" + getTarea().getId() + "_" + getTipo() + "_" + getIdInsertar() + "_" + df.format(getFechaHoraCrea()) + ext;
       return archivo;
   }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdInsertar() {
        return idInsertar;
    }

    public void setIdInsertar(Integer idInsertar) {
        this.idInsertar = idInsertar;
    }

    public Tarea getTarea() {
        return tarea;
    }

    public void setTarea(Tarea tarea) {
        this.tarea = tarea;
    }

    public int getTipo() {
        return tipo;
    }
    
    public String getTipoStr() {
        switch (tipo) {
            case TIPO_CREACION:
                return "Creación";
            case TIPO_GESTION:
                return "Gestión";
            default:
                return "";
        }
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public InputStream getInputStream() {
        return inputStream;
    }

    public void setInputStream(InputStream inputStream) {
        this.inputStream = inputStream;
    }

    public Boolean getGuardado() {
        return guardado;
    }

    public void setGuardado(Boolean guardado) {
        this.guardado = guardado;
    }

    public String getRutaArchivoGuardado() {
        return rutaArchivoGuardado;
    }

    public void setRutaArchivoGuardado(String rutaArchivoGuardado) {
        this.rutaArchivoGuardado = rutaArchivoGuardado;
    }
    
    @Override
    public String toString() {
        return "Adjunto{" + "id=" + id + ", tarea=" + tarea + ", tipo=" + tipo + ", nombre=" + nombre + ", ruta=" + ruta + ", archivo=" + archivo + '}';
    }
    
}
