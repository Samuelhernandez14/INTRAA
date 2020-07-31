/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.ejb.entidades.GpAgrupadores;
import com.saviasaludeps.intrasavia.ejb.entidades.GpProyectos;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.gestion.AgrupadorRemoto;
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
@Remote(AgrupadorRemoto.class)
@Local(AgrupadorLocal.class)
public class AgrupadorServicio extends GenericoServicio implements AgrupadorLocal, AgrupadorRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(a) FROM GpAgrupadores a "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "nombre":
                            strQuery += "AND a.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "proyecto.id":
                            if( validarNoExistenciaAgrupadordPadre(paramConsulta) ){
                                 strQuery += "AND a.gpProyectosId.id = " + e.getValue() + " ";
                            }
                            break;
                        case "agrupadorPadre.id":
                            strQuery += "AND a.gpAgrupadoresId.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .getSingleResult();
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
    public List<Agrupador> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Agrupador> listResult = new ArrayList();
        try {
            String strQuery = "FROM GpAgrupadores a "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "nombre":
                            strQuery += "AND a.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "proyecto.id":
                            if( validarNoExistenciaAgrupadordPadre(paramConsulta) ){
                                 strQuery += "AND a.gpProyectosId.id = " + e.getValue() + " ";
                            }
                            break;
                        case "agrupadorPadre.id":
                            strQuery += "AND a.gpAgrupadoresId.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "a." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "a.fechaHoraCrea DESC";
            }
            List<GpAgrupadores> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (GpAgrupadores per : list) {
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
    public Agrupador consultar(int id) throws Exception {
        Agrupador objRes = null;
        try {
            objRes = castEntidadNegocio((GpAgrupadores) getEntityManager().find(GpAgrupadores.class, id));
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
    public int insertar(Agrupador obj) throws Exception {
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
    public void actualizar(Agrupador obj) throws Exception {
        try {
            //getEntityManager().merge(castNegocioEntidad(obj));
            GpAgrupadores agrupador = castNegocioEntidad(obj);

            String hql = "UPDATE GpAgrupadores SET "
                    + " nombre = :nombre,"
                    + " descripcion = :descripcion, ";

                hql += "gpAgrupadoresId.id = :gpAgrupadoresId, ";

            if (agrupador.getGpProyectosId() != null
                    && agrupador.getGpProyectosId().getId() > 0) {
                hql += "gpProyectosId.id = :gpProyectosId, ";
            }

            hql    += " usuarioCrea = :usuarioCrea,"
                    + " terminalCrea = :terminalCrea,"
                    + " fechaHoraCrea = :fechaHoraCrea,"
                    + " usuarioModifica = :usuarioModifica,"
                    + " terminalModifica = :terminalModifica,"
                    + " fechaHoraModifica = :fechaHoraModifica "
                    + " WHERE id = :id";

            Query query = getEntityManager().createQuery(hql);

            query.setParameter("nombre", agrupador.getNombre());
            query.setParameter("descripcion", agrupador.getDescripcion());
            
            if (agrupador.getGpAgrupadoresId() != null && agrupador.getGpAgrupadoresId().getId() > 0) {
                query.setParameter("gpAgrupadoresId", agrupador.getGpAgrupadoresId().getId());
            }else{
                query.setParameter("gpAgrupadoresId",null);
            }

            if (agrupador.getGpProyectosId() != null
                    && agrupador.getGpProyectosId().getId() > 0) {
                query.setParameter("gpProyectosId", agrupador.getGpProyectosId().getId());
            }
            query.setParameter("usuarioCrea", agrupador.getUsuarioCrea());
            query.setParameter("terminalCrea", agrupador.getTerminalCrea());
            query.setParameter("fechaHoraCrea", agrupador.getFechaHoraCrea());
            query.setParameter("usuarioModifica", agrupador.getUsuarioModifica());
            query.setParameter("terminalModifica", agrupador.getTerminalModifica());
            query.setParameter("fechaHoraModifica", agrupador.getFechaHoraModifica());
            query.setParameter("id", agrupador.getId());
            query.executeUpdate();
          
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public Agrupador eliminar(int id) throws Exception {
        Agrupador obj = null;
        try {
            GpAgrupadores ent = getEntityManager().find(GpAgrupadores.class, id);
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
    public List<Agrupador> consultarTodos(Integer proyectoId, Integer agrupadorId) throws Exception {
        List<Agrupador> listResult = new ArrayList();
        try {
            String strQuery = "FROM GpAgrupadores a "
                    + "WHERE 1 = 1 ";            
            if( proyectoId != null ) {
                 strQuery += "AND  a.gpProyectosId.id = :proyecto_id ";
            }            
            if( agrupadorId != null ) {
                 strQuery += "AND  a.id != :agrupador_id ";
            }             
            strQuery +=  "ORDER BY a.fechaHoraCrea DESC";             
            Query query = getEntityManager().createQuery(strQuery);              
            if (proyectoId != null) {
                query.setParameter("proyecto_id", proyectoId);
            }            
            if (agrupadorId != null) {
                query.setParameter("agrupador_id", agrupadorId);
            }             
            List<GpAgrupadores> list = query
                    .getResultList();
            for (GpAgrupadores per : list) {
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
    public List<Agrupador> consultarHijos( Integer IdAgrupadorPadre ) throws Exception {
        List<Agrupador> listResult = new ArrayList();
        try {
            String strQuery = "FROM GpAgrupadores a WHERE 1 = 1 ";
      
            
             if( IdAgrupadorPadre != null ) {
                 strQuery += "AND  a.gpAgrupadoresId.id = :agrupador_id ";
            }
             
            strQuery +=  "ORDER BY a.fechaHoraCrea DESC";
             
            Query query = getEntityManager().createQuery(strQuery);
           
            
            if (IdAgrupadorPadre != null) {
                query.setParameter("agrupador_id", IdAgrupadorPadre);
            }
             
            List<GpAgrupadores> list = query
                    .getResultList();
            for (GpAgrupadores per : list) {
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
    
    private boolean validarNoExistenciaAgrupadordPadre(ParamConsulta paramConsulta) {
        boolean existeAgrupadorPadre = true;
        if (paramConsulta != null && paramConsulta.getFiltros() != null) {
            String idAgrupadorPadre = (String) paramConsulta.getFiltros().get("agrupadorPadre.id");
            existeAgrupadorPadre = idAgrupadorPadre == null || idAgrupadorPadre == "";
        }

        return existeAgrupadorPadre;
    }

    public static Agrupador castEntidadNegocio(GpAgrupadores negocio) {
        Agrupador entidad = new Agrupador();
        entidad.setId(negocio.getId());
        if( negocio.getGpAgrupadoresId() != null ){
              Integer idProyecto =  negocio.getGpAgrupadoresId().getGpProyectosId() != null ?  negocio.getGpAgrupadoresId().getGpProyectosId().getId() : null;
              String  nombreProyecto = negocio.getGpAgrupadoresId().getGpProyectosId() != null ? negocio.getGpAgrupadoresId().getGpProyectosId().getNombre():null;
              String  descripcionProyecto = negocio.getGpAgrupadoresId().getGpProyectosId() != null ? negocio.getGpAgrupadoresId().getGpProyectosId().getDescripcion():null;
              
              Agrupador agrupadorPadre = new Agrupador(
                                                     negocio.getGpAgrupadoresId().getId(), 
                                                     negocio.getGpAgrupadoresId().getNombre(),
                                                     idProyecto,
                                                     negocio.getUsuarioCrea(), 
                                                     negocio.getTerminalCrea(),
                                                     negocio.getFechaHoraCrea()
                                                  );
              entidad.setAgrupadorPadre(agrupadorPadre);
              //asignacion proyecto provisional
              if( negocio.getGpAgrupadoresId().getGpProyectosId() != null ){
                  entidad.setProyecto(new Proyecto( idProyecto,
                                                    nombreProyecto,
                                                    descripcionProyecto
                               ));
              }
        }   
        if (negocio.getGpProyectosId() != null) {
            entidad.setProyecto(new Proyecto( negocio.getGpProyectosId().getId(),
                                             negocio.getGpProyectosId().getNombre(),
                                             negocio.getGpProyectosId().getDescripcion()
                               )
            );
        }
       
        
        entidad.setNombre(negocio.getNombre());
        entidad.setDescripcion(negocio.getDescripcion());
        entidad.setUsuarioCrea(negocio.getUsuarioCrea());
        entidad.setTerminalCrea(negocio.getTerminalCrea());
        entidad.setFechaHoraCrea(negocio.getFechaHoraCrea());
        entidad.setUsuarioModifica(negocio.getUsuarioModifica());
        entidad.setTerminalModifica(negocio.getTerminalModifica());
        entidad.setFechaHoraModifica(negocio.getFechaHoraModifica());
        List<Agrupador> agrupadoresHijos = new ArrayList();
        for (GpAgrupadores gpAgrupadores : negocio.getGpAgrupadoresList()) {
            agrupadoresHijos.add(castEntidadNegocio(gpAgrupadores));
        }
        entidad.setAgrupadoresHijos(agrupadoresHijos);
        return entidad;
    }

    public static GpAgrupadores castNegocioEntidad(Agrupador entidad) {
        GpAgrupadores negocio = new GpAgrupadores();
        negocio.setId(entidad.getId());
        boolean habilitarInsercionAgrupador = true;
        if( entidad.getAgrupadorPadre() != null && entidad.getAgrupadorPadre().getId() != null){
          negocio.setGpAgrupadoresId(new GpAgrupadores(entidad.getAgrupadorPadre().getId()));
          habilitarInsercionAgrupador = false;
        }
        if( entidad.getProyecto()  != null && entidad.getProyecto().getId() != null &&
            habilitarInsercionAgrupador ){
         negocio.setGpProyectosId(new GpProyectos(entidad.getProyecto().getId()));
        }
       
        negocio.setNombre(entidad.getNombre());
        negocio.setDescripcion(entidad.getDescripcion());
        negocio.setUsuarioCrea(entidad.getUsuarioCrea());
        negocio.setTerminalCrea(entidad.getTerminalCrea());
        negocio.setFechaHoraCrea(entidad.getFechaHoraCrea());
        negocio.setUsuarioModifica(entidad.getUsuarioModifica());
        negocio.setTerminalModifica(entidad.getTerminalModifica());
        negocio.setFechaHoraModifica(entidad.getFechaHoraModifica());
        return negocio;
    }

}
