/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.integra.funcion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import java.util.List;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface DiagnosticoRemoto {
    
    List<Diagnostico> consultarDiagnosticos(ParamConsulta paramConsulta, BaseDatos baseDatos) throws  Exception;
    
    Integer contarDiagnosticos(ParamConsulta paramConsulta, BaseDatos baseDatos) throws Exception;
    
    String consultarByCodigo(String codigo, BaseDatos baseDatos);
    
    String editar(Diagnostico diagnostico, BaseDatos baseDatos);
}
