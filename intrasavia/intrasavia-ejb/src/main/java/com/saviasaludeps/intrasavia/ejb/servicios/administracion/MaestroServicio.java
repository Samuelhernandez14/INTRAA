/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.administracion;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.MaestroAccion;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.GnMaestroAccionRelaciones;
import com.saviasaludeps.intrasavia.ejb.entidades.GnMaestroAcciones;
import com.saviasaludeps.intrasavia.ejb.entidades.GnMaestros;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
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
@Remote(MaestroRemoto.class)
public class MaestroServicio extends GenericoServicio implements MaestroRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(m) FROM GnMaestros m "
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
    public List<Maestro> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Maestro> listResult = new ArrayList();
        try {
            String strQuery = "FROM GnMaestros m "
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
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "m." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "m.nombre ASC ";
            }
            List<GnMaestros> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (GnMaestros per : list) {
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
    public Maestro consultar(int id) throws Exception {
        Maestro objRes = null;
        try {
            objRes = castEntidadNegocio((GnMaestros) getEntityManager().find(GnMaestros.class, id));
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
    public Maestro consultarPorValor(String valor) throws Exception {
        Maestro objRes = null;
        try {
            String strQuery = "FROM GnMaestros m "
                    + "WHERE m.valor ='" + valor + "'";
            objRes = castEntidadNegocio((GnMaestros) getEntityManager().createQuery(strQuery).getSingleResult());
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
    public Maestro consultarPorValorTipo(String valor, String tipo) throws Exception {
        Maestro objRes = null;
        try {
            String strQuery = "FROM GnMaestros m "
                    + "WHERE m.valor ='" + valor 
                    + "' AND m.tipo='" + tipo + "'";
            objRes = castEntidadNegocio((GnMaestros) getEntityManager().createQuery(strQuery).getSingleResult());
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
    public int insertar(Maestro obj) throws Exception {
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
    public void actualizar(Maestro obj) throws Exception {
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
    public Maestro eliminar(int id) throws Exception {
        Maestro obj = null;
        try {
            GnMaestros ent = getEntityManager().find(GnMaestros.class, id);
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
    public List<Maestro> consultarPorTipo(String tipo) throws Exception {
        List<Maestro> listResult = new ArrayList();
        String strQuery = "FROM GnMaestros e "
                + "WHERE e.tipo = '" + tipo + "' "
                + "AND e.activo = 1";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<GnMaestros> list = query.getResultList();
            for (GnMaestros obj : list) {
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
    public HashMap<Integer, Maestro> consultarHashPorTipo(String tipo) throws Exception {
        HashMap<Integer, Maestro> hashResult = new HashMap();
        String strQuery = "FROM GnMaestros e "
                + "WHERE e.tipo = '" + tipo + "' "
                + "AND e.activo = 1";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<GnMaestros> list = query.getResultList();
            for (GnMaestros per : list) {
                Maestro obj = castEntidadNegocio(per);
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

    public static HashMap<Integer, Maestro> consultarHashPorTipo(String tipo, EntityManager em) throws Exception {
        HashMap<Integer, Maestro> hashResult = new HashMap();
        String strQuery = "FROM GnMaestros e "
                + "WHERE e.tipo = '" + tipo + "' "
                + "AND e.activo = 1";
        try {
            Query query = em.createQuery(strQuery);
            List<GnMaestros> list = query.getResultList();
            for (GnMaestros per : list) {
                Maestro obj = castEntidadNegocio(per);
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
    public HashMap<String, Maestro> consultarHashPorTipoValor(String tipo) throws Exception {
        HashMap<String, Maestro> hashResult = new HashMap();
        String strQuery = "FROM GnMaestros e "
                + "WHERE e.tipo = '" + tipo + "' "
                + "AND e.activo = 1";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<GnMaestros> list = query.getResultList();
            for (GnMaestros per : list) {
                Maestro obj = castEntidadNegocio(per);
                hashResult.put(obj.getValor(), obj);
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
    public HashMap<Integer, Maestro> consultarHash() throws Exception {
        HashMap<Integer, Maestro> hashResult = new HashMap();
        String strQuery = "FROM GnMaestros e ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<GnMaestros> list = query.getResultList();
            for (GnMaestros per : list) {
                Maestro obj = castEntidadNegocio(per);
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
    public HashMap<Integer, Maestro> consultarAnexosHash() throws Exception {
        HashMap<Integer, Maestro> hashResult = new HashMap();
        String strQuery = "FROM GnMaestros e WHERE tipo <> '04' AND tipo <> '09'";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<GnMaestros> list = query.getResultList();
            for (GnMaestros per : list) {
                Maestro obj = castEntidadNegocio(per);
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
    public List<Maestro> consultarLista() throws Exception {
        List<Maestro> listResult = new ArrayList();
        String strQuery = "FROM GnMaestros e ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<GnMaestros> list = query.getResultList();
            for (GnMaestros obj : list) {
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
    public List<MaestroAccion> consultarAcciones(String tipo) throws Exception {
        List<MaestroAccion> listResult = new ArrayList();
        String strQuery = "FROM GnMaestroAcciones "
                + "WHERE maestrosTipo = :tipo";
        try {
            Query query = getEntityManager().createQuery(strQuery)
                    .setParameter("tipo", tipo);
            List<GnMaestroAcciones> list = query.getResultList();
            for (GnMaestroAcciones per : list) {
                MaestroAccion obj = new MaestroAccion();
                obj.setId(per.getId());
                obj.setMaestrosTipo(per.getMaestrosTipo());
                obj.setNombre(per.getNombre());
                obj.setDescripcion(per.getDescripcion());
                listResult.add(obj);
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

    public static Maestro castEntidadNegocio(GnMaestros per) {
        Maestro obj = new Maestro();
        obj.setId(per.getId());
        obj.setTipo(per.getTipo());
        obj.setNombre(per.getNombre());
        obj.setValor(per.getValor());
        obj.setDescripcion(per.getDescripcion());
        obj.setActivo(per.getActivo());
        if (per.getGnMaestroAccionRelacionesList() != null) {
            obj.setMaestroAcciones(castListEntidadNegocioAcciones(per.getGnMaestroAccionRelacionesList()));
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

    public static GnMaestros castNegocioEntidad(Maestro obj) {
        GnMaestros per = new GnMaestros();
        per.setId(obj.getId());
        per.setTipo(obj.getTipo());
        per.setNombre(obj.getNombre());
        per.setValor(obj.getValor());
        per.setDescripcion(obj.getDescripcion());
        per.setActivo(obj.isActivo());
        //Auditoría
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        return per;
    }
    
    public static List<MaestroAccion> castListEntidadNegocioAcciones(List<GnMaestroAccionRelaciones> relaciones) {
        List<MaestroAccion> negocioAcciones = new ArrayList<>();
        for(GnMaestroAccionRelaciones relacion : relaciones) {
            MaestroAccion accion = new MaestroAccion();
            accion.setId(relacion.getGnMaestroAccionesId().getId());
            accion.setIdGrupo(relacion.getGnMaestroAccionesId().getGrupoId());
            accion.setNombre(relacion.getGnMaestroAccionesId().getNombre());
            accion.setDescripcion(relacion.getGnMaestroAccionesId().getDescripcion());
            accion.setMaestrosTipo(relacion.getGnMaestroAccionesId().getMaestrosTipo());
            negocioAcciones.add(accion);
        }
        return negocioAcciones;
    }

}
