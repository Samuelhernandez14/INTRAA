/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.ReportePortabilidad;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.PortabilidadServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Direccion;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRParameter;
import net.sf.jasperreports.engine.JasperRunManager;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.primefaces.context.RequestContext;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.StreamedContent;

@ManagedBean
@ViewScoped
public class PortabilidadBean extends Url {

    private PortabilidadServicioIface portabilidadServicio;
    private AsegPortabilidad objeto;
    private List<AsegPortabilidad> registros;
    private LazyDataModel<AsegPortabilidad> lazyPortabilidad;
    private Direccion direccion;

    private HashMap<Integer, Maestro> hashTiposDocumento;
    private List<Maestro> listaTiposDocumento;
    private List<Maestro> listaTiposGenero;
    private HashMap<Integer, Maestro> hashTiposGenero;

    private List<Maestro> listaEstadosAfiliacion;
    private HashMap<Integer, Maestro> hashEstadosAfiliacion;

    private HashMap<Integer, Ubicacion> hashUbicaciones;
    private List<Ubicacion> listaUbicaciones;

    private LinkedHashMap<Integer, String> hashEstadoPortabilidad;
    private LinkedHashMap<Integer, String> hashEstadoPortabilidadInterno;
    private LinkedHashMap<Integer, String> hashOrigenPortabilidad;
    private LinkedHashMap<Integer, String> hashTipoPortabilidad;

    private List<CntPrestadorSede> listaCntPrestadorSedes;

    public final static int IDENTIFICADOR_DEPARTAMENTO_POR_DEFECTO = 2;
    public final static String IDENTIFICADOR_DIVIPOLA_POR_DEFECTO = "05001";
    public final static int IDENTIFICADOR_ESTADO_ACTIVO_AFILIACION = 134;
    public final static String IDENTIFICADOR_REGIMEN_SUBSIDIADO = "1";
    
    public final static int PERIODO_MAXIMO_PORTABILIDAD_CREACION = 12;
    public final static int PERIODO_MAXIMO_PORTABILIDAD_PRORROGA = 24;
    public final static int LIMITE_HABILITACION_ESTADO_TERMINADO = 10;
    public final static int LIMITE_HABILITACION_ESTADO_APROBADO = 4;
    public final static int LIMITE_HABILITACION_ESTADO_PRORROGA = 3;
    //Objetos para reporte portabilidad
    private ReportePortabilidad reporte;
    private List<ReportePortabilidad> listaReportesPortabilidad;

    public PortabilidadBean() {
        this.objeto = new AsegPortabilidad();
        objeto.setAsegAfiliado(new AsegAfiliado());
        this.reporte = new ReportePortabilidad();
        Modulo mod = super.validarModulo(Modulo.ID_ASEGURAMIENTO_GESTION_PORTABILIDAD);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyPortabilidad = new LazyDataModel<AsegPortabilidad>() {
                private List<AsegPortabilidad> portabilidades;

                @Override
                public List<AsegPortabilidad> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    portabilidades = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return portabilidades;
                }

                @Override
                public Object getRowKey(AsegPortabilidad portabilidad) {
                    return portabilidad.getId();
                }

                @Override
                public AsegPortabilidad getRowData(String portabilidadId) {
                    Integer id = Integer.valueOf(portabilidadId);
                    for (AsegPortabilidad portabilidad : portabilidades) {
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
        getPortabilidadServicio().cargaInial(this);
        listar();
    }

    public PortabilidadServicioIface getPortabilidadServicio() {
        return portabilidadServicio;
    }

    public void setPortabilidadServicio(PortabilidadServicioIface portabilidadServicio) {
        this.portabilidadServicio = portabilidadServicio;
    }

    public AsegPortabilidad getObjeto() {
        return objeto;
    }

    public void setObjeto(AsegPortabilidad objeto) {
        this.objeto = objeto;
    }

    public List<AsegPortabilidad> getRegistros() {
        return registros;
    }

    public void setRegistros(List<AsegPortabilidad> registros) {
        this.registros = registros;
    }

    public LazyDataModel<AsegPortabilidad> getLazyPortabilidad() {
        return lazyPortabilidad;
    }

    public void setLazyPortabilidad(LazyDataModel<AsegPortabilidad> lazyPortabilidad) {
        this.lazyPortabilidad = lazyPortabilidad;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public List<Maestro> getListaTiposDocumento() {
        return listaTiposDocumento;
    }

    public void setListaTiposDocumento(List<Maestro> listaTiposDocumento) {
        this.listaTiposDocumento = listaTiposDocumento;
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

    public HashMap<Integer, Maestro> getHashTiposDocumento() {
        return hashTiposDocumento;
    }

    public void setHashTiposDocumento(HashMap<Integer, Maestro> hashTiposDocumento) {
        this.hashTiposDocumento = hashTiposDocumento;
    }

    public LinkedHashMap<Integer, String> getHashEstadoPortabilidad() {
        return hashEstadoPortabilidad;
    }

    public void setHashEstadoPortabilidad(LinkedHashMap<Integer, String> hashEstadoPortabilidad) {
        this.hashEstadoPortabilidad = hashEstadoPortabilidad;
    }

    public LinkedHashMap<Integer, String> getHashEstadoPortabilidadInterno() {
        return hashEstadoPortabilidadInterno;
    }

    public void setHashEstadoPortabilidadInterno(LinkedHashMap<Integer, String> hashEstadoPortabilidadInterno) {
        this.hashEstadoPortabilidadInterno = hashEstadoPortabilidadInterno;
    }

    public LinkedHashMap<Integer, String> getHashOrigenPortabilidad() {
        return hashOrigenPortabilidad;
    }

    public void setHashOrigenPortabilidad(LinkedHashMap<Integer, String> hashOrigenPortabilidad) {
        this.hashOrigenPortabilidad = hashOrigenPortabilidad;
    }

    public LinkedHashMap<Integer, String> getHashTipoPortabilidad() {
        return hashTipoPortabilidad;
    }

    public void setHashTipoPortabilidad(LinkedHashMap<Integer, String> hashTipoPortabilidad) {
        this.hashTipoPortabilidad = hashTipoPortabilidad;
    }

    public List<Maestro> getListaEstadosAfiliacion() {
        return listaEstadosAfiliacion;
    }

    public void setListaEstadosAfiliacion(List<Maestro> listaEstadosAfiliacion) {
        this.listaEstadosAfiliacion = listaEstadosAfiliacion;
    }

    public HashMap<Integer, Maestro> getHashEstadosAfiliacion() {
        return hashEstadosAfiliacion;
    }

    public void setHashEstadosAfiliacion(HashMap<Integer, Maestro> hashEstadosAfiliacion) {
        this.hashEstadosAfiliacion = hashEstadosAfiliacion;
    }

    public HashMap<Integer, Ubicacion> getHashUbicaciones() {
        return hashUbicaciones;
    }

    public void setHashUbicaciones(HashMap<Integer, Ubicacion> hashUbicaciones) {
        this.hashUbicaciones = hashUbicaciones;
    }

    public List<Ubicacion> getListaUbicaciones() {
        return listaUbicaciones;
    }

    public void setListaUbicaciones(List<Ubicacion> listaUbicaciones) {
        this.listaUbicaciones = listaUbicaciones;
    }

    public List<CntPrestadorSede> getListaCntPrestadorSedes() {
        return listaCntPrestadorSedes;
    }

    public void setListaCntPrestadorSedes(List<CntPrestadorSede> listaCntPrestadorSedes) {
        this.listaCntPrestadorSedes = listaCntPrestadorSedes;
    }

    public String getTipoGenero(String id) {
        try {
            return hashTiposGenero.get(Integer.parseInt(id)).getNombre();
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

    public String getTipoPortabilidad(Integer id) {
        try {
            return hashTipoPortabilidad.get(id);
        } catch (Exception e) {
            return "";
        }
    }

    public String getEstadoPortabilidad(Integer id) {
        try {
            return hashEstadoPortabilidad.get(id);
        } catch (Exception e) {
            return "";
        }
    }

    public String getEstadoAfiliacion(int id) {
        try {
            return hashEstadosAfiliacion.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getPortabilidadServicio().Accion(this);
    }

    public void ver(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_VER);
        getPortabilidadServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getPortabilidadServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmAfiliado:panelAfiliado");
        RequestContext.getCurrentInstance().reset("frmAfiliado:panelAfiliado");
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        
        if (objeto.getAsegAfiliado().getId() == null) {
            addError("Debe seleccionar un Afiliado previamente");
        }
        if (objeto.getPeriodoInicial() != null
                && objeto.getPeriodoFinal() != null
                && objeto.getPeriodoInicial().after(objeto.getPeriodoFinal())) {
            addError("El periodo inicial debe ser menor al periodo final");
        }
        if ((objeto.getTelefonoContacto() == null || objeto.getTelefonoContacto().trim().isEmpty())
                && (objeto.getTelefonoContacto2() == null || objeto.getTelefonoContacto2().trim().isEmpty())) {
            addError("Debe diligenciar el teléfono o celular");
        }
        
        //Municiopio debe ser diferente
        if( objeto.getAsegAfiliado() != null && 
            objeto.getAsegAfiliado().getAfiliacionUbicacion() != null &&     
            objeto.getAsegAfiliado().getAfiliacionUbicacion().getId() > 0 && 
            objeto.getUbicacion() != null ){
            if(Objects.equals(objeto.getUbicacion().getId(), objeto.getAsegAfiliado().getAfiliacionUbicacion().getId())){
              addError("El municipio de portabilidad debe ser diferente al municipio de Afiliación");
            }  
        }
        
        calcularTipoPortabilidad();
        
        //periodo debe ser menor o igual a  meses maximos portabilidad.
         if (objeto.getPeriodoFinal() != null
                && objeto.getPeriodoInicial() != null) {
            Calendar fechaInicioCalendar = new GregorianCalendar();
            fechaInicioCalendar.setTime(objeto.getPeriodoInicial());
            Calendar fechaFinCalendar = new GregorianCalendar();
            fechaFinCalendar.setTime(objeto.getPeriodoFinal());

            int diferenciaAnios = fechaFinCalendar.get(Calendar.YEAR) - fechaInicioCalendar.get(Calendar.YEAR);
            int diferenciaMeses = diferenciaAnios * 12 + fechaFinCalendar.get(Calendar.MONTH) - fechaInicioCalendar.get(Calendar.MONTH);
            
            if( PERIODO_MAXIMO_PORTABILIDAD_CREACION < diferenciaMeses  ){
               addError("El período de de portabiliad no debe superar los "+PERIODO_MAXIMO_PORTABILIDAD_CREACION+" meses.");
            }else{
              if(PERIODO_MAXIMO_PORTABILIDAD_CREACION == diferenciaMeses){        
                 Calendar fechaInicialCalendar = Calendar.getInstance();
                 fechaInicialCalendar.setTime(objeto.getPeriodoInicial());
                 Calendar fechaFinalCalendar = Calendar.getInstance();
                 fechaFinalCalendar.setTime(objeto.getPeriodoFinal());
                 int diaFechaInicial = fechaInicialCalendar.get(Calendar.DAY_OF_MONTH);
                 int diaFechaFinal = fechaFinalCalendar.get(Calendar.DAY_OF_MONTH);
                  if(diaFechaFinal > diaFechaInicial){
                     addError("El período de de portabiliad no debe superar los "+PERIODO_MAXIMO_PORTABILIDAD_CREACION+" meses.");
                  }
              }
            } 
        }
                
        if (!super.isError()) {
            super.setAccion(ACCION_GUARDAR);
            getPortabilidadServicio().Accion(this);
            if (!super.isError()) {
                RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
            }
        }
        procesoFinal();
    }

    public void editar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_EDITAR);
        getPortabilidadServicio().Accion(this);
        cargarSedes();
        for (CntPrestadorSede sedeIps : listaCntPrestadorSedes) {
            if (getObjeto().getCntPrestadorSede().getId().intValue() == sedeIps.getId().intValue()) {
                getObjeto().setCntPrestadorSede(sedeIps);
                break;
            }
        }
        getObjeto().setEstadoInicialPortab(getObjeto().getEstadoPortabilidad());
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        
        if (getObjeto().getEstadoPortabilidad() == AsegPortabilidad.ESTADO_CANCELADA_USUARIO
                && objeto.getFechaSolicitudCancelacion().after(new Date())) {
            addError("La Fecha de Solicitud de Cancelación no puede ser superior a la fecha actual");
        }  
        
        if (AsegPortabilidad.ESTADO_PRORROGA == getObjeto().getEstadoPortabilidad()) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String fechaActual = sdf.format(objeto.getFechaSolicitudProrroga());
            validarTiempoProrroga();
            if (!super.isError()) {
                int numeroProrroga = objeto.getNumeroProrroga() == null
                        || objeto.getNumeroProrroga() == 0 ? 1
                        : objeto.getNumeroProrroga() + 1;

                if (objeto.getFechaSolicitudProrrogaAnterior() != null) {
                    String fechaAnterior = sdf.format(objeto.getFechaSolicitudProrrogaAnterior());
                    if (fechaAnterior.equals(fechaActual) && Objects.equals(objeto.getMesesProrroga(), objeto.getMesesProrrogaAnterior())) {
                        numeroProrroga = objeto.getNumeroProrroga();
                    }
                }
                objeto.setNumeroProrroga(numeroProrroga);
                objeto.setFechaSolicitudProrroga(new Date());
                
                if(objeto.getObservacionProrroga() != null ){
                   StringBuilder observacionBuilder = new StringBuilder();
                   observacionBuilder.append("Observación prórroga ");
                   observacionBuilder.append(fechaActual);
                   observacionBuilder.append("  : { ");
                   observacionBuilder.append(objeto.getObservacionProrroga());
                   observacionBuilder.append(" }, ");
                   observacionBuilder.append(objeto.getObservacionAseguramiento());
                   objeto.setObservacionProrroga(observacionBuilder.toString());
                }   
            }
        }

        
        if (!super.isError()) {
            super.setAccion(ACCION_MODIFICAR);
            getPortabilidadServicio().Accion(this);
            if (!super.isError()) {
                RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
            }
        }

        procesoFinal();
    }

    public void borrar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_BORRAR);
        getPortabilidadServicio().Accion(this);
        procesoFinal();
    }

    public void generarCertificado(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_ADICIONAL_1);
        getPortabilidadServicio().Accion(this);
        procesoFinal();
    }

    public void consultarAfiliado() {
        try {
            getObjeto().setAsegAfiliado(
                    getPortabilidadServicio().consultarAfiliado(getObjeto().getAsegAfiliado().getMaeTipoDocumento(), getObjeto().getAsegAfiliado().getNumeroDocumento())
            );
        } catch (Exception ex) {
            getObjeto().setAsegAfiliado(new AsegAfiliado());
            addError(ex.getMessage());
        }
        RequestContext.getCurrentInstance().update("frmAfiliado:panelAfiliado");
        generarMensajes();
    }

    public void crearDireccion() {
        direccion = new Direccion();
        RequestContext.getCurrentInstance().update("frmDireccion");
        RequestContext.getCurrentInstance().execute("PF('dialogoDireccion').show()");
    }

    public void retornarDireccion() {
        if (this.getDireccion().getVia().equalsIgnoreCase("SD")) {
            if (getDireccion().getDescripcion().trim().isEmpty()) {
                addError("Descripción: Este campo es obligatorio.");
                generarMensajes();
                return;
            }
        }
        this.objeto.setDireccion(direccion.getDireccion());
        RequestContext.getCurrentInstance().update("frmCrear:txtDireccion");
        RequestContext.getCurrentInstance().execute("PF('dialogoDireccion').hide()");
    }

    /**
     * Método para calcular el TIPO DE PORTABILIDAD a partir de rango de fechas
     */
    public void calcularTipoPortabilidad() {
        try {
            if (objeto.getPeriodoInicial() != null
                    && objeto.getPeriodoFinal() != null) {
                LocalDate periodoInicio = objeto.getPeriodoInicial().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                LocalDate periodoFinal = objeto.getPeriodoFinal().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                Long diasDuracion = Duration.between(periodoInicio.atStartOfDay(), periodoFinal.atStartOfDay()).toDays();

                if (diasDuracion >= 0 && diasDuracion <= 30) {
                    getObjeto().setTipoPortabilidad(AsegPortabilidad.TIPO_OCASIONAL);
                } else if (diasDuracion > 30 && diasDuracion <= 365) {
                    getObjeto().setTipoPortabilidad(AsegPortabilidad.TIPO_TEMPORTAL);
                } else if (diasDuracion > 365) {
                    getObjeto().setTipoPortabilidad(AsegPortabilidad.TIPO_PERMANENTE);
                }
            }
        } catch (Exception e) {
            this.addError("Error en calcularTipoPortabilidad " + e.getMessage());
        }
    }
    
    public boolean habilitarBotonParaProrroga( AsegPortabilidad objeto ){
        boolean habilitarBoton = false;
        try {
            if (AsegPortabilidad.ESTADO_FINALIZADA == objeto.getEstadoPortabilidad()
                    || AsegPortabilidad.ESTADO_PRORROGA == objeto.getEstadoPortabilidad()) {
                Date fechaActual = new Date();
                Date fechFinalizacion = objeto.getPeriodoFinal();
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(fechFinalizacion);

                if (AsegPortabilidad.ESTADO_PRORROGA == objeto.getEstadoPortabilidad()) {
                    habilitarBoton = true;
//                    calendar.add(Calendar.HOUR_OF_DAY, 23);
//                    calendar.add(Calendar.MINUTE, 59);
//                    fechFinalizacion = calendar.getTime();
//                    if (fechFinalizacion.after(fechaActual)) {
//                        long diferencia = fechFinalizacion.getTime() - fechaActual.getTime();
//                        long diasVencerProrroga = diferencia / 1000 / 60 / 60 / 24;
//                        if (diasVencerProrroga >= 0 && LIMITE_HABILITACION_ESTADO_PRORROGA >= diasVencerProrroga) {
//                            habilitarBoton = true;
//                        }
//                    }
                }

                if (AsegPortabilidad.ESTADO_FINALIZADA == objeto.getEstadoPortabilidad()) {
                    fechFinalizacion = calendar.getTime();
                    if (fechaActual.after(fechFinalizacion)) {
                        long diff = fechaActual.getTime() - fechFinalizacion.getTime();
                        long diasVencerProrroga = diff / 1000 / 60 / 60 / 24;
                        if ( diasVencerProrroga >= 0 &&  LIMITE_HABILITACION_ESTADO_TERMINADO >= diasVencerProrroga) {
                            habilitarBoton = true;
                        }
                    } else {
                        habilitarBoton = true;
                    }
                }
            }
        } catch (Exception e) {
            this.addError("Error en habilitarBotonParaProrroga " + e.getMessage());
        }
       return habilitarBoton;
    }
    
    public void validarTiempoProrroga(){
        try{
            if (getObjeto().getMesesProrroga() > 0) {
                SimpleDateFormat format1 = new SimpleDateFormat("dd-MM-yyyy");
                Calendar fechaTentativaPeriodoFinalCalendar = new GregorianCalendar();
                fechaTentativaPeriodoFinalCalendar.setTime(objeto.getPeriodoFinal());
                fechaTentativaPeriodoFinalCalendar.add(Calendar.MONTH, (int) getObjeto().getMesesProrroga());
           
                Calendar fechaMaximaPortabilidadCalendar = new GregorianCalendar();
                fechaMaximaPortabilidadCalendar.setTime(objeto.getPeriodoInicial());
                fechaMaximaPortabilidadCalendar.add(Calendar.MONTH, PERIODO_MAXIMO_PORTABILIDAD_PRORROGA);
                fechaMaximaPortabilidadCalendar.add(Calendar.HOUR_OF_DAY, 23);
                fechaMaximaPortabilidadCalendar.add(Calendar.MINUTE, 59);
                String fechaMaxima = format1.format(fechaMaximaPortabilidadCalendar.getTime());

                Calendar fechaPeriodoFinalCalendar = new GregorianCalendar();
                fechaPeriodoFinalCalendar.setTime(objeto.getPeriodoFinal());
                fechaPeriodoFinalCalendar.add(Calendar.HOUR_OF_DAY, 23);
                fechaPeriodoFinalCalendar.add(Calendar.MINUTE, 59);
                objeto.setPeriodoFinal(fechaPeriodoFinalCalendar.getTime());

                Calendar fechaPeriodoInicialCalendar = new GregorianCalendar();
                fechaPeriodoInicialCalendar.setTime(objeto.getPeriodoInicial());
                objeto.setPeriodoInicial(fechaPeriodoInicialCalendar.getTime());
                      
                if (fechaTentativaPeriodoFinalCalendar.after(fechaMaximaPortabilidadCalendar)) {
                    addError("Los meses de prórrogan agregados a fecha actual superan la fecha máxima de " + fechaMaxima + ", hasta la cual es posible prórrogar.");
                } else {
                    if (fechaTentativaPeriodoFinalCalendar.after(fechaPeriodoFinalCalendar)) {
                        this.getObjeto().setPeriodoFinal(fechaTentativaPeriodoFinalCalendar.getTime());
                        calcularTipoPortabilidad();
                    }
                }
            }
        } catch (Exception e) {
            this.addError("Error en validarTiempoProrroga " + e.getMessage());
        }
     
    } 

    /**
     * Método que retorna el nombre del maestro ORIGEN DE PORTABILIDAD a partir
     * del ID
     *
     * @param id
     * @return
     */
    public String getOrigenPortabilidad(Integer id) {
        try {
            return hashOrigenPortabilidad.get(id);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Método quye carga lista de sedes a partir de una ubicación (Código
     * ubicación)
     */
    public void cargarSedes() {
        this.setListaCntPrestadorSedes(new ArrayList());
        if (objeto.getUbicacion() != null) {          
            if (hashUbicaciones.get(objeto.getUbicacion().getId()) != null) {
                objeto.setUbicacion(hashUbicaciones.get(objeto.getUbicacion().getId()));
            } else {
                for (Ubicacion ubi : listaUbicaciones) {
                    if (objeto.getUbicacion().getId().intValue() == ubi.getId().intValue()) {
                        objeto.setUbicacion(ubi);
                        break;
                    }
                }
            }
         
            try {
                this.setListaCntPrestadorSedes(getPortabilidadServicio().listarSedesPorMunicipio(objeto.getUbicacion().getUbicacionPadre().getPrefijo() + objeto.getUbicacion().getPrefijo()));
            } catch (Exception ex) {
                addError(ex.getMessage());
            }
        }
    }

    public void cargarEstadoCancelar() {
        getObjeto().setFechaSolicitudCancelacion(null);
        getObjeto().setFechaCancelacion(null);
        getObjeto().setObservacionCancelacion(null);
        RequestContext.getCurrentInstance().update("frmCrear");
        RequestContext.getCurrentInstance().update("frmEditar");
    }
    
    /**
     * Valida si el estado de portabilidad es cancelado por usuario
     *
     * @return
     */
    public boolean isCancelacion() {
        return (getObjeto().getEstadoPortabilidad() == AsegPortabilidad.ESTADO_CANCELADA_USUARIO);
    }
    
    public boolean isProrroga() {
        return (getObjeto().getEstadoPortabilidad() == AsegPortabilidad.ESTADO_PRORROGA);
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
                RequestContext.getCurrentInstance().update("frmPortabilidad");
                break;
            case Url.ACCION_LISTAR:
                crearLog(getObjeto().toString());
                break;
        }
        generarMensajes();
    }

    public ReportePortabilidad getReporte() {
        return reporte;
    }

    public void setReporte(ReportePortabilidad reporte) {
        this.reporte = reporte;
    }

    public List<ReportePortabilidad> getListaReportesPortabilidad() {
        return listaReportesPortabilidad;
    }

    public void setListaReportesPortabilidad(List<ReportePortabilidad> listaReportesPortabilidad) {
        this.listaReportesPortabilidad = listaReportesPortabilidad;
    }

    public StreamedContent generarReporte(String id) {
        StreamedContent streamedContent2 = null;
        try {
            getReporte().setId(id);
            super.setAccion(ACCION_ADICIONAL_3);
            getPortabilidadServicio().Accion(this);
            getReporte().setStrUsuarioImprime(getConexion().getUsuario().getNombre());
            if(getReporte().getId() != null){
                listaReportesPortabilidad = new ArrayList();
                listaReportesPortabilidad.add(getReporte());
                //Estrucutra de JasperReport
                InputStream is = getClass().getResourceAsStream("/reportes/certificado_portabilidad.jasper");
                JRBeanCollectionDataSource beanColDataSource = new JRBeanCollectionDataSource(listaReportesPortabilidad);
                Map parameters = new HashMap();
                parameters.put(JRParameter.REPORT_LOCALE, new Locale("es", "CO"));
                byte[] bytes = JasperRunManager.runReportToPdf(is, parameters, beanColDataSource);
                InputStream stream = new ByteArrayInputStream(bytes);
                stream.mark(0); //remember to this position!
                streamedContent2 = new DefaultStreamedContent(stream, "application/pdf", "Reporte.pdf");
            }else{
                this.addError("Error no hay datos para generar el formulario");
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

    /**
     * Método para la auto-completación de la ubicación a partir de un texto
     * ingresado
     *
     * @param query
     * @return
     */
    public List<Ubicacion> completarUbicacion(String query) {
        List<Ubicacion> ubicacionesFiltradas = new ArrayList<>();
        for (Ubicacion ubicacion : this.getListaUbicaciones()) {
            if (ubicacion.getNombre().toLowerCase().contains(query.toLowerCase())) {
                ubicacionesFiltradas.add(ubicacion);
            }
        }
        if (ubicacionesFiltradas.size() == 1) {
            getObjeto().setUbicacion(ubicacionesFiltradas.get(0));
        }
        return ubicacionesFiltradas;
    }

    /**
     * Metodo que retona el nombre completo mde la ubicacion a partir de un ID
     *
     * @param id
     * @return
     */
    public String getUbicacionRecursiva(int id) {
        String ubicacionStr = "";
        Ubicacion municipio = null;
        if (getHashUbicaciones() != null) {
            municipio = getHashUbicaciones().get(id);
        }
        if (municipio != null && municipio.getUbicacionPadre() != null) {
            Ubicacion departamento = municipio.getUbicacionPadre();
//            if (departamento.getUbicacionPadre() != null) {
//                Ubicacion pais = departamento.getUbicacionPadre();
//                ubicacionStr = pais.getNombre();
//            }
            ubicacionStr = departamento.getNombre();
//            ubicacionStr = departamento.getNombre() + " - " + ubicacionStr;
            ubicacionStr = municipio.getNombre() + " - " + ubicacionStr;
        }
        return ubicacionStr;
    }

}
