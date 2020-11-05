/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.administracion;

import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.negocio.administracion.UbicacionRemoto;
import com.saviasaludeps.intrasavia.ejb.entidades.Ubicaciones;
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
@Remote(UbicacionRemoto.class)
public class UbicacionServicio extends GenericoServicio implements UbicacionRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(u) FROM Ubicaciones u "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "tipo":
                            strQuery += "AND u.tipo = " + (String) e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND u.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "ubicacionPadre.nombre":
                            strQuery += "AND u.ubicacionesId.nombre LIKE '" + (String) e.getValue() + "%' ";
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
    public List<Ubicacion> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Ubicacion> listResult = new ArrayList();
        try {
            String strQuery = "FROM Ubicaciones u "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "tipo":
                            strQuery += "AND u.tipo = " + (String) e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND u.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "ubicacionPadre.nombre":
                            strQuery += "AND u.ubicacionesId.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "u." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "u.nombre ASC ";
            }
            List<Ubicaciones> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (Ubicaciones per : list) {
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
    public Ubicacion consultar(int id) throws Exception {
        Ubicacion objRes = null;
        try {
            objRes = castEntidadNegocio((Ubicaciones) getEntityManager().find(Ubicaciones.class, id));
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
    public com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion consultarPorId(int id) throws Exception {
        com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion objRes = null;
        try {
            objRes = castEntidadNegocioAseg((Ubicaciones) getEntityManager().find(Ubicaciones.class, id));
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
    public HashMap<Integer, com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion> consultarMunicipiosAseg() throws Exception {
        HashMap<Integer, com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion> listCiudades = new HashMap();
        String strQuery = "FROM Ubicaciones"
                + " WHERE tipo = "+Ubicacion.TIPO_MUNICIPIO
                + " ORDER BY nombre ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<Ubicaciones> list = query.getResultList();
            for (Ubicaciones obj : list) {
                com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion _municipio = castEntidadNegocioAseg(obj);
                listCiudades.put(_municipio.getId(),_municipio);
            }
        } catch (NoResultException e) {
            listCiudades = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listCiudades;
    }

    @Override
    public int insertar(Ubicacion obj) throws Exception {
        int _id = 0;
        try {
            _id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(_id);
        } catch (NoResultException e) {
            _id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return _id;
    }

    @Override
    public void actualizar(Ubicacion obj) throws Exception {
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
    public Ubicacion eliminar(int id) throws Exception {
        Ubicacion obj = null;
        try {
            Ubicaciones ent = getEntityManager().find(Ubicaciones.class, id);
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
    public List<Ubicacion> consultarActivas() throws Exception {
        List<Ubicacion> listResult = new ArrayList();
        String strQuery = "FROM Ubicaciones WHERE activo = 1";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<Ubicaciones> list = query.getResultList();
            for (Ubicaciones obj : list) {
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
    public List<Ubicacion> consultarPorTipo(int tipo) throws Exception {
        List<Ubicacion> listResult = new ArrayList();
        String strQuery = "FROM Ubicaciones"
                + " WHERE tipo = " + tipo
                + " ORDER BY nombre ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<Ubicaciones> list = query.getResultList();
            for (Ubicaciones obj : list) {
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
    public Ubicacion consultarPadre(int idHijo) throws Exception {
        Ubicacion per = null;
        String strQuery = "FROM Ubicaciones hijo"
                + " INNER JOIN hijo.ubicaciones padre"
                + " WHERE hijo.id = " + idHijo;
        try {
            Query query = getEntityManager().createQuery(strQuery);
            per = (Ubicacion) query.getSingleResult();
        } catch (NoResultException e) {
            per = null;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return per;
    }

    @Override
    public List<Ubicacion> consultarHijos(int idPadre) throws Exception {
        List<Ubicacion> listResult = new ArrayList();
        String strQuery = "FROM Ubicaciones"
                + " WHERE ubicaciones.id = " + idPadre
                + " ORDER BY nombre ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<Ubicaciones> list = query.getResultList();
            for (Ubicaciones obj : list) {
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
    public HashMap<Integer, Ubicacion> consultarMunicipios() throws Exception {
        HashMap<Integer, Ubicacion> listCiudades = new HashMap();
        String strQuery = "FROM Ubicaciones"
                + " WHERE tipo = "+Ubicacion.TIPO_MUNICIPIO
                + " ORDER BY nombre ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<Ubicaciones> list = query.getResultList();
            for (Ubicaciones obj : list) {
                Ubicacion _municipio = castEntidadNegocio(obj);
//                if(_municipio.getUbicacionPadre()!=null){
//                    Ubicacion _departamento = consultarPadre(_municipio.getUbicacionPadre().getId());
//                    if(_departamento.getUbicacionPadre()!=null){
//                        Ubicacion _pais = consultarPadre(_departamento.getUbicacionPadre().getId());
//                        _departamento.setUbicacionPadre(_pais);
//                    }
//                    _municipio.setUbicacionPadre(_departamento);
//                }
                listCiudades.put(_municipio.getId(),_municipio);
            }
        } catch (NoResultException e) {
            listCiudades = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listCiudades;
    }
    
    @Override
    public List<Ubicacion> consultarTodosMunicipios() throws Exception {
        List<Ubicacion> listResult = new ArrayList();
        String strQuery = "SELECT u FROM Ubicaciones u"
                    + " WHERE u.tipo = "+Ubicacion.TIPO_MUNICIPIO 
                    + " ORDER BY nombre ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<Ubicaciones> list = query.getResultList();
            for (Ubicaciones obj : list) {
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
    public HashMap<Integer, Ubicacion> consultarMunicipiosSegunIdPadre(int idPadre) throws Exception {
        HashMap<Integer, Ubicacion> listCiudades = new HashMap();
        String strQuery = "FROM Ubicaciones u"
                + " WHERE u.tipo = "+Ubicacion.TIPO_MUNICIPIO
                + " AND u.ubicacionesId.id = " + idPadre
                + " ORDER BY u.nombre ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<Ubicaciones> list = query.getResultList();
            for (Ubicaciones obj : list) {
                Ubicacion _municipio = castEntidadNegocio(obj);
                listCiudades.put(_municipio.getId(),_municipio);
            }
        } catch (NoResultException e) {
            listCiudades = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listCiudades;
    }
    
    /**
     * Metodo que permite encontrar listado municipios dado un padre
     * @param idPadre
     * @return
     * @throws java.lang.Exception
     */
    @Override
    public List<Ubicacion> consultarHijosSegunIdPadre(int idPadre) throws Exception {
        List<Ubicacion> listResult = new ArrayList();
        String strQuery = "FROM Ubicaciones u"
                + " WHERE u.ubicacionesId.id = " + idPadre
                + " ORDER BY nombre ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<Ubicaciones> list = query.getResultList();
            for (Ubicaciones obj : list) {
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
    public Ubicacion consultarMunicipiosPorPrefijo(String departamentoPrefijo, String municipioPrefijo) throws Exception {
        Ubicacion municipio = null;
        String strQuery = "FROM Ubicaciones u"
                + " WHERE u.tipo = "+Ubicacion.TIPO_MUNICIPIO
                + " AND u.prefijo = '" + municipioPrefijo + "'"
                + " AND u.ubicacionesId.prefijo = '" + departamentoPrefijo + "'"
                + " ORDER BY u.nombre ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<Ubicaciones> list = query.getResultList();
            for (Ubicaciones obj : list) {
                municipio = castEntidadNegocio(obj);
                break;
            }
        } catch (NoResultException e) {
            municipio = null;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return municipio;
    }

    public static Ubicacion castEntidadNegocio(Ubicaciones per) {
        Ubicacion obj = new Ubicacion();
        obj.setId(per.getId());
        Ubicaciones padre = (Ubicaciones) per.getUbicacionesId();
        try {
            if (padre != null && padre.getId() != null && padre.getId() != 0) {
                obj.setUbicacionPadre(castEntidadNegocio(padre));
            }
        } catch (Exception e) {
            obj.setUbicacionPadre(null);
        }
        obj.setTipo(per.getTipo());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        obj.setPrefijo(per.getPrefijo());
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }
    
    public static com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion castEntidadNegocioAseg(Ubicaciones per) {
        com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion obj = new com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion();
        obj.setId(per.getId());
        Ubicaciones padre = (Ubicaciones) per.getUbicacionesId();
        try {
            if (padre != null && padre.getId() != null && padre.getId() != 0) {
                obj.setUbicacionPadre(castEntidadNegocioAseg(padre));
            }
        } catch (Exception e) {
            obj.setUbicacionPadre(null);
        }
        obj.setTipo(per.getTipo());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        obj.setPrefijo(per.getPrefijo());
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static Ubicaciones castNegocioEntidad(Ubicacion obj) {
        Ubicaciones per = new Ubicaciones();
        per.setId(obj.getId());
        per.setUbicacionesId(obj.getUbicacionPadre() != null ? castNegocioEntidad(obj.getUbicacionPadre()) : null);
        per.setTipo(obj.getTipo());
        per.setNombre(obj.getNombre());
        per.setDescripcion(obj.getDescripcion());
        per.setPrefijo(obj.getPrefijo());
        //Auditoria
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());        
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        return per;
    }
    
    /**
     * Método para consultar la lista de municipios segun su idpadre y que apliquen cobertura
     * @param idPadre
     * @return
     * @throws Exception 
     */
    @Override
    public HashMap<Integer, Ubicacion> consultarMunicipiosSegunIdPadreCobertura(int idPadre) throws Exception {
        HashMap<Integer, Ubicacion> listCiudades = new HashMap();
        String strQuery = "FROM Ubicaciones u"
                + " WHERE u.tipo = "+Ubicacion.TIPO_MUNICIPIO
                + " AND u.ubicacionesId.id = " + idPadre
                + " AND u.cobertura = 1"
                + " ORDER BY u.nombre ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<Ubicaciones> list = query.getResultList();
            for (Ubicaciones obj : list) {
                Ubicacion _municipio = castEntidadNegocio(obj);
                listCiudades.put(_municipio.getId(),_municipio);
            }
        } catch (NoResultException e) {
            listCiudades = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listCiudades;
    }
    
        /**
     * Metodo que permite encontrar listado municipios dado un padre y que apliquen cobertura
     * @param idPadre
     * @return
     * @throws java.lang.Exception
     */
    @Override
    public List<Ubicacion> consultarHijosSegunIdPadreCobertura(int idPadre) throws Exception {
        List<Ubicacion> listResult = new ArrayList();
        String strQuery = "FROM Ubicaciones u"
                + " WHERE u.ubicacionesId.id = " + idPadre
                + " AND u.cobertura = 1"
                + " ORDER BY u.nombre ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<Ubicaciones> list = query.getResultList();
            for (Ubicaciones obj : list) {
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

}
