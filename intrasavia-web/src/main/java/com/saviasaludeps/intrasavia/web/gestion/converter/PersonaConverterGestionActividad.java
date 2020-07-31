/**
 * Clase que convierte la selección de un objeto tipo Personas
 * a areapara el caso del componente SelectOneMenu de PrimeFaces.
 *
 * @author ripalacios
 * @since 06-11-2018
 */
package com.saviasaludeps.intrasavia.web.gestion.converter;

import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.gestion.bean.GestionActividadBean;

import java.util.Map;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@FacesConverter("personaConverterGestionActividad")
public class PersonaConverterGestionActividad implements Converter {

    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String value) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

//    @Override
//    public Persona getAsObject(FacesContext context, UIComponent component, String value) {
//        Persona obj = null;
//        if (value != null && value.trim().length() > 0) {
//            try {
//                Map<String, Object> viewMap = FacesContext.getCurrentInstance().getViewRoot().getViewMap();
//                GestionActividadBean service = (GestionActividadBean) viewMap.get("gestionActividadBean");
//                for (Persona objRec : service.getListaPersonas()) {
//                    if (Integer.parseInt(value) == objRec.getId()) {
//                        obj = objRec;
//                        break;
//                    }
//                }
//            } catch (NumberFormatException e) {
////                throw new ConverterException(new FacesMessage(FacesMessage.SEVERITYERROR, "Error de Conversión", "Ubicación Inválida."));
//            }
//        } else {
//            return null;
//        }
//        return obj;
//    }
//
//    @Override
//    public String getAsString(FacesContext context, UIComponent component, Object value) {
//        if (value != null) {
//            return String.valueOf(((Persona) value).getId());
//        } else {
//            return null;
//        }
//    }

}
