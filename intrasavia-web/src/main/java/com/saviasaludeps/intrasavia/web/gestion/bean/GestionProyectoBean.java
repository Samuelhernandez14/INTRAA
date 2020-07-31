/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.web.gestion.servicio.GestionProyectoServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.model.timeline.TimelineEvent;
import org.primefaces.model.timeline.TimelineModel;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class GestionProyectoBean extends Url {

//    private GestionProyectoServicioIface gestionProyectoServicio;
//    private Proyecto objeto;
//    private List<Proyecto> registros;
////    private LazyDataModel<Proyecto> lazyProyecto;
//
//    private TimelineModel modelo;
//    private Date fechaInicio;
//    private Date fechaFin;
//    private boolean editable;
//
//    private List<Contrato> listaContratos;
//    private HashMap<Integer, Contrato> hashContratos;
//    private List<Area> listaAreas;
//    private HashMap<Integer, Area> hashAreas;
//    private List<Proveedor> listaProveedores;
//    private HashMap<Integer, Proveedor> hashProveedores;
//    private List<Persona> listaPersonas;
//    private HashMap<Integer, Persona> hashPersonas;
//
//    public GestionProyectoBean() {
//        this.objeto = new Proyecto();
//        Modulo mod = super.validarModulo(Modulo.ID_GESTION_PROYECTOS);
//        if (mod == null) {
//            super.redireccionar("/intrasavia/home.faces");
//        } else {
//            super.setModulo(mod);
//            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
////            lazyProyecto = new LazyDataModel<Proyecto>() {
////
////                private List<Proyecto> proyectos;
////
////                @Override
////                public List<Proyecto> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
////                    getParamConsulta().setPrimerRegistro(primerRegistro);
////                    getParamConsulta().setRegistrosPagina(registrosPagina);
////                    getParamConsulta().setOrden(orden);
////                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
////                    getParamConsulta().setFiltros(filtros);
////                    refrescar();
////                    proyectos = getRegistros();
////                    setRowCount(getParamConsulta().getCantidadRegistros());
////                    return proyectos;
////                }
////
////                @Override
////                public Object getRowKey(Proyecto vendedor) {
////                    return vendedor.getId();
////                }
////
////                @Override
////                public Proyecto getRowData(String vendedorId) {
////                    Integer id = Integer.valueOf(vendedorId);
////                    for (Proyecto vendedor : proyectos) {
////                        if (id.equals(vendedor.getId())) {
////                            return vendedor;
////                        }
////                    }
////                    return null;
////                }
////
////            };
//        }
//    }
//
//    @PostConstruct
//    public void postConstruct() {
//        if (super.isAccionAdicional1()) {
//            Persona persona = new Persona();
//            if (persona == null) {
//                super.getParamConsulta().setAreaId(0);
//            } else {
//                super.getParamConsulta().setAreaId(persona.getArea().getId());
//            }
//        } else {
//            super.getParamConsulta().setAreaId(null);
//        }
//        getGestionProyectoServicio().cargaInial(this);
//        refrescar();
//        construccionProyectos();
//    }
//
//    public Proyecto getObjeto() {
//        return objeto;
//    }
//
//    public void setObjeto(Proyecto objeto) {
//        this.objeto = objeto;
//    }
//
//    public List<Proyecto> getRegistros() {
//        return registros;
//    }
//
//    public void setRegistros(List<Proyecto> registros) {
//        this.registros = registros;
//    }
//
////    public LazyDataModel<Proyecto> getLazyProyecto() {
////        return lazyProyecto;
////    }
////
////    public void setLazyProyecto(LazyDataModel<Proyecto> lazyProyecto) {
////        this.lazyProyecto = lazyProyecto;
////    }
//    public TimelineModel getModelo() {
//        return modelo;
//    }
//
//    public void setModelo(TimelineModel modelo) {
//        this.modelo = modelo;
//    }
//
//    public Date getFechaInicio() {
//        return fechaInicio;
//    }
//
//    public void setFechaInicio(Date fechaInicio) {
//        this.fechaInicio = fechaInicio;
//    }
//
//    public Date getFechaFin() {
//        return fechaFin;
//    }
//
//    public void setFechaFin(Date fechaFin) {
//        this.fechaFin = fechaFin;
//    }
//
//    public boolean isEditable() {
//        return editable;
//    }
//
//    public void setEditable(boolean editable) {
//        this.editable = editable;
//    }
//
//    public List<Contrato> getListaContratos() {
//        return listaContratos;
//    }
//
//    public void setListaContratos(List<Contrato> listaContratos) {
//        this.listaContratos = listaContratos;
//    }
//
//    public HashMap<Integer, Contrato> getHashContratos() {
//        return hashContratos;
//    }
//
//    public void setHashContratos(HashMap<Integer, Contrato> hashContratos) {
//        this.hashContratos = hashContratos;
//    }
//
//    public List<Area> getListaAreas() {
//        return listaAreas;
//    }
//
//    public void setListaAreas(List<Area> listaAreas) {
//        this.listaAreas = listaAreas;
//    }
//
//    public HashMap<Integer, Area> getHashAreas() {
//        return hashAreas;
//    }
//
//    public void setHashAreas(HashMap<Integer, Area> hashAreas) {
//        this.hashAreas = hashAreas;
//    }
//
//    public List<Proveedor> getListaProveedores() {
//        return listaProveedores;
//    }
//
//    public void setListaProveedores(List<Proveedor> listaProveedores) {
//        this.listaProveedores = listaProveedores;
//    }
//
//    public HashMap<Integer, Proveedor> getHashProveedores() {
//        return hashProveedores;
//    }
//
//    public void setHashProveedores(HashMap<Integer, Proveedor> hashProveedores) {
//        this.hashProveedores = hashProveedores;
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
//    public GestionProyectoServicioIface getGestionProyectoServicio() {
//        return gestionProyectoServicio;
//    }
//
//    public void setGestionProyectoServicio(GestionProyectoServicioIface gestionProyectoServicio) {
//        this.gestionProyectoServicio = gestionProyectoServicio;
//    }
//
//    public void refrescar() {
//        super.setAccion(Url.ACCION_LISTAR);
//        getGestionProyectoServicio().Accion(this);
//    }
//
//    public void ver(int _id) {
//        getObjeto().setId(_id);
//        super.setAccion(ACCION_VER);
//        getGestionProyectoServicio().Accion(this);
//        RequestContext.getCurrentInstance().update("frmVer:panelVer");
//        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
//        procesoFinal();
//    }
//
//    public void crear() {
//        super.setAccion(ACCION_CREAR);
//        getGestionProyectoServicio().Accion(this);
//        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
//        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
//        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
//        procesoFinal();
//    }
//
//    public void guardar() {
//        super.setAccion(ACCION_GUARDAR);
//        getGestionProyectoServicio().Accion(this);
//        if (!super.isError()) {
//            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
//        }
//        procesoFinal();
//    }
//
//    public void editar(int _id) {
//        getObjeto().setId(_id);
//        super.setAccion(ACCION_EDITAR);
//        getGestionProyectoServicio().Accion(this);
//        if (getObjeto().getProveedor() != null) {
//            getObjeto().setProveedor(getHashProveedores().get(getObjeto().getProveedor().getId()));
//        }
//        if (getObjeto().getArea() != null) {
//            getObjeto().setArea(getHashAreas().get(getObjeto().getArea().getId()));
//        }
//        if (getObjeto().getPersona() != null) {
//            getObjeto().setPersona(getHashPersonas().get(getObjeto().getPersona().getId()));
//        }
//        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
//        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
//        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
//        procesoFinal();
//    }
//
//    public void modificar() {
//        super.setAccion(ACCION_MODIFICAR);
//        getGestionProyectoServicio().Accion(this);
//        if (!super.isError()) {
//            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
//        }
//        procesoFinal();
//    }
//
//    public void borrar(int _id) {
//        getObjeto().setId(_id);
//        super.setAccion(ACCION_BORRAR);
//        getGestionProyectoServicio().Accion(this);
//        procesoFinal();
//    }
//
//    private void procesoFinal() {
//        if (!super.isError()) {
//            crearLog(getObjeto().toString());
//            switch (getAccion()) {
//                case Url.ACCION_GUARDAR:
//                case Url.ACCION_MODIFICAR:
//                case Url.ACCION_BORRAR:
//                    RequestContext.getCurrentInstance().update("frmProyectos");
//                    break;
//                case Url.ACCION_LISTAR:
//                    break;
//            }
//
//        }
//        generarMensajes();
//    }
//
//    private void construccionProyectos() {
//        editable = false;
//        Calendar fActual = Calendar.getInstance();
//        fActual.set(Calendar.HOUR, 0);
//        fActual.set(Calendar.MINUTE, 0);
//        fActual.set(Calendar.SECOND, 0);
//        fActual.set(Calendar.MILLISECOND, 0);
//        Calendar fechaInicioModelo = null;
//        Calendar fechaFinalModelo = null;
////        Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
//        modelo = new TimelineModel();
//        for (Proyecto proyecto : getRegistros()) {
//            String nombre = proyecto.getNombre() + " (" + proyecto.getAvance() + "%)";
//            Calendar fInicio = Calendar.getInstance();
//            fInicio.setTime(proyecto.getFechaInicio());
//            Calendar fFin = Calendar.getInstance();
//            fFin.setTime((proyecto.getFechaFin() == null) ? proyecto.getFechaInicio() : proyecto.getFechaFin());
//            String texto;
//            String estilo;
//            if (fInicio.after(fActual)) {//Antes del inicio por fecha
//                texto = "Por Iniciar";
//                estilo = "poriniciar";
//            } else if (fFin.before(fActual)) {//Ya terminado por fecha
//                if (proyecto.getAvance() < 100) {//Atrasado
//                    texto = "Atrasado";
//                    estilo = "atrasado";
//                } else {//Al día
//                    texto = "Finalizado";
//                    estilo = "finalizado";
//                }
//            } else {// El tiempo dentro del proyecto
//                int tiempoTotal = (int) (fFin.getTime().getTime() - fInicio.getTime().getTime());
//                int tiempoActual = (int) (fActual.getTime().getTime() - fInicio.getTime().getTime());
//                if (tiempoTotal < tiempoActual) {//Atrasado
//                    texto = "Atrasado";
//                    estilo = "atrasado";
//                } else {//Al día
//                    texto = "Al Día";
//                    estilo = "aldia";
//                }
//            }
//            boolean proyectoEditable = false;
//            TimelineEvent event = new TimelineEvent(texto, fInicio.getTime(), fFin.getTime(), proyectoEditable, nombre, estilo);
//            modelo.add(event);
//            //Definición de fecha inicial y final del modelo
//            if (fechaInicioModelo == null || fechaInicioModelo.after(fInicio)) {
//                fechaInicioModelo = (Calendar) fInicio.clone();
//            }
//            if (fechaFinalModelo == null || fechaFinalModelo.before(fFin)) {
//                fechaFinalModelo = (Calendar) fFin.clone();
//            }
//        }
//        fechaInicio = (fechaInicioModelo == null) ? fActual.getTime() : fechaInicioModelo.getTime();
//        fechaFin = (fechaFinalModelo == null) ? fActual.getTime() : fechaFinalModelo.getTime();
//    }
//
//    private void construccion() {
//        // set initial start / end dates for the axis of the timeline  
//        Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
//        Date date = new Date();
////        cal.setTimeInMillis(date.getTime() - 4 * 60 * 60 * 1000);  
////        fechaInicio = cal.getTime();
////        cal.setTimeInMillis(date.getTime() + 8 * 60 * 60 * 1000);  
//        fechaFin = cal.getTime();
//        cal.add(Calendar.DAY_OF_MONTH, -20);
//        fechaInicio = cal.getTime();
//        // groups  
//        String[] names = new String[]{"User 1", "User 2", "User 3", "User 4", "User 5", "User 6"};
//        // create timeline model
//        modelo = new TimelineModel();
//        for (String name : names) {
//            date = new Date();
//            Date end = new Date(date.getTime() - 12 * 60 * 60 * 1000);
//            for (int i = 0; i < 5; i++) {
//                Date start = new Date(end.getTime() + Math.round(Math.random() * 5) * 60 * 60 * 1000);
//                end = new Date(start.getTime() + Math.round(4 + Math.random() * 5) * 60 * 60 * 1000);
//                long r = Math.round(Math.random() * 2);
//                String availability = (r == 0 ? "Unavailable" : (r == 1 ? "Available" : "Maybe"));
//                // create an event with content, start / end dates, editable flag, group name and custom style class
//                TimelineEvent event = new TimelineEvent(availability, start, end, true, name, availability.toLowerCase());
//                modelo.add(event);
//            }
//        }
//    }

}
