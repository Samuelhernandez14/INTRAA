/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.gestion.ContratoSupervision;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.ejb.entidades.PcContratoSupervisiones;
import com.saviasaludeps.intrasavia.ejb.entidades.PcContratos;
import com.saviasaludeps.intrasavia.ejb.entidades.Personas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import com.saviasaludeps.intrasavia.negocio.gestion.ContratoSupervisionRemoto;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(ContratoSupervisionRemoto.class)
@Local(ContratoSupervisionLocal.class)
public class ContratoSupervisionServicio extends GenericoServicio implements ContratoSupervisionLocal, ContratoSupervisionRemoto {

//    @Override
//    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
//        int cant = 0;
//        try {
//            String strQuery = "SELECT COUNT(s) FROM PcContratoSupervisiones s "
//                    + "WHERE s.tareasId.id = :tarea_id ";
//            strQuery += "AND s.personasId.id = :persona_id ";
//            cant = (int) (long) getEntityManager().createQuery(strQuery)
//                    .setParameter("tarea_id", paramConsulta.getPadreId())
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
//    public List<ContratoSupervision> consultarLista(ParamConsulta paramConsulta) throws Exception {
//        List<ContratoSupervision> listResult = new ArrayList();
//        try {
//            String strQuery = "FROM PcContratoSupervisiones s "
//                    + "WHERE s.tareasId.id = :tarea_id ";
//            strQuery += "AND s.personasId.id = :persona_id ";
//            strQuery += "ORDER BY ";
//            if (paramConsulta.getOrden() != null) {
//                strQuery += "s." + paramConsulta.getOrden() + " "
//                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
//            } else {
//                strQuery += "s.nombre ASC";
//            }
//            List<PcContratoSupervisiones> list = getEntityManager().createQuery(strQuery)
//                    .setFirstResult(paramConsulta.getPrimerRegistro())
//                    .setMaxResults(paramConsulta.getRegistrosPagina())
//                    .setParameter("proyecto_id", paramConsulta.getPadreId())
//                    .getResultList();
//            for (PcContratoSupervisiones per : list) {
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
//    public ContratoSupervision consultar(int id) throws Exception {
//        ContratoSupervision objRes = null;
//        try {
//            objRes = castEntidadNegocio((PcContratoSupervisiones) getEntityManager().find(PcContratoSupervisiones.class, id));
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
//    public int insertar(ContratoSupervision obj) throws Exception {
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
//    public void actualizar(ContratoSupervision obj) throws Exception {
//        try {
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
//    public ContratoSupervision eliminar(int id) throws Exception {
//        ContratoSupervision obj = null;
//        try {
//            PcContratoSupervisiones ent = getEntityManager().find(PcContratoSupervisiones.class, id);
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
//    public List<ContratoSupervision> consultarTodas(int proyectoId) throws Exception {
//        List<ContratoSupervision> listResult = new ArrayList();
//        try {
//            String strQuery = "FROM PcContratoSupervisiones s "
//                    + "WHERE s.proyectosId.id = :proyecto_id "
//                    + "ORDER BY s.nombre ASC";
//            List<PcContratoSupervisiones> list = getEntityManager().createQuery(strQuery)
//                    .setParameter("proyecto_id", proyectoId)
//                    .getResultList();
//            for (PcContratoSupervisiones per : list) {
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
//    public static ContratoSupervision castEntidadNegocio(PcContratoSupervisiones per) {
//        ContratoSupervision obj = new ContratoSupervision();
//        obj.setId(per.getId());
//        Proveedor proveedor = new Proveedor(per.getPcContratosId().getProveedoresId().getId(), per.getPcContratosId().getProveedoresId().getRazonSocial(), per.getPcContratosId().getProveedoresId().getNombreComercial());
//        obj.setContrato(new Contrato(per.getPcContratosId().getId(), proveedor, per.getPcContratosId().getNumero(), per.getPcContratosId().getTipoContrato()));
//        obj.setPersona(new Persona(per.getPersonasId().getId(), per.getPersonasId().getNombreCompleto()));
//        obj.setPeriodo(per.getPeriodo());
//        obj.setDescripcion(per.getDescripcion());
//        obj.setAdjunto(per.getAdjunto());
//        //Auditoría
//        obj.setUsuarioCrea(per.getUsuarioCrea());
//        obj.setTerminalCrea(per.getTerminalCrea());
//        obj.setFechaHoraCrea(per.getFechaHoraCrea());
//        obj.setUsuarioModifica(per.getUsuarioModifica());
//        obj.setTerminalModifica(per.getTerminalModifica());
//        obj.setFechaHoraModifica(per.getFechaHoraModifica());
//        return obj;
//    }
//
//    public static PcContratoSupervisiones castNegocioEntidad(ContratoSupervision obj) {
//        PcContratoSupervisiones per = new PcContratoSupervisiones();
//        per.setId(obj.getId());
//        per.setPcContratosId(new PcContratos(obj.getContrato().getId()));
//        per.setPersonasId(new Personas(obj.getPersona().getId()));
//        per.setPeriodo(obj.getPeriodo());
//        per.setDescripcion(obj.getDescripcion());
//        per.setAdjunto(obj.getAdjunto());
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
