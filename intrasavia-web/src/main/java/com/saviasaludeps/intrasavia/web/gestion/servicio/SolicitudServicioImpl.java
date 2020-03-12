/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.gestion.SolicitudHistorico;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.SolicitudHistoricoRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.SolicitudRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.SistemaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.SolicitudBean;
import com.saviasaludeps.intrasavia.web.utilidades.PropApl;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author raul-palacios
 */
public class SolicitudServicioImpl extends AccionesBO implements SolicitudServicioIface {

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }
    
    private SolicitudRemoto getSolicitudRemoto() throws Exception {
        return (SolicitudRemoto) RemotoEJB.getEJBRemoto("SolicitudServicio", SolicitudRemoto.class.getName());
    }
    
    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }
    
    private SistemaRemoto getSistemaRemoto() throws Exception {
        return (SistemaRemoto) RemotoEJB.getEJBRemoto("SistemaServicio", SistemaRemoto.class.getName());
    }
    
     private SolicitudHistoricoRemoto getSolicitudHistoricoRemoto() throws Exception {
        return (SolicitudHistoricoRemoto) RemotoEJB.getEJBRemoto("SolicitudHistoricoServicio", SolicitudHistoricoRemoto.class.getName());
    }
	

    @Override
    public void Accion(SolicitudBean bean) {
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

    private void listar(SolicitudBean bean) {
        try {
            Integer idEstadoValidoAutorizar = PropApl.getInstance().get(PropApl.ID_ESTADO_PERMITIDO_ACTUALIZAR) != null ?
                                              Integer.parseInt(PropApl.getInstance().get(PropApl.ID_ESTADO_PERMITIDO_ACTUALIZAR)): null;
            if( idEstadoValidoAutorizar == null){
                bean.addError("Por favor verifique la existencia de parámetro permitido actualizar solicitud.");
            }
            bean.getParamConsulta().setParametroConsulta3(idEstadoValidoAutorizar);
            bean.getParamConsulta().setCantidadRegistros(getSolicitudRemoto().consultarCantidadLista(bean.getParamConsulta()));   
            bean.setRegistros(getSolicitudRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(SolicitudBean bean) {
        try {
            bean.setObjeto(getSolicitudRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(SolicitudBean bean) {
        try {
            bean.setObjeto(new Solicitud());
            Integer idEstadoValidoAutorizar = PropApl.getInstance().get(PropApl.ID_ESTADO_PERMITIDO_ACTUALIZAR) != null ?
                                              Integer.parseInt(PropApl.getInstance().get(PropApl.ID_ESTADO_PERMITIDO_ACTUALIZAR)): null;
            if( idEstadoValidoAutorizar == null){
                bean.addError("Por favor verifique la existencia de parámetro permitido actualizar solicitud.");
            }
            
            bean.getObjeto().setMaeEstado(idEstadoValidoAutorizar);
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(SolicitudBean bean) {
        try {
            bean.setObjeto(getSolicitudRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(SolicitudBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            int idSolicitud = getSolicitudRemoto().insertar(bean.getObjeto());
            
            asignacionDatosSolicitudHistorico(bean, idSolicitud);
            bean.auditoriaGuardar(bean.getObjeto().getSolicitudHistorico());
            bean.getObjeto().getSolicitudHistorico().setTipo(SolicitudHistorico.TIPO_HISTORICO_CREACION);
            getSolicitudHistoricoRemoto().insertar(bean.getObjeto().getSolicitudHistorico());
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(SolicitudBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getSolicitudRemoto().actualizar(bean.getObjeto());
            
            asignacionDatosSolicitudHistorico(bean, bean.getObjeto().getId());
            bean.auditoriaGuardar(bean.getObjeto().getSolicitudHistorico());
            bean.getObjeto().getSolicitudHistorico().setTipo(SolicitudHistorico.TIPO_HISTORICO_ACTUALIZACION);
            getSolicitudHistoricoRemoto().actualizar(bean.getObjeto().getSolicitudHistorico());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(SolicitudBean bean) {
        try {
            bean.setObjeto(getSolicitudRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(SolicitudBean bean) {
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
    public void cargaInial(SolicitudBean bean) {
        try {
           
            //CARGAR PERSONAS
            HashMap<Integer, Persona> hashPersonas = new HashMap();
            List<Persona> listaPersonas = getPersonaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
            for (Persona persona : listaPersonas) {
                hashPersonas.put(persona.getId(), persona);
            }
            bean.setListaPersonas(listaPersonas);
            bean.setHashPersonas(hashPersonas);
            //carga estadoSolicitudGestion
            bean.setListaTipoEstadoSolicitud(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_ESTADO_SOLICITUD));
            bean.setHashTipoEstadoSolicitud(getMaestroRemoto().consultarHashPorTipo(Maestro.TIPO_ESTADO_SOLICITUD));  
            
    
            HashMap<Integer, Sistema> hashSistemas = new HashMap();
            List<Sistema> listaSistemas = getSistemaRemoto().consultarTodos(bean.getConexion().getEmpresa().getId());
            for (Sistema sistema : listaSistemas) {
                hashSistemas.put(sistema.getId(), sistema);
            }
            bean.setHashSistemas(hashSistemas);
            bean.setListaSistemas(listaSistemas);
            
        } catch (Exception ex) {
        }
    }
    
    private void asignacionDatosSolicitudHistorico(SolicitudBean bean, int idSolicitud) {
        SolicitudHistorico solicitudHistorico = bean.getObjeto().getSolicitudHistorico();
        solicitudHistorico.setSolicitud(new Solicitud(idSolicitud));
        solicitudHistorico.setPersona(new Persona(bean.getObjeto().getPersonaSolicitante().getId()));
        solicitudHistorico.setMaeEstado(bean.getObjeto().getMaeEstado());
        String descripcion = (solicitudHistorico.getDescripcion() == "" || 
                             solicitudHistorico.getDescripcion() == null ) ? "Modificación Estado" : 
                             solicitudHistorico.getDescripcion() ;
        solicitudHistorico.setDescripcion(descripcion);
    }

}
