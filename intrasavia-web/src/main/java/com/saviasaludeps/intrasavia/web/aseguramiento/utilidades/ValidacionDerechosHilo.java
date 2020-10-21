/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.utilidades;

import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegValidacionDerecho;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegRegistroNovedad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.NovedadAseguramiento;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.VAsegCartillaDerechoDeber;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.VAsegDigitacionesNovedad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.VAsegMaestrosSubsidiado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.VAsegNovedad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.VAsegNovedadSubsidiado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.VAsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.VAsegTraslado;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.NovedadAfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.NovedadAseguramientoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.ReporteRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author jyperez
 */
public class ValidacionDerechosHilo extends Thread {
    
    public static final int REPORTE_AFILIADOS_NUEVOS_MS = 1;
    public static final int REPORTE_NOVEDADES_AFILIADO_NS = 2;
    public static final int REPORTE_SOLICITUD_TRASLADO_AFILIADOS_S1 = 3;
    public static final int REPORTE_PORTABILIDAD = 4;
    public static final int REPORTE_DIGITACION_USUARIOS = 5;
    public static final int REPORTE_ENCUESTAS_AFILIADOS = 6;
    public static final int REPORTE_NOVEDADES_ASEGURAMIENTO = 7;
    
    public final static int ESTADO_EN_PROCESO = 1;
    public final static int ESTADO_PROCESADO = 2;
    public final static int ESTADO_RECHAZADO = 3;
    
    public final static String ESTADO_NOVEDAD_PENDIENTE = "PENDIENT";// estos datos no son válidos. No se ha entregado y no se configuró maestro
    public final static String ESTADO_NOVEDAD_REPORTADO = "GENERADO"; // estos datos no son válidos. No se ha entregado y no se configuró maestro . DATO propuesto por nosotros
    public final static String CODIGO_NOVEDAD_NUEVO_AFILIADO = "IS-01";
    
    private AsegValidacionDerecho validacionDerecho;
    // normativos
    List<VAsegMaestrosSubsidiado> listaAfiliadosNuevosMS;
    List<VAsegNovedadSubsidiado> listaNovedadesAfiliadoNS;
    List<VAsegTraslado> listaTrasladosAfiliadosS1;
    //no normativos
    List<VAsegPortabilidad> listaPortabilidad;
    List<VAsegDigitacionesNovedad> listaDigitacionUsuarios;
    List<VAsegCartillaDerechoDeber> listaEncuestaAfiliados;
    List<VAsegNovedad> listaNovedadesAseguramiento;
    public ValidacionDerechosHilo(AsegValidacionDerecho validacionDerecho) {
        this.validacionDerecho = validacionDerecho;
    }
    
    private ReporteRemoto getReporteRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("ReporteServicio", ReporteRemoto.class.getName());
        return (ReporteRemoto) object;
    }
    
    private NovedadAfiliadoRemoto getNovedadAfiliadoRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("NovedadAfiliadoServicio", NovedadAfiliadoRemoto.class.getName());
        return (NovedadAfiliadoRemoto) object;
    }
    
    private NovedadAseguramientoRemoto getNovedadAseguramientoRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("NovedadAseguramientoServicio", NovedadAseguramientoRemoto.class.getName());
        return (NovedadAseguramientoRemoto) object;
    }
    
    @Override
    public void run() {
        generarReporteAfiliadosNuevosMS();
    }

    private void generarReporteAfiliadosNuevosMS() {
        int registros;
        AsegRegistroNovedad novedad = new AsegRegistroNovedad();
        /*try {
            novedad.setAsegValidacionDerechosIdMarcacion(validacionDerecho.getId());
            novedad.setFechaMarcacion(validacionDerecho.getFechaHoraCrea());
            //novedad.setMaeEstadoNovedad(ESTADO_NOVEDAD_REPORTADO);
            // ponemos los campos de auditoria, tomados del objeto de Reporte
            novedad.setUsuarioModifica(validacionDerecho.getUsuarioCrea());
            novedad.setTerminalModifica(validacionDerecho.getTerminalCrea());
            novedad.setFechaHoraModifica(validacionDerecho.getFechaHoraCrea());
            //1. actualizamos todos los registros y los marcamos con el identificador del Reporte
            getNovedadAfiliadoRemoto().actualizarNovedadesReporteAfiliadosNuevosMS(novedad, validacionDerecho.getFechaDesde(), validacionDerecho.getFechaHasta());
            validacionDerecho.setEstado(ESTADO_PROCESADO);
            validacionDerecho.setObservacion("");
        } catch (Exception ex) {
            validacionDerecho.setObservacion("Ocurrió un error actualizando las novedades del Reporte. Mensaje : " + ex.getMessage());
            validacionDerecho.setEstado(ESTADO_RECHAZADO);
        }
        //2. Realizamos la consulta de la vista del validacionDerecho, siempre y cuando no haya fallado la actualización
        if (validacionDerecho.getObservacion().trim().equals("")) {
            try {
                listaAfiliadosNuevosMS = getReporteRemoto().consultarReporteAfiliadosNuevosMS(validacionDerecho.getId());
            } catch (Exception ex) {
                validacionDerecho.setObservacion("Ocurrió un error consultando la vista del Reporte. Mensaje : " + ex.getMessage());
                validacionDerecho.setEstado(ESTADO_RECHAZADO);
            }
        }
        //3. validamos que el validacionDerecho haya obtenido registros
        if (listaAfiliadosNuevosMS != null && listaAfiliadosNuevosMS.size() > 0) {
            //3.1 procedemos a realizar el proceso de generación del validacionDerecho
                registros = generarArchivoReporte(REPORTE_AFILIADOS_NUEVOS_MS);
            try {
                //2.3 procedemos a la acualización del registro del Reporte (AsegValidacionDerecho)
                validacionDerecho.setRegistros(registros);
                // Controlamos el estado de Registros, si es cero, se rechaza el Reporte
                if (registros == 0) {
                    validacionDerecho.setEstado(ESTADO_RECHAZADO);
                    validacionDerecho.setObservacion("No existen registros en el rango de fechas del validacionDerecho.");
                    //procedemos a desmarcar las novedades que fueron marcadas por el validacionDerecho
                    getNovedadAfiliadoRemoto().actualizarNovedadesPorIdReporte(validacionDerecho.getId());
                } else {
                    validacionDerecho.setEstado(ESTADO_PROCESADO);
                }
                validacionDerecho.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(validacionDerecho);
            } catch (Exception ex) {
                Logger.getLogger(ValidacionDerechosHilo.class.getName()).log(Level.SEVERE, "[generarReporteAfiliadosNuevosMS] Error acualizando AsegValidacionDerecho con Id " + validacionDerecho.getId(), ex);
            }
        }else {
            // si no hay registros en el validacionDerecho, procedemos a hacer la actualización del registro en 0
            // creamos un archivo vacio, por el momento
            try {
                //3.1 ERR procedemos a desmarcar las novedades que fueron marcadas por el validacionDerecho
                getNovedadAfiliadoRemoto().actualizarNovedadesPorIdReporte(validacionDerecho.getId());
                //3.2 ERR procedemos a la acualización del registro del Reporte (AsegValidacionDerecho) como Rechazado con 0 registros
                validacionDerecho.setRegistros(0);
                if (listaAfiliadosNuevosMS != null) {
                    validacionDerecho.setObservacion("No existen registros en el rango de fechas del validacionDerecho.");
                }
                validacionDerecho.setEstado(ESTADO_RECHAZADO);
                validacionDerecho.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(validacionDerecho);
            } catch (Exception ex) {
                Logger.getLogger(ValidacionDerechosHilo.class.getName()).log(Level.SEVERE, "[generarReporteAfiliadosNuevosMS] Error acualizando AsegValidacionDerecho con Id " + validacionDerecho.getId(), ex);
            }
        }
        */
    }
    
    private int generarArchivoReporte(int tipoReporte) {
        int cant = 0;
        File archivo;
        BufferedWriter bw= null;
        String encabezado;
        try {
            archivo = new File(validacionDerecho.getRuta(), validacionDerecho.getArchivo());
            // validamos que el archivo exista
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
            bw = new BufferedWriter (new FileWriter(archivo));
            //validamos el tipo de validacionDerecho, con el objetivo de obtener los registros de la lista
            switch (tipoReporte) {
                case REPORTE_AFILIADOS_NUEVOS_MS:
                    // empezamos a escribir cada linea de la vista del validacionDerecho que haya actualizado la novedad
                    // 2020-08-14 jyperez INC270 adicionarle los encabezados a los informes.
                    // 2020-08-24 jyperez INC 280 cambios Reportes - cambiamos el encabezado a función estatica para mantenimiento desde el objeto de negocio
                    bw.write(VAsegMaestrosSubsidiado.getEncabezado());
                    for (VAsegMaestrosSubsidiado reg: listaAfiliadosNuevosMS) {
                            bw.write(reg.toString());
                            cant++;
                    }
                break;
                case REPORTE_NOVEDADES_AFILIADO_NS:
                    // 2020-08-14 jyperez INC270 adicionarle los encabezados a los informes.
                    // 2020-08-24 jyperez INC 280 cambios Reportes - cambiamos el encabezado a función estatica para mantenimiento desde el objeto de negocio
                    bw.write(VAsegNovedadSubsidiado.getEncabezado());
                    // empezamos a escribir cada linea de la vista del validacionDerecho que haya actualizado la novedad
                    for (VAsegNovedadSubsidiado reg: listaNovedadesAfiliadoNS) {
                            bw.write(reg.toString());
                            cant++;
                    }
                break;
                case REPORTE_SOLICITUD_TRASLADO_AFILIADOS_S1:
                    // 2020-08-14 jyperez INC270 adicionarle los encabezados a los informes.
                    // 2020-08-24 jyperez INC 280 cambios Reportes - cambiamos el encabezado a función estatica para mantenimiento desde el objeto de negocio
                    bw.write(VAsegTraslado.getEncabezado());
                    // empezamos a escribir cada linea de la vista del validacionDerecho que haya actualizado la novedad
                    for (VAsegTraslado reg: listaTrasladosAfiliadosS1) {
                            bw.write(reg.toString());
                            cant++;
                    }
                break;
                case REPORTE_PORTABILIDAD:
                    // 2020-08-14 jyperez INC270 adicionarle los encabezados a los informes.
                    // 2020-08-24 jyperez INC 280 cambios Reportes - cambiamos el encabezado a función estatica para mantenimiento desde el objeto de negocio
                    bw.write(VAsegPortabilidad.getEncabezado());
                    for (VAsegPortabilidad reg: listaPortabilidad) {
                        bw.write(reg.toString());
                        cant++;
                    }
                break;
                case REPORTE_DIGITACION_USUARIOS:
                    // 2020-08-14 jyperez INC270 adicionarle los encabezados a los informes.
                    // 2020-08-24 jyperez INC 280 cambios Reportes - cambiamos el encabezado a función estatica para mantenimiento desde el objeto de negocio
                    bw.write(VAsegDigitacionesNovedad.getEncabezado());
                    for (VAsegDigitacionesNovedad reg: listaDigitacionUsuarios) {
                        bw.write(reg.toString());
                        cant++;
                    }
                break;
                case REPORTE_ENCUESTAS_AFILIADOS:
                    // 2020-08-14 jyperez INC270 adicionarle los encabezados a los informes.
                    // 2020-08-24 jyperez INC 280 cambios Reportes - cambiamos el encabezado a función estatica para mantenimiento desde el objeto de negocio
                    bw.write(VAsegCartillaDerechoDeber.getEncabezado());
                    for (VAsegCartillaDerechoDeber reg: listaEncuestaAfiliados) {
                        bw.write(reg.toString());
                        cant++;
                    }
                break;
                case REPORTE_NOVEDADES_ASEGURAMIENTO:
                    // 2020-08-14 jyperez INC270 adicionarle los encabezados a los informes.
                    // 2020-08-24 jyperez INC 280 cambios Reportes - cambiamos el encabezado a función estatica para mantenimiento desde el objeto de negocio
                    bw.write(VAsegNovedad.getEncabezado());
                    // empezamos a escribir cada linea de la vista del validacionDerecho que haya actualizado la novedad
                    for (VAsegNovedad reg: listaNovedadesAseguramiento) {
                        bw.write(reg.toString());
                        cant++;
                    }
                break;
            }
            bw.close();
        } catch (IOException ex) {
           // no se pdo crear el archivo
           //validacionDerecho.setObservacion("[generarArchivoReporte - " + getTipoReporte(tipoReporte) +"] Error creando el archivo " + validacionDerecho.getRuta() + validacionDerecho.getArchivo() + ". Mensaje : " + ex.getMessage());
           if ( bw != null ) {
               try {
                   bw.close();
               } catch (IOException ex1) {
                   
               }
           }
        } catch (Exception e) {
            //validacionDerecho.setObservacion("[generarArchivoReporte - " + getTipoReporte(tipoReporte) +"] Error creando el archivo " + validacionDerecho.getRuta() + validacionDerecho.getArchivo() + ". Mensaje : " + e.getMessage());
            if ( bw != null ) {
               try {
                   bw.close();
               } catch (IOException ex1) {
                   
               }
           }
        }
        return cant;
    }
}
