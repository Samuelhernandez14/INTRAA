/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.solicitud;

import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsAfiliado;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsAsignacionUsuario;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsSolicitud;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsZona;
import com.saviasaludeps.intrasavia.ejb.entidades.GsAfiliados;
import com.saviasaludeps.intrasavia.ejb.entidades.GsAsignacionUsuarios;
import com.saviasaludeps.intrasavia.ejb.entidades.GsSolicitudes;
import com.saviasaludeps.intrasavia.ejb.entidades.GsZonaUsuarios;
import com.saviasaludeps.intrasavia.ejb.entidades.GsZonas;
import com.saviasaludeps.intrasavia.ejb.entidades.Usuarios;
import com.saviasaludeps.intrasavia.negocio.solicitud.GsSolicitudRemoto;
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
@Remote(GsSolicitudRemoto.class)
@Local(GsSolicitudLocal.class)
public class GsSolicitudServicio extends GenericoServicio implements GsSolicitudLocal, GsSolicitudRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(s) FROM GsSolicitudes s ";
            if (paramConsulta.getParametroConsulta3() != null) {//Usuario Asignado
                strQuery += " WHERE s.usuariosId.id = :usuarioId ";
            } else {
                strQuery += " WHERE 1 = 1 ";
            }
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                strQuery += " AND s.fechaHoraCrea BETWEEN :fhInicio AND :fhFin ";
            } else if (paramConsulta.getParametroConsulta1() != null) {
                strQuery += " AND s.fechaHoraCrea >= :fhInicio ";
            } else if (paramConsulta.getParametroConsulta2() != null) {
                strQuery += " AND s.fechaHoraCrea <= :fhFin ";
            }

            if (paramConsulta.getParametroConsulta4() != null) {//consulta de solicitud externo
                strQuery += " AND s.gsAfiliadosId.fechaNacimiento = :fhNacimiento ";
            }

            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += " AND s.id LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "tipo":
                            strQuery += " AND s.tipo = " + e.getValue() + " ";
                            break;
                        case "gsAfiliado.documentoTipo":
                            strQuery += " AND s.gsAfiliadosId.documentoTipo LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "gsAfiliado.documentoNumero":
                            strQuery += " AND s.gsAfiliadosId.documentoNumero LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "gsAfiliado.primerNombre":
                            strQuery += " AND s.gsAfiliadosId.primerNombre LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "gsAfiliado.segundoNombre":
                            strQuery += " AND s.gsAfiliadosId.segundoNombre LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "gsAfiliado.primerApellido":
                            strQuery += " AND s.gsAfiliadosId.primerApellido LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "gsAfiliado.segundoApellido":
                            strQuery += " AND s.gsAfiliadosId.segundoApellido LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "estado":
                            strQuery += " AND s.estado = " + e.getValue() + " ";
                            break;
                        case "usuario.nombre":
                            strQuery += " AND (s.usuariosId.usuario LIKE '%" + e.getValue() + "%' "
                                    + " OR s.usuariosId.nombre LIKE '%" + e.getValue() + "%') ";
                            break;
                        case "gsZona.id":
                            if (e.getValue().equals("**")) {
                                strQuery += " AND (s.gsZonasId.id IS NULL "
                                        + "OR s.gsZonasId.id = '')";
                            } else {
                                strQuery += " AND s.gsZonasId.id = " + e.getValue() + " ";
                            }
                    }
                }
            }
            Query query = getEntityManager().createQuery(strQuery);
            if (paramConsulta.getParametroConsulta3() != null) {//Usuario Asignado
                query.setParameter("usuarioId", paramConsulta.getParametroConsulta3());
            }
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fhInicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
                query.setParameter("fhFin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            } else if (paramConsulta.getParametroConsulta1() != null) {
                query.setParameter("fhInicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
            } else if (paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fhFin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            }

            if (paramConsulta.getParametroConsulta4() != null) {//Usuario Asignado
                query.setParameter("fhNacimiento", ((Date) paramConsulta.getParametroConsulta4()), TemporalType.TIMESTAMP);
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
    public List<GsSolicitud> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<GsSolicitud> listResult = new ArrayList();
        try {
            String strQuery = "FROM GsSolicitudes s ";
            if (paramConsulta.getParametroConsulta3() != null) {//Usuario Asignado
                strQuery += " WHERE s.usuariosId.id = :usuarioId ";
            } else {
                strQuery += " WHERE 1 = 1 ";
            }
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                strQuery += " AND s.fechaHoraCrea BETWEEN :fhInicio AND :fhFin ";
            } else if (paramConsulta.getParametroConsulta1() != null) {
                strQuery += " AND s.fechaHoraCrea >= :fhInicio ";
            } else if (paramConsulta.getParametroConsulta2() != null) {
                strQuery += " AND s.fechaHoraCrea <= :fhFin ";
            }

            if (paramConsulta.getParametroConsulta4() != null) {//consulta de solicitud externo
                strQuery += " AND s.gsAfiliadosId.fechaNacimiento = :fhNacimiento ";
            }

            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += " AND s.id LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "tipo":
                            strQuery += " AND s.tipo = " + e.getValue() + " ";
                            break;
                        case "gsAfiliado.documentoTipo":
                            strQuery += " AND s.gsAfiliadosId.documentoTipo LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "gsAfiliado.documentoNumero":
                            strQuery += " AND s.gsAfiliadosId.documentoNumero LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "gsAfiliado.primerNombre":
                            strQuery += " AND s.gsAfiliadosId.primerNombre LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "gsAfiliado.segundoNombre":
                            strQuery += " AND s.gsAfiliadosId.segundoNombre LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "gsAfiliado.primerApellido":
                            strQuery += " AND s.gsAfiliadosId.primerApellido LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "gsAfiliado.segundoApellido":
                            strQuery += " AND s.gsAfiliadosId.segundoApellido LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "estado":
                            strQuery += " AND s.estado = " + e.getValue() + " ";
                            break;
                        case "usuario.nombre":
                            strQuery += " AND (s.usuariosId.usuario LIKE '%" + e.getValue() + "%' "
                                    + " OR s.usuariosId.nombre LIKE '%" + e.getValue() + "%') ";
                            break;
                        case "gsZona.id":
                            if (e.getValue().equals("**")) {
                                strQuery += " AND (s.gsZonasId.id IS NULL "
                                        + "OR s.gsZonasId.id = '')";
                            } else {
                                strQuery += " AND s.gsZonasId.id = " + e.getValue() + " ";
                            }
                            break;
                    }
                }
            }
            strQuery += " ORDER BY ";
            if (paramConsulta.getOrden() != null) {

                String order = paramConsulta.getOrden().replace("gsAfiliado", "gsAfiliadosId").
                        replace("gsZona", "gsZonasId");

                strQuery += " s." + order + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += " s.fechaHoraCrea DESC";
            }
            Query query = getEntityManager().createQuery(strQuery);
            if (paramConsulta.getParametroConsulta3() != null) {//Usuario Asignado
                query.setParameter("usuarioId", paramConsulta.getParametroConsulta3());
            }
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fhInicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
                query.setParameter("fhFin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            } else if (paramConsulta.getParametroConsulta1() != null) {
                query.setParameter("fhInicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP);
            } else if (paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fhFin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            }

            if (paramConsulta.getParametroConsulta4() != null) {//Usuario Asignado
                query.setParameter("fhNacimiento", ((Date) paramConsulta.getParametroConsulta4()), TemporalType.TIMESTAMP);
            }

            List<GsSolicitudes> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (GsSolicitudes per : list) {
                listResult.add(castEntidadNegocioLista(per));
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
    public GsSolicitud consultar(int id) throws Exception {
        GsSolicitud obj = null;
        try {
            GsSolicitudes per = (GsSolicitudes) getEntityManager().find(GsSolicitudes.class, id);
            obj = castEntidadNegocio(per);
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
    public int insertar(GsSolicitud obj) throws Exception {
        int id = 0;
        try {
            id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(id);
        } catch (NoResultException e) {
            id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e, "Error al insertar la solicitud");
        } finally {
            cerrarEntityManager();
        }
        return id;
    }

    @Override
    public void actualizar(GsSolicitud obj) throws Exception {
        try {
            obj.setId((int) getEntityManager().merge(castNegocioEntidad(obj)).getId());
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public GsSolicitud eliminar(int id) throws Exception {
        GsSolicitud obj = null;
        try {
            GsSolicitudes per = getEntityManager().find(GsSolicitudes.class, id);
            if (per != null) {
                obj = castEntidadNegocio(per);
                getEntityManager().remove(per);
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

    public static GsSolicitud castEntidadNegocioLista(GsSolicitudes per) {
        GsSolicitud obj = new GsSolicitud();
        obj.setId(per.getId());
        //Afiliado
        if (per.getGsAfiliadosId() != null) {
            GsAfiliado afil = new GsAfiliado(
                    per.getGsAfiliadosId().getId(),
                    per.getGsAfiliadosId().getDocumentoTipo(),
                    per.getGsAfiliadosId().getDocumentoNumero(),
                    per.getGsAfiliadosId().getPrimerNombre(),
                    per.getGsAfiliadosId().getSegundoNombre(),
                    per.getGsAfiliadosId().getPrimerApellido(),
                    per.getGsAfiliadosId().getSegundoApellido()
            );
//            if (per.getGsAfiliadosId().getResidenciaUbicacionesId() != null) {
//                afil.setResidenciaUbicacion(UbicacionServicio.castEntidadNegocio(per.getGsAfiliadosId().getResidenciaUbicacionesId()));
//            }
//            if (per.getGsAfiliadosId().getAtencionUbicacionesId() != null) {
//                afil.setAtencionUbicacion(UbicacionServicio.castEntidadNegocio(per.getGsAfiliadosId().getAtencionUbicacionesId()));
//            }
            obj.setGsAfiliado(afil);
        } else {
            obj.setGsAfiliado(new GsAfiliado());
        }
        //Usuario
        if (per.getUsuariosId() != null) {
            obj.setUsuario(
                    new Usuario(
                            per.getUsuariosId().getId(),
                            per.getUsuariosId().getUsuario(),
                            per.getUsuariosId().getNombre()
                    )
            );
        }
        //Zona
        if (per.getGsZonasId() != null) {
            obj.setGsZona(
                    new GsZona(
                            per.getGsZonasId().getId(),
                            per.getGsZonasId().getNombre(),
                            per.getGsZonasId().getDescripcion(),
                            new Ubicacion(per.getGsZonasId().getUbicacionesId().getId())
                    )
            );
        }
        obj.setTipo(per.getTipo());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        obj.setObservacion(per.getObservacion());
        obj.setEstado(per.getEstado());
        obj.setNotificacion(per.getNotificacion());
        obj.setContactoTelefono(per.getContactoTelefono());
        obj.setContactoCelular(per.getContactoCelular());
        obj.setContactoCorreoElectronico(per.getContactoCorreoElectronico());
        obj.setRespuestaReferencia(per.getRespuestaReferencia());
        //Auditoría
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioAtiende(per.getUsuarioAtiende());
        obj.setFechaHoraAtiende(per.getFechaHoraAtiende());
        obj.setUsuarioFinaliza(per.getUsuarioFinaliza());
        obj.setFechaHoraFinaliza(per.getFechaHoraFinaliza());
        return obj;
    }

    public static GsSolicitud castEntidadNegocio(GsSolicitudes per) {
        GsSolicitud obj = new GsSolicitud();
        obj.setId(per.getId());
        //Afiliado
        if (per.getGsAfiliadosId() != null) {
            GsAfiliado afiliado = new GsAfiliado();
            afiliado.setId(per.getGsAfiliadosId().getId());
            afiliado.setDocumentoTipo(per.getGsAfiliadosId().getDocumentoTipo());
            afiliado.setDocumentoNumero(per.getGsAfiliadosId().getDocumentoNumero());
            afiliado.setPrimerNombre(per.getGsAfiliadosId().getPrimerNombre());
            afiliado.setSegundoNombre(per.getGsAfiliadosId().getSegundoNombre());
            afiliado.setPrimerApellido(per.getGsAfiliadosId().getPrimerApellido());
            afiliado.setSegundoApellido(per.getGsAfiliadosId().getSegundoApellido());
            afiliado.setFechaNacimiento(per.getGsAfiliadosId().getFechaNacimiento());
            afiliado.setSexo(per.getGsAfiliadosId().getSexo());
            if (per.getGsAfiliadosId().getResidenciaUbicacionesId() != null) {
                afiliado.setResidenciaUbicacion(new Ubicacion(per.getGsAfiliadosId().getResidenciaUbicacionesId().getId()));
            }
            afiliado.setResidenciaUbicacionNombre(per.getGsAfiliadosId().getResidenciaUbicacionNombre());
            afiliado.setResidenciaDireccion(per.getGsAfiliadosId().getResidenciaDireccion());
            if (per.getGsAfiliadosId().getAtencionUbicacionesId() != null) {
                afiliado.setAtencionUbicacion(new Ubicacion(per.getGsAfiliadosId().getAtencionUbicacionesId().getId()));
            }
            afiliado.setAtencionUbicacionNombre(per.getGsAfiliadosId().getAtencionUbicacionNombre());
            obj.setGsAfiliado(afiliado);
        } else {
            obj.setGsAfiliado(new GsAfiliado());
        }
        //Usuario
        if (per.getUsuariosId() != null) {
            obj.setUsuario(
                    new Usuario(
                            per.getUsuariosId().getId(),
                            per.getUsuariosId().getUsuario(),
                            per.getUsuariosId().getNombre()
                    )
            );
        }
        //Zona
        if (per.getGsZonasId() != null) {
            obj.setGsZona(
                    new GsZona(
                            per.getGsZonasId().getId(),
                            per.getGsZonasId().getNombre(),
                            per.getGsZonasId().getDescripcion(),
                            new Ubicacion(per.getGsZonasId().getUbicacionesId().getId())
                    )
            );
        }
        obj.setTipo(per.getTipo());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        obj.setObservacion(per.getObservacion());
        obj.setEstado(per.getEstado());
        obj.setNotificacion(per.getNotificacion());
        obj.setContactoTelefono(per.getContactoTelefono());
        obj.setContactoCelular(per.getContactoCelular());
        obj.setContactoCorreoElectronico(per.getContactoCorreoElectronico());
        obj.setRespuestaReferencia(per.getRespuestaReferencia());
        obj.setTramiteInterno(per.getTramiteInterno());
        //Auditoría
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioAtiende(per.getUsuarioAtiende());
        obj.setFechaHoraAtiende(per.getFechaHoraAtiende());
        obj.setUsuarioFinaliza(per.getUsuarioFinaliza());
        obj.setFechaHoraFinaliza(per.getFechaHoraFinaliza());
        return obj;
    }

    public static GsSolicitudes castNegocioEntidad(GsSolicitud obj) {
        GsSolicitudes per = new GsSolicitudes();
        per.setId(obj.getId());
        if (obj.getGsAfiliado() != null) {
            per.setGsAfiliadosId(new GsAfiliados(obj.getGsAfiliado().getId()));
        }
        if (obj.getGsZona() != null && (obj.getGsZona().getId() != null
                && obj.getGsZona().getId() > 0)) {
            per.setGsZonasId(new GsZonas(obj.getGsZona().getId()));
        }
        if (obj.getUsuario() != null && (obj.getUsuario().getId() != null
                && obj.getUsuario().getId() > 0)) {
            per.setUsuariosId(new Usuarios(obj.getUsuario().getId()));
        }
        per.setTipo(obj.getTipo());
        per.setNombre(obj.getNombre());
        per.setDescripcion(obj.getDescripcion());
        per.setObservacion(obj.getObservacion());
        per.setEstado(obj.getEstado());
        per.setNotificacion(obj.getNotificacion());
        per.setContactoTelefono(obj.getContactoTelefono());
        per.setContactoCelular(obj.getContactoCelular());
        per.setContactoCorreoElectronico(obj.getContactoCorreoElectronico());
        per.setTramiteInterno(obj.getTramiteInterno());
        per.setRespuestaReferencia(obj.getRespuestaReferencia());
        //Auditoría
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setUsuarioAtiende(obj.getUsuarioAtiende());
        per.setFechaHoraAtiende(obj.getFechaHoraAtiende());
        per.setUsuarioFinaliza(obj.getUsuarioFinaliza());
        per.setFechaHoraFinaliza(obj.getFechaHoraFinaliza());
        return per;
    }

    @Override
    public GsAsignacionUsuario proximaAsignacion(int tipoSolicitud, int ubicacionId) throws Exception {
        GsAsignacionUsuario objRes = null;
        //Consulta Zona
        GsZonas zonas;
        try {
            String strQuery1 = "FROM GsZonas z "
                    + " WHERE z.ubicacionesId.id = :ubicacionesId";
            Query query1 = getEntityManager().createQuery(strQuery1);
            query1.setParameter("ubicacionesId", ubicacionId);
            zonas = (GsZonas) query1.getSingleResult();
        } catch (NoResultException e) {
            //Consultar solo la zona por defecto
            try {
                String strQuery2 = "FROM GsZonas z "
                        + " WHERE z.porDefecto = TRUE";
                Query query2 = getEntityManager().createQuery(strQuery2);
                zonas = (GsZonas) query2.getSingleResult();
            } catch (NoResultException ex) {
                zonas = null;
            } catch (Exception ex) {
                zonas = null;
            }
        } catch (Exception e) {
            //Consultar solo la zona por defecto
            try {
                String strQuery2 = "FROM GsZonas z "
                        + " WHERE z.porDefecto = TRUE";
                Query query2 = getEntityManager().createQuery(strQuery2);
                zonas = (GsZonas) query2.getSingleResult();
            } catch (NoResultException ex) {
                zonas = null;
            } catch (Exception ex) {
                zonas = null;
            }
        }
        //Consultar Lista de Usuarios
        if (zonas != null) {
            List<GsZonaUsuarios> listaUsuarios;
            try {
                String strQuery3 = "FROM GsZonaUsuarios AS zu "
                        + " WHERE zu.activo = TRUE"
                        + " AND zu.usuariosId.activo = TRUE"
                        + " AND zu.gsZonasId.id = :zonasId";
                if (tipoSolicitud == GsSolicitud.TIPO_SOLICITUD_AFILIACION) {
                    strQuery3 += " AND zu.gestion01 = 1";
                } else if (tipoSolicitud == GsSolicitud.TIPO_SOLICITUD_AUTORIZACION) {
                    strQuery3 += " AND zu.gestion10 = 1";
                }
                strQuery3 += " ORDER BY zu.usuariosId.id";
                listaUsuarios = getEntityManager().createQuery(strQuery3)
                        .setParameter("zonasId", zonas.getId())
                        .getResultList();
            } catch (NoResultException e) {
                listaUsuarios = new ArrayList();
            } catch (Exception e) {
                listaUsuarios = new ArrayList();
            }
            //Consulta Asignación Usuario
            String strQuery4 = "FROM GsAsignacionUsuarios"
                    + " WHERE tipoSolicitud = :tipoSolicitud"
                    //                    + " AND ubicacionesId = :ubicacionesId"
                    + " AND zonasId = :zonasId";
            GsAsignacionUsuarios perUsu;
            try {
                Query query4 = getEntityManager().createQuery(strQuery4);
                query4.setParameter("tipoSolicitud", tipoSolicitud);
//                query4.setParameter("ubicacionesId", ubicacionId);
                query4.setParameter("zonasId", zonas.getId());
                perUsu = (GsAsignacionUsuarios) query4.getSingleResult();
            } catch (NoResultException e) {
                perUsu = null;
            } catch (Exception e) {
                perUsu = null;
            }
            if (!listaUsuarios.isEmpty()) {
                if (perUsu == null) {
                    perUsu = new GsAsignacionUsuarios();
                    perUsu.setTipoSolicitud(tipoSolicitud);
                    perUsu.setUbicacionesId(ubicacionId);
                    GsZonaUsuarios usu = listaUsuarios.get(0);
                    perUsu.setZonasId(usu.getGsZonasId().getId());
                    perUsu.setUsuarioId(usu.getUsuariosId().getId());
                } else {
                    if (listaUsuarios.size() == 1) {
                        GsZonaUsuarios usu = listaUsuarios.get(0);
                        perUsu.setZonasId(usu.getGsZonasId().getId());
                        perUsu.setUsuarioId(usu.getUsuariosId().getId());
                    } else {
                        for (int i = 0; i < listaUsuarios.size(); i++) {
                            GsZonaUsuarios usu = listaUsuarios.get(i);
                            if (usu.getUsuariosId().getId() == perUsu.getUsuarioId()) {
                                if (i == listaUsuarios.size() - 1) {//El último
                                    usu = listaUsuarios.get(0);
                                } else {
                                    usu = listaUsuarios.get(i + 1);
                                }
                                perUsu.setZonasId(usu.getGsZonasId().getId());
                                perUsu.setUsuarioId(usu.getUsuariosId().getId());
                                break;
                            }
                        }
                    }
                }
                objRes = new GsAsignacionUsuario();
                objRes.setId(perUsu.getId());
                objRes.setTipoSolicitud(perUsu.getTipoSolicitud());
                objRes.setUbicacionesId(perUsu.getUbicacionesId());
                objRes.setZonasId(perUsu.getZonasId());
                objRes.setUsuarioId(perUsu.getUsuarioId());
                getEntityManager().merge(perUsu).getId();
            }
        }
        return objRes;
    }

}
