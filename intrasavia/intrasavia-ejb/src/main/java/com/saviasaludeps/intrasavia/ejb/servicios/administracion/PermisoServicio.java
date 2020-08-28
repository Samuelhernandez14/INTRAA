/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.administracion;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Perfil;
import com.saviasaludeps.intrasavia.dominio.administracion.Permiso;
import com.saviasaludeps.intrasavia.negocio.administracion.PermisoRemoto;
import com.saviasaludeps.intrasavia.ejb.entidades.Modulos;
import com.saviasaludeps.intrasavia.ejb.entidades.Perfiles;
import com.saviasaludeps.intrasavia.ejb.entidades.Permisos;
import com.saviasaludeps.intrasavia.ejb.entidades.PermisosPK;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(PermisoRemoto.class)
public class PermisoServicio extends GenericoServicio implements PermisoRemoto {

    @Override
    public Permiso consultar(int idModulo, int idPerfil) throws Exception {
        PermisosPK pk = new PermisosPK(idModulo, idPerfil);
        Permiso objRes = null;
        try {
            objRes = castEntidadNegocio((Permisos) getEntityManager().find(Permisos.class, pk));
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
    public void insertar(Permiso obj) throws Exception {
        try {
//            PermisosPK pk = new PermisosPK(obj.getModulo().getId(), obj.getPerfil().getId());
            getEntityManager().merge(castNegocioEntidad(obj));
        } catch (NoResultException e) {
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public void actualizar(Permiso obj) throws Exception {
        try {
            getEntityManager().merge(castNegocioEntidad(obj));
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public Permiso eliminar(int idModulo, int idPerfil) throws Exception {
        Permiso obj = null;
        try {
            PermisosPK pk = new PermisosPK(idModulo, idPerfil);
            Permisos ent = getEntityManager().find(Permisos.class, pk);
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

    private List<Permiso> permisosModulos = new ArrayList();

    @Override
    public List<Permiso> consultarPermisosModulos(int idPerfil) throws Exception {
        Perfiles _per = (Perfiles) getEntityManager().find(Perfiles.class, idPerfil);
        Modulos _modPadre = (Modulos) getEntityManager().find(Modulos.class, 1);
        permisosModulos = new ArrayList();
        try {
            if (_modPadre.getActivo()) {
                consultarPermisosModulos(_per, _modPadre);
            }
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return permisosModulos;
    }

    private void consultarPermisosModulos(Perfiles _per, Modulos _modPadre) throws Exception {
        if (_modPadre == null) {
            _modPadre = (Modulos) getEntityManager().find(Modulos.class, 1);
            permisosModulos = new ArrayList();
        }
        String strQuery1 = "FROM Modulos m "
                + "WHERE m.modulosId.id = " + _modPadre.getId() + " "
                + "AND m.activo = 1 "
                + "ORDER BY m.orden";
        Query query1 = getEntityManager().createQuery(strQuery1);
        List<Modulos> list1 = query1.getResultList();
        for (Modulos _mod : list1) {
            if (_mod.getActivo()) {
                String strQuery2 = "FROM Permisos p "
                        + "WHERE p.perfiles.id = " + _per.getId() + " "
                        + "AND p.modulos.id = " + _mod.getId();
                Query query2 = getEntityManager().createQuery(strQuery2);
                List<Permisos> list2 = query2.getResultList();
                Permisos _permiso = new Permisos();
                if (list2.size() > 0) {
                    _permiso = list2.get(0);
                } else {
                    _permiso.setPrivilegios("");
                }
                _mod.setNombre(_mod.getNombre());
                _permiso.setModulos(_mod);
                _permiso.setPerfiles(_per);
                Permiso objetoPermiso = castEntidadNegocio(_permiso);
                objetoPermiso.setModulo(ModuloServicio.castEntidadNegocio(_mod));
                permisosModulos.add(objetoPermiso);
                consultarPermisosModulos(_per, _mod);
            }
        }
    }

    public static Permiso castEntidadNegocio(Permisos _per) {
        Permiso _obj = new Permiso();
        //Modulo Padre
        Modulo _mod = new Modulo();
        _mod.setId(_per.getModulos().getId());
        _mod.setNombre(_per.getModulos().getNombre());
        _mod.setDescripcion(_per.getModulos().getDescripcion());
        _mod.setTipo(_per.getModulos().getTipo().charAt(0));
        _mod.setPrivilegios(_per.getModulos().getPrivilegios());
        _obj.setModulo(_mod);
        //Perfil Padre
        _obj.setPerfil(new Perfil(_per.getPerfiles().getId()));
        //Privilegios
        _obj.setPrivilegios(_per.getPrivilegios());
        privilegiosABoolean(_obj, _per.getPrivilegios());
        return _obj;
    }

    public static Permisos castNegocioEntidad(Permiso _obj) {
        Permisos _per = new Permisos();
        //Id
        PermisosPK _perId = new PermisosPK(_obj.getPerfil().getId(), _obj.getModulo().getId());
        _per.setPermisosPK(_perId);
        //Modulo Padre
        Modulos _mod = new Modulos();
        _mod.setId(_obj.getModulo().getId());
        _per.setModulos(_mod);
        //Perfil Padre
        Perfiles _perf = new Perfiles();
        _perf.setId(_obj.getPerfil().getId());
        _per.setPerfiles(_perf);
        //Privilegios 
        String privilegios = privilegiosAString(_obj);
        privilegios = privilegios.length() <= 0 ? " " : privilegios;
        _per.setPrivilegios(privilegios);
        return _per;
    }

    private static String privilegiosAString(Permiso _obj) {
        String privilegios = "";
        privilegios = (_obj.isListarPermiso() ? "L" : "");
        privilegios = (_obj.isVerPermiso() ? privilegios + "V" : privilegios);
        privilegios = (_obj.isCrearPermiso() ? privilegios + "C" : privilegios);
        privilegios = (_obj.isEditarPermiso() ? privilegios + "E" : privilegios);
        privilegios = (_obj.isBorrarPermiso() ? privilegios + "B" : privilegios);
        privilegios = (_obj.isAccionAdicional1Permiso() ? privilegios + "O" : privilegios);
        privilegios = (_obj.isAccionAdicional2Permiso() ? privilegios + "P" : privilegios);
        privilegios = (_obj.isAccionAdicional3Permiso() ? privilegios + "Q" : privilegios);
        privilegios = (_obj.isAccionAdicional4Permiso() ? privilegios + "R" : privilegios);
        privilegios = (_obj.isAccionAdicional5Permiso() ? privilegios + "S" : privilegios);
        privilegios = (_obj.isAccionAdicional6Permiso() ? privilegios + "T" : privilegios);
        privilegios = (_obj.isAccionAdicional7Permiso() ? privilegios + "U" : privilegios);
        privilegios = (_obj.isAccionAdicional8Permiso() ? privilegios + "W" : privilegios);
        privilegios = (_obj.isAccionAdicional9Permiso() ? privilegios + "X" : privilegios);
        privilegios = (_obj.isAccionAdicional10Permiso() ? privilegios + "Y" : privilegios);
        privilegios = (_obj.isAccionAdicional11Permiso() ? privilegios + "Z" : privilegios);
        return privilegios;
    }

    private static void privilegiosABoolean(Permiso _obj, String _priv) {
        _obj.setListarPermiso(_priv.contains("L"));
        _obj.setVerPermiso(_priv.contains("V"));
        _obj.setCrearPermiso(_priv.contains("C"));
        _obj.setEditarPermiso(_priv.contains("E"));
        _obj.setBorrarPermiso(_priv.contains("B"));
        _obj.setAccionAdicional1Permiso(_priv.contains("O"));
        _obj.setAccionAdicional2Permiso(_priv.contains("P"));
        _obj.setAccionAdicional3Permiso(_priv.contains("Q"));
        _obj.setAccionAdicional4Permiso(_priv.contains("R"));
        _obj.setAccionAdicional5Permiso(_priv.contains("S"));
        _obj.setAccionAdicional6Permiso(_priv.contains("T"));
        _obj.setAccionAdicional7Permiso(_priv.contains("U"));
        _obj.setAccionAdicional8Permiso(_priv.contains("W"));
        _obj.setAccionAdicional9Permiso(_priv.contains("X"));
        _obj.setAccionAdicional10Permiso(_priv.contains("Y"));
        _obj.setAccionAdicional11Permiso(_priv.contains("Z"));
    }

}
