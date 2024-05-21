/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Actividad;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.ejb.entidades.GpActividades;
import com.saviasaludeps.intrasavia.ejb.entidades.GpAgrupadores;
import com.saviasaludeps.intrasavia.ejb.entidades.GpProyectos;
import com.saviasaludeps.intrasavia.ejb.entidades.GpTareas;
import com.saviasaludeps.intrasavia.ejb.entidades.IntPersonas;
import static com.saviasaludeps.intrasavia.ejb.servicios.gestion.TareaServicio.castEntidadNegocio;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.gestion.ActividadRemoto;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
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
@Remote(ActividadRemoto.class)
@Local(ActividadLocal.class)
public class ActividadServicio extends GenericoServicio implements ActividadLocal, ActividadRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(a) "
                    + "FROM GpActividades a "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getParametroConsulta3() != null) {
                strQuery += "AND a.tipo <= :tipo ";
            }
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                strQuery += "AND a.fechaHora BETWEEN :fh_inicio AND :fh_fin ";
            } else if (paramConsulta.getParametroConsulta1() != null) {
                strQuery += "AND a.fechaHora >= :fh_inicio ";
            } else if (paramConsulta.getParametroConsulta2() != null) {
                strQuery += "AND a.fechaHora <= :fh_fin ";
            }
            if (paramConsulta.getUsuarioId() != null) {
                strQuery += "AND a.personasId.usuariosId.id = :usuario_id ";
            }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "proyecto.id":
                            strQuery += "AND a.gpTareasId.gpAgrupadoresId.gpProyectosId.id = " + (String) e.getValue() + " ";
                            break;
                        case "agrupador.id":
                            strQuery += "AND a.gpTareasId.gpAgrupadoresId.id = " + (String) e.getValue() + " ";
                            break;
                        case "tarea.id":
                            strQuery += "AND a.gpTareasId.id = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            strQuery += "AND a.personasId.id = " + e.getValue() + " ";
                            break;
                        case "tipo":
                            strQuery += "AND a.tipo = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            Query query = getEntityManager().createQuery(strQuery);
            if (paramConsulta.getUsuarioId() != null) {
                query.setParameter("usuario_id", paramConsulta.getUsuarioId());
            }
            if (paramConsulta.getParametroConsulta3() != null) {
                query.setParameter("tipo", paramConsulta.getParametroConsulta3());
            }
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
                query.setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            } else if (paramConsulta.getParametroConsulta1() != null) {
                query.setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
            } else if (paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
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
    public List<Actividad> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Actividad> listResult = new ArrayList();
        try {

            String strQuery = "FROM GpActividades a "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getParametroConsulta3() != null) {
                strQuery += "AND a.tipo <= :tipo ";
            }
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                strQuery += "AND a.fechaHora BETWEEN :fh_inicio AND :fh_fin ";
            } else if (paramConsulta.getParametroConsulta1() != null) {
                strQuery += "AND a.fechaHora >= :fh_inicio ";
            } else if (paramConsulta.getParametroConsulta2() != null) {
                strQuery += "AND a.fechaHora <= :fh_fin ";
            }
            if (paramConsulta.getUsuarioId() != null) {
                strQuery += "AND a.personasId.usuariosId.id = :usuario_id ";
            }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "proyecto.id":
                            strQuery += "AND a.gpTareasId.gpAgrupadoresId.gpProyectosId.id = " + (String) e.getValue() + " ";
                            break;
                        case "agrupador.id":
                            strQuery += "AND a.gpTareasId.gpAgrupadoresId.id = " + (String) e.getValue() + " ";
                            break;
                        case "tarea.id":
                            strQuery += "AND a.gpTareasId.id = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            strQuery += "AND a.personasId.id = " + e.getValue() + " ";
                            break;
                        case "tipo":
                            strQuery += "AND a.tipo = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "a." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "a.fechaHora DESC";
            }
            Query query = getEntityManager().createQuery(strQuery);
            if (paramConsulta.getUsuarioId() != null) {
                query.setParameter("usuario_id", paramConsulta.getUsuarioId());
            }
            if (paramConsulta.getParametroConsulta3() != null) {
                query.setParameter("tipo", paramConsulta.getParametroConsulta3());
            }
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
                query.setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            } else if (paramConsulta.getParametroConsulta1() != null) {
                query.setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
            } else if (paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            }

            List<GpActividades> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (GpActividades per : list) {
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
    public Actividad consultar(int id) throws Exception {
        Actividad objRes = null;
        try {
            objRes = castEntidadNegocio((GpActividades) getEntityManager().find(GpActividades.class, id));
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
    public int insertar(Actividad obj) throws Exception {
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
    public void actualizar(Actividad obj) throws Exception {
        try {
            //getEntityManager().merge(castNegocioEntidad(obj));             
            GpActividades actividades = castNegocioEntidad(obj);
            String hql = "UPDATE GpActividades SET "
                    + " fechaHora = :fechaHora,"
                    + " tiempo = :tiempo, "
                    + " descripcion = :descripcion,";
            if (actividades.getGpTareasId() != null && actividades.getGpTareasId().getId() > 0) {
                hql += "gpTareasId.id = :gpTareasId, ";
            }
            if (actividades.getPersonasId() != null
                    && actividades.getPersonasId().getId() > 0) {
                hql += "personasId.id = :personasId ,";
            }
            hql += " usuarioCrea = :usuarioCrea,"
                    + " terminalCrea = :terminalCrea,"
                    + " fechaHoraCrea = :fechaHoraCrea,"
                    + " usuarioModifica = :usuarioModifica,"
                    + " terminalModifica = :terminalModifica,"
                    + " fechaHoraModifica = :fechaHoraModifica "
                    + " WHERE id = :id";
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("fechaHora", actividades.getFechaHora());
            query.setParameter("tiempo", actividades.getTiempo());
            query.setParameter("descripcion", actividades.getDescripcion());
            if (actividades.getGpTareasId() != null && actividades.getGpTareasId().getId() > 0) {
                query.setParameter("gpTareasId", actividades.getGpTareasId().getId());
            }
            if (actividades.getPersonasId() != null
                    && actividades.getPersonasId().getId() > 0) {
                query.setParameter("personasId", actividades.getPersonasId().getId());
            }
            query.setParameter("usuarioCrea", actividades.getUsuarioCrea());
            query.setParameter("terminalCrea", actividades.getTerminalCrea());
            query.setParameter("fechaHoraCrea", actividades.getFechaHoraCrea());
            query.setParameter("usuarioModifica", actividades.getUsuarioModifica());
            query.setParameter("terminalModifica", actividades.getTerminalModifica());
            query.setParameter("fechaHoraModifica", actividades.getFechaHoraModifica());
            query.setParameter("id", actividades.getId());
            query.executeUpdate();
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public Actividad eliminar(int id) throws Exception {
        Actividad obj = null;
        try {
            GpActividades ent = getEntityManager().find(GpActividades.class, id);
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
    public List<Actividad> consultarTodas(int empresaId, Integer proyectoId, Integer tareaId) throws Exception {
        List<Actividad> listResult = new ArrayList();
        try {
            String strQuery = "FROM GpActividades a "
                    + "WHERE a.gpTareasId.gpAgrupadoresId.gpProyectosId.empresasId.id = :empresa_id ";
            if (proyectoId != null) {
                strQuery += "AND a.gpTareasId.gpAgrupadoresId.gpProyectosId.id = :proyecto_id ";
            }
            if (tareaId != null) {
                strQuery += "AND a.gpTareasId.id = :tarea_id ";
            }
            strQuery += "ORDER BY a.fechaHoraCrea DESC";
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("empresa_id", empresaId);
            if (proyectoId != null) {
                query.setParameter("proyecto_id", proyectoId);
            }
            if (tareaId != null) {
                query.setParameter("tarea_id", tareaId);
            }
            List<GpActividades> list = query.getResultList();
            for (GpActividades per : list) {
                per.getGpTareasId().getGpAgrupadoresId().getGpProyectosId().getEmpresasId();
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

    public static Actividad castEntidadNegocio(GpActividades per) {
        Actividad obj = new Actividad();
        obj.setId(per.getId());
        Proyecto proyecto = new Proyecto();
        Agrupador agrupador = new Agrupador();
        Tarea tarea = new Tarea(per.getGpTareasId().getId(), per.getGpTareasId().getNombre(), per.getGpTareasId().getDescripcion());
        if (per.getGpTareasId() != null
                && per.getGpTareasId().getGpAgrupadoresId() != null
                && per.getGpTareasId().getGpAgrupadoresId().getGpProyectosId() != null) {
            GpProyectos gpProyecto = per.getGpTareasId().getGpAgrupadoresId().getGpProyectosId();
            proyecto.setId(gpProyecto.getId());
            proyecto.setNombre(gpProyecto.getNombre());
            proyecto.setDescripcion(gpProyecto.getDescripcion());
            GpAgrupadores gpAgrupador = per.getGpTareasId().getGpAgrupadoresId();
            agrupador.setId(gpAgrupador.getId());
            agrupador.setNombre(gpAgrupador.getNombre());
            agrupador.setDescripcion(gpAgrupador.getDescripcion());
        }
        obj.setProyecto(proyecto);
        obj.setAgrupador(agrupador);
        obj.setTarea(tarea);
        obj.setPersona(new Persona(per.getPersonasId().getId(), per.getPersonasId().getNombreCompleto()));
        obj.setFechaHora(per.getFechaHora());
        obj.setTiempo(per.getTiempo());
        obj.setTipo(per.getTipo());
        obj.setDescripcion(per.getDescripcion());
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static GpActividades castNegocioEntidad(Actividad obj) {
        GpActividades per = new GpActividades();
        per.setId(obj.getId());
        per.setGpTareasId(new GpTareas(obj.getTarea().getId()));
        //per.setTareasId(new Tareas(obj.getTarea().getId()));
        per.setPersonasId(new IntPersonas(obj.getPersona().getId()));
        per.setFechaHora(obj.getFechaHora());
        per.setTiempo(obj.getTiempo());
        per.setTipo(obj.getTipo());
        per.setDescripcion(obj.getDescripcion());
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
    public List<Actividad> consultarParaReporte(ParamConsulta paramConsulta) throws Exception {
        List<Actividad> listResult = new ArrayList();
        try {
            String strQuery = "FROM GpActividades a "
                    + "WHERE 1 = 1 ";

            if (paramConsulta.getParametroConsulta1() != null) {
                strQuery += " AND a.fechaHora >= '" + (LocalDate) paramConsulta.getParametroConsulta1() + "'";
            }
            if (paramConsulta.getParametroConsulta2() != null) {
                strQuery += " AND a.fechaHora <= '" + (LocalDate) paramConsulta.getParametroConsulta2() + "'";
            }
            if (paramConsulta.getParametroConsulta3() != null) {
                strQuery += " AND a.personasId = " + (String) paramConsulta.getParametroConsulta3();
            }
            if (paramConsulta.getParametroConsulta4() != null) {
                strQuery += " AND a.personasId = " + (String) paramConsulta.getParametroConsulta4();
            }
            strQuery += " ORDER BY a.fechaHora ASC";
            Query query = getEntityManager().createQuery(strQuery);
            List<GpActividades> list = query.getResultList();
            for (GpActividades actividad : list) {
                listResult.add(castEntidadNegocioReporte(actividad));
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

    private Actividad castEntidadNegocioReporte(GpActividades entidad) {
        Actividad negocio = new Actividad();
        negocio.setId(entidad.getId());
        negocio.setFechaHora(entidad.getFechaHora());
        negocio.setTipo(entidad.getTipo());
        return negocio;
    }

}
