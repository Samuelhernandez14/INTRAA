/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.gestion.seleccion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestro;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.GpSprint;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.gestion.SolicitudAdjunto;
import com.saviasaludeps.intrasavia.dominio.gestion.SolicitudHistorico;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.web.gestion.seleccion.servicio.SelSolicitudIface;
import com.saviasaludeps.intrasavia.web.gestion.seleccion.servicio.SelSolicitudImpl;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import org.primefaces.PrimeFaces;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

/**
 *
 * @author AYPUERTA03-0347
 */
@ManagedBean
@SessionScoped
public class SelSolicitudBean extends Url {

    private SelSolicitudIface selSolicitudServicio;
    private Solicitud objeto;
    private List<Solicitud> registros;
    private LazyDataModel<Solicitud> lazyRegistros;

    private List<Sistema> listaSistemas;
    private HashMap<Integer, Sistema> hashSistemas;
    private final static Map<String, Integer> listaTiposSolicitud;
    private final static Map<String, Integer> listaPrioridades;
    private List<GnMaestro> listaTipoEstadoSolicitud;
    private HashMap<Integer, GnMaestro> hashTipoEstadoSolicitud;
    private List<GnMaestro> listaTipoEstadoSolicitudEdicion;
    private List<Persona> listaPersonas;
    private List<Persona> listaPersonasJefes;
    private List<Persona> listaPersonasSistema;
    private HashMap<Integer, Persona> hashPersonas;
    private HashMap<Integer, Persona> hashPersonasJefes;
    private HashMap<Integer, Persona> hashPersonasSistema;
    private SolicitudAdjunto adjunto;
    private List<SolicitudAdjunto> listaAdjuntos;
    public final static int ESTADO_MAE_AUTORIZADO = 128;
    public final static int ESTADO_MAE_CANCELADO = 485;

    //Variables para sprint
    private ParamConsulta paramConsulta2;
    private List<GpSprint> listaSprints;
    private LazyDataModel<GpSprint> lazySprints;
    private List<GpSprint> sprints;
    private SolicitudHistorico objetoHistorico;

    static {
        listaTiposSolicitud = Solicitud.getTipos();
        listaPrioridades = Solicitud.getPrioridades();
    }

    //Bean  @PostConstruct
    public SelSolicitudBean() {
        try {

            this.setParamConsulta(new ParamConsulta());
            this.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());

            //Lazy
            lazyRegistros = new LazyDataModel<Solicitud>() {

                public List<Solicitud> solicitudes;

                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<Solicitud> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    Map<String, Object> filtrosHash = CompatibilidadPF.ConvertirFiltroMetaToHash(filtros);

                    // --- Ajuste para el filtro de estado ---
                    if (filtrosHash.containsKey("maeEstado") && filtrosHash.get("maeEstado") != null) {
                        Object estadoFiltro = filtrosHash.get("maeEstado");
                        // El servicio espera un arreglo de String
                        filtrosHash.put("maeEstado", new String[]{estadoFiltro.toString()});
                    }

                    getParamConsulta().setFiltros(filtrosHash);
                    refrescar();
                    solicitudes = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return solicitudes;
                }

                @Override
                public String getRowKey(Solicitud solicitud) {
                    return solicitud.getId().toString();
                }

                @Override
                public Solicitud getRowData(String SolicitudesId) {
                    Integer id = Integer.valueOf(SolicitudesId);
                    for (Solicitud solicitud : solicitudes) {
                        if (id.equals(solicitud.getId())) {
                            return solicitud;
                        }
                    }
                    return null;
                }
            };

            PrimeFaces.current().executeScript("PF('dialogoSolicitudBusqueda').show()");
            PrimeFaces.current().ajax().update("frmSolicitudBusqueda");

        } catch (Exception ex) {
            setObjeto(new Solicitud());
            addError(ex.getMessage());
        }
    }

    //METODOS
    @PostConstruct
    public void postConstruct() {
        getSelSolicitudServicio().cargaInicial(this);
    }

    public void refrescar() {

        getSelSolicitudServicio().listar(this);

    }

    public void onRowSelectSolicitud(SelectEvent event) {
        objeto = (Solicitud) event.getObject();
       
    }

    public String nombreEstadoSolicitud(Integer estado) {
        if (estado == null) {
            return "";
        }
        switch (estado) {
            case 128:
                return "Autorizado";
            case 129:
                return "Creado";
            case 130:
                return "En Desarrollo";
            case 131:
                return "Priorizado";
            case 133:
                return "Terminado";
            case 485:
                return "Rechazado";
            default:
                return "Desconocido";
        }
    }

    //  Getters and setters
    public SelSolicitudIface getSelSolicitudServicio() {
        return selSolicitudServicio;
    }

    public void setSelSolicitudServicio(SelSolicitudIface selSolicitudServicio) {
        this.selSolicitudServicio = selSolicitudServicio;
    }

    public Solicitud getObjeto() {
        return objeto;
    }

    public void setObjeto(Solicitud objeto) {
        this.objeto = objeto;
    }

    public List<Solicitud> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Solicitud> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Solicitud> getLazyRegistros() {
        return lazyRegistros;
    }

    public void setLazyRegistros(LazyDataModel<Solicitud> lazyRegistros) {
        this.lazyRegistros = lazyRegistros;
    }

    public List<Sistema> getListaSistemas() {
        return listaSistemas;
    }

    public void setListaSistemas(List<Sistema> listaSistemas) {
        this.listaSistemas = listaSistemas;
    }

    public HashMap<Integer, Sistema> getHashSistemas() {
        return hashSistemas;
    }

    public void setHashSistemas(HashMap<Integer, Sistema> hashSistemas) {
        this.hashSistemas = hashSistemas;
    }

    public List<GnMaestro> getListaTipoEstadoSolicitud() {
        return listaTipoEstadoSolicitud;
    }

    public void setListaTipoEstadoSolicitud(List<GnMaestro> listaTipoEstadoSolicitud) {
        this.listaTipoEstadoSolicitud = listaTipoEstadoSolicitud;
    }

    public HashMap<Integer, GnMaestro> getHashTipoEstadoSolicitud() {
        return hashTipoEstadoSolicitud;
    }

    public void setHashTipoEstadoSolicitud(HashMap<Integer, GnMaestro> hashTipoEstadoSolicitud) {
        this.hashTipoEstadoSolicitud = hashTipoEstadoSolicitud;
    }

    public List<GnMaestro> getListaTipoEstadoSolicitudEdicion() {
        return listaTipoEstadoSolicitudEdicion;
    }

    public void setListaTipoEstadoSolicitudEdicion(List<GnMaestro> listaTipoEstadoSolicitudEdicion) {
        this.listaTipoEstadoSolicitudEdicion = listaTipoEstadoSolicitudEdicion;
    }

    public List<Persona> getListaPersonas() {
        return listaPersonas;
    }

    public void setListaPersonas(List<Persona> listaPersonas) {
        this.listaPersonas = listaPersonas;
    }

    public List<Persona> getListaPersonasJefes() {
        return listaPersonasJefes;
    }

    public void setListaPersonasJefes(List<Persona> listaPersonasJefes) {
        this.listaPersonasJefes = listaPersonasJefes;
    }

    public List<Persona> getListaPersonasSistema() {
        return listaPersonasSistema;
    }

    public void setListaPersonasSistema(List<Persona> listaPersonasSistema) {
        this.listaPersonasSistema = listaPersonasSistema;
    }

    public HashMap<Integer, Persona> getHashPersonas() {
        return hashPersonas;
    }

    public void setHashPersonas(HashMap<Integer, Persona> hashPersonas) {
        this.hashPersonas = hashPersonas;
    }

    public HashMap<Integer, Persona> getHashPersonasJefes() {
        return hashPersonasJefes;
    }

    public void setHashPersonasJefes(HashMap<Integer, Persona> hashPersonasJefes) {
        this.hashPersonasJefes = hashPersonasJefes;
    }

    public HashMap<Integer, Persona> getHashPersonasSistema() {
        return hashPersonasSistema;
    }

    public void setHashPersonasSistema(HashMap<Integer, Persona> hashPersonasSistema) {
        this.hashPersonasSistema = hashPersonasSistema;
    }

    public SolicitudAdjunto getAdjunto() {
        return adjunto;
    }

    public void setAdjunto(SolicitudAdjunto adjunto) {
        this.adjunto = adjunto;
    }

    public List<SolicitudAdjunto> getListaAdjuntos() {
        return listaAdjuntos;
    }

    public void setListaAdjuntos(List<SolicitudAdjunto> listaAdjuntos) {
        this.listaAdjuntos = listaAdjuntos;
    }

    public ParamConsulta getParamConsulta2() {
        return paramConsulta2;
    }

    public void setParamConsulta2(ParamConsulta paramConsulta2) {
        this.paramConsulta2 = paramConsulta2;
    }

    public List<GpSprint> getListaSprints() {
        return listaSprints;
    }

    public void setListaSprints(List<GpSprint> listaSprints) {
        this.listaSprints = listaSprints;
    }

    public LazyDataModel<GpSprint> getLazySprints() {
        return lazySprints;
    }

    public void setLazySprints(LazyDataModel<GpSprint> lazySprints) {
        this.lazySprints = lazySprints;
    }

    public List<GpSprint> getSprints() {
        return sprints;
    }

    public void setSprints(List<GpSprint> sprints) {
        this.sprints = sprints;
    }

    public SolicitudHistorico getObjetoHistorico() {
        return objetoHistorico;
    }

    public void setObjetoHistorico(SolicitudHistorico objetoHistorico) {
        this.objetoHistorico = objetoHistorico;
    }

}
