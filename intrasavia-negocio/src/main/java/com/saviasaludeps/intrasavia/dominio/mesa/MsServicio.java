/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.mesa;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.List;

/**
 *
 * @author sgiraldov
 */
public class MsServicio extends Auditoria {
    
    private Integer id;
    private String nombre;
    private String descripcion;
    private boolean activo;
    private List<MsTiket> msTiketList;
    private List<MsCategoria> msCategoriaList;
    private List<MsSolicitud> msSolicitudList;
    
    public MsServicio() {
        
    }
    
    public MsServicio(Integer id) {
        this.id = id;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public List<MsTiket> getMsTiketList() {
        return msTiketList;
    }

    public void setMsTiketList(List<MsTiket> msTiketList) {
        this.msTiketList = msTiketList;
    }

    public List<MsCategoria> getMsCategoriaList() {
        return msCategoriaList;
    }

    public void setMsCategoriaList(List<MsCategoria> msCategoriaList) {
        this.msCategoriaList = msCategoriaList;
    }

    public List<MsSolicitud> getMsSolicitudList() {
        return msSolicitudList;
    }

    public void setMsSolicitudList(List<MsSolicitud> msSolicitudList) {
        this.msSolicitudList = msSolicitudList;
    }

    @Override
    public String toString() {
        return "MsServicio{" + "id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", activo=" + activo + ", msSolicitudList=" + msSolicitudList + '}';
    }
    
}
