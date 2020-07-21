/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegCarga;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegDetalleCarga;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.CargaMasivaServicioIface;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.CargaMasivaServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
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
public class CargaMasivaBean extends Url {

    private CargaMasivaServicioIface cargaMasivaServicio;
    private AsegCarga objeto;
    private List<AsegCarga> registros;
    private LazyDataModel<AsegCarga> lazyCargaMasiva;
    
    private List<AsegDetalleCarga> listaDetalleCarga;

    public final static int ESTADO_EN_COLA = 0;
    public final static int ESTADO_PROCESANDO = 1;
    public final static int ESTADO_PROCESADO = 2;
    public final static int ESTADO_ABORTADO = 3;
    
    public final static int ESTADO_DETALLE_CARGA_INGRESADO = 3;
    public final static int ESTADO_DETALLE_CARGA_FALLIDO = 4;
    
    public final static int TIPO_ARCHIVO_AFILIADOS = 1;
    public final static int TIPO_ARCHIVO_NOVEDADES = 2;
    
    public final static int IDENTIFICADOR_DEPARTAMENTO_POR_DEFECTO = 2;
    public final static String IDENTIFICADOR_DIVIPOLA_POR_DEFECTO = "05001";
    public final static int IDENTIFICADOR_ESTADO_ACTIVO_AFILIACION = 134;
    public final static String IDENTIFICADOR_REGIMEN_SUBSIDIADO = "1";

    public CargaMasivaBean() {
        this.objeto = new AsegCarga();
        Modulo mod = super.validarModulo(Modulo.ID_ASEGURAMIENTO_CARGA_MASIVA);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            //super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyCargaMasiva = new LazyDataModel<AsegCarga>() {
                private List<AsegCarga> listaCargas;

                @Override
                public List<AsegCarga> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(AsegCarga portabilidad) {
                    return portabilidad.getId();
                }

                @Override
                public AsegCarga getRowData(String portabilidadId) {
                    Integer id = Integer.valueOf(portabilidadId);
                    for (AsegCarga portabilidad : listaCargas) {
                        if (id.equals(portabilidad.getId())) {
                            return portabilidad;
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

    public CargaMasivaServicioIface getCargaMasivaServicio() {
        if (cargaMasivaServicio == null) {
            cargaMasivaServicio = new CargaMasivaServicioImpl();
        }
        return cargaMasivaServicio;
    }

    public void setCargaMasivaServicio(CargaMasivaServicioIface cargaMasivaServicio) {
        this.cargaMasivaServicio = cargaMasivaServicio;
    }

    public AsegCarga getObjeto() {
        return objeto;
    }

    public void setObjeto(AsegCarga objeto) {
        this.objeto = objeto;
    }

    public List<AsegCarga> getRegistros() {
        return registros;
    }

    public void setRegistros(List<AsegCarga> registros) {
        this.registros = registros;
    }

    public LazyDataModel<AsegCarga> getLazyCargaMasiva() {
        return lazyCargaMasiva;
    }

    public void setLazyCargaMasiva(LazyDataModel<AsegCarga> lazyCargaMasiva) {
        this.lazyCargaMasiva = lazyCargaMasiva;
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
        this.objeto.setTipo(TIPO_ARCHIVO_AFILIADOS);
        RequestContext.getCurrentInstance().reset("frmCrearAdjunto:panelCrearAdjunto");
        RequestContext.getCurrentInstance().update("frmCrearAdjunto:panelCrearAdjunto");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrearAdjunto').show()");
        procesoFinal();
    }

    public void guardar() {
        if (this.objeto.getAdjuntoStream() != null) {
            super.setAccion(ACCION_GUARDAR);
            getCargaMasivaServicio().Accion(this);
            RequestContext.getCurrentInstance().execute("PF('dialogoCrearAdjunto').hide()");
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
        this.objeto = new AsegCarga(id);
        getCargaMasivaServicio().Accion(this);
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
    
    public String getTipoArchivo(int tipo) {
        String descripcion;
        switch(tipo) {
            case 1:
                descripcion = "Afiliados";
            break;
            case 2:
                descripcion = "Novedades de afiliados";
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
            case ESTADO_EN_COLA:
                descripcion = "En Cola";
            break;
            case ESTADO_PROCESANDO:
                descripcion = "Procesando";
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
    
    public void cargarAdjunto(FileUploadEvent event) throws IOException {
        try {
            if (this.objeto.getTipo() != 0 ) {
                UploadedFile archivo = event.getFile();
                this.objeto.setAdjuntoStream(archivo.getInputstream());
                String nombreAdjunto = FilenameUtils.getName(event.getFile().getFileName());
                //int indiceExtension = nombreAdjunto.lastIndexOf(".");
                //String extension = nombreAdjunto.substring(indiceExtension, nombreAdjunto.length());
                this.objeto.setNombre(nombreAdjunto);
                // llamamos al guardar
                this.guardar();
            } else {
                this.addError("Tipo Archivo: Este campo es obligatorio.");
                procesoFinal();
            }
        } catch (IOException ex) {
            Logger.getLogger(CargaMasivaBean.class.getName()).log(Level.SEVERE, null, ex);
        }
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
        if (estado == ESTADO_PROCESANDO || estado == ESTADO_EN_COLA) {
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
            listaDetalleCarga = new ArrayList<>();
            getObjeto().setId(id);
            super.setAccion(ACCION_ADICIONAL_1);
            getCargaMasivaServicio().Accion(this);
            // adicionamos encabezado en la primera línea
            if (getObjeto().getTipo() == TIPO_ARCHIVO_AFILIADOS) {
                texto = "id,consecutivo,existe_bdua,serial_bdua,tipo_documento_bdua,numero_documento_bdua,primer_apellido_bdua,segundo_apellido_bdua,primer_nombre_bdua,segundo_nombre_bdua,fecha_nacimiento_bdua,genero_bdua,tipo_documento,numero_documento,primer_apellido,segundo_apellido,primer_nombre,segundo_nombre,fecha_nacimiento,genero,fecha_expedicion_cedula,tipo_documento_cf,numero_documento_cf,fecha_afiliacion_sgsss,fecha_afiliacion_eps,tipo_beneficiario,estado_afiliacion,origen_afiliado,parentesco_cotizante,autoriza_envio_sms,autoriza_envio_email,telefono_fijo,telefono_movil,email,afiliacion_ubicaciones,zona,direccion_residencia,nivel_sisben,puntaje_sisben,ficha_sisben,fecha_sisben,primaria_prestador_sedes_id,discapacidad,tipo_discapacidad,condicion_discapacidad,fecha_Inicio_discapacidad,fecha_fin_discapacidad,grupo_poblacional,victima,etnia,estado_civil,estado,detalle_fallo,fecha_hora_proceso\n";
            } else {
                texto = "id,Consecutivo,contrato_afiliado,registro_bdua,serial_bdua,tipo_documento,numero_documento,fecha_expedicion_cedula,primer_apellido,segundo_apellido,primer_nombre,segundo_nombre,fecha_nacimiento,genero,estado_civil,origen_afiliado,tipo_beneficiario,parentesco_cotizante,tipo_documento_cf,numero_documento_cf,regimen,fecha_movilidad,categoria_ibc,tipo_cotizante,tipo_documento_aportante,numero_documento_aportante,actividad_economica,arl,afp,ccf,fecha_afiliacion_sgsss,fecha_afiliacion_eps,municipio_afiliacion,municipio_residencia,direccion_residencia,barrio,zona,telefono_fijo,telefono_movil,email,autoriza_envio_sms,autoriza_envio_email,codigo_habilitacion_ips_primaria,grupo_poblacional,victima,etnia,nivel_sisben,puntaje_sisben,ficha_sisben,fecha_sisben,discapacidad,tipo_discapacidad,condicion_discapacidad,fecha_Inicio_discapacidad,fecha_fin_discapacidad,modelo_liquidacion,estado_afiliacion,fecha_novedad,causa_novedad,observacion,estado,detalle_fallo,fecha_hora_proceso\n";
            }
            
            if(getListaDetalleCarga().size() > 0){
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
                RequestContext.getCurrentInstance().reset("frmCrearAdjunto:panelCrearAdjunto");
                RequestContext.getCurrentInstance().update("frmCrearAdjunto:panelCrearAdjunto");
            }
        } catch (Exception ex) {
            streamedContent2 = null;
            System.out.println("Error Stream: " + ex.toString() + ex.getMessage());
        }
        return streamedContent2;
    }

    /**
     * @return the listaDetalleCarga
     */
    public List<AsegDetalleCarga> getListaDetalleCarga() {
        return listaDetalleCarga;
    }

    /**
     * @param listaDetalleCarga the listaDetalleCarga to set
     */
    public void setListaDetalleCarga(List<AsegDetalleCarga> listaDetalleCarga) {
        this.listaDetalleCarga = listaDetalleCarga;
    }
    
    public void cargarDato() {
        
    }

}
