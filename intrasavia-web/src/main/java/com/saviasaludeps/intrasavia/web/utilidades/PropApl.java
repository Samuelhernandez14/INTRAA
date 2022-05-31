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
    
    public static final int GN_RUTA_MANUALES_AYUDA = 1;
    
    public static final int RUTA_HISTORICOS = 1;
    public static final int RUTA_ADJUNTOS_CONTRATOS = 2;
    public static final int ID_ESTADO_PERMITIDO_ACTUALIZAR = 3;
    public static final int RUTA_ADJUNTOS_SOLICITUDES = 4;
    public static final int RUTA_SERVICIO_TOKEN = 5;
    public static final int RUTA_SERVICIO_CONSUMO_AFILIADO = 6;
    public static final int USUARIO_CONSUMO_SERVICIO_TOKEN = 7;
    public static final int PASSWORD_CONSUMO_SERVICIO_TOKEN = 8;
    public static final int RUTA_ADJUNTOS_GESTIONES = 44;
    
    public static final int SMTP_BASE_AUTH_USER = 9;
    public static final int SMTP_BASE_AUTH_PWD = 10;
    public static final int SMTP_BASE_HOST_NAME = 11;
    public static final int SMTP_BASE_HOST_PORT = 12;
    public static final int SMTP_BASE_SECURITY = 13;
    
    public static final int SMTP_WEB_AUTH_USER = 14;
    public static final int SMTP_WEB_AUTH_PWD = 15;
    public static final int SMTP_WEB_HOST_NAME = 16;
    public static final int SMTP_WEB_HOST_PORT = 17;
    public static final int SMTP_WEB_SECURITY = 18;
    
    public static final int SMS_REST_TIGO_URL = 19;
    public static final int SMS_REST_TIGO_COUNTRY = 20;
    public static final int SMS_REST_TIGO_USER = 21;
    public static final int SMS_REST_TIGO_PWD = 22;
    public static final int SMS_WS_TIGO_CONSUMO = 23;
    
    public static final int RUTA_ASEGURAMIENTO = 25;
    public static final int RUTA_ASEGURAMIENTO_CARGA_MASIVA_AFILIADOS = 28;
    public static final int RUTA_ASEGURAMIENTO_CARGA_MASIVA_NOVEDADES = 29;
    public static final int RUTA_ASEGURAMIENTO_REPORTES = 34;
    public static final int RUTA_ASEGURAMIENTO_VALIDACION_DERECHOS = 42;
    public static final int RUTA_CUENTAS_MEDICAS_REPORTES = 43;
    
    public static final int WS_USUARIO_TOKEN_CONCILIACION_FACTURA = 30;
    public static final int WS_CONTRASENA_TOKEN_CONCILIACION_FACTURA = 31;
    public static final int RUTA_SERVICIO_TOKEN_CONCILIACION_FACTURA = 32;
    public static final int RUTA_SERVICIO_CONCILIACION_FACTURA = 33;
    
    public static final int RUTA_ADJUNTOS_GESTION = 35;
    
    public static final int RUTA_MANUALES_AYUDA = 36;
    
    public static final int RUTA_ADJUNTOS_GESTIONES_CARGA_MASIVA = 45;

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
    
    public static PropApl getInstanceLimpiar() {
        propAplInstance = new PropApl();
        return propAplInstance;
    }
    
    public String get(int id){
        return hashConfiguraciones.get(id);
    }

}
