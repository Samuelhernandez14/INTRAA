/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.servicios.dailys;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyTarea;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.ejb.entidades.DailyTareas;
import com.saviasaludeps.intrasavia.ejb.entidades.IntPersonas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyTareaRemoto;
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
 * @author AYPUERTA03-0347
 */
@Stateless
@Remote(DailyTareaRemoto.class)
@Local(DailyTareaLocal.class)
public class DailyTareaServicio extends GenericoServicio implements DailyTareaLocal, DailyTareaRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(d) FROM DailyTareas d "
                    + " WHERE 1 = 1";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += " AND d.id = " + (int) e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND d.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "persona.id":
                            strQuery += "AND d.usuarioCrea = " + (String) e.getValue() + "";
                            break;
                        case "estado":
                            strQuery += "AND d.estado = " + (String) e.getValue() + "";
                            break;
                        case "recurrencia":
                            strQuery += "AND d.recurrencia = " + (String) e.getValue() + "";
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
    public List<DailyTarea> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<DailyTarea> listResult = new ArrayList();
        try {
            String strQuery = "FROM DailyTareas d"
                    + " WHERE 1 = 1";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += " AND d.id = " + (int) e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND d.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "persona.id":
                            strQuery += "AND d.personasId = " + (String) e.getValue() + "";
                            break;
                        case "estado":
                            strQuery += "AND d.estado = " + (String) e.getValue() + "";
                            break;
                        case "recurrencia":
                            strQuery += "AND d.recurrencia = " + (String) e.getValue() + "";
                            break;

                    }
                }

            }

            strQuery += " ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "d." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "d.id DESC";
            }

            Query query = getEntityManager().createQuery(strQuery);

            List<DailyTareas> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();

            if (list != null) {
                for (DailyTareas per : list) {
                    DailyTarea dailyTarea = castEntidadNegocio(per);
                    listResult.add(dailyTarea);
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
    public DailyTarea consultar(int id) throws Exception {
        DailyTarea objRes = null;
        try {
            objRes = castEntidadNegocio((DailyTareas) getEntityManager().find(DailyTareas.class, id));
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
    public void actualizar(DailyTarea obj) throws Exception {
        try {
            // getEntityManager().merge(castNegocioEntidad(obj));
            String hql = "UPDATE DailyTareas SET"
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

            if (obj.getPersona() != null
                    && obj.getPersona().getId() > 0) {
                hql += ", personasId.id = :personasId";
            }

            hql += " WHERE id = :id";
            Query query = getEntityManager().createQuery(hql);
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

            if (obj.getPersona() != null
                    && obj.getPersona().getId() > 0) {
                query.setParameter("personasId", obj.getPersona().getId());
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
    public int insertar(DailyTarea obj) throws Exception {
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
    public DailyTarea eliminar(int id) throws Exception {
        DailyTarea obj = null;
        try {
            DailyTareas ent = getEntityManager().find(DailyTareas.class, id);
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


    /*-----------------------
    -- CAST ENTIDAD NEGOCIO--
    -------------------------
     */
    public static DailyTarea castEntidadNegocio(DailyTareas per) {
        DailyTarea obj = new DailyTarea();
        obj.setId(per.getId());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        obj.setAvance(per.getAvance());
        obj.setFechaInicio(per.getFechaInicio());
        obj.setFechaInicioReal(per.getFechaInicioReal());
        obj.setFechaFin(per.getFechaFin());
        obj.setFechaFinReal(per.getFechaFinReal());
        obj.setPriorizacion(per.getPriorizacion());
        obj.setEstado(per.getEstado());
        obj.setRecurrencia(per.getRecurrencia());
        obj.setRecurrenciaDuracion(per.getRecurrenciaDuracionTarea());
        // Personas 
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
        // Auditoria
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setTerminalModifica(per.getTerminalModifica());
        return obj;
    }

    /*------------------------
    -- CAST NEGOCIO ENTIDAD --
    --------------------------
     */
    public static DailyTareas castNegocioEntidad(DailyTarea obj) {
        if (obj == null) {
            return null;
        }

        DailyTareas entidad = new DailyTareas();

        // Campos básicos
        entidad.setId(obj.getId());
        entidad.setNombre(obj.getNombre());
        entidad.setDescripcion(obj.getDescripcion());
        entidad.setEstado(obj.getEstado());
        entidad.setRecurrencia(obj.getRecurrencia());
        entidad.setRecurrenciaDuracionTarea(obj.getRecurrenciaDuracion());
        entidad.setFechaInicio(obj.getFechaInicio());
        entidad.setFechaFin(obj.getFechaFin());
        entidad.setFechaInicioReal(obj.getFechaInicioReal());
        entidad.setFechaFinReal(obj.getFechaFinReal());
        entidad.setAvance(obj.getAvance());
        entidad.setPriorizacion(obj.getPriorizacion());

        // Para las relaciones, solo asignar las entidades con IDs
        // NO buscar en BD desde método estático
        if (obj.getPersona() != null && obj.getPersona().getId() != null) {
            IntPersonas persona = new IntPersonas();
            persona.setId(obj.getPersona().getId());
            entidad.setPersonasId(persona);
        }

        if (obj.getPersonaCrea() != null && obj.getPersonaCrea().getId() != null) {
            IntPersonas personaCrea = new IntPersonas();
            personaCrea.setId(obj.getPersonaCrea().getId());
            entidad.setPersonasIdCrea(personaCrea);
        }

        // Campos de auditoría
        entidad.setUsuarioCrea(obj.getUsuarioCrea());
        entidad.setTerminalCrea(obj.getTerminalCrea());
        entidad.setFechaHoraCrea(obj.getFechaHoraCrea());
        entidad.setUsuarioModifica(obj.getUsuarioModifica());
        entidad.setTerminalModifica(obj.getTerminalModifica());

        return entidad;
    }

}
