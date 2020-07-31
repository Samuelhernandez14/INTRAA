package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.gestion.AgrupadorRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.negocio.gestion.TareaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;

import com.saviasaludeps.intrasavia.web.gestion.bean.KanbanBean;
import java.util.HashMap;
import java.util.List;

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
                    editar(bean);
                    break;
                case Url.ACCION_MODIFICAR:
                    if (bean.getCambioColumna())
                    {
                        modificar(bean);
                    } else {
                        gestionar(bean);
                    }
                    
                    break;
                case Url.ACCION_BORRAR:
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
//        try {           
//            //bean.getParamConsulta().setCantidadRegistros(getTareaRemoto().consultarCantidadLista(bean.getParamConsulta(), false));
//            bean.getParamConsulta().setPrimerRegistro(0);
//            bean.getParamConsulta().setRegistrosPagina(10000);
//            bean.getParamConsulta().setOrden("fechaFin");
//            bean.getParamConsulta().setAscendente(true);
//            bean.setRegistros(getTareaRemoto().consultarLista(bean.getParamConsulta(), false));
//        } catch (Exception e) {
//            bean.addError(e.getMessage());
//        }
    }
    
    private void ver(KanbanBean bean) {
        try {
            bean.setObjeto(getTareaRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void crear(KanbanBean bean) {
        try {
            bean.setObjeto(new Tarea());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void guardar(KanbanBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getTareaRemoto().insertar(bean.getObjeto());
            bean.addMensaje("Se creó un registro de manera exitosa");

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void editar(KanbanBean bean) {
        try {
            bean.setObjeto(getTareaRemoto().consultar(bean.getObjeto().getId()));
            //Setear listado con persona actual
            consultarPersonasPorNombre(bean, bean.getObjeto().getPersona().getNombreCompleto());

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
   private void modificar(KanbanBean bean) {
        try {
            int estado = bean.getObjeto().getEstado();
            bean.setObjeto(getTareaRemoto().consultar(bean.getObjeto().getId()));
            bean.getObjeto().setEstado(estado);
            bean.auditoriaModificar(bean.getObjeto());
            getTareaRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó el estado de la tarea");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
   
    private void gestionar(KanbanBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getTareaRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó el estado de la tarea");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void cargaInicial(KanbanBean bean) {
//        try {
//            //CARGAR PROYECTOS
//            HashMap<Integer, Proyecto> hashProyectos = new HashMap();
//            List<Proyecto> listaProyectos = getProyectoRemoto().consultarTodos(bean.getConexion().getEmpresa().getId(), null);
//            for (Proyecto proveedor : listaProyectos) {
//                hashProyectos.put(proveedor.getId(), proveedor);
//            }
//            bean.setListaProyectos(listaProyectos);
//            bean.setHashProyectos(hashProyectos);
//        } catch (Exception ex) {
//            
//        }
    }
    
    @Override
    public void consultarAgrupacionesPorProyecto(KanbanBean bean) {
        try {
            bean.setListaAgrupadores(getAgrupadorRemoto().consultarTodos(bean.getObjeto().getProyecto().getId(), null));
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }

    }

   @Override
    public void consultarPersonasPorNombre(KanbanBean bean, String nombre) {
//        if (nombre.isEmpty() || nombre == null) {
//            bean.addMensaje("Debes escribir el nombre del asignado");
//            return;
//        }
//        List<Persona> listaPersonas;
//        HashMap<Integer, Persona> hashPersonas = new HashMap();
//          try {
//            listaPersonas = getPersonaRemoto().consultarPorNombre(bean.getConexion().getEmpresa().getId(),nombre);
//            for (Persona persona : listaPersonas) {
//                hashPersonas.put(persona.getId(), persona);
//            }
//
//            bean.setListaPersonas(listaPersonas);
//            bean.setHashPersonas(hashPersonas);
//            if (bean.getListaPersonas().isEmpty()) {
//                bean.addMensaje("No se encontró ningún resultado");
//           }
//        } catch (Exception ex) {
//            
//        }
    }



}