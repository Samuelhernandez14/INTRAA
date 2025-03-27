/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.registro;

import com.saviasaludeps.intrasavia.dominio.administracion.GnEmpresa;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.ejb.entidades.GnEmpresas;
import com.saviasaludeps.intrasavia.ejb.entidades.GnUsuarios;
import com.saviasaludeps.intrasavia.ejb.entidades.GpConfiguracion;
import com.saviasaludeps.intrasavia.ejb.entidades.IntAreas;
import com.saviasaludeps.intrasavia.ejb.entidades.IntPersonas;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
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
@Remote(PersonaRemoto.class)
@Local(PersonaLocal.class)
public class PersonaServicio extends GenericoServicio implements PersonaLocal, PersonaRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM IntPersonas p "
                    + "WHERE p.empresasId.id = :empresaid ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "maeTipo":
                            strQuery += "AND p.maeTipoId = " + (String) e.getValue() + " ";
                            break;
                        case "documento":
                            strQuery += "AND p.documento LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "nombres":
                            strQuery += "AND p.nombres LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "apellidos":
                            strQuery += "AND p.apellidos LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "maeEstado":
                            strQuery += "AND p.maeEstadoId = " + (String) e.getValue() + " ";
                            break;
                        case "maeSede":
                            strQuery += "AND p.maeSedeId = " + (String) e.getValue() + " ";
                            break;
                        case "area.id":
                            strQuery += "AND p.areasId.id = " + e.getValue() + " ";
                            break;
                        case "maeCargo":
                            strQuery += "AND p.maeCargoId = " + (String) e.getValue() + " ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .setParameter("empresaid", paramConsulta.getEmpresaId())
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
    public List<Persona> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Persona> listResult = new ArrayList();
        try {
            String strQuery = "FROM IntPersonas p "
                    + "WHERE p.empresasId.id = :empresaid ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "maeTipo":
                            strQuery += "AND p.maeTipoId = " + (String) e.getValue() + " ";
                            break;
                        case "documento":
                            strQuery += "AND p.documento LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "nombres":
                            strQuery += "AND p.nombres LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "apellidos":
                            strQuery += "AND p.apellidos LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "maeEstado":
                            strQuery += "AND p.maeEstadoId = " + (String) e.getValue() + " ";
                            break;
                        case "maeSede":
                            strQuery += "AND p.maeSedeId = " + (String) e.getValue() + " ";
                            break;
                        case "area.id":
                            strQuery += "AND p.areasId.id = " + e.getValue() + " ";
                            break;
                        case "maeCargo":
                            strQuery += "AND p.maeCargoId = " + (String) e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "p." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "p.fechaHoraCrea DESC";
            }
            List<IntPersonas> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("empresaid", paramConsulta.getEmpresaId())
                    .getResultList();
            for (IntPersonas per : list) {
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
    public Persona consultar(int id) throws Exception {
        Persona objRes = null;
        try {
            objRes = castEntidadNegocio((IntPersonas) getEntityManager().find(IntPersonas.class, id));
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
    public int insertar(Persona obj) throws Exception {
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
    public void actualizar(Persona obj) throws Exception {
        try {
//            IntPersonas persona = castNegocioEntidad(obj);
            String hql = "UPDATE IntPersonas SET "
                    + "usuarioAsignado = :usuarioAsignado, "
                    + "maeTipoId = :maeTipo, "
                    + "maeTipoDocumentoId = :maeTipoDocumento, "
                    + "documento = :documento, "
                    + "nombres = :nombres, "
                    + "apellidos = :apellidos, "
                    + "nombreCompleto = :nombreCompleto, "
                    + "maeEstadoId = :maeEstado, "
                    + "maeCargoId = :maeCargo, "
                    + "maeSedeId = :maeSede, "
                    + "correoElectronico = :correoElectronico, "
                    + "telefono = :telefono, "
                    + "celular = :celular, "
                    + "fechaNacimiento = :fechaNacimiento, "
                    + "modProyectos = :modProyectos, "
                    + "modContratos = :modContratos, "
                    + "modSistemas = :modSistemas, "
                    + "modSolicitudesDesarrollo = :modSolicitudesDesarrollo, ";
            if (obj.getEmpresa() != null
                    && obj.getEmpresa().getId() > 0) {
                hql += "empresasId.id = :empresasId, ";
            }
            if (obj.getUsuario() != null
                    && obj.getUsuario().getId() > 0) {
                hql += "usuariosId.id = :usuariosId, ";
            }
            if (obj.getArea() != null
                    && obj.getArea().getId() > 0) {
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
            query.setParameter("usuarioAsignado", obj.isUsuarioAsignado());
            query.setParameter("maeTipo", obj.getMaeTipo());
            query.setParameter("maeTipoDocumento", obj.getMaeTipoDocumento());
            query.setParameter("documento", obj.getDocumento());
            query.setParameter("nombres", obj.getNombres());
            query.setParameter("apellidos", obj.getApellidos());
            query.setParameter("nombreCompleto", obj.getNombreCompleto());
            query.setParameter("maeEstado", obj.getMaeEstado());
            query.setParameter("maeCargo", obj.getMaeCargo());
            query.setParameter("maeSede", obj.getMaeSede());
            query.setParameter("correoElectronico", obj.getCorreoElectronico());
            query.setParameter("telefono", obj.getTelefono());
            query.setParameter("celular", obj.getCelular());
            query.setParameter("fechaNacimiento", obj.getFechaNacimiento());
            query.setParameter("modProyectos", obj.isModProyectos());
            query.setParameter("modContratos", obj.isModContratos());
            query.setParameter("modSistemas", obj.isModSistemas());
            query.setParameter("modSolicitudesDesarrollo", obj.isModSolicitudesDllo());
            if (obj.getEmpresa() != null
                    && obj.getEmpresa().getId() > 0) {
                query.setParameter("empresasId", obj.getEmpresa().getId());
            }
            if (obj.getUsuario() != null
                    && obj.getUsuario().getId() > 0) {
                query.setParameter("usuariosId", obj.getUsuario().getId());
            }
            if (obj.getArea() != null
                    && obj.getArea().getId() > 0) {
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
    public Persona eliminar(int id) throws Exception {
        Persona obj = null;
        try {
            IntPersonas ent = getEntityManager().find(IntPersonas.class, id);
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
    public List<Persona> consultarTodas(int empresaId) throws Exception {
        List<Persona> listResult = new ArrayList();
        try {
            String strQuery = "FROM IntPersonas p "
                    + "WHERE p.empresasId.id = :empresaid "
                    + "ORDER BY p.nombreCompleto ASC";
            List<IntPersonas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("empresaid", empresaId)
                    .getResultList();
            for (IntPersonas per : list) {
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
    public List<Persona> consultarTodas(int empresaId, Integer modulo) throws Exception {
        List<Persona> listResult = new ArrayList();
        try {
            String strQuery = "FROM IntPersonas p "
                    + "WHERE p.empresasId.id = :empresaid ";
            if (modulo != null) {
                switch (modulo) {
                    case Persona.MODULO_PROYECTOS:
                        strQuery += "AND modProyectos = TRUE ";
                        break;
                    case Persona.MODULO_SOLICITUDES_DESARROLLO:
                        strQuery += "AND modSolicitudesDesarrollo = TRUE ";
                        break;
                    case Persona.MODULO_CONTRATOS:
                        strQuery += "AND modContratos = TRUE ";
                        break;
                    case Persona.MODULO_SISTEMAS:
                        strQuery += "AND modSistemas = TRUE ";
                        break;
//                    case Persona.MODULO_EVALUACION_DESEMPENO:
//                        strQuery += "AND modEvaluacionDesempeno = TRUE ";
//                        break;
                }
            }
            strQuery += "ORDER BY p.nombreCompleto ASC";
            List<IntPersonas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("empresaid", empresaId)
                    .getResultList();
            for (IntPersonas per : list) {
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
    public List<Persona> consultarLista(int empresaId, Integer areaId,
            Integer areaCargoId, Integer personaId, Integer proyectoId, String nombre, Integer modulo) throws Exception {
        List<Persona> listResult = new ArrayList();
        try {
            String strQuery;
            if (proyectoId == null) {
                strQuery = "SELECT p "
                        + "FROM IntPersonas p "
                        + "WHERE p.empresasId.id = :empresaid ";
                if (modulo != null) {
                    switch (modulo) {
                        case Persona.MODULO_PROYECTOS:
                            strQuery += "AND modProyectos = TRUE ";
                            break;
                        case Persona.MODULO_SOLICITUDES_DESARROLLO:
                            strQuery += "AND modSolicitudesDesarrollo = TRUE ";
                            break;
                        case Persona.MODULO_CONTRATOS:
                            strQuery += "AND modContratos = TRUE ";
                            break;
                        case Persona.MODULO_SISTEMAS:
                            strQuery += "AND modSistemas = TRUE ";
                            break;
//                        case Persona.MODULO_EVALUACION_DESEMPENO:
//                            strQuery += "AND modEvaluacionDesempeno = TRUE ";
//                            break;
                    }
                }
            } else {
                strQuery = "SELECT p "
                        + "FROM GpProyectos gp "
                        + "INNER JOIN gp.personasId p "
                        + "WHERE p.empresasId.id = :empresaid "
                        + "AND gp.id = :proyecto ";
            }
            if (areaCargoId != null) {
                strQuery += "AND (p.areasId.id = :area or p.id = :personaId) ";
            }
            if (areaId != null && areaCargoId == null) {
                strQuery += "AND (p.id = :personaId) ";
            }
            if (nombre != null) {
                strQuery += "AND p.nombreCompleto LIKE :nombre ";
            }
            strQuery += "ORDER BY p.nombreCompleto ASC";
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("empresaid", empresaId);
            if (areaCargoId != null && areaId != null) {
                query.setParameter("area", areaCargoId);
                query.setParameter("personaId", personaId);
            }
            if (areaId != null && areaCargoId == null) {
                query.setParameter("personaId", personaId);
            }
            if (proyectoId != null) {
                query.setParameter("proyecto", proyectoId);
            }
            if (nombre != null) {
                query.setParameter("nombre", "%" + nombre + "%");
            }
            List<IntPersonas> list = query.getResultList();
            for (IntPersonas per : list) {
                listResult.add(castEntidadNegocio(per));
            }
            //IntPersonas relacionadas en tareas
            if (personaId != null) {
                strQuery = "SELECT p "
                        + "FROM GpTareas t "
                        + "INNER JOIN t.personasId p "
                        + "WHERE p.empresasId.id = :empresaid "
                        + "AND t.personasIdCrea.id = :persona_id_crea "
                        + "AND t.gpAgrupadoresId.gpProyectosId.estado = 1";
                if (modulo != null) {
                    switch (modulo) {
                        case Persona.MODULO_PROYECTOS:
                            strQuery += "AND p.modProyectos = TRUE ";
                            break;
                        case Persona.MODULO_SOLICITUDES_DESARROLLO:
                            strQuery += "AND p.modSolicitudesDesarrollo = TRUE ";
                            break;
                        case Persona.MODULO_CONTRATOS:
                            strQuery += "AND p.modContratos = TRUE ";
                            break;
                        case Persona.MODULO_SISTEMAS:
                            strQuery += "AND p.modSistemas = TRUE ";
                            break;
//                        case Persona.MODULO_EVALUACION_DESEMPENO:
//                            strQuery += "AND p.modEvaluacionDesempeno = TRUE ";
//                            break;
                    }
                }
                query = getEntityManager().createQuery(strQuery);
                query.setParameter("persona_id_crea", personaId);
                query.setParameter("empresaid", empresaId);
                list = query.getResultList();
                for (IntPersonas per : list) {
                    if (!isSetPersona(listResult, per.getId())) {
                        listResult.add(castEntidadNegocio(per));
                    }
                }
            }
            //IntPersonas relacionadas en proyectos que estan a cargo del usuario 
            if (personaId != null && areaCargoId != null) {
                strQuery = "SELECT p "
                        + "FROM GpProyectos gp "
                        + "INNER JOIN gp.personasId p "
                        + "INNER JOIN gp.personasIdCrea pc "
                        + "WHERE p.empresasId.id = :empresaid "
                        + "AND (gp.personasIdCrea.areasId.id = :area_cargo_id "
                        + "OR gp.personasId.areasId.id = :area_cargo_id "
                        + "OR pc.id = :personas_id )";
                if (modulo != null) {
                    switch (modulo) {
                        case Persona.MODULO_PROYECTOS:
                            strQuery += "AND p.modProyectos = TRUE ";
                            break;
                        case Persona.MODULO_SOLICITUDES_DESARROLLO:
                            strQuery += "AND p.modSolicitudesDesarrollo = TRUE ";
                            break;
                        case Persona.MODULO_CONTRATOS:
                            strQuery += "AND p.modContratos = TRUE ";
                            break;
                        case Persona.MODULO_SISTEMAS:
                            strQuery += "AND p.modSistemas = TRUE ";
                            break;
//                        case Persona.MODULO_EVALUACION_DESEMPENO:
//                            strQuery += "AND p.modEvaluacionDesempeno = TRUE ";
//                            break;
                    }
                }
                query = getEntityManager().createQuery(strQuery);
                query.setParameter("area_cargo_id", areaCargoId);
                query.setParameter("empresaid", empresaId);
                query.setParameter("personas_id", personaId);
                list = query.getResultList();
                for (IntPersonas per : list) {
                    if (!isSetPersona(listResult, per.getId())) {
                        listResult.add(castEntidadNegocio(per));
                    }
                }
            }
            //IntPersonas de proyectos que el usuario creo
            if (personaId != null && areaCargoId == null) {
                strQuery = "SELECT p "
                        + "FROM GpProyectos gp "
                        + "INNER JOIN gp.personasId p "
                        + "INNER JOIN gp.personasIdCrea pc "
                        + "WHERE p.empresasId.id = :empresaid "
                        + "AND (pc.id = :personas_id )";
                if (modulo != null) {
                    switch (modulo) {
                        case Persona.MODULO_PROYECTOS:
                            strQuery += "AND p.modProyectos = TRUE ";
                            break;
                        case Persona.MODULO_SOLICITUDES_DESARROLLO:
                            strQuery += "AND p.modSolicitudesDesarrollo = TRUE ";
                            break;
                        case Persona.MODULO_CONTRATOS:
                            strQuery += "AND p.modContratos = TRUE ";
                            break;
                        case Persona.MODULO_SISTEMAS:
                            strQuery += "AND p.modSistemas = TRUE ";
                            break;
//                        case Persona.MODULO_EVALUACION_DESEMPENO:
//                            strQuery += "AND p.modEvaluacionDesempeno = TRUE ";
//                            break;
                    }
                }
                query = getEntityManager().createQuery(strQuery);
                query.setParameter("empresaid", empresaId);
                query.setParameter("personas_id", personaId);
                list = query.getResultList();
                for (IntPersonas per : list) {
                    if (!isSetPersona(listResult, per.getId())) {
                        listResult.add(castEntidadNegocio(per));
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

    @Override
    public List<Persona> consultarTodasPorArea(Integer[] areasId) throws Exception {
        List<Persona> listResult = new ArrayList();
        try {
            String strQuery = "FROM IntPersonas p "
                    + "WHERE 1 = 1 ";
            if (areasId != null) {
                boolean primeravez = true;
                if (areasId.length > 0) {
                    for (int x = 0; x <= (areasId.length - 1); x++) {
                        if (primeravez) {
                            strQuery += "AND  (p.areasId.id = " + areasId[x] + " ";
                            primeravez = false;
                        } else {
                            strQuery += "OR p.areasId.id = " + areasId[x] + " ";
                        }
                    }
                    strQuery += ") ";
                }
            }
            strQuery += "ORDER BY p.nombres ASC";
            Query query = getEntityManager().createQuery(strQuery);
            List<IntPersonas> list = query
                    .getResultList();
            for (IntPersonas per : list) {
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
    public List<Persona> consultarTodasPorArea(Integer[] areasId, Integer modulo) throws java.lang.Exception {
        List<Persona> listResult = new ArrayList();
        try {
            String strQuery = "FROM IntPersonas p "
                    + "WHERE 1 = 1 ";
            if (areasId != null) {
                boolean primeravez = true;
                if (areasId.length > 0) {
                    for (int x = 0; x <= (areasId.length - 1); x++) {
                        if (primeravez) {
                            strQuery += "AND  (p.areasId.id = " + areasId[x] + " ";
                            primeravez = false;
                        } else {
                            strQuery += "OR p.areasId.id = " + areasId[x] + " ";
                        }
                    }
                    strQuery += ") ";
                }
            }
            if (modulo != null) {
                switch (modulo) {
                    case Persona.MODULO_PROYECTOS:
                        strQuery += "AND p.modProyectos = TRUE ";
                        break;
                    case Persona.MODULO_SOLICITUDES_DESARROLLO:
                        strQuery += "AND p.modSolicitudesDesarrollo = TRUE ";
                        break;
                    case Persona.MODULO_CONTRATOS:
                        strQuery += "AND p.modContratos = TRUE ";
                        break;
                    case Persona.MODULO_SISTEMAS:
                        strQuery += "AND p.modSistemas = TRUE ";
                        break;
//                    case Persona.MODULO_EVALUACION_DESEMPENO:
//                        strQuery += "AND p.modEvaluacionDesempeno = TRUE ";
//                        break;
                }
            }
            strQuery += "ORDER BY p.nombres ASC";
            Query query = getEntityManager().createQuery(strQuery);
            List<IntPersonas> list = query
                    .getResultList();
            for (IntPersonas per : list) {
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
    public List<Persona> consultarTodasPorNombre(int empresaId, String nombre) throws Exception {
        List<Persona> listResult = new ArrayList();
        if (nombre == null || nombre.isEmpty()) {
            return listResult;
        }
        try {
            String strQuery = "FROM IntPersonas p "
                    + "WHERE p.empresasId.id = :empresaid "
                    + "AND p.nombreCompleto LIKE :palabra "
                    + "ORDER BY p.nombreCompleto ASC";
            List<IntPersonas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("empresaid", empresaId)
                    .setParameter("palabra", "%" + nombre + "%")
                    .getResultList();
            for (IntPersonas per : list) {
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

    public static Persona castEntidadNegocio(IntPersonas per) {
        Persona obj = new Persona();
        obj.setId(per.getId());
        obj.setEmpresa(new GnEmpresa(per.getEmpresasId().getId()));
        obj.setMaeTipo(per.getMaeTipoId());
        obj.setMaeTipoDocumento(per.getMaeTipoDocumentoId());
        obj.setMaeEstado(per.getMaeEstadoId());
        obj.setDocumento(per.getDocumento());
        obj.setNombres(per.getNombres());
        obj.setApellidos(per.getApellidos());
        obj.setNombreCompleto(per.getNombreCompleto());
        obj.setCorreoElectronico(per.getCorreoElectronico());
        obj.setTelefono(per.getTelefono());
        obj.setCelular(per.getCelular());
        obj.setUsuarioAsignado(per.getUsuarioAsignado());
        if (obj.isUsuarioAsignado() && per.getUsuariosId() != null) {
            obj.setUsuario(
                    new Usuario(
                            per.getUsuariosId().getId(),
                            per.getUsuariosId().getUsuario(),
                            per.getUsuariosId().getNombre()
                    )
            );
        }
        Area area = new Area(per.getAreasId().getId(), per.getAreasId().getNombre(), per.getAreasId().getDescripcion());
        Integer idPersonaArea = (per.getAreasId().getPersonasId() != null
                && per.getAreasId().getPersonasId().getId() != null)
                ? per.getAreasId().getPersonasId().getId() : null;
        if (per.getGpConfiguracionList() != null) {
            obj.setListaGpConfiguracion(new ArrayList<>());
            com.saviasaludeps.intrasavia.dominio.registro.GpConfiguracion objConfiguracion = new com.saviasaludeps.intrasavia.dominio.registro.GpConfiguracion();
            for (GpConfiguracion gpConfiguracion : per.getGpConfiguracionList()) {
                objConfiguracion.setFechaHoraCrea(gpConfiguracion.getFechaHoraCrea());
                objConfiguracion.setFechaHoraModifica(gpConfiguracion.getFechaHoraModifica());
                objConfiguracion.setId(gpConfiguracion.getId());
                objConfiguracion.setPersona(new Persona(gpConfiguracion.getPersonasId().getId()));
                objConfiguracion.setProyectoAsignacion(gpConfiguracion.getProyectoAsignacion());
                objConfiguracion.setProyectoGestion(gpConfiguracion.getProyectoGestion());
                objConfiguracion.setReporteDiario(gpConfiguracion.getReporteDiario());
                objConfiguracion.setTareaAsignacion(gpConfiguracion.getTareaAsignacion());
                objConfiguracion.setTareaGestion(gpConfiguracion.getTareaGestion());
                objConfiguracion.setTareaVence(gpConfiguracion.getTareaVence());
                objConfiguracion.setTareaVencida(gpConfiguracion.getTareaVencida());
                objConfiguracion.setTerminalCrea(gpConfiguracion.getTerminalCrea());
                objConfiguracion.setTerminalModifica(gpConfiguracion.getTerminalModifica());
                objConfiguracion.setUsuarioCrea(gpConfiguracion.getUsuarioCrea());
                objConfiguracion.setUsuarioModifica(gpConfiguracion.getUsuarioModifica());
                obj.getListaGpConfiguracion().add(objConfiguracion);
            }
        }
        area.setPersona(new Persona(idPersonaArea));
        obj.setArea(area);
        obj.setMaeCargo(per.getMaeCargoId());
        obj.setMaeSede(per.getMaeSedeId());
        obj.setModContratos(per.getModContratos());
        obj.setModProyectos(per.getModProyectos());
        obj.setModSistemas(per.getModSistemas());
        obj.setModSolicitudesDllo(per.getModSolicitudesDesarrollo());
        //Auditoría
        obj.setFechaNacimiento(per.getFechaNacimiento());
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static IntPersonas castNegocioEntidad(Persona obj) {
        IntPersonas per = new IntPersonas();
        per.setId(obj.getId());
        per.setEmpresasId(new GnEmpresas(obj.getEmpresa().getId()));
        per.setMaeTipoId(obj.getMaeTipo());
        per.setMaeTipoDocumentoId(obj.getMaeTipoDocumento());
        per.setMaeEstadoId(obj.getMaeEstado());
        per.setDocumento(obj.getDocumento());
        per.setNombres(obj.getNombres());
        per.setApellidos(obj.getApellidos());
        per.setNombreCompleto(obj.getNombres() + " " + obj.getApellidos());
        per.setCorreoElectronico(obj.getCorreoElectronico());
        per.setTelefono(obj.getTelefono());
        per.setCelular(obj.getCelular());
        per.setUsuarioAsignado(obj.isUsuarioAsignado());
        if (obj.isUsuarioAsignado()) {
            if (obj.getUsuario() != null) {
                per.setUsuariosId(new GnUsuarios(obj.getUsuario().getId()));
            }
        }
        per.setAreasId(new IntAreas(obj.getArea().getId()));
        per.setMaeCargoId(obj.getMaeCargo());
        per.setMaeSedeId(obj.getMaeSede());
        per.setModContratos(obj.isModContratos());
        per.setModProyectos(obj.isModProyectos());
        per.setModSistemas(obj.isModSistemas());
        per.setModSolicitudesDesarrollo(obj.isModSolicitudesDllo());
        //Auditoria
        per.setFechaNacimiento(obj.getFechaNacimiento());
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        return per;
    }

    @Override
    public Persona consultarPorUsuario(int usuarioId) throws Exception {
        Persona obj = new Persona();
        try {
            String strQuery = "FROM IntPersonas p "
                    + "WHERE p.usuariosId.id = :usuarioId "
                    + "ORDER BY p.nombreCompleto ASC";
            IntPersonas result = (IntPersonas) getEntityManager().createQuery(strQuery)
                    .setParameter("usuarioId", usuarioId)
                    .setMaxResults(1)
                    .getSingleResult();
            if (result != null) {
                obj = castEntidadNegocio(result);
            }
        } catch (NoResultException e) {
            obj = null;
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return obj;
    }

    @Override
    public List<Persona> consultarTodasFiltroAreaCargo(int empresaId, Integer personaId, Integer personaDirectivoId) throws Exception {
        List<Persona> listResult = new ArrayList();
        try {
            String strQuery = "SELECT p.areasId.personasId "
                    + "FROM IntPersonas p "
                    + "INNER JOIN p.areasId a "
                    + "LEFT JOIN a.personasId pd "
                    + "WHERE p.empresasId.id = :empresaid ";
            if (personaId != null && personaDirectivoId == null) {
                strQuery += "AND p.id = :persona_id ";
            }
            if (personaDirectivoId != null && personaId == null) {
                strQuery += "AND pd.id = :persona_directivo_id ";
            }
            strQuery += "ORDER BY p.nombreCompleto ASC";
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("empresaid", empresaId);
            if (personaId != null) {
                query.setParameter("persona_id", personaId);
            }
            if (personaDirectivoId != null) {
                query.setParameter("persona_directivo_id", personaDirectivoId);
            }
            List<IntPersonas> list = query.getResultList();
            for (IntPersonas per : list) {
                if (!isSetPersona(listResult, per.getId())) {
                    listResult.add(castEntidadNegocio(per));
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

    @Override
    public List<Persona> consultarJefesDeArea(int empresaId, Integer modulo) {
        List<Persona> listResult = new ArrayList();
        try {
            String strQuery = "SELECT p "
                    + "FROM IntAreas a "
                    + "INNER JOIN a.personasId p "
                    + "WHERE p.empresasId.id = :empresaid ";
            if (modulo != null) {
                switch (modulo) {
                    case Persona.MODULO_PROYECTOS:
                        strQuery += "AND p.modProyectos = TRUE ";
                        break;
                    case Persona.MODULO_SOLICITUDES_DESARROLLO:
                        strQuery += "AND p.modSolicitudesDesarrollo = TRUE ";
                        break;
                    case Persona.MODULO_CONTRATOS:
                        strQuery += "AND p.modContratos = TRUE ";
                        break;
                    case Persona.MODULO_SISTEMAS:
                        strQuery += "AND p.modSistemas = TRUE ";
                        break;
//                    case Persona.MODULO_EVALUACION_DESEMPENO:
//                        strQuery += "AND p.modEvaluacionDesempeno = TRUE ";
//                        break;
                }
            }
            strQuery += "ORDER BY p.nombreCompleto ASC";
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("empresaid", empresaId);
            List<IntPersonas> list = query.getResultList();
            for (IntPersonas per : list) {
                listResult.add(castEntidadNegocio(per));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            listResult = new ArrayList();
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    public boolean isSetPersona(final List<Persona> list, final int id) {
        return list.stream().filter(o -> o.getId() == id).findFirst().isPresent();
    }

}
