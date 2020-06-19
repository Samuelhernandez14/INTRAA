/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionEncabezado;
import com.saviasaludeps.intrasavia.ejb.entidades.CmSincronizacionDetalles;
import com.saviasaludeps.intrasavia.ejb.entidades.CmSincronizacionEncabezados;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionDetalleRemoto;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author yjimenez
 */
@Stateless
@Remote(CmSincronizacionDetalleRemoto.class)
@Local(CmSincronizacionDetalleLocal.class)
public class CmSincronizacionDetalleServicio extends GenericoServicio implements CmSincronizacionDetalleLocal, CmSincronizacionDetalleRemoto {

    @Override
    public CmSincronizacionDetalle consultar(int id) throws Exception {
        CmSincronizacionDetalle obj = null;
        try {
            CmSincronizacionDetalles per = (CmSincronizacionDetalles) getEntityManager().find(CmSincronizacionDetalles.class, id);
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
    public List<CmSincronizacionDetalle> consultarDetallesEncabezado(int idEncabezado) throws Exception {
        List<CmSincronizacionDetalle> lista = new ArrayList();

        try {
            String query = "SELECT csd FROM CmSincronizacionDetalles csd WHERE csd.cmSincronizacionEncabezadosId='" + idEncabezado + "'";

            List<CmSincronizacionDetalles> resultado = getEntityManager().createQuery(query.toString()).getResultList();

            for (CmSincronizacionDetalles detalle : resultado) {
                lista.add(castEntidadNegocio(detalle));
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
    public int insertar(CmSincronizacionDetalle obj) throws Exception {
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
    public void actualizar(CmSincronizacionDetalle obj) throws Exception {
        try {
            obj.setId((int) getEntityManager().merge(castNegocioEntidad(obj)).getId());
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public CmSincronizacionDetalle eliminar(int id) throws Exception {
        CmSincronizacionDetalle obj = null;
        try {
            CmSincronizacionDetalles per = getEntityManager().find(CmSincronizacionDetalles.class, id);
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

    public static CmSincronizacionDetalles castNegocioEntidad(CmSincronizacionDetalle obj) {
        CmSincronizacionDetalles per = new CmSincronizacionDetalles();
        per.setId(obj.getId());
        per.setCmSincronizacionEncabezadosId(new CmSincronizacionEncabezados(obj.getCmSincronizacionEncabezadosId().getId()));
        per.setConsecutivo(obj.getConsecutivo());
        per.setCodigoMunicipio(obj.getCodigoMunicipio());
        per.setConceptoContable(obj.getConceptoContable());
        per.setValorOperacion(obj.getValorOperacion());
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        return per;
    }

    private CmSincronizacionDetalle castEntidadNegocio(CmSincronizacionDetalles obj) {
        CmSincronizacionDetalle detalle = new CmSincronizacionDetalle();
        detalle.setId(obj.getId());
        detalle.setCmSincronizacionEncabezadosId(new CmSincronizacionEncabezado(obj.getCmSincronizacionEncabezadosId().getId()));
        detalle.setConsecutivo(obj.getConsecutivo());
        detalle.setCodigoMunicipio(obj.getCodigoMunicipio());
        detalle.setConceptoContable(obj.getConceptoContable());
        detalle.setValorOperacion(obj.getValorOperacion());
        detalle.setUsuarioCrea(obj.getUsuarioCrea());
        detalle.setTerminalCrea(obj.getTerminalCrea());
        detalle.setFechaHoraCrea(obj.getFechaHoraCrea());
        return detalle;
    }

}
