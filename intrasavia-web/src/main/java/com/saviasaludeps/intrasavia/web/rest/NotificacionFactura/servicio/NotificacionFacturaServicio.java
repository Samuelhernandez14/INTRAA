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
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmConciliacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmRadicado;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionEncabezado;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionPaquete;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmRadicadoRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionDetalleRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionEncabezadoRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionPaqueteRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionRemoto;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.utilidades.NotificacionFacturaHilo;
import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.RespuestaTokenIntersavia;
import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.SolicitudToken;
import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.DetalleServicio;
import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.NotificacionFactura;
//import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.RespuestaNotificacionFactura;
//import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.RespuestaSolicitudNotificacionFactura;
import com.saviasaludeps.intrasavia.web.rest.NotificacionFactura.DTO.SincronizacionNotificacionFactura;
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
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 *
 * @author yjimenez
 */
public class NotificacionFacturaServicio {

    public static final String CONTRATO = "000105";
    public static final String STRING_VACIO = "";
    public static final String STRING_CERO = "0";
    public static final String TIPO_TRANSACCION = "3";
    PropApl propiedades = new PropApl();
    public static final int TAMANO_PAQUETE_POR_FACTURAS = 500;
    public static final String TEXTO_INICIO_ENVIO_SAP = "La operación se esta realizando pendiente por respuesta SAP";

    private CmSincronizacionEncabezadoRemoto getCmSincronizacionEncabezadoRemoto() throws Exception {
        return (CmSincronizacionEncabezadoRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionEncabezadoServicio", CmSincronizacionEncabezadoRemoto.class.getName());
    }

    private CmSincronizacionDetalleRemoto getCmSincronizacionDetalleRemoto() throws Exception {
        return (CmSincronizacionDetalleRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionDetalleServicio", CmSincronizacionDetalleRemoto.class.getName());
    }

    private CmSincronizacionRemoto getCmSincronizacionRemoto() throws Exception {
        return (CmSincronizacionRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionServicio", CmSincronizacionRemoto.class.getName());
    }

    private CmRadicadoRemoto getCmRadicadoRemoto() throws Exception {
        return (CmRadicadoRemoto) RemotoEJB.getEJBRemoto("CmRadicadoServicio", CmRadicadoRemoto.class.getName());
    }
    
    private CmSincronizacionPaqueteRemoto getCmSincronizacionPaqueteRemoto() throws Exception {
        return (CmSincronizacionPaqueteRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionPaqueteServicio", CmSincronizacionPaqueteRemoto.class.getName());
    }

    public void consumoServicioNotificacionFactura(List<SincronizacionNotificacionFactura> listSincronizacionNotificacionFactura) {

        try {
            Response response = null;
            //Declaracion lectura JSON
            GsonBuilder gsonBuilderRespuesta = new GsonBuilder();
            gsonBuilderRespuesta.setDateFormat("yyyy-MM-dd'T'HH:mm:ss"); //Formato fecha
            gsonBuilderRespuesta.serializeNulls();
            Gson gson = gsonBuilderRespuesta.create();

            List<CmSincronizacionEncabezado> listaEncabezados = new ArrayList<>();
            List<CmSincronizacion> listaSincronizacion = new ArrayList<>();
            List<CmRadicado> listaRadicados = new ArrayList<>();
            List<NotificacionFactura> listaNotificacion =  new ArrayList<>();
            SolicitudNotificacionFactura solicitud = null;
            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            List<NotificacionFactura> listaNotificacionPorPaquete =  new ArrayList<>();
            List<String> listaJsonPaquete =  new ArrayList<>();
            int cantidadFacturasProcesar = 0;

            if (!listSincronizacionNotificacionFactura.isEmpty()) {
                solicitud = new SolicitudNotificacionFactura();
                solicitud.setNUT("1");
                String horaInicioProceso = dateFormat.format(new Date());
                solicitud.setFechaTransaccion(horaInicioProceso);

                for (SincronizacionNotificacionFactura sincronizacionNotificacionFactura : listSincronizacionNotificacionFactura) {
                    try {
                        List<CmSincronizacionEncabezado> encabezado = getCmSincronizacionEncabezadoRemoto().consultarDetalles(sincronizacionNotificacionFactura.getRadicadoId());
                        if (!encabezado.isEmpty()) {
                            listaEncabezados.addAll(encabezado);
                            List<CmSincronizacionDetalle> detalles = null;
                            int acumuladorFacturasPorPaquete = 0;
                            int acumuladorFacturaTotal = 0;
                            cantidadFacturasProcesar = encabezado.size();
                            for (CmSincronizacionEncabezado cmSincronizacionEncabezado : encabezado) {
                                detalles = new ArrayList<>();
                                detalles.addAll(getCmSincronizacionDetalleRemoto().consultarDetallesEncabezado(cmSincronizacionEncabezado.getId()));
                                if (!detalles.isEmpty()) {
                                    NotificacionFactura notificacion = castCmSincronizacionEncabezadoToNotificacionFactura(cmSincronizacionEncabezado, detalles.get(0));
                                    List<DetalleServicio> detalleServicio = new ArrayList<>();
                                    for (CmSincronizacionDetalle detalle : detalles) {
                                        detalleServicio.add(castCmSincronizacionDetalleToDetalleServicio(detalle));                                       
                                    }
                                    notificacion.setDetalleServicio(detalleServicio);
                                    listaNotificacion.add(notificacion);
                                    listaNotificacionPorPaquete.add(notificacion);
                                }
                                acumuladorFacturasPorPaquete++;
                                acumuladorFacturaTotal++;
                                //verificar maximo y convertir y almacenar string
                               
                                if( TAMANO_PAQUETE_POR_FACTURAS == acumuladorFacturasPorPaquete || 
                                       cantidadFacturasProcesar == acumuladorFacturaTotal ){
                                    solicitud.setFacturas(listaNotificacionPorPaquete);
                                    solicitud.setFechaTransaccion(dateFormat.format(new Date()));
                                    listaJsonPaquete.add(gson.toJson(solicitud));
                                    listaNotificacionPorPaquete.clear();
                                    acumuladorFacturasPorPaquete = 0;
                                }
                            }
                            solicitud.setFechaTransaccion(horaInicioProceso);
                            solicitud.setFacturas(listaNotificacion);

                        }
                    } catch (Exception ex) {
                      Logger.getLogger("Error en sincronizacionNotificacionFactura : "+NotificacionFacturaServicio.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
                
                String mensajeSincronizacion = "";
                boolean hayFacturasEnviar = true;
                if(solicitud.getFacturas() == null || (solicitud.getFacturas() !=null && solicitud.getFacturas().isEmpty())){
                  mensajeSincronizacion = "No se han generado facturas para enviar a sap";
                  hayFacturasEnviar = false;
                }
                
                String jsonEntrada = gson.toJson(solicitud);
                for (SincronizacionNotificacionFactura sincronizacionNotificacionFactura : listSincronizacionNotificacionFactura) {
                    CmSincronizacion sincronizacion = new CmSincronizacion();
                    sincronizacion.setCmGlosaRespuesta(new CmGlosaRespuesta(sincronizacionNotificacionFactura.getGlosaRespuestaId()));
                    sincronizacion.setCmConciliacion(new CmConciliacion(sincronizacionNotificacionFactura.getConciliacionId()));
                    sincronizacion.setCmRadicado(new CmRadicado(sincronizacionNotificacionFactura.getRadicadoId()));
                    sincronizacion.setJsonEnvio(jsonEntrada.getBytes());
                    sincronizacion.setJsonRespuesta(mensajeSincronizacion.getBytes());
                    sincronizacion.setFechaHoraEnvio(new Date());
                    sincronizacion.setPaquetes(listaJsonPaquete.size());
                    sincronizacion.setPaquetesExitosos(0);
                    sincronizacion.setEstadoTransacion(CmSincronizacion.ESTADO_TRANSACCION_INICIADA);
                    sincronizacion.setId(getCmSincronizacionRemoto().insertar(sincronizacion));
                    listaSincronizacion.add(sincronizacion);
                    
                    if( ! hayFacturasEnviar ){
                        CmRadicado radicado = getCmRadicadoRemoto().consultar(sincronizacionNotificacionFactura.getRadicadoId());
                        radicado.setEstado_radicado(Boolean.TRUE);
                        getCmRadicadoRemoto().actualizar(radicado);
                    }
                }
                
                RespuestaTokenIntersavia token = generarTokenExterno();                               
                /**
                 * inicio nuevo proceso sincronizacion
                 */
                String jsonRecibidoTemp;
                int codigo = 0;
                int estadoTransaccion  = CmSincronizacion.ESTADO_TRANSACCION_INICIADA;
                if (hayFacturasEnviar) {
                    jsonRecibidoTemp = (token == null) ? "Se ha producido un error en el servicio :"
                            + propiedades.get(PropApl.RUTA_SERVICIO_TOKEN_CONCILIACION_FACTURA)
                            : TEXTO_INICIO_ENVIO_SAP;
                    codigo = (token == null) ? CmSincronizacion.CODIGO_RESPUESTA_ERROR_TOKEN : CmSincronizacion.CODIGO_RESPUESTA_ENVIO_SAP;
                } else {
                    jsonRecibidoTemp = mensajeSincronizacion;
                    estadoTransaccion  = CmSincronizacion.ESTADO_TRANSACCION_TERMINADA;
                }
           
                int idSincronizacion = 0;    
                for (CmSincronizacion cmSincronizacion : listaSincronizacion) {             
                    cmSincronizacion.setJsonRespuesta(jsonRecibidoTemp.getBytes());
                    cmSincronizacion.setCodigoRespuesta(codigo);
                    cmSincronizacion.setEstadoTransacion(estadoTransaccion);
                    getCmSincronizacionRemoto().actualizar(cmSincronizacion);
                    idSincronizacion = cmSincronizacion.getId();
                }
                    
                if (hayFacturasEnviar && CmSincronizacion.CODIGO_RESPUESTA_ENVIO_SAP == codigo) {
                    for (String jsonEnvioPaquete : listaJsonPaquete) {
                        CmSincronizacionPaquete sincronizacionPaquete  = new CmSincronizacionPaquete();
                        sincronizacionPaquete.setCmSincronizacion(new CmSincronizacion(idSincronizacion));
                        sincronizacionPaquete.setEstadoTransacion(CmSincronizacionPaquete.ESTADO_TRANSACCION_INICIADA);
                        sincronizacionPaquete.setCodigoRespuesta(codigo);
                        sincronizacionPaquete.setJsonEnvio(jsonEnvioPaquete.getBytes());
                        sincronizacionPaquete.setFechaHoraEnvio(new Date());
                        sincronizacionPaquete.setJsonRespuesta(TEXTO_INICIO_ENVIO_SAP.getBytes());
                        sincronizacionPaquete.setId( getCmSincronizacionPaqueteRemoto().insertar(sincronizacionPaquete) );
                        NotificacionFacturaHilo notificacionHilos = new NotificacionFacturaHilo(sincronizacionPaquete, token, jsonEnvioPaquete, listaSincronizacion);
                        notificacionHilos.start();
                    }
                }
                /**
                 * fin nuevo proceso sincronizacion
                 */

                /**
                 * inicio viejo proceso 
                 */
                /*
                response = consumoPostGenerico(rutaServicio, token, jsonEntrada);
                if (response != null && response.getStatus() == 200) {
                    RespuestaSolicitudNotificacionFactura respuesta = gson.fromJson(response.getEntity().toString(), RespuestaSolicitudNotificacionFactura.class
                    );
                    if (respuesta != null && !respuesta.getFacturas().isEmpty()) {
                        for (RespuestaNotificacionFactura factura : respuesta.getFacturas()) {
                            if (factura.getCodigoResultado().equals("13")) {
                                CmSincronizacionEncabezado enca = getCmSincronizacionEncabezadoRemoto().consultarEnacabezadoNitNumeroDocumento(factura.getNITProveedor(), factura.getNumeroDocumento());
                                if (enca != null) {
                                    enca.setEstado(1);
                                    getCmSincronizacionEncabezadoRemoto().actualizar(enca);
                                    CmRadicado radicado = getCmRadicadoRemoto().consultar(enca.getCmRadicadosId().getId());
                                    listaRadicados.add(radicado);
                                }
                            }
                        }
                    }

                }
                if (response != null) {

                    for (CmSincronizacion cmSincronizacion : listaSincronizacion) {
                        cmSincronizacion.setJsonRespuesta(response.getEntity().toString());
                        cmSincronizacion.setCodigoRetorno(response.getStatus());
                        cmSincronizacion.setFechaHoraRespuesta(new Date());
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
                */
                /**
                 * fin viejo proceso
                 */
            }

        } catch (Exception ex) {
            Logger.getLogger("Error al notificar factura a SAP : "+NotificacionFacturaServicio.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public NotificacionFactura castCmSincronizacionEncabezadoToNotificacionFactura(CmSincronizacionEncabezado encabezado, CmSincronizacionDetalle detalle) {
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        NotificacionFactura notificaccionFactura = new NotificacionFactura();
        notificaccionFactura.setConsecutivo(String.valueOf(encabezado.getId()));
        notificaccionFactura.setNITProveedor(encabezado.getProveedorNit());
        notificaccionFactura.setTipoDocumento("2");
        notificaccionFactura.setNumeroDocumento(encabezado.getNumeroDocumento());
        notificaccionFactura.setNumeroRadicado(encabezado.getNumeroRadicado());
        notificaccionFactura.setContrato(CONTRATO + detalle.getCodigoMunicipio());
        notificaccionFactura.setPeriodoPago(STRING_VACIO);
        notificaccionFactura.setRegimenAfiliado(encabezado.getRegimenInicial());
        notificaccionFactura.setValorDocumento(encabezado.getValorDocumento().toString().replace(".", ","));
        notificaccionFactura.setNumeroDocumentoOrigen(encabezado.getNumeroDocumento());
        notificaccionFactura.setCopago(STRING_CERO);
        notificaccionFactura.setCuotaModeradora(STRING_CERO);
        notificaccionFactura.setDescuento(STRING_CERO);
        notificaccionFactura.setIVA(STRING_CERO);
        notificaccionFactura.setValorNotaDebito(STRING_CERO);
        notificaccionFactura.setFechaDocumento(dateFormat.format(encabezado.getFechaHoraDocumento()));
        notificaccionFactura.setFechaRadicacion(dateFormat.format(encabezado.getFechaHoraCrea()));
        notificaccionFactura.setFechaProceso(dateFormat.format(new Date()));
        notificaccionFactura.setDocumentoAnticipo(STRING_CERO);
        notificaccionFactura.setTipoTransaccion(TIPO_TRANSACCION);
        return notificaccionFactura;

    }

    public DetalleServicio castCmSincronizacionDetalleToDetalleServicio(CmSincronizacionDetalle detalle) {
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        DetalleServicio detalleServicio = new DetalleServicio();
        detalleServicio.setMunicipio(detalle.getCodigoMunicipio());
        detalleServicio.setConceptoContable(detalle.getConceptoContable());
        detalleServicio.setValorOperacion(detalle.getValorOperacion().toString().replace(".", ","));
        return detalleServicio;

    }

    private RespuestaTokenIntersavia generarTokenExterno() throws Exception {
        RespuestaTokenIntersavia token;
        SolicitudToken solicitudToken = new SolicitudToken();
        String usuario = propiedades.get(PropApl.WS_USUARIO_TOKEN_CONCILIACION_FACTURA);
        String contrasena = propiedades.get(PropApl.WS_CONTRASENA_TOKEN_CONCILIACION_FACTURA);
        String urlToken = propiedades.get(PropApl.RUTA_SERVICIO_TOKEN_CONCILIACION_FACTURA);
        solicitudToken.setUsername(usuario);
        solicitudToken.setPassword(contrasena);
        token = consumoToken(
                urlToken,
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
            //conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Content-Type", MediaType.APPLICATION_FORM_URLENCODED);
            conn.setRequestProperty("Connection", "Keep-Alive");
            conn.setRequestMethod("POST");
            //String jsonEntrada = gson.toJson(solicitud);
            String jsonEntrada = "username=" + solicitud.getUsername() + "&password=" + solicitud.getPassword() + "&grant_type=";
            InputStreamReader read;
            int len = jsonEntrada.length();
            conn.setRequestProperty("Content-Length", Integer.toString(len));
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
                    respuesta.setToken(respuesta.getAccess_token());
                }
            }
        } catch (MalformedURLException ex) {
            Logger.getLogger("Error consumoToken : "+NotificacionFacturaServicio.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger("Error consumoToken : "+NotificacionFacturaServicio.class.getName()).log(Level.SEVERE, null, ex);
        } catch (JsonSyntaxException | org.primefaces.json.JSONException ex) {
            Logger.getLogger("Error consumoToken : "+NotificacionFacturaServicio.class.getName()).log(Level.SEVERE, null, ex);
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
