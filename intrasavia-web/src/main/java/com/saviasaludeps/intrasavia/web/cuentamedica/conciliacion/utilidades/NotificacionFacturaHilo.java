/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.utilidades;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmRadicado;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionEncabezado;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionPaquete;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmRadicadoRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionEncabezadoRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionPaqueteRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionRemoto;
import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.RespuestaNotificacionFactura;
import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.RespuestaSolicitudNotificacionFactura;
import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.RespuestaTokenIntersavia;
import com.saviasaludeps.intrasavia.web.utilidades.PropApl;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ws.rs.core.Response;
import org.primefaces.shaded.json.JSONException;

/**
 *
 * @author admin
 */
public class NotificacionFacturaHilo extends Thread {
    
    String httpUrl;
    RespuestaTokenIntersavia token;
    String jsonEntrada;
    List<CmSincronizacion> listaSincronizacion = new ArrayList<>();
    public static StringBuilder buildErrores;
    PropApl propiedades = new PropApl();
    public final static int LONGITUD_MENSAJE_RESPUESTA = 512;
    public CmSincronizacionPaquete sincronizacionPaqute;

    public static StringBuilder getBuildErrores() {
        if(buildErrores == null){
          buildErrores = new StringBuilder();
        }
        return buildErrores;
    }

    public static void setBuildErrores(StringBuilder buildErrores) {
        NotificacionFacturaHilo.buildErrores = buildErrores;
    }
    public NotificacionFacturaHilo(CmSincronizacionPaquete sincroPaquete, RespuestaTokenIntersavia token, String jsonEntrada,  List<CmSincronizacion> listaSincronizacion ) {
       this.sincronizacionPaqute = sincroPaquete;
       this.httpUrl = propiedades.get(PropApl.RUTA_SERVICIO_CONCILIACION_FACTURA);
       this.token = token;
       this.jsonEntrada = jsonEntrada;
       this.listaSincronizacion = listaSincronizacion;
    }
    
    private CmSincronizacionEncabezadoRemoto getCmSincronizacionEncabezadoRemoto() throws Exception {
        return (CmSincronizacionEncabezadoRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionEncabezadoServicio", CmSincronizacionEncabezadoRemoto.class.getName());
    }

    private CmRadicadoRemoto getCmRadicadoRemoto() throws Exception {
        return (CmRadicadoRemoto) RemotoEJB.getEJBRemoto("CmRadicadoServicio", CmRadicadoRemoto.class.getName());
    }
    
    private CmSincronizacionRemoto getCmSincronizacionRemoto() throws Exception {
        return (CmSincronizacionRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionServicio", CmSincronizacionRemoto.class.getName());
    }
    
    private CmSincronizacionPaqueteRemoto getCmSincronizacionPaqueteRemoto() throws Exception {
        return (CmSincronizacionPaqueteRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionPaqueteServicio", CmSincronizacionPaqueteRemoto.class.getName());
    }
    
    @Override
    public void run() {
        
        GsonBuilder gsonBuilderRespuesta = new GsonBuilder();
        gsonBuilderRespuesta.setDateFormat("yyyy-MM-dd'T'HH:mm:ss");
        gsonBuilderRespuesta.serializeNulls();
        Gson gson = gsonBuilderRespuesta.create();
        List<CmRadicado> listaRadicados = new ArrayList<>();
        setBuildErrores( new StringBuilder() );
        int estadoTransaccionPaquete = 0 ;
        try {  
                       
            Response response = consumoPostGenerico(httpUrl, token, jsonEntrada);
            if (response != null && response.getStatus() == 200) {
                RespuestaSolicitudNotificacionFactura respuesta = 
                   gson.fromJson(response.getEntity().toString(), RespuestaSolicitudNotificacionFactura.class);
                if (respuesta != null && respuesta.getFacturas() != null && !respuesta.getFacturas().isEmpty()) {
                   int facturasProcesadas = respuesta.getFacturas().size();
                   int facturasProcesdasExitosas = 0;
                    for (RespuestaNotificacionFactura factura : respuesta.getFacturas()) {
                        if (factura.getCodigoResultado().equals("13")) {
                            CmSincronizacionEncabezado enca = getCmSincronizacionEncabezadoRemoto().consultarEnacabezadoNitNumeroDocumento(factura.getNITProveedor(), factura.getNumeroDocumento());
                            if (enca != null) {
                                enca.setEstado(1);
                                getCmSincronizacionEncabezadoRemoto().actualizar(enca);
                                CmRadicado radicado = getCmRadicadoRemoto().consultar(enca.getCmRadicadosId().getId());
                                listaRadicados.add(radicado);
                            }
                            facturasProcesdasExitosas++;
                        }
                    }
                    if( facturasProcesadas == facturasProcesdasExitosas ){
                       estadoTransaccionPaquete = CmSincronizacionPaquete.ESTADO_TRANSACCION_TERMINADA_EXITOSA;
                    }else{
                       estadoTransaccionPaquete = CmSincronizacionPaquete.ESTADO_TRANSACCION_TERMINADA_CON_ERRORES;
                    }
                }

            }
            if (response != null) {
                
                if( response.getStatus() != 200 ) {
                  estadoTransaccionPaquete = CmSincronizacionPaquete.ESTADO_TRANSACCION_TERMINADA_INESPERADA;
                }
  
                if( sincronizacionPaqute != null ){
                  sincronizacionPaqute.setCodigoRespuesta(0);
                  sincronizacionPaqute.setCodigoRetorno(response.getStatus());
                  sincronizacionPaqute.setEstadoTransacion(estadoTransaccionPaquete);
                  sincronizacionPaqute.setJsonRespuesta(response.getEntity().toString().getBytes());
                  sincronizacionPaqute.setFechaHoraRespuesta(new Date());
                  getCmSincronizacionPaqueteRemoto().actualizar(sincronizacionPaqute);
                }
                
                for ( CmSincronizacion cmSincronizacion : listaSincronizacion ) {
                    listaSincronizacion.get(0).setNumeroPaquetesProcesados(listaSincronizacion.get(0).getNumeroPaquetesProcesados() + 1);
                    int paquetesProcesados = listaSincronizacion.get(0).getNumeroPaquetesProcesados();
                    
                    cmSincronizacion = getCmSincronizacionRemoto().consultar(cmSincronizacion.getId());
                    int cantidadPaquetesEjecutadoExitosos = cmSincronizacion.getPaquetesExitosos() ;
            
                    if( CmSincronizacionPaquete.ESTADO_TRANSACCION_TERMINADA_EXITOSA == estadoTransaccionPaquete){
                      cantidadPaquetesEjecutadoExitosos = cmSincronizacion.getPaquetesExitosos() + 1;
                      cmSincronizacion.setPaquetesExitosos(cantidadPaquetesEjecutadoExitosos);
                    }
                    if ( paquetesProcesados == cmSincronizacion.getPaquetes() ) {
                        cmSincronizacion.setEstadoTransacion(CmSincronizacion.ESTADO_TRANSACCION_TERMINADA);
                        cmSincronizacion.setCodigoRespuesta(0);
                        cmSincronizacion.setFechaHoraRespuesta(new Date());
                    }
                    if ( cantidadPaquetesEjecutadoExitosos == cmSincronizacion.getPaquetes() ) {
                        cmSincronizacion.setEstadoTransacion(CmSincronizacion.ESTADO_TRANSACCION_TERMINADA_EXITOSA);
                    }
                    
                    String nuevaRespuesta = " Paquete procesado de id " + sincronizacionPaqute.getId() 
                                           +  " con estado : "+ sincronizacionPaqute.getEstadoTransacionStr();
                    if (paquetesProcesados > 1) {
                        String respuestaAnterior = new String(cmSincronizacion.getJsonRespuesta());
                        nuevaRespuesta += " - " + respuestaAnterior;
                    }  
                    cmSincronizacion.setJsonRespuesta(nuevaRespuesta.getBytes());                
                    cmSincronizacion.setCodigoRetorno(response.getStatus());
                    getCmSincronizacionRemoto().actualizar(cmSincronizacion);
                }
            }

            for (CmRadicado radicado : listaRadicados) {
                List<CmSincronizacionEncabezado> encabezado = getCmSincronizacionEncabezadoRemoto().consultarDetalles(radicado.getId());
                if (encabezado.isEmpty()) {
                    radicado.setEstado_radicado(Boolean.TRUE);
                    getCmRadicadoRemoto().actualizar(radicado);
                }
            }
            
            if ( response == null ) {

                String mensajeError = getBuildErrores().length() > 0 ? getBuildErrores().toString() : "";
                              mensajeError = mensajeError.length() > LONGITUD_MENSAJE_RESPUESTA ? 
                              mensajeError.substring(0, LONGITUD_MENSAJE_RESPUESTA) : mensajeError;
                
                for ( CmSincronizacion cmSincronizacion : listaSincronizacion ) {
                    listaSincronizacion.get(0).setNumeroPaquetesProcesados(listaSincronizacion.get(0).getNumeroPaquetesProcesados() + 1);
                    int paquetesProcesados = listaSincronizacion.get(0).getNumeroPaquetesProcesados();
                    cmSincronizacion.setEstadoTransacion(CmSincronizacion.ESTADO_TRANSACCION_FALLIDA);
                    if ( paquetesProcesados == cmSincronizacion.getPaquetes() ) {
                        cmSincronizacion.setEstadoTransacion(CmSincronizacion.ESTADO_TRANSACCION_TERMINADA);
                        cmSincronizacion.setCodigoRespuesta(0);
                    }
                    cmSincronizacion.setMensajeRespuesta(mensajeError);
                    cmSincronizacion.setFechaHoraRespuesta(new Date());
                    getCmSincronizacionRemoto().actualizar(cmSincronizacion);
                }

                if ( sincronizacionPaqute != null ) {
                    sincronizacionPaqute.setCodigoRespuesta(0);
                    sincronizacionPaqute.setEstadoTransacion(CmSincronizacionPaquete.ESTADO_TRANSACCION_FALLIDA);
                    sincronizacionPaqute.setMensajeRespuesta(mensajeError);
                    sincronizacionPaqute.setJsonRespuesta(mensajeError.getBytes());
                    sincronizacionPaqute.setFechaHoraRespuesta(new Date());
                    getCmSincronizacionPaqueteRemoto().actualizar(sincronizacionPaqute);
                }
            }
            
        } catch (Exception ex) {
          Logger.getLogger("Error al notificar factura a SAP : "+NotificacionFacturaHilo.class.getName()).log(Level.SEVERE, null, ex);
        }   
    }
    
     private static Response consumoPostGenerico(String httpUrl, RespuestaTokenIntersavia token, String jsonEntrada) {
        String result = "";
        Response response = null;
        String prefijoError = "Error al consumir servicio SAP : ";
        try {
            //Objeto GSON
            GsonBuilder gsonBuilderRespuesta = new GsonBuilder();
            gsonBuilderRespuesta.setDateFormat("yyyy-MM-dd"); //Formato fecha 
            gsonBuilderRespuesta.serializeNulls();
            Gson gson = gsonBuilderRespuesta.create();
            //Inicio consumos
            URL url = new URL(httpUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Authorization", "Bearer " + token.getToken()); // Autenticacion 
            conn.setRequestProperty("Connection", "Keep-Alive");
            conn.setRequestMethod("POST");
            InputStreamReader read;
            int len = jsonEntrada.length();
            conn.connect();
            OutputStreamWriter outStr = new OutputStreamWriter(conn.getOutputStream(), StandardCharsets.UTF_8);
            outStr.write(jsonEntrada, 0, len);
            outStr.flush();
            try {
                read = new InputStreamReader(conn.getInputStream(), "UTF-8");
            } catch (IOException exception) {
                if(conn.getErrorStream() == null){
                  getBuildErrores().append(" ->");
                  getBuildErrores().append(exception.toString());
                  Logger.getLogger("Error SAP : "+NotificacionFacturaHilo.class.getName()).log(Level.SEVERE, null, exception);
                }else{
                  read = new InputStreamReader(conn.getErrorStream(), "UTF-8");
                }
            }
            if (conn.getResponseCode() != 200 && conn.getResponseCode() != 201) {
                //Lectura por linea
                InputStream ins = conn.getErrorStream();
                if (ins != null) {
                    InputStreamReader isr = new InputStreamReader(ins);
                    try (BufferedReader in = new BufferedReader(isr)) {
                        String inputLine;
                        while ((inputLine = in.readLine()) != null) {
                            result += inputLine;
                        }

                        response = Response.status(conn.getResponseCode()).entity(result).build();
                    }
                }else{
                   result += getBuildErrores().toString();
                   response = Response.status(conn.getResponseCode()).entity(result).build();
                }
            } else {
                //Lectura por linea
                InputStream ins = conn.getInputStream();
                InputStreamReader isr = new InputStreamReader(ins);
                try (BufferedReader in = new BufferedReader(isr)) {
                    String inputLine;
                    while ((inputLine = in.readLine()) != null) {
                        result += inputLine;
                    }
                    response = Response.status(conn.getResponseCode()).entity(result).build();
                }
            }
        } catch (MalformedURLException ex) {
            getBuildErrores().append(" ->");
            getBuildErrores().append(prefijoError);
            getBuildErrores().append(ex.getMessage());
            Logger.getLogger(prefijoError + NotificacionFacturaHilo.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            getBuildErrores().append(" ->");
            getBuildErrores().append(prefijoError);
            getBuildErrores().append(ex.getMessage());
            Logger.getLogger(prefijoError + NotificacionFacturaHilo.class.getName()).log(Level.SEVERE, null, ex);
        } catch (JsonSyntaxException | JSONException ex) {
            getBuildErrores().append(" ->");
            getBuildErrores().append(prefijoError);
            getBuildErrores().append(ex.getMessage());
            Logger.getLogger(prefijoError + NotificacionFacturaHilo.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            getBuildErrores().append(" ->");
            getBuildErrores().append(prefijoError);
            getBuildErrores().append(ex.toString());
            Logger.getLogger(prefijoError + NotificacionFacturaHilo.class.getName()).log(Level.SEVERE, null, ex);
        }
        return response;
    }

   
}
