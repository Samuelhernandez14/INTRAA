/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author Stiven Giraldo
 */
public class CmReintento extends Auditoria{
    
    private int id;
    private int radicado;
    private String estado;
    private String usuario;
    private Date fechaCreacion;
    private String proveedor;
    private Integer idConciliacionMasiva;
    private Integer idGlosaRespuesta;
    private CmConciliacion cmConciliacion;
    private CmGlosaRespuesta cmGlosaRespuesta;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRadicado() {
        return radicado;
    }

    public void setRadicado(int radicado) {
        this.radicado = radicado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getProveedor() {
        return proveedor;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    public Integer getIdConciliacionMasiva() {
        return idConciliacionMasiva;
    }

    public void setIdConciliacionMasiva(Integer idConciliacionMasiva) {
        this.idConciliacionMasiva = idConciliacionMasiva;
    }


    public Integer getIdGlosaRespuesta() {
        return idGlosaRespuesta;
    }

    public void setIdGlosaRespuesta(Integer idGlosaRespuesta) {
        this.idGlosaRespuesta = idGlosaRespuesta;
    }

    public CmConciliacion getCmConciliacion() {
        if(cmConciliacion == null){
            cmConciliacion = new CmConciliacion();
        }
        return cmConciliacion;
    }

    public void setCmConciliacion(CmConciliacion cmConciliacion) {
        this.cmConciliacion = cmConciliacion;
    }

    public CmGlosaRespuesta getCmGlosaRespuesta() {
        if(cmGlosaRespuesta == null){
            cmGlosaRespuesta = new CmGlosaRespuesta();
        }
        return cmGlosaRespuesta;
    }

    public void setCmGlosaRespuesta(CmGlosaRespuesta cmGlosaRespuesta) {
        this.cmGlosaRespuesta = cmGlosaRespuesta;
    }   

    @Override
    public String toString() {
        return "CmReintento{" + "id=" + id + ", radicado=" + radicado + ", estado=" + estado + ", usuario=" + usuario + ", fechaCreacion=" + fechaCreacion + ", proveedor=" + proveedor + ", idConciliacionMasiva=" + idConciliacionMasiva + ", idGlosaRespuesta=" + idGlosaRespuesta + '}';
    }
    
}
