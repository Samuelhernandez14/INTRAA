/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.gestion.seleccion.servicio;

import com.saviasaludeps.intrasavia.web.gestion.seleccion.bean.SelSolicitudBean;

/**
 *
 * @author AYPUERTA03-0347
 */
public interface SelSolicitudIface {

    public void cargaInicial(SelSolicitudBean bean);

    public void listar(SelSolicitudBean bean);
    
}
