/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.gestion;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Adjunto;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.GpSprint;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.ejb.entidades.GpAdjuntos;
import com.saviasaludeps.intrasavia.ejb.entidades.GpAgrupadores;
import com.saviasaludeps.intrasavia.ejb.entidades.GpProyectos;
import com.saviasaludeps.intrasavia.ejb.entidades.GpSolicitudes;
import com.saviasaludeps.intrasavia.ejb.entidades.GpTareas;
import com.saviasaludeps.intrasavia.ejb.entidades.IntPersonas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.gestion.TareaRemoto;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TemporalType;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(TareaRemoto.class)
@Local(TareaLocal.class)
public class TareaServicio extends GenericoServicio implements TareaLocal, TareaRemoto {

    private static final SimpleDateFormat formatoCorto = new SimpleDateFormat("yyyy-MM-dd");

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(t) FROM GpTareas t "
                    + "WHERE 1 = 1 ";
            //ESTADOS INTEGER[]
            if (paramConsulta.getParametroConsulta1() != null) {
                Integer[] estados = (Integer[]) paramConsulta.getParametroConsulta1();
                boolean primero = true;
                for (int i = 0; i <= (estados.length - 1); i++) {
                    if (primero) {
                        strQuery += "AND (estado = " + estados[i] + " ";
                        primero = false;
                    } else {
                        strQuery += "OR estado = " + estados[i] + " ";
                    }
                }
                strQuery += ") ";
            }
            //ESTADOS DEL PROYECTO ASOCIADO A LA TAREA
            if (paramConsulta.getParametroConsulta4() != null) {
                Integer[] estados = (Integer[]) paramConsulta.getParametroConsulta4();
                boolean primero = true;
                for (int i = 0; i <= (estados.length - 1); i++) {
                    if (primero) {
                        strQuery += "AND (t.gpAgrupadoresId.gpProyectosId.estado = " + estados[i] + " ";
                        primero = false;
                    } else {
                        strQuery += "OR t.gpAgrupadoresId.gpProyectosId.estado = " + estados[i] + " ";
                    }
                }
                strQuery += ") ";
            }
            if (paramConsulta.getParametroConsulta2() != null) {
                if (paramConsulta.getParametroConsulta3() != null) {
                    strQuery += "AND (t.personasId.id = :persona_id "
                            + "OR t.personasIdCrea.id = :persona_id "
                            + "OR t.personasId.areasId.personasId.id = :persona_cargo_id "
                            + "OR t.gpAgrupadoresId.gpProyectosId.personasId.id = :persona_proyecto_id "
                            + "OR t.gpAgrupadoresId.gpProyectosId.personasIdCrea.id = :persona_proyecto_id_crea "
                            + "OR t.personasIdCrea.areasId.id = :area_cargo_id "
                            + "OR t.gpAgrupadoresId.gpProyectosId.areasId.id = :area_proyecto_id) ";
                } else {
                    strQuery += "AND (t.personasId.id = :persona_id "
                            + "OR t.personasIdCrea.id = :persona_id "
                            + "OR t.gpAgrupadoresId.gpProyectosId.personasIdCrea.id = :persona_proyecto_id_crea "
                            + "OR t.gpAgrupadoresId.gpProyectosId.personasId.id = :persona_proyecto_id) ";
                }
            }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "proyecto.id":
                            strQuery += "AND t.gpAgrupadoresId.gpProyectosId.id = " + (String) e.getValue() + " ";
                            break;
                        case "solicitud.id":
                            strQuery += "AND t.gpSolicitudesId.id = " + (String) e.getValue() + " ";
                            break;
                        case "persona.id":
                            strQuery += "AND t.personasId.id = " + (String) e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND t.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "estado":
                            strQuery += "AND t.estado = " + (String) e.getValue() + " ";
                            break;
                        case "tipo":
                            strQuery += "AND t.tipo = " + (String) e.getValue() + " ";
                            break;
                        case "avance":
                            strQuery += "AND t.avance = " + (String) e.getValue() + " ";
                            break;
                        case "recurrencia":
                            strQuery += " AND t.recurrencia = " + (String) e.getValue() + " ";
                            break;
                        case "agrupador.id":
                            String agrupadorHijo = (String) paramConsulta.getFiltros().get("agrupadorHijo.id");
                            if (agrupadorHijo == null) {
                                strQuery += " AND t.gpAgrupadoresId.id = " + e.getValue() + " ";
                            }
                            break;
                        case "proyecto.estado":
                            strQuery += "AND t.gpAgrupadoresId.gpProyectosId.estado = " + e.getValue() + " ";
                            break;
                        case "id":
                            strQuery += "AND t.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            //Fecha
            if (paramConsulta.getParametroConsulta5() != null
                    && paramConsulta.getParametroConsulta6() != null) {
                strQuery += "AND t.fechaHoraCrea BETWEEN '" + formatoCorto.format(paramConsulta.getParametroConsulta5()) + " 00:00:00'"
                        + " AND '" + formatoCorto.format(paramConsulta.getParametroConsulta6()) + " 23:59:59' ";
            } else if (paramConsulta.getParametroConsulta5() != null) {
                strQuery += "AND t.fechaHoraCrea >= '" + formatoCorto.format(paramConsulta.getParametroConsulta5()) + " 00:00:00'";
            } else if (paramConsulta.getParametroConsulta6() != null) {
                strQuery += "AND t.fechaHoraCrea <= '" + formatoCorto.format(paramConsulta.getParametroConsulta6()) + " 23:59:59' ";
            }

            Query query = getEntityManager().createQuery(strQuery);
            if (paramConsulta.getParametroConsulta2() != null) {// Miiembro de un area (Persona)
                query.setParameter("persona_id", (int) paramConsulta.getParametroConsulta2());
                query.setParameter("persona_proyecto_id", (int) paramConsulta.getParametroConsulta2());
                query.setParameter("persona_proyecto_id_crea", (int) paramConsulta.getParametroConsulta2());
                if (paramConsulta.getParametroConsulta3() != null) {//Dueño de area (Persona)
                    query.setParameter("persona_cargo_id", (int) paramConsulta.getParametroConsulta2());
                    query.setParameter("area_proyecto_id", (int) paramConsulta.getParametroConsulta3());
                    query.setParameter("area_cargo_id", (int) paramConsulta.getParametroConsulta3());
                }
            }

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
    public List<Tarea> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Tarea> listResult = new ArrayList();
        try {
            String strQuery = "FROM GpTareas t "
                    + "WHERE 1 = 1 ";
            //ESTADOS INTEGER[]
            if (paramConsulta.getParametroConsulta1() != null) {
                Integer[] estados = (Integer[]) paramConsulta.getParametroConsulta1();
                boolean primero = true;
                for (int i = 0; i <= (estados.length - 1); i++) {
                    if (primero) {
                        strQuery += "AND (estado = " + estados[i] + " ";
                        primero = false;
                    } else {
                        strQuery += "OR estado = " + estados[i] + " ";
                    }
                }
                strQuery += ") ";
            }
            //ESTADOS DEL PROYECTO ASOCIADO A LA TAREA
            if (paramConsulta.getParametroConsulta4() != null) {
                Integer[] estados = (Integer[]) paramConsulta.getParametroConsulta4();
                boolean primero = true;
                for (int i = 0; i <= (estados.length - 1); i++) {
                    if (primero) {
                        strQuery += "AND (t.gpAgrupadoresId.gpProyectosId.estado = " + estados[i] + " ";
                        primero = false;
                    } else {
                        strQuery += "OR t.gpAgrupadoresId.gpProyectosId.estado = " + estados[i] + " ";
                    }
                }
                strQuery += ") ";
            }
            //RELACIONES (TAREAS, PROYECTOS, AREAS, LIDERES, ASIGNADOS, PERSONA CREA)
            if (paramConsulta.getParametroConsulta2() != null) {
                if (paramConsulta.getParametroConsulta3() != null) {
                    strQuery += "AND (t.personasId.id = :persona_id "
                            + "OR t.personasIdCrea.id = :persona_id "
                            + "OR t.personasId.areasId.personasId.id = :persona_cargo_id "
                            + "OR t.gpAgrupadoresId.gpProyectosId.personasId.id = :persona_proyecto_id "
                            + "OR t.gpAgrupadoresId.gpProyectosId.personasIdCrea.id = :persona_proyecto_id_crea "
                            + "OR t.personasIdCrea.areasId.id = :area_cargo_id "
                            + "OR t.gpAgrupadoresId.gpProyectosId.areasId.id = :area_proyecto_id) ";
                } else {
                    strQuery += "AND (t.personasId.id = :persona_id "
                            + "OR t.personasIdCrea.id = :persona_id "
                            + "OR t.gpAgrupadoresId.gpProyectosId.personasIdCrea.id = :persona_proyecto_id_crea "
                            + "OR t.gpAgrupadoresId.gpProyectosId.personasId.id = :persona_proyecto_id) ";
                }
            }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "proyecto.id":
                            strQuery += "AND t.gpAgrupadoresId.gpProyectosId.id = " + e.getValue() + " ";
                            break;
                        case "persona.area.id":
                            strQuery += "AND t.personasId.areasId.id = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            strQuery += "AND t.personasId.id = " + e.getValue() + " ";
                            break;
                        case "solicitud.id":
                            strQuery += "AND t.gpSolicitudesId.id = " + e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND t.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "estado":
                            strQuery += "AND t.estado = " + (String) e.getValue() + " ";
                            break;
                        case "tipo":
                            strQuery += "AND t.tipo = " + (String) e.getValue() + " ";
                            break;
                        case "avance":
                            strQuery += "AND t.avance = " + (String) e.getValue() + " ";
                            break;
                        case "recurrencia":
                            strQuery += " AND t.recurrencia = " + (String) e.getValue() + " ";
                            break;
                        case "agrupador.id":
                            String agrupadorHijo = (String) paramConsulta.getFiltros().get("agrupadorHijo.id");
                            if (agrupadorHijo == null) {
                                strQuery += " AND t.gpAgrupadoresId.id = " + e.getValue() + " ";
                            }
                            break;
                        case "agrupadorHijo.id":
                            strQuery += " AND t.gpAgrupadoresId.id = " + e.getValue() + " ";
                            break;
                        case "proyecto.estado":
                            strQuery += "AND t.gpAgrupadoresId.gpProyectosId.estado = " + e.getValue() + " ";
                            break;
                        case "id":
                            strQuery += "AND t.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            //Fecha
            if (paramConsulta.getParametroConsulta5() != null
                    && paramConsulta.getParametroConsulta6() != null) {
                strQuery += "AND t.fechaHoraCrea BETWEEN '" + formatoCorto.format(paramConsulta.getParametroConsulta5()) + " 00:00:00'"
                        + " AND '" + formatoCorto.format(paramConsulta.getParametroConsulta6()) + " 23:59:59' ";
            } else if (paramConsulta.getParametroConsulta5() != null) {
                strQuery += "AND t.fechaHoraCrea >= '" + formatoCorto.format(paramConsulta.getParametroConsulta5()) + " 00:00:00'";
            } else if (paramConsulta.getParametroConsulta6() != null) {
                strQuery += "AND t.fechaHoraCrea <= '" + formatoCorto.format(paramConsulta.getParametroConsulta6()) + " 23:59:59' ";
            }

            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                String orden = paramConsulta.getOrden();
                if (orden != null) {
                    if (orden.equals("solicitud") || orden.startsWith("solicitud.")) {
                        orden = orden.replaceFirst("^solicitud", "gpSolicitudesId");
                    }
                }
                strQuery += "t." + orden + " " + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "t.fechaInicio DESC";
            }
            Query query = getEntityManager().createQuery(strQuery);
            query.setFirstResult(paramConsulta.getPrimerRegistro());
            query.setMaxResults(paramConsulta.getRegistrosPagina());
            if (paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("persona_id", (int) paramConsulta.getParametroConsulta2());
                query.setParameter("persona_proyecto_id", (int) paramConsulta.getParametroConsulta2());
                query.setParameter("persona_proyecto_id_crea", (int) paramConsulta.getParametroConsulta2());
                if (paramConsulta.getParametroConsulta3() != null) {
                    query.setParameter("persona_cargo_id", (int) paramConsulta.getParametroConsulta2());
                    query.setParameter("area_proyecto_id", (int) paramConsulta.getParametroConsulta3());
                    query.setParameter("area_cargo_id", (int) paramConsulta.getParametroConsulta3());
                }
            }
            List<GpTareas> list = query.getResultList();
            for (GpTareas per : list) {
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
    public Tarea consultar(int id) throws Exception {
        Tarea objRes = null;
        try {
            objRes = castEntidadNegocio((GpTareas) getEntityManager().find(GpTareas.class, id));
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
    public int insertar(Tarea obj) throws Exception {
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
    public void actualizar(Tarea obj) throws Exception {
        try {
            // getEntityManager().merge(castNegocioEntidad(obj));
            String hql = "UPDATE GpTareas SET"
                    + " tipoElemento = :tipoElemento,"
                    + " estado  = :estado,"
                    + " nombre = :nombre,"
                    + " descripcion  = :descripcion,"
                    + " recurrencia = :recurrencia,"
                    + " fechaInicio = :fechaInicio,"
                    + " fechaFin = :fechaFin,"
                    + " fechaInicioReal = :fechaInicioReal,"
                    + " fechaFinReal = :fechaFinReal,"
                    + " maeEstado = :maeEstado,"
                    + " priorizacion = :priorizacion,"
                    + " avance = :avance,"
                    + " usuarioCrea = :usuarioCrea,"
                    + " terminalCrea = :terminalCrea,"
                    + " fechaHoraCrea = :fechaHoraCrea,"
                    + " usuarioModifica = :usuarioModifica,"
                    + " terminalModifica = :terminalModifica,"
                    + " fechaHoraModifica = :fechaHoraModifica ";
            if (obj.getAgrupador() != null) {
                hql += ", gpAgrupadoresId.id = :gpAgrupadoresId ";
            }
            if (obj.getPersona() != null
                    && obj.getPersona().getId() > 0) {
                hql += ", personasId.id = :personasId";
            }
            if (obj.getSolicitud() != null && obj.getSolicitud().getId() != null) {
                hql += ", gpSolicitudesId.id = :gpSolicitudesId";
            }

            hql += " WHERE id = :id";
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("tipoElemento", obj.getTipo());
            query.setParameter("estado", obj.getEstado());
            query.setParameter("nombre", obj.getNombre());
            query.setParameter("descripcion", obj.getDescripcion());
            query.setParameter("recurrencia", obj.getRecurrencia());
            query.setParameter("fechaInicio", obj.getFechaInicio());
            query.setParameter("fechaFin", obj.getFechaFin());
            query.setParameter("fechaInicioReal", obj.getFechaInicioReal());
            query.setParameter("fechaFinReal", obj.getFechaFinReal());
            query.setParameter("maeEstado", obj.getMaeEstado());
            query.setParameter("priorizacion", obj.getPriorizacion());
            //Avance al 99 si el estado es diferente a 3 finalizado y tenia avance al 100
            if (obj.getEstado() != 3 && obj.getAvance() == 100) {
                obj.setAvance(99);
            }
            //Auvance al 100 si el estado es 3 finalizado 
            if (obj.getEstado() == 3) {
                obj.setAvance(100);
            }
            query.setParameter("avance", obj.getAvance());
            query.setParameter("usuarioCrea", obj.getUsuarioCrea());
            query.setParameter("terminalCrea", obj.getTerminalCrea());
            query.setParameter("fechaHoraCrea", obj.getFechaHoraCrea());
            query.setParameter("usuarioModifica", obj.getUsuarioModifica());
            query.setParameter("terminalModifica", obj.getTerminalModifica());
            query.setParameter("fechaHoraModifica", obj.getFechaHoraModifica());
            if (obj.getAgrupador() != null) {
                Integer idAgrupador = (obj.getAgrupadorHijo() != null && obj.getAgrupadorHijo().getId() != null)
                        ? obj.getAgrupadorHijo().getId() : obj.getAgrupador().getId();
                query.setParameter("gpAgrupadoresId", idAgrupador);
            }
            if (obj.getPersona() != null
                    && obj.getPersona().getId() > 0) {
                query.setParameter("personasId", obj.getPersona().getId());
            }

            // Parámetro para la solicitud
            if (obj.getSolicitud() != null && obj.getSolicitud().getId() != null) {
                query.setParameter("gpSolicitudesId", obj.getSolicitud().getId());
            }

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
    public Tarea eliminar(int id) throws Exception {
        Tarea obj = null;
        try {
            GpTareas ent = getEntityManager().find(GpTareas.class, id);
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
    public List<Tarea> consultarTodas(Integer proyectoId, Integer usuarioId) throws Exception {
        List<Tarea> listResult = new ArrayList();
        try {
            String strQuery = "FROM GpTareas t "
                    + "WHERE 1 = 1 ";
            /*
            if (proyectoId != null) {
                strQuery += "AND t.proyectosId.id = :proyecto_id ";
            }*/
            if (usuarioId != null) {
                strQuery += "AND (t.personasId.usuariosId.id = :usuario_id) ";
            }
            strQuery += "ORDER BY t.nombre ASC";
            Query query = getEntityManager().createQuery(strQuery);
            /*if (proyectoId != null) {
                query.setParameter("proyecto_id", proyectoId);
            }*/
            if (usuarioId != null) {
                query.setParameter("usuario_id", usuarioId);
            }
            List<GpTareas> list = query.getResultList();
            for (GpTareas per : list) {
                Tarea obj = castEntidadNegocio(per);
                try {
                    if (!Objects.equals(per.getPersonasId().getUsuariosId().getId(), usuarioId)) {
//                        obj.setNombre("* " + per.getNombre());
                        obj.setNombre(per.getNombre());
                    }
                } catch (Exception e) {
                    obj.setNombre("- " + per.getNombre());
                }
                listResult.add(obj);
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
    public List<Tarea> consultarTodasPorNombre(ParamConsulta paramConsulta) throws Exception {
        List<Tarea> listResult = new ArrayList();
        try {
            String strQuery = "FROM GpTareas t "
                    + "WHERE 1 = 1 ";
            /*
            if (proyectoId != null) {
                strQuery += "AND t.proyectosId.id = :proyecto_id ";
            }*/
            if (paramConsulta.getUsuarioId() != null) {
                strQuery += "AND (t.personasId.usuariosId.id = :usuario_id) ";
            }
            if (paramConsulta.getParametroConsulta1() != null) {
                strQuery += "AND (t.nombre LIKE :nombre) ";
            }
            strQuery += "ORDER BY t.nombre ASC";
            Query query = getEntityManager().createQuery(strQuery);
            /*if (proyectoId != null) {
                query.setParameter("proyecto_id", proyectoId);
            }*/
            if (paramConsulta.getUsuarioId() != null) {
                query.setParameter("usuario_id", paramConsulta.getUsuarioId());
            }
            if (paramConsulta.getParametroConsulta1() != null) {
                query.setParameter("nombre", "%" + paramConsulta.getParametroConsulta1() + "%");
            }
            List<GpTareas> list = query.getResultList();
            for (GpTareas per : list) {
                Tarea obj = castEntidadNegocio(per);
                try {
                    if (!Objects.equals(per.getPersonasId().getUsuariosId().getId(), paramConsulta.getUsuarioId())) {
//                        obj.setNombre("* " + per.getNombre());
                        obj.setNombre(per.getNombre());
                    }
                } catch (Exception e) {
                    obj.setNombre("- " + per.getNombre());
                }
                listResult.add(obj);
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

    public static Tarea castEntidadNegocio(GpTareas per) {
        Tarea obj = new Tarea();
        obj.setId(per.getId());
        // Solicitudes
        if (per.getGpSolicitudesId() != null) {
            obj.setSolicitud(castEntidadNegocio(per.getGpSolicitudesId()));
        }

        if (per.getPersonasId() != null) {
            Persona persona = new Persona(per.getPersonasId().getId(), per.getPersonasId().getNombreCompleto());
            if (per.getPersonasId().getUsuariosId() != null) {
                Usuario usuario = new Usuario(per.getPersonasId().getUsuariosId().getId());
                persona.setUsuario(usuario);
                if (per.getPersonasId().getAreasId() != null) {
                    Area area = new Area(per.getPersonasId().getAreasId().getId());
                    area.setNombre(per.getPersonasId().getAreasId().getNombre());
                    persona.setArea(area);
                }
                if (per.getPersonasId().getCorreoElectronico() != null) {
                    persona.setCorreoElectronico(per.getPersonasId().getCorreoElectronico());
                }
            }
            obj.setPersona(persona);
            if (per.getPersonasIdCrea() != null) {
                Persona personaCrea = new Persona(per.getPersonasIdCrea().getId(), per.getPersonasIdCrea().getNombreCompleto());
                if (per.getPersonasIdCrea().getCorreoElectronico() != null) {
                    personaCrea.setCorreoElectronico(per.getPersonasIdCrea().getCorreoElectronico());
                }
                obj.setPersonaCrea(personaCrea);
            }
        }
        if (per.getGpAgrupadoresId() != null) {
            Proyecto proyecto = null;
            if (per.getGpAgrupadoresId().getGpProyectosId() != null) {
                proyecto = new Proyecto(
                        per.getGpAgrupadoresId().getGpProyectosId().getId(),
                        per.getGpAgrupadoresId().getGpProyectosId().getNombre(),
                        per.getGpAgrupadoresId().getGpProyectosId().getDescripcion()
                );
                proyecto.setEstado(per.getGpAgrupadoresId().getGpProyectosId().getEstado());
            }
            Agrupador agrupador = new Agrupador(
                    per.getGpAgrupadoresId().getId(),
                    per.getGpAgrupadoresId().getNombre(),
                    per.getGpAgrupadoresId().getDescripcion(),
                    proyecto
            );
            obj.setAgrupador(agrupador);
        }
        obj.setRecurrencia(per.getRecurrencia());
        obj.setRecurrenciaDuracionTarea(per.getRecurrenciaDuracionTarea());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        obj.setEstado(per.getEstado());
        obj.setMaeEstado(per.getMaeEstado());
        obj.setAvance(per.getAvance());
        obj.setAvance(per.getAvance());
        obj.setFechaInicio(per.getFechaInicio());
        obj.setFechaFin(per.getFechaFin());
        obj.setFechaInicioReal(per.getFechaInicioReal());
        obj.setFechaFinReal(per.getFechaFinReal());
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        asignarAgrupadoresArbol(obj, per);
        return obj;
    }

    public static Solicitud castEntidadNegocio(GpSolicitudes per) {
        Solicitud solicitud = new Solicitud();
        solicitud.setId(per.getId());
        solicitud.setNombre(per.getNombre());
        solicitud.setComo(per.getComo());
        solicitud.setCriteriosAceptacion(per.getCriteriosAceptacion());
        solicitud.setMaeEstado(per.getMaeEstado());
        if (per.getSistemasId() != null) {
            solicitud.setSistemas(new Sistema(
                    per.getSistemasId().getId(),
                    per.getSistemasId().getNombre(),
                    per.getSistemasId().getDescripcion(),
                    per.getSistemasId().getMaeTipoSistema()
            ));
            if (solicitud.getSistemas().getPersona() != null) {
                solicitud.getSistemas().setPersona(new Persona(
                        per.getSistemasId().getPersonasId().getId(),
                        per.getSistemasId().getPersonasId().getNombreCompleto(),
                        per.getSistemasId().getPersonasId().getMaeEstadoId()
                ));
            }

        }
        if (per.getGpSprintsId() != null) {
            solicitud.setGpSprintId(new GpSprint(
                    per.getGpSprintsId().getId(),
                    per.getGpSprintsId().getNombre(),
                    per.getGpSprintsId().getDescripcion()
            ));
        }
        return solicitud;
    }

    public static void asignarAgrupadoresArbol(Tarea obj, GpTareas per) {
        Agrupador agrupador = new Agrupador();
        Agrupador agrupadorHijo = new Agrupador();
        Proyecto proyecto = new Proyecto();
        if (per.getGpAgrupadoresId() != null) {
            if (per.getGpAgrupadoresId().getGpProyectosId() != null) {
                agrupador = castAgrupador(per.getGpAgrupadoresId());
                proyecto = castProyecto(per.getGpAgrupadoresId().getGpProyectosId());
            }
            if (per.getGpAgrupadoresId().getGpAgrupadoresId() != null) {
                agrupadorHijo = castAgrupador(per.getGpAgrupadoresId());
                agrupador = castAgrupador(per.getGpAgrupadoresId().getGpAgrupadoresId());
                proyecto = castProyecto(per.getGpAgrupadoresId().getGpAgrupadoresId().getGpProyectosId());
            }
        }
        obj.setAgrupador(agrupador);
        obj.setAgrupadorHijo(agrupadorHijo);
        obj.setProyecto(proyecto);
    }

    public static Agrupador castAgrupador(GpAgrupadores gpAgrupadores) {
        Agrupador agrupador = new Agrupador();
        agrupador.setId(gpAgrupadores.getId());
        agrupador.setNombre(gpAgrupadores.getNombre());
        agrupador.setDescripcion(gpAgrupadores.getDescripcion());
        return agrupador;
    }

    public static Proyecto castProyecto(GpProyectos gpProyecto) {
        Proyecto proyecto = new Proyecto(
                gpProyecto.getId(),
                gpProyecto.getNombre(),
                gpProyecto.getDescripcion()
        );
        proyecto.setEstado(gpProyecto.getEstado());
        return proyecto;
    }

    public static GpTareas castNegocioEntidad(Tarea obj) {
        GpTareas per = new GpTareas();
        per.setId(obj.getId());
        if (obj.getPersona() != null) {
            per.setPersonasId(new IntPersonas(obj.getPersona().getId()));
        }
        if (obj.getSolicitud() != null && obj.getSolicitud().getId() != null) {
            per.setGpSolicitudesId(new GpSolicitudes(obj.getSolicitud().getId()));
        }
        per.setPersonasIdCrea(new IntPersonas(obj.getPersonaCrea().getId()));
        per.setRecurrencia(obj.getRecurrencia());
        per.setRecurrenciaDuracionTarea(obj.getRecurrenciaDuracionTarea());
        per.setNombre(obj.getNombre());
        per.setDescripcion(obj.getDescripcion());
        per.setEstado(obj.getEstado());
        per.setMaeEstado(obj.getMaeEstado());
        per.setAvance(obj.getAvance());
        per.setAvance(obj.getAvance());
        per.setFechaInicio(obj.getFechaInicio());
        per.setFechaFin(obj.getFechaFin());
        per.setFechaInicioReal(obj.getFechaInicioReal());
        per.setFechaFinReal(obj.getFechaFinReal());
        //Auditoria
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());

        if (obj.getAgrupador() != null) {
            Integer idAgrupador = (obj.getAgrupadorHijo() != null && obj.getAgrupadorHijo().getId() != null)
                    ? obj.getAgrupadorHijo().getId() : obj.getAgrupador().getId();
            per.setGpAgrupadoresId(new GpAgrupadores(idAgrupador));
        }

        return per;
    }

    @Override
    public List<Adjunto> consultarAdjuntos(Integer tareaId) throws Exception {
        List<Adjunto> listResult = new ArrayList();
        try {
            String strQuery = "FROM GpAdjuntos a "
                    + "WHERE a.gpTareasId.id = :tarea_id ";
            strQuery += "ORDER BY a.fechaHoraCrea DESC";
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("tarea_id", tareaId);
            List<GpAdjuntos> list = query.getResultList();
            for (GpAdjuntos per : list) {
                Adjunto obj = castEntidadNegocio(per);
                listResult.add(obj);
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
    public int insertarAdjunto(Adjunto obj) throws Exception {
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
    public Adjunto eliminarAdjunto(int id) throws Exception {
        Adjunto obj = null;
        try {
            GpAdjuntos ent = getEntityManager().find(GpAdjuntos.class, id);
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

    public static Adjunto castEntidadNegocio(GpAdjuntos per) {
        Adjunto obj = new Adjunto();
        obj.setId(per.getId());
        obj.setTarea(new Tarea(per.getGpTareasId().getId()));
        obj.setTipo(per.getTipo());
        obj.setNombre(per.getNombre());
        obj.setRuta(per.getRuta());
        obj.setArchivo(per.getArchivo());
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        return obj;
    }

    public static GpAdjuntos castNegocioEntidad(Adjunto obj) {
        GpAdjuntos per = new GpAdjuntos();
        per.setId(obj.getId());
        per.setGpTareasId(new GpTareas(obj.getTarea().getId()));
        per.setTipo(obj.getTipo());
        per.setNombre(obj.getNombre());
        per.setRuta(obj.getRuta());
        per.setArchivo(obj.getArchivo());
        //Auditoría
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        return per;
    }

    @Override
    public int validarPendientes(int idProyecto) throws Exception {
        int pendientesCierre = 0;
        try {
            String strQuery = "FROM GpTareas t "
                    + "WHERE t.gpAgrupadoresId.gpProyectosId.id = :proyecto_id ";
            List<GpTareas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("proyecto_id", idProyecto)
                    .getResultList();
            for (GpTareas perTareas : list) {
                if (perTareas.getRecurrencia() == Tarea.RECURRENCIA_NO_RECURRENTE) {
                    if (perTareas.getEstado() == Tarea.ESTADO_EN_PROCESO
                            || perTareas.getEstado() == Tarea.ESTADO_PENDIENTE
                            || perTareas.getEstado() == Tarea.ESTADO_SUSPENDIDO) {
                        pendientesCierre++;
                    }
                }
            }
        } catch (NoResultException e) {
            Exception(CONSULTAR_TODOS, e);
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return pendientesCierre;
    }

    @Override
    public int validarPendientesPorTarea(int idAgrupador) throws Exception {
        int pendientesCierre = 0;
        try {
            String strQuery = "SELECT COUNT(t) FROM GpTareas t "
                    + "WHERE t.gpAgrupadoresId.id = :agrupador_id ";
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("agrupador_id", idAgrupador);
            pendientesCierre = (int) (long) query.getSingleResult();
        } catch (NoResultException e) {
            Exception(CONSULTAR_TODOS, e);
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return pendientesCierre;
    }

    @Override
    public List<Tarea> consultarParaReporte(ParamConsulta paramConsulta) throws Exception {
        List<Tarea> listResult = new ArrayList();
        try {
            String strQuery = "FROM GpTareas t "
                    + "WHERE 1 = 1 ";

            if (paramConsulta.getParametroConsulta1() != null) {
                strQuery += " AND t.fechaInicio >= '" + (LocalDate) paramConsulta.getParametroConsulta1() + "'";
            }
            if (paramConsulta.getParametroConsulta2() != null) {
                strQuery += " AND t.fechaFin <= '" + (LocalDate) paramConsulta.getParametroConsulta2() + "'";
            }
            if (paramConsulta.getParametroConsulta3() != null) {
                strQuery += " AND t.personasId.id = " + (String) paramConsulta.getParametroConsulta3();
            }
            if (paramConsulta.getParametroConsulta4() != null) {
                strQuery += " AND t.gpAgrupadoresId.gpProyectosId.id = " + (String) paramConsulta.getParametroConsulta4();
            }
            strQuery += " ORDER BY t.fechaInicio ASC";
            Query query = getEntityManager().createQuery(strQuery);
            List<GpTareas> list = query.getResultList();
            for (GpTareas tarea : list) {
                listResult.add(castEntidadNegocioReporte(tarea));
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

    private Tarea castEntidadNegocioReporte(GpTareas entidad) {
        Tarea negocio = new Tarea();
        negocio.setEstado(entidad.getEstado());
        negocio.setFechaInicio(entidad.getFechaInicio());
        negocio.setFechaFin(entidad.getFechaFin());
        return negocio;
    }

}
