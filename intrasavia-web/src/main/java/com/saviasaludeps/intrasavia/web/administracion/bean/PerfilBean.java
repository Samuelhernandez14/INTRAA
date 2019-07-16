/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.administracion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Perfil;
import com.saviasaludeps.intrasavia.dominio.administracion.Permiso;
import com.saviasaludeps.intrasavia.web.administracion.servicio.PerfilServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.event.RowEditEvent;
import com.saviasaludeps.intrasavia.web.administracion.servicio.PerfilServicioIface;
import java.util.Map;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class PerfilBean extends Url {

    private PerfilServicioIface perfilServicio;
    private Perfil objeto;
    private List<Perfil> registros;
    private LazyDataModel<Perfil> lazyPerfil;
    
    private List<Permiso> permisos;
    private Permiso objetoPermiso;

    public PerfilBean() {
        this.objeto = new Perfil();
        this.objetoPermiso = new Permiso();
        Modulo _mod = super.validarModulo(Modulo.ID_PERFILES);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        }else{
            super.setModulo(_mod);
            lazyPerfil = new LazyDataModel<Perfil>() {

                private List<Perfil> lista;
                @Override
                public List<Perfil> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    lista = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return lista;
                }

                @Override
                public Object getRowKey(Perfil objeto) {
                    return objeto.getId();
                }

                @Override
                public Perfil getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (Perfil objeto : lista) {
                        if (id.equals(objeto.getId())) {
                            return objeto;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        listar();
    }

    public PerfilServicioIface getPerfilServicio() {
        if (perfilServicio == null) {
            perfilServicio = new PerfilServicioImpl();
        }
        return perfilServicio;
    }

    public void setPerfilServicio(PerfilServicioIface perfilServicio) {
        this.perfilServicio = perfilServicio;
    }

    public Perfil getObjeto() {
        return objeto;
    }

    public void setObjeto(Perfil objeto) {
        this.objeto = objeto;
    }

    public Permiso getObjetoPermiso() {
        return objetoPermiso;
    }

    public void setObjetoPermiso(Permiso objetoPermiso) {
        this.objetoPermiso = objetoPermiso;
    }

    public List<Perfil> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Perfil> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Perfil> getLazyPerfil() {
        return lazyPerfil;
    }

    public void setLazyPerfil(LazyDataModel<Perfil> lazyPerfil) {
        this.lazyPerfil = lazyPerfil;
    }

    public List<Permiso> getPermisos() {
        return permisos;
    }

    public void setPermisos(List<Permiso> permisos) {
        this.permisos = permisos;
    }
    
    public void listar(){
        super.setAccion(ACCION_LISTAR);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getPerfilServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getPerfilServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getPerfilServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getPerfilServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getPerfilServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getPerfilServicio().Accion(this);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getPerfilServicio().Accion(this);
    }

    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                case Url.ACCION_LISTAR:
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    crearLog(getObjeto().toString());
                    RequestContext.getCurrentInstance().update("frmPerfiles");
                    break;
                case Url.ACCION_ADICIONAL_1:
                    if(getDoAccion()==ACCION_MODIFICAR){
                        crearLog("Asignar Permisos", getObjetoPermiso().toString());
                    }
                    break;
            }
            refrescar();
        }
        generarMensajes();
    }
    
    public void editarPermisos(Perfil obj) {
        setObjeto(obj);
        getPerfilServicio().consultarListaPermisos(this);
        RequestContext.getCurrentInstance().update("frmEditarPermisos:panelEditarPermisos");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditarPermisos').show()");
        procesoFinal();
    }
    
    public void modificarPermiso(RowEditEvent event) {
        setObjetoPermiso((Permiso) event.getObject());
        super.setAccion(ACCION_ADICIONAL_1);
        getPerfilServicio().Accion(this);
        generarMensajes();
    }
     

}
