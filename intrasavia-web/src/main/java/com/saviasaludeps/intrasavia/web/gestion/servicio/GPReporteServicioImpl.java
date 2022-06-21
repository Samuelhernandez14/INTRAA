package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestroTipo;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ActividadRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.AgrupadorRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.GpReporteRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.GPReporteBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.Validacion;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GPReporteServicioImpl extends AccionesBO implements GPReporteServicioIface {

    private GpReporteRemoto getReporteRemoto() throws Exception {
        return (GpReporteRemoto) RemotoEJB.getEJBRemoto("GPReporteServicio", GpReporteRemoto.class.getName());
    }

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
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

    private AreaRemoto getAreaRemoto() throws Exception {
        return (AreaRemoto) RemotoEJB.getEJBRemoto("AreaServicio", AreaRemoto.class.getName());
    }

    @Override
    public void Accion(GPReporteBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:
                    break;
                case Url.ACCION_GUARDAR:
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
            //cargas(bean);
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    private void listar(GPReporteBean bean) {
        try {
            Integer estadosProyecto[] = {
                Proyecto.ESTADO_EN_PROCESO,
                Proyecto.ESTADO_FINALIZADO,
                Proyecto.ESTADO_PENDIENTE,};
            bean.getParamConsulta().setParametroConsulta4(estadosProyecto);
            if (bean.getAgrupadorFiltro() != null) {
                bean.getParamConsulta().setParametroConsulta6(bean.getAgrupadorFiltro().getId());
            } else {
                bean.getParamConsulta().setParametroConsulta6(null);
            }
            if (bean.getPersonaFiltro() != null) {
                bean.getParamConsulta().setParametroConsulta7(bean.getPersonaFiltro().getId());
            } else {
                bean.getParamConsulta().setParametroConsulta7(null);
            }
            if (bean.getProyectoFiltro() != null) {
                bean.getParamConsulta().setParametroConsulta7(bean.getPersonaFiltro().getId());
            } else {
                bean.getParamConsulta().setParametroConsulta7(null);
            }
            if (bean.getSedeFiltro() != null) {
                bean.getParamConsulta().setParametroConsulta8(bean.getSedeFiltro().getId());
            } else {
                bean.getParamConsulta().setParametroConsulta8(null);
            }
            if (bean.getAreaFiltro() != null) {
                bean.getParamConsulta().setParametroConsulta9(bean.getAreaFiltro().getId());
            } else {
                bean.getParamConsulta().setParametroConsulta9(null);
            }
            bean.setListaTareasVencidaSinTerminar(getReporteRemoto().consultarTareasVencidasSinTerminar(
                    bean.getConexion().getEmpresa().getId(),
                    bean.getTipo(),
                    bean.getParamConsulta()));
            bean.setListaTareasFinalizadas(getReporteRemoto().consultarTareasFinalizadas(
                    bean.getConexion().getEmpresa().getId(),
                    bean.getTipo(),
                    bean.getParamConsulta()));
            bean.setListaTareasPendientes(getReporteRemoto().consultarTareasPendientes(
                    bean.getConexion().getEmpresa().getId(),
                    bean.getTipo(),
                    bean.getParamConsulta()));
            bean.setListaActividades(getReporteRemoto().consultarActividades(
                    bean.getConexion().getEmpresa().getId(),
                    bean.getTipo(),
                    bean.getParamConsulta()
            ));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void cargaInial(GPReporteBean bean) {
        try {
            Persona objPersona = bean.getConexion().getUsuario().getPersona();
            Area objArea = getAreaRemoto().consultarPorPersona(objPersona.getId());
            //VALIDAR DATOS NECESARIOS
            if (!Validacion.validarAreaPersona(objPersona, objArea)) {
                bean.addError("Su usuario no cuenta con un área o persona asociada");
                return;
            }
            Area objAreaCargo = null; // bean.getConexion().getAreaCargo();
            //CARGAR SEDES
            bean.setListaSedes(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.REG_SEDES));
            //CARGAR PROYECTOS
            Integer[] estadosProyectos = {Proyecto.ESTADO_EN_PROCESO, Proyecto.ESTADO_FINALIZADO, Proyecto.ESTADO_SUSPENDIDO};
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
            bean.setListaAreas(listaAreas);
        } catch (Exception ex) {
            bean.addError(ex.toString());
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

    @Override
    public void consultarPorEstado(ParamConsulta paramConsulta) {

    }
}
