/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.historico.CoContratoIps;
import com.saviasaludeps.intrasavia.dominio.historico.HistDescarga;
import com.saviasaludeps.intrasavia.negocio.administracion.HistDescargasRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.historico.bean.ContratoIpsBean;
import com.saviasaludeps.intrasavia.negocio.historico.ContratoIpsRemoto;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class ContratoIpsServicioImpl extends AccionesBO implements ContratoIpsServicioIface {

    private ContratoIpsRemoto getContratoRemotoHistorico() throws Exception {
        return (ContratoIpsRemoto) RemotoEJB.getEJBRemotoHistorico("ContratoIpsServicio", ContratoIpsRemoto.class.getName());
    }

    private HistDescargasRemoto getHistDescargasRemoto() throws Exception {
        return (HistDescargasRemoto) RemotoEJB.getEJBRemoto("HistDescargasServicio", HistDescargasRemoto.class.getName());
    }

    @Override
    public void Accion(ContratoIpsBean bean) {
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
                    verDetalle(bean);
                    break;
                case Url.ACCION_ADICIONAL_2:
                    ver(bean);
                    break;
                case Url.ACCION_ADICIONAL_3:
                    ver(bean);
                    break;
                case Url.ACCION_ADICIONAL_4:
                    ver(bean);
                    break;
                case Url.ACCION_ADICIONAL_5:
                    ver(bean);
                    break;
                case Url.ACCION_ADICIONAL_6:
                    ver(bean);
                    break;
                case Url.ACCION_ADICIONAL_8:
                    extraerList(bean);
                    break;
                case Url.ACCION_ADICIONAL_9:
                    extraer(bean);
                    break;
                case Url.ACCION_ADICIONAL_10:
                    cancelarExtraer(bean);
                    break;
                default:
                    break;
            }
            cargas(bean);
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    private void listar(ContratoIpsBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getContratoRemotoHistorico().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getContratoRemotoHistorico().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(ContratoIpsBean bean) {
        try {
            bean.setObjeto(getContratoRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void verDetalle(ContratoIpsBean bean) {
        try {
            bean.setObjeto(getContratoRemotoHistorico().consultarDetalle(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(ContratoIpsBean bean) {
        try {
            bean.setObjeto(new CoContratoIps());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(ContratoIpsBean bean) {
        try {
            bean.setObjeto(getContratoRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(ContratoIpsBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getContratoRemotoHistorico().insertar(bean.getObjeto());
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(ContratoIpsBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getContratoRemotoHistorico().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(ContratoIpsBean bean) {
        try {
            bean.setObjeto(getContratoRemotoHistorico().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void extraer(ContratoIpsBean bean) {
        try {
            if (!getHistDescargasRemoto().existeRegistro(bean.getParamConsulta())) {
                HistDescarga histDescarga = new HistDescarga();
                histDescarga.setUsuariosId(new Usuario(bean.getParamConsulta().getUsuarioId()));
                histDescarga.setTipo((int) bean.getParamConsulta().getParametroConsulta3());
                histDescarga.setEstado(1);
                histDescarga.setFechaHoraInicio(new Date());
                histDescarga.setResgistrosTotal(getContratoRemotoHistorico().consultarCantidadLista(bean.getParamConsulta()));
                int id = getHistDescargasRemoto().insertar(histDescarga);
                histDescarga.setId(id);
                bean.getParamConsulta().setParametroConsulta4(histDescarga);
                getContratoRemotoHistorico().extracion(bean.getParamConsulta());
            } else {
                bean.addError("Esta en ejecución una extracción");
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void extraerList(ContratoIpsBean bean) {
        try {
            bean.setListaDescargas(getHistDescargasRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cancelarExtraer(ContratoIpsBean bean) {
        try {
            getHistDescargasRemoto().actualizar(bean.getObjetoDescarga());
            bean.addMensaje("Se cancelo la extracción de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(ContratoIpsBean bean) {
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
    public void cargaInial(ContratoIpsBean bean) {
        try {

        } catch (Exception ex) {
        }
    }

}
