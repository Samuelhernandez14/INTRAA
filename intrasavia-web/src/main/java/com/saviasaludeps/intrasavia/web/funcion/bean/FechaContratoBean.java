/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.funcion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.integra.funcion.FechaContrato;
import com.saviasaludeps.intrasavia.web.funcion.servicio.FechaContratoServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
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
public class FechaContratoBean extends Url{
    
    private FechaContratoServicioIface fechaContratoServicio;
    private FechaContrato objeto;

    public FechaContratoBean() {
        Modulo mod = super.validarModulo(Modulo.ID_FECHA_CONTRATO);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
        }
    }
    
    @PostConstruct
    public void cargarInicial() {
        objeto = new FechaContrato();
    }

    public FechaContratoServicioIface getFechaContratoServicio() {
        return fechaContratoServicio;
    }

    public void setFechaContratoServicio(FechaContratoServicioIface fechaContratoServicio) {
        this.fechaContratoServicio = fechaContratoServicio;
    }

    public FechaContrato getObjeto() {
        return objeto;
    }

    public void setObjeto(FechaContrato objeto) {
        this.objeto = objeto;
    }
    
    public void editar() {
        super.setAccion(Url.ACCION_EDITAR);
        getFechaContratoServicio().Accion(this);
        procesoFinal();
    }
    
    public void limpiarFormulario() {
        setObjeto(new FechaContrato());
    }
    
    
    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_EDITAR:
                    RequestContext.getCurrentInstance().update("frmTecnologias");
                    break;
            }

        }
        generarMensajes();
    }
    
}
