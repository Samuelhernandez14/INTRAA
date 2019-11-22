/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.administracion;

import com.saviasaludeps.intrasavia.dominio.administracion.Perfil;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.negocio.administracion.PerfilRemoto;
import com.saviasaludeps.intrasavia.ejb.entidades.Perfiles;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(PerfilRemoto.class)
public class PerfilServicio extends GenericoServicio implements PerfilRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM Perfiles p "
                    + "WHERE 1 = 1 ";
//                    + "WHERE p.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "nombre":
                            strQuery += "AND p.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "activo":
                            strQuery += "AND p.activo = " + (String) e.getValue() + " ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    //                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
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
    public List<Perfil> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Perfil> listResult = new ArrayList();
        try {
            String strQuery = "FROM Perfiles p "
                    + "WHERE 1 = 1 ";
//                    + "WHERE p.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "nombre":
                            strQuery += "AND p.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "activo":
                            strQuery += "AND p.activo = " + (String) e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "p." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "p.nombre ASC ";
            }
            List<Perfiles> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    //                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (Perfiles per : list) {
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
    public Perfil consultar(int id) throws Exception {
        Perfil objRes = null;
        try {
            objRes = castEntidadNegocio((Perfiles) getEntityManager().find(Perfiles.class, id));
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
    public int insertar(Perfil _obj) throws Exception {
        int _id = 0;
        try {
            _id = (int) getEntityManager().merge(castNegocioEntidad(_obj)).getId();
            _obj.setId(_id);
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
    public void actualizar(Perfil _obj) throws Exception {
        try {
            getEntityManager().merge(castNegocioEntidad(_obj));
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public Perfil eliminar(int id) throws Exception {
        Perfil _obj = null;
        try {
            Perfiles _per = getEntityManager().find(Perfiles.class, id);
            if (_per != null) {
                _obj = castEntidadNegocio(_per);
                getEntityManager().remove(_per);
            }
        } catch (NoResultException e) {
            _obj = null;
        } catch (Exception e) {
            Exception(ELIMINAR, e);
        } finally {
            cerrarEntityManager();
        }
        return _obj;
    }

    @Override
    public List<Perfil> consultarTodos() throws Exception {
        List<Perfil> listResult = new ArrayList();
        String strQuery = "FROM Perfiles";
        try {
            javax.persistence.Query query = getEntityManager().createQuery(strQuery);
            List<Perfiles> list = query.getResultList();
            for (Perfiles _obj : list) {
                listResult.add(castEntidadNegocio(_obj));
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

    public static Perfil castEntidadNegocio(Perfiles _per) {
        Perfil _obj = new Perfil();
        if (_per != null) {
            _obj.setId(_per.getId());
            _obj.setNombre(_per.getNombre());
            _obj.setDescripcion(_per.getDescripcion());
            _obj.setActivo(_per.getActivo());
            //Auditoria
            _obj.setUsuarioCrea(_per.getUsuarioCrea());
            _obj.setTerminalCrea(_per.getTerminalCrea());
            _obj.setFechaHoraCrea(_per.getFechaHoraCrea());
            _obj.setUsuarioModifica(_per.getUsuarioModifica());
            _obj.setTerminalModifica(_per.getTerminalModifica());
            _obj.setFechaHoraModifica(_per.getFechaHoraModifica());
        } else {
            _obj.setId(0);
        }
        return _obj;
    }

    public static Perfiles castNegocioEntidad(Perfil _obj) {
        Perfiles _per = new Perfiles();
        _per.setId(_obj.getId());
        _per.setNombre(_obj.getNombre());
        _per.setDescripcion(_obj.getDescripcion());
        _per.setActivo(_obj.isActivo());
        //Auditoria
        _per.setUsuarioCrea(_obj.getUsuarioCrea());
        _per.setTerminalCrea(_obj.getTerminalCrea());
        _per.setFechaHoraCrea(_obj.getFechaHoraCrea());
        _per.setUsuarioModifica(_obj.getUsuarioModifica());
        _per.setTerminalModifica(_obj.getTerminalModifica());
        _per.setFechaHoraModifica(_obj.getFechaHoraModifica());
        return _per;
    }

}
