/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.externo.ejb.funciones;

import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.externo.ejb.generico.ConnectionManagerSqlServer;
import com.saviasaludeps.intrasavia.externo.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.integra.funcion.FechaContrato;
import com.saviasaludeps.intrasavia.integra.funcion.FechaContratoRemoto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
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
@Remote(FechaContratoRemoto.class)
@Local(FechaContratoLocal.class)
public class FechaContratoServicio extends GenericoServicio implements FechaContratoLocal, FechaContratoRemoto {

    private static final int COLUMNA_RESULTADO = 1;
    
    @Override
    public String editar(FechaContrato fechaContrato, BaseDatos baseDatos) {
        String mensaje = "";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        StringBuilder sql = null;

        try {
            conn = ConnectionManagerSqlServer.getInstance().getConnection(baseDatos);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
            String fechaComoCadena = sdf.format(fechaContrato.getFechaContrato());

            sql = new StringBuilder();
            sql.append("SELECT * FROM OPENQUERY([SAVIA_SOMOSMAS], ");
            sql.append("'SELECT db_savia.intercambio.fn_actualizar_fecha_fin_contrato(''");
            sql.append(fechaContrato.getNumeroContrato());
            sql.append("'',''");
            sql.append(fechaComoCadena);
            sql.append("'')' ) AS D");

            pstmt = conn.prepareStatement(sql.toString());
            rs = pstmt.executeQuery();

            if (rs.next()) {
                mensaje = rs.getString(COLUMNA_RESULTADO);
            }

        } catch (Exception ex) {
            Logger.getLogger(FechaContratoServicio.class.getName()).log(Level.SEVERE, null, ex);
            return "";
        }

        return mensaje;
    }

}
