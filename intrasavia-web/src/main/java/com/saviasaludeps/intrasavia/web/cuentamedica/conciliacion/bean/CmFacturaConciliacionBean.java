/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean;


import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmFactura;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio.CmFacturaConciliacionServicioIface;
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
public final class CmFacturaConciliacionBean extends Url {

    private CmFacturaConciliacionServicioIface cmFacturaConciliacionServicio;
    private CmFactura objeto;
    private List<CmFactura> registros;
    private LazyDataModel<CmFactura> lazyRegistro;

    private HashMap<Integer, Ubicacion> ubicacionesRecursiva;
    private boolean habilitarBusquedaMuliUsuario;

    public CmFacturaConciliacionBean() {
        this.objeto = new CmFactura();
        Modulo mod = super.validarModulo(Modulo.ID_FACTURA_CONCILIACIONES);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            lazyRegistro = new LazyDataModel<CmFactura>() {

                private List<CmFactura> lista;

                @Override
                public List<CmFactura> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(CmFactura caso) {
                    return caso.getId();
                }

                @Override
                public CmFactura getRowData(String personaId) {
                    Integer id = Integer.valueOf(personaId);
                    for (CmFactura cmFactura : lista) {
                        if (id.equals(cmFactura.getId())) {
                            return cmFactura;
                        }
                    }
                    return null;
                }
            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getCmFacturaConciliacionServicio().cargaInial(this);
        listar();
    }

    public CmFacturaConciliacionServicioIface getCmFacturaConciliacionServicio() {
        return cmFacturaConciliacionServicio;
    }

    public void setCmFacturaConciliacionServicio(CmFacturaConciliacionServicioIface cmFacturaConciliacionServicio) {
        this.cmFacturaConciliacionServicio = cmFacturaConciliacionServicio;
    }

   
    public CmFactura getObjeto() {
        return objeto;
    }

    public void setObjeto(CmFactura objeto) {
        this.objeto = objeto;
    }

    public LazyDataModel<CmFactura> getLazyRegistro() {
        return lazyRegistro;
    }

    public void setLazyRegistro(LazyDataModel<CmFactura> lazyRegistro) {
        this.lazyRegistro = lazyRegistro;
    }

    public List<CmFactura> getRegistros() {
        return registros;
    }

    public void setRegistros(List<CmFactura> registros) {
        this.registros = registros;
    }

    public HashMap<Integer, Ubicacion> getUbicacionesRecursiva() {
        return ubicacionesRecursiva;
    }

    public void setUbicacionesRecursiva(HashMap<Integer, Ubicacion> ubicacionesRecursiva) {
        this.ubicacionesRecursiva = ubicacionesRecursiva;
    }

    public boolean getHabilitarBusquedaMuliUsuario() {
        return habilitarBusquedaMuliUsuario;
    }

    public void setHabilitarBusquedaMuliUsuario(boolean habilitarBusquedaMuliUsuario) {
        this.habilitarBusquedaMuliUsuario = habilitarBusquedaMuliUsuario;
    }
    

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getCmFacturaConciliacionServicio().Accion(this);
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getCmFacturaConciliacionServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {

        super.setAccion(ACCION_CREAR);
        getCmFacturaConciliacionServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear");
        RequestContext.getCurrentInstance().update("frmCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getCmFacturaConciliacionServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
    }

    public void editar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_EDITAR);
        getCmFacturaConciliacionServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getCmFacturaConciliacionServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_BORRAR);
        getCmFacturaConciliacionServicio().Accion(this);
        procesoFinal();
    }

    public void gestionar(int id) {
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_LISTAR);
        getObjeto().setId(id);
        getCmFacturaConciliacionServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmGestionar");
        RequestContext.getCurrentInstance().update("frmGestionar");
        RequestContext.getCurrentInstance().execute("PF('dialogoGestionar').show()");
        procesoFinal();
    }

    public void crearGestion() {
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_CREAR);
        getCmFacturaConciliacionServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrearGestion");
        RequestContext.getCurrentInstance().update("frmCrearGestion");

        procesoFinal();
    }

    public void guardarGestion() {
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_GUARDAR);
        getCmFacturaConciliacionServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrearGestion').hide();");
            RequestContext.getCurrentInstance().reset("frmGestionar");
            RequestContext.getCurrentInstance().update("frmGestionar");
        }
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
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
                    RequestContext.getCurrentInstance().update("frmSolicitudes");
                    break;
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_ADICIONAL_2:
                    switch (getDoAccion()) {
                        case Url.ACCION_LISTAR:
                            crearLog("Gestionar", "Lista de Registro");
                            break;
                        case Url.ACCION_CREAR:
                            crearLog("Crear Gestión", "Creación de Registro");
                            break;
                    }
                    RequestContext.getCurrentInstance().update("frmSolicitudes");
                    break;
            }
        }
        generarMensajes();
    }
    
    public void habilitarBusquedaUsuarioMultiple(){
        RequestContext.getCurrentInstance().reset("frmConciliaciones");
        RequestContext.getCurrentInstance().update("frmConciliaciones"); 
    }

}
