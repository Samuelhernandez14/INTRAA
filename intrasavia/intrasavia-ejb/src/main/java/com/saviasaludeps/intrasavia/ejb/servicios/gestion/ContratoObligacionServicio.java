/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.gestion.ContratoObligacion;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.ejb.entidades.PcContratoObligaciones;
import com.saviasaludeps.intrasavia.ejb.entidades.PcContratos;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import com.saviasaludeps.intrasavia.negocio.gestion.ContratoObligacionRemoto;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(ContratoObligacionRemoto.class)
@Local(ContratoObligacionLocal.class)
public class ContratoObligacionServicio extends GenericoServicio implements ContratoObligacionLocal, ContratoObligacionRemoto {
    
//    @Override
//    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
//        int cant = 0;
//        try {
//            String strQuery = "SELECT COUNT(o) FROM PcContratoObligaciones o "
//                    + "WHERE o.proyectosId.id = :proyecto_id ";
//            if (paramConsulta.getFiltros() != null) {
//                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
//                    switch ((String) e.getKey()) {
//                        case "nombre":
//                            strQuery += "AND o.nombre LIKE '" + (String) e.getValue() + "%' ";
//                            break;
//                    }
//                }
//            }
//            cant = (int) (long) getEntityManager().createQuery(strQuery)
//                    .setParameter("proyecto_id", paramConsulta.getPadreId())
//                    .getSingleResult();
//        } catch (NoResultException e) {
//            cant = 0;
//        } catch (Exception e) {
//            Exception(CONSULTAR_TODOS, e);
//        } finally {
//            cerrarEntityManager();
//        }
//        return cant;
//    }
//
//    @Override
//    public List<ContratoObligacion> consultarLista(ParamConsulta paramConsulta) throws Exception {
//        List<ContratoObligacion> listResult = new ArrayList();
//        try {
//            String strQuery = "FROM PcContratoObligaciones o "
//                    + "WHERE o.proyectosId.id = :proyecto_id ";
//            if (paramConsulta.getFiltros() != null) {
//                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
//                    switch ((String) e.getKey()) {
//                        case "nombre":
//                            strQuery += "AND o.nombre LIKE '" + (String) e.getValue() + "%' ";
//                            break;
//                    }
//                }
//            }
//            strQuery += "ORDER BY ";
//            if (paramConsulta.getOrden() != null) {
//                strQuery += "o." + paramConsulta.getOrden() + " "
//                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
//            } else {
//                strQuery += "o.nombre ASC";
//            }
//            List<PcContratoObligaciones> list = getEntityManager().createQuery(strQuery)
//                    .setFirstResult(paramConsulta.getPrimerRegistro())
//                    .setMaxResults(paramConsulta.getRegistrosPagina())
//                    .setParameter("proyecto_id", paramConsulta.getPadreId())
//                    .getResultList();
//            for (PcContratoObligaciones per : list) {
//                listResult.add(castEntidadNegocio(per));
//            }
//        } catch (NoResultException e) {
//            listResult = new ArrayList();
//        } catch (Exception e) {
//            Exception(CONSULTAR_TODOS, e);
//        } finally {
//            cerrarEntityManager();
//        }
//        return listResult;
//    }
//    
//    @Override
//    public ContratoObligacion consultar(int id) throws Exception {
//        ContratoObligacion objRes = null;
//        try {
//            objRes = castEntidadNegocio((PcContratoObligaciones) getEntityManager().find(PcContratoObligaciones.class, id));
//        } catch (NoResultException e) {
//            objRes = null;
//        } catch (Exception e) {
//            Exception(CONSULTAR, e);
//        } finally {
//            cerrarEntityManager();
//        }
//        return objRes;
//    }
//
//    @Override
//    public int insertar(ContratoObligacion obj) throws Exception {
//        int _id = 0;
//        try {
//            _id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
//            obj.setId(_id);
//        } catch (NoResultException e) {
//            _id = 0;
//        } catch (Exception e) {
//            Exception(INSERTAR, e);
//        } finally {
//            cerrarEntityManager();
//        }
//        return _id;
//    }
//
//    @Override
//    public void actualizar(ContratoObligacion obj) throws Exception{
//        try{
//            getEntityManager().merge(castNegocioEntidad(obj));
//        } catch (NoResultException e) {
//            
//        } catch (Exception e) {
//            Exception(ACTUALIZAR, e);
//        } finally {
//            cerrarEntityManager();
//        }
//    }
//
//    @Override
//    public ContratoObligacion eliminar(int id) throws Exception {
//        ContratoObligacion obj = null;
//        try {
//            PcContratoObligaciones ent = getEntityManager().find(PcContratoObligaciones.class, id);
//            if (ent != null) {
//                obj = castEntidadNegocio(ent);
//                getEntityManager().remove(ent);
//            }
//        } catch (NoResultException e) {
//            obj = null;
//        } catch (Exception e) {
//            Exception(ELIMINAR, e);
//        } finally {
//            cerrarEntityManager();
//        }
//        return obj;
//    }
//    
//    @Override
//    public List<ContratoObligacion> consultarTodas(int proyectoId) throws Exception {
//        List<ContratoObligacion> listResult = new ArrayList();
//        try {
//            String strQuery = "FROM PcContratoObligaciones o "
//                    + "WHERE o.proyectosId.id = :proyecto_id "
//                    + "ORDER BY o.nombre ASC";
//            List<PcContratoObligaciones> list = getEntityManager().createQuery(strQuery)
//                    .setParameter("proyecto_id", proyectoId)
//                    .getResultList();
//            for (PcContratoObligaciones per : list) {
//                listResult.add(castEntidadNegocio(per));
//            }
//        } catch (NoResultException e) {
//            listResult = new ArrayList();
//        } catch (Exception e) {
//            Exception(CONSULTAR_TODOS, e);
//        } finally {
//            cerrarEntityManager();
//        }
//        return listResult;
//    }
//
//    public static ContratoObligacion castEntidadNegocio(PcContratoObligaciones per){
//        ContratoObligacion obj = new ContratoObligacion();
//        obj.setId(per.getId());
//        Proveedor proveedor = new Proveedor(per.getPcContratosId().getProveedoresId().getId(), per.getPcContratosId().getProveedoresId().getRazonSocial(), per.getPcContratosId().getProveedoresId().getNombreComercial());
//        obj.setContrato(new Contrato(per.getPcContratosId().getId(), proveedor, per.getPcContratosId().getNumero(), per.getPcContratosId().getTipoContrato()));
//        obj.setNombre(per.getNombre());
//        obj.setDescripcion(per.getDescripcion());
//        //Auditoría
//        obj.setUsuarioCrea(per.getUsuarioCrea());
//        obj.setTerminalCrea(per.getTerminalCrea());
//        obj.setFechaHoraCrea(per.getFechaHoraCrea());
//        obj.setUsuarioModifica(per.getUsuarioModifica());
//        obj.setTerminalModifica(per.getTerminalModifica());
//        obj.setFechaHoraModifica(per.getFechaHoraModifica());
//        return obj;
//    }    
//    public static PcContratoObligaciones castNegocioEntidad(ContratoObligacion obj){
//        PcContratoObligaciones per = new PcContratoObligaciones();
//        per.setId(obj.getId());
//        per.setPcContratosId(new PcContratos(obj.getContrato().getId()));
//        per.setNombre(obj.getNombre());
//        per.setDescripcion(obj.getDescripcion());
//        //Auditoria
//        per.setUsuarioCrea(obj.getUsuarioCrea());
//        per.setTerminalCrea(obj.getTerminalCrea());
//        per.setFechaHoraCrea(obj.getFechaHoraCrea());        
//        per.setUsuarioModifica(obj.getUsuarioModifica());
//        per.setTerminalModifica(obj.getTerminalModifica());
//        per.setFechaHoraModifica(obj.getFechaHoraModifica());
//        return per;
//    }
    
}
