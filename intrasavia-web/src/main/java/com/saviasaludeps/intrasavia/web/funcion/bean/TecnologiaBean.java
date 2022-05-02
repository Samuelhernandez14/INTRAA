/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.funcion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.integra.funcion.Tecnologia;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import com.saviasaludeps.intrasavia.web.funcion.servicio.TecnologiaServicioIface;
import java.io.Serializable;
import javax.annotation.PostConstruct;
import org.primefaces.PrimeFaces;

/**
 *
 * @author Jaime Andres Olarte
 */
@ManagedBean
@ViewScoped
public class TecnologiaBean extends Url implements Serializable {

    private TecnologiaServicioIface tecnologiaServicio;
    private Tecnologia objeto;

    public TecnologiaBean() {
        Modulo mod = super.validarModulo(Modulo.ID_TECNOLOGIAS);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
        }
    }

    @PostConstruct
    public void postConstruct() {
        objeto = new Tecnologia();
    }

    public Tecnologia getObjeto() {
        return objeto;
    }

    public void setObjeto(Tecnologia objeto) {
        this.objeto = objeto;
    }

    public TecnologiaServicioIface getTecnologiaServicio() {
        return tecnologiaServicio;
    }

    public void setTecnologiaServicio(TecnologiaServicioIface tecnologiaServicio) {
        this.tecnologiaServicio = tecnologiaServicio;
    }

    public void editar() {
        boolean validado = true;
        if (this.objeto.getCodigoPropio() == null || this.objeto.getCodigoPropio().trim().isEmpty()) {
            addError("El campo código propio es obligatorio");
            validado = false;
            PrimeFaces.current().executeScript("cambiarEstilo('lblCodPro','txtCodPro',true);");
        }

        if (this.objeto.getNivelComplejidadServicio() != null
                || this.objeto.getAmbitoModalidad() != null) {
            if (this.objeto.getCodigoServicio() == null
                    || this.objeto.getCodigoServicio().isEmpty()) {
                addError("El campo código servicio es obligatorio");
                validado = false;
                PrimeFaces.current().executeScript("cambiarEstilo('lblCodSer','txtCodSer',true);");
            }
        }

        if (this.objeto.getTopePeriodo() != null && !this.objeto.getTopePeriodo().trim().isEmpty()) {
            if (this.objeto.getCantidadMaximaTope() == null) {
                addError("El campo cantidad máxima tope es obligatorio");
                validado = false;
                PrimeFaces.current().executeScript("cambiarEstilo('lblMaxTope','ipnMaxTope',true);");
            }
        }
        
        if(this.objeto.getEdadInferior() != null && this.objeto.getEdadInferior() != 0) {
            if (this.objeto.getEdadDadaInf() == null || this.objeto.getEdadDadaInf().trim().isEmpty()) {
                addError("El campo 'edad dada en' es obligatorio");
                validado = false;
                PrimeFaces.current().executeScript("cambiarEstilo('lblEdadDadaInf','somEdadDadaInf',true);");
            }
        }
        
        if(this.objeto.getEdadSuperior()!= null && this.objeto.getEdadSuperior() != 0) {
            if (this.objeto.getEdadDadaSup()== null || this.objeto.getEdadDadaSup().trim().isEmpty()) {
                addError("El campo 'edad dada en' es obligatorio");
                validado = false;
                PrimeFaces.current().executeScript("cambiarEstilo('lblEdadDadaSup','somEdadDadaSup',true);");
            }
        }

        if (!validado) {
            generarMensajes();
            return;
        }

        super.setAccion(Url.ACCION_EDITAR);
        getTecnologiaServicio().Accion(this);
        procesoFinal();
        limpiarFormulario();        
    }

    public void limpiarFormulario() {
        setObjeto(new Tecnologia());
        PrimeFaces.current().executeScript("cambiarEstilo('lblCodPro','txtCodPro',false);");
        PrimeFaces.current().executeScript("cambiarEstilo('lblCodSer','txtCodSer',false);");
        PrimeFaces.current().executeScript("cambiarEstilo('lblMaxTope','ipnMaxTope',false);");
        PrimeFaces.current().executeScript("cambiarEstilo('lblEdadInf','txtEdadInf',false);");
        PrimeFaces.current().executeScript("cambiarEstilo('lblEdadSup','txtEdadSup',false);");
        PrimeFaces.current().executeScript("cambiarEstilo('lblGenero','somGenero',false);");
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_EDITAR:
                    PrimeFaces.current().ajax().update("frmTecnologias");
                    break;
            }

        }
        generarMensajes();
    }
}
