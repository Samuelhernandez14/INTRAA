/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.dailys.servicio;

import com.saviasaludeps.intrasavia.web.dailys.bean.DailyRegistroBean;

/**
 *
 * @author AYPUERTA03-0347
 */
public interface DailyRegistroServicioIface {
    void Accion(DailyRegistroBean bean);
    /**
     *  Cargar filtros
     * @param bean
     */
    void cargaInial(DailyRegistroBean bean);
}
