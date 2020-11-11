/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.especial;

import com.saviasaludeps.intrasavia.dominio.especial.PeCarga;
import com.saviasaludeps.intrasavia.dominio.especial.PeIpsPrograma;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.PeCargas;
import com.saviasaludeps.intrasavia.ejb.entidades.PeIpsProgramas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.especial.PeCargaMasivaRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author Jaime Andres Olarte
 */
@Stateless
@Remote(PeCargaMasivaRemoto.class)
@Local(PeCargaMasivaLocal.class)
public class PeCargaMasivaServicio extends GenericoServicio implements PeCargaMasivaRemoto,PeCargaMasivaLocal  {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM PeCargas p "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = " + e.getValue() + " ";
                            break;
                        case "archivo":
                            strQuery += "AND p.archivo LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "estado":
                            strQuery += "AND p.estado = " +  e.getValue() + " ";
                            break;
                        case "fechaHoraInicio":
                            strQuery += "AND p.fechaHoraInicio = '" + e.getValue().toString() + "' ";
                            break;
                        case "usuarioCrea":
                            strQuery += "AND p.usuarioCrea = '" + (String) e.getValue() + "' ";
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
    public List<PeCarga> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<PeCarga> listResult = new ArrayList();
        int i = 0;
        try {
            String strQuery = "FROM PeCargas p "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = " + e.getValue() + " ";
                            break;
                        case "archivo":
                            strQuery += "AND p.archivo LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "estado":
                            strQuery += "AND p.estado = " +  e.getValue() + " ";
                            break;
                        case "fechaHoraInicio":
                            strQuery += "AND p.fechaHoraInicio = '" + e.getValue().toString() + "' ";
                            break;
                        case "usuarioCrea":
                            strQuery += "AND p.usuarioCrea = '" + (String) e.getValue() + "' ";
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
            List<PeCargas> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (PeCargas per : list) {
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
    public int insertar(PeCarga obj) throws Exception {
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
    public void actualizar(PeCarga obj) throws Exception {
        try {
            String sql = "UPDATE PeCargas SET nombre = :nombre, "
                    + "ruta = :ruta, "
                    + "archivo = :archivo, "
                    + "estado = :estado, "
                    + "registros = :registros, "
                    + "exitosos = :exitosos, "
                    + "fallidos = :fallidos, "
                    + "detalle = :detalle, "
                    + "fechaHoraInicio = :fechaHoraInicio, "
                    + "fechaHoraFin = :fechaHoraFin, "
                    + "usuarioCrea = :usuarioCrea, "
                    + "terminalCrea = :terminalCrea, "
                    + "fechaHoraCrea = :fechaHoraCrea, "
                    + "peIpsProgramasId.id = :peIpsProgramasId, "
                    + "WHERE id = :id";
            
            Query query = getEntityManager().createQuery(sql);
            query.setParameter("nombre", obj.getNombre());
            query.setParameter("ruta", obj.getRuta());
            query.setParameter("archivo", obj.getArchivo());
            query.setParameter("estado", obj.getEstado());
            query.setParameter("registros", obj.getRegistros());
            query.setParameter("exitosos", obj.getExitosos());            
            query.setParameter("fallidos", obj.getFallidos());
            query.setParameter("fechaHoraInicio", obj.getFechaHoraInicio());
            query.setParameter("fechaHoraFin", obj.getFechaHoraFin());
            query.setParameter("usuarioCrea", obj.getUsuarioCrea());
            query.setParameter("terminalCrea", obj.getTerminalCrea());
            query.setParameter("fechaHoraCrea", obj.getFechaHoraCrea());
            query.setParameter("peIpsProgramasId", obj.getPeIpsPrograma().getId());
            query.setParameter("id", obj.getId());
            query.executeUpdate();
        } catch (NoResultException e) {
            
        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }
    
    @Override
    public PeCarga consultar(int id) throws Exception {
        PeCarga objResult = new PeCarga();
        
        try {
            objResult = castEntidadNegocio((PeCargas) getEntityManager().find(PeCargas.class, id));
        } catch (NoResultException e) {
            objResult = null;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        
        return objResult;
    }
    
    
    public static PeCarga castEntidadNegocio(PeCargas ent) {
        PeCarga obj = new PeCarga();
        
        obj.setArchivo(ent.getArchivo());
        obj.setDetalle(ent.getDetalle());
        obj.setEstado(ent.getEstado());
        obj.setExitosos(ent.getExitosos());
        obj.setFallidos(ent.getFallidos());
        obj.setFechaHoraCrea(ent.getFechaHoraCrea());
        obj.setFechaHoraFin(ent.getFechaHoraFin());
        obj.setFechaHoraInicio(ent.getFechaHoraInicio());
        obj.setId(ent.getId());
        obj.setNombre(ent.getNombre());        
        /*if(ent.getPeIpsProgramasId() != null) {
            obj.setPeIpsPrograma(new PeIpsPrograma(ent.getPeIpsProgramasId().getId()));
        }*/
        obj.setRegistros(ent.getRegistros());
        obj.setRuta(ent.getRuta());
        obj.setTerminalCrea(ent.getTerminalCrea());
        obj.setUsuarioCrea(ent.getUsuarioCrea());
        
        return obj;
    }
    
    public static PeCargas castNegocioEntidad(PeCarga obj) {
        PeCargas ent = new PeCargas();
        
        ent.setArchivo(ent.getArchivo());
        ent.setDetalle(ent.getDetalle());
        ent.setEstado(ent.getEstado());
        ent.setExitosos(ent.getExitosos());
        ent.setFallidos(ent.getFallidos());
        ent.setFechaHoraCrea(ent.getFechaHoraCrea());
        ent.setFechaHoraFin(ent.getFechaHoraFin());
        ent.setFechaHoraInicio(ent.getFechaHoraInicio());
        ent.setId(ent.getId());
        ent.setNombre(ent.getNombre());        
        /*if(obj.getPeIpsPrograma() != null) {
            ent.setPeIpsProgramasId(new PeIpsProgramas(obj.getPeIpsPrograma().getId()));
        }*/
        ent.setRegistros(ent.getRegistros());
        ent.setRuta(ent.getRuta());
        ent.setTerminalCrea(ent.getTerminalCrea());
        ent.setUsuarioCrea(ent.getUsuarioCrea());
        
        return ent;
    }
    
    
    
}
