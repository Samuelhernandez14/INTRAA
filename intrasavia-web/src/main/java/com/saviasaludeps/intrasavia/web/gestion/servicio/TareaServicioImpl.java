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
import com.saviasaludeps.intrasavia.negocio.gestion.ActividadRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.AgrupadorRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.TareaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.TareaBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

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
            if (!bean.isAccionAdicional1()) {
                Persona objPersona = bean.getConexion().getUsuario().getPersona();
                bean.getParamConsulta().setParametroConsulta2((objPersona == null) ? 0 : objPersona.getId());
                //Área a cargo
                Area objAreaCargo = bean.getConexion().getAreaCargo();
                bean.getParamConsulta().setParametroConsulta3((objAreaCargo == null) ? 0 : objAreaCargo.getId());
            }
            bean.getParamConsulta().setCantidadRegistros(getTareaRemoto().consultarCantidadLista(bean.getParamConsulta()));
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
            List<Adjunto> listaAdjuntos = getTareaRemoto().consultarAdjuntos(0);
            bean.setListaAdjuntos(listaAdjuntos);
            tarea.setListaAdjuntos(listaAdjuntos);
            bean.setObjeto(tarea);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(TareaBean bean) {
        try {
            bean.setObjeto(new Tarea());
            bean.setListaAdjuntos(new ArrayList());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(TareaBean bean) {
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
            List<Adjunto> listaAdjuntos = getTareaRemoto().consultarAdjuntos(0);
            bean.setListaAdjuntos(listaAdjuntos);
            tarea.setListaAdjuntos(listaAdjuntos);
            bean.setObjeto(tarea);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(TareaBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getTareaRemoto().insertar(bean.getObjeto());
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(TareaBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getTareaRemoto().actualizar(bean.getObjeto());
            //Actividades
            
            //Adjuntos
            
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void gestionar(TareaBean bean) {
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
            List<Adjunto> listaAdjuntos = getTareaRemoto().consultarAdjuntos(0);
            bean.setListaAdjuntos(listaAdjuntos);
            tarea.setListaAdjuntos(listaAdjuntos);
            bean.setObjeto(tarea);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void modificarGestion(TareaBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getTareaRemoto().actualizar(bean.getObjeto());
            //Actividades
            
            //Adjuntos
            
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(TareaBean bean) {
        try {
            bean.setObjeto(getTareaRemoto().eliminar(bean.getObjeto().getId()));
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
            Persona objPersona = bean.getConexion().getPersona();
            Area objArea = bean.getConexion().getArea();
            Area objAreaCargo = bean.getConexion().getAreaCargo();
            //--------------------------------------
            //CARGAR PROYECTOS
            HashMap<Integer, Proyecto> hashProyectos = new HashMap();
            List<Proyecto> listaProyectos = getProyectoRemoto().consultarTodos(bean.getConexion().getEmpresa().getId(), objArea.getId(), null, null);
            for (Proyecto proveedor : listaProyectos) {
                hashProyectos.put(proveedor.getId(), proveedor);
            }
            bean.setListaProyectos(listaProyectos);
            bean.setHashProyectos(hashProyectos);
            //--------------------------------------
            //CARGAR PERSONAS (Depende del permiso adicional 1)
            //GENERAL --> Solo las personas de mi área
            //ADICIONAL 1 --> Todas las personas
            HashMap<Integer, Persona> hashPersonas = new HashMap();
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

}
