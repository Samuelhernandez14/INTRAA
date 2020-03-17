/**
 * Clase que convierte la selección de un objeto tipo Proyectos
 * a areapara el caso del componente SelectOneMenu de PrimeFaces.
 *
 * @author ripalacios
 * @since 06-11-2018
 */
package com.saviasaludeps.intrasavia.web.gestion.converter;

import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.web.gestion.bean.AgrupadorBean;

import java.util.Map;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@FacesConverter("agrupadorSelectConverterAgrupador")
public class AgrupadoSelectListConverterAgrupador implements Converter {

    @Override
    public String getAsObject(FacesContext context, UIComponent component, String value) {
        String obj = null;
        if (value != null && value.trim().length() > 0) {
            try {
                Map<String, Object> viewMap = FacesContext.getCurrentInstance().getViewRoot().getViewMap();
                AgrupadorBean service = (AgrupadorBean) viewMap.get("agrupadorBean");
                obj = value;
                
            } catch (NumberFormatException e) { }
        } else {
            return new String();
        }
        return obj;
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if (value != null) {
            return String.valueOf(value);
        } else {
            return null;
        }
    }

}
