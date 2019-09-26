/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.reporteador.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.web.reporteador.servicio.BaseDatosServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import java.util.Map;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class BaseDatosBean extends Url {

    private BaseDatosServicioIface baseDatosServicio;
    private BaseDatos objeto;
    private List<BaseDatos> registros;
    private LazyDataModel<BaseDatos> lazyBaseDatos;

    public BaseDatosBean() {
        this.objeto = new BaseDatos();
        Modulo _mod = super.validarModulo(Modulo.ID_BASES_DATOS);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(_mod);
            lazyBaseDatos = new LazyDataModel<BaseDatos>() {

                private List<BaseDatos> lista;

                @Override
                public List<BaseDatos> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(BaseDatos objeto) {
                    return objeto.getId();
                }

                @Override
                public BaseDatos getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (BaseDatos objeto : lista) {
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

    public BaseDatos getObjeto() {
        return objeto;
    }

    public void setObjeto(BaseDatos objeto) {
        this.objeto = objeto;
    }

    public List<BaseDatos> getRegistros() {
        return registros;
    }

    public void setRegistros(List<BaseDatos> registros) {
        this.registros = registros;
    }

    public LazyDataModel<BaseDatos> getLazyBaseDatos() {
        return lazyBaseDatos;
    }

    public void setLazyBaseDatos(LazyDataModel<BaseDatos> lazyBaseDatos) {
        this.lazyBaseDatos = lazyBaseDatos;
    }

    public BaseDatosServicioIface getBaseDatosServicio() {
        return baseDatosServicio;
    }

    public void setBaseDatosServicio(BaseDatosServicioIface baseDatosServicio) {
        this.baseDatosServicio = baseDatosServicio;
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getBaseDatosServicio().Accion(this);
        procesoFinal();
    }

    public void probar() {

    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getBaseDatosServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getBaseDatosServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getBaseDatosServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");            
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getBaseDatosServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void probarModificar() {
        probar();
        modificar();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getBaseDatosServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getBaseDatosServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                case Url.ACCION_LISTAR:
                    RequestContext.getCurrentInstance().update("frmBasesDatos");
                    break;
            }
        }
        generarMensajes();
    }

}
