/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.solicitud;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class GsSolicitud implements Serializable {

    public static final int TIPO_SOLICITUD_AFILIACION = 1;
    public static final int TIPO_SOLICITUD_DESAFILIACION = 2;
    public static final int TIPO_SOLICITUD_MOVILIDAD = 3;
    public static final int TIPO_SOLICITUD_PORTABILIDAD = 4;
    public static final int TIPO_SOLICITUD_AUTORIZACION = 5;
    public static final int TIPO_SOLICITUD_MIPRES = 6;
    
    public static final int ESTADO_REGISTRADO = 0;
    public static final int ESTADO_GESTION = 1;
    public static final int ESTADO_RESUELTO = 2;
    public static final int ESTADO_RECHAZADO = 3;
    
    public static final int TIPO_NOTIFICACION_NINGUNA = 0;
    public static final int TIPO_NOTIFICACION_EMAIL   = 1;
    public static final int TIPO_NOTIFICACION_SMS     = 2;
    public static final int TIPO_NOTIFICACION_AMBOS   = 3;
    
    public static final int USUARIO_ID_DEFECTO   = 2;
    
    private Integer id;
    private int tipo;
    private String nombre;
    private String descripcion;
    private String observacion;
    private int estado;
    private int notificacion;
    private String contactoTelefono;
    private String contactoCelular;
    private String contactoCorreoElectronico;
    private String respuestaReferencia;
    private Date fechaHoraCrea;
    private Date fechaHoraAtiende;
    private String usuarioAtiende;
    private Date fechaHoraFinaliza;
    private String usuarioFinaliza;
    private GsAfiliado gsAfiliado;
    private GsZona gsZona;
    private Usuario usuario;
    private Boolean tramiteInterno;
    private InputStream adjuntoDocumento;
    private InputStream adjuntoHistoriaClinica;
    private InputStream adjuntoFormula;
    private Boolean enviarMensaje;
    private Boolean enviarCorreo;
    private List<GsNotificacion> listaGsNotificacion;
    private List<GsAdjunto> listaGsAdjuntos;
    private List<GsGestion> listaGsGestiones;
    
    public GsSolicitud() {
    }

    public GsSolicitud(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getTipo() {
        return tipo;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public int getNotificacion() {
        return notificacion;
    }

    public void setNotificacion(int notificacion) {
        this.notificacion = notificacion;
    }

    public String getContactoTelefono() {
        return contactoTelefono;
    }

    public void setContactoTelefono(String contactoTelefono) {
        this.contactoTelefono = contactoTelefono;
    }

    public String getContactoCelular() {
        return contactoCelular;
    }

    public void setContactoCelular(String contactoCelular) {
        this.contactoCelular = contactoCelular;
    }

    public String getContactoCorreoElectronico() {
        return contactoCorreoElectronico;
    }

    public void setContactoCorreoElectronico(String contactoCorreoElectronico) {
        this.contactoCorreoElectronico = contactoCorreoElectronico;
    }

    public String getRespuestaReferencia() {
        return respuestaReferencia;
    }

    public void setRespuestaReferencia(String respuestaReferencia) {
        this.respuestaReferencia = respuestaReferencia;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public Date getFechaHoraAtiende() {
        return fechaHoraAtiende;
    }

    public void setFechaHoraAtiende(Date fechaHoraAtiende) {
        this.fechaHoraAtiende = fechaHoraAtiende;
    }

    public String getUsuarioAtiende() {
        return usuarioAtiende;
    }

    public void setUsuarioAtiende(String usuarioAtiende) {
        this.usuarioAtiende = usuarioAtiende;
    }

    public Date getFechaHoraFinaliza() {
        return fechaHoraFinaliza;
    }

    public void setFechaHoraFinaliza(Date fechaHoraFinaliza) {
        this.fechaHoraFinaliza = fechaHoraFinaliza;
    }

    public String getUsuarioFinaliza() {
        return usuarioFinaliza;
    }

    public void setUsuarioFinaliza(String usuarioFinaliza) {
        this.usuarioFinaliza = usuarioFinaliza;
    }

    public GsAfiliado getGsAfiliado() {
        return gsAfiliado;
    }

    public void setGsAfiliado(GsAfiliado gsAfiliado) {
        this.gsAfiliado = gsAfiliado;
    }

    public GsZona getGsZona() {
        return gsZona;
    }

    public void setGsZona(GsZona gsZona) {
        this.gsZona = gsZona;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<GsNotificacion> getListaGsNotificacion() {
        return listaGsNotificacion;
    }

    public void setListaGsNotificacion(List<GsNotificacion> listaGsNotificacion) {
        this.listaGsNotificacion = listaGsNotificacion;
    }

    public List<GsAdjunto> getListaGsAdjuntos() {
        if(listaGsAdjuntos == null){
           listaGsAdjuntos = new ArrayList<>();
        }
        return listaGsAdjuntos;
    }

    public void setListaGsAdjuntos(List<GsAdjunto> listaGsAdjuntos) {
        this.listaGsAdjuntos = listaGsAdjuntos;
    }

    public List<GsGestion> getListaGsGestiones() {
        return listaGsGestiones;
    }

    public void setListaGsGestiones(List<GsGestion> listaGsGestiones) {
        this.listaGsGestiones = listaGsGestiones;
    }

    public Boolean getTramiteInterno() {
        return tramiteInterno;
    }

    public void setTramiteInterno(Boolean tramiteInterno) {
        this.tramiteInterno = tramiteInterno;
    }

    public InputStream getAdjuntoDocumento() {
        return adjuntoDocumento;
    }

    public void setAdjuntoDocumento(InputStream adjuntoDocumento) {
        this.adjuntoDocumento = adjuntoDocumento;
    }

    public InputStream getAdjuntoHistoriaClinica() {
        return adjuntoHistoriaClinica;
    }

    public void setAdjuntoHistoriaClinica(InputStream adjuntoHistoriaClinica) {
        this.adjuntoHistoriaClinica = adjuntoHistoriaClinica;
    }

    public InputStream getAdjuntoFormula() {
        return adjuntoFormula;
    }

    public void setAdjuntoFormula(InputStream adjuntoFormula) {
        this.adjuntoFormula = adjuntoFormula;
    }

    public Boolean getEnviarMensaje() {
        return enviarMensaje;
    }

    public void setEnviarMensaje(Boolean enviarMensaje) {
        this.enviarMensaje = enviarMensaje;
    }

    public Boolean getEnviarCorreo() {
        return enviarCorreo;
    }

    public void setEnviarCorreo(Boolean enviarCorreo) {
        this.enviarCorreo = enviarCorreo;
    }

  
    @Override
    public String toString() {
        return "GsSolicitud{" + "id=" + id + ", tipo=" + tipo + ", nombre=" + nombre + ", descripcion=" + descripcion + ", observacion=" + observacion + ", estado=" + estado + ", notificacion=" + notificacion + ", contactoTelefono=" + contactoTelefono + ", contactoCelular=" + contactoCelular + ", contactoCorreoElectronico=" + contactoCorreoElectronico + ", respuestaReferencia=" + respuestaReferencia + ", fechaHoraCrea=" + fechaHoraCrea + ", fechaHoraAtiende=" + fechaHoraAtiende + ", usuarioAtiende=" + usuarioAtiende + ", fechaHoraFinaliza=" + fechaHoraFinaliza + ", usuarioFinaliza=" + usuarioFinaliza + ", listaGsNotificacion=" + listaGsNotificacion + ", gsAfiliado=" + gsAfiliado + ", gsZona=" + gsZona + ", usuario=" + usuario + ", listaGsAdjuntos=" + listaGsAdjuntos + ", listaGsGestiones=" + listaGsGestiones + '}';
    }

}
