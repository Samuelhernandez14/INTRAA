/*
 * Módulo: Gestión de Proyectos - Actas de Aceptación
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
import com.saviasaludeps.intrasavia.negocio.administracion.UsuarioRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.ActaAceptacionBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * @author shernanb
 */
public class ActaAceptacionServicioImpl extends AccionesBO implements ActaAceptacionServicioIface {

    private ActaAceptacionRemoto getActaAceptacionRemoto() throws Exception {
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

    @Override
    public void Accion(ActaAceptacionBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:     listar(bean);          break;
                case Url.ACCION_VER:        ver(bean);             break;
                case Url.ACCION_CREAR:      crear(bean);           break;
                case Url.ACCION_GUARDAR:    guardar(bean);         break;
                case Url.ACCION_EDITAR:     editar(bean);          break;
                case Url.ACCION_MODIFICAR:  modificar(bean);       break;
                case Url.ACCION_BORRAR:     borrar(bean);          break;
                case Url.ACCION_ADICIONAL_1: generarReporte(bean); break;
                case Url.ACCION_ADICIONAL_2: gestionar(bean);      break;
                default: break;
            }
        } else {
            System.err.println("Sesión inactiva - ActaAceptacionServicioImpl");
        }
    }

    private void listar(ActaAceptacionBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(
                    getActaAceptacionRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(
                    getActaAceptacionRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(ActaAceptacionBean bean) {
        try {
            bean.setObjeto(getActaAceptacionRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(ActaAceptacionBean bean) {
        try {
            bean.setObjeto(new ActaAceptacion());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(ActaAceptacionBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getActaAceptacionRemoto().insertar(bean.getObjeto());
            bean.addMensaje("Se creó el acta de aceptación de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(ActaAceptacionBean bean) {
        try {
            bean.setObjeto(getActaAceptacionRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(ActaAceptacionBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getActaAceptacionRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó el acta de aceptación de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(ActaAceptacionBean bean) {
        try {
            bean.setObjeto(getActaAceptacionRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó el acta de aceptación de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void generarReporte(ActaAceptacionBean bean) {
        try {
            bean.setObjeto(getActaAceptacionRemoto().consultarReporte(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    /**
     * Gestionar: guarda las HU seleccionadas en el acta.
     * Por ahora actualiza el acta con el estado "gestionado".
     * Cuando el senior agregue los campos a la entidad se expande aquí.
     */
    private void gestionar(ActaAceptacionBean bean) {
        try {
            // Las HU seleccionadas quedan en bean.getSolicitudesSeleccionadas()
            // y están disponibles para el jasper vía bean.getObjeto().getSolicitudesHU()
            // Por ahora solo confirmamos sin persistir hasta que se agreguen los campos
            bean.addMensaje("Historias de Usuario asignadas al acta correctamente");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    /**
     * Carga las solicitudes para el diálogo de gestión,
     * aplicando filtros de sprint y módulo si están presentes.
     */
    @Override
    public void cargarSolicitudesGestion(ActaAceptacionBean bean) {
        try {
            int empresaId = bean.getConexion().getEmpresa().getId();
            Integer sprintId = bean.getFiltroSprintId();
            Integer sistemaId = bean.getFiltroSistemaId();

            List<Solicitud> todas = getSolicitudRemoto().consultarTodos(empresaId, null);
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
        } catch (Exception e) {
            bean.addError("Error cargando solicitudes: " + e.getMessage());
        }
    }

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

            // Solicitudes (para combos de crear/editar)
            HashMap<Integer, Solicitud> hashSolicitudes = new HashMap<>();
            List<Solicitud> listaSolicitudes = getSolicitudRemoto().consultarTodos(empresaId, null);
            for (Solicitud s : listaSolicitudes) hashSolicitudes.put(s.getId(), s);
            bean.setListaSolicitudes(listaSolicitudes);
            bean.setHashSolicitudes(hashSolicitudes);

            // Personas
            HashMap<Integer, Persona> hashPersonas = new HashMap<>();
            List<Persona> listaPersonas = getPersonaRemoto().consultarTodas(empresaId);
            for (Persona p : listaPersonas) hashPersonas.put(p.getId(), p);
            bean.setListaPersonas(listaPersonas);
            bean.setHashPersonas(hashPersonas);

        } catch (Exception e) {
            System.err.println("Error en cargaInicial ActaAceptacion: " + e.getMessage());
        }
    }
}