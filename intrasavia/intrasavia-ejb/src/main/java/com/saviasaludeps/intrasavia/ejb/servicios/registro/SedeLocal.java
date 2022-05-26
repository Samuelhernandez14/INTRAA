/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.registro;

import com.saviasaludeps.intrasavia.ejb.entidades.GnZonas;
import java.util.List;
import javax.ejb.Local;
import javax.persistence.EntityManager;

/**
 *
 * @author ripalacios
 */
@Local
public interface SedeLocal {
    
    /**
     * Consultar lista de botones activos
     * @param em
     * @param alertaId
     * @return
     * @throws Exception 
     */
    List<GnZonas> consultarPorAlerta(EntityManager em, int alertaId) throws Exception;
    
}
