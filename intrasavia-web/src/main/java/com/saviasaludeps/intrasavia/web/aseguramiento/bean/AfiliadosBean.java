/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAdjunto;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegEncuestaPregunta;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegRadicadoNovedad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegRegistroNovedad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegTabulacionEncuesta;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegTraslado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.ReporteAfiliacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.ReporteEncuesta016;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.AfiliadosServicioIface;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.AfiliadosServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_ADICIONAL_1;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRParameter;
import net.sf.jasperreports.engine.JasperRunManager;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.io.FilenameUtils;
import org.primefaces.context.RequestContext;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.StreamedContent;
import org.primefaces.model.UploadedFile;

/**
 *
 * @author José Pérez Hernández
 */
@ManagedBean
@ViewScoped
public class AfiliadosBean extends Url {

    public final static String ESTADO_AFILIACION_PENDIENTE_SOPORTE = "777";
    public final static String ESTADO_AFILIACION_ACTIVO = "101";
    public final static String ESTADO_AFILIACION_INACTIVO = "102";
    public final static String ESTADO_AFILIACION_SUSPENDIDO = "103";
    public final static String ESTADO_AFILIACION_RETIRADO = "104";
    public final static String ESTADO_AFILIACION_FALLECIDO = "107";

    public static final String REGIMEN_SUBSIDIADO = "1";
    public static final String REGIMEN_CONTRIBUTIVO = "2";

    public static final String MODELO_LIQUIDACION_CAPITA = "0";
    public static final String MODELO_LIQUIDACION_EVENTO = "1";

    public final static int IDENTIFICADOR_DEPARTAMENTO_POR_DEFECTO = 2;
    public final static int IDENTIFICADOR_MEDELLIN = 3;

    public final static String NIVEL_1_SISBEN = "1";
    public final static String NIVEL_2_SISBEN = "2";

    public final static String ZONA_URBANA = "U";
    public final static String ZONA_RURAL = "R";

    public final static String IDENTIFICADOR_DIVIPOLA_POR_DEFECTO = "05001";

    public final static String TIPO_AFILIADO_BENEFICIARIO = "102";
    public final static String ORIGEN_AFILIADO_NACIMIENTO = "NPNA";
    public final static String ORIGEN_AFILIADO_TRASLADO_OTRA_EPS = "TSOE";
    public final static String ORIGEN_AFILIADO_TRASLADO_EPS_LIQUIDADA = "296";
    public final static String ORIGEN_AFILIADO_AFILIACION_TRANSACCIONAL_SAT = "ASAT";

    public final static String TIPO_DOCUMENTO_CEDULA_DE_CIUDADANIA = "CC";
    public final static String TIPO_DOCUMENTO_ADULTO_SIN_IDENTIFICACION = "AS";
    public final static String TIPO_DOCUMENTO_CARNE_DIPLOMATICO = "CD";
    public final static String TIPO_DOCUMENTO_CEDULA_EXTRANGERIA = "CE";
    public final static String TIPO_DOCUMENTO_CERTIFICADO_NACIDO_VIVO = "CN";
    public final static String TIPO_DOCUMENTO_MENOR_SIN_IDENTIFICACION = "MS";
    public final static String TIPO_DOCUMENTO_NIT = "NI";
    public final static String TIPO_DOCUMENTO_NIUP = "NU";
    public final static String TIPO_DOCUMENTO_PASAPORTE = "PA";
    public final static String TIPO_DOCUMENTO_PERMISO_ESPECIAL_PERMANENCIA = "PE";
    public final static String TIPO_DOCUMENTO_REGISTRO_CIVIL = "RC";
    public final static String TIPO_DOCUMENTO_RUT = "RUT";
    public final static String TIPO_DOCUMENTO_SALVOCONDUCTO = "SC";
    public final static String TIPO_DOCUMENTO_TARJETA_IDENTIDAD = "TI";
    public final static String GRUPO_POBLACIONAL_POBLACION_SISBENIZADA = "5";
    public final static String GRUPO_POBLACIONAL_POBLACION_31 = "31";
    public final static String CONDICION_DISCAPACIDAD_TEMPORAL = "2";
    public final static String CAUSA_NOVEDAD_MOVILIDAD_INGRESO_SUBSIDIADO = "IS-36";
    
    
    public final static int TIPO_ARCHIVO_NOVEDADES = 50;

    private AfiliadosServicioIface afiliadoServicio;
    private AsegAfiliado objeto;
    private AsegAfiliado objetoAnterior;
    private AsegTraslado objetoTraslado;

    private List<AsegRadicadoNovedad> listaRadicados = new ArrayList();
    private List<AsegAdjunto> listaAdjuntos = new ArrayList();
    private AsegAdjunto adjunto;

    private List<AsegTabulacionEncuesta> ListaEncuestaAfiliado;
    private List<AsegEncuestaPregunta> listaPreguntasEncuesta;
    private List<AsegAfiliado> registros;
    private LazyDataModel<AsegAfiliado> lazyAfiliado;
    private List<Maestro> listaTiposDocumento;
    private HashMap<Integer, Maestro> hashTiposDocumento;
    private List<Maestro> listaTiposGenero;
    private HashMap<Integer, Maestro> hashTiposGenero;
    private List<Maestro> listaEstadosAfiliacion;
    private List<Maestro> listaEstadosAfiliacionListar;
    private HashMap<String, Maestro> hashValorEstadosAfiliacion;
    private HashMap<Integer, Maestro> hashEstadosAfiliacion;
    private List<Maestro> listaOrigenAfiliado;
    private HashMap<Integer, Maestro> hashOrigenAfiliado;
    private List<Maestro> listaGrupoPoblacional;
    private HashMap<Integer, Maestro> hashGrupoPoblacional;
    private List<Maestro> listaCausaNovedad;
    private HashMap<Integer, Maestro> hashCausaNovedad;
    private List<Maestro> listaCajaCompensacion;
    private HashMap<Integer, Maestro> hashCajaCompensacion;
    private List<Maestro> listaARL;
    private HashMap<Integer, Maestro> hashARL;
    private List<Maestro> listaAFP;
    private HashMap<Integer, Maestro> hashAFP;
    private List<Maestro> listaActividadEconomica;
    private HashMap<Integer, Maestro> hashActividadEconomica;

    private boolean estaHabilitadoCampo = false;

    private List<Ubicacion> ubicaciones;
    private HashMap<Integer, Ubicacion> ubicacionesRecursiva;
    
    private List<Maestro> listadoEps;
    private HashMap<Integer, Maestro> listadoEpsRecursiva;

    private boolean beneficiario;

    private List<CntPrestadorSede> listaPrestadoresSedes;
    private HashMap<String, CntPrestadorSede> hashPrestadoresSedes;

    private List<AsegAfiliado> listaGrupoFamiliarAfiliado;

    private List<AsegPortabilidad> listaPortabilidadAfiliado;

    private Ubicacion ubicacionConsulta;
    //private CntPrestadorSede prestadorSedeConsulta; OK

    private boolean afiliadoExistente;
    private String mensajeAfiliadoExistente;

    private boolean afiliadoCFExistente;
    private String mensajeAfiliadoCFExistente;

    private Date fechaActual;

    private List<AsegRegistroNovedad> listaHistorialNovedad;
    private LazyDataModel<AsegRegistroNovedad> lazyHistorial;
    private ParamConsulta paramConsultaHistorial;

    // Objetos carga de archivos
    //private List<UploadedFile> listArchivo;
    private UploadedFile archivo;
    private List<AsegAdjunto> listaArchivos;
    private int tipoArchivo;
    private Date fechaNovedad;
    
    //variables edición
    //private int estadoAfiliado; ok
    //private String regimenAfiliado; ok
    private boolean habilitarCategoriaIBC;
    //private int municipioAfiliado; ok
    //private String primerNombre; ok
    //private String primerApellido; ok
    //private Date fechaNacimiento; ok
    //private int maeTipoDocumento; ok
    //private String numeroDocumento; ok
    private boolean consultarResidencia;
    private boolean trasladoExistente;
    //2020-08-24 jyperez INC 279
    private boolean trasladoEPS;
    
    // variables hash
    private LinkedHashMap<String, String> hashTipoAfiliado;
    
    // variables hash
    private LinkedHashMap<String, String> hashNivelSisben;

//    private List<AsegRadicadoNovedad> listaRadicadoAfiliado;
    private AsegRadicadoNovedad objetoRadicado;

    //Objetos reporte 016
    private ReporteEncuesta016 reporte;
    private List<ReporteEncuesta016> listaReporte016;
    
    //Objetos reporte afiliciacion
    private ReporteAfiliacion reporteAfiliacion;
    private List<ReporteAfiliacion> listaReporteAfiliacion;
    
    //2020-10-28 jyperez Ajustes Adición Homónimos
    private List<String> registrosHomonimos;
    //variable con la cual controlaremos la accion de la ventaja (acción crear = true - acción modificar = false)
    private boolean accionCrear;
    

    public AfiliadosBean() {
        accionCrear = true;
        registrosHomonimos = new ArrayList<String>();
        fechaActual = new Date();
        this.objeto = new AsegAfiliado();
        this.objetoAnterior = new AsegAfiliado();
        this.objeto.setPrimariaPrestadorSede(new CntPrestadorSede());
        this.objetoTraslado = new AsegTraslado();
        //this.prestadorSedeConsulta = new CntPrestadorSede(); OK
        ListaEncuestaAfiliado = new ArrayList<>();
        listaGrupoFamiliarAfiliado = new ArrayList<AsegAfiliado>();
        listaPortabilidadAfiliado = new ArrayList<AsegPortabilidad>();
        this.objetoRadicado = new AsegRadicadoNovedad();
//        listaRadicadoAfiliado = new ArrayList<>();
        listaArchivos = new ArrayList<>();
        this.reporte = new ReporteEncuesta016();
        Modulo mod = super.validarModulo(Modulo.ID_ASEGURAMIENTO_GESTION_AFILIADOS);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyAfiliado = new LazyDataModel<AsegAfiliado>() {

                private List<AsegAfiliado> vendedores;

                @Override
                public List<AsegAfiliado> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(AsegAfiliado vendedor) {
                    return vendedor.getId();
                }

                @Override
                public AsegAfiliado getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (AsegAfiliado vendedor : vendedores) {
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
        //jyperez aca se llama la carga inicial
        getAfiliadosServicio().cargaInicial(this);
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public AsegAfiliado getObjeto() {
        return objeto;
    }

    public void setObjeto(AsegAfiliado objeto) {
        this.objeto = objeto;
    }

    public List<AsegRadicadoNovedad> getListaRadicados() {
        return listaRadicados;
    }

    public void setListaRadicados(List<AsegRadicadoNovedad> listaRadicados) {
        this.listaRadicados = listaRadicados;
    }

    public List<AsegAdjunto> getListaAdjuntos() {
        return listaAdjuntos;
    }

    public void setListaAdjuntos(List<AsegAdjunto> listaAdjuntos) {
        this.listaAdjuntos = listaAdjuntos;
    }

    public AsegAdjunto getAdjunto() {
        return adjunto;
    }

    public void setAdjunto(AsegAdjunto adjunto) {
        this.adjunto = adjunto;
    }

    public List<AsegAfiliado> getRegistros() {
        return registros;
    }

    public void setRegistros(List<AsegAfiliado> registros) {
        this.registros = registros;
    }

    public LazyDataModel<AsegAfiliado> getLazyAfiliado() {
        return lazyAfiliado;
    }

    public void setLazyAfiliado(LazyDataModel<AsegAfiliado> lazyAfiliado) {
        this.lazyAfiliado = lazyAfiliado;
    }

    public AfiliadosServicioIface getVendedorServicio() {
        return afiliadoServicio;
    }

    public void setVendedorServicio(AfiliadosServicioIface afiliadoServicio) {
        this.afiliadoServicio = afiliadoServicio;
    }

    public AfiliadosServicioIface getAfiliadosServicio() {
        if (afiliadoServicio == null) {
            afiliadoServicio = new AfiliadosServicioImpl();
        }
        return afiliadoServicio;
    }

    public void setAfiliadoServicio(AfiliadosServicioIface afiliadoServicio) {
        this.afiliadoServicio = afiliadoServicio;
    }

    public List<Maestro> getListaTiposDocumento() {
        return listaTiposDocumento;
    }

    public void setListaTiposDocumento(List<Maestro> listaTiposDocumento) {
        this.listaTiposDocumento = listaTiposDocumento;
    }

    public HashMap<Integer, Maestro> getHashTiposDocumento() {
        return hashTiposDocumento;
    }

    public void setHashTiposDocumento(HashMap<Integer, Maestro> hashTiposDocumento) {
        this.hashTiposDocumento = hashTiposDocumento;
    }

    public List<Maestro> getListaTiposGenero() {
        return listaTiposGenero;
    }

    public void setListaTiposGenero(List<Maestro> listaTiposGenero) {
        this.listaTiposGenero = listaTiposGenero;
    }

    public HashMap<Integer, Maestro> getHashTiposGenero() {
        return hashTiposGenero;
    }

    public void setHashTiposGenero(HashMap<Integer, Maestro> hashTiposGenero) {
        this.hashTiposGenero = hashTiposGenero;
    }

    public String getTipoGenero(Integer id) {
        try {
            return hashTiposGenero.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public String getTipoDocumento(Integer id) {
        try {
            return hashTiposDocumento.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getAfiliadosServicio().Accion(this);
    }

    public void refrescarHistorial() {
        super.setAccion(Url.ACCION_ADICIONAL_1);
        getAfiliadosServicio().Accion(this);
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getAfiliadosServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void verHistorialNovedades(int _id) {
        //getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_1);
        inicializarTablaHistorialAfiliados(_id);
        getAfiliadosServicio().Accion(this);
        if (!super.isError()) {
            //RequestContext.getCurrentInstance().reset("frmHistorial");
            RequestContext.getCurrentInstance().update("frmHistorial");
            RequestContext.getCurrentInstance().execute("PF('dialogoHistorial').show()");
        }
        procesoFinal();
    }

    public void inicializarTablaHistorialAfiliados(int id) {
        this.setParamConsultaHistorial(new ParamConsulta());
        this.getParamConsultaHistorial().setEmpresaId(id);// este valor será nuestro diferenciador a nivel de afiliado
        lazyHistorial = new LazyDataModel<AsegRegistroNovedad>() {

            private List<AsegRegistroNovedad> novedades;

            @Override
            public List<AsegRegistroNovedad> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                //usamos el mismo getParamConsulta pero validamos si debemos cambiarlo
                getParamConsultaHistorial().setPrimerRegistro(primerRegistro);
                getParamConsultaHistorial().setRegistrosPagina(registrosPagina);
                getParamConsultaHistorial().setOrden(orden);
                getParamConsultaHistorial().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                getParamConsultaHistorial().setFiltros(filtros);
                refrescarHistorial();
                novedades = getListaHistorialNovedad();
                setRowCount(getParamConsultaHistorial().getCantidadRegistros());
                return novedades;
            }

            @Override
            public Object getRowKey(AsegRegistroNovedad novedades) {
                return novedades.getId();
            }

            @Override
            public AsegRegistroNovedad getRowData(String novedadesId) {
                Integer id = Integer.valueOf(novedadesId);
                for (AsegRegistroNovedad novedad : novedades) {
                    if (id.equals(novedad.getId())) {
                        return novedad;
                    }
                }
                return null;
            }

        };

    }

    public void crear() {
        //2020-10-29 jyperez se inicializa variable para manejar ventana de homonimos
        accionCrear = true;
        super.setAccion(ACCION_CREAR);
        getAfiliadosServicio().Accion(this);
        marcarBeneficiario();
        cargarPreguntasEncuesta();
        this.setAfiliadoExistente(false);
        this.setAfiliadoCFExistente(false);
        this.setConsultarResidencia(false);
        //2020-08-20 jyperez Control de cambios población 31
        cargarListaNivelSisben();
        //RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        resetearFormularioCrear();
        //RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        actualizarFormularioCrear();
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        RequestContext.getCurrentInstance().execute("PF('dialogoHomonimo').hide();");
        super.setAccion(ACCION_GUARDAR);
        // valores establecidos por Defecto
        this.objeto.setRegimen(AfiliadosBean.REGIMEN_SUBSIDIADO);
        this.objeto.setModeloLiquidacion(AfiliadosBean.MODELO_LIQUIDACION_EVENTO);
        this.objeto.setIdAfiliado("0");
        this.objeto.setMaeEstadoAfiliacion(getIdEstadoAfiliacion(AfiliadosBean.ESTADO_AFILIACION_PENDIENTE_SOPORTE));
        this.objeto.setResidenciaUbicacion(this.objeto.getAfiliacionUbicacion());
        // 2020-07-21 jyperez valor sincronizado inicializado en cero mantis 26X
        this.objeto.setSincronizado(0);
        //2020-08-19 jyperez se obtiene el registro de EPS si fué seleccionado y se almacena el id en el objeto traslado
        if (this.objetoTraslado != null) {
            if (this.objetoTraslado.getMaestroEps() != null) {
                this.objetoTraslado.setMaeEpsOrigenId(this.objetoTraslado.getMaestroEps().getId());
            }
        }
        getAfiliadosServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        //2020-10-29 jyperez se inicializa variable para manejar ventana de homonimos
        accionCrear = false;
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        // adicionamos acá la condición de que consulte por residencia
        this.setConsultarResidencia(true);
        getAfiliadosServicio().Accion(this);
        marcarBeneficiario();
        try {
            //20202-06-04 copiamos el objeto de edición en un objeto anterior
            //this.objetoAnterior = this.objeto;
            objetoAnterior = (AsegAfiliado) objeto.clone();
        } catch (CloneNotSupportedException ex) {
            this.objetoAnterior = this.objeto;
        }
        //this.prestadorSedeConsulta = objeto.getPrimariaPrestadorSede(); OK
        this.setAfiliadoExistente(false);
        this.setAfiliadoCFExistente(false);
        //this.setHabilitarCategoriaIBC(false);
        activarCategoriaIBC();
        //this.setEstadoAfiliado(objeto.getMaeEstadoAfiliacion()); OK
        //this.setRegimenAfiliado(objeto.getRegimen()); OK
        //2020-05-20 se cambia al municipio de residencia
        /*if (objeto.getResidenciaUbicacion() != null) {
            this.setMunicipioAfiliado(objeto.getResidenciaUbicacion().getId());
        } else {
            this.setMunicipioAfiliado(0);
        } OK */
        //this.setPrimerNombre(objeto.getPrimerNombre()); OK
        //this.setPrimerApellido(objeto.getPrimerApellido()); Ok
        //this.setFechaNacimiento(objeto.getFechaNacimiento()); OK
        //this.setMaeTipoDocumento(objeto.getMaeTipoDocumento()); OK
        //this.setNumeroDocumento(objeto.getNumeroDocumento()); Ok
        cargarListaTipoAfiliado();
        //2020-08-20 jyperez Control de cambios población 31
        cargarListaNivelSisben();
        actualizarListaCausaNovedad();
        //RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        resetearFormularioEditar();
        //RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        actualizarFormularioEditar();
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");

        procesoFinal();
    }

    public void modificar() {
        RequestContext.getCurrentInstance().execute("PF('dialogoHomonimo').hide();");
        super.setAccion(ACCION_MODIFICAR);
        this.objeto.setFechaCambioEstadoEps(this.objeto.getFechaNovedad());
        //si el cambio es una reactivacion ( osea a estado Activo)
        if (this.objetoAnterior.getMaeEstadoAfiliacion() != this.objeto.getMaeEstadoAfiliacion() &&
                this.hashEstadosAfiliacion.get(this.objeto.getMaeEstadoAfiliacion()).getValor().equals(ESTADO_AFILIACION_ACTIVO) ) {
            this.objeto.setFechaReactivacion(this.objeto.getFechaNovedad());
            
        } else if (this.objetoAnterior.getMaeEstadoAfiliacion() != this.objeto.getMaeEstadoAfiliacion() &&
                this.hashEstadosAfiliacion.get(this.objeto.getMaeEstadoAfiliacion()).getValor().equals(ESTADO_AFILIACION_RETIRADO) ) {
            this.objeto.setFechaEgresoEps(this.objeto.getFechaNovedad());
        } else if (this.objetoAnterior.getMaeEstadoAfiliacion() != this.objeto.getMaeEstadoAfiliacion() &&
                this.hashEstadosAfiliacion.get(this.objeto.getMaeEstadoAfiliacion()).getValor().equals(ESTADO_AFILIACION_FALLECIDO) ) {
            this.objeto.setFechaEgresoEps(this.objeto.getFechaNovedad());
        }
        // 2020-05-27 jyperez ajuste 211: actualizar valor sincronizado a 0
        this.objeto.setSincronizado(0);
        //2020-08-19 jyperez se obtiene el registro de EPS si fué seleccionado y se almacena el id en el objeto traslado
        if (this.objetoTraslado != null) {
            if (this.objetoTraslado.getMaestroEps() != null) {
                this.objetoTraslado.setMaeEpsOrigenId(this.objetoTraslado.getMaestroEps().getId());
            }
        }
        getAfiliadosServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getAfiliadosServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmAfiliados");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }
        }
        generarMensajes();
    }

    /**
     * @return the listaEstadosAfiliacion
     */
    public List<Maestro> getListaEstadosAfiliacion() {
        return listaEstadosAfiliacion;
    }

    /**
     * @param listaEstadosAfiliacion the listaEstadosAfiliacion to set
     */
    public void setListaEstadosAfiliacion(List<Maestro> listaEstadosAfiliacion) {
        this.listaEstadosAfiliacion = listaEstadosAfiliacion;
    }

    /**
     * @return the hashEstadosAfiliacion
     */
    public HashMap<Integer, Maestro> getHashEstadosAfiliacion() {
        return hashEstadosAfiliacion;
    }

    /**
     * @param hashEstadosAfiliacion the hashEstadosAfiliacion to set
     */
    public void setHashEstadosAfiliacion(HashMap<Integer, Maestro> hashEstadosAfiliacion) {
        this.hashEstadosAfiliacion = hashEstadosAfiliacion;
    }

    public String getRegimen(String id) {
        String resultado;
        switch (id) {
            case "1":
                resultado = "Subsidiado";
                break;
            case "2":
                resultado = "Contributivo";
                break;
            default:
                resultado = "";
                break;
        }
        return resultado;
    }

    /**
     * @return the listaOrigenAfiliado
     */
    public List<Maestro> getListaOrigenAfiliado() {
        return listaOrigenAfiliado;
    }

    /**
     * @param listaOrigenAfiliado the listaOrigenAfiliado to set
     */
    public void setListaOrigenAfiliado(List<Maestro> listaOrigenAfiliado) {
        this.listaOrigenAfiliado = listaOrigenAfiliado;
    }

    /**
     * @return the hashOrigenAfiliado
     */
    public HashMap<Integer, Maestro> getHashOrigenAfiliado() {
        return hashOrigenAfiliado;
    }

    /**
     * @param hashOrigenAfiliado the hashOrigenAfiliado to set
     */
    public void setHashOrigenAfiliado(HashMap<Integer, Maestro> hashOrigenAfiliado) {
        this.hashOrigenAfiliado = hashOrigenAfiliado;
    }

    /**
     * @return the objetoTraslado
     */
    public AsegTraslado getObjetoTraslado() {
        return objetoTraslado;
    }

    /**
     * @param objetoTraslado the objetoTraslado to set
     */
    public void setObjetoTraslado(AsegTraslado objetoTraslado) {
        this.objetoTraslado = objetoTraslado;
    }

    public void cambiarExigenciaDatosSegunVia() {
        String tipoVia = this.getObjeto().getDireccionVia();
        if (tipoVia != null && !"".equals(tipoVia)) {
            if (tipoVia.equalsIgnoreCase("SD")) {
                cambiarEstadoCamposSinDireccion(true);
            } else {
                cambiarEstadoCamposSinDireccion(false);
            }

        } else {
            cambiarEstadoCamposSinDireccion(true);
        }
        RequestContext.getCurrentInstance().update("frmDireccion");// validar
        RequestContext.getCurrentInstance().reset("frmDireccion");// validar
    }

    private void cambiarEstadoCamposSinDireccion(boolean tipoHabilitacion) {

        setEstaHabilitadoCampo(tipoHabilitacion);
    }

    public void verDireccion() {
        if (objeto.getDireccionVia() == null || this.objeto.getDireccionVia().equals("SD") ) {
            this.estaHabilitadoCampo = true;
        }else {
            this.estaHabilitadoCampo = false;
        }
        RequestContext.getCurrentInstance().update("frmDireccion");
        RequestContext.getCurrentInstance().execute("PF('dialogoDireccion').show()");
        //procesoFinal();
    }

    public void actualizarDireccion() {
        // concatenamos los campos en la dirección del objeto afiliado
        String direccionCompleta;
        if (this.objeto.getDireccionVia() != null &&
                !this.objeto.getDireccionVia().equals("") &&
                !this.objeto.getDireccionVia().equals("SD") ) {
        direccionCompleta = retornarCadena(this.objeto.getDireccionVia())
                + retornarCadena(this.objeto.getDireccionNro())
                + retornarCadena(this.objeto.getDireccionOrd1())
                + retornarCadena(this.objeto.getDireccionOrientacion())
                + "# "
                + retornarCadena(this.objeto.getDireccionPlaca1())
                + retornarCadena(this.objeto.getDireccionOrd2())
                + retornarCadena(this.objeto.getDireccionOrientacion2())
                + "- "
                + retornarCadena(this.objeto.getDireccionPlaca2())
                + retornarCadena(this.objeto.getDireccionDescripcion());
        } else {
            direccionCompleta = retornarCadena(this.objeto.getDireccionVia())
                    + retornarCadena(this.objeto.getDireccionDescripcion());
        }
        this.objeto.setDireccionResidencia(direccionCompleta);
        // Se refresca unicamente el panel donde se encuentra el componente de la dirección
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear10");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar9");
        RequestContext.getCurrentInstance().execute("PF('dialogoDireccion').hide()");
        //procesoFinal();
    }

    /**
     * Utilidad para validar que un campo en nulo entregue una cadena vacia.
     *
     * @param campo
     * @return cadena vacia si el campo es nulo, de lo contrario el valor del
     * campo
     */
    public String retornarCadena(String campo) {
        if (campo == null || campo.trim().equals("")) {
            return "";
        } else {
            campo = campo + " ";
            return campo;
        }
    }

    public boolean isEstaHabilitadoCampo() {
        return estaHabilitadoCampo;
    }

    public void setEstaHabilitadoCampo(boolean estaHabilitadoCampo) {
        this.estaHabilitadoCampo = estaHabilitadoCampo;
    }

    public String getMaestroEpsRecursiva(int id) {
        String ubicacionStr = "";
        Maestro eps = null;
        if (getListadoEpsRecursiva()!= null) {
            eps = getListadoEpsRecursiva().get(id);
        }
        if (eps != null) {
            ubicacionStr = eps.getNombre();
        }
        return ubicacionStr;
    }
    
    public String getUbicacionRecursiva(int id) {
        String ubicacionStr = "";
        Ubicacion _municipio = null;
        if (getUbicacionesRecursiva() != null) {
            _municipio = getUbicacionesRecursiva().get(id);
        }
        if (_municipio != null && _municipio.getUbicacionPadre() != null) {
            Ubicacion _departamento = _municipio.getUbicacionPadre();
            if (_departamento.getUbicacionPadre() != null) {
                Ubicacion _pais = _departamento.getUbicacionPadre();
                // ubicacionStr = _pais.getNombre();
            }
            ubicacionStr = _departamento.getNombre();
            ubicacionStr = _municipio.getNombre() + " - " + ubicacionStr;
        }
        return ubicacionStr;
    }
    
    public String getUbicacionResidenciaRecursiva(int id) {
        String ubicacionStr = "";
        Ubicacion _municipio = null;
        if (getUbicacionesRecursiva() != null) {
            _municipio = getUbicacionesRecursiva().get(id);
        }
        if (_municipio != null && _municipio.getUbicacionPadre() != null) {
            Ubicacion _departamento = _municipio.getUbicacionPadre();
            if (_departamento.getUbicacionPadre() != null) {
                Ubicacion _pais = _departamento.getUbicacionPadre();
                // ubicacionStr = _pais.getNombre();
            }
            ubicacionStr = _departamento.getNombre();
            ubicacionStr = _municipio.getNombre() + " - " + ubicacionStr;
        }
        return ubicacionStr;
    }
    
    public List<Maestro> completarMaestroEPS(String query) {
        List<Maestro> epsFiltradas = new ArrayList<>();
        for (Maestro maestro : getListadoEps()) {
            if (maestro.getNombre().toLowerCase().contains(query.toLowerCase())) {
                epsFiltradas.add(maestro);
            }
        }
        if (epsFiltradas.size() == 1) {
            getObjetoTraslado().setMaestroEps(epsFiltradas.get(0));
        }
        return epsFiltradas;
    }

    public List<Ubicacion> completarUbicacion(String query) {
        List<Ubicacion> ubicacionesFiltradas = new ArrayList<>();
        for (Ubicacion ubicacion : getUbicaciones()) {
            if (ubicacion.getNombre().toLowerCase().contains(query.toLowerCase())) {
                ubicacionesFiltradas.add(ubicacion);
            }
        }
        if (ubicacionesFiltradas.size() == 1) {
            getObjeto().setAfiliacionUbicacion(ubicacionesFiltradas.get(0));
            //actualizarSedes();
        }
        return ubicacionesFiltradas;
    }
    
    public List<Ubicacion> completarUbicacionResidencia(String query) {
        List<Ubicacion> ubicacionesFiltradas = new ArrayList<>();
        for (Ubicacion ubicacion : getUbicaciones()) {
            if (ubicacion.getNombre().toLowerCase().contains(query.toLowerCase())) {
                ubicacionesFiltradas.add(ubicacion);
            }
        }
        if (ubicacionesFiltradas.size() == 1) {
            getObjeto().setAfiliacionUbicacion(ubicacionesFiltradas.get(0));
            //actualizarSedes();
        }
        return ubicacionesFiltradas;
    }

    /**
     * funcion para actualizar las listas de PrestadoresSedes y el hash,
     * teniendo en cuenta el municipio seleccionado Para usarse en la
     * funcionalidad de Crear y Editar
     */
    public void actualizarSedes(boolean estado) {
        this.consultarResidencia = estado;
        getAfiliadosServicio().consultarSedesMunicipio(this);
        //RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
    }

    /**
     * funcion para consultar si un afiliado ya existe en la base de datos
     */
    public void validarAfiliadoExistente() {
        getAfiliadosServicio().consultarAfiliadoExistente(this);
        // solo se actualiza el panelGrid donde está incluido los componentes que llaman a la funcionalidad
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear1");
        //probamos si esto no afecta la estabilidad de la pantalla.. independiente de cual dialog esté abierto
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar1");
    }

    /**
     * funcion para consultar si un afiliado ya existe en la base de datos
     */
    public void validarAfiliadoCFExistente() {
        getAfiliadosServicio().consultarAfiliadoCabezaFamilia(this);
        // solo se actualiza el panelGrid donde está incluido los componentes que llaman a la funcionalidad
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear7");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear3");// Georeferenciacion
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear10");//Dirección
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear4");// Zona y los otros campos, IPS Atención Primaria, Datos Socioeconómicos
        //RequestContext.getCurrentInstance().update("frmEditar:panelEditar3");
    }
    
    /**
     * funcion para consultar si un afiliado ya existe en la base de datos
     */
    public void validarAfiliadoCFExistenteEditar() {
        getAfiliadosServicio().consultarAfiliadoCabezaFamiliaEditar(this);
        // solo se actualiza el panelGrid donde está incluido los componentes que llaman a la funcionalidad
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar3");
    }

    /**
     * función para actualizar la lista de causas novedades una vez se cambie el
     * valor en la lista de estados afiliacion
     */
    public void actualizarListaCausaNovedad() {
        getAfiliadosServicio().consultarListaCausaNovedad(this);
        // solo se actualiza el panelGrid donde está incluido los componentes que llaman a la funcionalidad
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar7");
    }

    /**
     * función que realizara la actualización de todos los panelGrid que hacen
     * parte del formulario de Crear
     */
    public void actualizarFormularioCrear() {
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear1");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear2");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear3");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear4");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear5");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear6");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear7");
        RequestContext.getCurrentInstance().update("frmCrear:accordionPanelCrear8");
        //RequestContext.getCurrentInstance().update("frmCrear:accordionPanelCrear8:panelCrear8");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear9");
    }

    /**
     * función que realizara el reseteo de todos los panelGrid que hacen parte
     * del formulario de Crear
     */
    public void resetearFormularioCrear() {
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear1");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear2");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear3");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear4");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear5");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear6");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear7");
        RequestContext.getCurrentInstance().reset("frmCrear:accordionPanelCrear8");
        //RequestContext.getCurrentInstance().reset("frmCrear:accordionPanelCrear8:panelCrear8");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear9");
    }

    /**
     * función que realizara la actualización de todos los panelGrid que hacen
     * parte del formulario de Actualizar
     */
    public void actualizarFormularioEditar() {
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar1");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar2");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar3");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar4");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar5");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar6");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar7");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar8");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar9");
        RequestContext.getCurrentInstance().update("frmEditar:accordionPanelEditar1");
        //RequestContext.getCurrentInstance().update("frmEditar:accordionPanelEditar1:panelEditar10");
    }

    /**
     * función que realizara el reseteo de todos los panelGrid que hacen parte
     * del formulario de Crear
     */
    public void resetearFormularioEditar() {
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar1");
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar2");
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar3");
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar4");
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar5");
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar6");
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar7");
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar8");
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar9");
        RequestContext.getCurrentInstance().reset("frmEditar:accordionPanelEditar1");
        //RequestContext.getCurrentInstance().reset("frmEditar:accordionPanelEditar1:panelEditar10");
    }

    public List<Ubicacion> getUbicaciones() {
        return ubicaciones;
    }

    public void setUbicaciones(List<Ubicacion> ubicaciones) {
        this.ubicaciones = ubicaciones;
    }

    public HashMap<Integer, Ubicacion> getUbicacionesRecursiva() {
        return ubicacionesRecursiva;
    }

    public void setUbicacionesRecursiva(HashMap<Integer, Ubicacion> ubicacionesRecursiva) {
        this.ubicacionesRecursiva = ubicacionesRecursiva;
    }

    public List<Maestro> getListaGrupoPoblacional() {
        return listaGrupoPoblacional;
    }

    public void setListaGrupoPoblacional(List<Maestro> listaGrupoPoblacional) {
        this.listaGrupoPoblacional = listaGrupoPoblacional;
    }

    public HashMap<Integer, Maestro> getHashGrupoPoblacional() {
        return hashGrupoPoblacional;
    }

    public void setHashGrupoPoblacional(HashMap<Integer, Maestro> hashGrupoPoblacional) {
        this.hashGrupoPoblacional = hashGrupoPoblacional;
    }

    public List<Maestro> getListaCausaNovedad() {
        return listaCausaNovedad;
    }

    public void setListaCausaNovedad(List<Maestro> listaCausaNovedad) {
        this.listaCausaNovedad = listaCausaNovedad;
    }

    public HashMap<Integer, Maestro> getHashCausaNovedad() {
        return hashCausaNovedad;
    }

    public void setHashCausaNovedad(HashMap<Integer, Maestro> hashCausaNovedad) {
        this.hashCausaNovedad = hashCausaNovedad;
    }

    public List<Maestro> getListaCajaCompensacion() {
        return listaCajaCompensacion;
    }

    public void setListaCajaCompensacion(List<Maestro> listaCajaCompensacion) {
        this.listaCajaCompensacion = listaCajaCompensacion;
    }

    public HashMap<Integer, Maestro> getHashCajaCompensacion() {
        return hashCajaCompensacion;
    }

    public void setHashCajaCompensacion(HashMap<Integer, Maestro> hashCajaCompensacion) {
        this.hashCajaCompensacion = hashCajaCompensacion;
    }

    public List<Maestro> getListaARL() {
        return listaARL;
    }

    public void setListaARL(List<Maestro> listaARL) {
        this.listaARL = listaARL;
    }

    public HashMap<Integer, Maestro> getHashARL() {
        return hashARL;
    }

    public void setHashARL(HashMap<Integer, Maestro> hashARL) {
        this.hashARL = hashARL;
    }

    public List<Maestro> getListaAFP() {
        return listaAFP;
    }

    public void setListaAFP(List<Maestro> listaAFP) {
        this.listaAFP = listaAFP;
    }

    public HashMap<Integer, Maestro> getHashAFP() {
        return hashAFP;
    }

    public void setHashAFP(HashMap<Integer, Maestro> hashAFP) {
        this.hashAFP = hashAFP;
    }

    public List<Maestro> getListaActividadEconomica() {
        return listaActividadEconomica;
    }

    public void setListaActividadEconomica(List<Maestro> listaActividadEconomica) {
        this.listaActividadEconomica = listaActividadEconomica;
    }

    public HashMap<Integer, Maestro> getHashActividadEconomica() {
        return hashActividadEconomica;
    }

    public void setHashActividadEconomica(HashMap<Integer, Maestro> hashActividadEconomica) {
        this.hashActividadEconomica = hashActividadEconomica;
    }

    public List<CntPrestadorSede> getListaPrestadoresSedes() {
        return listaPrestadoresSedes;
    }

    public void setListaPrestadoresSedes(List<CntPrestadorSede> listaPrestadoresSedes) {
        this.listaPrestadoresSedes = listaPrestadoresSedes;
    }

    public HashMap<String, CntPrestadorSede> getHashPrestadoresSedes() {
        return hashPrestadoresSedes;
    }

    public void setHashPrestadoresSedes(HashMap<String, CntPrestadorSede> hashPrestadoresSedes) {
        this.hashPrestadoresSedes = hashPrestadoresSedes;
    }

    public String getEstadoCivil(String valor) {
        String equivalente;
        switch (valor) {
            case "1":
                equivalente = "Soltero";
                break;
            case "2":
                equivalente = "Casado";
                break;
            case "3":
                equivalente = "Viudo";
                break;
            case "4":
                equivalente = "Divorciado";
                break;
            case "5":
                equivalente = "Unión Libre";
                break;
            case "6":
                equivalente = "Divorciado";
                break;
            case "7":
                equivalente = "No reportado";
                break;
            case "8":
                equivalente = "Otro";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }

    public String getTipoAfiliado(String valor) {
        String equivalente;
        switch (valor) {
            case "101":
                equivalente = "Cotizante";
                break;
            case "102":
                equivalente = "Beneficiario";
                break;
            case "103":
                equivalente = "Cabeza de Hogar";
                break;
            case "104":
                equivalente = "Adicional";
            break;
            default:
                equivalente = "";
            break;
        }
        return equivalente;
    }

    public String getZona(String valor) {
        String equivalente;
        switch (valor) {
            case "R":
                equivalente = "Rural";
                break;
            case "U":
                equivalente = "Urbana";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }

    public String getGrupoEtnico(String valor) {
        String equivalente;
        switch (valor) {
            case "1":
                equivalente = "Indígena";
                break;
            case "2":
                equivalente = "ROM (Gitanos)";
                break;
            case "3":
                equivalente = "Raizal";
                break;
            case "4":
                equivalente = "Palenquero san jacinto";
                break;
            case "5":
                equivalente = "Afrocolombiano";
                break;
            case "6":
                equivalente = "Otras";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }

    public String getNivelSisben(String valor) {
        String equivalente;
        switch (valor) {
            case "1":
                equivalente = "Nivel 1";
                break;
            case "2":
                equivalente = "Nivel 2";
                break;
            case "3":
                equivalente = "Nivel 3";
                break;
            case "N":
                equivalente = "No Aplica";
                break;
            case "A":
                equivalente = "Categoría A";
                break;
            case "B":
                equivalente = "Categoría B";
                break;
            case "C":
                equivalente = "Categoría C";
                break;
            case "O":
                equivalente = "Categoría O";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }

    public String getTipoDiscapacidad(String valor) {
        String equivalente;
        switch (valor) {
            case "1":
                equivalente = "Física";
                break;
            case "2":
                equivalente = "Neuro-Sensorial";
                break;
            case "3":
                equivalente = "Mental";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }

    public String getCategoriaIbc(String valor) {
        String equivalente;
        switch (valor) {
            case "101":
                equivalente = "Categoría A";
                break;
            case "102":
                equivalente = "Categoría B";
                break;
            case "103":
                equivalente = "Categoría C";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }

    public String getModeloLiquidacion(String valor) {
        String equivalente;
        switch (valor) {
            case "0":
                equivalente = "CAPITA";
                break;
            case "1":
                equivalente = "EVENTO";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }

    public String getParentescoCotizante(String valor) {
        String equivalente;
        switch (valor) {
            case "1":
                equivalente = "Cónyuge o compañero(a) permanente";
                break;
            case "2":
                equivalente = "Hijos del cotizante o del compañero(a) permanente, menores de veinticinco años que dependen económicamente del cotizante";
                break;
            case "3":
                equivalente = "Padre o madre del cotizante, cabeza de familia";
                break;
            case "4":
                equivalente = "Hijos de beneficiarios menores de 25 años o con incapacidad permanente";
                break;
            case "5":
                equivalente = "Hasta tercer grado de consanguinidad - Hijos de menores de 25 años o cualquier edad con incapacidad permanente";
                break;
            case "7":
                equivalente = "Padres que dependan económicamente de alguno de los cónyuges o compañero(a) permanente del cotizante, cuando ambos cotizan, cabeza de familia";
                break;
            case "8":
                equivalente = "Afiliado adicional";
                break;
            case "9":
                equivalente = "Hijos del cotizante o del compañero(a) permanente, de cualquier edad si tienen incapacidad permanente y depende económicamente del cotizante, cabeza de familia";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }
    
    public String getEstadoPortabilidad(int valor) {
        String equivalente;
        switch (valor) {
            case 1:
                equivalente = "En Trámite";
                break;
            case 2:
                equivalente = "Aprobada";
                break;
            case 3:
                equivalente = "Rechazada";
                break;
            case 4:
                equivalente = "Cancelada x Usuario";
                break;
            case 5:
                equivalente = "Finalizada";
                break;
            case 6:
                equivalente = "Aprobado con Prórroga";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }
    
    public String getTipoPortabilidad(int valor) {
        String equivalente;
        switch (valor) {
            case 1:
                equivalente = "Ocasional";
                break;
            case 2:
                equivalente = "Temporal";
                break;
            case 3:
                equivalente = "Permanente";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }

    // obtener valores a partir de tablas maestras
    /**
     *
     * @param id
     * @return
     */
    public String getOrigenAfiliado(Integer id) {
        try {
            return hashOrigenAfiliado.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     *
     * @param id
     * @return
     */
    public String getGrupoPoblacional(Integer id) {
        try {
            return hashGrupoPoblacional.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     *
     * @param valor
     * @return
     */
    public Integer getIdEstadoAfiliacion(String valor) {
        try {
            return hashValorEstadosAfiliacion.get(valor).getId();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Función para obtener el identificador del registro de EstadoAfiliación
     *
     * @param id
     * @return
     */
    public String getEstadoAfiliacion(Integer id) {
        try {
            return hashEstadosAfiliacion.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Función para obtener el valor del registro de EstadoAfiliación
     *
     * @param id
     * @return
     */
    public String getValorEstadoAfiliacion(Integer id) {
        try {
            return hashEstadosAfiliacion.get(id).getValor();
        } catch (Exception e) {
            return "";
        }
    }

    public List<AsegAfiliado> getListaGrupoFamiliarAfiliado() {
        return listaGrupoFamiliarAfiliado;
    }

    public void setListaGrupoFamiliarAfiliado(List<AsegAfiliado> listaGrupoFamiliarAfiliado) {
        this.listaGrupoFamiliarAfiliado = listaGrupoFamiliarAfiliado;
    }

    public Ubicacion getUbicacionConsulta() {
        return ubicacionConsulta;
    }

    public void setUbicacionConsulta(Ubicacion ubicacionConsulta) {
        this.ubicacionConsulta = ubicacionConsulta;
    }

    public List<AsegPortabilidad> getListaPortabilidadAfiliado() {
        return listaPortabilidadAfiliado;
    }

    public void setListaPortabilidadAfiliado(List<AsegPortabilidad> listaPortabilidadAfiliado) {
        this.listaPortabilidadAfiliado = listaPortabilidadAfiliado;
    }

    public boolean isAfiliadoExistente() {
        return afiliadoExistente;
    }

    public void setAfiliadoExistente(boolean afiliadoExistente) {
        this.afiliadoExistente = afiliadoExistente;
    }

    public HashMap<String, Maestro> getHashValorEstadosAfiliacion() {
        return hashValorEstadosAfiliacion;
    }

    public void setHashValorEstadosAfiliacion(HashMap<String, Maestro> hashValorEstadosAfiliacion) {
        this.hashValorEstadosAfiliacion = hashValorEstadosAfiliacion;
    }

    public String getMensajeAfiliadoExistente() {
        return mensajeAfiliadoExistente;
    }

    public void setMensajeAfiliadoExistente(String mensajeAfiliadoExistente) {
        this.mensajeAfiliadoExistente = mensajeAfiliadoExistente;
    }

    public List<AsegTabulacionEncuesta> getListaEncuestaAfiliado() {
        return ListaEncuestaAfiliado;
    }

    public void setListaEncuestaAfiliado(List<AsegTabulacionEncuesta> ListaEncuestaAfiliado) {
        this.ListaEncuestaAfiliado = ListaEncuestaAfiliado;
    }

    public List<AsegEncuestaPregunta> getListaPreguntasEncuesta() {
        return listaPreguntasEncuesta;
    }

    public void setListaPreguntasEncuesta(List<AsegEncuestaPregunta> listaPreguntasEncuesta) {
        this.listaPreguntasEncuesta = listaPreguntasEncuesta;
    }

    /**
     * Función utilizada para reiniciar la lista de la Encuesta que será
     * gestionada desde la pantalla Crear
     */
    private void cargarPreguntasEncuesta() {
        this.ListaEncuestaAfiliado = new ArrayList<>();
        for (AsegEncuestaPregunta pre : this.listaPreguntasEncuesta) {
            AsegTabulacionEncuesta obj = new AsegTabulacionEncuesta();
            obj.setEncuestaPregunta(pre);
            this.ListaEncuestaAfiliado.add(obj);
        }
    }

    /**
     * Función para validar el tipo afiliado Beneficiario y su relación no los
     * otros datos necesarios
     *
     * @return
     */
    public String validarTipoAfiliadoBeneficiario() {
        String mensaje;
        if (this.objeto.getTipoBeneficiario().equals(TIPO_AFILIADO_BENEFICIARIO)
                && (this.objeto.getMaeTipoDocumentoCf() != null && this.objeto.getMaeTipoDocumentoCf() != 0)
                && (this.objeto.getNumeroDocumentoCf() != null && !this.objeto.getNumeroDocumentoCf().trim().equals(""))) {
            mensaje = "";
        } else if (!this.objeto.getTipoBeneficiario().equals(TIPO_AFILIADO_BENEFICIARIO)) {
            mensaje = "";
        } else {
            mensaje = "Si Tipo de Afiliado es Beneficiario, deben ingresarse los campos Tipo Documento CF y Número Documento CF";
        }
        return mensaje;
    }

    /**
     * Funcion para validar que cuando se seleccione Nacimiento, los valores de
     * Tipo Documento CF y Numero Documento CF tengan valores
     *
     * @return
     */
    public String validarOrigenAfiliadoNacimiento() {
        String mensaje;
        if (hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliado()).getValor().equals(ORIGEN_AFILIADO_NACIMIENTO)
                && (this.objeto.getMaeTipoDocumentoCf() != null && this.objeto.getMaeTipoDocumentoCf() != 0)
                && (this.objeto.getNumeroDocumentoCf() != null && !this.objeto.getNumeroDocumentoCf().trim().equals(""))) {
            mensaje = "";
        } else if (!hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliado()).getValor().equals(ORIGEN_AFILIADO_NACIMIENTO)) {
            mensaje = "";
        } else {
            mensaje = "Si Origen Afiliado es "
                    + hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliado()).getNombre()
                    + ", deben ingresarse los campos Tipo Documento CF y Número Documento CF";
        }
        return mensaje;
    }

    /**
     * Funcion para validar que cuando se seleccione Nacimiento, los valores de
     * Fecha de Nacimiento, Fecha Afiliacion SFSSS y Fecha afiliación EPS sean
     * iguales
     *
     * @return
     */
    public String validarOrigenAfiliadoFechaNacimiento() {
        String mensaje;
        if (hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliado()).getValor().equals(ORIGEN_AFILIADO_NACIMIENTO)
                && (this.objeto.getFechaNacimiento().compareTo(this.objeto.getFechaAfiliacionSgsss()) == 0)
                && (this.objeto.getFechaNacimiento().compareTo(this.objeto.getFechaAfiliacionEps()) == 0) 
           ) {
            mensaje = "";
        } else if (!hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliado()).getValor().equals(ORIGEN_AFILIADO_NACIMIENTO)) {
            mensaje = "";
        } else {
            mensaje = "Si Origen Afiliado es "
                    + hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliado()).getNombre()
                    + ", los campos Fecha Nacimiento, Fecha Afiliacion SGSSS y Fecha Afiliación EPS deben ser iguales";
        }
        return mensaje;
    }

    /**
     * Función para validar el puntaje del sisben teniendo en cuenta: la Zona-
     * Rural o Urbana y el nivel seleccionado Si el municipio es Medellín La
     * validación aplica para Población Sisbenizada
     *
     * @return
     */
    public String validarPuntajeSisben() {
        String mensaje = "";
        double puntajeMinimo = 0.0;
        double puntajeNivel1Medellin = 47.99;
        double puntajeNivel2MedellinMin = 48;
        double puntajeNivel2MedellinMax = 54.86;
        double puntajeNivel1Urbano = 44.79;
        double puntajeNivel2UrbanoMin = 44.80;
        double puntajeNivel2UrbanoMax = 51.57;
        double puntajeNivel1Rural = 32.98;
        double puntajeNivel2RuralMin = 32.99;
        double puntajeNivel2RuralMax = 37.80;
        // validar inicialmente si el grupo poblacional seleccionado es Población Sisbenizada
        if (hashGrupoPoblacional.get(this.objeto.getMaeGrupoPoblacional()).getValor().equals(GRUPO_POBLACIONAL_POBLACION_SISBENIZADA)) {
            //validamos si el municipio de afiliacion es medellin
            if (this.objeto.getAfiliacionUbicacion().getId() == IDENTIFICADOR_MEDELLIN) {

                if (this.objeto.getNivelSisben().equals(NIVEL_1_SISBEN)
                        && (this.objeto.getPuntajeSisben() >= puntajeMinimo && this.objeto.getPuntajeSisben() <= puntajeNivel1Medellin)) {
                    mensaje = "";
                } else if (this.objeto.getNivelSisben().equals(NIVEL_1_SISBEN)) {
                    mensaje = "El puntaje del Sisben para Nivel 1 - Medellín debe estar entre " + puntajeMinimo + " y " + puntajeNivel1Medellin;
                } else if (this.objeto.getNivelSisben().equals(NIVEL_2_SISBEN)
                        && (this.objeto.getPuntajeSisben() >= puntajeNivel2MedellinMin && this.objeto.getPuntajeSisben() <= puntajeNivel2MedellinMax)) {
                    mensaje = "";
                } else if (this.objeto.getNivelSisben().equals(NIVEL_2_SISBEN)) {
                    mensaje = "El puntaje del Sisben para Nivel 2 - Medellín debe estar entre " + puntajeNivel2MedellinMin + " y " + puntajeNivel2MedellinMax;
                }
            } else {
                // sino es medelin, validamos la zona
                if (this.objeto.getZona().equals(ZONA_URBANA)) {
                    if (this.objeto.getNivelSisben().equals(NIVEL_1_SISBEN)
                            && (this.objeto.getPuntajeSisben() >= puntajeMinimo && this.objeto.getPuntajeSisben() <= puntajeNivel1Urbano)) {
                        mensaje = "";
                    } else if (this.objeto.getNivelSisben().equals(NIVEL_1_SISBEN)) {
                        mensaje = "El puntaje del Sisben para Nivel 1 - Otras Cabeceras debe estar entre " + puntajeMinimo + " y " + puntajeNivel1Urbano;
                    } else if (this.objeto.getNivelSisben().equals(NIVEL_2_SISBEN)
                            && (this.objeto.getPuntajeSisben() >= puntajeNivel2UrbanoMin && this.objeto.getPuntajeSisben() <= puntajeNivel2UrbanoMax)) {
                        mensaje = "";
                    } else if (this.objeto.getNivelSisben().equals(NIVEL_2_SISBEN)) {
                        mensaje = "El puntaje del Sisben para Nivel 2 - Otras Cabeceras debe estar entre " + puntajeNivel2UrbanoMin + " y " + puntajeNivel2UrbanoMax;
                    }
                } else if (this.objeto.getZona().equals(ZONA_RURAL)) {
                    if (this.objeto.getNivelSisben().equals(NIVEL_1_SISBEN)
                            && (this.objeto.getPuntajeSisben() >= puntajeMinimo && this.objeto.getPuntajeSisben() <= puntajeNivel1Rural)) {
                        mensaje = "";
                    } else if (this.objeto.getNivelSisben().equals(NIVEL_1_SISBEN)) {
                        mensaje = "El puntaje del Sisben para Nivel 1 - Rural debe estar entre " + puntajeMinimo + " y " + puntajeNivel1Rural;
                    } else if (this.objeto.getNivelSisben().equals(NIVEL_2_SISBEN)
                            && (this.objeto.getPuntajeSisben() >= puntajeNivel2RuralMin && this.objeto.getPuntajeSisben() <= puntajeNivel2RuralMax)) {
                        mensaje = "";
                    } else if (this.objeto.getNivelSisben().equals(NIVEL_2_SISBEN)) {
                        mensaje = "El puntaje del Sisben para Nivel 2 - Rural debe estar entre " + puntajeNivel2RuralMin + " y " + puntajeNivel2RuralMax;
                    }
                }
            }
        }
        return mensaje;
    }

    /**
     * Funcion para validar que cuando se seleccione Nacimiento, la fecha de
     * actual no sea mayor en un año que la fecha de nacimiento
     *
     * @return
     */
    public String validarFechaNacimientoNoMayorAnio() {
        String mensaje;
        if (hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliado()).getValor().equals(ORIGEN_AFILIADO_NACIMIENTO)
                && this.getFechaActual().compareTo(calcularFechaCumpleanos(1, this.objeto.getFechaNacimiento())) < 0) {
            mensaje = "";
        } else if (!hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliado()).getValor().equals(ORIGEN_AFILIADO_NACIMIENTO)) {
            mensaje = "";
        } else {
            mensaje = "Si Origen Afiliado es "
                    + hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliado()).getNombre()
                    + ", la fecha de nacimiento no debe superar en 1 año a la fecha actual.";
        }
        return mensaje;
    }

    /**
     * Función para validar que se ingrese la Fecha de Expedición, si se
     * seleccionó Tipo de Documento "Cedula de Ciudadania"
     *
     * @return
     */
    public String validarFechaExpedicionCedulaCiudadania() {
        String mensaje;
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_CEDULA_DE_CIUDADANIA)
                && objeto.getFechaExpedicionCedula() != null) {
            mensaje = "";
        } else if (!hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_CEDULA_DE_CIUDADANIA)) {
            mensaje = "";
        } else {
            mensaje = "Si el Tipo Documento es "
                    + hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getNombre()
                    + " Fecha exp Documento es obligatorio";
        }
        return mensaje;
    }

    /**
     *
     * @return
     */
    public String validarRegistroBDUA() {
        String mensaje;
        if (this.objeto.isRegistroBdua()
                && (this.objetoTraslado.getTipoDocumentoBdua() != null && !this.objetoTraslado.getTipoDocumentoBdua().trim().equals(""))
                && (this.objetoTraslado.getNumeroDocumentoBdua() != null && !this.objetoTraslado.getNumeroDocumentoBdua().trim().equals(""))
                && (this.objetoTraslado.getPrimerApellidoBdua() != null && !this.objetoTraslado.getPrimerApellidoBdua().trim().equals(""))
                && (this.objetoTraslado.getPrimerNombreBdua() != null && !this.objetoTraslado.getPrimerNombreBdua().trim().equals(""))
                && (this.objetoTraslado.getFechaNacimientoBdua() != null)) {
            mensaje = "";
        } else if (!this.objeto.isRegistroBdua()) {
            mensaje = "";
        } else {
            mensaje = "Si seleccionaste 'Si' en Registra en BDUA, los campos Tipo Documento,Número Documento,"
                    + "Primer Apellido, Primer Nombre y Fecha Nacimiento es esa sección deben tener valores";
        }

        return mensaje;

    }

    /**
     * Función para validar que se ingrese por lo menos, uno de los siguientes
     * campos: Telefono o Celular
     *
     * @return
     */
    public String validarIngresoCelularTelefono() {
        String mensaje = "";
        if ( (this.objeto.getTelefonoFijo() == null ||
                this.objeto.getTelefonoFijo().trim().equals(""))&& 
                (this.objeto.getTelefonoMovil() == null ||
                this.objeto.getTelefonoMovil().trim().equals("")) ) {
            mensaje = "Se debe ingresar al menos uno de los dos campos: Teléfono Fijo o Teléfono Móvil";
        }

        return mensaje;
    }

    /**
     * Se debe validar que la fecha de afiliación de la EPS sea mayor o igual
     * que la fecha de afiliacion al SGSSS
     *
     * @return
     */
    public String validarFechaAfiliacionFechaIngreso() {
        String mensaje = "";
        if (this.objeto.getFechaAfiliacionEps().compareTo(this.objeto.getFechaAfiliacionSgsss()) < 0) {
            mensaje = "La Fecha Afiliación EPS debe ser mayor o igual a la Fecha Afiliación SGSSS";
        }
        return mensaje;
    }

    /**
     * Se debe validar que cuando se escoja el valor de grupo poblacional
     * diferente a población sisbenizada, el valor del nivel de sisben sea No
     * aplica
     *
     * @return
     */
    public String validarGrupoPoblacional() {
        String mensaje;
        if (!hashGrupoPoblacional.get(this.objeto.getMaeGrupoPoblacional()).getValor().equals(GRUPO_POBLACIONAL_POBLACION_SISBENIZADA)
                && this.objeto.getNivelSisben().equals("N")) {
            mensaje = "";
        } else if (!hashGrupoPoblacional.get(this.objeto.getMaeGrupoPoblacional()).getValor().equals(GRUPO_POBLACIONAL_POBLACION_SISBENIZADA)) {
            mensaje = "El valor del Nivel de Sisben debe ser No Aplica si el Grupo Poblacional es " + hashGrupoPoblacional.get(this.objeto.getMaeGrupoPoblacional()).getNombre();
        } else {
            mensaje = "";
        }
        return mensaje;
    }

    /**
     * Función para validar que si se ingresó la Fecha de Expedición y si se
     * seleccionó Tipo de Documento "Cedula de Ciudadania", la fecha de
     * expedición no sea inferior a la fecha del cumpleaños numero 18 del
     * usuario
     *
     * @return
     */
    public String validarFechaExpedicionCedulaCiudadFechaNac() {
        String mensaje;
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_CEDULA_DE_CIUDADANIA)
                && objeto.getFechaExpedicionCedula() != null
                && objeto.getFechaExpedicionCedula().compareTo(calcularFechaCumpleanos(18, objeto.getFechaNacimiento())) > 0) {
            mensaje = "";
        } else if (!hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_CEDULA_DE_CIUDADANIA)) {
            mensaje = "";
        } else {
            mensaje = "Si el Tipo Documento es "
                    + hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getNombre()
                    + "la Fecha exp Documento debe ser mayor a la fecha del cumpleaños 18 : " + calcularFechaCumpleanos(18, objeto.getFechaNacimiento()).toString();
        }
        return mensaje;
    }

    /**
     * Se debe validar que el tipo Documento coincida en Longitud y Edad a los
     * valores predefinidos para ello
     *
     * @return
     */
    public String validarTipoDocumentoEdad() {
        String mensaje = "";
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_REGISTRO_CIVIL)
                && (this.objeto.getNumeroDocumento().length() == 10 || this.objeto.getNumeroDocumento().length() == 11)
                && (calcularEdad(this.objeto.getFechaNacimiento()) < 7)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_REGISTRO_CIVIL)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento "
                    + hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getNombre()
                    + ": Numero Documento debe estar entre 10 y 11 dígitos, Edad del Afiliado debe ser menor a 7 años";
        }
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_CERTIFICADO_NACIDO_VIVO)
                && (this.objeto.getNumeroDocumento().length() == 9)
                && (calcularEdad(this.objeto.getFechaNacimiento()) < 7)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_CERTIFICADO_NACIDO_VIVO)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento "
                    + hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getNombre()
                    + ": Numero Documento debe ser de 9 dígitos, Edad del Afiliado debe ser 0 años";
        }
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_TARJETA_IDENTIDAD)
                && (this.objeto.getNumeroDocumento().length() == 10 || this.objeto.getNumeroDocumento().length() == 11)
                && (calcularEdad(this.objeto.getFechaNacimiento()) >= 7 && calcularEdad(this.objeto.getFechaNacimiento()) < 18)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_TARJETA_IDENTIDAD)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento "
                    + hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getNombre()
                    + ": Numero Documento debe estar entre 10 y 11 dígitos, Edad del Afiliado debe estar entre 7 y 17 años";
        }
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_CEDULA_DE_CIUDADANIA)
                && (this.objeto.getNumeroDocumento().length() >= 6 && this.objeto.getNumeroDocumento().length() <= 10)
                && (this.objeto.getNumeroDocumento().length() != 9)
                && (calcularEdad(this.objeto.getFechaNacimiento()) >= 18)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_CEDULA_DE_CIUDADANIA)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento "
                    + hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getNombre()
                    + ": Numero Documento debe estar entre 6 y 10 dígitos excluyendo 9 dígitos, Edad del Afiliado debe ser mayor o igual a 18 años";
        }
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_PERMISO_ESPECIAL_PERMANENCIA)
                && (this.objeto.getNumeroDocumento().length() == 15)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_PERMISO_ESPECIAL_PERMANENCIA)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento "
                    + hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getNombre()
                    + ": Numero Documento debe ser de 15 dígitos";
        }
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_CEDULA_EXTRANGERIA)
                && (this.objeto.getNumeroDocumento().length() >= 3 && this.objeto.getNumeroDocumento().length() <= 6)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_CEDULA_EXTRANGERIA)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento "
                    + hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getNombre()
                    + ": Numero Documento debe estar entre 3 y 6 dígitos";
        }
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_PASAPORTE)
                && (this.objeto.getNumeroDocumento().length() >= 3 && this.objeto.getNumeroDocumento().length() <= 16)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_PASAPORTE)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento "
                    + hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getNombre()
                    + ": Numero Documento debe estar entre 3 y 16 dígitos";
        }
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_MENOR_SIN_IDENTIFICACION)
                && (this.objeto.getNumeroDocumento().length() == 10 || this.objeto.getNumeroDocumento().length() == 12)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_MENOR_SIN_IDENTIFICACION)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento "
                    + hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getNombre()
                    + ": Numero Documento debe ser de 10 o 12 dígitos";
        }
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_SALVOCONDUCTO)
                && (this.objeto.getNumeroDocumento().length() == 9)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_SALVOCONDUCTO)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento "
                    + hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getNombre()
                    + ": Numero Documento debe ser de 9 dígitos";
        }
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_ADULTO_SIN_IDENTIFICACION)
                && (this.objeto.getNumeroDocumento().length() == 6 || this.objeto.getNumeroDocumento().length() == 10)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_ADULTO_SIN_IDENTIFICACION)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento "
                    + hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getNombre()
                    + ": Numero Documento debe ser de 6 o 10 dígitos";
        }
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_CARNE_DIPLOMATICO)
                && (this.objeto.getNumeroDocumento().length() >= 3 && this.objeto.getNumeroDocumento().length() <= 11)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getValor().equals(TIPO_DOCUMENTO_CARNE_DIPLOMATICO)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento "
                    + hashTiposDocumento.get(this.objeto.getMaeTipoDocumento()).getNombre()
                    + ": Numero Documento debe estar 3 y 11 dígitos";
        }
        return mensaje;
    }

    public String validarMunicipioAfiliacion() {
        String mensaje = "";
        if (this.objeto.getAfiliacionUbicacion() == null) {
            mensaje = "Municipio Afiliación: Este campo es obligatorio";
        }

        return mensaje;
    }
    
    public String validarMunicipioResidencia() {
        String mensaje = "";
        if (this.objeto.getResidenciaUbicacion()== null) {
            mensaje = "Municipio Residencia: Este campo es obligatorio";
        }

        return mensaje;
    }

    public String validarDireccion() {
        String mensaje;
        if (!(this.objeto.getDireccionResidencia() == null)
                && !this.objeto.getDireccionResidencia().trim().equals("")) {
            mensaje = "";
        } else {
            mensaje = "Dirección: Este campo es obligatorio.";
        }

        return mensaje;
    }
    
    /**
     * Función que permite validar si la discapacidad de un afiliado es temporal, para 
     * solicitar que se digiten los campos fecha de Inicio y Fecha Fin de dicha discapacidad
     * @return 
     */
    public String validarDiscapacidadTemporal() {
        String mensaje;
        if (this.objeto.getCondicionDiscapacidad() != null &&
                !this.objeto.getCondicionDiscapacidad().trim().equals("") &&
                this.objeto.getCondicionDiscapacidad().equals(CONDICION_DISCAPACIDAD_TEMPORAL) &&
                this.objeto.getFechaIniciodiscapacidad() != null &&
                this.objeto.getFechaFinDiscapacidad() != null
                ) {
            mensaje = "";
        } else if (this.objeto.getCondicionDiscapacidad() != null &&
                !this.objeto.getCondicionDiscapacidad().trim().equals("") &&
                this.objeto.getCondicionDiscapacidad().equals(CONDICION_DISCAPACIDAD_TEMPORAL)){
            
            mensaje = "Si la condición de discapacidad es Temporal, debe digitarse una fecha de inicio y una fecha fin obligatoria. ";
        }else {
            mensaje = "";
        }

        return mensaje;
    }
    
    /**
     * Función para validar en caso de que se modifique el estado de un afiliado, que se digiten valores
     * de causa novedad y fecha novedad.
     * @return 
     */
    public String validarCambioEstadoAfiliado() {
        String mensaje = "";
        if (this.objeto.getMaeEstadoAfiliacion() != this.objetoAnterior.getMaeEstadoAfiliacion() &&
                this.objeto.getFechaNovedad() != null &&
                this.objeto.getMaeCausaNovedad() != 0
                ) {
            mensaje = "";
        } else if (this.objeto.getMaeEstadoAfiliacion() != this.objetoAnterior.getMaeEstadoAfiliacion()){
            mensaje = "Cuando se modifica el estado del afiliado, debe seleccionarse una causa de Novedad y una fecha de Novedad obligatoria.";
        }else {
            mensaje = "";
        }
        return mensaje;
    }
    
    /**
     * Función para validar en caso de que se modifique el estado de un afiliado, que se digiten valores
     * de causa novedad y fecha novedad.
     * @return 
     */
    public String validarCambioRegimenAfiliado() {
        String mensaje = "";
        if (this.objeto.getRegimen() != null &&
                !this.objeto.getRegimen().trim().equals("") &&
                !this.objeto.getRegimen().equals(this.objetoAnterior.getRegimen()) &&
                this.objeto.getFechaMovilidad() != null
                ) {
            mensaje = "";
        } else if (this.objeto.getRegimen() != null &&
                !this.objeto.getRegimen().trim().equals("") &&
                !this.objeto.getRegimen().equals(this.objetoAnterior.getRegimen()) ){
            mensaje = "Cuando se modifica el régimen del afiliado, la fecha de Movilidad es obligatoria.";
        }else {
            mensaje = "";
        }
        return mensaje;
    }

    /**
     * Función para validar que la escritura de un email sea correcta.
     * @return 
     */
    public String validarEmailCorrecto() {
        String mensaje = "";
        Pattern pattern = Pattern
                .compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
                        + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
        Matcher mather = pattern.matcher(this.objeto.getEmail());
        if (this.objeto.getEmail() != null
                && !this.objeto.getEmail().trim().equals("")
                && mather.find()) {
            mensaje = "";

        } else if (this.objeto.getEmail() != null
                && !this.objeto.getEmail().trim().equals("")) {
            mensaje = "Email: Debe ingresarse un email válido.";
        }

        return mensaje;
    }
    
    /**
     * Función que valida cuando se selecciona el valor de régimen contributivo se digiten
     * los valores de Categoría IBC y fecha de Movilidad
     * @return 
     */
    public String validarCategoriaIBC() {
        String mensaje = "";
        if (this.objeto.getRegimen().equals(REGIMEN_CONTRIBUTIVO) &&
                this.objeto.getCategoriaIbc() != null &&
                !this.objeto.getCategoriaIbc().trim().equals("") &&
                this.objeto.getFechaMovilidad() != null) {
            mensaje = "";
        }else if (this.objeto.getRegimen().equals(REGIMEN_CONTRIBUTIVO) ){
            mensaje = "Si el régimen seleccionado es Contributivo, debe seleccionarse una categoría IBC y una fecha de Movilidad obligatoria";
        }
        return mensaje;
    }
    
    /**
     * Función que valida cuando se cambie el municipio de residencia del afiliado, se realice tambien
     * cambio en la ips a seleccionar.
     * @return 
     */
    public String validarCambioMunicipioAfiliado() {
        String mensaje = "";
        if (this.objeto.getResidenciaUbicacion() != null &&
                this.objetoAnterior.getPrimariaPrestadorSede() != null &&
                this.objetoAnterior.getResidenciaUbicacion().getId() != this.objeto.getResidenciaUbicacion().getId()){
            mensaje = "";
        } else if (this.objeto.getResidenciaUbicacion() != null &&
                this.objetoAnterior.getResidenciaUbicacion().getId() != this.objeto.getResidenciaUbicacion().getId()) {
            mensaje = "Si se realiza cambio de Municipio de Residencia, debe seleccionarse una nueva IPS Primaria";
        }
        return mensaje;
    }
    
    /**
     * Función que valida en la creación de afiliado, que no se permita el registro de fechas de afiliacion EPS
     * diferentes a las del mes actual exceptuando si el afiliado es registrado con origen Nacimiento de Padres Afiliados.
     * @return 
     */
    public String validarFechaAfiliacionEPS(){
        String mensaje = "";
        if (!this.hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliado()).getValor().equals(ORIGEN_AFILIADO_NACIMIENTO) &&
               validarMesFecha(this.objeto.getFechaAfiliacionEps(),this.fechaActual) == 0 ) {
            mensaje = "";
        
        }else if (!this.hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliado()).getValor().equals(ORIGEN_AFILIADO_NACIMIENTO)) {
            mensaje = "Se debe ingresar una fecha de Afiliacion EPS correspondiente al mes actual";
        }
        return mensaje;
    }
    /**
     * función que valida que cuando la causa sea 'INGRESO CAMBIO MPIO VIENE DE OTRA EPSS' el origen debe ser 'Traslado de otra EPS'
     * @return 
     */
    public String validarOrigenAfiliadoCausaNovedad() {
        String mensaje = "";
        if(hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliado()).getValor().equals(ORIGEN_AFILIADO_TRASLADO_OTRA_EPS) &&
                this.objeto.getMaeCausaNovedad() != 0 &&
                hashCausaNovedad.get(this.objeto.getMaeCausaNovedad()).getNombre().equals("INGRESO CAMBIO MPIO VIENE DE OTRA EPSS")
                ) {
            mensaje = "";
        }else if (this.objeto.getMaeCausaNovedad() != 0 &&
                hashCausaNovedad.get(this.objeto.getMaeCausaNovedad()).getNombre().equals("INGRESO CAMBIO MPIO VIENE DE OTRA EPSS")) {
            mensaje = "Se debe seleccionar el origen Traslado de otra EPS para la Causa Novedad seleccionada";
        }
        return mensaje;
    }
    
    /**
     * Función para validar que si se seleccionó Autoriza Envio SMS, se haya ingresado un celular
     * @return 
     */
    public String validarEnvioSMS() {
        String mensaje = "";
        if( this.objeto.getAutorizaEnvioSms() &&
                this.objeto.getTelefonoMovil() != null &&
                !this.objeto.getTelefonoMovil().trim().equals("")
                ) {
            mensaje = "";
        }else if (this.objeto.getAutorizaEnvioSms()) {
            mensaje = "Si se selecciona Autorizo Envio SMS, debe ingresarse un Celular";
        }
        return mensaje;
    }
    
    /**
     * Función para validar que si se seleccionó Autoriza Envio Email, se haya ingresado un email
     * @return 
     */
    public String validarEnvioEmail() {
        String mensaje = "";
        if( this.objeto.getAutorizaEnvioEmail()&&
                this.objeto.getEmail()!= null &&
                !this.objeto.getEmail().trim().equals("")
                ) {
            mensaje = "";
        }else if (this.objeto.getAutorizaEnvioEmail()) {
            mensaje = "Si se selecciona Autorizo Envio Email, debe ingresarse un Email";
        }
        return mensaje;
    }
    
    /**
     * Función para validar que cuando se edita un registro en estado ‘Suspendido (Contributivo)’ solo 
     * debe registrar cuando el usuario se encuentra en régimen contributivo.
     * @return 
     */
    public String validarRegimenEstadoAfiliacion() {
        String mensaje = "";
        if( this.objeto.getRegimen().equals(REGIMEN_CONTRIBUTIVO) &&
                this.objeto.getMaeEstadoAfiliacion() != 0 &&
                hashEstadosAfiliacion.get(this.objeto.getMaeEstadoAfiliacion()).getValor().equals(ESTADO_AFILIACION_SUSPENDIDO)
                ) {
            mensaje = "";
        }else if (this.objeto.getMaeEstadoAfiliacion() != 0 &&
                hashEstadosAfiliacion.get(this.objeto.getMaeEstadoAfiliacion()).getValor().equals(ESTADO_AFILIACION_SUSPENDIDO)) {
            mensaje = "Para el estado de afiliación "+ hashEstadosAfiliacion.get(this.objeto.getMaeEstadoAfiliacion()).getNombre()
                    +" el Regimen del afiliado debe ser Contributivo";
        }
        return mensaje;
    }
    
    public void activarCategoriaIBC() {
        if (this.objeto.getRegimen().equals(REGIMEN_CONTRIBUTIVO)) {
            this.setHabilitarCategoriaIBC(true);
        }else {
            this.setHabilitarCategoriaIBC(false);
            this.objeto.setCategoriaIbc(null);
        }
        cargarListaTipoAfiliado();
    }
    
    public boolean validarEstadoFallecido(int estado) {
        boolean habilitar = false;
        try{
            
            if (hashEstadosAfiliacion.get(estado).getValor().equals(ESTADO_AFILIACION_FALLECIDO)) {
                //2020-09-09 jyperez INC 298 permitir al rol analista poder editar un afiliado fallecido
                habilitar = !this.isAccionAdicional5();
            }
        }catch (Exception ex) {
            habilitar = false;
        }
        return habilitar;
    }

    /**
     * Calcular fecha en la que se cumplio el cumpleaños 18
     *
     * @param anio
     * @param fecha
     * @return
     */
    public static Date calcularFechaCumpleanos(int anio, Date fecha) {
        Date cumpleanos18;
        Calendar fechaNac = Calendar.getInstance();
        Calendar fechaCumpleanos18 = Calendar.getInstance();
        //Calendar fechaActual = Calendar.getInstance();

        // cargamos la fecha a evaluar
        fechaNac.setTime(fecha);
        // Cálculo de las diferencias.
        int years = fechaNac.get(Calendar.YEAR) + anio;
        int months = fechaNac.get(Calendar.MONTH);
        int days = fechaNac.get(Calendar.DAY_OF_MONTH);

        fechaCumpleanos18.set(years, months, days);
        cumpleanos18 = fechaCumpleanos18.getTime();
        return cumpleanos18;
    }

    public static int calcularEdad(Date fecha) {
        Calendar fechaNac = Calendar.getInstance();
        Calendar fechaActual = Calendar.getInstance();
        // cargamos la fecha a evaluar
        fechaNac.setTime(fecha);
        // Cálculo de las diferencias.
        int years = fechaActual.get(Calendar.YEAR) - fechaNac.get(Calendar.YEAR);
        int months = fechaActual.get(Calendar.MONTH) - fechaNac.get(Calendar.MONTH);
        int days = fechaActual.get(Calendar.DAY_OF_MONTH) - fechaNac.get(Calendar.DAY_OF_MONTH);
        // Hay que comprobar si el día de su cumpleaños es posterior
        // a la fecha actual, para restar 1 a la diferencia de años,
        // pues aún no ha sido su cumpleaños.
        if (months < 0 // Aún no es el mes de su cumpleaños
                || (months == 0 && days < 0)) { // o es el mes pero no ha llegado el día.
            years--;
        }
        return years;
    }
    
    /**
     * Función para validar si dos fechas se encuentran en el mismo mes y el mismo año
     * @param fecha1
     * @param fecha2
     * @return si el valor es 0, las fechas son iguales. Si es 1 las fechas no cumplen
     */
    public static int validarMesFecha(Date fecha1, Date fecha2) {
        int resultado = 0;
        Calendar fechaA = Calendar.getInstance();
        Calendar fechaB = Calendar.getInstance();

        // cargamos las fechas a evaluar
        fechaA.setTime(fecha1);
        fechaB.setTime(fecha2);

        if (fechaA.get(Calendar.YEAR) == fechaB.get(Calendar.YEAR) &&
                fechaA.get(Calendar.MONTH) == fechaB.get(Calendar.MONTH)) {
            resultado = 0;
        }else{
            resultado = 1;
        }
        return resultado;
    }
    
    /**
     * Función para cargar dinámicamente la lista de TipoAfiliado en Editar
     */
    public void cargarListaTipoAfiliado() {
        if (this.objeto.getRegimen() != null &&
                this.objeto.getRegimen().equals(REGIMEN_CONTRIBUTIVO)) {
            this.hashTipoAfiliado = new LinkedHashMap();
            this.hashTipoAfiliado.put("101", "Cotizante");
            this.hashTipoAfiliado.put("102","Beneficiario");
            this.hashTipoAfiliado.put("103","Cabeza de Hogar");
            this.hashTipoAfiliado.put( "104","Adicional");
        } else {
            this.hashTipoAfiliado = new LinkedHashMap();
            this.hashTipoAfiliado.put("102","Beneficiario");
            this.hashTipoAfiliado.put("103","Cabeza de Hogar");
        }
    }
    
    /**
     * Función para cargar dinámicamente la lista de TipoAfiliado en Editar
     */
    public void cargarListaNivelSisben() {
        if (this.objeto.getMaeGrupoPoblacional() != 0 && hashGrupoPoblacional.get(this.objeto.getMaeGrupoPoblacional()).getValor().equals(GRUPO_POBLACIONAL_POBLACION_31) ) {
            this.hashNivelSisben = new LinkedHashMap();
            this.hashNivelSisben.put("A", "Categoría A");
            this.hashNivelSisben.put("B", "Categoría B");
            this.hashNivelSisben.put("C", "Categoría C");
            this.hashNivelSisben.put("O", "Categoría O");
        } else {
            this.hashNivelSisben = new LinkedHashMap();
            this.hashNivelSisben.put("1","Nivel 1");
            this.hashNivelSisben.put("2","Nivel 2");
            this.hashNivelSisben.put("3","Nivel 3");
            this.hashNivelSisben.put("N","No Aplica");
        }
    }

    public boolean isAfiliadoCFExistente() {
        return afiliadoCFExistente;
    }

    public void setAfiliadoCFExistente(boolean afiliadoCFExistente) {
        this.afiliadoCFExistente = afiliadoCFExistente;
    }

    public String getMensajeAfiliadoCFExistente() {
        return mensajeAfiliadoCFExistente;
    }

    public void setMensajeAfiliadoCFExistente(String mensajeAfiliadoCFExistente) {
        this.mensajeAfiliadoCFExistente = mensajeAfiliadoCFExistente;
    }

    public Date getFechaActual() {
        return fechaActual;
    }

    public void setFechaActual(Date fechaActual) {
        this.fechaActual = fechaActual;
    }

    public List<AsegRegistroNovedad> getListaHistorialNovedad() {
        return listaHistorialNovedad;
    }

    public void setListaHistorialNovedad(List<AsegRegistroNovedad> listaHistorialNovedad) {
        this.listaHistorialNovedad = listaHistorialNovedad;
    }

    public LazyDataModel<AsegRegistroNovedad> getLazyHistorial() {
        return lazyHistorial;
    }

    public void setLazyHistorial(LazyDataModel<AsegRegistroNovedad> lazyHistorial) {
        this.lazyHistorial = lazyHistorial;
    }

    public void marcarBeneficiario() {
        beneficiario = !(this.objeto.getTipoBeneficiario() != null && this.objeto.getTipoBeneficiario().equals("102"));
    }

    public boolean isBeneficiario() {
        return beneficiario;
    }

    public void setBeneficiario(boolean beneficiario) {
        this.beneficiario = beneficiario;
    }

    public void listarAdjuntos(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_LISTAR);
        getAfiliadosServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().reset("frmAdjuntos");
            RequestContext.getCurrentInstance().update("frmAdjuntos");
            RequestContext.getCurrentInstance().execute("PF('dialogoAdjuntos').show()");
        }
        procesoFinal();
    }

    public void crearAdjunto() {
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_CREAR);
        getAfiliadosServicio().Accion(this);
        this.adjunto.setTipoArchivo(TIPO_ARCHIVO_NOVEDADES);
        this.adjunto.setRadicadoNovedad(listaRadicados.get(0));
        RequestContext.getCurrentInstance().reset("frmCrearAdjunto:panelCrearAdjunto");
        RequestContext.getCurrentInstance().update("frmCrearAdjunto:panelCrearAdjunto");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrearAdjunto').show()");
        procesoFinal();
    }

    public void guardarAdjunto() {
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_GUARDAR);
//        if (hashEstadosAfiliacion.get(this.objeto.getMaeEstadoAfiliacionId()).getValor().equals(ESTADO_AFILIACION_PENDIENTE_SOPORTE)) {
////            this.objeto.setFechaCambioEstadoEps(this.objetoRadicado.getFechaHoraCrea());
////            this.objeto.setFechaReactivacion(this.objetoRadicado.getFechaHoraCrea());
//            // evaluamos el origen del afiliado
//            if (this.objeto.getMaeOrigenAfiliadoId() != 0
//                    && (hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliadoId()).getValor().equals(ORIGEN_AFILIADO_TRASLADO_OTRA_EPS)
//                    || hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliadoId()).getValor().equals(ORIGEN_AFILIADO_AFILIACION_TRANSACCIONAL_SAT))) {
//                this.objeto.setMaeEstadoAfiliacionId(hashValorEstadosAfiliacion.get(ESTADO_AFILIACION_INACTIVO).getId());
//            } else {
//                this.objeto.setMaeEstadoAfiliacionId(hashValorEstadosAfiliacion.get(ESTADO_AFILIACION_ACTIVO).getId());
//            }
//        }
        getAfiliadosServicio().Accion(this);
        if (!super.isError()) {
            // se adiciona esta opción para validar que actualice la lista de afiliados.
            RequestContext.getCurrentInstance().update("frmAfiliados");
            RequestContext.getCurrentInstance().execute("PF('dialogoCrearAdjunto').hide();");
        }
        procesoFinal();
    }

    public void cargarAdjunto(FileUploadEvent event) throws IOException {
        try {
            if (this.adjunto.getTipoArchivo() != 0 && this.adjunto.getRadicadoNovedad() != null) {
                AsegAdjunto adjuntoDocumento = new AsegAdjunto();
                UploadedFile archivo = event.getFile();
                adjuntoDocumento.setAdjuntoStream(archivo.getInputstream());
                String nombreAdjunto = FilenameUtils.getName(event.getFile().getFileName());
                int indiceExtension = nombreAdjunto.lastIndexOf(".");
                String extension = nombreAdjunto.substring(indiceExtension, nombreAdjunto.length());
                adjuntoDocumento.setObservacion(nombreAdjunto);
                adjuntoDocumento.setExtensionAdjunto(extension);
                adjuntoDocumento.setNombreArchivo(nombreAdjunto);
                //2020-08-12 jyperez se incluye adicionarle los campos de evento debido a que, como estaba actualmente se cargaban siempre sobre el nuevo objeto.
                adjuntoDocumento.setTipoArchivo(adjunto.getTipoArchivo());
                adjuntoDocumento.setRadicadoNovedad(adjunto.getRadicadoNovedad());
                setAdjunto(adjuntoDocumento);
                //2020-08-12 jperez se adiciona el llamado a la funcionalidad que guarda el adjuto, para volver automático el proceso
                // y eliminar el botón guardar de la pantalla
                this.guardarAdjunto();
            } else {
                if (this.adjunto.getRadicadoNovedad() == null) {
                    this.addError("Fecha de Novedad: Este campo es obligatorio.");
                }
                if (this.adjunto.getTipoArchivo() == 0) {
                    this.addError("Tipo Archivo: Este campo es obligatorio.");
                }
                procesoFinal();
            }
        } catch (IOException ex) {
            Logger.getLogger(AfiliadosBean.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void descargarAdjunto(AsegAdjunto adjunto) {
        String rutaCompleta = adjunto.getRuta() + adjunto.getArchivo();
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
            String attachmentName = "attachment; filename=\"" + adjunto.getNombreArchivo()+ "\"";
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

    public StreamedContent descargarAdjunto(int id) throws FileNotFoundException {
        StreamedContent streamedContent = null;
        setAdjunto(new AsegAdjunto(id));
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_VER);
        getAfiliadosServicio().Accion(this);
        if (!getAdjunto().getNombreArchivo().contains(".pdf")) {
            getAdjunto().setNombreArchivo(getAdjunto().getNombreArchivo() + ".pdf");
        }
        try {
            Path path = Paths.get(getAdjunto().getRuta()+getAdjunto().getArchivo());
            byte[] bytes = Files.readAllBytes(path);
            InputStream stream = new ByteArrayInputStream(bytes);
            stream.mark(0); //remember to this position!
            streamedContent = new DefaultStreamedContent(stream, "application/pdf", getAdjunto().getNombreArchivo());
//            setArchivoPDF(streamedContent);
        } catch (IOException ex) {
            addError("Adjunto no encontrado");
        }
        return streamedContent;
    }

    public void setArchivo(UploadedFile archivo) {
        this.archivo = archivo;
    }

    public List<AsegAdjunto> getListaArchivos() {
        return listaArchivos;
    }

    public void setListaArchivos(List<AsegAdjunto> listaArchivos) {
        this.listaArchivos = listaArchivos;
    }

    public int getTipoArchivo() {
        return tipoArchivo;
    }

    public void setTipoArchivo(int tipoArchivo) {
        this.tipoArchivo = tipoArchivo;
    }

    public Date getFechaNovedad() {
        return fechaNovedad;
    }

    public void setFechaNovedad(Date fechaNovedad) {
        this.fechaNovedad = fechaNovedad;
    }

//    public List<AsegRadicadoNovedad> getListaRadicadoAfiliado() {
//        return listaRadicadoAfiliado;
//    }
//    
//    public void setListaRadicadoAfiliado(List<AsegRadicadoNovedad> listaRadicadoAfiliado) {
//        this.listaRadicadoAfiliado = listaRadicadoAfiliado;
//    }
    public AsegRadicadoNovedad getObjetoRadicado() {
        return objetoRadicado;
    }

    public void setObjetoRadicado(AsegRadicadoNovedad objetoRadicado) {
        this.objetoRadicado = objetoRadicado;
    }

    public ReporteEncuesta016 getReporte() {
        return reporte;
    }

    public void setReporte(ReporteEncuesta016 reporte) {
        this.reporte = reporte;
    }

    public List<ReporteEncuesta016> getListaReporte016() {
        return listaReporte016;
    }

    public void setListaReporte016(List<ReporteEncuesta016> listaReporte016) {
        this.listaReporte016 = listaReporte016;
    }

    public StreamedContent generarReporte016() {
        StreamedContent streamedContent2 = null;
        try {
            getReporte().setId(""+this.getObjeto().getId());
            super.setAccion(ACCION_ADICIONAL_3);
            getAfiliadosServicio().Accion(this);
            if(getReporte().getId() != null && getReporte().getStrDocumento() != null){
                listaReporte016 = new ArrayList();
                listaReporte016.add(getReporte());
                //Estructura de JasperReport
                InputStream is = getClass().getResourceAsStream("/reportes/encuesta_derechos_deberes.jasper");
                JRBeanCollectionDataSource beanColDataSource = new JRBeanCollectionDataSource(listaReporte016);
                Map parameters = new HashMap();
                parameters.put(JRParameter.REPORT_LOCALE, new Locale("es", "CO"));
                byte[] bytes = JasperRunManager.runReportToPdf(is, parameters, beanColDataSource);
                InputStream stream = new ByteArrayInputStream(bytes);
                stream.mark(0); //remember to this position!
                streamedContent2 = new DefaultStreamedContent(stream, "application/pdf", "Reporte.pdf");
            }else{
                this.addError("El usuario no cuenta con  Registro de Entrega de Carta de Deberes y Derechos");
                generarMensajes();
            }
            
        } catch (JRException ex) {
            streamedContent2 = null;
            this.addError("Error Reporte: "+ ex.toString() + ex.getMessage());
            System.out.println("Error Stream: " + ex.toString() + ex.getMessage());
            generarMensajes();
        }
        return streamedContent2;
    }

    public ReporteAfiliacion getReporteAfiliacion() {
        return reporteAfiliacion;
    }

    public void setReporteAfiliacion(ReporteAfiliacion reporteAfiliacion) {
        this.reporteAfiliacion = reporteAfiliacion;
    }

    public List<ReporteAfiliacion> getListaReporteAfiliacion() {
        return listaReporteAfiliacion;
    }

    public void setListaReporteAfiliacion(List<ReporteAfiliacion> listaReporteAfiliacion) {
        this.listaReporteAfiliacion = listaReporteAfiliacion;
    }
    
    
    public StreamedContent generarReporteFormularioAfiliciacion() {
        StreamedContent streamedContent2 = null;
        try {
            reporteAfiliacion = new ReporteAfiliacion();
            getReporteAfiliacion().setId(""+this.getObjeto().getId());
            listaReporteAfiliacion = new ArrayList();
            super.setAccion(ACCION_ADICIONAL_4);
            getAfiliadosServicio().Accion(this);
            
            if(listaReporteAfiliacion.size() > 0){
                //Estructura de JasperReport
                InputStream is = getClass().getResourceAsStream("/reportes/formulario_afiliacion.jasper");
                JRBeanCollectionDataSource beanColDataSource = new JRBeanCollectionDataSource(listaReporteAfiliacion);
                Map parameters = new HashMap();
                parameters.put(JRParameter.REPORT_LOCALE, new Locale("es", "CO"));
                byte[] bytes = JasperRunManager.runReportToPdf(is, parameters, beanColDataSource);
                InputStream stream = new ByteArrayInputStream(bytes);
                stream.mark(0); //remember to this position!
                streamedContent2 = new DefaultStreamedContent(stream, "application/pdf", "Reporte.pdf");
            }else{
                addError("No se encontraron datos para generer el reporte para afiliado");
                generarMensajes();
            }
            
            
        } catch (JRException ex) {
            streamedContent2 = null;
            System.out.println("Error Stream: " + ex.toString() + ex.getMessage());
        }
        return streamedContent2;
    }

    /**
     * @return the habilitarCategoriaIBC
     */
    public boolean isHabilitarCategoriaIBC() {
        return habilitarCategoriaIBC;
    }

    /**
     * @param habilitarCategoriaIBC the habilitarCategoriaIBC to set
     */
    public void setHabilitarCategoriaIBC(boolean habilitarCategoriaIBC) {
        this.habilitarCategoriaIBC = habilitarCategoriaIBC;
    }

    /**
     * @return the listaEstadosAfiliacionListar
     */
    public List<Maestro> getListaEstadosAfiliacionListar() {
        return listaEstadosAfiliacionListar;
    }

    /**
     * @param listaEstadosAfiliacionListar the listaEstadosAfiliacionListar to set
     */
    public void setListaEstadosAfiliacionListar(List<Maestro> listaEstadosAfiliacionListar) {
        this.listaEstadosAfiliacionListar = listaEstadosAfiliacionListar;
    }

    /**
     * @return the consultarResidencia
     */
    public boolean isConsultarResidencia() {
        return consultarResidencia;
    }

    /**
     * @param consultarResidencia the consultarResidencia to set
     */
    public void setConsultarResidencia(boolean consultarResidencia) {
        this.consultarResidencia = consultarResidencia;
    }

    /**
     * @return the hashTipoAfiliado
     */
    public LinkedHashMap<String, String> getHashTipoAfiliado() {
        return hashTipoAfiliado;
    }

    /**
     * @param hashTipoAfiliado the hashTipoAfiliado to set
     */
    public void setHashTipoAfiliado(LinkedHashMap<String, String> hashTipoAfiliado) {
        this.hashTipoAfiliado = hashTipoAfiliado;
    }

    /**
     * @return the paramConsultaHistorial
     */
    public ParamConsulta getParamConsultaHistorial() {
        if (paramConsultaHistorial == null) {
            paramConsultaHistorial = new ParamConsulta();
        }
        return paramConsultaHistorial;
    }

    /**
     * @param paramConsultaHistorial the paramConsultaHistorial to set
     */
    public void setParamConsultaHistorial(ParamConsulta paramConsultaHistorial) {
        this.paramConsultaHistorial = paramConsultaHistorial;
    }
    
    public void verReportes(int _id) {
        getObjeto().setId(_id);
        RequestContext.getCurrentInstance().update("frmCrearReporte");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrearReporte').show()");
        procesoFinal();
    }

    /**
     * @return the objetoAnterior
     */
    public AsegAfiliado getObjetoAnterior() {
        return objetoAnterior;
    }

    /**
     * @param objetoAnterior the objetoAnterior to set
     */
    public void setObjetoAnterior(AsegAfiliado objetoAnterior) {
        this.objetoAnterior = objetoAnterior;
    }

    /**
     * @return the trasladoExistente
     */
    public boolean isTrasladoExistente() {
        return trasladoExistente;
    }

    /**
     * @param trasladoExistente the trasladoExistente to set
     */
    public void setTrasladoExistente(boolean trasladoExistente) {
        this.trasladoExistente = trasladoExistente;
    }
    
    public void cargarDato() {
        
    }

    /**
     * @return the listadoEps
     */
    public List<Maestro> getListadoEps() {
        return listadoEps;
    }

    /**
     * @param listadoEps the listadoEps to set
     */
    public void setListadoEps(List<Maestro> listadoEps) {
        this.listadoEps = listadoEps;
    }

    /**
     * @return the listadoEpsRecursiva
     */
    public HashMap<Integer, Maestro> getListadoEpsRecursiva() {
        return listadoEpsRecursiva;
    }

    /**
     * @param listadoEpsRecursiva the listadoEpsRecursiva to set
     */
    public void setListadoEpsRecursiva(HashMap<Integer, Maestro> listadoEpsRecursiva) {
        this.listadoEpsRecursiva = listadoEpsRecursiva;
    }

    /**
     * @return the hashNivelSisben
     */
    public LinkedHashMap<String, String> getHashNivelSisben() {
        return hashNivelSisben;
    }

    /**
     * @param hashNivelSisben the hashNivelSisben to set
     */
    public void setHashNivelSisben(LinkedHashMap<String, String> hashNivelSisben) {
        this.hashNivelSisben = hashNivelSisben;
    }
    
    /**
     * Función para bloquear y obligar a registrar la sección BDUA cuando el origen de un afiliado sea TRaslado de Otra EPS o
     * Transferido de EPS liquidada
     * 
     */
    public void actualizaRegistraBDUA() {
        if (this.objeto.getMaeOrigenAfiliado() != 0
                && ( hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliado()).getValor().equals(ORIGEN_AFILIADO_TRASLADO_OTRA_EPS)
                || hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliado()).getValor().equals(ORIGEN_AFILIADO_TRASLADO_EPS_LIQUIDADA)) ) {
            this.objeto.setRegistroBdua(true);
            this.trasladoEPS = true;
        }else {
            //this.objeto.setRegistroBdua(false);
            this.trasladoEPS = false;
        }
    }
    
    /**
     * función para validar si se debe deshabilitar o no el campo ingresoBdua, dependiendo de si es trasladoExistente o
     * si se encuentra activo el campo trasladoEPS
     * @return 
     */
    public boolean validarTrasladoExistenteOrigenAfiliado() {
        return (this.trasladoExistente || this.trasladoEPS);
    }

    /**
     * @return the trasladoEPS
     */
    public boolean isTrasladoEPS() {
        return trasladoEPS;
    }

    /**
     * @param trasladoEPS the trasladoEPS to set
     */
    public void setTrasladoEPS(boolean trasladoEPS) {
        this.trasladoEPS = trasladoEPS;
    }
    
    public void validarMensajeConfirmacion() {
        // validamos si existen homónimos para la configuración de valores del objeto
        // 2020-10-30 se comenta código teniendo en cuenta que debemos mejorar los tiempos de los registros homónimos
        //getAfiliadosServicio().consultarAfiliadosHomonimos(this);
        //revisamos que se haya obtenido respuesta de la consulta de homónimos, dependiendo de eso
        // se muestra el dialogo, si no entonces se realiza la ejecución de la funcionalidad de guardar.
        /*if (this.registrosHomonimos != null && this.registrosHomonimos.size() > 0) {
            RequestContext.getCurrentInstance().update("frmHomonimo");
            RequestContext.getCurrentInstance().execute("PF('dialogoHomonimo').show()");
        } else {*/
            if (accionCrear) {
                guardar();
            } else {
                modificar();
            }
        //}
    }
    
    public void validarAccion() {
        if (accionCrear) {
            guardar();
        } else {
            modificar();
        }
    }

    /**
     * @return the regitrosHomonimos
     */
    public List<String> getRegistrosHomonimos() {
        return registrosHomonimos;
    }

    /**
     * @param registrosHomonimos the regitrosHomonimos to set
     */
    public void setRegistrosHomonimos(List<String> registrosHomonimos) {
        this.registrosHomonimos = registrosHomonimos;
    }

    /**
     * @return the accionCrear
     */
    public boolean isAccionCrear() {
        return accionCrear;
    }

    /**
     * @param accionCrear the accionCrear to set
     */
    public void setAccionCrear(boolean accionCrear) {
        this.accionCrear = accionCrear;
    }

}
