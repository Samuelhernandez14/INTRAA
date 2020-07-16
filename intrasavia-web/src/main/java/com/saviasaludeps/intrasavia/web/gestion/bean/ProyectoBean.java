/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.web.gestion.servicio.ProyectoServicioIface;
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
public class ProyectoBean extends Url {

    private ProyectoServicioIface vendedorServicio;
    private Proyecto objeto;
    private List<Proyecto> registros;
    private LazyDataModel<Proyecto> lazyProyecto;

    private List<Contrato> listaContratos;
    private HashMap<Integer, Contrato> hashContratos;
    private List<Area> listaAreas;
    private HashMap<Integer, Area> hashAreas;
    private List<Proveedor> listaProveedores;
    private HashMap<Integer, Proveedor> hashProveedores;
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;

    public ProyectoBean() {
        this.objeto = new Proyecto();
        Modulo mod = super.validarModulo(Modulo.ID_PROYECTOS);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyProyecto = new LazyDataModel<Proyecto>() {

                private List<Proyecto> vendedores;

                @Override
                public List<Proyecto> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(Proyecto vendedor) {
                    return vendedor.getId();
                }

                @Override
                public Proyecto getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (Proyecto vendedor : vendedores) {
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
        if (super.isAccionAdicional1()) {
            Persona persona = new Persona();
            if (persona == null) {
                super.getParamConsulta().setAreaId(0);
            } else {
                super.getParamConsulta().setAreaId(persona.getArea().getId());
            }
        } else {
            super.getParamConsulta().setAreaId(null);
        }
        getProyectoServicio().cargaInial(this);
    }

    public Proyecto getObjeto() {
        return objeto;
    }

    public void setObjeto(Proyecto objeto) {
        this.objeto = objeto;
    }

    public List<Proyecto> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Proyecto> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Proyecto> getLazyProyecto() {
        return lazyProyecto;
    }

    public void setLazyProyecto(LazyDataModel<Proyecto> lazyProyecto) {
        this.lazyProyecto = lazyProyecto;
    }

    public ProyectoServicioIface getVendedorServicio() {
        return vendedorServicio;
    }

    public void setVendedorServicio(ProyectoServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public List<Contrato> getListaContratos() {
        return listaContratos;
    }

    public void setListaContratos(List<Contrato> listaContratos) {
        this.listaContratos = listaContratos;
    }

    public HashMap<Integer, Contrato> getHashContratos() {
        return hashContratos;
    }

    public void setHashContratos(HashMap<Integer, Contrato> hashContratos) {
        this.hashContratos = hashContratos;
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

    public List<Persona> getListaPersonas() {
        return listaPersonas;
    }

    public void setListaPersonas(List<Persona> listaPersonas) {
        this.listaPersonas = listaPersonas;
    }

    public HashMap<Integer, Persona> getHashPersonas() {
        return hashPersonas;
    }

    public void setHashPersonas(HashMap<Integer, Persona> hashPersonas) {
        this.hashPersonas = hashPersonas;
    }

    public ProyectoServicioIface getProyectoServicio() {
        return vendedorServicio;
    }

    public void setProyectoServicio(ProyectoServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getProyectoServicio().Accion(this);
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getProyectoServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getProyectoServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getProyectoServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getProyectoServicio().Accion(this);
        if (getObjeto().getProveedor() != null) {
            getObjeto().setProveedor(getHashProveedores().get(getObjeto().getProveedor().getId()));
        }
        if (getObjeto().getArea() != null) {
            getObjeto().setArea(getHashAreas().get(getObjeto().getArea().getId()));
        }
        if (getObjeto().getPersona() != null) {
            getObjeto().setPersona(getHashPersonas().get(getObjeto().getPersona().getId()));
        }
        
        if (getObjeto().getContrato() != null) {
            getObjeto().setContrato(getHashContratos().get(getObjeto().getContrato().getId()));
        }
        
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getProyectoServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getProyectoServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                    break;
                case Url.ACCION_MODIFICAR:
                    RequestContext.getCurrentInstance().update("frmProyectos");
                    break;
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmProyectos");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();
    }

}
