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

@FacesConverter("agrupadorPadreConverterAgrupador")
public class AgrupadorPadreConverterAgrupador implements Converter {

    @Override
    public Agrupador getAsObject(FacesContext context, UIComponent component, String value) {
        Agrupador obj = null;
        if (value != null && value.trim().length() > 0) {
            try {
                Map<String, Object> viewMap = FacesContext.getCurrentInstance().getViewRoot().getViewMap();
                AgrupadorBean service = (AgrupadorBean) viewMap.get("agrupadorBean");
                
                for (Agrupador objRec : service.getListaAgrupadoresPadre()) {
                    if (Integer.parseInt(value) == objRec.getId()) {
                        obj = objRec;
                        break;
                    }
                }
            } catch (NumberFormatException e) { }
        } else {
            return new Agrupador();
        }
        return obj;
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if (value != null) {
            return String.valueOf(((Agrupador) value).getId());
        } else {
            return null;
        }
    }

}
