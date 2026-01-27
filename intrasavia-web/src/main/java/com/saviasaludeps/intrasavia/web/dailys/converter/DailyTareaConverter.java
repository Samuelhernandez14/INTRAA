package com.saviasaludeps.intrasavia.web.dailys.converter;

import com.saviasaludeps.intrasavia.dominio.dailys.DailyTarea;
import com.saviasaludeps.intrasavia.web.dailys.bean.DailyRegistroBean;
import java.util.Map;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

/**
 *
 * @author AYPUERTA03-0347
 */
@FacesConverter("dailyTareaConverter")
public class DailyTareaConverter implements Converter {

    @Override
    public DailyTarea getAsObject(FacesContext context, UIComponent component, String value) {
        // Validar si el valor es null, vacío, o es el placeholder "--"
        if (value == null || value.trim().isEmpty() || value.equals("--")) {
            return null;
        }
        
        try {
            Map<String, Object> viewMap = FacesContext.getCurrentInstance().getViewRoot().getViewMap();
            DailyRegistroBean service = (DailyRegistroBean) viewMap.get("dailyRegistroBean");
            
            if (service != null && service.getHashTareas() != null) {
                int targetId = Integer.parseInt(value);
                // Usar el HashMap para búsqueda más eficiente
                return service.getHashTareas().get(targetId);
            }
        } catch (NumberFormatException e) {
            System.err.println("Error converting tarea - valor no numérico: " + value);
            return null;
        } catch (Exception e) {
            System.err.println("Error converting tarea: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
        
        return null;
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if (value == null) {
            return "";
        }
        
        if (value instanceof DailyTarea) {
            DailyTarea tarea = (DailyTarea) value;
            if (tarea.getId() != null) {
                return String.valueOf(tarea.getId());
            }
        }
        
        return "";
    }
}