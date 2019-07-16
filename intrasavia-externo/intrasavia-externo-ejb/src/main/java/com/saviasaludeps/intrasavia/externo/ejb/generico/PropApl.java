/*
 * PropApl.java
 *
 * Created on 11 de Septiembre de 2015
 */

package com.saviasaludeps.intrasavia.externo.ejb.generico;

import java.io.InputStream;
import java.util.Properties;


/**
 * @author rpalacic
 * 
 */ 
public class PropApl {
    private static PropApl propAplInstance = null;
    private Properties dbProps = null;
    
    private PropApl() {
        InputStream is = getClass().getResourceAsStream("/com/saviasaludeps/wssavia/config/apl.properties");
        dbProps = new Properties();
        try {
            dbProps.load(is);
        }catch (Exception e) {
            Log.getInstance().error("Carga de Propiedades", "No se puede leer el archivo de propiedades apl.properties", e);
        }
    }
    public static PropApl getInstance() { 
        if (propAplInstance==null) {
            propAplInstance = new PropApl();
        }
        return propAplInstance;
    }
    
    /**
     * Obtiene el valor de un parámetro
     * @param param
     * @return 
     */
    public String get(String param){
        if (dbProps==null){
            return ""; 
        }
        String str = dbProps.getProperty(param);
        if (str==null) {
            str="";
        }
        return str; 
    }
    
}
