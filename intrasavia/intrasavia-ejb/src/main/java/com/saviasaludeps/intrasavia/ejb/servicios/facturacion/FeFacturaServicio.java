/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.facturacion;

import com.saviasaludeps.intrasavia.dominio.administracion.Empresa;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.Empresas;
import com.saviasaludeps.intrasavia.ejb.entidades.FeFacturas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.dominio.facturacion.FeFactura;
import com.saviasaludeps.intrasavia.dominio.facturacion.FeProveedor;
import com.saviasaludeps.intrasavia.ejb.entidades.FeProveedores;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import com.saviasaludeps.intrasavia.negocio.facturacion.FeFacturaRemoto;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(FeFacturaRemoto.class)
@Local(FeFacturaLocal.class)
public class FeFacturaServicio extends GenericoServicio implements FeFacturaLocal, FeFacturaRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM FeFacturas p "
                    + "WHERE p.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "ct":
                            strQuery += "AND p.ct LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "factura":
                            strQuery += "AND p.factura LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "feProveedor.nombreComercial":
                            strQuery += "AND p.feProveedoresId.nombreComercial LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "dian":
                            strQuery += "AND p.dian = " + (String) e.getValue() + " ";
                            break;
                        case "rips":
                            strQuery += "AND p.rips = " + (String) e.getValue() + " ";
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
    public List<FeFactura> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<FeFactura> listResult = new ArrayList();
        try {
            String strQuery = "FROM FeFacturas p "
                    + "WHERE p.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "ct":
                            strQuery += "AND p.ct LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "factura":
                            strQuery += "AND p.factura LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "feProveedor.nombreComercial":
                            strQuery += "AND p.feProveedoresId.nombreComercial LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "dian":
                            strQuery += "AND p.dian = " + (String) e.getValue() + " ";
                            break;
                        case "rips":
                            strQuery += "AND p.rips = " + (String) e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "p." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "p.fechaFactura DESC";
            }
            List<FeFacturas> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (FeFacturas per : list) {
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
    public FeFactura consultar(int id) throws Exception {
        FeFactura objRes = null;
        try {
            objRes = castEntidadNegocio((FeFacturas) getEntityManager().find(FeFacturas.class, id));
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
    public int insertar(FeFactura obj) throws Exception {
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
    public void actualizar(FeFactura obj) throws Exception {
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
    public FeFactura eliminar(int id) throws Exception {
        FeFactura obj = null;
        try {
            FeFacturas ent = getEntityManager().find(FeFacturas.class, id);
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
    public List<FeFactura> consultarTodas(int empresaId) throws Exception {
        List<FeFactura> listResult = new ArrayList();
        try {
            String strQuery = "FROM FeFacturas p "
                    + "WHERE p.empresasId.id = :empresa_id "
                    + "ORDER BY p.razonSocial ASC";
            List<FeFacturas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("empresa_id", empresaId)
                    .getResultList();
            for (FeFacturas per : list) {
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

    public static FeFactura castEntidadNegocio(FeFacturas per) {
        FeFactura obj = new FeFactura();
        obj.setId(per.getId());
        obj.setEmpresa(new Empresa(per.getEmpresasId().getId()));
        obj.setFeProveedor(new FeProveedor(
                per.getFeProveedoresId().getId(),
                per.getFeProveedoresId().getRazonSocial(),
                per.getFeProveedoresId().getNombreComercial()));
        obj.setCt(per.getCt());
        obj.setFactura(per.getFactura());
        obj.setFechaFactura(per.getFechaFactura());
        obj.setFechaInicio(per.getFechaInicio());
        obj.setFechaFinal(per.getFechaFinal());
        obj.setValorCopago(per.getValorCopago());
        obj.setValorComision(per.getValorComision());
        obj.setValorNeto(per.getValorNeto());
        obj.setDian(per.getDian());
        obj.setRips(per.getRips());
        obj.setFechaHoraDian(per.getFechaHoraDian());
        obj.setFechaHoraRips(per.getFechaHoraRips());
        return obj;
    }

    public static FeFacturas castNegocioEntidad(FeFactura obj) {
        FeFacturas per = new FeFacturas();
        per.setId(obj.getId());
        per.setEmpresasId(new Empresas(obj.getEmpresa().getId()));
        per.setFeProveedoresId(new FeProveedores(obj.getFeProveedor().getId()));
        per.setCt(obj.getCt());
        per.setFactura(obj.getFactura());
        per.setFechaFactura(obj.getFechaFactura());
        per.setFechaInicio(obj.getFechaInicio());
        per.setFechaFinal(obj.getFechaFinal());
        per.setValorCopago(obj.getValorCopago());
        per.setValorComision(obj.getValorComision());
        per.setValorNeto(obj.getValorNeto());
        per.setDian(obj.isDian());
        per.setRips(obj.isRips());
        per.setFechaHoraDian(obj.getFechaHoraDian());
        per.setFechaHoraRips(obj.getFechaHoraRips());
        return per;
    }

}
