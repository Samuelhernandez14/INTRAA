/*
 * Módulo: Gestión de Proyectos - Actas de Aceptación
 * Servicio: implementación
 * Relación 1:N via gp_solicitudes.gp_acta_aceptacion_id (campo ya existente).
 * No se modifican entidades JPA.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.gestion.ActaAceptacion;
import com.saviasaludeps.intrasavia.dominio.gestion.GpSprint;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.gestion.ActaAceptacionRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.GpSprintRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.SolicitudRemoto;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.negocio.registro.SistemaRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.UsuarioRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.ActaAceptacionBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.primefaces.PrimeFaces;

/**
 * @author shernanb
 */
public class ActaAceptacionServicioImpl extends AccionesBO implements ActaAceptacionServicioIface {

    // ---------- Remotos ----------

    private ActaAceptacionRemoto getActaRemoto() throws Exception {
        return (ActaAceptacionRemoto) RemotoEJB.getEJBRemoto(
                "ActaAceptacionServicio", ActaAceptacionRemoto.class.getName());
    }

    private UsuarioRemoto getUsuarioRemoto() throws Exception {
        return (UsuarioRemoto) RemotoEJB.getEJBRemoto(
                "UsuarioServicio", UsuarioRemoto.class.getName());
    }

    private GpSprintRemoto getSprintRemoto() throws Exception {
        return (GpSprintRemoto) RemotoEJB.getEJBRemoto(
                "GpSprintServicio", GpSprintRemoto.class.getName());
    }

    private SolicitudRemoto getSolicitudRemoto() throws Exception {
        return (SolicitudRemoto) RemotoEJB.getEJBRemoto(
                "SolicitudServicio", SolicitudRemoto.class.getName());
    }

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto(
                "PersonaServicio", PersonaRemoto.class.getName());
    }
    private SistemaRemoto getSistemaRemoto() throws Exception {
        return (SistemaRemoto) RemotoEJB.getEJBRemoto(
                "SistemaServicio", SistemaRemoto.class.getName());
    }

    // ===================================================================
    // Despacho
    // ===================================================================

    @Override
    public void Accion(ActaAceptacionBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:      listar(bean);          break;
                case Url.ACCION_VER:         ver(bean);             break;
                case Url.ACCION_CREAR:       crear(bean);           break;
                case Url.ACCION_GUARDAR:     guardar(bean);         break;
                case Url.ACCION_EDITAR:      editar(bean);          break;
                case Url.ACCION_MODIFICAR:   modificar(bean);       break;
                case Url.ACCION_BORRAR:      borrar(bean);          break;
                case Url.ACCION_ADICIONAL_1: generarReporte(bean);  break;
                default: break;
            }
        } else {
            System.err.println("Sesión inactiva - ActaAceptacionServicioImpl");
        }
    }

    // ===================================================================
    // Operaciones CRUD
    // ===================================================================

    private void listar(ActaAceptacionBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(
                    getActaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(
                    getActaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(ActaAceptacionBean bean) {
        try {
            // consultar trae el acta + sus solicitudesHU ya populadas por el EJB
            bean.setObjeto(getActaRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(ActaAceptacionBean bean) {
        bean.setObjeto(new ActaAceptacion());
    }

    private void guardar(ActaAceptacionBean bean) {
        try {
            // auditoriaGuardar ya fue llamada en el Bean (patrón del sistema)
            int nuevoId = getActaRemoto().insertar(bean.getObjeto());
            bean.getObjeto().setId(nuevoId);

            // Asociar las HU: actualizar campo gp_acta_aceptacion_id en cada solicitud seleccionada
            sincronizarHU(bean, nuevoId);

            bean.addMensaje("Acta de aceptación creada exitosamente");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(ActaAceptacionBean bean) {
        try {
            // El EJB debe traer el acta con su lista solicitudesHU ya populada
            bean.setObjeto(getActaRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(ActaAceptacionBean bean) {
        try {
            // auditoriaModificar ya fue llamada en el Bean
            getActaRemoto().actualizar(bean.getObjeto());

            // Re-sincronizar HU: desasociar las que ya no están + asociar las nuevas
            sincronizarHU(bean, bean.getObjeto().getId());

            bean.addMensaje("Acta de aceptación actualizada exitosamente");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(ActaAceptacionBean bean) {
        try {
            // Antes de eliminar el acta, desasociar todas sus HU
            desasociarTodasHU(bean.getObjeto().getId(), bean);
            bean.setObjeto(getActaRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Acta de aceptación eliminada exitosamente");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void generarReporte(ActaAceptacionBean bean) {
        try {
            bean.setObjeto(getActaRemoto().consultarReporte(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    // ===================================================================
    // Sincronización 1:N — campo gp_acta_aceptacion_id en gp_solicitudes
    //
    // Estrategia:
    //   1. Obtener HU que YA tenían este acta_id  (las actuales en BD)
    //   2. Determinar cuáles desasociar (estaban y ya no están en la selección)
    //   3. Determinar cuáles asociar   (son nuevas en la selección)
    //   4. Ejecutar los updates de actualizarActaEnSolicitud en el EJB
    // ===================================================================

    /**
     * Sincroniza las solicitudes asociadas al acta usando el campo
     * gp_solicitudes.gp_acta_aceptacion_id.
     * El EJB expone actualizarActaEnSolicitud(solicitud) que hace el UPDATE.
     */
    private void sincronizarHU(ActaAceptacionBean bean, int actaId) {
        try {
            List<Solicitud> seleccionadas = bean.getSolicitudesSeleccionadas();
            if (seleccionadas == null) seleccionadas = new ArrayList<>();

            // HU que actualmente están asociadas a este acta en BD
            List<Solicitud> actualesEnBD = getActaRemoto().consultarSolicitudesPorActa(actaId);
            if (actualesEnBD == null) actualesEnBD = new ArrayList<>();

            // -- Desasociar las que ya no están seleccionadas --
            for (Solicitud actual : actualesEnBD) {
                boolean sigueSeleccionada = false;
                for (Solicitud sel : seleccionadas) {
                    if (sel.getId().equals(actual.getId())) {
                        sigueSeleccionada = true;
                        break;
                    }
                }
                if (!sigueSeleccionada) {
                    actual.setGpActaAceptacionId(null);
                    bean.auditoriaModificar(actual);
                    getSolicitudRemoto().actualizarActaAceptacion(actual);
                }
            }

            // -- Asociar las que son nuevas --
            for (Solicitud sel : seleccionadas) {
                boolean yaEstaba = false;
                for (Solicitud actual : actualesEnBD) {
                    if (actual.getId().equals(sel.getId())) {
                        yaEstaba = true;
                        break;
                    }
                }
                if (!yaEstaba) {
                    sel.setGpActaAceptacionId(actaId);
                    bean.auditoriaModificar(sel);
                    getSolicitudRemoto().actualizarActaAceptacion(sel);
                }
            }
        } catch (Exception e) {
            bean.addError("Error al sincronizar HU: " + e.getMessage());
        }
    }

    /** Pone gp_acta_aceptacion_id = null en todas las HU del acta antes de borrarla. */
    private void desasociarTodasHU(int actaId, ActaAceptacionBean bean) {
        try {
            List<Solicitud> actuales = getActaRemoto().consultarSolicitudesPorActa(actaId);
            if (actuales == null) return;
            for (Solicitud s : actuales) {
                s.setGpActaAceptacionId(null);
                bean.auditoriaModificar(s);
                getSolicitudRemoto().actualizarActaAceptacion(s);
            }
        } catch (Exception e) {
            bean.addError("Error al desasociar HU: " + e.getMessage());
        }
    }

    // ===================================================================
    // Cargar solicitudes disponibles para el diálogo de selección
    // ===================================================================

    @Override
    public void cargarSolicitudesGestion(ActaAceptacionBean bean) {
        try {
            int empresaId = bean.getConexion().getEmpresa().getId();
            Integer sprintId = bean.getFiltroSprintId();
            Integer sistemaId = bean.getFiltroSistemaId();

            List<Solicitud> todas = getSolicitudRemoto()
                    .consultarTodos(empresaId, null);
            List<Solicitud> filtradas = new ArrayList<>();

            for (Solicitud s : todas) {
                boolean pasaSprint = (sprintId == null)
                        || (s.getGpSprintId() != null
                        && sprintId.equals(s.getGpSprintId().getId()));
                boolean pasaSistema = (sistemaId == null)
                        || (s.getSistemas() != null
                        && sistemaId.equals(s.getSistemas().getId()));
                if (pasaSprint && pasaSistema) {
                    filtradas.add(s);
                }
            }
            bean.setListaSolicitudesGestion(filtradas);
            // NO hay PrimeFaces aquí — el update lo hace el Bean
        } catch (Exception e) {
            bean.addError("Error cargando solicitudes: " + e.getMessage());
        }
    }

    // ===================================================================
    // Carga inicial de combos
    // ===================================================================

    @Override
    public void cargaInicial(ActaAceptacionBean bean) {
        try {
            int empresaId = bean.getConexion().getEmpresa().getId();

            // Usuarios
            HashMap<Integer, Usuario> hashUsuarios = new HashMap<>();
            List<Usuario> listaUsuarios = getUsuarioRemoto().consultarPorEmpresa(empresaId);
            for (Usuario u : listaUsuarios) hashUsuarios.put(u.getId(), u);
            bean.setListaUsuarios(listaUsuarios);
            bean.setHashUsuarios(hashUsuarios);

            // Sprints
            HashMap<Integer, GpSprint> hashSprints = new HashMap<>();
            List<GpSprint> listaSprints = getSprintRemoto().listarTodos();
            for (GpSprint sp : listaSprints) hashSprints.put(sp.getId(), sp);
            bean.setListaSprints(listaSprints);
            bean.setHashSprints(hashSprints);

            // Personas
            HashMap<Integer, Persona> hashPersonas = new HashMap<>();
            List<Persona> listaPersonas = getPersonaRemoto().consultarTodas(empresaId);
            for (Persona p : listaPersonas) hashPersonas.put(p.getId(), p);
            bean.setListaPersonas(listaPersonas);
            bean.setHashPersonas(hashPersonas);
            List<Sistema> listaSistemas = getSistemaRemoto()
                    .consultarTodos(bean.getConexion().getEmpresa().getId());
            bean.setListaSistemas(listaSistemas);

        } catch (Exception e) {
            System.err.println("Error en cargaInicial ActaAceptacion: " + e.getMessage());
        }
    }
}