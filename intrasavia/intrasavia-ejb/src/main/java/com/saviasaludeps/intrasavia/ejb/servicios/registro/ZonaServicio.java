/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.registro;

import com.saviasaludeps.intrasavia.dominio.administracion.Empresa;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Sede;
import com.saviasaludeps.intrasavia.ejb.entidades.Empresas;
import com.saviasaludeps.intrasavia.ejb.entidades.Sedes;
import com.saviasaludeps.intrasavia.ejb.entidades.Zonas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.dominio.registro.Zona;
import com.saviasaludeps.intrasavia.negocio.registro.ZonaRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(ZonaRemoto.class)
@Local(ZonaLocal.class)
public class ZonaServicio extends GenericoServicio implements ZonaLocal, ZonaRemoto {
    
    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(z) FROM Zonas z "
                    + "WHERE z.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "sede.id":
                            strQuery += "AND z.sedesId.id = " + e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND z.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "activo":
                            strQuery += "AND z.activo = " + (String) e.getValue() + " ";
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
    public List<Zona> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Zona> listResult = new ArrayList();
        try {
            String strQuery = "FROM Zonas z "
                    + "WHERE z.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "sede.id":
                            strQuery += "AND z.sedesId.id = " + e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND z.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "activo":
                            strQuery += "AND z.activo = " + (String) e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "z." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "z.nombre ASC";
            }
            List<Zonas> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (Zonas per : list) {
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
    public Zona consultar(int id) throws Exception {
        Zona objRes = null;
        try {
            objRes = castEntidadNegocio((Zonas) getEntityManager().find(Zonas.class, id));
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
    public int insertar(Zona obj) throws Exception {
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
    public void actualizar(Zona obj) throws Exception{
        try{
            getEntityManager().merge(castNegocioEntidad(obj));
        } catch (NoResultException e) {
            
        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public Zona eliminar(int id) throws Exception {
        Zona obj = null;
        try {
            Zonas ent = getEntityManager().find(Zonas.class, id);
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
    public List<Zona> consultarTodas(int empresaId) throws Exception {
        List<Zona> listResult = new ArrayList();
        try {
            String strQuery = "FROM Zonas z "
                    + "WHERE z.empresasId.id = :empresa_id "
                    + "ORDER BY z.nombre ASC";
            List<Zonas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("empresa_id", empresaId)
                    .getResultList();
            for (Zonas per : list) {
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
    public List<Zona> consultarTodasPorSede(int empresaId, int sedeId) throws Exception {
        List<Zona> listResult = new ArrayList();
        try {
            String strQuery = "FROM Zonas z "
                    + "WHERE z.empresasId.id = :empresa_id "
                    + "AND z.sedesId.id = :sede_id "
                    + "ORDER BY z.nombre ASC";
            List<Zonas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("empresa_id", empresaId)
                    .setParameter("sede_id", sedeId)
                    .getResultList();
            for (Zonas per : list) {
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
    public List<Zonas> consultarPorAlerta(EntityManager em, int alertaId) throws Exception {
        List<Zonas> listResult = new ArrayList();
        try {
            String strQuery = "SELECT z FROM AlertasRelaciones a "
                    + "INNER JOIN a.zonasId z "
                    + "WHERE a.alertasId.id = :alerta_id "
                    + "AND z.activo = TRUE "
                    + "ORDER BY z.nombre ASC";
            listResult = em.createQuery(strQuery)
                    .setParameter("alerta_id", alertaId)
                    .getResultList();            
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
//            cerrarEntityManager();
        }
        return listResult;
    }

    public static Zona castEntidadNegocio(Zonas per){
        Zona obj = new Zona();
        obj.setEmpresa(new Empresa(per.getEmpresasId().getId()));
        obj.setSede(new Sede(per.getSedesId().getId(), per.getSedesId().getNombre(), per.getSedesId().getDescripcion()));
        obj.setId(per.getId());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }    
    public static Zonas castNegocioEntidad(Zona obj){
        Zonas per = new Zonas();
        per.setEmpresasId(new Empresas(obj.getEmpresa().getId()));
        per.setSedesId(new Sedes(obj.getSede().getId()));
        per.setId(obj.getId());
        per.setNombre(obj.getNombre());
        per.setDescripcion(obj.getDescripcion());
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
