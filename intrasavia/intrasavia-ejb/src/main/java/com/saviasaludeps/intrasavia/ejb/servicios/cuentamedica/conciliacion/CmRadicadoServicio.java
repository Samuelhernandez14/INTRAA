/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmConciliacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmRadicado;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.CmConciliaciones;
import com.saviasaludeps.intrasavia.ejb.entidades.CmGlosaRespuestas;
import com.saviasaludeps.intrasavia.ejb.entidades.CmRadicados;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmRadicadoRemoto;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author yjimenez
 */
@Stateless
@Remote(CmRadicadoRemoto.class)
@Local(CmRadicadoLocal.class)
public class CmRadicadoServicio extends GenericoServicio implements CmRadicadoLocal, CmRadicadoRemoto {

    @Override
    public CmRadicado consultar(int id) throws Exception {
        CmRadicado obj = null;
        try {
            CmRadicados per = (CmRadicados) getEntityManager().find(CmRadicados.class, id);
            obj = castEntidadNegocio(per);
        } catch (NoResultException e) {
            obj = null;
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return obj;
    }

    @Override
    public int insertar(CmRadicado obj) throws Exception {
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
    public void actualizar(CmRadicado obj) throws Exception {
        try {
            //obj.setId((int) getEntityManager().merge(castNegocioEntidad(obj)).getId()); 
            CmRadicados  cmRadicados =  castNegocioEntidad(obj);       
            String hql = "UPDATE CmRadicados SET"
                    + " radicado = :radicado,"
                    + " estadoRadicado = :estadoRadicado,"
                    + " usuarioCrea = :usuarioCrea,"
                    + " terminalCrea  = :terminalCrea,"
                    + " fechaHoraCrea = :fechaHoraCrea,"
                    + " cmConciliacionesId.id = :cmConciliacionesId,"
                    + " cmGlosaRespuestasId.id = :cmGlosaRespuestasId"
                    + " WHERE id = :id";
            
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("radicado", cmRadicados.getRadicado());
            query.setParameter("estadoRadicado", cmRadicados.getEstadoRadicado());
            query.setParameter("usuarioCrea", cmRadicados.getUsuarioCrea());
            query.setParameter("terminalCrea", cmRadicados.getTerminalCrea());
            query.setParameter("fechaHoraCrea", cmRadicados.getFechaHoraCrea());
            
            Integer idConciliacionMasiva = cmRadicados.getCmConciliacionesId() != null && 
                                    cmRadicados.getCmConciliacionesId().getId() != null ?  
                                    cmRadicados.getCmConciliacionesId().getId() : null;
               
            Integer idGlosaRespuesta = cmRadicados.getCmGlosaRespuestasId() != null && 
                                     cmRadicados.getCmGlosaRespuestasId().getId() != null ?  
                                     cmRadicados.getCmGlosaRespuestasId().getId() : null;
            
            query.setParameter("cmConciliacionesId", idConciliacionMasiva);
            query.setParameter("cmGlosaRespuestasId", idGlosaRespuesta);
            query.setParameter("id", cmRadicados.getId());
            query.executeUpdate();
            
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public CmRadicado eliminar(int id) throws Exception {
        CmRadicado obj = null;
        try {
            CmRadicados per = getEntityManager().find(CmRadicados.class, id);
            if (per != null) {
                obj = castEntidadNegocio(per);
                getEntityManager().remove(per);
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
    public int consultarCantidadRadicado(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            StringBuilder strQuery = new StringBuilder();
            strQuery.append("SELECT COUNT(cr) FROM CmRadicados cr WHERE 1 = 1 AND cr.estadoRadicado = '0'");
            if (paramConsulta.getFiltros() != null && !paramConsulta.getFiltros().isEmpty()) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery.append("AND cr.id = ");
                            strQuery.append(e.getValue());
                            strQuery.append(" ");
                            break;
                        case "radicado":
                            strQuery.append("AND cr.radicado = ");
                            strQuery.append(e.getValue());
                            strQuery.append(" ");
                            break;
                        case "usuario":
                            strQuery.append("AND cr.usuarioCrea LIKE '%");
                            strQuery.append(e.getValue());
                            strQuery.append("%' ");
                            break;
                        case "idConciliacionMasiva":
                            strQuery.append("AND cr.cmConciliacionesId.id  = ");
                            strQuery.append(e.getValue());
                            strQuery.append(" ");
                            break;
                        case "idGlosaRespuesta":
                            strQuery.append("AND cr.cmGlosaRespuestasId.id = ");
                            strQuery.append(e.getValue());
                            strQuery.append(" ");
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery.toString()).getSingleResult();
        } catch (NoResultException e) {
            cant = 0;
        } catch (NumberFormatException e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return cant;
    }
    

    public static CmRadicados castNegocioEntidad(CmRadicado obj) {
        CmRadicados per = new CmRadicados();
        per.setId(obj.getId());
        per.setEstadoRadicado(obj.getEstado_radicado());
        per.setRadicado(obj.getRadicado());
        if(obj.getCmConciliacion()!= null){
            per.setCmConciliacionesId(new CmConciliaciones(obj.getCmConciliacion().getId()));
        }
        if(obj.getCmGlosaRespuesta() != null){
           per.setCmGlosaRespuestasId(new CmGlosaRespuestas(obj.getCmGlosaRespuesta().getId()));
        }
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        return per;
    }

    private CmRadicado castEntidadNegocio(CmRadicados obj) {
        CmRadicado per = new CmRadicado();
        per.setId(obj.getId());
        per.setEstado_radicado(obj.getEstadoRadicado());
        per.setRadicado(obj.getRadicado());
        if(obj.getCmConciliacionesId() != null){
             per.setCmConciliacion(new CmConciliacion(obj.getCmConciliacionesId().getId()));
        }
       
        if(obj.getCmGlosaRespuestasId() != null){
            per.setCmGlosaRespuesta(new CmGlosaRespuesta(obj.getCmGlosaRespuestasId().getId()));
        }
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        return per;
    }
    
    }
