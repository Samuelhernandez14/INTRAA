/**
 * Clase que convierte la selección de un objeto tipo Perfiles
 * a perfil para el caso del componente SelectOneMenu de PrimeFaces.
 *
 * @author ripalacios
 * @since 17-16-2016
 */
package com.saviasaludeps.intrasavia.web.registro.converter;

import com.saviasaludeps.intrasavia.dominio.administracion.Perfil;
import com.saviasaludeps.intrasavia.web.registro.bean.PersonaBean;

import java.util.Map;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@FacesConverter("perfilConverterPersona")
public class PerfilConverterPersona implements Converter {

    @Override
    public Perfil getAsObject(FacesContext context, UIComponent component, String value) {
        Perfil obj = null;
        if (value != null && value.trim().length() > 0) {
            try {
                Map<String, Object> viewMap = FacesContext.getCurrentInstance().getViewRoot().getViewMap();
                PersonaBean service = (PersonaBean) viewMap.get("personaBean");
//                for (Perfil objRec : service.getListaPerfiles()) {
//                    if (Integer.parseInt(value) == objRec.getId()) {
//                        obj = objRec;
//                        break;
//                    }
//                }
            } catch (NumberFormatException e) {
//                throw new ConverterException(new FacesMessage(FacesMessage.SEVERITYERROR, "Error de Conversión", "Ubicación Inválida."));
            }
        } else {
            return null;
        }
        return obj;
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if (value != null) {
            return String.valueOf(((Perfil) value).getId());
        } else {
            return null;
        }
    }

}
