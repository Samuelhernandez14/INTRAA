/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.administracion;

import java.util.List;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.administracion.Login;
import com.saviasaludeps.intrasavia.dominio.administracion.UsuarioRol;
import com.saviasaludeps.intrasavia.negocio.administracion.ConexionRemoto;
import com.saviasaludeps.intrasavia.ejb.entidades.Empresas;
import com.saviasaludeps.intrasavia.ejb.entidades.Perfiles;
import com.saviasaludeps.intrasavia.ejb.entidades.Roles;
import com.saviasaludeps.intrasavia.ejb.entidades.RolesUsuario;
import com.saviasaludeps.intrasavia.ejb.entidades.Usuarios;
import com.saviasaludeps.intrasavia.ejb.utilidades.Encrypt;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;

/**
 *
 * @author ripalacios
 */
@Stateless
@Remote(ConexionRemoto.class)
public class ConexionServicio extends GenericoServicio implements ConexionRemoto {

    @Override
    public boolean conectar(Login bean) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean desconectar(Login bean) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public Usuario validarConexion(Login obj) throws Exception {//(int empresa_id, String usuario, String contrasena) throws Exception {
        Usuario usu = null;
        try {
            String sql = "FROM Usuarios AS us "
                    + "LEFT JOIN us.perfilesId perf "
                    + "LEFT JOIN us.rolesId rol "
                    + "INNER JOIN us.empresasId emp "
                    + "WHERE us.usuario = :usuario "
                    + "AND us.contrasena = :contrasena "
                    + "AND us.activo = :usuario_activo "
                    + "AND emp.activa = :empresa_activa ";
//                    + "AND (perf.activo = :perfil_activo OR rol.activo= :rol_activo )";
            Query query = getEntityManager().createQuery(sql)
                    .setParameter("usuario", obj.getUsuario().getUsuario())
                    .setParameter("contrasena", Encrypt.sha512(obj.getUsuario().getContrasena()))
                    .setParameter("usuario_activo", true)
                    .setParameter("empresa_activa", true);
//                    .setParameter("perfil_activo", true)
//                    .setParameter("rol_activo", true);
            List<Object> list = query.getResultList();
            if (list != null && list.size() > 0) {
                usu = UsuarioServicio.castEntidadNegocio((Usuarios) ((Object[]) list.get(0))[0]);
                if (((Object[]) list.get(0))[1] != null) {
                    usu.setPerfil(PerfilServicio.castEntidadNegocio((Perfiles) ((Object[]) list.get(0))[1]));
                }
                if (((Object[]) list.get(0))[2] != null) {
                    usu.setRol(RolServicio.castEntidadNegocio((Roles) ((Object[]) list.get(0))[2]));
                }
                String sqlRoles = "FROM RolesUsuario ru "
                + "WHERE ru.usuariosId.id = " + usu.getId();
                Query queryRoles = getEntityManager().createQuery(sqlRoles);
                List<UsuarioRol> listaRoles = new ArrayList();
                for(Object object : queryRoles.getResultList()){
                    RolesUsuario rolPer = (RolesUsuario)object;
                    UsuarioRol rolObj = new UsuarioRol();
                    rolObj.setId(rolPer.getId());
                    rolObj.setRol(RolServicio.castEntidadNegocio(rolPer.getRolesId()));
                    listaRoles.add(rolObj);
                }
                usu.setListaRoles(listaRoles);
                usu.setEmpresa(EmpresaServicio.castEntidadNegocio((Empresas) ((Object[]) list.get(0))[3]));
            } else {
                usu = null;
            }
        } catch (NoResultException e) {
            usu = null;
        } catch (Exception e) {
            Exception("Fallo al intentar el login del usuario", e);
        } finally {
            cerrarEntityManager();
        }
        return usu;
    }

}
