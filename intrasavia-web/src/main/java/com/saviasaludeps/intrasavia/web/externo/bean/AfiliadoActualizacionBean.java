/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.externo.bean;
import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.externo.AfiliadoActualizacion;
import com.saviasaludeps.intrasavia.web.externo.servicio.AfiliadoActualizacionServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import org.primefaces.context.RequestContext;


/**
 *
 * @author admin
 */
@ManagedBean
@ViewScoped
public class AfiliadoActualizacionBean extends Url {

    private AfiliadoActualizacion  objeto;
    private AfiliadoActualizacionServicioIface afiliadoActualizacionServicio;

    private List<Maestro> listaTiposDocumento;
    private HashMap<Integer, Maestro> hashTiposDocumento;
    
    public final static char ACCION_BUSCAR_AFILLIADO_SERVICE = '0';
    
    private final static Map<String, String> listaZonas;
    
    private boolean habilitarSeccionResultados;
    
    static {
        listaZonas = AfiliadoActualizacion.getTipoZonas();
    }
    
    public AfiliadoActualizacionBean() {
        this.objeto = new AfiliadoActualizacion();
    }

    @PostConstruct
    public void postConstruct() {
        getAfiliadoActualizacionServicio().cargaInial(this);
        procesoFinal();
    }

    public AfiliadoActualizacion getObjeto() {
        return objeto;
    }

    public void setObjeto(AfiliadoActualizacion objeto) {
        this.objeto = objeto;
    }
    
    public AfiliadoActualizacionServicioIface getAfiliadoActualizacionServicio() {
        return afiliadoActualizacionServicio;
    }

    public void setAfiliadoActualizacionServicio(AfiliadoActualizacionServicioIface afiliadoActualizacionServicio) {
        this.afiliadoActualizacionServicio = afiliadoActualizacionServicio;
    }
    
    public List<Maestro> getListaTiposDocumento() {
        return listaTiposDocumento;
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
    
    public Map<String, String> getListaZonas() {
        return listaZonas;
    }
    
    public boolean isHabilitarSeccionResultados() {
        return habilitarSeccionResultados;
    }

    public void setHabilitarSeccionResultados(boolean habilitarSeccionResultados) {
        this.habilitarSeccionResultados = habilitarSeccionResultados;
    }
    
    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case ACCION_BUSCAR_AFILLIADO_SERVICE:
                    RequestContext.getCurrentInstance().update("frmAfiliadoActualizacion");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }
        }
        generarMensajes();
    }
    
    public void buscarAfiliadoServicio(){
        super.setAccion(ACCION_BUSCAR_AFILLIADO_SERVICE);
        getAfiliadoActualizacionServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmAfiliadoActualizacion");
        procesoFinal();
    }
    
    public String getTipoDocumento(int id) {
        try{
            return hashTiposDocumento.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }
    
    public void limpiarFormularioBusqueda() {
        this.getObjeto().setFechaNacimiento(null);
        this.getObjeto().setNumeroDocumento("");
        this.getObjeto().setTipoDocumento("");
        this.setHabilitarSeccionResultados(false);
        RequestContext.getCurrentInstance().update("frmAfiliadoActualizacion");
    }
    
    public void limpiarFormulario(){
        this.getObjeto().setPrimerNombre("");
        this.getObjeto().setPrimerApellido("");
        this.getObjeto().setSegundoNombre("");
        this.getObjeto().setFechaNacimiento(null);
        this.getObjeto().setDepartamentoAfiliacion("");
        this.getObjeto().setMunicipioAfiliacion("");
        this.getObjeto().setEstadoAfiliacion("");
        this.setHabilitarSeccionResultados(false);
        RequestContext.getCurrentInstance().update("frmAfiliadoActualizacion");
    }
    
    public void guardarAfiliado(){
         FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Info", "Guardado Con Exito"));
    }

}
