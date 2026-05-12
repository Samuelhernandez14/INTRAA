
package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.gestion.ActaAceptacion;
import com.saviasaludeps.intrasavia.dominio.gestion.ActaAceptacionReporte;
import com.saviasaludeps.intrasavia.dominio.gestion.GpSprint;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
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
 * @author shernanb
 */
@ManagedBean
@ViewScoped
public class ActaAceptacionBean extends Url implements Serializable {

    private ActaAceptacionServicioIface actaServicio;

    private ActaAceptacion objeto;
    private List<ActaAceptacion> registros;
    private LazyDataModel<ActaAceptacion> lazyActa;

    // Combos
    private List<Usuario>              listaUsuarios;
    private HashMap<Integer, Usuario>  hashUsuarios;
    private List<GpSprint>             listaSprints;
    private HashMap<Integer, GpSprint> hashSprints;
    private List<Persona>              listaPersonas;
    private HashMap<Integer, Persona>  hashPersonas;

    // -------------------------------------------------------------------
    // Diálogo de selección múltiple de HU (checkbox — igual que Sprint en tareas.xhtml)
    // -------------------------------------------------------------------
    private List<Solicitud> listaSolicitudesGestion;   // disponibles para elegir en el diálogo
    private List<Solicitud> solicitudesSeleccionadas;  // binding del selection de la dataTable

    // Filtros del diálogo
    private Integer filtroSprintId;
    private Integer filtroSistemaId;
    // origen del diálogo para saber qué panel actualizar al confirmar
    private String  origenDialogo; // "crear" | "editar"

    // PDF
    private StreamedContent filePdf;
    //asunto
    private Integer moduloId;
    private String moduloNombre;
    private List<Sistema> listaSistemas;

    // ===================================================================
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
                public int count(Map<String, FilterMeta> f) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<ActaAceptacion> load(int p, int r, Map<String, SortMeta> o, Map<String, FilterMeta> f) {
                    getParamConsulta().setPrimerRegistro(p);
                    getParamConsulta().setRegistrosPagina(r);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(o));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(f));
                    refrescar();
                    datos = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return datos;
                }

                @Override
                public String getRowKey(ActaAceptacion a) { return a.getId().toString(); }

                @Override
                public ActaAceptacion getRowData(String k) {
                    Integer id = Integer.valueOf(k);
                    if (datos != null) for (ActaAceptacion a : datos) if (id.equals(a.getId())) return a;
                    return null;
                }
            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getActaServicio().cargaInicial(this);
    }

    // ===================================================================
    // CRUD
    // ===================================================================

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
        solicitudesSeleccionadas = new ArrayList<>();
        moduloId = null;
        moduloNombre = "";
        PrimeFaces.current().ajax().update("frmCrear");
        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        construirAsunto();
        objeto.setSolicitudesHU(solicitudesSeleccionadas != null
                ? solicitudesSeleccionadas : new ArrayList<>());
        super.auditoriaGuardar(objeto);
        super.setAccion(ACCION_GUARDAR);
        getActaServicio().Accion(this);
        if (!super.isError()) {
            solicitudesSeleccionadas = new ArrayList<>();
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
            PrimeFaces.current().ajax().update("frmActas");
        }
        procesoFinal();
    }


    public void editar(int id) {
        objeto = new ActaAceptacion(id);
        super.setAccion(ACCION_EDITAR);
        getActaServicio().Accion(this);
        solicitudesSeleccionadas = (objeto.getSolicitudesHU() != null)
                ? new ArrayList<>(objeto.getSolicitudesHU())
                : new ArrayList<>();
        // Recuperar moduloId desde asunto guardado
        moduloId = null;
        moduloNombre = "";
        if (objeto.getAsunto() != null && listaSistemas != null) {
            for (Sistema s : listaSistemas) {
                if (objeto.getAsunto().contains(s.getNombre())) {
                    moduloId = s.getId();
                    moduloNombre = s.getNombre();
                    break;
                }
            }
        }
        PrimeFaces.current().ajax().update("frmEditar");
        PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
        procesoFinal();
    }
    
    private void construirAsunto() {
        String modulo = (moduloNombre != null && !moduloNombre.isEmpty())
                ? moduloNombre : "";
        String sprint = "";
        if (objeto.getGpSprintsId() != null && getHashSprints() != null) {
            GpSprint sp = getHashSprints().get(objeto.getGpSprintsId());
            if (sp != null) {
                sprint = sp.getNombre();
            }
        }
        objeto.setAsunto("Certificado de aceptación – " + modulo + " – " + sprint);
    }


    public void modificar() {
        construirAsunto();
        objeto.setSolicitudesHU(solicitudesSeleccionadas != null
                ? solicitudesSeleccionadas : new ArrayList<>());
        super.auditoriaModificar(objeto);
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
    
    
    public void onModuloChange() {
        if (moduloId != null && listaSistemas != null) {
            for (Sistema s : listaSistemas) {
                if (moduloId.equals(s.getId())) {
                    moduloNombre = s.getNombre();
                    break;
                }
            }
        } else {
            moduloNombre = "";
        }
        construirAsunto();
        PrimeFaces.current().ajax().update(
                "frmCrear:previewAsunto",
                "frmEditar:previewAsunto"
        );
    }



    /** Abre el diálogo de HU desde el formulario Crear. */
    public void abrirDialogoHUCrear() {
        origenDialogo  = "crear";
        filtroSprintId = null;
        filtroSistemaId = null; 
        getActaServicio().cargarSolicitudesGestion(this);
        PrimeFaces.current().ajax().update("frmDialogoSolicitudes");
        PrimeFaces.current().executeScript("PF('dialogoSolicitudesHU').show()");
    }

    /** Abre el diálogo de HU desde el formulario Editar. */
    public void abrirDialogoHUEditar() {
        origenDialogo  = "editar";
        filtroSprintId = null;
        filtroSistemaId = null; 
        getActaServicio().cargarSolicitudesGestion(this);
        PrimeFaces.current().ajax().update("frmDialogoSolicitudes");
        PrimeFaces.current().executeScript("PF('dialogoSolicitudesHU').show()");
    }

    /** Aplica filtro de sprint en el diálogo. */
    public void filtrarSolicitudesGestion() {
        getActaServicio().cargarSolicitudesGestion(this);
        PrimeFaces.current().ajax().update("frmDialogoSolicitudes:tablaSolicitudesHU");
    }

    /**
     * Confirma la selección y cierra el diálogo.
     * El binding de selection en p:dataTable ya actualizó solicitudesSeleccionadas.
     * Solo necesitamos cerrar y refrescar la tabla resumen del form de origen.
     */
    public void confirmarSeleccionHU() {
        PrimeFaces.current().executeScript("PF('dialogoSolicitudesHU').hide()");
         PrimeFaces.current().ajax().update(
        "frmCrear:tablaHUSeleccionadas",
        "frmEditar:tablaHUSeleccionadas"
    );
    }

    /**
     * Quita manualmente una HU de la lista — botón X en la tabla resumen del form.
     * @param solicitudId id de la solicitud a quitar
     */
    public void quitarHU(int solicitudId) {
        if (solicitudesSeleccionadas != null) {
            solicitudesSeleccionadas.removeIf(s -> s.getId() != null && s.getId() == solicitudId);
        }
        // Actualizar ambos formularios siempre — evita NPE cuando origenDialogo es null
        PrimeFaces.current().ajax().update(
            "frmCrear:tablaHUSeleccionadas",
            "frmEditar:tablaHUSeleccionadas"
        );
    }

    // ===================================================================
    // PDF — Jasper
    // ===================================================================

    public void prepararReporte(int id) {
        try {
            objeto = new ActaAceptacion(id);
            super.setAccion(ACCION_ADICIONAL_1);
            getActaServicio().Accion(this);

            // Encabezado del acta (1 registro con datos fijos)
            List<ActaAceptacionReporte> listaEncabezado = new ArrayList<>();
            if (objeto != null && objeto.getReporte() != null) {
                listaEncabezado.add(objeto.getReporte());
            }

            // Lista de HU asociadas — se pasan como PARAMETRO al Jasper
            List<Solicitud> listaHU = (objeto.getSolicitudesHU() != null)
                    ? objeto.getSolicitudesHU() : new ArrayList<>();

            InputStream is = getClass().getResourceAsStream("/reportes/acta_aceptacion.jasper");
            JRBeanCollectionDataSource dsEncabezado = new JRBeanCollectionDataSource(listaEncabezado);

            Map<String, Object> parameters = new HashMap<>();
            parameters.put(JRParameter.REPORT_LOCALE, new Locale("es", "CO"));
            // Parámetros variables que consume el Jasper
            parameters.put("LISTA_HU", listaHU != null ? listaHU : new java.util.ArrayList<>());
            parameters.put("CANTIDAD_HU", listaHU.size());

            final byte[] bytes = JasperRunManager.runReportToPdf(is, parameters, dsEncabezado);
            filePdf = DefaultStreamedContent.builder()
                    .stream(() -> new ByteArrayInputStream(bytes))
                    .contentType("application/pdf")
                    .name("ActaAceptacion_" + id + ".pdf")
                    .build();

        } catch (JRException ex) {
            filePdf = null;
            super.addError("Error generando PDF: " + ex.getMessage());
        }
        procesoFinal();
    }

    // ===================================================================
    // Proceso final — patrón idéntico al resto del sistema
    // ===================================================================
    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmActas");
                    break;
                default:
                    crearLog(getObjeto().toString());
                    break;
            }
        }
        generarMensajes();
    }

    // ===================================================================
    // Getters y Setters
    // ===================================================================
    public ActaAceptacionServicioIface getActaServicio()                                  { return actaServicio; }
    public void setActaServicio(ActaAceptacionServicioIface s)                            { this.actaServicio = s; }
    public ActaAceptacion getObjeto()                                                      { return objeto; }
    public void setObjeto(ActaAceptacion o)                                                { this.objeto = o; }
    public List<ActaAceptacion> getRegistros()                                             { return registros; }
    public void setRegistros(List<ActaAceptacion> r)                                       { this.registros = r; }
    public LazyDataModel<ActaAceptacion> getLazyActa()                                     { return lazyActa; }
    public void setLazyActa(LazyDataModel<ActaAceptacion> l)                               { this.lazyActa = l; }
    public List<Usuario> getListaUsuarios()                                                { return listaUsuarios; }
    public void setListaUsuarios(List<Usuario> l)                                          { this.listaUsuarios = l; }
    public HashMap<Integer, Usuario> getHashUsuarios()                                     { return hashUsuarios; }
    public void setHashUsuarios(HashMap<Integer, Usuario> h)                               { this.hashUsuarios = h; }
    public List<GpSprint> getListaSprints()                                                { return listaSprints; }
    public void setListaSprints(List<GpSprint> l)                                          { this.listaSprints = l; }
    public HashMap<Integer, GpSprint> getHashSprints()                                    { return hashSprints; }
    public void setHashSprints(HashMap<Integer, GpSprint> h)                              { this.hashSprints = h; }
    public List<Persona> getListaPersonas()                                                { return listaPersonas; }
    public void setListaPersonas(List<Persona> l)                                          { this.listaPersonas = l; }
    public HashMap<Integer, Persona> getHashPersonas()                                     { return hashPersonas; }
    public void setHashPersonas(HashMap<Integer, Persona> h)                               { this.hashPersonas = h; }
    public List<Solicitud> getListaSolicitudesGestion()                                    { return listaSolicitudesGestion; }
    public void setListaSolicitudesGestion(List<Solicitud> l)                              { this.listaSolicitudesGestion = l; }
    public List<Solicitud> getSolicitudesSeleccionadas()                                   { return solicitudesSeleccionadas; }
    public void setSolicitudesSeleccionadas(List<Solicitud> l)                             { this.solicitudesSeleccionadas = l; }
    public Integer getFiltroSprintId()                                                      { return filtroSprintId; }
    public void setFiltroSprintId(Integer f)                                               { this.filtroSprintId = f; }
    public Integer getFiltroSistemaId()                                                     { return filtroSistemaId; }
    public void setFiltroSistemaId(Integer f)                                              { this.filtroSistemaId = f; }
    public String getOrigenDialogo()                                                        { return origenDialogo; }
    public void setOrigenDialogo(String o)                                                  { this.origenDialogo = o; }
    public StreamedContent getFilePdf()                                                     { return filePdf; }
    public void setFilePdf(StreamedContent f)                                               { this.filePdf = f; }
    public Integer getModuloId() { return moduloId; }
    public void setModuloId(Integer moduloId) { this.moduloId = moduloId; }
    public String getModuloNombre() { return moduloNombre; }
    public void setModuloNombre(String moduloNombre) { this.moduloNombre = moduloNombre; }
    public List<Sistema> getListaSistemas() { return listaSistemas; }
    public void setListaSistemas(List<Sistema> l) { this.listaSistemas = l; }
    
}