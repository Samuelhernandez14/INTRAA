/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.mesa;

import com.saviasaludeps.intrasavia.dominio.mesa.MsHistorico;
import com.saviasaludeps.intrasavia.dominio.mesa.MsSolicitud;
import com.saviasaludeps.intrasavia.dominio.mesa.MsTiket;
import com.saviasaludeps.intrasavia.ejb.entidades.MsHistoricos;
import com.saviasaludeps.intrasavia.ejb.entidades.MsSolicitudes;
import com.saviasaludeps.intrasavia.ejb.entidades.MsTikets;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.mesa.MsHistoricoRemoto;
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
@Remote(MsHistoricoRemoto.class)
public class MsHistoricoServicio extends GenericoServicio implements MsHistoricoRemoto {

    @Override
    public int insertar(MsHistorico obj) throws Exception {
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
    public MsHistorico eliminar(int id) throws Exception {
        MsHistorico obj = null;
        try {
            MsHistoricos ent = getEntityManager().find(MsHistoricos.class, id);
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
    public List<MsHistorico> listarPorIdSolicitud(int idSolicitud) throws Exception {
        List<MsHistorico> listaResultados = new ArrayList();
        try {
            String strQuery = "FROM MsHistoricos p "
                    + "WHERE p.msSolicitudesId.id = " + idSolicitud
                    + "ORDER BY p.id DESC";
                        
            List<MsHistoricos> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (MsHistoricos historico : list){
                listaResultados.add(castEntidadNegocio(historico));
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

    @Override
    public List<MsHistorico> listarPorIdTiket(int idTiket) throws Exception {
        List<MsHistorico> listaResultados = new ArrayList();
        try {
            String strQuery = "FROM MsHistoricos p "
                    + "WHERE p.msTiketsId.id = " + idTiket
                    + "ORDER BY p.id DESC";
                        
            List<MsHistoricos> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (MsHistoricos historico : list){
                listaResultados.add(castEntidadNegocio(historico));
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
    
    private MsHistorico castEntidadNegocio(MsHistoricos entidad) {
        MsHistorico negocio = new MsHistorico();
        negocio.setId(entidad.getId());
        negocio.setMsSolicitudId(new MsSolicitud(entidad.getMsSolicitudesId().getId()));
        negocio.setMsTiketId(new MsTiket(entidad.getMsTiketsId().getId()));
        negocio.setDescripcion(entidad.getDescripcion());
        //Auditoria
        negocio.setUsuarioCrea(entidad.getUsuarioCrea());
        negocio.setTerminalCrea(entidad.getTerminalCrea());
        negocio.setFechaHoraCrea(entidad.getFechaHoraCrea());
        return negocio;
    }
    
    private MsHistoricos castNegocioEntidad(MsHistorico negocio) {
        MsHistoricos entidad = new MsHistoricos();
        entidad.setId(negocio.getId());
        entidad.setMsSolicitudesId(new MsSolicitudes(negocio.getMsSolicitudId().getId()));
        entidad.setMsTiketsId(new MsTikets(negocio.getMsTiketId().getId()));
        entidad.setDescripcion(negocio.getDescripcion());
        //Auditoria
        entidad.setUsuarioCrea(negocio.getUsuarioCrea());
        entidad.setTerminalCrea(negocio.getTerminalCrea());
        entidad.setFechaHoraCrea(negocio.getFechaHoraCrea());
        return entidad;
    }
    
}
