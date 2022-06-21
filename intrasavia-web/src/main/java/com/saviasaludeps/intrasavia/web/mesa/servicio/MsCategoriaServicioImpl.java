/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.mesa.servicio;

import com.saviasaludeps.intrasavia.dominio.mesa.MsCategoria;
import com.saviasaludeps.intrasavia.negocio.mesa.MsCategoriaRemoto;
import com.saviasaludeps.intrasavia.web.mesa.bean.MsCategoriaBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;

/**
 *
 * @author sgiraldov
 */
public class MsCategoriaServicioImpl extends AccionesBO implements MsCategoriaServicioIface {
    
    private MsCategoriaRemoto getMsCategoriaRemoto() throws Exception {
        return (MsCategoriaRemoto) RemotoEJB.getEJBRemoto("MsCategoriaServicio", MsCategoriaRemoto.class.getName());
    }

    @Override
    public void Accion(MsCategoriaBean bean) {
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
    public void cargaInicial(MsCategoriaBean bean) {
        try {
        } catch (Exception e) {
        }
    }

    private void listar(MsCategoriaBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getMsCategoriaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getMsCategoriaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError("Hubo un error al listar, favor contactar al adminitrador");
        }
    }

    private void ver(MsCategoriaBean bean) {
        try {
            bean.setObjeto(getMsCategoriaRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError("Hubo un error al ver, favor contactar al adminitrador");
        }
    }

    private void crear(MsCategoriaBean bean) {
        try {
            bean.setObjeto(new MsCategoria());
            bean.getObjeto().setActivo(true);
        } catch (Exception e) {
            bean.addError("Hubo un error al crear, favor contactar con el adminitrador");
        }
    }

    private void guardar(MsCategoriaBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getMsCategoriaRemoto().insertar(bean.getObjeto());
        } catch (Exception e) {
            bean.addError("Hubo un error guardando, favor contactar al adminitrador");
        }
    }

    private void editar(MsCategoriaBean bean) {
        try {
            bean.setObjeto(getMsCategoriaRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError("Hubo un error al editar, favor contactar con el adminitrador");
        }
    }

    private void modificar(MsCategoriaBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getMsCategoriaRemoto().actualizar(bean.getObjeto());
        } catch (Exception e) {
            bean.addError("Hubo un error al modificar, favor contactar con el adminitrador");
        }
    }

    private void borrar(MsCategoriaBean bean) {
        try {
            bean.setObjeto(getMsCategoriaRemoto().eliminar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError("Hubo un error al borrar, favor contactar con el adminitrador");
        }
    }
    
}
