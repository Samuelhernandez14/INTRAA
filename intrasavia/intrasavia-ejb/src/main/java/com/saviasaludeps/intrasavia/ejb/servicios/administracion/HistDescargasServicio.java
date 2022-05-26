/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.administracion;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.HistDescarga;
import com.saviasaludeps.intrasavia.ejb.entidades.GnUsuarios;
import com.saviasaludeps.intrasavia.ejb.entidades.HistDescargas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.administracion.HistDescargasRemoto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(HistDescargasRemoto.class)
public class HistDescargasServicio extends GenericoServicio implements HistDescargasRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(m) FROM HistDescargas m "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "tipo":
                            strQuery += "AND m.tipo = '" + (String) e.getValue() + "' ";
                            break;
                        case "nombre":
                            strQuery += "AND m.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "valor":
                            strQuery += "AND m.valor LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "activo":
                            strQuery += "AND m.activo = " + (String) e.getValue() + " ";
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
    public List<HistDescarga> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<HistDescarga> listResult = new ArrayList();
        try {
            String strQuery = "FROM HistDescargas h "
                    + "WHERE h.tipo = '" + paramConsulta.getParametroConsulta3() + "' "
                    + "AND h.gnUsuariosId = '" + paramConsulta.getUsuarioId() + "' ";
            List<HistDescargas> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (HistDescargas per : list) {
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
    public HistDescarga consultar(int id) throws Exception {
        HistDescarga objRes = null;
        try {
            objRes = castEntidadNegocio((HistDescargas) getEntityManager().find(HistDescargas.class, id));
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
    public int insertar(HistDescarga obj) throws Exception {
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
    public void actualizar(HistDescarga obj) throws Exception {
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
    public HistDescarga eliminar(int id) throws Exception {
        HistDescarga obj = null;
        try {
            HistDescargas ent = getEntityManager().find(HistDescargas.class, id);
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
    public List<HistDescarga> consultarPorTipo(String tipo) throws Exception {
        List<HistDescarga> listResult = new ArrayList();
        String strQuery = "FROM HistDescargas e "
                + "WHERE e.tipo = '" + tipo + "' "
                + "AND e.activo = 1";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<HistDescargas> list = query.getResultList();
            for (HistDescargas obj : list) {
                listResult.add(castEntidadNegocio(obj));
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
    public HashMap<Integer, HistDescarga> consultarHashPorTipo(String tipo) throws Exception {
        HashMap<Integer, HistDescarga> hashResult = new HashMap();
        String strQuery = "FROM HistDescargas e "
                + "WHERE e.tipo = '" + tipo + "' "
                + "AND e.activo = 1";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<HistDescargas> list = query.getResultList();
            for (HistDescargas per : list) {
                HistDescarga obj = castEntidadNegocio(per);
                hashResult.put(obj.getId(), obj);
            }
        } catch (NoResultException e) {
            hashResult = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return hashResult;
    }

    public static HashMap<Integer, HistDescarga> consultarHashPorTipo(String tipo, EntityManager em) throws Exception {
        HashMap<Integer, HistDescarga> hashResult = new HashMap();
        String strQuery = "FROM HistDescargas e "
                + "WHERE e.tipo = '" + tipo + "' "
                + "AND e.activo = 1";
        try {
            Query query = em.createQuery(strQuery);
            List<HistDescargas> list = query.getResultList();
            for (HistDescargas per : list) {
                HistDescarga obj = castEntidadNegocio(per);
                hashResult.put(obj.getId(), obj);
            }
        } catch (NoResultException e) {
            hashResult = new HashMap();
        } catch (Exception e) {
            hashResult = new HashMap();
        } finally {
        }
        return hashResult;
    }

    @Override
    public HashMap<String, HistDescarga> consultarHashPorTipoValor(String tipo) throws Exception {
        HashMap<String, HistDescarga> hashResult = new HashMap();
        String strQuery = "FROM HistDescargas e "
                + "WHERE e.tipo = '" + tipo + "' "
                + "AND e.activo = 1";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<HistDescargas> list = query.getResultList();
            for (HistDescargas per : list) {
            }
        } catch (NoResultException e) {
            hashResult = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return hashResult;
    }

    @Override
    public HashMap<Integer, HistDescarga> consultarHash() throws Exception {
        HashMap<Integer, HistDescarga> hashResult = new HashMap();
        String strQuery = "FROM HistDescargas e ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<HistDescargas> list = query.getResultList();
            for (HistDescargas per : list) {
                HistDescarga obj = castEntidadNegocio(per);
                hashResult.put(obj.getId(), obj);
            }
        } catch (NoResultException e) {
            hashResult = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return hashResult;
    }

    @Override
    public HashMap<Integer, HistDescarga> consultarAnexosHash() throws Exception {
        HashMap<Integer, HistDescarga> hashResult = new HashMap();
        String strQuery = "FROM HistDescargas e WHERE tipo <> '04' AND tipo <> '09'";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<HistDescargas> list = query.getResultList();
            for (HistDescargas per : list) {
                HistDescarga obj = castEntidadNegocio(per);
                hashResult.put(obj.getId(), obj);
            }
        } catch (NoResultException e) {
            hashResult = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return hashResult;
    }

    @Override
    public List<HistDescarga> consultarLista() throws Exception {
        List<HistDescarga> listResult = new ArrayList();
        String strQuery = "FROM HistDescargas e ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<HistDescargas> list = query.getResultList();
            for (HistDescargas obj : list) {
                listResult.add(castEntidadNegocio(obj));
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

    public static HistDescarga castEntidadNegocio(HistDescargas ent) {
        HistDescarga obj = new HistDescarga();
        obj.setId(ent.getId());
        obj.setTipo(ent.getTipo());
        obj.setEstado(ent.getEstado());
        String estado = "Finalizado";
        switch (ent.getEstado()) {
            case 1:
                estado = "En proceso";
                break;
            case 2:
                estado = "Fallo";
                break;
            case 3:
                estado = "Cancelado";
                break;
            default:
                break;
        }
        obj.setUsuariosId(new Usuario(ent.getUsuariosId().getId()));
        obj.setEstadoStr(estado);
        obj.setFechaHoraSolicitud(ent.getFechaHoraSolicitud());
        obj.setFechaHoraInicio(ent.getFechaHoraInicio());
        obj.setResgistrosTotal(ent.getResgistrosTotal());
        obj.setRegistrosProceso(ent.getRegistrosProceso());
        obj.setMensaje(ent.getMensaje());
        obj.setRuta(ent.getRuta());
        obj.setNombre(ent.getNombre());
        obj.setFiltros(ent.getFiltros());
        return obj;
    }

    public static HistDescargas castNegocioEntidad(HistDescarga obj) {
        HistDescargas per = new HistDescargas();
        per.setId(obj.getId());
        per.setUsuariosId(new GnUsuarios(obj.getUsuariosId().getId()));
        per.setTipo(obj.getTipo());
        per.setEstado(obj.getEstado());
        per.setFechaHoraInicio(obj.getFechaHoraInicio());
        per.setResgistrosTotal(obj.getResgistrosTotal());
        per.setRegistrosProceso(obj.getRegistrosProceso());
        per.setMensaje(obj.getMensaje());
        per.setRuta(obj.getRuta());
        per.setNombre(obj.getNombre());
        per.setFiltros(obj.getFiltros());
        return per;
    }

    @Override
    public boolean existeRegistro(ParamConsulta paramConsulta) throws java.lang.Exception {
        boolean rest = false;
        try {
            String strQuery = "FROM HistDescargas h "
                    + "WHERE h.tipo = '" + paramConsulta.getParametroConsulta3() + "' "
                    + "AND h.gnUsuariosId = '" + paramConsulta.getUsuarioId() + "' "
                    + "AND h.estado = 1 ";
            List<HistDescargas> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            if (!list.isEmpty()) {
                rest = true;
            }
        } catch (NoResultException e) {
            rest = false;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return rest;
    }


}
