/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;

import com.saviasaludeps.intrasavia.dominio.historico.CmCuentaMedica;
import com.saviasaludeps.intrasavia.negocio.historico.CuentaMedicaRemoto;
import com.saviasaludeps.intrasavia.web.historico.bean.CuentaMedicaBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;

/**
 *
 * @author Fabian Coronel
 */
public class CuentaMedicaServicioImpl extends AccionesBO implements CuentaMedicaServicioIface {

    private CuentaMedicaRemoto getCuentaMedicaRemotoHistorico() throws Exception {
        return (CuentaMedicaRemoto) RemotoEJB.getEJBRemotoHistorico("CuentaMedicaServicio", CuentaMedicaRemoto.class.getName());
    }

   

    @Override
    public void Accion(CuentaMedicaBean bean) {
        if (super.ValidarSesion(bean)) {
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
                case Url.ACCION_ADICIONAL_1:
                    verGlosas(bean);
                    break;
                case Url.ACCION_ADICIONAL_2:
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

    private void listar(CuentaMedicaBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getCuentaMedicaRemotoHistorico().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getCuentaMedicaRemotoHistorico().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(CuentaMedicaBean bean) {
        try {
            bean.setObjeto(getCuentaMedicaRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void verGlosas(CuentaMedicaBean bean) {
        try {
            bean.setObjeto(getCuentaMedicaRemotoHistorico().consultarGlosas(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(CuentaMedicaBean bean) {
        try {
            bean.setObjeto(new CmCuentaMedica());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(CuentaMedicaBean bean) {
        try {
            bean.setObjeto(getCuentaMedicaRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(CuentaMedicaBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getCuentaMedicaRemotoHistorico().insertar(bean.getObjeto());
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(CuentaMedicaBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getCuentaMedicaRemotoHistorico().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(CuentaMedicaBean bean) {
        try {
            bean.setObjeto(getCuentaMedicaRemotoHistorico().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void cargas(CuentaMedicaBean bean) {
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
    public void cargaInial(CuentaMedicaBean bean) {
        try { 
            
        } catch (Exception ex) {
        }
    }


}
