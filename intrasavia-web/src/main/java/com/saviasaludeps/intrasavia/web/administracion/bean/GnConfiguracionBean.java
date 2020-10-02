/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.administracion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.GnConfiguracionObj;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.web.administracion.servicio.GnConfiguracionServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.PropApl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_ADICIONAL_1;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import org.primefaces.context.RequestContext;
import org.primefaces.event.RowEditEvent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author Jaime Andres Olarte
 */
@ManagedBean
@ViewScoped
public class GnConfiguracionBean extends Url {

    private GnConfiguracionServicioIface gnConfiguracionServicio;
    private GnConfiguracionObj objeto;
    private List<GnConfiguracionObj> registros;
    private LazyDataModel<GnConfiguracionObj> lazyGnConfiguracion;

    public GnConfiguracionBean() {
        this.objeto = new GnConfiguracionObj();
        Modulo mod = super.validarModulo(Modulo.ID_GN_CONFIGURACION);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);

            lazyGnConfiguracion = new LazyDataModel<GnConfiguracionObj>() {
                private List<GnConfiguracionObj> gnConfiguraciones;

                @Override
                public List<GnConfiguracionObj> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    gnConfiguraciones = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return gnConfiguraciones;
                }

                @Override
                public Object getRowKey(GnConfiguracionObj configuracionObj) {
                    return configuracionObj.getId();
                }

                @Override
                public GnConfiguracionObj getRowData(String portabilidadId) {
                    Integer id = Integer.valueOf(portabilidadId);
                    for (GnConfiguracionObj portabilidad : gnConfiguraciones) {
                        if (id.equals(portabilidad.getId())) {
                            return portabilidad;
                        }
                    }
                    return null;
                }
            };
        }
    }

    public GnConfiguracionServicioIface getGnConfiguracionServicio() {
        return gnConfiguracionServicio;
    }

    public void setGnConfiguracionServicio(GnConfiguracionServicioIface gnConfiguracionServicio) {
        this.gnConfiguracionServicio = gnConfiguracionServicio;
    }

    public GnConfiguracionObj getObjeto() {
        return objeto;
    }

    public void setObjeto(GnConfiguracionObj objeto) {
        this.objeto = objeto;
    }

    public LazyDataModel<GnConfiguracionObj> getLazyGnConfiguracion() {
        return lazyGnConfiguracion;
    }

    public void setLazyGnConfiguracion(LazyDataModel<GnConfiguracionObj> lazyGnConfiguracion) {
        this.lazyGnConfiguracion = lazyGnConfiguracion;
    }

    public List<GnConfiguracionObj> getRegistros() {
        return registros;
    }

    public void setRegistros(List<GnConfiguracionObj> registros) {
        this.registros = registros;
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getGnConfiguracionServicio().Accion(this);
    }

    public void modificarConfiguracion(RowEditEvent event) {
        setObjeto((GnConfiguracionObj) event.getObject());
        super.setAccion(ACCION_EDITAR);
        getGnConfiguracionServicio().Accion(this);
        procesoFinal();
    }
    
    public void refrescarConfiguracion() {
        try {
            PropApl.getInstanceLimpiar();            
            addMensaje("Se actualizo la configuración del sistema correctamente.");
            generarMensajes();
        } catch (Exception ex) {
            Logger.getLogger(GnConfiguracionBean.class.getName()).log(Level.SEVERE, null, ex);
        } 
    }
    
    public void crear() {
        super.setAccion(ACCION_CREAR);
        getGnConfiguracionServicio().Accion(this);
        setObjeto(new GnConfiguracionObj());
        refrescar();
        RequestContext.getCurrentInstance().update("frmConfiguracion");        
        procesoFinal();
    }
    
    
    private void procesoFinal() {
        switch (getAccion()) {
            case Url.ACCION_VER:
            case Url.ACCION_CREAR:
            case Url.ACCION_EDITAR:
                crearLog(getObjeto().toString());
                break;
        }
        generarMensajes();
    }

}
