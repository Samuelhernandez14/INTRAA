/**
 * Clase que convierte la selección de un objeto tipo Personas
 * a areapara el caso del componente SelectOneMenu de PrimeFaces.
 *
 * @author ripalacios
 * @since 06-11-2018
 */
package com.saviasaludeps.intrasavia.web.gestion.converter;

import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.gestion.bean.ProyectoBean;

import java.util.Map;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@FacesConverter("personaConverterProyectoAutoComplete")
public class PersonaConverterProyectoAutoComplete implements Converter {

    @Override
    public Integer getAsObject(FacesContext context, UIComponent component, String value) {
        Persona obj = null;
        if (value != null && value.trim().length() > 0) {
            try {
                Map<String, Object> viewMap = FacesContext.getCurrentInstance().getViewRoot().getViewMap();
                ProyectoBean service = (ProyectoBean) viewMap.get("proyectoBean");
                for (Persona objRec : service.getListaPersonas()) {
                    if (objRec.getNombreCompleto().toLowerCase().contains(value.toLowerCase())) {
                        obj = objRec;
                        break;
                    }
                    if (objRec.getId().toString().equals(value)) {
                        obj = objRec;
                        break;
                    }
                }
            } catch (NumberFormatException e) {
//                throw new ConverterException(new FacesMessage(FacesMessage.SEVERITYERROR, "Error de Conversión", "Ubicación Inválida."));
            }
        } else {
            return null;
        }
        return obj.getId();
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if (value != null) {
            return String.valueOf(((Persona) value).getId());
        } else {
            return null;
        }
    }

}
