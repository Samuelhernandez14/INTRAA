/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.negocio.mesa;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.mesa.MsTiketCumplimiento;
import java.util.List;

/**
 *
 * @author sgiraldov
 */
public interface MsTiketCumplimientoRemoto {

    /**
     * Consulta el objeto dado el id
     *
     * @param id
     * @return
     * @throws Exception
     */
    MsTiketCumplimiento consultar(int id) throws Exception;

    /**
     * Inserta el objeto
     *
     * @param obj
     * @return
     * @throws Exception
     */
    int insertar(MsTiketCumplimiento obj) throws Exception;

    /**
     * Elimina el objeto
     *
     * @param id
     * @return
     * @throws Exception
     */
    MsTiketCumplimiento eliminar(int id) throws Exception;
    
    /**
     * Lista los cumplimientos por id tiket
     * @param idTiket
     * @return
     * @throws Exception 
     */
    List<MsTiketCumplimiento> consultarPorIdTiket(int idTiket) throws Exception;
    
    /**
     * Lista los cumplimientos por id Ans
     * @param idAns
     * @return
     * @throws Exception 
     */
    List<MsTiketCumplimiento> consultarPorIdAns(int idAns) throws Exception;
    
}
