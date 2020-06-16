/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.funcion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.integra.funcion.RestaurarPrescripcion;
import com.saviasaludeps.intrasavia.web.funcion.servicio.RestaurarPrescripcionServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.Serializable;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;

/**
 *
 * @author Jaime Andres Olarte
 */
@ManagedBean
@ViewScoped
public class PrescripcionBean extends Url implements Serializable {
     
    private RestaurarPrescripcionServicioIface restaurarPrescripcionServicio;
    private RestaurarPrescripcion objeto;

    public RestaurarPrescripcion getObjeto() {
        return objeto;
    }

    public void setObjeto(RestaurarPrescripcion objeto) {
        this.objeto = objeto;
    }

    public RestaurarPrescripcionServicioIface getRestaurarPrescripcionServicio() {
        return restaurarPrescripcionServicio;
    }

    public void setRestaurarPrescripcionServicio(RestaurarPrescripcionServicioIface restaurarPrescripcionServicio) {
        this.restaurarPrescripcionServicio = restaurarPrescripcionServicio;
    }
    
    public PrescripcionBean() {
        Modulo mod = super.validarModulo(Modulo.ID_RESTAURAR_PRESCRIPCION);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
        }
    }
    
    @PostConstruct
    public void postConstruct() {
        setObjeto(new RestaurarPrescripcion());
    }
    
    public void crear() {
        super.setAccion(Url.ACCION_EDITAR);
        getRestaurarPrescripcionServicio().Accion(this);
        procesoFinal();
    }
    
    public void limpiarFormulario() {
        setObjeto(new RestaurarPrescripcion());
    }
    
    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_EDITAR:
                    RequestContext.getCurrentInstance().update("frmPrescripcion");
                    break;
            }

        }
        generarMensajes();
    }
}
