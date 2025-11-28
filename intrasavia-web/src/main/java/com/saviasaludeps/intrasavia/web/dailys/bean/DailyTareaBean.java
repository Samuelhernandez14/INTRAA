/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.dailys.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import static com.saviasaludeps.intrasavia.dominio.administracion.Modulo.ID_DAILY_TAREAS;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyTarea;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.dailys.servicio.DailyTareaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.validator.ValidatorException;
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
public class DailyTareaBean extends Url {

    private DailyTareaServicioIface dailyTareaServicio;
    private DailyTarea objeto;
    private List<DailyTarea> registros;
    private LazyDataModel<DailyTarea> lazyTarea;
    private Boolean tareaSwitch;

    //Areas 
    private List<Area> listaAreas;
    private List<Area> listaAreasFiltro;
    private HashMap<Integer, Area> hashAreas;
    //Personas
    private List<Persona> listaPersonasFiltro;
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;
    private Boolean confirmarPersona;
    private Integer personaSeleccionadaId;

    public DailyTareaBean() {
        this.objeto = new DailyTarea();
        this.paramConsulta = new ParamConsulta();
        Modulo mod = super.validarModulo(ID_DAILY_TAREAS);
        if (mod == null || getConexion().getUsuario().getPersona() == null || (getConexion().getUsuario().getPersona().isModProyectos() == false)) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyTarea = new LazyDataModel<DailyTarea>() {
                private List<DailyTarea> tareas;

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
                    refrescar();
                    registros = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return registros;
                }

                @Override
                public String getRowKey(DailyTarea vendedor) {
                    return vendedor.getId().toString();
                }

                @Override
                public DailyTarea getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (DailyTarea vendedor : tareas) {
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
        getDailyTareaServicio().cargaInial(this);
        listar();

    }

    /*-----------
    -- METODOS --
    -------------
     */
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getDailyTareaServicio().Accion(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        confirmarPersona = false;
        getDailyTareaServicio().Accion(this);
        this.setTareaSwitch(true);

        PrimeFaces.current().ajax().update("frmCrear");
        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getDailyTareaServicio().Accion(this);

        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void ver(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_VER);
        getDailyTareaServicio().Accion(this);

        if (!super.isError()) {
            PrimeFaces.current().ajax().update("frmVer");
            PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        }

        procesoFinal();

    }

    public void editar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_EDITAR);
        getDailyTareaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().ajax().update("frmEditar");
            PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
        }
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getDailyTareaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void editarAsignadoLista(int id) {

    }

    public void borrar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_BORRAR);
        getDailyTareaServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_CREAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_EDITAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_GUARDAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmTareas");
                case Url.ACCION_MODIFICAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmTareas");
                case Url.ACCION_BORRAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmTareas");
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmTareas");
                    break;
                case Url.ACCION_VER:
                    crearLog(getObjeto().toString());
                    break;
            }
        }
        generarMensajes();
    }

    /*----------------------
    -- METODOS AUXILIARES --
    ------------------------
     */
    public void switchTarea() {
        if (tareaSwitch) {
            getObjeto().setRecurrencia(0);
        }
        PrimeFaces.current().ajax().update("frmCrear:panelTarea");
    }



    /**
     * Valida que la fecha de inicio no sea mayor a la fecha fin
     */
    public void validarFechas() {
        if (objeto.getFechaInicio() != null && objeto.getFechaFin() != null) {
            if (objeto.getFechaInicio().after(objeto.getFechaFin())) {
                // La fecha de inicio es posterior a la fecha fin
                addMensaje("La fecha de inicio no puede ser mayor a la fecha fin");
                generarMensajes();
                objeto.setFechaFin(null); // Limpiar fecha fin inválida
                PrimeFaces.current().ajax().update("frmCrear:fechaFin");
            }
        }
    }

    /*----------------------
    -- GETTER AND SETTERS --
    ------------------------
     */
    public DailyTareaServicioIface getDailyTareaServicio() {
        return dailyTareaServicio;
    }

    public void setDailyTareaServicio(DailyTareaServicioIface dailyTareaServicio) {
        this.dailyTareaServicio = dailyTareaServicio;
    }

    public DailyTarea getObjeto() {
        return objeto;
    }

    public void setObjeto(DailyTarea objeto) {
        this.objeto = objeto;
    }

    public List<DailyTarea> getRegistros() {
        return registros;
    }

    public void setRegistros(List<DailyTarea> registros) {
        this.registros = registros;
    }

    public LazyDataModel<DailyTarea> getLazyTarea() {
        return lazyTarea;
    }

    public void setLazyTarea(LazyDataModel<DailyTarea> lazyTarea) {
        this.lazyTarea = lazyTarea;
    }

    public Boolean getTareaSwitch() {
        return tareaSwitch;
    }

    public void setTareaSwitch(Boolean tareaSwitch) {
        this.tareaSwitch = tareaSwitch;
    }

    // Areas 
    public List<Area> getListaAreas() {
        return listaAreas;
    }

    public void setListaAreas(List<Area> listaAreas) {
        this.listaAreas = listaAreas;
    }

    public List<Area> getListaAreasFiltro() {
        return listaAreasFiltro;
    }

    public void setListaAreasFiltro(List<Area> listaAreasFiltro) {
        this.listaAreasFiltro = listaAreasFiltro;
    }

    public HashMap<Integer, Area> getHashAreas() {
        return hashAreas;
    }

    public void setHashAreas(HashMap<Integer, Area> hashAreas) {
        this.hashAreas = hashAreas;
    }

    // Personas
    public List<Persona> getListaPersonasFiltro() {
        return listaPersonasFiltro;
    }

    public void setListaPersonasFiltro(List<Persona> listaPersonasFiltro) {
        this.listaPersonasFiltro = listaPersonasFiltro;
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

    public Boolean getConfirmarPersona() {
        return confirmarPersona;
    }

    public void setConfirmarPersona(Boolean confirmarPersona) {
        this.confirmarPersona = confirmarPersona;
    }

    public Integer getPersonaSeleccionadaId() {
        return personaSeleccionadaId;
    }

    public void setPersonaSeleccionadaId(Integer personaSeleccionadaId) {
        this.personaSeleccionadaId = personaSeleccionadaId;

        // Buscar la persona completa cuando se selecciona el ID
        if (personaSeleccionadaId != null && hashPersonas != null) {
            Persona personaCompleta = hashPersonas.get(personaSeleccionadaId);
            if (personaCompleta != null) {
                objeto.setPersona(personaCompleta);
            }
        } else {
            objeto.setPersona(null);
        }
    }

}
