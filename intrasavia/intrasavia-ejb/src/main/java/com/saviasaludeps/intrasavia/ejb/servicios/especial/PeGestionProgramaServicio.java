/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.especial;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.especial.PeAfiliadosPrograma;
import com.saviasaludeps.intrasavia.dominio.especial.PeGestion;
import com.saviasaludeps.intrasavia.ejb.entidades.PeAfiliadosProgramas;
import com.saviasaludeps.intrasavia.ejb.entidades.PeGestiones;
import com.saviasaludeps.intrasavia.ejb.entidades.Usuarios;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.especial.PeGestionProgramaRemoto;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author Jaime Andres Olarte
 */
@Stateless
@Remote(PeGestionProgramaRemoto.class)
@Local(PeGestionProgramaLocal.class)
public class PeGestionProgramaServicio extends GenericoServicio implements PeGestionProgramaRemoto, PeGestionProgramaLocal {

    @Override
    public int insertar(PeGestion obj) throws Exception {
        int id = 0;
        try {
            id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(id);
        } catch (NoResultException e) {
            id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return id;
    }
    
    public List<PeGestion> consultarPorIdAfiliadoPrograma(int idAfiliadosProg) throws Exception {
        List<PeGestion> listResult = new ArrayList<>();
        try {
            String strQuery = "SELECT p FROM PeGestiones p "
                    + "WHERE p.peAfiliadosProgramasId.id = :id "
                    + "ORDER BY p.id ";
            
            List<PeGestiones> list = getEntityManager().createQuery(strQuery)
                    .setParameter("id", idAfiliadosProg)
                    .getResultList();
            for (PeGestiones per : list) {
                listResult.add(castEntidadNegocio(per));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    public static PeGestiones castNegocioEntidad(PeGestion obj) {
        PeGestiones ent = new PeGestiones();
        
        ent.setDescripcion(obj.getDescripcion());
        ent.setFechaHoraCrea(obj.getFechaHoraCrea());
        ent.setId(obj.getId());
        if (obj.getPeAfiliadosProgramasId() != null) {
            ent.setPeAfiliadosProgramasId(new PeAfiliadosProgramas(obj.getPeAfiliadosProgramasId().getId()));
        }
        ent.setTerminalCrea(obj.getTerminalCrea());
        ent.setTipo(obj.getTipo());
        ent.setUsuarioCrea(obj.getUsuarioCrea());
        if (obj.getUsuariosId() != null) {
            ent.setUsuariosId(new Usuarios(obj.getUsuariosId().getId()));
        }
        
        return ent;
    }
    
    public static PeGestion castEntidadNegocio(PeGestiones ent) {
        PeGestion obj = new PeGestion();
        
        obj.setDescripcion(ent.getDescripcion());
        obj.setFechaHoraCrea(ent.getFechaHoraCrea());
        obj.setId(ent.getId());
        if (ent.getPeAfiliadosProgramasId() != null) {
            obj.setPeAfiliadosProgramasId(new PeAfiliadosPrograma(ent.getPeAfiliadosProgramasId().getId()));
        }        
        obj.setTerminalCrea(ent.getTerminalCrea());
        obj.setTipo(ent.getTipo());
        obj.setUsuarioCrea(ent.getUsuarioCrea());
        if (ent.getUsuariosId() != null) {
            obj.setUsuariosId(new Usuario(ent.getUsuariosId().getId()));
        }
        
        return obj;
    }
    
}
