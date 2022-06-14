/**
 * Clase que convierte la selección de un objeto tipo Proyectos
 * a areapara el caso del componente SelectOneMenu de PrimeFaces.
 *
 * @author ripalacios
 * @since 06-11-2018
 */
package com.saviasaludeps.intrasavia.web.gestion.converter;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestro;
import com.saviasaludeps.intrasavia.web.gestion.bean.GPReporteBean;
import java.util.Map;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@FacesConverter("gpReporteConverterSede")
public class GPReporteConverterSede implements Converter {

    @Override
    public GnMaestro getAsObject(FacesContext context, UIComponent component, String value) {
        GnMaestro obj = null;
        try {
            if (value != null && value.trim().length() > 0) {
                Map<String, Object> viewMap = FacesContext.getCurrentInstance().getViewRoot().getViewMap();
                GPReporteBean service = (GPReporteBean) viewMap.get("gpReporteBean");
                for (GnMaestro objRec : service.getListaSedes()) {
                    if (Integer.parseInt(value) == objRec.getId()) {
                        obj = objRec;
                        break;
                    }
                }
            } else {
                obj = null;
            }
        } catch (NumberFormatException e) {
            obj = null;
        }
        return obj;
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if (value != null) {
            return String.valueOf(((GnMaestro) value).getId());
        } else {
            return null;
        }
    }

}
