/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.registro.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Perfil;
import com.saviasaludeps.intrasavia.dominio.administracion.Rol;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.registro.servicio.PersonaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.PrimeFaces;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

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

    private List<GnMaestro> listaTiposDocumento;
    private HashMap<Integer, GnMaestro> hashTiposDocumento;
    private List<GnMaestro> listaCargos;
    private HashMap<Integer, GnMaestro> hashCargos;
    private List<GnMaestro> listaTiposPersona;
    private HashMap<Integer, GnMaestro> hashTiposPersona;
    private List<GnMaestro> listaSedes;
    private HashMap<Integer, GnMaestro> hashSedes;
    private HashMap<Integer, GnMaestro> hashEstados;
    private List<GnMaestro> listaEstados;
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
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<Persona> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    personaes = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return personaes;
                }

                @Override
                public String getRowKey(Persona persona) {
                    return persona.getId().toString();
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
            lazyUsuario = new LazyDataModel<Usuario>() {

                private List<Usuario> usuarios;
                
                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsultaUsuarios().getCantidadRegistros();
                }

                @Override
                public List<Usuario> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    //usamos el mismo getParamConsulta pero validamos si debemos cambiarlo
                    getParamConsultaUsuarios().setPrimerRegistro(primerRegistro);
                    getParamConsultaUsuarios().setRegistrosPagina(registrosPagina);
                    getParamConsultaUsuarios().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsultaUsuarios().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescarUsuario();
                    usuarios = getListaUsuarios();
                    setRowCount(getParamConsultaUsuarios().getCantidadRegistros());
                    return usuarios;
                }

                @Override
                public String getRowKey(Usuario usuario) {
                    return usuario.getId().toString();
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

    public List<GnMaestro> getListaTiposDocumento() {
        return listaTiposDocumento;
    }

    public String getTipoDocumento(int id) {
        try {
            return hashTiposDocumento.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public void setListaTiposDocumento(List<GnMaestro> listaTiposDocumento) {
        this.listaTiposDocumento = listaTiposDocumento;
    }

    public HashMap<Integer, GnMaestro> getHashTiposDocumento() {
        return hashTiposDocumento;
    }

    public void setHashTiposDocumento(HashMap<Integer, GnMaestro> hashTiposDocumento) {
        this.hashTiposDocumento = hashTiposDocumento;
    }

    public List<GnMaestro> getListaCargos() {
        return listaCargos;
    }

    public String getCargo(int id) {
        try {
            return hashCargos.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public void setListaCargos(List<GnMaestro> listaCargos) {
        this.listaCargos = listaCargos;
    }

    public HashMap<Integer, GnMaestro> getHashCargos() {
        return hashCargos;
    }

    public void setHashCargos(HashMap<Integer, GnMaestro> hashCargos) {
        this.hashCargos = hashCargos;
    }

    public List<GnMaestro> getListaTiposPersona() {
        return listaTiposPersona;
    }

    public String getTipoPersona(int id) {
        try {
            return hashTiposPersona.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public void setListaTiposPersona(List<GnMaestro> listaTiposPersona) {
        this.listaTiposPersona = listaTiposPersona;
    }

    public HashMap<Integer, GnMaestro> getHashTiposPersona() {
        return hashTiposPersona;
    }

    public void setHashTiposPersona(HashMap<Integer, GnMaestro> hashTiposPersona) {
        this.hashTiposPersona = hashTiposPersona;
    }

    public List<GnMaestro> getListaSedes() {
        return listaSedes;
    }

    public String getSede(int id) {
        try {
            return hashSedes.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public void setListaSedes(List<GnMaestro> listaSedes) {
        this.listaSedes = listaSedes;
    }

    public HashMap<Integer, GnMaestro> getHashSedes() {
        return hashSedes;
    }

    public void setHashSedes(HashMap<Integer, GnMaestro> hashSedes) {
        this.hashSedes = hashSedes;
    }

    public HashMap<Integer, GnMaestro> getHashEstados() {
        return hashEstados;
    }

    public void setHashEstados(HashMap<Integer, GnMaestro> hashEstados) {
        this.hashEstados = hashEstados;
    }

    public List<GnMaestro> getListaEstados() {
        return listaEstados;
    }

    public String getEstado(int id) {
        try {
            return hashEstados.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public void setListaEstados(List<GnMaestro> listaEstados) {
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
        try {
            return hashUsuarios.get(id).getUsuario();
        } catch (Exception e) {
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
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getPersonaServicio().Accion(this);
        procesoFinal();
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
        PrimeFaces.current().ajax().update("frmVer");
        PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getPersonaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmCrear");
        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getPersonaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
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
        PrimeFaces.current().ajax().update("frmEditar");
        PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getPersonaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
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
                    PrimeFaces.current().ajax().update("frmPersonas");
                    break;
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmPersonas");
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
        PrimeFaces.current().ajax().update("frmUsuarioCrear");
        PrimeFaces.current().executeScript("PF('dialogoUsuarioCrear').show()");
        procesoFinal();
    }

    public void listarUsuarioEditar() {
        super.setAccion(Url.ACCION_ADICIONAL_1);
        super.setDoAccion(Url.ACCION_LISTAR);
        consultarUsuario();
        getPersonaServicio().Accion(this);
        objeto.setUsuarioAsignado(false);
        PrimeFaces.current().ajax().update("frmUsuarioEditar");
        PrimeFaces.current().executeScript("PF('dialogoUsuarioEditar').show()");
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
        PrimeFaces.current().ajax().update("frmCrear:pnlUsuario");
        PrimeFaces.current().ajax().update("frmUsuarioCrear:tablaRegistros");
        PrimeFaces.current().executeScript("PF('dialogoUsuarioCrear').hide();");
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
        PrimeFaces.current().executeScript("PF('tablaWidget').clearFilters();");
        PrimeFaces.current().executeScript("PF('dialogoUsuarioEditar').hide();");
        PrimeFaces.current().ajax().update("frmEditar:pnlUsuario");
    }

    public void crearUsuario() {
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_CREAR);
        getPersonaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmUsuario");
        PrimeFaces.current().executeScript("PF('dialogoUsuarioNuevo').show()");
        procesoFinal();
    }

    public void guardarUsuario() {
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_GUARDAR);
        getPersonaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoUsuarioNuevo').hide();");
        }
        procesoFinal();
    }

}
