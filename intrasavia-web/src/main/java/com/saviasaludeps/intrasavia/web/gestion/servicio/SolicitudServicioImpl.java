package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.MaestroAccion;
import com.saviasaludeps.intrasavia.dominio.gestion.SolicitudAdjunto;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.dominio.gestion.SolicitudHistorico;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroAccionRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.SolicitudHistoricoRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.SolicitudRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.SistemaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.SolicitudBean;
import com.saviasaludeps.intrasavia.web.utilidades.PropApl;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.apache.poi.util.IOUtils;

/**
 *
 * @author raul-palacios
 */
public class SolicitudServicioImpl extends AccionesBO implements SolicitudServicioIface {

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }

    private SolicitudRemoto getSolicitudRemoto() throws Exception {
        return (SolicitudRemoto) RemotoEJB.getEJBRemoto("SolicitudServicio", SolicitudRemoto.class.getName());
    }

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    private SistemaRemoto getSistemaRemoto() throws Exception {
        return (SistemaRemoto) RemotoEJB.getEJBRemoto("SistemaServicio", SistemaRemoto.class.getName());
    }

    private SolicitudHistoricoRemoto getSolicitudHistoricoRemoto() throws Exception {
        return (SolicitudHistoricoRemoto) RemotoEJB.getEJBRemoto("SolicitudHistoricoServicio", SolicitudHistoricoRemoto.class.getName());
    }

    private MaestroAccionRemoto getMaestroAccionRemoto() throws Exception {
        return (MaestroAccionRemoto) RemotoEJB.getEJBRemoto("MaestroAccionServicio", MaestroAccionRemoto.class.getName());
    }

    private final static int AUTORIZADO = 128;
    private final static int CREADO = 129;
    private final static int EN_DESARROLLO = 130;
    private final static int PRIORIZADO = 131;
    private final static int TERMINADO = 133;

    @Override
    public void Accion(SolicitudBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    ver(bean);
                    break;
                case Url.ACCION_CREAR:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_CREAR:
                            crear(bean);
                            break;
                        case Url.ACCION_ADICIONAL_1:
                            autoCompletarPersonaSistema(bean);
                            break;
                        case Url.ACCION_ADICIONAL_2:
                            autoCompletarPersonaAsignada(bean);
                            break;
                    }
                    
                    break;
                case Url.ACCION_GUARDAR:
                    guardar(bean);
                    break;
                case Url.ACCION_EDITAR:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_EDITAR:
                            editar(bean);
                            break;
                        case Url.ACCION_ADICIONAL_1:
                            autoCompletarPersonaSistema(bean);
                            break;
                        case Url.ACCION_ADICIONAL_2:
                            autoCompletarPersonaAsignada(bean);
                            break;
                    }
                    break;
                case Url.ACCION_MODIFICAR:
                    modificar(bean);
                    break;
                case Url.ACCION_BORRAR:
                    borrar(bean);
                    break;
                case Url.ACCION_ADICIONAL_1:
                    break;
                case Url.ACCION_ADICIONAL_2:
                    autorizar(bean);
                    break;
                case Url.ACCION_ADICIONAL_3:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_EDITAR:
                            gestionar(bean);
                            break;
                        case Url.ACCION_MODIFICAR:
                            modificarGestion(bean);
                            break;
                        case Url.ACCION_ADICIONAL_1:
                            autoCompletarPersonaSistema(bean);
                            break;
                        case Url.ACCION_ADICIONAL_2:
                            autoCompletarPersonaAsignada(bean);
                            break;
                        case Url.ACCION_ADICIONAL_3:
                            modificarOrdenamiento(bean);
                    }
                    
                    break;
                default:
                    break;
            }
            cargas(bean);
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    private void listar(SolicitudBean bean) {
        try {
            if (bean.isAccionAdicional1()) {
                bean.getParamConsulta().setParametroConsulta1(null);
            } else {
                bean.getParamConsulta().setParametroConsulta1(bean.getConexion().getPersona().getId());
            }
            bean.getParamConsulta().setParametroConsulta2(bean.getConexion().getPersona().getId());
            bean.getParamConsulta().setParametroConsulta3(consultarIdEstadoCreado(bean));
            bean.getParamConsulta().setCantidadRegistros(getSolicitudRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getSolicitudRemoto().consultarLista(bean.getParamConsulta()));

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(SolicitudBean bean) {
        try {
            Solicitud solicitud = getSolicitudRemoto().consultar(bean.getObjeto().getId());
            Integer idPersona = bean.getConexion().getUsuario().getPersona() != null
                    ? bean.getConexion().getUsuario().getPersona().getId() : 0;

            asignacionGrupoEstadosPermitidos(solicitud, idPersona);
            asignarListaEstadosPorPerfil(bean);
                        //Adjuntos
            List<SolicitudAdjunto> listaAdjuntos = getSolicitudRemoto().consultarAdjuntos(solicitud.getId());
            bean.setListaAdjuntos(listaAdjuntos);
            solicitud.setListaSolicitudAdjuntos(listaAdjuntos);
            bean.setObjeto(solicitud);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void asignacionGrupoEstadosPermitidos(Solicitud solicitud, Integer idPersonaAutenticada) {
        if (Objects.equals(solicitud.getPersonaDirectivo().getId(), idPersonaAutenticada)) {
            solicitud.getListaGrupo().add(Solicitud.GRUPO_PENDIENTE);
        }
        if (Objects.equals(solicitud.getPersonaSistema().getId(), idPersonaAutenticada)) {
            solicitud.getListaGrupo().add(Solicitud.GRUPO_PROCESO);
            solicitud.getListaGrupo().add(Solicitud.GRUPO_FINALIZADO);
        }
        if (Objects.equals(solicitud.getPersonaAsignada().getId(), idPersonaAutenticada)) {
            solicitud.getListaGrupo().add(Solicitud.GRUPO_PROCESO);
            solicitud.getListaGrupo().add(Solicitud.GRUPO_FINALIZADO);
        }
    }

    private void asignarListaEstadosPorPerfil(SolicitudBean bean) {
        try {
            List<Maestro> listaEstadosAsignar = new ArrayList<>();
            List<Integer> listaEstadosPermitidos = new ArrayList<>();
            List<MaestroAccion> listaAccionGrupo = getMaestroAccionRemoto().consultarTodos();

            for (Integer idGrupoAsignado : bean.getObjeto().getListaGrupo()) {
                for (MaestroAccion accionGrupo : listaAccionGrupo) {
                    if (Objects.equals(accionGrupo.getIdGrupo(), idGrupoAsignado)) {
                        int idEstado = Integer.parseInt(accionGrupo.getMaestrosTipo());
                        if (!listaEstadosPermitidos.contains(idEstado)) {
                            listaEstadosPermitidos.add(idEstado);
                        }
                    }
                }
            }
            for (Maestro maestro : bean.getListaTipoEstadoSolicitud()) {
                for (Integer idEstadoValido : listaEstadosPermitidos) {
                    if (Objects.equals(maestro.getId(), idEstadoValido)) {
                        listaEstadosAsignar.add(maestro);
                    }
                }
            }
            listaEstadosAsignar = listaEstadosAsignar.isEmpty()
                    ? bean.getListaTipoEstadoSolicitud() : listaEstadosAsignar;
            bean.setListaTipoEstadoSolicitudEdicion(listaEstadosAsignar);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(SolicitudBean bean) {
        try {
            //CARGAR JEFE(S)
            HashMap<Integer, Persona> hashJefes = new HashMap();
            List<Persona> listaPersonasJefes;
            listaPersonasJefes = getPersonaRemoto().consultarTodasFiltroAreaCargo(
                bean.getConexion().getEmpresa().getId(),
                bean.getConexion().getUsuario().getPersona().getId(), null);
            bean.setObjeto(new Solicitud());
            for (Persona persona : listaPersonasJefes) {
                hashJefes.put(persona.getId(), persona);
                bean.getObjeto().setPersonaDirectivo(persona);
            }
            bean.setListaAdjuntos(new ArrayList());
            bean.setHashPersonasJefes(hashJefes);
            bean.setListaPersonasJefes(listaPersonasJefes);

            Integer idEstado = consultarIdEstadoCreado(bean);
            if (idEstado != null) {
                bean.getObjeto().setMaeEstado(idEstado);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(SolicitudBean bean) {
        try {
            Solicitud solicitud = getSolicitudRemoto().consultar(bean.getObjeto().getId());
            //CARGAR JEFE(S)
            HashMap<Integer, Persona> hashJefes = new HashMap();
            List<Persona> listaPersonasJefes;
            if (!bean.isAccionAdicional1()) {
                listaPersonasJefes = getPersonaRemoto().consultarTodasFiltroAreaCargo(
                        bean.getConexion().getEmpresa().getId(),
                        null,
                        bean.getObjeto().getPersonaDirectivo().getId());
            } else {
                listaPersonasJefes = getPersonaRemoto().consultarTodasFiltroAreaCargo(
                        bean.getConexion().getEmpresa().getId(),
                        null, null);
            }
            //Adjuntos
            List<SolicitudAdjunto> listaAdjuntos = getSolicitudRemoto().consultarAdjuntos(solicitud.getId());
            List<SolicitudAdjunto> adjuntosOriginales = new ArrayList();
            List<SolicitudAdjunto> adjuntosNuevos = new ArrayList();
            for (SolicitudAdjunto adjunto : listaAdjuntos) {
                adjuntosOriginales.add(adjunto);
                adjuntosNuevos.add(adjunto);
            }
            solicitud.setListaSolicitudAdjuntos(adjuntosOriginales);
            bean.setListaAdjuntos(adjuntosNuevos);
            bean.setObjeto(solicitud);
            for (Persona persona : listaPersonasJefes) {
                hashJefes.put(persona.getId(), persona);
                bean.getObjeto().setPersonaDirectivo(persona);
            }
            bean.setHashPersonasJefes(hashJefes);
            bean.setListaPersonasJefes(listaPersonasJefes);
            autoCompletarPersonaSistema(bean);
            autoCompletarPersonaAsignada(bean);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
     private void gestionar(SolicitudBean bean) {
        try {
            bean.setObjeto(getSolicitudRemoto().consultar(bean.getObjeto().getId()));
            //CARGAR JEFE(S)
            HashMap<Integer, Persona> hashJefes = new HashMap();
            List<Persona> listaPersonasJefes;
            if (!bean.isAccionAdicional1()) {
                listaPersonasJefes = getPersonaRemoto().consultarTodasFiltroAreaCargo(
                        bean.getConexion().getEmpresa().getId(),
                        null,
                        bean.getObjeto().getPersonaDirectivo().getId());
            } else {
                listaPersonasJefes = getPersonaRemoto().consultarTodasFiltroAreaCargo(
                        bean.getConexion().getEmpresa().getId(),
                        null, null);
            }
            for (Persona persona : listaPersonasJefes) {
                hashJefes.put(persona.getId(), persona);
                bean.getObjeto().setPersonaDirectivo(persona);
            }
            bean.setHashPersonasJefes(hashJefes);
            bean.setListaPersonasJefes(listaPersonasJefes);
            autoCompletarPersonaSistema(bean);
            autoCompletarPersonaAsignada(bean);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(SolicitudBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            bean.getObjeto().setPersonaSolicitante(bean.getConexion().getUsuario().getPersona());
            bean.getObjeto().setMaeEstado(CREADO);
            int orden = getSolicitudRemoto().consultarCantidadPorSistemas(bean.getObjeto().getSistemas().getId()) + 1;
            bean.getObjeto().setOrden(orden);
            bean.getObjeto().setId(getSolicitudRemoto().insertar(bean.getObjeto()));
            asignacionDatosSolicitudHistorico(bean, bean.getObjeto().getId());
            bean.auditoriaGuardar(bean.getObjeto().getSolicitudHistorico());
            bean.getObjeto().getSolicitudHistorico().setTipo(SolicitudHistorico.TIPO_HISTORICO_CREACION);
            getSolicitudHistoricoRemoto().insertar(bean.getObjeto().getSolicitudHistorico());
            //ADJUNTOS
            List<SolicitudAdjunto> adjuntosNuevos = bean.getListaAdjuntos();
            //Insertar nuevos
            for (SolicitudAdjunto adjuntoNuevo : adjuntosNuevos) {
                if (adjuntoNuevo.getIdInsertar() != null && adjuntoNuevo.getIdInsertar() != 0) {
                    //Insertar
                    adjuntoNuevo.setSolicitud(new Solicitud(bean.getObjeto().getId()));
                    adjuntoNuevo.getGenerarArchivo();
                    crearArchivo(adjuntoNuevo);
                    adjuntoNuevo.setInputStream(null);
                    bean.auditoriaGuardar(adjuntoNuevo);
                    getSolicitudRemoto().insertarAdjunto(adjuntoNuevo);
                }
            }
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void autorizar(SolicitudBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getSolicitudRemoto().actualizar(bean.getObjeto());
            asignacionDatosSolicitudHistorico(bean, bean.getObjeto().getId());
            bean.auditoriaGuardar(bean.getObjeto().getSolicitudHistorico());
            bean.getObjeto().getSolicitudHistorico().setTipo(SolicitudHistorico.TIPO_HISTORICO_ACTUALIZACION);
            getSolicitudHistoricoRemoto().actualizar(bean.getObjeto().getSolicitudHistorico());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(SolicitudBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            verificarAsignarOrdenamientoFinal(bean.getObjeto(), bean);
            getSolicitudRemoto().actualizar(bean.getObjeto());

            asignacionDatosSolicitudHistorico(bean, bean.getObjeto().getId());
            bean.auditoriaGuardar(bean.getObjeto().getSolicitudHistorico());
            bean.getObjeto().getSolicitudHistorico().setTipo(SolicitudHistorico.TIPO_HISTORICO_ACTUALIZACION);
            getSolicitudHistoricoRemoto().actualizar(bean.getObjeto().getSolicitudHistorico());
            //ADJUNTOS
            List<SolicitudAdjunto> adjuntosOriginales = getSolicitudRemoto().consultarAdjuntos(bean.getObjeto().getId());
            List<SolicitudAdjunto> adjuntosNuevos = bean.getListaAdjuntos();
            //Insertar nuevos
            for (SolicitudAdjunto adjuntoNuevo : adjuntosNuevos) {
                if (adjuntoNuevo.getIdInsertar() != null && adjuntoNuevo.getIdInsertar() != 0) {
                    //Insertar
                    adjuntoNuevo.setSolicitud(new Solicitud(bean.getObjeto().getId()));
                    adjuntoNuevo.getGenerarArchivo();
                    crearArchivo(adjuntoNuevo);
                    adjuntoNuevo.setInputStream(null);
                    bean.auditoriaGuardar(adjuntoNuevo);
                    getSolicitudRemoto().insertarAdjunto(adjuntoNuevo);
                }
            }
            //Borrar retirados
            for (SolicitudAdjunto adjuntoOriginal : adjuntosOriginales) {
                boolean borrar = true;
                for (SolicitudAdjunto adjuntoNuevo : adjuntosNuevos) {
                    if (Objects.equals(adjuntoOriginal.getId(), adjuntoNuevo.getId())) {
                        borrar = false;
                        break;
                    }
                }
                if (borrar) {
                    try {
                        getSolicitudRemoto().eliminarAdjunto(adjuntoOriginal.getId());
                    } catch (Exception e) {
                        bean.addMensaje(e.getMessage());
                    }
                }
            }
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void modificarGestion(SolicitudBean bean) {
        try {
            if (bean.getObjeto().getMaeEstado()==AUTORIZADO)
            {
                bean.addError("Debes cambiar el estado AUTORIZADO para poder gestionar esta solicitud");
                return;
            }
            if (bean.getObjeto().getMaeEstado()==CREADO)
            {
                bean.addError("No se puede reversar el estado de la solicitud");
                return;
            }
            bean.auditoriaModificar(bean.getObjeto());
            verificarAsignarOrdenamientoFinal(bean.getObjeto(), bean);
            getSolicitudRemoto().actualizar(bean.getObjeto());
            asignacionDatosSolicitudHistorico(bean, bean.getObjeto().getId());
            bean.auditoriaGuardar(bean.getObjeto().getSolicitudHistorico());
            bean.getObjeto().getSolicitudHistorico().setTipo(SolicitudHistorico.TIPO_HISTORICO_ACTUALIZACION);
            getSolicitudHistoricoRemoto().actualizar(bean.getObjeto().getSolicitudHistorico());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificarOrdenamiento(SolicitudBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getSolicitudRemoto().actualizarOrden(bean.getObjeto());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(SolicitudBean bean) {
        try {
            bean.setObjeto(getSolicitudRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(SolicitudBean bean) {
        try {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    break;
                default:
                    break;
            }
        } catch (Exception ex) {
        }
    }

    @Override
    public void cargaInial(SolicitudBean bean) {
        try {
            //CARGAR PERSONAS
            HashMap<Integer, Persona> hashPersonas = new HashMap();
            List<Persona> listaPersonas = getPersonaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
            for (Persona persona : listaPersonas) {
                hashPersonas.put(persona.getId(), persona);
            }
            bean.setListaPersonas(listaPersonas);
            bean.setHashPersonas(hashPersonas);
            //carga estadoSolicitudGestion
            bean.setListaTipoEstadoSolicitud(getMaestroRemoto().consultarPorTipo(Maestro.GES_SOL_TIPO_ESTADO_SOLICITUD));
            bean.setHashTipoEstadoSolicitud(getMaestroRemoto().consultarHashPorTipo(Maestro.GES_SOL_TIPO_ESTADO_SOLICITUD));
            bean.setListaPersonas(listaPersonas);
            bean.setHashPersonas(hashPersonas);

            //carga estadoSolicitudGestion
            bean.setListaTipoEstadoSolicitud(getMaestroRemoto().consultarPorTipo(Maestro.GES_SOL_TIPO_ESTADO_SOLICITUD));
            bean.setHashTipoEstadoSolicitud(getMaestroRemoto().consultarHashPorTipo(Maestro.GES_SOL_TIPO_ESTADO_SOLICITUD));

            HashMap<Integer, Sistema> hashSistemas = new HashMap();
            List<Sistema> listaSistemas = getSistemaRemoto().consultarTodos(bean.getConexion().getEmpresa().getId());
            for (Sistema sistema : listaSistemas) {
                hashSistemas.put(sistema.getId(), sistema);
            }
            bean.setHashSistemas(hashSistemas);
            bean.setListaSistemas(listaSistemas);

        } catch (Exception ex) {
        }
    }

    private void asignacionDatosSolicitudHistorico(SolicitudBean bean, int idSolicitud) {
        SolicitudHistorico solicitudHistorico = bean.getObjeto().getSolicitudHistorico();
        solicitudHistorico.setSolicitud(new Solicitud(idSolicitud));
        solicitudHistorico.setPersona(new Persona(bean.getObjeto().getPersonaSolicitante().getId()));
        solicitudHistorico.setMaeEstado(bean.getObjeto().getMaeEstado());
        String descripcion = (solicitudHistorico.getDescripcion() == ""
                || solicitudHistorico.getDescripcion() == null) ? "Modificación Estado"
                : solicitudHistorico.getDescripcion();
        solicitudHistorico.setDescripcion(descripcion);
    }

    private Integer consultarIdEstadoCreado(SolicitudBean bean) {
        Integer idEstadoValidoAutorizar = PropApl.getInstance().get(PropApl.ID_ESTADO_PERMITIDO_ACTUALIZAR) != null
                ? Integer.parseInt(PropApl.getInstance().get(PropApl.ID_ESTADO_PERMITIDO_ACTUALIZAR)) : null;
        if (idEstadoValidoAutorizar == null) {
            bean.addError("Por favor verifique la existencia de parámetro id_permitido_actualizar de la tabla gn_configuracion.");
        }
        return idEstadoValidoAutorizar;
    }

    public void verificarAsignarOrdenamientoFinal(Solicitud solicitud, SolicitudBean bean) {
        try {
            List<MaestroAccion> lista = getMaestroAccionRemoto().
                    consultarPorTipoMaestro(solicitud.getMaeEstado());
            if (!lista.isEmpty() && lista.get(0).getIdGrupo() == Solicitud.GRUPO_FINALIZADO) {
                solicitud.setOrden(Solicitud.ORDENAMIENTO_FINAL);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void autoCompletarPersonaSistema(SolicitudBean bean) {
        try {
            List<Persona> listaPersonasSistema = new ArrayList();
            Sistema sistema = (getSistemaRemoto().consultar(bean.getObjeto().getSistemas().getId()));
            listaPersonasSistema.add(sistema.getPersona());
            bean.setListaPersonasSistema(listaPersonasSistema);
            bean.getObjeto().setPersonaSistema(sistema.getPersona());
            bean.getObjeto().setPersonaAsignada(sistema.getPersona());
            autoCompletarPersonaAsignada(bean);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void autoCompletarPersonaAsignada(SolicitudBean bean) {
        try {
            HashMap<Integer, Persona> hashPersonas = new HashMap();
            Area areaCargo = bean.getConexion().getAreaCargo();
            List<Persona> listaPersonasAsignadas = new ArrayList();
            if (!bean.isAccionAdicional1()) {
                if (areaCargo != null) {
                    listaPersonasAsignadas.addAll(
                            getPersonaRemoto().consultarLista(
                            bean.getConexion().getEmpresa().getId(),
                            bean.getObjeto().getPersonaSistema().getArea().getId(),
                            areaCargo.getId(),
                            bean.getConexion().getUsuario().getPersona().getId(),
                            null,
                            null,
                            Persona.MODULO_PROYECTOS
                            )
                    );
                }
                listaPersonasAsignadas.addAll(getPersonaRemoto().consultarLista(
                            bean.getConexion().getEmpresa().getId(),
                            bean.getObjeto().getPersonaSistema().getArea().getId(),
                            null,
                            bean.getObjeto().getPersonaSistema().getId(),
                            null,
                            null,
                            Persona.MODULO_PROYECTOS)
                );
                for (Persona persona : listaPersonasAsignadas) {
                    hashPersonas.put(persona.getId(), persona);
                }
                bean.setListaPersonas(listaPersonasAsignadas);
                bean.getObjeto().setPersonaAsignada(hashPersonas.get(bean.getObjeto().getPersonaAsignada().getId()));
            } else {
                listaPersonasAsignadas = (getPersonaRemoto()
                        .consultarTodas(bean.getConexion().getEmpresa().getId()));
                for (Persona persona : listaPersonasAsignadas) {
                    hashPersonas.put(persona.getId(), persona);
                }
                bean.setListaPersonas(listaPersonasAsignadas);
                bean.getObjeto().setPersonaAsignada(hashPersonas.get(bean.getObjeto().getPersonaAsignada().getId()));

            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private String crearArchivo(SolicitudAdjunto adjunto) {
        boolean guardado = false;
        OutputStream destino = null;
        try {
            File archivo = new File(adjunto.getRuta(), adjunto.getArchivo());
            destino = new FileOutputStream(archivo);
            IOUtils.copy(adjunto.getInputStream(), destino);
            IOUtils.closeQuietly(adjunto.getInputStream());
            IOUtils.closeQuietly(destino);
            return archivo.getPath();
        } catch (IOException e) {
            guardado = false;
        } finally {
            if (destino != null) {
                try {
                    destino.close();
                } catch (IOException e) {
                }
           }
        }
        return "";
    }

}
