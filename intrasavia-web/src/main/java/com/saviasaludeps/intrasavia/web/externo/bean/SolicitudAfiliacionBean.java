/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.externo.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.externo.AfiliadoActualizacion;
import com.saviasaludeps.intrasavia.dominio.externo.SolicitudAfiliacion;
import com.saviasaludeps.intrasavia.web.externo.servicio.SolicitudAfiliacionServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.io.FilenameUtils;
import org.primefaces.context.RequestContext;
import org.primefaces.event.FileUploadEvent;

/**
 *
 * @author admin
 */
@ManagedBean
@ViewScoped
public class SolicitudAfiliacionBean extends Url {

    private SolicitudAfiliacion objeto;
    private SolicitudAfiliacionServicioIface solicitudAfiliacionServicio;

    private List<Maestro> listaTiposDocumento;
    private HashMap<Integer, Maestro> hashTiposDocumento;

    public final static char ACCION_BUSCAR_AFILLIADO_SERVICE = '0';
    public final static char ACCION_GUARDAR_AFILIADO_SERVICE = 'P';
    
    public final static int IDENTIFICADOR_DEPARTMENTO_POR_DEFECTO = 2;

    private final static Map<String, String> listaZonas;
    
    private String ipTerminalCrea;
    private String userCrea = "ActualizacionWeb";

    private boolean habilitarSeccionResultados;
    
    private List<Ubicacion> ubicaciones;
    private HashMap<Integer, Ubicacion> ubicacionesRecursiva;
    
    private boolean estaHabilitadoCampo = false;

  

    static {
        listaZonas = AfiliadoActualizacion.getTipoZonas();
    }

    public SolicitudAfiliacionBean() {
        this.objeto = new SolicitudAfiliacion();
        this.objeto.setDepartamentoResidencia( String.valueOf(IDENTIFICADOR_DEPARTMENTO_POR_DEFECTO) );
    }
    
    @PostConstruct
    public void postConstruct() {
        getSolicitudAfiliacionServicio().cargaInicial(this);
        if (super.isError()) {
          RequestContext.getCurrentInstance().update("frmSolicitudAfiliado");
          RequestContext.getCurrentInstance().update("frmBusquedaAfiliado");
        }
        procesoFinal();
    }

    public SolicitudAfiliacion getObjeto() {
        return objeto;
    }

    public void setObjeto(SolicitudAfiliacion objeto) {
        this.objeto = objeto;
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

    public Map<String, String> getListaZonas() {
        return listaZonas;
    }

    public boolean isHabilitarSeccionResultados() {
        return habilitarSeccionResultados;
    }

    public void setHabilitarSeccionResultados(boolean habilitarSeccionResultados) {
        this.habilitarSeccionResultados = habilitarSeccionResultados;
    }
    
     public String getIpTerminalCrea() {
        return ipTerminalCrea;
    }

    public void setIpTerminalCrea(String ipTerminalCrea) {
        this.ipTerminalCrea = ipTerminalCrea;
    }

    public String getUserCrea() {
        return userCrea;
    }

    public void setUserCrea(String userCrea) {
        this.userCrea = userCrea;
    }
    
    public List<Ubicacion> getUbicaciones() {
        return ubicaciones;
    }

    public void setUbicaciones(List<Ubicacion> ubicaciones) {
        this.ubicaciones = ubicaciones;
    }

    public boolean isEstaHabilitadoCampo() {
        return estaHabilitadoCampo;
    }

    public void setEstaHabilitadoCampo(boolean estaHabilitadoCampo) {
        this.estaHabilitadoCampo = estaHabilitadoCampo;
    }

    public SolicitudAfiliacionServicioIface getSolicitudAfiliacionServicio() {
        return solicitudAfiliacionServicio;
    }

    public void setSolicitudAfiliacionServicio(SolicitudAfiliacionServicioIface solicitudAfiliacionServicio) {
        this.solicitudAfiliacionServicio = solicitudAfiliacionServicio;
    }
    
    
    
    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case ACCION_BUSCAR_AFILLIADO_SERVICE:
                    RequestContext.getCurrentInstance().update("frmSolicitudAfiliado");
                    RequestContext.getCurrentInstance().update("frmBusquedaAfiliado");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }
        }
        generarMensajes();
    }

    public void buscarAfiliadoServicio() {
        super.setAccion(ACCION_BUSCAR_AFILLIADO_SERVICE);
        getSolicitudAfiliacionServicio().Accion(this);
        limpiarFormularioDatosInsertar();
        RequestContext.getCurrentInstance().update("frmSolicitudAfiliado");
        RequestContext.getCurrentInstance().update("frmBusquedaAfiliado");
        procesoFinal();
    }
    
    public void guardarAfiliado() {
        
        if(!validarExpedicionSiTipoDocCedula()){
            this.addError("El documento tipo cédula debe tener Fecha Expedición Cédula.");
            generarMensajes();
            return;
        }
        
        if (!validarReglaViaDiferenteSinDireccion()) {
            this.addError("Para este tipo de via ingrese los campos (Nro y Placa).");
            generarMensajes();
            return;
        }
             
        if (!validarLongitudDireccion()) {
            this.addError("El tipo de vía o dirección del afiliado es obligatoria.");
            generarMensajes();
            return;
        }
        
        if (!validarExistenciaUnTelefono()) {
            this.addError("Ingrese el Teléfono o Celular");
            generarMensajes();
            return;
         }
        
        
        if (!validarNotificacionSMS()) {
            this.addError("La notificacion SMS requiere Celular");
            generarMensajes();
            return;
        }
        
        if (!validarNotificacionCorreo()) {
            this.addError("La notificacion Correo require Correo Electronico");
            generarMensajes();
            return;
         }
               
        super.setAccion(ACCION_GUARDAR_AFILIADO_SERVICE);
        this.setIpTerminalCrea( obtenerIpPeticion() );
        getSolicitudAfiliacionServicio().Accion(this);
        limpiarFormulario();
        procesoFinal();
    }

    public String getTipoDocumento(int id) {
        try {
            return hashTiposDocumento.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public void limpiarFormularioBusqueda() {
        this.getObjeto().setNumeroDocumento("");
        this.getObjeto().setTipoDocumento("");
        this.getObjeto().setFechaNacimiento(null);
        this.setHabilitarSeccionResultados(false);
        RequestContext.getCurrentInstance().update("frmSolicitudAfiliado");
        RequestContext.getCurrentInstance().reset("frmSolicitudAfiliado");
        RequestContext.getCurrentInstance().update("frmBusquedaAfiliado");
        RequestContext.getCurrentInstance().reset("frmBusquedaAfiliado");
    }

    public void limpiarFormulario() {
        this.getObjeto().setNumeroDocumento("");
        this.getObjeto().setTipoDocumento("");
        this.getObjeto().setFechaNacimiento(null);
        limpiarDatosEncontrados();
        limpiarFormularioDatosInsertar();
        this.setHabilitarSeccionResultados(false);
        RequestContext.getCurrentInstance().update("frmSolicitudAfiliado");
        RequestContext.getCurrentInstance().reset("frmSolicitudAfiliado");
        RequestContext.getCurrentInstance().update("frmBusquedaAfiliado");
        RequestContext.getCurrentInstance().reset("frmBusquedaAfiliado");
    }
    
    public void limpiarDatosEncontrados(){
        this.getObjeto().setPrimerNombre("");
        this.getObjeto().setPrimerApellido("");
        this.getObjeto().setSegundoNombre("");
        this.getObjeto().setMunicipioAfiliacion("");
        this.getObjeto().setEstadoAfiliacion(""); 
    }
    public void limpiarFormularioDatosInsertar(){
        this.getObjeto().setDireccionVia("");
        this.getObjeto().setDireccionNro("");
        this.getObjeto().setDireccionOrd1("");
        this.getObjeto().setDireccionOrientacion("");
        this.getObjeto().setDireccionPlaca1("");
        this.getObjeto().setDireccionOrd2("");
        this.getObjeto().setDireccionPlaca2("");
        this.getObjeto().setDireccionDescripcion("");
        this.getObjeto().setCodigoZona("");
        this.getObjeto().setTelefono("");
        this.getObjeto().setCelular("");
        this.getObjeto().setEmail("");
        this.getObjeto().setObservacion("");   
        this.getObjeto().setFechaExpedicionDocumento(null);
        this.getObjeto().getCiudadResidencia().setId(0);
    }
 
    private String obtenerIpPeticion() {
        HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        String ipAddress = request.getHeader("X-FORWARDED-FOR");
        if (ipAddress == null) {
            ipAddress = request.getRemoteAddr();
        }
        return ipAddress;
    }
    
    private boolean validarExpedicionSiTipoDocCedula(){
       boolean esValido = true;
       if( this.getObjeto().getTipoDocumento().equals("CC")){
           return this.getObjeto().getFechaExpedicionDocumento() != null ;
       }
       return esValido;
    }
    
    private boolean validarReglaViaDiferenteSinDireccion(){
       boolean esValido = true;
       if( !this.getObjeto().getDireccionVia().equals("SD") &&  
           !this.getObjeto().getDireccionVia().equals("")){
           return !"".equals(this.getObjeto().getDireccionNro()) && 
                  !"".equals(this.getObjeto().getDireccionPlaca1());
       }
       return esValido;
    }
    
    private boolean validarLongitudDireccion(){
       boolean esValido = true;
       if( this.getObjeto().getDireccionVia().trim().length() <= 0){
           esValido = false;
       }
       return esValido;
    }
    
    private boolean validarExistenciaUnTelefono(){
       boolean esValido = true;
       
       if( (this.getObjeto().getTelefono() == null || this.getObjeto().getTelefono() == "") && 
           this.getObjeto().getCelular() == null   || this.getObjeto().getCelular()  == ""){
           esValido = false;
       }
       return esValido;
    }
    
    private boolean validarNotificacionSMS(){
       boolean esValido = true;
       if(this.getObjeto().isEsSmsNotificacion()){
            esValido = !this.getObjeto().getCelular().isEmpty();
       }
      
       return esValido;
    }
    
     private boolean validarNotificacionCorreo(){
       boolean esValido = true;
       if(this.getObjeto().isEsCorreoNotificacion()){
            esValido = !this.getObjeto().getEmail().isEmpty();
       }
      
       return esValido;
    }
    
    public HashMap<Integer, Ubicacion> getUbicacionesRecursiva() {
        return ubicacionesRecursiva;
    }

    public void setUbicacionesRecursiva(HashMap<Integer, Ubicacion> ubicacionesRecursiva) {
        this.ubicacionesRecursiva = ubicacionesRecursiva;
    }

    public void cambiarExigenciaDatosSegunVia(){
        String tipoVia = this.getObjeto().getDireccionVia();
        if (!"".equals(tipoVia)) {
            if (tipoVia.equalsIgnoreCase("SD")) {
                cambiarEstadoCamposSinDireccion(true);
            }else{
                cambiarEstadoCamposSinDireccion(false);
            }

        } else {
            cambiarEstadoCamposSinDireccion(false);
        }
        RequestContext.getCurrentInstance().update("frmSolicitudAfiliado:contentPanelDireccion");
        RequestContext.getCurrentInstance().reset("frmSolicitudAfiliado:contentPanelDireccion");
    }
    
    private void cambiarEstadoCamposSinDireccion(boolean tipoHabilitacion){
        setEstaHabilitadoCampo(tipoHabilitacion);
    }
    
    
    public String getUbicacionRecursiva(int id) {
        String ubicacionStr = "";
        Ubicacion _municipio = ubicacionesRecursiva.get(id);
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
    
    public List<Ubicacion> completarUbicacion(String query) {
        List<Ubicacion> ubicacionesFiltradas = new ArrayList<>();
        for (Ubicacion ubicacion : this.getUbicaciones()) {
            if (ubicacion.getNombre().toLowerCase().contains(query.toLowerCase())) {
                ubicacionesFiltradas.add(ubicacion);
            }
        }
        if (ubicacionesFiltradas.size() == 1) {
            getObjeto().setCiudadResidencia(ubicacionesFiltradas.get(0));
        }
        return ubicacionesFiltradas;
    }
    
    
    public void handleFileUploadDocumento(FileUploadEvent event) throws IOException {
        try {

            String file = FilenameUtils.getName(event.getFile().getFileName());
            int i = file.lastIndexOf(".");
            String ext = file.substring(i, file.length());
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
            String nombre = "documento_";
            String filename = nombre + sdf.format(new Date()) + "_" + (1) + ext;
            InputStream input = event.getFile().getInputstream();

        } catch (IOException e) {
            this.addError("Error al cargar archivo adjunto caso : " + e.getMessage());
            generarMensajes();
        }
    }
    
     public void handleFileUploadDocumentoCertificador(FileUploadEvent event) throws IOException {
        try {

            String file = FilenameUtils.getName(event.getFile().getFileName());
            int i = file.lastIndexOf(".");
            String ext = file.substring(i, file.length());
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
            String nombre = "documento_";
            String filename = nombre + sdf.format(new Date()) + "_" + (1) + ext;
            InputStream input = event.getFile().getInputstream();

        } catch (IOException e) {
            this.addError("Error al cargar archivo adjunto caso : " + e.getMessage());
            generarMensajes();
        }
    }

}
