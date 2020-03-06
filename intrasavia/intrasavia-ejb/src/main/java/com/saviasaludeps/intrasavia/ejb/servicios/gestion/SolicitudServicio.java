/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.gestion;


import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import com.saviasaludeps.intrasavia.ejb.entidades.GpProyectos;
import com.saviasaludeps.intrasavia.ejb.entidades.GpSolicitudes;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.gestion.SolicitudRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(SolicitudRemoto.class)
@Local(SolicitudLocal.class)
public class SolicitudServicio extends GenericoServicio implements SolicitudLocal, SolicitudRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM GpProyectos p "
                    + "WHERE p.empresasId.id = :empresa_id ";
            if(paramConsulta.getAreaId() != null){
                strQuery += "AND p.areasId.id = " + paramConsulta.getAreaId() + " ";
            }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "nombre":
                            strQuery += "AND p.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "area.id":
                            strQuery += "AND p.areasId.id = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            strQuery += "AND p.personasId.id = " + e.getValue() + " ";
                            break;
                        case "proveedor.id":
                            strQuery += "AND p.proveedoresId.id = " + e.getValue() + " ";
                            break;
                        case "contrato":
                            strQuery += "AND p.contrato = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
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
    public List<Solicitud> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Solicitud> listResult = new ArrayList();
        try {
            String strQuery = "FROM GpProyectos p "
                    + "WHERE p.empresasId.id = :empresa_id ";            
            if(paramConsulta.getAreaId() != null){
                strQuery += "AND p.areasId.id = " + paramConsulta.getAreaId() + " ";
            }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "nombre":
                            strQuery += "AND p.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "area.id":
                            strQuery += "AND p.areasId.id = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            strQuery += "AND p.personasId.id = " + e.getValue() + " ";
                            break;
                        case "proveedor.id":
                            strQuery += "AND p.proveedoresId.id = " + e.getValue() + " ";
                            break;
                        case "contrato":
                            strQuery += "AND p.contrato = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "p." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "p.nombre ASC";
            }
            List<GpSolicitudes> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (GpSolicitudes per : list) {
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
    public Solicitud consultar(int id) throws Exception {
        Solicitud objRes = null;
        try {
            objRes = castEntidadNegocio((GpSolicitudes) getEntityManager().find(GpSolicitudes.class, id));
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
    public int insertar(Solicitud obj) throws Exception {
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
    public void actualizar(Solicitud obj) throws Exception {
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
    public Solicitud eliminar(int id) throws Exception {
        Solicitud obj = null;
        try {
            GpSolicitudes ent = getEntityManager().find(GpSolicitudes.class, id);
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
    public List<Solicitud> consultarTodos(int empresaId, Integer usuarioId) throws Exception {
        List<Solicitud> listResult = new ArrayList();
        try {
            
            String strQuery = "FROM GpProyectos p "
                    + "WHERE p.empresasId.id = :empresa_id ";
            if (usuarioId != null) {
                strQuery += "AND p.personasId.usuariosId.id = :usuario_id ";
            }
            strQuery += "ORDER BY p.nombre ASC";
                   
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("empresa_id", empresaId);
            if (usuarioId != null) {
                query.setParameter("usuario_id", usuarioId);
            }
            List<GpSolicitudes> list = query.getResultList();
            for (GpSolicitudes per : list) {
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
    
     

    public static Solicitud castEntidadNegocio(GpSolicitudes per) {
        Solicitud obj = new Solicitud();
      
        return obj;
    }
    
    public static GpSolicitudes castNegocioEntidad(Solicitud obj) {
        GpSolicitudes per = new GpSolicitudes();
        
        return per;
    }

}
