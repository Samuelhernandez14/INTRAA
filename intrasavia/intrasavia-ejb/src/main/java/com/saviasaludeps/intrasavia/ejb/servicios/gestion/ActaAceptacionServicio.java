package com.saviasaludeps.intrasavia.ejb.servicios.gestion;

import com.saviasaludeps.intrasavia.dominio.gestion.ActaAceptacion;
import com.saviasaludeps.intrasavia.dominio.gestion.ActaAceptacionReporte;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.ejb.entidades.GpActaAceptacion;
import com.saviasaludeps.intrasavia.ejb.entidades.GnUsuarios;
import com.saviasaludeps.intrasavia.ejb.entidades.GpSolicitudes;
import com.saviasaludeps.intrasavia.ejb.entidades.GpSprints;
import com.saviasaludeps.intrasavia.ejb.entidades.IntPersonas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.gestion.ActaAceptacionRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 * EJB Stateless para Actas de Aceptación.
 * Implementa la lógica de persistencia y el mapeo entidad <-> dominio.
 *
 *  @author shernanb
 */
@Stateless
@Remote(ActaAceptacionRemoto.class)
@Local(ActaAceptacionLocal.class)
public class ActaAceptacionServicio extends GenericoServicio
        implements ActaAceptacionLocal, ActaAceptacionRemoto {


    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(a) FROM GpActaAceptacion a WHERE 1=1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "asunto":
                            strQuery += "AND a.asunto LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "actaNumero":
                            strQuery += "AND a.actaNumero = " + e.getValue() + " ";
                            break;
                        case "gnUsuariosId":
                            strQuery += "AND a.gnUsuariosId.id = " + e.getValue() + " ";
                            break;
                        case "gpSprintsId":
                            strQuery += "AND a.gpSprintsId.id = " + e.getValue() + " ";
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
    public List<ActaAceptacion> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<ActaAceptacion> listResult = new ArrayList<>();
        try {
            String strQuery = "FROM GpActaAceptacion a WHERE 1=1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "asunto":
                            strQuery += "AND a.asunto LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "actaNumero":
                            strQuery += "AND a.actaNumero = " + e.getValue() + " ";
                            break;
                        case "gnUsuariosId":
                            strQuery += "AND a.gnUsuariosId.id = " + e.getValue() + " ";
                            break;
                        case "gpSprintsId":
                            strQuery += "AND a.gpSprintsId.id = " + e.getValue() + " ";
                            break;
                        case "gpSolicitudesId":
                            strQuery += "AND a.gpSolicitudesId.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "a." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "a.fechaReunion DESC";
            }
            List<GpActaAceptacion> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (GpActaAceptacion ent : list) {
                listResult.add(castEntidadNegocio(ent));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList<>();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    @Override
    public ActaAceptacion consultar(int id) throws Exception {
        ActaAceptacion objRes = null;
        try {
            GpActaAceptacion ent = getEntityManager().find(GpActaAceptacion.class, id);
            if (ent != null) {
                objRes = castEntidadNegocio(ent);
                // Cargar las HU asociadas
                objRes.setSolicitudesHU(consultarSolicitudesPorActa(id));
            }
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
    public ActaAceptacion consultarReporte(int id) throws Exception {
        ActaAceptacion objRes = null;
        try {
            GpActaAceptacion ent = getEntityManager().find(GpActaAceptacion.class, id);
            if (ent != null) {
                objRes = castEntidadNegocio(ent);
                objRes.setReporte(castEntidadNegocioReporte(ent));
                // También cargar HU para el reporte
                objRes.setSolicitudesHU(consultarSolicitudesPorActa(id));
            }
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
    public int insertar(ActaAceptacion obj) throws Exception {
        int id = 0;
        try {
            GpActaAceptacion ent = castNegocioEntidad(obj);
            id = (int) getEntityManager().merge(ent).getId();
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
public void actualizar(ActaAceptacion obj) throws Exception {
    try {
        GpActaAceptacion ent = castNegocioEntidad(obj);

        String hql = "UPDATE GpActaAceptacion SET"
                + " asunto =:asunto,"
                + " actaNumero =:actaNumero,"
                + " lugar =:lugar,"
                + " fechaReunion =:fechaReunion,"
                + " fechaCumplimiento =:fechaCumplimiento,"
                + " gnUsuariosId.id =:gnUsuariosId,"
                + " gpSprintsId.id =:gpSprintsId,"
                + " intPersonasId.id =:intPersonasId,"
                + " usuarioModifica =:usuarioModifica,"
                + " terminalModifica =:terminalModifica,"
                + " fechaHoraModifica =:fechaHoraModifica"
                + " WHERE id =:id";

        Query query = getEntityManager().createQuery(hql);
        query.setParameter("asunto", ent.getAsunto());
        query.setParameter("actaNumero", ent.getActaNumero());
        query.setParameter("lugar", ent.getLugar());
        query.setParameter("fechaReunion", ent.getFechaReunion());
        query.setParameter("fechaCumplimiento", ent.getFechaCumplimiento());
        query.setParameter("gnUsuariosId", ent.getGnUsuariosId().getId());
        query.setParameter("gpSprintsId", ent.getGpSprintsId().getId());
        query.setParameter("intPersonasId", ent.getIntPersonasId().getId());
        query.setParameter("usuarioModifica", ent.getUsuarioModifica());
        query.setParameter("terminalModifica", ent.getTerminalModifica());
        query.setParameter("fechaHoraModifica", ent.getFechaHoraModifica());
        query.setParameter("id", ent.getId());
        query.executeUpdate();
    } catch (NoResultException e) {
    } catch (Exception e) {
        Exception(ACTUALIZAR, e);
    } finally {
        cerrarEntityManager();
    }
}

    @Override
    public ActaAceptacion eliminar(int id) throws Exception {
        ActaAceptacion obj = null;
        try {
            GpActaAceptacion ent = getEntityManager().find(GpActaAceptacion.class, id);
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
    public List<Solicitud> consultarSolicitudesPorActa(int actaId) throws Exception {
        List<Solicitud> listResult = new ArrayList<>();
        try {
            String strQuery = "FROM GpSolicitudes s "
                    + "WHERE s.gpActaAceptacionId.id = :actaId "
                    + "ORDER BY s.nombre ASC";
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("actaId", actaId);
            List<GpSolicitudes> list = query.getResultList();
            for (GpSolicitudes ent : list) {
                listResult.add(SolicitudServicio.castEntidadNegocio(ent));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList<>();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    @Override
    public List<ActaAceptacion> consultarTodos(int empresaId) throws Exception {
        List<ActaAceptacion> listResult = new ArrayList<>();
        try {
            String strQuery = "FROM GpActaAceptacion a ORDER BY a.fechaReunion DESC";
            List<GpActaAceptacion> list = getEntityManager().createQuery(strQuery).getResultList();
            for (GpActaAceptacion ent : list) {
                listResult.add(castEntidadNegocio(ent));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList<>();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }
    

    public static ActaAceptacion castEntidadNegocio(GpActaAceptacion ent) {
        ActaAceptacion obj = new ActaAceptacion();
        obj.setId(ent.getId());
        obj.setAsunto(ent.getAsunto());
        obj.setActaNumero(ent.getActaNumero());
        obj.setLugar(ent.getLugar());
        obj.setFechaReunion(ent.getFechaReunion());
        obj.setFechaCumplimiento(ent.getFechaCumplimiento());
        if (ent.getGnUsuariosId() != null) {
            obj.setGnUsuariosId(ent.getGnUsuariosId().getId());
            obj.setGnUsuariosNombre(ent.getGnUsuariosId().getNombre());
        }
        if (ent.getGpSprintsId() != null) {
            obj.setGpSprintsId(ent.getGpSprintsId().getId());
            obj.setGpSprintsNombre(ent.getGpSprintsId().getNombre());
        }
        if (ent.getIntPersonasId() != null) {
            obj.setIntPersonasId(ent.getIntPersonasId().getId());
            obj.setIntPersonasNombreCompleto(ent.getIntPersonasId().getNombreCompleto());
        }
        return obj;
    }


    public static ActaAceptacionReporte castEntidadNegocioReporte(GpActaAceptacion ent) {
        ActaAceptacionReporte rep = new ActaAceptacionReporte();
        try {
            rep.setId(ent.getId());
            rep.setAsunto(ent.getAsunto());
            rep.setActaNumero(ent.getActaNumero());
            rep.setLugar(ent.getLugar());
            rep.setFechaReunion(ent.getFechaReunion());
            rep.setFechaCumplimiento(ent.getFechaCumplimiento());

            // Usuario
            if (ent.getGnUsuariosId() != null) {
                GnUsuarios u = ent.getGnUsuariosId();
                rep.setUsuarioId(u.getId());
                rep.setUsuarioNombre(u.getNombre());
                rep.setUsuarioCorreo(u.getCorreoElectronico());
                rep.setUsuarioTelefono(u.getTelefono());
            }

          

            // Sprint
            if (ent.getGpSprintsId() != null) {
                GpSprints sp = ent.getGpSprintsId();
                rep.setSprintId(sp.getId());
                rep.setSprintNombre(sp.getNombre());
                rep.setSprintDescripcion(sp.getDescripcion());
                rep.setSprintFechaInicio(sp.getFechaInicio());
                rep.setSprintFechaFinal(sp.getFechaFinal());
                rep.setSprintFechaDespliegue(sp.getFechaDespliegue());
                rep.setSprintVersionDespliegue(sp.getVersionDespliegue());
            }

            // Persona
            if (ent.getIntPersonasId() != null) {
                IntPersonas p = ent.getIntPersonasId();
                rep.setPersonaId(p.getId());
                rep.setPersonaNombreCompleto(p.getNombreCompleto());
                rep.setPersonaDocumento(p.getDocumento());
                rep.setPersonaCargo(p.getMaeCargoValor());
                rep.setPersonaCorreo(p.getCorreoElectronico());
                rep.setPersonaTelefono(p.getTelefono());
            }

        } catch (Exception e) {
            System.out.println("Error en castEntidadNegocioReporte ActaAceptacion: "
                    + e.toString() + " " + e.getMessage());
        }
        return rep;
    }


     
    public void gestionar(ActaAceptacion obj) throws Exception {
        // TODO: habilitar cuando se agreguen los campos a GpActaAceptacion
        throw new UnsupportedOperationException(
            "gestionar() no disponible: campos maeEstado/observacion/fechaSeguimiento "
            + "pendientes en GpActaAceptacion");
    }

  
    public static GpActaAceptacion castNegocioEntidad(ActaAceptacion obj) {
        GpActaAceptacion ent = new GpActaAceptacion();
        ent.setId(obj.getId());
        ent.setAsunto(obj.getAsunto());
        ent.setActaNumero(obj.getActaNumero());
        ent.setLugar(obj.getLugar());
        ent.setFechaReunion(obj.getFechaReunion());
        ent.setFechaCumplimiento(obj.getFechaCumplimiento());
        if (obj.getGnUsuariosId() != null) {
            ent.setGnUsuariosId(new GnUsuarios(obj.getGnUsuariosId()));
        }
        if (obj.getGpSprintsId() != null) {
            ent.setGpSprintsId(new GpSprints(obj.getGpSprintsId()));
        }
        if (obj.getIntPersonasId() != null) {
            ent.setIntPersonasId(new IntPersonas(obj.getIntPersonasId()));
        }
        ent.setUsuarioCrea(obj.getUsuarioCrea());
        ent.setTerminalCrea(obj.getTerminalCrea());
        ent.setFechaHoraCrea(obj.getFechaHoraCrea());
        ent.setUsuarioModifica(obj.getUsuarioModifica());
        ent.setTerminalModifica(obj.getTerminalModifica());
        ent.setFechaHoraModifica(obj.getFechaHoraModifica());
        return ent;
    }
}