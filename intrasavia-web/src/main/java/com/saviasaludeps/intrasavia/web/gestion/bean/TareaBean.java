/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.gestion.servicio.TareaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.model.SelectItem;
import javax.faces.model.SelectItemGroup;
import org.primefaces.context.RequestContext;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class TareaBean extends Url {


    private TareaServicioIface vendedorServicio;
    private Tarea objeto;
    private List<Tarea> registros;
    private LazyDataModel<Tarea> lazyTarea;

    private List<Proyecto> listaProyectos;
    private HashMap<Integer, Proyecto> hashProyectos;
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;

    private List<Agrupador> listaAgrupadores;
    private HashMap<Integer, Agrupador> hashAgrupadores;
    private List<Agrupador> listaAgrupadoresFiltro;
    private List<Agrupador> listaAgrupadoresHijo;
    private List<Agrupador> listaAgrupadoresFiltroHijo;

    private List<SelectItem> categoriasAgrupadores;
    private Persona persona;
    private String seleccion;

    public String getSeleccion() {
        return seleccion;
    }

    public void setSeleccion(String seleccion) {
        this.seleccion = seleccion;
    }

    public static final int BUSQUEDA_AGRUPACION_FILTRO = 1;
    public static final int BUSQUEDA_AGRUPACION_MODIFICACION = 2;

    private int tipoBusquedaAgrupacion;
    private int tipoBusquedaAgrupacionHijo;    
    private String tipoBusquedaPersona;


    public TareaBean() {
        this.objeto = new Tarea();
        Modulo mod = super.validarModulo(Modulo.ID_TAREAS);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            if (super.isAccionAdicional1()) {
                super.getParamConsulta().setUsuarioId(null);
            } else {
                super.getParamConsulta().setUsuarioId(super.getConexion().getUsuario().getId());
            }
            lazyTarea = new LazyDataModel<Tarea>() {
                private List<Tarea> tareas;

                @Override
                public List<Tarea> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    tareas = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return tareas;
                }

                @Override
                public Object getRowKey(Tarea vendedor) {
                    return vendedor.getId();
                }

                @Override
                public Tarea getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (Tarea vendedor : tareas) {
                        if (id.equals(vendedor.getId())) {
                            return vendedor;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getTareaServicio().cargaInial(this);
        listar();
    }

    public Tarea getObjeto() {
        return objeto;
    }

    public void setObjeto(Tarea objeto) {
        this.objeto = objeto;
    }

    public List<Tarea> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Tarea> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Tarea> getLazyTarea() {
        return lazyTarea;
    }

    public void setLazyTarea(LazyDataModel<Tarea> lazyTarea) {
        this.lazyTarea = lazyTarea;
    }

    public TareaServicioIface getVendedorServicio() {
        return vendedorServicio;
    }

    public void setVendedorServicio(TareaServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public List<Proyecto> getListaProyectos() {
        return listaProyectos;
    }

    public void setListaProyectos(List<Proyecto> listaProyectos) {
        this.listaProyectos = listaProyectos;
    }

    public HashMap<Integer, Proyecto> getHashProyectos() {
        return hashProyectos;
    }

    public void setHashProyectos(HashMap<Integer, Proyecto> hashProyectos) {
        this.hashProyectos = hashProyectos;
    }

    public List<Persona> getListaPersonas() {
        return listaPersonas;
    }

    public void setListaPersonas(List<Persona> listaPersonas) {
        this.listaPersonas = listaPersonas;
    }

    public HashMap<Integer, Persona> getHashPersonas() {
        return hashPersonas;
    }

    public void setHashPersonas(HashMap<Integer, Persona> hashPersonas) {
        this.hashPersonas = hashPersonas;
    }

    public TareaServicioIface getTareaServicio() {
        return vendedorServicio;
    }

    public void setTareaServicio(TareaServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public List<Agrupador> getListaAgrupadoresHijo() {
        if (listaAgrupadoresHijo == null) {
            listaAgrupadoresHijo = new ArrayList<>();
        }
        return listaAgrupadoresHijo;
    }

    public void setListaAgrupadoresHijo(List<Agrupador> listaAgrupadoresHijo) {
        this.listaAgrupadoresHijo = listaAgrupadoresHijo;
    }

    public List<Agrupador> getListaAgrupadores() {
        if (listaAgrupadores == null) {
            listaAgrupadores = new ArrayList<>();
        }
        return listaAgrupadores;
    }

    public void setListaAgrupadores(List<Agrupador> listaAgrupadores) {
        this.listaAgrupadores = listaAgrupadores;
    }

    public List<Agrupador> getListaAgrupadoresFiltroHijo() {
        if (listaAgrupadoresFiltroHijo == null) {
            listaAgrupadoresFiltroHijo = new ArrayList<>();
        }
        return listaAgrupadoresFiltroHijo;
    }

    public void setListaAgrupadoresFiltroHijo(List<Agrupador> listaAgrupadoresFiltroHijo) {
        this.listaAgrupadoresFiltroHijo = listaAgrupadoresFiltroHijo;
    }

    public List<Agrupador> getListaAgrupadoresFiltro() {
        if (listaAgrupadoresFiltro == null) {
            listaAgrupadoresFiltro = new ArrayList<>();
        }
        return listaAgrupadoresFiltro;
    }

    public void setListaAgrupadoresFiltro(List<Agrupador> listaAgrupadoresFiltro) {
        this.listaAgrupadoresFiltro = listaAgrupadoresFiltro;
    }

    public int getTipoBusquedaAgrupacion() {
        return tipoBusquedaAgrupacion;
    }

    public void setTipoBusquedaAgrupacion(int tipoBusquedaAgrupacion) {
        this.tipoBusquedaAgrupacion = tipoBusquedaAgrupacion;
    }

    public int getTipoBusquedaAgrupacionHijo() {
        return tipoBusquedaAgrupacionHijo;
    }

    public void setTipoBusquedaAgrupacionHijo(int tipoBusquedaAgrupacionHijo) {
        this.tipoBusquedaAgrupacionHijo = tipoBusquedaAgrupacionHijo;
    }

    public HashMap<Integer, Agrupador> getHashAgrupadores() {

        return hashAgrupadores;
    }

    public void setHashAgrupadores(HashMap<Integer, Agrupador> hashAgrupadores) {
        this.hashAgrupadores = hashAgrupadores;
    }
    
    public String getTipoBusquedaPersona() {
        return tipoBusquedaPersona;
    }

    public void setTipoBusquedaPersona(String tipoBusquedaPersona) {
        this.tipoBusquedaPersona = tipoBusquedaPersona;
    }

    public List<SelectItem> getCategoriasAgrupadores() {
        if (categoriasAgrupadores == null) {
            categoriasAgrupadores = new ArrayList<>();
            SelectItemGroup group1 = new SelectItemGroup("Proyecto");
            SelectItem item = new SelectItem(1, "Simsa");
            SelectItem item1 = new SelectItem(2, "Simsa1");
            SelectItem item2 = new SelectItem(3, "Simsa2");
            SelectItem item3 = new SelectItem(4, "Simsa3");
            SelectItemGroup group2 = new SelectItemGroup("Proyecto2");
            group1.setSelectItems(new SelectItem[]{item, item1, item2, item3});
            group2.setSelectItems(new SelectItem[]{item, item1, item2, item3});
            categoriasAgrupadores.add(group1);
            categoriasAgrupadores.add(group2);

        }
        return categoriasAgrupadores;
    }

    public void setCategoriasAgrupadores(List<SelectItem> categoriasAgrupadores) {
        this.categoriasAgrupadores = categoriasAgrupadores;
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getTareaServicio().Accion(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        getTareaServicio().Accion(this);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getTareaServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getTareaServicio().Accion(this);
        String proyectoId = (String) getParamConsulta().getFiltros().get("proyecto.id");
        if (proyectoId != null) {
            getObjeto().setProyecto(getHashProyectos().get(Integer.parseInt(proyectoId)));
            cargarAgrupaciones(TareaBean.BUSQUEDA_AGRUPACION_MODIFICACION);
        }
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getTareaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getTareaServicio().Accion(this);
        if (getObjeto().getProyecto() != null) {
            getObjeto().setProyecto(getHashProyectos().get(getObjeto().getProyecto().getId()));
            cargarAgrupaciones(TareaBean.BUSQUEDA_AGRUPACION_MODIFICACION);
        }
        if (getObjeto().getPersona() != null) {
            getObjeto().setPersona(getObjeto().getPersona());
        }
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getTareaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getTareaServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmTareas");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();
    }

    public void cargarAgrupaciones(int tipoBusqueda) {
        this.setTipoBusquedaAgrupacion(tipoBusqueda);
        getTareaServicio().consultarAgrupacionesPorProyecto(this);
        generarMensajes();
    }

    public void cargarAgrupacionesHijo(int tipoBusqueda) {
        this.setTipoBusquedaAgrupacionHijo(tipoBusqueda);
        getTareaServicio().consultarAgrupacionesHijo(this);
        generarMensajes();
    }

    public List<Persona> autoCompletarPersona(String txtInput) {
        this.setTipoBusquedaPersona(txtInput);
        getTareaServicio().consultarPersonasPorNombre(this, txtInput);
        generarMensajes();
        return this.listaPersonas;
    }

}
