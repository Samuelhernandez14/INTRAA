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
import com.saviasaludeps.intrasavia.negocio.administracion.UbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsAdjuntoRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsAfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsNotificacionRemoto;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsSolicitudRemoto;
import com.saviasaludeps.intrasavia.web.externo.bean.SolicitudConsultaBean;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;


/**
 *
 * @author Fabian Coronel
 */
public class SolicitudConsultaServicioImpl extends AccionesBO implements SolicitudConsultaServicioIface {

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }
    
   
    private GsSolicitudRemoto getGsSolicitudRemoto() throws Exception {
        return (GsSolicitudRemoto) RemotoEJB.getEJBRemoto("GsSolicitudServicio", GsSolicitudRemoto.class.getName());
    }
    
    

    @Override
    public void Accion(SolicitudConsultaBean bean) {
        switch (bean.getAccion()) {
            case SolicitudConsultaBean.ACCION_BUSCAR_SOLICITUDES_SERVICE:
            case Url.ACCION_LISTAR:
                consultarServicios(bean);
                break;
            default:
                break;
        }
    }
    
    
     private void consultarServicios(SolicitudConsultaBean bean) {
        try { 
            if( bean.getParamConsulta().getFiltros() == null){
               bean.getParamConsulta().setFiltros(new HashMap<>());
            }
            bean.getParamConsulta().getFiltros().put("gsAfiliado.documentoTipo", bean.getObjeto().getGsAfiliado().getDocumentoTipo());
            bean.getParamConsulta().getFiltros().put("gsAfiliado.documentoNumeroConsulta",  bean.getObjeto().getGsAfiliado().getDocumentoNumero());
            bean.getParamConsulta().setParametroConsulta4(bean.getObjeto().getGsAfiliado().getFechaNacimiento());
            bean.getParamConsulta().setCantidadRegistros(getGsSolicitudRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getGsSolicitudRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

         
    @Override
    public void cargaInicial(SolicitudConsultaBean bean) {
        try {
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.TIPO_DOCUMENTO));        
        } catch (Exception ex) {
             bean.addError("Error carga inicial : "+ ex.getMessage());
        }
    }
    
}
