/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.dailys.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyRegistro;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyTarea;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.web.dailys.servicio.DailyRegistroServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.PrimeFaces;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

/**
 *
 * @author AYPUERTA03-0347
 */
@ManagedBean
@ViewScoped
public class DailyRegistroBean extends Url {

    private DailyRegistroServicioIface controlador;
    private DailyRegistro objeto;
    private List<DailyRegistro> registros;
    private LazyDataModel<DailyRegistro> lazyRegistro;

    // Tareas 
    private ParamConsulta paramConsultaTareas;
    private List<DailyTarea> listaTareas;
    private HashMap<Integer, DailyTarea> hashTareas;
    private LazyDataModel<DailyTarea> lazyTarea;
    private DailyTarea dailyTarea;

    public DailyRegistroBean() {
        this.objeto = new DailyRegistro();
        Modulo mod = super.validarModulo(Modulo.ID_DAILY_REGISTROS);
        if (mod == null || getConexion().getUsuario().getPersona() == null || (getConexion().getUsuario().getPersona().isModProyectos() == false)) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());

            lazyRegistro = new LazyDataModel<DailyRegistro>() {
                private List<DailyRegistro> registros;

                @Override
                public int count(Map<String, FilterMeta> filterBy) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<DailyRegistro> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    registros = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return registros;
                }

            };

            lazyTarea = new LazyDataModel<DailyTarea>() {
                private List<DailyTarea> listaTareas;

                @Override
                public int count(Map<String, FilterMeta> filterBy) {
                    throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
                }

                @Override
                public List<DailyTarea> load(int first, int pageSize, Map<String, SortMeta> sortBy, Map<String, FilterMeta> filterBy) {
                    throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
                }

            };

        }
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getDailyRegistroServicio().Accion(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }
    
    public void crear(){
        super.setAccion(Url.ACCION_CREAR);
    }

    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    break;
                case Url.ACCION_GUARDAR:
                    PrimeFaces.current().ajax().update("frmRegistros");
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmRegistros");
                    break;
            }
        }
        generarMensajes();
    }

    public DailyRegistroServicioIface getDailyRegistroServicio() {
        return controlador;
    }

    public void setDailyRegistroServicio(DailyRegistroServicioIface dailyRegistroServicio) {
        this.controlador = dailyRegistroServicio;
    }

    public DailyRegistroServicioIface getControlador() {
        return controlador;
    }

    public void setControlador(DailyRegistroServicioIface controlador) {
        this.controlador = controlador;
    }

    public DailyRegistro getObjeto() {
        return objeto;
    }

    public void setObjeto(DailyRegistro objeto) {
        this.objeto = objeto;
    }

    public List<DailyRegistro> getRegistros() {
        return registros;
    }

    public void setRegistros(List<DailyRegistro> registros) {
        this.registros = registros;
    }

    public LazyDataModel<DailyRegistro> getLazyRegistro() {
        return lazyRegistro;
    }

    public void setLazyRegistro(LazyDataModel<DailyRegistro> lazyRegistro) {
        this.lazyRegistro = lazyRegistro;
    }

    public ParamConsulta getParamConsultaTareas() {
        return paramConsultaTareas;
    }

    public void setParamConsultaTareas(ParamConsulta paramConsultaTareas) {
        this.paramConsultaTareas = paramConsultaTareas;
    }

    public List<DailyTarea> getListaTareas() {
        return listaTareas;
    }

    public void setListaTareas(List<DailyTarea> listaTareas) {
        this.listaTareas = listaTareas;
    }

    public HashMap<Integer, DailyTarea> getHashTareas() {
        return hashTareas;
    }

    public void setHashTareas(HashMap<Integer, DailyTarea> hashTareas) {
        this.hashTareas = hashTareas;
    }

    public LazyDataModel<DailyTarea> getLazyTarea() {
        return lazyTarea;
    }

    public void setLazyTarea(LazyDataModel<DailyTarea> lazyTarea) {
        this.lazyTarea = lazyTarea;
    }

    public DailyTarea getDailyTarea() {
        return dailyTarea;
    }

    public void setDailyTarea(DailyTarea dailyTarea) {
        this.dailyTarea = dailyTarea;
    }

}
