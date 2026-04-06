/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.GpSprint;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.gestion.SolicitudAdjunto;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.ejb.entidades.GpSolicitudAdjuntos;
import com.saviasaludeps.intrasavia.ejb.entidades.GpSolicitudes;
import com.saviasaludeps.intrasavia.ejb.entidades.IntPersonas;
import com.saviasaludeps.intrasavia.ejb.entidades.IntSistemas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.ejb.utilidades.Util;
import com.saviasaludeps.intrasavia.negocio.gestion.SolicitudRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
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
@Remote(SolicitudRemoto.class)
@Local(SolicitudLocal.class)
public class SolicitudServicio extends GenericoServicio implements SolicitudLocal, SolicitudRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(s) FROM GpSolicitudes s "
                    + "WHERE 1 = 1 ";

            if (paramConsulta.getParametroConsulta1() != null) {
                strQuery += " AND (";
                strQuery += " s.solicitantePersonasId.id = :persona_id OR";
                strQuery += " s.directivoPersonasId.id   = :persona_id OR";
                strQuery += " s.sistemaPersonasId.id     = :persona_id OR";
                strQuery += " s.asignadoPersonasId.id    = :persona_id ";
                strQuery += " ) ";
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
                            strQuery += "AND s.areasId.id = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            strQuery += "AND s.personasId.id = " + e.getValue() + " ";
                            break;
                        case "proveedor.id":
                            strQuery += "AND s.proveedoresId.id = " + e.getValue() + " ";
                            break;
                        case "contrato":
                            strQuery += "AND s.contrato = " + e.getValue() + " ";
                            break;
                        case "sistemas.id":
                            strQuery += "AND s.sistemasId.id = " + e.getValue() + " ";
                            break;
                        case "tipo":
                            strQuery += "AND s.tipo = " + e.getValue() + " ";
                            break;
                        case "personaSolicitante.id":
                            strQuery += "AND s.solicitantePersonasId.id =" + e.getValue() + " ";
                            break;
                        case "maeEstado":
                            String cadena = Util.convertirArrayToString((String[]) e.getValue(), ",");
                            strQuery += "AND s.maeEstado IN ( " + cadena + ") ";
                            break;
                        case "personaAsignada.id":
                            strQuery += "AND s.asignadoPersonasId.id = " + e.getValue() + " ";
                            break;
                        case "orden":
                            strQuery += "AND s.orden = " + e.getValue() + " ";
                            break;
                        case "prioridad":
                            strQuery += "AND s.prioridad = " + e.getValue() + " ";
                            break;
                        case "gpSprintId.id":
                            strQuery += "AND s.gpSprintsId.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }

            Query query = getEntityManager().createQuery(strQuery);

            if (paramConsulta.getParametroConsulta1() != null) {
                query.setParameter("persona_id", paramConsulta.getParametroConsulta1());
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
    public List<Solicitud> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Solicitud> listResult = new ArrayList();
        try {
            String strQuery = " FROM GpSolicitudes s "
                    + "WHERE 1 = 1 ";

            if (paramConsulta.getParametroConsulta1() != null) {
                strQuery += " AND (";
                strQuery += " s.solicitantePersonasId.id = :persona_id OR";
                strQuery += " s.directivoPersonasId.id   = :persona_id OR";
                strQuery += " s.sistemaPersonasId.id     = :persona_id OR";
                strQuery += " s.asignadoPersonasId.id    = :persona_id ";
                strQuery += " ) ";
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
                            strQuery += "AND s.areasId.id = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            strQuery += "AND s.personasId.id = " + e.getValue() + " ";
                            break;
                        case "proveedor.id":
                            strQuery += "AND s.proveedoresId.id = " + e.getValue() + " ";
                            break;
                        case "contrato":
                            strQuery += "AND s.contrato = " + e.getValue() + " ";
                            break;
                        case "sistemas.id":
                            strQuery += "AND s.sistemasId.id = " + e.getValue() + " ";
                            break;
                        case "tipo":
                            strQuery += "AND s.tipo = " + e.getValue() + " ";
                            break;
                        case "personaSolicitante.id":
                            strQuery += "AND s.solicitantePersonasId.id = " + e.getValue() + " ";
                            break;
                        case "maeEstado":
                            String cadena = Util.convertirArrayToString((String[]) e.getValue(), ",");
                            strQuery += "AND s.maeEstado IN ( " + cadena + ") ";
                            break;
                        case "personaAsignada.id":
                            strQuery += "AND s.asignadoPersonasId.id = " + e.getValue() + " ";
                            break;
                        case "orden":
                            strQuery += "AND s.orden = " + e.getValue() + " ";
                            break;
                        case "prioridad":
                            strQuery += "AND s.prioridad = " + e.getValue() + " ";
                            break;
                        case "gpSprintId.id":
                            strQuery += "AND s.gpSprintsId.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "s." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "DESC" : "ASC");
            } else {
                strQuery += " s.sistemasId.nombre ASC, s.orden ASC, s.fechaHoraCrea DESC";
            }

            Query query = getEntityManager().createQuery(strQuery);

            if (paramConsulta.getParametroConsulta1() != null) {
                query.setParameter("persona_id", paramConsulta.getParametroConsulta1());
            }

            List<GpSolicitudes> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (GpSolicitudes per : list) {
                Solicitud solicitud = castEntidadNegocio(per);
                habilitarAutorizacionSolicitud(solicitud, paramConsulta);
                listResult.add(solicitud);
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
    public Solicitud consultar(int id) throws Exception {
        Solicitud objRes = null;
        try {
            objRes = castEntidadNegocio((GpSolicitudes) getEntityManager().find(GpSolicitudes.class, id));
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
    public int insertar(Solicitud obj) throws Exception {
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
    public void actualizar(Solicitud obj) throws Exception {
        try {
            String hql = "UPDATE GpSolicitudes SET"
                    + " nombre = :nombre,"
                    + " tipo  = :tipo,"
                    + " que = :que,"
                    + " para  = :para,"
                    + " como = :como,"
                    + " criteriosAceptacion = :criteriosAceptacion,"
                    + " procesosAfectados = :procesosAfectados,"
                    + " prioridad = :prioridad,"
                    + " maeEstado = :maeEstado,"
                    + " orden = :orden,"
                    + " sistemasId.id = :sistemasId,"
                    + " directivoPersonasId.id = :directivoPersonasId,"
                    + " sistemaPersonasId.id = :sistemaPersonasId,"
                    + " solicitantePersonasId.id = :solicitantePersonasId,"
                    + " asignadoPersonasId.id = :asignadoPersonasId,"
                    + " usuarioModifica = :usuarioModifica,"
                    + " terminalModifica = :terminalModifica,"
                    + " fechaHoraModifica = :fechaHoraModifica "
                    + " WHERE id = :id";

            Query query = getEntityManager().createQuery(hql);
            query.setParameter("nombre", obj.getNombre());
            query.setParameter("tipo", obj.getTipo());
            query.setParameter("que", obj.getQue());
            query.setParameter("para", obj.getPara());
            query.setParameter("como", obj.getComo());
            query.setParameter("criteriosAceptacion", obj.getCriteriosAceptacion());
            query.setParameter("procesosAfectados", obj.getProcesosAfectados());
            query.setParameter("prioridad", obj.getPrioridad());
            query.setParameter("maeEstado", obj.getMaeEstado());
            query.setParameter("orden", obj.getOrden());

            query.setParameter("sistemasId", obj.getSistemas().getId());
            query.setParameter("directivoPersonasId", obj.getPersonaDirectivo().getId());
            query.setParameter("sistemaPersonasId", obj.getPersonaSistema().getId());
            query.setParameter("solicitantePersonasId", obj.getPersonaSolicitante().getId());
            query.setParameter("asignadoPersonasId", obj.getPersonaAsignada().getId());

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
    public void actualizarOrden(Solicitud obj) throws Exception {
        try {

            String hql = "UPDATE GpSolicitudes SET"
                    + " orden =:inOrden "
                    + " WHERE id =:id";
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("inOrden", obj.getOrden());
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
    public Solicitud eliminar(int id) throws Exception {
        Solicitud obj = null;
        try {
            GpSolicitudes ent = getEntityManager().find(GpSolicitudes.class, id);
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
    public List<Solicitud> consultarTodos(int empresaId, Integer usuarioId) throws Exception {
        List<Solicitud> listResult = new ArrayList();
        try {
            // GpSolicitudes no tiene empresasId — se consultan todas
            String strQuery = "FROM GpSolicitudes s "
                    + "WHERE 1 = 1 ";
            if (usuarioId != null) {
                strQuery += "AND (s.solicitantePersonasId.id = :usuario_id "
                         + "OR s.asignadoPersonasId.id = :usuario_id "
                         + "OR s.sistemaPersonasId.id = :usuario_id) ";
            }
            strQuery += "ORDER BY s.fechaHoraCrea ASC";

            Query query = getEntityManager().createQuery(strQuery);
            if (usuarioId != null) {
                query.setParameter("usuario_id", usuarioId);
            }
            List<GpSolicitudes> list = query.getResultList();
            for (GpSolicitudes per : list) {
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
    public int consultarCantidadPorSistemas(int idSistema) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(s) FROM GpSolicitudes s "
                    + "WHERE s.sistemasId.id = :sistemas_id ";

            strQuery += "ORDER BY s.fechaHoraCrea ASC";

            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("sistemas_id", idSistema);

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

    public static Solicitud castEntidadNegocio(GpSolicitudes per) {
        Solicitud obj = new Solicitud();
        obj.setId(per.getId());
        if (per.getSolicitantePersonasId() != null) {
            obj.setPersonaSolicitante(new Persona(
                    per.getSolicitantePersonasId().getId(),
                    per.getSolicitantePersonasId().getNombreCompleto(),
                    per.getSolicitantePersonasId().getMaeEstadoId()
            ));
        }
        if (per.getDirectivoPersonasId() != null) {
            obj.setPersonaDirectivo(new Persona(
                    per.getDirectivoPersonasId().getId(),
                    per.getDirectivoPersonasId().getNombreCompleto(),
                    per.getDirectivoPersonasId().getMaeEstadoId()
            ));
        }
        if (per.getSistemasId() != null) {
            obj.setSistemas(new Sistema(
                    per.getSistemasId().getId(),
                    per.getSistemasId().getNombre(),
                    per.getSistemasId().getDescripcion(),
                    per.getSistemasId().getMaeTipoSistema()
            ));
            if (obj.getSistemas().getPersona() != null) {
                obj.getSistemas().setPersona(new Persona(
                        per.getSistemasId().getPersonasId().getId(),
                        per.getSistemasId().getPersonasId().getNombreCompleto(),
                        per.getSistemasId().getPersonasId().getMaeEstadoId()
                ));
            }

        }
        if (per.getSistemaPersonasId() != null) {
            obj.setPersonaSistema(new Persona(
                    per.getSistemaPersonasId().getId(),
                    per.getSistemaPersonasId().getNombreCompleto(),
                    per.getSistemaPersonasId().getMaeEstadoId()
            ));
        }
        if (per.getAsignadoPersonasId() != null) {
            obj.setPersonaAsignada(new Persona(
                    per.getAsignadoPersonasId().getId(),
                    per.getAsignadoPersonasId().getNombreCompleto(),
                    per.getAsignadoPersonasId().getMaeEstadoId()
            ));
        }

        if (per.getGpSprintsId() != null) {
            obj.setGpSprintId(new GpSprint(
                    per.getGpSprintsId().getId(),
                    per.getGpSprintsId().getNombre(),
                    per.getGpSprintsId().getDescripcion()
            ));
        }
        obj.setNombre(per.getNombre());
        obj.setTipo(per.getTipo());
        obj.setQue(per.getQue());
        obj.setPara(per.getPara());
        obj.setComo(per.getComo());
        obj.setCriteriosAceptacion(per.getCriteriosAceptacion());
        obj.setProcesosAfectados(per.getProcesosAfectados());
        obj.setPrioridad(per.getPrioridad());
        obj.setMaeEstado(per.getMaeEstado());
        obj.setOrden(per.getOrden());
        obj.setUsuarioCrea(per.getUsuarioCrear());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setTerminalModifica(per.getTerminalModifica());
        return obj;
    }

    public static GpSolicitudes castNegocioEntidad(Solicitud obj) {
        GpSolicitudes per = new GpSolicitudes();
        per.setId(obj.getId());
        per.setSolicitantePersonasId(new IntPersonas(obj.getPersonaSolicitante().getId()));
        per.setDirectivoPersonasId(new IntPersonas(obj.getPersonaDirectivo().getId()));
        per.setSistemasId(new IntSistemas(obj.getSistemas().getId()));
        per.setSistemaPersonasId(new IntPersonas(obj.getPersonaSistema().getId()));
        per.setAsignadoPersonasId(new IntPersonas(obj.getPersonaAsignada().getId()));
        per.setNombre(obj.getNombre());
        per.setTipo(obj.getTipo());
        per.setQue(obj.getQue());
        per.setPara(obj.getPara());
        per.setComo(obj.getComo());
        per.setCriteriosAceptacion(obj.getCriteriosAceptacion());
        per.setProcesosAfectados(obj.getProcesosAfectados());
        per.setPrioridad(obj.getPrioridad());
        per.setMaeEstado(obj.getMaeEstado());
        per.setOrden(obj.getOrden());
        per.setUsuarioCrear(obj.getUsuarioCrea());
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setTerminalModifica(obj.getTerminalModifica());
        return per;
    }

    private void habilitarAutorizacionSolicitud(Solicitud solicitud, ParamConsulta paramConsulta) {
        boolean habilitarAutorizacion = false;
        Integer idPersonaAutenticada = (Integer) paramConsulta.getParametroConsulta2();
        //Integer idEstadoValidoAutorizar =  (Integer) paramConsulta.getParametroConsulta3();

        if (Objects.equals(solicitud.getPersonaDirectivo().getId(), idPersonaAutenticada)
                || Objects.equals(solicitud.getPersonaSistema().getId(), idPersonaAutenticada)
                || Objects.equals(solicitud.getPersonaAsignada().getId(), idPersonaAutenticada)) {
            habilitarAutorizacion = true;
        }

        solicitud.setHabilitarAutorizacion(habilitarAutorizacion);
    }

    /* ADJUNTOS */
    @Override
    public List<SolicitudAdjunto> consultarAdjuntos(Integer solicitudId) throws java.lang.Exception {
        List<SolicitudAdjunto> listResult = new ArrayList();
        try {
            String strQuery = "FROM GpSolicitudAdjuntos a "
                    + "WHERE a.gpSolicitudesId.id = :solicitud_id ";
            strQuery += "ORDER BY a.fechaHoraCrea DESC";
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("solicitud_id", solicitudId);
            List<GpSolicitudAdjuntos> list = query.getResultList();
            for (GpSolicitudAdjuntos per : list) {
                SolicitudAdjunto obj = castEntidadNegocio(per);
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
    public int insertarAdjunto(SolicitudAdjunto obj) throws java.lang.Exception {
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
    public SolicitudAdjunto eliminarAdjunto(int id) throws java.lang.Exception {
        SolicitudAdjunto obj = null;
        try {
            GpSolicitudAdjuntos ent = getEntityManager().find(GpSolicitudAdjuntos.class, id);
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

    public static GpSolicitudAdjuntos castNegocioEntidad(SolicitudAdjunto obj) {
        GpSolicitudAdjuntos per = new GpSolicitudAdjuntos();
        per.setId(obj.getId());
        per.setGpSolicitudesId(new GpSolicitudes(obj.getSolicitud().getId()));
        per.setNombre(obj.getNombre());
        per.setRuta(obj.getRuta());
        per.setArchivo(obj.getArchivo());
        //Auditoría
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        return per;
    }

    public static GpSolicitudAdjuntos castNegocioEntidad(GpSolicitudAdjuntos obj) {
        GpSolicitudAdjuntos per = new GpSolicitudAdjuntos();
        per.setId(obj.getId());
        per.setGpSolicitudesId(new GpSolicitudes(obj.getGpSolicitudesId().getId()));
        //TODO : Pendiente validar el uso de tipo
        //per.setTipo(0);
        per.setNombre(obj.getNombre());
        per.setRuta(obj.getRuta());
        per.setArchivo(obj.getArchivo());
        //Auditoría
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        return per;
    }

    public static SolicitudAdjunto castEntidadNegocio(GpSolicitudAdjuntos per) {
        SolicitudAdjunto obj = new SolicitudAdjunto();
        obj.setId(per.getId());
        obj.setSolicitud(new Solicitud(per.getGpSolicitudesId().getId()));
        //obj.setTipo(per.get());
        obj.setNombre(per.getNombre());
        obj.setRuta(per.getRuta());
        obj.setArchivo(per.getArchivo());
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        return obj;
    }

    @Override
    public List<Solicitud> getListaPorIdSprint(int idSprint) throws Exception {
        List<Solicitud> listResult = new ArrayList();
        try {

            String strQuery = "FROM GpSolicitudes s "
                    + "WHERE s.gpSprintsId.id = :idSprint ";
            strQuery += "ORDER BY s.fechaHoraCrea ASC";

            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("idSprint", idSprint);
            List<GpSolicitudes> list = query.getResultList();
            for (GpSolicitudes per : list) {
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
    public int consultarCantidadListaParaSprint(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(s) FROM GpSolicitudes s "
                    + "WHERE ( s.maeEstado = 128 OR s.maeEstado = 131) AND s.gpSprintsId = null ";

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
                            strQuery += "AND s.areasId.id = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            strQuery += "AND s.personasId.id = " + e.getValue() + " ";
                            break;
                        case "proveedor.id":
                            strQuery += "AND s.proveedoresId.id = " + e.getValue() + " ";
                            break;
                        case "contrato":
                            strQuery += "AND s.contrato = " + e.getValue() + " ";
                            break;
                        case "sistemas.id":
                            strQuery += "AND s.sistemasId.id = " + e.getValue() + " ";
                            break;
                        case "tipo":
                            strQuery += "AND s.tipo = " + e.getValue() + " ";
                            break;
                        case "personaSolicitante.id":
                            strQuery += "AND s.solicitantePersonasId.id =" + e.getValue() + " ";
                            break;
                        case "personaAsignada.id":
                            strQuery += "AND s.asignadoPersonasId.id = " + e.getValue() + " ";
                            break;
                        case "orden":
                            strQuery += "AND s.orden = " + e.getValue() + " ";
                            break;
                        case "prioridad":
                            strQuery += "AND s.prioridad = " + e.getValue() + " ";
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
    public List<Solicitud> consultarListaParaSprint(ParamConsulta paramConsulta) throws Exception {
        List<Solicitud> listResult = new ArrayList();
        try {
            String strQuery = " FROM GpSolicitudes s "
                    + "WHERE ( s.maeEstado = 128 OR s.maeEstado = 131) AND s.gpSprintsId = null ";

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
                            strQuery += "AND s.areasId.id = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            strQuery += "AND s.personasId.id = " + e.getValue() + " ";
                            break;
                        case "proveedor.id":
                            strQuery += "AND s.proveedoresId.id = " + e.getValue() + " ";
                            break;
                        case "contrato":
                            strQuery += "AND s.contrato = " + e.getValue() + " ";
                            break;
                        case "sistemas.id":
                            strQuery += "AND s.sistemasId.id = " + e.getValue() + " ";
                            break;
                        case "tipo":
                            strQuery += "AND s.tipo = " + e.getValue() + " ";
                            break;
                        case "personaSolicitante.id":
                            strQuery += "AND s.solicitantePersonasId.id = " + e.getValue() + " ";
                            break;
                        case "personaAsignada.id":
                            strQuery += "AND s.asignadoPersonasId.id = " + e.getValue() + " ";
                            break;
                        case "orden":
                            strQuery += "AND s.orden = " + e.getValue() + " ";
                            break;
                        case "prioridad":
                            strQuery += "AND s.prioridad = " + e.getValue() + " ";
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

            List<GpSolicitudes> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (GpSolicitudes per : list) {
                Solicitud solicitud = castEntidadNegocio(per);
                listResult.add(solicitud);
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
    public void actualizarSprint(Solicitud obj) throws Exception {
        try {

            String hql = "UPDATE GpSolicitudes SET"
                    + " gpSprintsId.id =:idSprint "
                    + " WHERE id =:id";
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("idSprint", obj.getGpSprintId() == null ? null : obj.getGpSprintId().getId());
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
    public void actualizarActaAceptacion(Solicitud obj) throws Exception {
        try {
            String hql;
            Query query;
            if (obj.getGpActaAceptacionId() != null) {
                hql = "UPDATE GpSolicitudes SET"
                        + " gpActaAceptacionId.id = :actaId"
                        + " WHERE id = :id";
                query = getEntityManager().createQuery(hql);
                query.setParameter("actaId", obj.getGpActaAceptacionId());
            } else {
                hql = "UPDATE GpSolicitudes SET"
                        + " gpActaAceptacionId = null"
                        + " WHERE id = :id";
                query = getEntityManager().createQuery(hql);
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

}
