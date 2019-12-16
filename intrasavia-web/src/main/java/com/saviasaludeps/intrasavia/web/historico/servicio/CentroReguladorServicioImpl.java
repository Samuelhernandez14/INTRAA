/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliado;
import com.saviasaludeps.intrasavia.dominio.historico.CrContacto;
import com.saviasaludeps.intrasavia.dominio.historico.CrContactoDatoClinico;
import com.saviasaludeps.intrasavia.dominio.historico.HistDescarga;
import com.saviasaludeps.intrasavia.negocio.administracion.HistDescargasRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.historico.CentroReguladorRemoto;
import com.saviasaludeps.intrasavia.negocio.historico.CentroReguladorRemoto;
import com.saviasaludeps.intrasavia.web.historico.bean.AutorizacionBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.historico.bean.CentroReguladorBean;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class CentroReguladorServicioImpl extends AccionesBO implements CentroReguladorServicioIface {

    private CentroReguladorRemoto getCentroReguladorRemotoHistorico() throws Exception {
        return (CentroReguladorRemoto) RemotoEJB.getEJBRemotoHistorico("CentroReguladorServicio", CentroReguladorRemoto.class.getName());
    }

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    private HistDescargasRemoto getHistDescargasRemoto() throws Exception {
        return (HistDescargasRemoto) RemotoEJB.getEJBRemoto("HistDescargasServicio", HistDescargasRemoto.class.getName());
    }

    @Override
    public void Accion(CentroReguladorBean bean) {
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
                    ver(bean);
                    break;
                case Url.ACCION_ADICIONAL_2:
                    ver(bean);
                    break;
                case Url.ACCION_ADICIONAL_3:
                    break;
                case Url.ACCION_ADICIONAL_4:
                    extraerList(bean);
                    break;
                case Url.ACCION_ADICIONAL_5:
                    extraer(bean);
                    break;
                case Url.ACCION_ADICIONAL_6:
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

    private void listar(CentroReguladorBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getCentroReguladorRemotoHistorico().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getCentroReguladorRemotoHistorico().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(CentroReguladorBean bean) {
        try {
            bean.setObjeto(getCentroReguladorRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(CentroReguladorBean bean) {
        try {
            bean.setObjeto(new CrContactoDatoClinico());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(CentroReguladorBean bean) {
        try {
            bean.setObjeto(getCentroReguladorRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(CentroReguladorBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getCentroReguladorRemotoHistorico().insertar(bean.getObjeto());
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(CentroReguladorBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getCentroReguladorRemotoHistorico().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(CentroReguladorBean bean) {
        try {
            bean.setObjeto(getCentroReguladorRemotoHistorico().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void extraer(CentroReguladorBean bean) {
        try {
            if (!getHistDescargasRemoto().existeRegistro(bean.getParamConsulta())) {
                HistDescarga histDescarga = new HistDescarga();
                histDescarga.setUsuariosId(new Usuario(bean.getParamConsulta().getUsuarioId()));
                histDescarga.setTipo((int) bean.getParamConsulta().getParametroConsulta3());
                histDescarga.setEstado(1);
                histDescarga.setFechaHoraInicio(new Date());
                histDescarga.setResgistrosTotal(getCentroReguladorRemotoHistorico().consultarCantidadLista(bean.getParamConsulta()));
                int id = getHistDescargasRemoto().insertar(histDescarga);
                histDescarga.setId(id);
                bean.getParamConsulta().setParametroConsulta4(histDescarga);
                getCentroReguladorRemotoHistorico().extracion(bean.getParamConsulta());
            } else {
                bean.addError("Esta en ejecución una extracción");
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void extraerList(CentroReguladorBean bean) {
        try {
            bean.setListaDescargas(getHistDescargasRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cancelarExtraer(CentroReguladorBean bean) {
        try {
            getHistDescargasRemoto().actualizar(bean.getObjetoDescarga());
            bean.addMensaje("Se cancelo la extracción de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(CentroReguladorBean bean) {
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
    public void cargaInial(CentroReguladorBean bean) {
        try {
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipoValor(Maestro.TIPO_DOCUMENTO));
        } catch (Exception ex) {
        }
    }

}
