/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.pqrsf.servicio;

import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.negocio.pqrsf.PqrsfRemoto;
import com.saviasaludeps.intrasavia.negocio.reporteador.BaseDatosRemoto;
import com.saviasaludeps.intrasavia.web.pqrsf.bean.PqrsfBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
/**
 *
 * @author raul-palacios
 */
public class PqrsfServicioImpl extends AccionesBO implements PqrsfServicioIface {
    
    private static final int BASE_DATOS_PQRSF = 3;

    private BaseDatosRemoto getBaseDatosRemoto() throws Exception {
        return (BaseDatosRemoto) RemotoEJB.getEJBRemoto("BaseDatosServicio", BaseDatosRemoto.class.getName());
    }
    
    private PqrsfRemoto getPqrsfRemotoExterno() throws Exception {
        return (PqrsfRemoto) RemotoEJB.getEJBRemotoExterno("PqrsfServicio", PqrsfRemoto.class.getName());
    }

    @Override
    public void Accion(PqrsfBean bean) {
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

    private void listar(PqrsfBean bean) {
        try {
            BaseDatos baseDatos = getBaseDatosRemoto().consultar(BASE_DATOS_PQRSF);
            bean.getParamConsulta().setCantidadRegistros(getPqrsfRemotoExterno().consultarCantidadLista(bean.getParamConsulta(), baseDatos));
            bean.setRegistros(getPqrsfRemotoExterno().consultarLista(bean.getParamConsulta(), baseDatos));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(PqrsfBean bean) {
        try {
            BaseDatos baseDatos = getBaseDatosRemoto().consultar(BASE_DATOS_PQRSF);
            bean.setObjeto(getPqrsfRemotoExterno().consultar(bean.getObjeto().getId(), baseDatos));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    
    private void cargas(PqrsfBean bean) {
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
    public void cargaInial(PqrsfBean bean) {
        try {
            BaseDatos baseDatos = getBaseDatosRemoto().consultar(BASE_DATOS_PQRSF);
            bean.setHashEstados(getPqrsfRemotoExterno().consultarEstados(baseDatos));
            bean.setHashProcesos(getPqrsfRemotoExterno().consultarProcesos(baseDatos));
        } catch (Exception ex) {

        }
    }


}
