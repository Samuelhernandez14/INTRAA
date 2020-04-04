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
import org.primefaces.context.RequestContext;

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
        Modulo mod = super.validarModulo(Modulo.ID_MODULOS);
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
            RequestContext.getCurrentInstance().execute("cambiarEstilo('lblCodPro','txtCodPro',true);");
        }

        if (this.objeto.getNivelComplejidadServicio() != null
                || this.objeto.getAmbitoModalidad() != null) {
            if (this.objeto.getCodigoServicio() == null
                    || this.objeto.getCodigoServicio().isEmpty()) {
                addError("El campo código servicio es obligatorio");
                validado = false;
                RequestContext.getCurrentInstance().execute("cambiarEstilo('lblCodSer','txtCodSer',true);");
            }
        }

        if (this.objeto.getTopePeriodo() != null && !this.objeto.getTopePeriodo().trim().isEmpty()) {
            if (this.objeto.getCantidadMaximaTope() == null) {
                addError("El campo cantidad máxima tope es obligatorio");
                validado = false;
                RequestContext.getCurrentInstance().execute("cambiarEstilo('lblMaxTope','ipnMaxTope',true);");
            }

            if (this.objeto.getEdadInferior() == null) {
                addError("El campo edad inferior es obligatorio");
                validado = false;
                RequestContext.getCurrentInstance().execute("cambiarEstilo('lblEdadInf','txtEdadInf',true);");
            }

            if (this.objeto.getEdadSuperior() == null) {
                addError("El campo edad superior es obligatorio");
                validado = false;
                RequestContext.getCurrentInstance().execute("cambiarEstilo('lblEdadSup','txtEdadSup',true);");
            }

            if (this.objeto.getGenero() == null || this.objeto.getGenero().trim().isEmpty()) {
                addError("El campo genero es obligatorio");
                validado = false;
                RequestContext.getCurrentInstance().execute("cambiarEstilo('lblGenero','somGenero',true);");
            }
        }

        if (!validado) {
            generarMensajes();
            return;
        }

        super.setAccion(Url.ACCION_EDITAR);
        getTecnologiaServicio().Accion(this);
        limpiarFormulario();
        procesoFinal();
    }

    public void limpiarFormulario() {
        setObjeto(new Tecnologia());
        RequestContext.getCurrentInstance().execute("cambiarEstilo('lblCodPro','txtCodPro',false);");
        RequestContext.getCurrentInstance().execute("cambiarEstilo('lblCodSer','txtCodSer',false);");
        RequestContext.getCurrentInstance().execute("cambiarEstilo('lblMaxTope','ipnMaxTope',false);");
        RequestContext.getCurrentInstance().execute("cambiarEstilo('lblEdadInf','txtEdadInf',false);");
        RequestContext.getCurrentInstance().execute("cambiarEstilo('lblEdadSup','txtEdadSup',false);");
        RequestContext.getCurrentInstance().execute("cambiarEstilo('lblGenero','somGenero',false);");
    }

    public void actualizarFormulario() {
        Tecnologia tecnologia = this.objeto;
        super.setAccion(Url.ACCION_ADICIONAL_1);
        procesoFinal();
        setObjeto(tecnologia);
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
                case Url.ACCION_ADICIONAL_1:
                    RequestContext.getCurrentInstance().reset("lblMaxTope");
                    RequestContext.getCurrentInstance().reset("ipnMaxTope");
                    break;
            }

        }
        generarMensajes();
    }
}
