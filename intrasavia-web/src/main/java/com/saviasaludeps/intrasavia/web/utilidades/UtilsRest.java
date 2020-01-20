/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.utilidades;


import com.google.gson.JsonSyntaxException;
import com.saviasaludeps.intrasavia.dominio.webservices.Afiliado;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.primefaces.json.JSONException;
import org.primefaces.json.JSONObject;



/**
 *
 * @author Admin}
 */
public class UtilsRest {
    
    public static final String BASIC_AUTH = "cHJ1ZWJhOnBydWViYQ==";
    //url de pruebas
    //public static final String URL_AFILIADO_GET = "http://10.250.0.119/intrasavia-webservices/rest/afiliado/consultar-afiliado-largo/";
    public static final String URL_AFILIADO_GET = "http://localhost:8080/intrasavia-webservices/rest/afiliado/consultar-afiliado-largo/";
    
    public static Afiliado consultarUsuarioServicioGet(String TipoDocumento, String Documento) 
            throws JsonSyntaxException, IOException, Exception{
        JSONObject jsonObj ;
        Afiliado afiliado = new Afiliado();
        String httpURL  = URL_AFILIADO_GET.trim();
        int CODIGO_EXITO_RESPUESTA_SERVICIO = 1;
        try {
                URL url = new URL(httpURL + TipoDocumento + "/" + Documento);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setDoOutput(true);
                conn.setRequestProperty("Content-Type", "application/json");
                conn.setRequestProperty("Authorization", "Bearer " + BASIC_AUTH); 
                conn.setRequestProperty("Connection", "Keep-Alive");
                conn.setRequestMethod("GET");
                InputStreamReader read;
                conn.connect();
                try {
                    read = new InputStreamReader(conn.getInputStream(), "UTF-8");
                } catch (IOException exception) {
                    try{
                        read = new InputStreamReader(conn.getErrorStream(), "UTF-8");
                    }catch(UnsupportedEncodingException e){
                      throw e;
                    }
                }
                //Lectura por linea
                InputStream ins = conn.getInputStream();
                InputStreamReader isr = new InputStreamReader(ins);
                try (BufferedReader in = new BufferedReader(isr)) {
                    String inputLine;
                    if ((inputLine = in.readLine()) != null) {
                        inputLine = inputLine.replace("},{", "}\n{");
                        jsonObj = new JSONObject(inputLine);
                        int codigoRespuestaPeticion = jsonObj.getInt("codigoRespuesta");
                        JSONObject afiliadoEncontrado;
                        if(  codigoRespuestaPeticion  == CODIGO_EXITO_RESPUESTA_SERVICIO ){
                            try {
                                afiliadoEncontrado = jsonObj.getJSONObject("afiliado");
                                afiliado.setPrimerNombre(afiliadoEncontrado.getString("primerNombre"));
                                afiliado.setSegundoNombre(afiliadoEncontrado.getString("segundoNombre"));
                                afiliado.setPrimerApellido(afiliadoEncontrado.getString("primerApellido"));
                                afiliado.setSegundoApellido(afiliadoEncontrado.getString("segundoApellido"));
                                afiliado.setTipoDocumento(afiliadoEncontrado.getString("tipoDocumento"));

                                String pattern = "yyyy-MM-dd";
                                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
                                Date date = simpleDateFormat.parse(afiliadoEncontrado.getString("fechaNacimiento"));
                                afiliado.setFechaNacimiento(date);
                                afiliado.setDepartamentoEs(afiliadoEncontrado.getString("departamentoEs"));
                                afiliado.setCiudadDescripcion(afiliadoEncontrado.getString("ciudadDescripcion"));
                                afiliado.setEstadoAfiliadoDescripcion(afiliadoEncontrado.getString("estadoAfiliadoDescripcion"));                 
                                //afiliado.setSexoDescripcion( afiliadoEncontrado.getString("sexoDescripcion") == null ? "" : afiliadoEncontrado.getString("sexoDescripcion") );
                                afiliado.setCodigoSexo(afiliadoEncontrado.getString("sexoCodigo"));
                                
                                //afiliado.setZonaDescripcion( afiliadoEncontrado.getString("zonaDescripcion") == null ? "" : afiliadoEncontrado.getString("zonaDescripcion") );
                                afiliado.setCodigoZona(afiliadoEncontrado.getString("zonaCodigo"));
                                
                                afiliado.setContratoAfiliado(afiliadoEncontrado.getString("contratoAfiliado"));
                                afiliado.setEstadoAfiliadoCodigo(afiliadoEncontrado.getInt("estadoAfiliadoCodigo"));
                                afiliado.setEstadoAfiliadoDescripcion(afiliadoEncontrado.getString("estadoAfiliadoDescripcion"));
                                
                            } catch (ParseException | JSONException e) {
                                    throw e;
                            }
                        }
                    }
                }
        } catch (JsonSyntaxException | IOException ex) {
             throw ex;
        }
        return afiliado;
    }
}
