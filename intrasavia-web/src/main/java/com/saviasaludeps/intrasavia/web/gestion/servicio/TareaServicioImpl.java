package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Actividad;
import com.saviasaludeps.intrasavia.dominio.gestion.Adjunto;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.GpConfiguracion;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.administracion.CalendarioRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ActividadRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.AgrupadorRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.SolicitudRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.TareaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Validacion;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.TareaBean;
import com.saviasaludeps.intrasavia.web.utilidades.Correo;
import com.saviasaludeps.intrasavia.web.utilidades.NotificacionesGP;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import org.apache.poi.util.IOUtils;

/**
 *
 * @author raul-palacios
 */
public class TareaServicioImpl extends AccionesBO implements TareaServicioIface {

    private TareaRemoto getTareaRemoto() throws Exception {
        return (TareaRemoto) RemotoEJB.getEJBRemoto("TareaServicio", TareaRemoto.class.getName());
    }

    private ProyectoRemoto getProyectoRemoto() throws Exception {
        return (ProyectoRemoto) RemotoEJB.getEJBRemoto("ProyectoServicio", ProyectoRemoto.class.getName());
    }

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }

    private AgrupadorRemoto getAgrupadorRemoto() throws Exception {
        return (AgrupadorRemoto) RemotoEJB.getEJBRemoto("AgrupadorServicio", AgrupadorRemoto.class.getName());
    }

    private ActividadRemoto getActividadRemoto() throws Exception {
        return (ActividadRemoto) RemotoEJB.getEJBRemoto("ActividadServicio", ActividadRemoto.class.getName());
    }

    private AreaRemoto getAreaRemoto() throws Exception {
        return (AreaRemoto) RemotoEJB.getEJBRemoto("AreaServicio", AreaRemoto.class.getName());
    }

    private CalendarioRemoto getCalendarioRemoto() throws Exception {
        return (CalendarioRemoto) RemotoEJB.getEJBRemoto("CalendarioServicio", CalendarioRemoto.class.getName());
    }

    //Remoto de Solicitud
    private SolicitudRemoto getSolicitudRemoto() throws Exception {
        return (SolicitudRemoto) RemotoEJB.getEJBRemoto("SolicitudServicio", SolicitudRemoto.class.getName());
    }

    @Override
    public void Accion(TareaBean bean) {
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
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_LISTAR:
                            listarSolicitud(bean);
                            break;
                    }
                    break;
                case Url.ACCION_ADICIONAL_2:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_EDITAR:
                            gestionar(bean);
                            break;
                        case Url.ACCION_MODIFICAR:
                            modificarGestion(bean);
                            break;
                    }
                    break;
                case Url.ACCION_ADICIONAL_3:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_EDITAR:
                            editarAsignado(bean);
                            break;
                        case Url.ACCION_MODIFICAR:
                            modificarAsignado(bean);
                            break;
                    }
                    break;
                case Url.ACCION_ADICIONAL_4:
                    break;
                case Url.ACCION_ADICIONAL_5:
                    break;
                default:
                    break;
            }
            cargas(bean);
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    @Override
    public boolean existeTareaParaSolicitud(TareaBean bean, Integer solicitudId) {
        if (solicitudId == null) {
            return false;
        }
        try {
            ParamConsulta pc = new ParamConsulta();
            pc.setEmpresaId(bean.getConexion().getEmpresa().getId());
            pc.setRegistrosPagina(1);
            if (pc.getFiltros() == null) {
                pc.setFiltros(new HashMap<>());
            }
            pc.getFiltros().put("solicitud.id", solicitudId.toString());
            int cantidad = getTareaRemoto().consultarCantidadLista(pc);
            return cantidad > 0;
        } catch (Exception e) {
            return false;
        }
    }

    private void listarSolicitud(TareaBean bean) {
        try {
            bean.getParamConsultaSolicitudes().setCantidadRegistros(getSolicitudRemoto().consultarCantidadLista(bean.getParamConsultaSolicitudes()));
            bean.setListaSolicitudes(getSolicitudRemoto().consultarLista(bean.getParamConsultaSolicitudes()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void listar(TareaBean bean) {
        try {
            Integer[] estadosProyecto = {Proyecto.ESTADO_EN_PROCESO, Proyecto.ESTADO_CANCELADO, Proyecto.ESTADO_FINALIZADO,
                Proyecto.ESTADO_PENDIENTE, Proyecto.ESTADO_SUSPENDIDO};
            if (!bean.isAccionAdicional1()) {
                bean.getParamConsulta().setParametroConsulta4(estadosProyecto);
                Persona objPersona = bean.getConexion().getUsuario().getPersona();
                bean.getParamConsulta().setParametroConsulta2((objPersona == null) ? null : objPersona.getId());
                //Área a cargo
                Area area = getAreaRemoto().consultarPorPersona(objPersona.getId());
                Area objAreaCargo = area != null ? area.getArea() : null;
                bean.getParamConsulta().setParametroConsulta3((objAreaCargo == null) ? null : objAreaCargo.getId());
            }
            bean.getParamConsulta().setCantidadRegistros(getTareaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            //Añadir tareas asignadas al area
            bean.setRegistros(getTareaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(TareaBean bean) {
        try {
            // Limpiar listas
            bean.setListaActividades(null);
            bean.setListaAdjuntos(null);
            bean.setListaPersonaActividades(null);

            // Consultar la tarea por ID
            Tarea tarea = getTareaRemoto().consultar(bean.getObjeto().getId());

            // Cargar actividades
            List<Actividad> listaActividades = getActividadRemoto().consultarTodas(
                    bean.getConexion().getEmpresa().getId(),
                    null,
                    tarea.getId()
            );
            if (listaActividades != null && !listaActividades.isEmpty()) {
                bean.setListaActividades(listaActividades);
                tarea.setListaActividades(listaActividades);
            }

            // Cargar adjuntos
            List<Adjunto> listaAdjuntos = getTareaRemoto().consultarAdjuntos(tarea.getId());
            if (listaAdjuntos != null && !listaAdjuntos.isEmpty()) {
                bean.setListaAdjuntos(listaAdjuntos);
                tarea.setListaAdjuntos(listaAdjuntos);
            }

            // Asignar la tarea al bean
            bean.setObjeto(tarea);

            // Cargar personas de actividades
            List<Persona> listaPersonasActividad = new ArrayList<>();
            for (Actividad actividad : listaActividades) {
                if (actividad.getPersona() != null && !isSetPersona(listaPersonasActividad, actividad.getPersona().getId())) {
                    listaPersonasActividad.add(actividad.getPersona());
                }
            }
            bean.setListaPersonaActividades(listaPersonasActividad);

            // Cargar datos del proyecto si aplica
            List<Proyecto> listaProyectos = getProyectoRemoto().consultarTodos(
                    bean.getConexion().getEmpresa().getId(), // empresaId
                    null, // areaId
                    null, // areaCargoId
                    null, // personaId
                    null // estados
            );
            HashMap<Integer, Proyecto> hashProyectos = new HashMap<>();
            for (Proyecto proyecto : listaProyectos) {
                hashProyectos.put(proyecto.getId(), proyecto);
            }
            bean.setHashProyectos(hashProyectos);

            if (tarea.getProyecto() != null && tarea.getProyecto().getId() != null) {
                tarea.setProyecto(hashProyectos.get(tarea.getProyecto().getId()));
            }

            // Cargar todas las áreas (opcional pero recomendado como en editar)
            List<Area> listaAreas = getAreaRemoto().consultarTodasFiltro(
                    bean.getConexion().getEmpresa().getId(), null, null, null
            );
            HashMap<Integer, Area> hashAreas = new HashMap<>();
            for (Area area : listaAreas) {
                hashAreas.put(area.getId(), area);
            }
            bean.setListaAreas(listaAreas);
            bean.setHashAreas(hashAreas);

            // Cargar solicitud si aplica
            if (tarea.getSolicitud() != null && tarea.getSolicitud().getId() != null) {
                try {
                    SolicitudRemoto solicitudRemoto = getSolicitudRemoto();
                    Solicitud solicitudCompleta = solicitudRemoto.consultar(tarea.getSolicitud().getId());
                    if (solicitudCompleta != null) {
                        tarea.setSolicitud(solicitudCompleta);
                    }
                } catch (Exception ex) {
                    bean.addError("No se pudo cargar la información de la solicitud: " + ex.getMessage());
                }
            }
        } catch (Exception e) {
            bean.addError("Error al cargar la información de la tarea: " + e.getMessage());
        }
    }

    private void crear(TareaBean bean) {
        try {
            if (bean.getConexion().getUsuario().getPersona() == null) {
                bean.addError("El usuario no tiene una persona asignada");
                return;
            }
            List<Area> listaAreas;
            bean.setListaPersonas(null);
            bean.setPersonasSeleccionadas(null);
            HashMap<Integer, Area> hashAreas = new HashMap();
            bean.setObjeto(new Tarea());
            bean.setEstadoAnterior(null);
            bean.setListaAdjuntos(new ArrayList());
            //Todas las áreas
            listaAreas = getAreaRemoto().consultarTodasFiltro(
                    bean.getConexion().getEmpresa().getId(),
                    null, null, null
            );
            for (Area area : listaAreas) {
                hashAreas.put(area.getId(), area);
            }
            bean.setListaAreas(listaAreas);
            bean.setHashAreas(hashAreas);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(TareaBean bean) {
        try {
            Tarea tarea = getTareaRemoto().consultar(bean.getObjeto().getId());
            if (tarea.getPersona() == null) {
                bean.addError("Error: la tarea no tiene una persona asignada");
                return;
            }
            if (tarea.getPersonaCrea() == null) {
                bean.addError("Error: no se encuentra quien es la persona creadora de esta tarea.");
                return;
            }
            if (!bean.getConexion().getUsuario().getPersona().getId().equals(tarea.getPersonaCrea().getId())
                    && !bean.getConexion().getUsuario().getPersona().getId().equals(tarea.getPersona().getId())) {
                bean.addError("Solo " + tarea.getPersonaCrea().getNombreCompleto() + " o " + tarea.getPersona().getNombreCompleto() + " pueden editar la tarea");
                return;
            }

            bean.setEstadoAnterior(tarea.getEstado());
            //Actividades
            List<Actividad> listaActividades = getActividadRemoto().consultarTodas(
                    bean.getConexion().getEmpresa().getId(),
                    null,
                    tarea.getId()
            );
            List<Actividad> actividadesOriginales = new ArrayList();
            List<Actividad> actividadesNuevos = new ArrayList();
            for (Actividad actividad : listaActividades) {
                actividadesOriginales.add(actividad);
                actividadesNuevos.add(actividad);
            }
            tarea.setListaActividades(actividadesOriginales);
            bean.setListaActividades(actividadesNuevos);
            //Adjuntos
            List<Adjunto> listaAdjuntos = getTareaRemoto().consultarAdjuntos(tarea.getId());
            List<Adjunto> adjuntosOriginales = new ArrayList();
            List<Adjunto> adjuntosNuevos = new ArrayList();
            for (Adjunto adjunto : listaAdjuntos) {
                adjuntosOriginales.add(adjunto);
                adjuntosNuevos.add(adjunto);
            }
            tarea.setListaAdjuntos(adjuntosOriginales);
            bean.setListaAdjuntos(adjuntosNuevos);
            bean.setObjeto(tarea);
            //Todas las áreas
            List<Area> listaAreas = new ArrayList();
            HashMap<Integer, Area> hashAreas = new HashMap();
            listaAreas = getAreaRemoto().consultarTodasFiltro(
                    bean.getConexion().getEmpresa().getId(),
                    null, null, null
            );
            for (Area area : listaAreas) {
                hashAreas.put(area.getId(), area);
            }
            bean.setListaAreas(listaAreas);
            bean.setHashAreas(hashAreas);
            // ASignar solicitud
            if (tarea.getSolicitud() != null && tarea.getSolicitud().getId() != null) {
                try {
                    SolicitudRemoto solicitudRemoto = getSolicitudRemoto();
                    Solicitud solicitudCompleta = solicitudRemoto.consultar(tarea.getSolicitud().getId());
                    if (solicitudCompleta != null) {
                        tarea.setSolicitud(solicitudCompleta);
                    }
                } catch (Exception ex) {
                    bean.addError("No se pudo cargar la información de la solicitud: " + ex.getMessage());
                }
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editarAsignado(TareaBean bean) {
        try {
            Tarea tarea = getTareaRemoto().consultar(bean.getObjeto().getId());
            bean.setObjeto(tarea);
            List<Area> listaAreas;
            HashMap<Integer, Area> hashAreas = new HashMap();
            //Todas las áreas
            listaAreas = getAreaRemoto().consultarTodasFiltro(
                    bean.getConexion().getEmpresa().getId(),
                    null, null, null
            );
            for (Area area : listaAreas) {
                hashAreas.put(area.getId(), area);
            }
            bean.setListaAreas(listaAreas);
            bean.setHashAreas(hashAreas);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(TareaBean bean) {
        if (bean.getPersonasSeleccionadas() == null) {
            bean.addError("Debe seleccionar al menos una persona asignada, presione el botón seleccionar en el apartado Asignado");
            return;
        }
        if (bean.getPersonasSeleccionadas().length == 0) {
            bean.addError("Debe seleccionar al menos una persona asignada, presione el botón seleccionar en el apartado Asignado");
            return;
        }
        if (bean.getConexion().getUsuario().getPersona() == null) {
            bean.addError("Error valor nulo en persona");
            return;
        }
        if (!isDiaHabil(bean.getObjeto().getFechaInicio())) {
            bean.addError("Error la fecha inicio debe ser un día habil");
            return;
        }
        try {
            for (int x = 0; x <= (bean.getPersonasSeleccionadas().length - 1); x++) {
                bean.getObjeto().setId(null);
                Persona persona = getPersonaRemoto().consultar(bean.getPersonasSeleccionadas()[x]);
                bean.getObjeto().setPersona(persona);

                if (bean.getObjeto().getRecurrencia() != Tarea.RECURRENCIA_NO_RECURRENTE) {
                    bean.getObjeto().setEstado(Tarea.ESTADO_EN_PROCESO);
                } else {
                    bean.getObjeto().setEstado(Tarea.ESTADO_PENDIENTE);
                }
                bean.auditoriaGuardar(bean.getObjeto());
                bean.getObjeto().setPersonaCrea(bean.getConexion().getUsuario().getPersona());
                bean.getObjeto().setId(getTareaRemoto().insertar(bean.getObjeto()));
                registrarCambioEstado(bean);
                getProyectoRemoto().actualizarAvance(bean.getObjeto().getProyecto().getId());
                //Insertar
                Actividad actividad = new Actividad();
                actividad.setProyecto(new Proyecto(bean.getObjeto().getId()));
                actividad.setPersona(bean.getConexion().getUsuario().getPersona());
                actividad.setTarea(new Tarea(bean.getObjeto().getId()));
                actividad.setTipo(Actividad.TIPO_INICIAL);
                actividad.setDescripcion("Fecha de creación: " + new Date());
                //ADJUNTOS
                List<Adjunto> adjuntosNuevos = bean.getListaAdjuntos();
                //Insertar nuevos
                for (Adjunto adjuntoNuevo : adjuntosNuevos) {
                    if (adjuntoNuevo.getIdInsertar() != null && adjuntoNuevo.getIdInsertar() != 0) {
                        //Insertar
                        adjuntoNuevo.setTarea(new Tarea(bean.getObjeto().getId()));
                        adjuntoNuevo.getGenerarArchivo();
                        if ((bean.getPersonasSeleccionadas().length) > 1) {
                            if (adjuntoNuevo.getGuardado() == null) {
                                String rutaArchivoGuardado = crearArchivo(adjuntoNuevo);
                                if (!rutaArchivoGuardado.equals("")) {
                                    adjuntoNuevo.setGuardado(true);
                                    adjuntoNuevo.setRutaArchivoGuardado(rutaArchivoGuardado);
                                }
                            } else {
                                copiarArchivo(adjuntoNuevo.getRutaArchivoGuardado(), adjuntoNuevo.getRuta() + adjuntoNuevo.getArchivo());
                            }
                        } else if (bean.getPersonasSeleccionadas().length == 1) {
                            crearArchivo(adjuntoNuevo);
                        }
                        bean.auditoriaGuardar(adjuntoNuevo);
                        getTareaRemoto().insertarAdjunto(adjuntoNuevo);
                    }
                }
            }
            bean.setListaAdjuntos(new ArrayList<Adjunto>());
            if (bean.getObjeto().getRecurrencia() == Tarea.RECURRENCIA_NO_RECURRENTE) {
                String asunto = "Tarea Asignada";
                String mensaje = "El usuario " + bean.getObjeto().getPersonaCrea().getNombreCompleto()
                        + " le asigno la tarea " + bean.getObjeto().getId()
                        + " - " + bean.getObjeto().getNombre();
                enviarCorreo(bean.getObjeto().getPersona().getCorreoElectronico(), asunto, mensaje);
            }
            NotificacionesGP notificaciones = new NotificacionesGP();
            notificaciones.procesarNotificacion(null, bean.getObjeto(), null,
                    GpConfiguracion.TIPO_NOTIFICACION_TAREA_ASIGNACION, bean.getConexion().getUsuario().getPersona());
            if (bean.getPersonasSeleccionadas().length == 1) {
                bean.addMensaje("Se creo la tarea satisfactoriamente");
            } else {
                bean.addMensaje("Se crearon " + bean.getPersonasSeleccionadas().length + " tareas");
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(TareaBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getTareaRemoto().actualizar(bean.getObjeto());
            //ACTUALIZAR AVANCE DEL PROYECTO
//            Tarea tarea = getTareaRemoto().consultar(bean.getObjeto().getId());
            getProyectoRemoto().actualizarAvance(bean.getObjeto().getProyecto().getId());
            //ACTIVIDADES
            List<Actividad> actividadesOriginales = bean.getObjeto().getListaActividades();
            List<Actividad> actividadesNuevos = bean.getListaActividades();
            //Insertar nuevos
            for (Actividad actividadNuevo : actividadesNuevos) {
                if (actividadNuevo.getIdInsertar() != null && actividadNuevo.getIdInsertar() != 0) {
                    //Insertar
                    actividadNuevo.setProyecto(new Proyecto(bean.getObjeto().getId()));
                    actividadNuevo.setTarea(new Tarea(bean.getObjeto().getId()));
                    bean.auditoriaGuardar(actividadNuevo);
                    if (actividadNuevo.getFechaHora() == null) {
                        actividadNuevo.setFechaHora(new Date());
                    }
                    getActividadRemoto().insertar(actividadNuevo);
                }
            }
            //Borrar retirados
            for (Actividad actividadOriginal : actividadesOriginales) {
                boolean borrar = true;
                for (Actividad actividadNuevo : actividadesNuevos) {
                    if (Objects.equals(actividadOriginal.getId(), actividadNuevo.getId())) {
                        borrar = false;
                        break;
                    }
                }
                if (borrar) {
                    if (actividadOriginal.getTipo() == Actividad.TIPO_ESTADO || actividadOriginal.getTipo() == Actividad.TIPO_REASIGNACION) {
                        bean.addMensaje("No se eliminaron las actividades de cambio de estado o reasignación");
                    } else {
                        try {
                            getAgrupadorRemoto().eliminar(actividadOriginal.getId());
                        } catch (Exception e) {
                            bean.addMensaje(e.getMessage());
                        }
                    }
                }
            }
            //Agregar actividad por cambio de estado
            registrarCambioEstado(bean);
            //ADJUNTOS
            List<Adjunto> adjuntosOriginales = bean.getObjeto().getListaAdjuntos();
            List<Adjunto> adjuntosNuevos = bean.getListaAdjuntos();
            //Insertar nuevos
            for (Adjunto adjuntoNuevo : adjuntosNuevos) {
                if (adjuntoNuevo.getIdInsertar() != null && adjuntoNuevo.getIdInsertar() != 0) {
                    //Insertar
                    adjuntoNuevo.setTarea(new Tarea(bean.getObjeto().getId()));
                    adjuntoNuevo.getGenerarArchivo();
                    crearArchivo(adjuntoNuevo);
                    adjuntoNuevo.setInputStream(null);
                    bean.auditoriaGuardar(adjuntoNuevo);
                    getTareaRemoto().insertarAdjunto(adjuntoNuevo);
                }
            }
            //Borrar retirados
            for (Adjunto adjuntoOriginal : adjuntosOriginales) {
                boolean borrar = true;
                for (Adjunto adjuntoNuevo : adjuntosNuevos) {
                    if (Objects.equals(adjuntoOriginal.getId(), adjuntoNuevo.getId())) {
                        borrar = false;
                        break;
                    }
                }
                if (borrar) {
                    try {
                        getTareaRemoto().eliminarAdjunto(adjuntoOriginal.getId());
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

    private void modificarAsignado(TareaBean bean) {
        try {
            Tarea tarea = getTareaRemoto().consultar(bean.getObjeto().getId());
            if (bean.getObjeto().getPersona() == null) {
                bean.addError("Error la persona regreso un valor ");
            }
            bean.auditoriaModificar(bean.getObjeto());
            getTareaRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se ha reasignado la tarea " + bean.getObjeto().getNombre());
            //Insertar
            Actividad actividad = new Actividad();
            actividad.setProyecto(new Proyecto(bean.getObjeto().getId()));
            actividad.setPersona(bean.getConexion().getUsuario().getPersona());
            actividad.setTarea(new Tarea(bean.getObjeto().getId()));
            actividad.setTipo(Actividad.TIPO_REASIGNACION);
            actividad.setDescripcion("De: " + tarea.getPersona().getNombreCompleto() + " a "
                    + bean.getObjeto().getPersona().getNombreCompleto() + " Motivo: " + bean.getMotivoReasignacion());
            bean.auditoriaGuardar(actividad);
            if (actividad.getFechaHora() == null) {
                actividad.setFechaHora(new Date());
            }
            getActividadRemoto().insertar(actividad);
            NotificacionesGP notificaciones = new NotificacionesGP();
            notificaciones.procesarNotificacion(null, bean.getObjeto(), null,
                    GpConfiguracion.TIPO_NOTIFICACION_TAREA_ASIGNACION, null);// bean.getConexion().getPersona());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void gestionar(TareaBean bean) {
        try {
            Tarea tarea = getTareaRemoto().consultar(bean.getObjeto().getId());
            if (tarea.getSolicitud() != null && tarea.getSolicitud().getId() != null) {
                try {
                    SolicitudRemoto solicitudRemoto = getSolicitudRemoto();
                    Solicitud solicitudCompleta = solicitudRemoto.consultar(tarea.getSolicitud().getId());
                    if (solicitudCompleta != null) {
                        tarea.setSolicitud(solicitudCompleta);
                    }
                } catch (Exception ex) {
                    bean.addError("No se pudo cargar la información de la solicitud: " + ex.getMessage());
                }
            }
            bean.setEstadoAnterior(tarea.getEstado());
            //ACTIVIDADES
            List<Actividad> listaActividades = getActividadRemoto().consultarTodas(
                    bean.getConexion().getEmpresa().getId(),
                    null,
                    tarea.getId()
            );
            bean.setListaActividades(listaActividades);
            tarea.setListaActividades(listaActividades);
            //ADJUNTOS
            List<Adjunto> listaAdjuntos = getTareaRemoto().consultarAdjuntos(tarea.getId());
            List<Adjunto> adjuntosOriginales = new ArrayList();
            List<Adjunto> adjuntosNuevos = new ArrayList();
            for (Adjunto adjunto : listaAdjuntos) {
                adjuntosOriginales.add(adjunto);
                adjuntosNuevos.add(adjunto);
            }
            tarea.setListaAdjuntos(adjuntosOriginales);
            bean.setListaAdjuntos(adjuntosNuevos);
            bean.setObjeto(tarea);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificarGestion(TareaBean bean) {
        try {
            Tarea tarea = getTareaRemoto().consultar(bean.getObjeto().getId());
            //Prevenir que un estado retroceda en gestión
            if (!Validacion.validarEstadoTareaGestion(tarea.getEstado(), bean.getObjeto().getEstado())) {
                bean.addMensaje("No puedes regresar la tarea a un estado anterior desde la opción gestionar");
                return;
            }
            //Prevenir fecha inicio real nula cuando ya se tenia una fecha establecida
            if (tarea.getFechaInicioReal() != null && bean.getObjeto().getFechaInicioReal() == null) {
                bean.addMensaje("No puedes remover la fecha inicio real si la tarea ya tenia una fecha indicada.");
                return;
            }
            //Agregar fecha fin real si la tarea paso a finalizado y no se le asigno fecha fin real
            if (bean.getObjeto().getFechaFinReal() == null && bean.getObjeto().getEstado() == Tarea.ESTADO_FINALIZADO) {
                bean.getObjeto().setFechaFinReal(new Date());
            }
            //Agregar fecha inicio real si la tarea paso a finalizado y no se le asigno fecha inicio real
            if (bean.getObjeto().getFechaInicioReal() == null && bean.getObjeto().getEstado() == Tarea.ESTADO_EN_PROCESO
                    && (tarea.getEstado() == Tarea.ESTADO_PENDIENTE)) {
                bean.getObjeto().setFechaInicioReal(new Date());
            }
            SimpleDateFormat sdf = new SimpleDateFormat("YYYY-MM-dd HH:mm:ss");
            bean.auditoriaModificar(bean.getObjeto());
            getTareaRemoto().actualizar(bean.getObjeto());
            //Agregar actividad cambio estado
            if (tarea.getAvance() != bean.getObjeto().getAvance()) {
                Actividad actividad = new Actividad();
                actividad.setDescripcion("Avance anterior: " + tarea.getAvance() + "% nuevo avance: " + bean.getObjeto().getAvance() + "%");
                actividad.setTarea(new Tarea(bean.getObjeto().getId()));
                actividad.setPersona(bean.getConexion().getUsuario().getPersona());
                actividad.setProyecto(new Proyecto(bean.getObjeto().getProyecto().getId()));
                actividad.setFechaHora(new Date());
                actividad.setTipo(Actividad.TIPO_AVANCE);
                bean.auditoriaGuardar(actividad);
                getActividadRemoto().insertar(actividad);
            }
            bean.addMensaje("Se actualizó un registro de manera exitosa");
            //ACTUALIZAR AVANCE DEL PROYECTO
            getProyectoRemoto().actualizarAvance(bean.getObjeto().getProyecto().getId());
            //ACTIVIDADES
            List<Actividad> actividadesOriginales = bean.getObjeto().getListaActividades();
            List<Actividad> actividadesNuevos = bean.getListaActividades();
            //INSERTAR NUEVOS
            for (Actividad actividadNuevo : actividadesNuevos) {
                if (actividadNuevo.getIdInsertar() != null && actividadNuevo.getIdInsertar() != 0) {
                    //Insertar
                    actividadNuevo.setTarea(new Tarea(bean.getObjeto().getId()));
                    actividadNuevo.setProyecto(new Proyecto(bean.getObjeto().getId()));
                    bean.auditoriaGuardar(actividadNuevo);
                    if (actividadNuevo.getFechaHora() == null) {
                        actividadNuevo.setFechaHora(new Date());
                    }
                    getActividadRemoto().insertar(actividadNuevo);
                }
            }
            //BORRAR RETIRADOS
            for (Actividad actividadOriginal : actividadesOriginales) {
                boolean borrar = true;
                boolean editar = false;
                for (Actividad actividadNuevo : actividadesNuevos) {
                    if (Objects.equals(actividadOriginal.getId(), actividadNuevo.getId())) {
                        borrar = false;
                        if (actividadNuevo.getIdInsertar() != null && actividadNuevo.getIdInsertar() == 0) {
                            editar = true;
                        }
                        break;
                    }
                }
                if (borrar) {
                    try {
//                        if (getTareaRemoto().consultar(actividadOriginal.getId()) != null) {
//                            throw new Exception("No se borro la actividad '" + sdf.format(actividadOriginal.getFechaHora()) + "' dado que tiene actividades asignadas");
//                        }
                        getAgrupadorRemoto().eliminar(actividadOriginal.getId());
                    } catch (Exception e) {
                        bean.addMensaje(e.getMessage());
                    }
                }
                if (editar) {
                    try {
                        if (getAgrupadorRemoto().consultar(actividadOriginal.getId()) == null) {
                            throw new Exception("No se edito la actividad de las '" + sdf.format(actividadOriginal.getFechaHora()) + " dado que esta ya no se encontraba registrada");
                        }
                        getActividadRemoto().actualizar(actividadOriginal);
                    } catch (Exception e) {
                        bean.addMensaje(e.getMessage());
                    }
                }
            }
            //Agregar actividad por cambio de estado
            registrarCambioEstado(bean);
            //ADJUNTOS
            List<Adjunto> adjuntosOriginales = bean.getObjeto().getListaAdjuntos();
            List<Adjunto> adjuntosNuevos = bean.getListaAdjuntos();
            //INSERTAR NUEVOS
            for (Adjunto adjuntoNuevo : adjuntosNuevos) {
                if (adjuntoNuevo.getIdInsertar() != null && adjuntoNuevo.getIdInsertar() != 0) {
                    //Insertar
                    adjuntoNuevo.setTarea(new Tarea(bean.getObjeto().getId()));
                    adjuntoNuevo.getGenerarArchivo();
                    crearArchivo(adjuntoNuevo);
                    adjuntoNuevo.setInputStream(null);
                    bean.auditoriaGuardar(adjuntoNuevo);
                    getTareaRemoto().insertarAdjunto(adjuntoNuevo);
                }
            }
            //BORRAR RETIRADOS
            for (Adjunto adjuntoOriginal : adjuntosOriginales) {
                boolean borrar = true;
                for (Adjunto adjuntoNuevo : adjuntosNuevos) {
                    if (Objects.equals(adjuntoOriginal.getId(), adjuntoNuevo.getId())) {
                        borrar = false;
                        break;
                    }
                }
                if (borrar) {
                    try {
                        getTareaRemoto().eliminarAdjunto(adjuntoOriginal.getId());
                    } catch (Exception e) {
                        bean.addMensaje(e.getMessage());
                    }
                }
            }
            NotificacionesGP notificaciones = new NotificacionesGP();
            notificaciones.procesarNotificacion(null, bean.getObjeto(), null,
                    GpConfiguracion.TIPO_NOTIFICACION_TAREA_GESTION, bean.getConexion().getUsuario().getPersona());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(TareaBean bean) {
        try {
            bean.setObjeto(getTareaRemoto().eliminar(bean.getObjeto().getId()));
            getProyectoRemoto().actualizarAvance(bean.getObjeto().getProyecto().getId());
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(TareaBean bean) {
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
    public void cargaInial(TareaBean bean) {
        try {
            bean.setListaPersonas(new ArrayList<Persona>());
            Persona objPersona = bean.getConexion().getUsuario().getPersona();
            Area objArea = getAreaRemoto().consultarPorPersona(objPersona.getId());
            //Validar datos necesarios
            if (!Validacion.validarAreaPersona(objPersona, objArea)) {
                bean.addError("Su usuario no cuenta con un área o persona asociada");
//                return;
            }
            Area objAreaCargo = objArea != null ? objArea.getArea() : null;
            //--------------------------------------
            //CARGAR PROYECTOS
            Integer[] estadosProyectos = {Proyecto.ESTADO_EN_PROCESO};
            HashMap<Integer, Proyecto> hashProyectos = new HashMap();
            List<Proyecto> listaProyectos;
            if (!bean.isAccionAdicional1()) {
                if (objAreaCargo == null) {
                    listaProyectos = getProyectoRemoto().consultarTodos(
                            bean.getConexion().getEmpresa().getId(),
                            objArea.getId(),
                            null,
                            objPersona.getId(),
                            estadosProyectos
                    );
                } else {
                    listaProyectos = getProyectoRemoto().consultarTodos(
                            bean.getConexion().getEmpresa().getId(),
                            objArea.getId(),
                            objAreaCargo.getId(),
                            objPersona.getId(),
                            estadosProyectos);
                }
                //CARGAR TODOS LOS PROYECTOS
            } else {
                listaProyectos = getProyectoRemoto().consultarTodos(
                        bean.getConexion().getEmpresa().getId(),
                        null,
                        null,
                        null,
                        null
                );
            }
            for (Proyecto proveedor : listaProyectos) {
                hashProyectos.put(proveedor.getId(), proveedor);
            }
            bean.setListaProyectos(listaProyectos);
            bean.setHashProyectos(hashProyectos);
            //CARGAR AREAS FILTROS
            List<Area> listaAreas;
            HashMap<Integer, Area> hashAreas = new HashMap();
            //Solo área a cargo y area a la que pertenece
            //Incluye tareas asignadas de otra areas
            if (!bean.isAccionAdicional1()) {
                if (objAreaCargo != null) {
                    listaAreas = getAreaRemoto().consultarTodasFiltro(
                            bean.getConexion().getEmpresa().getId(),
                            objArea.getId(),
                            objAreaCargo.getId(),
                            null
                    );
                } else {
                    listaAreas = getAreaRemoto().consultarTodasFiltro(
                            bean.getConexion().getEmpresa().getId(),
                            objArea.getId(),
                            null,
                            null);
                }
            } else {
                listaAreas = getAreaRemoto().consultarTodasFiltro(
                        bean.getConexion().getEmpresa().getId(),
                        null, null, null
                );
            }
            for (Area area : listaAreas) {
                hashAreas.put(area.getId(), area);
            }
            bean.setListaAreasFiltro(listaAreas);
            bean.setHashAreas(hashAreas);
            //CARGAR PERSONAS
            HashMap<Integer, Persona> hashPersonas = new HashMap();
            List<Persona> listaPersonas;
            listaPersonas = new ArrayList();
            if (bean.isAccionAdicional1()) {
                listaPersonas.addAll(getPersonaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId(), Persona.MODULO_PROYECTOS));
            } else {
                if (objAreaCargo != null) {
                    listaPersonas.addAll(
                            getPersonaRemoto().consultarLista(
                                    bean.getConexion().getEmpresa().getId(),
                                    objArea.getId(),
                                    objAreaCargo.getId(),
                                    objPersona.getId(),
                                    null,
                                    null,
                                    Persona.MODULO_PROYECTOS
                            )
                    );
                } else {
                    listaPersonas.addAll(
                            getPersonaRemoto().consultarLista(
                                    bean.getConexion().getEmpresa().getId(),
                                    objArea.getId(),
                                    null,
                                    objPersona.getId(),
                                    null,
                                    null,
                                    Persona.MODULO_PROYECTOS
                            )
                    );
                }
            }
            for (Persona persona : listaPersonas) {
                hashPersonas.put(persona.getId(), persona);
            }
            bean.setListaPersonasFiltro(listaPersonas);
            bean.setHashPersonas(hashPersonas);
            // CARGAR SOLICITUDES 
            HashMap<Integer, Solicitud> hashSolicitudes = new HashMap();
            List<Solicitud> listaSolicitudes = getSolicitudRemoto().consultarTodos(bean.getConexion().getEmpresa().getId(), bean.getConexion().getUsuario().getId());
            for (Solicitud solicitud : listaSolicitudes) {
                hashSolicitudes.put(solicitud.getId(), solicitud);
            }
            bean.setListaSolicitudes(listaSolicitudes);
            bean.setHashSolicitudes(hashSolicitudes);

        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }

    @Override
    public List<Agrupador> consultarAgrupadoresPorProyecto(Integer proyectoId) {
        List<Agrupador> listaAgrupadores = new ArrayList();
        if (proyectoId != null) {
            try {
                listaAgrupadores = getAgrupadorRemoto().consultarTodos(proyectoId, null);
            } catch (Exception ex) {
                listaAgrupadores = new ArrayList();
            }
        }
        return listaAgrupadores;
    }

    private String crearArchivo(Adjunto adjunto) {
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

    private Boolean copiarArchivo(String pathOrigen, String pathDestino) {
        boolean guardado = false;
        InputStream inputStream = null;
        OutputStream destino = null;
        try {
            File archivo = new File(pathOrigen);
            inputStream = new FileInputStream(archivo);
            byte[] buffer = new byte[inputStream.available()];
            inputStream.read(buffer);
            File targetFile = new File(pathDestino);
            OutputStream outStream = new FileOutputStream(targetFile);
            outStream.write(buffer);
            guardado = true;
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
        return guardado;
    }

    private void registrarCambioEstado(TareaBean bean) throws Exception {
        if (bean.getEstadoAnterior() == null) {
            Actividad actividad = new Actividad();
            actividad.setFechaHora(new Date());
            actividad.setTarea(new Tarea(bean.getObjeto().getId()));
            actividad.setPersona(bean.getConexion().getUsuario().getPersona());
            actividad.setTipo(Actividad.TIPO_REGISTRO);
            actividad.setDescripcion("Primer estado: " + bean.getObjeto().getEstadoStr());
            bean.auditoriaGuardar(actividad);
            getActividadRemoto().insertar(actividad);
        } else if (bean.getEstadoAnterior() != bean.getObjeto().getEstado()) {
            Actividad actividad = new Actividad();
            actividad.setFechaHora(new Date());
            actividad.setTarea(new Tarea(bean.getObjeto().getId()));
            actividad.setPersona(bean.getConexion().getUsuario().getPersona());
            actividad.setTipo(Actividad.TIPO_ESTADO);
            actividad.setDescripcion("Nuevo estado: " + bean.getObjeto().getEstadoStr());
            bean.auditoriaGuardar(actividad);
            getActividadRemoto().insertar(actividad);
            String asunto = "Tarea cambio de estado";
            String mensaje = "La tarea " + bean.getObjeto().getId()
                    + " - " + bean.getObjeto().getNombre()
                    + " paso a estado " + bean.getObjeto().getEstadoStr();
            enviarCorreo(bean.getObjeto().getPersona().getCorreoElectronico(), asunto, mensaje);
        }
    }

    private void enviarCorreoAsignacion(Tarea tarea) {
        if (tarea.getPersona() != null && tarea.getPersona().getCorreoElectronico() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String RequestURI = request.getRequestURI();
            String requiestURL = String.valueOf(request.getRequestURL());
            String ContextPath = request.getContextPath();
            String url = requiestURL.replace(RequestURI, "") + ContextPath + "/";
            String correo = tarea.getPersona().getCorreoElectronico();
            String encabezado = "IntraSavia: Asignación de tarea";
            String mensaje = "Sr(a) " + tarea.getPersona().getNombreCompleto() + "."
                    + " Acaba de ser asignada una nueva tarea en el módulo de"
                    + " Proyectos y Procesos de IntraSavia."
                    + " Proyecto: '" + tarea.getAgrupador().getProyecto().getNombre() + "' "
                    + " Agrupador: '" + tarea.getAgrupador().getNombre() + "' "
                    + " Tarea: '" + tarea.getNombre() + "' "
                    + " Inicio: '" + sdf.format(tarea.getFechaInicio()) + "' "
                    + " Asignado por: '" + tarea.getUsuarioCrea() + "' "
                    + " Para acceder al sistema lo puede hacer por la siguiente dirección '" + url + "'";
            //Se arranca el hilo, para que comiencen su ejecución
            new Thread(new Correo(correo, encabezado, mensaje)).start();
        }
    }

    @Override
    public void consultarAsignadosPorArea(TareaBean bean) {
        List<Persona> listaPersonas = new ArrayList();
        HashMap<Integer, Persona> hashPersonas = new HashMap();
        try {
            listaPersonas = getPersonaRemoto().
                    consultarTodasPorArea(bean.getAreasSeleccionadas());
            for (Persona persona : listaPersonas) {
                hashPersonas.put(persona.getId(), persona);
            }
            bean.setHashPersonas(hashPersonas);
            bean.setListaPersonas(listaPersonas);
        } catch (Exception ex) {
        }
    }

    @Override
    public void consultarAsignadosPorArea(TareaBean bean, Integer modulo) {
        List<Persona> listaPersonas = new ArrayList();
        HashMap<Integer, Persona> hashPersonas = new HashMap();
        try {
            listaPersonas = getPersonaRemoto().
                    consultarTodasPorArea(bean.getAreasSeleccionadas(), modulo);
            for (Persona persona : listaPersonas) {
                hashPersonas.put(persona.getId(), persona);
            }
            bean.setHashPersonas(hashPersonas);
            bean.setListaPersonas(listaPersonas);
        } catch (Exception ex) {
        }
    }

    @Override
    public void consultarAsignadosPorNombre(TareaBean bean) {
//        List<Persona> listaPersonas = new ArrayList();
//        HashMap<Integer, Persona> hashPersonas = new HashMap();
//        try {
//            listaPersonas = getPersonaRemoto().consultarTodasPorNombre(bean.getConexion().getEmpresa().getId(), bean.getTxtPersona());
//            for (Persona persona : listaPersonas) {
//                hashPersonas.put(persona.getId(), persona);
//            }
//            bean.setListaPersonasFiltro(listaPersonas);
//        } catch (Exception ex) {
//        }
    }
    
    @Override
    public boolean isDiaHabil(Date fecha) {
        try {
            if (getCalendarioRemoto().consultarDia(fecha) != null) {
                return false;

            }
        } catch (Exception ex) {
            Logger.getLogger(Validacion.class
                    .getName()).log(Level.SEVERE, null, ex);
            return true;
        }
        return true;
    }

    public boolean isSetPersona(final List<Persona> list, final int id) {
        return list.stream().filter(o -> o.getId() == id).findFirst().isPresent();
    }

    public void enviarCorreo(String email, String asunto, String mensaje) {
        try {
            Correo correo = new Correo(email, asunto, mensaje);
            correo.run();
        } catch (Exception e) {
        }
    }

}
