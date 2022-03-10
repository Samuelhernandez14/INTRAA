/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.administracion;

import com.saviasaludeps.intrasavia.dominio.administracion.Empresa;
import com.saviasaludeps.intrasavia.dominio.administracion.Perfil;
import com.saviasaludeps.intrasavia.dominio.administracion.Rol;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.administracion.UsuarioRol;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.ejb.entidades.Areas;
import com.saviasaludeps.intrasavia.negocio.administracion.UsuarioRemoto;
import com.saviasaludeps.intrasavia.ejb.entidades.Empresas;
import com.saviasaludeps.intrasavia.ejb.entidades.Perfiles;
import com.saviasaludeps.intrasavia.ejb.entidades.Personas;
import com.saviasaludeps.intrasavia.ejb.entidades.Roles;
import com.saviasaludeps.intrasavia.ejb.entidades.RolesUsuario;
import com.saviasaludeps.intrasavia.ejb.entidades.Usuarios;
import com.saviasaludeps.intrasavia.ejb.mensajes.Correo;
//import com.saviasaludeps.intrasavia.ejb.servicios.registro.PersonaServicio;
import com.saviasaludeps.intrasavia.ejb.utilidades.Encrypt;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(UsuarioRemoto.class)
public class UsuarioServicio extends GenericoServicio implements UsuarioRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(u) FROM Usuarios u "
                    + "WHERE u.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "usuario":
                            strQuery += "AND u.usuario LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "correoElectronico":
                            strQuery += "AND u.correoElectronico LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "nombre":
                            strQuery += "AND u.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "activo":
                            strQuery += "AND u.activo = " + (String) e.getValue() + " ";
                            break;
                        case "perfil.id":
                            strQuery += "AND u.perfilesId.id = " + (String) e.getValue() + " ";
                            break;
                        case "rol.id":
                            strQuery += "AND u.rolesId.id = " + (String) e.getValue() + " ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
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
    public List<Usuario> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Usuario> listResult = new ArrayList();
        try {
            String strQuery = "FROM Usuarios u "
                    + "WHERE u.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "usuario":
                            strQuery += "AND u.usuario LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "correoElectronico":
                            strQuery += "AND u.correoElectronico LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "nombre":
                            strQuery += "AND u.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "activo":
                            strQuery += "AND u.activo = " + (String) e.getValue() + " ";
                            break;
                        case "perfil.id":
                            strQuery += "AND u.perfilesId.id = " + (String) e.getValue() + " ";
                            break;
                        case "rol.id":
                            strQuery += "AND u.rolesId.id = " + (String) e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "u." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "u.usuario ASC";
            }
            List<Usuarios> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (Usuarios per : list) {
                listResult.add(castEntidadNegocioCorto(per));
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
    public Usuario consultar(int id) throws Exception {
        Usuario objRes = null;
        try {
            objRes = castEntidadNegocio((Usuarios) getEntityManager().find(Usuarios.class, id));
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
    public int insertar(Usuario obj) throws Exception {
        int id = 0;
        try {
            Usuarios per = castNegocioEntidad(obj);
            id = (int) getEntityManager().merge(per).getId();
            per.setId(id);
            obj.setId(id);
            //Actualizar roles
            if (obj.getListaRoles() != null) {
                List<RolesUsuario> listaIngreso = new ArrayList();
                for (UsuarioRol rol : obj.getListaRoles()) {
                    RolesUsuario rolEntity = new RolesUsuario();
                    rolEntity.setUsuariosId(new Usuarios(per.getId()));
                    rolEntity.setRolesId(new Roles(rol.getRol().getId()));
                    rolEntity.setUsuarioCrea(per.getUsuarioCrea());
                    rolEntity.setTerminalCrea(per.getTerminalCrea());
                    rolEntity.setFechaHoraCrea(per.getFechaHoraCrea());
                    listaIngreso.add(rolEntity);
                }
                actualizarRoles(per, listaIngreso);
            }
        } catch (NoResultException e) {
            id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e, "El nombre de usuario ya existe.");
        } finally {
            cerrarEntityManager();
        }
        return id;
    }

    @Override
    public void actualizar(Usuario obj) throws Exception {
        try {
            String hql = "UPDATE Usuarios SET"
                    + " perfilesId.id = :perfiles,"
                    + " rolesId.id = :roles,"
                    + " usuario = :usuario,"
                    + " nombre = :nombre,"
                    + " correoElectronico = :correo_electronico,"
                    + " telefono = :telefono,"
                    + " celular = :celular,"
                    + " activo = :activo"
                    + " WHERE id = :id";
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("perfiles", obj.getPerfil().getId());
            query.setParameter("roles", obj.getRol().getId());
            query.setParameter("usuario", obj.getUsuario());
            query.setParameter("nombre", obj.getNombre());
            query.setParameter("correo_electronico", obj.getCorreoElectronico());
            query.setParameter("telefono", obj.getTelefono());
            query.setParameter("celular", obj.getCelular());
            query.setParameter("activo", obj.isActivo());
            query.setParameter("id", obj.getId());
            query.executeUpdate();
            //Actualizar roles
            List<RolesUsuario> listaIngreso = new ArrayList();
            for (UsuarioRol rol : obj.getListaRoles()) {
                RolesUsuario rolEntity = new RolesUsuario();
                rolEntity.setUsuariosId(new Usuarios(obj.getId()));
                rolEntity.setRolesId(new Roles(rol.getRol().getId()));
                rolEntity.setUsuarioCrea(obj.getUsuarioModifica());
                rolEntity.setTerminalCrea(obj.getTerminalModifica());
                rolEntity.setFechaHoraCrea(obj.getFechaHoraModifica());
                listaIngreso.add(rolEntity);
            }
            actualizarRoles(new Usuarios(obj.getId()), listaIngreso);
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    private void actualizarRoles(Usuarios usu, List<RolesUsuario> listaIngreso) {
        String strQuery = "FROM RolesUsuario ru "
                + "WHERE ru.usuariosId.id = " + usu.getId();
        Query query = getEntityManager().createQuery(strQuery);
        List<RolesUsuario> listaExiste = query.getResultList();
        //BORRAR
        for (RolesUsuario existe : listaExiste) {
            boolean borrar = true;
            for (RolesUsuario ingreso : listaIngreso) {
                if (existe.getRolesId().getId().intValue() == ingreso.getRolesId().getId().intValue()) {
                    borrar = false;
                    break;
                }
            }
            if (borrar) {
                getEntityManager().remove(existe);
            }
        }
        query = getEntityManager().createQuery(strQuery);
        listaExiste = query.getResultList();
        //INSERTAR
        for (RolesUsuario ingreso : listaIngreso) {
            boolean crear = true;
            for (RolesUsuario existe : listaExiste) {
                if (existe.getRolesId().getId().intValue() == ingreso.getRolesId().getId().intValue()) {
                    crear = false;
                    break;
                }
            }
            if (crear) {
                getEntityManager().merge(ingreso);
            }
        }
    }

    @Override
    public void registroConexion(Usuario obj) throws Exception {
        try {
            String hql = "UPDATE Usuarios SET"
                    + " fechaUltimoIngreso = :fechaUltimoIngreso"
                    + " WHERE id = :id";
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("fechaUltimoIngreso", new Date());
            query.setParameter("id", obj.getId());
            query.executeUpdate();
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public Usuario eliminar(int id) throws Exception {
        Usuario obj = null;
        try {
            Usuarios ent = getEntityManager().find(Usuarios.class, id);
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
    public Usuario validarUsuario(Usuario per) throws Exception {
        Usuario objRes = null;
        try {
            String hql = "FROM Usuarios"
                    + " WHERE id = :id"
                    + " AND contrasena = :contrasena";
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("id", per.getId());
            query.setParameter("contrasena", Encrypt.sha512(per.getContrasena()));
            objRes = castEntidadNegocio((Usuarios) query.getSingleResult());
        } catch (NoResultException e) {
            objRes = null;
        } catch (Exception e) {
            Exception(ELIMINAR, e);
        } finally {
            cerrarEntityManager();
        }
        return objRes;
    }

    @Override
    public void cambioContrasena(Usuario obj) throws Exception {
        try {
            String hql = "UPDATE Usuarios SET"
                    + " contrasena = :contrasena"
                    + " WHERE id = :id";
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("id", obj.getId());
            query.setParameter("contrasena", Encrypt.sha512(obj.getContrasena()));
            query.executeUpdate();
        } catch (Exception e) {
            Exception("Cambio Contraseña", e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public List<Usuario> consultarPorPerfil(int empresaId, int idPerfil) throws Exception {
        List<Usuario> listResult = new ArrayList();
        String strQuery = "FROM Usuarios u "
                + " WHERE u.empresasId.id = :empresa_id"
                + " AND u.perfilesId.id = :perfil_id"
                + " AND u.activo = 1"
                + " ORDER BY nombre, usuario";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("empresa_id", empresaId);
            query.setParameter("perfil_id", idPerfil);
            List<Usuarios> list = query.getResultList();
            for (Usuarios obj : list) {
                listResult.add(castEntidadNegocio(obj));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception("Consulta de registros", e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    @Override
    public HashMap<Integer, Usuario> consultarHashPorPerfil(int empresaId, int idPerfil) throws Exception {
        HashMap<Integer, Usuario> hashUsuarios = new HashMap();
        String strQuery = "FROM Usuarios u "
                + " WHERE u.empresasId.id = :empresa_id"
                + " AND u.perfilesId.id = :perfil_id"
                + " AND u.activo = 1"
                + " ORDER BY nombre, usuario";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("empresa_id", empresaId);
            query.setParameter("perfil_id", idPerfil);
            List<Usuarios> list = query.getResultList();
            for (Usuarios obj : list) {
                Usuario usu = UsuarioServicio.castEntidadNegocio(obj);
                hashUsuarios.put(usu.getId(), usu);
            }
        } catch (NoResultException e) {
            hashUsuarios = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return hashUsuarios;
    }

    @Override
    public void restaurarContrasena(Usuario obj) throws Exception {
        try {
            String hql = "UPDATE Usuarios SET"
                    + " contrasena = :contrasena"
                    + " WHERE id = :id";
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("id", obj.getId());
            query.setParameter("contrasena", Encrypt.sha512(obj.getContrasena()));
            query.executeUpdate();
            new Thread(new Correo(obj.getCorreoElectronico(), obj.getEncabezado(), obj.getMensaje())).start();
//            new Correo().envio(obj.getCorreoElectronico(), obj.getEncabezado(), obj.getMensaje());
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception("Cambio Contraseña", e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public List<Usuario> consultarPorEmpresa(int empresaId) throws Exception {
        List<Usuario> listResult = new ArrayList();
        String strQuery = "FROM Usuarios"
                + " WHERE empresasId.id = :empresa_id"
                + " ORDER BY nombre, usuario";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("empresa_id", empresaId);
            List<Usuarios> list = query.getResultList();
            for (Usuarios obj : list) {
                listResult.add(castEntidadNegocio(obj));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception("Consulta de registros", e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    @Override
    public List<Usuario> consultarPorEmpresaSimplificado(int empresaId) throws Exception {
        List<Usuario> listResult = new ArrayList();
        String strQuery = "FROM Usuarios"
                + " WHERE empresasId.id = :empresa_id"
                + " ORDER BY nombre, usuario";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("empresa_id", empresaId);
            List<Usuarios> list = query.getResultList();
            for (Usuarios obj : list) {
                listResult.add(CastEntidadNegocionSimple(obj));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception("Consulta de registros", e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    @Override
    public Usuario consultarPorUsuario(String usuario) throws Exception {
        Usuario obj = null;
        String strQuery = "FROM Usuarios"
                + " WHERE usuario = :usuario";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("usuario", usuario);
            obj = castEntidadNegocio((Usuarios) query.getSingleResult());
        } catch (NoResultException e) {
            obj = null;
        } catch (Exception e) {
            obj = null;
        } finally {
            cerrarEntityManager();
        }
        return obj;
    }

    @Override
    public HashMap<Integer, Usuario> consultarHashTodos(int empresaId) throws Exception {
        HashMap<Integer, Usuario> hashUsuarios = new HashMap();
        String strQuery = "FROM Usuarios u"
                + " LEFT JOIN u.perfilesId p"
                + " WHERE u.empresasId.id = :empresa_id";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("empresa_id", empresaId);
            List<Object> list = query.getResultList();
            for (Object obj : list) {
                Usuario usu = UsuarioServicio.castEntidadNegocio((Usuarios) ((Object[]) obj)[0]);
                usu.setPerfil(PerfilServicio.castEntidadNegocio((Perfiles) ((Object[]) obj)[1]));
                hashUsuarios.put(usu.getId(), usu);
            }
        } catch (NoResultException e) {
            hashUsuarios = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return hashUsuarios;
    }
    
    @Override
    public List<Usuario> consultarSegmentado(int empresaId, int tipo, int tamano, String cadena) throws Exception {
        List<Usuario> listResult = new ArrayList();
        if (cadena != null && cadena.length() > tamano) {
            String strQuery = "FROM Usuarios u"
                    + " WHERE u.empresasId.id = :empresa_id";
            switch (tipo) {
                case 0:
                    strQuery += " AND u.usuario LIKE '%" + cadena + "%' "
                            + " ORDER BY u.usuario, u.nombre";
                    break;
                case 1:
                    strQuery += " AND u.nombre LIKE '%" + cadena + "%' "
                            + " ORDER BY u.nombre, u.usuario";
                    break;
                case 2:
                    strQuery += " AND (u.usuario LIKE '%" + cadena + "%' OR u.nombre LIKE '%" + cadena + "%')"
                            + " ORDER BY u.usuario, u.nombre";
                    break;
                default:
                    break;
            }
            try {
                Query query = getEntityManager().createQuery(strQuery);
                query.setParameter("empresa_id", empresaId);
                List<Usuarios> list = query.getResultList();
                for (Usuarios obj : list) {
                    listResult.add(castEntidadNegocio(obj));
                }
            } catch (NoResultException e) {
                listResult = new ArrayList();
            } catch (Exception e) {
                Exception("Consulta de registros", e);
            } finally {
                cerrarEntityManager();
            }
        }
        return listResult;
    }
    
    @Override
    public HashMap<Integer, Usuario> consultarHashTodosSimplificado(int empresaId) throws Exception {
        HashMap<Integer, Usuario> hashUsuarios = new HashMap();
        String strQuery = "FROM Usuarios u"
                + " LEFT JOIN u.perfilesId p"
                + " WHERE u.empresasId.id = :empresa_id";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("empresa_id", empresaId);
            List<Object> list = query.getResultList();
            for (Object obj : list) {
                Usuario usu = UsuarioServicio.CastEntidadNegocionSimple((Usuarios) ((Object[]) obj)[0]);
                hashUsuarios.put(usu.getId(), usu);
            }
        } catch (NoResultException e) {
            hashUsuarios = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return hashUsuarios;
    }

    public static Usuario castEntidadNegocioCorto(Usuarios per) {
        Usuario obj = new Usuario();
        obj.setEmpresa(new Empresa(per.getEmpresasId().getId()));
        obj.setId(per.getId());
        obj.setUsuario(per.getUsuario());
        obj.setNombre(per.getNombre());
        obj.setCorreoElectronico(per.getCorreoElectronico());
        obj.setTelefono(per.getTelefono());
        obj.setCelular(per.getCelular());
        obj.setActivo(per.getActivo());
        obj.setFechaInicio(per.getFechaInicio());
        obj.setFechaFin(per.getFechaFin());
        obj.setFechaUltimoIngreso(per.getFechaUltimoIngreso());
        //PERFIL
        if (per.getPerfilesId() != null) {
            obj.setPerfil(
                    new Perfil(
                            per.getPerfilesId().getId(),
                            per.getPerfilesId().getNombre(),
                            per.getPerfilesId().getDescripcion(),
                            per.getPerfilesId().getActivo()
                    )
            );
        } else {
            obj.setPerfil(new Perfil(0));
        }
        //ROL
        if (per.getRolesId() != null) {
            obj.setRol(
                    new Rol(
                            per.getRolesId().getId(),
                            per.getRolesId().getNombre(),
                            per.getRolesId().getDescripcion(),
                            per.getRolesId().getActivo()
                    )
            );
        } else {
            obj.setRol(new Rol(0));
        }
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static Usuario CastEntidadNegocionSimple(Usuarios per) {
        Usuario obj = new Usuario();
        obj.setEmpresa(new Empresa(per.getEmpresasId().getId()));
        obj.setId(per.getId());
        obj.setUsuario(per.getUsuario());
        obj.setNombre(per.getNombre());
        obj.setCorreoElectronico(per.getCorreoElectronico());
        obj.setTelefono(per.getTelefono());
        obj.setCelular(per.getCelular());
        obj.setActivo(per.getActivo());
        obj.setFechaInicio(per.getFechaInicio());
        obj.setFechaFin(per.getFechaFin());
        obj.setFechaUltimoIngreso(per.getFechaUltimoIngreso());
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static Usuario castEntidadNegocio(Usuarios per) {
        Usuario obj = new Usuario();
        obj.setEmpresa(new Empresa(per.getEmpresasId().getId()));
        obj.setId(per.getId());
        obj.setUsuario(per.getUsuario());
        obj.setNombre(per.getNombre());
        obj.setCorreoElectronico(per.getCorreoElectronico());
        obj.setTelefono(per.getTelefono());
        obj.setCelular(per.getCelular());
        obj.setActivo(per.getActivo());
        obj.setFechaInicio(per.getFechaInicio());
        obj.setFechaFin(per.getFechaFin());
        obj.setFechaUltimoIngreso(per.getFechaUltimoIngreso());
        //PERFIL
        if (per.getPerfilesId() != null) {
            obj.setPerfil(
                    new Perfil(
                            per.getPerfilesId().getId(),
                            per.getPerfilesId().getNombre(),
                            per.getPerfilesId().getDescripcion(),
                            per.getPerfilesId().getActivo()
                    )
            );
        } else {
            obj.setPerfil(new Perfil(0));
        }
        //ROL
        if (per.getRolesId() != null) {
            obj.setRol(
                    new Rol(
                            per.getRolesId().getId(),
                            per.getRolesId().getNombre(),
                            per.getRolesId().getDescripcion(),
                            per.getRolesId().getActivo()
                    )
            );
        } else {
            obj.setRol(new Rol(0));
        }
        //ROLES
        obj.setListaRoles(new ArrayList());
        for (RolesUsuario rolUsuario : per.getRolesUsuarioList()) {
            UsuarioRol rolObj = new UsuarioRol();
            rolObj.setRol(new Rol(
                    rolUsuario.getRolesId().getId(),
                    rolUsuario.getRolesId().getNombre(),
                    rolUsuario.getRolesId().getDescripcion(),
                    rolUsuario.getRolesId().getActivo()
            ));
            rolObj.setUsuario(new Usuario(rolUsuario.getUsuariosId().getId()));
            rolObj.setUsuarioCrea(rolUsuario.getUsuarioCrea());
            rolObj.setTerminalCrea(rolUsuario.getTerminalCrea());
            rolObj.setFechaHoraCrea(rolUsuario.getFechaHoraCrea());
            obj.getListaRoles().add(rolObj);
        }
        //PERSONA
        if (!per.getPersonasList().isEmpty()) {
            Personas personas = per.getPersonasList().get(0);
            obj.setPersona(
                    new Persona(
                            personas.getId(),
                            personas.getMaeTipoDocumento(),
                            personas.getDocumento(),
                            personas.getNombreCompleto()
                    )
            );
            //Area a la que pertenece la persona
            if (personas.getAreasId() != null) {
                obj.getPersona().setArea(
                        new Area(
                                personas.getAreasId().getId(),
                                personas.getAreasId().getNombre(),
                                personas.getAreasId().getDescripcion()
                        )
                );
            }
            for (Areas areas : personas.getAreasId().getAreasList()) {
                if (areas.getPersonasId() != null && areas.getPersonasId().getAreasId() != null && Objects.equals(areas.getPersonasId().getId(), personas.getId())) {
                    obj.getPersona().setAreaCargo(
                            new Area(
                                    areas.getId(),
                                    areas.getNombre(),
                                    areas.getDescripcion()
                            )
                    );
                    break;
                }
            }
            //Accesos a modulos
            obj.getPersona().setModContratos(personas.getModContratos());
            obj.getPersona().setModProyectos(personas.getModProyectos());
            obj.getPersona().setModSistemas(personas.getModSistemas());
            obj.getPersona().setModSolicitudesDllo(personas.getModSolicitudesDesarrollo());
//            Persona persona = PersonaServicio.castEntidadNegocio(per.getPersonasList().get(0));
//            obj.setPersona(persona);
        }
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static Usuarios castNegocioEntidad(Usuario obj) {
        Usuarios per = new Usuarios();
        per.setEmpresasId(new Empresas(obj.getEmpresa().getId()));
        per.setId(obj.getId());
        per.setUsuario(obj.getUsuario());
        per.setNombre(obj.getNombre());
        per.setCorreoElectronico(obj.getCorreoElectronico());
        per.setTelefono(obj.getTelefono());
        per.setCelular(obj.getCelular());
        per.setActivo(obj.isActivo());
        per.setFechaInicio(obj.getFechaInicio());
        per.setFechaFin(obj.getFechaFin());
//        per.setPerfilesId(PerfilServicio.castNegocioEntidad(obj.getPerfil()));
        if (obj.getPerfil() != null && obj.getPerfil().getId() != null) {
            per.setPerfilesId(new Perfiles(obj.getPerfil().getId()));
        }
        if (obj.getRol() != null && obj.getRol().getId() != null) {
            per.setRolesId(new Roles(obj.getRol().getId()));
        }
        per.setContrasena(Encrypt.sha512(obj.getContrasena()));
        per.setFechaUltimoIngreso(obj.getFechaUltimoIngreso());
        //Auditoria
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        return per;
    }

}
