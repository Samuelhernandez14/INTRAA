package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestro;
import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestroAccion;
import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestroTipo;
import com.saviasaludeps.intrasavia.dominio.gestion.SolicitudAdjunto;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.gestion.SolicitudHistorico;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroAccionRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.GpSprintRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.SolicitudHistoricoRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.SolicitudRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.SistemaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.SolicitudBean;
import com.saviasaludeps.intrasavia.web.utilidades.PropApl;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.apache.poi.util.IOUtils;

/**
 *
 * @author raul-palacios
 */
public class SolicitudServicioImpl extends AccionesBO implements SolicitudServicioIface {
    
    public final static int ESTADO_MAE_AUTORIZADO = 128;
    public final static int ESTADO_MAE_CANCELADO = 418;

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

    private MaestroAccionRemoto getMaestroAccionRemoto() throws Exception {
        return (MaestroAccionRemoto) RemotoEJB.getEJBRemoto("MaestroAccionServicio", MaestroAccionRemoto.class.getName());
    }
    
    private GpSprintRemoto getGpSprintRemoto() throws Exception {
        return (GpSprintRemoto) RemotoEJB.getEJBRemoto("GpSprintServicio", GpSprintRemoto.class.getName());
    }
    
    private AreaRemoto getAreaRemoto() throws Exception {
        return (AreaRemoto) RemotoEJB.getEJBRemoto("AreaServicio", AreaRemoto.class.getName());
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
//                    switch (bean.getDoAccion()) {
//                        case Url.ACCION_CREAR:
//                            crear(bean);
//                            break;
//                        case Url.ACCION_ADICIONAL_1:
//                            autoCompletarPersonaSistema(bean);
//                            break;
//                        case Url.ACCION_ADICIONAL_2:
//                            autoCompletarPersonaAsignada(bean);
//                            break;
//                    }
                    break;
                case Url.ACCION_GUARDAR:
                    guardar(bean);
                    break;
                case Url.ACCION_EDITAR:
                    editar(bean);
//                    switch (bean.getDoAccion()) {
//                        case Url.ACCION_EDITAR:
//                            editar(bean);
//                            break;
//                        case Url.ACCION_ADICIONAL_1:
//                            autoCompletarPersonaSistema(bean);
//                            break;
//                        case Url.ACCION_ADICIONAL_2:
//                            autoCompletarPersonaAsignada(bean);
//                            break;
//                    }
                    break;
                case Url.ACCION_MODIFICAR:
                    modificar(bean);
                    break;
                case Url.ACCION_BORRAR:
                    borrar(bean);
                    break;
                case Url.ACCION_ADICIONAL_1: //Ver todas (N/A)
                    break;
                case Url.ACCION_ADICIONAL_2://Autorizar
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_CREAR:
                            autorizar(bean);
                            break;
                        case Url.ACCION_GUARDAR:
                            guardarAutorizacion(bean);
                            break;
                    }
                    break;
                case Url.ACCION_ADICIONAL_3://Gestionar
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_CREAR:
                            gestionar(bean);
                            break;
                        case Url.ACCION_GUARDAR:
                            modificarGestion(bean);
                            break;
//                        case Url.ACCION_ADICIONAL_1:
//                            autoCompletarPersonaSistema(bean);
//                            break;
//                        case Url.ACCION_ADICIONAL_2:
//                            autoCompletarPersonaAsignada(bean);
//                            break;
//                        case Url.ACCION_ADICIONAL_3:
//                            modificarOrdenamiento(bean);
                    }

                    break;
                case Url.ACCION_ADICIONAL_4:
                    switch(bean.getDoAccion()) {
                        case Url.ACCION_LISTAR:
                            consultarSprints(bean);
                            break;
                        case Url.ACCION_MODIFICAR:
                            actualizarSprint(bean);
                            break;
                    }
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
            if (bean.isAccionAdicional1()) {
                bean.getParamConsulta().setParametroConsulta1(null);
            } else {
                bean.getParamConsulta().setParametroConsulta1(bean.getConexion().getUsuario().getPersona().getId());
            }
            bean.getParamConsulta().setParametroConsulta2(bean.getConexion().getUsuario().getPersona().getId());
            bean.getParamConsulta().setParametroConsulta3(consultarIdEstadoCreado(bean));
            bean.getParamConsulta().setCantidadRegistros(getSolicitudRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getSolicitudRemoto().consultarLista(bean.getParamConsulta()));

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(SolicitudBean bean) {
        try {
            Solicitud solicitud = getSolicitudRemoto().consultar(bean.getObjeto().getId());
            Integer idPersona =  bean.getConexion().getUsuario().getPersona() != null
                    ? bean.getConexion().getUsuario().getPersona().getId() : 0;

            asignacionGrupoEstadosPermitidos(solicitud, idPersona);
            asignarListaEstadosPorPerfil(bean);
            //Adjuntos
            List<SolicitudAdjunto> listaAdjuntos = getSolicitudRemoto().consultarAdjuntos(solicitud.getId());
            bean.setListaAdjuntos(listaAdjuntos);
            solicitud.setListaSolicitudAdjuntos(listaAdjuntos);
            bean.setObjeto(solicitud);
            bean.getObjeto().setListaSolicitudHistoricos(getSolicitudHistoricoRemoto().listarPorIdSolicitud(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void asignacionGrupoEstadosPermitidos(Solicitud solicitud, Integer idPersonaAutenticada) {
        if (Objects.equals(solicitud.getPersonaDirectivo().getId(), idPersonaAutenticada)) {
            solicitud.getListaGrupo().add(Solicitud.GRUPO_PENDIENTE);
        }
        if (Objects.equals(solicitud.getPersonaSistema().getId(), idPersonaAutenticada)) {
            solicitud.getListaGrupo().add(Solicitud.GRUPO_PROCESO);
            solicitud.getListaGrupo().add(Solicitud.GRUPO_FINALIZADO);
        }
        if (Objects.equals(solicitud.getPersonaAsignada().getId(), idPersonaAutenticada)) {
            solicitud.getListaGrupo().add(Solicitud.GRUPO_PROCESO);
            solicitud.getListaGrupo().add(Solicitud.GRUPO_FINALIZADO);
        }
    }

    private void asignarListaEstadosPorPerfil(SolicitudBean bean) {
        try {
            List<GnMaestro> listaEstadosAsignar = new ArrayList<>();
            List<Integer> listaEstadosPermitidos = new ArrayList<>();
            List<GnMaestroAccion> listaAccionGrupo = new ArrayList<>(); // getMaestroAccionRemoto().consultarTodos();

            for (Integer idGrupoAsignado : bean.getObjeto().getListaGrupo()) {
                for (GnMaestroAccion accionGrupo : listaAccionGrupo) {
                    if (Objects.equals(accionGrupo.getIdGrupo(), idGrupoAsignado)) {
                        int idEstado = Integer.parseInt(accionGrupo.getMaestrosTipo().getTipo());
                        if (!listaEstadosPermitidos.contains(idEstado)) {
                            listaEstadosPermitidos.add(idEstado);
                        }
                    }
                }
            }
            for (GnMaestro maestro : bean.getListaTipoEstadoSolicitud()) {
                for (Integer idEstadoValido : listaEstadosPermitidos) {
                    if (Objects.equals(maestro.getId(), idEstadoValido)) {
                        listaEstadosAsignar.add(maestro);
                    }
                }
            }
            listaEstadosAsignar = listaEstadosAsignar.isEmpty()
                    ? bean.getListaTipoEstadoSolicitud() : listaEstadosAsignar;
            bean.setListaTipoEstadoSolicitudEdicion(listaEstadosAsignar);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(SolicitudBean bean) {
        try {
            bean.setObjeto(new Solicitud());
            Persona personaSolicita = bean.getConexion().getUsuario().getPersona();
            //Cargar solicitante
            if (personaSolicita == null || !personaSolicita.isModSolicitudesDllo()) {
                throw new Exception("Este usuario no tiene una persona con asignación a este módulo");
            }
            bean.getObjeto().setPersonaSolicitante(bean.getConexion().getUsuario().getPersona());
            //Cargar JefeSolicita
            List<Persona> listaPersonasJefes = getPersonaRemoto().consultarTodasFiltroAreaCargo(bean.getConexion().getEmpresa().getId(), personaSolicita.getId(), null);
            if (listaPersonasJefes.isEmpty()) {
                throw new Exception("Este usuario no tiene una persona asignada con un jefe que autorice la solicitud");
            } else {
                Persona personaJefeSolicita = listaPersonasJefes.get(0);
                if (personaJefeSolicita == null || !personaJefeSolicita.isModSolicitudesDllo()) {
                    throw new Exception("El jefe de este usuario no tiene asignación a este módulo");
                }
                bean.getObjeto().setPersonaDirectivo(personaJefeSolicita);
                bean.getObjeto().setPersonaAsignada(personaJefeSolicita);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(SolicitudBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            bean.getObjeto().setMaeEstado(Solicitud.ESTADO_MAE_CREADO);
            int orden = getSolicitudRemoto().consultarCantidadPorSistemas(bean.getObjeto().getSistemas().getId()) + 1;
            bean.getObjeto().setOrden(orden);
            bean.getObjeto().setId(getSolicitudRemoto().insertar(bean.getObjeto()));
            //Crear histórico
            bean.getObjeto().setSolicitudHistorico(generarInformacionHistorico(bean.getObjeto(), SolicitudHistorico.TIPO_HISTORICO_CREACION, bean.getConexion().getUsuario().getPersona().getId()));
            bean.auditoriaGuardar(bean.getObjeto().getSolicitudHistorico());
            getSolicitudHistoricoRemoto().insertar(bean.getObjeto().getSolicitudHistorico());
            //ADJUNTOS
            List<SolicitudAdjunto> adjuntosNuevos = bean.getListaAdjuntos();
            //Insertar nuevos
            for (SolicitudAdjunto adjuntoNuevo : adjuntosNuevos) {
                if (adjuntoNuevo.getIdInsertar() != null && adjuntoNuevo.getIdInsertar() != 0) {
                    //Insertar
                    adjuntoNuevo.setSolicitud(new Solicitud(bean.getObjeto().getId()));
                    adjuntoNuevo.getGenerarArchivo();
                    crearArchivo(adjuntoNuevo);
                    adjuntoNuevo.setInputStream(null);
                    bean.auditoriaGuardar(adjuntoNuevo);
                    getSolicitudRemoto().insertarAdjunto(adjuntoNuevo);
                }
            }
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(SolicitudBean bean) {
        try {
            bean.setObjeto(getSolicitudRemoto().consultar(bean.getObjeto().getId()));
            bean.getObjeto().setListaSolicitudHistoricos(getSolicitudHistoricoRemoto().listarPorIdSolicitud(bean.getObjeto().getId()));
            //Adjuntos
            List<SolicitudAdjunto> listaAdjuntos = getSolicitudRemoto().consultarAdjuntos(bean.getObjeto().getId());
            List<SolicitudAdjunto> adjuntosOriginales = new ArrayList();
            List<SolicitudAdjunto> adjuntosNuevos = new ArrayList();
            for (SolicitudAdjunto adjunto : listaAdjuntos) {
                adjuntosOriginales.add(adjunto);
                adjuntosNuevos.add(adjunto);
            }
            bean.getObjeto().setListaSolicitudAdjuntos(adjuntosOriginales);
            bean.setListaAdjuntos(adjuntosNuevos);
            if (bean.getObjeto().getPersonaAsignada() != null) {
                bean.getObjeto().setPersonaAsignada(bean.getHashPersonas().get(bean.getObjeto().getPersonaAsignada().getId()));
            }
            if (bean.getObjeto().getSistemas() != null) {
                bean.getObjeto().setSistemas(bean.getHashSistemas().get(bean.getObjeto().getSistemas().getId()));
            }
            //Lista y Hash jefes
            List<Persona> listaPersonaJefes = getPersonaRemoto().consultarJefesDeArea(bean.getConexion().getEmpresa().getId(), Persona.MODULO_SOLICITUDES_DESARROLLO);
            listaPersonaJefes.add(bean.getObjeto().getPersonaDirectivo());
            bean.setListaPersonasJefes(listaPersonaJefes);
            HashMap<Integer, Persona> hashJefe = new HashMap<>();
            listaPersonaJefes.forEach((persona) -> {                
                hashJefe.put(persona.getId(), persona);
            });
            bean.setListaPersonasJefes(listaPersonaJefes);
            bean.setHashPersonasJefes(hashJefe);
            //Lista y Hash Reponsable sistema
            List<Persona> listaResponsable = new ArrayList();
            listaResponsable.add(bean.getObjeto().getPersonaSistema());
            if (!bean.getObjeto().getPersonaSistema().getId().equals(bean.getObjeto().getSistemas().getPersona().getId())){
                listaResponsable.add(bean.getObjeto().getSistemas().getPersona());
            }                
            HashMap<Integer, Persona> hashResponsable = new HashMap<>();
            listaResponsable.forEach((persona) -> {
                hashResponsable.put(persona.getId(), persona);
            });
            bean.setListaPersonasSistema(listaResponsable);
            bean.setHashPersonasSistema(hashResponsable);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(SolicitudBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            verificarAsignarOrdenamientoFinal(bean.getObjeto(), bean);
            getSolicitudRemoto().actualizar(bean.getObjeto());
            //Crear histórico
            bean.getObjeto().setSolicitudHistorico(generarInformacionHistorico(bean.getObjeto(), SolicitudHistorico.TIPO_HISTORICO_ACTUALIZACION, bean.getConexion().getUsuario().getPersona().getId()));
            bean.auditoriaGuardar(bean.getObjeto().getSolicitudHistorico());
            getSolicitudHistoricoRemoto().insertar(bean.getObjeto().getSolicitudHistorico());
            //ADJUNTOS
            List<SolicitudAdjunto> adjuntosOriginales = getSolicitudRemoto().consultarAdjuntos(bean.getObjeto().getId());
            List<SolicitudAdjunto> adjuntosNuevos = bean.getListaAdjuntos();
            //Insertar nuevos
            for (SolicitudAdjunto adjuntoNuevo : adjuntosNuevos) {
                if (adjuntoNuevo.getIdInsertar() != null && adjuntoNuevo.getIdInsertar() != 0) {
                    //Insertar
                    adjuntoNuevo.setSolicitud(new Solicitud(bean.getObjeto().getId()));
                    adjuntoNuevo.getGenerarArchivo();
                    crearArchivo(adjuntoNuevo);
                    adjuntoNuevo.setInputStream(null);
                    bean.auditoriaGuardar(adjuntoNuevo);
                    getSolicitudRemoto().insertarAdjunto(adjuntoNuevo);
                }
            }
            //Borrar retirados
            for (SolicitudAdjunto adjuntoOriginal : adjuntosOriginales) {
                boolean borrar = true;
                for (SolicitudAdjunto adjuntoNuevo : adjuntosNuevos) {
                    if (Objects.equals(adjuntoOriginal.getId(), adjuntoNuevo.getId())) {
                        borrar = false;
                        break;
                    }
                }
                if (borrar) {
                    try {
                        getSolicitudRemoto().eliminarAdjunto(adjuntoOriginal.getId());
                    } catch (Exception e) {
                        bean.addMensaje(e.getMessage());
                    }
                }
            }
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void gestionar(SolicitudBean bean) {
        try {
            bean.setObjeto(getSolicitudRemoto().consultar(bean.getObjeto().getId()));
            bean.getObjeto().setListaSolicitudHistoricos(getSolicitudHistoricoRemoto().listarPorIdSolicitud(bean.getObjeto().getId()));
            //CARGAR JEFE(S)
            HashMap<Integer, Persona> hashJefes = new HashMap();
            List<Persona> listaPersonasJefes;
            if (!bean.isAccionAdicional1()) {
                listaPersonasJefes = getPersonaRemoto().consultarTodasFiltroAreaCargo(
                        bean.getConexion().getEmpresa().getId(),
                        null,
                        bean.getObjeto().getPersonaDirectivo().getId());
            } else {
                listaPersonasJefes = getPersonaRemoto().consultarTodasFiltroAreaCargo(
                        bean.getConexion().getEmpresa().getId(),
                        null, null);
            }
            for (Persona persona : listaPersonasJefes) {
                hashJefes.put(persona.getId(), persona);
                bean.getObjeto().setPersonaDirectivo(persona);
            }
            bean.setHashPersonasJefes(hashJefes);
            bean.setListaPersonasJefes(listaPersonasJefes);
            if (bean.getObjeto().getPersonaAsignada() != null) {
                bean.getObjeto().setPersonaAsignada(bean.getHashPersonas().get(bean.getObjeto().getPersonaAsignada().getId()));
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void autorizar(SolicitudBean bean) {
        try {
            Solicitud solicitud = getSolicitudRemoto().consultar(bean.getObjeto().getId());
            Integer idPersona = bean.getConexion().getUsuario().getPersona() != null
                    ? bean.getConexion().getUsuario().getPersona().getId() : 0;

            asignacionGrupoEstadosPermitidos(solicitud, idPersona);
            asignarListaEstadosPorPerfil(bean);
            //Adjuntos
            List<SolicitudAdjunto> listaAdjuntos = getSolicitudRemoto().consultarAdjuntos(solicitud.getId());
            bean.setListaAdjuntos(listaAdjuntos);
            solicitud.setListaSolicitudAdjuntos(listaAdjuntos);
            bean.setObjeto(solicitud);
            bean.getObjeto().setListaSolicitudHistoricos(getSolicitudHistoricoRemoto().listarPorIdSolicitud(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardarAutorizacion(SolicitudBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getSolicitudRemoto().actualizar(bean.getObjeto());
            //Crear histórico
            bean.getObjeto().setSolicitudHistorico(generarInformacionHistorico(bean.getObjeto(), SolicitudHistorico.TIPO_HISTORICO_ACTUALIZACION, bean.getConexion().getUsuario().getPersona().getId()));
            bean.auditoriaGuardar(bean.getObjeto().getSolicitudHistorico());
            getSolicitudHistoricoRemoto().insertar(bean.getObjeto().getSolicitudHistorico());            
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificarGestion(SolicitudBean bean) {
        try {
            /*if (bean.getObjeto().getMaeEstado() == Solicitud.ESTADO_MAE_AUTORIZADO) {
                bean.addError("Debes cambiar el estado AUTORIZADO para poder gestionar esta solicitud");
                return;
            }
            if (bean.getObjeto().getMaeEstado() == Solicitud.ESTADO_MAE_CREADO) {
                bean.addError("No se puede reversar el estado de la solicitud");
                return;
            }*/
            bean.auditoriaModificar(bean.getObjeto());
            verificarAsignarOrdenamientoFinal(bean.getObjeto(), bean);
            getSolicitudRemoto().actualizar(bean.getObjeto());
            //Generar histórico
            bean.getObjeto().setSolicitudHistorico(generarInformacionHistorico(bean.getObjeto(), SolicitudHistorico.TIPO_HISTORICO_ACTUALIZACION, bean.getConexion().getUsuario().getPersona().getId()));
            bean.auditoriaGuardar(bean.getObjeto().getSolicitudHistorico());
            getSolicitudHistoricoRemoto().insertar(bean.getObjeto().getSolicitudHistorico());
            for (SolicitudHistorico historico : bean.getObjeto().getListaSolicitudHistoricos()) {
                if(historico.getId() == null) {                    
                    bean.auditoriaGuardar(historico);
                    getSolicitudHistoricoRemoto().insertar(historico);
                }
            }
            //Adjuntos
            List<SolicitudAdjunto> adjuntosOriginales = getSolicitudRemoto().consultarAdjuntos(bean.getObjeto().getId());
            List<SolicitudAdjunto> adjuntosNuevos = bean.getListaAdjuntos();
            //Insertar nuevos
            for (SolicitudAdjunto adjuntoNuevo : adjuntosNuevos) {
                if (adjuntoNuevo.getIdInsertar() != null && adjuntoNuevo.getIdInsertar() != 0) {
                    //Insertar
                    adjuntoNuevo.setSolicitud(new Solicitud(bean.getObjeto().getId()));
                    adjuntoNuevo.getGenerarArchivo();
                    crearArchivo(adjuntoNuevo);
                    adjuntoNuevo.setInputStream(null);
                    bean.auditoriaGuardar(adjuntoNuevo);
                    getSolicitudRemoto().insertarAdjunto(adjuntoNuevo);
                }
            }
            //Borrar retirados
            for (SolicitudAdjunto adjuntoOriginal : adjuntosOriginales) {
                boolean borrar = true;
                for (SolicitudAdjunto adjuntoNuevo : adjuntosNuevos) {
                    if (Objects.equals(adjuntoOriginal.getId(), adjuntoNuevo.getId())) {
                        borrar = false;
                        break;
                    }
                }
                if (borrar) {
                    try {
                        getSolicitudRemoto().eliminarAdjunto(adjuntoOriginal.getId());
                    } catch (Exception e) {
                        bean.addMensaje(e.getMessage());
                    }
                }
            }
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void modificarOrdenamiento(SolicitudBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getSolicitudRemoto().actualizarOrden(bean.getObjeto());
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
                    break;
                case Url.ACCION_EDITAR:
                    HashMap<Integer, Persona> hashPersonasJefes = new HashMap();
                    List<Persona> listaPersonasJefes = new ArrayList();                    
                    for (Persona persona : getPersonaRemoto().consultarJefesDeArea(bean.getConexion().getEmpresa().getId(), Persona.MODULO_SOLICITUDES_DESARROLLO)) {
                        listaPersonasJefes.add(persona);
                        hashPersonasJefes.put(persona.getId(), persona);
                        if(Objects.equals(persona.getId(), bean.getObjeto().getPersonaDirectivo().getId())){
                            bean.getObjeto().setPersonaDirectivo(persona);
                        }
                    }
                    bean.setHashPersonasJefes(hashPersonasJefes);
                    bean.setListaPersonasJefes(listaPersonasJefes);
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
            //Carga personas
            HashMap<Integer, Persona> hashPersonas = new HashMap();
            List<Persona> listaPersonas = new ArrayList();
            for (Persona persona : getPersonaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId(), Persona.MODULO_SOLICITUDES_DESARROLLO)) {
                if (persona.getMaeEstado() == Persona.ESTADO_MAE_ACTIVO) {
                    hashPersonas.put(persona.getId(), persona);
                    listaPersonas.add(persona);
                }
            }
            bean.setListaPersonas(listaPersonas);
            bean.setHashPersonas(hashPersonas);
            //Carga estadoSolicitudGestion
            bean.setListaTipoEstadoSolicitud(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.GES_SOL_TIPO_ESTADO_SOLICITUD));
            bean.setHashTipoEstadoSolicitud(getMaestroRemoto().consultarHashPorTipo(GnMaestroTipo.GES_SOL_TIPO_ESTADO_SOLICITUD));
            //Carga Sistemas
            HashMap<Integer, Sistema> hashSistemas = new HashMap();
            List<Sistema> listaSistemas = getSistemaRemoto().consultarTodos(bean.getConexion().getEmpresa().getId());
            for (Sistema sistema : listaSistemas) {
                hashSistemas.put(sistema.getId(), sistema);
            }
            bean.setHashSistemas(hashSistemas);
            bean.setListaSistemas(listaSistemas);
            bean.setSprints(getGpSprintRemoto().listarTodos());
        } catch (Exception ex) {
        }
    }

    private SolicitudHistorico generarInformacionHistorico(Solicitud sol, int tipo, int idPersona) {
        SolicitudHistorico historico = new SolicitudHistorico();
        historico.setSolicitud(new Solicitud(sol.getId()));
        historico.setPersona(new Persona(idPersona));
        historico.setMaeEstado(sol.getMaeEstado());
        if (historico.getMaeEstado() == ESTADO_MAE_AUTORIZADO) {
            historico.setDescripcion("Autorizado por "+sol.getPersonaSistema().getNombreCompleto());
        }
        if (historico.getMaeEstado() == ESTADO_MAE_CANCELADO) {
            historico.setDescripcion("Rechazado por "+sol.getPersonaSistema().getNombreCompleto());
        }
        historico.setTipo(tipo);
        return historico;
    }

    private Integer consultarIdEstadoCreado(SolicitudBean bean) throws Exception {
        Integer idEstadoValidoAutorizar = (PropApl.getInstance().get(PropApl.ID_ESTADO_PERMITIDO_ACTUALIZAR) != null) ? Integer.parseInt(PropApl.getInstance().get(PropApl.ID_ESTADO_PERMITIDO_ACTUALIZAR)) : null;
        if (idEstadoValidoAutorizar == null) {
            throw new Exception("Por favor verifique la existencia de parámetro id_permitido_actualizar de la tabla gn_configuracion.");
        }
        return idEstadoValidoAutorizar;
    }

    public void verificarAsignarOrdenamientoFinal(Solicitud solicitud, SolicitudBean bean) {
        try {
            List<GnMaestroAccion> lista = new ArrayList<>(); /* getMaestroAccionRemoto().
                    consultarPorTipoMaestro(solicitud.getMaeEstado());*/
            if (!lista.isEmpty() && lista.get(0).getIdGrupo() == Solicitud.GRUPO_FINALIZADO) {
                solicitud.setOrden(Solicitud.ORDENAMIENTO_FINAL);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void autoCompletarPersonaSistema(SolicitudBean bean) {
        try {
            List<Persona> listaPersonasSistema = new ArrayList();
            Sistema sistema = (getSistemaRemoto().consultar(bean.getObjeto().getSistemas().getId()));
            listaPersonasSistema.add(sistema.getPersona());
            bean.setListaPersonasSistema(listaPersonasSistema);
            bean.getObjeto().setPersonaSistema(sistema.getPersona());
            bean.getObjeto().setPersonaAsignada(sistema.getPersona());
            autoCompletarPersonaAsignada(bean);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

//    @Override
    public void autoCompletarPersonaAsignada(SolicitudBean bean) throws Exception {
        try {
            List<Persona> listaPersonasAsignadas = new ArrayList();
            HashMap<Integer, Persona> hashPersonas = new HashMap();
            if (!bean.isAccionAdicional1()) {
                Area area = getAreaRemoto().consultarPorPersona(bean.getConexion().getUsuario().getPersona().getId());
                Area areaCargo = area != null ? area.getArea() : null;
                if (areaCargo != null) {
                    listaPersonasAsignadas.addAll(
                            getPersonaRemoto().consultarLista(
                                    bean.getConexion().getEmpresa().getId(),
                                    bean.getObjeto().getPersonaSistema().getArea().getId(),
                                    areaCargo.getId(),
                                    bean.getConexion().getUsuario().getPersona().getId(),
                                    null,
                                    null,
                                    Persona.MODULO_SOLICITUDES_DESARROLLO
                            )
                    );
                }
                listaPersonasAsignadas.addAll(getPersonaRemoto().consultarLista(
                        bean.getConexion().getEmpresa().getId(),
                        bean.getObjeto().getPersonaSistema().getArea().getId(),
                        null,
                        bean.getObjeto().getPersonaSistema().getId(),
                        null,
                        null,
                        Persona.MODULO_SOLICITUDES_DESARROLLO)
                );
                for (Persona persona : listaPersonasAsignadas) {
                    hashPersonas.put(persona.getId(), persona);
                }
            } else {
                listaPersonasAsignadas = (getPersonaRemoto().consultarTodas(
                        bean.getConexion().getEmpresa().getId(),
                        Persona.MODULO_SOLICITUDES_DESARROLLO));
                for (Persona persona : listaPersonasAsignadas) {
                    hashPersonas.put(persona.getId(), persona);
                }
            }
            bean.setListaPersonas(listaPersonasAsignadas);
            if (bean.getObjeto().getPersonaAsignada() != null) {
                bean.getObjeto().setPersonaAsignada(hashPersonas.get(bean.getObjeto().getPersonaAsignada().getId()));
            }
        } catch (Exception e) {
            throw new Exception("");
        }
    }

    private String crearArchivo(SolicitudAdjunto adjunto) {
        boolean guardado = false;
        OutputStream destino = null;
        try {
            File archivo = new File(adjunto.getRuta(), adjunto.getArchivo());
            destino = new FileOutputStream(archivo);
            IOUtils.copy(adjunto.getInputStream(), destino);
            IOUtils.closeQuietly(adjunto.getInputStream());
            IOUtils.closeQuietly(destino);
            return archivo.getPath();
        } catch (IOException e) {
            guardado = false;
        } finally {
            if (destino != null) {
                try {
                    destino.close();
                } catch (IOException e) {
                }
            }
        }
        return "";
    }

    public void consultarSprints(SolicitudBean bean) {
        try {
            bean.getParamConsulta2().setParametroConsulta1("Externo");
            bean.getParamConsulta2().setCantidadRegistros(getGpSprintRemoto().consultarCantidadLista(bean.getParamConsulta2()));
            bean.setListaSprints(getGpSprintRemoto().consultarLista(bean.getParamConsulta2()));
        } catch (Exception e) {
            bean.addError("Hubo un error consultando los sprint, favor contactar con el adminitrador");
        }
    }
    
    public void actualizarSprint(SolicitudBean bean) {
        try {
            getSolicitudRemoto().actualizarSprint(bean.getObjeto());
            bean.addMensaje("Se actualizo de manera exitosa");
        } catch (Exception e) {
            bean.addError("Hubo un fallo actualizando la solicitud, favor comunicarse con el adminitrador");
        }
    }

}
