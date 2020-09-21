/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmConciliacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmReintento;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.CmRadicados;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmEnviosGlosaRemoto;

@Stateless
@Remote(CmEnviosGlosaRemoto.class)
@Local(CmEnviosGlosasLocal.class)
public class CmEnviosGlosasServicio extends GenericoServicio implements CmEnviosGlosasLocal, CmEnviosGlosaRemoto {

    @Override
    public List<CmReintento> consultarListaReintentos(ParamConsulta paramConsulta) throws Exception {
        List<CmReintento> listResult = new ArrayList();
      

        StringBuilder strQuery = new StringBuilder();
        strQuery.append("SELECT cr FROM CmRadicados cr WHERE cr.estadoRadicado = 0 ");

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
                    case "usuarioCrea":
                        strQuery.append("AND cr.usuarioCrea LIKE '%");
                        strQuery.append(e.getValue());
                        strQuery.append("%' ");
                        break;
                }
            }
        }
        strQuery.append(" ORDER BY ");
        if (paramConsulta.getOrden() != null) {
            if (paramConsulta.getOrden().equals("id")) {
                strQuery.append(" cr.id ");                
            } else if (paramConsulta.getOrden().equals("radicado")) {
                strQuery.append(" cr.radicado ");
            } else if (paramConsulta.getOrden().equals("estado")) {
                strQuery.append(" cr.estadoRadicado ");
            } else if (paramConsulta.getOrden().equals("usuarioCrea")) {
                strQuery.append(" cr.usuarioCrea ");
            } else if (paramConsulta.getOrden().equals("fechaCreacion")) {
                strQuery.append(" cr.fechaHoraCrea ");
            } else if (paramConsulta.getOrden().equals("idConciliacionMasiva")) {
                strQuery.append(" cr.cmConciliacionesId.id ");
            } else if (paramConsulta.getOrden().equals("idGlosaRespuesta")) {
                strQuery.append(" cr.cmGlosaRespuestasId.id ");
            } 
            strQuery.append((paramConsulta.isAscendente() ? "ASC" : "DESC"));
        } else {
            strQuery.append(" cr.fechaHoraCrea DESC ");
        }
        
        List<CmRadicados> list = getEntityManager().createQuery(strQuery.toString())
                .setFirstResult(paramConsulta.getPrimerRegistro())
                .setMaxResults(paramConsulta.getRegistrosPagina())
                .getResultList();
        for (CmRadicados per : list) {   
            CmReintento resultado = new CmReintento();
            resultado.setId(per.getId());
            resultado.setRadicado(per.getRadicado());
            resultado.setEstado(per.getEstadoRadicado().toString());
            resultado.setUsuario(per.getUsuarioCrea());
            resultado.setFechaCreacion(per.getFechaHoraCrea());
            CmConciliacion conciliacion = new CmConciliacion();
            CmGlosaRespuesta glosaRespuesta = new CmGlosaRespuesta();
            if( per.getCmConciliacionesId() != null ){
              Integer idConciliacionMasiva =  per.getCmConciliacionesId().getId();
              conciliacion.setId(idConciliacionMasiva);
              resultado.setIdConciliacionMasiva(idConciliacionMasiva);
            } 
            if( per.getCmGlosaRespuestasId() != null ){
             Integer idGlosaRespuesta =  per.getCmGlosaRespuestasId().getId();
             glosaRespuesta.setId(idGlosaRespuesta);
             resultado.setIdGlosaRespuesta(idGlosaRespuesta);
            } 
            resultado.setCmConciliacion(conciliacion);
            resultado.setCmGlosaRespuesta(glosaRespuesta);
            if(per.getCmSincronizacionEncabezadosList().size() > 0){
                resultado.setProveedor(per.getCmSincronizacionEncabezadosList().get(0).getProveedorNit());
                listResult.add(resultado);
            }      

        }

        return listResult;
    }

}
