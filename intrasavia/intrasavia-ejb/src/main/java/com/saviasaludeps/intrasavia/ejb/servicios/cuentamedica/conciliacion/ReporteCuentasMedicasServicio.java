/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.cuentamedica.conciliacion;


import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.Reporte;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.ejb.utilidades.Util;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.ReporteCuentasMedicasRemoto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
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
    public final static String ENCABEZADO_MOTIVOS= "Nit      | IPS | Numero Facturado | Numero Radicado  |"
            + " Fecha Prestacion Factura | Valor Factura  | Consecutivo Detalle | Valor Pendiente Actual Servicio | Motivo Glosa | Codigo Servicio | Nombre Servicio |"
            + " Observacion Servicio | Numero Documento Usuario | Nombre Usuario | Valor Pendiente Actual Factura |"
            + " Fecha Radicacion \n";
    
    public final static String ENCABEZADO_RESPUESTA_DETALLES= "Nit     | IPS | Numero Facturado | Numero Radicado |"
            + " Numero Respuesta Glosa  | Consecutivo Detalle |"
            + " Valor Factura | Tipo Documento | Numero Documento | Afiliado | Valor Facturado Servicio | Valor Pendiente Actual Servicio | "
            + " Observacion Servicio | Valor Pendiente Actual Factura |"
            + " Tipo Respuesta | Codigo Servicio | Nombre Servicio |"
            + " Valor Aceptado EPS Servicio | Valor Aceptado IPS Servicio | "
            + " Observacion Glosa Respuesta Servicio | Respuesta Detalle Servicio \n";
    
    public final static String SEPARADOS_PUNTO = ".";
    public final static String SEPARADOS_COMA  = ",";
    
    @Override
    public Reporte generarReporteMotivos(ParamConsulta paramConsulta) throws Exception {
        Reporte reporte = new Reporte();
        Connection dbConnection = null;
        StringBuilder builderCadena = new StringBuilder();
        PreparedStatement preparedStatement;
        ResultSet resultSet;
        try {
             
            String strQuery = "SELECT cmf.nit, cmf.ips, cmf.numero_facturado, "
                    + " cmf.numero_radicado,cmf.fecha_prestacion , cmf.valor_factura, cmd.consecutivo_item, "
                    + " cmf.valor_pendiente_actual as valor_pendiente_factura, "
                    + " cmd.codigo_servicio, cmd.nombre_servicio, "
                    + " cmd.valor_pendiente_actual as valor_pendiente_servicio, cmd.motivo_glosa, "
                    + " cmd.observacion as observacion_servicio ,cmd.documento, "
                    + " cmd.nombre_completo_afiliado, cmf.fecha_radicacion FROM intra_savia.cm_facturas cmf "
                    + " INNER JOIN intra_savia.cm_detalles cmd ON cmd.cm_facturas_id = cmf.id "
                    + " where 1 = 1 ";
            
            
            dbConnection = this.getConnection();
            
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {

                String fechaInicial = sdf.format(paramConsulta.getParametroConsulta1());
                String fechaFinal = sdf.format(paramConsulta.getParametroConsulta2());
                strQuery += " AND (cmf.fecha_radicacion >= '" + fechaInicial + "') AND ( cmf.fecha_radicacion < '" + fechaFinal + "') ";

                if (paramConsulta.getParametroConsulta3() != null) {
                    strQuery += " AND cmf.nit like '%" + paramConsulta.getParametroConsulta3() + "%'";
                }

                if (paramConsulta.getParametroConsulta4() != null) {
                    strQuery += " AND cmf.ips like '%" + paramConsulta.getParametroConsulta4() + "%' ";
                }

                strQuery += " order by cmf.numero_radicado asc ";

                preparedStatement = dbConnection.prepareStatement(strQuery);
                resultSet = preparedStatement.executeQuery();

                while (resultSet.next()) {
                    builderCadena.append(Util.filtroSupresionSaltoLinea(resultSet.getString("nit")));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(Util.filtroSupresionSaltoLinea(resultSet.getString("ips")));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(resultSet.getString("numero_facturado"));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(resultSet.getString("numero_radicado"));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(resultSet.getString("fecha_prestacion"));
                    builderCadena.append(SEPARADOR);
                    String valorFactura = resultSet.getString("valor_factura") == null ?
                                          "" : resultSet.getString("valor_factura") ;
                    valorFactura = valorFactura.replace(SEPARADOS_PUNTO, SEPARADOS_COMA);
                    builderCadena.append(valorFactura);                  
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(resultSet.getString("consecutivo_item"));     
                    builderCadena.append(SEPARADOR);
                    String valorPendienteServicio = resultSet.getString("valor_pendiente_servicio") == null ?
                                                    "" : resultSet.getString("valor_pendiente_servicio");
                    valorPendienteServicio = valorPendienteServicio.replace(SEPARADOS_PUNTO, SEPARADOS_COMA);
                    builderCadena.append(valorPendienteServicio);
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(Util.filtroSupresionSaltoLinea(resultSet.getString("motivo_glosa")));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(resultSet.getString("codigo_servicio"));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(Util.filtroSupresionSaltoLinea(resultSet.getString("nombre_servicio")));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(Util.filtroSupresionSaltoLinea(resultSet.getString("observacion_servicio")));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(resultSet.getString("documento"));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(Util.filtroSupresionSaltoLinea(resultSet.getString("nombre_completo_afiliado")));
                    builderCadena.append(SEPARADOR);
                    String valorPendienteFactura = resultSet.getString("valor_pendiente_factura") == null ? 
                                                   "" : resultSet.getString("valor_pendiente_factura");
                    valorPendienteFactura = valorPendienteFactura.replace(SEPARADOS_PUNTO, SEPARADOS_COMA);
                    builderCadena.append(valorPendienteFactura);
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(resultSet.getString("fecha_radicacion"));
                    builderCadena.append("\n");
                }
            }
          
            if(builderCadena.length()> 0){
              StringBuilder builderFinal = new StringBuilder(); 
              builderFinal.append(ENCABEZADO_MOTIVOS);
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
    public Reporte generarReporteRespuestaDetalles(ParamConsulta paramConsulta) throws Exception {
        Reporte reporte = new Reporte();
        Connection dbConnection = null;
        PreparedStatement preparedStatement;
        ResultSet resultSet;
        StringBuilder builderCadena = new StringBuilder();
        try {
            String strQuery = "SELECT cmf.nit, cmf.ips, cmf.numero_facturado, cmf.numero_radicado, "
                    + " cmf.valor_factura, cmd.tipo_documento, cmd.documento, cmd.nombre_completo_afiliado,"
                    + " cmd.valor_facturado as valor_facturado_servicio, cmd.observacion as observacion_servicio, "
                    + " cmf.valor_pendiente_actual as valor_pendiente_factura, "
                    + " cmr.tipo_respuesta, cmd.consecutivo_item, cmr.id as id_respuesta_glosa, "
                    + " cmd.codigo_servicio , cmd.nombre_servicio, "
                    + " cmrd.valor_pagado_eps as valor_aceptado_eps_servicio, "
                    + " cmrd.valor_aceptado_ips as valor_aceptado_ips_servicio, "
                    + " cmd.valor_pendiente_actual as valor_pendiente_actual_servicio, "
                    + " cmrd.observacion as observacion_respuesta_servicio "
                    + " FROM intra_savia.cm_facturas cmf  INNER JOIN intra_savia.cm_glosa_respuestas cmr ON "
                    + " cmr.cm_facturas_id = cmf.id INNER JOIN intra_savia.cm_glosa_respuesta_detalles cmrd ON "
                    + " cmrd.cm_glosa_respuestas_id = cmr.id "
                    + " INNER JOIN intra_savia.cm_detalles cmd ON cmd.id = cmrd.cm_detalles_id "
                    + " where 1 = 1 ";           
            dbConnection = this.getConnection();
            
            if (paramConsulta.getParametroConsulta1() != null
                    && paramConsulta.getParametroConsulta2() != null) {

                String fechaInicial = sdf.format(paramConsulta.getParametroConsulta1());
                String fechaFinal = sdf.format(paramConsulta.getParametroConsulta2());
                strQuery += " AND (cmf.fecha_radicacion >= '" + fechaInicial + "') AND ( cmf.fecha_radicacion < '" + fechaFinal + "') ";

                if(paramConsulta.getParametroConsulta3() != null){
                    strQuery += " AND cmf.nit like '%" + paramConsulta.getParametroConsulta3() +"%' ";
                }
                
                if(paramConsulta.getParametroConsulta4() != null){
                    strQuery += " AND cmf.ips like '%"+ paramConsulta.getParametroConsulta4() +"%' ";
                }
                
                 strQuery += " order by cmf.numero_radicado asc";
                
                preparedStatement = dbConnection.prepareStatement(strQuery);
                resultSet = preparedStatement.executeQuery();
                
                HashMap<String,String> estados = new HashMap<>();
                CmGlosaRespuesta objRest = new CmGlosaRespuesta();
                objRest.setTipoRespuesta(CmGlosaRespuesta.TIPO_RESPUESTA_RESPUESTA);
                CmGlosaRespuesta objCon = new CmGlosaRespuesta();
                objCon.setTipoRespuesta(CmGlosaRespuesta.TIPO_RESPUESTA_CONCILIACION);
                CmGlosaRespuesta objRat = new CmGlosaRespuesta();
                objRat.setTipoRespuesta(CmGlosaRespuesta.TIPO_RESPUESTA_RATIFICACION);
                estados.put(String.valueOf(objRest.getTipoRespuesta()) ,objRest.getTipoRespuestaStr());
                estados.put(String.valueOf(objCon.getTipoRespuesta())  ,objCon.getTipoRespuestaStr());
                estados.put(String.valueOf(objRat.getTipoRespuesta())  ,objRat.getTipoRespuestaStr());
                
                while (resultSet.next()) {
                    builderCadena.append(Util.filtroSupresionSaltoLinea(resultSet.getString("nit")));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(Util.filtroSupresionSaltoLinea(resultSet.getString("ips")));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(resultSet.getString("numero_facturado"));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(resultSet.getString("numero_radicado"));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(resultSet.getString("id_respuesta_glosa"));  
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(resultSet.getString("consecutivo_item"));     
                    builderCadena.append(SEPARADOR);
                    String valorFactura = resultSet.getString("valor_factura") == null ?
                                          "" : resultSet.getString("valor_factura") ;
                    valorFactura = valorFactura.replace(SEPARADOS_PUNTO, SEPARADOS_COMA);
                    builderCadena.append(valorFactura);     
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(resultSet.getString("tipo_documento"));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(resultSet.getString("documento"));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(Util.filtroSupresionSaltoLinea(resultSet.getString("nombre_completo_afiliado")));
                    builderCadena.append(SEPARADOR);
                    String valorFacturadoServicio = resultSet.getString("valor_facturado_servicio") == null ?
                                          "" : resultSet.getString("valor_facturado_servicio") ;
                    valorFacturadoServicio = valorFacturadoServicio.replace(SEPARADOS_PUNTO, SEPARADOS_COMA);
                    builderCadena.append(valorFacturadoServicio);
                    builderCadena.append(SEPARADOR);
                    String valorPendienteActualServicio = resultSet.getString("valor_pendiente_actual_servicio") == null ? 
                                              "" : resultSet.getString("valor_pendiente_actual_servicio");
                    valorPendienteActualServicio = valorPendienteActualServicio.replace(SEPARADOS_PUNTO, SEPARADOS_COMA);
                    builderCadena.append(valorPendienteActualServicio);
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(Util.filtroSupresionSaltoLinea(resultSet.getString("observacion_servicio")));
                    builderCadena.append(SEPARADOR);
                    String valorPendienteFactura = resultSet.getString("valor_pendiente_factura") == null ? 
                                                   "" : resultSet.getString("valor_pendiente_factura");
                    valorPendienteFactura = valorPendienteFactura.replace(SEPARADOS_PUNTO, SEPARADOS_COMA);
                    builderCadena.append(valorPendienteFactura);
                    builderCadena.append(SEPARADOR);
                    String tipoRespuesta = resultSet.getString("tipo_respuesta") == null ? 
                                                   "" : resultSet.getString("tipo_respuesta");
                    tipoRespuesta = estados.get(tipoRespuesta) != null ? estados.get(tipoRespuesta): ""; 
                    builderCadena.append(tipoRespuesta);
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(Util.filtroSupresionSaltoLinea(resultSet.getString("codigo_servicio")));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(Util.filtroSupresionSaltoLinea(resultSet.getString("nombre_servicio")));
                    builderCadena.append(SEPARADOR);
                    String valorAceptadoEps = resultSet.getString("valor_aceptado_eps_servicio") == null ? 
                                              "" : resultSet.getString("valor_aceptado_eps_servicio");
                    valorAceptadoEps = valorAceptadoEps.replace(SEPARADOS_PUNTO, SEPARADOS_COMA);
                    builderCadena.append(valorAceptadoEps);
                    builderCadena.append(SEPARADOR);
                    String valorAceptadoIps = resultSet.getString("valor_aceptado_ips_servicio") == null ? 
                                              "" : resultSet.getString("valor_aceptado_ips_servicio");
                    valorAceptadoIps = valorAceptadoIps.replace(SEPARADOS_PUNTO, SEPARADOS_COMA);
                    builderCadena.append(valorAceptadoIps);
                    builderCadena.append(SEPARADOR);
                    builderCadena.append(Util.filtroSupresionSaltoLinea(resultSet.getString("observacion_respuesta_servicio")));
                    builderCadena.append(SEPARADOR);
                    builderCadena.append("Si");
                    builderCadena.append("\n");
                }
            }
                
            if(builderCadena.length()> 0){
              StringBuilder builderFinal = new StringBuilder(); 
              builderFinal.append(ENCABEZADO_RESPUESTA_DETALLES);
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
