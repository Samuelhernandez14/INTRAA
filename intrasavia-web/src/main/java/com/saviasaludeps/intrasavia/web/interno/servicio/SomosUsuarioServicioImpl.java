/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.interno.servicio;

import com.saviasaludeps.intrasavia.dominio.interno.SomosUsuario;
import com.saviasaludeps.intrasavia.externo.negocio.integra.SomosUsuarioRemoto;
import com.saviasaludeps.intrasavia.web.interno.bean.SomosUsuarioBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;

/**
 *
 * @author raul-palacios
 */
public class SomosUsuarioServicioImpl extends AccionesBO implements SomosUsuarioServicioIface {

    private SomosUsuarioRemoto getSomosUsuarioRemoto() throws Exception {
        return (SomosUsuarioRemoto) RemotoEJB.getEJBRemoto("SomosUsuarioServicio", SomosUsuarioRemoto.class.getName());
    }

    @Override
    public void Accion(SomosUsuarioBean bean) {
        if (super.ValidarSesion(bean)) {
//            bean.getObjeto().setEmpresa(bean.getConexion().getEmpresa());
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
                    verOperaciones(bean);
                    break;
                case Url.ACCION_ADICIONAL_2:
                    verAccesos(bean);
                    break;
                default:
                    break;
            }
            cargas(bean);
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    private void listar(SomosUsuarioBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getSomosUsuarioRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getSomosUsuarioRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(SomosUsuarioBean bean) {
        try {
            bean.setObjeto(getSomosUsuarioRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void verOperaciones(SomosUsuarioBean bean) {
        try {
            SomosUsuario obj = getSomosUsuarioRemoto().consultar(bean.getObjeto().getId());
            obj.setListaOperaciones(getSomosUsuarioRemoto().consultarOperaciones(obj.getId()));
            bean.setObjeto(obj);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void verAccesos(SomosUsuarioBean bean) {
        try {
            SomosUsuario obj = getSomosUsuarioRemoto().consultar(bean.getObjeto().getId());
            obj.setListaAccesos(getSomosUsuarioRemoto().consultarAccesos(obj.getId()));
            bean.setObjeto(obj);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    @Override
    public void cargaInicial(SomosUsuarioBean bean) {
        try {
            bean.setListaTiposDocumento(getSomosUsuarioRemoto().consultarTiposDocumeto());
            bean.setListaTiposUsuario(getSomosUsuarioRemoto().consultarTiposUsuario());
        } catch (Exception ex) {

        }
    }

    private void cargas(SomosUsuarioBean bean) {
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
