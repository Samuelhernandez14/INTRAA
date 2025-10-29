/**
 * Clase que convierte la selección de un objeto tipo Area
 * para el caso del componente SelectOneMenu de PrimeFaces en DailyDailyBean.
 *
 * @author AYPUERTA03-0347
 */
package com.saviasaludeps.intrasavia.web.dailys.converter;

import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.web.dailys.bean.DailyDailyBean;

import java.util.Map;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@FacesConverter("areaConverterDaily")
public class AreaConverterDaily implements Converter {

    @Override
    public Area getAsObject(FacesContext context, UIComponent component, String value) {

        Area obj = null;
        if (value != null && value.trim().length() > 0) {
            try {
                Map<String, Object> viewMap = FacesContext.getCurrentInstance().getViewRoot().getViewMap();
                DailyDailyBean service = (DailyDailyBean) viewMap.get("dailyDailyBean");

                if (service != null && service.getListaAreas() != null) {
                    int targetId = Integer.parseInt(value);

                    for (Area objRec : service.getListaAreas()) {
                        if (targetId == objRec.getId()) {
                            obj = objRec;
                            break;
                        }
                    }
                }

            } catch (NumberFormatException e) {
                System.err.println("Error converting area: " + e.getMessage());
            }
        }

        return obj;
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {

        if (value != null && value instanceof Area) {
            Area area = (Area) value;
            String id = String.valueOf(area.getId());
            return id;
        }

        return null;
    }

}
