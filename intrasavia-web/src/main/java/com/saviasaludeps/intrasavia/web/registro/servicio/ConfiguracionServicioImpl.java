/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.registro.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestroTipo;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.GpConfiguracion;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.GpConfiguracionRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.registro.bean.ConfiguracionBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.Date;
import java.util.HashMap;

/**
 *
 * @author Jaime Andres Olarte
 */
public class ConfiguracionServicioImpl extends AccionesBO implements ConfiguracionServicioIface {
    
    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }

    private AreaRemoto getAreaRemoto() throws Exception {
        return (AreaRemoto) com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB.getEJBRemoto("AreaServicio", AreaRemoto.class.getName());
    }
    
    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }
    
    private GpConfiguracionRemoto getGpConfiguracionRemoto() throws Exception {
        return (GpConfiguracionRemoto) RemotoEJB.getEJBRemoto("GpConfiguracionServicio", GpConfiguracionRemoto.class.getName());
    }

    @Override
    public void Accion(ConfiguracionBean bean) {
        if (super.ValidarSesion(bean)) {
            bean.getObjeto().setEmpresa(bean.getConexion().getEmpresa());
            switch (bean.getAccion()) {
                case Url.ACCION_MODIFICAR:
                    modificar(bean);
                    break;
            }
        }
    }

    @Override
    public void cargaInial(ConfiguracionBean bean) {
        try {
            bean.setObjeto(getPersonaRemoto().consultarPorUsuario(bean.getConexion().getUsuario().getId()));
            
            if (bean.getObjeto() == null) {
                bean.addError("El usuario de sessión no tiene una persona asignada y no puede actualizar la información.");
                return;
            }
            
            bean.setListaSedes(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.REG_SEDES));
            bean.setListaCargos(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.REG_CARGO));
            bean.setListaAreas(getAreaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId()));
            bean.setHashAreas(new HashMap());
            
            for (Area area : bean.getListaAreas()) {
                bean.getHashAreas().put(area.getId(), area);
            }           
            Area area = bean.getHashAreas().get(bean.getObjeto().getArea().getId());
            bean.getObjeto().setArea(area);
            
            if (bean.getObjeto().getListaGpConfiguracion().size() == 0) {
                bean.getObjeto().setGpConfiguracion(new GpConfiguracion());
            } else {
                for (GpConfiguracion item : bean.getObjeto().getListaGpConfiguracion()) {
                    bean.getObjeto().setGpConfiguracion(item);
                    break;
                }
            }
            
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.GN_TIPO_DOCUMENTO));
        } catch (Exception ex) {
        }
    }
    
    private void modificar(ConfiguracionBean bean) {
        try {            
            bean.auditoriaModificar(bean.getObjeto());
            bean.getObjeto().setNombreCompleto(bean.getObjeto().getNombres().trim().concat(" ").concat(bean.getObjeto().getApellidos().trim()));
            getPersonaRemoto().actualizar(bean.getObjeto());
            
            if (bean.getObjeto().getGpConfiguracion().getId() == null) {
                bean.getObjeto().getGpConfiguracion().setPersona(new Persona(bean.getObjeto().getId()));
                bean.getObjeto().getGpConfiguracion().setUsuarioCrea(bean.getObjeto().getUsuarioModifica());
                bean.getObjeto().getGpConfiguracion().setTerminalCrea(bean.getObjeto().getTerminalModifica());
                bean.getObjeto().getGpConfiguracion().setFechaHoraCrea(new Date());
                bean.getObjeto().getGpConfiguracion().setId(getGpConfiguracionRemoto().insertar(bean.getObjeto().getGpConfiguracion()));
            } else {
                bean.getObjeto().getGpConfiguracion().setUsuarioModifica(bean.getObjeto().getUsuarioModifica());
                bean.getObjeto().getGpConfiguracion().setTerminalModifica(bean.getObjeto().getTerminalModifica());
                bean.getObjeto().getGpConfiguracion().setFechaHoraModifica(new Date());
                getGpConfiguracionRemoto().actualizar(bean.getObjeto().getGpConfiguracion());
            }            
            
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
}
