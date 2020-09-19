/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.utilidades;

import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.administracion.CalendarioRemoto;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author raul-palacios
 */
public class Validacion {
    
    public static boolean isNumerico(String cadena){
    	try {
            Integer.parseInt(cadena);
            return true;
    	} catch (NumberFormatException nfe){
            return false;
    	}
    }
    
    public static boolean validarFechaNacimientoPorHabeasData(Date fechaNacEncontrada, Date fechaNacPuesta){
        boolean esFechaValida ;      
        if (fechaNacEncontrada == null || fechaNacPuesta == null) {
            esFechaValida = false;
        } else {
            esFechaValida = fechaNacEncontrada.equals(fechaNacPuesta);
        }
        return esFechaValida;
    }
    
    //Validaciones para gestión de proyectos
    public static boolean validarAreaPersona(Persona persona, Area area){
        if (persona==null || area == null){
            return false;
        }
        return true;
    }
    
    //Validar que una tarea no retroceda en estado
    public static boolean validarEstadoTareaGestion(int estadoAnterior, int nuevoEstado) {
        switch (estadoAnterior) {
            case Tarea.ESTADO_CANCELADO :
                break;
            case Tarea.ESTADO_PENDIENTE :
                    return false;
            case Tarea.ESTADO_EN_PROCESO :
                if (nuevoEstado==Tarea.ESTADO_PENDIENTE)
                    return false;
                break;
            case Tarea.ESTADO_FINALIZADO :
                if (nuevoEstado==Tarea.ESTADO_PENDIENTE || nuevoEstado==Tarea.ESTADO_EN_PROCESO)
                    return false;
                break;
            case Tarea.ESTADO_SUSPENDIDO : 
                break;
        }
        return true;
    }
    
}
