package com.saviasaludeps.intrasavia.web.dailys.converter;

import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.dailys.bean.DailyTareaBean;

import java.util.Map;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@FacesConverter("personaConverter")
public class PersonaConverter implements Converter {

    @Override
    public Persona getAsObject(FacesContext context, UIComponent component, String value) {

        Persona obj = null;
        if (value != null && value.trim().length() > 0) {
            try {
                Map<String, Object> viewMap = FacesContext.getCurrentInstance().getViewRoot().getViewMap();
                DailyTareaBean service = (DailyTareaBean) viewMap.get("dailyTareaBean");

                if (service != null && service.getListaPersonas() != null) {
                    int targetId = Integer.parseInt(value);

                    for (Persona objRec : service.getListaPersonas()) {
                        if (targetId == objRec.getId()) {
                            obj = objRec;
                            break;
                        }
                    }
                }

            } catch (NumberFormatException e) {
                System.err.println("Error converting persona: " + e.getMessage());
            }
        }

        return obj;
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {

        if (value != null && value instanceof Persona) {
            Persona persona = (Persona) value;
            String id = String.valueOf(persona.getId());
            return id;
        }

        return null;
    }
}