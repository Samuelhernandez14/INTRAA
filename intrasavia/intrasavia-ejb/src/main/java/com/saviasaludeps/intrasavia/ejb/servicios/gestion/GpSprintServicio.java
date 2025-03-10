/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.GpSprint;
import com.saviasaludeps.intrasavia.ejb.entidades.GpSprints;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.gestion.GpSprintRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author sgiraldov
 */
@Stateless
@Remote(GpSprintRemoto.class)
public class GpSprintServicio extends GenericoServicio implements GpSprintRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(s) FROM GpSprints s "
                    + "WHERE 1 = 1 ";

            if (paramConsulta.getParametroConsulta1() != null && paramConsulta.getParametroConsulta1().equals("Externo")) {
                strQuery += "AND s.estado != 2 ";
            }
            
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND s.id = " + (String) e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND s.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "area.id":
                            strQuery += "AND s.descripcion LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "estado":
                            strQuery += "AND s.estado = " + e.getValue() + " ";
                            break;
                        case "descripcion":
                            strQuery += "AND s.descripcion LIKE '%" + (String) e.getValue() +"%' ";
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
    public List<GpSprint> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<GpSprint> listResult = new ArrayList<>();
        try {
            String strQuery = " FROM GpSprints s "
                    + "WHERE 1 = 1 ";

            if (paramConsulta.getParametroConsulta1() != null && paramConsulta.getParametroConsulta1().equals("Externo")) {
                strQuery += "AND s.estado != 2 ";
            }
            
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND s.id = " + (String) e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND s.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "area.id":
                            strQuery += "AND s.descripcion LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "estado":
                            strQuery += "AND s.estado = " + e.getValue() + " ";
                            break;
                        case "descripcion":
                            strQuery += "AND s.descripcion LIKE '%" + (String) e.getValue() +"%' ";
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

            List<GpSprints> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (GpSprints per : list) {
                GpSprint sprint = castEntidadNegocio(per);
                listResult.add(sprint);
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
    public GpSprint consultar(int id) throws Exception {
        GpSprint objRes = null;
        try {
            objRes = castEntidadNegocio((GpSprints) getEntityManager().find(GpSprints.class, id));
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
    public int insertar(GpSprint obj) throws Exception {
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
    public void actualizar(GpSprint obj) throws Exception {
        try {
            GpSprints gpSprint = castNegocioEntidad(obj);

            String hql = "UPDATE GpSprints SET"
                    + " nombre = :nombre,"
                    + " descripcion  = :descripcion,"
                    + " estado = :estado,"
                    + " fechaInicio  = :fechaInicio,"
                    + " fechaFinal = :fechaFinal,"
                    + " fechaInicioReal = :fechaInicioReal,"
                    + " fechaFinReal = :fechaFinReal,"
                    + " fechaDespliegue = :fechaDespliegue,"
                    + " versionDespliegue = :versionDespliegue,"
                    + " usuarioCrea = :usuarioCrea,"
                    + " terminalCrea = :terminalCrea,"
                    + " fechaHoraCrea = :fechaHoraCrea,"
                    + " usuarioModifica = :usuarioModifica,"
                    + " terminalModifica = :terminalModifica,"
                    + " fechaHoraModifica = :fechaHoraModifica "
                    + " WHERE id = :id";

            Query query = getEntityManager().createQuery(hql);
            query.setParameter("nombre", gpSprint.getNombre());
            query.setParameter("descripcion", gpSprint.getDescripcion());
            query.setParameter("estado", gpSprint.getEstado());
            query.setParameter("fechaInicio", gpSprint.getFechaInicio());
            query.setParameter("fechaFinal", gpSprint.getFechaFinal());
            query.setParameter("fechaInicioReal", gpSprint.getFechaInicioReal());
            query.setParameter("fechaFinReal", gpSprint.getFechaFinReal());
            query.setParameter("fechaDespliegue", gpSprint.getFechaDespliegue());
            query.setParameter("versionDespliegue", gpSprint.getVersionDespliegue());
            query.setParameter("usuarioCrea", gpSprint.getUsuarioCrea());
            query.setParameter("terminalCrea", gpSprint.getTerminalCrea());
            query.setParameter("fechaHoraCrea", gpSprint.getFechaHoraCrea());
            query.setParameter("usuarioModifica", gpSprint.getUsuarioModifica());
            query.setParameter("terminalModifica", gpSprint.getTerminalModifica());
            query.setParameter("fechaHoraModifica", gpSprint.getFechaHoraModifica());
            query.setParameter("id", gpSprint.getId());

            query.executeUpdate();

        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public GpSprint eliminar(int id) throws Exception {
        GpSprint obj = null;
        try {
            GpSprints ent = getEntityManager().find(GpSprints.class, id);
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
    
    
    private GpSprint castEntidadNegocio(GpSprints entidad) {
        GpSprint negocio = new GpSprint();
        negocio.setId(entidad.getId());
        negocio.setNombre(entidad.getNombre());
        negocio.setDescripcion(entidad.getDescripcion());
        negocio.setEstado(entidad.getEstado());
        negocio.setFechaInicio(entidad.getFechaInicio());
        negocio.setFechaFinal(entidad.getFechaFinal());
        negocio.setFechaInicioReal(entidad.getFechaInicioReal());
        negocio.setFechaFinReal(entidad.getFechaFinReal());
        negocio.setFechaDespliegue(entidad.getFechaDespliegue());
        negocio.setVersionDespliegue(entidad.getVersionDespliegue());
        //Auditoria
        negocio.setUsuarioCrea(entidad.getUsuarioCrea());
        negocio.setTerminalCrea(entidad.getTerminalCrea());
        negocio.setFechaHoraCrea(entidad.getFechaHoraCrea());
        negocio.setUsuarioModifica(entidad.getUsuarioModifica());
        negocio.setTerminalModifica(entidad.getTerminalModifica());
        negocio.setFechaHoraModifica(entidad.getFechaHoraModifica());
        return negocio;
    }
    
    private GpSprints castNegocioEntidad(GpSprint negocio) {
        GpSprints entidad = new GpSprints();
        entidad.setId(negocio.getId());
        entidad.setNombre(negocio.getNombre());
        entidad.setDescripcion(negocio.getDescripcion());
        entidad.setEstado(negocio.getEstado());
        entidad.setFechaInicio(negocio.getFechaInicio());
        entidad.setFechaFinal(negocio.getFechaFinal());
        entidad.setFechaInicioReal(negocio.getFechaInicioReal());
        entidad.setFechaFinReal(negocio.getFechaFinReal());
        entidad.setFechaDespliegue(negocio.getFechaDespliegue());
        entidad.setVersionDespliegue(negocio.getVersionDespliegue());
        //Auditoria
        entidad.setUsuarioCrea(negocio.getUsuarioCrea());
        entidad.setTerminalCrea(negocio.getTerminalCrea());
        entidad.setFechaHoraCrea(negocio.getFechaHoraCrea());
        entidad.setUsuarioModifica(negocio.getUsuarioModifica());
        entidad.setTerminalModifica(negocio.getTerminalModifica());
        entidad.setFechaHoraModifica(negocio.getFechaHoraModifica());
        return entidad;
    }

    @Override
    public List<GpSprint> listarTodos() throws Exception {
        List<GpSprint> listResult = new ArrayList<>();
        try {
            String strQuery = " FROM GpSprints s "
                    + "ORDER BY s.fechaHoraCrea DESC ";

            Query query = getEntityManager().createQuery(strQuery);

            List<GpSprints> list = query
                    .getResultList();
            for (GpSprints per : list) {
                GpSprint sprint = castEntidadNegocio(per);
                listResult.add(sprint);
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
