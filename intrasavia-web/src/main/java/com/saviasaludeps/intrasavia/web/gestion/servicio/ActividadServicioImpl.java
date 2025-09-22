/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.gestion.Actividad;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.negocio.gestion.TareaRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ActividadRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.AgrupadorRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.ActividadBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author raul-palacios
 */
public class ActividadServicioImpl extends AccionesBO implements ActividadServicioIface {

    private ActividadRemoto getActividadRemoto() throws Exception {
        return (ActividadRemoto) RemotoEJB.getEJBRemoto("ActividadServicio", ActividadRemoto.class.getName());
    }

    private ProyectoRemoto getProyectoRemoto() throws Exception {
        return (ProyectoRemoto) RemotoEJB.getEJBRemoto("ProyectoServicio", ProyectoRemoto.class.getName());
    }

    private TareaRemoto getTareaRemoto() throws Exception {
        return (TareaRemoto) RemotoEJB.getEJBRemoto("TareaServicio", TareaRemoto.class.getName());
    }

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }

    private AgrupadorRemoto getAgrupadorRemoto() throws Exception {
        return (AgrupadorRemoto) RemotoEJB.getEJBRemoto("AgrupadorServicio", AgrupadorRemoto.class.getName());
    }

    private AreaRemoto getAreaRemoto() throws Exception {
        return (AreaRemoto) RemotoEJB.getEJBRemoto("AreaServicio", AreaRemoto.class.getName());
    }

    @Override
    public void Accion(ActividadBean bean) {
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

    private void listar(ActividadBean bean) {
        try {
            //bean.getParamConsulta().setParametroConsulta3(Actividad.TIPO_TIEMPOS);
            bean.getParamConsulta().setCantidadRegistros(getActividadRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getActividadRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(ActividadBean bean) {
        try {
            bean.setObjeto(getActividadRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(ActividadBean bean) {
        try {
            Actividad actividad = new Actividad();
            actividad.setTipo(Actividad.TIPO_TIEMPOS);
            bean.setObjeto(actividad);
            //CARGAR TAREAS
            HashMap<Integer, Tarea> hashTareas = new HashMap();
            List<Tarea> listaTareas = getTareaRemoto().consultarTodasPorNombre(new ParamConsulta());
            for (Tarea tarea : listaTareas) {
                hashTareas.put(tarea.getId(), tarea);
            }
            bean.setHashTareas(hashTareas);

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(ActividadBean bean) {
        try {
            bean.setObjeto(getActividadRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(ActividadBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            bean.getObjeto().setPersona(bean.getConexion().getUsuario().getPersona());
            getActividadRemoto().insertar(bean.getObjeto());
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(ActividadBean bean) {
        try {
            if (bean.getObjeto().getTiempo() < Actividad.TIEMPO_MINIMO) {
                bean.addError("El tiempo debe ser minimo de 30 minutos");
            } else {
                bean.auditoriaModificar(bean.getObjeto());
                getActividadRemoto().actualizar(bean.getObjeto());
                bean.addMensaje("Se actualizó un registro de manera exitosa");
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(ActividadBean bean) {
        try {
            bean.setObjeto(getActividadRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(ActividadBean bean) {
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
    public void cargaInial(ActividadBean bean) {
        try {
            Persona objPersona = bean.getConexion().getUsuario().getPersona();

            Area objArea = bean.getConexion().getUsuario().getPersona().getArea();
            Area objAreaCargo = objArea != null ? objArea.getArea() : null;
            Integer[] estados = {Proyecto.ESTADO_EN_PROCESO};
            //--------------------------------------
            //CARGAR PROYECTOS
            Integer[] estadosProyectos = {Proyecto.ESTADO_EN_PROCESO};
            HashMap<Integer, Proyecto> hashProyectos = new HashMap();
            List<Proyecto> listaProyectos;

            if (bean.isAccionAdicional1()) {
                // Consultamos todos los proyectos
                listaProyectos = getProyectoRemoto().consultarTodos(
                        bean.getConexion().getEmpresa().getId(),
                        null, null, null, null // Sin filtros específicos por área o persona
                );
            } else {
                if (objAreaCargo == null) {
                    // Consulta proyectos para el usuario sin área a cargo específica.
                    listaProyectos = getProyectoRemoto().consultarTodos(
                            bean.getConexion().getEmpresa().getId(), // ID de la empresa del usuario
                            objArea.getId(), // ID del área del usuario
                            null, // Sin área a cargo específica
                            objPersona.getId(), // ID de la persona del usuario
                            estadosProyectos // Estados de proyecto
                    );
                } else {
                    // Consulta proyectos para el usuario con un área a cargo.
                    listaProyectos = getProyectoRemoto().consultarTodos(
                            bean.getConexion().getEmpresa().getId(),
                            objArea.getId(),
                            objAreaCargo.getId(), // Con área a cargo
                            objPersona.getId(),
                            estadosProyectos);
                }
            }

            for (Proyecto proveedor : listaProyectos) {
                hashProyectos.put(proveedor.getId(), proveedor);
            }
            bean.setListaProyectosFiltro(listaProyectos);
            bean.setListaProyectos(listaProyectos);
            bean.setHashProyectos(hashProyectos);
            //CARGAR TAREAS
            ParamConsulta paramConsulta = new ParamConsulta();
            if (!bean.isAccionAdicional1()) {
                paramConsulta.setParametroConsulta4(estados);
                paramConsulta.setParametroConsulta2((objPersona == null) ? null : objPersona.getId());
                //Área a cargo
                paramConsulta.setParametroConsulta3((objAreaCargo == null) ? null : objAreaCargo.getId());
            }
            paramConsulta.setPrimerRegistro(0);
            paramConsulta.setCantidadRegistros(10000);
            paramConsulta.setRegistrosPagina(10000);
            List<Tarea> listaTareasFiltro = new ArrayList<Tarea>();
            List<Tarea> listaTareas = getTareaRemoto().consultarLista(paramConsulta);
            for (Tarea tarea : listaTareas) {
                if (!isSetTarea(listaTareasFiltro, tarea.getId())) {
                    listaTareasFiltro.add(tarea);
                }
            }
            bean.setListaTareasFiltro(listaTareasFiltro);
            bean.setListaTareas(listaTareasFiltro);
            //--------------------------------------
            //CARGAR PERSONAS (Depende del permiso adicional 1)
            //GENERAL --> Solo las personas de mi área
            //ADICIONAL 1 --> Todas las personas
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
            bean.setListaPersonas(listaPersonas);
            bean.setHashPersonas(hashPersonas);
        } catch (Exception ex) {
        }
    }

    @Override
    public void consultarTodasPorNombre(ActividadBean bean) {
        try {
            if (bean.getParamConsulta().getParametroConsulta1().equals("")) {
                bean.addMensaje("Debes escribir el nombre de la tarea");
                return;
            }
            //CARGAR TAREAS
            HashMap<Integer, Tarea> hashTareas = new HashMap();
            List<Tarea> listaTareas = getTareaRemoto().consultarTodasPorNombre(bean.getParamConsulta());
            for (Tarea tarea : listaTareas) {
                hashTareas.put(tarea.getId(), tarea);
            }
            bean.setListaTareas(listaTareas);
            bean.setHashTareas(hashTareas);
            bean.setListaTareasFiltro(listaTareas);
            if (bean.getListaTareas().isEmpty()) {
                bean.addMensaje("No se encontró ningún resultado");
            }
        } catch (Exception ex) {
            //TODO: Catch exception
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

    public boolean isSetTarea(final List<Tarea> list, final int id) {
        return list.stream().filter(o -> o.getId() == id).findFirst().isPresent();
    }
}
