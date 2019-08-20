/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;

import com.saviasaludeps.intrasavia.web.gestion.servicio.*;
import com.saviasaludeps.intrasavia.dominio.gestion.Contrato;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.historico.ReConciliacionRecobro;
import com.saviasaludeps.intrasavia.dominio.historico.ReConciliacionRecobroDetalle;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.negocio.gestion.ContratoRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.negocio.historico.RecobroRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.ProveedorRemoto;
import com.saviasaludeps.intrasavia.web.historico.bean.RecobroBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class CuentasMedicasServicioImpl extends AccionesBO implements RecobroServicioIface {

    private RecobroRemoto getRecobrosRemotoHistorico() throws Exception {
        return (RecobroRemoto) RemotoEJB.getEJBRemotoHistorico("RecobroServicio", RecobroRemoto.class.getName());
    }

   

    @Override
    public void Accion(RecobroBean bean) {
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

    private void listar(RecobroBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getRecobrosRemotoHistorico().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getRecobrosRemotoHistorico().consultarLista(bean.getParamConsulta()));
            //bean.setFiltroXConciliacion(getRecobrosRemotoHistorico().filtoXconciliacion(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(RecobroBean bean) {
        try {
            bean.setObjeto(getRecobrosRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(RecobroBean bean) {
        try {
            bean.setObjeto(new ReConciliacionRecobroDetalle());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(RecobroBean bean) {
        try {
            bean.setObjeto(getRecobrosRemotoHistorico().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(RecobroBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getRecobrosRemotoHistorico().insertar(bean.getObjeto());
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(RecobroBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getRecobrosRemotoHistorico().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(RecobroBean bean) {
        try {
            bean.setObjeto(getRecobrosRemotoHistorico().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void cargas(RecobroBean bean) {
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
    public void cargaInial(RecobroBean bean) {
        try { 
            
        } catch (Exception ex) {
        }
    }


}
