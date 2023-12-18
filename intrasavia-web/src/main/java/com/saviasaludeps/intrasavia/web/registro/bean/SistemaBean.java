/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.registro.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.web.registro.servicio.SistemaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.PrimeFaces;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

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

    private List<GnMaestro> listaTiposSistema;
    private HashMap<Integer, GnMaestro> hashTiposSistema;    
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
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }
                
                @Override
                public List<Sistema> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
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
                public String getRowKey(Sistema persona) {
                    return persona.getId().toString();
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

    public List<GnMaestro> getListaTiposSistema() {
        return listaTiposSistema;
    }

    public void setListaTiposSistema(List<GnMaestro> listaTiposSistema) {
        this.listaTiposSistema = listaTiposSistema;
    }
    
    public String getTipoSistema(int id) {
        try{
            return hashTiposSistema.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public HashMap<Integer, GnMaestro> getHashTiposSistema() {
        return hashTiposSistema;
    }

    public void setHashTiposSistema(HashMap<Integer, GnMaestro> hashTiposSistema) {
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
        PrimeFaces.current().ajax().update("frmVer:panelVer");
        PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getSistemaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmCrear:panelCrear");
        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getSistemaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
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
        PrimeFaces.current().ajax().update("frmEditar:panelEditar");
        PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getSistemaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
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
                    PrimeFaces.current().ajax().update("frmSistemas");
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
