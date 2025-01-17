package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.gestion.Actividad;
import com.saviasaludeps.intrasavia.dominio.gestion.Adjunto;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.GpConfiguracion;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.administracion.CalendarioRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ActividadRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.AgrupadorRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.negocio.gestion.TareaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.gestion.bean.KanbanBean;
import com.saviasaludeps.intrasavia.web.utilidades.Correo;
import com.saviasaludeps.intrasavia.web.utilidades.NotificacionesGP;
import com.saviasaludeps.intrasavia.web.utilidades.Validacion;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import org.apache.poi.util.IOUtils;

public class KanbanServicioImpl extends AccionesBO implements KanbanServicioIface {

    private TareaRemoto getTareaRemoto() throws Exception {
        return (TareaRemoto) RemotoEJB.getEJBRemoto("TareaServicio", TareaRemoto.class.getName());
    }

    private AgrupadorRemoto getAgrupadorRemoto() throws Exception {
        return (AgrupadorRemoto) RemotoEJB.getEJBRemoto("AgrupadorServicio", AgrupadorRemoto.class.getName());
    }

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }

    private ProyectoRemoto getProyectoRemoto() throws Exception {
        return (ProyectoRemoto) RemotoEJB.getEJBRemoto("ProyectoServicio", ProyectoRemoto.class.getName());
    }

    private ActividadRemoto getActividadRemoto() throws Exception {
        return (ActividadRemoto) RemotoEJB.getEJBRemoto("ActividadServicio", ActividadRemoto.class.getName());
    }

    private CalendarioRemoto getCalendarioRemoto() throws Exception {
        return (CalendarioRemoto) RemotoEJB.getEJBRemoto("CalendarioServicio", CalendarioRemoto.class.getName());
    }

    private AreaRemoto getAreaRemoto() throws Exception {
        return (AreaRemoto) RemotoEJB.getEJBRemoto("AreaServicio", AreaRemoto.class.getName());
    }

    @Override
    public void Accion(KanbanBean bean) {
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
                    break;
                case Url.ACCION_MODIFICAR:
                    break;
                case Url.ACCION_BORRAR:
                    break;
                case Url.ACCION_ADICIONAL_1:
                    break;
                case Url.ACCION_ADICIONAL_2:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_EDITAR:
                            gestionar(bean);
                            break;
                        case Url.ACCION_MODIFICAR:
                            modificarGestion(bean);
                            break;
                        case Url.ACCION_ADICIONAL_1:
                            modificar(bean);
                            break;
                    }
                    gestionar(bean);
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

    private void cargas(KanbanBean bean) {
        try {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:
                    crear(bean);
                    break;
                case Url.ACCION_EDITAR:
                    break;
                default:
                    break;
            }
        } catch (Exception ex) {

        }
    }

    private void listar(KanbanBean bean) {
        try {
            Map<String, Object> filtros = new HashMap<String, Object>();
            Integer[] estados = {Proyecto.ESTADO_EN_PROCESO};
            if (!bean.isAccionAdicional1()) {
                bean.getParamConsulta().setParametroConsulta4(estados);
                Persona objPersona = bean.getConexion().getUsuario().getPersona();
                bean.getParamConsulta().setParametroConsulta2((objPersona == null) ? null : objPersona.getId());
                //Área a cargo
                Area area = getAreaRemoto().consultarPorPersona(objPersona.getId());
                Area objAreaCargo = area != null ? area.getArea() : null;
                bean.getParamConsulta().setParametroConsulta3((objAreaCargo == null) ? null : objAreaCargo.getId());
            }
            bean.getParamConsulta().setFiltros(filtros);
            if (bean.getObjeto() != null) {
                if (bean.getProyectoFiltro() != null) {
                    if (bean.getProyectoFiltro().getId() != null) {
                        bean.getParamConsulta().getFiltros().put("proyecto.id", bean.getProyectoFiltro().getId());
                    }
                }
                if (bean.getAgrupadorFiltro() != null) {
                    if (bean.getAgrupadorFiltro().getId() != null) {
                        bean.getParamConsulta().getFiltros().put("agrupador.id", bean.getAgrupadorFiltro().getId());
                    }
                }
                if (bean.getPersonaFiltro() != null) {
                    if (bean.getPersonaFiltro().getId() != null) {
                        bean.getParamConsulta().getFiltros().put("persona.id", bean.getPersonaFiltro().getId());
                    }
                }
            }
            //TODAS LAS TAREAS
            bean.getParamConsulta().setPrimerRegistro(0);
            bean.getParamConsulta().setRegistrosPagina(10000);
            bean.getParamConsulta().setOrden("fechaFin");
            bean.getParamConsulta().setAscendente(true);
            bean.setRegistros(getTareaRemoto().consultarLista(bean.getParamConsulta()));
            //TAREAS FINALIZADAS, CANCELADAS Y SUSPENDIDAS
//            int estados[] = {FINALIZADO,CANCELADA,SUSPENDIDO};
//            bean.getRegistros().addAll(getTareaRemoto().consultarLista(bean.getParamConsulta()));
//            bean.getParamConsulta().setParametroConsulta1(estados);
//            bean.getParamConsulta().setRegistrosPagina(50);
//            bean.getRegistros().addAll(getTareaRemoto().consultarLista(bean.getParamConsulta()));

            bean.setDashboard(null);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(KanbanBean bean) {
        try {
            bean.setListaActividades(null);
            bean.setListaAdjuntos(null);
            bean.setListaPersonaActividades(null);
            Tarea tarea = getTareaRemoto().consultar(bean.getObjeto().getId());
            //Actividades
            List<Actividad> listaActividades = getActividadRemoto().consultarTodas(
                    bean.getConexion().getEmpresa().getId(),
                    null,
                    tarea.getId()
            );
            if (listaActividades.size() > 0) {
                bean.setListaActividades(listaActividades);
                tarea.setListaActividades(listaActividades);
            }
            //Adjuntos
            List<Adjunto> listaAdjuntos = getTareaRemoto().consultarAdjuntos(tarea.getId());
            if (listaAdjuntos.size() > 0) {
                bean.setListaAdjuntos(listaAdjuntos);
                tarea.setListaAdjuntos(listaAdjuntos);
            }
            bean.setObjeto(tarea);
            //Filtro persona actividades
            List<Persona> listaPersonasActividad = new ArrayList<>();
            for (Actividad actividad : listaActividades) {
                if (actividad.getPersona() != null) {
                    if (!isSetPersona(listaPersonasActividad, actividad.getPersona().getId())) {
                        listaPersonasActividad.add(actividad.getPersona());
                    }
                }
            }
            bean.setListaPersonaActividades(listaPersonasActividad);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(KanbanBean bean) {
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
            listar(bean);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(KanbanBean bean) {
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
                bean.getObjeto().setPersona(new Persona(bean.getPersonasSeleccionadas()[x]));
                bean.getObjeto().setEstado(Tarea.ESTADO_PENDIENTE);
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
                String asunto = "Tarea Asignado";
                String mensaje = "El usuario "+bean.getObjeto().getPersona().getNombreCompleto() 
                        + " le asigno la tarea "+bean.getObjeto().getId()
                        + " - "+bean.getObjeto().getNombre();
                enviarCorreo(bean.getObjeto().getPersona().getCorreoElectronico(),asunto,mensaje);
            }
            if (bean.getPersonasSeleccionadas().length == 1) {
                bean.addMensaje("Se creo la tarea satisfactoriamente");
            } else {
                bean.addMensaje("Se crearon " + bean.getPersonasSeleccionadas().length + " tareas");
            }
            NotificacionesGP notificaciones = new NotificacionesGP();
            notificaciones.procesarNotificacion(null, bean.getObjeto(), null,
                    GpConfiguracion.TIPO_NOTIFICACION_TAREA_ASIGNACION, bean.getConexion().getUsuario().getPersona());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(KanbanBean bean) {
        try {
            bean.setObjeto(getTareaRemoto().consultar(bean.getObjeto().getId()));
            //Setear listado con persona actual

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    //Cambio de estado de columna solamente
    private void modificar(KanbanBean bean) {
        try {
            Tarea tarea = getTareaRemoto().consultar(bean.getObjeto().getId());
            //Prevenir que un estado retroceda en gestión
            if (!Validacion.validarEstadoTareaGestion(tarea.getEstado(), bean.getObjeto().getEstado())) {
                bean.addMensaje("No puedes regresar la tarea a un estado anterior");
                return;
            }
            //Agregar fecha inicio real si la tarea paso a finalizado y no se le asigno fecha inicio real
            if (tarea.getFechaInicioReal() == null && bean.getObjeto().getEstado() == Tarea.ESTADO_EN_PROCESO
                    && (tarea.getEstado() == Tarea.ESTADO_PENDIENTE)) {
                tarea.setFechaInicioReal(new Date());
            }
            //Agregar fecha fin real si la tarea paso a finalizado y no se le asigno fecha fin real
            if (tarea.getFechaFinReal() == null && bean.getObjeto().getEstado() == Tarea.ESTADO_FINALIZADO) {
                tarea.setFechaFinReal(new Date());
            }
            int estado = bean.getObjeto().getEstado();
            bean.setObjeto(tarea);
            bean.setEstadoAnterior(bean.getObjeto().getEstado());
            bean.getObjeto().setEstado(estado);
            if (estado == Tarea.ESTADO_FINALIZADO) {
                bean.getObjeto().setAvance(100);
            }
            bean.auditoriaModificar(bean.getObjeto());
            getTareaRemoto().actualizar(bean.getObjeto());
            //Registrar actividad por cambio de estado
            registrarCambioEstado(bean);
            getProyectoRemoto().actualizarAvance(bean.getObjeto().getProyecto().getId());
            bean.addMensaje("Se actualizó el estado de la tarea");
            NotificacionesGP notificaciones = new NotificacionesGP();
            notificaciones.procesarNotificacion(null, bean.getObjeto(), null,
                    GpConfiguracion.TIPO_NOTIFICACION_TAREA_GESTION, bean.getConexion().getUsuario().getPersona());
            this.listar(bean);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void gestionar(KanbanBean bean) {
        try {
            Tarea tarea = getTareaRemoto().consultar(bean.getObjeto().getId());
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

    private void modificarGestion(KanbanBean bean) {
        try {
            Tarea tarea = getTareaRemoto().consultar(bean.getObjeto().getId());
            //Prevenir que un estado retroceda en gestión
            if (!Validacion.validarEstadoTareaGestion(tarea.getEstado(), bean.getObjeto().getEstado())) {
                bean.addMensaje("No puedes regresar la tarea a un estado anterior");
                return;
            }
            //Prevenir fecha inicio real nula cuando ya se tenia una fecha establecida
            if (tarea.getFechaInicioReal() != null && bean.getObjeto().getFechaInicioReal() == null) {
                bean.addMensaje("No puedes remover la fecha inicio real si la tarea ya tenia una fecha indicada.");
                return;
            }
            //Agregar fecha inicio real si la tarea paso a finalizado y no se le asigno fecha inicio real
            if (bean.getObjeto().getFechaInicioReal() == null && bean.getObjeto().getEstado() == Tarea.ESTADO_EN_PROCESO
                    && (tarea.getEstado() == Tarea.ESTADO_PENDIENTE)) {
                bean.getObjeto().setFechaInicioReal(new Date());
            }
            //Agregar fecha fin real si la tarea paso a finalizado y no se le asigno fecha fin real
            if (bean.getObjeto().getFechaFinReal() == null && bean.getObjeto().getEstado() == Tarea.ESTADO_FINALIZADO) {
                bean.getObjeto().setFechaFinReal(new Date());
            }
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
            SimpleDateFormat sdf = new SimpleDateFormat("YYYY-MM-dd HH:mm:ss");
            bean.auditoriaModificar(bean.getObjeto());
            getTareaRemoto().actualizar(bean.getObjeto());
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
            listar(bean);
            NotificacionesGP notificaciones = new NotificacionesGP();
            notificaciones.procesarNotificacion(null, bean.getObjeto(), null,
                    GpConfiguracion.TIPO_NOTIFICACION_TAREA_GESTION, bean.getConexion().getUsuario().getPersona());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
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

    @Override
    public void cargaInicial(KanbanBean bean) {
        //CARGA DE FILTROS EN LISTA UNICAMENTE
        try {
            if (bean.getConexion().getUsuario().getPersona() == null) {
                bean.addError("Su usuario no cuenta con una persona asignada");
                return;
            }
            bean.setListaPersonas(new ArrayList<Persona>());
            Persona objPersona = bean.getConexion().getUsuario().getPersona();
            Area objArea = getAreaRemoto().consultarPorPersona(objPersona.getId());
            //Validar datos necesarios
            if (!Validacion.validarAreaPersona(objPersona, objArea)) {
                bean.addError("Su usuario no cuenta con un área o persona asociada");
                return;
            }
            Area objAreaCargo = null; // bean.getConexion().getAreaCargo();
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
            bean.setListaPersonasFiltro(listaPersonas);
            int x = 0;
            for (Persona persona : listaPersonas) {
                hashPersonas.put(persona.getId(), persona);
                if (persona.getId() == objPersona.getId()) {
                    bean.setPersonaFiltro(listaPersonas.get(x));
                }
                x++;
            }
            bean.setHashPersonas(hashPersonas);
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
        } else {
            listaAgrupadores = new ArrayList();
        }
        return listaAgrupadores;
    }

    private KanbanBean validar(KanbanBean bean) {
        try {
            //Concordancia entre Fecha Inicio y Fecha Actual 
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
            Date fechaActual = sdf.parse(sdf.format(new Date()));
//            if (!bean.getObjeto().getFechaInicio().after(fechaActual)) {
//                bean.addError("La fecha inicio debe ser superior a la fecha actual");
//                return bean;
//            }
            //Concordancia entre Fecha Inicio y Fecha Fin
            if (bean.getObjeto().getFechaFin() != null) {
                if (bean.getObjeto().getFechaInicio().after(bean.getObjeto().getFechaFin())) {
                    bean.addError("La fecha fin no puede ser superior a la fecha inicio");
                    return bean;
                }
            }
            //Concordancia Fecha Inicio Real y Fecha Fin Real
            if (bean.getObjeto().getFechaInicioReal() != null && bean.getObjeto().getFechaFinReal() != null) {
                if (bean.getObjeto().getFechaInicioReal().after(bean.getObjeto().getFechaFinReal())) {
                    bean.addError("La fecha fin real no puede ser superior a la fecha inicio real");
                    return bean;
                }
            }
            //Regla sin asignación solo se permite al dueño del proyecto
            if (bean.getObjeto().getPersona() == null
                    || bean.getObjeto().getProyecto().getPersona().getId() != bean.getConexion().getUsuario().getPersona().getId()) {
                bean.addError("Solamente el responsable del proyecto puede crear tareas sin un asignado (Las tareas sin asignados son tareas compartidas para todo el área)");
                return bean;
            }
        } catch (ParseException ex) {
            bean.addError(ex.toString());
        }
        return bean;
    }

    private void registrarCambioEstado(KanbanBean bean) throws Exception {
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
            String mensaje = "La tarea "+bean.getObjeto().getId()
                    + " - "+bean.getObjeto().getNombre()
                    + " paso a estado "+bean.getObjeto().getEstadoStr();
            enviarCorreo(bean.getObjeto().getPersona().getCorreoElectronico(),asunto,mensaje);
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
    public void consultarAsignadosPorArea(KanbanBean bean) {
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

    public boolean isDiaHabil(Date fecha) {
        try {
            if (getCalendarioRemoto().consultarDia(fecha) != null) {
                return false;
            }
        } catch (Exception ex) {
            return true;
        }
        return true;
    }

    public boolean isSetPersona(final List<Persona> list, final int id) {
        return list.stream().filter(o -> o.getId() == id).findFirst().isPresent();
    }
    
    public void enviarCorreo(String email, String asunto, String mensaje) {
        try {
            Correo correo = new Correo(email,asunto,mensaje);
            correo.run();
        } catch (Exception e) {
        }
    }

}
