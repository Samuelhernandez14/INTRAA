/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliados;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.web.aseguramiento.bean.AfiliadosBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;

/**
 *
 * @author Fabian Coronel
 */
public class AfiliadosServicioImpl extends AccionesBO implements AfiliadosServicioIface {

    private AfiliadoRemoto getAfiliadoRemotoHistorico() throws Exception {
        return (AfiliadoRemoto) RemotoEJB.getEJBRemoto("AfiliadoServicio", AfiliadoRemoto.class.getName());
    }
    
    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    @Override
    public void Accion(AfiliadosBean bean) {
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
                    verHistorialNovedades(bean);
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

    private void listar(AfiliadosBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getAfiliadoRemotoHistorico().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getAfiliadoRemotoHistorico().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(AfiliadosBean bean) {
        try {
            bean.setObjeto(getAfiliadoRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
     private void verHistorialNovedades(AfiliadosBean bean) {
        try {
            asignarParametroConsultaHistorialNovedad( bean );
            //bean.setListaHistorialNovedad(getAfiliadoRemotoHistorico().consultarHistorialNovedad(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
     
    private void crear(AfiliadosBean bean) {
        try {
            bean.setObjeto(new AsegAfiliados());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(AfiliadosBean bean) {
        try {
            bean.setObjeto(getAfiliadoRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(AfiliadosBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getAfiliadoRemotoHistorico().insertar(bean.getObjeto());
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(AfiliadosBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getAfiliadoRemotoHistorico().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(AfiliadosBean bean) {
        try {
            bean.setObjeto(getAfiliadoRemotoHistorico().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(AfiliadosBean bean) {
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
    public void cargaInial(AfiliadosBean bean) {
        try {
            // jyperez aca cargo las listas maestras
           bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_DOCUMENTO));
           bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipoValor(Maestro.TIPO_DOCUMENTO));
           bean.setListaTiposGenero(getMaestroRemoto().consultarPorTipo(Maestro.SEXO));
           bean.setHashTiposGenero(getMaestroRemoto().consultarHashPorTipoValor(Maestro.SEXO));
           bean.setListaEstadosAfiliacion(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_ESTADO_AFILIACION));
           bean.setHashEstadosAfiliacion(getMaestroRemoto().consultarHashPorTipoValor(Maestro.TIPO_ESTADO_AFILIACION));
        } catch (Exception ex) {
        }
    }
    
    private void asignarParametroConsultaHistorialNovedad(AfiliadosBean bean) {
        bean.getParamConsulta().setParametroConsulta1(bean.getObjeto().getId());
    }

}
