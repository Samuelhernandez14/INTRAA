/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.validacion.servicio;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.validacion.CmRevEntrega;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.cuentamedica.validacion.bean.CmRevAutorizacionBean;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.validacion.CmRevAutorizacionRemoto;

/**
 *
 * @author raul-palacios
 */
public class CmRevAutorizacionServicioImpl extends AccionesBO implements CmRevAutorizacionServicioIface {

    private CmRevAutorizacionRemoto getCmValidacionRemoto() throws Exception {
        return (CmRevAutorizacionRemoto) RemotoEJB.getEJBRemoto("CmRevAutorizacionServicio", CmRevAutorizacionRemoto.class.getName());
    }

    @Override
    public void Accion(CmRevAutorizacionBean bean) {
        if (super.ValidarSesion(bean)) {
            //bean.getObjeto().setEmpresa(bean.getConexion().getEmpresa());
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    ver(bean);
                    break;
                case Url.ACCION_CREAR:
                    break;
                case Url.ACCION_GUARDAR:
                    break;
                case Url.ACCION_EDITAR:
                    break;
                case Url.ACCION_MODIFICAR:
                    break;
                case Url.ACCION_BORRAR:
                    break;
                case Url.ACCION_ADICIONAL_1:
                    entregar(bean);
                    break;
                case Url.ACCION_ADICIONAL_2:
                    borrarEntrega(bean);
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

    private void listar(CmRevAutorizacionBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getCmValidacionRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getCmValidacionRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(CmRevAutorizacionBean bean) {
        try {
            bean.setObjeto(getCmValidacionRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void entregar(CmRevAutorizacionBean bean) {
        try {
            switch (bean.getDoAccion()) {
                case Url.ACCION_CREAR:
                    bean.setObjeto(getCmValidacionRemoto().consultar(bean.getObjeto().getId()));
                    bean.setEntrega(new CmRevEntrega());
                    break;
                case Url.ACCION_GUARDAR:
                    bean.auditoriaGuardar(bean.getEntrega());
                    bean.getObjeto().setCantidadRecibida(bean.getObjeto().getCantidadRecibida() + 1);
                    bean.getEntrega().setEntrega(bean.getObjeto().getCantidadRecibida());
                    getCmValidacionRemoto().actualizarEntrega(bean.getObjeto(), bean.getEntrega());
                    break;
            }
            bean.setObjeto(getCmValidacionRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.getObjeto().setCantidadRecibida(bean.getObjeto().getCantidadRecibida() - 1);
            bean.addError(e.getMessage());
        }
    }

    private void borrarEntrega(CmRevAutorizacionBean bean) {
        try {
            bean.setObjeto(getCmValidacionRemoto().consultar(bean.getObjeto().getId()));
            bean.getObjeto().setCantidadRecibida(bean.getObjeto().getCantidadRecibida() - 1);
            getCmValidacionRemoto().borrarUltimaEntrega(bean.getObjeto());
        } catch (Exception e) {
            bean.getObjeto().setCantidadRecibida(bean.getObjeto().getCantidadRecibida() + 1);
            bean.addError(e.getMessage());
        }
    }

    private void cargas(CmRevAutorizacionBean bean) {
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

    @Override
    public void cargaInial(CmRevAutorizacionBean bean) {
        try {

        } catch (Exception ex) {
        }
    }

}
