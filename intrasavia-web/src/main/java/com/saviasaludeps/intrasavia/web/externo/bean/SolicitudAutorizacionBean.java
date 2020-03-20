/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.externo.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsAfiliado;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsSolicitud;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsZona;
import com.saviasaludeps.intrasavia.web.contrato.bean.ContratoBean;
import com.saviasaludeps.intrasavia.web.externo.servicio.SolicitudAutorizacionServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import org.primefaces.context.RequestContext;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.UploadedFile;

/**
 *
 * @author Jaime Andres Olarte
 */
@ManagedBean
@ViewScoped
public class SolicitudAutorizacionBean extends Url {

    private GsSolicitud objeto;
    private SolicitudAutorizacionServicioIface solicitudAutorizacionServicio;

    private List<Maestro> listaTiposDocumento;
    private HashMap<Integer, Maestro> hashTiposDocumento;

    public final static char ACCION_BUSCAR_AFILLIADO_SERVICE = '0';
    public final static char ACCION_GUARDAR_AFILIADO_SERVICE = 'P';

    public final static int IDENTIFICADOR_DEPARTMENTO_POR_DEFECTO = 2;
    
    private final static int IDENTIFICADOR_SOLICITUD_AUTORIZACION = 5;

//    private final static Map<String, String> listaZonas;

    private String ipTerminalCrea;
    private String userCrea = "ActualizacionWeb";

    private boolean habilitarSeccionResultados;

    private List<Ubicacion> ubicaciones;
    private HashMap<Integer, Ubicacion> ubicacionesRecursiva;

    private boolean estaHabilitadoCampo = false;

    private UploadedFile archivoDocumento;
    private UploadedFile archivoHistoriaClini;
    private UploadedFile archivoFormula;

//    static {
//        listaZonas = SolicitudAutorizacion.getTipoZonas();
//    }

    public SolicitudAutorizacionBean() {
        this.objeto = new GsSolicitud();
        this.objeto.setGsAfiliado(new GsAfiliado());
//        this.objeto.setDepartamentoResidencia( String.valueOf(IDENTIFICADOR_DEPARTMENTO_POR_DEFECTO) );
    }

    @PostConstruct
    public void postConstruct() {
        getSolicitudAutorizacionServicio().cargaInicial(this);
        if (super.isError()) {
            RequestContext.getCurrentInstance().update("frmSolicitudAutorizacion");
            RequestContext.getCurrentInstance().update("frmBusquedaAfiliado");
        }
        procesoFinal();
    }

    public GsSolicitud getObjeto() {
        return objeto;
    }

    public void setObjeto(GsSolicitud objeto) {
        this.objeto = objeto;
    }

    public SolicitudAutorizacionServicioIface getSolicitudAutorizacionServicio() {
        return solicitudAutorizacionServicio;
    }

    public void setSolicitudAutorizacionServicio(SolicitudAutorizacionServicioIface solicitudAutorizacionServicio) {
        this.solicitudAutorizacionServicio = solicitudAutorizacionServicio;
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

//    public Map<String, String> getListaZonas() {
//        return listaZonas;
//    }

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

    public UploadedFile getArchivoDocumento() {
        return archivoDocumento;
    }

    public void setArchivoDocumento(UploadedFile archivoDocumento) {
        this.archivoDocumento = archivoDocumento;
    }

    public UploadedFile getArchivoHistoriaClini() {
        return archivoHistoriaClini;
    }

    public void setArchivoHistoriaClini(UploadedFile archivoHistoriaClini) {
        this.archivoHistoriaClini = archivoHistoriaClini;
    }

    public UploadedFile getArchivoFormula() {
        return archivoFormula;
    }

    public void setArchivoFormula(UploadedFile archivoFormula) {
        this.archivoFormula = archivoFormula;
    }

    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case ACCION_BUSCAR_AFILLIADO_SERVICE:
                    RequestContext.getCurrentInstance().update("frmSolicitudAutorizacion");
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
        getSolicitudAutorizacionServicio().Accion(this);
        limpiarFormularioDatosInsertar();
        RequestContext.getCurrentInstance().update("frmSolicitudAutorizacion");
        RequestContext.getCurrentInstance().update("frmBusquedaAfiliado");
        procesoFinal();
    }

    public void guardarAfiliado() {

//        if(!validarExpedicionSiTipoDocCedula()){
//            this.addError("El documento tipo cédula debe tener Fecha Expedición Cédula.");
//            generarMensajes();
//            return;
//        }
//        if (!validarReglaViaDiferenteSinDireccion()) {
//            this.addError("Para este tipo de via ingrese los campos (Nro y Placa).");
//            generarMensajes();
//            return;
//        }
//             
//        if (!validarLongitudDireccion()) {
//            this.addError("El tipo de vía o dirección del afiliado es obligatoria.");
//            generarMensajes();
//            return;
//        }
        if (!validarExistenciaUnTelefono()) {
            this.addError("Ingrese el número de teléfono");
            generarMensajes();
            return;
        }
        
        if (!validarRecibirNotificacionesCelular()) {
            this.addError("Ingrese el número de celular");
            generarMensajes();
            return;
        }
        
        if (!validarRecibirNotificacionesCorreo()) {
            this.addError("Ingrese el correo electronico");
            generarMensajes();
            return;
        }
        
        if (!validarDocumento()) {
            this.addError("Adjunte el documento de identidad");
            generarMensajes();
            return;
        }
        
        if (!validarHistoriaClinica()) {
            this.addError("Adjunte la historia clinica");
            generarMensajes();
            return;
        }
        
        if (!validarFormulaMedica()) {
            this.addError("Adjunte la fórmula médica");
            generarMensajes();
            return;
        }
        

        super.setAccion(ACCION_GUARDAR);
        this.setIpTerminalCrea(obtenerIpPeticion());
        getSolicitudAutorizacionServicio().Accion(this);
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
        this.getObjeto().getGsAfiliado().setDocumentoNumero("");
        this.getObjeto().getGsAfiliado().setDocumentoTipo("");
        this.getObjeto().getGsAfiliado().setFechaNacimiento(null);
        this.setHabilitarSeccionResultados(false);
        RequestContext.getCurrentInstance().update("frmSolicitudAutorizacion");
        RequestContext.getCurrentInstance().reset("frmSolicitudAutorizacion");
        RequestContext.getCurrentInstance().update("frmBusquedaAfiliado");
        RequestContext.getCurrentInstance().reset("frmBusquedaAfiliado");
    }

    public void limpiarFormulario() {
        this.getObjeto().getGsAfiliado().setDocumentoNumero("");
        this.getObjeto().getGsAfiliado().setDocumentoTipo("");
        this.getObjeto().getGsAfiliado().setFechaNacimiento(null);
        limpiarDatosEncontrados();
        limpiarFormularioDatosInsertar();
        this.setHabilitarSeccionResultados(false);
        RequestContext.getCurrentInstance().update("frmSolicitudAutorizacion");
        RequestContext.getCurrentInstance().reset("frmSolicitudAutorizacion");
        RequestContext.getCurrentInstance().update("frmBusquedaAfiliado");
        RequestContext.getCurrentInstance().reset("frmBusquedaAfiliado");
    }

    public void limpiarDatosEncontrados() {
        this.getObjeto().getGsAfiliado().setPrimerNombre("");
        this.getObjeto().getGsAfiliado().setPrimerApellido("");
        this.getObjeto().getGsAfiliado().setSegundoNombre("");
    }

    public void limpiarFormularioDatosInsertar() {
        this.getObjeto().setContactoTelefono("");
        this.getObjeto().setContactoCelular("");
        this.getObjeto().setContactoCorreoElectronico("");
        this.getObjeto().setAdjuntoDocumento(null);
        this.getObjeto().setAdjuntoHistoriaClinica(null);
        this.getObjeto().setNombre("");
        this.getObjeto().setDescripcion("");
        this.getObjeto().setObservacion("");
        this.getObjeto().setEstado(IDENTIFICADOR_SOLICITUD_AUTORIZACION);
        this.getObjeto().setNotificacion(0);
        this.getObjeto().setContactoTelefono("");
        this.getObjeto().setContactoCelular("");
        this.getObjeto().setContactoCorreoElectronico("");
        this.getObjeto().setRespuestaReferencia("");
        this.getObjeto().setFechaHoraCrea(null);
        this.getObjeto().setFechaHoraAtiende(null);
        this.getObjeto().setUsuarioAtiende("");
        this.getObjeto().setFechaHoraFinaliza(null);
        this.getObjeto().setUsuarioFinaliza("");
        this.getObjeto().setGsZona(new GsZona());
        this.getObjeto().setGsAfiliado(new GsAfiliado());
        this.getObjeto().setUsuario(new Usuario());
        this.getObjeto().setTramiteInterno(false);
        this.getObjeto().setAdjuntoDocumento(null);
        this.getObjeto().setAdjuntoHistoriaClinica(null);
        this.getObjeto().setAdjuntoFormula(null);
        this.getObjeto().setEnviarMensaje(false);
        this.getObjeto().setEnviarCorreo(false);
        
    }

    private String obtenerIpPeticion() {
        HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        String ipAddress = request.getHeader("X-FORWARDED-FOR");
        if (ipAddress == null) {
            ipAddress = request.getRemoteAddr();
        }
        return ipAddress;
    }

//    private boolean validarExpedicionSiTipoDocCedula() {
//        boolean esValido = true;
//        if (this.getObjeto().getGsAfiliado().getDocumentoTipo().equals("CC")) {
//            return this.getObjeto().getGsAfiliado().getDocumentoFechaExpedicion() != null;
//        }
//        return esValido;
//    }

//    private boolean validarReglaViaDiferenteSinDireccion(){
//       boolean esValido = true;
//       if( !this.getObjeto().getDireccionVia().equals("SD") &&  
//           !this.getObjeto().getDireccionVia().equals("")){
//           return !"".equals(this.getObjeto().getDireccionNro()) && 
//                  !"".equals(this.getObjeto().getDireccionPlaca1());
//       }
//       return esValido;
//    }
//    private boolean validarLongitudDireccion(){
//       boolean esValido = true;
//       if( this.getObjeto().getDireccionVia().trim().length() <= 0){
//           esValido = false;
//       }
//       return esValido;
//    }
    private boolean validarExistenciaUnTelefono() {
        boolean esValido = true;

        if ((this.getObjeto().getContactoTelefono() == null || this.getObjeto().getContactoTelefono().trim().equals(""))) {
            esValido = false;
        }
        return esValido;
    }

    public boolean validarRecibirNotificacionesCelular() {
        boolean esValido = true;

        if (!this.objeto.getTramiteInterno()) {
            if (this.objeto.getContactoCorreoElectronico()== null || this.objeto.getContactoCorreoElectronico().trim().equals("")) {
                esValido = false;
            }
        }

        return esValido;
    }
    
    public boolean validarDocumento() {
        boolean esValido = true;
        
        if (archivoDocumento == null || archivoDocumento.getFileName() == null) {
            esValido = false;
        }
        
        return esValido;
    }
    
    public boolean validarHistoriaClinica() {
        boolean esValido = true;
        
        if (archivoHistoriaClini == null || archivoHistoriaClini.getFileName() == null) {
            esValido = false;
        }
        
        return esValido;
    }
    
    public boolean validarFormulaMedica() {
        boolean esValido = true;
        
        if (archivoFormula == null || archivoFormula.getFileName() == null) {
            esValido = false;
        }
        
        return esValido;
    }
    
    public boolean validarRecibirNotificacionesCorreo() {
        boolean esValido = true;

        if (!this.objeto.getTramiteInterno()) {
            if (this.objeto.getContactoCelular() == null || this.objeto.getContactoCelular().trim().equals("")) {
                esValido = false;
            }
        }

        return esValido;
    }

    public HashMap<Integer, Ubicacion> getUbicacionesRecursiva() {
        return ubicacionesRecursiva;
    }

    public void setUbicacionesRecursiva(HashMap<Integer, Ubicacion> ubicacionesRecursiva) {
        this.ubicacionesRecursiva = ubicacionesRecursiva;
    }

//    public void cambiarExigenciaDatosSegunVia(){
//        String tipoVia = this.getObjeto().get
//        if (!"".equals(tipoVia)) {
//            if (tipoVia.equalsIgnoreCase("SD")) {
//                cambiarEstadoCamposSinDireccion(true);
//            }else{
//                cambiarEstadoCamposSinDireccion(false);
//            }
//
//        } else {
//            cambiarEstadoCamposSinDireccion(false);
//        }
//        RequestContext.getCurrentInstance().update("frmSolicitudAutorizacion:contentPanelDireccion");
//        RequestContext.getCurrentInstance().reset("frmSolicitudAutorizacion:contentPanelDireccion");
//    }
    private void cambiarEstadoCamposSinDireccion(boolean tipoHabilitacion) {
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
            getObjeto().getGsAfiliado().setResidenciaUbicacion(ubicacionesFiltradas.get(0));
        }
        return ubicacionesFiltradas;
    }

    public void cargarArchivoDocumento(FileUploadEvent event) throws IOException {
        archivoDocumento = event.getFile();

        try {
            getObjeto().setAdjuntoDocumento(archivoDocumento.getInputstream());
        } catch (IOException ex) {
            Logger.getLogger(ContratoBean.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void cargarArchivoHistoria(FileUploadEvent event) throws IOException {
        archivoHistoriaClini = event.getFile();

        try {
            getObjeto().setAdjuntoHistoriaClinica(archivoHistoriaClini.getInputstream());
        } catch (IOException ex) {
            Logger.getLogger(ContratoBean.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void cargarArchivoFormula(FileUploadEvent event) throws IOException {
        archivoFormula = event.getFile();

        try {
            getObjeto().setAdjuntoFormula(archivoFormula.getInputstream());
        } catch (IOException ex) {
            Logger.getLogger(ContratoBean.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
