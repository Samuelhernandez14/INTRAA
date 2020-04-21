/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.dominio.registro.Sede;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.PortabilidadServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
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
 * @author Jaime Andres Olarte
 */
@ManagedBean
@ViewScoped
public class PortabilidadBean extends Url {
    
    private PortabilidadServicioIface portabilidadServicio;
    private AsegPortabilidad objeto;
    private List<AsegPortabilidad> registros;    
    private LazyDataModel<AsegPortabilidad> lazyPortabilidad;
    private List<Maestro> listaTiposDocumento;
    private List<Maestro> listaTiposGenero;
    private HashMap<Integer, Maestro> hashTiposGenero;
    private HashMap<Integer, Maestro> hashTiposDocumento;
    private HashMap<Integer, String> hashEstadoPortabilidad;
    private HashMap<Integer, String> hashOrigenPortabilidad;
    private HashMap<Integer, String> hashTipoPortabilidad;
    private HashMap<Integer, Ubicacion> hashMapMunicipio;
    private Date fechaHastaHoy;
    private List<Ubicacion> ubicaciones;
    private List<CntPrestadorSedes> listCntPrestadorSedes;
    private List<Maestro> listaEstadosAfiliacion;
    public final static int IDENTIFICADOR_DEPARTAMENTO_POR_DEFECTO = 2;
    public final static String IDENTIFICADOR_DIVIPOLA_POR_DEFECTO = "05001";
    

    public PortabilidadBean() {
        this.objeto = new AsegPortabilidad();
        Modulo mod = super.validarModulo(Modulo.ID_ASEGURAMIENTO_GESTION_PORTABILIDAD);
        fechaHastaHoy = new Date();
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyPortabilidad = new LazyDataModel<AsegPortabilidad>() {

                private List<AsegPortabilidad> portabilidades;

                @Override
                public List<AsegPortabilidad> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    portabilidades = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return portabilidades;
                }

                @Override
                public Object getRowKey(AsegPortabilidad portabilidad) {
                    return portabilidad.getId();
                }

                @Override
                public AsegPortabilidad getRowData(String portabilidadId) {
                    Integer id = Integer.valueOf(portabilidadId);
                    for (AsegPortabilidad portabilidad : portabilidades) {
                        if (id.equals(portabilidad.getId())) {
                            return portabilidad;
                        }
                    }
                    return null;
                }

            };
        }
    }
    
    @PostConstruct
    public void postConstruct() {
        getPortabilidadServicio().cargaInial(this);
        procesoFinal();
    }

    public PortabilidadServicioIface getPortabilidadServicio() {
        return portabilidadServicio;
    }

    public void setPortabilidadServicio(PortabilidadServicioIface portabilidadServicio) {
        this.portabilidadServicio = portabilidadServicio;
    }

    public AsegPortabilidad getObjeto() {
        return objeto;
    }

    public void setObjeto(AsegPortabilidad objeto) {
        this.objeto = objeto;
    }

    public List<AsegPortabilidad> getRegistros() {
        return registros;
    }

    public void setRegistros(List<AsegPortabilidad> registros) {
        this.registros = registros;
    }

    public LazyDataModel<AsegPortabilidad> getLazyPortabilidad() {
        return lazyPortabilidad;
    }

    public void setLazyPortabilidad(LazyDataModel<AsegPortabilidad> lazyPortabilidad) {
        this.lazyPortabilidad = lazyPortabilidad;
    }

    public List<Maestro> getListaTiposDocumento() {
        return listaTiposDocumento;
    }

    public void setListaTiposDocumento(List<Maestro> listaTiposDocumento) {
        this.listaTiposDocumento = listaTiposDocumento;
    } 

    public List<Maestro> getListaTiposGenero() {
        return listaTiposGenero;
    }

    public void setListaTiposGenero(List<Maestro> listaTiposGenero) {
        this.listaTiposGenero = listaTiposGenero;
    }

    public HashMap<Integer, Maestro> getHashTiposGenero() {
        return hashTiposGenero;
    }

    public void setHashTiposGenero(HashMap<Integer, Maestro> hashTiposGenero) {
        this.hashTiposGenero = hashTiposGenero;
    }

    public HashMap<Integer, Maestro> getHashTiposDocumento() {
        return hashTiposDocumento;
    }

    public void setHashTiposDocumento(HashMap<Integer, Maestro> hashTiposDocumento) {
        this.hashTiposDocumento = hashTiposDocumento;
    }

    public HashMap<Integer, String> getHashEstadoPortabilidad() {
        return hashEstadoPortabilidad;
    }

    public void setHashEstadoPortabilidad(HashMap<Integer, String> hashEstadoPortabilidad) {
        this.hashEstadoPortabilidad = hashEstadoPortabilidad;
    }

    public HashMap<Integer, String> getHashOrigenPortabilidad() {
        return hashOrigenPortabilidad;
    }

    public void setHashOrigenPortabilidad(HashMap<Integer, String> hashOrigenPortabilidad) {
        this.hashOrigenPortabilidad = hashOrigenPortabilidad;
    }

    public HashMap<Integer, String> getHashTipoPortabilidad() {
        return hashTipoPortabilidad;
    }

    public void setHashTipoPortabilidad(HashMap<Integer, String> hashTipoPortabilidad) {
        this.hashTipoPortabilidad = hashTipoPortabilidad;
    }

    public List<Maestro> getListaEstadosAfiliacion() {
        return listaEstadosAfiliacion;
    }

    public void setListaEstadosAfiliacion(List<Maestro> listaEstadosAfiliacion) {
        this.listaEstadosAfiliacion = listaEstadosAfiliacion;
    }

    public Date getFechaHastaHoy() {
        return fechaHastaHoy;
    }

    public void setFechaHastaHoy(Date fechaHastaHoy) {
        this.fechaHastaHoy = fechaHastaHoy;
    }

    public HashMap<Integer, Ubicacion> getHashMapMunicipio() {
        return hashMapMunicipio;
    }

    public void setHashMapMunicipio(HashMap<Integer, Ubicacion> hashMapMunicipio) {
        this.hashMapMunicipio = hashMapMunicipio;
    }

    public List<Ubicacion> getUbicaciones() {
        return ubicaciones;
    }

    public void setUbicaciones(List<Ubicacion> ubicaciones) {
        this.ubicaciones = ubicaciones;
    }
    
    public String getTipoGenero(String id) {
        try{
            return hashTiposGenero.get(Integer.parseInt(id)).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public List<CntPrestadorSedes> getListCntPrestadorSedes() {
        return listCntPrestadorSedes;
    }

    public void setListCntPrestadorSedes(List<CntPrestadorSedes> listCntPrestadorSedes) {
        this.listCntPrestadorSedes = listCntPrestadorSedes;
    }
    
    public String getTipoDocumento(Integer id) {
        try{
            return hashTiposDocumento.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }
    
    public String getTipoPortabilidad(Integer id) {
        try{
            return hashTipoPortabilidad.get(id);
        }catch(Exception e){
            return "";
        }
    }
    
    public String getEstadoPortabilidad(Integer id) {
        try{
            return hashEstadoPortabilidad.get(id);
        }catch(Exception e){
            return "";
        }
    }
    
    public String getUbicacionMunicipio(int id) {
        String ubicacionStr = "";
        
        Ubicacion _municipio = null;
        if (getHashMapMunicipio() != null) {
                _municipio = getHashMapMunicipio().get(id);
        }
        if (_municipio != null && _municipio.getUbicacionPadre() != null) {
            Ubicacion _departamento = _municipio.getUbicacionPadre();
            if (_departamento.getUbicacionPadre() != null) {
                Ubicacion _pais = _departamento.getUbicacionPadre();
               // ubicacionStr = _pais.getNombre();
            }
            ubicacionStr = _departamento.getNombre();
            ubicacionStr = _municipio.getNombre() + " - " + ubicacionStr;
        }        
        return ubicacionStr;
    }
    
    public List<Ubicacion> completarUbicacion(String query) {
        List<Ubicacion> ubicacionesFiltradas = new ArrayList<>();
        for (Ubicacion ubicacion : this.getUbicaciones()) {
            if (ubicacion.getNombre().toLowerCase().contains(query.toLowerCase())) {
                ubicacionesFiltradas.add(ubicacion);
            }
        }
        if (ubicacionesFiltradas.size() == 1) {
            getObjeto().getAsegAfiliadosId().setAfiliacionUbicacionesId(ubicacionesFiltradas.get(0)); 
        }
        return ubicacionesFiltradas;
    }
    
    public String getOrigenPortabilidad(Integer id) {
        try{
            return hashOrigenPortabilidad.get(id);
        }catch(Exception e){
            return "";
        }
    }
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getPortabilidadServicio().Accion(this);
        procesoFinal();
    }
    
    public void crear() {
        super.setAccion(ACCION_CREAR);
        getPortabilidadServicio().Accion(this);        
        procesoFinal();
    }
    
    public void editar(int _id) {
        
    }
    
    public void generar(int _id) {
        
    }
    
    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_CREAR:
                    RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show();");
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmPortabilidad");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }
        }
        generarMensajes();
    }

    
    
    
}
