/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.mesa;

import com.saviasaludeps.intrasavia.dominio.mesa.MsHorario;
import com.saviasaludeps.intrasavia.ejb.entidades.MsHorarios;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.mesa.MsHorarioRemoto;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author sgiraldov
 */
@Stateless
@Remote(MsHorarioRemoto.class)
public class MsHorarioServicio extends GenericoServicio implements MsHorarioRemoto {

    @Override
    public int insertar(MsHorario obj) throws Exception {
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
    public MsHorario eliminar(int id) throws Exception {
        MsHorario obj = null;
        try {
            MsHorarios ent = getEntityManager().find(MsHorarios.class, id);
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
    
    private MsHorario castEntidadNegocio(MsHorarios entidad) {
        MsHorario negocio = new MsHorario();
        negocio.setId(entidad.getId());
        negocio.setNombre(entidad.getNombre());
        negocio.setDia(entidad.getDia());
        negocio.setHoraDesde(entidad.getHoraDesde());
        negocio.setHoraHasta(entidad.getHoraHasta());
        //Auditoria
        //negocio.setUsuarioCrea(entidad.get());
        negocio.setTerminalCrea(entidad.getTerminalCrea());
        //negocio.setFechaHoraCrea(entidad.getFechaHoraCrea());
        return negocio;
    }
    
    private MsHorarios castNegocioEntidad(MsHorario negocio) {
        MsHorarios entidad = new MsHorarios();
        entidad.setId(negocio.getId());
        entidad.setNombre(negocio.getNombre());
        entidad.setDia(negocio.getDia());
        entidad.setHoraDesde(negocio.getHoraDesde());
        entidad.setHoraHasta(negocio.getHoraHasta());
        //Auditoria
        //entidad.setUsuarioCrea(negocio.getUsuarioCrea());
        entidad.setTerminalCrea(negocio.getTerminalCrea());
        //entidad.setFechaHoraCrea(negocio.getFechaHoraCrea());
        return entidad;
    }
    
}
