/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;


import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.Reporte;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.ReporteCuentasMedicasRemoto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.sql.DataSource;


/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(ReporteCuentasMedicasRemoto.class)
@Local(ReporteCuentasMedicasLocal.class)
public class ReporteCuentasMedicasServicio extends GenericoServicio implements ReporteCuentasMedicasLocal, ReporteCuentasMedicasRemoto {
    
    public final static String SEPARADOR = "|";
    public SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    public final static String ENCABEZADO_MOTIVOS= "Nit|IPS|Numero Facturado \n";
    public final static String ENCABEZADO_EPS= "Nit|IPS|Numero Facturado \n";
    
    @Override
    public Reporte generarReporteMotivos(ParamConsulta paramConsulta) throws Exception {
        Reporte reporte = new Reporte();
        Connection dbConnection = null;
        try {
             
            String strQuery = "SELECT * FROM intra_savia.cm_facturas cmf where 1 = 1";      
            dbConnection = this.getConnection();
            
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                String fechaInicial = sdf.format(paramConsulta.getParametroConsulta1());
                String fechaFinal = sdf.format(paramConsulta.getParametroConsulta2());
                strQuery += " AND (cmf.fecha_radicacion >= '" + fechaInicial + "') AND ( cmf.fecha_radicacion < '" + fechaFinal + "') ";
            }
            
            PreparedStatement preparedStatement = dbConnection.prepareStatement(strQuery);
            ResultSet resultSet = preparedStatement.executeQuery();
            StringBuilder builderCadena = new StringBuilder();
            
            while (resultSet.next()) {
                builderCadena.append(resultSet.getString("nit"));
                builderCadena.append(SEPARADOR);
                builderCadena.append(resultSet.getString("ips"));
                builderCadena.append(SEPARADOR);
                builderCadena.append(resultSet.getString("numero_facturado"));
                builderCadena.append(SEPARADOR);
                builderCadena.append(resultSet.getString("numero_radicado"));
                builderCadena.append(SEPARADOR);
                builderCadena.append(resultSet.getString("fecha_radicacion"));
                builderCadena.append("\n");
            }
                
            if(builderCadena.length()> 0){
              StringBuilder builderFinal = new StringBuilder(); 
              builderFinal.append(ENCABEZADO_EPS);
              builderFinal.append(builderCadena);
              reporte.setContenidoEnBytes(builderFinal.toString().getBytes());
            }
        } catch (NoResultException e) {
            reporte = new Reporte();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            if (dbConnection != null) {
                dbConnection.close();
            }
        }
        return reporte;
    }
    
    @Override
    public Reporte generarReporteEPS(ParamConsulta paramConsulta) throws Exception {
        Reporte reporte = new Reporte();
        Connection dbConnection = null;
        try {
            String strQuery = "SELECT * FROM intra_savia.cm_facturas cmf where 1 = 1";      
            dbConnection = this.getConnection();
            
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {
                String fechaInicial = sdf.format(paramConsulta.getParametroConsulta1());
                String fechaFinal = sdf.format(paramConsulta.getParametroConsulta2());
                strQuery += " AND (cmf.fecha_radicacion >= '" + fechaInicial + "') AND ( cmf.fecha_radicacion < '" + fechaFinal + "') ";
            }
            
            PreparedStatement preparedStatement = dbConnection.prepareStatement(strQuery);
            ResultSet resultSet = preparedStatement.executeQuery();
            StringBuilder builderCadena = new StringBuilder();
            
            while (resultSet.next()) {
                builderCadena.append(resultSet.getString("nit"));
                builderCadena.append(SEPARADOR);
                builderCadena.append(resultSet.getString("ips"));
                builderCadena.append(SEPARADOR);
                builderCadena.append(resultSet.getString("numero_facturado"));
                builderCadena.append(SEPARADOR);
                builderCadena.append(resultSet.getString("numero_radicado"));
                builderCadena.append(SEPARADOR);
                builderCadena.append(resultSet.getString("fecha_radicacion"));
                builderCadena.append("\n");
            }
                
            if(builderCadena.length()> 0){
              StringBuilder builderFinal = new StringBuilder(); 
              builderFinal.append(ENCABEZADO_EPS);
              builderFinal.append(builderCadena);
              reporte.setContenidoEnBytes(builderFinal.toString().getBytes());
            }
        } catch (NoResultException e) {
            reporte = new Reporte();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            if (dbConnection != null) {
                dbConnection.close();
            }
        }
        return reporte;
    }

    public Connection getConnection() throws java.lang.Exception{
        Connection dbConnection = null;
        try {            
            
            DataSource data = (DataSource) getEntityManager().getEntityManagerFactory().getProperties().get( "hibernate.connection.datasource" );
            if(data == null){
               throw new Exception("No se pudo obtener el datasource ");
            }
            dbConnection = (Connection) data.getConnection();
            if(dbConnection == null){
               throw new Exception("No se pudo obtener la conexion con DB");
            }   
        } catch (SQLException e) {
             Exception("Error obtener conexion sql de GenericoServicio : ", e);
        }catch (Exception e) {
             Exception("Error general al obtener la conexion : ", e);
        }
          
      return dbConnection;
   }
   
     
}
