/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;


import com.saviasaludeps.intrasavia.negocio.historico.RelacionContratoRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.historico.bean.RelacionContratoBean;


/**
 *
 * @author Fabian Coronel
 */
public class RelacionContratoServicioImpl extends AccionesBO implements RelacionContratoServicioIface {

    
    
    private RelacionContratoRemoto getRelacionContratoRemoto() throws Exception {
        return (RelacionContratoRemoto) RemotoEJB.getEJBRemotoSumario("RelacionContratoServicio", RelacionContratoRemoto.class.getName());
    }

    @Override
    public void Accion(RelacionContratoBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                default:
                    break;
            }
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    private void listar(RelacionContratoBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getRelacionContratoRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getRelacionContratoRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
               System.out.println( "RelacionContratoServicioImpl.listar() - error(): " + e.getMessage() );
            bean.addError(e.getMessage());
        }
    }

   

}
