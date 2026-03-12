/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.dailys.servicio;

import com.saviasaludeps.intrasavia.dominio.dailys.DailyTarea;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyTareaHistorico;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyTareaHistorico;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyTareaRemoto;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyTareaHistoricoRemoto;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyTareaHistoricoRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.dailys.bean.DailyTareaBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author AYPUERTA03-0347
 */
public class DailyTareaServicioImpl extends AccionesBO implements DailyTareaServicioIface {

    private DailyTareaRemoto getDailyTareaRemoto() throws Exception {
        return (DailyTareaRemoto) RemotoEJB.getEJBRemoto("DailyTareaServicio", DailyTareaRemoto.class.getName());
    }

    private DailyTareaHistoricoRemoto getDailyTareaHistoricoRemoto() throws Exception {
        return (DailyTareaHistoricoRemoto) RemotoEJB.getEJBRemoto("DailyTareaHistoricoServicio", DailyTareaHistoricoRemoto.class.getName());
    }

    private AreaRemoto getAreaRemoto() throws Exception {
        return (AreaRemoto) RemotoEJB.getEJBRemoto("AreaServicio", AreaRemoto.class.getName());
    }

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }

    @Override
    public void Accion(DailyTareaBean bean) {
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
            }
        }
    }

    private void listar(DailyTareaBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getDailyTareaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getDailyTareaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(DailyTareaBean bean) {
        try {

            DailyTarea dailyTarea = getDailyTareaRemoto().consultar(bean.getObjeto().getId());

            bean.setObjeto(dailyTarea);

            // Cargar históricos de la tarea ordenados por fecha creación descendente
            try {
                ParamConsulta pc = new ParamConsulta();
                pc.setRegistrosPagina(Integer.MAX_VALUE);
                if (pc.getFiltros() == null) {
                    pc.setFiltros(new HashMap<>());
                }
                pc.getFiltros().put("dailyTareasId", bean.getObjeto().getId().toString());
                // Ordenar por fechaHoraCrea descendente
                pc.setOrden("fechaHoraCrea desc");
                List<DailyTareaHistorico> historicos = getDailyTareaHistoricoRemoto().consultarLista(pc);
                bean.setHistoricos(historicos);
            } catch (Exception exHist) {
                bean.setHistoricos(new ArrayList<DailyTareaHistorico>());
            }
        } catch (Exception e) {
            bean.addError("Error al cargar la información de la tarea: " + e.getMessage());
        }
    }

    private void crear(DailyTareaBean bean) {
        try {
            if (bean.getConexion().getUsuario().getPersona() == null) {
                bean.addError("El usuario no tiene una persona asignada");
                return;
            }
            List<Area> listaAreas;
            bean.setListaPersonas(null);
            HashMap<Integer, Area> hashAreas = new HashMap();
            bean.setObjeto(new DailyTarea());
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

    private void guardar(DailyTareaBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());

            bean.getObjeto().setEstado(0);
            if (bean.getObjeto().getRecurrencia() != null) {
                if (bean.getObjeto().getRecurrencia() == DailyTarea.RECURRENCIA_NO_RECURRENTE) {
                    bean.getObjeto().setRecurrenciaDuracion(0);
                }
            } else {
                bean.getObjeto().setRecurrenciaDuracion(0);

            }

            bean.auditoriaGuardar(bean.getObjeto());
            getDailyTareaRemoto().insertar(bean.getObjeto());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(DailyTareaBean bean) {
        try {

            DailyTarea dailyTarea = getDailyTareaRemoto().consultar(bean.getObjeto().getId());

            bean.setObjeto(dailyTarea);

            // Cargar históricos de la tarea ordenados por fecha creación descendente
            try {
                ParamConsulta pc = new ParamConsulta();
                pc.setRegistrosPagina(Integer.MAX_VALUE);
                if (pc.getFiltros() == null) {
                    pc.setFiltros(new HashMap<>());
                }
                pc.getFiltros().put("dailyTareasId", bean.getObjeto().getId().toString());
                pc.setOrden("fechaHoraCrea desc");
                List<DailyTareaHistorico> historicos = getDailyTareaHistoricoRemoto().consultarLista(pc);
                bean.setHistoricos(historicos);
            } catch (Exception exHist) {
                bean.setHistoricos(new ArrayList<DailyTareaHistorico>());
            }
        } catch (Exception e) {
            bean.addError("Error al cargar la información de la tarea: " + e.getMessage());
        }
    }

    private void modificar(DailyTareaBean bean) {
        try {
            // Consultar estado anterior para poder registrar las diferencias en el histórico
            DailyTarea anterior = getDailyTareaRemoto().consultar(bean.getObjeto().getId());

            bean.auditoriaModificar(bean.getObjeto());
            getDailyTareaRemoto().actualizar(bean.getObjeto());
            /**
             * try { DailyTarea nueva = bean.getObjeto(); StringBuilder desc =
             * new StringBuilder("Tarea modificada desde mantenimiento de
             * tareas.");
             *
             * if (anterior != null && nueva != null) { // Cambios en
             * descripción if ((anterior.getDescripcion() != null &&
             * !anterior.getDescripcion().equals(nueva.getDescripcion())) ||
             * (anterior.getDescripcion() == null && nueva.getDescripcion() !=
             * null)) { desc.append(" Descripción modificada."); }
             *
             * // Cambios en nombre if ((anterior.getNombre() != null &&
             * !anterior.getNombre().equals(nueva.getNombre())) ||
             * (anterior.getNombre() == null && nueva.getNombre() != null)) {
             * desc.append(" Nombre modificado."); }
             *
             * // Cambios en estado if (anterior.getEstado() != null &&
             * nueva.getEstado() != null &&
             * !anterior.getEstado().equals(nueva.getEstado())) { desc.append("
             * Estado cambiado de ") .append(anterior.getEstado()) .append(" a
             * ") .append(nueva.getEstado()) .append("."); } } 
             *
             * DailyTareaHistorico historico = new DailyTareaHistorico();
             * historico.setDailyTarea(nueva);
             * historico.setDescripcion(desc.toString());
             *
             * // Auditoría de creación: solo nombre de usuario (login)
             * historico.setUsuarioCrea(bean.getConexion().getUsuario().getUsuario());
             * historico.setTerminalCrea(bean.getConexion().getIp());
             * historico.setFechaHoraCrea(new java.util.Date());
             *
             * getDailyTareaHistoricoRemoto().insertar(historico); } catch
             * (Exception exHist) { // No bloquear la modificación si falla el
             * histórico } *
             */
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(DailyTareaBean bean) {
        try {
            bean.setObjeto(getDailyTareaRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void cargaInial(DailyTareaBean bean) {
        try {
            // CARGAMOS LAS PERSONAS 
            HashMap<Integer, Persona> hashPersonas = new HashMap<>();
            List<Persona> listaPersonas = new ArrayList<>();

            // Cargar personas del módulo de proyectos
            listaPersonas.addAll(getPersonaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId(), Persona.MODULO_PROYECTOS));

            // Crear hash para búsquedas rápidas
            for (Persona persona : listaPersonas) {
                hashPersonas.put(persona.getId(), persona);
            }

            // Establecer AMBAS listas en el bean
            bean.setListaPersonas(listaPersonas);        // ← Para el converter/selectOneMenu
            bean.setListaPersonasFiltro(listaPersonas);  // ← Para filtros de tabla
            bean.setHashPersonas(hashPersonas);

        } catch (Exception ex) {
            bean.addError("Error cargando personas: " + ex.getMessage());

            // Establecer listas vacías en caso de error
            bean.setListaPersonas(new ArrayList<>());
            bean.setListaPersonasFiltro(new ArrayList<>());
            bean.setHashPersonas(new HashMap<>());
        }
    }
}
