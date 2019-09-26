/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.reporteador.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.reporteador.Informe;
import com.saviasaludeps.intrasavia.web.reporteador.servicio.VisualizacionServicioIface;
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
public class VisualizacionBean extends Url {

    private VisualizacionServicioIface visualizacionServicio;
    private Informe objeto;
    private List<Informe> registros;
    private LazyDataModel<Informe> lazyRegistros;

    public VisualizacionBean() {
        this.objeto = new Informe();
        Modulo _mod = super.validarModulo(Modulo.ID_VISUALIZACION);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(_mod);
            lazyRegistros = new LazyDataModel<Informe>() {

                private List<Informe> lista;

                @Override
                public List<Informe> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(Informe objeto) {
                    return objeto.getId();
                }

                @Override
                public Informe getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (Informe objeto : lista) {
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

    public Informe getObjeto() {
        return objeto;
    }

    public void setObjeto(Informe objeto) {
        this.objeto = objeto;
    }

    public List<Informe> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Informe> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Informe> getLazyRegistros() {
        return lazyRegistros;
    }

    public void setLazyRegistros(LazyDataModel<Informe> lazyRegistros) {
        this.lazyRegistros = lazyRegistros;
    }

    public VisualizacionServicioIface getVisualizacionServicio() {
        return visualizacionServicio;
    }

    public void setVisualizacionServicio(VisualizacionServicioIface visualizacionServicio) {
        this.visualizacionServicio = visualizacionServicio;
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getVisualizacionServicio().Accion(this);
        procesoFinal();
    }

    public void listado(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_2);
        getVisualizacionServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmListado:panelListado");
        RequestContext.getCurrentInstance().execute("PF('dialogoListado').show()");
        procesoFinal();
    }

    public void extraccion(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_3);
        getVisualizacionServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmExtracion:panelExtraccion");
        RequestContext.getCurrentInstance().execute("PF('dialogoExtraccion').show()");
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
                    RequestContext.getCurrentInstance().update("frmVisualizaciones");
                    break;
            }
        }
        generarMensajes();
    }

}
