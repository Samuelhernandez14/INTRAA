/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.registro.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.registro.servicio.ConfiguracionServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_MODIFICAR;
import java.util.HashMap;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.PrimeFaces;

/**
 *
 * @author Jaime Andres Olarte
 */
@ManagedBean
@ViewScoped
public class ConfiguracionBean extends Url {
    
    private ConfiguracionServicioIface configuracionServicio;
    private Persona objeto;
    
    private List<GnMaestro> listaTiposDocumento;
    private List<GnMaestro> listaSedes;
    private List<Area> listaAreas;
    private HashMap<Integer, Area> hashAreas;
    private List<GnMaestro> listaCargos;

    public ConfiguracionBean() {
        this.objeto = new Persona();
        Modulo mod = super.validarModulo(Modulo.ID_CONFIGURACION);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
        }
    }
    
    @PostConstruct
    public void postConstruct() {
        getConfiguracionServicio().cargaInial(this);       
        PrimeFaces.current().executeScript("validarUsuario()");
    }

    public ConfiguracionServicioIface getConfiguracionServicio() {
        return configuracionServicio;
    }

    public void setConfiguracionServicio(ConfiguracionServicioIface configuracionServicio) {
        this.configuracionServicio = configuracionServicio;
    }

    public Persona getObjeto() {
        return objeto;
    }

    public void setObjeto(Persona objeto) {
        this.objeto = objeto;
    }

    public List<GnMaestro> getListaTiposDocumento() {
        return listaTiposDocumento;
    }

    public void setListaTiposDocumento(List<GnMaestro> listaTiposDocumento) {
        this.listaTiposDocumento = listaTiposDocumento;
    }

    public List<GnMaestro> getListaSedes() {
        return listaSedes;
    }

    public void setListaSedes(List<GnMaestro> listaSedes) {
        this.listaSedes = listaSedes;
    }

    public List<Area> getListaAreas() {
        return listaAreas;
    }

    public void setListaAreas(List<Area> listaAreas) {
        this.listaAreas = listaAreas;
    }

    public List<GnMaestro> getListaCargos() {
        return listaCargos;
    }

    public void setListaCargos(List<GnMaestro> listaCargos) {
        this.listaCargos = listaCargos;
    }

    public HashMap<Integer, Area> getHashAreas() {
        return hashAreas;
    }

    public void setHashAreas(HashMap<Integer, Area> hashAreas) {
        this.hashAreas = hashAreas;
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getConfiguracionServicio().Accion(this);        
        procesoFinal();
    }
    
    public void validarUsuario() {
        if (this.getErrores().size() > 0) {
            generarMensajes();
        }
    }
    
    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_MODIFICAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmPersonas");
                    break;
            }
        }
        generarMensajes();        
    }
    
}
