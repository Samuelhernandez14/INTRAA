/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.reporteador.servicio;

import com.saviasaludeps.intrasavia.dominio.reporteador.Informe;
import com.saviasaludeps.intrasavia.negocio.reporteador.BaseDatosRemoto;
import com.saviasaludeps.intrasavia.negocio.reporteador.InformeRemoto;
import com.saviasaludeps.intrasavia.web.reporteador.bean.InformeBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;

/**
 *
 * @author raul-palacios
 */
public class InformeServicioImpl extends AccionesBO implements InformeServicioIface {

    private InformeRemoto getInformeRemoto() throws Exception {
        return (InformeRemoto) RemotoEJB.getEJBRemoto("InformeServicio", InformeRemoto.class.getName());
    }
    
    private BaseDatosRemoto getBaseDatosRemoto() throws Exception {
        return (BaseDatosRemoto) RemotoEJB.getEJBRemoto("BaseDatosServicio", BaseDatosRemoto.class.getName());
    }

    @Override
    public void Accion(InformeBean bean) {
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
                    guardar(bean);
                    break;
                case Url.ACCION_EDITAR:
                    editar(bean);
                    break;
                case Url.ACCION_MODIFICAR:
                    modificar(bean);
                    break;
                case Url.ACCION_BORRAR:
                    borrar(bean);
                    break;
                default:
                    break;
            }
            cargas(bean);
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    private void listar(InformeBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getInformeRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getInformeRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(InformeBean bean) {
        try {
            bean.setObjeto(getInformeRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(InformeBean bean) {
        try {
            bean.setObjeto(new Informe());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(InformeBean bean) {
        try {
            bean.setObjeto(getInformeRemoto().consultar(bean.getObjeto().getId()));
            bean.getObjeto().setListaCampos(getInformeRemoto().consultarListaCampos(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(InformeBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            bean.getObjeto().setId(getInformeRemoto().insertar(bean.getObjeto()));
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(InformeBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getInformeRemoto().actualizar(bean.getObjeto());
            getInformeRemoto().campoActualizacionMasiva(bean.getObjeto().getListaCampos());
            bean.addMensaje("Se actualizó el registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(InformeBean bean) {
        try {
            bean.setObjeto(getInformeRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(InformeBean bean) {
        try {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    bean.setListaBasesDatos(getBaseDatosRemoto().consultarTodas());
                    break;
                default:
                    break;
            }
        } catch (Exception ex) {

        }
    }

}
