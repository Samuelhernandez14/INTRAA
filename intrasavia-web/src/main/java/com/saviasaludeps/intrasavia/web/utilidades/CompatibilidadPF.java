/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.utilidades;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.primefaces.model.FilterMeta;

/**
 *
 * @author sgiraldov
 */
public class CompatibilidadPF {
    
    //Date a LocalDateTime
    public static LocalDateTime convertirDateToLocalDateTime(Date dateToConvert) {
        return dateToConvert.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
    }

    //Hash String FilterMeta to Filter String Obj
    public static HashMap<String, Object> ConvertirFiltroMetaToHash(Map<String, FilterMeta> filtros) {
        HashMap<String, Object> filtroObj = new HashMap<>();
        filtros.entrySet().forEach(filtroMeta -> {
            if (filtroMeta.getValue().getFilterValue() != null) {
                filtroObj.put(filtroMeta.getValue().getFilterField(), filtroMeta.getValue().getFilterValue());
            }
        });
        return filtroObj;
    }
    
}
