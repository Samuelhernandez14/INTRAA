/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.utilidades;

/**
 *
 * @author Admin
 */
public class Util {
    
    public static String convertirArrayToString(String[] array, String separador){				
	String result = "";
        if (array.length > 0) {
            StringBuilder sb = new StringBuilder();
            for (String s : array) {
                sb.append(s).append(separador);
            }
            result = sb.deleteCharAt(sb.length() - 1).toString();
        }
        return result;
    }
}
