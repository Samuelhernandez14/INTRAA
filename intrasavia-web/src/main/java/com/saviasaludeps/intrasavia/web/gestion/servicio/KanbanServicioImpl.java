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
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.negocio.gestion.TareaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;

import com.saviasaludeps.intrasavia.web.gestion.bean.KanbanBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    
    private ActividadRemoto getActividadRemoto() throws Exception {
        return (ActividadRemoto) RemotoEJB.getEJBRemoto("ActividadServicio", ActividadRemoto.class.getName());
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
                    if (bean.getCambioColumna()) {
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
        try {
            bean.getParamConsulta().setPrimerRegistro(0);
            bean.getParamConsulta().setRegistrosPagina(10000);
            bean.getParamConsulta().setOrden("fechaFin");
            bean.getParamConsulta().setAscendente(true);
            Map<String, Object> filtros = new HashMap<String, Object>();
            
            if (!bean.isAccionAdicional1()) {
                Persona objPersona = bean.getConexion().getUsuario().getPersona();
                bean.getParamConsulta().setParametroConsulta2((objPersona == null) ? 0 : objPersona.getId());
                //Área a cargo
                Area objAreaCargo = bean.getConexion().getAreaCargo();
                bean.getParamConsulta().setParametroConsulta3((objAreaCargo == null) ? 0 : objAreaCargo.getId());
            }

            bean.getParamConsulta().setFiltros(filtros);
            if (bean.getObjeto() != null) {
                if (bean.getObjeto().getProyecto() != null) {
                    if (bean.getObjeto().getProyecto().getId() != null) {
                        bean.getParamConsulta().getFiltros().put("proyecto.id", bean.getObjeto().getProyecto().getId());
                    }
                }
                if (bean.getObjeto().getAgrupador() != null) {
                    if (bean.getObjeto().getAgrupador().getId() != null) {
                        bean.getParamConsulta().getFiltros().put("agrupador.id", bean.getObjeto().getAgrupador().getId());
                    }
                }
                if (bean.getObjeto().getPersona() != null) {
                    if (bean.getObjeto().getPersona().getId() != null) {
                        bean.getParamConsulta().getFiltros().put("persona.id", bean.getObjeto().getPersona().getId());
                    }
                }
            }
            bean.setRegistros(getTareaRemoto().consultarLista(bean.getParamConsulta()));
            bean.setDashboard(null);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(KanbanBean bean) {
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

    private void crear(KanbanBean bean) {
        try {
            bean.setObjeto(new Tarea());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(KanbanBean bean) {
        try {
            bean.setListaPersonas(consultarPersonasPorNombre(bean.getConexion().getEmpresa().getId(), bean.getObjeto().getPersona().getNombreCompleto()));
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
            bean.setListaPersonas(consultarPersonasPorNombre(bean.getConexion().getEmpresa().getId(), bean.getObjeto().getPersona().getNombreCompleto()));

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(KanbanBean bean) {
        try {
            int estado = bean.getObjeto().getEstado();
            bean.setObjeto(getTareaRemoto().consultar(bean.getObjeto().getId()));
            bean.getObjeto().setEstado(estado);
            if (estado == 3) {
                bean.getObjeto().setAvance(100);
            }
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
        try {
            Persona objPersona = bean.getConexion().getPersona();
            Area objArea = bean.getConexion().getArea();
            Area objAreaCargo = bean.getConexion().getAreaCargo();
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

        }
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

    @Override
    public List<Persona> consultarPersonasPorNombre(int empresaId, String nombre) {
        List<Persona> listaPersonas;
        try {
            listaPersonas = getPersonaRemoto().consultarLista(empresaId, null, null, nombre);
        } catch (Exception ex) {
            listaPersonas = new ArrayList();
        }
        return listaPersonas;
    }
    
    

}
