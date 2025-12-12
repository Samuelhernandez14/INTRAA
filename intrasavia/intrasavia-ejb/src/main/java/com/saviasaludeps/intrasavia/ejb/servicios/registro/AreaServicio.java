/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.registro;

import com.saviasaludeps.intrasavia.dominio.administracion.GnEmpresa;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.ejb.entidades.GnEmpresas;
import com.saviasaludeps.intrasavia.ejb.entidades.IntAreas;
import com.saviasaludeps.intrasavia.ejb.entidades.IntPersonas;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import java.util.ArrayList;
import java.util.HashMap;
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
@Remote(AreaRemoto.class)
@Local(AreaLocal.class)
public class AreaServicio extends GenericoServicio implements AreaLocal, AreaRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(a) FROM IntAreas a "
                    + "WHERE a.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "area.id":
                            strQuery += "AND a.areasId.id = " + e.getValue() + " ";
                            break;
                        case "maeTipoArea":
                            strQuery += "AND a.maeTipoArea = " + (String) e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND a.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "persona.nombreCompleto":
                            strQuery += "AND UPPER(a.personasId.nombreCompleto) LIKE UPPER('%" + ((String) e.getValue()) + "%') ";
                            break;

                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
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
    public List<Area> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Area> listResult = new ArrayList();
        try {
            String strQuery = "FROM IntAreas a "
                    + "WHERE a.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "area.id":
                            strQuery += "AND a.areasId.id = " + e.getValue() + " ";
                            break;
                        case "maeTipoArea":
                            strQuery += "AND a.maeTipoArea = " + (String) e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND a.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
   case "persona.nombreCompleto":
                            strQuery += "AND UPPER(a.personasId.nombreCompleto) LIKE UPPER('%" + ((String) e.getValue()) + "%') ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "a." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "a.nombre ASC";
            }
            List<IntAreas> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (IntAreas per : list) {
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
    public Area consultar(int id) throws Exception {
        Area objRes = null;
        try {
            objRes = castEntidadNegocio((IntAreas) getEntityManager().find(IntAreas.class, id));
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
    public List<Area> consultarListaPersonaProyecto(int empresaId, int personaId) throws Exception {
        List<Area> listResult = new ArrayList();
        try {
            String strQuery = "SELECT DISTINCT a FROM GpProyectos p "
                    + "INNER JOIN p.personasId per "
                    + "INNER JOIN per.areasId a "
                    + "WHERE (a.empresasId.id = :empresa_id) "
                    + "AND (p.personasId.id = :persona_id "
                    + "OR p.personasIdCrea.id = :persona_id_crea) ";
            List<IntAreas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("persona_id_crea", personaId)
                    .setParameter("persona_id", personaId)
                    .setParameter("empresa_id", empresaId)
                    .getResultList();
            for (IntAreas per : list) {
                listResult.add(castEntidadNegocio(per));
            }
        } catch (NoResultException e) {
            listResult = null;
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    @Override
    public int insertar(Area obj) throws Exception {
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
    public void actualizar(Area obj) throws Exception {
        try {
            String hql = "UPDATE IntAreas SET "
                    + "empresasId.id = :empresasId, "
                    + "maeTipoArea = :maeTipoArea, "
                    + "nombre = :nombre, "
                    + "descripcion = :descripcion, ";
            if (obj.getPersona() != null) {
                hql += "personasId.id = :personasId, ";
            }
            if (obj.getArea() != null) {
                hql += "areasId.id = :areasId, ";
            }
            hql += " usuarioCrea = :usuarioCrea, "
                    + "terminalCrea = :terminalCrea, "
                    + "fechaHoraCrea = :fechaHoraCrea, "
                    + "usuarioModifica = :usuarioModifica, "
                    + "terminalModifica = :terminalModifica, "
                    + "fechaHoraModifica = :fechaHoraModifica "
                    + "WHERE id = :id";
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("empresasId", obj.getEmpresa().getId());
            query.setParameter("maeTipoArea", obj.getMaeTipoArea());
            query.setParameter("nombre", obj.getNombre());
            query.setParameter("descripcion", obj.getDescripcion());
            if (obj.getPersona() != null) {
                query.setParameter("personasId", obj.getPersona().getId());
            }
            if (obj.getArea() != null) {
                query.setParameter("areasId", obj.getArea().getId());
            }
            query.setParameter("usuarioCrea", obj.getUsuarioCrea());
            query.setParameter("terminalCrea", obj.getTerminalCrea());
            query.setParameter("fechaHoraCrea", obj.getFechaHoraCrea());
            query.setParameter("usuarioModifica", obj.getUsuarioModifica());
            query.setParameter("terminalModifica", obj.getTerminalModifica());
            query.setParameter("fechaHoraModifica", obj.getFechaHoraModifica());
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
    public Area eliminar(int id) throws Exception {
        Area obj = null;
        try {
            IntAreas ent = getEntityManager().find(IntAreas.class, id);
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
    public List<Area> consultarTodas(int empresaId) throws Exception {
        List<Area> listResult = new ArrayList();
        try {
            String strQuery = "FROM IntAreas a "
                    + "WHERE a.empresasId.id = :empresa_id "
                    + "ORDER BY a.nombre ASC";
            List<IntAreas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("empresa_id", empresaId)
                    .getResultList();

            for (IntAreas per : list) {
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
    public HashMap<Integer, Area> consultarHashTodos(int empresaId) throws Exception {
        HashMap<Integer, Area> hashIntAreas = new HashMap();
        String strQuery = "FROM IntAreas a "
                + "WHERE a.empresasId.id = :empresa_id "
                + "ORDER BY a.nombre ASC";
        try {
            List<IntAreas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("empresa_id", empresaId)
                    .getResultList();
            for (IntAreas per : list) {
                Area area = castEntidadNegocio(per);
                hashIntAreas.put(area.getId(), area);
            }
        } catch (NoResultException e) {
            hashIntAreas = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return hashIntAreas;
    }

    @Override
    public List<Area> consultarTodasFiltro(int empresaId, Integer areaId, Integer areaCargoId, Integer personaId) throws Exception {
        List<Area> listResult = new ArrayList();
        try {
            String strQuery = "SELECT DISTINCT ar.* FROM gp_tareas t "
                    + "INNER JOIN gp_agrupadores a ON a.id= t.gp_agrupadores_id "
                    + "INNER JOIN gp_proyectos p ON p.id = a.gp_proyectos_id "
                    + "INNER JOIN int_personas per "
                    + "ON (per.areas_id = p.personas_id OR per.areas_id = p.personas_id_crea "
                    + "OR t.personas_id_crea = p.personas_id) "
                    + "INNER JOIN int_areas ar ON ar.personas_id = per.id "
                    + "WHERE ar.empresas_id = :empresa_id ";
            if (areaId != null || areaCargoId != null || areaCargoId != null) {
                strQuery += "AND ( ";
            }
            if (areaId != null) {
                strQuery += "ar.id = :area_id ";
            }
            if (areaCargoId != null) {
                strQuery += "OR ar.id = :area_cargo_id ";
            }
            if (personaId != null) {
                strQuery += "OR t.personas_id = :persona_tarea_id OR p.personas_id_crea = :persona_proyecto_crea OR t.personas_id_crea = :persona_tarea_crea ";
            }
            if (areaId != null || areaCargoId != null || areaCargoId != null) {
                strQuery += ") ";
            }
            strQuery += "ORDER BY ar.nombre ASC";
            Query query = em.createNativeQuery(strQuery, IntAreas.class);
            query.setParameter("empresa_id", empresaId);
            if (areaId != null) {
                query.setParameter("area_id", areaId);
            }
            if (areaCargoId != null) {
                query.setParameter("area_cargo_id", areaCargoId);
            }
            if (personaId != null) {
                query.setParameter("persona_id", personaId);
                query.setParameter("persona_proyecto_crea", personaId);
                query.setParameter("persona_tarea_crea", personaId);
            }
            List<IntAreas> list = query.getResultList();
            for (IntAreas per : list) {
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

    public static Area castEntidadNegocio(IntAreas per) {
        Area obj = new Area();
        obj.setId(per.getId());
        obj.setEmpresa(new GnEmpresa(per.getEmpresasId().getId()));
        obj.setMaeTipoArea(per.getMaeTipoArea());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        if (per.getAreasId() != null) {
            Area area = new Area(per.getAreasId().getId());
            area.setNombre(per.getAreasId().getNombre());
            area.setDescripcion(per.getAreasId().getDescripcion());
            obj.setArea(area);
        }
        if (per.getPersonasId() != null) {
            Persona persona = new Persona(per.getPersonasId().getId());
            persona.setNombres(per.getPersonasId().getNombres());
            persona.setApellidos(per.getPersonasId().getApellidos());
            persona.setNombreCompleto(per.getPersonasId().getNombreCompleto());
            obj.setPersona(persona);
        }
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static IntAreas castNegocioEntidad(Area obj) {
        IntAreas per = new IntAreas();
        per.setId(obj.getId());
        per.setEmpresasId(new GnEmpresas(obj.getEmpresa().getId()));
        per.setMaeTipoArea(obj.getMaeTipoArea());
        per.setNombre(obj.getNombre());
        per.setDescripcion(obj.getDescripcion());
        if (obj.getArea() != null) {
            per.setAreasId(new IntAreas(obj.getArea().getId()));
        }
        if (obj.getPersona() != null) {
            per.setPersonasId(new IntPersonas(obj.getPersona().getId()));
        }
        //Auditoria
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        return per;
    }

    @Override
    public Area consultarPorPersona(int idPersona) throws Exception {
        Area area = null;
        try {
            String strQuery = "FROM IntAreas a "
                    + "WHERE a.personasId.id = :personasId "
                    + "ORDER BY a.id ASC";
            List<IntAreas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("personasId", idPersona)
                    .getResultList();

            if (!list.isEmpty()) {
                area = castEntidadNegocio(list.get(0));
            }
        } catch (NoResultException e) {
            area = null;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return area;
    }

}
