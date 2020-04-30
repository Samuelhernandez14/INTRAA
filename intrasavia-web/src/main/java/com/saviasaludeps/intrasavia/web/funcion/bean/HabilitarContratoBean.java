/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.funcion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.integra.funcion.HabilitarContrato;
import com.saviasaludeps.intrasavia.web.funcion.servicio.HabilitarContratoServicioIface;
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
public class HabilitarContratoBean extends Url {

    private HabilitarContrato objeto;
    private HabilitarContratoServicioIface habilitarContratoServicio;
    
    
    @PostConstruct
    public void cargarInicial() {
        objeto = new HabilitarContrato();
        
        Modulo mod = super.validarModulo(Modulo.ID_MODULOS);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
        }
    }

    public HabilitarContrato getObjeto() {
        return objeto;
    }

    public void setObjeto(HabilitarContrato objeto) {
        this.objeto = objeto;
    }

    public HabilitarContratoServicioIface getHabilitarContratoServicio() {
        return habilitarContratoServicio;
    }

    public void setHabilitarContratoServicio(HabilitarContratoServicioIface habilitarContratoServicio) {
        this.habilitarContratoServicio = habilitarContratoServicio;
    }

    public void editar() {
        super.setAccion(Url.ACCION_EDITAR);
        getHabilitarContratoServicio().Accion(this);
        procesoFinal();
    }
    
    public void limpiarFormulario() {
        setObjeto(new HabilitarContrato());
    }
    
    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                    break;
                case Url.ACCION_EDITAR:
                    RequestContext.getCurrentInstance().update("frmTecnologias");
                    break;
                case Url.ACCION_BORRAR:
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();
    }

}
