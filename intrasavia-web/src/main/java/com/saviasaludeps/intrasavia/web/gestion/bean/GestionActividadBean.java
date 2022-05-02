/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.web.utilidades.Url;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class GestionActividadBean extends Url {

//    private GestionActividadServicioIface vendedorServicio;
//    private Tarea tarea;
//    private Actividad actividad;
//    private List<Tarea> tareas;
//    private LazyDataModel<Tarea> lazyTarea;
//
//    private List<Proyecto> listaProyectos;
//    private HashMap<Integer, Proyecto> hashProyectos;
//    private List<Persona> listaPersonas;
//    private HashMap<Integer, Persona> hashPersonas;
//
//    public GestionActividadBean() {
//        this.tarea = new Tarea();
//        Modulo mod = super.validarModulo(Modulo.ID_GESTION_ACTIVIDADES);
//        if (mod == null) {
//            super.redireccionar("/intrasavia/home.faces");
//        } else {
//            super.setModulo(mod);
//            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
//            if (super.isAccionAdicional1()) {
//                super.getParamConsulta().setUsuarioId(null);
//            } else {
//                super.getParamConsulta().setUsuarioId(super.getConexion().getUsuario().getId());
//            }
//            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
//            lazyTarea = new LazyDataModel<Tarea>() {
//
//                @Override
//                public List<Tarea> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
//                    getParamConsulta().setPrimerRegistro(primerRegistro);
//                    getParamConsulta().setRegistrosPagina(registrosPagina);
//                    getParamConsulta().setOrden(orden);
//                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
//                    getParamConsulta().setFiltros(filtros);
//                    refrescar();
//                    tareas = getTareas();
//                    setRowCount(getParamConsulta().getCantidadRegistros());
//                    return tareas;
//                }
//
//                @Override
//                public Object getRowKey(Tarea tarea) {
//                    return tarea.getId();
//                }
//
//                @Override
//                public Tarea getRowData(String tareaId) {
//                    Integer id = Integer.valueOf(tareaId);
//                    for (Tarea tarea : tareas) {
//                        if (id.equals(tarea.getId())) {
//                            return tarea;
//                        }
//                    }
//                    return null;
//                }
//
//            };
//        }
//    }
//
//    @PostConstruct
//    public void postConstruct() {
//        getGestionActividadServicio().cargaInial(this);
//        listar();
//    }
//
//    public Tarea getTarea() {
//        return tarea;
//    }
//
//    public void setTarea(Tarea tarea) {
//        this.tarea = tarea;
//    }
//
//    public List<Tarea> getTareas() {
//        return tareas;
//    }
//
//    public void setTareas(List<Tarea> tareas) {
//        this.tareas = tareas;
//    }
//
//    public LazyDataModel<Tarea> getLazyTarea() {
//        return lazyTarea;
//    }
//
//    public void setLazyTarea(LazyDataModel<Tarea> lazyTarea) {
//        this.lazyTarea = lazyTarea;
//    }
//
//    public GestionActividadServicioIface getVendedorServicio() {
//        return vendedorServicio;
//    }
//
//    public void setVendedorServicio(GestionActividadServicioIface vendedorServicio) {
//        this.vendedorServicio = vendedorServicio;
//    }
//
//    public List<Proyecto> getListaProyectos() {
//        return listaProyectos;
//    }
//
//    public void setListaProyectos(List<Proyecto> listaProyectos) {
//        this.listaProyectos = listaProyectos;
//    }
//
//    public HashMap<Integer, Proyecto> getHashProyectos() {
//        return hashProyectos;
//    }
//
//    public void setHashProyectos(HashMap<Integer, Proyecto> hashProyectos) {
//        this.hashProyectos = hashProyectos;
//    }
//
//    public List<Persona> getListaPersonas() {
//        return listaPersonas;
//    }
//
//    public void setListaPersonas(List<Persona> listaPersonas) {
//        this.listaPersonas = listaPersonas;
//    }
//
//    public HashMap<Integer, Persona> getHashPersonas() {
//        return hashPersonas;
//    }
//
//    public void setHashPersonas(HashMap<Integer, Persona> hashPersonas) {
//        this.hashPersonas = hashPersonas;
//    }
//
//    public GestionActividadServicioIface getGestionActividadServicio() {
//        return vendedorServicio;
//    }
//
//    public void setGestionActividadServicio(GestionActividadServicioIface vendedorServicio) {
//        this.vendedorServicio = vendedorServicio;
//    }
//
//    public void refrescar() {
//        super.setAccion(Url.ACCION_LISTAR);
//        getGestionActividadServicio().Accion(this);
//    }
//
//    public void listar() {
//        super.setAccion(Url.ACCION_LISTAR);
//        getGestionActividadServicio().Accion(this);
//        procesoFinal();
//    }
//
//    public void ver(int _id) {
//        getTarea().setId(_id);
//        super.setAccion(ACCION_VER);
//        getGestionActividadServicio().Accion(this);
//        PrimeFaces.current().ajax().update("frmVer:panelVer");
//        PrimeFaces.current().executeScript("PF('dialogoVer').show()");
//        procesoFinal();
//    }
//
//    public void crear() {
//        super.setAccion(ACCION_CREAR);
//        getGestionActividadServicio().Accion(this);
//        String proyectoId = (String) getParamConsulta().getFiltros().get("proyecto.id");
//        if (proyectoId != null) {
//            getTarea().setProyecto(getHashProyectos().get(Integer.parseInt(proyectoId)));
//        }
//        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
//        PrimeFaces.current().ajax().update("frmCrear:panelCrear");
//        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
//        procesoFinal();
//    }
//
//    public void guardar() {
//        super.setAccion(ACCION_GUARDAR);
//        getGestionActividadServicio().Accion(this);
//        if (!super.isError()) {
//            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
//        }
//        procesoFinal();
//    }
//
//    public void editar(int _id) {
//        getTarea().setId(_id);
//        super.setAccion(ACCION_EDITAR);
//        getGestionActividadServicio().Accion(this);
//        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
//        PrimeFaces.current().ajax().update("frmEditar:panelEditar");
//        PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
//        procesoFinal();
//    }
//
//    public void modificar() {
//        super.setAccion(ACCION_MODIFICAR);
//        getGestionActividadServicio().Accion(this);
//        if (!super.isError()) {
//            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
//        }
//        procesoFinal();
//    }
//
//    public void borrar(int _id) {
//        getTarea().setId(_id);
//        super.setAccion(ACCION_BORRAR);
//        getGestionActividadServicio().Accion(this);
//        procesoFinal();
//    }
//
//    private void procesoFinal() {
//        if (!super.isError()) {
//            crearLog(getTarea().toString());
//            switch (getAccion()) {
//                case Url.ACCION_GUARDAR:
//                case Url.ACCION_MODIFICAR:
//                case Url.ACCION_BORRAR:
//                    PrimeFaces.current().ajax().update("frmGestionActividades");
//                    break;
//                case Url.ACCION_LISTAR:
//                    break;
//            }
//
//        }
//        generarMensajes();
//    }

}
