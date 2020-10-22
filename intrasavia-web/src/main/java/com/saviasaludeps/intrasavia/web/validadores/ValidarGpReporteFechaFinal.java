package com.saviasaludeps.intrasavia.web.validadores;

import com.saviasaludeps.intrasavia.dominio.gestion.GpReporteTarea;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.component.UISelectItem;
import javax.faces.component.UISelectOne;
import javax.faces.context.FacesContext;
import javax.faces.validator.FacesValidator;
import javax.faces.validator.Validator;
import javax.faces.validator.ValidatorException;

@FacesValidator("validarGpReporteFechaFinal")
public class ValidarGpReporteFechaFinal implements Validator {

    @Override
    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        if (value == null) {
            return;
        }
        UIInput objetoFechaDesde = (UIInput) component.getAttributes().get("fechaDesde");
        UISelectOne objetoTipo = (UISelectOne) component.getAttributes().get("tipoInforme");
        List lista = objetoTipo.getChildren();
        Object obj = objetoTipo.getValue();

        if (objetoFechaDesde == null) {
            throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR, "ERROR: ", "Por favor ingresa la fecha inicial"));
        } else if (objetoFechaDesde.getValue() == null) {
            throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR, "ERROR: ", "Por favor ingresa la fecha inicial"));
        }
        Date fechaDesde = (Date) objetoFechaDesde.getValue();
        Date fechaHasta = (Date) value;
        java.util.Calendar c = java.util.Calendar.getInstance();
        c.add(java.util.Calendar.DAY_OF_MONTH, 1);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        c.set(Calendar.MILLISECOND, 0);
        if (fechaHasta.before(fechaDesde)) {
            throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR, "ERROR: ", "La fecha inicial debe ser menor o igual a la fecha final"));
        }
        if (objetoTipo == null) {
            throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR, "ERROR: ", "Debe indicar un tipo"));
        }
        long difMilesimas = Math.abs(fechaDesde.getTime() - fechaHasta.getTime());
        Integer tipo = (Integer) objetoTipo.getValue();
        if (tipo != null) {
            if (TimeUnit.DAYS.convert(difMilesimas, TimeUnit.MILLISECONDS) > 30 && tipo == GpReporteTarea.TIPO_DIARIO) {
                throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR, "ERROR: ", "Solo se permiten consultas de un rango máximo de 30 días cuando el tipo es diario"));
            }
            if (TimeUnit.DAYS.convert(difMilesimas, TimeUnit.MILLISECONDS) < 60 && tipo == GpReporteTarea.TIPO_MENSUAL) {
                throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR, "ERROR: ", "Solo se permiten consultas de un rango minimo de 60 días cuando el tipo es mensual"));
            }
            if (TimeUnit.DAYS.convert(difMilesimas, TimeUnit.MILLISECONDS) < 365 && tipo == GpReporteTarea.TIPO_ANUAL) {
                throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR, "ERROR: ", "Solo se permiten consultas de un rango minimo de 365 días cuando el tipo es anual"));
            }
        } else {
            throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR, "ERROR: ", "No se detecto el tipo"));
        }

    }

}
