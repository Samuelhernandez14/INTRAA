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
import com.saviasaludeps.intrasavia.ejb.entidades.IntAreas;
import com.saviasaludeps.intrasavia.ejb.entidades.IntPersonas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyTareaRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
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
            String hql = "UPDATE DailyTareas SET "
                    + "estado = :estado, "
                    + "nombre = :nombre, "
                    + "descripcion = :descripcion, "
                    + "recurrencia = :recurrencia, "
                    + "fechaInicio = :fechaInicio, "
                    + "fechaFin = :fechaFin, "
                    + "usuarioModifica = :usuarioModifica, "
                    + "fechaHoraModifica = :fechaHoraModifica,"
                    + "terminalModifica = :terminalModifica";

            if (obj.getPersona() != null && obj.getPersona().getId() > 0) {
                hql += ", personasId = :personasId";
            }

            hql += " WHERE id = :id";

            Query query = getEntityManager().createQuery(hql);
            query.setParameter("estado", obj.getEstado());
            query.setParameter("nombre", obj.getNombre());
            query.setParameter("descripcion", obj.getDescripcion());
            query.setParameter("recurrencia", obj.getRecurrencia());
            query.setParameter("fechaInicio", obj.getFechaInicio());
            query.setParameter("fechaFin", obj.getFechaFin());

            query.setParameter("usuarioModifica", obj.getUsuarioModifica());
            query.setParameter("terminalModifica", obj.getTerminalModifica());
            query.setParameter("fechaHoraModifica", obj.getFechaHoraModifica());

            if (obj.getPersona() != null && obj.getPersona().getId() > 0) {
                // Pasar referencia a la entidad
                IntPersonas personaRef = getEntityManager().getReference(IntPersonas.class, obj.getPersona().getId());
                query.setParameter("personasId", personaRef);
            }

            query.setParameter("id", obj.getId());
            query.executeUpdate();

        } catch (NoResultException e) {
            // Manejar excepción silenciosamente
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

    @Override
    public void finalizarTarea(DailyTarea obj) throws java.lang.Exception {
        try {
            String hql = "UPDATE DailyTareas SET fechaFin = :fechaFin, estado = 1 WHERE id = :id";

            Query query = getEntityManager().createQuery(hql);
            query.setParameter("fechaFin", obj.getFechaFin());
            query.setParameter("id", obj.getId());
            query.executeUpdate();

        } catch (Exception e) {
            Exception("FINALIZAR_TAREA", e);
        } finally {
            cerrarEntityManager();
        }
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
        obj.setFechaInicio(per.getFechaInicio());
        obj.setFechaFin(per.getFechaFin());
        obj.setEstado(per.getEstado());
        obj.setRecurrencia(per.getRecurrencia());
        obj.setRecurrenciaDuracion(per.getRecurrenciaDuracionTarea());
        // Personas 
        if (per.getPersonasId() != null) {
            obj.setPersona(castEntidadNegocio(per.getPersonasId()));
        }

        // Auditoria
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        obj.setUsuarioCrea(per.getUsuarioCrea());

        return obj;
    }

    public static Persona castEntidadNegocio(IntPersonas per) {
        Persona persona = new Persona();
        persona.setId(per.getId());
        persona.setNombreCompleto(per.getNombreCompleto());
        persona.setNombres(per.getNombres());
        persona.setApellidos(per.getApellidos());
        if (per.getAreasId() != null) {
            persona.setArea(castEntidadNegocio(per.getAreasId()));
        }
        persona.setCelular(per.getCelular());
        persona.setCorreoElectronico(per.getCorreoElectronico());
        persona.setDocumento(per.getDocumento());
        return persona;
    }

    public static Area castEntidadNegocio(IntAreas per) {

        Area obj = new Area();
        obj.setId(per.getId());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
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

        if (obj.getPersona() != null) {
            entidad.setPersonasId(castNegocioEntidad(obj.getPersona()));
        }

        // Campos de auditoría
        entidad.setUsuarioCrea(obj.getUsuarioCrea());
        entidad.setTerminalCrea(obj.getTerminalCrea());
        entidad.setFechaHoraCrea(obj.getFechaHoraCrea());
        entidad.setUsuarioModifica(obj.getUsuarioModifica());
        entidad.setTerminalModifica(obj.getTerminalModifica());
        entidad.setFechaHoraModifica(obj.getFechaHoraModifica());

        return entidad;
    }

    public static IntPersonas castNegocioEntidad(Persona obj) {
        if (obj == null) {
            return null;
        }
        IntPersonas entidad = new IntPersonas();
        entidad.setId(obj.getId());
        entidad.setNombreCompleto(obj.getNombreCompleto());
        entidad.setNombres(obj.getNombres());
        entidad.setApellidos(obj.getApellidos());
        if (obj.getArea() != null) {
            IntAreas area = new IntAreas();
            area.setId(obj.getArea().getId());
            entidad.setAreasId(area);
        }
        return entidad;
    }

}
