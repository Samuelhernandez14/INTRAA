/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.externo.ejb.funciones;

import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.externo.ejb.generico.ConnectionManagerSqlServer;
import com.saviasaludeps.intrasavia.externo.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.integra.funcion.RestaurarPrescripcion;
import com.saviasaludeps.intrasavia.integra.funcion.RestaurarPrescripcionRemoto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;

/**
 *
 * @author Jaime Andres Olarte
 */
@Stateless
@Remote(RestaurarPrescripcionRemoto.class)
@Local(RestaurarPrescripcionLocal.class)
public class RestaurarPrescripcionServicio extends GenericoServicio implements RestaurarPrescripcionLocal, RestaurarPrescripcionRemoto {

    private static final int COLUMNA_RESULTADO = 1;
    
    @Override
    public String crear(RestaurarPrescripcion restaurarPrescripcion, BaseDatos baseDatos) {
        String mensaje = "";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        StringBuilder sql = null;
        
        try {
            conn = ConnectionManagerSqlServer.getInstance().getConnection(baseDatos);
            sql = new StringBuilder();
            sql.append("SELECT * FROM OPENQUERY([SAVIA_SOMOSMAS], ");
            sql.append("'SELECT db_savia.intercambio.fn_restaurar_prescripcion(''");
            sql.append(restaurarPrescripcion.getNumeroPrescripcion());
            sql.append("'',''");
            sql.append(restaurarPrescripcion.getConsecutivo());
            sql.append("'',''");
            sql.append(restaurarPrescripcion.getTipoTecnologia());
            sql.append("'')'");
            sql.append(") AS D ");
            
            pstmt = conn.prepareStatement(sql.toString());
            rs = pstmt.executeQuery();

            if (rs.next()) {
                mensaje = rs.getString(COLUMNA_RESULTADO);
            }
            
        } catch (Exception ex) {
            Logger.getLogger(RestaurarPrescripcionServicio.class.getName()).log(Level.SEVERE, null, ex);
            return "";
        }
        
        return mensaje;
    }
    
}
