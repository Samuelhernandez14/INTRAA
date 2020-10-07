/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.web.gestion.servicio.ProyectoServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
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
public class ProyectoBean extends Url {

    private ProyectoServicioIface vendedorServicio;
    private Proyecto objeto;
    private List<Proyecto> registros;
    private LazyDataModel<Proyecto> lazyProyecto;
    private Agrupador agrupador;
    private List<Agrupador> listaAgrupadores;

    private List<Contrato> listaContratos;
    private HashMap<Integer, Contrato> hashContratos;
    private List<Area> listaAreas;
    private List<Area> listaAreasFiltro;
    private HashMap<Integer, Area> hashAreas;
    private HashMap<Integer, Area> hashAreasFiltro;
    private List<Proveedor> listaProveedores;
    private HashMap<Integer, Proveedor> hashProveedores;
    private List<Persona> listaPersonas;
    private List<Persona> listaPersonasFiltro;
    private HashMap<Integer, Persona> hashPersonas;
    private HashMap<Integer, Persona> hashPersonasFiltro;

    public ProyectoBean() {
        this.objeto = new Proyecto();
        Modulo mod = super.validarModulo(Modulo.ID_PROYECTOS);
        if (mod == null || getConexion().getUsuario().getPersona() == null || (getConexion().getUsuario().getPersona().getModProyectos() == false)) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyProyecto = new LazyDataModel<Proyecto>() {

                private List<Proyecto> vendedores;

                @Override
                public List<Proyecto> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(Proyecto vendedor) {
                    return vendedor.getId();
                }

                @Override
                public Proyecto getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (Proyecto vendedor : vendedores) {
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
        getProyectoServicio().cargaInial(this);
        listar();
    }

    public Proyecto getObjeto() {
        return objeto;
    }

    public void setObjeto(Proyecto objeto) {
        this.objeto = objeto;
    }

    public List<Proyecto> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Proyecto> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Proyecto> getLazyProyecto() {
        return lazyProyecto;
    }

    public void setLazyProyecto(LazyDataModel<Proyecto> lazyProyecto) {
        this.lazyProyecto = lazyProyecto;
    }

    public Agrupador getAgrupador() {
        return agrupador;
    }

    public void setAgrupador(Agrupador agrupador) {
        this.agrupador = agrupador;
    }

    public List<Agrupador> getListaAgrupadores() {
        return listaAgrupadores;
    }

    public void setListaAgrupadores(List<Agrupador> listaAgrupadores) {
        this.listaAgrupadores = listaAgrupadores;
    }

    public ProyectoServicioIface getVendedorServicio() {
        return vendedorServicio;
    }

    public void setVendedorServicio(ProyectoServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public List<Contrato> getListaContratos() {
        return listaContratos;
    }

    public void setListaContratos(List<Contrato> listaContratos) {
        this.listaContratos = listaContratos;
    }

    public HashMap<Integer, Contrato> getHashContratos() {
        return hashContratos;
    }

    public void setHashContratos(HashMap<Integer, Contrato> hashContratos) {
        this.hashContratos = hashContratos;
    }

    public List<Area> getListaAreas() {
        return listaAreas;
    }

    public void setListaAreas(List<Area> listaAreas) {
        this.listaAreas = listaAreas;
    }

    public HashMap<Integer, Area> getHashAreas() {
        return hashAreas;
    }

    public void setHashAreas(HashMap<Integer, Area> hashAreas) {
        this.hashAreas = hashAreas;
    }

    public List<Proveedor> getListaProveedores() {
        return listaProveedores;
    }

    public void setListaProveedores(List<Proveedor> listaProveedores) {
        this.listaProveedores = listaProveedores;
    }

    public HashMap<Integer, Proveedor> getHashProveedores() {
        return hashProveedores;
    }

    public void setHashProveedores(HashMap<Integer, Proveedor> hashProveedores) {
        this.hashProveedores = hashProveedores;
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

    public ProyectoServicioIface getProyectoServicio() {
        return vendedorServicio;
    }

    public void setProyectoServicio(ProyectoServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getProyectoServicio().Accion(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getProyectoServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getProyectoServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear");
        RequestContext.getCurrentInstance().update("frmCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        getObjeto().setListaAgrupadores(listaAgrupadores);
        super.setAccion(ACCION_GUARDAR);
        getProyectoServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getProyectoServicio().Accion(this);
//        if (getObjeto().getProveedor() != null) {
//            getObjeto().setProveedor(getHashProveedores().get(getObjeto().getProveedor().getId()));
//        }
//        if (getObjeto().getContrato() != null) {
//            getObjeto().setContrato(getHashContratos().get(getObjeto().getContrato().getId()));
//        }
        if (getObjeto().getArea() != null) {
            getObjeto().setArea(getHashAreas().get(getObjeto().getArea().getId()));
            if (getObjeto().getArea()==null) {
                addError("Este proyecto pertenece a un área diferente a la tuya o no pertenece al área que tienes a cargo");       
            }
            cargarPersonas();
            if (getObjeto().getPersona() != null) {
                if (getObjeto().getPersona()==null) {
                    addError("Este proyecto pertenece a un área diferente a la tuya o no pertenece al área que tienes a cargo");       
                }
                try {
                    getObjeto().setPersona(getHashPersonas().get(getObjeto().getPersona().getId()));
                }
                catch (Exception ex) {
                    addError("La persona asignada para este proyecto ya no se encuentra activa, para modificar el registro debera reasignar el proyecto");       
                }
            }
        }
        RequestContext.getCurrentInstance().reset("frmEditar");
        RequestContext.getCurrentInstance().update("frmEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void adicionarAgrupador() {
        agrupador = new Agrupador();
        RequestContext.getCurrentInstance().reset("frmCrearAgrupador");
        RequestContext.getCurrentInstance().update("frmCrearAgrupador");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrearAgrupador').show()");
    }

    public void guardarAgrupador() {
        int idInsertar = 1;
        for (Agrupador agrup : listaAgrupadores) {
            if (agrup.getIdInsertar() != null && idInsertar <= agrup.getIdInsertar()) {
                idInsertar = agrup.getIdInsertar() + 1;
            }
        }
        agrupador.setIdInsertar(idInsertar);
        listaAgrupadores.add(agrupador);
        RequestContext.getCurrentInstance().update("frmCrear:tablaAgrupadores");
        RequestContext.getCurrentInstance().update("frmEditar:tablaAgrupadores");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrearAgrupador').hide()");
    }

    public void retirarAgrupador(int id) {
        for (int i = 0; i < listaAgrupadores.size(); i++) {
            Agrupador agrup = listaAgrupadores.get(i);
            if (agrup.getIdInsertar() != null && agrup.getIdInsertar() == id) {
                listaAgrupadores.remove(i);
                break;
            }
        }
        RequestContext.getCurrentInstance().update("frmCrear:tablaAgrupadores");
        RequestContext.getCurrentInstance().update("frmEditar:tablaAgrupadores");
    }

    public void editarAgrupador(int id) {
        agrupador = new Agrupador();
        for (Agrupador agrup : listaAgrupadores) {
            if (agrup.getId() != null && agrup.getId() == id) {
                agrupador = agrup;
                break;
            }
        }
        RequestContext.getCurrentInstance().reset("frmEditarAgrupador");
        RequestContext.getCurrentInstance().update("frmEditarAgrupador");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditarAgrupador').show()");
    }

    public void modificarAgrupador() {
//        for (int i = 0; i < listaAgrupadores.size(); i++) {
//            Agrupador agrup = listaAgrupadores.get(i);
//            if (agrup.getId() != null && Objects.equals(agrupador.getId(), agrup.getId())) {
//                listaAgrupadores.add(i, agrupador);
//                break;
//            }
//        }
        agrupador.setIdInsertar(0);
        RequestContext.getCurrentInstance().update("frmEditar:tablaAgrupadores");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditarAgrupador').hide()");
    }

    public void borrarAgrupador(int id) {
        for (int i = 0; i < listaAgrupadores.size(); i++) {
            Agrupador agrup = listaAgrupadores.get(i);
            if (agrup.getId() == id) {
                listaAgrupadores.remove(i);
                break;
            }
        }
        RequestContext.getCurrentInstance().update("frmEditar:tablaAgrupadores");
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getProyectoServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getProyectoServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    break;
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    RequestContext.getCurrentInstance().update("frmProyectos");
                    break;
                case Url.ACCION_ADICIONAL_1:                    
                    break;
                case Url.ACCION_ADICIONAL_2:
                    break;
                case Url.ACCION_ADICIONAL_3:
                    break;
            }
        }
        generarMensajes();
    }
    
    public void cargarPersonas() {
        try {
            if (getObjeto().getArea()!=null) {
                getProyectoServicio().consultarPersonasPorArea(this, Persona.MODULO_PROYECTOS);
            } else {
                setListaPersonas(new ArrayList<Persona>());
            }
        } catch (Exception ex)
        {
            addError("Error cargando las personas del área seleccionada: " + ex.toString());
        }
    }

    public List<Persona> autoCompletarPersona(String nombre) {
        Integer areaId = null;
        if (!isAccionAdicional1()) {
            areaId = (getConexion().getAreaCargo() == null) ? 0 : getConexion().getAreaCargo().getId();
        }
        return getProyectoServicio().consultarPersonasPorNombre(getConexion().getEmpresa().getId(), areaId, nombre);
    }
    
    public void buttonAction() {
        addMensaje("Un proyecto genérico permite que las personas pertenecientes "
                + "al área a la que se asignó dicho proyecto, puedan crear sus tareas "
                + "y gestionarlas de manera independiente");
        generarMensajes();
    }

    public List<Area> getListaAreasFiltro() {
        return listaAreasFiltro;
    }

    public void setListaAreasFiltro(List<Area> listaAreasFiltro) {
        this.listaAreasFiltro = listaAreasFiltro;
    }

    public HashMap<Integer, Area> getHashAreasFiltro() {
        return hashAreasFiltro;
    }

    public void setHashAreasFiltro(HashMap<Integer, Area> hashAreasFiltro) {
        this.hashAreasFiltro = hashAreasFiltro;
    }

    public List<Persona> getListaPersonasFiltro() {
        return listaPersonasFiltro;
    }

    public void setListaPersonasFiltro(List<Persona> listaPersonasFiltro) {
        this.listaPersonasFiltro = listaPersonasFiltro;
    }

    public HashMap<Integer, Persona> getHashPersonasFiltro() {
        return hashPersonasFiltro;
    }

    public void setHashPersonasFiltro(HashMap<Integer, Persona> hashPersonasFiltro) {
        this.hashPersonasFiltro = hashPersonasFiltro;
    }

}
