/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAdjuntos;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliados;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegEncuestaPreguntas;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegRadicadoNovedades;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegRegistroNovedades;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegTabulacionEncuestas;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegTraslados;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.AfiliadosServicioIface;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.AfiliadosServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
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
    
    // municipio Medellín por defecto para cargar la lista de Sedes
    // enviamos NULO para cargar todos las sedes del prestador
    public final static String IDENTIFICADOR_DIVIPOLA_POR_DEFECTO = "05001";
    
    public final static String TIPO_AFILIADO_BENEFICIARIO = "102";
    public final static String ORIGEN_AFILIADO_NACIMIENTO = "NPNA";
    public final static String ORIGEN_AFILIADO_TRASLADO_OTRA_EPS = "TSOE";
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

    
    
    private AfiliadosServicioIface afiliadoServicio;
    private AsegAfiliados objeto;
    private AsegTraslados objetoTraslado;
    
    private List<AsegAdjuntos> listaAdjuntos = new ArrayList();
    AsegAdjuntos adjunto;
    
    private List<AsegTabulacionEncuestas> ListaEncuestaAfiliado;
    private List<AsegEncuestaPreguntas> listaPreguntasEncuesta;
    private List<AsegAfiliados> registros;
    private LazyDataModel<AsegAfiliados> lazyAfiliado;
    private List<Maestro> listaTiposDocumento;
    private HashMap<Integer, Maestro> hashTiposDocumento;
    private List<Maestro> listaTiposGenero;
    private HashMap<Integer, Maestro> hashTiposGenero;
    private List<Maestro> listaEstadosAfiliacion;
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
    
    // campos manejo Dirección
    private boolean estaHabilitadoCampo = false;
        
    // Ubicacion
    private List<Ubicacion> ubicaciones;
    private HashMap<Integer, Ubicacion> ubicacionesRecursiva;

    // Prestadores - PrestadoresSedes
    //private List<CntPrestadores> listaPrestadores;
    //private HashMap<String, CntPrestadores> hashPrestadores;
    
    private List<CntPrestadorSedes> listaPrestadoresSedes;
    private HashMap<String, CntPrestadorSedes> hashPrestadoresSedes;
    
    // campos Listado Cabeza de Familia
    private List<AsegAfiliados> listaGrupoFamiliarAfiliado;
    
    //campo Listado Portabilidades
    private List<AsegPortabilidad> listaPortabilidadAfiliado;
    
    // campos consulta - Objetos para consulta
    private Ubicacion ubicacionConsulta;
    private CntPrestadorSedes prestadorSedeConsulta;
    
    //variables control validaciones
    private boolean afiliadoExistente;
    private String mensajeAfiliadoExistente;
    
    private boolean afiliadoCFExistente;
    private String mensajeAfiliadoCFExistente;
    
    private Date fechaActual;
    
    // objetos Historial Novedades
    
    private List<AsegRegistroNovedades> listaHistorialNovedad;
    //private ParamConsulta historialNovedadParamConsulta;
    private LazyDataModel<AsegRegistroNovedades> lazyHistorial;
    
    // Objetos carga de archivos
    //private List<UploadedFile> listArchivo;
    private UploadedFile archivo;
    private List<AsegAdjuntos> listaArchivos;
    private int tipoArchivo;
    private Date fechaNovedad;
    
    private List<AsegRadicadoNovedades> listaRadicadoAfiliado;
    private AsegRadicadoNovedades objetoRadicado;
    private boolean beneficiario;
           
    public AfiliadosBean() {
        fechaActual = new Date();
        this.objeto = new AsegAfiliados();
        this.objeto.setPrimariaPrestadorSedesId(new CntPrestadorSedes());
        this.objetoTraslado = new AsegTraslados();
        this.prestadorSedeConsulta = new CntPrestadorSedes();
        ListaEncuestaAfiliado = new ArrayList<>();
        listaGrupoFamiliarAfiliado = new ArrayList<AsegAfiliados>();
        listaPortabilidadAfiliado= new ArrayList<AsegPortabilidad>();
        this.objetoRadicado = new AsegRadicadoNovedades();
        listaRadicadoAfiliado = new ArrayList<>();
        listaArchivos = new ArrayList<>();
        beneficiario = true;
        Modulo mod = super.validarModulo(Modulo.ID_ASEGURAMIENTO_GESTION_AFILIADOS);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyAfiliado = new LazyDataModel<AsegAfiliados>() {

                private List<AsegAfiliados> vendedores;

                @Override
                public List<AsegAfiliados> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(AsegAfiliados vendedor) {
                    return vendedor.getId();
                }

                @Override
                public AsegAfiliados getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (AsegAfiliados vendedor : vendedores) {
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
        getAfiliadosServicio().cargaInial(this);
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public AsegAfiliados getObjeto() {
        return objeto;
    }

    public void setObjeto(AsegAfiliados objeto) {
        this.objeto = objeto;
    }

    public List<AsegAdjuntos> getListaAdjuntos() {
        return listaAdjuntos;
    }

    public void setListaAdjuntos(List<AsegAdjuntos> listaAdjuntos) {
        this.listaAdjuntos = listaAdjuntos;
    }

    public AsegAdjuntos getAdjunto() {
        return adjunto;
    }

    public void setAdjunto(AsegAdjuntos adjunto) {
        this.adjunto = adjunto;
    }

    public List<AsegAfiliados> getRegistros() {
        return registros;
    }

    public void setRegistros(List<AsegAfiliados> registros) {
        this.registros = registros;
    }

    public LazyDataModel<AsegAfiliados> getLazyAfiliado() {
        return lazyAfiliado;
    }

    public void setLazyAfiliado(LazyDataModel<AsegAfiliados> lazyAfiliado) {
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
        try{
            return hashTiposGenero.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }
    
    public String getTipoDocumento(Integer id) {
        try{
            return hashTiposDocumento.get(id).getNombre();
        }catch(Exception e){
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
            RequestContext.getCurrentInstance().update("frmHistorial");
            RequestContext.getCurrentInstance().execute("PF('dialogoHistorial').show()");
        }
        procesoFinal();
    }
    
    public void inicializarTablaHistorialAfiliados(int id) {
        super.getParamConsulta().setEmpresaId(id);// este valor será nuestro diferenciador a nivel de afiliado
        lazyHistorial = new LazyDataModel<AsegRegistroNovedades>() {

                private List<AsegRegistroNovedades> novedades;

                @Override
                public List<AsegRegistroNovedades> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    //usamos el mismo getParamConsulta pero validamos si debemos cambiarlo
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescarHistorial();
                    novedades = getListaHistorialNovedad();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return novedades;
                }

                @Override
                public Object getRowKey(AsegRegistroNovedades novedades) {
                    return novedades.getId();
                }

                @Override
                public AsegRegistroNovedades getRowData(String novedadesId) {
                    Integer id = Integer.valueOf(novedadesId);
                    for (AsegRegistroNovedades novedad : novedades) {
                        if (id.equals(novedad.getId())) {
                            return novedad;
                        }
                    }
                    return null;
                }

            };
    
    }
    
    public void crear() {
        
        super.setAccion(ACCION_CREAR);
        getAfiliadosServicio().Accion(this);
        marcarBeneficiario();
        cargarPreguntasEncuesta();
        this.setAfiliadoExistente(false);
        this.setAfiliadoCFExistente(false);
        //RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        resetearFormularioCrear();
        //RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        actualizarFormularioCrear();
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        // valores establecidos por Defecto
        this.objeto.setRegimen(AfiliadosBean.REGIMEN_SUBSIDIADO);
        this.objeto.setModeloLiquidacion(AfiliadosBean.MODELO_LIQUIDACION_EVENTO);
        this.objeto.setIdAfiliado("0");
        this.objeto.setMaeEstadoAfiliacionId(getIdEstadoAfiliacion(AfiliadosBean.ESTADO_AFILIACION_PENDIENTE_SOPORTE));
        //borrar porque son datos de prueba, para evitar que de errores por obligatoriedad ( se deben quitar porque no estan en la pantalla o se debe definir un dato por defecto
        //this.objeto.setNacimientoUbicacionesId(new Ubicacion(IDENTIFICADOR_DEPARTMENTO_POR_DEFECTO));
        //this.objeto.setPortabilidadPrestadorSedesId(new CntPrestadorSedes(13));
        //this.objeto.setPrimariaPrestadorSedesId(new CntPrestadorSedes(13));
        
        getAfiliadosServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getAfiliadosServicio().Accion(this);
        marcarBeneficiario();
        this.prestadorSedeConsulta = objeto.getPrimariaPrestadorSedesId();
        this.setAfiliadoExistente(false);
        this.setAfiliadoCFExistente(false);
        actualizarListaCausaNovedad();
        //RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        resetearFormularioEditar();
        //RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        actualizarFormularioEditar();
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");

        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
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
        String resultado = "";
        switch(id) {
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
    public AsegTraslados getObjetoTraslado() {
        return objetoTraslado;
    }

    /**
     * @param objetoTraslado the objetoTraslado to set
     */
    public void setObjetoTraslado(AsegTraslados objetoTraslado) {
        this.objetoTraslado = objetoTraslado;
    }
    
    public void cambiarExigenciaDatosSegunVia(){
        String tipoVia = this.getObjeto().getDireccionVia();
        if (tipoVia != null && !"".equals(tipoVia)) {
            if (tipoVia.equalsIgnoreCase("SD")) {
                cambiarEstadoCamposSinDireccion(true);
            }else{
                cambiarEstadoCamposSinDireccion(false);
            }

        } else {
            cambiarEstadoCamposSinDireccion(true);
        }
        RequestContext.getCurrentInstance().update("frmDireccion");// validar
        RequestContext.getCurrentInstance().reset("frmDireccion");// validar
    }
    
    private void cambiarEstadoCamposSinDireccion(boolean tipoHabilitacion){
        setEstaHabilitadoCampo(tipoHabilitacion);
    }
        
    public void verDireccion() {
        this.estaHabilitadoCampo = true;
        RequestContext.getCurrentInstance().update("frmDireccion");
        RequestContext.getCurrentInstance().execute("PF('dialogoDireccion').show()");
        //procesoFinal();
    }
    public void actualizarDireccion() {
        // concatenamos los campos en la dirección del objeto afiliado
        String direccionCompleta = 
        retornarCadena(this.objeto.getDireccionVia())+
            retornarCadena(this.objeto.getDireccionNro())+
            retornarCadena(this.objeto.getDireccionOrd1())+
            retornarCadena(this.objeto.getDireccionOrientacion())+
            retornarCadena(this.objeto.getDireccionPlaca1())+
            retornarCadena(this.objeto.getDireccionOrd2())+
            retornarCadena(this.objeto.getDireccionPlaca2())+
            retornarCadena(this.objeto.getDireccionDescripcion());
        this.objeto.setDireccionResidencia(direccionCompleta);
        // Se refresca unicamente el panel donde se encuentra el componente de la dirección
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear3");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar5");
        RequestContext.getCurrentInstance().execute("PF('dialogoDireccion').hide()");
        //procesoFinal();
    }
    
    /**
     * Utilidad para validar que un campo en nulo entregue una cadena vacia.
     * @param campo
     * @return cadena vacia si el campo es nulo, de lo contrario el valor del campo
     */
    public String retornarCadena(String campo) {
        if (campo == null || campo.trim().equals("")) {
        return "";
        } else {
            campo = campo + " ";
            return campo;
        }
    }
    

    /**
     * @return the estaHabilitadoCampo
     */
    public boolean isEstaHabilitadoCampo() {
        return estaHabilitadoCampo;
    }

    /**
     * @param estaHabilitadoCampo the estaHabilitadoCampo to set
     */
    public void setEstaHabilitadoCampo(boolean estaHabilitadoCampo) {
        this.estaHabilitadoCampo = estaHabilitadoCampo;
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
        // realizamos un update sobre el panel de Editar donde se encuentra el campo de prestadorSede
        //RequestContext.getCurrentInstance().update("frmEditar:panelEditar6");
        return ubicacionStr;
    }
    
    public List<Ubicacion> completarUbicacion(String query) {
        List<Ubicacion> ubicacionesFiltradas = new ArrayList<>();
        for (Ubicacion ubicacion : this.getUbicaciones()) {
            if (ubicacion.getNombre().toLowerCase().contains(query.toLowerCase())) {
                ubicacionesFiltradas.add(ubicacion);
            }
        }
        if (ubicacionesFiltradas.size() == 1) {
            getObjeto().setAfiliacionUbicacionesId(ubicacionesFiltradas.get(0));
            // validar si haciendo esto, se recarga la lista :)
            actualizarSedes();
        }
        return ubicacionesFiltradas;
    }
    /**
     * funcion para actualizar las listas de PrestadoresSedes y el hash, teniendo en cuenta el municipio seleccionado
     * Para usarse en la funcionalidad de Crear y Editar
     */
    public void actualizarSedes() {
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
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar3");
    }
    
    /**
     * función para actualizar la lista de causas novedades una vez se cambie el valor en la lista de estados afiliacion
     */
    public void actualizarListaCausaNovedad() {
        getAfiliadosServicio().consultarListaCausaNovedad(this);
        // solo se actualiza el panelGrid donde está incluido los componentes que llaman a la funcionalidad
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar7");
    }
    
    /**
     * función que realizara la actualización de todos los panelGrid que hacen parte del formulario de Crear
     */
    public void actualizarFormularioCrear() {
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear1");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear2");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear3");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear4");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear5");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear6");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear7");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear8");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear9");
    }
    
    /**
     * función que realizara el reseteo de todos los panelGrid que hacen parte del formulario de Crear
     */
    public void resetearFormularioCrear() {
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear1");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear2");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear3");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear4");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear5");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear6");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear7");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear8");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear9");
    }
    
    /**
     * función que realizara la actualización de todos los panelGrid que hacen parte del formulario de Actualizar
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
    }
    
    /**
     * función que realizara el reseteo de todos los panelGrid que hacen parte del formulario de Crear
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
    }

    /**
     * @return the ubicaciones
     */
    public List<Ubicacion> getUbicaciones() {
        return ubicaciones;
    }

    /**
     * @param ubicaciones the ubicaciones to set
     */
    public void setUbicaciones(List<Ubicacion> ubicaciones) {
        this.ubicaciones = ubicaciones;
    }

    /**
     * @return the ubicacionesRecursiva
     */
    public HashMap<Integer, Ubicacion> getUbicacionesRecursiva() {
        return ubicacionesRecursiva;
    }

    /**
     * @param ubicacionesRecursiva the ubicacionesRecursiva to set
     */
    public void setUbicacionesRecursiva(HashMap<Integer, Ubicacion> ubicacionesRecursiva) {
        this.ubicacionesRecursiva = ubicacionesRecursiva;
    }

    /**
     * @return the listaGrupoPoblacional
     */
    public List<Maestro> getListaGrupoPoblacional() {
        return listaGrupoPoblacional;
    }

    /**
     * @param listaGrupoPoblacional the listaGrupoPoblacional to set
     */
    public void setListaGrupoPoblacional(List<Maestro> listaGrupoPoblacional) {
        this.listaGrupoPoblacional = listaGrupoPoblacional;
    }

    /**
     * @return the hashGrupoPoblacional
     */
    public HashMap<Integer, Maestro> getHashGrupoPoblacional() {
        return hashGrupoPoblacional;
    }

    /**
     * @param hashGrupoPoblacional the hashGrupoPoblacional to set
     */
    public void setHashGrupoPoblacional(HashMap<Integer, Maestro> hashGrupoPoblacional) {
        this.hashGrupoPoblacional = hashGrupoPoblacional;
    }

    /**
     * @return the listaCausaNovedad
     */
    public List<Maestro> getListaCausaNovedad() {
        return listaCausaNovedad;
    }

    /**
     * @param listaCausaNovedad the listaCausaNovedad to set
     */
    public void setListaCausaNovedad(List<Maestro> listaCausaNovedad) {
        this.listaCausaNovedad = listaCausaNovedad;
    }

    /**
     * @return the hashCausaNovedad
     */
    public HashMap<Integer, Maestro> getHashCausaNovedad() {
        return hashCausaNovedad;
    }

    /**
     * @param hashCausaNovedad the hashCausaNovedad to set
     */
    public void setHashCausaNovedad(HashMap<Integer, Maestro> hashCausaNovedad) {
        this.hashCausaNovedad = hashCausaNovedad;
    }

    /**
     * @return the listaCajaCompensacion
     */
    public List<Maestro> getListaCajaCompensacion() {
        return listaCajaCompensacion;
    }

    /**
     * @param listaCajaCompensacion the listaCajaCompensacion to set
     */
    public void setListaCajaCompensacion(List<Maestro> listaCajaCompensacion) {
        this.listaCajaCompensacion = listaCajaCompensacion;
    }

    /**
     * @return the hashCajaCompensacion
     */
    public HashMap<Integer, Maestro> getHashCajaCompensacion() {
        return hashCajaCompensacion;
    }

    /**
     * @param hashCajaCompensacion the hashCajaCompensacion to set
     */
    public void setHashCajaCompensacion(HashMap<Integer, Maestro> hashCajaCompensacion) {
        this.hashCajaCompensacion = hashCajaCompensacion;
    }

    /**
     * @return the listaARL
     */
    public List<Maestro> getListaARL() {
        return listaARL;
    }

    /**
     * @param listaARL the listaARL to set
     */
    public void setListaARL(List<Maestro> listaARL) {
        this.listaARL = listaARL;
    }

    /**
     * @return the hashARL
     */
    public HashMap<Integer, Maestro> getHashARL() {
        return hashARL;
    }

    /**
     * @param hashARL the hashARL to set
     */
    public void setHashARL(HashMap<Integer, Maestro> hashARL) {
        this.hashARL = hashARL;
    }

    /**
     * @return the listaAFP
     */
    public List<Maestro> getListaAFP() {
        return listaAFP;
    }

    /**
     * @param listaAFP the listaAFP to set
     */
    public void setListaAFP(List<Maestro> listaAFP) {
        this.listaAFP = listaAFP;
    }

    /**
     * @return the hashAFP
     */
    public HashMap<Integer, Maestro> getHashAFP() {
        return hashAFP;
    }

    /**
     * @param hashAFP the hashAFP to set
     */
    public void setHashAFP(HashMap<Integer, Maestro> hashAFP) {
        this.hashAFP = hashAFP;
    }

    /**
     * @return the listaActividadEconomica
     */
    public List<Maestro> getListaActividadEconomica() {
        return listaActividadEconomica;
    }

    /**
     * @param listaActividadEconomica the listaActividadEconomica to set
     */
    public void setListaActividadEconomica(List<Maestro> listaActividadEconomica) {
        this.listaActividadEconomica = listaActividadEconomica;
    }

    /**
     * @return the hashActividadEconomica
     */
    public HashMap<Integer, Maestro> getHashActividadEconomica() {
        return hashActividadEconomica;
    }

    /**
     * @param hashActividadEconomica the hashActividadEconomica to set
     */
    public void setHashActividadEconomica(HashMap<Integer, Maestro> hashActividadEconomica) {
        this.hashActividadEconomica = hashActividadEconomica;
    }

    /**
     * @return the listaPrestadoresSedes
     */
    public List<CntPrestadorSedes> getListaPrestadoresSedes() {
        return listaPrestadoresSedes;
    }

    /**
     * @param listaPrestadoresSedes the listaPrestadoresSedes to set
     */
    public void setListaPrestadoresSedes(List<CntPrestadorSedes> listaPrestadoresSedes) {
        this.listaPrestadoresSedes = listaPrestadoresSedes;
    }

    /**
     * @return the hashPrestadoresSedes
     */
    public HashMap<String, CntPrestadorSedes> getHashPrestadoresSedes() {
        return hashPrestadoresSedes;
    }

    /**
     * @param hashPrestadoresSedes the hashPrestadoresSedes to set
     */
    public void setHashPrestadoresSedes(HashMap<String, CntPrestadorSedes> hashPrestadoresSedes) {
        this.hashPrestadoresSedes = hashPrestadoresSedes;
    }
    
    // funcionalidades para obtener valores de campos
    /**
     * 
     * @param valor
     * @return 
     */
    public String getEstadoCivil(String valor) {
        String equivalente = "";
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
    
    /**
     * 
     * @param valor
     * @return 
     */
    public String getTipoAfiliado(String valor) {
        String equivalente = "";
        switch (valor) {
            case "102":
                equivalente = "Beneficiario"; 
                break;
            case "103":
                equivalente = "Cabeza de Hogar";
                break;
            default:
                equivalente = "";
            break;
        }
        return equivalente;
    }
    
    /**
     * 
     * @param valor
     * @return 
     */
    public String getZona(String valor) {
        String equivalente = "";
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
    
    /**
     * 
     * @param valor
     * @return 
     */
    public String getGrupoEtnico(String valor) {
        String equivalente = "";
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
    
    /**
     * 
     * @param valor
     * @return 
     */
    public String getNivelSisben(String valor) {
        String equivalente = "";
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
            default:
                equivalente = "";
            break;
        }
        return equivalente;
    }
    
    /**
     * 
     * @param valor
     * @return 
     */
    public String getTipoDiscapacidad(String valor) {
        String equivalente = "";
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
    
    /**
     * 
     * @param valor
     * @return 
     */
    public String getCategoriaIbc(String valor) {
        String equivalente = "";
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
    
    /**
     * 
     * @param valor
     * @return 
     */
    public String getModeloLiquidacion(String valor) {
        String equivalente = "";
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
    
    
    /**
     * 
     * @param valor
     * @return 
     */
    public String getParentescoCotizante(String valor) {
        String equivalente = "";
        switch (valor) {
            case "0":
                equivalente = "CAPITA"; 
                break;
            case "1":
                equivalente = "EVENTO";
                break;
            default:
                equivalente = "VALOR DE PRUEBA";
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
        try{
            return hashOrigenAfiliado.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }
    
    /**
     * 
     * @param id
     * @return 
     */
    public String getGrupoPoblacional(Integer id) {
        try{
            return hashGrupoPoblacional.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }
    
    /**
     * 
     * @param valor
     * @return 
     */
    public Integer getIdEstadoAfiliacion(String valor) {
        try{
            return hashValorEstadosAfiliacion.get(valor).getId();
        }catch(Exception e){
            return 0;
        }
    }
    
    /**
     * Función para obtener el identificador del registro de EstadoAfiliación
     * @param id
     * @return 
     */
    public String getEstadoAfiliacion(Integer id) {
        try{
            return hashEstadosAfiliacion.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }
    
    /**
     * Función para obtener el valor del registro de EstadoAfiliación
     * @param id
     * @return 
     */
    public String getValorEstadoAfiliacion(Integer id) {
        try{
            return hashEstadosAfiliacion.get(id).getValor();
        }catch(Exception e){
            return "";
        }
    }
    
    
    //objetos de consulta

    /**
     * @return the listaGrupoFamiliarAfiliado
     */
    public List<AsegAfiliados> getListaGrupoFamiliarAfiliado() {
        return listaGrupoFamiliarAfiliado;
    }

    /**
     * @param listaGrupoFamiliarAfiliado the listaGrupoFamiliarAfiliado to set
     */
    public void setListaGrupoFamiliarAfiliado(List<AsegAfiliados> listaGrupoFamiliarAfiliado) {
        this.listaGrupoFamiliarAfiliado = listaGrupoFamiliarAfiliado;
    }

    /**
     * @return the ubicacionConsulta
     */
    public Ubicacion getUbicacionConsulta() {
        return ubicacionConsulta;
    }

    /**
     * @param ubicacionConsulta the ubicacionConsulta to set
     */
    public void setUbicacionConsulta(Ubicacion ubicacionConsulta) {
        this.ubicacionConsulta = ubicacionConsulta;
    }

    /**
     * @return the prestadorSedeConsulta
     */
    public CntPrestadorSedes getPrestadorSedeConsulta() {
        return prestadorSedeConsulta;
    }

    /**
     * @param prestadorSedeConsulta the prestadorSedeConsulta to set
     */
    public void setPrestadorSedeConsulta(CntPrestadorSedes prestadorSedeConsulta) {
        this.prestadorSedeConsulta = prestadorSedeConsulta;
    }

    /**
     * @return the listaPortabilidadAfiliado
     */
    public List<AsegPortabilidad> getListaPortabilidadAfiliado() {
        return listaPortabilidadAfiliado;
    }

    /**
     * @param listaPortabilidadAfiliado the listaPortabilidadAfiliado to set
     */
    public void setListaPortabilidadAfiliado(List<AsegPortabilidad> listaPortabilidadAfiliado) {
        this.listaPortabilidadAfiliado = listaPortabilidadAfiliado;
    }

    /**
     * @return the afiliadoExistente
     */
    public boolean isAfiliadoExistente() {
        return afiliadoExistente;
    }

    /**
     * @param afiliadoExistente the afiliadoExistente to set
     */
    public void setAfiliadoExistente(boolean afiliadoExistente) {
        this.afiliadoExistente = afiliadoExistente;
    }

    /**
     * @return the hashValorEstadosAfiliacion
     */
    public HashMap<String, Maestro> getHashValorEstadosAfiliacion() {
        return hashValorEstadosAfiliacion;
    }

    /**
     * @param hashValorEstadosAfiliacion the hashValorEstadosAfiliacion to set
     */
    public void setHashValorEstadosAfiliacion(HashMap<String, Maestro> hashValorEstadosAfiliacion) {
        this.hashValorEstadosAfiliacion = hashValorEstadosAfiliacion;
    }

    /**
     * @return the mensajeAfiliadoExistente
     */
    public String getMensajeAfiliadoExistente() {
        return mensajeAfiliadoExistente;
    }

    /**
     * @param mensajeAfiliadoExistente the mensajeAfiliadoExistente to set
     */
    public void setMensajeAfiliadoExistente(String mensajeAfiliadoExistente) {
        this.mensajeAfiliadoExistente = mensajeAfiliadoExistente;
    }

    /**
     * @return the ListaEncuestaAfiliado
     */
    public List<AsegTabulacionEncuestas> getListaEncuestaAfiliado() {
        return ListaEncuestaAfiliado;
    }

    /**
     * @param ListaEncuestaAfiliado the ListaEncuestaAfiliado to set
     */
    public void setListaEncuestaAfiliado(List<AsegTabulacionEncuestas> ListaEncuestaAfiliado) {
        this.ListaEncuestaAfiliado = ListaEncuestaAfiliado;
    }

    /**
     * @return the listaPreguntasEncuesta
     */
    public List<AsegEncuestaPreguntas> getListaPreguntasEncuesta() {
        return listaPreguntasEncuesta;
    }

    /**
     * @param listaPreguntasEncuesta the listaPreguntasEncuesta to set
     */
    public void setListaPreguntasEncuesta(List<AsegEncuestaPreguntas> listaPreguntasEncuesta) {
        this.listaPreguntasEncuesta = listaPreguntasEncuesta;
    }

    /**
     * Función utilizada para reiniciar la lista de la Encuesta que será gestionada desde la pantalla Crear
     */
    private void cargarPreguntasEncuesta() {
        this.ListaEncuestaAfiliado = new ArrayList<>();
        for (AsegEncuestaPreguntas pre: this.listaPreguntasEncuesta ) {
            AsegTabulacionEncuestas obj= new AsegTabulacionEncuestas();
            obj.setEncuestaPreguntasId(pre);
            this.ListaEncuestaAfiliado.add(obj);
        }
    }
    
    /**
     * Función para validar el tipo afiliado Beneficiario y su relación no los otros datos necesarios
     */
    public String validarTipoAfiliadoBeneficiario() {
        String mensaje = "";
        if (this.objeto.getTipoBeneficiario().equals(TIPO_AFILIADO_BENEFICIARIO) &&
                (this.objeto.getMaeTipoDocumentoCfId() != null && this.objeto.getMaeTipoDocumentoCfId() != 0) &&  
                        (this.objeto.getNumeroDocumentoCf() != null && this.objeto.getNumeroDocumentoCf().trim() != "")) {
                mensaje = "";
        }else if(!this.objeto.getTipoBeneficiario().equals(TIPO_AFILIADO_BENEFICIARIO)) {
            mensaje = "";
        }else {
            mensaje = "Si Tipo de Afiliado es Beneficiario, deben ingresarse los campos Tipo Documento CF y Número Documento CF";
        }
        return mensaje;
    }
    
    /**
     * Funcion para validar que cuando se seleccione Nacimiento, los valores de Tipo Documento CF y Numero Documento CF 
     * tengan valores
     * @return 
     */
    public String validarOrigenAfiliadoNacimiento() {
        String mensaje = "";
        if (hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliadoId()).getValor().equals(ORIGEN_AFILIADO_NACIMIENTO)
                && (this.objeto.getMaeTipoDocumentoCfId() != null && this.objeto.getMaeTipoDocumentoCfId() != 0)
                && (this.objeto.getNumeroDocumentoCf() != null && this.objeto.getNumeroDocumentoCf().trim() != "")
                ) {
            mensaje = "";
        }else if(!hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliadoId()).getValor().equals(ORIGEN_AFILIADO_NACIMIENTO)) {
            mensaje = "";
        }else {
            mensaje = "Si Origen Afiliado es "
                    + hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliadoId()).getNombre()
                    +", deben ingresarse los campos Tipo Documento CF y Número Documento CF";
        }
        
        return mensaje;
    }
    
    /**
     * Funcion para validar que cuando se seleccione Nacimiento, los valores de Fecha de Nacimiento, Fecha Afiliacion SFSSS y Fecha afiliación EPS
     * sean iguales
     * @return 
     */
    public String validarOrigenAfiliadoFechaNacimiento() {
        String mensaje = "";
        if (hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliadoId()).getValor().equals(ORIGEN_AFILIADO_NACIMIENTO)
                && this.objeto.getFechaNacimiento() == this.objeto.getFechaAfiliacionSgsss()
                && this.objeto.getFechaNacimiento() == this.objeto.getFechaAfiliacionEps()
                ) {
            mensaje = "";
        }else if(!hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliadoId()).getValor().equals(ORIGEN_AFILIADO_NACIMIENTO)) {
            mensaje = "";
        }else {
            mensaje = "Si Origen Afiliado es "
                    + hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliadoId()).getNombre()
                    +", los campos Fecha Nacimiento, Fecha Afiliacion SGSSS y Fecha Afiliación EPS deben ser iguales";
        }
        
        return mensaje;
    }
    
    /**
     * Función para validar el puntaje del sisben teniendo en cuenta:
     * la Zona- Rural o Urbana y el nivel seleccionado
     * Si el municipio es Medellín
     * La validación aplica para Población Sisbenizada
     * @return 
     */
    public String validarPuntajeSisben() {
        String mensaje = "";
        double puntajeMinimo = 0.0;
        double puntajeNivel1Medellin = 47.99;
        double puntajeNivel2MedellinMin = 48;
        double puntajeNivel2MedellinMax = 54.86;
        double puntajeNivel1Urbano = 44.79;
        double puntajeNivel2UrbanoMin = 48.80;
        double puntajeNivel2UrbanoMax = 51.57;
        double puntajeNivel1Rural = 32.98;
        double puntajeNivel2RuralMin = 32.99;
        double puntajeNivel2RuralMax = 37.80;
        // validar inicialmente si el grupo poblacional seleccionado es Población Sisbenizada
        if (hashGrupoPoblacional.get(this.objeto.getMaeGrupoPoblacionalId()).getValor().equals(GRUPO_POBLACIONAL_POBLACION_SISBENIZADA)) {
            //validamos si el municipio de afiliacion es medellin
            if (this.objeto.getAfiliacionUbicacionesId().getId()==IDENTIFICADOR_MEDELLIN) {
                
                if (this.objeto.getNivelSisben().equals(NIVEL_1_SISBEN) &&
                        (this.objeto.getPuntajeSisben() >= puntajeMinimo && this.objeto.getPuntajeSisben() <= puntajeNivel1Medellin)) {
                    mensaje = "";
                }else if (this.objeto.getNivelSisben().equals(NIVEL_1_SISBEN)) {
                    mensaje = "El puntaje del Sisben para Nivel 1 - Medellín debe estar entre "+puntajeMinimo +" y "+puntajeNivel1Medellin;
                } else if(this.objeto.getNivelSisben().equals(NIVEL_2_SISBEN) &&
                        (this.objeto.getPuntajeSisben() >= puntajeNivel2MedellinMin && this.objeto.getPuntajeSisben() <= puntajeNivel2MedellinMax)) {
                    mensaje = "";
                } else if (this.objeto.getNivelSisben().equals(NIVEL_2_SISBEN)) {
                    mensaje = "El puntaje del Sisben para Nivel 2 - Medellín debe estar entre "+puntajeNivel2MedellinMin +" y "+puntajeNivel2MedellinMax;
                }
                
            }else {
                // sino es medelin, validamos la zona
                if (this.objeto.getZona().equals(ZONA_URBANA)) {
                    if (this.objeto.getNivelSisben().equals(NIVEL_1_SISBEN) &&
                        (this.objeto.getPuntajeSisben() >= puntajeMinimo && this.objeto.getPuntajeSisben() <= puntajeNivel1Urbano)) {
                        mensaje = "";
                    } else if (this.objeto.getNivelSisben().equals(NIVEL_1_SISBEN)) {
                        mensaje = "El puntaje del Sisben para Nivel 1 - Otras Cabeceras debe estar entre "+puntajeMinimo +" y "+puntajeNivel1Urbano;
                    } else if(this.objeto.getNivelSisben().equals(NIVEL_2_SISBEN) &&
                            (this.objeto.getPuntajeSisben() >= puntajeNivel2UrbanoMin && this.objeto.getPuntajeSisben() <= puntajeNivel2UrbanoMax)) {
                        mensaje = "";
                    }else if (this.objeto.getNivelSisben().equals(NIVEL_2_SISBEN)) {
                        mensaje = "El puntaje del Sisben para Nivel 2 - Otras Cabeceras debe estar entre "+puntajeNivel2UrbanoMin +" y "+puntajeNivel2UrbanoMax;
                    }
                } else if (this.objeto.getZona().equals(ZONA_RURAL)) {
                    if (this.objeto.getNivelSisben().equals(NIVEL_1_SISBEN) &&
                        (this.objeto.getPuntajeSisben() >= puntajeMinimo && this.objeto.getPuntajeSisben() <= puntajeNivel1Rural)) {
                        mensaje = "";
                    }else if (this.objeto.getNivelSisben().equals(NIVEL_1_SISBEN)) {
                        mensaje = "El puntaje del Sisben para Nivel 1 - Rural debe estar entre "+puntajeMinimo +" y "+puntajeNivel1Rural;
                    } else if(this.objeto.getNivelSisben().equals(NIVEL_2_SISBEN) &&
                            (this.objeto.getPuntajeSisben() >= puntajeNivel2RuralMin && this.objeto.getPuntajeSisben() <= puntajeNivel2RuralMax)) {
                        mensaje = "";
                    } else if (this.objeto.getNivelSisben().equals(NIVEL_2_SISBEN)) {
                        mensaje = "El puntaje del Sisben para Nivel 2 - Rural debe estar entre "+puntajeNivel2RuralMin +" y "+puntajeNivel2RuralMax;
                    }
                }
            }
        }
        
        return mensaje;
    
    }
    
    /**
     * Funcion para validar que cuando se seleccione Nacimiento, la fecha de actual no sea mayor
     * en un año que la fecha de nacimiento
     * @return 
     */
    public String validarFechaNacimientoNoMayorAnio() {
        String mensaje = "";
        if (hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliadoId()).getValor().equals(ORIGEN_AFILIADO_NACIMIENTO) &&
                this.getFechaActual().compareTo(calcularFechaCumpleanos(1,this.objeto.getFechaNacimiento())) < 0
                ) {
            mensaje = "";
        }else if(!hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliadoId()).getValor().equals(ORIGEN_AFILIADO_NACIMIENTO)) {
            mensaje = "";
        }else {
            mensaje = "Si Origen Afiliado es "
                    + hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliadoId()).getNombre()
                    +", la fecha de nacimiento no debe superar en 1 año a la fecha actual.";
        }
        
        return mensaje;
    }
    
    /**
     * Función para validar que se ingrese la Fecha de Expedición, si se seleccionó
     * Tipo de Documento "Cedula de Ciudadania"
     * @return 
     */
    public String validarFechaExpedicionCedulaCiudadania() {
        
         String mensaje = "";
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_CEDULA_DE_CIUDADANIA)
                && objeto.getFechaExpedicionCedula() != null){
            mensaje = "";
        }else if(!hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_CEDULA_DE_CIUDADANIA)) {
            mensaje = "";
        } else {
            mensaje = "Si el Tipo Documento es " + 
                    hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getNombre()
                    +" Fecha exp Documento es obligatorio";
        }
        return mensaje;
    }
    
    /**
     * 
     * @return 
     */
    public String validarRegistroBDUA (){
        String mensaje = "";
        if (this.objeto.getRegistroBdua() &&
                (this.objetoTraslado.getTipoDocumentoBdua() != null && !this.objetoTraslado.getTipoDocumentoBdua().trim().equals("")) &&
                (this.objetoTraslado.getNumeroDocumentoBdua() != null && !this.objetoTraslado.getNumeroDocumentoBdua().trim().equals("")) &&
                (this.objetoTraslado.getPrimerApellidoBdua()!= null && !this.objetoTraslado.getPrimerApellidoBdua().trim().equals("")) &&
                (this.objetoTraslado.getPrimerNombreBdua()!= null && !this.objetoTraslado.getPrimerNombreBdua().trim().equals("")) &&
                (this.objetoTraslado.getFechaNacimientoBdua()!= null)
                ) {
            mensaje = "";
        } else if (!this.objeto.getRegistroBdua()) {
            mensaje = "";
        } else {
            mensaje = "Si seleccionaste 'Si' en Registra en BDUA, los campos Tipo Documento,Número Documento,"
                    + "Primer Apellido, Primer Nombre y Fecha Nacimiento es esa sección deben tener valores";
        }
                
        return mensaje;
    
    }
    
    /**
     * Función para validar que se ingrese por lo menos, uno de los siguientes campos:
     * Telefono o Celular
     * @return 
     */
    public String validarIngresoCelularTelefono() {
        String mensaje = "";
        if (this.objeto.getTelefonoFijo() == null  && this.objeto.getTelefonoMovil()== null) {
            mensaje = "Se debe ingresar al menos uno de los dos campos: Teléfono Fijo o Teléfono Móvil";
        }
        
        return mensaje;
    }
    
    /**
     * Se debe validar que la fecha de afiliación de la EPS sea mayor o igual que la fecha de afiliacion al SGSSS
     * @return 
     */
    public String validarFechaAfiliacionFechaIngreso() {
        String mensaje = "";
        if (this.objeto.getFechaAfiliacionEps().compareTo(this.objeto.getFechaAfiliacionSgsss()) < 0  ) {
            mensaje = "La Fecha Afiliación EPS debe ser mayor o igual a la Fecha Afiliación SGSSS";
        } 
        return mensaje;
    }
    
    /**
     * Se debe validar que cuando se escoja el valor de grupo poblacional diferente a población sisbenizada,
     * el valor del nivel de sisben sea No aplica
     * @return 
     */
    public String validarGrupoPoblacional() {
        String mensaje = "";
        
        if (!hashGrupoPoblacional.get(this.objeto.getMaeGrupoPoblacionalId()).getValor().equals(GRUPO_POBLACIONAL_POBLACION_SISBENIZADA) &&
                this.objeto.getNivelSisben().equals("N")
                ) {
            mensaje = "";
        } else if (!hashGrupoPoblacional.get(this.objeto.getMaeGrupoPoblacionalId()).getValor().equals(GRUPO_POBLACIONAL_POBLACION_SISBENIZADA)) {
            mensaje = "El valor del Nivel de Sisben debe ser No Aplica si el Grupo Poblacional es "+ hashGrupoPoblacional.get(this.objeto.getMaeGrupoPoblacionalId()).getNombre();
        } else {
            mensaje = "";
        }
        return mensaje;
    }
    
     /**
     * Función para validar que si se ingresó la Fecha de Expedición y si se seleccionó
     * Tipo de Documento "Cedula de Ciudadania", la fecha de expedición no sea 
     * inferior a la fecha del cumpleaños numero 18 del usuario
     * @return 
     */
    public String validarFechaExpedicionCedulaCiudadFechaNac() {
        
         String mensaje = "";
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_CEDULA_DE_CIUDADANIA) &&
                objeto.getFechaExpedicionCedula() != null &&
                objeto.getFechaExpedicionCedula().compareTo(calcularFechaCumpleanos(18,objeto.getFechaNacimiento())) > 0
                ){
            mensaje = "";
        }else if(!hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_CEDULA_DE_CIUDADANIA)) {
            mensaje = "";
        } else {
            mensaje = "Si el Tipo Documento es " + 
                    hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getNombre()
                    +"la Fecha exp Documento debe ser mayor a la fecha del cumpleaños 18 : " + calcularFechaCumpleanos(18,objeto.getFechaNacimiento()).toString();
        }
        return mensaje;
    }
    
    /**
     * Se debe validar que el tipo Documento coincida en Longitud y Edad a los valores predefinidos para ello
     * @return 
     */
    public String validarTipoDocumentoEdad() {
        String mensaje = "";
        
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_REGISTRO_CIVIL) &&
                (this.objeto.getNumeroDocumento().length() == 10 || this.objeto.getNumeroDocumento().length() == 11) &&
                (calcularEdad(this.objeto.getFechaNacimiento()) < 7)
                ) {
            mensaje = "";
        }else if(hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_REGISTRO_CIVIL)){
            mensaje = "No se cumplen las  condiciones para Tipo Documento " +
                    hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getNombre()+
                    ": Numero Documento debe estar entre 10 y 11 dígitos, Edad del Afiliado debe ser menor a 7 años";
        }
        
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_CERTIFICADO_NACIDO_VIVO) &&
                (this.objeto.getNumeroDocumento().length() == 9) &&
                (calcularEdad(this.objeto.getFechaNacimiento()) < 7)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_CERTIFICADO_NACIDO_VIVO)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento " +
                    hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getNombre()+
                    ": Numero Documento debe ser de 9 dígitos, Edad del Afiliado debe ser 0 años";
        }
        
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_TARJETA_IDENTIDAD) &&
                (this.objeto.getNumeroDocumento().length() == 10 || this.objeto.getNumeroDocumento().length() == 11) &&
                ( calcularEdad(this.objeto.getFechaNacimiento()) >= 7 && calcularEdad(this.objeto.getFechaNacimiento()) < 18)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_TARJETA_IDENTIDAD)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento " +
                    hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getNombre()+
                    ": Numero Documento debe estar entre 10 y 11 dígitos, Edad del Afiliado debe estar entre 7 y 17 años";
        }
        
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_CEDULA_DE_CIUDADANIA) &&
                (this.objeto.getNumeroDocumento().length() >= 6 && this.objeto.getNumeroDocumento().length() <= 10) &&
                (this.objeto.getNumeroDocumento().length() != 9) &&
                ( calcularEdad(this.objeto.getFechaNacimiento()) >= 18)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_CEDULA_DE_CIUDADANIA)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento " +
                    hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getNombre()+
                    ": Numero Documento debe estar entre 6 y 10 dígitos excluyendo 9 dígitos, Edad del Afiliado debe ser mayor o igual a 18 años";
        }
        
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_PERMISO_ESPECIAL_PERMANENCIA) &&
                (this.objeto.getNumeroDocumento().length() == 15)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_PERMISO_ESPECIAL_PERMANENCIA)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento " +
                    hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getNombre()+
                    ": Numero Documento debe ser de 15 dígitos";
        }
        
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_CEDULA_EXTRANGERIA) &&
                (this.objeto.getNumeroDocumento().length() >= 3 && this.objeto.getNumeroDocumento().length() <= 6)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_CEDULA_EXTRANGERIA)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento " +
                    hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getNombre()+
                    ": Numero Documento debe estar entre 3 y 6 dígitos";
        }
        
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_PASAPORTE) &&
                (this.objeto.getNumeroDocumento().length() >= 3 && this.objeto.getNumeroDocumento().length() <= 16)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_PASAPORTE)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento " +
                    hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getNombre()+
                    ": Numero Documento debe estar entre 3 y 16 dígitos";
        }
        
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_MENOR_SIN_IDENTIFICACION) &&
                (this.objeto.getNumeroDocumento().length() == 10 || this.objeto.getNumeroDocumento().length() == 12)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_MENOR_SIN_IDENTIFICACION)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento " +
                    hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getNombre()+
                    ": Numero Documento debe ser de 10 o 12 dígitos";
        }
        
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_SALVOCONDUCTO) &&
                (this.objeto.getNumeroDocumento().length() == 9)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_SALVOCONDUCTO)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento " +
                    hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getNombre()+
                    ": Numero Documento debe ser de 9 dígitos";
        }
        
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_ADULTO_SIN_IDENTIFICACION) &&
                (this.objeto.getNumeroDocumento().length() == 6 || this.objeto.getNumeroDocumento().length() == 10)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_ADULTO_SIN_IDENTIFICACION)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento " +
                    hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getNombre()+
                    ": Numero Documento debe ser de 6 o 10 dígitos";
        }
        
        if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_CARNE_DIPLOMATICO) &&
                (this.objeto.getNumeroDocumento().length() >= 3 && this.objeto.getNumeroDocumento().length() <= 11)) {
            mensaje = "";
        } else if (hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getValor().equals(TIPO_DOCUMENTO_CARNE_DIPLOMATICO)) {
            mensaje = "No se cumplen las  condiciones para Tipo Documento " +
                    hashTiposDocumento.get(this.objeto.getMaeTipoDocumentoId()).getNombre()+
                    ": Numero Documento debe estar 3 y 11 dígitos";
        }
        
        return mensaje;
    }
    
    public String validarMunicipioAfiliacion() {
        String mensaje = "";
        if (this.objeto.getAfiliacionUbicacionesId() == null ) {
           mensaje = "Municipio Afiliación: Este campo es obligatorio";
        }
        
        return mensaje;
    }
    
    public String validarDireccion() {
        String mensaje = "";
        if (!(this.objeto.getDireccionResidencia() == null) &&
                !this.objeto.getDireccionResidencia().trim().equals("")) {
           mensaje = "";
        } else {
            mensaje = "Dirección: Este campo es obligatorio.";
        }
        
        return mensaje;
    }
    
    public String validarEmailCorrecto() {
        String mensaje = "";
        Pattern pattern = Pattern
				.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
						+ "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
        Matcher mather = pattern.matcher(this.objeto.getEmail());
        if(this.objeto.getEmail() != null &&
                !this.objeto.getEmail().trim().equals("") &&
                mather.find()) {
            mensaje = "";
        
        }else if (this.objeto.getEmail() != null &&
                !this.objeto.getEmail().trim().equals("")) {
            mensaje = "Email: Debe ingresarse un email válido.";
        }
        
        return mensaje;
    }
    
    /**
     * Calcular fecha en la que se cumplio el cumpleaños 18
     * @return 
     */
    public static Date calcularFechaCumpleanos(int anio,Date fecha){
        Date cumpleanos18 = null;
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
 
        if(months < 0 // Aún no es el mes de su cumpleaños
           || (months==0 && days < 0)) { // o es el mes pero no ha llegado el día.
            years--;
        }
        return years;
    }

    /**
     * @return the afiliadoCFExistente
     */
    public boolean isAfiliadoCFExistente() {
        return afiliadoCFExistente;
    }

    /**
     * @param afiliadoCFExistente the afiliadoCFExistente to set
     */
    public void setAfiliadoCFExistente(boolean afiliadoCFExistente) {
        this.afiliadoCFExistente = afiliadoCFExistente;
    }

    /**
     * @return the mensajeAfiliadoCFExistente
     */
    public String getMensajeAfiliadoCFExistente() {
        return mensajeAfiliadoCFExistente;
    }

    /**
     * @param mensajeAfiliadoCFExistente the mensajeAfiliadoCFExistente to set
     */
    public void setMensajeAfiliadoCFExistente(String mensajeAfiliadoCFExistente) {
        this.mensajeAfiliadoCFExistente = mensajeAfiliadoCFExistente;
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
     * @return the listaHistorialNovedad
     */
    public List<AsegRegistroNovedades> getListaHistorialNovedad() {
        return listaHistorialNovedad;
    }

    /**
     * @param listaHistorialNovedad the listaHistorialNovedad to set
     */
    public void setListaHistorialNovedad(List<AsegRegistroNovedades> listaHistorialNovedad) {
        this.listaHistorialNovedad = listaHistorialNovedad;
    }

    /**
     * @return the lazyHistorial
     */
    public LazyDataModel<AsegRegistroNovedades> getLazyHistorial() {
        return lazyHistorial;
    }

    /**
     * @param lazyHistorial the lazyHistorial to set
     */
    public void setLazyHistorial(LazyDataModel<AsegRegistroNovedades> lazyHistorial) {
        this.lazyHistorial = lazyHistorial;
    }
    
    // funcionalidad carga de archivos
    
    public void cargarArchivoDocumento(FileUploadEvent event) throws IOException {
        try {
            setArchivo(event.getFile());
            AsegAdjuntos adjuntoDocumento = new AsegAdjuntos();
            adjuntoDocumento.setAdjuntoStream(getArchivo().getInputstream());
            String nombreAdjunto = FilenameUtils.getName(event.getFile().getFileName());
            int indiceExtension = nombreAdjunto.lastIndexOf(".");
            String extension = nombreAdjunto.substring(indiceExtension, nombreAdjunto.length());
            //adjuntoDocumento.setNombreArchivo(nombreAdjunto);
            adjuntoDocumento.setObservacion(nombreAdjunto);
            adjuntoDocumento.setExtensionAdjunto(extension);
            this.getListaArchivos().add(adjuntoDocumento);
        } catch (IOException ex) {
            Logger.getLogger(AfiliadosBean.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * @return the archivo
     */
    public UploadedFile getArchivo() {
        return archivo;
    }

    /**
     * @param archivo the archivo to set
     */
    public void setArchivo(UploadedFile archivo) {
        this.archivo = archivo;
    }

    /**
     * @return the listaArchivos
     */
    public List<AsegAdjuntos> getListaArchivos() {
        return listaArchivos;
    }

    /**
     * @param listaArchivos the listaArchivos to set
     */
    public void setListaArchivos(List<AsegAdjuntos> listaArchivos) {
        this.listaArchivos = listaArchivos;
    }

    /**
     * @return the tipoArchivo
     */
    public int getTipoArchivo() {
        return tipoArchivo;
    }

    /**
     * @param tipoArchivo the tipoArchivo to set
     */
    public void setTipoArchivo(int tipoArchivo) {
        this.tipoArchivo = tipoArchivo;
    }

    /**
     * @return the fechaNovedad
     */
    public Date getFechaNovedad() {
        return fechaNovedad;
    }
    
    public void setFechaNovedad(Date fechaNovedad) {
        this.fechaNovedad = fechaNovedad;
    }
    
    public List<AsegRadicadoNovedades> getListaRadicadoAfiliado() {
        return listaRadicadoAfiliado;
    }
    
    public void setListaRadicadoAfiliado(List<AsegRadicadoNovedades> listaRadicadoAfiliado) {
        this.listaRadicadoAfiliado = listaRadicadoAfiliado;
    }
    
    public AsegRadicadoNovedades getObjetoRadicado() {
        return objetoRadicado;
    }
    
    public void setObjetoRadicado(AsegRadicadoNovedades objetoRadicado) {
        this.objetoRadicado = objetoRadicado;
    }
    
    public void listarAdjuntos(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_LISTAR);
        this.objetoRadicado = new AsegRadicadoNovedades();
        this.listaArchivos = new ArrayList<>();
        
        this.objetoRadicado = new AsegRadicadoNovedades();
        getAfiliadosServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().reset("frmCargaArchivos");
            RequestContext.getCurrentInstance().update("frmCargaArchivos");
            RequestContext.getCurrentInstance().execute("PF('dialogoCargaArchivos').show()");
        }
        procesoFinal();
    }
    
    public void guardarAdjunto() {
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_GUARDAR);
        if ( hashEstadosAfiliacion.get(this.objeto.getMaeEstadoAfiliacionId()).getValor().equals(ESTADO_AFILIACION_PENDIENTE_SOPORTE)) {
            this.objeto.setFechaCambioEstadoEps(this.objetoRadicado.getFechaHoraCrea());
            this.objeto.setFechaReactivacion(this.objetoRadicado.getFechaHoraCrea());
            // evaluamos el origen del afiliado
            if (this.objeto.getMaeOrigenAfiliadoId() != 0 &&
                    (hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliadoId()).getValor().equals(ORIGEN_AFILIADO_TRASLADO_OTRA_EPS) ||
                    hashOrigenAfiliado.get(this.objeto.getMaeOrigenAfiliadoId()).getValor().equals(ORIGEN_AFILIADO_AFILIACION_TRANSACCIONAL_SAT))
                    ) {
                    this.objeto.setMaeEstadoAfiliacionId(hashValorEstadosAfiliacion.get(ESTADO_AFILIACION_INACTIVO).getId());
            }else {
                this.objeto.setMaeEstadoAfiliacionId(hashValorEstadosAfiliacion.get(ESTADO_AFILIACION_ACTIVO).getId());
            }
        }
        getAfiliadosServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCargaArchivos').hide();");
        }
        procesoFinal();
    }
    
    public StreamedContent descargarAdjunto(String ruta, String nombre) {
        StreamedContent streamedContent2 = null;
        try {
            String archivo = ruta + nombre;
//            archivo = "E:\\SERVICIOS\\intersavia\\adjuntos_enviar\\envio_01.pdf";
            Path path = Paths.get(archivo);
            byte[] bytes = Files.readAllBytes(path);
            InputStream stream = new ByteArrayInputStream(bytes);
            stream.mark(0); //remember to this position!
            streamedContent2 = new DefaultStreamedContent(stream, "application/pdf", nombre);
        } catch (IOException ex) {
            streamedContent2 = null;
        }
        return streamedContent2;
    }
    
    // funcion para generar un evento en los campos CF
    
    public void marcarBeneficiario() {
        if (this.objeto.getTipoBeneficiario() != null &&
                this.objeto.getTipoBeneficiario().equals("102")) {
            beneficiario = false;
        }else {
            beneficiario = true;
        }
    }

    /**
     * @return the beneficiario
     */
    public boolean isBeneficiario() {
        return beneficiario;
    }

    /**
     * @param beneficiario the beneficiario to set
     */
    public void setBeneficiario(boolean beneficiario) {
        this.beneficiario = beneficiario;
    }

}
