/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.GpConfiguracion;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.gestion.AgrupadorRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.TareaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.ProyectoBean;
import com.saviasaludeps.intrasavia.web.utilidades.NotificacionesGP;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author raul-palacios
 */
public class ProyectoServicioImpl extends AccionesBO implements ProyectoServicioIface {

    private ProyectoRemoto getProyectoRemoto() throws Exception {
        return (ProyectoRemoto) RemotoEJB.getEJBRemoto("ProyectoServicio", ProyectoRemoto.class.getName());
    }

//    private ProveedorRemoto getProveedorRemoto() throws Exception {
//        return (ProveedorRemoto) RemotoEJB.getEJBRemoto("ProveedorServicio", ProveedorRemoto.class.getName());
//    }
    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }

//    private ContratoRemoto getContratoRemoto() throws Exception {
//        return (ContratoRemoto) com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB.getEJBRemoto("ContratoServicio", ContratoRemoto.class.getName());
//    }
    private AreaRemoto getAreaRemoto() throws Exception {
        return (AreaRemoto) com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB.getEJBRemoto("AreaServicio", AreaRemoto.class.getName());
    }

    private AgrupadorRemoto getAgrupadorRemoto() throws Exception {
        return (AgrupadorRemoto) RemotoEJB.getEJBRemoto("AgrupadorServicio", AgrupadorRemoto.class.getName());
    }

    private TareaRemoto getTareaRemoto() throws Exception {
        return (TareaRemoto) RemotoEJB.getEJBRemoto("TareaServicio", TareaRemoto.class.getName());
    }

    @Override
    public void Accion(ProyectoBean bean) {
        if (super.ValidarSesion(bean)) {
            bean.getObjeto().setEmpresa(bean.getConexion().getEmpresa());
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

    private void listar(ProyectoBean bean) {
        try {
            Persona objPersona = null;// bean.getConexion().getUsuario().getPersona();
            Area objAreaCargo = null; // bean.getConexion().getAreaCargo();
            if (objPersona == null) {
                bean.addError("No esta definida la persona para el usuario actual");
            }
            if (!bean.isAccionAdicional1()) {
                bean.getParamConsulta().setParametroConsulta1((objAreaCargo == null) ? null : objAreaCargo.getId());
                bean.getParamConsulta().setParametroConsulta2((objPersona == null) ? null : objPersona.getId());
            }
            bean.getParamConsulta().setCantidadRegistros(getProyectoRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getProyectoRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(ProyectoBean bean) {
        try {
            Proyecto proyecto = getProyectoRemoto().consultar(bean.getObjeto().getId());
            List<Agrupador> listaAgrupadores = getAgrupadorRemoto().consultarTodos(proyecto.getId(), null);
            bean.setListaAgrupadores(listaAgrupadores);
            proyecto.setListaAgrupadores(listaAgrupadores);
            bean.setObjeto(proyecto);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(ProyectoBean bean) {
        try {
            bean.setObjeto(new Proyecto());
            bean.setListaAgrupadores(new ArrayList());
            bean.setListaAgrupadores(new ArrayList());
            bean.setListaPersonas(new ArrayList());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(ProyectoBean bean) {
        try {
            Proyecto proyecto = getProyectoRemoto().consultar(bean.getObjeto().getId());
            List<Agrupador> agrupadoresOriginales = new ArrayList();
            List<Agrupador> agrupadoresNuevos = new ArrayList();
            for (Agrupador agrupador : getAgrupadorRemoto().consultarTodos(proyecto.getId(), null)) {
                agrupadoresOriginales.add(agrupador);
                agrupadoresNuevos.add(agrupador);
            }
            proyecto.setListaAgrupadores(agrupadoresOriginales);
            bean.setListaAgrupadores(agrupadoresNuevos);
            bean.setObjeto(proyecto);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(ProyectoBean bean) {
        try {
            if (bean.getObjeto().getListaAgrupadores() == null) {
                bean.addError("Se requiere crear al menos una carpeta por proyecto");
                return;
            }
            if (bean.getObjeto().getListaAgrupadores().size() == 0) {
                bean.addError("Se requiere crear al menos una carpeta por proyecto");
                return;
            } else {
                if (bean.getObjeto().getEstado() == Proyecto.ESTADO_EN_PROCESO && bean.getObjeto().getFechaInicioReal() == null) {
                    bean.getObjeto().setFechaInicioReal(new Date());
                }
                bean.auditoriaGuardar(bean.getObjeto());
                bean.getObjeto().setPersonaCrea(null);//bean.getConexion().getUsuario().getPersona());
                bean.getObjeto().setId(getProyectoRemoto().insertar(bean.getObjeto()));
                if (bean.getObjeto().getListaAgrupadores() != null) {
                    for (Agrupador agrupador : bean.getObjeto().getListaAgrupadores()) {
                        agrupador.setProyecto(new Proyecto(bean.getObjeto().getId()));
                        bean.auditoriaGuardar(agrupador);
                        getAgrupadorRemoto().insertar(agrupador);
                    }
                }
                NotificacionesGP notificaciones = new NotificacionesGP();
                notificaciones.procesarNotificacion(bean.getObjeto(), null, null,
                        GpConfiguracion.TIPO_NOTIFICACION_PROYECTO_ASIGNACION, null); // bean.getConexion().getPersona());
                bean.addMensaje("Se creo un registro de manera exitosa");
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(ProyectoBean bean) {
        try {
            if (bean.getObjeto().getEstado() == Proyecto.ESTADO_FINALIZADO) {
                int tareasPendientes = getTareaRemoto().validarPendientes(bean.getObjeto().getId());
                if (tareasPendientes > 0) {
                    throw new Exception("No puede finalizar este proyecto debido a que aun tiene " + tareasPendientes + " tareas pendientes");
                }
                bean.getObjeto().setAvance(100);
            }
            if (bean.getObjeto().getEstado() == Proyecto.ESTADO_EN_PROCESO && bean.getObjeto().getFechaInicioReal() == null) {
                bean.getObjeto().setFechaInicioReal(new Date());
            }
            /* Se remueve debido a que es necesario modificar su estado para poder asignarle nuevamente tareas
            else {
                if (bean.getObjeto().getAvance() == 100) {
                    throw new Exception("No puede reactivar un proyecto con un avance del 100%");
                }
            }
             */
            bean.auditoriaModificar(bean.getObjeto());
            getProyectoRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
            List<Agrupador> agrupadoresOriginales = bean.getObjeto().getListaAgrupadores();
            List<Agrupador> agrupadoresNuevos = bean.getListaAgrupadores();
            //INSERTAR NUEVOS
            for (Agrupador agrupadorNuevo : agrupadoresNuevos) {
                if (agrupadorNuevo.getIdInsertar() != null && agrupadorNuevo.getIdInsertar() != 0) {
                    //Insertar
                    agrupadorNuevo.setProyecto(new Proyecto(bean.getObjeto().getId()));
                    bean.auditoriaGuardar(agrupadorNuevo);
                    getAgrupadorRemoto().insertar(agrupadorNuevo);
                }
            }
            //BORRAR RETIRADOS
            for (Agrupador agrupadorOriginal : agrupadoresOriginales) {
                boolean borrar = true;
                boolean editar = false;
                for (Agrupador agrupadorNuevo : agrupadoresNuevos) {
                    if (Objects.equals(agrupadorOriginal.getId(), agrupadorNuevo.getId())) {
                        borrar = false;
                        if (agrupadorNuevo.getIdInsertar() != null && agrupadorNuevo.getIdInsertar() == 0) {
                            editar = true;
                        }
                        break;
                    }
                }
                if (borrar) {
                    try {
                        if (getTareaRemoto().validarPendientesPorTarea(agrupadorOriginal.getId()) > 0) {
                            throw new Exception("No se borro la carpeta '" + agrupadorOriginal.getNombre() + "' dado que tiene tareas asignadas");
                        }
                        if (getAgrupadorRemoto().consultarTodos(bean.getObjeto().getId(), null).size() == 1){
                            throw new Exception("No se borro la carpeta '" + agrupadorOriginal.getNombre() + "' dado que es la única en este proyecto");
                        }
                        getAgrupadorRemoto().eliminar(agrupadorOriginal.getId());
                    } catch (Exception e) {
                        bean.addMensaje(e.getMessage());
                    }
                }
                if (editar) {
                    try {
                        if (getAgrupadorRemoto().consultar(agrupadorOriginal.getId()) == null) {
                            throw new Exception("No se edito la carpeta '" + agrupadorOriginal.getNombre() + " dado que esta ya no se encontraba registrada");
                        }
                        getAgrupadorRemoto().actualizar(agrupadorOriginal);
                    } catch (Exception e) {
                        bean.addMensaje(e.getMessage());
                    }
                }
            }
            NotificacionesGP notificaciones = new NotificacionesGP();
            notificaciones.procesarNotificacion(bean.getObjeto(), null, null,
                    GpConfiguracion.TIPO_NOTIFICACION_PROYECTO_GESTION, null);// bean.getConexion().getPersona());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(ProyectoBean bean) {
        try {
            bean.setObjeto(getProyectoRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(ProyectoBean bean) {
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
    public void cargaInial(ProyectoBean bean) {
        try {
//            Usuario objUsuario = bean.getConexion().getUsuario();
            Persona objPersona = null;// bean.getConexion().getUsuario().getPersona();
            Area objArea = null; // bean.getConexion().getArea();
            Area objAreaCargo = null; // bean.getConexion().getAreaCargo();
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
            bean.setListaPersonasFiltro(listaPersonas);
            bean.setHashPersonasFiltro(hashPersonas);
            //--------------------------------------
            //CARGAR AREAS
            //General --> Solo el árera que está a mi cargo
            //ADICIONAL 1 --> Todas las áreas
            HashMap<Integer, Area> hashAreas = new HashMap();
            List<Area> listaAreas = new ArrayList();
            List<Area> listaAreasFiltro = new ArrayList();
            if (bean.isAccionAdicional1()) {//Todas las áreas
                listaAreas = getAreaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
                listaAreasFiltro = listaAreas;
            } else {
                if (objArea != null && objAreaCargo == null) {
                    listaAreas.add(getAreaRemoto().consultar(objArea.getId()));
                }
                if (objAreaCargo != null) {
                    listaAreas.add(getAreaRemoto().consultar(objAreaCargo.getId()));
                    if (objArea != null) {
                        if (objAreaCargo.getId() != objArea.getId()) {
                            listaAreas.add(getAreaRemoto().consultar(objArea.getId()));
                        }
                    }
                }
                //AGREGAR AREAS EN EL FILTRO
                //AREAS --> DONDE ES RESPONSABLE O CREO UN PROYECTO
                List<Area> listaAreaPersonaProyecto = getAreaRemoto().consultarListaPersonaProyecto(bean.getConexion().getEmpresa().getId(), objPersona.getId());
                if (listaAreaPersonaProyecto != null) {
                    for (Area area : listaAreaPersonaProyecto) {
                        if (!isSetArea(listaAreasFiltro, area.getId())) {
                            listaAreasFiltro.add(area);
                        }
                    }
                }
                //AGREGAR AREA PROPIA Y A CARGO
                if (listaAreas != null) {
                    for (Area area : listaAreas) {
                        if (!isSetArea(listaAreasFiltro, area.getId())) {
                            listaAreasFiltro.add(area);
                        }
                    }
                }
            }
            for (Area area : listaAreas) {
                hashAreas.put(area.getId(), area);
            }
            bean.setListaAreasFiltro(listaAreasFiltro);
            bean.setHashAreasFiltro(hashAreas);
            bean.setListaAreas(listaAreas);
            bean.setHashAreas(hashAreas);
            //--------------------------------------
//            //CARGAR PROVEEDORES
//            HashMap<Integer, Proveedor> hashProveedores = new HashMap();
//            List<Proveedor> listaProveedores = getProveedorRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
//            for (Proveedor proveedor : listaProveedores) {
//                hashProveedores.put(proveedor.getId(), proveedor);
//            }
//            bean.setListaProveedores(listaProveedores);
//            bean.setHashProveedores(hashProveedores);
//            //--------------------------------------
//            //CARGAR CONTRATOS
//            HashMap<Integer, Contrato> hashContratos = new HashMap();
//            List<Contrato> listaContratos = getContratoRemoto().consultarTodos(bean.getConexion().getEmpresa().getId());
//            for (Contrato contrato : listaContratos) {
//                hashContratos.put(contrato.getId(), contrato);
//            }
//            bean.setListaContratos(listaContratos);
//            bean.setHashContratos(hashContratos);
        } catch (Exception ex) {
        }
    }

    @Override
    public List<Persona> consultarPersonasPorNombre(int empresaId, Integer areaId, String nombre) {
        List<Persona> listaPersonas;
        try {
            listaPersonas = getPersonaRemoto().consultarLista(empresaId, areaId, null, null, null, nombre, Persona.MODULO_PROYECTOS);
        } catch (Exception ex) {
            listaPersonas = new ArrayList();
        }
        return listaPersonas;
    }

    @Override
    public void consultarPersonasPorArea(ProyectoBean bean, Integer modulo) {
        List<Persona> listaPersonas = new ArrayList();
        HashMap<Integer, Persona> hashPersonas = new HashMap();
        try {
            Integer[] areas = {bean.getObjeto().getArea().getId()};
            listaPersonas = getPersonaRemoto().
                    consultarTodasPorArea(areas, modulo);
            for (Persona persona : listaPersonas) {
                hashPersonas.put(persona.getId(), persona);
            }
            bean.setHashPersonas(hashPersonas);
            bean.setListaPersonas(listaPersonas);
        } catch (Exception ex) {
        }
    }

    @Override
    public void consultarPersonasPorArea(ProyectoBean bean) {
        List<Persona> listaPersonas = new ArrayList();
        HashMap<Integer, Persona> hashPersonas = new HashMap();
        try {
            Integer[] areas = {bean.getObjeto().getArea().getId()};
            listaPersonas = getPersonaRemoto().
                    consultarTodasPorArea(areas);
            for (Persona persona : listaPersonas) {
                hashPersonas.put(persona.getId(), persona);
            }
            bean.setHashPersonas(hashPersonas);
            bean.setListaPersonas(listaPersonas);
        } catch (Exception ex) {
        }
    }

    public boolean isSetArea(final List<Area> list, final int id) {
        return list.stream().filter(o -> o.getId() == id).findFirst().isPresent();
    }

}
