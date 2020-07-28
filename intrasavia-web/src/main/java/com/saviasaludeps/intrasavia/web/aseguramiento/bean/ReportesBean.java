/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegInforme;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegDetalleCarga;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.ReportesServicioIface;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.ReportesServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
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
    //public final static int TIPO_ARCHIVO_NOVEDADES = 2;
    
    public final static int IDENTIFICADOR_DEPARTAMENTO_POR_DEFECTO = 2;
    public final static String IDENTIFICADOR_DIVIPOLA_POR_DEFECTO = "05001";
    public final static int IDENTIFICADOR_ESTADO_ACTIVO_AFILIACION = 134;
    public final static String IDENTIFICADOR_REGIMEN_SUBSIDIADO = "1";
    
    private Date fechaActual;

    public ReportesBean() {
        this.objeto = new AsegInforme();
        fechaActual = new Date();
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
        getCargaMasivaServicio().cargaInicial(this);
        listar();
    }

    public ReportesServicioIface getCargaMasivaServicio() {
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
        getCargaMasivaServicio().Accion(this);
    }

    public void ver(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_VER);
        getCargaMasivaServicio().Accion(this);
        /*RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        */
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getCargaMasivaServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrearReporte:panelCrearReporte");
        RequestContext.getCurrentInstance().update("frmCrearReporte:panelCrearReporte");
        RequestContext.getCurrentInstance().execute("PF('dialogoGenerarReporte').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getCargaMasivaServicio().Accion(this);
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
            case 1:
                descripcion = "Afiliados Nuevos (MS)";
            break;
            case 2:
                descripcion = "Novedades de Afiliado (NS)";
            break;
            case 3:
                descripcion = "Solicitud Traslado de Afiliados (S1)";
            break;
            case 4:
                descripcion = "Portabilidad";
            break;
            case 5:
                descripcion = "Digitalización de Usuarios";
            break;
            case 6:
                descripcion = "Encuestas Afiliados";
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
    
    public StreamedContent generarArchivoResultados(int id) {
        StreamedContent streamedContent2 = null;
        int indiceExtension;
        String extension;
        String nombre;
        String texto = "" ;
        try {
            //listaDetalleCarga = new ArrayList<>();
            getObjeto().setId(id);
            super.setAccion(ACCION_ADICIONAL_1);
            getCargaMasivaServicio().Accion(this);
            // adicionamos encabezado en la primera línea
            if (getObjeto().getTipo() == TIPO_ARCHIVO_AFILIADOS_NUEVOS) {
                texto = "id,consecutivo,existe_bdua,serial_bdua,tipo_documento_bdua,numero_documento_bdua,primer_apellido_bdua,segundo_apellido_bdua,primer_nombre_bdua,segundo_nombre_bdua,fecha_nacimiento_bdua,genero_bdua,tipo_documento,numero_documento,primer_apellido,segundo_apellido,primer_nombre,segundo_nombre,fecha_nacimiento,genero,fecha_expedicion_cedula,tipo_documento_cf,numero_documento_cf,fecha_afiliacion_sgsss,fecha_afiliacion_eps,tipo_beneficiario,estado_afiliacion,origen_afiliado,parentesco_cotizante,autoriza_envio_sms,autoriza_envio_email,telefono_fijo,telefono_movil,email,afiliacion_ubicaciones,zona,direccion_residencia,nivel_sisben,puntaje_sisben,ficha_sisben,fecha_sisben,primaria_prestador_sedes_id,discapacidad,tipo_discapacidad,condicion_discapacidad,fecha_Inicio_discapacidad,fecha_fin_discapacidad,grupo_poblacional,victima,etnia,estado_civil,estado,detalle_fallo,fecha_hora_proceso\n";
            } else {
                texto = "id,Consecutivo,contrato_afiliado,registro_bdua,serial_bdua,tipo_documento,numero_documento,fecha_expedicion_cedula,primer_apellido,segundo_apellido,primer_nombre,segundo_nombre,fecha_nacimiento,genero,estado_civil,origen_afiliado,tipo_beneficiario,parentesco_cotizante,tipo_documento_cf,numero_documento_cf,regimen,fecha_movilidad,categoria_ibc,tipo_cotizante,tipo_documento_aportante,numero_documento_aportante,actividad_economica,arl,afp,ccf,fecha_afiliacion_sgsss,fecha_afiliacion_eps,municipio_afiliacion,municipio_residencia,direccion_residencia,barrio,zona,telefono_fijo,telefono_movil,email,autoriza_envio_sms,autoriza_envio_email,codigo_habilitacion_ips_primaria,grupo_poblacional,victima,etnia,nivel_sisben,puntaje_sisben,ficha_sisben,fecha_sisben,discapacidad,tipo_discapacidad,condicion_discapacidad,fecha_Inicio_discapacidad,fecha_fin_discapacidad,modelo_liquidacion,estado_afiliacion,fecha_novedad,causa_novedad,observacion,estado,detalle_fallo,fecha_hora_proceso\n";
            }
            
            /*if(getListaDetalleCarga().size() > 0){
                //Stream streamDetalle = this.listaDetalleCarga.stream();
                for (AsegDetalleCarga dc: this.listaDetalleCarga) {
                    texto = texto + dc.toString();
                }
                // construimos el nombre del archivo
                indiceExtension = this.objeto.getArchivo().lastIndexOf(".");
                extension = this.objeto.getArchivo().substring(indiceExtension, this.objeto.getArchivo().length());
                nombre = this.objeto.getArchivo().substring(0, indiceExtension) + "_" + this.objeto.getId() + extension;
                //debemos generar la cadena de bytes a partir de los registros en la lista
                byte[] bytes = texto.getBytes();
                //byte[] bytes = JasperRunManager.runReportToPdf(is, parameters, beanColDataSource);
                InputStream stream = new ByteArrayInputStream(bytes);
                stream.mark(0); //remember to this position!
                streamedContent2 = new DefaultStreamedContent(stream, "application/txt", nombre );
            }else{
                addError("No se encontraron datos para generar el archivo");
                generarMensajes();
                RequestContext.getCurrentInstance().reset("frmCrearReporte:panelCrearReporte");
                RequestContext.getCurrentInstance().update("frmCrearReporte:panelCrearReporte");
            }*/
        } catch (Exception ex) {
            streamedContent2 = null;
            System.out.println("Error Stream: " + ex.toString() + ex.getMessage());
        }
        return streamedContent2;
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

}
