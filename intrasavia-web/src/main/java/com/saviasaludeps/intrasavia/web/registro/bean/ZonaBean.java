/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.registro.bean;

import com.saviasaludeps.intrasavia.dominio.registro.Zona;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.registro.Sede;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import com.saviasaludeps.intrasavia.web.registro.servicio.ZonaServicioIface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class ZonaBean extends Url {

    private ZonaServicioIface zonaServicio;
    private Zona objeto;
    private List<Zona> registros;
    private LazyDataModel<Zona> lazyZona;
    
    private List<Sede> listaSedes = new ArrayList();
    private HashMap<Integer, Sede> hashSedes = new HashMap();

    public ZonaBean() {
        this.objeto = new Zona();
        Modulo _mod = super.validarModulo(Modulo.ID_ZONAS);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(_mod);
            lazyZona = new LazyDataModel<Zona>() {

                private List<Zona> lista;
                @Override
                public List<Zona> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(Zona objeto) {
                    return objeto.getId();
                }

                @Override
                public Zona getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (Zona objeto : lista) {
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
        listar();
    }

    public Zona getObjeto() {
        return objeto;
    }

    public void setObjeto(Zona objeto) {
        this.objeto = objeto;
    }

    public List<Zona> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Zona> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Zona> getLazyZona() {
        return lazyZona;
    }

    public void setLazyZona(LazyDataModel<Zona> lazyZona) {
        this.lazyZona = lazyZona;
    }

    public List<Sede> getListaSedes() {
        return listaSedes;
    }

    public void setListaSedes(List<Sede> listaSedes) {
        this.listaSedes = listaSedes;
    }
    
    public Sede getSede(int id) {
        return hashSedes.get(id);
    }

    public HashMap<Integer, Sede> getHashSedes() {
        return hashSedes;
    }

    public void setHashSedes(HashMap<Integer, Sede> hashSedes) {
        this.hashSedes = hashSedes;
    }

    public ZonaServicioIface getZonaServicio() {
        return zonaServicio;
    }

    public void setZonaServicio(ZonaServicioIface zonaServicio) {
        this.zonaServicio = zonaServicio;
    }
    
    public void listar(){
        super.setAccion(ACCION_LISTAR);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getZonaServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getZonaServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getZonaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getZonaServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getZonaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getZonaServicio().Accion(this);
        procesoFinal();
    }
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getZonaServicio().Accion(this);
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
                    RequestContext.getCurrentInstance().update("frmZonas");
                    break;
            }
            refrescar();
        }
        generarMensajes();        
    }
}
