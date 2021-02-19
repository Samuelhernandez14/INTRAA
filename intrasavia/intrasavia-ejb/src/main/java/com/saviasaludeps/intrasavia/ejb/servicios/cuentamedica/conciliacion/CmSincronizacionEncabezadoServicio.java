/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmRadicado;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionEncabezado;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.CmRadicados;
import com.saviasaludeps.intrasavia.ejb.entidades.CmSincronizacionEncabezados;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionEncabezadoRemoto;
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
 * @author yjimenez
 */
@Stateless
@Remote(CmSincronizacionEncabezadoRemoto.class)
@Local(CmSincronizacionEncabezadoLocal.class)
public class CmSincronizacionEncabezadoServicio extends GenericoServicio implements CmSincronizacionEncabezadoLocal, CmSincronizacionEncabezadoRemoto {

    @Override
    public  int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception{
         int cant = 0;
        try {
            String strQuery = "SELECT COUNT(cmse) FROM CmSincronizacionEncabezados cmse "
                    + "WHERE cmse.cmRadicadosId.id = :cmRadicadosId ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                      switch ((String) e.getKey()) {
                        case "cmRadicadosId":
                            strQuery += "AND cmse.cmRadicadosId.id = " + (String) e.getValue() + " ";
                            break;
                        case "estado":
                            strQuery += "AND cmse.estado = '" + (String) e.getValue() + "' ";
                            break;
                        case "numeroDocumento":
                            strQuery += "AND cmse.numeroDocumento = '" + (String) e.getValue() + "' ";
                            break;
                        case "numeroRadicado":
                            strQuery += "AND cmse.numeroRadicado = '" + (String) e.getValue() + "' ";
                            break;
                        case "regimen":
                            strQuery += "AND cmse.regimen = '" + (String) e.getValue() + "' ";
                            break;
                        case "usuarioCrea":
                            strQuery += "AND cmse.usuarioCrea = '" + (String) e.getValue() + "' ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                     .setParameter("cmRadicadosId", paramConsulta.getParametroConsulta1())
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
    public List<CmSincronizacionEncabezado> consultarLista(ParamConsulta paramConsulta) throws Exception{
         List<CmSincronizacionEncabezado> listResult = new ArrayList();
        try {
            String strQuery = "FROM CmSincronizacionEncabezados cmse "
                    + "WHERE cmse.cmRadicadosId.id = :cmRadicadosId  ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "cmRadicadosId":
                            strQuery += "AND cmse.cmRadicadosId.id = " + (String) e.getValue() + " ";
                            break;
                        case "estado":
                            strQuery += "AND cmse.estado = '" + (String) e.getValue() + "' ";
                            break;
                        case "numeroDocumento":
                            strQuery += "AND cmse.numeroDocumento = '" + (String) e.getValue() + "' ";
                            break;
                        case "numeroRadicado":
                            strQuery += "AND cmse.numeroRadicado = '" + (String) e.getValue() + "' ";
                            break;
                        case "regimen":
                            strQuery += "AND cmse.regimen = '" + (String) e.getValue() + "' ";
                            break;
                        case "usuarioCrea":
                            strQuery += "AND cmse.usuarioCrea = '" + (String) e.getValue() + "' ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "cmse." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "cmse.fechaHoraCrea DESC";
            }
            List<CmSincronizacionEncabezados> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("cmRadicadosId", paramConsulta.getParametroConsulta1())
                    .getResultList();
            for (CmSincronizacionEncabezados per : list) {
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
    public CmSincronizacionEncabezado consultar(int id) throws Exception {
        CmSincronizacionEncabezado obj = null;
        try {
            CmSincronizacionEncabezados per = (CmSincronizacionEncabezados) getEntityManager().find(CmSincronizacionEncabezados.class, id);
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
    public int insertar(CmSincronizacionEncabezado obj) throws Exception {
        int id = 0;
        try {
            id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(id);
        } catch (NoResultException e) {
            id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return id;
    }

    @Override
    public void actualizar(CmSincronizacionEncabezado obj) throws Exception {
        try {  
            CmSincronizacionEncabezados encabezados = castNegocioEntidad(obj);       
            
            String hql = "UPDATE CmSincronizacionEncabezados SET"
                    + " estado = :estado,"
                    + " proveedorNit = :proveedorNit,"
                    + " numeroDocumento = :numeroDocumento,"
                    + " numeroRadicado  = :numeroRadicado,"                  
                    + " regimen = :regimen,"
                    + " valorDocumento = :valorDocumento,"
                    + " fechaHoraDocumento = :fechaHoraDocumento,"
                    + " fechaHoraProceso = :fechaHoraProceso,"    
                    + " usuarioCrea = :usuarioCrea, "
                    + " terminalCrea = :terminalCrea, "
                    + " fechaHoraCrea = :fechaHoraCrea, "
                    + " cmRadicadosId.id = :cmRadicadosId "
                    + " WHERE id = :id";
             
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("estado",encabezados.getEstado());
            query.setParameter("proveedorNit", encabezados.getProveedorNit());
            query.setParameter("numeroDocumento", encabezados.getNumeroDocumento());
            query.setParameter("numeroRadicado", encabezados.getNumeroRadicado());     
            query.setParameter("regimen",encabezados.getRegimen());
            query.setParameter("valorDocumento", encabezados.getValorDocumento());
            query.setParameter("fechaHoraDocumento", encabezados.getFechaHoraDocumento());
            query.setParameter("fechaHoraProceso", encabezados.getFechaHoraProceso());
            query.setParameter("usuarioCrea", encabezados.getUsuarioCrea());
            query.setParameter("terminalCrea", encabezados.getTerminalCrea());
            query.setParameter("fechaHoraCrea", encabezados.getFechaHoraCrea());
            query.setParameter("cmRadicadosId", encabezados.getCmRadicadosId().getId()); 
            query.setParameter("id", encabezados.getId());
            query.executeUpdate();
           
           // obj.setId((int) getEntityManager().merge(castNegocioEntidad(obj)).getId());
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public CmSincronizacionEncabezado eliminar(int id) throws Exception {
        CmSincronizacionEncabezado obj = null;
        try {
            CmSincronizacionEncabezados per = getEntityManager().find(CmSincronizacionEncabezados.class, id);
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
    public List<CmSincronizacionEncabezado> consultarDetalles(int id) throws Exception {
        List<CmSincronizacionEncabezado> lista = new ArrayList();

        try {
            String query = "SELECT csr FROM CmSincronizacionEncabezados csr WHERE csr.cmRadicadosId='" + id + "' AND csr.estado='0'";

            List<CmSincronizacionEncabezados> resultado = getEntityManager().createQuery(query.toString()).getResultList();

            for (CmSincronizacionEncabezados enca : resultado) {
                lista.add(castEntidadNegocio(enca));
            }

        } catch (NoResultException e) {
            lista = new ArrayList();
        } catch (Exception e) {
            lista = new ArrayList();
        } finally {
            cerrarEntityManager();
        }

        return lista;
    }

    @Override
    public CmSincronizacionEncabezado consultarEnacabezadoNitNumeroDocumento(String nitProveedor, String numeroDocumento) throws Exception {
        CmSincronizacionEncabezado encabezado = null;

        try {
            String query = "SELECT csr FROM CmSincronizacionEncabezados csr WHERE csr.proveedorNit='" + nitProveedor + "' AND csr.numeroDocumento='" + numeroDocumento + "' ORDER BY csr.id DESC";

            List<CmSincronizacionEncabezados> resultado = getEntityManager().createQuery(query.toString()).getResultList();

            if (resultado != null) {
                encabezado = castEntidadNegocio(resultado.get(0));
            }
            

        } catch (NoResultException e) {
            encabezado = null;
        } catch (Exception e) {
            encabezado = null;
        } finally {
            cerrarEntityManager();
        }

        return encabezado;
    }

    public static CmSincronizacionEncabezados castNegocioEntidad(CmSincronizacionEncabezado obj) {
        CmSincronizacionEncabezados per = new CmSincronizacionEncabezados();
        per.setId(obj.getId());
        per.setCmRadicadosId(new CmRadicados(obj.getCmRadicadosId().getId()));
        per.setEstado(obj.getEstado());
        per.setProveedorNit(obj.getProveedorNit());
        per.setNumeroDocumento(obj.getNumeroDocumento());
        per.setNumeroRadicado(obj.getNumeroRadicado());
        per.setRegimen(obj.getRegimen());
        per.setValorDocumento(obj.getValorDocumento());
        per.setFechaHoraDocumento(obj.getFechaHoraDocumento());
        per.setFechaHoraProceso(obj.getFechaHoraProceso());
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        return per;
    }

    private CmSincronizacionEncabezado castEntidadNegocio(CmSincronizacionEncabezados enca) {
        CmSincronizacionEncabezado encabezado = new CmSincronizacionEncabezado();
        encabezado.setId(enca.getId());
        encabezado.setEstado(enca.getEstado());
        encabezado.setProveedorNit(enca.getProveedorNit());
        encabezado.setNumeroDocumento(enca.getNumeroDocumento());
        encabezado.setNumeroRadicado(enca.getNumeroRadicado());
        encabezado.setRegimen(enca.getRegimen());
        encabezado.setValorDocumento(enca.getValorDocumento());
        encabezado.setFechaHoraDocumento(enca.getFechaHoraDocumento());
        encabezado.setFechaHoraProceso(enca.getFechaHoraProceso());
        encabezado.setUsuarioCrea(enca.getUsuarioCrea());
        encabezado.setFechaHoraCrea(enca.getFechaHoraCrea());
        encabezado.setTerminalCrea(enca.getTerminalCrea());
        encabezado.setCmRadicadosId(new CmRadicado(enca.getCmRadicadosId().getId()));
        return encabezado;
    }

}
