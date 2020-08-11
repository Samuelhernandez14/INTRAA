/**
 * Clase que convierte la selección de un objeto tipo Proyectos
 * a areapara el caso del componente SelectOneMenu de PrimeFaces.
 *
 * @author ripalacios
 * @since 06-11-2018
 */
package com.saviasaludeps.intrasavia.web.gestion.converter;

import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.web.gestion.bean.KanbanBean;

import java.util.Map;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@FacesConverter("proyectoConverterKanban")
public class ProyectoConverterKanban implements Converter {

    @Override
    public Proyecto getAsObject(FacesContext context, UIComponent component, String value) {
        Proyecto obj = null;
        if (value != null && value.trim().length() > 0) {
            try {
                Map<String, Object> viewMap = FacesContext.getCurrentInstance().getViewRoot().getViewMap();
                KanbanBean service = (KanbanBean) viewMap.get("kanbanBean");
                if (service.getListaProyectos()!=null) {
                    for (Proyecto objRec : service.getListaProyectos()) {
                        if (Integer.parseInt(value) == objRec.getId()) {
                            obj = objRec;
                            break;
                        }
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
            return String.valueOf(((Proyecto) value).getId());
        } else {
            return null;
        }
    }

}
