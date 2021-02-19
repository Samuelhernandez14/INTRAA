/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.especial;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.especial.PePrograma;
import com.saviasaludeps.intrasavia.dominio.especial.PeUsuariosPrograma;
import com.saviasaludeps.intrasavia.ejb.entidades.PeProgramas;
import com.saviasaludeps.intrasavia.ejb.entidades.PeUsuariosProgramas;
import com.saviasaludeps.intrasavia.ejb.entidades.Usuarios;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.especial.PeUsuariosProgramaRemoto;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author Jaime Andres Olarte
 */
@Stateless
@Remote(PeUsuariosProgramaRemoto.class)
@Local(PeUsuariosProgramaLocal.class)
public class PeUsuariosProgramaServicio extends GenericoServicio implements PeUsuariosProgramaLocal,PeUsuariosProgramaRemoto {
    
    
    @Override
    public List<PeUsuariosPrograma> consultarPorPrograma(int idPrograma) throws Exception {
        List<PeUsuariosPrograma> listResult = new ArrayList();
        try {
            String strQuery = "SELECT p FROM PeUsuariosProgramas p "
                    + "WHERE p.peProgramasId.id = :idPrograma "
                    + "ORDER BY p.id ";
            
            List<PeUsuariosProgramas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("idPrograma", idPrograma)
                    .getResultList();
            for (PeUsuariosProgramas per : list) {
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
    
    @Override
    public List<PeUsuariosPrograma> consultarPorProgramaActivo(int idPrograma) throws Exception {
        List<PeUsuariosPrograma> listResult = new ArrayList();
        try {
            String strQuery = "SELECT p FROM PeUsuariosProgramas p "
                    + "WHERE p.peProgramasId.id = :idPrograma "
                    + "AND p.activo = :activo "
                    + "AND p.fechaInicio <= :fecha "
                    + "AND P.fechaFin >= :fecha "
                    + "ORDER BY p.id ";
            
            List<PeUsuariosProgramas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("idPrograma", idPrograma)
                    .setParameter("activo", true)
                    .setParameter("fecha", new Date())
                    .getResultList();
            for (PeUsuariosProgramas per : list) {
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
    
    @Override
    public List<PeUsuariosPrograma> consultarTodos() throws Exception {
        List<PeUsuariosPrograma> listResult = new ArrayList();
        try {
            String strQuery = "FROM PeUsuariosProgramas p "
                    + "WHERE p.activo = :activo "
                    + "ORDER BY p.usuariosId.nombre DESC";
            List<PeUsuariosProgramas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("activo", true)
                    .getResultList();
            for (PeUsuariosProgramas per : list) {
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
    
    @Override
    public int insertar(PeUsuariosPrograma obj) throws Exception {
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
    
    @Override
    public void actualizar(PeUsuariosPrograma obj) throws Exception {
        try {
            String sql = "UPDATE PeUsuariosProgramas SET tipo = :tipo, "
                    + "activo = :activo, "
                    + "fechaInicio = :fechaInicio, "
                    + "fechaFin = :fechaFin, "
                    + "usuarioCrea = :usuarioCrea, "
                    + "terminalCrea = :terminalCrea, "
                    + "fechaHoraCrea = :fechaHoraCrea, "
                    + "usuarioModifica = :usuarioModifica,"
                    + "terminalModifica = :terminalModifica, "
                    + "fechaHoraModifica = :fechaHoraModifica, "
                    + "peProgramasId.id = :peProgramasId, "
                    + "usuariosId.id = :usuariosId "
                    + "WHERE id = :id";
            
            Query query = getEntityManager().createQuery(sql);
            query.setParameter("tipo", obj.getTipo());
            query.setParameter("activo", obj.isActivo());            
            query.setParameter("fechaInicio", obj.getFechaInicio());            
            query.setParameter("fechaFin", obj.getFechaFin());
            query.setParameter("usuarioCrea", obj.getUsuarioCrea());
            query.setParameter("terminalCrea", obj.getTerminalCrea());
            query.setParameter("fechaHoraCrea", obj.getFechaHoraCrea());            
            query.setParameter("usuarioModifica", obj.getUsuarioModifica());
            query.setParameter("terminalModifica", obj.getTerminalModifica());
            query.setParameter("fechaHoraModifica", obj.getFechaHoraModifica());
            query.setParameter("peProgramasId", obj.getPeProgramasId().getId());
            query.setParameter("usuariosId", obj.getUsuariosId().getId());
            query.setParameter("id", obj.getId());
            query.executeUpdate();
        } catch (NoResultException e) {
            
        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }
    
    @Override
    public PeUsuariosPrograma eliminar(int id) throws Exception {
        PeUsuariosPrograma obj = null;
        try {
            PeUsuariosProgramas ent = getEntityManager().find(PeUsuariosProgramas.class, id);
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
    
    
    public static PeUsuariosPrograma castEntidadNegocio(PeUsuariosProgramas ent) {
        PeUsuariosPrograma obj = new PeUsuariosPrograma();
        
        obj.setActivo(ent.getActivo());
        obj.setFechaFin(ent.getFechaFin());
        obj.setFechaHoraCrea(ent.getFechaHoraCrea());
        obj.setFechaHoraModifica(ent.getFechaHoraModifica());
        obj.setFechaInicio(ent.getFechaInicio());
        obj.setId(ent.getId());
        if (ent.getPeProgramasId() != null) {
            obj.setPeProgramasId(new PePrograma(ent.getPeProgramasId().getId()));
        }
        obj.setTerminalCrea(ent.getTerminalCrea());
        obj.setTerminalModifica(ent.getTerminalModifica());
        obj.setTipo(ent.getTipo());
        obj.setUsuarioCrea(ent.getUsuarioCrea());
        obj.setUsuarioModifica(ent.getUsuarioModifica());
        if (ent.getUsuariosId() != null) {
            obj.setUsuariosId(new Usuario(ent.getUsuariosId().getId()));
        }  
                
        return obj;
    }
    
    public static PeUsuariosProgramas castNegocioEntidad(PeUsuariosPrograma obj) {
        PeUsuariosProgramas ent = new PeUsuariosProgramas();
        
        ent.setActivo(obj.isActivo());
        ent.setFechaFin(obj.getFechaFin());
        ent.setFechaHoraCrea(obj.getFechaHoraCrea());
        ent.setFechaHoraModifica(obj.getFechaHoraModifica());
        ent.setFechaInicio(obj.getFechaInicio());
        ent.setId(obj.getId());
        if (obj.getPeProgramasId() != null) {
            ent.setPeProgramasId(new PeProgramas(obj.getPeProgramasId().getId()));
        }
        ent.setTerminalCrea(obj.getTerminalCrea());
        ent.setTerminalModifica(obj.getTerminalModifica());
        ent.setTipo(obj.getTipo());
        ent.setUsuarioCrea(obj.getUsuarioCrea());
        ent.setUsuarioModifica(obj.getUsuarioModifica());
        if (obj.getUsuariosId() != null) {
            ent.setUsuariosId(new Usuarios(obj.getUsuariosId().getId()));
        }
        
        return ent;
    }
}
