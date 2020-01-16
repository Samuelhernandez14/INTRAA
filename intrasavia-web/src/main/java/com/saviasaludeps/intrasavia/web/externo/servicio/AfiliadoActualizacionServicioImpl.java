/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.externo.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.externo.AfiliadoActualizacionRemoto;
import com.saviasaludeps.intrasavia.web.externo.bean.AfiliadoActualizacionBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;

import com.saviasaludeps.intrasavia.dominio.webservices.Afiliado;
import com.saviasaludeps.intrasavia.web.utilidades.UtilsRest;
import com.saviasaludeps.intrasavia.dominio.externo.AfiliadoActualizacion;
import com.saviasaludeps.intrasavia.negocio.administracion.UbicacionRemoto;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class AfiliadoActualizacionServicioImpl extends AccionesBO implements AfiliadoActualizacionServicioIface {

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }
    
    private AfiliadoActualizacionRemoto getAfiliadoActualizacionRemoto() throws Exception {
        return (AfiliadoActualizacionRemoto) RemotoEJB.getEJBRemoto("AfiliadoActualizacionServicio", AfiliadoActualizacionRemoto.class.getName());
    }
     
    private UbicacionRemoto getUbicacionRemoto() throws Exception {
        return (UbicacionRemoto) RemotoEJB.getEJBRemoto("UbicacionServicio", UbicacionRemoto.class.getName());
    }

    @Override
    public void Accion(AfiliadoActualizacionBean bean) {
        switch (bean.getAccion()) {
            case AfiliadoActualizacionBean.ACCION_BUSCAR_AFILLIADO_SERVICE:
                consultarAfiliado(bean);
                break;
            case AfiliadoActualizacionBean.ACCION_GUARDAR_AFILIADO_SERVICE:
                //validarExistenciaAfiliadoActualizado(bean);
                guardarAfiliado(bean);
                break;
            default:
                break;
        }
    }

    private void guardarAfiliado(AfiliadoActualizacionBean bean) {
        try {
            bean.getObjeto().setTerminalCrea(bean.getIpTerminalCrea());
            bean.getObjeto().setUsuarioCrea(bean.getUserCrea());
            bean.getObjeto().setFechaHoraCrea(new Date());
            getAfiliadoActualizacionRemoto().insertar( bean.getObjeto()) ;
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError("Error al guardar un afiliado :" + e.getMessage());
        }
    }
    
    
    private boolean validarExistenciaAfiliadoActualizado(AfiliadoActualizacionBean bean) {
        boolean existeAfiliadoActualizado = false;
        try {
            asignarParametroConsulta(bean);
            List<AfiliadoActualizacion> afiliadoActualidado = getAfiliadoActualizacionRemoto().consultarLista(bean.getParamConsulta());
            existeAfiliadoActualizado = afiliadoActualidado.size() > 0;
        } catch (Exception e) {
            bean.addError("Error al verificar existencia afiliado actualizado :" + e.getMessage());
        }
        return existeAfiliadoActualizado;
    }
    
    private void asignarParametroConsulta(AfiliadoActualizacionBean bean){
      bean.getParamConsulta().getFiltros().put("contratoAfiliado", bean.getObjeto().getContratoAfiliado() );
      bean.getParamConsulta().getFiltros().put("observacion", bean.getObjeto().getObservacion() );
    }
    
    
    private void consultarAfiliado(AfiliadoActualizacionBean bean) {
        try {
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
        } catch (Exception e) {
            bean.addError("Error consultar afiliado : "+ e.getMessage());
        }
    }
    
    private boolean validacionFechaPorHabeasData(Date fechaNacEncontrada, Date FechaNacPuesta){
        boolean esFechaValida = true;
        
        if (fechaNacEncontrada == null || FechaNacPuesta == null) {
            esFechaValida = false;
        } else {
            if (!fechaNacEncontrada.equals(FechaNacPuesta)) {
                esFechaValida = false;
            }
        }
        
        return esFechaValida;
    }
            
            
    @Override
    public void cargaInial(AfiliadoActualizacionBean bean) {
        try {
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setUbicaciones(getUbicacionRemoto().consultarHijos(2));
            bean.setUbicacionesRecursiva(getUbicacionRemoto().consultarMunicipios());
            
        } catch (Exception ex) {
             bean.addError("Error carga inicial : "+ ex.getMessage());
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
        afiliado.setContratoAfiliado(afiliadoService.getContratoAfiliado());
        afiliado.setZona(afiliadoService.getZonaDescripcion());
        afiliado.setCodigoZona(afiliadoService.getCodigoZona());
        afiliado.setContratoAfiliado(afiliadoService.getContratoAfiliado());
        afiliado.setCodigoSexo(afiliadoService.getCodigoSexo());
        afiliado.setDescripcionSexo(afiliadoService.getSexoDescripcion());
     }
    
}
