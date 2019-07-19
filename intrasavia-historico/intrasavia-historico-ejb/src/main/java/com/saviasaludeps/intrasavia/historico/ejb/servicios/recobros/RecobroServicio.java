/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.recobros;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.recobro.ReConciliacionRecobro;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.ReConciliacionRecobros;
import com.saviasaludeps.intrasavia.negocio.historico.recobro.RecobroRemoto;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author Fabian Coronel
 */
@Stateless
@Remote(RecobroRemoto.class)
@Local(RecobroLocal.class)
public class RecobroServicio extends GenericoServicio implements RecobroLocal, RecobroRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(s) FROM ReConciliacionRecobros r ";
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
    public List<ReConciliacionRecobro> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<ReConciliacionRecobro> listResult = new ArrayList();
        try {
            String strQuery = "FROM ReConciliacionRecobros r ";
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "r." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "r.numConciliacion DESC";
            }
            List<ReConciliacionRecobros> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (ReConciliacionRecobros per : list) {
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
    public ReConciliacionRecobro consultar(int id) throws java.lang.Exception {
        ReConciliacionRecobro objRes = null;
        try {
            objRes = castEntidadNegocio((ReConciliacionRecobros) getEntityManager().find(ReConciliacionRecobros.class, id));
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
    public int insertar(ReConciliacionRecobro obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void actualizar(ReConciliacionRecobro obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public ReConciliacionRecobro eliminar(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<ReConciliacionRecobro> consultarTodos(int empresaId) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
    public static ReConciliacionRecobro castEntidadNegocio(ReConciliacionRecobros per) {
        ReConciliacionRecobro obj = new ReConciliacionRecobro(per.hashCode());
        return obj;
    }

    public static ReConciliacionRecobros castNegocioEntidad(ReConciliacionRecobro obj) {
        ReConciliacionRecobros per = new ReConciliacionRecobros(obj.hashCode());
        return per;
    }
}
