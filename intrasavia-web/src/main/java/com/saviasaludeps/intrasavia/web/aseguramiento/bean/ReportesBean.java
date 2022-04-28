/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegInforme;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.ReportesServicioIface;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.ReportesServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.StreamedContent;

@ManagedBean
@ViewScoped
public class ReportesBean extends Url {

    private ReportesServicioIface reporteServicio;
    private AsegInforme objeto;
    private List<AsegInforme> registros;
    private LazyDataModel<AsegInforme> lazyReportes;

    public final static int ESTADO_EN_PROCESO = 1;
    public final static int ESTADO_PROCESADO = 2;
    public final static int ESTADO_RECHAZADO = 3;
    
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

    public ReportesBean() {
        this.objeto = new AsegInforme();
        fechaActual = new Date();
        requeridoReporte = false;
        Modulo mod = super.validarModulo(Modulo.ID_ASEGURAMIENTO_REPORTES);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            //super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyReportes = new LazyDataModel<AsegInforme>() {
                private List<AsegInforme> listaReportes;

                @Override
                public List<AsegInforme> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    listaReportes = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return listaReportes;
                }

                @Override
                public Object getRowKey(AsegInforme reporte) {
                    return reporte.getId();
                }

                @Override
                public AsegInforme getRowData(String reporteId) {
                    Integer id = Integer.valueOf(reporteId);
                    for (AsegInforme reporte : listaReportes) {
                        if (id.equals(reporte.getId())) {
                            return reporte;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getReporteServicio().cargaInicial(this);
        listar();
    }

    public ReportesServicioIface getReporteServicio() {
        if (reporteServicio == null) {
            reporteServicio = new ReportesServicioImpl();
        }
        return reporteServicio;
    }

    public void setCargaMasivaServicio(ReportesServicioIface reporteServicio) {
        this.reporteServicio = reporteServicio;
    }

    public AsegInforme getObjeto() {
        return objeto;
    }

    public void setObjeto(AsegInforme objeto) {
        this.objeto = objeto;
    }

    public List<AsegInforme> getRegistros() {
        return registros;
    }

    public void setRegistros(List<AsegInforme> registros) {
        this.registros = registros;
    }

    public LazyDataModel<AsegInforme> getLazyReportes() {
        return lazyReportes;
    }

    public void setLazyReportes(LazyDataModel<AsegInforme> lazyReportes) {
        this.lazyReportes = lazyReportes;
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getReporteServicio().Accion(this);
    }

    public void ver(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_VER);
        getReporteServicio().Accion(this);
        /*RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        */
        procesoFinal();
    }

    public void crear() {
        this.requeridoReporte = true;
        super.setAccion(ACCION_CREAR);
        getReporteServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrearReporte:panelCrearReporte");
        RequestContext.getCurrentInstance().update("frmCrearReporte:panelCrearReporte");
        RequestContext.getCurrentInstance().execute("PF('dialogoGenerarReporte').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getReporteServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoGenerarReporte').hide()");
        }
        procesoFinal();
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

    public void generarCertificado(int id) {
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
                RequestContext.getCurrentInstance().update("frmReportes");
                break;
            case Url.ACCION_LISTAR:
                crearLog(getObjeto().toString());
                break;
            case Url.ACCION_ADICIONAL_2:
                RequestContext.getCurrentInstance().update("frmReportes");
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
                descripcion = "Procesado";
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
    
    public boolean validarEstadoCarga(int estado, int tipo) {
        boolean deshabilitar = true;
        //2020-09-17 jyperez adición nuevo reporte respaldo - No se imprime
        if (estado == ESTADO_PROCESADO && tipo != TIPO_ARCHIVO_AFILIADOS_RESPALDO) {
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
    
    public StreamedContent generarArchivoReporte(AsegInforme obj) {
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
    
    public void validarReporteObligatorio() {
        if (this.objeto.getTipo() == TIPO_ARCHIVO_NOVEDADES_ASEGURAMIENTO) {
            this.requeridoReporte = false;
        }else {
            this.requeridoReporte = true;
        }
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
