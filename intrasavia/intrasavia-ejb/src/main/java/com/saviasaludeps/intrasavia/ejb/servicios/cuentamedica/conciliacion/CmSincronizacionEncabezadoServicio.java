/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmRadicado;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionEncabezado;
import com.saviasaludeps.intrasavia.ejb.entidades.CmRadicados;
import com.saviasaludeps.intrasavia.ejb.entidades.CmSincronizacionEncabezados;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionEncabezadoRemoto;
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
@Remote(CmSincronizacionEncabezadoRemoto.class)
@Local(CmSincronizacionEncabezadoLocal.class)
public class CmSincronizacionEncabezadoServicio extends GenericoServicio implements CmSincronizacionEncabezadoLocal, CmSincronizacionEncabezadoRemoto {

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
            obj.setId((int) getEntityManager().merge(castNegocioEntidad(obj)).getId());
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
