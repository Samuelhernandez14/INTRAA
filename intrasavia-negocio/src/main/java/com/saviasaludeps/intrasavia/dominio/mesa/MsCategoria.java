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
public class MsCategoria extends Auditoria {
    
    private Integer id;
    private String nombre;
    private String descripcion;
    private boolean activo;
    private List<MsTiket> msTiketsList;
    private MsServicio msServicioId;
    private List<MsSolicitud> msSolicitudList;
    
    public MsCategoria() {
        
    }
    
    public MsCategoria(Integer id) {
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

    public List<MsTiket> getMsTiketsList() {
        return msTiketsList;
    }

    public void setMsTiketsList(List<MsTiket> msTiketsList) {
        this.msTiketsList = msTiketsList;
    }

    public MsServicio getMsServicioId() {
        return msServicioId;
    }

    public void setMsServicioId(MsServicio msServicioId) {
        this.msServicioId = msServicioId;
    }

    public List<MsSolicitud> getMsSolicitudList() {
        return msSolicitudList;
    }

    public void setMsSolicitudList(List<MsSolicitud> msSolicitudList) {
        this.msSolicitudList = msSolicitudList;
    }
    
    public String getStrActivo() {
        if(activo) {
            return "Si";
        } else {
            return "false";
        }
    }

    @Override
    public String toString() {
        return "MsCategoria{" + "id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", activo=" + activo + ", msServicioId=" + msServicioId + '}';
    }
    
}
