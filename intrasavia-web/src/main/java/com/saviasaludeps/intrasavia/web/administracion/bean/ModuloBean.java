/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.administracion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.ModuloVersion;
import com.saviasaludeps.intrasavia.web.administracion.servicio.ModuloServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.model.TreeNode;
import com.saviasaludeps.intrasavia.web.administracion.servicio.ModuloServicioIface;
import java.util.Map;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class ModuloBean extends Url{
    
    public ModuloBean() {
        this.objeto = new Modulo();
        Modulo _mod = super.validarModulo(Modulo.ID_MODULOS);
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        }else{
            super.setModulo(_mod);
        }
    }    
    
    @PostConstruct
    public void init() {
        raizArbol = getLista();
    }
    
    
    private ModuloServicioIface moduloServicio;
    private Modulo objeto;
    private List<Modulo> registros;
    private List<Modulo> filtros;
    private TreeNode raizArbol;
    private Modulo objetoSeleccionado;
    private List<Modulo> modulosPadres;
    private ModuloVersion objetoModVer;
    private LazyDataModel<ModuloVersion> lazyModuloVersion;
    private List<ModuloVersion> listModuloVersion;

    public ModuloServicioIface getModuloServicio() {
         if (moduloServicio == null)moduloServicio = new ModuloServicioImpl();
        return moduloServicio;
    }

    public void setModuloServicio(ModuloServicioIface moduloServicio) {
        this.moduloServicio = moduloServicio;
    }

    public Modulo getObjeto() {
        return objeto;
    }

    public void setObjeto(Modulo objeto) {
        this.objeto = objeto;
    }
    
    public List<Modulo> getRegistros() {
        return registros;
    }
    
    public void setRegistros(List<Modulo> registros) {
        this.registros = registros;
    }

     public List<Modulo> getFiltros() {
        return filtros;
    }
    
    public void setFiltros(List<Modulo> filtros) {
        this.filtros = filtros;
    }

    public TreeNode getRaizArbol() {
        return raizArbol;
    }

    public void setRaizArbol(TreeNode raizArbol) {
        this.raizArbol = raizArbol;
    }

    public Modulo getObjetoSeleccionado() {
        return objetoSeleccionado;
    }

    public void setObjetoSeleccionado(Modulo objetoSeleccionado) {
        this.objetoSeleccionado = objetoSeleccionado;
    }
    
    public TreeNode getLista() {
        super.setAccion(Url.ACCION_LISTAR);
        getModuloServicio().Accion(this);
        return getRaizArbol();
    }

    public List<Modulo> getModulosPadres() {
        return modulosPadres;
    }

    public void setModulosPadres(List<Modulo> modulosPadres) {
        this.modulosPadres = modulosPadres;
    }

    public ModuloVersion getObjetoModVer() {
        return objetoModVer;
    }

    public void setObjetoModVer(ModuloVersion objetoModVer) {
        this.objetoModVer = objetoModVer;
    }

    public LazyDataModel<ModuloVersion> getLazyModuloVersion() {
        return lazyModuloVersion;
    }

    public void setLazyModuloVersion(LazyDataModel<ModuloVersion> lazyModuloVersion) {
        this.lazyModuloVersion = lazyModuloVersion;
    }

    public List<ModuloVersion> getListModuloVersion() {
        return listModuloVersion;
    }

    public void setListModuloVersion(List<ModuloVersion> listModuloVersion) {
        this.listModuloVersion = listModuloVersion;
    }
    
    public void refrescar(){
        refrescarVista();
    }
    
    public void ver(int _id){
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getModuloServicio().Accion(this);
        generarMensajes();
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }
    
    public void editar(int _id){
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getModuloServicio().Accion(this);
        generarMensajes();
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }
    
    public void modificar(){
        super.setAccion(ACCION_MODIFICAR);
        getModuloServicio().Accion(this);
        if(!super.isError()){
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        refrescarVista();
        procesoFinal();
    }
    
    public void refrescarVista() {
        getLista();
        RequestContext.getCurrentInstance().update("frmModulos");
    }

    private void procesoFinal() {
        switch (getAccion()) {
            case Url.ACCION_VER:
            case Url.ACCION_EDITAR:
            case Url.ACCION_MODIFICAR:
            case Url.ACCION_ADICIONAL_1:
                switch (getDoAccion()) {
                    case Url.ACCION_LISTAR:
                        crearLog("Listar de Modulos Versión");
                        break;
                    case Url.ACCION_GUARDAR:
                        crearLog("Guardar Versión",getObjetoModVer().toString());
                        break;
                }                               
                break;
            case Url.ACCION_ADICIONAL_2:
                crearLog(getObjeto().toString());
                break;
        }
        generarMensajes();
    }    
    
    public void crearVersion(int id) {
        setObjeto(new Modulo(id));
        setObjetoModVer(new ModuloVersion());
        lazyModuloVersion = new LazyDataModel<ModuloVersion>() {
            private List<ModuloVersion> moduloVersiones;

            @Override
            public List<ModuloVersion> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                //usamos el mismo getParamConsulta pero validamos si debemos cambiarlo
                filtros.put("id", String.valueOf(getObjeto().getId()));
                getParamConsulta().setPrimerRegistro(primerRegistro);
                getParamConsulta().setRegistrosPagina(registrosPagina);
                getParamConsulta().setOrden(orden);
                getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                getParamConsulta().setFiltros(filtros);
                refrescarModVersion();
                moduloVersiones = getListModuloVersion();
                setRowCount(getParamConsulta().getCantidadRegistros());
                return moduloVersiones;
            }

            @Override
            public Object getRowKey(ModuloVersion moduloVersion) {
                return moduloVersion.getId();
            }

            @Override
            public ModuloVersion getRowData(String moduloVersionId) {
                Integer id = Integer.valueOf(moduloVersionId);
                for (ModuloVersion moduloVersion : moduloVersiones) {
                    if (id.equals(moduloVersion.getId())) {
                        return moduloVersion;
                    }
                }
                return null;
            }
        };
        RequestContext.getCurrentInstance().reset("frmVersion");
        RequestContext.getCurrentInstance().update("frmVersion");
        RequestContext.getCurrentInstance().execute("PF('dialogoVersion').show()");
        procesoFinal();
    }
    
    public void guardarVersion() {
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_GUARDAR);
        getModuloServicio().Accion(this);
        setObjetoModVer(new ModuloVersion());
        RequestContext.getCurrentInstance().reset("frmVersion");
        RequestContext.getCurrentInstance().update("frmVersion");
        procesoFinal();
    }
    
    public void refrescarModVersion() {
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_LISTAR);
        getModuloServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVersion");
    }
}
