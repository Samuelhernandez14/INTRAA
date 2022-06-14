/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestroTipo;
import com.saviasaludeps.intrasavia.dominio.historico.CtCtcMedicamento;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.historico.CtcRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.historico.bean.CtcMedicamentosBean;

/**
 *
 * @author Fabian Coronel
 */
public class CtcMedicamentosServicioImpl extends AccionesBO implements CtcMedicamentosServicioIface {

    private CtcRemoto getCtcRemotoHistorico() throws Exception {
        return (CtcRemoto) RemotoEJB.getEJBRemotoHistorico("CtcServicio", CtcRemoto.class.getName());
    }
    
    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    @Override
    public void Accion(CtcMedicamentosBean bean) {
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

    private void listar(CtcMedicamentosBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getCtcRemotoHistorico().consultarCantidadListaMedicamentos(bean.getParamConsulta()));
            bean.setRegistros(getCtcRemotoHistorico().consultarListaMedicamentos(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(CtcMedicamentosBean bean) {
        
    }

    private void crear(CtcMedicamentosBean bean) {
        try {
            bean.setObjeto(new CtCtcMedicamento());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(CtcMedicamentosBean bean) {
        
    }

    private void guardar(CtcMedicamentosBean bean) {
        
    }

    private void modificar(CtcMedicamentosBean bean) {
        
    }

    private void borrar(CtcMedicamentosBean bean) {
        
    }

    private void cargas(CtcMedicamentosBean bean) {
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
    public void cargaInial(CtcMedicamentosBean bean) {
        try {
           bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.GN_TIPO_DOCUMENTO));
           bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipoValor(GnMaestroTipo.GN_TIPO_DOCUMENTO));
           bean.setListaTiposGenero(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.GN_SEXO));
           bean.setHashTiposGenero(getMaestroRemoto().consultarHashPorTipoValor(GnMaestroTipo.GN_SEXO));
        } catch (Exception ex) {
        }
    }


}
