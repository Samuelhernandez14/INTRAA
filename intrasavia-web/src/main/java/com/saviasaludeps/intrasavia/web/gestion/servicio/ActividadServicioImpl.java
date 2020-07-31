/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.gestion.Actividad;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.negocio.gestion.TareaRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ActividadRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.ActividadBean;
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
            bean.setObjeto(new Actividad());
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
            getActividadRemoto().insertar(bean.getObjeto());
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(ActividadBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getActividadRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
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
            //CARGAR PROYECTOS
            HashMap<Integer, Proyecto> hashProyectos = new HashMap();
            Integer areaId = null;
            Integer personaId = null;
            if (!bean.isAccionAdicional1()) {
                if (bean.getConexion().getAreaCargo() != null) {
                    areaId = bean.getConexion().getAreaCargo().getId();
                }
                if (bean.getConexion().getPersona() == null) {
                    personaId = 0;
                } else {
                    personaId = bean.getConexion().getPersona().getId();
                }
            }
            List<Proyecto> listaProyectos = getProyectoRemoto().consultarTodos(bean.getConexion().getEmpresa().getId(), areaId, personaId, null);
            for (Proyecto proveedor : listaProyectos) {
                hashProyectos.put(proveedor.getId(), proveedor);
            }
            bean.setListaProyectos(listaProyectos);
            bean.setHashProyectos(hashProyectos);
//            HashMap<Integer, Proyecto> hashProyectos = new HashMap();
//            Integer usuarioId = null;
//            if (!bean.isAccionAdicional1()) {
//                usuarioId = bean.getConexion().getUsuario().getId();
//            }
//            List<Proyecto> listaProyectos = getProyectoRemoto().consultarTodos(bean.getConexion().getEmpresa().getId(), usuarioId, usuarioId);
//            for (Proyecto proyecto : listaProyectos) {
//                hashProyectos.put(proyecto.getId(), proyecto);
//            }
//            bean.setListaProyectos(listaProyectos);
//            bean.setHashProyectos(hashProyectos);

            //CARGAR PERSONAS
            HashMap<Integer, Persona> hashPersonasUsuario = new HashMap();
            HashMap<Integer, Persona> hashPersonas = new HashMap();
            List<Persona> listaPersonas = getPersonaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
            for (Persona persona : listaPersonas) {
                if (persona.getUsuario() != null) {
                    hashPersonasUsuario.put(persona.getUsuario().getId(), persona);
                }
                hashPersonas.put(persona.getId(), persona);
            }
            bean.setListaPersonas(listaPersonas);
            bean.setHashPersonasUsuario(hashPersonasUsuario);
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

}
