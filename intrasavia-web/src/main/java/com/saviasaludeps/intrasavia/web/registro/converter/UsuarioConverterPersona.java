/**
 * Clase que convierte la selección de un objeto tipo Usuarios
 * a usuariopara el caso del componente SelectOneMenu de PrimeFaces.
 *
 * @author ripalacios
 * @since 17-16-2016
 */
package com.saviasaludeps.intrasavia.web.registro.converter;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.web.registro.bean.PersonaBean;

import java.util.Map;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@FacesConverter("usuarioConverterPersona")
public class UsuarioConverterPersona implements Converter {

    @Override
    public Usuario getAsObject(FacesContext context, UIComponent component, String value) {
        Usuario obj = null;
        if (value != null && value.trim().length() > 0) {
            try {
                Map<String, Object> viewMap = FacesContext.getCurrentInstance().getViewRoot().getViewMap();
                PersonaBean service = (PersonaBean) viewMap.get("personaBean");
                for (Usuario objRec : service.getListaUsuarios()) {
                    if (Integer.parseInt(value) == objRec.getId()) {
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
        return obj;
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if (value != null) {
            return String.valueOf(((Usuario) value).getId());
        } else {
            return null;
        }
    }

}
