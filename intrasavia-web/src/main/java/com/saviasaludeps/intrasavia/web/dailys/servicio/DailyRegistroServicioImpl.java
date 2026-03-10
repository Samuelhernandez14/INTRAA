/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.dailys.servicio;

import com.saviasaludeps.intrasavia.dominio.dailys.DailyDailys;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyDia;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyRegistro;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyTarea;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyTareaHistorico;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyDailyRemoto;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyDiaRemoto;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyRegistroRemoto;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyTareaRemoto;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyTareaHistoricoRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.dailys.bean.DailyRegistroBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author AYPUERTA03-0347
 */
public class DailyRegistroServicioImpl extends AccionesBO implements DailyRegistroServicioIface {

    private DailyRegistroRemoto getDailyRegistroRemoto() throws Exception {
        return (DailyRegistroRemoto) RemotoEJB.getEJBRemoto("DailyRegistroServicio", DailyRegistroRemoto.class.getName());
    }

    private DailyDailyRemoto getDailyDailyRemoto() throws Exception {
        return (DailyDailyRemoto) RemotoEJB.getEJBRemoto("DailyDailyServicio", DailyDailyRemoto.class.getName());
    }

    private DailyDiaRemoto getDailyDiaRemoto() throws Exception {
        return (DailyDiaRemoto) RemotoEJB.getEJBRemoto("DailyDiaServicio", DailyDiaRemoto.class.getName());
    }

    private DailyTareaRemoto getDailyTareaRemoto() throws Exception {
        return (DailyTareaRemoto) RemotoEJB.getEJBRemoto("DailyTareaServicio", DailyTareaRemoto.class.getName());
    }

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }

    private DailyTareaHistoricoRemoto getDailyTareaHistoricoRemoto() throws Exception {
        return (DailyTareaHistoricoRemoto) RemotoEJB.getEJBRemoto("DailyTareaHistoricoServicio", DailyTareaHistoricoRemoto.class.getName());
    }

    @Override
    public void Accion(DailyRegistroBean bean) {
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

            switch (bean.getDoAccion()) {
                case Url.ACCION_CREAR:
                    guardarTarea(bean);
                    break;
            }
        }
    }

    ;

private void listar(DailyRegistroBean bean) {
        try {
            int diaSeleccionado = bean.getDiaSeleccionado();
            String dia = String.valueOf(diaSeleccionado);
            if (super.ValidarSesion(bean)) {
                // Si NO tiene privilegio adicional 2, siempre filtrar por el usuario logueado
                if (!bean.isAccionAdicional2()) {
                    String usuario = bean.getConexion().getUsuario().getId().toString();
                    bean.getParamConsulta().getFiltros().put("gnUsuariosId", usuario);
                } else {
                    // Si tiene privilegio adicional 2, permitir filtrar por usuario seleccionado
                    if (bean.getUsuarioFiltroId() != null) {
                        bean.getParamConsulta().getFiltros().put("gnUsuariosId", bean.getUsuarioFiltroId().toString());
                    } else {
                        // sin filtro de usuario: mostrar todos los usuarios (del día seleccionado)
                        bean.getParamConsulta().getFiltros().remove("gnUsuariosId");
                    }
                }
            }

            bean.getParamConsulta().getFiltros().put("dailyDiasId", dia);

            bean.getParamConsulta().setCantidadRegistros(
                    getDailyRegistroRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(
                    getDailyRegistroRemoto().consultarLista(bean.getParamConsulta()));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void ver(DailyRegistroBean bean) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void crear(DailyRegistroBean bean) {
        try {
            bean.setObjeto(new DailyRegistro());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(DailyRegistroBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            bean.getObjeto().setTerminalCrea(bean.getConexion().getIp());
            int idRegistro = getDailyRegistroRemoto().insertar(bean.getObjeto());
            bean.getObjeto().setId(idRegistro);


            if (bean.getObjeto().getId() != null) {
                try {
                    DailyTarea tarea = bean.getObjeto().getHice();
                    if (tarea != null) {
                        DailyTareaHistorico historico = new DailyTareaHistorico();
                        historico.setDailyTarea(tarea);
                        historico.setDailyRegistro(bean.getObjeto());

                        String desc = bean.getObjeto().getDescripcion();
                        if (desc == null || desc.trim().isEmpty()) {
                            desc = "Tarea gestionada desde el daily";
                        }
                        historico.setDescripcion(desc);

                        historico.setUsuarioCrea(bean.getConexion().getUsuario().getUsuario());
                        historico.setTerminalCrea(bean.getConexion().getIp());
                        historico.setFechaHoraCrea(new Date());

                        getDailyTareaHistoricoRemoto().insertar(historico);
                    }
                } catch (Exception exHist) {
                }
            }

            HashMap<Integer, DailyTarea> hashTareas = new HashMap<>();
            List<DailyTarea> listaTareas = new ArrayList<>();
            ParamConsulta paramTareas = new ParamConsulta();
            paramTareas.setRegistrosPagina(Integer.MAX_VALUE);
            if (paramTareas.getFiltros() == null) {
                paramTareas.setFiltros(new HashMap<>());
            }
            paramTareas.getFiltros().put("estado", "0");
            paramTareas.getFiltros().put("persona.id", bean.getConexion().getUsuario().getPersona().getId().toString());

            listaTareas.addAll(getDailyTareaRemoto().consultarLista(paramTareas));
            bean.setListaTareas(listaTareas);

            for (DailyTarea tarea : listaTareas) {
                hashTareas.put(tarea.getId(), tarea);
            }
            bean.setHashTareas(hashTareas);
            bean.setDailyTarea(new DailyTarea());

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(DailyRegistroBean bean) {
        try {

            DailyRegistro registro = getDailyRegistroRemoto().consultar(bean.getObjeto().getId());

            if (registro == null) {
                bean.addError("No se encontró el registro con ID: " + bean.getObjeto().getId());
                return;
            }

            bean.setObjeto(registro);

        } catch (Exception e) {

        }
    }

    private void modificar(DailyRegistroBean bean) {
        try {
            if (bean.getDailyTarea() != null) {

                if (bean.getDailyTarea().getNombre() == null) {

                } else {
                    bean.auditoriaGuardar(bean.getDailyTarea());
                    bean.getDailyTarea().setEstado(0);
                    int idTarea = getDailyTareaRemoto().insertar(bean.getDailyTarea());

                    bean.getDailyTarea().setId(idTarea);

                    bean.getObjeto().setHice(bean.getDailyTarea());
                    bean.getObjeto().setHace(bean.getDailyTarea());
                }

            }
            bean.auditoriaModificar(bean.getObjeto());
            getDailyRegistroRemoto().actualizar(bean.getObjeto());

            try {
                DailyTarea tarea = bean.getObjeto().getHice();
                if (tarea != null) {
                    DailyTareaHistorico historico = new DailyTareaHistorico();
                    historico.setDailyTarea(tarea);
                    historico.setDailyRegistro(bean.getObjeto());

                    String desc = bean.getObjeto().getDescripcion();
                    if (desc == null || desc.trim().isEmpty()) {
                        desc = "Tarea gestionada desde el daily";
                    }
                    historico.setDescripcion(desc);

                    historico.setUsuarioCrea(bean.getConexion().getUsuario().getUsuario());
                    historico.setTerminalCrea(bean.getConexion().getIp());
                    historico.setFechaHoraCrea(new Date());

                    getDailyTareaHistoricoRemoto().insertar(historico);
                }
            } catch (Exception exHist) {
            }

            HashMap<Integer, DailyTarea> hashTareas = new HashMap<>();
            List<DailyTarea> listaTareas = new ArrayList<>();
            ParamConsulta paramTareas = new ParamConsulta();
            paramTareas.setRegistrosPagina(Integer.MAX_VALUE);
            if (paramTareas.getFiltros() == null) {
                paramTareas.setFiltros(new HashMap<>());
            }
            paramTareas.getFiltros().put("estado", "0");
            paramTareas.getFiltros().put("persona.id", bean.getConexion().getUsuario().getPersona().getId().toString());

            listaTareas.addAll(getDailyTareaRemoto().consultarLista(paramTareas));
            bean.setListaTareas(listaTareas);

            for (DailyTarea tarea : listaTareas) {
                hashTareas.put(tarea.getId(), tarea);
            }
            bean.setHashTareas(hashTareas);
            bean.addMensaje("Se actualizó un registro de manera exitosa");
            bean.setDailyTarea(new DailyTarea());

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(DailyRegistroBean bean) {
        try {
            bean.setObjeto(getDailyRegistroRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se elimino un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardarTarea(DailyRegistroBean bean) {
        try {
            if (bean.getDailyTarea() != null) {

                if (bean.getDailyTarea().getNombre() == null) {

                } else {
                    bean.auditoriaGuardar(bean.getDailyTarea());
                    bean.getDailyTarea().setEstado(0);
                    if (bean.getTareaFinalizar() != null) {

                        bean.getDailyTarea().setFechaFin(java.sql.Date.valueOf(LocalDate.now()));

                    }
                    if (bean.getDailyTarea().getRecurrencia() != null) {
                        if (bean.getDailyTarea().getRecurrencia() == DailyTarea.RECURRENCIA_NO_RECURRENTE) {
                            bean.getDailyTarea().setRecurrenciaDuracion(0);
                        }
                    } else if (bean.getDailyTarea().getRecurrencia() == null) {
                        bean.getDailyTarea().setRecurrencia(DailyTarea.RECURRENCIA_NO_RECURRENTE);
                    } else {
                        bean.getDailyTarea().setRecurrenciaDuracion(0);

                    }
                    int idTarea = getDailyTareaRemoto().insertar(bean.getDailyTarea());

                    bean.getDailyTarea().setId(idTarea);
                    bean.getObjeto().setHice(bean.getDailyTarea());
                    bean.getObjeto().setHace(bean.getDailyTarea());
                    bean.setTareaRecienCreada(bean.getDailyTarea());

                    bean.getTareasSeleccionadas().add(bean.getObjeto().getHice());
                }

            }
        } catch (Exception e) {
            bean.addError(e.getMessage());

        }
    }

    public void finalizarTareas(DailyRegistroBean bean) {
        try {
            List<DailyTarea> listas = bean.getTareasAFinalizar();
            if (listas != null && !listas.isEmpty()) {
                for (DailyTarea tarea : listas) {
                    try {
                        tarea.setFechaFin(java.sql.Date.valueOf(LocalDate.now()));
                        getDailyTareaRemoto().finalizarTarea(tarea);

                        try {
                            DailyTareaHistorico historico = new DailyTareaHistorico();
                            historico.setDailyTarea(tarea);

                            DailyRegistro registroAsociado = null;
                            if (bean.getRegistros() != null && tarea.getId() != null) {
                                for (DailyRegistro r : bean.getRegistros()) {
                                    if (r != null && r.getHice() != null && r.getHice().getId() != null
                                            && r.getHice().getId().equals(tarea.getId())) {
                                        registroAsociado = r;
                                        break;
                                    }
                                }
                            }
                            if (registroAsociado != null) {
                                historico.setDailyRegistro(registroAsociado);
                            }

                            historico.setDescripcion("Tarea finalizada (desde registros)");

                    historico.setUsuarioCrea(bean.getConexion().getUsuario().getUsuario());
                            historico.setTerminalCrea(bean.getConexion().getIp());
                            historico.setFechaHoraCrea(new Date());

                            getDailyTareaHistoricoRemoto().insertar(historico);
                        } catch (Exception exHist) {

                        }
                    } catch (Exception e) {
                        bean.addError("Error al finalizar tarea: " + (tarea != null ? tarea.getNombre() : "") + ": " + e.getMessage());
                    }
                }
                bean.addMensaje("Se finalizaron las tareas seleccionadas");

                try {
                    HashMap<Integer, DailyTarea> hashTareas = new HashMap<>();
                    List<DailyTarea> listaTareas = new ArrayList<>();
                    ParamConsulta paramTareas = new ParamConsulta();
                    paramTareas.setRegistrosPagina(Integer.MAX_VALUE);
                    if (paramTareas.getFiltros() == null) {
                        paramTareas.setFiltros(new HashMap<>());
                    }
                    paramTareas.getFiltros().put("estado", "0");
                    paramTareas.getFiltros().put("persona.id", bean.getConexion().getUsuario().getPersona().getId().toString());

                    listaTareas.addAll(getDailyTareaRemoto().consultarLista(paramTareas));
                    bean.setListaTareas(listaTareas);

                    for (DailyTarea tarea : listaTareas) {
                        hashTareas.put(tarea.getId(), tarea);
                    }
                    bean.setHashTareas(hashTareas);
                } catch (Exception ex) {
                }

                bean.setFinalizarSolicitado(false);
                bean.setTareasAFinalizar(null);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void cargaInial(DailyRegistroBean bean) {
        try {

            HashMap<Integer, DailyDailys> hashDailys = new HashMap<>();
            List<DailyDailys> listaDailys = new ArrayList<>();
            ParamConsulta paramDailys = new ParamConsulta();
            paramDailys.setRegistrosPagina(Integer.MAX_VALUE);
            String area = bean.getConexion().getUsuario().getPersona().getArea().getId().toString();
            if (super.ValidarSesion(bean) && !bean.isAccionAdicional1()) {
                if (paramDailys.getFiltros() == null) {
                    paramDailys.setFiltros(new HashMap<>());
                }
                paramDailys.getFiltros().put("area.id", area);
            }

            listaDailys.addAll(getDailyDailyRemoto().consultarLista(paramDailys));
            bean.setListaDailys(listaDailys);

            for (DailyDailys daily : listaDailys) {
                hashDailys.put(daily.getId(), daily);
            }
            bean.setHashDailys(hashDailys);

            HashMap<Integer, DailyTarea> hashTareas = new HashMap<>();
            List<DailyTarea> listaTareas = new ArrayList<>();
            ParamConsulta paramTareas = new ParamConsulta();
            paramTareas.setRegistrosPagina(Integer.MAX_VALUE);
            if (paramTareas.getFiltros() == null) {
                paramTareas.setFiltros(new HashMap<>());
            }
            paramTareas.getFiltros().put("estado", "0");
            paramTareas.getFiltros().put("persona.id", bean.getConexion().getUsuario().getPersona().getId().toString());

            listaTareas.addAll(getDailyTareaRemoto().consultarLista(paramTareas));
            bean.setListaTareas(listaTareas);

            for (DailyTarea tarea : listaTareas) {
                hashTareas.put(tarea.getId(), tarea);
            }
            bean.setHashTareas(hashTareas);

            HashMap<Integer, DailyDia> hashDias = new HashMap<>();
            List<DailyDia> listaDias = new ArrayList<>();
            ParamConsulta paramDias = new ParamConsulta();
            paramDias.setRegistrosPagina(Integer.MAX_VALUE);
            listaDias.addAll(getDailyDiaRemoto().consultarLista(paramDias));

            bean.setListaDias(listaDias);
            for (DailyDia dias : listaDias) {
                hashDias.put(dias.getId(), dias);
            }
            bean.setHashDias(hashDias);

            try {
                Integer areaId = bean.getConexion().getUsuario().getPersona().getArea().getId();
                Integer[] areasId = new Integer[]{areaId};
                List<Persona> personasArea = new ArrayList<>();
                personasArea.addAll(getPersonaRemoto().consultarTodasPorArea(
                        areasId
                ));
                bean.setListaPersonasArea(personasArea);
            } catch (Exception exPers) {
                bean.setListaPersonasArea(new ArrayList<>());
            }
        } catch (Exception ex) {
            bean.addError("Error cargando dailys: " + ex.getMessage());

        }

    }
}
