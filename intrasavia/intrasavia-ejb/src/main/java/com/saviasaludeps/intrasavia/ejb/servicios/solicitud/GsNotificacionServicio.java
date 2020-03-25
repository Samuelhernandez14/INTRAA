/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.solicitud;

import com.saviasaludeps.intrasavia.dominio.solicitud.GsNotificacion;
import com.saviasaludeps.intrasavia.ejb.entidades.GsNotificaciones;
import com.saviasaludeps.intrasavia.ejb.entidades.GsSolicitudes;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsNotificacionRemoto;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author Jaime Andres Olarte
 */
@Stateless
@Remote(GsNotificacionRemoto.class)
@Local(GsNotificacionLocal.class)
public class GsNotificacionServicio extends GenericoServicio implements GsNotificacionLocal, GsNotificacionRemoto{
    
    @Override
    public int insertar(GsNotificacion notificacion) throws Exception {
        int id = 0;
        try {
            id = (int) getEntityManager().merge(castNegocioEntidad(notificacion)).getId();
            notificacion.setId(id);
        } catch (NoResultException e) {
            id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return id;
    }

    @Override
    public void actualizar(GsNotificacion obj) throws Exception {
        try {
            int id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(id);
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public GsNotificacion eliminar(int id) throws Exception {
        GsNotificacion obj = null;
        try {
            GsNotificaciones ent = getEntityManager().find(GsNotificaciones.class, id);
            if (ent != null) {
                obj = castEntidadNegocio(ent);
                getEntityManager().remove(ent);
            }
        } catch (NoResultException e) {
            obj = null;
        } catch (Exception e) {
            Exception(ELIMINAR, e);
        } finally {
            cerrarEntityManager();
        }
        return obj;
    }
    
    public static GsNotificaciones castNegocioEntidad(GsNotificacion obj) {
        GsNotificaciones per = new GsNotificaciones();
        per.setId(obj.getId());
        per.setGsSolicitudesId(new GsSolicitudes());
        per.getGsSolicitudesId().setId(obj.getGsSolicitudesId().getId());
        per.setDetalle(obj.getDetalle());
        per.setEncabezado(obj.getEncabezado());
        per.setEstado(obj.getEstado());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        per.setTipo(obj.getTipo());
        
        return per;
    }
    
    public static GsNotificacion castEntidadNegocio(GsNotificaciones obj) {
        GsNotificacion gsNotificacion = new GsNotificacion();
        
        return gsNotificacion;
    }
}
