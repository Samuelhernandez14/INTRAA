/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.mesa;

import com.saviasaludeps.intrasavia.dominio.mesa.MsAdjunto;
import com.saviasaludeps.intrasavia.dominio.mesa.MsAdjuntoPK;
import com.saviasaludeps.intrasavia.dominio.mesa.MsGestion;
import com.saviasaludeps.intrasavia.dominio.mesa.MsSolicitud;
import com.saviasaludeps.intrasavia.dominio.mesa.MsTiket;
import com.saviasaludeps.intrasavia.ejb.entidades.MsAdjuntos;
import com.saviasaludeps.intrasavia.ejb.entidades.MsAdjuntosPK;
import com.saviasaludeps.intrasavia.ejb.entidades.MsGestiones;
import com.saviasaludeps.intrasavia.ejb.entidades.MsSolicitudes;
import com.saviasaludeps.intrasavia.ejb.entidades.MsTikets;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.mesa.MsAdjuntoRemoto;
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
@Remote(MsAdjuntoRemoto.class)
public class MsAdjuntoServicio extends GenericoServicio implements MsAdjuntoRemoto {

    @Override
    public void insertar(MsAdjunto obj) throws Exception {
        try {
            getEntityManager().merge(castNegocioEntidad(obj));
        } catch (NoResultException e) {
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public MsAdjunto eliminar(int id) throws Exception {
        MsAdjunto obj = null;
        try {
            MsAdjuntos ent = getEntityManager().find(MsAdjuntos.class, id);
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
    public List<MsAdjunto> listarPorIdSolicitud(int idSolicitud) throws Exception {
        List<MsAdjunto> listaResultados = new ArrayList();
        try {
            String strQuery = "FROM MsAdjuntos p "
                    + "WHERE p.msSolicitudesId.id = "+ idSolicitud
                    + "ORDER BY p.id DESC";
                        
            List<MsAdjuntos> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (MsAdjuntos adjunto : list){
                listaResultados.add(castEntidadNegocio(adjunto));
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
    
    private MsAdjunto castEntidadNegocio(MsAdjuntos entidad) {
        MsAdjunto negocio = new MsAdjunto();
        negocio.setMsAdjuntoPK(new MsAdjuntoPK(entidad.getMsAdjuntosPK().getId(), entidad.getMsAdjuntosPK().getExiste()));
        negocio.setMsSolicitudId(new MsSolicitud(entidad.getMsSolicitudesId().getId()));
        if (entidad.getMsTiketsId() != null) {
            negocio.setMsTiketId(new MsTiket(entidad.getMsTiketsId().getId()));
        }
        if (entidad.getMsGestionesId() != null) {
            negocio.setMsGestionId(new MsGestion(entidad.getMsGestionesId().getId()));
        }
        negocio.setNombreArchivo(entidad.getNombreArchivo());
        negocio.setRuta(entidad.getRuta());
        negocio.setArchivo(entidad.getArchivo());
        //Auditoria
        negocio.setUsuarioCrea(entidad.getUsuarioCrea());
        negocio.setTerminalCrea(entidad.getTerminalCrea());
        negocio.setFechaHoraCrea(entidad.getFechaHoraCrea());
        return negocio;
    }
    
    private MsAdjuntos castNegocioEntidad(MsAdjunto negocio) {
        MsAdjuntos entidad = new MsAdjuntos();
        entidad.setMsAdjuntosPK(new MsAdjuntosPK(negocio.getMsAdjuntoPK().getId(), negocio.getMsAdjuntoPK().isExiste()));
        entidad.setMsSolicitudesId(new MsSolicitudes(negocio.getMsSolicitudId().getId()));
        if (negocio.getMsTiketId() != null) {
            entidad.setMsTiketsId(new MsTikets(negocio.getMsTiketId().getId()));
        }
        if (negocio.getMsGestionId() != null) {
            entidad.setMsGestionesId(new MsGestiones(negocio.getMsGestionId().getId()));
        }
        entidad.setNombreArchivo(negocio.getNombreArchivo());
        entidad.setRuta(negocio.getRuta());
        entidad.setArchivo(negocio.getArchivo());
        //Auditoria
        entidad.setUsuarioCrea(negocio.getUsuarioCrea());
        entidad.setTerminalCrea(negocio.getTerminalCrea());
        entidad.setFechaHoraCrea(negocio.getFechaHoraCrea());
        return entidad;
    }
    
}
