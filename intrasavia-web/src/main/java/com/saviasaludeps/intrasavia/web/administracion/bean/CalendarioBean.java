/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.administracion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.GnDiaHabil;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.utilidades.DateUtils;
import com.saviasaludeps.intrasavia.web.administracion.servicio.CalendarioServicioIface;
import com.saviasaludeps.intrasavia.web.administracion.servicio.CalendarioServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.PrimeFaces;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.DefaultScheduleEvent;
import org.primefaces.model.LazyScheduleModel;
import org.primefaces.model.ScheduleEvent;
import org.primefaces.model.ScheduleModel;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class CalendarioBean extends Url {

    private CalendarioServicioIface calendarioServicio;
    private GnDiaHabil objeto;
    private List<GnDiaHabil> registros;
    private ScheduleModel lazyEventModel;
    private Date selectedDate;

    public Date getSelectedDate() {
        return selectedDate;
    }

    public void setSelectedDate(Date selectedDate) {
        this.selectedDate = selectedDate;
    }

    public CalendarioBean() {
        this.objeto = new GnDiaHabil();
        Modulo _mod = super.validarModulo(Modulo.ID_CALENDARIO);
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(_mod);
        }
    }

    @PostConstruct
    public void init() {
        lazyEventModel = new LazyScheduleModel() {
            @Override
            public void loadEvents(LocalDateTime start, LocalDateTime end) {
                getParamConsulta().setParametroConsulta1(DateUtils.asDate(start));
                getParamConsulta().setParametroConsulta2(DateUtils.asDate(end));
                refrescar();
                for (GnDiaHabil obj : getRegistros()) {
                    DefaultScheduleEvent event = new DefaultScheduleEvent("", DateUtils.asLocalDateTime(obj.getFecha()), DateUtils.asLocalDateTime(obj.getFecha()), true);
                    event.setStyleClass("myclass");
                    addEvent(event);
                }
            }
        };
    }

    public CalendarioServicioIface getCalendarioServicio() {
        if (calendarioServicio == null) {
            calendarioServicio = new CalendarioServicioImpl();
        }
        return calendarioServicio;
    }

    public void setCalendarioServicio(CalendarioServicioIface calendarioServicio) {
        this.calendarioServicio = calendarioServicio;
    }

    public GnDiaHabil getObjeto() {
        return objeto;
    }

    public void setObjeto(GnDiaHabil objeto) {
        this.objeto = objeto;
    }

    public List<GnDiaHabil> getRegistros() {
        return registros;
    }

    public void setRegistros(List<GnDiaHabil> registros) {
        this.registros = registros;
    }

    public ScheduleModel getLazyEventModel() {
        return lazyEventModel;
    }

    public void setLazyEventModel(ScheduleModel lazyEventModel) {
        this.lazyEventModel = lazyEventModel;
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getCalendarioServicio().Accion(this);
    }

    public void onEventSelect(SelectEvent selectEvent) {
        ScheduleEvent event = (ScheduleEvent) selectEvent.getObject();
        LocalDateTime date = event.getStartDate();
        Date fechaActual = new Date();
        Date fechaSeleccionada = DateUtils.asDate(date);
        if (fechaSeleccionada.before(fechaActual)) {
            addError("No es posible cambiar días anteriores al actual");
            setObjeto(new GnDiaHabil());
        } else {
            GnDiaHabil obj = new GnDiaHabil();
            obj.setFecha(fechaSeleccionada);
            Calendar cal = Calendar.getInstance();
            cal.setTime((Date) obj.getFecha());
            obj.setAgno(cal.get(Calendar.YEAR));
            obj.setHabil(false);
            setObjeto(obj);
            super.setAccion(ACCION_MODIFICAR);
            getCalendarioServicio().Accion(this);
        }
        PrimeFaces.current().ajax().update("frmCalendario");
        generarMensajes();
    }
    
    public void onDateSelect(SelectEvent selectEvent) {
        LocalDateTime date = (LocalDateTime) selectEvent.getObject();
        Date fechaActual = new Date();
        Date fechaSeleccionada = DateUtils.asDate(date);
        if (fechaSeleccionada.before(fechaActual)) {
            addError("No es posible cambiar días anteriores al actual");
            setObjeto(new GnDiaHabil());
        } else {
            GnDiaHabil obj = new GnDiaHabil();
            obj.setFecha(fechaSeleccionada);
            Calendar cal = Calendar.getInstance();
            cal.setTime((Date) obj.getFecha());
            obj.setAgno(cal.get(Calendar.YEAR));
            obj.setHabil(false);
            setObjeto(obj);
            super.setAccion(ACCION_MODIFICAR);
            getCalendarioServicio().Accion(this);
        }
        PrimeFaces.current().ajax().update("frmCalendario");
        generarMensajes();
    }

}
