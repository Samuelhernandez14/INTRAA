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
import com.saviasaludeps.intrasavia.ejb.entidades.GnEmpresas;
import com.saviasaludeps.intrasavia.ejb.entidades.GnPerfiles;
import com.saviasaludeps.intrasavia.ejb.entidades.GnRoles;
import com.saviasaludeps.intrasavia.ejb.entidades.GnRolesUsuario;
import com.saviasaludeps.intrasavia.ejb.entidades.GnUsuarios;
import com.saviasaludeps.intrasavia.negocio.administracion.ConexionRemoto;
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
            String sql = "FROM GnUsuarios AS us "
                    + "LEFT JOIN us.gnPerfilesId perf "
                    + "LEFT JOIN us.gnRolesId rol "
                    + "INNER JOIN us.gnEmpresasId emp "
                    + "WHERE us.usuario = :usuario "
                    + "AND us.contrasena = :contrasena "
                    + "AND us.activo = :usuario_activo "
                    + "AND emp.activa = :empresa_activa ";
            Query query = getEntityManager().createQuery(sql)
                    .setParameter("usuario", obj.getUsuario().getUsuario())
                    .setParameter("contrasena", Encrypt.sha512(obj.getUsuario().getContrasena()))
                    .setParameter("usuario_activo", true)
                    .setParameter("empresa_activa", true);
            List<Object> list = query.getResultList();
            if (list != null && list.size() > 0) {
                usu = UsuarioServicio.castEntidadNegocio((GnUsuarios) ((Object[]) list.get(0))[0]);
                if (((Object[]) list.get(0))[1] != null) {
                    usu.setPerfil(PerfilServicio.castEntidadNegocio((GnPerfiles) ((Object[]) list.get(0))[1]));
                }
                if (((Object[]) list.get(0))[2] != null) {
                    usu.setRol(RolServicio.castEntidadNegocio((GnRoles) ((Object[]) list.get(0))[2]));
                }
                String sqlGnRoles = "FROM GnRolesUsuario ru "
                + "WHERE ru.usuariosId.id = " + usu.getId();
                Query queryGnRoles = getEntityManager().createQuery(sqlGnRoles);
                List<UsuarioRol> listaGnRoles = new ArrayList();
                for(Object object : queryGnRoles.getResultList()){
                    GnRolesUsuario rolPer = (GnRolesUsuario)object;
                    UsuarioRol rolObj = new UsuarioRol();
                    rolObj.setId(rolPer.getId());
                    rolObj.setRol(RolServicio.castEntidadNegocio(rolPer.getGnRolesId()));
                    listaGnRoles.add(rolObj);
                }
                usu.setListaRoles(listaGnRoles);
                usu.setEmpresa(EmpresaServicio.castEntidadNegocio((GnEmpresas) ((Object[]) list.get(0))[3]));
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
