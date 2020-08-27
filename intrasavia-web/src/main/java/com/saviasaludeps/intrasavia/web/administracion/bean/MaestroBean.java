/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.administracion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.MaestroAccion;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.web.administracion.servicio.MaestroServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import org.primefaces.context.RequestContext;
import com.saviasaludeps.intrasavia.web.administracion.servicio.MaestroServicioIface;
import java.util.LinkedHashMap;
import javax.faces.bean.ViewScoped;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class MaestroBean extends Url {
    
    private List<MaestroAccion> listaAcciones;
    private MaestroServicioIface maestroServicio;
    private Maestro objeto;
    private List<Maestro> registros;
    private LazyDataModel<Maestro> lazyMaestro;

    public MaestroBean() {
        this.objeto = new Maestro();
        Modulo _mod = super.validarModulo(Modulo.ID_MAESTROS);
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        }else{
            super.setModulo(_mod);
            lazyMaestro = new LazyDataModel<Maestro>() {

                private List<Maestro> lista;
                @Override
                public List<Maestro> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    lista = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return lista;
                }

                @Override
                public Object getRowKey(Maestro objeto) {
                    return objeto.getId();
                }

                @Override
                public Maestro getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (Maestro objeto : lista) {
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
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    private final static LinkedHashMap<String, String> tipos;

    static {
        tipos = Maestro.getTipos();
    }

    public Maestro getObjeto() {
        return objeto;
    }

    public void setObjeto(Maestro objeto) {
        this.objeto = objeto;
    }

    public List<Maestro> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Maestro> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Maestro> getLazyMaestro() {
        return lazyMaestro;
    }

    public void setLazyMaestro(LazyDataModel<Maestro> lazyMaestro) {
        this.lazyMaestro = lazyMaestro;
    }

    public List<MaestroAccion> getListaAcciones() {
        return listaAcciones;
    }

    public void setListaAcciones(List<MaestroAccion> listaAcciones) {
        this.listaAcciones = listaAcciones;
    }
    
    public void cargarAcciones(){
        setListaAcciones(getMaestroServicio().consultarAcciones(getObjeto().getTipo()));
    }

    public MaestroServicioIface getMaestroServicio() {
        if (maestroServicio == null)maestroServicio = new MaestroServicioImpl();
        return maestroServicio;
    }

    public void setMaestroServicio(MaestroServicioIface maestroServicio) {
        this.maestroServicio = maestroServicio;
    }
    
    public void listar(){
        super.setAccion(ACCION_LISTAR);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getMaestroServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getMaestroServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getMaestroServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getMaestroServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getMaestroServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getMaestroServicio().Accion(this);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getMaestroServicio().Accion(this);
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
                    RequestContext.getCurrentInstance().update("frmMaestros");
                    break;
            }
            refrescar();
        }
        generarMensajes();        
    }

    public Map<String, String> getTipos() {
        return tipos;
    }

}
