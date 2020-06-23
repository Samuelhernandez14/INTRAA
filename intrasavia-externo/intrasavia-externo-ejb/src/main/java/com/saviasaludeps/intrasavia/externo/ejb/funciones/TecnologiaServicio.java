/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.externo.ejb.funciones;

import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.externo.ejb.generico.ConnectionManagerSqlServer;
import com.saviasaludeps.intrasavia.externo.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.integra.funcion.Tecnologia;
import com.saviasaludeps.intrasavia.integra.funcion.TecnologiaRemoto;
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
@Remote(TecnologiaRemoto.class)
@Local(TecnologiaLocal.class)
public class TecnologiaServicio extends GenericoServicio implements TecnologiaLocal, TecnologiaRemoto {

    private static final int COLUMNA_RESULTADO = 1;

    @Override
    public String editar(Tecnologia tecnologia, BaseDatos baseDatos) {
        String mensaje = "";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        StringBuilder sql = null;

        try {
            conn = ConnectionManagerSqlServer.getInstance().getConnection(baseDatos);
            sql = new StringBuilder();
            sql.append("SELECT * FROM OPENQUERY([SAVIA_SOMOSMAS], ");
            sql.append("'SELECT db_savia.intercambio.fn_actualizacion_procedimientos(''");
            sql.append(tecnologia.getCodigoPropio());
            sql.append("'',");

            if (tecnologia.getDescripcion().trim() == null
                    || tecnologia.getDescripcion().trim().isEmpty()) {
                sql.append("null");
            } else {
                sql.append("''");
                sql.append(tecnologia.getDescripcion());
                sql.append("''");
            }
            sql.append(",");
            if (tecnologia.getNivelComplejidadServicio() == null
                    || tecnologia.getNivelComplejidadServicio().trim().isEmpty()) {
                sql.append("null");
            } else {
                sql.append("''");
                sql.append(tecnologia.getNivelComplejidadServicio());
                sql.append("''");
            }
            sql.append(",");
            if (tecnologia.getCodigoServicio() == null
                    || tecnologia.getCodigoServicio().trim().isEmpty()) {
                sql.append("null");
            } else {
                sql.append("''");
                sql.append(tecnologia.getCodigoServicio());
                sql.append("''");
            }
            sql.append(",");
            if (tecnologia.getAmbitoModalidad() == null
                    || tecnologia.getAmbitoModalidad().trim().isEmpty()) {
                sql.append("null");
            } else {
                sql.append("''");
                sql.append(tecnologia.getAmbitoModalidad());
                sql.append("''");
            }
            sql.append(",");
            if (tecnologia.getNivelComplejidadCups() == null) {
                sql.append("null");
            } else {
                sql.append("''");
                sql.append(tecnologia.getNivelComplejidadCups());
                sql.append("''");
            }
            sql.append(",");
            if (tecnologia.getEdadInferior() == null) {
                sql.append("null");
            } else {
                sql.append("''");
                sql.append(tecnologia.getEdadInferior());
                sql.append(tecnologia.getEdadDadaInf());
                sql.append("''");
            }
            sql.append(",");
            if (tecnologia.getEdadSuperior() == null) {
                sql.append("null");
            } else {
                sql.append("''");
                sql.append(tecnologia.getEdadSuperior());
                sql.append(tecnologia.getEdadDadaSup());
                sql.append("''");
            }
            sql.append(",");
            if (tecnologia.getGenero() == null
                    || tecnologia.getGenero().trim().isEmpty()) {
                sql.append("null");
            } else {
                sql.append("''");
                sql.append(tecnologia.getGenero());
                sql.append("''");
            }
            sql.append(",");
            if (tecnologia.getTopePeriodo() == null
                    || tecnologia.getTopePeriodo().trim().isEmpty()) {
                sql.append("null");
            } else {
                sql.append("''");
                sql.append(tecnologia.getTopePeriodo());
                sql.append("''");
            }
            sql.append(",");
            if (tecnologia.getCantidadMaximaTope() == null) {
                sql.append("null");
            } else {
                sql.append("''");
                sql.append(tecnologia.getCantidadMaximaTope());
                sql.append("''");
            }
            sql.append(",");
            sql.append(tecnologia.getEsAltoCosto().equals("0") ? "null"
                    : tecnologia.getEsAltoCosto().equals("1") ? "true" : "false");
            sql.append(",");
            sql.append(tecnologia.getEsPrequirurgico().equals("0") ? "null"
                    : tecnologia.getEsPrequirurgico().equals("1") ? "true" : "false");
            sql.append(",");
            sql.append(tecnologia.getEsQuirurgico().equals("0") ? "null"
                    : tecnologia.getEsQuirurgico().equals("1") ? "true" : "false");
            sql.append(",");
            sql.append(tecnologia.getEsInternacion().equals("0") ? "null"
                    : tecnologia.getEsInternacion().equals("1") ? "true" : "false");
            sql.append(",");
            sql.append(tecnologia.getEventoUnico().equals("0") ? "null"
                    : tecnologia.getEventoUnico().equals("1") ? "true" : "false");
            sql.append(",");
            sql.append(tecnologia.getAutorizacionAutomatica().equals("0") ? "null"
                    : tecnologia.getAutorizacionAutomatica().equals("1") ? "true" : "false");
            sql.append(")' ");
            sql.append(") AS D ");

            pstmt = conn.prepareStatement(sql.toString());
            rs = pstmt.executeQuery();

            if (rs.next()) {
                mensaje = rs.getString(COLUMNA_RESULTADO);
            }
        } catch (Exception ex) {
            Logger.getLogger(TecnologiaServicio.class.getName()).log(Level.SEVERE, null, ex);
            return "";
        }

        return mensaje;
    }

}
