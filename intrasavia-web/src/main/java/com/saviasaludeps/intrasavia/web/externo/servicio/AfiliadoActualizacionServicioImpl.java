/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.externo.servicio;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.web.externo.bean.AfiliadoActualizacionBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import org.primefaces.json.JSONArray;
import org.primefaces.json.JSONObject;

/**
 *
 * @author Fabian Coronel
 */
public class AfiliadoActualizacionServicioImpl extends AccionesBO implements AfiliadoActualizacionServicioIface {

      private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    @Override
    public void Accion(AfiliadoActualizacionBean bean) {
        switch (bean.getAccion()) {
            case AfiliadoActualizacionBean.ACCION_BUSCAR_AFILLIADO_SERVICE :
                consultarUsuarioServicio( obtenerUrlConexion(), "CC", "662301");
                break;
            default:
                break;
            }
    }

    @Override
    public void cargaInial(AfiliadoActualizacionBean bean) {
        try {
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.TIPO_DOCUMENTO));
        } catch (Exception ex) {
        }
    }
    
   
    private void consultarUsuarioServicio(String httpURL, String tipoIdentificacion, String identificacion){
        JSONObject jsonObj ;
        JSONObject objetoAfiliado;
        try {
                httpURL = httpURL.trim();
                URL url = new URL(httpURL);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setDoOutput(true);
                conn.setRequestProperty("Content-Type", "application/json");
                conn.setRequestProperty("Authorization", "Bearer " + obtenerTokenBasico()); 
                conn.setRequestProperty("Connection", "Keep-Alive");
                conn.setRequestMethod("GET");

                String jsonEntrada = "{\"tipoDocumento\":\"" + tipoIdentificacion + "\","
                        + "\"documento\":\"" + identificacion + "\"}";

                InputStreamReader read;

                int len = jsonEntrada.length();
                conn.connect();
                OutputStreamWriter outStr = new OutputStreamWriter(conn.getOutputStream());
                outStr.write(jsonEntrada, 0, len);
                outStr.flush();

                try {
                    read = new InputStreamReader(conn.getInputStream(), "UTF-8");
                } catch (IOException exception) {
                    try{
                        read = new InputStreamReader(conn.getErrorStream(), "UTF-8");
                    }catch(Exception e){
                        System.out.println("consultarUsuarioServicio()" + e.getMessage());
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
                        if (jsonObj.has("afiliados")) {
                            boolean existeAfiliado = !jsonObj.get("afiliados").equals(JSONObject.NULL);
                            if (existeAfiliado) {
                                JSONArray arrayAfiliado = (JSONArray) jsonObj.get("afiliados");
                                objetoAfiliado = arrayAfiliado.getJSONObject(0);
                                Gson gson = new Gson();
                                //afiliadoDto = gson.fromJson(objetoAfiliado.toString(), AfiliadoDto.class);
                                //afiliadoDto.setAfiliado(true);
                            }
                      
                        }
                    }
                }
        } catch (JsonSyntaxException | IOException ex) {
            System.out.println("consultarUsuarioServicio()" + ex.getMessage());
        }

    }
    
    private String obtenerUrlConexion(){
        return "http://10.250.0.99:8081/intrasavia-webservices/rest/afiliado/consultar-afiliado-largo";
    }
    
    private String obtenerTokenBasico(){
      return "cHJ1ZWJhOnBydWViYQ==";
    }

}
