/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.reporteador.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.dominio.reporteador.Campo;
import com.saviasaludeps.intrasavia.dominio.reporteador.Informe;
import com.saviasaludeps.intrasavia.web.reporteador.servicio.InformeServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import java.util.Map;
import java.util.Objects;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import org.primefaces.event.RowEditEvent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class InformeBean extends Url {

    private InformeServicioIface informeServicio;
    private Informe objeto;
    private List<Informe> registros;
    private LazyDataModel<Informe> lazyInforme;    
    
    private List<BaseDatos> listaBasesDatos;

    public InformeBean() {
        this.objeto = new Informe();
        Modulo _mod = super.validarModulo(Modulo.ID_INFORMES);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(_mod);
            lazyInforme = new LazyDataModel<Informe>() {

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

    public LazyDataModel<Informe> getLazyInforme() {
        return lazyInforme;
    }

    public void setLazyInforme(LazyDataModel<Informe> lazyInforme) {
        this.lazyInforme = lazyInforme;
    }

    public List<BaseDatos> getListaBasesDatos() {
        return listaBasesDatos;
    }

    public void setListaBasesDatos(List<BaseDatos> listaBasesDatos) {
        this.listaBasesDatos = listaBasesDatos;
    }

    public InformeServicioIface getInformeServicio() {
        return informeServicio;
    }

    public void setInformeServicio(InformeServicioIface informeServicio) {
        this.informeServicio = informeServicio;
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getInformeServicio().Accion(this);
        procesoFinal();
    }

    public void probar() {

    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getInformeServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getInformeServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void generar() {
        super.setAccion(ACCION_ADICIONAL_1);
        getInformeServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmGenerar:panelGenerar");
        RequestContext.getCurrentInstance().update("frmGenerar:panelGenerar");
        RequestContext.getCurrentInstance().execute("PF('dialogoGenerar').show()");
        procesoFinal();
    }

    public void probarGuardar() {
        probar();
        guardar();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getInformeServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
            RequestContext.getCurrentInstance().update("frmInformes");
            //Pasar a EDITAR
            super.setAccion(ACCION_EDITAR);
            getInformeServicio().Accion(this);
            RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
            RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getInformeServicio().Accion(this);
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
        getInformeServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getInformeServicio().Accion(this);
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
                    RequestContext.getCurrentInstance().update("frmInformes");
                    break;
            }
        }
        generarMensajes();
    }

    public void borrarCampo(Integer id, String nombre) {
        for (int i = 0; i < getObjeto().getListaCampos().size(); i++) {
            Campo campo = getObjeto().getListaCampos().get(i);
            if (id == null && (nombre == null || nombre.equals(""))) {
                if (campo.getId() == null && (campo.getNombre() == null || campo.getNombre().equals(""))) {
                    getObjeto().getListaCampos().remove(i);
                    i--;
                }
            } else {
                if (id != null) {
                    if (Objects.equals(campo.getId(), id)) {
                        getObjeto().getListaCampos().remove(i);
                        break;
                    }
                } else {
                    if (campo.getNombre().equals(nombre)) {
                        getObjeto().getListaCampos().remove(i);
                        break;
                    }
                }
            }
        }
    }

    public void nuevoCampo() {
        Campo campo = new Campo();
        getObjeto().getListaCampos().add(campo);
    }

    public void modificarCampo(RowEditEvent event) {
        for (Campo campo : getObjeto().getListaCampos()) {
            int nuevos = 0;
            if (campo.getId() == null && (campo.getNombre() == null || campo.getNombre().equals(""))) {
                nuevos++;
            }
            if (nuevos > 1) {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "MENSAJE", "No se puede crear un nuevo campo"));
            }
        }
//        FacesMessage msg = new FacesMessage("Car Edited", ((Campo) event.getObject()).getId());
//        FacesContext.getCurrentInstance().addMessage(null, msg);
    }

    public void cancelarCampo(RowEditEvent event) {
//        FacesMessage msg = new FacesMessage("Edit Cancelled", ((Campo) event.getObject()).getId());
//        FacesContext.getCurrentInstance().addMessage(null, msg);
    }

}
