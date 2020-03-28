/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.administracion;

import com.saviasaludeps.intrasavia.dominio.administracion.Perfil;
import com.saviasaludeps.intrasavia.dominio.administracion.Rol;
import com.saviasaludeps.intrasavia.dominio.administracion.RolPerfil;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.Perfiles;
import com.saviasaludeps.intrasavia.negocio.administracion.RolRemoto;
import com.saviasaludeps.intrasavia.ejb.entidades.Roles;
import com.saviasaludeps.intrasavia.ejb.entidades.RolesPerfiles;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(RolRemoto.class)
public class RolServicio extends GenericoServicio implements RolRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(r) FROM Roles r "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "usuario":
                            strQuery += "AND r.usuario LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "correoElectronico":
                            strQuery += "AND r.correoElectronico LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "nombre":
                            strQuery += "AND r.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "activo":
                            strQuery += "AND r.activo = " + (String) e.getValue() + " ";
                            break;
                        case "perfil.id":
                            strQuery += "AND p.id = " + (String) e.getValue() + " ";
                            break;                 
                        case "descripcion":
                            strQuery += "AND r.descripcion LIKE '%" + (String) e.getValue() + "%' ";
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
    public List<Rol> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Rol> listResult = new ArrayList();
        try {
            String strQuery = "FROM Roles r "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "usuario":
                            strQuery += "AND r.usuario LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "correoElectronico":
                            strQuery += "AND r.correoElectronico LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "nombre":
                            strQuery += "AND r.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "activo":
                            strQuery += "AND r.activo = " + (String) e.getValue() + " ";
                            break;
                        case "perfil.id":
                            strQuery += "AND p.id = " + (String) e.getValue() + " ";
                            break;
                        case "descripcion":
                            strQuery += "AND r.descripcion LIKE  '%" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "r." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {

                strQuery += "r.id ASC ";
            }
            List<Roles> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (Roles obj : list) {
                Rol rol = castEntidadNegocio(obj);
                listResult.add(rol);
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
    public Rol consultar(int id) throws Exception {
        Rol objRes = null;
        try {
            objRes = castEntidadNegocio((Roles) getEntityManager().find(Roles.class, id));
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
    public int insertar(Rol rol) throws Exception {
        int id = 0;
        try {
            Roles roles = castNegocioEntidad(rol);
            id = (int) getEntityManager().merge(roles).getId();
            rol.setId(id);
            roles.setId(id);
            for (RolPerfil rolPerfil : rol.getRolesPerfilesList()) {
                RolesPerfiles perfilEntity = new RolesPerfiles();
                perfilEntity.setRolesId(new Roles(id));
                perfilEntity.setPerfilesId(new Perfiles(rolPerfil.getPerfiles().getId()));
                getEntityManager().merge(perfilEntity);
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
    public void actualizar(Rol rol) throws Exception {
        try {
            Roles roles = castNegocioEntidad(rol);
            for (RolPerfil rolPerfil : rol.getRolesPerfilesList()) {
                RolesPerfiles perfilEntity = new RolesPerfiles();
                perfilEntity.setRolesId(new Roles(roles.getId()));
                perfilEntity.setPerfilesId(new Perfiles(rolPerfil.getPerfiles().getId()));
                roles.getRolesPerfilesList().add(perfilEntity);
            }
            Query q = getEntityManager().createQuery("delete RolesPerfiles where rolesId =" + roles.getId());
            q.executeUpdate();
            getEntityManager().merge(roles);
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public Rol eliminar(int id) throws Exception {
        Rol obj = null;
        try {
            Roles ent = getEntityManager().find(Roles.class, id);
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
    public Rol consultarPorRol(String usuario) throws Exception {
        Rol obj = null;
        String strQuery = "FROM Roles"
                + " WHERE usuario = :usuario";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("usuario", usuario);
            obj = castEntidadNegocio((Roles) query.getSingleResult());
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
    public HashMap<Integer, Rol> consultarHashTodos(int empresaId) throws Exception {
        HashMap<Integer, Rol> hashRoles = new HashMap();
        String strQuery = "FROM Roles u"
                + " LEFT JOIN u.perfilesId p"
                + " WHERE u.empresasId.id = :empresa_id";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("empresa_id", empresaId);
            List<Object> list = query.getResultList();
            for (Object obj : list) {
                Rol usu = RolServicio.castEntidadNegocio((Roles) ((Object[]) obj)[0]);
                hashRoles.put(usu.getId(), usu);
            }
        } catch (NoResultException e) {
            hashRoles = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return hashRoles;
    }
    
    @Override
    public List<Rol> consultarTodos() throws Exception{
        List<Rol> listResult = new ArrayList();
        String strQuery = "FROM Roles where activo = true";
        try{
            javax.persistence.Query query = getEntityManager().createQuery(strQuery);
            List<Roles> list = query.getResultList();
            for (Roles obj : list) {
                listResult.add(castEntidadNegocioLista(obj));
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

    public static Rol castEntidadNegocio(Roles ent) {
        Rol obj = new Rol();
        obj.setId(ent.getId());
        obj.setNombre(ent.getNombre());
        obj.setDescripcion(ent.getDescripcion());
        obj.setActivo(ent.getActivo());
        obj.setFechaHoraCrea(ent.getFechaHoraCrea());
        obj.setRolesPerfilesList(new ArrayList<>());
        for (RolesPerfiles rolPerfil : ent.getRolesPerfilesList()) {
            RolPerfil perfilEntity = new RolPerfil();
            perfilEntity.setRolesId(new Rol(rolPerfil.getRolesId().getId()));
            perfilEntity.setPerfiles(castEntidadNegocio(rolPerfil.getPerfilesId()));
            obj.getRolesPerfilesList().add(perfilEntity);
        }
        //Auditoría
        obj.setUsuarioCrea(ent.getUsuarioCrea());
        obj.setTerminalCrea(ent.getTerminalCrea());
        obj.setFechaHoraCrea(ent.getFechaHoraCrea());
        obj.setUsuarioModifica(ent.getUsuarioModifica());
        obj.setTerminalModifica(ent.getTerminalModifica());
        obj.setFechaHoraModifica(ent.getFechaHoraModifica());
        return obj;
    }
    
    public static Rol castEntidadNegocioLista(Roles ent) {
        Rol obj = new Rol();
        obj.setId(ent.getId());
        obj.setNombre(ent.getNombre());
        obj.setDescripcion(ent.getDescripcion());
        obj.setActivo(ent.getActivo());
        obj.setRolesPerfilesList(castEntidadNegocio(ent.getRolesPerfilesList()));
        //Auditoría
        obj.setUsuarioCrea(ent.getUsuarioCrea());
        obj.setTerminalCrea(ent.getTerminalCrea());
        obj.setFechaHoraCrea(ent.getFechaHoraCrea());
        obj.setUsuarioModifica(ent.getUsuarioModifica());
        obj.setTerminalModifica(ent.getTerminalModifica());
        obj.setFechaHoraModifica(ent.getFechaHoraModifica());
        return obj;
    }
    
    public static List<RolPerfil> castEntidadNegocio(List<RolesPerfiles> rolesPerfilesList) {
        List<RolPerfil>  objLista = new ArrayList<>();
        for (RolesPerfiles rolesPerfiles : rolesPerfilesList) {
            RolPerfil  obj = new RolPerfil();
            obj.setId(rolesPerfiles.getId());
            obj.setPerfiles(new Perfil(rolesPerfiles.getPerfilesId().getId()));
            objLista.add(obj);
        }
        return objLista;
    }

    public static Perfil castEntidadNegocio(Perfiles ent) {
        Perfil obj = new Perfil();
        obj.setId(ent.getId());
        obj.setNombre(ent.getNombre());
        return obj;
    }

    public static Roles castNegocioEntidad(Rol obj) {
        Roles ent = new Roles();
        ent.setId(obj.getId());
        ent.setNombre(obj.getNombre());
        ent.setDescripcion(obj.getDescripcion());
        ent.setActivo(obj.getActivo());
        ent.setFechaHoraCrea(obj.getFechaHoraCrea());
        ent.setUsuarioCrea(obj.getUsuarioCrea());
        ent.setTerminalCrea(obj.getTerminalCrea());
        ent.setFechaHoraCrea(obj.getFechaHoraCrea());
        ent.setUsuarioModifica(obj.getUsuarioModifica());
        ent.setTerminalModifica(obj.getTerminalModifica());
        ent.setFechaHoraModifica(obj.getFechaHoraModifica());
        ent.setRolesPerfilesList(new ArrayList<>());
        return ent;
    }

}
