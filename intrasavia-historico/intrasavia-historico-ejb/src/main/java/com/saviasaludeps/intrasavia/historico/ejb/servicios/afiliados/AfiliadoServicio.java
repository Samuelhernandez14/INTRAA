/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.afiliados;

import com.saviasaludeps.intrasavia.historico.ejb.servicios.recobros.*;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.ReConciliacionRecobro;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliado;
import com.saviasaludeps.intrasavia.dominio.historico.ReRecobro;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.ReConciliacionRecobros;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.ReConciliacionRecobrosDetalles;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.ReRecobros;
import com.saviasaludeps.intrasavia.negocio.historico.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.historico.RecobroRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author Fabian Coronel
 */
@Stateless
@Remote(AfiliadoRemoto.class)
@Local(AfiliadoLocal.class)
public class AfiliadoServicio extends GenericoServicio implements AfiliadoLocal, AfiliadoRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(a) FROM AfAfiliado a "
                    + "WHERE 1 = 1 ";
             if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numConciliacion":
                            strQuery += "AND rd.numConciliacion = '" + (String) e.getValue() + "' ";
                            break;
                        case "reConciliacionRecobro.razonSocial":
                            strQuery += "AND rd.idReConciliacionRecobro.razonSocial LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numRadica":
                            strQuery += "AND rd.numRadica LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numFactura":
                            strQuery += "AND rd.numFactura LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "reConciliacionRecobro.nomUsuario":
                            strQuery += "AND rd.idReConciliacionRecobro.nomUsuario = " + (String) e.getValue() + " ";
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
    public List<AfAfiliado> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<AfAfiliado> listResult = new ArrayList();
        try {
            String strQuery = "FROM AfAfiliado a "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numConciliacion":
                            strQuery += "AND rd.numConciliacion = '" + (String) e.getValue() + "' ";
                            break;
                        case "reConciliacionRecobro.razonSocial":
                            strQuery += "AND rd.idReConciliacionRecobro.razonSocial LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numRadica":
                            strQuery += "AND rd.numRadica LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numFactura":
                            strQuery += "AND rd.numFactura LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "reConciliacionRecobro.nomUsuario":
                            strQuery += "AND rd.idReConciliacionRecobro.nomUsuario = " + (String) e.getValue() + " ";
                            break;
                    }
                }
            }
            //strQuery += "ORDER BY rd.numConciliacion DESC ";
            List<ReConciliacionRecobrosDetalles> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (ReConciliacionRecobrosDetalles conciliacionRecobros : list) {
                conciliacionRecobros.getIdReConciliacionRecobro().toString();
                listResult.add(castEntidadNegocio(conciliacionRecobros));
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
    public AfAfiliado consultar(int id) throws java.lang.Exception {
        AfAfiliado objRes = null;
        try {
            objRes = castEntidadNegocio((ReConciliacionRecobrosDetalles) getEntityManager().find(ReConciliacionRecobrosDetalles.class, id));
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
    public int insertar(AfAfiliado obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void actualizar(AfAfiliado obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public AfAfiliado eliminar(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<AfAfiliado> consultarTodos(int empresaId) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
    public static AfAfiliado castEntidadNegocio(ReConciliacionRecobrosDetalles ent) {
        AfAfiliado obj = new AfAfiliado();
        
        return obj;
    }

    public static ReConciliacionRecobrosDetalles castNegocioEntidad(AfAfiliado obj) {
        ReConciliacionRecobrosDetalles per = new ReConciliacionRecobrosDetalles();
        return per;
    }
}
