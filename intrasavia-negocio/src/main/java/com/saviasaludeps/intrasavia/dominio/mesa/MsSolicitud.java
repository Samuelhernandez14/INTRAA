/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.mesa;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.interno.IntPersona;
import java.util.List;

/**
 *
 * @author sgiraldov
 */
public class MsSolicitud extends Auditoria {
    
    private Integer id;
    private String correoElectronico;
    private String nombre;
    private String descripcion;
    private int maeEstadoId;
    private String maeEstadoCodigo;
    private String maeEstadoValor;
    private List<MsHistorico> msHistoricoList;
    private List<MsTiket> msTiketList;
    private List<MsGestion> msGestionList;
    private List<MsAdjunto> msAdjuntoList;
    private Usuario gnUsuarioIdResponsable;
    private IntPersona intPersonaIdSolicita;
    private MsCategoria msCategoriaId;
    private MsServicio msServicioId;

    public MsSolicitud() {
    }

    public MsSolicitud(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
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

    public int getMaeEstadoId() {
        return maeEstadoId;
    }

    public void setMaeEstadoId(int maeEstadoId) {
        this.maeEstadoId = maeEstadoId;
    }

    public String getMaeEstadoCodigo() {
        return maeEstadoCodigo;
    }

    public void setMaeEstadoCodigo(String maeEstadoCodigo) {
        this.maeEstadoCodigo = maeEstadoCodigo;
    }

    public String getMaeEstadoValor() {
        return maeEstadoValor;
    }

    public void setMaeEstadoValor(String maeEstadoValor) {
        this.maeEstadoValor = maeEstadoValor;
    }

    public List<MsHistorico> getMsHistoricoList() {
        return msHistoricoList;
    }

    public void setMsHistoricoList(List<MsHistorico> msHistoricoList) {
        this.msHistoricoList = msHistoricoList;
    }

    public List<MsTiket> getMsTiketList() {
        return msTiketList;
    }

    public void setMsTiketList(List<MsTiket> msTiketList) {
        this.msTiketList = msTiketList;
    }

    public List<MsGestion> getMsGestionList() {
        return msGestionList;
    }

    public void setMsGestionList(List<MsGestion> msGestionList) {
        this.msGestionList = msGestionList;
    }

    public List<MsAdjunto> getMsAdjuntoList() {
        return msAdjuntoList;
    }

    public void setMsAdjuntoList(List<MsAdjunto> msAdjuntoList) {
        this.msAdjuntoList = msAdjuntoList;
    }

    public Usuario getGnUsuarioIdResponsable() {
        return gnUsuarioIdResponsable;
    }

    public void setGnUsuarioIdResponsable(Usuario gnUsuarioIdResponsable) {
        this.gnUsuarioIdResponsable = gnUsuarioIdResponsable;
    }

    public IntPersona getIntPersonaIdSolicita() {
        return intPersonaIdSolicita;
    }

    public void setIntPersonaIdSolicita(IntPersona intPersonaIdSolicita) {
        this.intPersonaIdSolicita = intPersonaIdSolicita;
    }

    public MsCategoria getMsCategoriaId() {
        return msCategoriaId;
    }

    public void setMsCategoriaId(MsCategoria msCategoriaId) {
        this.msCategoriaId = msCategoriaId;
    }

    public MsServicio getMsServicioId() {
        return msServicioId;
    }

    public void setMsServicioId(MsServicio msServicioId) {
        this.msServicioId = msServicioId;
    }

    @Override
    public String toString() {
        return "MsSolicitud{" + "id=" + id + ", correoElectronico=" + correoElectronico + ", nombre=" + nombre + ", descripcion=" + descripcion + ", maeEstadoId=" + maeEstadoId + ", maeEstadoCodigo=" + maeEstadoCodigo + ", maeEstadoValor=" + maeEstadoValor + ", gnUsuarioIdResponsable=" + gnUsuarioIdResponsable + ", intPersonaIdSolicita=" + intPersonaIdSolicita + ", msCategoriaId=" + msCategoriaId + ", msServicioId=" + msServicioId + '}';
    }
    
}
