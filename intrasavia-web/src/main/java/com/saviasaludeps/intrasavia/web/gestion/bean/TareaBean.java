/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.gestion.servicio.TareaServicioIface;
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
public class TareaBean extends Url {

    private TareaServicioIface vendedorServicio;
    private Tarea objeto;
    private List<Tarea> registros;
    private LazyDataModel<Tarea> lazyTarea;

    private List<Proyecto> listaProyectos;
    private HashMap<Integer, Proyecto> hashProyectos;
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;

    public TareaBean() {
        this.objeto = new Tarea();
        Modulo mod = super.validarModulo(Modulo.ID_TAREAS);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            if (super.isAccionAdicional1()) {
                super.getParamConsulta().setUsuarioId(null);
            } else {
                super.getParamConsulta().setUsuarioId(super.getConexion().getUsuario().getId());
            }
            lazyTarea = new LazyDataModel<Tarea>() {
                private List<Tarea> vendedores;
                @Override
                public List<Tarea> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(Tarea vendedor) {
                    return vendedor.getId();
                }

                @Override
                public Tarea getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (Tarea vendedor : vendedores) {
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
        getTareaServicio().cargaInial(this);
        listar();
    }

    public Tarea getObjeto() {
        return objeto;
    }

    public void setObjeto(Tarea objeto) {
        this.objeto = objeto;
    }

    public List<Tarea> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Tarea> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Tarea> getLazyTarea() {
        return lazyTarea;
    }

    public void setLazyTarea(LazyDataModel<Tarea> lazyTarea) {
        this.lazyTarea = lazyTarea;
    }

    public TareaServicioIface getVendedorServicio() {
        return vendedorServicio;
    }

    public void setVendedorServicio(TareaServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public List<Proyecto> getListaProyectos() {
        return listaProyectos;
    }

    public void setListaProyectos(List<Proyecto> listaProyectos) {
        this.listaProyectos = listaProyectos;
    }

    public HashMap<Integer, Proyecto> getHashProyectos() {
        return hashProyectos;
    }

    public void setHashProyectos(HashMap<Integer, Proyecto> hashProyectos) {
        this.hashProyectos = hashProyectos;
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

    public TareaServicioIface getTareaServicio() {
        return vendedorServicio;
    }

    public void setTareaServicio(TareaServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getTareaServicio().Accion(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        getTareaServicio().Accion(this);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getTareaServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getTareaServicio().Accion(this);
        String proyectoId = (String) getParamConsulta().getFiltros().get("proyecto.id");
        if (proyectoId != null) {
            getObjeto().setProyecto(getHashProyectos().get(Integer.parseInt(proyectoId)));
        }
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getTareaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getTareaServicio().Accion(this);
        if (getObjeto().getProyecto() != null) {
            getObjeto().setProyecto(getHashProyectos().get(getObjeto().getProyecto().getId()));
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
        getTareaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getTareaServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmTareas");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();
    }

}
