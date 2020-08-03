/**
 * Clase que convierte la selección de un objeto tipo Proyectos
 * a areapara el caso del componente SelectOneMenu de PrimeFaces.
 *
 * @author ripalacios
 * @since 06-11-2018
 */
package com.saviasaludeps.intrasavia.web.gestion.converter;

import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.web.gestion.bean.TareaBean;

import java.util.Map;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@FacesConverter("agrupadorHijoConverterTarea")
public class AgrupadorHijoConverterTarea implements Converter {

    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String value) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

//    @Override
//    public Agrupador getAsObject(FacesContext context, UIComponent component, String value) {
//        Agrupador obj = null;
//        if (value != null && value.trim().length() > 0) {
//            try {
//                Map<String, Object> viewMap = FacesContext.getCurrentInstance().getViewRoot().getViewMap();
//                TareaBean service = (TareaBean) viewMap.get("tareaBean");
//                for (Agrupador objRec : service.getListaAgrupadoresHijo()) {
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
//            return String.valueOf(((Agrupador) value).getId());
//        } else {
//            return null;
//        }
//    }

}
