/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.contrato.converter;

import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.contrato.bean.ContratoBean;
import java.util.Map;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

/**
 *
 * @author sgiraldov
 */
@FacesConverter("personaConverterContrato")
public class PersonaConverterContrato implements Converter {

    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String value) {
        Persona obj = null;
        if (value != null && value.trim().length() > 0) {
            try {
                Map<String, Object> viewMap = FacesContext.getCurrentInstance().getViewRoot().getViewMap();
                ContratoBean service = (ContratoBean) viewMap.get("contratoBean");
                for (Persona objRec : service.getListaPersonas()) {
                    if (Integer.parseInt(value) == objRec.getId()) {
                        obj = objRec;
                        break;
                    }
                }
            } catch (NumberFormatException e) {
            }
        } else {
            return null;
        }
        return obj;
    }

    @Override
    public String getAsString(FacesContext fc, UIComponent uic, Object value) {
        if (value != null) {
            return String.valueOf(((Persona) value).getId());
        } else {
            return null;
        }
    }
    
}
