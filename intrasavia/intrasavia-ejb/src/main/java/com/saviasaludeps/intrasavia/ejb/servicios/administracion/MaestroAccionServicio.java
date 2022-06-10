/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.administracion;


import com.saviasaludeps.intrasavia.dominio.administracion.MaestroAccion;
import com.saviasaludeps.intrasavia.dominio.administracion.MaestroTipo;
import com.saviasaludeps.intrasavia.ejb.entidades.GnMaestroAcciones;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroAccionRemoto;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(MaestroAccionRemoto.class)
@Local(MaestroAccionLocal.class)
public class MaestroAccionServicio extends GenericoServicio implements MaestroAccionLocal, MaestroAccionRemoto {

    @Override
    public MaestroAccion consultar(int id) throws Exception {
        MaestroAccion objRes = null;
        try {
            objRes = castEntidadNegocio((GnMaestroAcciones) getEntityManager().find(GnMaestroAcciones.class, id));
        } catch (NoResultException e) {
            objRes = null;
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return objRes;
    }
    
    private MaestroAccion castEntidadNegocio( GnMaestroAcciones entidad ){
        MaestroAccion negocio = new MaestroAccion();
        negocio.setId(entidad.getId());
        negocio.setIdGrupo(entidad.getGrupoId());
        //negocio.setMaestrosTipo(new MaestroTipo(entidad.getMaestrosTipo().getTipo()));
        negocio.setMaestrosTipo(new MaestroTipo(entidad.getMaestrosTipo()));
        negocio.setNombre(entidad.getNombre());
        negocio.setDescripcion(entidad.getDescripcion());
        return negocio;
    }

}
