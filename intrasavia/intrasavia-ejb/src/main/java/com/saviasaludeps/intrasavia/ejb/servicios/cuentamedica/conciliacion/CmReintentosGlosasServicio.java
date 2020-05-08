/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmFactura;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.CmGlosaRespuestas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmReintentoGlosaRemoto;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

@Stateless
@Remote(CmReintentoGlosaRemoto.class)
@Local(CmReintentosGlosasLocal.class)
public class CmReintentosGlosasServicio extends GenericoServicio implements CmReintentosGlosasLocal, CmReintentoGlosaRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            StringBuilder strQuery = new StringBuilder();
            strQuery.append("SELECT COUNT(a) FROM CmGlosaRespuestas a WHERE 1 = 1 AND a.estadoSincronizacion = '3'");
            if (paramConsulta.getFiltros() != null && !paramConsulta.getFiltros().isEmpty()) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "cmFactura.id":
                            strQuery.append("AND a.cmFacturasId.id = ");
                            strQuery.append(e.getValue());
                            strQuery.append(" ");
                            break;
                        case "cmFactura.numeroRadicado":
                            strQuery.append("AND a.cmFacturasId.numeroRadicado = ");
                            strQuery.append(e.getValue());
                            strQuery.append(" ");
                            break;
                        case "cmFactura.nit":
                            strQuery.append("AND a.cmFacturasId.nit = ");
                            strQuery.append(e.getValue());
                            strQuery.append(" ");
                            break;
                        case "cmFactura.ips":
                            strQuery.append("AND a.cmFacturasId.ips LIKE '%");
                            strQuery.append(e.getValue());
                            strQuery.append("%' ");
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

    @Override
    public List<CmGlosaRespuesta> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<CmGlosaRespuesta> listResult = new ArrayList();

        StringBuilder strQuery = new StringBuilder();
        strQuery.append("SELECT a FROM CmGlosaRespuestas a WHERE 1 = 1 AND a.estadoSincronizacion = '3' ");

        if (paramConsulta.getFiltros() != null && !paramConsulta.getFiltros().isEmpty()) {
            for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                switch ((String) e.getKey()) {
                    case "cmFactura.id":
                        strQuery.append("AND a.cmFacturasId.id = ");
                        strQuery.append(e.getValue());
                        strQuery.append(" ");
                        break;
                    case "cmFactura.numeroRadicado":
                        strQuery.append("AND a.cmFacturasId.numeroRadicado = ");
                        strQuery.append(e.getValue());
                        strQuery.append(" ");
                        break;
                    case "cmFactura.nit":
                        strQuery.append("AND a.cmFacturasId.nit = ");
                        strQuery.append(e.getValue());
                        strQuery.append(" ");
                        break;
                    case "cmFactura.ips":
                        strQuery.append("AND a.cmFacturasId.ips LIKE '%");
                        strQuery.append(e.getValue());
                        strQuery.append("%' ");
                        break;
                }
            }
        }
        strQuery.append(" ORDER BY ");
        if (paramConsulta.getOrden() != null) {
            if (paramConsulta.getOrden().contains("cmFactura.id")) {
                strQuery.append(" a.cmFacturasId.id ");                
            } else if (paramConsulta.getOrden().contains("estadoSincronizacion")) {
                strQuery.append(" a.estadoSincronizacion ");
            } else if (paramConsulta.getOrden().contains("cmFactura.numeroRadicado")) {
                strQuery.append(" a.cmFacturasId.numeroRadicado ");
            } else if (paramConsulta.getOrden().contains("cmFactura.nit")) {
                strQuery.append(" a.cmFacturasId.nit ");
            } else if (paramConsulta.getOrden().contains("cmFactura.ips")) {
                strQuery.append(" a.cmFacturasId.ips ");
            } else if (paramConsulta.getOrden().contains("valorPagadoEps")) {
                strQuery.append(" a.vaorPagadoEps ");
            } else if (paramConsulta.getOrden().contains("valorAceptadoIps")) {
                strQuery.append(" a.valorAceptadoIps ");
            }
            strQuery.append((paramConsulta.isAscendente() ? "ASC" : "DESC"));
        } else {
            strQuery.append(" a.fechaHoraCrea DESC ");
        }

        List<CmGlosaRespuestas> list = getEntityManager().createQuery(strQuery.toString())
                .setFirstResult(paramConsulta.getPrimerRegistro())
                .setMaxResults(paramConsulta.getRegistrosPagina())
                .getResultList();
        for (CmGlosaRespuestas per : list) {
            listResult.add(castEntidadNegocioLista(per));
        }

        return listResult;
    }

    @Override
    public CmGlosaRespuesta consultar(int id) throws Exception {
        CmGlosaRespuesta objRes = null;
        try {
            objRes = castEntidadNegocio((CmGlosaRespuestas) getEntityManager().find(CmGlosaRespuestas.class, id));
        } catch (NoResultException e) {
            objRes = null;
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return objRes;
    }

    public static CmGlosaRespuesta castEntidadNegocioLista(CmGlosaRespuestas per) {
        CmGlosaRespuesta obj = new CmGlosaRespuesta();
        obj.setId(per.getId());
        obj.setEstadoSincronizacion(per.getEstadoSincronizacion());
        if (per.getCmFacturasId() != null) {
            obj.setCmFactura(new CmFactura(per.getCmFacturasId().getId(),
                    per.getCmFacturasId().getEstadoFactura(),
                    per.getCmFacturasId().getNumeroRadicado(),
                    per.getCmFacturasId().getNit(),
                    per.getCmFacturasId().getIps()
            )
            );
        }
        obj.setValorPagadoEps(per.getVaorPagadoEps());
        obj.setValorAceptadoIps(per.getValorAceptadoIps());

        return obj;
    }

    public static CmGlosaRespuesta castEntidadNegocio(CmGlosaRespuestas per) {
        CmGlosaRespuesta obj = new CmGlosaRespuesta();        
        obj.setId(per.getId());
        obj.setEstadoSincronizacion(per.getEstadoSincronizacion());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
//        obj.setFechaHoraModifica(per.get);
        obj.setObservacion(per.getObservacion());
        obj.setTerminalCrea(per.getTerminalCrea());
//        obj.setTerminalModifica(per.getter);
        obj.setTipoRespuesta(per.getTipoRespuesta());
        obj.setUsuarioCrea(per.getUsuarioCrea());
//        obj.setUsuarioModifica(per.getu);
        obj.setValorAceptadoIps(per.getValorAceptadoIps());
        obj.setValorCobroDetalle(per.getValorCobroDetalle());
        obj.setValorFacturado(per.getValorFacturado());
        obj.setValorPagado(per.getValorPagado());
        obj.setValorPagadoEps(per.getVaorPagadoEps());
        obj.setValorPendiente(per.getValorPendiente());
        return obj;
    }

    public static CmGlosaRespuestas castNegocioEntidad(CmGlosaRespuesta obj) {
        CmGlosaRespuestas per = new CmGlosaRespuestas();

        return per;
    }

}
