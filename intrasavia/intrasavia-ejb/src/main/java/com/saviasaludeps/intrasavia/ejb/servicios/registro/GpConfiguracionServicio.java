/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.registro;

import com.saviasaludeps.intrasavia.dominio.registro.GpConfiguracion;
import com.saviasaludeps.intrasavia.ejb.entidades.Personas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.registro.GpConfiguracionRemoto;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;
/**
 *
 * @author Jaime Andres Olarte
 */
@Stateless
@Remote(GpConfiguracionRemoto.class)
@Local(GpConfiguracionLocal.class)
public class GpConfiguracionServicio  extends GenericoServicio implements GpConfiguracionLocal, GpConfiguracionRemoto {
    @Override
    public int insertar(GpConfiguracion obj) throws Exception {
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
    public void actualizar(GpConfiguracion obj) throws java.lang.Exception {

        try {
            String hql = "UPDATE GpConfiguracion SET "
                    + " proyectoAsignacion = :proyectoAsignacion "
                    + " proyectoGestion = :proyectoGestion "
                    + " tareaAsignacion = :tareaAsignacion "
                    + " tareaVence = :tareaVence "
                    + " tareaVencida = :tareaVencida "
                    + " tareaGestion = :tareaGestion "
                    + " reporteDiario = :reporteDiario "
                    + " usuarioModifica = :usuarioModifica "
                    + " terminalModifica = :terminalModifica "
                    + " fechaHoraModifica = :fechaHoraModifica "
                    + "WHERE id = :id";

            Query query = getEntityManager().createQuery(hql);
            query.setParameter("proyectoAsignacion", obj.isProyectoAsignacion());
            query.setParameter("proyectoGestion", obj.isProyectoAsignacion());
            query.setParameter("tareaAsignacion", obj.isProyectoAsignacion());
            query.setParameter("tareaVence", obj.isProyectoAsignacion());
            query.setParameter("tareaVencida", obj.isProyectoAsignacion());
            query.setParameter("tareaGestion", obj.isProyectoAsignacion());
            query.setParameter("reporteDiario", obj.isProyectoAsignacion());
            query.setParameter("usuarioModifica", obj.isProyectoAsignacion());
            query.setParameter("terminalModifica", obj.isProyectoAsignacion());
            query.setParameter("fechaHoraModifica", obj.isProyectoAsignacion());
            query.setParameter("id", obj.isProyectoAsignacion());
            query.executeUpdate();

        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    private com.saviasaludeps.intrasavia.ejb.entidades.GpConfiguracion castNegocioEntidad(GpConfiguracion obj) {
        com.saviasaludeps.intrasavia.ejb.entidades.GpConfiguracion per = new com.saviasaludeps.intrasavia.ejb.entidades.GpConfiguracion();

        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        per.setId(obj.getId());
        per.setPersonasId(new Personas(obj.getPersona().getId()));
        per.setProyectoAsignacion(obj.isProyectoAsignacion());
        per.setProyectoGestion(obj.isProyectoGestion());
        per.setReporteDiario(obj.isReporteDiario());
        per.setTareaAsignacion(obj.isTareaAsignacion());
        per.setTareaGestion(obj.isTareaGestion());
        per.setTareaVence(obj.isTareaVence());
        per.setTareaVencida(obj.isTareaVencida());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setUsuarioModifica(obj.getUsuarioModifica());

        return per;
    }
}
