/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresPrescripcionObj;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.historico.MipresRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.historico.bean.MipresBean;

/**
 *
 * @author Fabian Coronel
 */
public class MipresServicioImpl extends AccionesBO implements MipresServicioIface {

    private MipresRemoto getMipresRemotoHistorico() throws Exception {
        return (MipresRemoto) RemotoEJB.getEJBRemotoHistorico("MipresServicio", MipresRemoto.class.getName());
    }
    
    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    @Override
    public void Accion(MipresBean bean) {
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

    private void listar(MipresBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getMipresRemotoHistorico().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getMipresRemotoHistorico().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(MipresBean bean) {
        try {
            bean.setObjeto(getMipresRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(MipresBean bean) {
        try {
            bean.setObjeto(new CtMipresPrescripcionObj());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(MipresBean bean) {
        try {
            bean.setObjeto(getMipresRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(MipresBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getMipresRemotoHistorico().insertar(bean.getObjeto());
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(MipresBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getMipresRemotoHistorico().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(MipresBean bean) {
        try {
            bean.setObjeto(getMipresRemotoHistorico().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(MipresBean bean) {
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
    public void cargaInial(MipresBean bean) {
        try {
           bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_DOCUMENTO));
           bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipoValor(Maestro.TIPO_DOCUMENTO));
           bean.setListaTiposGenero(getMaestroRemoto().consultarPorTipo(Maestro.SEXO));
           bean.setHashTiposGenero(getMaestroRemoto().consultarHashPorTipoValor(Maestro.SEXO));
        } catch (Exception ex) {
        }
    }


}
