/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.externo.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsAdjunto;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsAfiliado;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.externo.AfiliadoActualizacionRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;

import com.saviasaludeps.intrasavia.dominio.webservices.Afiliado;
import com.saviasaludeps.intrasavia.web.utilidades.UtilsRest;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsSolicitud;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsZona;
import com.saviasaludeps.intrasavia.negocio.administracion.UbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsSolicitudRemoto;
import com.saviasaludeps.intrasavia.web.externo.bean.SolicitudAutorizacionBean;
import com.saviasaludeps.intrasavia.web.utilidades.Util;
import com.saviasaludeps.intrasavia.web.utilidades.Validacion;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Fabian Coronel
 */
public class SolicitudAutorizacionServicioImpl extends AccionesBO implements SolicitudAutorizacionServicioIface {

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }
    
    private GsSolicitudRemoto getGsSolicitudRemoto() throws Exception {
        return (GsSolicitudRemoto) RemotoEJB.getEJBRemoto("GsSolicitudServicio", GsSolicitudRemoto.class.getName());
    }
     
    private UbicacionRemoto getUbicacionRemoto() throws Exception {
        return (UbicacionRemoto) RemotoEJB.getEJBRemoto("UbicacionServicio", UbicacionRemoto.class.getName());
    }

    @Override
    public void Accion(SolicitudAutorizacionBean bean) {
        switch (bean.getAccion()) {
            case SolicitudAutorizacionBean.ACCION_BUSCAR_AFILLIADO_SERVICE:
                consultarAfiliado(bean);
                break;
            case SolicitudAutorizacionBean.ACCION_GUARDAR:
                guardarSolicitud(bean);
                break;
//            case SolicitudAutorizacionBean.ACCION_GUARDAR_AFILIADO_SERVICE:
//                guardarAfiliado(bean);
//                break;
            default:
                break;
        }
    }

    private void consultarAfiliado(SolicitudAutorizacionBean bean) {
        try {
            Afiliado afiliado = UtilsRest.consultarUsuarioServicioGet(
                    bean.getObjeto().getGsAfiliado().getDocumentoTipo(),
                    bean.getObjeto().getGsAfiliado().getDocumentoNumero()
                  );
            
            if (Validacion.validarFechaNacimientoPorHabeasData(afiliado.getFechaNacimiento(),
                    bean.getObjeto().getGsAfiliado().getFechaNacimiento())) {
                bean.setHabilitarSeccionResultados(true);
                castEntidadAfiliado(afiliado, bean);
            } else {
                bean.setHabilitarSeccionResultados(false);
                bean.addMensaje("Los datos proporcionados no arrojan resultados.");
            }
        } catch (Exception e) {
            bean.addError("Error consultar afiliado : " + e.getMessage());
        }
    }
    
    private void guardarSolicitud(SolicitudAutorizacionBean bean) {
//        bean.getObjeto().setContactoTelefono("");
//        bean.getObjeto().setContactoCelular("");
//        bean.getObjeto().setContactoCorreoElectronico("");
//        bean.getObjeto().setAdjuntoDocumento(null);
//        bean.getObjeto().setAdjuntoHistoriaClinica(null);
        bean.getObjeto().setNombre("");
        bean.getObjeto().setDescripcion("");
        bean.getObjeto().setObservacion("");
//        bean.getObjeto().setEstado(0);
//        bean.getObjeto().setNotificacion(0); --no se
//        bean.getObjeto().setRespuestaReferencia(""); no se
        bean.getObjeto().setFechaHoraCrea(new Date());
        bean.getObjeto().setFechaHoraAtiende(null);
        bean.getObjeto().setUsuarioAtiende(null);
//        bean.getObjeto().setFechaHoraFinaliza(null);
//        bean.getObjeto().setUsuarioFinaliza("");
        bean.getObjeto().setGsZona(null);
//        bean.getObjeto().setGsAfiliado(new GsAfiliado());
//        bean.getObjeto().setUsuario(bean.get); -- no se 
//        bean.getObjeto().setTramiteInterno(false);
//        bean.getObjeto().setAdjuntoDocumento(null);
//        bean.getObjeto().setAdjuntoHistoriaClinica(null);
//        bean.getObjeto().setAdjuntoFormula(null);
//        bean.getObjeto().setEnviarMensaje(false);
//        bean.getObjeto().setEnviarCorreo(false);
//        GsAfiliado;
        
//        GsAdjunto;
        try {
            Integer idSolicitud = getGsSolicitudRemoto().insertar(bean.getObjeto());
            
            StringBuilder nombreDestino = new StringBuilder();
            
            nombreDestino.append(bean.getObjeto().getTipo());
            nombreDestino.append("_");
            nombreDestino.append(bean.getObjeto().getGsAfiliado().getDocumentoNumero());
            nombreDestino.append("_");
//            nombreDestino.append(Util.reemplazarCaracteresEspeciales(getContratoRemoto().consultar(bean.getObjeto().getId()).getNumero().trim()));
            
            if (idSolicitud != null && idSolicitud != 0) {
                bean.addMensaje("El registro se guardo correctamente");
            } else {
                bean.addError("Error al guardar.");
            }
            
        } catch (Exception ex) {
            Logger.getLogger(SolicitudAutorizacionServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
//    private void guardarAfiliado(AfiliadoActualizacionBean bean) {
//        try {
//            if ( validarAusenciaAfiliadoEnDB(bean) ) {
//                bean.getObjeto().setTerminalCrea(bean.getIpTerminalCrea());
//                bean.getObjeto().setUsuarioCrea(bean.getUserCrea());
//                bean.getObjeto().setFechaHoraCrea(new Date());
//                getAfiliadoActualizacionRemoto().insertar(bean.getObjeto());
//                bean.addMensaje("Se creo un registro de manera exitosa del afiliado");
//            } else {
//                bean.addMensaje("El afiliado ya se encuentra registrado en la tabla");
//            }
//           
//        } catch (Exception e) {
//            bean.addError("Error al guardar un afiliado :" + e.getMessage());
//        }
//    }
    
//    private  List<AfiliadoActualizacion> consultarAfiliadoActualizado(AfiliadoActualizacionBean bean){
//        List<AfiliadoActualizacion> afiliadoActualidado = new ArrayList<>();
//        try {
//            armarParametroConsultaAfiliadoActualizado(bean);
//            afiliadoActualidado = getAfiliadoActualizacionRemoto().consultarLista(bean.getParamConsulta());
//        } catch (Exception e) {
//            bean.addError("Error al busca afiliado actualizado en DB:" + e.getMessage());
//        }
//        return afiliadoActualidado;
//    }
    
             
    @Override
    public void cargaInicial(SolicitudAutorizacionBean bean) {
        try {
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setUbicaciones(getUbicacionRemoto().consultarHijosSegunIdPadre(SolicitudAutorizacionBean.
                    IDENTIFICADOR_DEPARTMENTO_POR_DEFECTO));
            bean.setUbicacionesRecursiva(getUbicacionRemoto().consultarMunicipiosSegunIdPadre(SolicitudAutorizacionBean.
                    IDENTIFICADOR_DEPARTMENTO_POR_DEFECTO));          
        } catch (Exception ex) {
             bean.addError("Error carga inicial : "+ ex.getMessage());
        }
    }
    
    private void  castEntidadAfiliado(Afiliado afiliadoService, SolicitudAutorizacionBean bean) {
       
        GsSolicitud autorizacion = bean.getObjeto();
        autorizacion.getGsAfiliado().setPrimerNombre(afiliadoService.getPrimerNombre());
        autorizacion.getGsAfiliado().setSegundoNombre(afiliadoService.getSegundoNombre());
        autorizacion.getGsAfiliado().setPrimerApellido(afiliadoService.getPrimerApellido());
        autorizacion.getGsAfiliado().setSegundoApellido(afiliadoService.getSegundoApellido());
        autorizacion.getGsAfiliado().setFechaNacimiento(afiliadoService.getFechaNacimiento());
//        autorizacion.set setDepartamentoAfiliacion(afiliadoService.getDepartamentoEs());
//        autorizacion.setMunicipioAfiliacion(afiliadoService.getCiudadDescripcion());
//        autorizacion.setEstadoAfiliacion(afiliadoService.getEstadoAfiliadoDescripcion());
//        autorizacion.getGsAfiliado().set setContratoAfiliado(afiliadoService.getContratoAfiliado());
        autorizacion.setGsZona(new GsZona());
        autorizacion.getGsZona().setDescripcion(afiliadoService.getZonaDescripcion());
//        autorizacion.s setCodigoZona(afiliadoService.getCodigoZona());
//        autorizacion.setContratoAfiliado(afiliadoService.getContratoAfiliado());
        autorizacion.getGsAfiliado().setSexo(afiliadoService.getSexoDescripcion());
//        autorizacion.setDescripcionSexo(afiliadoService.getSexoDescripcion());
     }
    
//    private boolean validarAusenciaAfiliadoEnDB(SolicitudAutorizacionBean bean) {
//        return consultarAfiliadoActualizado(bean).size() <= 0;
//    }

//    private void armarParametroConsultaAfiliadoActualizado(SolicitudAutorizacionBean bean) {
//        Map<String, Object> filtros = new HashMap<>();
//        bean.getParamConsulta().setFiltros(filtros);
//        bean.getParamConsulta().getFiltros().put("contratoAfiliado", bean.getObjeto().getContratoAfiliado());
//        bean.getParamConsulta().getFiltros().put("direccion", bean.getObjeto().getDireccionAfiliado());
//    }
    
}
