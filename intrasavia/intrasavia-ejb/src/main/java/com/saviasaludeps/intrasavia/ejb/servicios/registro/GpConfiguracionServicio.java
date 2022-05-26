/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.registro;

import com.saviasaludeps.intrasavia.dominio.registro.GpConfiguracion;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.ejb.entidades.IntPersonas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.registro.GpConfiguracionRemoto;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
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
                    + "proyectoAsignacion = :proyectoAsignacion, "
                    + "proyectoGestion = :proyectoGestion, "
                    + "tareaAsignacion = :tareaAsignacion, "
                    + "tareaVence = :tareaVence, "
                    + "tareaVencida = :tareaVencida, "
                    + "tareaGestion = :tareaGestion, "
                    + "reporteDiario = :reporteDiario, "
                    + "usuarioModifica = :usuarioModifica, "
                    + "terminalModifica = :terminalModifica, "
                    + "fechaHoraModifica = :fechaHoraModifica "
                    + "WHERE id = :id";

            Query query = getEntityManager().createQuery(hql);
            query.setParameter("proyectoAsignacion", obj.isProyectoAsignacion());
            query.setParameter("proyectoGestion", obj.isProyectoGestion());
            query.setParameter("tareaAsignacion", obj.isTareaAsignacion());
            query.setParameter("tareaVence", obj.isTareaVence());
            query.setParameter("tareaVencida", obj.isTareaVencida());
            query.setParameter("tareaGestion", obj.isTareaGestion());
            query.setParameter("reporteDiario", obj.isReporteDiario());
            query.setParameter("usuarioModifica", obj.getUsuarioModifica());
            query.setParameter("terminalModifica", obj.getTerminalModifica());
            query.setParameter("fechaHoraModifica", obj.getFechaHoraModifica());
            query.setParameter("id", obj.getId());
            query.executeUpdate();

        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }
    
    @Override
    public GpConfiguracion consultar(int personaId) throws java.lang.Exception {
        GpConfiguracion objRes = null;
        try {
            TypedQuery<com.saviasaludeps.intrasavia.ejb.entidades.GpConfiguracion> consultaGpConfiguracionPersona= 
                    em.createNamedQuery("GpConfiguracion.findByPersonasId", com.saviasaludeps.intrasavia.ejb.entidades.GpConfiguracion.class);
            consultaGpConfiguracionPersona.setParameter("personaId", personaId);
            objRes = castEntidadNegocio((com.saviasaludeps.intrasavia.ejb.entidades.GpConfiguracion) 
                    consultaGpConfiguracionPersona.getSingleResult());
        } catch (NoResultException e) {
            objRes = null;
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return objRes;
    }

    private com.saviasaludeps.intrasavia.ejb.entidades.GpConfiguracion castNegocioEntidad(GpConfiguracion obj) {
        com.saviasaludeps.intrasavia.ejb.entidades.GpConfiguracion per = new com.saviasaludeps.intrasavia.ejb.entidades.GpConfiguracion();

        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        per.setId(obj.getId());
        per.setPersonasId(new IntPersonas(obj.getPersona().getId()));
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

    private GpConfiguracion castEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.GpConfiguracion gpConfiguraciones) {
        GpConfiguracion gpConfiguracion = new GpConfiguracion();
        gpConfiguracion.setFechaHoraCrea(gpConfiguraciones.getFechaHoraCrea());
        gpConfiguracion.setFechaHoraModifica(gpConfiguraciones.getFechaHoraModifica());
        gpConfiguracion.setId(gpConfiguraciones.getId());
        gpConfiguracion.setPersona(new Persona(gpConfiguraciones.getPersonasId().getId(),gpConfiguraciones.getPersonasId().getNombreCompleto()));
        gpConfiguracion.setProyectoAsignacion(gpConfiguraciones.getProyectoAsignacion());
        gpConfiguracion.setProyectoGestion(gpConfiguraciones.getProyectoGestion());
        gpConfiguracion.setReporteDiario(gpConfiguraciones.getReporteDiario());
        gpConfiguracion.setTareaAsignacion(gpConfiguraciones.getTareaAsignacion());
        gpConfiguracion.setTareaGestion(gpConfiguraciones.getTareaGestion());
        gpConfiguracion.setTareaVence(gpConfiguraciones.getTareaVence());
        gpConfiguracion.setTareaVencida(gpConfiguraciones.getTareaVencida());
        gpConfiguracion.setTerminalCrea(gpConfiguraciones.getTerminalCrea());
        gpConfiguracion.setTerminalModifica(gpConfiguraciones.getTerminalModifica());
        gpConfiguracion.setUsuarioCrea(gpConfiguraciones.getUsuarioCrea());
        gpConfiguracion.setUsuarioModifica(gpConfiguraciones.getUsuarioModifica());
        return gpConfiguracion;
    }
}
