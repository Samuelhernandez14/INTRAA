/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.administracion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.DiaHabil;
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
    private DiaHabil objeto;
    private List<DiaHabil> registros;
    private ScheduleModel lazyEventModel;
    private Date selectedDate;

    public Date getSelectedDate() {
        return selectedDate;
    }

    public void setSelectedDate(Date selectedDate) {
        this.selectedDate = selectedDate;
    }

    public CalendarioBean() {
        this.objeto = new DiaHabil();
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
                getParamConsulta().setParametroConsulta1(start);
                getParamConsulta().setParametroConsulta2(end);
                refrescar();
                for (DiaHabil obj : getRegistros()) {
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

    public DiaHabil getObjeto() {
        return objeto;
    }

    public void setObjeto(DiaHabil objeto) {
        this.objeto = objeto;
    }

    public List<DiaHabil> getRegistros() {
        return registros;
    }

    public void setRegistros(List<DiaHabil> registros) {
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
        try {
            DateFormat formatoFecha = new SimpleDateFormat("yyyy/MM/dd");
            Date fechaActual = formatoFecha.parse(formatoFecha.format(new Date()));
            Date fechaSeleccionada = formatoFecha.parse(formatoFecha.format(date));
            if (fechaSeleccionada.before(fechaActual)) {
                addError("La fecha no está disponible");
                setObjeto(new DiaHabil());
            } else {
                DiaHabil obj = new DiaHabil();
                obj.setFecha(fechaSeleccionada);
                Calendar cal = Calendar.getInstance();
                cal.setTime((Date) obj.getFecha());
                obj.setAgno(cal.get(Calendar.YEAR));
                obj.setHabil(false);
                setObjeto(obj);
                super.setAccion(ACCION_MODIFICAR);
                getCalendarioServicio().Accion(this);
            }
        } catch (ParseException e) {
            addError(e.getMessage());
        } catch (Exception e) {
            addError(e.getMessage());
        }
        PrimeFaces.current().ajax().update("frmCalendario");
        generarMensajes();
    }
    
    public void onDateSelect(SelectEvent selectEvent) {
        try {
            DateFormat formatoFecha = new SimpleDateFormat("yyyy/MM/dd");
            Date fechaActual = formatoFecha.parse(formatoFecha.format(new Date()));
            Date fechaSeleccionada = formatoFecha.parse(formatoFecha.format((Date) selectEvent.getObject()));
            if (fechaSeleccionada.before(fechaActual)) {
                setObjeto(new DiaHabil());
                throw new Exception("No es posible cambiar días anteriores al actual");                
            } else {
                DiaHabil obj = new DiaHabil();
                obj.setFecha(fechaSeleccionada);
                Calendar cal = Calendar.getInstance();
                cal.setTime((Date) obj.getFecha());
                obj.setAgno(cal.get(Calendar.YEAR));
                obj.setHabil(false);
                setObjeto(obj);
                super.setAccion(ACCION_MODIFICAR);
                getCalendarioServicio().Accion(this);                
            }
            setSelectedDate(fechaSeleccionada);
            PrimeFaces.current().ajax().update("frmCalendario");
        } catch (ParseException e) {
            addError(e.getMessage());
        } catch (Exception e) {
            addError(e.getMessage());
        }        
        generarMensajes();
    }

}
