/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.mesa.servicio;

import com.saviasaludeps.intrasavia.dominio.mesa.MsServicio;
import com.saviasaludeps.intrasavia.negocio.mesa.MsServicioRemoto;
import com.saviasaludeps.intrasavia.web.mesa.bean.MsServicioBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;

/**
 *
 * @author sgiraldov
 */
public class MsServicioServicioImpl extends AccionesBO implements MsServicioServicioIface {
    
    private MsServicioRemoto getMsServicioRemoto() throws Exception {
        return (MsServicioRemoto) RemotoEJB.getEJBRemoto("MsServicioServicio", MsServicioRemoto.class.getName());
    }

    @Override
    public void Accion(MsServicioBean bean) {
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
                default:
                    break;
            }
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    @Override
    public void cargaInicial(MsServicioBean bean) {
        try {
        } catch (Exception e) {
        }
    }

    private void listar(MsServicioBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getMsServicioRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getMsServicioRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError("Hubo un error al listar, favor contactar al adminitrador");
        }
    }

    private void ver(MsServicioBean bean) {
        try {
            bean.setObjeto(getMsServicioRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError("Hubo un error al ver, favor contactar al adminitrador");
        }
    }

    private void crear(MsServicioBean bean) {
        try {
            bean.setObjeto(new MsServicio());
            bean.getObjeto().setActivo(true);
        } catch (Exception e) {
            bean.addError("Hubo un error al crear, favor contactar con el adminitrador");
        }
    }

    private void guardar(MsServicioBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getMsServicioRemoto().insertar(bean.getObjeto());
        } catch (Exception e) {
            bean.addError("Hubo un error guardando, favor contactar al adminitrador");
        }
    }

    private void editar(MsServicioBean bean) {
        try {
            bean.setObjeto(getMsServicioRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError("Hubo un error al editar, favor contactar con el adminitrador");
        }
    }

    private void modificar(MsServicioBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getMsServicioRemoto().actualizar(bean.getObjeto());
        } catch (Exception e) {
            bean.addError("Hubo un error al modificar, favor contactar con el adminitrador");
        }
    }

    private void borrar(MsServicioBean bean) {
        try {
            bean.setObjeto(getMsServicioRemoto().eliminar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError("Hubo un error al borrar, favor contactar con el adminitrador");
        }
    }
    
}
