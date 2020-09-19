/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.gestion.Actividad;
import com.saviasaludeps.intrasavia.dominio.gestion.Adjunto;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.administracion.CalendarioRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ActividadRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.AgrupadorRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.TareaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Validacion;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.TareaBean;
import com.saviasaludeps.intrasavia.web.utilidades.Correo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.ParseException;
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

    private void listar(TareaBean bean) {
        try {
            Integer[] estados = {Proyecto.ESTADO_EN_PROCESO, Proyecto.ESTADO_FINALIZADO};
            if (!bean.isAccionAdicional1()) {
                bean.getParamConsulta().setParametroConsulta4(estados);
                Persona objPersona = bean.getConexion().getUsuario().getPersona();
                bean.getParamConsulta().setParametroConsulta2((objPersona == null) ? 0 : objPersona.getId());
                //Área a cargo
                Area objAreaCargo = bean.getConexion().getAreaCargo();
                bean.getParamConsulta().setParametroConsulta3((objAreaCargo == null) ? 0 : objAreaCargo.getId());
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
            Tarea tarea = getTareaRemoto().consultar(bean.getObjeto().getId());
            //Actividades
            List<Actividad> listaActividades = getActividadRemoto().consultarTodas(
                    bean.getConexion().getEmpresa().getId(),
                    null,
                    tarea.getId()
            );
            bean.setListaActividades(listaActividades);
            tarea.setListaActividades(listaActividades);
            //Adjuntos
            List<Adjunto> listaAdjuntos = getTareaRemoto().consultarAdjuntos(tarea.getId());
            bean.setListaAdjuntos(listaAdjuntos);
            tarea.setListaAdjuntos(listaAdjuntos);
            bean.setObjeto(tarea);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(TareaBean bean) {
        try {
            List<Area> listaAreas;
            HashMap<Integer, Area> hashAreas = new HashMap();
            bean.setObjeto(new Tarea());
            bean.setEstadoAnterior(null);
            bean.setListaAdjuntos(new ArrayList());
            //Todas las áreas
            listaAreas = getAreaRemoto().consultarTodasFiltro(
                            bean.getConexion().getEmpresa().getId(),
                            null,null,null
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
            if (tarea.getPersona() != bean.getConexion().getPersona() && tarea.getPersonaCrea()!= bean.getConexion().getPersona()){
                bean.addMensaje("No tienes esta tarea asignada");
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
                            null,null,null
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
    
    private void editarAsignado(TareaBean bean) {
        try {
            Tarea tarea = getTareaRemoto().consultar(bean.getObjeto().getId());
            bean.setObjeto(tarea);
            List<Area> listaAreas;
            HashMap<Integer, Area> hashAreas = new HashMap();
            //Todas las áreas
            listaAreas = getAreaRemoto().consultarTodasFiltro(
                            bean.getConexion().getEmpresa().getId(),
                            null,null,null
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
        if (bean.getPersonasSeleccionadas()==null){
            bean.addError("Ocurrio un error seleccionando las tareas");
        } 
        if (bean.getPersonasSeleccionadas().length==0){
            bean.addError("Debe seleccionar al menos una persona");
        }
        if (bean.getConexion().getPersona()==null){
            bean.addError("Error valor nulo en persona");
        }
        if (isDiaHabil(bean.getObjeto().getFechaInicio())) {
            bean.addError("Error la fecha inicio debe ser un día habil");
        }
        try {
            for (int x=0;x<=(bean.getPersonasSeleccionadas().length-1);x++)
            {
                bean.getObjeto().setId(null);
                bean.getObjeto().setPersona(new Persona(bean.getPersonasSeleccionadas()[x]));
                bean = validar(bean);
                if (!bean.getErrores().isEmpty()) {
                    return;
                }
                bean.auditoriaGuardar(bean.getObjeto());
                bean.getObjeto().setPersonaCrea(bean.getConexion().getPersona());
                bean.getObjeto().setId(getTareaRemoto().insertar(bean.getObjeto()));
                registrarCambioEstado(bean);
                getProyectoRemoto().actualizarAvance(bean.getObjeto().getProyecto().getId());
                //Insertar
                Actividad actividad = new Actividad();
                actividad.setProyecto(new Proyecto(bean.getObjeto().getId()));
                actividad.setPersona(new Persona(bean.getConexion().getPersona().getId()));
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
                        crearArchivo(adjuntoNuevo);
                        adjuntoNuevo.setInputStream(null);
                        bean.auditoriaGuardar(adjuntoNuevo);
                        getTareaRemoto().insertarAdjunto(adjuntoNuevo);
                    }
                }
                if (bean.getObjeto().getRecurrencia() == Tarea.RECURRENCIA_NO_RECURRENTE) {
                    enviarCorreoAsignacion(bean.getObjeto());
                }
            }
            if (bean.getPersonasSeleccionadas().length==1) {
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
            bean = validar(bean);
            if (!bean.getErrores().isEmpty()) {
                return;
            }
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
            if (bean.getObjeto().getPersona()==null){
                bean.addError("Error la persona regreso un valor ");
            }
            bean.auditoriaModificar(bean.getObjeto());
            getTareaRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se ha reasignado la tarea " + bean.getObjeto().getNombre());
            //Insertar
            Actividad actividad = new Actividad();
            actividad.setProyecto(new Proyecto(bean.getObjeto().getId()));
            actividad.setPersona(bean.getConexion().getPersona());
            actividad.setTarea(new Tarea(bean.getObjeto().getId()));
            actividad.setTipo(Actividad.TIPO_REASIGNACION);
            actividad.setDescripcion("De: " + tarea.getPersona().getNombreCompleto() + " a " 
                    + bean.getObjeto().getPersona().getNombreCompleto());
            bean.auditoriaGuardar(actividad);
            if (actividad.getFechaHora() == null) {
                actividad.setFechaHora(new Date());
            }
            getActividadRemoto().insertar(actividad);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void gestionar(TareaBean bean) {
        try {
            Tarea tarea = getTareaRemoto().consultar(bean.getObjeto().getId());
            bean.setEstadoAnterior(tarea.getEstado());
            //Prevenir que un estado retroceda en gestión
            if (!Validacion.validarEstadoTareaGestion(tarea.getEstado(),bean.getObjeto().getEstado())) {
                bean.addMensaje("No puedes regresar la tarea a un estado anterior desde la opción gestionar");
            }
            //ACTIVIDADES
            List<Actividad> listaActividades = getActividadRemoto().consultarTodas(
                    bean.getConexion().getEmpresa().getId(),
                    null,
                    tarea.getId()
            );
            bean.setListaActividades(listaActividades);
            tarea.setListaActividades(listaActividades);
            //ADJUNTOS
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
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificarGestion(TareaBean bean) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("YYYY-MM-dd HH:mm:ss");
            bean.auditoriaModificar(bean.getObjeto());
            getTareaRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
            //ACTUALIZAR AVANCE DEL PROYECTO
            Tarea tarea = getTareaRemoto().consultar(bean.getObjeto().getId());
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
            Area objArea = bean.getConexion().getArea();
            Integer[] estadosProyectos = {Proyecto.ESTADO_EN_PROCESO};
            //Validar datos necesarios
            if (!Validacion.validarAreaPersona(objPersona, objArea)) {
                bean.addError("Su usuario no cuenta con un área o persona asociada");
                return;
            }
            Area objAreaCargo = bean.getConexion().getAreaCargo();
            //--------------------------------------
            //CARGAR PROYECTOS
            HashMap<Integer, Proyecto> hashProyectos = new HashMap();
            List<Proyecto> listaProyectos;
            if (!bean.isAccionAdicional1()) {
                if (objAreaCargo == null) {
                    listaProyectos = getProyectoRemoto().consultarTodos(bean.getConexion().getEmpresa().getId(),
                            null, objPersona.getId(), null, estadosProyectos);
                } else {
                    listaProyectos = getProyectoRemoto().consultarTodos(bean.getConexion().getEmpresa().getId(),
                            objAreaCargo.getId(), objPersona.getId(), null, estadosProyectos);
                }
            } else {
                listaProyectos = getProyectoRemoto().consultarTodos(bean.getConexion().getEmpresa().getId(),
                        null, null, null, null);
            }
            for (Proyecto proveedor : listaProyectos) {
                hashProyectos.put(proveedor.getId(), proveedor);
            }
            bean.setListaProyectos(listaProyectos);
            bean.setHashProyectos(hashProyectos);
            //CARGAR AREAS FILTROS
            List<Area> listaAreas;
            HashMap<Integer, Area> hashAreas= new HashMap();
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
            //SE REMUEVE - SE CARGAN AL SELECCIONAR AREA
            //CARGAR PERSONAS (Depende del permiso adicional 1)
            //GENERAL --> Solo las personas de mi área
            //ADICIONAL 1 --> Todas las personas
            /*HashMap<Integer, Persona> hashPersonas = new HashMap();
            List<Persona> listaPersonas;
            if (bean.isAccionAdicional1()) {
                listaPersonas = getPersonaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
            } else {
                listaPersonas = new ArrayList();
                listaPersonas.add(objPersona);
                listaPersonas.addAll(
                        getPersonaRemoto().consultarLista(
                                bean.getConexion().getEmpresa().getId(),
                                ((objArea == null) ? 0 : objArea.getId()),
                                null,
                                null
                        )
                );
                if (objAreaCargo != null) {
                    listaPersonas.addAll(
                            getPersonaRemoto().consultarLista(
                                    bean.getConexion().getEmpresa().getId(),
                                    objAreaCargo.getId(),
                                    null,
                                    null
                            )
                    );
                }
            }
            for (Persona persona : listaPersonas) {
                hashPersonas.put(persona.getId(), persona);
            }
            bean.setListaPersonas(listaPersonas);
            bean.setHashPersonas(hashPersonas);
        */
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

    private boolean crearArchivo(Adjunto adjunto) {
        boolean guardado = false;
        OutputStream destino = null;
        try {
            File archivo = new File(adjunto.getRuta(), adjunto.getArchivo());
            destino = new FileOutputStream(archivo);
            IOUtils.copy(adjunto.getInputStream(), destino);
            IOUtils.closeQuietly(adjunto.getInputStream());
            IOUtils.closeQuietly(destino);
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

    private TareaBean validar(TareaBean bean) {
        try {
            //Concordancia entre Fecha Inicio y Fecha Actual 
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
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
                    && !Objects.equals(bean.getObjeto().getProyecto().getPersona().getId(), bean.getConexion().getPersona().getId())) {
                bean.addError("Solamente el responsable del proyecto puede crear tareas sin un asignado (Las tareas sin asignados son tareas compartidas para todo el equipo)");
                return bean;
            }
        } catch (ParseException ex) {
            bean.addError(ex.toString());
        }
        return bean;
    }

    private void registrarCambioEstado(TareaBean bean) throws Exception {
        if (bean.getEstadoAnterior() == null) {
            Actividad actividad = new Actividad();
            actividad.setFechaHora(new Date());
            actividad.setTarea(new Tarea(bean.getObjeto().getId()));
            actividad.setPersona(new Persona(bean.getConexion().getPersona().getId()));
            actividad.setTipo(Actividad.TIPO_REGISTRO);
            actividad.setDescripcion("Primer estado: " + bean.getObjeto().getEstadoStr());
            bean.auditoriaGuardar(actividad);
            getActividadRemoto().insertar(actividad);
        } else if (bean.getEstadoAnterior() != bean.getObjeto().getEstado()) {
            Actividad actividad = new Actividad();
            actividad.setFechaHora(new Date());
            actividad.setTarea(new Tarea(bean.getObjeto().getId()));
            actividad.setPersona(new Persona(bean.getConexion().getPersona().getId()));
            actividad.setTipo(Actividad.TIPO_ESTADO);
            actividad.setDescripcion("Nuevo estado: " + bean.getObjeto().getEstadoStr());
            bean.auditoriaGuardar(actividad);
            getActividadRemoto().insertar(actividad);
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

    public boolean isDiaHabil(Date fecha) {
        try {
            if (getCalendarioRemoto().consultarDia(fecha)!=null)
            {
                return false;
            }
        } catch (Exception ex) {
            Logger.getLogger(Validacion.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        return false;
    }
}
