/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.utilidades;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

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
    
    public static String calcularEdad(Date fechaNacimientoIn){
        String edad = "";
        Date fechaNacimiento ;
        try {
            if (fechaNacimientoIn != null) {
                fechaNacimiento = new SimpleDateFormat("yyyy-MM-dd").parse(fechaNacimientoIn.toString());
                Calendar fechaNac = Calendar.getInstance();
                Calendar fechaAct = Calendar.getInstance();
                fechaNac.setTime(fechaNacimiento);
                int anio = fechaAct.get(Calendar.YEAR) - fechaNac.get(Calendar.YEAR);
                int mes = fechaAct.get(Calendar.MONTH) - fechaNac.get(Calendar.MONTH);
                int dia = fechaAct.get(Calendar.DATE) - fechaNac.get(Calendar.DATE);
                if (mes < 0 || (mes == 0 && dia < 0)) {
                    anio--;
                }
                if (anio == 0) {
                    if (mes == 0) {
                        if (dia > 0) {
                            edad = String.valueOf(dia) + " Dias";
                        }
                    } else {
                        edad = String.valueOf(mes) + " Meses";
                    }
                } else {
                    edad = String.valueOf(anio) + " Años";
                }
            }
        } catch (ParseException e) {
        }
        return edad;
    }

}
