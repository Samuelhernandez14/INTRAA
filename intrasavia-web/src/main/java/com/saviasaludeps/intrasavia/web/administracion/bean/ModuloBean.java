/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.administracion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.web.administracion.servicio.ModuloServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.model.TreeNode;
import com.saviasaludeps.intrasavia.web.administracion.servicio.ModuloServicioIface;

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
    }
    
    public void editar(int _id){
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getModuloServicio().Accion(this);
        generarMensajes();
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
    }
    
    public void modificar(){
        super.setAccion(ACCION_MODIFICAR);
        getModuloServicio().Accion(this);
        if(!super.isError()){
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        refrescarVista();
        generarMensajes();
    }
    
    public void refrescarVista() {
        getLista();
        RequestContext.getCurrentInstance().update("frmModulos");
    }    
    
}
