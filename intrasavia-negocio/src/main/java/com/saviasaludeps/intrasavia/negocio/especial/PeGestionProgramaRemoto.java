/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.especial;

import com.saviasaludeps.intrasavia.dominio.especial.PeGestion;
import java.util.List;

/**
 *
 * @author Jaime Andres Olarte
 */
public interface PeGestionProgramaRemoto {

    /**
     * Inserta un registro PeAfiliadosProgramas
     *
     * @param obj
     * @return
     * @throws Exception
     */
    int insertar(PeGestion obj) throws Exception;
    
    List<PeGestion> consultarPorIdAfiliadoPrograma(int idAfiliadosProg) throws Exception;
}
