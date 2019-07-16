/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.utilidades;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author raul-palacios
 */
public class PropApl {

    private static PropApl propAplInstance = null;
    private Properties dbProps = null;

    public PropApl() {
        InputStream is = ClassLoader.getSystemResourceAsStream("config/apl.properties");
//        InputStream is = getClass().getResourceAsStream("apl.properties");
        dbProps = new Properties();
        try {
            dbProps.load(is);
        }catch (IOException ex) {
            Logger.getLogger(PropApl.class.getName()).log(Level.SEVERE, null, ex);
        }
//        try {
//            String path = new java.io.File(".").getCanonicalPath();
//            String path2 = System.getProperty("user.dir");
//            Properties p = new Properties();
//            p.load(new FileReader(path + "/apl.properties"));
//            System.out.println("uno=" + p.getProperty("uno"));
//        } catch (FileNotFoundException ex) {
//            Logger.getLogger(PropApl.class.getName()).log(Level.SEVERE, null, ex);
//        } catch (IOException ex) {
//            Logger.getLogger(PropApl.class.getName()).log(Level.SEVERE, null, ex);
//        }
    }

    public static PropApl getInstance() {
        if (propAplInstance == null) {
            propAplInstance = new PropApl();
        }
        return propAplInstance;
    }

    public String get(String param) {
        String str = "";
        if (dbProps != null) {
            str = dbProps.getProperty(param);
            if (str == null) {
                str = "";
            }
        }
        return str;
    }

    public int getNumberValue(String param) {
        int value = 0;
        try {
            value = Integer.parseInt(get(param));
        } catch (NumberFormatException nf) {
        } catch (Exception e) {
        }

        return value;
    }

}
