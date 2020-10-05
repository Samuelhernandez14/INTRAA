/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio;

import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.Reporte;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.ReporteCuentasMedicasRemoto;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean.ReporteCuentasMedicasBean;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

/**
 *
 * @author Jaime Andres Olarte
 */
public class ReporteCuentasMedicasServicioImpl extends AccionesBO implements ReporteCuentasMedicasServicioIface {

    public static final int TIPO_CONCILIACION_INDIVIDUAL = 1;
    public static final int TIPO_CONCILIACION_MASIVA = 2;
    public static final int TIPO_RESPUESTA_GLOSA = 3;
    
    private ReporteCuentasMedicasRemoto getReporteCuentasMedicasRemoto() throws Exception {
        return (ReporteCuentasMedicasRemoto) RemotoEJB.getEJBRemoto(("ReporteCuentasMedicasServicio"), ReporteCuentasMedicasRemoto.class.getName());
    }

    @Override
    public void Accion(ReporteCuentasMedicasBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_VER:
                    procesarTipoInforme(bean);
                    break;
            }
        }
    }


    @Override
    public void cargaIncial(ReporteCuentasMedicasBean bean) {
        try {
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void procesarTipoInforme(ReporteCuentasMedicasBean bean) {
        try {
            String mensajeProceso = "Informe generado exitosamente.";
            Reporte reporte = null;
            SimpleDateFormat sdf = new SimpleDateFormat("YYYYMMddHHmmss");
            String postname = sdf.format(new Date());
            switch (bean.getObjeto().getTipoReporte()) {
                case Reporte.REPORTE_MOTIVOS:
                    reporte = getReporteCuentasMedicasRemoto().generarReporteMotivos(bean.getParamConsulta());
                    reporte.setNombreReporte("reporteMotivos_"+postname+".txt");
                    break;
                case Reporte.REPORTE_RESPUESTA_DETALLES:
                    reporte = getReporteCuentasMedicasRemoto().generarReporteRespuestaDetalles(bean.getParamConsulta());
                    reporte.setNombreReporte("reporteRespuestaDetalles_"+postname+".txt");
                    break;
                case Reporte.REPORTE_DETALLES_SIN_RESPUESTA:
                    reporte = getReporteCuentasMedicasRemoto().generarReporteDetallesSinRespuestas(bean.getParamConsulta());
                    reporte.setNombreReporte("reporteDetallesSinRespuesta_"+postname+".txt");
                    break;
                     case Reporte.REPORTE_RESPUESTAS_POR_DETALLE:
                    reporte = getReporteCuentasMedicasRemoto().generarReporteRespuestasPorDetalle(bean.getParamConsulta());
                    reporte.setNombreReporte("reporteRespuetaPorDetalle_"+postname+".txt");
                    break;
                default:
                    break;
            }

            if (reporte != null) {
                if (reporte.getContenidoEnBytes() != null && reporte.getContenidoEnBytes().length > 0) {
                    generarInforme(bean, reporte);
                    mensajeProceso = "Se ha generado con exito el informe. "+reporte.getNombreReporte();
                } else {
                    mensajeProceso = "No se encontrarón registros con los filtros de búsqueda indicados.";
                }
            } else {
                mensajeProceso = "El tipo de informe no esta implementado en el sistema.";
            }
            bean.setParamConsulta(new ParamConsulta());
            bean.addMensaje(mensajeProceso);
        } catch (Exception e) {
            if(e.getCause() != null && e.getCause().getMessage().equals("Java heap space")){
              bean.addError("Ha ocurrido un error por la cantidad de información a procesar,"
                      + " por favor intente segmentación de búsqueda más especifica.");  
            }else{
              bean.addError(e.getMessage());
            }        
        }
    }

    private void generarInforme(ReporteCuentasMedicasBean bean, Reporte reporte) {
        try {
            byte[] exportContent = reporte.getContenidoEnBytes();
            FacesContext fc = FacesContext.getCurrentInstance();
            ExternalContext ec = fc.getExternalContext();
            ec.responseReset();
            ec.setResponseContentLength(exportContent.length);
            String attachmentName = "attachment; filename=\"" + reporte.getNombreReporte() + "\"";
            ec.setResponseHeader("Content-Disposition", attachmentName);
            int i = reporte.getNombreReporte().lastIndexOf(".");
            String ext = reporte.getNombreReporte().substring(i, reporte.getNombreReporte().length());
            if (ext.equalsIgnoreCase(".doc")) {
                ec.setResponseContentType("application/doc");
            } else if (ext.equalsIgnoreCase(".docx")) {
                ec.setResponseContentType("application/docx");
            } else if (ext.equalsIgnoreCase(".xls")) {
                ec.setResponseContentType("application/xls");
            } else if (ext.equalsIgnoreCase(".xlsx")) {
                ec.setResponseContentType("application/xlsx");
            }else if (ext.equalsIgnoreCase(".txt")) {
                ec.setResponseContentType("application/txt");
            }
            
            try (OutputStream output = ec.getResponseOutputStream()) {
                output.write(exportContent);
            }
            fc.responseComplete();
        } catch (IOException e) {
            bean.addError("No es posible descargar este archivo, por favor contacte con el administrador : " + e.getMessage());
        }

    }

    
 
}
