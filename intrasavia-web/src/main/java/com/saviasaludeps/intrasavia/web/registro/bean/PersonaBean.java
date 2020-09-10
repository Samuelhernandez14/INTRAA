/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.registro.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Perfil;
import com.saviasaludeps.intrasavia.dominio.administracion.Rol;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.registro.servicio.PersonaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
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
public class PersonaBean extends Url {

    private PersonaServicioIface personaServicio;
    private Persona objeto;
    private List<Persona> registros;
    private LazyDataModel<Persona> lazyPersona;

    private List<Maestro> listaTiposDocumento;
    private HashMap<Integer, Maestro> hashTiposDocumento;
    private List<Maestro> listaCargos;
    private HashMap<Integer, Maestro> hashCargos;
    private List<Maestro> listaTiposPersona;
    private HashMap<Integer, Maestro> hashTiposPersona;
    private List<Maestro> listaSedes;
    private HashMap<Integer, Maestro> hashSedes;
    private HashMap<Integer, Maestro> hashEstados;
    private List<Maestro> listaEstados;
    private List<Area> listaAreas;
    private HashMap<Integer, Area> hashAreas;
    private List<Usuario> listaUsuarios;
    private HashMap<Integer, Usuario> hashUsuarios;
    private List<Rol> listaRoles;
    private List<Integer> seleccionRoles = new ArrayList();
    private ParamConsulta paramConsultaUsuarios;
    private LazyDataModel<Usuario> lazyUsuario;
    private List<Perfil> perfilesList;
    private List<Rol> rolesList;

    public PersonaBean() {
        this.objeto = new Persona();
        Modulo mod = super.validarModulo(Modulo.ID_PERSONAS);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            lazyPersona = new LazyDataModel<Persona>() {

                private List<Persona> personaes;
                @Override
                public List<Persona> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    personaes = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return personaes;
                }

                @Override
                public Object getRowKey(Persona persona) {
                    return persona.getId();
                }

                @Override
                public Persona getRowData(String personaId) {
                    Integer id = Integer.valueOf(personaId);
                    for (Persona persona : personaes) {
                        if (id.equals(persona.getId())) {
                            return persona;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getPersonaServicio().cargaInial(this);
        listar();
    }

    public Persona getObjeto() {
        return objeto;
    }

    public void setObjeto(Persona objeto) {
        this.objeto = objeto;
    }

    public List<Persona> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Persona> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Persona> getLazyPersona() {
        return lazyPersona;
    }

    public void setLazyPersona(LazyDataModel<Persona> lazyPersona) {
        this.lazyPersona = lazyPersona;
    }

    public List<Maestro> getListaTiposDocumento() {
        return listaTiposDocumento;
    }

    public String getTipoDocumento(int id) {
        try{
            return hashTiposDocumento.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public void setListaTiposDocumento(List<Maestro> listaTiposDocumento) {
        this.listaTiposDocumento = listaTiposDocumento;
    }

    public HashMap<Integer, Maestro> getHashTiposDocumento() {
        return hashTiposDocumento;
    }

    public void setHashTiposDocumento(HashMap<Integer, Maestro> hashTiposDocumento) {
        this.hashTiposDocumento = hashTiposDocumento;
    }

    public List<Maestro> getListaCargos() {
        return listaCargos;
    }
    
    public String getCargo(int id) {
        try{
            return hashCargos.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public void setListaCargos(List<Maestro> listaCargos) {
        this.listaCargos = listaCargos;
    }

    public HashMap<Integer, Maestro> getHashCargos() {
        return hashCargos;
    }

    public void setHashCargos(HashMap<Integer, Maestro> hashCargos) {
        this.hashCargos = hashCargos;
    }

    public List<Maestro> getListaTiposPersona() {
        return listaTiposPersona;
    }
    
    public String getTipoPersona(int id) {
        try{
            return hashTiposPersona.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public void setListaTiposPersona(List<Maestro> listaTiposPersona) {
        this.listaTiposPersona = listaTiposPersona;
    }

    public HashMap<Integer, Maestro> getHashTiposPersona() {
        return hashTiposPersona;
    }

    public void setHashTiposPersona(HashMap<Integer, Maestro> hashTiposPersona) {
        this.hashTiposPersona = hashTiposPersona;
    }

    public List<Maestro> getListaSedes() {
        return listaSedes;
    }
    
    public String getSede(int id) {
        try{
            return hashSedes.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public void setListaSedes(List<Maestro> listaSedes) {
        this.listaSedes = listaSedes;
    }

    public HashMap<Integer, Maestro> getHashSedes() {
        return hashSedes;
    }

    public void setHashSedes(HashMap<Integer, Maestro> hashSedes) {
        this.hashSedes = hashSedes;
    }

    public HashMap<Integer, Maestro> getHashEstados() {
        return hashEstados;
    }

    public void setHashEstados(HashMap<Integer, Maestro> hashEstados) {
        this.hashEstados = hashEstados;
    }

    public List<Maestro> getListaEstados() {
        return listaEstados;
    }
    
    public String getEstado(int id) {
        try{
            return hashEstados.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public void setListaEstados(List<Maestro> listaEstados) {
        this.listaEstados = listaEstados;
    }

    public List<Area> getListaAreas() {
        return listaAreas;
    }

    public void setListaAreas(List<Area> listaAreas) {
        this.listaAreas = listaAreas;
    }

    public HashMap<Integer, Area> getHashAreas() {
        return hashAreas;
    }

    public void setHashAreas(HashMap<Integer, Area> hashAreas) {
        this.hashAreas = hashAreas;
    }

    public List<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    public void setListaUsuarios(List<Usuario> listaUsuarios) {
        this.listaUsuarios = listaUsuarios;
    }

    public HashMap<Integer, Usuario> getHashUsuarios() {
        return hashUsuarios;
    }
    
    public String getUsuario(int id) {
        try{
            return hashUsuarios.get(id).getUsuario();
        }catch(Exception e){
            return "";
        }
    }
    
    public void setHashUsuarios(HashMap<Integer, Usuario> hashUsuarios) {
        this.hashUsuarios = hashUsuarios;
    }

    public List<Rol> getListaRoles() {
        return listaRoles;
    }

    public void setListaRoles(List<Rol> listaRoles) {
        this.listaRoles = listaRoles;
    }
    
//    public void setObjeto(Usuario objeto) {
//        seleccionRoles = new ArrayList();
//        if(objeto != null && objeto.getListaRoles() != null && objeto.getListaRoles().size() > 0){
//            for (UsuarioRol rol : objeto.getListaRoles()) {
//                seleccionRoles.add(rol.getRol().getId());
//            }
//        }
//        this.objeto = objeto;
//    }

    public List<Integer> getSeleccionRoles() {
        return seleccionRoles;
    }

    public void setSeleccionRoles(List<Integer> seleccionRoles) {
        this.seleccionRoles = seleccionRoles;
    }

    public PersonaServicioIface getPersonaServicio() {
        return personaServicio;
    }

    public void setPersonaServicio(PersonaServicioIface personaServicio) {
        this.personaServicio = personaServicio;
    }

    public ParamConsulta getParamConsultaUsuarios() {
        return paramConsultaUsuarios;
    }

    public void setParamConsultaUsuarios(ParamConsulta paramConsultaUsuarios) {
        this.paramConsultaUsuarios = paramConsultaUsuarios;
    }

    public LazyDataModel<Usuario> getLazyUsuario() {
        return lazyUsuario;
    }

    public void setLazyUsuario(LazyDataModel<Usuario> lazyUsuario) {
        this.lazyUsuario = lazyUsuario;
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
    
    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getPersonaServicio().Accion(this);
    }
    
    public void refrescarUsuario() {
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_LISTAR);
        getPersonaServicio().Accion(this);
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getPersonaServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getPersonaServicio().Accion(this);        
        RequestContext.getCurrentInstance().reset("frmCrear");
        RequestContext.getCurrentInstance().update("frmCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getPersonaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getPersonaServicio().Accion(this);
        if (getObjeto().getArea() != null) {
            getObjeto().setArea(getHashAreas().get(getObjeto().getArea().getId()));
        }
        RequestContext.getCurrentInstance().reset("frmEditar");
        RequestContext.getCurrentInstance().update("frmEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getPersonaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getPersonaServicio().Accion(this);
        procesoFinal();
    }
    
    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_VER:
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    crearLog(getObjeto().toString());
                    RequestContext.getCurrentInstance().update("frmPersonas");
                    break;
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_ADICIONAL_1:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_ADICIONAL_2:
                    switch (getDoAccion()) {
                        case Url.ACCION_CREAR:
                        case Url.ACCION_GUARDAR:
                            crearLog(getObjeto().toString());
                    }                    
                    break;
            }
        }
        generarMensajes();        
    }
    
    public void listarUsuarioCrear() {
        super.setAccion(Url.ACCION_ADICIONAL_1);
        super.setDoAccion(Url.ACCION_LISTAR);
        consultarUsuario();
        getPersonaServicio().Accion(this);
        objeto.setUsuarioAsignado(false);
        RequestContext.getCurrentInstance().reset("frmUsuarioCrear");
        RequestContext.getCurrentInstance().update("frmUsuarioCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoUsuarioCrear').show()");
        procesoFinal();
    }
    
    public void listarUsuarioEditar() {
        super.setAccion(Url.ACCION_ADICIONAL_1);
        super.setDoAccion(Url.ACCION_LISTAR);
        consultarUsuario();
        getPersonaServicio().Accion(this);
        objeto.setUsuarioAsignado(false);
        RequestContext.getCurrentInstance().reset("frmUsuarioEditar");
        RequestContext.getCurrentInstance().update("frmUsuarioEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoUsuarioEditar').show()");
        procesoFinal();
    }
    
    public void usuarioAsignado() {
        if (objeto.getUsuario() != null) {
            objeto.setUsuarioAsignado(true);
        } else {
            objeto.setUsuarioAsignado(false);
        }
    }
    
    public void consultarUsuario() {
        this.setParamConsultaUsuarios(new ParamConsulta());
        this.getParamConsultaUsuarios().setEmpresaId(super.getConexion().getEmpresa().getId());

        lazyUsuario = new LazyDataModel<Usuario>() {
            private List<Usuario> usuarios;

            @Override
            public List<Usuario> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                //usamos el mismo getParamConsulta pero validamos si debemos cambiarlo
                getParamConsultaUsuarios().setPrimerRegistro(primerRegistro);
                getParamConsultaUsuarios().setRegistrosPagina(registrosPagina);
                getParamConsultaUsuarios().setOrden(orden);
                getParamConsultaUsuarios().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                getParamConsultaUsuarios().setFiltros(filtros);
                refrescarUsuario();
                usuarios = getListaUsuarios();
                setRowCount(getParamConsultaUsuarios().getCantidadRegistros());
                return usuarios;
            }

            @Override
            public Object getRowKey(Usuario usuario) {
                return usuario.getId();
            }

            @Override
            public Usuario getRowData(String usuarioId) {
                Integer id = Integer.valueOf(usuarioId);
                for (Usuario usuario : usuarios) {
                    if (id.equals(usuario.getId())) {
                        return usuario;
                    }
                }
                return null;
            }
        };
    }
    
    public void onRowSelectCrear(SelectEvent event) {
        Usuario usuario = (Usuario) event.getObject();
        this.getObjeto().setUsuario(usuario);
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_ADICIONAL_1);
        getPersonaServicio().Accion(this);
        if (getErrores().size() >= 1) {
            generarMensajes();
            return;
        }
        this.paramConsultaUsuarios.setFiltros(new HashMap<String, Object>());
        RequestContext.getCurrentInstance().update("frmCrear:pnlUsuario");
        RequestContext.getCurrentInstance().update("frmUsuarioCrear:tablaRegistros");
        RequestContext.getCurrentInstance().execute("PF('dialogoUsuarioCrear').hide();");
    }
    
    public void onRowSelectEditar(SelectEvent event) {
        Usuario usuario = (Usuario) event.getObject();
        this.getObjeto().setUsuario(usuario);
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_ADICIONAL_1);
        getPersonaServicio().Accion(this);
        if (getErrores().size() >= 1) {
            generarMensajes();
            return;
        }
        setParamConsultaUsuarios(new ParamConsulta());
        RequestContext.getCurrentInstance().execute("PF('tablaWidget').clearFilters();");
        RequestContext.getCurrentInstance().execute("PF('dialogoUsuarioEditar').hide();");
        RequestContext.getCurrentInstance().update("frmEditar:pnlUsuario");
    }
    
    public void crearUsuario(){
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_CREAR);
        getPersonaServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmUsuario");
        RequestContext.getCurrentInstance().execute("PF('dialogoUsuarioNuevo').show()");
        procesoFinal();
    }
    
    public void guardarUsuario() {
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_GUARDAR);
        getPersonaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoUsuarioNuevo').hide();");
        }
        procesoFinal();
    }
    
}
