/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.gestion;

import com.saviasaludeps.intrasavia.dominio.administracion.GnEmpresa;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.ejb.entidades.GnEmpresas;
import com.saviasaludeps.intrasavia.ejb.entidades.GpProyectos;
import com.saviasaludeps.intrasavia.ejb.entidades.GpTareas;
import com.saviasaludeps.intrasavia.ejb.entidades.IntAreas;
import com.saviasaludeps.intrasavia.ejb.entidades.IntPersonas;
import com.saviasaludeps.intrasavia.ejb.entidades.IntProveedores;
import com.saviasaludeps.intrasavia.ejb.entidades.PcContratos;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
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
@Remote(ProyectoRemoto.class)
@Local(ProyectoLocal.class)
public class ProyectoServicio extends GenericoServicio implements ProyectoLocal, ProyectoRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM GpProyectos p "
                    + "WHERE p.empresasId.id = :empresa_id ";
            if (paramConsulta.getParametroConsulta1() != null
                    || paramConsulta.getParametroConsulta2() != null) {
                String where = "";
                if (paramConsulta.getParametroConsulta1() != null) {
                    where += "AND ( ";
                    where += "p.areasId.id = " + paramConsulta.getParametroConsulta1() + " ";
                    where += "OR p.personasId.areasId.id = " + paramConsulta.getParametroConsulta1() + " ";
                    where += "OR p.personasIdCrea.areasId.id = " + paramConsulta.getParametroConsulta1() + " ";
                }
                if (paramConsulta.getParametroConsulta2() != null) {
                    if (where.equals("")) {
                        where += "AND ( ";
                    } else {
                        where += "OR ";
                    }
                    where += "p.personasId.id = " + paramConsulta.getParametroConsulta2() + " ";
                    where += "OR p.personasIdCrea.id = " + paramConsulta.getParametroConsulta2() + " ";
                }
                where += ") ";
                strQuery += where;
            }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "nombre":
                            strQuery += "AND p.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "area.id":
                            strQuery += "AND p.areasId.id = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            if (e.getValue() instanceof Persona) {
                                Persona persona = (Persona) e.getValue();
                                strQuery += "AND p.personasId.id = " + persona.getId() + " ";
                            } else {
                                strQuery += "AND p.personasId.id = " + e.getValue() + " ";
                            }
                            break;
                        case "personaCrea.id":
                            if (e.getValue() instanceof Persona) {
                                Persona persona = (Persona) e.getValue();
                                strQuery += "AND p.personasIdCrea.id = " + persona.getId() + " ";
                            } else {
                                strQuery += "AND p.personasIdCrea.id = " + e.getValue() + " ";
                            }
                            break;
                        case "proveedor.id":
                            strQuery += "AND p.proveedoresId.id = " + e.getValue() + " ";
                            break;
                        case "contrato":
                            strQuery += "AND p.contrato = " + e.getValue() + " ";
                            break;
                        case "estado":
                            strQuery += "AND p.estado = " + e.getValue() + " ";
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
    public List<Proyecto> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Proyecto> listResult = new ArrayList();
        try {
            String strQuery = "FROM GpProyectos p "
                    + "WHERE p.empresasId.id = :empresa_id ";
            if (paramConsulta.getParametroConsulta1() != null
                    || paramConsulta.getParametroConsulta2() != null) {
                String where = "";
                if (paramConsulta.getParametroConsulta1() != null) {
                    where += "AND ( ";
                    where += "p.areasId.id = " + paramConsulta.getParametroConsulta1() + " ";
                    where += "OR p.personasId.areasId.id = " + paramConsulta.getParametroConsulta1() + " ";
                }
                if (paramConsulta.getParametroConsulta2() != null) {
                    if (where.equals("")) {
                        where += "AND ( ";
                    } else {
                        where += "OR ";
                    }
                    where += "p.personasId.id = " + paramConsulta.getParametroConsulta2() + " ";
                    where += "OR p.personasIdCrea.id = " + paramConsulta.getParametroConsulta2() + " ";
                }
                where += ") ";
                strQuery += where;
            }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "nombre":
                            strQuery += "AND p.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "area.id":
                            strQuery += "AND p.areasId.id = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            if (e.getValue() instanceof Persona) {
                                Persona persona = (Persona) e.getValue();
                                strQuery += "AND p.personasId.id = " + persona.getId() + " ";
                            } else {
                                strQuery += "AND p.personasId.id = " + e.getValue() + " ";
                            }
                            break;
                        case "personaCrea.id":
                            if (e.getValue() instanceof Persona) {
                                Persona persona = (Persona) e.getValue();
                                strQuery += "AND p.personasIdCrea.id = " + persona.getId() + " ";
                            } else {
                                strQuery += "AND p.personasIdCrea.id = " + e.getValue() + " ";
                            }
                            break;
                        case "proveedor.id":
                            strQuery += "AND p.proveedoresId.id = " + e.getValue() + " ";
                            break;
                        case "contrato":
                            strQuery += "AND p.contrato = " + e.getValue() + " ";
                            break;
                        case "estado":
                            strQuery += "AND p.estado = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "p." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "p.nombre ASC";
            }
            List<GpProyectos> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (GpProyectos per : list) {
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
    public List<Proyecto> consultarListaSinPaginacion(ParamConsulta paramConsulta) throws Exception {
        List<Proyecto> listResult = new ArrayList();
        try {
            String strQuery = "FROM GpProyectos p "
                    + "WHERE p.empresasId.id = :empresa_id ";
            if (paramConsulta.getParametroConsulta1() != null
                    || paramConsulta.getParametroConsulta2() != null) {
                String where = "";
                if (paramConsulta.getParametroConsulta1() != null) {
                    where += "AND ( ";
                    where += "p.areasId.id = " + paramConsulta.getParametroConsulta1() + " ";
                }
                if (paramConsulta.getParametroConsulta2() != null) {
                    if (where.equals("")) {
                        where += "AND ( ";
                    } else {
                        where += "OR ";
                    }
                    where += "p.personasId.id = " + paramConsulta.getParametroConsulta2() + " ";
                }
                where += ") ";
                strQuery += where;
            }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "nombre":
                            strQuery += "AND p.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "area.id":
                            strQuery += "AND p.areasId.id = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            strQuery += "AND p.personasId.id = " + e.getValue() + " ";
                            break;
                        case "proveedor.id":
                            strQuery += "AND p.proveedoresId.id = " + e.getValue() + " ";
                            break;
                        case "contrato":
                            strQuery += "AND p.contrato = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "p." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "p.nombre ASC";
            }
            List<GpProyectos> list = getEntityManager().createQuery(strQuery)
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (GpProyectos per : list) {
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
    public Proyecto consultar(int id) throws Exception {
        Proyecto objRes = null;
        try {
            objRes = castEntidadNegocio((GpProyectos) getEntityManager().find(GpProyectos.class, id));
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
    public int insertar(Proyecto obj) throws Exception {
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
    public void actualizar(Proyecto obj) throws Exception {
        try {
            //getEntityManager().merge(castNegocioEntidad(obj));
            GpProyectos proyecto = castNegocioEntidad(obj);

            String hql = "UPDATE GpProyectos SET "
                    + " nombre = :nombre,"
                    + " descripcion = :descripcion,"
                    + " fechaInicio = :fechaInicio, "
                    + " fechaFin = :fechaFin, "
                    + " fechaInicioReal = :fechaInicioReal, "
                    + " fechaFinReal = :fechaFinReal,"
                    + " avance = :avance, "
                    + " costo = :costo,"
                    + " estado = :estado, ";
            if (proyecto.getEmpresasId() != null
                    && proyecto.getEmpresasId().getId() > 0) {
                hql += " empresasId.id = :empresasId, ";
            }
            if (proyecto.getAreasId() != null
                    && proyecto.getAreasId().getId() > 0) {
                hql += " areasId.id = :areasId, ";
            }
            hql += " pcContratosId.id = :pcContratosId, ";
            if (proyecto.getPersonasId() != null
                    && proyecto.getPersonasId().getId() > 0) {
                hql += " personasId.id = :personasId, ";
            }
            hql += " proveedoresId.id = :proveedoresId, ";
            hql += " sistemasId.id = :sistemasId, ";
            hql += " usuarioCrea = :usuarioCrea,"
                    + " terminalCrea = :terminalCrea,"
                    + " fechaHoraCrea = :fechaHoraCrea,"
                    + " usuarioModifica = :usuarioModifica,"
                    + " terminalModifica = :terminalModifica,"
                    + " fechaHoraModifica = :fechaHoraModifica "
                    + " WHERE id = :id";
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("nombre", proyecto.getNombre());
            query.setParameter("descripcion", proyecto.getDescripcion());
            query.setParameter("fechaInicio", proyecto.getFechaInicio());
            query.setParameter("fechaFin", proyecto.getFechaFin());
            query.setParameter("fechaInicioReal", proyecto.getFechaInicioReal());
            query.setParameter("fechaFinReal", proyecto.getFechaFinReal());
            query.setParameter("avance", proyecto.getAvance());
            query.setParameter("costo", proyecto.getCosto());
            query.setParameter("estado", proyecto.getEstado());
            if (proyecto.getEmpresasId() != null
                    && proyecto.getEmpresasId().getId() > 0) {
                query.setParameter("empresasId", proyecto.getEmpresasId().getId());
            }
            if (proyecto.getAreasId() != null
                    && proyecto.getAreasId().getId() > 0) {
                query.setParameter("areasId", proyecto.getAreasId().getId());
            }
            if (proyecto.getPcContratosId() != null
                    && proyecto.getPcContratosId().getId() > 0) {
                query.setParameter("pcContratosId", proyecto.getPcContratosId().getId());
            } else {
                query.setParameter("pcContratosId", null);
            }
            if (proyecto.getPersonasId() != null
                    && proyecto.getPersonasId().getId() > 0) {
                query.setParameter("personasId", proyecto.getPersonasId().getId());
            }
            if (proyecto.getProveedoresId() != null
                    && proyecto.getProveedoresId().getId() > 0) {
                query.setParameter("proveedoresId", proyecto.getProveedoresId().getId());
            } else {
                query.setParameter("proveedoresId", null);
            }
            if (proyecto.getSistemasId() != null
                    && proyecto.getSistemasId().getId() > 0) {
                query.setParameter("sistemasId", proyecto.getSistemasId().getId());
            } else {
                query.setParameter("sistemasId", null);
            }
            query.setParameter("usuarioCrea", proyecto.getUsuarioCrea());
            query.setParameter("terminalCrea", proyecto.getTerminalCrea());
            query.setParameter("fechaHoraCrea", proyecto.getFechaHoraCrea());
            query.setParameter("usuarioModifica", proyecto.getUsuarioModifica());
            query.setParameter("terminalModifica", proyecto.getTerminalModifica());
            query.setParameter("fechaHoraModifica", proyecto.getFechaHoraModifica());
            query.setParameter("id", proyecto.getId());
            query.executeUpdate();
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public Proyecto eliminar(int id) throws Exception {
        Proyecto obj = null;
        try {
            GpProyectos ent = getEntityManager().find(GpProyectos.class, id);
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
    public List<Proyecto> consultarTodos(int empresaId, Integer areaId, Integer areaCargoId,
            Integer personaId, Integer[] estados) throws Exception {
        List<Proyecto> listResult = new ArrayList();
        try {
            String strQuery = "SELECT p FROM GpProyectos p "
                    + "WHERE p.empresasId.id = :empresa_id ";
            if (personaId != null) {
                if (areaId == null && areaCargoId == null) {
                    strQuery += "AND (p.personasId.id = :persona_id ";
                    strQuery += "OR p.personasIdCrea.id = :persona_id) ";
                } else if (areaId != null && areaCargoId == null) {
                    strQuery += "AND (p.areasId.id = :area_id ";
                    strQuery += "OR p.personasIdCrea.id = :persona_id ";
                    strQuery += "OR p.personasId.id = :persona_id) ";
                } else if (areaId != null && areaCargoId != null) {
                    strQuery += "AND (p.areasId.id = :area_cargo_id ";
                    strQuery += "OR p.personasIdCrea.areasId.id = :area_id ";
                    strQuery += "OR p.personasIdCrea.areasId.id = :area_cargo_id ";
                    strQuery += "OR p.personasId.areasId.id = :area_cargo_id ";
                    strQuery += "OR p.personasId.id = :persona_id) ";
                }
            }

            if (estados != null) {
                boolean primero = true;
                for (int i = 0; i <= (estados.length - 1); i++) {
                    if (primero) {
                        strQuery += "AND (p.estado = " + estados[i] + " ";
                        primero = false;
                    } else {
                        strQuery += "OR p.estado = " + estados[i] + " ";
                    }
                }
                strQuery += ") ";
            }
            strQuery += "ORDER BY p.nombre ASC";
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("empresa_id", empresaId);
            if (personaId != null) {
                query.setParameter("persona_id", personaId);
                if (areaId == null && areaCargoId == null) {
                    query.setParameter("area_id", areaId);
                } else if (areaId != null && areaCargoId == null) {
                    query.setParameter("area_id", areaId);
                } else if (areaId != null && areaCargoId != null) {
                    query.setParameter("area_id", areaId);
                    query.setParameter("area_cargo_id", areaCargoId);
                }
            }
            List<GpProyectos> list = query.getResultList();
            for (GpProyectos per : list) {
                Proyecto obj = castEntidadNegocio(per);
                try {
                    obj.setNombre(per.getNombre());
                } catch (Exception e) {
                    obj.setNombre("- " + per.getNombre());
                }
                listResult.add(obj);
            }
            //PROYECTOS QUE TIENEN TAREAS RELACIONADAS CON EL USUARIO - PERSONA
            if (personaId != null) {
                strQuery = "SELECT DISTINCT p FROM GpTareas t "
                        + "LEFT JOIN t.gpAgrupadoresId a "
                        + "LEFT JOIN a.gpProyectosId p "
                        + "WHERE (p.personasId.id = :persona_tarea_id "
                        + "OR t.personasId.id = :persona_tarea_id "
                        + "OR t.personasIdCrea.id = :persona_tarea_id_crea) ";
                //SI TIENE AREA A CARGO INCLUIR LOS PROYECTOS QUE TIENEN TAREAS 
                //CREADAS POR LOS MIEMBROS O ASIGNADAS A LOS MIEMBROS
                if (areaCargoId != null) {
                    strQuery += "OR (t.personasId.areasId.id = :area_cargo_id "
                            + "OR t.personasIdCrea.areasId.id = :area_cargo_id) ";
                }
                if (estados != null) {
                    boolean primero = true;
                    for (int i = 0; i <= (estados.length - 1); i++) {
                        if (primero) {
                            strQuery += "AND (p.estado = " + estados[i] + " ";
                            primero = false;
                        } else {
                            strQuery += "OR p.estado = " + estados[i] + " ";
                        }
                    }
                    strQuery += ") ";
                }
                strQuery += "ORDER BY p.nombre ASC";
                query = getEntityManager().createQuery(strQuery);
                query.setParameter("persona_tarea_id", personaId);
                query.setParameter("persona_tarea_id_crea", personaId);
                if (areaCargoId != null) {
                    query.setParameter("area_cargo_id", areaCargoId);
                }
                list = query.getResultList();
                for (GpProyectos per : list) {
                    if (per != null) {
                        Proyecto obj = castEntidadNegocio(per);
                        try {
                            obj.setNombre(per.getNombre());
                        } catch (Exception e) {
                            obj.setNombre("- " + per.getNombre());
                        }
                        //Prevenir duplicados en lista debido a doble select
                        //TODO Cambiar el query para evitar double select
                        if (!isSetProyecto(listResult, obj.getId())) {
                            listResult.add(obj);
                        }
                    }
                }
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

    public static Proyecto castEntidadNegocio(GpProyectos per) {
        Proyecto obj = new Proyecto();
        obj.setId(per.getId());
        obj.setEmpresa(new GnEmpresa(per.getEmpresasId().getId()));
        if (per.getProveedoresId() != null) {
            obj.setProveedor(new Proveedor(per.getProveedoresId().getId(), per.getProveedoresId().getNombreComercial(), per.getProveedoresId().getRazonSocial()));
        }
        if (per.getPcContratosId() != null) {
            obj.setContrato(new Contrato(per.getPcContratosId().getId(), per.getPcContratosId().getNumero(), per.getPcContratosId().getTipoContrato()));
        }
        obj.setArea(new Area(per.getAreasId().getId(), per.getAreasId().getNombre(), per.getAreasId().getDescripcion()));
        if (per.getPersonasIdCrea() != null) {
            Persona personaCrea = new Persona(per.getPersonasId().getId(), per.getPersonasIdCrea().getNombreCompleto());
            if (per.getPersonasIdCrea().getCorreoElectronico() != null) {
                personaCrea.setCorreoElectronico(per.getPersonasIdCrea().getCorreoElectronico());
            }
            obj.setPersonaCrea(personaCrea);
        }
        Persona persona = new Persona(per.getPersonasId().getId(), per.getPersonasId().getNombreCompleto());
        obj.setPersona(persona);
        if (per.getPersonasId().getCorreoElectronico() != null) {
            persona.setCorreoElectronico(per.getPersonasId().getCorreoElectronico());
        }
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        obj.setTipoGenerico(per.getTipoGenerico());
        obj.setFechaInicio(per.getFechaInicio());
        obj.setFechaFin(per.getFechaFin());
        obj.setFechaInicioReal(per.getFechaInicioReal());
        obj.setFechaFinReal(per.getFechaFinReal());
        obj.setAvance(per.getAvance());
        obj.setCosto(per.getCosto().doubleValue());
        obj.setEstado(per.getEstado());
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static GpProyectos castNegocioEntidad(Proyecto obj) {
        GpProyectos per = new GpProyectos();
        per.setId(obj.getId());
        per.setEmpresasId(new GnEmpresas(obj.getEmpresa().getId()));
        if (obj.getProveedor() != null) {
            per.setProveedoresId(new IntProveedores(obj.getProveedor().getId()));
        }
        if (obj.getContrato() != null) {
            per.setPcContratosId(new PcContratos(obj.getContrato().getId()));
        }
        per.setAreasId(new IntAreas(obj.getArea().getId()));
        per.setPersonasId(new IntPersonas(obj.getPersona().getId()));
        if (obj.getPersonaCrea() != null) {
            per.setPersonasIdCrea(new IntPersonas(obj.getPersonaCrea().getId()));
        }
        per.setNombre(obj.getNombre());
        per.setDescripcion(obj.getDescripcion());
        per.setTipoGenerico(obj.isTipoGenerico());
        per.setFechaInicio(obj.getFechaInicio());
        per.setFechaFin(obj.getFechaFin());
        per.setFechaInicioReal(obj.getFechaInicioReal());
        per.setFechaFinReal(obj.getFechaFinReal());
        per.setAvance(obj.getAvance());
        per.setCosto(new BigDecimal(obj.getCosto()));
        per.setEstado(obj.getEstado());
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
    public void actualizarAvance(int idProyecto) throws Exception {
        try {
            String strQuery = "FROM GpTareas t "
                    + "WHERE t.gpAgrupadoresId.gpProyectosId.id = :proyecto_id ";
            List<GpTareas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("proyecto_id", idProyecto)
                    .getResultList();
            int registros = 0;
            int avanceAcumulado = 0;
            int avance = 0;
            Date fechaInicio = null;
            Date fechaFin = null;
            for (GpTareas perTareas : list) {
                if (perTareas.getRecurrencia() == Tarea.RECURRENCIA_NO_RECURRENTE && perTareas.getEstado() != Tarea.ESTADO_CANCELADO) {
                    registros++;
                    avanceAcumulado += perTareas.getAvance();
                    if (perTareas.getFechaInicioReal() != null) {
                        if (fechaInicio == null) {
                            fechaInicio = perTareas.getFechaInicioReal();
                        } else {
                            if (perTareas.getFechaInicioReal().before(fechaInicio)) {
                                fechaInicio = (Date) perTareas.getFechaInicioReal().clone();
                            }
                        }
                    }
                    if (perTareas.getFechaFinReal() != null) {
                        if (fechaFin == null) {
                            fechaFin = perTareas.getFechaFinReal();
                        } else {
                            if (perTareas.getFechaFinReal().after(fechaFin)) {
                                fechaFin = (Date) perTareas.getFechaFinReal().clone();
                            }
                        }
                    }
                }
            }
            if (registros == 0) {
                avance = 100;
            } else {
                avance = (int) Math.round(avanceAcumulado / registros);
            }
            String estado = "";
            /*
            Se remueve para permitir ingresar más tareas 
            if (avance == 100) {
                estado = " estado = " + Proyecto.ESTADO_FINALIZADO + ",";
            }
             */
            //ACTUALIZACION DE PROYECTO
            Proyecto proyecto = castEntidadNegocio((GpProyectos) getEntityManager().find(GpProyectos.class, idProyecto));
            String hql = "UPDATE GpProyectos SET ";
            if (proyecto.getFechaInicioReal() == null && avance >= 1) {
                hql += "fechaInicioReal = :fechaInicioReal, ";
            }
            if (proyecto.getFechaFinReal() == null && avance == 100) {
                hql += "fechaFinReal = :fechaFinReal, ";
            }
            hql += "avance = :avance ";
            hql += "WHERE id = :id";
            Query query = getEntityManager().createQuery(hql);
            if (proyecto.getFechaInicioReal() == null && avance >= 1) {
                query.setParameter("fechaInicioReal", new Date());
            }
            if (proyecto.getFechaFinReal() == null && avance == 100) {
                query.setParameter("fechaFinReal", new Date());
            }
            query.setParameter("avance", avance);
            query.setParameter("id", idProyecto);
            query.executeUpdate();
        } catch (NoResultException e) {
            Exception(CONSULTAR_TODOS, e);
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
    }

    public boolean isSetProyecto(final List<Proyecto> list, final int id) {
        return list.stream().filter(o -> o.getId() == id).findFirst().isPresent();
    }

    @Override
    public List<Proyecto> consultarTodosPorEmpresa(int empresaId) throws Exception {
        List<Proyecto> listResult = new ArrayList();
        try {
            String strQuery = "SELECT p FROM GpProyectos p "
                    + "WHERE p.empresasId.id = :empresa_id ";
            strQuery += "ORDER BY p.nombre ASC";
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("empresa_id", empresaId);
            List<GpProyectos> list = query.getResultList();
            for (GpProyectos per : list) {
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
