/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.externo.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.externo.AfiliadoActualizacionRemoto;
import com.saviasaludeps.intrasavia.web.externo.bean.AfiliadoActualizacionBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;

import com.saviasaludeps.intrasavia.dominio.webservices.Afiliado;
import com.saviasaludeps.intrasavia.web.utilidades.UtilsRest;
import com.saviasaludeps.intrasavia.dominio.externo.AfiliadoActualizacion;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsAfiliado;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsSolicitud;
import com.saviasaludeps.intrasavia.negocio.administracion.UbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsAfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsSolicitudRemoto;
import com.saviasaludeps.intrasavia.web.externo.bean.SolicitudAfiliacionBean;
import com.saviasaludeps.intrasavia.web.utilidades.Validacion;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Fabian Coronel
 */
public class SolicitudAfiliacionServicioImpl extends AccionesBO implements SolicitudAfiliacionServicioIface {

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }
    
    private AfiliadoActualizacionRemoto getAfiliadoActualizacionRemoto() throws Exception {
        return (AfiliadoActualizacionRemoto) RemotoEJB.getEJBRemoto("AfiliadoActualizacionServicio", AfiliadoActualizacionRemoto.class.getName());
    }
     
    private UbicacionRemoto getUbicacionRemoto() throws Exception {
        return (UbicacionRemoto) RemotoEJB.getEJBRemoto("UbicacionServicio", UbicacionRemoto.class.getName());
    }
    
    private GsSolicitudRemoto getGsSolicitudRemoto() throws Exception {
        return (GsSolicitudRemoto) RemotoEJB.getEJBRemoto("GsSolicitudServicio", GsSolicitudRemoto.class.getName());
    }
    
     private GsAfiliadoRemoto getGsAfiliadoRemoto() throws Exception {
        return (GsAfiliadoRemoto) RemotoEJB.getEJBRemoto("GsAfiliadoServicio", GsAfiliadoRemoto.class.getName());
    }
    

    @Override
    public void Accion(SolicitudAfiliacionBean bean) {
        switch (bean.getAccion()) {
            case SolicitudAfiliacionBean.ACCION_BUSCAR_AFILLIADO_SERVICE:
                consultarAfiliado(bean);
                break;
            case SolicitudAfiliacionBean.ACCION_GUARDAR_AFILIADO_SERVICE:
                guardarAfiliado(bean);
                break;
            default:
                break;
        }
    }

    private void consultarAfiliado(SolicitudAfiliacionBean bean) {
        try {
            Afiliado afiliado = UtilsRest.consultarUsuarioServicioGet(
                    bean.getObjeto().getGsAfiliado().getDocumentoTipo(),
                    bean.getObjeto().getGsAfiliado().getDocumentoNumero()
                  );
            
            if ( Validacion.validarFechaNacimientoPorHabeasData(afiliado.getFechaNacimiento(),
                    bean.getObjeto().getGsAfiliado().getFechaNacimiento())) {
                castEntidadAfiliado(afiliado, bean);
            }
            bean.setHabilitarSeccionResultados(true);
        } catch (Exception e) {
            bean.addError("Error consultar afiliado : " + e.getMessage());
        }
    }
    
    private void guardarAfiliado(SolicitudAfiliacionBean bean) {
        try {
            //if ( validarAusenciaAfiliadoEnDB(bean) ) {
                
                GsAfiliado afiliado  = bean.getObjeto().getGsAfiliado();
                GsSolicitud solitud =  bean.getObjeto();
                int idAfiliado =  getGsAfiliadoRemoto().insertar(afiliado);
            
  
                solitud.setGsAfiliado(new GsAfiliado(idAfiliado));
                solitud.setUsuario(new Usuario(2));
                solitud.setTipo(GsSolicitud.TIPO_SOLICITUD_AFILIACION);
                solitud.setEstado(GsSolicitud.ESTADO_REGISTRADO);
                verificarTipoNotificacion(bean);

                solitud.setFechaHoraCrea(new Date());
                getGsSolicitudRemoto().insertar(solitud);
                
                //  bean.getObjeto().setTerminalCrea(bean.getIpTerminalCrea());
               //   bean.getObjeto().setUsuarioCrea(bean.getUserCrea());
               //   bean.getObjeto().setFechaHoraCrea(new Date());
               //getAfiliadoActualizacionRemoto().insertar(bean.getObjeto());
                bean.addMensaje("Se creo un registro de manera exitosa del afiliado");
            //} else {
            //    bean.addMensaje("El afiliado ya se encuentra registrado en la tabla");
            //}
           
        } catch (Exception e) {
            bean.addError("Error al guardar un afiliado :" + e.getMessage());
        }
    }
    
    private  List<AfiliadoActualizacion> consultarAfiliadoActualizado(SolicitudAfiliacionBean bean){
        List<AfiliadoActualizacion> afiliadoActualidado = new ArrayList<>();
        try {
            armarParametroConsultaAfiliadoActualizado(bean);
            afiliadoActualidado = getAfiliadoActualizacionRemoto().consultarLista(bean.getParamConsulta());
        } catch (Exception e) {
            bean.addError("Error al busca afiliado actualizado en DB:" + e.getMessage());
        }
        return afiliadoActualidado;
    }
    
    private void verificarTipoNotificacion(SolicitudAfiliacionBean bean) {
        GsSolicitud solicitud = bean.getObjeto();
        int tipoNotificacion = 0;
        if (bean.getNotificacionCorreo() && bean.getNotificacionSMS()) {
            tipoNotificacion = GsSolicitud.TIPO_NOTIFICACION_AMBOS;
        }

        if (!bean.getNotificacionCorreo() && !bean.getNotificacionSMS()) {
            tipoNotificacion = GsSolicitud.TIPO_NOTIFICACION_NINGUNA;
        }

        if (bean.getNotificacionCorreo() && !bean.getNotificacionSMS()) {
            tipoNotificacion = GsSolicitud.TIPO_NOTIFICACION_EMAIL;
        }

        if (!bean.getNotificacionCorreo() && bean.getNotificacionSMS()) {
            tipoNotificacion = GsSolicitud.TIPO_NOTIFICACION_SMS;
        }
        solicitud.setNotificacion(tipoNotificacion);
    }

             
    @Override
    public void cargaInicial(SolicitudAfiliacionBean bean) {
        try {
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setUbicaciones(getUbicacionRemoto().consultarHijosSegunIdPadre(AfiliadoActualizacionBean.
                    IDENTIFICADOR_DEPARTMENTO_POR_DEFECTO));
            bean.setUbicacionesRecursiva(getUbicacionRemoto().consultarMunicipiosSegunIdPadre(AfiliadoActualizacionBean.
                    IDENTIFICADOR_DEPARTMENTO_POR_DEFECTO));          
        } catch (Exception ex) {
             bean.addError("Error carga inicial : "+ ex.getMessage());
        }
    }
    
    private void  castEntidadAfiliado(Afiliado afiliadoService, SolicitudAfiliacionBean bean){
       
        /*
        SolicitudAfiliacion  afiliado = bean.getObjeto();
        afiliado.setPrimerNombre(afiliadoService.getPrimerNombre());
        afiliado.setSegundoNombre(afiliadoService.getSegundoNombre());
        afiliado.setPrimerApellido(afiliadoService.getPrimerApellido());
        afiliado.setSegundoApellido(afiliadoService.getSegundoApellido());
        afiliado.setFechaNacimiento(afiliadoService.getFechaNacimiento());
        afiliado.setDepartamentoAfiliacion(afiliadoService.getDepartamentoEs());
        afiliado.setMunicipioAfiliacion(afiliadoService.getCiudadDescripcion());
        afiliado.setEstadoAfiliacion(afiliadoService.getEstadoAfiliadoDescripcion());
        afiliado.setContratoAfiliado(afiliadoService.getContratoAfiliado());
        afiliado.setZona(afiliadoService.getZonaDescripcion());
        afiliado.setCodigoZona(afiliadoService.getCodigoZona());
        afiliado.setContratoAfiliado(afiliadoService.getContratoAfiliado());
        afiliado.setCodigoSexo(afiliadoService.getCodigoSexo());
        afiliado.setDescripcionSexo(afiliadoService.getSexoDescripcion());
        */
        
        GsAfiliado afiliado = bean.getObjeto().getGsAfiliado();
        afiliado.setPrimerNombre(afiliadoService.getPrimerNombre());
        afiliado.setSegundoNombre(afiliadoService.getSegundoNombre());
        afiliado.setPrimerApellido(afiliadoService.getPrimerApellido());
        afiliado.setSegundoApellido(afiliadoService.getSegundoApellido());
        afiliado.setFechaNacimiento(afiliadoService.getFechaNacimiento());

        
     }
    
    private boolean validarAusenciaAfiliadoEnDB(SolicitudAfiliacionBean bean) {
        return consultarAfiliadoActualizado(bean).size() <= 0;
    }

    private void armarParametroConsultaAfiliadoActualizado(SolicitudAfiliacionBean bean) {
        Map<String, Object> filtros = new HashMap<>();
        bean.getParamConsulta().setFiltros(filtros);
       // bean.getParamConsulta().getFiltros().put("contratoAfiliado", bean.getObjeto().getContratoAfiliado());
       // bean.getParamConsulta().getFiltros().put("direccion", bean.getObjeto().getDireccionAfiliado());
    }
    
}
