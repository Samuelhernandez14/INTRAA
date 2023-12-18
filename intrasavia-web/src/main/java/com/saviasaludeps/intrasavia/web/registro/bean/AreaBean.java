/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.registro.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestro;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import com.saviasaludeps.intrasavia.web.registro.servicio.AreaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import java.util.HashMap;
import java.util.Map;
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
public class AreaBean extends Url {

    private AreaServicioIface areaServicio;
    private Area objeto;
    private List<Area> registros;
    private LazyDataModel<Area> lazyArea;
    
    private List<Area> listaAreasFiltro;
    private List<Area> listaAreas;
    private HashMap<Integer, Area> hashAreas;
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;
    
    private HashMap<Integer, GnMaestro> hashMaeTiposArea;
    private List<GnMaestro> listaMaeTiposArea;

    public AreaBean() {
        this.objeto = new Area();
        Modulo _mod = super.validarModulo(Modulo.ID_AREAS);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(_mod);
            lazyArea = new LazyDataModel<Area>() {

                private List<Area> lista;
                
                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }
                
                @Override
                public List<Area> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    lista = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return lista;
                }

                @Override
                public String getRowKey(Area objeto) {
                    return objeto.getId().toString();
                }

                @Override
                public Area getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (Area objeto : lista) {
                        if (id.equals(objeto.getId())) {
                            return objeto;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getAreaServicio().cargaInial(this);
        listar();
    }

    public Area getObjeto() {
        return objeto;
    }

    public void setObjeto(Area objeto) {
        this.objeto = objeto;
    }

    public List<Area> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Area> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Area> getLazyArea() {
        return lazyArea;
    }

    public void setLazyArea(LazyDataModel<Area> lazyArea) {
        this.lazyArea = lazyArea;
    }

    public AreaServicioIface getAreaServicio() {
        return areaServicio;
    }

    public void setAreaServicio(AreaServicioIface areaServicio) {
        this.areaServicio = areaServicio;
    }

    public List<Area> getListaAreasFiltro() {
        return listaAreasFiltro;
    }

    public void setListaAreasFiltro(List<Area> listaAreasFiltro) {
        this.listaAreasFiltro = listaAreasFiltro;
    }

    public List<Area> getListaAreas() {
        return listaAreas;
    }

    public void setListaAreas(List<Area> listaAreas) {
        this.listaAreas = listaAreas;
    }
    
    public String getArea(int id) {
        try{
            return hashAreas.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public HashMap<Integer, Area> getHashAreas() {
        return hashAreas;
    }

    public void setHashAreas(HashMap<Integer, Area> hashAreas) {
        this.hashAreas = hashAreas;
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

    public HashMap<Integer, GnMaestro> getHashMaeTiposArea() {
        return hashMaeTiposArea;
    }
    
    public String getTipoArea(int id) {
        try{
            return hashMaeTiposArea.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public void setHashMaeTiposArea(HashMap<Integer, GnMaestro> hashMaeTiposArea) {
        this.hashMaeTiposArea = hashMaeTiposArea;
    }

    public List<GnMaestro> getListaMaeTiposArea() {
        return listaMaeTiposArea;
    }

    public void setListaMaeTiposArea(List<GnMaestro> listaMaeTiposArea) {
        this.listaMaeTiposArea = listaMaeTiposArea;
    }
    
    public void listar(){
        super.setAccion(ACCION_LISTAR);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getAreaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmVer:panelVer");
        PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getAreaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmCrear:panelCrear");
        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getAreaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getAreaServicio().Accion(this);
        if (getObjeto().getArea() != null) {
            getObjeto().setArea(getHashAreas().get(getObjeto().getArea().getId()));
        }
        if (getObjeto().getPersona() != null) {
            getObjeto().setPersona(getHashPersonas().get(getObjeto().getPersona().getId()));
        }
        PrimeFaces.current().ajax().update("frmEditar:panelEditar");
        PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getAreaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getAreaServicio().Accion(this);
        procesoFinal();
    }
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getAreaServicio().Accion(this);
    }

    private void procesoFinal() {
        if (!super.isError()) {            
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                case Url.ACCION_LISTAR:
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmAreas");
                    break;
            }
//            refrescar();
        }
        generarMensajes();        
    }
    
}
