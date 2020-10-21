/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegValidacionDerecho;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.ValidacionDerechosServicioIface;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.ValidacionDerechosServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.apache.commons.io.FilenameUtils;
import org.primefaces.context.RequestContext;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.StreamedContent;
import org.primefaces.model.UploadedFile;

@ManagedBean
@ViewScoped
public class ValidacionDerechosBean extends Url {

    private ValidacionDerechosServicioIface validacionDerechosServicio;
    private AsegValidacionDerecho objeto;
    private List<AsegValidacionDerecho> registros;
    private LazyDataModel<AsegValidacionDerecho> lazyValidacionDerechos;

    public final static int ESTADO_EN_PROCESO = 1;
    public final static int ESTADO_PROCESADO = 2;
    public final static int ESTADO_ABORTADO = 3;
    public final static int ESTADO_RECHAZADO = 4;
    
    public final static int ESTADO_DETALLE_CARGA_INGRESADO = 3;
    public final static int ESTADO_DETALLE_CARGA_FALLIDO = 4;
    
    public final static int TIPO_ARCHIVO_AFILIADOS_NUEVOS = 1;
    public final static int TIPO_ARCHIVO_NOVEDADES = 2;
    public final static int TIPO_ARCHIVO_TRASLADOS = 3;
    //no normativos
    public final static int TIPO_ARCHIVO_PORTABILIDAD = 4;
    public final static int TIPO_ARCHIVO_DIGITACION_USUARIOS = 5;
    public final static int TIPO_ARCHIVO_ENCUESTAS_AFILIADOS = 6;
    public final static int TIPO_ARCHIVO_NOVEDADES_ASEGURAMIENTO = 7;
    //2020-09-17 jyperez adición nuevo reporte respaldo - No se imprime
    public final static int TIPO_ARCHIVO_AFILIADOS_RESPALDO = 8;
    
    
    public final static int IDENTIFICADOR_DEPARTAMENTO_POR_DEFECTO = 2;
    public final static String IDENTIFICADOR_DIVIPOLA_POR_DEFECTO = "05001";
    public final static int IDENTIFICADOR_ESTADO_ACTIVO_AFILIACION = 134;
    public final static String IDENTIFICADOR_REGIMEN_SUBSIDIADO = "1";
    
    private Date fechaActual;
    
    private boolean requeridoReporte;

    public ValidacionDerechosBean() {
        this.objeto = new AsegValidacionDerecho();
        fechaActual = new Date();
        requeridoReporte = false;
        Modulo mod = super.validarModulo(Modulo.ID_ASEGURAMIENTO_VALIDACION_DERECHOS);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            //super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyValidacionDerechos = new LazyDataModel<AsegValidacionDerecho>() {
                private List<AsegValidacionDerecho> listaValidacionDerechos;

                @Override
                public List<AsegValidacionDerecho> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    listaValidacionDerechos = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return listaValidacionDerechos;
                }

                @Override
                public Object getRowKey(AsegValidacionDerecho reporte) {
                    return reporte.getId();
                }

                @Override
                public AsegValidacionDerecho getRowData(String reporteId) {
                    Integer id = Integer.valueOf(reporteId);
                    for (AsegValidacionDerecho validacionDerechos : listaValidacionDerechos) {
                        if (id.equals(validacionDerechos.getId())) {
                            return validacionDerechos;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getValidacionDerechosServicio().cargaInicial(this);
        listar();
    }

    public ValidacionDerechosServicioIface getValidacionDerechosServicio() {
        if (validacionDerechosServicio == null) {
            validacionDerechosServicio = new ValidacionDerechosServicioImpl();
        }
        return validacionDerechosServicio;
    }

    public void setValidacionDerechosServicio(ValidacionDerechosServicioIface validacionDerechosServicio) {
        this.validacionDerechosServicio = validacionDerechosServicio;
    }

    public AsegValidacionDerecho getObjeto() {
        return objeto;
    }

    public void setObjeto(AsegValidacionDerecho objeto) {
        this.objeto = objeto;
    }

    public List<AsegValidacionDerecho> getRegistros() {
        return registros;
    }

    public void setRegistros(List<AsegValidacionDerecho> registros) {
        this.registros = registros;
    }

    public LazyDataModel<AsegValidacionDerecho> getLazyValidacionDerechos() {
        return lazyValidacionDerechos;
    }

    public void setLazyValidacionDerechos(LazyDataModel<AsegValidacionDerecho> lazyValidacionDerechos) {
        this.lazyValidacionDerechos = lazyValidacionDerechos;
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getValidacionDerechosServicio().Accion(this);
    }

    public void ver(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_VER);
        getValidacionDerechosServicio().Accion(this);
        /*RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        */
        procesoFinal();
    }

    public void crear() {
        this.requeridoReporte = true;
        super.setAccion(ACCION_CREAR);
        getValidacionDerechosServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrearValidacionDerechos:panelCrearValidacionDerechos");
        RequestContext.getCurrentInstance().update("frmCrearValidacionDerechos:panelCrearValidacionDerechos");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrearValidacionDerechos').show()");
        procesoFinal();
    }

    public void guardar() {
        if (this.objeto.getAdjuntoStream() != null) {
            super.setAccion(ACCION_GUARDAR);
            getValidacionDerechosServicio().Accion(this);
            if (!super.isError()) {
                RequestContext.getCurrentInstance().execute("PF('dialogoCrearValidacionDerechos').hide()");
            }
            procesoFinal();
        }else {
            this.addError("No se ha cargado el archivo.");
            procesoFinal();
        }
    }

    public void editar(int id) {
        
        procesoFinal();
    }

    public void modificar() {
        procesoFinal();
    }

    public void borrar(int id) {

        procesoFinal();
    }
    
    public void abortar(int id) {
        super.setAccion(ACCION_ADICIONAL_2);
        this.objeto = new AsegValidacionDerecho(id);
        getValidacionDerechosServicio().Accion(this);
        procesoFinal();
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
                RequestContext.getCurrentInstance().update("frmValidacionDerechos");
                break;
            case Url.ACCION_LISTAR:
                crearLog(getObjeto().toString());
                break;
            case Url.ACCION_ADICIONAL_2:
                RequestContext.getCurrentInstance().update("frmValidacionDerechos");
                break;
        }
        generarMensajes();
    }
    
    public String getTipoArchivo(int tipo) {
        String descripcion;
        switch(tipo) {
            case TIPO_ARCHIVO_AFILIADOS_NUEVOS:
                descripcion = "Afiliados Nuevos (MS)";
            break;
            case TIPO_ARCHIVO_NOVEDADES:
                descripcion = "Novedades de Afiliado (NS)";
            break;
            case TIPO_ARCHIVO_TRASLADOS:
                descripcion = "Solicitud Traslado de Afiliados (S1)";
            break;
            case TIPO_ARCHIVO_PORTABILIDAD:
                descripcion = "Portabilidad";
            break;
            case TIPO_ARCHIVO_DIGITACION_USUARIOS:
                descripcion = "Digitado por Usuario";
            break;
            case TIPO_ARCHIVO_ENCUESTAS_AFILIADOS:
                descripcion = "Encuestas Afiliados";
            break;
            case TIPO_ARCHIVO_NOVEDADES_ASEGURAMIENTO:
                descripcion = "Actualización de Datos";
            break;
            case TIPO_ARCHIVO_AFILIADOS_RESPALDO:
                descripcion = "Reporte Afiliados - Respaldo";
            break;
            default:
                descripcion = "";
            break;
        }
        
        return descripcion;
    }
    
    public String getEstado(int tipo) {
        String descripcion;
        switch(tipo) {
            case ESTADO_EN_PROCESO:
                descripcion = "En Proceso";
            break;
            case ESTADO_PROCESADO:
                descripcion = "Finalizado";
            break;
            case ESTADO_ABORTADO:
                descripcion = "Abortado";
            break;
            case ESTADO_RECHAZADO:
                descripcion = "Rechazado";
            break;
            default:
                descripcion = "";
            break;
        }
        return descripcion;
    }
    
    public boolean validarEstadoCarga(int estado) {
        boolean deshabilitar = true;
        if (estado == ESTADO_PROCESADO) {
            deshabilitar = false;
        }
        return deshabilitar;
    }
    
    public boolean validarEstadoCargaProcesando(int estado) {
        boolean deshabilitar = true;
        if (estado == ESTADO_EN_PROCESO) {
            deshabilitar = false;
        }
        return deshabilitar;
    }
    
    public void cargarAdjunto(FileUploadEvent event) throws IOException {
        try {
            UploadedFile archivo = event.getFile();
            this.objeto.setAdjuntoStream(archivo.getInputstream());
            String nombreAdjunto = FilenameUtils.getName(event.getFile().getFileName());
            int indiceExtension = nombreAdjunto.lastIndexOf(".");
            this.objeto.setArchivo(nombreAdjunto.substring(0,indiceExtension));
            // llamamos al guardar
            this.guardar();
        } catch (IOException ex) {
            Logger.getLogger(CargaMasivaBean.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public StreamedContent generarArchivoDescarga(AsegValidacionDerecho obj) {
        StreamedContent streamedContent = null;
        try {
            String archivo = obj.getRuta() + obj.getArchivo();
            Path path = Paths.get(archivo);
            byte[] bytes = Files.readAllBytes(path);
            InputStream stream = new ByteArrayInputStream(bytes);
            stream.mark(0); //remember to this position!
            streamedContent = new DefaultStreamedContent(stream, "application/txt", obj.getArchivo());
        } catch (Exception ex) {
            streamedContent = null;
            System.out.println("Error Stream: " + ex.toString() + ex.getMessage());
            addError("Ocurrió un error descargando el archivo desde la ruta especificada.");
            generarMensajes();
        }
        return streamedContent;
    }

    /**
     * @return the fechaActual
     */
    public Date getFechaActual() {
        return fechaActual;
    }

    /**
     * @param fechaActual the fechaActual to set
     */
    public void setFechaActual(Date fechaActual) {
        this.fechaActual = fechaActual;
    }

    /**
     * @return the requeridoReporte
     */
    public boolean isRequeridoReporte() {
        return requeridoReporte;
    }

    /**
     * @param requeridoReporte the requeridoReporte to set
     */
    public void setRequeridoReporte(boolean requeridoReporte) {
        this.requeridoReporte = requeridoReporte;
    }

}
