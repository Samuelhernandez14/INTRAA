package com.saviasaludeps.intrasavia.dominio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

public class AsegTabulacionEncuesta extends Auditoria {

    private Integer id;
    private String primerApellido;
    private String segundoApellido;
    private String primerNombre;
    private String segundoNombre;
    private Date fechaNacimiento;
    private int ubicacionesId;
    private boolean respuesta;
    private String observacion;
    private AsegAfiliado asegAfiliado;
    private AsegEncuestaPregunta encuestaPregunta;

    public AsegTabulacionEncuesta() {
    }

    public AsegTabulacionEncuesta(Integer id) {
        this.id = id;
    }

    public AsegTabulacionEncuesta(Integer id, String primerApellido, String primerNombre, Date fechaNacimiento, int ubicacionesId, boolean respuesta) {
        this.id = id;
        this.primerApellido = primerApellido;
        this.primerNombre = primerNombre;
        this.fechaNacimiento = fechaNacimiento;
        this.ubicacionesId = ubicacionesId;
        this.respuesta = respuesta;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public int getUbicacionesId() {
        return ubicacionesId;
    }

    public void setUbicacionesId(int ubicacionesId) {
        this.ubicacionesId = ubicacionesId;
    }

    public boolean isRespuesta() {
        return respuesta;
    }

    public void setRespuesta(boolean respuesta) {
        this.respuesta = respuesta;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public AsegAfiliado getAsegAfiliado() {
        return asegAfiliado;
    }

    public void setAsegAfiliado(AsegAfiliado asegAfiliado) {
        this.asegAfiliado = asegAfiliado;
    }

    public AsegEncuestaPregunta getEncuestaPregunta() {
        return encuestaPregunta;
    }

    public void setEncuestaPregunta(AsegEncuestaPregunta encuestaPregunta) {
        this.encuestaPregunta = encuestaPregunta;
    }

    @Override
    public String toString() {
        return "AsegTabulacionEncuesta{" + "id=" + id + ", primerApellido=" + primerApellido + ", segundoApellido=" + segundoApellido + ", primerNombre=" + primerNombre + ", segundoNombre=" + segundoNombre + ", fechaNacimiento=" + fechaNacimiento + ", ubicacionesId=" + ubicacionesId + ", respuesta=" + respuesta + ", observacion=" + observacion + ", asegAfiliado=" + asegAfiliado + ", encuestaPregunta=" + encuestaPregunta + '}';
    }
    
}
