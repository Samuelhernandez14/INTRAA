/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.externo.ejb.funciones;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.externo.ejb.generico.ConnectionManagerSqlServer;
import com.saviasaludeps.intrasavia.externo.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.integra.funcion.Diagnostico;
import com.saviasaludeps.intrasavia.integra.funcion.DiagnosticoRemoto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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
@Remote(DiagnosticoRemoto.class)
@Local(DiagnosticoLocal.class)
public class DiagnosticoServicio extends GenericoServicio implements DiagnosticoLocal, DiagnosticoRemoto {

    private static final int COLUMNA_RESULTADO = 1;

    @Override
    public List<Diagnostico> consultarDiagnosticos(ParamConsulta paramConsulta, BaseDatos baseDatos) throws Exception {

        List<Diagnostico> diagnosticos = new ArrayList<Diagnostico>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        StringBuilder sql = null;
        Diagnostico diagnostico = null;
        int id = 0;

        try {
            conn = ConnectionManagerSqlServer.getInstance().getConnection(baseDatos);
            sql = new StringBuilder();
            sql.append("SELECT * FROM OPENQUERY( [SAVIA_SOMOSMAS], ");
            sql.append("'SELECT * FROM db_savia.maestro.v_maestro_diagnosticos_new ");

            if (paramConsulta.getFiltros() != null && !paramConsulta.getFiltros().isEmpty()) {
                sql.append(" WHERE 1=1 ");
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "capitulo":
                            sql.append("and \"capitulo\" = ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;                            
                        case "nombreCapitulo":
                            sql.append("and \"nombre capitulo\" ILIKE ''%");
                            sql.append(e.getValue());
                            sql.append("%''");
                            break;                                                        
                        case "codigoCIE3":
                            sql.append("and \"codigo CIE3\" = ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;
                        case "descripcionCIE3":
                            sql.append("and \"descripcion CIE3\" ILIKE ''%");
                            sql.append(e.getValue());
                            sql.append("%''");
                            break;                            
                        case "codigoCIE4":
                            sql.append("and \"codigo CIE4\" = ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;
                        case "descripcionCIE4":
                            sql.append("and \"descripcion CIE4\" ILIKE ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;
                        case "sexo":
                            sql.append("and \"sexo\" = ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;
                        case "edadInferior":
                            sql.append("and \"edad inferior\" = ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;
                        case "edadSuperior":
                            sql.append("and \"edad superior\" = ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;
                        case "altoCosto":
                            sql.append("and \"alto costo\" = ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;
                    }
                }
            }

            sql.append("') AS C ");
            sql.append("ORDER BY 5 ");
            sql.append("OFFSET ? ROWS ");
            sql.append("FETCH NEXT ? ROWS ONLY;");

            pstmt = conn.prepareStatement(sql.toString());
            pstmt.setInt(1, paramConsulta.getPrimerRegistro());
            pstmt.setInt(2, paramConsulta.getRegistrosPagina());
            rs = pstmt.executeQuery();

            while (rs.next()) {
                diagnostico = new Diagnostico();
                diagnostico.setId(id++);
                diagnostico.setCapitulo((Integer) rs.getInt(1));
                diagnostico.setNombreCapitulo((String) rs.getString(2));
                diagnostico.setCodigoCIE3((String) rs.getString(3));
                diagnostico.setDescripcionCIE3((String) rs.getString(4));
                diagnostico.setCodigoCIE4((String) rs.getString(5));
                diagnostico.setDescripcionCIE4((String) rs.getString(6));
                diagnostico.setSexo((String) rs.getString(7));
                diagnostico.setEdadInferior((String) rs.getString(8));
                diagnostico.setEdadSuperior((String) rs.getString(9));
                diagnostico.setAltoCostoString((String) rs.getString(10));
                diagnostico.setAltoCosto(diagnostico.getAltoCostoString().equals("SI") ? true : false);
                diagnosticos.add(diagnostico);
            }

        } catch (Exception ex) {
            throw new Exception(ex.getMessage());
        }

        return diagnosticos;
    }

    @Override
    public Integer contarDiagnosticos(ParamConsulta paramConsulta,BaseDatos baseDatos) throws Exception {

        Integer numeroRegistros = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        StringBuilder sql = null;

        try {
            conn = ConnectionManagerSqlServer.getInstance().getConnection(baseDatos);
            sql = new StringBuilder();
            sql.append("SELECT count(*) FROM OPENQUERY( [SAVIA_SOMOSMAS], ");
            sql.append("'SELECT * FROM db_savia.maestro.v_maestro_diagnosticos_new ");            
            
            if (paramConsulta.getFiltros() != null && !paramConsulta.getFiltros().isEmpty()) {
                sql.append(" WHERE 1=1 ");
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "capitulo":
                            sql.append("and \"capitulo\" = ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;                            
                        case "nombreCapitulo":
                            sql.append("and \"nombre capitulo\" ILIKE ''%");
                            sql.append(e.getValue());
                            sql.append("%''");
                            break;                                                        
                        case "codigoCIE3":
                            sql.append("and \"codigo CIE3\" = ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;
                        case "descripcionCIE3":
                            sql.append("and \"descripcion CIE3\" ILIKE ''%");
                            sql.append(e.getValue());
                            sql.append("%''");
                            break;                            
                        case "codigoCIE4":
                            sql.append("and \"codigo CIE4\" = ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;
                        case "descripcionCIE4":
                            sql.append("and \"descripcion CIE4\" ILIKE ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;
                        case "sexo":
                            sql.append("and \"sexo\" = ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;
                        case "edadInferior":
                            sql.append("and \"edad inferior\" = ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;
                        case "edadSuperior":
                            sql.append("and \"edad superior\" = ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;
                        case "altoCosto":
                            sql.append("and \"alto costo\" = ''");
                            sql.append(e.getValue());
                            sql.append("''");
                            break;
                    }
                }
            }
            
            sql.append("') AS C ;");

            pstmt = conn.prepareStatement(sql.toString());
            rs = pstmt.executeQuery();

            while (rs.next()) {
                numeroRegistros = (Integer) rs.getInt(1);
            }

        } catch (Exception ex) {
            throw new Exception(ex.getMessage());
        }

        return numeroRegistros;
    }

    @Override
    public String consultarByCodigo(String codigo, BaseDatos baseDatos) {
        String mensaje = "";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        StringBuilder sql = null;

        try {
            conn = ConnectionManagerSqlServer.getInstance().getConnection(baseDatos);
            sql = new StringBuilder();
            sql.append("SELECT * FROM OPENQUERY( [SAVIA_SOMOSMAS], ");
            sql.append("'SELECT db_savia.intercambio.get_diagnosticos(''");
            sql.append(codigo);
            sql.append("'')' ");
            sql.append(") AS D ");

            pstmt = conn.prepareStatement(sql.toString());
            rs = pstmt.executeQuery();

            if (rs.next()) {
                mensaje = rs.getString(COLUMNA_RESULTADO);
            }

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return ex.getMessage();
        }

        return mensaje;
    }

    @Override
    public String editar(Diagnostico diagnostico, BaseDatos baseDatos) {

        String mensaje = "";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        StringBuilder sql = null;

        try {
            conn = ConnectionManagerSqlServer.getInstance().getConnection(baseDatos);
            sql = new StringBuilder();
            sql.append("SELECT * FROM OPENQUERY( [SAVIA_SOMOSMAS], ");
            sql.append("'SELECT db_savia.intercambio.fn_actualizacion_diagnosticos(''");
            sql.append(diagnostico.getCodigoCIE4());
            sql.append("'',''");
            sql.append(diagnostico.getEdadInferior());
            sql.append("'',''");
            sql.append(diagnostico.getEdadSuperior());
            sql.append("'',''");
            sql.append(diagnostico.getSexo());
            sql.append("'',");
            sql.append(diagnostico.getAltoCosto() ? "true" : "false");
            sql.append(",");
            sql.append(diagnostico.getSaludOral() ? "true" : "false");
            sql.append(",");
            sql.append(diagnostico.getOncologico() ? "true" : "false");
            sql.append(")' ");
            sql.append(") AS D ");

            pstmt = conn.prepareStatement(sql.toString());
            rs = pstmt.executeQuery();

            if (rs.next()) {
                mensaje = rs.getString(COLUMNA_RESULTADO);
            }

        } catch (Exception ex) {
            Logger.getLogger(DiagnosticoServicio.class.getName()).log(Level.SEVERE, null, ex);
            return ""
                    + "";
        }

        return mensaje;
    }

}
