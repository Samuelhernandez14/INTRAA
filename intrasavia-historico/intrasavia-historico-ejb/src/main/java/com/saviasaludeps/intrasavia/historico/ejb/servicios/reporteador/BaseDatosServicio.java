/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.reporteador;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.ejb.entidades.BasesDatos;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.reporteador.BaseDatosRemoto;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(BaseDatosRemoto.class)
@Local(BaseDatosLocal.class)
public class BaseDatosServicio extends GenericoServicio implements BaseDatosLocal, BaseDatosRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(bd) FROM BasesDatos bd ";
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
    public List<BaseDatos> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<BaseDatos> listResult = new ArrayList();
        try {
            String strQuery = "FROM BasesDatos bd "
                    + "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "bd." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "bd.fechaHoraCrea DESC";
            }
            List<BasesDatos> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (BasesDatos per : list) {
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
    public BaseDatos consultar(int id) throws Exception {
        BaseDatos objRes = null;
        try {
            objRes = castEntidadNegocio((BasesDatos) getEntityManager().find(BasesDatos.class, id));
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
    public int insertar(BaseDatos obj) throws Exception {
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
    public void actualizar(BaseDatos obj) throws Exception {
        try {
            getEntityManager().merge(castNegocioEntidad(obj));
        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public BaseDatos eliminar(int id) throws Exception {
        BaseDatos obj = null;
        try {
            BasesDatos ent = getEntityManager().find(BasesDatos.class, id);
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
    public List<BaseDatos> consultarTodas() throws Exception {
        List<BaseDatos> listResult = new ArrayList();
        try {
            String strQuery = "FROM BasesDatos bd "
                    + "ORDER BY bd.nombre ASC";
            List<BasesDatos> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (BasesDatos per : list) {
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

    public static BaseDatos castEntidadNegocio(BasesDatos per) {
        BaseDatos obj = new BaseDatos();
        obj.setId(per.getId());
        obj.setUsuario(per.getUsuario());
        obj.setContrasena(per.getContrasena());
        obj.setCadena(per.getCadena());
        obj.setNombre(per.getNombre());
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static BasesDatos castNegocioEntidad(BaseDatos obj) {
        BasesDatos per = new BasesDatos();
        per.setId(obj.getId());        
        per.setUsuario(obj.getUsuario());
        per.setContrasena(obj.getContrasena());
        per.setCadena(obj.getCadena());
        per.setNombre(obj.getNombre());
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
