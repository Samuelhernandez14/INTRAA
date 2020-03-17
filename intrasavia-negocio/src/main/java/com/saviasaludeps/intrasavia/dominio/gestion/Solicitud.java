/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solicitud extends Auditoria implements Serializable  {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private String nombre;
    private int tipo;
    private String que;
    private String para;
    private String como;
    private String procesosAfectados;
    private int prioridad;
    private int maeEstado;
    private int orden;
    private String usuarioModifica;
    private String terminalModifica;
    private Date fechaHoraModifica;
    private Persona personaAsignada;
    private Persona personaSolicitante;
    private Persona personaSistema;
    private Persona personaDirectivo;
    private Sistema sistemas;
    private String criteriosAceptacion;
    private List<SolicitudAdjuntos> listaSolicitudAdjuntos;
    private List<SolicitudHistorico> listaSolicitudHistoricos;
    private boolean habilitarAutorizacion;
    
    private String datosCreacion;
    private String datosModificacion;
    
    private SolicitudHistorico solicitudHistorico;
    
    public static final int TIPO_SOLICITUD_MEJORA = 1;
    public static final int TIPO_SOLICITUD_NORMATIVO = 2;
    public static final int TIPO_SOLICITUD_NUEVO= 3;
    
    public static final int PRIORIDAD_BAJA  = 1;
    public static final int PRIORIDAD_MEDIA = 2;
    public static final int PRIORIDAD_ALTA  = 3;
    
    public static final int GRUPO_PENDIENTE  = 1;
    public static final int GRUPO_PROCESO    = 2;
    public static final int GRUPO_FINALIZADO = 3;
    
    public static final int ORDENAMIENTO_FINAL = 999;
    
    public List<Integer> listaGrupo;

    public Solicitud() {
    }

    public Solicitud(Integer id) {
        this.id = id;
    }

    public Solicitud(Integer id, String nombre, int tipo, String que, String para, String como, int prioridad, int maeEstado, int orden, String usuarioCrear, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.que = que;
        this.para = para;
        this.como = como;
        this.prioridad = prioridad;
        this.maeEstado = maeEstado;
        this.orden = orden;
    }
    
     public static Map<String, Integer> getTipos() {
        Map<String, Integer> tipos = new HashMap<>();
        tipos.put(Solicitud.getTipoStr(Solicitud.TIPO_SOLICITUD_MEJORA), Solicitud.TIPO_SOLICITUD_MEJORA);
        tipos.put(Solicitud.getTipoStr(Solicitud.TIPO_SOLICITUD_NORMATIVO), Solicitud.TIPO_SOLICITUD_NORMATIVO);
        tipos.put(Solicitud.getTipoStr(Solicitud.TIPO_SOLICITUD_NUEVO), Solicitud.TIPO_SOLICITUD_NUEVO);
        
        return tipos;
    }
    
     public static Map<String, Integer> getPrioridades() {
        Map<String, Integer> tipos = new HashMap<>();
        tipos.put(Solicitud.getPrioridadStr(PRIORIDAD_BAJA),  Solicitud.PRIORIDAD_BAJA);
        tipos.put(Solicitud.getPrioridadStr(PRIORIDAD_MEDIA), Solicitud.PRIORIDAD_MEDIA);
        tipos.put(Solicitud.getPrioridadStr(PRIORIDAD_ALTA),  Solicitud.PRIORIDAD_ALTA);
        
        return tipos;
    }

    public static String getTipoStr(int tipo) {
        String _str;
        switch (tipo) {
            case TIPO_SOLICITUD_MEJORA:
                _str = "Mejora";
                break;
            case TIPO_SOLICITUD_NORMATIVO:
                _str = "Normativo";
                break;
            case TIPO_SOLICITUD_NUEVO:
                _str = "Nuevo";
                break;  
                
            default:
                _str = "Ninguno";
                break;
        }
        return _str;
    }
    
    public static String getPrioridadStr(int tipo) {
        String _str;
        switch (tipo) {
            case PRIORIDAD_BAJA:
                _str = "Baja";
                break;
            case PRIORIDAD_MEDIA:
                _str = "Media";
                break;
            case PRIORIDAD_ALTA:
                _str = "Alta";
                break;  
                
            default:
                _str = "Ninguno";
                break;
        }
        return _str;
    }

    public SolicitudHistorico getSolicitudHistorico() {
        if (solicitudHistorico == null) {
            solicitudHistorico = new SolicitudHistorico();
        }
        return solicitudHistorico;
    }

    public void setSolicitudHistorico(SolicitudHistorico solicitudHistorico) {
        this.solicitudHistorico = solicitudHistorico;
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

    public String getQue() {
        return que;
    }

    public void setQue(String que) {
        this.que = que;
    }

    public String getPara() {
        return para;
    }

    public void setPara(String para) {
        this.para = para;
    }

    public String getComo() {
        return como;
    }

    public void setComo(String como) {
        this.como = como;
    }

    public String getCriteriosAceptacion() {
        return criteriosAceptacion;
    }

    public void setCriteriosAceptacion(String criteriosAceptacion) {
        this.criteriosAceptacion = criteriosAceptacion;
    }

    public String getProcesosAfectados() {
        return procesosAfectados;
    }

    public void setProcesosAfectados(String procesosAfectados) {
        this.procesosAfectados = procesosAfectados;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    public int getMaeEstado() {
        return maeEstado;
    }

    public void setMaeEstado(int maeEstado) {
        this.maeEstado = maeEstado;
    }

    public int getOrden() {
        return orden;
    }

    public void setOrden(int orden) {
        this.orden = orden;
    }



    public Persona getPersonaAsignada() {
        return personaAsignada;
    }

    public void setPersonaAsignada(Persona personaAsignada) {
        this.personaAsignada = personaAsignada;
    }

    public Persona getPersonaSolicitante() {
        return personaSolicitante;
    }

    public void setPersonaSolicitante(Persona personaSolicitante) {
        this.personaSolicitante = personaSolicitante;
    }

    public Persona getPersonaSistema() {
        return personaSistema;
    }

    public void setPersonaSistema(Persona personaSistema) {
        this.personaSistema = personaSistema;
    }

    public Persona getPersonaDirectivo() {
        return personaDirectivo;
    }

    public void setPersonaDirectivo(Persona personaDirectivo) {
        this.personaDirectivo = personaDirectivo;
    }

    public Sistema getSistemas() {
        return sistemas;
    }

    public void setSistemas(Sistema sistemas) {
        this.sistemas = sistemas;
    }

    public List<SolicitudAdjuntos> getListaSolicitudAdjuntos() {
        return listaSolicitudAdjuntos;
    }

    public void setListaSolicitudAdjuntos(List<SolicitudAdjuntos> listaSolicitudAdjuntos) {
        this.listaSolicitudAdjuntos = listaSolicitudAdjuntos;
    }

    public List<SolicitudHistorico> getListaSolicitudHistoricos() {
        return listaSolicitudHistoricos;
    }

    public void setListaSolicitudHistoricos(List<SolicitudHistorico> listaSolicitudHistoricos) {
        this.listaSolicitudHistoricos = listaSolicitudHistoricos;
    } 
    
    public String getTipoStr() {
        return Solicitud.getTipoStr(getTipo());
    }
    
    public String getPrioridadStr() {
        return Solicitud.getPrioridadStr(getTipo());
    }

    public boolean isHabilitarAutorizacion() {
        return habilitarAutorizacion;
    }

    public void setHabilitarAutorizacion(boolean habilitarAutorizacion) {
        this.habilitarAutorizacion = habilitarAutorizacion;
    }

    public List<Integer> getListaGrupo() {
        if(listaGrupo == null){
            listaGrupo = new ArrayList<>();
        }
        return listaGrupo;
    }

    public void setListaGrupo(List<Integer> listaGrupo) {
        this.listaGrupo = listaGrupo;
    }
    
    public String getDatosCreacion() {
         datosCreacion = "El usuario " + this.getUsuarioCrea() + " el dia " + this.getFechaHoraCrea()
                + " desde la terminal " + this.getTerminalCrea() + " realizó la creación del registro.";
        return datosCreacion;
    }

    public void setDatosCreacion(String datosCreacion) {
        this.datosCreacion = datosCreacion;
    }

    public String getDatosModificacion() {
        if( !"".equals(this.getUsuarioModifica()) && this.getUsuarioModifica() != null ){
            datosModificacion = "El usuario "+ this.getUsuarioModifica()+" el dia "+this.getFechaHoraModifica()+
            " desde la terminal "+ this.getTerminalModifica()+" realizó la modificación del registro.";
        }
        return datosModificacion;
    }

    public void setDatosModificacion(String datosModificacion) {
        this.datosModificacion = datosModificacion;
    }


    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Solicitud)) {
            return false;
        }
        Solicitud other = (Solicitud) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Solicitud{" + "id=" + id + ", nombre=" + nombre + ", tipo=" + tipo + ", que=" + que + ", para=" + para + ", como=" + como + ", procesosAfectados=" + procesosAfectados + ", prioridad=" + prioridad + ", maeEstado=" + maeEstado + ", orden=" + orden + ", usuarioModifica=" + usuarioModifica + ", terminalModifica=" + terminalModifica + ", fechaHoraModifica=" + fechaHoraModifica + ", personaAsignada=" + personaAsignada + ", personaSolicitante=" + personaSolicitante + ", personaSistema=" + personaSistema + ", personaDirectivo=" + personaDirectivo + ", sistemas=" + sistemas + ", criteriosAceptacion=" + criteriosAceptacion + ", listaSolicitudAdjuntos=" + listaSolicitudAdjuntos + ", listaSolicitudHistoricos=" + listaSolicitudHistoricos + ", datosCreacion=" + datosCreacion + ", datosModificacion=" + datosModificacion + '}';
    }

}
