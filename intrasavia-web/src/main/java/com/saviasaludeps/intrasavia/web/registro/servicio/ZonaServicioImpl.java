/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.registro.servicio;

import com.saviasaludeps.intrasavia.web.registro.bean.ZonaBean;
import com.saviasaludeps.intrasavia.dominio.registro.Zona;
import com.saviasaludeps.intrasavia.negocio.registro.SedeRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.ZonaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;

/**
 *
 * @author raul-palacios
 */
public class ZonaServicioImpl extends AccionesBO implements ZonaServicioIface {

    private ZonaRemoto getZonaRemoto() throws Exception {
        return (ZonaRemoto) RemotoEJB.getEJBRemoto("ZonaServicio", ZonaRemoto.class.getName());
    }

    private SedeRemoto getSedeRemoto() throws Exception {
        return (SedeRemoto) RemotoEJB.getEJBRemoto("SedeServicio", SedeRemoto.class.getName());
    }

    @Override
    public void Accion(ZonaBean bean) {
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

    private void listar(ZonaBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getZonaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getZonaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(ZonaBean bean) {
        try {
            bean.setObjeto(getZonaRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(ZonaBean bean) {
        try {
            bean.setObjeto(new Zona());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(ZonaBean bean) {
        try {
            bean.setObjeto(getZonaRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(ZonaBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            bean.getObjeto().setId(getZonaRemoto().insertar(bean.getObjeto()));
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(ZonaBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getZonaRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó el registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(ZonaBean bean) {
        try {
            bean.setObjeto(getZonaRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(ZonaBean bean) {
        try {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    bean.setListaSedes(getSedeRemoto().consultarTodas(bean.getConexion().getEmpresa().getId()));
                    bean.setHashSedes(getSedeRemoto().consultarTodasHash(bean.getConexion().getEmpresa().getId()));
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    bean.setListaSedes(getSedeRemoto().consultarTodas(bean.getConexion().getEmpresa().getId()));
                    break;
                default:
                    break;
            }
        } catch (Exception ex) {

        }
    }

}
