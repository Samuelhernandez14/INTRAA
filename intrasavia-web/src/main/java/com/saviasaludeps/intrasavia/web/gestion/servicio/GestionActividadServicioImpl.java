/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.TareaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.GestionActividadBean;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author raul-palacios
 */
public class GestionActividadServicioImpl extends AccionesBO implements GestionActividadServicioIface {

//    private TareaRemoto getGestionActividadRemoto() throws Exception {
//        return (TareaRemoto) RemotoEJB.getEJBRemoto("TareaServicio", TareaRemoto.class.getName());
//    }
//
//    private ProyectoRemoto getProyectoRemoto() throws Exception {
//        return (ProyectoRemoto) RemotoEJB.getEJBRemoto("ProyectoServicio", ProyectoRemoto.class.getName());
//    }
//
//    private PersonaRemoto getPersonaRemoto() throws Exception {
//        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
//    }
//
//    @Override
//    public void Accion(GestionActividadBean bean) {
//        if (super.ValidarSesion(bean)) {
//            switch (bean.getAccion()) {
//                case Url.ACCION_LISTAR:
//                    listar(bean);
//                    break;
//                case Url.ACCION_VER:
//                    ver(bean);
//                    break;
//                case Url.ACCION_CREAR:
//                    crear(bean);
//                    break;
//                case Url.ACCION_GUARDAR:
//                    guardar(bean);
//                    break;
//                case Url.ACCION_EDITAR:
//                    editar(bean);
//                    break;
//                case Url.ACCION_MODIFICAR:
//                    modificar(bean);
//                    break;
//                case Url.ACCION_BORRAR:
//                    borrar(bean);
//                    break;
//                case Url.ACCION_ADICIONAL_1:
//                    break;
//                case Url.ACCION_ADICIONAL_2:
//                    break;
//                case Url.ACCION_ADICIONAL_3:
//                    break;
//                default:
//                    break;
//            }
//            cargas(bean);
//        } else {
//            System.err.println("Sesion inactiva");
//        }
//    }
//
//    private void listar(GestionActividadBean bean) {
//        try {
//            bean.getParamConsulta().setCantidadRegistros(getGestionActividadRemoto().consultarCantidadLista(bean.getParamConsulta(), true));
//            bean.setTareas(getGestionActividadRemoto().consultarLista(bean.getParamConsulta(), true));
//        } catch (Exception e) {
//            bean.addError(e.getMessage());
//        }
//    }
//
//    private void ver(GestionActividadBean bean) {
//        try {
//            bean.setTarea(getGestionActividadRemoto().consultar(bean.getTarea().getId()));
//        } catch (Exception e) {
//            bean.addError(e.getMessage());
//        }
//    }
//
//    private void crear(GestionActividadBean bean) {
//        try {
//            bean.setTarea(new Tarea());
//        } catch (Exception e) {
//            bean.addError(e.getMessage());
//        }
//    }
//
//    private void editar(GestionActividadBean bean) {
//        try {
//            bean.setTarea(getGestionActividadRemoto().consultar(bean.getTarea().getId()));
//        } catch (Exception e) {
//            bean.addError(e.getMessage());
//        }
//    }
//
//    private void guardar(GestionActividadBean bean) {
//        try {
//            bean.auditoriaGuardar(bean.getTarea());
//            getGestionActividadRemoto().insertar(bean.getTarea());
//            bean.addMensaje("Se creo un registro de manera exitosa");
//        } catch (Exception e) {
//            bean.addError(e.getMessage());
//        }
//    }
//
//    private void modificar(GestionActividadBean bean) {
//        try {
//            bean.auditoriaModificar(bean.getTarea());
//            getGestionActividadRemoto().actualizar(bean.getTarea());
//            bean.addMensaje("Se actualizó un registro de manera exitosa");
//        } catch (Exception e) {
//            bean.addError(e.getMessage());
//        }
//    }
//
//    private void borrar(GestionActividadBean bean) {
//        try {
//            bean.setTarea(getGestionActividadRemoto().eliminar(bean.getTarea().getId()));
//            bean.addMensaje("Se eliminó un registro de manera exitosa");
//        } catch (Exception e) {
//            bean.addError(e.getMessage());
//        }
//    }
//
//    private void cargas(GestionActividadBean bean) {
//        try {
//            switch (bean.getAccion()) {
//                case Url.ACCION_LISTAR:
//                    break;
//                case Url.ACCION_VER:
//                    break;
//                case Url.ACCION_CREAR:
//                case Url.ACCION_EDITAR:
//                    break;
//                default:
//                    break;
//            }
//        } catch (Exception ex) {
//
//        }
//    }
//
//    @Override
//    public void cargaInial(GestionActividadBean bean) {
//        try {
//            //CARGAR PROVEEDORES
//            HashMap<Integer, Proyecto> hashProyectos = new HashMap();
//            List<Proyecto> listaProyectos = getProyectoRemoto().consultarTodos(bean.getConexion().getEmpresa().getId(), bean.getParamConsulta().getUsuarioId());
//            for (Proyecto proveedor : listaProyectos) {
//                hashProyectos.put(proveedor.getId(), proveedor);
//            }
//            bean.setListaProyectos(listaProyectos);
//            bean.setHashProyectos(hashProyectos);
//            //CARGAR PERSONAS
//            HashMap<Integer, Persona> hashPersonas = new HashMap();
//            List<Persona> listaPersonas = getPersonaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
//            for (Persona persona : listaPersonas) {
//                hashPersonas.put(persona.getId(), persona);
//            }
//            bean.setListaPersonas(listaPersonas);
//            bean.setHashPersonas(hashPersonas);
//        } catch (Exception ex) {
//        }
//    }

}
