/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.utilidades;

/**
 *
 * @author jyperez
 */
public class ReporteHilo extends Thread {
    
    public static final int CARGA_NUEVOS_AFILIADOS = 1;
    public static final int CARGA_NOVEDADES = 2;
    
    public final static int ESTADO_EN_PROCESO = 1;
    public final static int ESTADO_PROCESADO = 2;
    public final static int ESTADO_RECHAZADO = 3;
    
    private int tipoCarga;
    
    ReporteHilo() {
        
    }
    
    
    @Override
    public void run() {
        /*if (tipoCarga == CARGA_AFILIADOS) {
            cargaAfiliados();
        } else if (tipoCarga == CARGA_NOVEDADES) {
            cargaNovedades();
        }*/
    }
    
}
