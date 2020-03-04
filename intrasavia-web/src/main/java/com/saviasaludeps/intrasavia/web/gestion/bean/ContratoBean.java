/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.gestion.Contrato;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.web.gestion.servicio.ContratoServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.PropApl;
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
public class ContratoBean extends Url {

    private ContratoServicioIface vendedorServicio;
    private Contrato objeto;
    private List<Contrato> registros;
    private LazyDataModel<Contrato> lazyContrato;

    private List<Area> listaAreas;
    private HashMap<Integer, Area> hashAreas;
    private List<Proveedor> listaProveedores;
    private HashMap<Integer, Proveedor> hashProveedores;
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;

    public ContratoBean() {
        this.objeto = new Contrato();
        Modulo mod = super.validarModulo(Modulo.ID_CONTRATOS);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyContrato = new LazyDataModel<Contrato>() {

                private List<Contrato> vendedores;

                @Override
                public List<Contrato> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(Contrato vendedor) {
                    return vendedor.getId();
                }

                @Override
                public Contrato getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (Contrato vendedor : vendedores) {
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
        getContratoServicio().cargaInial(this);
        listar();
    }

    public Contrato getObjeto() {
        return objeto;
    }

    public void setObjeto(Contrato objeto) {
        this.objeto = objeto;
    }

    public List<Contrato> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Contrato> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Contrato> getLazyContrato() {
        return lazyContrato;
    }

    public void setLazyContrato(LazyDataModel<Contrato> lazyContrato) {
        this.lazyContrato = lazyContrato;
    }

    public ContratoServicioIface getVendedorServicio() {
        return vendedorServicio;
    }

    public void setVendedorServicio(ContratoServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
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

    public ContratoServicioIface getContratoServicio() {
        return vendedorServicio;
    }

    public void setContratoServicio(ContratoServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getContratoServicio().Accion(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        getContratoServicio().Accion(this);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getContratoServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getContratoServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getContratoServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getContratoServicio().Accion(this);
        if (getObjeto().getProveedor() != null) {
            getObjeto().setProveedor(getHashProveedores().get(getObjeto().getProveedor().getId()));
        }
        if (getObjeto().getPersona() != null) {
            getObjeto().setPersona(getHashPersonas().get(getObjeto().getPersona().getId()));
        }
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getContratoServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getContratoServicio().Accion(this);
        procesoFinal();
    }
    
    public void listarAdjuntos() {
        super.setAccion(Url.ACCION_ADICIONAL_1);
        super.setDoAccion(Url.ACCION_LISTAR);
        getContratoServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmContratos");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();
    }

}
