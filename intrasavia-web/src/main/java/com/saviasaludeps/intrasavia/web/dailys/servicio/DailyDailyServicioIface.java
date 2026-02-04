/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.dailys.servicio;

import com.saviasaludeps.intrasavia.web.dailys.bean.DailyDailyBean;

/**
 *
 * @author AYPUERTA03-0347
 */
public interface DailyDailyServicioIface {

    void Accion(DailyDailyBean bean);
    
    void cargaInial(DailyDailyBean bean);

    // Devuelve true si la fecha es hábil (no está marcada como no hábil en el calendario)
    boolean esDiaHabil(java.util.Date fecha);
}
