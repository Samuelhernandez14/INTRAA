/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmReintento;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionEncabezado;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio.CmEnviosGlosasServicioIface;
import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.servicio.NotificacionFacturaServicio;
import java.util.ArrayList;

@ManagedBean
@ViewScoped
public class CmEnviosGlosaBean extends Url {

    private CmEnviosGlosasServicioIface cmReintentosGlosasServicio;
    private CmReintento objeto;
    private List<CmReintento> registros;
    private LazyDataModel<CmReintento> lazyReintentos;
    private List<CmSincronizacionEncabezado> listaDetalles;
    private LinkedHashMap<Integer, String> hashEstadoSincronizacion;

    public CmEnviosGlosaBean() {
        this.objeto = new CmReintento();
        Modulo mod = super.validarModulo(Modulo.ID_REINTENTOS_RESPUESTAS_GLOSAS);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyReintentos = new LazyDataModel<CmReintento>() {
                private List<CmReintento> respuestaReintentos;

                @Override
                public List<CmReintento> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    respuestaReintentos = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return respuestaReintentos;
                }

                @Override
                public Object getRowKey(CmReintento respuestaReintento) {
                    return respuestaReintento.getId();
                }

                @Override
                public CmReintento getRowData(String respuestaReintentoId) {
                    Integer id = Integer.valueOf(respuestaReintentoId);
                    for (CmReintento glosa : respuestaReintentos) {
                        if (id.equals(glosa.getId())) {
                            return glosa;
                        }
                    }
                    return null;
                }

            };
        }
    }
    
    @PostConstruct
    public void postConstruct() {
        getCmReintentosGlosasServicio().cargaInial(this);
        listar();
        
    }

    public CmEnviosGlosasServicioIface getCmReintentosGlosasServicio() {
        return cmReintentosGlosasServicio;
    }

    public void setCmReintentosGlosasServicio(CmEnviosGlosasServicioIface cmReintentosGlosasServicio) {
        this.cmReintentosGlosasServicio = cmReintentosGlosasServicio;
    }

    public CmReintento getObjeto() {
        return objeto;
    }

    public void setObjeto(CmReintento objeto) {
        this.objeto = objeto;
    }

    public List<CmReintento> getRegistros() {
        return registros;
    }

    public void setRegistros(List<CmReintento> registros) {
        this.registros = registros;
    }

    public LazyDataModel<CmReintento> getLazyReintentos() {
        return lazyReintentos;
    }

    public void setLazyReintentos(LazyDataModel<CmReintento> lazyReintentos) {
        this.lazyReintentos = lazyReintentos;
    }

    public LinkedHashMap<Integer, String> getHashEstadoSincronizacion() {
        return hashEstadoSincronizacion;
    }

    public void setHashEstadoSincronizacion(LinkedHashMap<Integer, String> hashEstadoSincronizacion) {
        this.hashEstadoSincronizacion = hashEstadoSincronizacion;
    }    

    public String getEstadoSincronizacion(Integer id) {
        try {
            return hashEstadoSincronizacion.get(id);
        } catch (Exception e) {
            return "";
        }
    }

    public List<CmSincronizacionEncabezado> getListaDetalles() {
        return listaDetalles;
    }

    public void setListaDetalles(List<CmSincronizacionEncabezado> listaDetalles) {
        this.listaDetalles = listaDetalles;
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        getCmReintentosGlosasServicio().Accion(this);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getCmReintentosGlosasServicio().Accion(this);
    }

    public void guardar() {
        procesoFinal();
    }
    
    public void crear() {
        
    }
    
    public void reintentoGlosaServicio() {
        super.setAccion(ACCION_GUARDAR);
        getCmReintentosGlosasServicio().Accion(this);
        procesoFinal();
    }    

    private void procesoFinal() {
        switch (getAccion()) {
            case Url.ACCION_VER:
                crearLog(getObjeto().toString());
                break;
            case Url.ACCION_CREAR:
            case Url.ACCION_EDITAR:
            case Url.ACCION_GUARDAR:
                crearLog(getObjeto().toString());
                break;
            case Url.ACCION_MODIFICAR:
            case Url.ACCION_BORRAR:
            case Url.ACCION_LISTAR:
                crearLog(getObjeto().toString());
                break;
        }
        generarMensajes();
    }

    public void ver(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_VER);
        getCmReintentosGlosasServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }
    
    public String getEstado(String estado){
        if(estado.equals("false")){
            estado = "Pendiente";
        }
        return estado;
    }
    
    public void reintentar(Integer idCmRadicado){
        getObjeto().setRadicado(idCmRadicado);
        super.setAccion(ACCION_ADICIONAL_1);
        getCmReintentosGlosasServicio().Accion(this);
        this.addMensaje("La solicitud de reintento se ha realizado");
        generarMensajes();
        RequestContext.getCurrentInstance().update("frmReintentos");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').hide()");
    }
}
