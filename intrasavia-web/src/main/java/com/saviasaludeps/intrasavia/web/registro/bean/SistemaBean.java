/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.registro.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.web.registro.servicio.SistemaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class SistemaBean extends Url {
    
    private SistemaServicioIface personaServicio;
    private Sistema objeto;
    private List<Sistema> registros;
    private LazyDataModel<Sistema> lazySistema;

    private List<Maestro> listaTiposSistema;
    private HashMap<Integer, Maestro> hashTiposSistema;    
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;

    public SistemaBean() {
        this.objeto = new Sistema();
        Modulo mod = super.validarModulo(Modulo.ID_SISTEMAS);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            lazySistema = new LazyDataModel<Sistema>() {

                private List<Sistema> personaes;
                @Override
                public List<Sistema> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(Sistema persona) {
                    return persona.getId();
                }

                @Override
                public Sistema getRowData(String personaId) {
                    Integer id = Integer.valueOf(personaId);
                    for (Sistema persona : personaes) {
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
        getSistemaServicio().cargaInial(this);
        listar();
    }

    public Sistema getObjeto() {
        return objeto;
    }

    public void setObjeto(Sistema objeto) {
        this.objeto = objeto;
    }

    public List<Sistema> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Sistema> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Sistema> getLazySistema() {
        return lazySistema;
    }

    public void setLazySistema(LazyDataModel<Sistema> lazySistema) {
        this.lazySistema = lazySistema;
    }

    public List<Maestro> getListaTiposSistema() {
        return listaTiposSistema;
    }

    public void setListaTiposSistema(List<Maestro> listaTiposSistema) {
        this.listaTiposSistema = listaTiposSistema;
    }
    
    public String getTipoSistema(int id) {
        try{
            return hashTiposSistema.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public HashMap<Integer, Maestro> getHashTiposSistema() {
        return hashTiposSistema;
    }

    public void setHashTiposSistema(HashMap<Integer, Maestro> hashTiposSistema) {
        this.hashTiposSistema = hashTiposSistema;
    }

    public List<Persona> getListaPersonas() {
        return listaPersonas;
    }

    public void setListaPersonas(List<Persona> listaPersonas) {
        this.listaPersonas = listaPersonas;
    }
    
    public String getPersona(int id) {
        try{
            return hashPersonas.get(id).getNombreCompleto();
        }catch(Exception e){
            return "";
        }
    }

    public HashMap<Integer, Persona> getHashPersonas() {
        return hashPersonas;
    }

    public void setHashPersonas(HashMap<Integer, Persona> hashPersonas) {
        this.hashPersonas = hashPersonas;
    }

    public SistemaServicioIface getSistemaServicio() {
        return personaServicio;
    }

    public void setSistemaServicio(SistemaServicioIface personaServicio) {
        this.personaServicio = personaServicio;
    }
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getSistemaServicio().Accion(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        getSistemaServicio().Accion(this);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getSistemaServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getSistemaServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getSistemaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getSistemaServicio().Accion(this);  
        if(getObjeto().getPersona() != null){
           getObjeto().setPersona( this.getHashPersonas().get(getObjeto().getPersona().getId()) );
        }
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getSistemaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getSistemaServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmSistemas");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();        
    }
    
    public String estiloTachado(int estado){
        if(estado == Persona.ESTADO_MAE_ACTIVO){
            return "";
        }else{
            return "text-decoration:line-through; color: red;";
        }
    }
    
}
