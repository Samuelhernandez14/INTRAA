/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.gestion;


import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.gestion.SolicitudHistorico;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.ejb.entidades.GpSolicitudHistoricos;
import com.saviasaludeps.intrasavia.ejb.entidades.GpSolicitudes;
import com.saviasaludeps.intrasavia.ejb.entidades.IntPersonas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.gestion.SolicitudHistoricoRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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
@Remote(SolicitudHistoricoRemoto.class)
@Local(SolicitudHistoricoLocal.class)
public class SolicitudHistoricoServicio extends GenericoServicio implements SolicitudHistoricoLocal, SolicitudHistoricoRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(s) FROM GpSolicitudHistoricos s "
                    + "WHERE 1 = 1 ";
            
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "nombre":
                            strQuery += "AND s.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "area.id":
                            strQuery += "AND s.areasId.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }
       
            Query query = getEntityManager().createQuery(strQuery);
      
           
            cant = (int) (long) query.getSingleResult();
            
        } catch (NoResultException e) {
            cant = 0;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return cant;
    }

    @Override
    public List<SolicitudHistorico> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<SolicitudHistorico> listResult = new ArrayList();
        try {
            String strQuery = " FROM GpSolicitudHistoricos s "
                    + "WHERE 1 = 1 ";  
          
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "nombre":
                            strQuery += "AND p.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "area.id":
                            strQuery += "AND p.areasId.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "s." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "DESC" : "ASC");
            } else {
                strQuery += " s.fechaHoraCrea DESC";
            }
            
            Query query = getEntityManager().createQuery(strQuery);
            
            
            List<GpSolicitudHistoricos> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (GpSolicitudHistoricos per : list) {
                SolicitudHistorico solicitud  = castEntidadNegocio(per);
                listResult.add(solicitud);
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
    public SolicitudHistorico consultar(int id) throws Exception {
        SolicitudHistorico objRes = null;
        try {
            objRes = castEntidadNegocio((GpSolicitudHistoricos) getEntityManager().find(GpSolicitudHistoricos.class, id));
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
    public int insertar(SolicitudHistorico obj) throws Exception {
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
    public void actualizar(SolicitudHistorico obj) throws Exception {
        try {
            //getEntityManager().merge(castNegocioEntidad(obj));
            GpSolicitudHistoricos solicitudHistorico = castNegocioEntidad(obj);
             String hql = "UPDATE GpSolicitudHistoricos SET"
                    + " tipo = :tipo,"
                    + " maeEstado  = :maeEstado,"
                    + " descripcion = :descripcion,"
                    + " gpSolicitudesId.id= :gpSolicitudesId,"
                    + " personasId.id = :personasId,"
                    + " usuarioCrea = :usuarioCrea,"
                    + " terminalCrea = :terminalCrea,"
                    + " fechaHoraCrea = :fechaHoraCrea"
                    + " WHERE id = :id";
            Query query = getEntityManager().createQuery(hql);
            
            query.setParameter("tipo", solicitudHistorico.getTipo());
            query.setParameter("maeEstado", solicitudHistorico.getMaeEstado());
            query.setParameter("descripcion", solicitudHistorico.getDescripcion());
            query.setParameter("gpSolicitudesId", solicitudHistorico.getGpSolicitudesId().getId());
            query.setParameter("personasId", solicitudHistorico.getPersonasId().getId());
            query.setParameter("usuarioCrea", solicitudHistorico.getUsuarioCrea());
            query.setParameter("terminalCrea", solicitudHistorico.getTerminalCrea());
            query.setParameter("fechaHoraCrea", solicitudHistorico.getFechaHoraCrea());
            query.setParameter("id", solicitudHistorico.getId());

            query.executeUpdate();
            
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public SolicitudHistorico eliminar(int id) throws Exception {
        SolicitudHistorico obj = null;
        try {
            GpSolicitudHistoricos ent = getEntityManager().find(GpSolicitudHistoricos.class, id);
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
    public List<SolicitudHistorico> consultarTodos(int empresaId, Integer usuarioId) throws Exception {
        List<SolicitudHistorico> listResult = new ArrayList();
        try {
            
            String strQuery = "FROM GpSolicitudHistoricos s "
                    + "WHERE 1 = 1 ";
      
            strQuery += "ORDER BY s.fechaHoraCrea ASC";
                   
            Query query = getEntityManager().createQuery(strQuery);
     
            List<GpSolicitudHistoricos> list = query.getResultList();
            for (GpSolicitudHistoricos per : list) {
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

    public static SolicitudHistorico castEntidadNegocio(GpSolicitudHistoricos entidad) {
        SolicitudHistorico negocio = new SolicitudHistorico();
        negocio.setId(entidad.getId());
        negocio.setSolicitud(new Solicitud(entidad.getGpSolicitudesId().getId()));
        negocio.setPersona(new Persona(entidad.getPersonasId().getId()));
        negocio.setTipo(entidad.getTipo());
        negocio.setMaeEstado(entidad.getMaeEstado());
        negocio.setDescripcion(entidad.getDescripcion());
        negocio.setUsuarioCrea(entidad.getUsuarioCrea());
        negocio.setTerminalCrea(entidad.getTerminalCrea());
        negocio.setFechaHoraCrea(entidad.getFechaHoraCrea());
        return negocio;
    }
    
    public static GpSolicitudHistoricos castNegocioEntidad(SolicitudHistorico negocio) {
        GpSolicitudHistoricos entidad = new GpSolicitudHistoricos();
        entidad.setId( negocio.getId() );
        entidad.setPersonasId(new IntPersonas(negocio.getPersona().getId()));
        entidad.setGpSolicitudesId(new GpSolicitudes(negocio.getSolicitud().getId()));
        entidad.setTipo(negocio.getTipo());
        entidad.setMaeEstado(negocio.getMaeEstado());
        entidad.setDescripcion(negocio.getDescripcion());
        entidad.setUsuarioCrea(negocio.getUsuarioCrea());
        entidad.setTerminalCrea(negocio.getTerminalCrea());
        entidad.setFechaHoraCrea(negocio.getFechaHoraCrea());
        return entidad;
    }

    @Override
    public List<SolicitudHistorico> listarPorIdSolicitud(int idSolicitud) throws Exception {
        List<SolicitudHistorico> listResult = new ArrayList();
        try {
            
            String strQuery = "FROM GpSolicitudHistoricos s "
                    + "WHERE s.gpSolicitudesId.id =  " + idSolicitud;
      
            strQuery += "ORDER BY s.fechaHoraCrea ASC";
                   
            Query query = getEntityManager().createQuery(strQuery);
     
            List<GpSolicitudHistoricos> list = query.getResultList();
            for (GpSolicitudHistoricos per : list) {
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


}
