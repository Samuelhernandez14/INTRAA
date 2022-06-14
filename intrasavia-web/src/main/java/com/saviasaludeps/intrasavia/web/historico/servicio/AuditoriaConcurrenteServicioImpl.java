/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestroTipo;
import com.saviasaludeps.intrasavia.dominio.historico.AcAuditoria;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.historico.AuditoriaConcurrenteRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.historico.bean.AuditoriaConcurrenteBean;

/**
 *
 * @author Fabian Coronel
 */
public class AuditoriaConcurrenteServicioImpl extends AccionesBO implements AuditoriaConcurrenteServicioIface {

    private AuditoriaConcurrenteRemoto getAuditoriaRemotoHistorico() throws Exception {
        return (AuditoriaConcurrenteRemoto) RemotoEJB.getEJBRemotoHistorico("AuditoriaConcurrenteServicio", AuditoriaConcurrenteRemoto.class.getName());
    }
    
    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    @Override
    public void Accion(AuditoriaConcurrenteBean bean) {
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

    private void listar(AuditoriaConcurrenteBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getAuditoriaRemotoHistorico().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getAuditoriaRemotoHistorico().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(AuditoriaConcurrenteBean bean) {
        try {
            bean.setObjeto(getAuditoriaRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(AuditoriaConcurrenteBean bean) {
        try {
            bean.setObjeto(new AcAuditoria());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(AuditoriaConcurrenteBean bean) {
        try {
            bean.setObjeto(getAuditoriaRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(AuditoriaConcurrenteBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getAuditoriaRemotoHistorico().insertar(bean.getObjeto());
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(AuditoriaConcurrenteBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getAuditoriaRemotoHistorico().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(AuditoriaConcurrenteBean bean) {
        try {
            bean.setObjeto(getAuditoriaRemotoHistorico().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(AuditoriaConcurrenteBean bean) {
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
    public void cargaInial(AuditoriaConcurrenteBean bean) {
        try {
           bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.GN_TIPO_DOCUMENTO));
           bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipoValor(GnMaestroTipo.GN_TIPO_DOCUMENTO));
           bean.setListaTiposGenero(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.GN_SEXO));
           bean.setHashTiposGenero(getMaestroRemoto().consultarHashPorTipoValor(GnMaestroTipo.GN_SEXO));
        } catch (Exception ex) {
        }
    }


}
