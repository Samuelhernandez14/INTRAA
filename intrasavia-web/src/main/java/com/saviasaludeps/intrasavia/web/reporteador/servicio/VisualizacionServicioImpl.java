/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.reporteador.servicio;

import com.saviasaludeps.intrasavia.dominio.reporteador.Informe;
import com.saviasaludeps.intrasavia.negocio.generador.GeneradorRemoto;
import com.saviasaludeps.intrasavia.negocio.reporteador.VisualizacionRemoto;
import com.saviasaludeps.intrasavia.web.reporteador.bean.VisualizacionBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;

/**
 *
 * @author raul-palacios
 */
public class VisualizacionServicioImpl extends AccionesBO implements VisualizacionServicioIface {
    
    private VisualizacionRemoto getVisualizacionRemoto() throws Exception {
        return (VisualizacionRemoto) RemotoEJB.getEJBRemoto("VisualizacionServicio", VisualizacionRemoto.class.getName());
    }

    private GeneradorRemoto getGeneradorRemoto() throws Exception {
        Object object = RemotoEJB.getGeneradorRemoto("GeneradorServicio", GeneradorRemoto.class.getName());
        return (GeneradorRemoto) object;
    }

    @Override
    public void Accion(VisualizacionBean bean) {
        if (super.ValidarSesion(bean)) {
            bean.getObjeto().setEmpresa(bean.getConexion().getEmpresa());
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    ver(bean);
                    break;
                case Url.ACCION_CREAR:
                    crear(bean);
                    break;
                case Url.ACCION_GUARDAR:                    
                    break;
                case Url.ACCION_EDITAR:
                    editar(bean);
                    break;
                case Url.ACCION_MODIFICAR:                    
                    break;
                case Url.ACCION_BORRAR:                    
                    break;
                case Url.ACCION_ADICIONAL_2:
                    listado(bean);
                    break;
                case Url.ACCION_ADICIONAL_3:
                    
                    break;
                default:
                    break;
            }
            cargas(bean);
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    private void listar(VisualizacionBean bean) {
        try {
            bean.getParamConsulta().setParametroConsulta1(bean.isAccionAdicional1());
            bean.getParamConsulta().setCantidadRegistros(getVisualizacionRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getVisualizacionRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(VisualizacionBean bean) {
        try {
            bean.setObjeto(getVisualizacionRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(VisualizacionBean bean) {
        try {
            bean.setObjeto(new Informe());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(VisualizacionBean bean) {
        try {
            bean.setObjeto(getVisualizacionRemoto().consultar(bean.getObjeto().getId()));
            bean.getObjeto().setListaCampos(getVisualizacionRemoto().consultarListaCampos(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void listado(VisualizacionBean bean) {
        try {
            Informe informe = getVisualizacionRemoto().consultar(bean.getObjeto().getId());
            informe.setListaCampos(getVisualizacionRemoto().consultarListaCampos(bean.getObjeto().getId()));
            getGeneradorRemoto().generarConsulta(informe, bean.getParamConsulta());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(VisualizacionBean bean) {
        try {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    break;
                default:
                    break;
            }
        } catch (Exception ex) {

        }
    }

}
