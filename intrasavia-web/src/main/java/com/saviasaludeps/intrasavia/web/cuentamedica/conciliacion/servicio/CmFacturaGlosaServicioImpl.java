/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio;


import com.saviasaludeps.intrasavia.negocio.administracion.UbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmFacturaGlosaRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsAdjuntoRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsGestionRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsSolicitudRemoto;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean.CmFacturaGlosaBean;

/**
 *
 * @author raul-palacios
 */
public class CmFacturaGlosaServicioImpl extends AccionesBO implements CmFacturaGlosaServicioIface {
    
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
    
    private CmFacturaGlosaRemoto getCmFacturaGlosaRemoto() throws Exception {
        return (CmFacturaGlosaRemoto) RemotoEJB.getEJBRemoto("CmFacturaGlosaServicio", CmFacturaGlosaRemoto.class.getName());
    }
    
    @Override
    public void Accion(CmFacturaGlosaBean bean) {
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
                    switch (bean.getDoAccion()) {
                          case Url.ACCION_LISTAR:
                              verGlosas(bean);
                            break;
                            case Url.ACCION_VER:
                              verRespuestasGlosa(bean);
                            break;
                    }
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
    
    private void listar(CmFacturaGlosaBean bean) {
        try {
            bean.getParamConsulta().setParametroConsulta4(bean.isHabilitarBusquedaMuliUsuario());
            bean.getParamConsulta().setCantidadRegistros(getCmFacturaGlosaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getCmFacturaGlosaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
     private void listarDetalles(CmFacturaGlosaBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getCmFacturaGlosaRemoto().consultarCantidadListaDetalles(bean.getParamConsulta()));
            bean.setRegistrosDetalles(getCmFacturaGlosaRemoto().consultarListaDetalles(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
     
     private void verRespuestasGlosa(CmFacturaGlosaBean bean) {
        try {
            bean.setObjeto( getCmFacturaGlosaRemoto().consultar(bean.getObjeto().getId()) );
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
     
    private void ver(CmFacturaGlosaBean bean) {
        try {
            bean.setObjeto( getCmFacturaGlosaRemoto().consultar(bean.getObjeto().getId()) );
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
     private void verGlosas(CmFacturaGlosaBean bean) {
        try {
            bean.setObjeto( getCmFacturaGlosaRemoto().consultar(bean.getObjeto().getId()) );
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
 
    
    @Override
    public void cargaInial(CmFacturaGlosaBean bean) {
        try {
            bean.setUbicacionesRecursiva(getUbicacionRemoto().consultarMunicipios());
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }
    
}
