/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.especial.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.especial.PeCarga;
import com.saviasaludeps.intrasavia.web.especial.servicio.GestionCargaMasivaIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import org.apache.commons.io.FilenameUtils;
import org.primefaces.context.RequestContext;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.StreamedContent;
import org.primefaces.model.UploadedFile;

/**
 *
 * @author Jaime Andres Olarte
 */
@ManagedBean
@ViewScoped
public class GestionCargaMasivaBean extends Url {

    public final static int ESTADO_PROCESANDO = 1;
    public final static int ESTADO_PROCESADO = 2;
    public final static int ESTADO_ABORTADO = 3;

    private GestionCargaMasivaIface gestionarCargaMasivaServicio;
    private PeCarga objeto;
    private List<PeCarga> registros;
    private LazyDataModel<PeCarga> lazyCargaMasiva;

    public GestionCargaMasivaBean() {
        this.objeto = new PeCarga();
        Modulo mod = super.validarModulo(Modulo.ID_ASEGURAMIENTO_CARGA_MASIVA);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            //super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyCargaMasiva = new LazyDataModel<PeCarga>() {
                private List<PeCarga> listaCargas;

                @Override
                public List<PeCarga> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    listaCargas = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return listaCargas;
                }

                @Override
                public Object getRowKey(PeCarga portabilidad) {
                    return portabilidad.getId();
                }

                @Override
                public PeCarga getRowData(String portabilidadId) {
                    Integer id = Integer.valueOf(portabilidadId);
                    for (PeCarga portabilidad : listaCargas) {
                        if (id.equals(portabilidad.getId())) {
                            return portabilidad;
                        }
                    }
                    return null;
                }

            };
        }
    }

    public GestionCargaMasivaIface getGestionarCargaMasivaServicio() {
        return gestionarCargaMasivaServicio;
    }

    public void setGestionarCargaMasivaServicio(GestionCargaMasivaIface gestionarCargaMasivaServicio) {
        this.gestionarCargaMasivaServicio = gestionarCargaMasivaServicio;
    }

    public PeCarga getObjeto() {
        return objeto;
    }

    public void setObjeto(PeCarga objeto) {
        this.objeto = objeto;
    }

    public List<PeCarga> getRegistros() {
        return registros;
    }

    public void setRegistros(List<PeCarga> registros) {
        this.registros = registros;
    }

    public LazyDataModel<PeCarga> getLazyCargaMasiva() {
        return lazyCargaMasiva;
    }

    public void setLazyCargaMasiva(LazyDataModel<PeCarga> lazyCargaMasiva) {
        this.lazyCargaMasiva = lazyCargaMasiva;
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getGestionarCargaMasivaServicio().Accion(this);
    }

    public void cargarAdjunto(FileUploadEvent event) throws IOException {
        try {
            UploadedFile archivo = event.getFile();
            this.objeto.setAdjuntoStream(archivo.getInputstream());
            String nombreAdjunto = FilenameUtils.getName(event.getFile().getFileName());
            //int indiceExtension = nombreAdjunto.lastIndexOf(".");
            //String extension = nombreAdjunto.substring(indiceExtension, nombreAdjunto.length());
            this.objeto.setNombre(nombreAdjunto);
            // llamamos al guardar
            this.guardar();
        } catch (IOException ex) {
            addError(ex.toString());
        }
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getGestionarCargaMasivaServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrearAdjunto");
        RequestContext.getCurrentInstance().update("frmCrearAdjunto");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrearAdjunto').show()");
        procesoFinal();
    }

    public void guardar() {
        if (this.objeto.getAdjuntoStream() != null) {
            super.setAccion(ACCION_GUARDAR);
            getGestionarCargaMasivaServicio().Accion(this);
            RequestContext.getCurrentInstance().execute("PF('dialogoCrearAdjunto').hide()");
        } else {
            this.addError("No se ha cargado el archivo.");
        }
        procesoFinal();
    }

    public String getEstado(int tipo) {
        String descripcion;
        switch (tipo) {
            case ESTADO_PROCESANDO:
                descripcion = "En Proceso";
                break;
            case ESTADO_PROCESADO:
                descripcion = "Procesado";
                break;
            case ESTADO_ABORTADO:
                descripcion = "Abortado";
                break;
            default:
                descripcion = "";
                break;
        }
        return descripcion;
    }

    private void procesoFinal() {
        switch (getAccion()) {
            case Url.ACCION_VER:
            case Url.ACCION_CREAR:
            case Url.ACCION_EDITAR:
                crearLog(getObjeto().toString());
                break;
            case Url.ACCION_GUARDAR:
            case Url.ACCION_MODIFICAR:
            case Url.ACCION_BORRAR:
                crearLog(getObjeto().toString());
                RequestContext.getCurrentInstance().update("frmCargaMasiva");
                break;
            case Url.ACCION_LISTAR:
                crearLog(getObjeto().toString());
                break;
            case Url.ACCION_ADICIONAL_2:
                RequestContext.getCurrentInstance().update("frmCargaMasiva");
                break;
        }
        generarMensajes();
    }

    public void abortar(int id) {
        super.setAccion(ACCION_ADICIONAL_2);
        this.objeto = new PeCarga(id);
        getGestionarCargaMasivaServicio().Accion(this);
        procesoFinal();
    }

    public void generarArchivoResultados(int id) {
        super.setAccion(ACCION_ADICIONAL_1);
        getGestionarCargaMasivaServicio().Accion(this);
        String rutaCompleta = this.objeto.getRuta() + this.objeto.getArchivo();
        try {
            File file = new File(rutaCompleta);
            byte[] exportContent = new byte[(int) file.length()];
            FileInputStream fis = new FileInputStream(file);
            fis.read(exportContent);
            int i = rutaCompleta.lastIndexOf(".");
            String ext = rutaCompleta.substring(i, rutaCompleta.length());
            FacesContext fc = FacesContext.getCurrentInstance();
            ExternalContext ec = fc.getExternalContext();
            ec.responseReset();
            ec.setResponseContentLength(exportContent.length);
            String attachmentName = "attachment; filename=\"" + this.objeto.getNombre() + "\"";
            ec.setResponseHeader("Content-Disposition", attachmentName);
            if (ext.equalsIgnoreCase(".pdf")) {
                ec.setResponseContentType("application/pdf");
            } else if (ext.equalsIgnoreCase(".jpg")) {
                ec.setResponseContentType("image/jpg");
            } else if (ext.equalsIgnoreCase(".jpeg")) {
                ec.setResponseContentType("image/jpeg");
            } else if (ext.equalsIgnoreCase(".png")) {
                ec.setResponseContentType("image/png");
            } else {
                throw new Exception();
            }
            OutputStream output = ec.getResponseOutputStream();
            output.write(exportContent);
            output.close();
            fc.responseComplete();
        } catch (Exception e) {
            this.addError("Ocurrio un error al intentar descargar el archivo");
        }
        procesoFinal();
    }

    public boolean validarEstadoCarga(int estado) {
        boolean deshabilitar = true;
        if (estado == ESTADO_PROCESADO || estado == ESTADO_ABORTADO) {
            deshabilitar = false;
        }
        return deshabilitar;
    }

    public boolean validarEstadoCargaProcesando(int estado) {
        boolean deshabilitar = true;
        if (estado == ESTADO_PROCESANDO) {
            deshabilitar = false;
        }
        return deshabilitar;
    }

}
