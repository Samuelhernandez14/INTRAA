/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadores;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PrestadoresRemoto;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(PrestadoresRemoto.class)
public class PrestadoresServicio extends GenericoServicio implements PrestadoresRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        int i=0;
        try {
            String strQuery = "SELECT COUNT(p) FROM CntPrestadores p ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "codigoMinSalud":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.codigoMinSalud LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "tipoDocumento":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.tipoDocumento LIKE '%" + e.getValue() + "%' ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    //.setParameter("empresa_id", paramConsulta.getEmpresaId())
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
    public List<CntPrestadores> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<CntPrestadores> listResult = new ArrayList();
        int i = 0;
        try {
            String strQuery = "FROM CntPrestadores p ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "codigoMinSalud":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.codigoMinSalud LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "tipoDocumento":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.tipoDocumento LIKE '%" + e.getValue() + "%' ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "p." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "p.id DESC";
            }
            List<com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    //.setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores per : list) {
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
    public CntPrestadores consultar(int id) throws Exception {
        CntPrestadores objRes = null;
        try {
            objRes = castEntidadNegocio((com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores) getEntityManager().find(com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores.class, id));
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
    public int insertar(CntPrestadores obj) throws Exception {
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
    public void actualizar(CntPrestadores obj) throws Exception {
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
    public CntPrestadores eliminar(int id) throws Exception {
        CntPrestadores obj = null;
        try {
            com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores ent = getEntityManager().find(com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores.class, id);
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
    public List<CntPrestadores> consultarTodos() throws Exception {
        List<CntPrestadores> listResult = new ArrayList();
        try {
            String strQuery = "FROM CntPrestadores p "
                    + "ORDER BY p.fechaHoraCrea DESC";
            List<com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores per : list) {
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

    public static CntPrestadores castEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores per) {
        CntPrestadores obj = new CntPrestadores();
        obj.setId(per.getId());
        
        return obj;
    }

    public static com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores castNegocioEntidad(CntPrestadores obj) {
        com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores per = new com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores();
        per.setId(obj.getId());
                
        return per;
    }
    
    //funciones utliidad
    
    public String retornarConector(int i) {
        if (i == 0) {
            return "WHERE ";
        } else {
            return "AND ";
        }
    }

    @Override
    public List<CntPrestadorSedes> consultarListaSedes(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}
