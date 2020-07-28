/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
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
import java.util.logging.Level;
import java.util.logging.Logger;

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
                    consultarAgrupacionesPorProyecto(bean);
                    break;
                case Url.ACCION_ADICIONAL_3:
                    consultarAgrupacionesHijo(bean);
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
            bean.getParamConsulta().setCantidadRegistros(getTareaRemoto().consultarCantidadLista(bean.getParamConsulta(), false));
            bean.setRegistros(getTareaRemoto().consultarLista(bean.getParamConsulta(), false));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(TareaBean bean) {
        try {
            bean.setObjeto(getTareaRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(TareaBean bean) {
        try {
            bean.setObjeto(new Tarea());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(TareaBean bean) {
        try {
            bean.setObjeto(getTareaRemoto().consultar(bean.getObjeto().getId()));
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
            //CARGAR PROVEEDORES
            HashMap<Integer, Proyecto> hashProyectos = new HashMap();
            List<Proyecto> listaProyectos = getProyectoRemoto().consultarTodos(bean.getConexion().getEmpresa().getId(), null);
            for (Proyecto proveedor : listaProyectos) {
                hashProyectos.put(proveedor.getId(), proveedor);
            }
            bean.setListaProyectos(listaProyectos);
            bean.setHashProyectos(hashProyectos);

        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }

    @Override
    public void consultarAgrupacionesPorProyecto(TareaBean bean) {
        try {
            Integer idProyecto = 0;
            if (bean.getTipoBusquedaAgrupacion() == TareaBean.BUSQUEDA_AGRUPACION_FILTRO) {
                if (bean.getParamConsulta().getFiltros().get("proyecto.id") != null) {
                    idProyecto = Integer.parseInt((String) bean.getParamConsulta().getFiltros().get("proyecto.id"));
                    bean.setListaAgrupadoresFiltro(getAgrupadorRemoto().consultarTodos(idProyecto, null));
                } else {
                    bean.setListaAgrupadoresFiltro(new ArrayList<>());
                }
            }
            if (bean.getTipoBusquedaAgrupacion() == TareaBean.BUSQUEDA_AGRUPACION_MODIFICACION) {
                idProyecto = bean.getObjeto().getProyecto().getId();
                bean.setListaAgrupadores(getAgrupadorRemoto().consultarTodos(idProyecto, null));
                bean.setListaAgrupadoresHijo(getAgrupadorRemoto().consultarHijos(bean.getObjeto().getAgrupador().getId()));
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }

    }
    
    @Override
    public void consultarAgrupacionesHijo(TareaBean bean) {
        try {
            Integer idAgrupadorPadre = 0;
            if (bean.getTipoBusquedaAgrupacionHijo() == TareaBean.BUSQUEDA_AGRUPACION_FILTRO) {
                if (bean.getParamConsulta().getFiltros().get("agrupador.id") != null) {
                    idAgrupadorPadre = Integer.parseInt((String) bean.getParamConsulta().getFiltros().get("agrupador.id"));
                    bean.setListaAgrupadoresFiltroHijo(getAgrupadorRemoto().consultarHijos(idAgrupadorPadre));
                }
            }

            if (bean.getTipoBusquedaAgrupacionHijo() == TareaBean.BUSQUEDA_AGRUPACION_MODIFICACION) {
                idAgrupadorPadre = bean.getObjeto().getAgrupador().getId();
                bean.setListaAgrupadoresHijo(getAgrupadorRemoto().consultarHijos(idAgrupadorPadre));
            }

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    @Override
    public void consultarPersonasPorNombre(TareaBean bean) {
        if (bean.getTipoBusquedaPersona().equals("")) {
            bean.addMensaje("Debes escribir el nombre del asignado");
            return;
        }
        List<Persona> listaPersonas;
        HashMap<Integer, Persona> hashPersonas = new HashMap();
        bean.getParamConsulta().setParametroConsulta4(bean.getTipoBusquedaPersona());
        bean.getParamConsulta().setEmpresaId(bean.getConexion().getEmpresa().getId());
          try {
            
            listaPersonas = getPersonaRemoto().consultarPorNombre(bean.getParamConsulta());
            for (Persona persona : listaPersonas) {
                hashPersonas.put(persona.getId(), persona);
            }

            bean.setListaPersonas(listaPersonas);
            bean.setHashPersonas(hashPersonas);
            if (bean.getListaPersonas().isEmpty()) {
                bean.addMensaje("No se encontró ningun resultado");
           }
        } catch (Exception ex) {
            //TODO: Handle and log exception
        }
    }

}
