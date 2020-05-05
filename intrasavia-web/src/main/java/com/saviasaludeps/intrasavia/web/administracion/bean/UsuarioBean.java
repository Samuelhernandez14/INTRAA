/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.administracion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Perfil;
import com.saviasaludeps.intrasavia.dominio.administracion.Rol;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.administracion.UsuarioRol;
import com.saviasaludeps.intrasavia.web.administracion.servicio.UsuarioServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import com.saviasaludeps.intrasavia.web.administracion.servicio.UsuarioServicioIface;
import java.util.ArrayList;
import java.util.Map;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic SaviaSalud EPS
 */
@ManagedBean
@ViewScoped
public class UsuarioBean extends Url{    
    
    private UsuarioServicioIface usuarioServicio;
    private Usuario objeto;
    private List<Usuario> registros;
    private LazyDataModel<Usuario> lazyUsuario;
    
    private List<Rol> listaRoles;
    private List<Integer> seleccionRoles = new ArrayList();
    
    
    private List<Perfil> perfilesList;
    private List<Rol> rolesList;
    private List<Maestro> maestros;

    public UsuarioBean() {
        this.objeto = new Usuario();
        Modulo _mod = super.validarModulo(Modulo.ID_USUARIOS);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        }else{
            super.setModulo(_mod);
            lazyUsuario = new LazyDataModel<Usuario>() {

                private List<Usuario> lista;
                @Override
                public List<Usuario> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(Usuario objeto) {
                    return objeto.getId();
                }

                @Override
                public Usuario getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (Usuario objeto : lista) {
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
        getUsuarioServicio().cargasInicial(this);
        listar();
    }

    public UsuarioServicioIface getUsuarioServicio() {
        if(usuarioServicio==null)usuarioServicio = new UsuarioServicioImpl();
        return usuarioServicio;
    }
    public void setUsuarioServicio(UsuarioServicioIface usuarioServicio) {
        this.usuarioServicio = usuarioServicio;
    }

    public Usuario getObjeto() {
        return objeto;
    }

    public void setObjeto(Usuario objeto) {
        seleccionRoles = new ArrayList();
        if(objeto != null && objeto.getListaRoles() != null && objeto.getListaRoles().size() > 0){
            for (UsuarioRol rol : objeto.getListaRoles()) {
                seleccionRoles.add(rol.getRol().getId());
            }
        }
        this.objeto = objeto;
    }

    public List<Usuario> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Usuario> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Usuario> getLazyUsuario() {
        return lazyUsuario;
    }

    public void setLazyUsuario(LazyDataModel<Usuario> lazyUsuario) {
        this.lazyUsuario = lazyUsuario;
    }

    public List<Rol> getListaRoles() {
        return listaRoles;
    }

    public void setListaRoles(List<Rol> listaRoles) {
        this.listaRoles = listaRoles;
    }

    public List<Integer> getSeleccionRoles() {
        return seleccionRoles;
    }

    public void setSeleccionRoles(List<Integer> seleccionRoles) {
        this.seleccionRoles = seleccionRoles;
    }

    public List<Perfil> getPerfilesList() {
        return perfilesList;
    }

    public void setPerfilesList(List<Perfil> perfilesList) {
        this.perfilesList = perfilesList;
    }

    public List<Rol> getRolesList() {
        return rolesList;
    }

    public void setRolesList(List<Rol> rolesList) {
        this.rolesList = rolesList;
    }

    public List<Maestro> getMaestros() {
        return maestros;
    }
    public void setMaestros(List<Maestro> maestros) {
        this.maestros = maestros;
    }
    
    public void listar(){
        super.setAccion(ACCION_LISTAR);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getUsuarioServicio().Accion(this);
    }
    
    public void ver(int _id){
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getUsuarioServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }
    
    public void crear(){
        super.setAccion(ACCION_CREAR);
        getUsuarioServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }
    
    public void guardar(){
        super.setAccion(ACCION_GUARDAR);
        getUsuarioServicio().Accion(this);
        if(!super.isError()){
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }
    
    public void editar(int _id){
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getUsuarioServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }
    
    public void modificar(){
        super.setAccion(ACCION_MODIFICAR);
        getUsuarioServicio().Accion(this);
        if(!super.isError()){
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }
    
    public void borrar(int _id){
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getUsuarioServicio().Accion(this);
        procesoFinal();
    }
    
    public void restaurarContrasena(int _id){
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_1);
        getUsuarioServicio().Accion(this);
        crearLog("Restauración de Contraseña", getObjeto().toString());
        procesoFinal();
    }
    
    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    break;
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    RequestContext.getCurrentInstance().update("frmUsuarios");
                    break;
                case Url.ACCION_ADICIONAL_1:
                    crearLog("Restauración de Contraseña", getObjeto().toString());
                    break;
            }
        }
        generarMensajes();        
    }
}
