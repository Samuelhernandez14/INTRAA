/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.tutela.servicio;

import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.negocio.tutela.TutelaRemoto;
import com.saviasaludeps.intrasavia.negocio.reporteador.BaseDatosRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.tutela.bean.TutelaBean;

/**
 *
 * @author raul-palacios
 */
public class TutelaServicioImpl extends AccionesBO implements TutelaServicioIface {

    private static final int BASE_DATOS_TUTELAS = 2;

    private BaseDatosRemoto getBaseDatosRemoto() throws Exception {
        return (BaseDatosRemoto) RemotoEJB.getEJBRemoto("BaseDatosServicio", BaseDatosRemoto.class.getName());
    }

    private TutelaRemoto getTutelaRemotoExterno() throws Exception {
        return (TutelaRemoto) RemotoEJB.getEJBRemotoExterno("TutelaServicio", TutelaRemoto.class.getName());
    }

    @Override
    public void Accion(TutelaBean bean) {
        if (super.ValidarSesion(bean)) {
//            bean.getObjeto().setEmpresa(bean.getConexion().getEmpresa());
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    ver(bean);
                    break;
                default:
                    break;
            }
            cargas(bean);
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    private void listar(TutelaBean bean) {
        try {
            BaseDatos baseDatos = getBaseDatosRemoto().consultar(BASE_DATOS_TUTELAS);
            bean.getParamConsulta().setCantidadRegistros(getTutelaRemotoExterno().consultarCantidadLista(bean.getParamConsulta(), baseDatos));
            bean.setRegistros(getTutelaRemotoExterno().consultarLista(bean.getParamConsulta(), baseDatos));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(TutelaBean bean) {
        try {
            BaseDatos baseDatos = getBaseDatosRemoto().consultar(BASE_DATOS_TUTELAS);
            bean.setObjeto(getTutelaRemotoExterno().consultar(bean.getObjeto().getId(), baseDatos));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(TutelaBean bean) {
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
    public void cargaInial(TutelaBean bean) {
        try {
            BaseDatos baseDatos = getBaseDatosRemoto().consultar(BASE_DATOS_TUTELAS);
            bean.setHashEstados(getTutelaRemotoExterno().consultarEstados(baseDatos));
            bean.setHashProcesos(getTutelaRemotoExterno().consultarProcesos(baseDatos));
        } catch (Exception ex) {

        }
    }

}
