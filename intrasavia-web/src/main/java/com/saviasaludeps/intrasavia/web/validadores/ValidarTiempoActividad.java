
package com.saviasaludeps.intrasavia.web.validadores;

import com.saviasaludeps.intrasavia.dominio.gestion.Actividad;
import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.validator.FacesValidator;
import javax.faces.validator.Validator;
import javax.faces.validator.ValidatorException;

@FacesValidator("validarTiempoActividad")
public class ValidarTiempoActividad implements Validator {

    @Override
    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        if (value == null) {
            return;
        }
        int tiempoActividad = (int) value;
        if (tiempoActividad<Actividad.TIEMPO_MINIMO) {
            throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR, "ERROR: ", "El tiempo minimo para una actividad es de 30 minutos"));
        }
    }

}
