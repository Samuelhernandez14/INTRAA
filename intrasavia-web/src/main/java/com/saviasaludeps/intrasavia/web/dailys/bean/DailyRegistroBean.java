/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.dailys.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyDailys;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyDia;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyRegistro;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyTarea;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.web.dailys.servicio.DailyRegistroServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import org.primefaces.PrimeFaces;
import org.primefaces.event.CellEditEvent;
import org.primefaces.event.RowEditEvent;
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

    // Dailys 
    private ParamConsulta paramConsultaDailys;
    private List<DailyDailys> listaDailys;
    private HashMap<Integer, DailyDailys> hashDailys;
    private LazyDataModel<DailyDailys> lazyDailys;
    private DailyDailys dailyDailys;
    private int dailySeleccionado;

    // Dias
    private ParamConsulta paramConsultaDias;
    private List<DailyDia> listaDias;
    private HashMap<Integer, DailyDia> hashDias;
    private LazyDataModel<DailyDia> lazyDias;
    private DailyDia dailyDias;
    private int diaSeleccionado;

    // Boton agregar registro
    private boolean agregarRegistro = false;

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
                public int count(Map<String, FilterMeta> filtros) {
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
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<DailyTarea> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescarTareas();
                    listaTareas = getListaTareas();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return listaTareas;
                }

            };

            lazyDailys = new LazyDataModel<DailyDailys>() {
                private List<DailyDailys> listaDailys;

                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<DailyDailys> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescarDailys();
                    listaDailys = getListaDailys();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return listaDailys;
                }

            };

            lazyDias = new LazyDataModel<DailyDia>() {
                private List<DailyDia> listaDias;

                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<DailyDia> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescarDias();
                    listaDias = getListaDias();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return listaDias;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getDailyRegistroServicio().cargaInial(this);
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getDailyRegistroServicio().Accion(this);
    }

    public void refrescarDias() {
        super.setAccion(Url.ACCION_LISTAR);
        super.setDoAccion(ACCION_ADICIONAL_2);
        getDailyRegistroServicio().Accion(this);
    }

    public void refrescarDailys() {
        super.setAccion(Url.ACCION_LISTAR);
        super.setDoAccion(ACCION_ADICIONAL_1);

        getDailyRegistroServicio().Accion(this);
    }

    public void refrescarTareas() {
        super.setAccion(Url.ACCION_LISTAR);
        super.setDoAccion(ACCION_ADICIONAL_3);
        getDailyRegistroServicio().Accion(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public void crear() {
        super.setAccion(Url.ACCION_CREAR);
    }

    public void onRowEdit(RowEditEvent<DailyRegistro> event) {
        Object oldRegistro = event.getObject();
        FacesMessage msg = new FacesMessage("Registro editado", String.valueOf(event.getObject().getId()));
        FacesContext.getCurrentInstance().addMessage(null, msg);
    }

    public void onAddNew() {
        DailyTarea registroNuevo = new DailyTarea();
        registroNuevo.setNombre("Tarea Nueva");
        DailyRegistro newRegistro = new DailyRegistro();
        newRegistro.setPendienteGuardar(true);
        newRegistro.setDailyDia(new DailyDia());
        newRegistro.setFechaHoraCrea(new Date());
        newRegistro.setHace(registroNuevo);
        newRegistro.setHice(registroNuevo);
        newRegistro.setImpedimento(null);
        newRegistro.setTipo(0);
        newRegistro.setUsuario(super.getConexion().getUsuario());
        registros.add(newRegistro);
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

    /* ---------------------
    -- METODOS AUXILIARES --
    ------------------------
     */
    public void onDailyChange() {
        refrescarDias();
        validarDailyYDia();

    }

    public void onDiaChange() {
        validarDailyYDia();
    }

    public void validarDailyYDia() {
        if (diaSeleccionado != 0 && dailySeleccionado != 0) {
            agregarRegistro = true;
            PrimeFaces.current().ajax().update("frmRegistros:mensajeWrapper");

            refrescar();
        } else {
            agregarRegistro = false;
        }

        PrimeFaces.current().ajax().update("frmRegistros:panelTabla");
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

    public ParamConsulta getParamConsultaDailys() {
        return paramConsultaDailys;
    }

    public void setParamConsultaDailys(ParamConsulta paramConsultaDailys) {
        this.paramConsultaDailys = paramConsultaDailys;
    }

    public List<DailyDailys> getListaDailys() {
        return listaDailys;
    }

    public void setListaDailys(List<DailyDailys> listaDailys) {
        this.listaDailys = listaDailys;
    }

    public HashMap<Integer, DailyDailys> getHashDailys() {
        return hashDailys;
    }

    public void setHashDailys(HashMap<Integer, DailyDailys> hashDailys) {
        this.hashDailys = hashDailys;
    }

    public LazyDataModel<DailyDailys> getLazyDailys() {
        return lazyDailys;
    }

    public void setLazyDailys(LazyDataModel<DailyDailys> lazyDailys) {
        this.lazyDailys = lazyDailys;
    }

    public DailyDailys getDailyDailys() {
        return dailyDailys;
    }

    public void setDailyDailys(DailyDailys dailyDailys) {
        this.dailyDailys = dailyDailys;
    }

    public int getDailySeleccionado() {
        return dailySeleccionado;
    }

    public void setDailySeleccionado(int dailySeleccionado) {
        this.dailySeleccionado = dailySeleccionado;
    }

    public ParamConsulta getParamConsultaDias() {
        return paramConsultaDias;
    }

    public void setParamConsultaDias(ParamConsulta paramConsultaDias) {
        this.paramConsultaDias = paramConsultaDias;
    }

    public List<DailyDia> getListaDias() {
        return listaDias;
    }

    public void setListaDias(List<DailyDia> listaDias) {
        this.listaDias = listaDias;
    }

    public HashMap<Integer, DailyDia> getHashDias() {
        return hashDias;
    }

    public void setHashDias(HashMap<Integer, DailyDia> hashDias) {
        this.hashDias = hashDias;
    }

    public LazyDataModel<DailyDia> getLazyDias() {
        return lazyDias;
    }

    public void setLazyDias(LazyDataModel<DailyDia> lazyDias) {
        this.lazyDias = lazyDias;
    }

    public DailyDia getDailyDias() {
        return dailyDias;
    }

    public void setDailyDias(DailyDia dailyDias) {
        this.dailyDias = dailyDias;
    }

    public int getDiaSeleccionado() {
        return diaSeleccionado;
    }

    public void setDiaSeleccionado(int diaSeleccionado) {
        this.diaSeleccionado = diaSeleccionado;
    }

    public boolean isAgregarRegistro() {
        return agregarRegistro;
    }

    public void setAgregarRegistro(boolean agregarRegistro) {
        this.agregarRegistro = agregarRegistro;
    }

}
