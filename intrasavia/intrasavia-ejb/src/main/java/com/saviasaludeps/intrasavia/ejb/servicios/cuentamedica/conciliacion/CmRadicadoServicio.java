/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmRadicado;
import com.saviasaludeps.intrasavia.ejb.entidades.CmRadicados;
import static com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion.CmEnviosGlosasServicio.castRadicadosNegocioEntidad;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmRadicadoRemoto;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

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
            _id = (int) getEntityManager().merge(castRadicadosNegocioEntidad(obj)).getId();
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
            obj.setId((int) getEntityManager().merge(castNegocioEntidad(obj)).getId());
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

    public static CmRadicados castNegocioEntidad(CmRadicado obj) {
        CmRadicados per = new CmRadicados();
        per.setId(obj.getId());
        per.setEstadoRadicado(obj.getEstado_radicado());
        per.setRadicado(obj.getRadicado());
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
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        return per;
    }

}
