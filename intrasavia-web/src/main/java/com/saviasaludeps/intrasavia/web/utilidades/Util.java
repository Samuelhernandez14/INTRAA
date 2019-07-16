/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.utilidades;

/**
 *
 * @author ripalacios
 */
public class Util {

    public static String formatoNombreDirectorio(String input) {
        String output = input.toLowerCase().trim();
        String original = "áàäéèëíìïóòöúùuñÁÀÄÉÈËÍÌÏÓÒÖÚÙÜÑçÇ";
        String ascii = "aaaeeeiiiooouuunAAAEEEIIIOOOUUUNcC";
        for (int i = 0; i < original.length(); i++) {
            output = output.replace(original.charAt(i), ascii.charAt(i));
        }
        output = output.replace("_", "-").replace(" ", "-");
        output = output.replace("----", "-");
        output = output.replace("---", "-");
        output = output.replace("--", "-");
        return output;
    }

}
