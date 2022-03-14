/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.gestion.GpSprint;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.negocio.gestion.GpSprintRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.SolicitudRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.GpSprintBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;

/**
 *
 * @author sgiraldov
 */
public class GpSprintServicioImpl extends AccionesBO implements GpSprintServicioIface {
    
    private GpSprintRemoto getGpSprintRemoto() throws Exception {
        return (GpSprintRemoto) RemotoEJB.getEJBRemoto("GpSprintServicio", GpSprintRemoto.class.getName());
    }
    
    private SolicitudRemoto getSolicitudRemoto() throws Exception {
        return (SolicitudRemoto) RemotoEJB.getEJBRemoto("SolicitudServicio", SolicitudRemoto.class.getName());
    }

    @Override
    public void Accion(GpSprintBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    ver(bean);
                    break;
                case Url.ACCION_CREAR:
                    crear(bean);
                    break;
                case Url.ACCION_GUARDAR:
                    guardar(bean);
                    break;
                case Url.ACCION_EDITAR:
                    editar(bean);
                    break;
                case Url.ACCION_MODIFICAR:
                    modificar(bean);
                    break;
                case Url.ACCION_BORRAR:
                    borrar(bean);
                    break;
                default:
                    break;
            }
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    @Override
    public void cargaInial(GpSprintBean bean) {
    }
    
    private void listar(GpSprintBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getGpSprintRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getGpSprintRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError("Hubo un error listando, favor contactar con el administrador");
        }
    }
    
    private void crear(GpSprintBean bean) {
        try {
            bean.setObjeto(new GpSprint());
            bean.getObjeto().setGpSolicitudesList(new ArrayList<>());
        } catch (Exception e) {
            bean.addError("Hubo un fallo al crear");
        }
    }
    
    private void editar(GpSprintBean bean) {
        try {
            bean.setObjeto(getGpSprintRemoto().consultar(bean.getObjeto().getId()));
            bean.getObjeto().setGpSolicitudesList(getSolicitudRemoto().getListaPorIdSprint(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError("Hubo un error al editar");
        }
        
    }
    
    private void ver(GpSprintBean bean) {
        try {
            bean.setObjeto(getGpSprintRemoto().consultar(bean.getObjeto().getId()));
            bean.getObjeto().setGpSolicitudesList(getSolicitudRemoto().getListaPorIdSprint(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError("Hubo un error al editar");
        }
    }
    
    private void guardar(GpSprintBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            bean.getObjeto().setId(getGpSprintRemoto().insertar(bean.getObjeto()));
            for (Solicitud solicitud : bean.getObjeto().getGpSolicitudesList()) {
                solicitud.setGpSprintId(bean.getObjeto());
                bean.auditoriaModificar(solicitud);
                getSolicitudRemoto().actualizarSprint(solicitud);
            }
            bean.addMensaje("Se guardo exitosamente");
        } catch (Exception e) {
            bean.addError("Hubo un fallo al guardar, favor contactar al adminitrador");
        }
    }
    
    private void modificar(GpSprintBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getGpSprintRemoto().actualizar(bean.getObjeto());
            for (Solicitud solicitud : bean.getObjeto().getGpSolicitudesList()) {
                solicitud.setGpSprintId(bean.getObjeto());
                bean.auditoriaModificar(solicitud);
                getSolicitudRemoto().actualizarSprint(solicitud);
            }
            bean.addMensaje("La modifición fue exitosa");
        } catch (Exception e) {
            bean.addError("Hubo un fallo al modificar, favor contactar al administrador");
        }
    }
    
    private void borrar(GpSprintBean bean) {
        try {
            getGpSprintRemoto().eliminar(bean.getObjeto().getId());
            bean.addMensaje("Se elimino correctamente el sprint");
        } catch (Exception e) {
            bean.addError("Hubo un fallo al borrar, favor contactar al adminitrador");
        }
    }

    @Override
    public void listarSolicitudes(GpSprintBean bean) {
        try {
            bean.getParamConsulta2().setCantidadRegistros(getSolicitudRemoto().consultarCantidadListaParaSprint(bean.getParamConsulta2()));
            bean.setListaSolicitudes(getSolicitudRemoto().consultarListaParaSprint(bean.getParamConsulta2()));
        } catch (Exception e) {
            bean.addError("Hubo un fallo al listar solicitudes, favor contactar al adminitrador");
        }
    }

    @Override
    public void eliminarSolicitud(GpSprintBean bean) {
        try {
            bean.getSolicitud().setGpSprintId(null);
            getSolicitudRemoto().actualizarSprint(bean.getSolicitud());
            bean.addMensaje("Se elimino correctamente la solicitud");
        } catch (Exception e) {
            bean.addError("Hubo un fallo al eliminar la solicitud, favor comunicarse con el adminitrador");
        }
    }
    
}
