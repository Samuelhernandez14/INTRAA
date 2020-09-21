/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;

/**
 *
 * @author Jaime Andres Olarte
 */
public class CmRadicado extends Auditoria {
    
    private Integer id;
    private int radicado;
    private Boolean estado_radicado;
    private CmConciliacion cmConciliacion;
    private CmGlosaRespuesta cmGlosaRespuesta;

    public CmRadicado() {
    }
    
    public CmRadicado(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Boolean getEstado_radicado() {
        return estado_radicado;
    }

    public void setEstado_radicado(Boolean estado_radicado) {
        this.estado_radicado = estado_radicado;
    }

    public int getRadicado() {
        return radicado;
    }

    public void setRadicado(int radicado) {
        this.radicado = radicado;
    }

    public CmConciliacion getCmConciliacion() {
        return cmConciliacion;
    }

    public void setCmConciliacion(CmConciliacion cmConciliacion) {
        this.cmConciliacion = cmConciliacion;
    }

    public CmGlosaRespuesta getCmGlosaRespuesta() {
        return cmGlosaRespuesta;
    }

    public void setCmGlosaRespuesta(CmGlosaRespuesta cmGlosaRespuesta) {
        this.cmGlosaRespuesta = cmGlosaRespuesta;
    }

    
    @Override
    public String toString() {
        return "CmRadicado{" + "id=" + id + ", radicado=" + radicado + ", estado_radicado=" + estado_radicado + '}';
    }

}
