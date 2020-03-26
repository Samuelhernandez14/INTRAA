/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.externo.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsAdjunto;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsAfiliado;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsAsignacionUsuario;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsNotificacion;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;

import com.saviasaludeps.intrasavia.dominio.webservices.Afiliado;
import com.saviasaludeps.intrasavia.web.utilidades.UtilsRest;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsSolicitud;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsZona;
import com.saviasaludeps.intrasavia.negocio.administracion.UbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsAdjuntoRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsAfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsNotificacionRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsSolicitudRemoto;
import com.saviasaludeps.intrasavia.web.externo.bean.SolicitudAutorizacionBean;
import com.saviasaludeps.intrasavia.web.utilidades.PropApl;
import com.saviasaludeps.intrasavia.web.utilidades.Util;
import com.saviasaludeps.intrasavia.web.utilidades.Validacion;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.io.IOUtils;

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

    private GsAfiliadoRemoto getGsAfiliadoRemoto() throws Exception {
        return (GsAfiliadoRemoto) RemotoEJB.getEJBRemoto("GsAfiliadoServicio", GsAfiliadoRemoto.class.getName());
    }

    private GsAdjuntoRemoto getGsAdjuntoRemoto() throws Exception {
        return (GsAdjuntoRemoto) RemotoEJB.getEJBRemoto("GsAdjuntoServicio", GsAdjuntoRemoto.class.getName());
    }

    private UbicacionRemoto getUbicacionRemoto() throws Exception {
        return (UbicacionRemoto) RemotoEJB.getEJBRemoto("UbicacionServicio", UbicacionRemoto.class.getName());
    }
    
    private GsNotificacionRemoto getGsNotificacionRemoto() throws Exception {
        return (GsNotificacionRemoto) RemotoEJB.getEJBRemoto("GsNotificacionServicio", GsNotificacionRemoto.class.getName());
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
            default:
                break;
        }
    }

    private void consultarAfiliado(SolicitudAutorizacionBean bean) {
        try {
            String httpURL = PropApl.getInstance().get(PropApl.RUTA_SERVICIO_TOKEN);
            String usuario = PropApl.getInstance().get(PropApl.USUARIO_CONSUMO_SERVICIO_TOKEN);
            String contrasena = PropApl.getInstance().get(PropApl.PASSWORD_CONSUMO_SERVICIO_TOKEN);
            String httpURlAfiliado = PropApl.getInstance().get(PropApl.RUTA_SERVICIO_CONSUMO_AFILIADO);
            String token = UtilsRest.consumoTokenIntersavia(httpURL, usuario, contrasena);
            Afiliado afiliado = UtilsRest.consumeAfiliadoIntersavia(httpURlAfiliado, token,
                    bean.getObjeto().getGsAfiliado().getDocumentoTipo(),
                    bean.getObjeto().getGsAfiliado().getDocumentoNumero());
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
        try {
            String ruta = PropApl.getInstance().get(PropApl.RUTA_ADJUNTOS_SOLICITUDES);
            if (ruta == null || ruta.isEmpty()) {
                bean.addError("No esta configurada la ruta para los adjuntos de contratos");
                return;
            }
            int idAfiliado = getGsAfiliadoRemoto().insertar(bean.getObjeto().getGsAfiliado());
            if (idAfiliado == 0) {
                bean.addError("Error al guardar el afiliado.");
                return;
            }
            GsSolicitud gsSolicitud = new GsSolicitud();
            gsSolicitud.setContactoCelular(bean.getObjeto().getContactoCelular());
            gsSolicitud.setContactoCorreoElectronico(bean.getObjeto().getContactoCorreoElectronico());
            gsSolicitud.setContactoTelefono(bean.getObjeto().getContactoTelefono());
            gsSolicitud.setDescripcion(bean.getObjeto().getDescripcion());
            gsSolicitud.setEnviarCorreo(bean.getObjeto().getEnviarCorreo());
            gsSolicitud.setEnviarMensaje(bean.getObjeto().getEnviarMensaje());
            gsSolicitud.setFechaHoraAtiende(bean.getObjeto().getFechaHoraAtiende());
            gsSolicitud.setFechaHoraFinaliza(bean.getObjeto().getFechaHoraFinaliza());
            gsSolicitud.setListaGsAdjuntos(bean.getObjeto().getListaGsAdjuntos());
            gsSolicitud.setListaGsGestiones(bean.getObjeto().getListaGsGestiones());
            gsSolicitud.setListaGsNotificacion(bean.getObjeto().getListaGsNotificacion());
            gsSolicitud.setObservacion(bean.getObjeto().getObservacion());
            gsSolicitud.setRespuestaReferencia(bean.getObjeto().getRespuestaReferencia());
            gsSolicitud.setTramiteInterno(bean.getObjeto().getTramiteInterno());
            gsSolicitud.setUsuarioAtiende(bean.getObjeto().getUsuarioAtiende());
            gsSolicitud.setUsuarioFinaliza(bean.getObjeto().getUsuarioFinaliza());
            Ubicacion ubicacion = getUbicacionRemoto().consultarMunicipiosPorPrefijo(bean.getObjeto().getGsAfiliado().getPrefijoDepartamento(), bean.getObjeto().getGsAfiliado().getPrefijoMunicipio());
            GsAsignacionUsuario gsAsignacionUsuario = getGsSolicitudRemoto().proximaAsignacion(GsSolicitud.TIPO_SOLICITUD_AUTORIZACION, ubicacion.getId());
            gsSolicitud.setGsAfiliado(new GsAfiliado());
            gsSolicitud.getGsAfiliado().setId(idAfiliado);
            if (gsAsignacionUsuario == null) {
                gsSolicitud.setUsuario(new Usuario(GsSolicitud.USUARIO_ID_DEFECTO));
                gsSolicitud.setGsZona(null);
            } else {
                gsSolicitud.setUsuario(new Usuario(gsAsignacionUsuario.getUsuarioId()));
                gsSolicitud.setGsZona(new GsZona(gsAsignacionUsuario.getZonasId()));
            }
            gsSolicitud.setTipo(GsSolicitud.TIPO_SOLICITUD_AUTORIZACION);
            gsSolicitud.setNombre(gsSolicitud.getTipoStr());
            gsSolicitud.setEstado(GsSolicitud.ESTADO_REGISTRADO);
            gsSolicitud.setNotificacion(verificarTipoNotificacion(bean.getObjeto().getEnviarCorreo(), bean.getObjeto().getEnviarMensaje()));
            gsSolicitud.setFechaHoraCrea(new Date());
            Integer idSolicitud = getGsSolicitudRemoto().insertar(gsSolicitud);
            if (idSolicitud == 0) {
                bean.addError("Error al guardar la solicitud.");
                return;
            }
            boolean guardoAdjunto = true;
            for (GsAdjunto gsAdjunto : bean.getObjeto().getListaGsAdjuntos()) {
                gsAdjunto.setArchivo(generarNombreArchivo(gsAdjunto,
                        bean.getObjeto().getGsAfiliado().getDocumentoNumero(),
                        idSolicitud));
                gsAdjunto.setRuta(ruta);
                gsAdjunto.setGsSolicitud(new GsSolicitud(idSolicitud));
                File archivo = new File(ruta, gsAdjunto.getArchivo());
                OutputStream destino = new FileOutputStream(archivo);
                IOUtils.copy(gsAdjunto.getAdjuntoStream(), destino);
                IOUtils.closeQuietly(gsAdjunto.getAdjuntoStream());
                IOUtils.closeQuietly(destino);
                int idAdjunto = getGsAdjuntoRemoto().insertar(gsAdjunto);
                if (idAdjunto == 0) {
                    bean.addError("Error al guardar el afiliado.");
                    guardoAdjunto = false;
                    return;
                }
            }
            
            asignarNotificaciones(bean, idSolicitud);
            
            if (idAfiliado != 0 && idSolicitud != 0 && guardoAdjunto) {
                bean.addMensaje("El registro se guardo correctamente con el identificador de radicado: ".concat(idSolicitud.toString()));
            }
        } catch(FileNotFoundException ex) {
            Logger.getLogger(SolicitudAutorizacionServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
            bean.addError("Error al subir un adjunto. " + ex.getMessage());
        } catch (Exception ex) {
            Logger.getLogger(SolicitudAutorizacionServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
            bean.addError("Se presento un error al momento de guardar.");
        }
    }

    private String generarNombreArchivo(GsAdjunto adjunto, String documentoNumero, int idSolicitud) {
        StringBuilder nombreDestino = new StringBuilder();
        nombreDestino.append(documentoNumero);
        nombreDestino.append("_");
        nombreDestino.append(idSolicitud);
        nombreDestino.append("_");
        nombreDestino.append(GsSolicitud.TIPO_SOLICITUD_AUTORIZACION);
        nombreDestino.append("_");
        nombreDestino.append(adjunto.getTipo());
        nombreDestino.append("_");
        Calendar fechaActual = Calendar.getInstance();
        nombreDestino.append(fechaActual.get(Calendar.YEAR));
        nombreDestino.append(fechaActual.get(Calendar.MONTH) + 1 < 10 ? "0" : "");
        nombreDestino.append(fechaActual.get(Calendar.MONTH) + 1);
        nombreDestino.append(fechaActual.get(Calendar.DAY_OF_MONTH) < 10 ? "0" : "");
        nombreDestino.append(fechaActual.get(Calendar.DAY_OF_MONTH));
        nombreDestino.append(fechaActual.get(Calendar.HOUR_OF_DAY) < 10 ? "0" : "");
        nombreDestino.append(fechaActual.get(Calendar.HOUR_OF_DAY));
        nombreDestino.append(fechaActual.get(Calendar.MINUTE) < 10 ? "0" : "");
        nombreDestino.append(fechaActual.get(Calendar.MINUTE));
        nombreDestino.append(fechaActual.get(Calendar.SECOND) < 10 ? "0" : "");
        nombreDestino.append(fechaActual.get(Calendar.SECOND));
        nombreDestino.append(fechaActual.get(Calendar.MILLISECOND));
        nombreDestino.append(adjunto.getExtensionAdjunto());
        return Util.reemplazarCaracteresEspeciales(nombreDestino.toString());
    }

    private int verificarTipoNotificacion(boolean enviarCorreo, boolean enviarMensaje) {
        int tipoNotificacion = 0;
        if (enviarCorreo && enviarMensaje) {
            tipoNotificacion = GsSolicitud.TIPO_NOTIFICACION_AMBOS;
        }
        if (!enviarCorreo && !enviarMensaje) {
            tipoNotificacion = GsSolicitud.TIPO_NOTIFICACION_NINGUNA;
        }
        if (enviarCorreo && !enviarMensaje) {
            tipoNotificacion = GsSolicitud.TIPO_NOTIFICACION_EMAIL;
        }
        if (!enviarCorreo && enviarMensaje) {
            tipoNotificacion = GsSolicitud.TIPO_NOTIFICACION_SMS;
        }
        return tipoNotificacion;
    }

    @Override
    public void cargaInicial(SolicitudAutorizacionBean bean) {
        try {
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setUbicaciones(getUbicacionRemoto().consultarHijosSegunIdPadre(SolicitudAutorizacionBean.IDENTIFICADOR_DEPARTMENTO_POR_DEFECTO));
            bean.setUbicacionesRecursiva(getUbicacionRemoto().consultarMunicipiosSegunIdPadre(SolicitudAutorizacionBean.IDENTIFICADOR_DEPARTMENTO_POR_DEFECTO));
        } catch (Exception ex) {
            bean.addError("Error carga inicial : " + ex.getMessage());
        }
    }

    private void castEntidadAfiliado(Afiliado afiliadoService, SolicitudAutorizacionBean bean) {
        try {
            GsSolicitud autorizacion = bean.getObjeto();
            autorizacion.getGsAfiliado().setPrimerNombre(afiliadoService.getPrimerNombre());
            autorizacion.getGsAfiliado().setSegundoNombre(afiliadoService.getSegundoNombre());
            autorizacion.getGsAfiliado().setPrimerApellido(afiliadoService.getPrimerApellido());
            autorizacion.getGsAfiliado().setSegundoApellido(afiliadoService.getSegundoApellido());
            autorizacion.getGsAfiliado().setFechaNacimiento(afiliadoService.getFechaNacimiento());
            autorizacion.setGsZona(new GsZona());
            autorizacion.getGsZona().setDescripcion(afiliadoService.getZonaDescripcion());
            autorizacion.getGsAfiliado().setSexo(afiliadoService.getSexoDescripcion());
            autorizacion.getGsAfiliado().setPrefijoDepartamento(afiliadoService.getPrefijoDepartamento());
            autorizacion.getGsAfiliado().setPrefijoMunicipio(afiliadoService.getPrefijoMunicipio());
            autorizacion.getGsAfiliado().setResidenciaUbicacion(getUbicacionRemoto().consultarMunicipiosPorPrefijo(afiliadoService.getPrefijoDepartamento(),
                    afiliadoService.getPrefijoMunicipio()));
            autorizacion.getGsAfiliado().getResidenciaUbicacion().setId(Integer.SIZE);
            autorizacion.getGsAfiliado().setResidenciaDireccion(afiliadoService.getDireccion());
        } catch (Exception ex) {
            Logger.getLogger(SolicitudAutorizacionServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private void asignarNotificaciones(SolicitudAutorizacionBean bean, int idSolicitud){
        GsNotificacion notificacion = new GsNotificacion();
        notificacion.setFechaHoraCrea(new Date());
        try {
            if (bean.getObjeto().getEnviarMensaje()) {
                notificacion.setId(null);
                notificacion.setTipo(GsNotificacion.TIPO_SMS);
                notificacion.setEstado(GsNotificacion.ESTADO_CREADO);
                notificacion.setGsSolicitudesId(new GsSolicitud(idSolicitud));
                notificacion.setEncabezado("Notificacion Actualización");
                notificacion.setDetalle("Se ha reportado nueva actualización solicitud : " + idSolicitud);
                getGsNotificacionRemoto().insertar(notificacion);
            }
            if (bean.getObjeto().getEnviarCorreo()) {
                notificacion.setId(null);
                notificacion.setTipo(GsNotificacion.TIPO_CORREO);
                notificacion.setEstado(GsNotificacion.ESTADO_CREADO);
                notificacion.setGsSolicitudesId(new GsSolicitud(idSolicitud));
                notificacion.setEncabezado("Notificación Actualización");
                notificacion.setDetalle("Se ha reportado nueva actualización solicitud : " + idSolicitud);
                getGsNotificacionRemoto().insertar(notificacion);
            }
        } catch (Exception ex) {
            bean.addError("Error al insertar notificaciones " + ex.getMessage());
            Logger.getLogger(SolicitudAfiliacionServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
