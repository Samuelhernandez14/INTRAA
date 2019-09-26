/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.facturacion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Perfil;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.facturacion.FeFactura;
import com.saviasaludeps.intrasavia.dominio.facturacion.FeProveedor;
import com.saviasaludeps.intrasavia.web.facturacion.servicio.FeFacturaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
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
public class FeFacturaBean extends Url {

    private FeFacturaServicioIface feFacturaServicio;
    private FeFactura objeto;
    private List<FeFactura> registros;
    private LazyDataModel<FeFactura> lazyFactura;

    private List<FeProveedor> listaProveedores;
    private HashMap<Integer, FeProveedor> hashProveedores;

    public FeFacturaBean() {
        this.objeto = new FeFactura();
        Modulo _mod = super.validarModulo(Modulo.ID_FE_FACTURAS);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(_mod);
            lazyFactura = new LazyDataModel<FeFactura>() {

                private List<FeFactura> lista;

                @Override
                public List<FeFactura> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(FeFactura objeto) {
                    return objeto.getId();
                }

                @Override
                public FeFactura getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (FeFactura objeto : lista) {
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
        getFeFacturaServicio().cargaInicial(this);
        listar();
    }

    public FeFactura getObjeto() {
        return objeto;
    }

    public void setObjeto(FeFactura objeto) {
        this.objeto = objeto;
    }

    public List<FeFactura> getRegistros() {
        return registros;
    }

    public void setRegistros(List<FeFactura> registros) {
        this.registros = registros;
    }

    public LazyDataModel<FeFactura> getLazyFactura() {
        return lazyFactura;
    }

    public void setLazyFactura(LazyDataModel<FeFactura> lazyFactura) {
        this.lazyFactura = lazyFactura;
    }

    public List<FeProveedor> getListaProveedores() {
        return listaProveedores;
    }

    public void setListaProveedores(List<FeProveedor> listaProveedores) {
        this.listaProveedores = listaProveedores;
    }

    public HashMap<Integer, FeProveedor> getHashProveedores() {
        return hashProveedores;
    }

    public void setHashProveedores(HashMap<Integer, FeProveedor> hashProveedores) {
        this.hashProveedores = hashProveedores;
    }

    public FeFacturaServicioIface getFeFacturaServicio() {
        return feFacturaServicio;
    }

    public void setFeFacturaServicio(FeFacturaServicioIface feFacturaServicio) {
        this.feFacturaServicio = feFacturaServicio;
    }

    public void listar() {
        super.setAccion(ACCION_LISTAR);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getFeFacturaServicio().Accion(this);
        if (getObjeto().getFeProveedor()!= null) {
            getObjeto().setFeProveedor(getHashProveedores().get(getObjeto().getFeProveedor().getId()));
        }
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getFeFacturaServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getFeFacturaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getFeFacturaServicio().Accion(this);
        if (getObjeto().getFeProveedor()!= null) {
            getObjeto().setFeProveedor(getHashProveedores().get(getObjeto().getFeProveedor().getId()));
        }
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getFeFacturaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getFeFacturaServicio().Accion(this);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getFeFacturaServicio().Accion(this);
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
                    RequestContext.getCurrentInstance().update("frmFacturas");
                    break;
            }
//            refrescar();
        }
        generarMensajes();
    }

}
