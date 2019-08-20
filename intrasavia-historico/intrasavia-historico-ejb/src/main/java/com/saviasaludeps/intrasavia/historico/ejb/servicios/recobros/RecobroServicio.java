/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.recobros;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.ReConciliacionRecobro;
import com.saviasaludeps.intrasavia.dominio.historico.ReConciliacionRecobroDetalle;
import com.saviasaludeps.intrasavia.dominio.historico.ReRecobro;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.ReConciliacionRecobros;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.ReConciliacionRecobrosDetalles;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.ReRecobros;
import com.saviasaludeps.intrasavia.negocio.historico.RecobroRemoto;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.TemporalType;

/**
 *
 * @author Fabian Coronel
 */
@Stateless
@Remote(RecobroRemoto.class)
@Local(RecobroLocal.class)
public class RecobroServicio extends GenericoServicio implements RecobroLocal, RecobroRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(rd) FROM ReConciliacionRecobrosDetalles rd "
                    + "WHERE rd.idReConciliacionRecobro.fecProceso BETWEEN :fh_inicio AND :fh_fin ";
             if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numConciliacion":
                            strQuery += "AND rd.numConciliacion LIKE '" + (String) e.getValue() + "%' ";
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
                            strQuery += "AND rd.idReConciliacionRecobro.nomUsuario LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "reConciliacionRecobro.nitIps":
                            strQuery += "AND rd.idReConciliacionRecobro.nitIps LIKE '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .setParameter("fh_inicio", ((Date)paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP)
                    .setParameter("fh_fin",((Date)paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP)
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
    public List<ReConciliacionRecobroDetalle> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<ReConciliacionRecobroDetalle> listResult = new ArrayList();
        try {
            String strQuery = "FROM ReConciliacionRecobrosDetalles rd "
                    + "WHERE rd.idReConciliacionRecobro.fecProceso BETWEEN :fh_inicio AND :fh_fin ";
            
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numConciliacion":
                            strQuery += "AND rd.numConciliacion LIKE '" + (String) e.getValue() + "%' ";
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
                            strQuery += "AND rd.idReConciliacionRecobro.nomUsuario LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "reConciliacionRecobro.nitIps":
                            strQuery += "AND rd.idReConciliacionRecobro.nitIps LIKE '" + (String) e.getValue() + "%' ";
                            break;
                          
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "rd." + paramConsulta.getOrden().replace("reConciliacionRecobro", "idReConciliacionRecobro") + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "rd.numConciliacion DESC";
            }
            List<ReConciliacionRecobrosDetalles> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("fh_inicio", ((Date)paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP)
                    .setParameter("fh_fin", ((Date)paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP)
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
    public ReConciliacionRecobroDetalle consultar(int id) throws java.lang.Exception {
        ReConciliacionRecobroDetalle objRes = null;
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
    public int insertar(ReConciliacionRecobroDetalle obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void actualizar(ReConciliacionRecobroDetalle obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public ReConciliacionRecobroDetalle eliminar(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<ReConciliacionRecobroDetalle> consultarTodos(int empresaId) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    @Override
    public boolean filtoXconciliacion(ParamConsulta paramConsulta) throws java.lang.Exception {
        boolean res = false;
        List<ReConciliacionRecobroDetalle> listResult = new ArrayList();
        try {
            String strQuery = "";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    if ("numConciliacion".equals((String) e.getKey())) {
                        strQuery += "FROM ReConciliacionRecobrosDetalles rd "
                                + "WHERE rd.idReConciliacionRecobro.fecProceso BETWEEN :fh_inicio AND :fh_fin AND rd.numConciliacion = '" + (String) e.getValue() + "' ";
                        List<ReConciliacionRecobrosDetalles> list = getEntityManager().createQuery(strQuery)
                                .setFirstResult(paramConsulta.getPrimerRegistro())
                                .setMaxResults(paramConsulta.getRegistrosPagina())
                                .setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP)
                                .setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP)
                                .getResultList();
                        if (list.size() > 0) {
                            res = true;
                        }
                    }
                }
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return res;
    }
    
    public static ReConciliacionRecobroDetalle castEntidadNegocio(ReConciliacionRecobrosDetalles ent) {
        ReConciliacionRecobroDetalle obj = new ReConciliacionRecobroDetalle();
        obj.setId(ent.getIdReConciliacionRecobroDetalle());
        obj.setNumConciliacion(ent.getNumConciliacion());
        obj.setTipoRecobro(ent.getTipoRecobro());
        obj.setItem(ent.getItem());
        obj.setNumRadica(ent.getNumRadica());
        obj.setNumFactura(ent.getNumFactura());
        obj.setContratoAfil(ent.getContratoAfil());
        //obj.setCodConceptoContable(ent.getIdConceptoContable());
        obj.setCrefi(ent.getCrefi());
        obj.setValorRecobro(ent.getValorRecobro());
        obj.setValorAPagar(ent.getValorAPagar());
        obj.setValorConcepto(ent.getValorConcepto());
        obj.setGruServicio(ent.getGruServicio());
        obj.setCodServicio(ent.getCodServicio());
        obj.setNomServicio(ent.getNomServicio());
        obj.setFecServicio(ent.getFecServicio());
        obj.setConciliado(ent.getConciliado());
        obj.setEnviadoRecobro(ent.getEnviadoRecobro());
        obj.setNotaDebito(ent.getNotaDebito());
        obj.setObservacion(ent.getObservacion());
        obj.setContratoMunicipio(ent.getContratoMunicipio());
        obj.setReConciliacionRecobro(castEntidadNegocio(ent.getIdReConciliacionRecobro()));
         DecimalFormat formato = new DecimalFormat("###,###.###");
         obj.setValorRecobroFormat("$"+formato.format(ent.getValorRecobro()));
        return obj;
    }
    
    public static ReConciliacionRecobro castEntidadNegocio(ReConciliacionRecobros ent) {
        ReConciliacionRecobro obj = new ReConciliacionRecobro();
        obj.setId(ent.getIdReConciliacionRecobros());
        obj.setNumConciliacion(ent.getNumConciliacion());
        obj.setTipoRecobro(ent.getTipoRecobro());
        obj.setNitIps(ent.getNitIps());
        obj.setRazonSocial(ent.getRazonSocial());
        obj.setFecCorte(ent.getFecCorte());
        obj.setFecProceso(ent.getFecProceso());
        obj.setFecReunion(ent.getFecReunion());
        obj.setHorReunion(ent.getHorReunion());
        obj.setRepresentanteIps(ent.getRepresentanteIps());
        obj.setRepresentanteEps(ent.getRepresentanteEps());
        obj.setMunicipioConciliacion(ent.getMunicipioConciliacion());
        obj.setNomUsuario(ent.getNomUsuario());
        obj.setObservacion(obj.getObservacion());
        return obj;
    }

    public static ReConciliacionRecobrosDetalles castNegocioEntidad(ReConciliacionRecobroDetalle obj) {
        ReConciliacionRecobrosDetalles per = new ReConciliacionRecobrosDetalles();
        per.setIdReConciliacionRecobroDetalle(obj.getId());
        per.setNumConciliacion(obj.getNumConciliacion());
        per.setTipoRecobro(obj.getTipoRecobro());
        per.setItem(obj.getItem());
        per.setNumRadica(obj.getNumRadica());
        per.setNumFactura(obj.getNumFactura());
        per.setContratoAfil(obj.getContratoAfil());
        //per.setIdConceptoContable(obj.getCodConceptoContable());
        per.setCrefi(obj.getCrefi());
        per.setValorRecobro(obj.getValorRecobro());
        per.setValorAPagar(obj.getValorAPagar());
        per.setValorConcepto(obj.getValorConcepto());
        per.setGruServicio(obj.getGruServicio());
        per.setCodServicio(obj.getCodServicio());
        per.setNomServicio(obj.getNomServicio());
        per.setFecServicio(obj.getFecServicio());
        return per;
    }

}
