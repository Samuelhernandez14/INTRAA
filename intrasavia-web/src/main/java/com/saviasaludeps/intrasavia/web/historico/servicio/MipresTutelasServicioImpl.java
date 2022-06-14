/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestroTipo;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresPrescripcionTutela;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.historico.MipresRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.historico.bean.MipresTutelasBean;

/**
 *
 * @author Fabian Coronel
 */
public class MipresTutelasServicioImpl extends AccionesBO implements MipresTutelasServicioIface{

    private MipresRemoto getMipresRemotoHistorico() throws Exception {
        return (MipresRemoto) RemotoEJB.getEJBRemotoHistorico("MipresServicio", MipresRemoto.class.getName());
    }
    
    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    @Override
    public void Accion(MipresTutelasBean bean) {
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

    private void listar(MipresTutelasBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getMipresRemotoHistorico().consultarCantidadListaTutelas(bean.getParamConsulta()));
            bean.setRegistros(getMipresRemotoHistorico().consultarListaTutelas(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(MipresTutelasBean bean) {
        
    }

    private void crear(MipresTutelasBean bean) {
        try {
            bean.setObjeto(new CtMipresPrescripcionTutela());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(MipresTutelasBean bean) {
        
    }

    private void guardar(MipresTutelasBean bean) {
       
    }

    private void modificar(MipresTutelasBean bean) {
        
    }

    private void borrar(MipresTutelasBean bean) {
        
    }

    private void cargas(MipresTutelasBean bean) {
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
    public void cargaInial(MipresTutelasBean bean) {
        try {
           bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.GN_TIPO_DOCUMENTO));
           bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipoValor(GnMaestroTipo.GN_TIPO_DOCUMENTO));
           bean.setListaTiposGenero(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.GN_SEXO));
           bean.setHashTiposGenero(getMaestroRemoto().consultarHashPorTipoValor(GnMaestroTipo.GN_SEXO));
        } catch (Exception ex) {
        }
    }


}
