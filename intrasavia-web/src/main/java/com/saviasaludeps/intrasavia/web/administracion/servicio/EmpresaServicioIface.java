/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.administracion.servicio;

import com.saviasaludeps.intrasavia.web.administracion.bean.EmpresaBean;
import com.saviasaludeps.intrasavia.dominio.administracion.GnEmpresa;

/**
 *
 * @author raul-palacios
 */
public interface EmpresaServicioIface {
    
    void Accion(EmpresaBean bean);

    public GnEmpresa objetoConverter(GnEmpresa per);
}
