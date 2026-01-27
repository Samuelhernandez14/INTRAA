/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.gestion.seleccion.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestroTipo;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.GpSprintRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.SolicitudHistoricoRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.SolicitudRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.SistemaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.seleccion.bean.SelSolicitudBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author AYPUERTA03-0347
 */
public class SelSolicitudImpl extends AccionesBO implements SelSolicitudIface {

    // Remotos
    public final static int ESTADO_MAE_AUTORIZADO = 128;
    public final static int ESTADO_MAE_CANCELADO = 485;

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }

    private SolicitudRemoto getSolicitudRemoto() throws Exception {
        return (SolicitudRemoto) RemotoEJB.getEJBRemoto("SolicitudServicio", SolicitudRemoto.class.getName());
    }

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    private SistemaRemoto getSistemaRemoto() throws Exception {
        return (SistemaRemoto) RemotoEJB.getEJBRemoto("SistemaServicio", SistemaRemoto.class.getName());
    }

    private SolicitudHistoricoRemoto getSolicitudHistoricoRemoto() throws Exception {
        return (SolicitudHistoricoRemoto) RemotoEJB.getEJBRemoto("SolicitudHistoricoServicio", SolicitudHistoricoRemoto.class.getName());
    }

    private GpSprintRemoto getGpSprintRemoto() throws Exception {
        return (GpSprintRemoto) RemotoEJB.getEJBRemoto("GpSprintServicio", GpSprintRemoto.class.getName());
    }

    private AreaRemoto getAreaRemoto() throws Exception {
        return (AreaRemoto) RemotoEJB.getEJBRemoto("AreaServicio", AreaRemoto.class.getName());
    }

    //Metodos
    @Override
    public void cargaInicial(SelSolicitudBean bean) {
        try {
            //Carga personas
            HashMap<Integer, Persona> hashPersonas = new HashMap();
            List<Persona> listaPersonas = new ArrayList();
            for (Persona persona : getPersonaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId(), Persona.MODULO_SOLICITUDES_DESARROLLO)) {
                if (persona.getMaeEstado() == Persona.ESTADO_MAE_ACTIVO) {
                    hashPersonas.put(persona.getId(), persona);
                    listaPersonas.add(persona);
                }
            }
            bean.setListaPersonas(listaPersonas);
            bean.setHashPersonas(hashPersonas);
            //Carga estadoSolicitudGestion
            bean.setListaTipoEstadoSolicitud(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.GES_SOL_TIPO_ESTADO_SOLICITUD));
            bean.setHashTipoEstadoSolicitud(getMaestroRemoto().consultarHashPorTipo(GnMaestroTipo.GES_SOL_TIPO_ESTADO_SOLICITUD));
            //Carga Sistemas
            HashMap<Integer, Sistema> hashSistemas = new HashMap();
            List<Sistema> listaSistemas = getSistemaRemoto().consultarTodos(bean.getConexion().getEmpresa().getId());
            for (Sistema sistema : listaSistemas) {
                hashSistemas.put(sistema.getId(), sistema);
            }
            bean.setHashSistemas(hashSistemas);
            bean.setListaSistemas(listaSistemas);
            bean.setSprints(getGpSprintRemoto().listarTodos());
        } catch (Exception ex) {
            bean.addError("Error en carga inicial: " + ex.getMessage());
        }
    }

    @Override
    public void listar(SelSolicitudBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getSolicitudRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getSolicitudRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception ex) {
            bean.addError(ex.getMessage());

        }
    }

}
