/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.externo.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.web.externo.bean.AfiliadoActualizacionBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;

import com.saviasaludeps.intrasavia.dominio.webservices.Afiliado;
import com.saviasaludeps.intrasavia.web.utilidades.UtilsRest;
import com.saviasaludeps.intrasavia.dominio.externo.AfiliadoActualizacion;
import java.util.Date;

/**
 *
 * @author Fabian Coronel
 */
public class AfiliadoActualizacionServicioImpl extends AccionesBO implements AfiliadoActualizacionServicioIface {

      private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    @Override
    public void Accion(AfiliadoActualizacionBean bean) {
        switch (bean.getAccion()) {
            case AfiliadoActualizacionBean.ACCION_BUSCAR_AFILLIADO_SERVICE:
                consultarAfiliado(bean);
                break;
            default:
                break;
        }
    }
    
    
    private void consultarAfiliado(AfiliadoActualizacionBean bean) {
        Afiliado afiliado = UtilsRest.consultarUsuarioServicioGet(bean.getObjeto().getTipoDocumento(),
                bean.getObjeto().getNumeroDocumento());
        if (validacionFechaPorHabeasData(afiliado.getFechaNacimiento(),
                bean.getObjeto().getFechaNacimiento())) {
            bean.setHabilitarSeccionResultados(true);
            castEntidadAfiliado(afiliado, bean);
        } else {
            bean.setHabilitarSeccionResultados(false);
            bean.addMensaje("Los datos proporcionados no arrojan resultados.");
        }
    }
    
    private boolean validacionFechaPorHabeasData(Date fechaNacEncontrada, Date FechaNacPuesta){
        boolean esFechaValida = true;
        if( ! fechaNacEncontrada.equals(FechaNacPuesta) ){
            esFechaValida = false;
        }
        return esFechaValida;
    }
            
            
    @Override
    public void cargaInial(AfiliadoActualizacionBean bean) {
        try {
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.TIPO_DOCUMENTO));
        } catch (Exception ex) {
        }
    }
    
    private void  castEntidadAfiliado(Afiliado afiliadoService, AfiliadoActualizacionBean bean){
       
        AfiliadoActualizacion  afiliado = bean.getObjeto();
        afiliado.setPrimerNombre(afiliadoService.getPrimerNombre());
        afiliado.setSegundoNombre(afiliadoService.getSegundoNombre());
        afiliado.setPrimerApellido(afiliadoService.getPrimerApellido());
        afiliado.setSegundoApellido(afiliadoService.getSegundoApellido());

        afiliado.setFechaNacimiento(afiliadoService.getFechaNacimiento());
        afiliado.setDepartamentoAfiliacion(afiliadoService.getDepartamentoEs());
        afiliado.setMunicipioAfiliacion(afiliadoService.getCiudadDescripcion());
        afiliado.setEstadoAfiliacion(afiliadoService.getEstadoAfiliadoDescripcion());
        
     }
    
}
