/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio;

import com.saviasaludeps.intrasavia.negocio.administracion.UbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmFacturaConciliacionRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsAdjuntoRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsGestionRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsSolicitudRemoto;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean.CmFacturaConciliacionBean;

/**
 *
 * @author raul-palacios
 */
public class CmFacturaConciliacionServicioImpl extends AccionesBO implements CmFacturaConciliacionServicioIface {
    
    private GsSolicitudRemoto getGsSolicitudRemoto() throws Exception {
        return (GsSolicitudRemoto) RemotoEJB.getEJBRemoto("GsSolicitudServicio", GsSolicitudRemoto.class.getName());
    }
    
    private GsAdjuntoRemoto getGsAdjuntoRemoto() throws Exception {
        return (GsAdjuntoRemoto) RemotoEJB.getEJBRemoto("GsAdjuntoServicio", GsAdjuntoRemoto.class.getName());
    }
    
    private GsGestionRemoto getGsGestionRemoto() throws Exception {
        return (GsGestionRemoto) RemotoEJB.getEJBRemoto("GsGestionServicio", GsGestionRemoto.class.getName());
    }
    
    private UbicacionRemoto getUbicacionRemoto() throws Exception {
        return (UbicacionRemoto) RemotoEJB.getEJBRemoto("UbicacionServicio", UbicacionRemoto.class.getName());
    }
    
    private CmFacturaConciliacionRemoto getCmFacturaConciliacionRemoto() throws Exception {
        return (CmFacturaConciliacionRemoto) RemotoEJB.getEJBRemoto("CmFacturaConciliacionServicio", CmFacturaConciliacionRemoto.class.getName());
    }
    
    @Override
    public void Accion(CmFacturaConciliacionBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:          
                    break;
                case Url.ACCION_GUARDAR:
                    break;
                case Url.ACCION_EDITAR:
                    break;
                case Url.ACCION_MODIFICAR:
                    break;
                case Url.ACCION_BORRAR:

                    break;
                 case Url.ACCION_ADICIONAL_1:   
                    switch (bean.getDoAccion()) {
                          case Url.ACCION_VER:
                              ver(bean);
                            break;
                            case Url.ACCION_LISTAR:
                              listarDetalles(bean);
                            break;
                    }
                    break;
                case Url.ACCION_ADICIONAL_2:
                    break;
                case Url.ACCION_ADICIONAL_3:
                    break;
                default:
                    break;
            }
        } else {
            System.err.println("Sesion inactiva");
        }
    }
    
    private void listar(CmFacturaConciliacionBean bean) {
        try {
            bean.getParamConsulta().setParametroConsulta4(bean.isHabilitarBusquedaMuliUsuario());
            bean.getParamConsulta().setCantidadRegistros(getCmFacturaConciliacionRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getCmFacturaConciliacionRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void listarDetalles(CmFacturaConciliacionBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getCmFacturaConciliacionRemoto().consultarCantidadListaDetalles(bean.getParamConsulta()));
            bean.setRegistrosDetalles(getCmFacturaConciliacionRemoto().consultarListaDetalles(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void ver(CmFacturaConciliacionBean bean) {
        try {
          bean.setObjeto( getCmFacturaConciliacionRemoto().consultar(bean.getObjeto().getId()) ) ;
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
 
    
    @Override
    public void cargaInial(CmFacturaConciliacionBean bean) {
        try {
            bean.setUbicacionesRecursiva(getUbicacionRemoto().consultarMunicipios());
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }
    
}
