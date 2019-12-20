/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.recobrostutela.servicio;

import com.saviasaludeps.intrasavia.web.recobrostutela.bean.RecobrosTutelaBean;



/**
 *
 * @author raul-palacios
 */
public interface RecobrosTutelaServicioIface {
    void Accion(RecobrosTutelaBean bean);
    
    /**
     * Carga inicial de información
     * @param bean 
     */
    void cargaInial(RecobrosTutelaBean bean);
    
}
