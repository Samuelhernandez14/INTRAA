/*
 * Módulo: Gestión de Proyectos - Actas de Aceptación
 */
package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.gestion.ActaAceptacion;
import com.saviasaludeps.intrasavia.dominio.gestion.ActaAceptacionReporte;
import com.saviasaludeps.intrasavia.dominio.gestion.GpSprint;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.gestion.servicio.ActaAceptacionServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRParameter;
import net.sf.jasperreports.engine.JasperRunManager;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

import org.primefaces.PrimeFaces;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;
import org.primefaces.model.StreamedContent;

/**
 * Bean JSF para Actas de Aceptación.
 *
 * @author shernanb
 */
@ManagedBean
@ViewScoped
public class ActaAceptacionBean extends Url implements Serializable {

    private ActaAceptacionServicioIface actaServicio;

    private ActaAceptacion objeto;
    private List<ActaAceptacion> registros;
    private LazyDataModel<ActaAceptacion> lazyActa;

    // Listas de soporte para combos
    private List<Usuario>   listaUsuarios;
    private HashMap<Integer, Usuario>   hashUsuarios;
    private List<GpSprint>  listaSprints;
    private HashMap<Integer, GpSprint>  hashSprints;
    private List<Solicitud> listaSolicitudes;
    private HashMap<Integer, Solicitud> hashSolicitudes;
    private List<Persona>   listaPersonas;
    private HashMap<Integer, Persona>   hashPersonas;

    // ---- Gestionar ----
    // Solicitudes disponibles para seleccionar en el diálogo
    private List<Solicitud> listaSolicitudesGestion;
    // HU seleccionadas por el PO
    private List<Solicitud> solicitudesSeleccionadas;
    // Filtros del diálogo de gestión
    private Integer filtroSprintId;
    private Integer filtroSistemaId;  // filtra por sistemas (antes filtroModuloId)
    // Lista de módulos para el filtro
    private List<com.saviasaludeps.intrasavia.dominio.administracion.Modulo> listaModulos;

    // PDF
    private StreamedContent filePdf;

    public ActaAceptacionBean() {
        this.objeto = new ActaAceptacion();
        Modulo mod = super.validarModulo(Modulo.ID_GESTION_ACTAS_ACEPTACION);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyActa = new LazyDataModel<ActaAceptacion>() {
                private List<ActaAceptacion> datos;

                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<ActaAceptacion> load(int primerRegistro, int registrosPagina,
                        Map<String, SortMeta> ordenMap, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(
                            CompatibilidadPF.convertirFiltrosOrdenToHash(ordenMap));
                    getParamConsulta().setFiltros(
                            CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    datos = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return datos;
                }

                @Override
                public String getRowKey(ActaAceptacion acta) {
                    return acta.getId().toString();
                }

                @Override
                public ActaAceptacion getRowData(String actaId) {
                    Integer id = Integer.valueOf(actaId);
                    if (datos != null) {
                        for (ActaAceptacion acta : datos) {
                            if (id.equals(acta.getId())) return acta;
                        }
                    }
                    return null;
                }
            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getActaServicio().cargaInicial(this);
    }

    // -------------------------------------------------------------------------
    // Acciones CRUD
    // -------------------------------------------------------------------------

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getActaServicio().Accion(this);
    }

    public void ver(int id) {
        objeto = new ActaAceptacion(id);
        super.setAccion(ACCION_VER);
        getActaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmVer");
        PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getActaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmCrear");
        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getActaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
            PrimeFaces.current().ajax().update("frmActas");
        }
        procesoFinal();
    }

    public void editar(int id) {
        objeto = new ActaAceptacion(id);
        super.setAccion(ACCION_EDITAR);
        getActaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmEditar");
        PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getActaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
            PrimeFaces.current().ajax().update("frmActas");
        }
        procesoFinal();
    }

    public void borrar(int id) {
        objeto = new ActaAceptacion(id);
        super.setAccion(ACCION_BORRAR);
        getActaServicio().Accion(this);
        procesoFinal();
    }

    // -------------------------------------------------------------------------
    // Gestionar — el PO selecciona las HU del acta
    // -------------------------------------------------------------------------

    public void gestionar(int id) {
        objeto = new ActaAceptacion(id);
        solicitudesSeleccionadas = new ArrayList<>();
        filtroSprintId = null;
        filtroSistemaId = null;
        super.setAccion(ACCION_EDITAR);
        getActaServicio().Accion(this);  // carga el acta
        // Cargar todas las solicitudes disponibles
        getActaServicio().cargarSolicitudesGestion(this);
        PrimeFaces.current().ajax().update("frmGestionar");
        PrimeFaces.current().executeScript("PF('dialogoGestionar').show()");
        procesoFinal();
    }

    public void filtrarSolicitudesGestion() {
        getActaServicio().cargarSolicitudesGestion(this);
        PrimeFaces.current().ajax().update("frmGestionar:tablaSolicitudesGestion");
    }

    public void guardarGestion() {
        if (solicitudesSeleccionadas == null || solicitudesSeleccionadas.isEmpty()) {
            super.addError("Debe seleccionar al menos una Historia de Usuario");
            generarMensajes();
            return;
        }
        objeto.setSolicitudesHU(solicitudesSeleccionadas);
        super.setAccion(ACCION_ADICIONAL_2);
        getActaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoGestionar').hide();");
            PrimeFaces.current().ajax().update("frmActas");
        }
        procesoFinal();
    }

    // -------------------------------------------------------------------------
    // PDF
    // -------------------------------------------------------------------------

    public void prepararReporte(int id) {
        try {
            objeto = new ActaAceptacion(id);
            super.setAccion(ACCION_ADICIONAL_1);
            getActaServicio().Accion(this);

            List<ActaAceptacionReporte> listaReporte = new ArrayList<>();
            if (objeto != null && objeto.getReporte() != null) {
                listaReporte.add(objeto.getReporte());
            }

            InputStream is = getClass().getResourceAsStream("/reportes/acta_aceptacion.jasper");
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(listaReporte);
            Map<String, Object> parameters = new HashMap<>();
            parameters.put(JRParameter.REPORT_LOCALE, new Locale("es", "CO"));
            final byte[] bytes = JasperRunManager.runReportToPdf(is, parameters, dataSource);

            filePdf = DefaultStreamedContent.builder()
                    .stream(() -> new ByteArrayInputStream(bytes))
                    .contentType("application/pdf")
                    .name("ActaAceptacion_" + id + ".pdf")
                    .build();

        } catch (JRException ex) {
            filePdf = null;
            super.addError("Error generando PDF: " + ex.getMessage());
            System.out.println("Error PDF ActaAceptacion: " + ex.toString() + ex.getMessage());
        }
        procesoFinal();
    }

    public StreamedContent getFilePdf() { return filePdf; }
    public void setFilePdf(StreamedContent filePdf) { this.filePdf = filePdf; }

    // -------------------------------------------------------------------------
    // Proceso final
    // -------------------------------------------------------------------------

    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_CREAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_VER:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_EDITAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_GUARDAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmActas");
                    break;
                case Url.ACCION_MODIFICAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmActas");
                    break;
                case Url.ACCION_BORRAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmActas");
                    break;
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_ADICIONAL_2:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmActas");
                    break;
                default:
                    break;
            }
        }
        generarMensajes();
    }

    // -------------------------------------------------------------------------
    // Getters y Setters
    // -------------------------------------------------------------------------

    public ActaAceptacionServicioIface getActaServicio() { return actaServicio; }
    public void setActaServicio(ActaAceptacionServicioIface actaServicio) { this.actaServicio = actaServicio; }

    public ActaAceptacion getObjeto() { return objeto; }
    public void setObjeto(ActaAceptacion objeto) { this.objeto = objeto; }

    public List<ActaAceptacion> getRegistros() { return registros; }
    public void setRegistros(List<ActaAceptacion> registros) { this.registros = registros; }

    public LazyDataModel<ActaAceptacion> getLazyActa() { return lazyActa; }
    public void setLazyActa(LazyDataModel<ActaAceptacion> lazyActa) { this.lazyActa = lazyActa; }

    public List<Usuario> getListaUsuarios() { return listaUsuarios; }
    public void setListaUsuarios(List<Usuario> listaUsuarios) { this.listaUsuarios = listaUsuarios; }

    public HashMap<Integer, Usuario> getHashUsuarios() { return hashUsuarios; }
    public void setHashUsuarios(HashMap<Integer, Usuario> hashUsuarios) { this.hashUsuarios = hashUsuarios; }

    public List<GpSprint> getListaSprints() { return listaSprints; }
    public void setListaSprints(List<GpSprint> listaSprints) { this.listaSprints = listaSprints; }

    public HashMap<Integer, GpSprint> getHashSprints() { return hashSprints; }
    public void setHashSprints(HashMap<Integer, GpSprint> hashSprints) { this.hashSprints = hashSprints; }

    public List<Solicitud> getListaSolicitudes() { return listaSolicitudes; }
    public void setListaSolicitudes(List<Solicitud> listaSolicitudes) { this.listaSolicitudes = listaSolicitudes; }

    public HashMap<Integer, Solicitud> getHashSolicitudes() { return hashSolicitudes; }
    public void setHashSolicitudes(HashMap<Integer, Solicitud> hashSolicitudes) { this.hashSolicitudes = hashSolicitudes; }

    public List<Persona> getListaPersonas() { return listaPersonas; }
    public void setListaPersonas(List<Persona> listaPersonas) { this.listaPersonas = listaPersonas; }

    public HashMap<Integer, Persona> getHashPersonas() { return hashPersonas; }
    public void setHashPersonas(HashMap<Integer, Persona> hashPersonas) { this.hashPersonas = hashPersonas; }

    public List<Solicitud> getListaSolicitudesGestion() { return listaSolicitudesGestion; }
    public void setListaSolicitudesGestion(List<Solicitud> listaSolicitudesGestion) { this.listaSolicitudesGestion = listaSolicitudesGestion; }

    public List<Solicitud> getSolicitudesSeleccionadas() { return solicitudesSeleccionadas; }
    public void setSolicitudesSeleccionadas(List<Solicitud> solicitudesSeleccionadas) { this.solicitudesSeleccionadas = solicitudesSeleccionadas; }

    public Integer getFiltroSprintId() { return filtroSprintId; }
    public void setFiltroSprintId(Integer filtroSprintId) { this.filtroSprintId = filtroSprintId; }

    public Integer getFiltroSistemaId() { return filtroSistemaId; }
    public void setFiltroSistemaId(Integer filtroSistemaId) { this.filtroSistemaId = filtroSistemaId; }

    public List<com.saviasaludeps.intrasavia.dominio.administracion.Modulo> getListaModulos() { return listaModulos; }
    public void setListaModulos(List<com.saviasaludeps.intrasavia.dominio.administracion.Modulo> listaModulos) { this.listaModulos = listaModulos; }
}