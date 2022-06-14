/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestroTipo;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.historico.AuAnexo4Obj;
import com.saviasaludeps.intrasavia.dominio.historico.HistDescarga;
import com.saviasaludeps.intrasavia.negocio.administracion.HistDescargasRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.historico.AutorizacionRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.historico.bean.AutorizacionBean;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class AutorizacionServicioImpl extends AccionesBO implements AutorizacionServicioIface {

    private AutorizacionRemoto getAutorizacionRemotoHistorico() throws Exception {
        return (AutorizacionRemoto) RemotoEJB.getEJBRemotoHistorico("AutorizacionServicio", AutorizacionRemoto.class.getName());
    }

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    private HistDescargasRemoto getHistDescargasRemoto() throws Exception {
        return (HistDescargasRemoto) RemotoEJB.getEJBRemoto("HistDescargasServicio", HistDescargasRemoto.class.getName());
    }

    @Override
    public void Accion(AutorizacionBean bean) {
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
                    extraerList(bean);
                    break;
                case Url.ACCION_ADICIONAL_2:
                    break;
                case Url.ACCION_ADICIONAL_3:
                    extraer(bean);
                    break;
                case Url.ACCION_ADICIONAL_4:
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

    private void listar(AutorizacionBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getAutorizacionRemotoHistorico().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getAutorizacionRemotoHistorico().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(AutorizacionBean bean) {
        try {
            bean.setObjeto(getAutorizacionRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(AutorizacionBean bean) {
        try {
            bean.setObjeto(new AuAnexo4Obj());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(AutorizacionBean bean) {
        try {
            bean.setObjeto(getAutorizacionRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(AutorizacionBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getAutorizacionRemotoHistorico().insertar(bean.getObjeto());
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(AutorizacionBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getAutorizacionRemotoHistorico().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(AutorizacionBean bean) {
        try {
            bean.setObjeto(getAutorizacionRemotoHistorico().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(AutorizacionBean bean) {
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
    public void cargaInial(AutorizacionBean bean) {
        try {
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.GN_TIPO_DOCUMENTO));
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipoValor(GnMaestroTipo.GN_TIPO_DOCUMENTO));
        } catch (Exception ex) {
        }
    }

    private void extraer(AutorizacionBean bean) {
        try {
            if (!getHistDescargasRemoto().existeRegistro(bean.getParamConsulta())) {
                HistDescarga histDescarga = new HistDescarga();
                histDescarga.setUsuariosId(new Usuario(bean.getParamConsulta().getUsuarioId()));
                histDescarga.setTipo((int) bean.getParamConsulta().getParametroConsulta3());
                histDescarga.setEstado(1);
                histDescarga.setFechaHoraInicio(new Date());
                histDescarga.setResgistrosTotal(getAutorizacionRemotoHistorico().consultarCantidadLista(bean.getParamConsulta()));
                int id = getHistDescargasRemoto().insertar(histDescarga);
                histDescarga.setId(id);
                bean.getParamConsulta().setParametroConsulta4(histDescarga);
                getAutorizacionRemotoHistorico().extracion(bean.getParamConsulta());
            } else {
                bean.addError("Esta en ejecución una extracción");
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void extraerList(AutorizacionBean bean) {
        try {
            bean.setListaDescargas(getHistDescargasRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void cancelarExtraer(AutorizacionBean bean) {
        try {
            getHistDescargasRemoto().actualizar(bean.getObjetoDescarga());
            bean.addMensaje("Se cancelo la extracción de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

}
