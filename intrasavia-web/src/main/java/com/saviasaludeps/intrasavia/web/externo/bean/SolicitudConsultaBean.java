/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.externo.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsAfiliado;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsSolicitud;
import com.saviasaludeps.intrasavia.web.externo.servicio.SolicitudConsultaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.Date;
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
 * @author admin
 */
@ManagedBean
@ViewScoped
public class SolicitudConsultaBean extends Url {

    private GsSolicitud objeto;
    private SolicitudConsultaServicioIface  solicitudConsultaServicio;
    private List<GsSolicitud> registros;
    private LazyDataModel<GsSolicitud> lazySolicitud;

    private List<Maestro> listaTiposDocumento;
    private HashMap<Integer, Maestro> hashTiposDocumento;

    public final static char ACCION_BUSCAR_SOLICITUDES_SERVICE = '0';
    private final static Map<String, String> listaZonas;

    private boolean habilitarSeccionResultados;
    
    private List<Ubicacion> ubicaciones;
    private HashMap<Integer, Ubicacion> ubicacionesRecursiva;
    


    private final static Map<String, Integer> listaTipoSolicitud;
    private final static Map<String, Integer> listaTiposNotificacion;
    private final static Map<String, Integer> listaTiposEstado;
    
    public boolean mostrarTablaSolicitudes;
    
    private Date fechaMaxima;
    
    static {
        listaZonas = GsAfiliado.getTipoZonas();
        listaTipoSolicitud = GsSolicitud.getTipos();
        listaTiposNotificacion = GsSolicitud.getTipoNotificacion();
        listaTiposEstado =  GsSolicitud.getTipoEstado();
    }

    public SolicitudConsultaBean() {
        this.objeto = new GsSolicitud();
        this.objeto.setGsAfiliado(new GsAfiliado());
        this.fechaMaxima = new Date();
    }
    
    @PostConstruct
    public void postConstruct() {
        getSolicitudConsultaServicio().cargaInicial(this);
        this.setTamanoPagina(10);
        lazySolicitud = new LazyDataModel<GsSolicitud>() {

                private List<GsSolicitud> vendedores;

                @Override
                public List<GsSolicitud> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    vendedores = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return vendedores;
                }

                @Override
                public Object getRowKey(GsSolicitud vendedor) {
                    return vendedor.getId();
                }

                @Override
                public GsSolicitud getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (GsSolicitud vendedor : vendedores) {
                        if (id.equals(vendedor.getId())) {
                            return vendedor;
                        }
                    }
                    return null;
                }
            };
            
        
        if (super.isError()) {
          RequestContext.getCurrentInstance().update("frmBusquedaSolicitud");
        }
        procesoFinal();
    }

    public GsSolicitud getObjeto() {
        return objeto;
    }
    
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getSolicitudConsultaServicio().Accion(this);
    }

    public void setObjeto(GsSolicitud objeto) {
        this.objeto = objeto;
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

    public  Map<String, Integer> getListaTipoSolicitud() {
        return listaTipoSolicitud;
    }

    public  Map<String, Integer> getListaTiposNotificacion() {
        return listaTiposNotificacion;
    }

    public  Map<String, Integer> getListaTiposEstado() {
        return listaTiposEstado;
    }

    public boolean isHabilitarSeccionResultados() {
        return habilitarSeccionResultados;
    }

    public void setHabilitarSeccionResultados(boolean habilitarSeccionResultados) {
        this.habilitarSeccionResultados = habilitarSeccionResultados;
    }
    
    public List<Ubicacion> getUbicaciones() {
        return ubicaciones;
    }

    public void setUbicaciones(List<Ubicacion> ubicaciones) {
        this.ubicaciones = ubicaciones;
    }

    public SolicitudConsultaServicioIface getSolicitudConsultaServicio() {
        return solicitudConsultaServicio;
    }

    public void setSolicitudConsultaServicio(SolicitudConsultaServicioIface solicitudConsultaServicio) {
        this.solicitudConsultaServicio = solicitudConsultaServicio;
    }

    public boolean isMostrarTablaSolicitudes() {
        return mostrarTablaSolicitudes;
    }

    public void setMostrarTablaSolicitudes(boolean mostrarTablaSolicitudes) {
        this.mostrarTablaSolicitudes = mostrarTablaSolicitudes;
    }

    public String getTipoEstado(Integer id){
     try{
          return GsSolicitud.getEstadoStr(id);
        }catch(Exception e){
            return "";
        }
    }
      
     public String getTipoSolicitud(int id) {
        try{
           return GsSolicitud.getTipoStr(id);
        }catch(Exception e){
            return "";
        }
    }
    
    public String getTipoNotificacion(Integer id){
     try{
           return GsSolicitud.getNotificacionStr(id);
        }catch(Exception e){
            return "";
        }
    }


    public LazyDataModel<GsSolicitud> getLazySolicitud() {
        return lazySolicitud;
    }

    public void setLazySolicitud(LazyDataModel<GsSolicitud> lazySolicitud) {
        this.lazySolicitud = lazySolicitud;
    }

    public List<GsSolicitud> getRegistros() {
        return registros;
    }

    public void setRegistros(List<GsSolicitud> registros) {
        this.registros = registros;
    }

    public Date getFechaMaxima() {
        return fechaMaxima;
    }

    public void setFechaMaxima(Date fechaMaxima) {
        this.fechaMaxima = fechaMaxima;
    }
    
    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case ACCION_BUSCAR_SOLICITUDES_SERVICE:
                    RequestContext.getCurrentInstance().update("frmBusquedaSolicitud");
                    RequestContext.getCurrentInstance().reset("frmBusquedaSolicitud");
                    RequestContext.getCurrentInstance().update("frmSolicitudConsultar");
                    RequestContext.getCurrentInstance().reset("frmSolicitudConsultar");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }
        }
        generarMensajes();
    }
    

    public void buscarSolicitudesServicio() {
        this.setMostrarTablaSolicitudes(false);
        super.setAccion(ACCION_BUSCAR_SOLICITUDES_SERVICE);
        getSolicitudConsultaServicio().Accion(this);
        
        if (!super.isError()) {
              this.setMostrarTablaSolicitudes(true);
        }
        
        RequestContext.getCurrentInstance().update("frmSolicitudConsultar");
        RequestContext.getCurrentInstance().reset("frmSolicitudConsultar");
        procesoFinal();
    }
    

    public String getTipoDocumento(int id) {
        try {
            return hashTiposDocumento.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public void limpiarFormularioBusqueda() {
        this.getObjeto().getGsAfiliado().setDocumentoNumero(null);
        this.getObjeto().getGsAfiliado().setDocumentoTipo(null);
        this.getObjeto().getGsAfiliado().setFechaNacimiento(null);
        this.setHabilitarSeccionResultados(false);
        this.setMostrarTablaSolicitudes(false);
        RequestContext.getCurrentInstance().update("frmBusquedaSolicitud");
        RequestContext.getCurrentInstance().reset("frmBusquedaSolicitud");
        RequestContext.getCurrentInstance().update("frmSolicitudConsultar");
        RequestContext.getCurrentInstance().reset("frmSolicitudConsultar");
    }

    public HashMap<Integer, Ubicacion> getUbicacionesRecursiva() {
        return ubicacionesRecursiva;
    }

    public void setUbicacionesRecursiva(HashMap<Integer, Ubicacion> ubicacionesRecursiva) {
        this.ubicacionesRecursiva = ubicacionesRecursiva;
    }


}
