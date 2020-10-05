/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.administracion;

import com.saviasaludeps.intrasavia.dominio.administracion.GnConfiguracionObj;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.GnConfiguracion;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import com.saviasaludeps.intrasavia.negocio.administracion.ConfiguracionRemoto;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(ConfiguracionRemoto.class)
public class ConfiguracionServicio extends GenericoServicio implements ConfiguracionRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(m) FROM GnConfiguracion m "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND m.id = '" + (String) e.getValue() + "' ";
                            break;
                        case "nombre":
                            strQuery += "AND m.nombre = '" + (String) e.getValue() + "' ";
                            break;
                        case "valor":
                            strQuery += "AND m.valor = '" + (String) e.getValue() + "' ";
                            break;
                    }
                }
            }

            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .getSingleResult();
        } catch (NoResultException e) {
            cant = 0;
        } catch (NumberFormatException e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return cant;
    }

    @Override
    public List<GnConfiguracionObj> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<GnConfiguracionObj> listResult = new ArrayList();
        try {
            String strQuery = "FROM GnConfiguracion m "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND m.id = '" + (String) e.getValue() + "' ";
                            break;
                        case "nombre":
                            strQuery += "AND m.nombre = '" + (String) e.getValue() + "' ";
                            break;
                        case "valor":
                            strQuery += "AND m.valor = '" + (String) e.getValue() + "' ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "m." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "m.id ASC ";
            }
            List<GnConfiguracion> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (GnConfiguracion per : list) {
                listResult.add(castEntidadNegocio(per));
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
    public GnConfiguracionObj consultar(int id) throws Exception {
        GnConfiguracionObj objRes = null;
        try {
            objRes = castEntidadNegocio((GnConfiguracion) getEntityManager().find(GnConfiguracion.class, id));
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
    public int insertar(GnConfiguracionObj obj) throws Exception {
        int _id = 0;
        try {
            _id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(_id);
        } catch (NoResultException e) {
            _id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e, "La combinación nombre, tipo, valor ya existe.");
        } finally {
            cerrarEntityManager();
        }
        return _id;
    }

    @Override
    public void actualizar(GnConfiguracionObj obj) throws Exception {
        try {
            String sql = "UPDATE GnConfiguracion SET nombre = :nombre, valor = :valor WHERE id = :id ";
            Query query = getEntityManager().createQuery(sql);
            query.setParameter("nombre", obj.getNombre());
            query.setParameter("valor", obj.getValor());
            query.setParameter("id", obj.getId());
            query.executeUpdate();
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }
    
    @Override
    public int consultarIdNuevo() throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT MAX(m.id) + 1 FROM GnConfiguracion m ";

            cant = (int) getEntityManager().createQuery(strQuery)
                    .getSingleResult();
        } catch (NoResultException e) {
            cant = 0;
        } catch (NumberFormatException e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return cant;
    }

//    @Override
//    public GnConfiguracionObj eliminar(int id) throws Exception {
//        GnConfiguracionObj obj = null;
//        try {
//            GnConfiguracion ent = getEntityManager().find(GnConfiguracion.class, id);
//            if (ent != null) {
//                obj = castEntidadNegocio(ent);
//                getEntityManager().remove(ent);
//            }
//        } catch (NoResultException e) {
//            obj = null;
//        } catch (Exception e) {
//            Exception(ELIMINAR, e);
//        } finally {
//            cerrarEntityManager();
//        }
//        return obj;
//    }
//
//    @Override
//    public List<GnConfiguracionObj> consultarPorTipo(String tipo) throws Exception {
//        List<GnConfiguracionObj> listResult = new ArrayList();
//        String strQuery = "FROM GnConfiguracion e "
//                + "WHERE e.tipo = '" + tipo + "' "
//                + "AND e.activo = 1";
//        try {
//            Query query = getEntityManager().createQuery(strQuery);
//            List<GnConfiguracion> list = query.getResultList();
//            for (GnConfiguracion obj : list) {
//                listResult.add(castEntidadNegocio(obj));
//            }
//        } catch (NoResultException e) {
//            listResult = new ArrayList();
//        } catch (Exception e) {
//            Exception(CONSULTAR_TODOS, e);
//        } finally {
//            cerrarEntityManager();
//        }
//        return listResult;
//    }
    @Override
    public HashMap<Integer, String> consultarHash() {
        HashMap<Integer, String> hashResult = new HashMap();
        String strQuery = "FROM GnConfiguracion ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<GnConfiguracion> list = query.getResultList();
            for (GnConfiguracion per : list) {
                hashResult.put(per.getId(), per.getValor());
            }
        } catch (NoResultException e) {
            hashResult = new HashMap();
        } catch (Exception e) {
            hashResult = new HashMap();
        } finally {
            cerrarEntityManager();
        }
        return hashResult;
    }

//    public static HashMap<Integer, GnConfiguracionObj> consultarHashPorTipo(String tipo, EntityManager em) throws Exception {
//        HashMap<Integer, GnConfiguracionObj> hashResult = new HashMap();
//        String strQuery = "FROM GnConfiguracion e "
//                + "WHERE e.tipo = '" + tipo + "' "
//                + "AND e.activo = 1";
//        try {
//            Query query = em.createQuery(strQuery);
//            List<GnConfiguracion> list = query.getResultList();
//            for (GnConfiguracion per : list) {
//                GnConfiguracionObj obj = castEntidadNegocio(per);
//                hashResult.put(obj.getId(), obj);
//            }
//        } catch (NoResultException e) {
//            hashResult = new HashMap();
//        } catch (Exception e) {
//            hashResult = new HashMap();
//        } finally {
//        }
//        return hashResult;
//    }
//    
//    @Override
//    public HashMap<String, GnConfiguracionObj> consultarHashPorTipoValor(String tipo) throws Exception {
//        HashMap<String, GnConfiguracionObj> hashResult = new HashMap();
//        String strQuery = "FROM GnConfiguracion e "
//                + "WHERE e.tipo = '" + tipo + "' "
//                + "AND e.activo = 1";
//        try {
//            Query query = getEntityManager().createQuery(strQuery);
//            List<GnConfiguracion> list = query.getResultList();
//            for (GnConfiguracion per : list) {
//                GnConfiguracionObj obj = castEntidadNegocio(per);
//                hashResult.put(obj.getValor(), obj);
//            }
//        } catch (NoResultException e) {
//            hashResult = new HashMap();
//        } catch (Exception e) {
//            Exception(CONSULTAR_TODOS, e);
//        } finally {
//            cerrarEntityManager();
//        }
//        return hashResult;
//    }
//    
//    @Override
//    public HashMap<Integer, GnConfiguracionObj> consultarHash() throws Exception {
//        HashMap<Integer, GnConfiguracionObj> hashResult = new HashMap();
//        String strQuery = "FROM GnConfiguracion e ";
//        try {
//            Query query = getEntityManager().createQuery(strQuery);
//            List<GnConfiguracion> list = query.getResultList();
//            for (GnConfiguracion per : list) {
//                GnConfiguracionObj obj = castEntidadNegocio(per);
//                hashResult.put(obj.getId(), obj);
//            }
//        } catch (NoResultException e) {
//            hashResult = new HashMap();
//        } catch (Exception e) {
//            Exception(CONSULTAR_TODOS, e);
//        } finally {
//            cerrarEntityManager();
//        }
//        return hashResult;
//    }
//    
//    @Override
//    public HashMap<Integer, GnConfiguracionObj> consultarAnexosHash() throws Exception {
//        HashMap<Integer, GnConfiguracionObj> hashResult = new HashMap();
//        String strQuery = "FROM GnConfiguracion e WHERE tipo <> '04' AND tipo <> '09'";
//        try {
//            Query query = getEntityManager().createQuery(strQuery);
//            List<GnConfiguracion> list = query.getResultList();
//            for (GnConfiguracion per : list) {
//                GnConfiguracionObj obj = castEntidadNegocio(per);
//                hashResult.put(obj.getId(), obj);
//            }
//        } catch (NoResultException e) {
//            hashResult = new HashMap();
//        } catch (Exception e) {
//            Exception(CONSULTAR_TODOS, e);
//        } finally {
//            cerrarEntityManager();
//        }
//        return hashResult;
//    }
//    
//    @Override
//    public List<GnConfiguracionObj> consultarLista() throws Exception {
//        List<GnConfiguracionObj> listResult = new ArrayList();
//        String strQuery = "FROM GnConfiguracion e ";
//        try {
//            Query query = getEntityManager().createQuery(strQuery);
//            List<GnConfiguracion> list = query.getResultList();
//            for (GnConfiguracion obj : list) {
//                listResult.add(castEntidadNegocio(obj));
//            }
//        } catch (NoResultException e) {
//            listResult = new ArrayList();
//        } catch (Exception e) {
//            Exception(CONSULTAR_TODOS, e);
//        } finally {
//            cerrarEntityManager();
//        }
//        return listResult;
//    }
    public static GnConfiguracionObj castEntidadNegocio(GnConfiguracion ent) {
        GnConfiguracionObj obj = new GnConfiguracionObj();
        obj.setId(ent.getId());
        obj.setNombre(ent.getNombre());
        obj.setValor(ent.getValor());
        return obj;
    }

    public static GnConfiguracion castNegocioEntidad(GnConfiguracionObj obj) {
        GnConfiguracion ent = new GnConfiguracion();
        ent.setId(obj.getId());
        ent.setNombre(obj.getNombre());
        ent.setValor(obj.getValor());
        return ent;
    }
}
