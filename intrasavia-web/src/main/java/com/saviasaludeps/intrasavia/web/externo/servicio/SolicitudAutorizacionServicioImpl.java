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
import com.saviasaludeps.intrasavia.dominio.solicitud.GsAsignacionUsuario;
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
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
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

//    private GsNotificacionRemoto getGsNotificacionRemoto() throws Exception {
//        return (GsNotificacionRemoto) RemotoEJB.getEJBRemoto("GsNotificacionServicio", GsNotificacionRemoto.class.getName());
//    }

    @Override
    public void Accion(SolicitudAutorizacionBean bean) {
        switch (bean.getAccion()) {
            case SolicitudAutorizacionBean.ACCION_BUSCAR_AFILLIADO_SERVICE:
                consultarAfiliado(bean);
                break;
            case SolicitudAutorizacionBean.ACCION_GUARDAR:
                guardar(bean);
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
            SimpleDateFormat sdf = new SimpleDateFormat("YYYY-MM-dd");
            Afiliado afiliado = UtilsRest.consumeAfiliadoIntersavia(
                    httpURlAfiliado,
                    token,
                    bean.getAfiliado().getDocumentoTipo(),
                    bean.getAfiliado().getDocumentoNumero(),
                    sdf.format(bean.getAfiliado().getFechaNacimiento())
            );
            if(afiliado == null){
                throw new Exception("Afiliado no encontrado");
            }
            bean.setAfiliado(cargarAfiliado(afiliado));
            bean.setHabilitarSeccionResultados(true);
        } catch (Exception e) {
            bean.setAfiliado(null);
            bean.addError("Error consultar afiliado : " + e.getMessage());
        }
    }

    private void guardar(SolicitudAutorizacionBean bean) {
        try {
            String ruta = PropApl.getInstance().get(PropApl.RUTA_ADJUNTOS_SOLICITUDES);
            if (ruta == null || ruta.isEmpty()) {
                throw new Exception("No esta configurada la ruta para los adjuntos de contratos");
            }
            //Insertar afiliado
            bean.getAfiliado().setId(getGsAfiliadoRemoto().insertar(bean.getAfiliado()));
            bean.getObjeto().setGsAfiliado(bean.getAfiliado());
            //Consultar próxima asignación
            GsAsignacionUsuario gsAsignacionUsuario = getGsSolicitudRemoto().proximaAsignacion(GsSolicitud.TIPO_SOLICITUD_AUTORIZACION, bean.getAfiliado().getAtencionUbicacion().getId());
            if (gsAsignacionUsuario == null) {
                bean.getObjeto().setUsuario(new Usuario(GsSolicitud.USUARIO_ID_DEFECTO));
                bean.getObjeto().setGsZona(null);
            } else {
                bean.getObjeto().setUsuario(new Usuario(gsAsignacionUsuario.getUsuarioId()));
                bean.getObjeto().setGsZona(new GsZona(gsAsignacionUsuario.getZonasId()));
            }
            bean.getObjeto().setTipo(GsSolicitud.TIPO_SOLICITUD_AUTORIZACION);
            bean.getObjeto().setNombre(bean.getObjeto().getTipoStr());
            bean.getObjeto().setEstado(GsSolicitud.ESTADO_REGISTRADO);
            if (!bean.getObjeto().getEnviarCorreo() && !bean.getObjeto().getEnviarMensaje()) {
                bean.getObjeto().setNotificacion(GsSolicitud.TIPO_NOTIFICACION_NINGUNA);
            }else if (bean.getObjeto().getEnviarCorreo() && bean.getObjeto().getEnviarMensaje()) {
                bean.getObjeto().setNotificacion(GsSolicitud.TIPO_NOTIFICACION_AMBOS);
            }else if (bean.getObjeto().getEnviarCorreo() && !bean.getObjeto().getEnviarMensaje()) {
                bean.getObjeto().setNotificacion(GsSolicitud.TIPO_NOTIFICACION_EMAIL);
            }else if (!bean.getObjeto().getEnviarCorreo() && bean.getObjeto().getEnviarMensaje()) {
                bean.getObjeto().setNotificacion(GsSolicitud.TIPO_NOTIFICACION_SMS);
            }
            bean.getObjeto().setFechaHoraCrea(new Date());
            bean.getObjeto().setId(getGsSolicitudRemoto().insertar(bean.getObjeto()));
            //Crear archivos 
            for (GsAdjunto gsAdjunto : bean.getObjeto().getListaGsAdjuntos()) {
                //Generar nombre del archivo
                SimpleDateFormat sdf = new SimpleDateFormat("YYYYMMddHHmmssSSS");
                StringBuilder nombreArchivo = new StringBuilder();
                nombreArchivo
                        .append(bean.getObjeto().getGsAfiliado().getDocumentoNumero())
                        .append("_")
                        .append(bean.getObjeto().getId())
                        .append("_")
                        .append(GsSolicitud.TIPO_SOLICITUD_AUTORIZACION)
                        .append("_")
                        .append(gsAdjunto.getTipo())
                        .append("_")
                        .append(sdf.format(new Date()))
                        .append(gsAdjunto.getExtensionAdjunto());
                gsAdjunto.setArchivo(Util.reemplazarCaracteresEspeciales(nombreArchivo.toString()));
                gsAdjunto.setRuta(ruta);
                gsAdjunto.setGsSolicitud(new GsSolicitud(bean.getObjeto().getId()));
                File archivo = new File(ruta, gsAdjunto.getArchivo());
                OutputStream destino = new FileOutputStream(archivo);
                IOUtils.copy(gsAdjunto.getAdjuntoStream(), destino);
                IOUtils.closeQuietly(gsAdjunto.getAdjuntoStream());
                IOUtils.closeQuietly(destino);
                gsAdjunto.setId(getGsAdjuntoRemoto().insertar(gsAdjunto));
            }
            //Crear registro de envío de SMS
//            crearNotificaciones(bean, bean.getObjeto().getId());
            bean.addMensaje("El registro se guardo correctamente con el identificador de radicado: ".concat(bean.getObjeto().getId().toString()));
        } catch (FileNotFoundException ex) {
            bean.addError("Error al subir un adjunto. " + ex.getMessage());
        } catch (Exception ex) {
            bean.addError("Se presento un error al momento de guardar. " + ex.getMessage());
        }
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

    private GsAfiliado cargarAfiliado(Afiliado afiliadoService) {
        GsAfiliado gsAfiliado;
        try {
            gsAfiliado = new GsAfiliado();
            gsAfiliado.setDocumentoTipo(afiliadoService.getTipoDocumento());
            gsAfiliado.setDocumentoNumero(afiliadoService.getDocumento());
            gsAfiliado.setFechaNacimiento(afiliadoService.getFechaNacimiento());
            gsAfiliado.setPrimerNombre(afiliadoService.getPrimerNombre());
            gsAfiliado.setSegundoNombre(afiliadoService.getSegundoNombre());
            gsAfiliado.setPrimerApellido(afiliadoService.getPrimerApellido());
            gsAfiliado.setSegundoApellido(afiliadoService.getSegundoApellido());
//            autorizacion.setGsZona(new GsZona());
//            autorizacion.getGsZona().setDescripcion(afiliadoService.getZonaDescripcion());
            gsAfiliado.setSexo(afiliadoService.getSexoDescripcion());
//            gsAfiliado.setResidenciaPrefijoDepartamento(afiliadoService.getPrefijoDepartamento());
//            gsAfiliado.setResidenciaPrefijoMunicipio(afiliadoService.getPrefijoMunicipio());
            gsAfiliado.setResidenciaUbicacion(
                    getUbicacionRemoto().consultarMunicipiosPorPrefijo(
                            afiliadoService.getPrefijoDepartamento(),
                            afiliadoService.getPrefijoMunicipio()
                    )
            );
            gsAfiliado.setAtencionUbicacion(
                    getUbicacionRemoto().consultarMunicipiosPorPrefijo(
                            afiliadoService.getPrefijoDepartamentoAfiliacion(),
                            afiliadoService.getPrefijoMunicipioAfiliacion()
                    )
            );
            gsAfiliado.setResidenciaDireccion(afiliadoService.getDireccion());
        } catch (Exception ex) {
            gsAfiliado = null;
        }
        return gsAfiliado;
    }

//    private void crearNotificaciones(SolicitudAutorizacionBean bean, int idSolicitud) {
//        GsNotificacion notificacion = new GsNotificacion();
//        notificacion.setFechaHoraCrea(new Date());
//        try {
//            if (bean.getObjeto().getEnviarMensaje()) {
//                notificacion.setId(null);
//                notificacion.setTipo(GsNotificacion.TIPO_SMS);
//                notificacion.setEstado(GsNotificacion.ESTADO_CREADO);
//                notificacion.setGsSolicitudesId(new GsSolicitud(idSolicitud));
//                notificacion.setEncabezado("Notificacion Actualización");
//                notificacion.setDetalle("Se ha reportado nueva actualización solicitud : " + idSolicitud);
//                getGsNotificacionRemoto().insertar(notificacion);
//            }
//            if (bean.getObjeto().getEnviarCorreo()) {
//                notificacion.setId(null);
//                notificacion.setTipo(GsNotificacion.TIPO_CORREO);
//                notificacion.setEstado(GsNotificacion.ESTADO_CREADO);
//                notificacion.setGsSolicitudesId(new GsSolicitud(idSolicitud));
//                notificacion.setEncabezado("Notificación Actualización");
//                notificacion.setDetalle("Se ha reportado nueva actualización solicitud : " + idSolicitud);
//                getGsNotificacionRemoto().insertar(notificacion);
//            }
//        } catch (Exception ex) {
//            bean.addError("Error al insertar notificaciones " + ex.getMessage());
//            Logger.getLogger(SolicitudAfiliacionServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
}
