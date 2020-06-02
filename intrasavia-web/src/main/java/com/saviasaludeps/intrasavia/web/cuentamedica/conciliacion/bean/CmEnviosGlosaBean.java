/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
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

@ManagedBean
@ViewScoped
public class CmEnviosGlosaBean extends Url {

    private CmEnviosGlosasServicioIface cmReintentosGlosasServicio;
    private CmGlosaRespuesta objeto;
    private List<CmGlosaRespuesta> registros;
    private LazyDataModel<CmGlosaRespuesta> lazyReintentos;
    
    private LinkedHashMap<Integer, String> hashEstadoSincronizacion;

    public CmEnviosGlosaBean() {
        this.objeto = new CmGlosaRespuesta();
        Modulo mod = super.validarModulo(Modulo.ID_REINTENTOS_RESPUESTAS_GLOSAS);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyReintentos = new LazyDataModel<CmGlosaRespuesta>() {
                private List<CmGlosaRespuesta> respuestaGlosas;

                @Override
                public List<CmGlosaRespuesta> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    respuestaGlosas = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return respuestaGlosas;
                }

                @Override
                public Object getRowKey(CmGlosaRespuesta respuestaGlosa) {
                    return respuestaGlosa.getId();
                }

                @Override
                public CmGlosaRespuesta getRowData(String respuestaGlosaId) {
                    Integer id = Integer.valueOf(respuestaGlosaId);
                    for (CmGlosaRespuesta glosa : respuestaGlosas) {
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

    public CmGlosaRespuesta getObjeto() {
        return objeto;
    }

    public void setObjeto(CmGlosaRespuesta objeto) {
        this.objeto = objeto;
    }

    public List<CmGlosaRespuesta> getRegistros() {
        return registros;
    }

    public void setRegistros(List<CmGlosaRespuesta> registros) {
        this.registros = registros;
    }

    public LazyDataModel<CmGlosaRespuesta> getLazyReintentos() {
        return lazyReintentos;
    }

    public void setLazyReintentos(LazyDataModel<CmGlosaRespuesta> lazyReintentos) {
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

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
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
            case Url.ACCION_CREAR:
            case Url.ACCION_EDITAR:
                crearLog(getObjeto().toString());
                break;
            case Url.ACCION_GUARDAR:
            case Url.ACCION_MODIFICAR:
            case Url.ACCION_BORRAR:
                crearLog(getObjeto().toString());
                RequestContext.getCurrentInstance().update("frmReintentos");
                break;
            case Url.ACCION_LISTAR:
                crearLog(getObjeto().toString());
                break;
        }
        generarMensajes();
    }

}
