/**
 * Clase que convierte la selección de un objeto tipo Areas
 * a areapara el caso del componente SelectOneMenu de PrimeFaces.
 *
 * @author ripalacios
 * @since 06-11-2018
 */
package com.saviasaludeps.intrasavia.web.gestion.converter;

import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.web.gestion.bean.ProyectoBean;

import java.util.Map;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@FacesConverter("areaConverterProyectoFiltro")
public class AreaConverterProyectoFiltro implements Converter {

    @Override
    public Area getAsObject(FacesContext context, UIComponent component, String value) {
        Area obj = null;
        if (value != null && value.trim().length() > 0) {
            try {
                Map<String, Object> viewMap = FacesContext.getCurrentInstance().getViewRoot().getViewMap();
                ProyectoBean service = (ProyectoBean) viewMap.get("proyectoBean");
                for (Area objRec : service.getListaAreasFiltro()) {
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
            return String.valueOf(((Area) value).getId());
        } else {
            return null;
        }
    }

}
