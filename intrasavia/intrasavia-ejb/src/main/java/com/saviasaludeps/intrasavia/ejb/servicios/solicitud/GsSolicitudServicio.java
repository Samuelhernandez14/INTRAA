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
import java.util.List;
import java.util.Map;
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
@Remote(GsSolicitudRemoto.class)
@Local(GsSolicitudLocal.class)
public class GsSolicitudServicio extends GenericoServicio implements GsSolicitudLocal, GsSolicitudRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(c) FROM GsSolicitudes c "
                    + " WHERE 1 = 1  ";
            boolean consultaConFechas = false;
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                strQuery += " AND c.fechaHoraCrea BETWEEN :fh_inicio AND :fh_fin ";
                consultaConFechas = true;
            }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {

                        case "id":
                            strQuery += "AND c.id LIKE '%" + e.getValue() + "%' ";
                            break;
                    }
                }
            }
            if (paramConsulta.getParametroConsulta3() != null && paramConsulta.getFiltros().isEmpty()) {
                strQuery += "AND c.responsableUsuariosId.id = " + (int) paramConsulta.getParametroConsulta3() + " ";
            }
            if (consultaConFechas) {
//                Calendar calIni = GenericoServicio.addHourToParam1(paramConsulta.getParametroConsulta1());
//                Calendar calFin = GenericoServicio.addHourToParam2(paramConsulta.getParametroConsulta2());
                cant = (int) (long) getEntityManager().createQuery(strQuery)
                        //                        .setParameter("fh_inicio", (calIni), TemporalType.TIMESTAMP)
                        //                        .setParameter("fh_fin", (calFin), TemporalType.TIMESTAMP)
                        .getSingleResult();
            } else {
                cant = (int) (long) getEntityManager().createQuery(strQuery)
                        .getSingleResult();
            }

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
            String strQuery = "FROM GsSolicitudes c "
                    + " WHERE 1 = 1 ";
            boolean consultaConFechas = false;
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                strQuery += " AND c.fechaHoraCrea BETWEEN :fh_inicio AND :fh_fin ";
                consultaConFechas = true;
            }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND c.id LIKE '%" + e.getValue() + "%' ";
                            break;
                    }
                }
            }
            if (paramConsulta.getParametroConsulta3() != null && paramConsulta.getFiltros().isEmpty()) {
                strQuery += "AND c.responsableUsuariosId.id = " + (int) paramConsulta.getParametroConsulta3() + " ";
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "c." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "c.fechaHoraCrea DESC";
            }
            List<GsSolicitudes> list;
            if (consultaConFechas) {
//                Calendar calIni = GenericoServicio.addHourToParam1(paramConsulta.getParametroConsulta1());
//                Calendar calFin = GenericoServicio.addHourToParam2(paramConsulta.getParametroConsulta2());
                list = getEntityManager().createQuery(strQuery)
                        .setFirstResult(paramConsulta.getPrimerRegistro())
                        .setMaxResults(paramConsulta.getRegistrosPagina())
                        //                        .setParameter("fh_inicio", (calIni), TemporalType.TIMESTAMP)
                        //                        .setParameter("fh_fin", (calFin), TemporalType.TIMESTAMP)
                        .getResultList();
            } else {
                list = getEntityManager().createQuery(strQuery)
                        .setFirstResult(paramConsulta.getPrimerRegistro())
                        .setMaxResults(paramConsulta.getRegistrosPagina())
                        .getResultList();
            }
            for (GsSolicitudes casoNegocion : list) {
                listResult.add(castEntidadNegocioLista(casoNegocion));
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
    public List<GsSolicitud> consultarPorFiltros(ParamConsulta paramConsulta) throws Exception {
        List<GsSolicitud> listResult = new ArrayList();
        try {
            String strQuery = "FROM GsSolicitudes c "
                    + " WHERE 1 = 1 ";

            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "tipoDocumento":
                            strQuery += " AND c.personasId.maeTipoDocumento= " + e.getValue() + " ";
                            break;
                        case "documento":
                            strQuery += " AND c.personasId.documento = " + e.getValue() + " ";
                            break;
                        case "idGsSolicitud":
                            strQuery += " AND c.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }

            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "c." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "c.fechaHoraCrea DESC";
            }
            List<GsSolicitudes> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();

            for (GsSolicitudes casoNegocion : list) {
                listResult.add(castEntidadNegocio(casoNegocion));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    @Override
    public int insertar(GsSolicitud caso) throws Exception {
        int id = 0;
        try {
            id = (int) getEntityManager().merge(castNegocioEntidad(caso)).getId();
            caso.setId(id);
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
            int id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(id);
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
            GsSolicitudes ent = getEntityManager().find(GsSolicitudes.class, id);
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
    public GsSolicitud consultar(int id) throws Exception {
        GsSolicitud objRes = null;
        try {
            GsSolicitudes casoNegocio = (GsSolicitudes) getEntityManager().find(GsSolicitudes.class, id);
            objRes = castEntidadNegocio(casoNegocio);
        } catch (NoResultException e) {
            objRes = null;
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return objRes;
    }

    public static GsSolicitud castEntidadNegocioLista(GsSolicitudes per) {
        GsSolicitud obj = new GsSolicitud();
        obj.setId(per.getId());
        //Afiliado
        if (per.getGsAfiliadosId() != null) {
            obj.setGsAfiliado(
                    new GsAfiliado(
                            per.getGsAfiliadosId().getId(),
                            per.getGsAfiliadosId().getDocumentoTipo(),
                            per.getGsAfiliadosId().getDocumentoNumero(),
                            per.getGsAfiliadosId().getPrimerNombre(),
                            per.getGsAfiliadosId().getSegundoNombre(),
                            per.getGsAfiliadosId().getPrimerApellido(),
                            per.getGsAfiliadosId().getSegundoApellido()
                    )
            );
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
            obj.setGsAfiliado(
                    new GsAfiliado(
                            per.getGsAfiliadosId().getId(),
                            per.getGsAfiliadosId().getDocumentoTipo(),
                            per.getGsAfiliadosId().getDocumentoNumero(),
                            per.getGsAfiliadosId().getPrimerNombre(),
                            per.getGsAfiliadosId().getSegundoNombre(),
                            per.getGsAfiliadosId().getPrimerApellido(),
                            per.getGsAfiliadosId().getSegundoApellido()
                    )
            );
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

//    public static Sedes castNegocioEntidad(Sede sedeEntidad) {
//        if (sedeEntidad != null) {
//            Empresa empresa = sedeEntidad.getEmpresa() == null ? new Empresa() : sedeEntidad.getEmpresa();
//            sedeEntidad.setEmpresa(empresa);
//        }
//        return (sedeEntidad != null) ? SedeServicio.castNegocioEntidad(sedeEntidad) : new Sedes();
//    }
//    public static Usuario castEntidadNegocio(Usuarios usuarioNegocio) {
//        return (usuarioNegocio != null) ? UsuarioServicio.castEntidadNegocio(usuarioNegocio) : new Usuario();
//    }
//    public static Usuarios castNegocioEntidad(Usuario usuarioEntidad) {
//        if (usuarioEntidad != null) {
//            Empresa emp = usuarioEntidad.getEmpresa() != null ? usuarioEntidad.getEmpresa() : new Empresa();
//            usuarioEntidad.setEmpresa(emp);
//        }
//        return (usuarioEntidad != null) ? UsuarioServicio.castNegocioEntidad(usuarioEntidad) : new Usuarios();
//    }
//    public static Ubicacion castEntidadNegocio(Ubicaciones ubicacionNegiocio) {
//        return (ubicacionNegiocio != null) ? UbicacionServicio.castEntidadNegocio(ubicacionNegiocio) : new Ubicacion();
//    }
//    public static Ubicaciones castNegocioEntidad(Ubicacion ubicacionEntidad) {
//        return (ubicacionEntidad != null) ? UbicacionServicio.castNegocioEntidad(ubicacionEntidad) : new Ubicaciones();
//    }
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
        GsZonas zonas = null;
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
            zonas = null;
        }
        //Consultar Lista de Usuarios
        if (zonas != null) {
            List<GsZonaUsuarios> listaUsuarios = new ArrayList();
            try {
                String strQuery3 = "FROM GsZonaUsuarios AS zu "
                        + " INNER JOIN zu.gsZonasId z "
                        + " WHERE z.ubicacionesId.id = :ubicacionesId";
                listaUsuarios = getEntityManager().createQuery(strQuery3)
                        .setParameter("ubicacionesId", zonas.getUbicacionesId().getId())
                        .getResultList();
            } catch (NoResultException e) {
                listaUsuarios = new ArrayList();
            } catch (Exception e) {
                listaUsuarios = new ArrayList();
            }
            //Consulta Asignación Usuario
            String strQuery = "FROM GsAsignacionUsuarios"
                    + " WHERE tipoSolicitud = :tipoSolicitud"
                    + " AND ubicacionesId = :ubicacionesId";
            try {
                Query query = getEntityManager().createQuery(strQuery);
                query.setParameter("tipoSolicitud", tipoSolicitud);
                query.setParameter("ubicacionesId", ubicacionId);
                GsAsignacionUsuarios per = (GsAsignacionUsuarios) query.getSingleResult();
                if (listaUsuarios.isEmpty()) {
                    
                    for (int i = 0; i < listaUsuarios.size(); i++) {
                        GsZonaUsuarios usu = listaUsuarios.get(i);
                        if (usu.getUsuariosId().getId() == per.getUbicacionesId()) {
                            if (i == listaUsuarios.size() - 1) {//El último
                                usu = listaUsuarios.get(0);
                            } else {
                                usu = listaUsuarios.get(i + 1);
                            }
                            per.setZonasId(usu.getGsZonasId().getId());
                            per.setUsuarioId(usu.getUsuariosId().getId());
                            break;
                        }
                    }
                    objRes = new GsAsignacionUsuario();
                    objRes.setId(per.getId());
                    objRes.setTipoSolicitud(per.getTipoSolicitud());
                    objRes.setUbicacionesId(per.getUbicacionesId());
                    objRes.setZonasId(per.getZonasId());
                    objRes.setUsuarioId(per.getUsuarioId());
                    getEntityManager().merge(per).getId();
                }
            } catch (NoResultException e) {
                objRes = null;
            } catch (Exception e) {
                objRes = null;
            } finally {
                cerrarEntityManager();
            }
        }
        return objRes;
    }

}
