/**
 * Clase que convierte la selección de un objeto tipo Ordenes
 * a ordenpara el caso del componente SelectOneMenu de PrimeFaces.
 *
 * @author ripalacios
 * @since 06-11-2018
 */
package com.saviasaludeps.intrasavia.web.financiero.converter;

import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.web.financiero.bean.OrdenBean;

import java.util.Map;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@FacesConverter("proveedorConverterOrden")
public class ProveedorConverterOrden implements Converter {

    @Override
    public Proveedor getAsObject(FacesContext context, UIComponent component, String value) {
        Proveedor obj = null;
        if (value != null && value.trim().length() > 0) {
            try {
                Map<String, Object> viewMap = FacesContext.getCurrentInstance().getViewRoot().getViewMap();
                OrdenBean service = (OrdenBean) viewMap.get("ordenBean");
                for (Proveedor objRec : service.getListaProveedores()) {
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
            return String.valueOf(((Proveedor) value).getId());
        } else {
            return null;
        }
    }

}
