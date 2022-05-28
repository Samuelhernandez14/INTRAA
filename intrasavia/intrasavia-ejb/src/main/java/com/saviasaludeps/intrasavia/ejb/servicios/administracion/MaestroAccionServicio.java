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

    @Override
    public int insertar(MaestroAccion obj) throws Exception {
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
    public void actualizar(MaestroAccion obj) throws Exception {
        try {
            getEntityManager().merge(castNegocioEntidad(obj));
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public MaestroAccion eliminar(int id) throws Exception {
        MaestroAccion obj = null;
        try {
            GnMaestroAcciones ent = getEntityManager().find(GnMaestroAcciones.class, id);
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

    @Override
    public List<MaestroAccion> consultarTodos() throws Exception {
        List<MaestroAccion> listResult = new ArrayList();
        try {
            
            String strQuery = "FROM GnMaestroAcciones mc "
                    + "WHERE 1 = 1";
        
            strQuery += "ORDER BY mc.id DESC";
                   
            Query query = getEntityManager().createQuery(strQuery);
            
            List<GnMaestroAcciones> list = query.getResultList();
            for (GnMaestroAcciones per : list) {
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
    public List<MaestroAccion> consultarPorTipoMaestro(int tipoMaestro) throws Exception {
        List<MaestroAccion> listResult = new ArrayList();
        try {
            
            String strQuery = "FROM GnMaestroAcciones mc "
                    + "WHERE mc.maestrosTipo = :tipoMaestro ";
        
            strQuery += "ORDER BY mc.id DESC";
                   
            Query query = getEntityManager().createQuery(strQuery).
                    setParameter("tipoMaestro", String.valueOf(tipoMaestro));
            
            List<GnMaestroAcciones> list = query.getResultList();
            for (GnMaestroAcciones per : list) {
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
    public List<MaestroAccion> consultarPorGrupoId(int idGrupo) throws Exception {
        List<MaestroAccion> listResult = new ArrayList();
        try {
            
           String strQuery = "FROM GnMaestroAcciones mc "
                    + "WHERE mc.grupoId = :idGrupo ";
        
            strQuery += "ORDER BY mc.id DESC";
                   
            Query query = getEntityManager().createQuery(strQuery).
                    setParameter("idGrupo", idGrupo);;
            
            List<GnMaestroAcciones> list = query.getResultList();
            for (GnMaestroAcciones per : list) {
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

    public static MaestroAccion castEntidadNegocio(GnMaestroAcciones per) {
        MaestroAccion obj = new MaestroAccion();
        obj.setId(per.getId());
        obj.setMaestrosTipo(new MaestroTipo(per.getMaestrosTipo()));
        obj.setIdGrupo(per.getGrupoId());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        return obj;
    }
    
    public static GnMaestroAcciones castNegocioEntidad(MaestroAccion obj) {
        GnMaestroAcciones per = new GnMaestroAcciones();
        per.setId(obj.getId());
        per.setMaestrosTipo(obj.getMaestrosTipo().getTipo());
        per.setGrupoId(obj.getIdGrupo());
        per.setNombre(obj.getNombre());
        per.setDescripcion(obj.getDescripcion());
        return per;
    }

   

}
