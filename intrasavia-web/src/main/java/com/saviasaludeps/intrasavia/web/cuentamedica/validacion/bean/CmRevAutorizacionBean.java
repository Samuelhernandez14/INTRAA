/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.validacion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.validacion.CmRevAutorizacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.validacion.CmRevEntrega;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import com.saviasaludeps.intrasavia.web.cuentamedica.validacion.servicio.CmRevAutorizacionServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import org.primefaces.PrimeFaces;
import org.primefaces.model.FilterMeta;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class CmRevAutorizacionBean extends Url implements Serializable {

    private CmRevAutorizacionServicioIface cmRevAutorizacionServicio;
    private CmRevAutorizacion objeto;
    private List<CmRevAutorizacion> registros;
    private LazyDataModel<CmRevAutorizacion> lazyObjetos;
    private CmRevEntrega entrega;

    public CmRevAutorizacionBean() {
        this.objeto = new CmRevAutorizacion();
        Modulo mod = super.validarModulo(Modulo.ID_CM_REV_AUTORIZACIONES);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyObjetos = new LazyDataModel<CmRevAutorizacion>() {

                private List<CmRevAutorizacion> vendedores;

                @Override
                public List<CmRevAutorizacion> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    vendedores = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return vendedores;
                }

                @Override
                public Object getRowKey(CmRevAutorizacion vendedor) {
                    return vendedor.getId();
                }

                @Override
                public CmRevAutorizacion getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (CmRevAutorizacion vendedor : vendedores) {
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
        getCmRevAutorizacionServicio().cargaInial(this);
        listar();
    }

    public CmRevAutorizacion getObjeto() {
        return objeto;
    }

    public void setObjeto(CmRevAutorizacion objeto) {
        this.objeto = objeto;
    }

    public List<CmRevAutorizacion> getRegistros() {
        return registros;
    }

    public void setRegistros(List<CmRevAutorizacion> registros) {
        this.registros = registros;
    }

    public LazyDataModel<CmRevAutorizacion> getLazyObjetos() {
        return lazyObjetos;
    }

    public void setLazObjetos(LazyDataModel<CmRevAutorizacion> lazyObjetos) {
        this.lazyObjetos = lazyObjetos;
    }

    public CmRevEntrega getEntrega() {
        return entrega;
    }

    public void setEntrega(CmRevEntrega entrega) {
        this.entrega = entrega;
    }

    public CmRevAutorizacionServicioIface getCmRevAutorizacionServicio() {
        return cmRevAutorizacionServicio;
    }

    public void setCmRevAutorizacionServicio(CmRevAutorizacionServicioIface cmRevAutorizacionServicio) {
        this.cmRevAutorizacionServicio = cmRevAutorizacionServicio;
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getCmRevAutorizacionServicio().Accion(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
//        getCmRevAutorizacionServicio().Accion(this);
        procesoFinal();
    }

    public void ver(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_VER);
        getCmRevAutorizacionServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmVer");
        PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crearEntrega(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_CREAR);
        getCmRevAutorizacionServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmEntregar");
        PrimeFaces.current().executeScript("PF('dialogoEntregar').show()");
        procesoFinal();
    }

    public void guardarEntrega() {
        if (getObjeto().getCantidadPermitida() > getObjeto().getCantidadRecibida()) {
            super.setAccion(ACCION_ADICIONAL_1);
            super.setDoAccion(ACCION_GUARDAR);
            getCmRevAutorizacionServicio().Accion(this);
        }else{
            addError("Ha superado la cantidad de entregas permitida");
        }
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEntregar').hide();");
        }
        procesoFinal();
    }

    public void borrarEntrega(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_ADICIONAL_2);
        getCmRevAutorizacionServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                case Url.ACCION_ADICIONAL_1:
                case Url.ACCION_ADICIONAL_2:
                    PrimeFaces.current().ajax().update("frmAutorizaciones");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();
    }

}
