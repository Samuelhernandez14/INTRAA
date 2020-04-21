/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.UbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PortabilidadRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PrestadoresRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.SedeRemoto;
import com.saviasaludeps.intrasavia.web.aseguramiento.bean.AfiliadosBean;
import com.saviasaludeps.intrasavia.web.aseguramiento.bean.PortabilidadBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.primefaces.component.importenum.EnumHashMap;

/**
 *
 * @author Jaime Andres Olarte
 */
public class PortabilidadServicioImpl extends AccionesBO implements PortabilidadServicioIface {
    
    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }
    
    private PortabilidadRemoto getPortabilidadRemoto() throws Exception {
        return (PortabilidadRemoto) RemotoEJB.getEJBRemoto(("PortabilidadServicio"), PortabilidadRemoto.class.getName());
    }
    
    private UbicacionRemoto getUbicacionRemoto() throws Exception {
        return (UbicacionRemoto) RemotoEJB.getEJBRemoto(("UbicacionServicio"), UbicacionRemoto.class.getName());
    }
    
    private PrestadoresRemoto getPrestadoresRemoto() throws Exception {
        return (PrestadoresRemoto) RemotoEJB.getEJBRemoto("PrestadoresServicio", PrestadoresRemoto.class.getName());
    }

    @Override
    public void Accion(PortabilidadBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
            }
        }
    }

    @Override
    public void cargaInial(PortabilidadBean bean) {
        try {
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setListaTiposGenero(getMaestroRemoto().consultarPorTipo(Maestro.SEXO));
            bean.setHashTiposGenero(getMaestroRemoto().consultarHashPorTipo(Maestro.SEXO));
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setHashMapMunicipio(getUbicacionRemoto().consultarMunicipios());
            bean.setUbicaciones(getUbicacionRemoto().consultarHijosSegunIdPadreCobertura(PortabilidadBean.IDENTIFICADOR_DEPARTAMENTO_POR_DEFECTO));
            bean.setListCntPrestadorSedes(getPrestadoresRemoto().consultarListaSedes(PortabilidadBean.IDENTIFICADOR_DIVIPOLA_POR_DEFECTO));
            bean.setListaEstadosAfiliacion(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_ESTADO_AFILIACION));
            bean.setHashEstadoPortabilidad(new HashMap<Integer, String>());            
            bean.getHashEstadoPortabilidad().put(1, "En Trámite");
            bean.getHashEstadoPortabilidad().put(2, "Aprobada");
            bean.getHashEstadoPortabilidad().put(3, "Rechazada");
            bean.getHashEstadoPortabilidad().put(4, "Cancelada x Usuario");
            bean.getHashEstadoPortabilidad().put(5, "Finalizada");
            bean.setHashOrigenPortabilidad(new HashMap<Integer, String>());
            bean.getHashOrigenPortabilidad().put(1, "Correo Electrónico");
            bean.getHashOrigenPortabilidad().put(2, "Telefónica");
            bean.getHashOrigenPortabilidad().put(3, "Página web");
            bean.getHashOrigenPortabilidad().put(4, "Solicitud Personal");
            bean.setHashTipoPortabilidad(new HashMap<Integer, String>());
            bean.getHashTipoPortabilidad().put(1, "Transitoria");
            bean.getHashTipoPortabilidad().put(2, "Temporal");
            bean.getHashTipoPortabilidad().put(3, "Permenente");
            
        } catch (Exception ex) {
            Logger.getLogger(PortabilidadServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private void listar(PortabilidadBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getPortabilidadRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getPortabilidadRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

}
