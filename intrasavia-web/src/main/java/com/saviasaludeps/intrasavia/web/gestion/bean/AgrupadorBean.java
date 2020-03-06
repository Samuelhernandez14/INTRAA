/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.gestion.servicio.AgrupadorServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.model.SelectItem;
import javax.faces.model.SelectItemGroup;
import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class AgrupadorBean extends Url {

    private AgrupadorServicioIface agrupadorServicio;
    private Agrupador objeto;
    private List<Agrupador> registros;
    private LazyDataModel<Agrupador> lazyContrato;

    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;
    private List<Proyecto> listaProyectos;
    private HashMap<Integer, Proyecto> hashProyectos;
    private List<Agrupador> listaAgrupadores;
    private HashMap<Integer, Agrupador> hashAgrupadores;
    private List<Agrupador> listaAgrupadoresPadre;
    private List<Agrupador> listaAgrupadoresPadreFiltro;

    public static final int BUSQUEDA_AGRUPACION_FILTRO = 1;
    public static final int BUSQUEDA_AGRUPACION_CREACION = 2;
    
    public int tipoBusquedaAgrupacion;
    
    private  List<SelectItem> categoriasAgrupadores;  
    
    private String seleccion;

    public AgrupadorBean() {
        this.objeto = new Agrupador();
        Modulo mod = super.validarModulo(Modulo.ID_AGRUPAMIENTO);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyContrato = new LazyDataModel<Agrupador>() {

                private List<Agrupador> agrupadores;

                @Override
                public List<Agrupador> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    agrupadores = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return agrupadores;
                }

                @Override
                public Object getRowKey(Agrupador agrupador) {
                    return agrupador.getId();
                }

                @Override
                public Agrupador getRowData(String agrupadorId) {
                    Integer id = Integer.valueOf(agrupadorId);
                    for (Agrupador agrupador : agrupadores) {
                        if (id.equals(agrupador.getId())) {
                            return agrupador;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getAgrupadorServicio().cargaInial(this);
        listar();
    }

    public Agrupador getObjeto() {
        return objeto;
    }

    public void setObjeto(Agrupador objeto) {
        this.objeto = objeto;
    }

    public List<Agrupador> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Agrupador> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Agrupador> getLazyContrato() {
        return lazyContrato;
    }

    public void setLazyContrato(LazyDataModel<Agrupador> lazyContrato) {
        this.lazyContrato = lazyContrato;
    }

    public HashMap<Integer, Agrupador> getHashAgrupadores() {
        return hashAgrupadores;
    }

    public void setHashAgrupadores(HashMap<Integer, Agrupador> hashAgrupadores) {
        this.hashAgrupadores = hashAgrupadores;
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

    public AgrupadorServicioIface getAgrupadorServicio() {
        return agrupadorServicio;
    }

    public void setAgrupadorServicio(AgrupadorServicioIface agrupadorServicio) {
        this.agrupadorServicio = agrupadorServicio;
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

    public List<Agrupador> getListaAgrupadores() {
        if ( listaAgrupadores == null ) {
            listaAgrupadores = new ArrayList<>();
        }
        return listaAgrupadores;
    }

    public void setListaAgrupadores(List<Agrupador> listaAgrupadores) {
        this.listaAgrupadores = listaAgrupadores;
    }

    public List<Agrupador> getListaAgrupadoresPadre() {
        if( listaAgrupadoresPadre == null ){
            listaAgrupadoresPadre = new ArrayList<>();
        }
        return listaAgrupadoresPadre;
    }
    
     public List<Agrupador> getListaAgrupadoresPadreFiltro() {
         if( listaAgrupadoresPadreFiltro == null ){
            listaAgrupadoresPadreFiltro = new ArrayList<>();
        }
        return listaAgrupadoresPadreFiltro;
    }

    public void setListaAgrupadoresPadreFiltro(List<Agrupador> listaAgrupadoresPadreFiltro) {
        this.listaAgrupadoresPadreFiltro = listaAgrupadoresPadreFiltro;
    }
    

    public void setListaAgrupadoresPadre(List<Agrupador> listaAgrupadoresPadre) {
        this.listaAgrupadoresPadre = listaAgrupadoresPadre;
    }

    public int getTipoBusquedaAgrupacion() {
        return tipoBusquedaAgrupacion;
    }

    public void setTipoBusquedaAgrupacion(int tipoBusquedaAgrupacion) {
        this.tipoBusquedaAgrupacion = tipoBusquedaAgrupacion;
    }

    public String getSeleccion() {
        return seleccion;
    }

    public void setSeleccion(String seleccion) {
        this.seleccion = seleccion;
    }
    
    

    public List<SelectItem> getCategoriasAgrupadores() {
        if (categoriasAgrupadores == null) {
            categoriasAgrupadores = new ArrayList<>();
            /*
            SelectItemGroup group1 = new SelectItemGroup("Proyecto");
            SelectItem item  = new SelectItem(1, "Simsa");
            SelectItem item1 = new SelectItem(2, "Simsa1");
            SelectItem item2 = new SelectItem(3, "Simsa2");
            SelectItem item3 = new SelectItem(4, "Simsa3");
            SelectItemGroup group2 = new SelectItemGroup("Proyecto2");
            group1.setSelectItems(new SelectItem[]{item, item1, item2, item3});
            group2.setSelectItems(new SelectItem[]{item, item1, item2, item3});
            categoriasAgrupadores.add(group1);
            categoriasAgrupadores.add(group2);
             */

        }
        return categoriasAgrupadores;
    }

    public void setCategoriasAgrupadores(List<SelectItem> categoriasAgrupadores) {
        this.categoriasAgrupadores = categoriasAgrupadores;
    }
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getAgrupadorServicio().Accion(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        getAgrupadorServicio().Accion(this);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getAgrupadorServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getAgrupadorServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getAgrupadorServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getAgrupadorServicio().Accion(this);
        asignarOrganizadoresPadre();
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }
    
    public void asignarOrganizadoresPadre(){
        boolean asociarOrganizacion = false;
        if ( getObjeto().getProyecto() != null ) {
            getObjeto().setProyecto(getHashProyectos().get(getObjeto().getProyecto().getId()));
            cargarAgrupacionesPadre();
            asociarOrganizacion = true;
        }
        
        if ( !asociarOrganizacion && getObjeto().getAgrupadorPadre() != null) {
            Integer IdProyecto = getObjeto().getAgrupadorPadre().getProyecto().getId();
            getObjeto().setProyecto(getHashProyectos().get(IdProyecto));
            cargarAgrupacionesPadre();
        }
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getAgrupadorServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getAgrupadorServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmAgrupadores");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();
    }
    
    public void cargarAgrupacionesPadre() {
        this.setTipoBusquedaAgrupacion(BUSQUEDA_AGRUPACION_CREACION);
        if (getObjeto().getProyecto() != null) {    
             super.setAccion(ACCION_ADICIONAL_1);
             getAgrupadorServicio().Accion(this);
        }
    }
    
    public void cargarAgrupacionesPadreFiltro() {
        this.setTipoBusquedaAgrupacion(BUSQUEDA_AGRUPACION_FILTRO);
         String proyectoId = (String) getParamConsulta().getFiltros().get("proyecto.id");
        if (proyectoId != null) {    
             super.setAccion(ACCION_ADICIONAL_1);
             getAgrupadorServicio().Accion(this);
        }
    }
    
    public String getTipoProyecto(int id) {
        try{
            return hashProyectos.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }
    
    public String getTipoAgrupador(int id) {
        try{
            return hashAgrupadores.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

}
