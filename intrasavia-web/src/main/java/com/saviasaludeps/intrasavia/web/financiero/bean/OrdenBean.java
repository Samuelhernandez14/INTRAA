/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.financiero.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.financiero.Orden;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
//import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.web.financiero.servicio.OrdenServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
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
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class OrdenBean extends Url {

    private OrdenServicioIface ordenServicio;
    private Orden objeto;
    private List<Orden> registros;
    private LazyDataModel<Orden> lazyOrden;

    private List<Area> listaAreas;
    private HashMap<Integer, Area> hashAreas;
    private List<Proveedor> listaProveedores;
    private HashMap<Integer, Proveedor> hashProveedores;
//    private List<Persona> listaPersonas;
//    private HashMap<Integer, Persona> hashPersonas;
    //Maestros
    private HashMap<Integer, Maestro> hashMaeTiposOrden;
    private List<Maestro> listaMaeTiposOrden;
    private HashMap<Integer, Maestro> hashMaeTiposActa;
    private List<Maestro> listaMaeTiposActa;
    private HashMap<Integer, Maestro> hashMaeUnidades;
    private List<Maestro> listaMaeUnidades;

    public OrdenBean() {
        this.objeto = new Orden();
        Modulo mod = super.validarModulo(Modulo.ID_FINANCIERO_ORDENES);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyOrden = new LazyDataModel<Orden>() {

                private List<Orden> vendedores;

                @Override
                public List<Orden> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(Orden vendedor) {
                    return vendedor.getId();
                }

                @Override
                public Orden getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (Orden vendedor : vendedores) {
                        if (id.equals(vendedor.getId())) {
                            return vendedor;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getOrdenServicio().cargaInial(this);
        listar();
    }

    public Orden getObjeto() {
        return objeto;
    }

    public void setObjeto(Orden objeto) {
        this.objeto = objeto;
    }

    public List<Orden> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Orden> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Orden> getLazyOrden() {
        return lazyOrden;
    }

    public void setLazyOrden(LazyDataModel<Orden> lazyOrden) {
        this.lazyOrden = lazyOrden;
    }

    public OrdenServicioIface getOrdenServicio() {
        return ordenServicio;
    }

    public void setOrdenServicio(OrdenServicioIface ordenServicio) {
        this.ordenServicio = ordenServicio;
    }

    public List<Area> getListaAreas() {
        return listaAreas;
    }

    public void setListaAreas(List<Area> listaAreas) {
        this.listaAreas = listaAreas;
    }

    public HashMap<Integer, Area> getHashAreas() {
        return hashAreas;
    }

    public void setHashAreas(HashMap<Integer, Area> hashAreas) {
        this.hashAreas = hashAreas;
    }

    public List<Proveedor> getListaProveedores() {
        return listaProveedores;
    }

    public void setListaProveedores(List<Proveedor> listaProveedores) {
        this.listaProveedores = listaProveedores;
    }

    public HashMap<Integer, Proveedor> getHashProveedores() {
        return hashProveedores;
    }

    public void setHashProveedores(HashMap<Integer, Proveedor> hashProveedores) {
        this.hashProveedores = hashProveedores;
    }

//    public List<Persona> getListaPersonas() {
//        return listaPersonas;
//    }
//
//    public void setListaPersonas(List<Persona> listaPersonas) {
//        this.listaPersonas = listaPersonas;
//    }
//
//    public HashMap<Integer, Persona> getHashPersonas() {
//        return hashPersonas;
//    }
//
//    public void setHashPersonas(HashMap<Integer, Persona> hashPersonas) {
//        this.hashPersonas = hashPersonas;
//    }

    public HashMap<Integer, Maestro> getHashMaeTiposOrden() {
        return hashMaeTiposOrden;
    }
    
    public String getTipoOrden(int id) {
        try {
            return hashMaeTiposOrden.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }
    
    public void setHashMaeTiposOrden(HashMap<Integer, Maestro> hashMaeTiposOrden) {
        this.hashMaeTiposOrden = hashMaeTiposOrden;
    }

    public List<Maestro> getListaMaeTiposOrden() {
        return listaMaeTiposOrden;
    }

    public void setListaMaeTiposOrden(List<Maestro> listaMaeTiposOrden) {
        this.listaMaeTiposOrden = listaMaeTiposOrden;
    }

    public HashMap<Integer, Maestro> getHashMaeTiposActa() {
        return hashMaeTiposActa;
    }
    
    public String getTipoActa(int id) {
        try {
            return hashMaeTiposActa.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public void setHashMaeTiposActa(HashMap<Integer, Maestro> hashMaeTiposActa) {
        this.hashMaeTiposActa = hashMaeTiposActa;
    }

    public List<Maestro> getListaMaeTiposActa() {
        return listaMaeTiposActa;
    }

    public void setListaMaeTiposActa(List<Maestro> listaMaeTiposActa) {
        this.listaMaeTiposActa = listaMaeTiposActa;
    }

    public HashMap<Integer, Maestro> getHashMaeUnidades() {
        return hashMaeUnidades;
    }
    
    public String getUnidad(int id) {
        try {
            return hashMaeUnidades.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public void setHashMaeUnidades(HashMap<Integer, Maestro> hashMaeUnidades) {
        this.hashMaeUnidades = hashMaeUnidades;
    }

    public List<Maestro> getListaMaeUnidades() {
        return listaMaeUnidades;
    }

    public void setListaMaeUnidades(List<Maestro> listaMaeUnidades) {
        this.listaMaeUnidades = listaMaeUnidades;
    }
    

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getOrdenServicio().Accion(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        getOrdenServicio().Accion(this);
        procesoFinal();
    }

    public void ver(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_VER);
        getOrdenServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getOrdenServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getOrdenServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_EDITAR);
        getOrdenServicio().Accion(this);
        if (getObjeto().getProveedor() != null) {
            getObjeto().setProveedor(getHashProveedores().get(getObjeto().getProveedor().getId()));
        }
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getOrdenServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_BORRAR);
        getOrdenServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmOrdenes");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();
    }

}
