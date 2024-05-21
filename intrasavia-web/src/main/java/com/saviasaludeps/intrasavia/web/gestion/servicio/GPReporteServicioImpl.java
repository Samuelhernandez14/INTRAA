package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ActividadRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.AgrupadorRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.GpReporteRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.TareaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.GPReporteBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import java.time.LocalDate;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class GPReporteServicioImpl extends AccionesBO implements GPReporteServicioIface {

    private GpReporteRemoto getReporteRemoto() throws Exception {
        return (GpReporteRemoto) RemotoEJB.
                getEJBRemoto("GPReporteServicio", GpReporteRemoto.class.getName());
    }

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.
                getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    private AgrupadorRemoto getAgrupadorRemoto() throws Exception {
        return (AgrupadorRemoto) RemotoEJB.
                getEJBRemoto("AgrupadorServicio", AgrupadorRemoto.class.getName());
    }

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.
                getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }

    private ProyectoRemoto getProyectoRemoto() throws Exception {
        return (ProyectoRemoto) RemotoEJB.
                getEJBRemoto("ProyectoServicio", ProyectoRemoto.class.getName());
    }

    private ActividadRemoto getActividadRemoto() throws Exception {
        return (ActividadRemoto) RemotoEJB.
                getEJBRemoto("ActividadServicio", ActividadRemoto.class.getName());
    }

    private AreaRemoto getAreaRemoto() throws Exception {
        return (AreaRemoto) RemotoEJB.
                getEJBRemoto("AreaServicio", AreaRemoto.class.getName());
    }

    private TareaRemoto getTareaRemoto() throws Exception {
        return (TareaRemoto) RemotoEJB.getEJBRemoto("TareaServicio", TareaRemoto.class.getName());
    }

    @Override
    public void listar(GPReporteBean bean) {
        try {
            Date fechaInicio = bean.casterarLocalDateToDate((LocalDate) bean.getParamConsulta().getParametroConsulta1());
            Date fechaFin = bean.casterarLocalDateToDate((LocalDate) bean.getParamConsulta().getParametroConsulta2());
            if (fechaFin.before(fechaInicio)) {
                bean.addError("La fecha inicio esta despues de la fecha fin");
                return;
            }
            if (validarFecha(fechaInicio, fechaFin)) {
                bean.addError("Maximos dias superados, el tope son 31 dias");
                return;
            }
            bean.setListaTareas(getTareaRemoto().consultarParaReporte(bean.getParamConsulta()));
            bean.setListaActividad(getActividadRemoto().consultarParaReporte(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError("Hubo un error al buscar los datos, favor contactar al administrador");
        }

    }

    @Override
    public void cargaInial(GPReporteBean bean) {
        try {
            bean.setListaPersonas(getPersonaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId()));
            bean.setListaProyectos(getProyectoRemoto().consultarTodosPorEmpresa(bean.getConexion().getEmpresa().getId()));
        } catch (Exception ex) {
            bean.addError(ex.toString());
        }
    }

    private boolean validarFecha(Date fechaInicio, Date fechaFin) {
        long diffInMillies = Math.abs(fechaFin.getTime() - fechaInicio.getTime());
        long diffInDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);

        if (diffInDays > 31) {
            return true;
        } else {
            return false;
        }
    }

}
