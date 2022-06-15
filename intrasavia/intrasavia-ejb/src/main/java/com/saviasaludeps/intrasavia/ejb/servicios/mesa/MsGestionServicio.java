/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.mesa;

import com.saviasaludeps.intrasavia.dominio.mesa.MsGestion;
import com.saviasaludeps.intrasavia.dominio.mesa.MsSolicitud;
import com.saviasaludeps.intrasavia.dominio.mesa.MsTiket;
import com.saviasaludeps.intrasavia.ejb.entidades.MsGestiones;
import com.saviasaludeps.intrasavia.ejb.entidades.MsSolicitudes;
import com.saviasaludeps.intrasavia.ejb.entidades.MsTikets;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.mesa.MsGestionRemoto;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author sgiraldov
 */
@Stateless
@Remote(MsGestionRemoto.class)
public class MsGestionServicio extends GenericoServicio implements MsGestionRemoto {

    @Override
    public int insertar(MsGestion obj) throws Exception {
        int _id = 0;
        try {
            _id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(_id);
        } catch (NoResultException e) {
            _id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return _id;
    }

    @Override
    public MsGestion eliminar(int id) throws Exception {
        MsGestion obj = null;
        try {
            MsGestiones ent = getEntityManager().find(MsGestiones.class, id);
            if (ent != null){
                obj = castEntidadNegocio(ent);
                getEntityManager().remove(ent);
            }        
        } catch (NoResultException e) {
            Exception(ACTUALIZAR, e);
        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
        return obj;
    }

    @Override
    public List<MsGestion> listaPorIdSolicitud(int idSolicitud) throws Exception {
        List<MsGestion> listaResultados = new ArrayList();
        try {
            String strQuery = "FROM MsGesstiones p "
                    + "WHERE p.msSolicitudesId.id = " + idSolicitud
                    + "ORDER BY p.id DESC";
                        
            List<MsGestiones> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (MsGestiones gestion : list){
                listaResultados.add(castEntidadNegocio(gestion));
            }
        } catch (NoResultException e){
            listaResultados = new ArrayList();
        }catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally{
            cerrarEntityManager();
        }
        return listaResultados;
    }
    
    private MsGestion castEntidadNegocio(MsGestiones entidad) {
        MsGestion negocio = new MsGestion();
        negocio.setId(entidad.getId());
        negocio.setMsSolicitudId(new MsSolicitud(entidad.getMsSolicitudesId().getId()));
        if (entidad.getMsTiketsId() != null) {
            negocio.setMsTiketId(new MsTiket(entidad.getMsTiketsId().getId()));
        }
        negocio.setPublica(entidad.getPublica());
        negocio.setDescripcion(entidad.getDescripcion());
        //Auditoria
        negocio.setUsuarioCrea(entidad.getUsuarioCrea());
        negocio.setTerminalCrea(entidad.getTerminalCrea());
        negocio.setFechaHoraCrea(entidad.getFechaHoraCrea());
        return negocio;
    }
    
    private MsGestiones castNegocioEntidad(MsGestion negocio) {
        MsGestiones entidad = new MsGestiones();
        entidad.setId(negocio.getId());
        entidad.setMsSolicitudesId(new MsSolicitudes(negocio.getMsSolicitudId().getId()));
        if (negocio.getMsTiketId() != null) {
            entidad.setMsTiketsId(new MsTikets(negocio.getMsTiketId().getId()));
        }
        entidad.setPublica(negocio.isPublica());
        entidad.setDescripcion(negocio.getDescripcion());
        //Auditoria
        entidad.setUsuarioCrea(negocio.getUsuarioCrea());
        entidad.setTerminalCrea(negocio.getTerminalCrea());
        entidad.setFechaHoraCrea(negocio.getFechaHoraCrea());
        return entidad;
    }
    
}
