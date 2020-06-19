/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.servicio;

import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.SolicitudNotificacionFactura;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionEncabezado;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionDetalleRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionEncabezadoRemoto;
import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.RespuestaTokenIntersavia;
import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.SolicitudToken;
import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.DetalleServicio;
import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.NotificacionFactura;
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
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ws.rs.core.Response;

/**
 *
 * @author yjimenez
 */
public class NotificacionFacturaServicio {
    
    public static final String CONTRATO = "000105";
    public static final String STRING_VACIO = "";
    public static final String STRING_CERO = "0";
    
    private CmSincronizacionEncabezadoRemoto getCmSincronizacionEncabezadoRemoto() throws Exception {
        return (CmSincronizacionEncabezadoRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionEncabezadoServicio", CmSincronizacionEncabezadoRemoto.class.getName());
    }
    
    private CmSincronizacionDetalleRemoto getCmSincronizacionDetalleRemoto() throws Exception {
        return (CmSincronizacionDetalleRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionDetalleServicio", CmSincronizacionDetalleRemoto.class.getName());
    }
    
    public void consumoServicioNotificacionFactura(List<Integer> listIdCmRadicadicados) {
        
        try {
            Response response = null;
            //Declaracion lectura JSON
            GsonBuilder gsonBuilderRespuesta = new GsonBuilder();
            gsonBuilderRespuesta.setDateFormat("yyyy-MM-dd'T'HH:mm:ss"); //Formato fecha
            gsonBuilderRespuesta.serializeNulls();
            Gson gson = gsonBuilderRespuesta.create();
            
            List<CmSincronizacionEncabezado> listaEncabezados = new ArrayList<>();
            SolicitudNotificacionFactura solicitud = null;
            List<NotificacionFactura> listFacturas = new ArrayList<>();
            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            
            if (!listIdCmRadicadicados.isEmpty()) {
                solicitud = new SolicitudNotificacionFactura();
                solicitud.setNUT("1");
                solicitud.setFechaTransaccion(dateFormat.format(new Date()));
                
                List<NotificacionFactura> facturas = new ArrayList<>();
                for (Integer idCmRadicadicado : listIdCmRadicadicados) {
                    try {
                        List<CmSincronizacionEncabezado> encabezado = getCmSincronizacionEncabezadoRemoto().consultarDetalles(idCmRadicadicado);
                        if (!encabezado.isEmpty()) {
                            listaEncabezados.addAll(encabezado);
                            List<CmSincronizacionDetalle> detalles = new ArrayList<>();
                            for (CmSincronizacionEncabezado cmSincronizacionEncabezado : encabezado) {
                                detalles.addAll(getCmSincronizacionDetalleRemoto().consultarDetallesEncabezado(cmSincronizacionEncabezado.getId()));
                                if (!detalles.isEmpty()) {
                                    NotificacionFactura notificacion = castCmSincronizacionEncabezadoToNotificacionFactura(cmSincronizacionEncabezado, detalles.get(0));
                                    List<DetalleServicio> detalleServicio = new ArrayList<>();
                                    for (CmSincronizacionDetalle detalle : detalles) {
                                        detalleServicio.add(castCmSincronizacionDetalleToDetalleServicio(detalle));
                                    }
                                    notificacion.setDetalleServicio(detalleServicio);
                                    facturas.add(notificacion);
                                }
                            }
                            
                        }
                    } catch (Exception ex) {
                        
                    }
                }
                String jsonEntrada = gson.toJson(solicitud);
                RespuestaTokenIntersavia token = generarTokenExterno();
                response = consumoPostGenerico("http://10.250.0.12:8080/intersavia-webservices/rest/financiera/conciliacionFactura", token, jsonEntrada);
                if (response != null && response.getStatus() == 200) {
                    for (CmSincronizacionEncabezado encabezado : listaEncabezados) {
                        encabezado.setEstado(1);
                        getCmSincronizacionEncabezadoRemoto().actualizar(encabezado);
                    }
                }
            }
            
        } catch (Exception ex) {
            
        }
        
    }
    
    public NotificacionFactura castCmSincronizacionEncabezadoToNotificacionFactura(CmSincronizacionEncabezado encabezado, CmSincronizacionDetalle detalle) {
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        NotificacionFactura notificaccionFactura = new NotificacionFactura();
        notificaccionFactura.setConsecutivo(detalle.getConsecutivo());
        notificaccionFactura.setNITProveedor(encabezado.getProveedorNit());
        notificaccionFactura.setTipoDocumento("2");
        notificaccionFactura.setNumeroDocumento(encabezado.getNumeroDocumento());
        notificaccionFactura.setNumeroRadicado(encabezado.getNumeroRadicado());
        notificaccionFactura.setContrato(CONTRATO + detalle.getCodigoMunicipio());
        notificaccionFactura.setPeriodoPago(STRING_VACIO);
        notificaccionFactura.setRegimenAfiliado(encabezado.getRegimen());
        notificaccionFactura.setValorDocumento(encabezado.getValorDocumento().toString());
        notificaccionFactura.setNumeroDocumentoOrigen(encabezado.getValorDocumento().toString());
        notificaccionFactura.setCopago(STRING_CERO);
        notificaccionFactura.setCuotaModeradora(STRING_CERO);
        notificaccionFactura.setDescuento(STRING_CERO);
        notificaccionFactura.setIVA(STRING_CERO);
        notificaccionFactura.setValorNotaDebito(STRING_CERO);
        notificaccionFactura.setFechaDocumento(dateFormat.format(encabezado.getFechaHoraDocumento()));
        notificaccionFactura.setFechaRadicacion(dateFormat.format(encabezado.getFechaHoraCrea()));
        notificaccionFactura.setFechaProceso(dateFormat.format(encabezado.getFechaHoraProceso()));
        notificaccionFactura.setDocumentoAnticipo(STRING_CERO);
        return notificaccionFactura;
        
    }
    
    public DetalleServicio castCmSincronizacionDetalleToDetalleServicio(CmSincronizacionDetalle detalle) {
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        DetalleServicio detalleServicio = new DetalleServicio();
        detalleServicio.setMunicipio(detalle.getCodigoMunicipio());
        detalleServicio.setConceptoContable(detalle.getConceptoContable());
        detalleServicio.setValorOperacion(detalle.getValorOperacion().toString());
        return detalleServicio;
        
    }
    
    private RespuestaTokenIntersavia generarTokenExterno() throws Exception {
        RespuestaTokenIntersavia token;
        SolicitudToken solicitudToken = new SolicitudToken();
        solicitudToken.setUsername("prueba");
        solicitudToken.setPassword("prueba");
        token = consumoToken(
                "http://10.250.0.12:8080/intersavia-webservices/rest/token/generacion",
                solicitudToken
        );
        return token;
    }
    
    private static RespuestaTokenIntersavia consumoToken(String httpURL, SolicitudToken solicitud) throws Exception {
        RespuestaTokenIntersavia respuesta = null;
        
        try {
            //Objeto GSON
            GsonBuilder gsonBuilderRespuesta = new GsonBuilder();
            gsonBuilderRespuesta.setDateFormat("yyyy-MM-dd"); //Formato fecha 
            gsonBuilderRespuesta.serializeNulls();
            Gson gson = gsonBuilderRespuesta.create();
            //Inicio consumos
            URL url = new URL(httpURL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Connection", "Keep-Alive");
            conn.setRequestMethod("POST");
            String jsonEntrada = gson.toJson(solicitud);
            InputStreamReader read;
            int len = jsonEntrada.length();
            conn.connect();
            OutputStreamWriter outStr = new OutputStreamWriter(conn.getOutputStream());
            outStr.write(jsonEntrada, 0, len);
            outStr.flush();
            try {
                read = new InputStreamReader(conn.getInputStream(), "UTF-8");
            } catch (IOException exception) {
                read = new InputStreamReader(conn.getErrorStream(), "UTF-8");
            }
            //Lectura por linea
            InputStream ins = conn.getInputStream();
            InputStreamReader isr = new InputStreamReader(ins);
            try (BufferedReader in = new BufferedReader(isr)) {
                String inputLine;
                String result = "";
                while ((inputLine = in.readLine()) != null) {
                    result += inputLine;
                }
                final RespuestaTokenIntersavia respuestasToken = gson.fromJson(result, RespuestaTokenIntersavia.class
                );
                if (respuestasToken == null) {
                    System.err.println("ERROR: Sin respuesta");
                } else {
                    respuesta = respuestasToken;
                }
            }
        } catch (MalformedURLException ex) {
            System.err.println("ERROR: " + ex.getMessage());
        } catch (IOException ex) {
            System.err.println("ERROR: " + ex.getMessage());
        } catch (JsonSyntaxException | org.primefaces.json.JSONException ex) {
            System.err.println("ERROR: " + ex.toString());
        }
        return respuesta;
    }
    
    private static Response consumoPostGenerico(String httpUrl, RespuestaTokenIntersavia token, String jsonEntrada) {
        String result = "";
        Response response = null;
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
                read = new InputStreamReader(conn.getErrorStream(), "UTF-8");
            }
            if (conn.getResponseCode() != 200 && conn.getResponseCode() != 201) {
                //Lectura por linea
                InputStream ins = conn.getErrorStream();
                InputStreamReader isr = new InputStreamReader(ins);
                try (BufferedReader in = new BufferedReader(isr)) {
                    String inputLine;
                    while ((inputLine = in.readLine()) != null) {
                        result += inputLine;
                    }
                    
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
            System.err.println("ERROR: " + ex.getMessage());
        } catch (IOException ex) {
            System.err.println("ERROR: " + ex.getMessage());
        } catch (JsonSyntaxException | org.primefaces.json.JSONException ex) {
            System.err.println("ERROR: " + ex.toString());
        }
        return response;
    }
}
