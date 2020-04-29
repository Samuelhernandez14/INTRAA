/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.utilidades;

import com.saviasaludeps.intrasavia.negocio.administracion.ConfiguracionRemoto;
import java.util.HashMap;

/**
 *
 * @author raul-palacios
 */
public class PropApl {
    
    private ConfiguracionRemoto getConfiguracionRemoto() throws Exception {
        return (ConfiguracionRemoto) RemotoEJB.getEJBRemoto("ConfiguracionServicio", ConfiguracionRemoto.class.getName());
    }

    private static PropApl propAplInstance = null;
    private HashMap <Integer, String> hashConfiguraciones = new HashMap();
    
    public static final int RUTA_HISTORICOS = 1;
    public static final int RUTA_ADJUNTOS_CONTRATOS = 2;
    public static final int ID_ESTADO_PERMITIDO_ACTUALIZAR = 3;
    public static final int RUTA_ADJUNTOS_SOLICITUDES = 4;
    public static final int RUTA_SERVICIO_TOKEN = 5;
    public static final int RUTA_SERVICIO_CONSUMO_AFILIADO = 6;
    public static final int USUARIO_CONSUMO_SERVICIO_TOKEN = 7;
    public static final int PASSWORD_CONSUMO_SERVICIO_TOKEN = 8;
    
    
    public static final int RUTA_ASEGURAMIENTO = 25;

    public PropApl() {
        try {
            hashConfiguraciones = getConfiguracionRemoto().consultarHash();
        } catch (Exception ex) {
            hashConfiguraciones = new HashMap();
        }
    }

    public static PropApl getInstance() {
        if (propAplInstance == null) {
            propAplInstance = new PropApl();
        }
        return propAplInstance;
    }
    
    public String get(int id){
        return hashConfiguraciones.get(id);
    }

}
