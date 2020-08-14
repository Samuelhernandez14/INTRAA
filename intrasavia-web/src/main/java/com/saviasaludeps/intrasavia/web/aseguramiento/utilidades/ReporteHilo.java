/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.utilidades;

import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegInforme;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegRegistroNovedad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegTraslado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.NovedadAseguramiento;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.VAsegCartillaDerechoDeber;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.VAsegDigitacionesNovedad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.VAsegMaestrosSubsidiado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.VAsegNovedad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.VAsegNovedadSubsidiado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.VAsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.VAsegTraslado;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.NovedadAfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.NovedadAseguramientoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.ReporteRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.TrasladoRemoto;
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
public class ReporteHilo extends Thread {
    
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
    
    private int tipoReporte;
    private AsegInforme reporte;
    // normativos
    List<VAsegMaestrosSubsidiado> listaAfiliadosNuevosMS;
    List<VAsegNovedadSubsidiado> listaNovedadesAfiliadoNS;
    List<VAsegTraslado> listaTrasladosAfiliadosS1;
    //no normativos
    List<VAsegPortabilidad> listaPortabilidad;
    List<VAsegDigitacionesNovedad> listaDigitacionUsuarios;
    List<VAsegCartillaDerechoDeber> listaEncuestaAfiliados;
    List<VAsegNovedad> listaNovedadesAseguramiento;
    public ReporteHilo(int tipoReporte, AsegInforme reporte) {
        this.tipoReporte = tipoReporte;
        this.reporte = reporte;
    }
    
    private MaestroRemoto getMaestroRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
        return (MaestroRemoto) object;
    }
    
    private ReporteRemoto getReporteRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("ReporteServicio", ReporteRemoto.class.getName());
        return (ReporteRemoto) object;
    }
    
    private NovedadAfiliadoRemoto getNovedadAfiliadoRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("NovedadAfiliadoServicio", NovedadAfiliadoRemoto.class.getName());
        return (NovedadAfiliadoRemoto) object;
    }
    
    private AfiliadoRemoto getAfiliadoRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("AfiliadoServicio", AfiliadoRemoto.class.getName());
        return (AfiliadoRemoto) object;
    }
    
    private TrasladoRemoto getTrasladoRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("TrasladoServicio", TrasladoRemoto.class.getName());
        return (TrasladoRemoto) object;
    }
    
    private NovedadAseguramientoRemoto getNovedadAseguramientoRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("NovedadAseguramientoServicio", NovedadAseguramientoRemoto.class.getName());
        return (NovedadAseguramientoRemoto) object;
    }
    
    @Override
    public void run() {
        
        switch(tipoReporte) {
            
            case REPORTE_AFILIADOS_NUEVOS_MS:
                generarReporteAfiliadosNuevosMS();
                break;
            case REPORTE_NOVEDADES_AFILIADO_NS:
                generarReporteNovedadesAfiliadoNS();
                break;
            case REPORTE_SOLICITUD_TRASLADO_AFILIADOS_S1:
                generarReporteTrasladoAfiliadosS1();
                break;
            case REPORTE_PORTABILIDAD:
                generarReportePortabilidad();
                break;
            case REPORTE_DIGITACION_USUARIOS:
                generarReporteDigitacionUsuarios();
                break;
            case REPORTE_ENCUESTAS_AFILIADOS:
                generarReporteEncuestasAfiliados();
                break;
            case REPORTE_NOVEDADES_ASEGURAMIENTO:
                generarReporteNovedadesAseguramiento();
            break;

        }
    }

    private void generarReporteAfiliadosNuevosMS() {
        int registros;
        try {
            //1. tomamos los datos del reporte, para realizar la consulta de la vista
            listaAfiliadosNuevosMS = getReporteRemoto().consultarReporteAfiliadosNuevosMS(this.reporte.getFechaDesde(),this.reporte.getFechaHasta());
        } catch (Exception ex) {
            Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, null, ex);
        }
        //2. validamos la cantidad de registros, que no sea nulo y no sean 0
        if (listaAfiliadosNuevosMS != null && listaAfiliadosNuevosMS.size() > 0) {
            //2.1 procedemos a realizar la marcación de los registros en el reporte
                actualizarEstadoNovedadesReporteMS();
                //2.2 una vez marcados los registros, procedemos a realizar el proceso de generación del reporte
                registros = generarArchivoReporte(REPORTE_AFILIADOS_NUEVOS_MS);
            try {
                //2.3 procedemos a la acualización del registro del Reporte (AsegInforme)
                reporte.setRegistros(registros);
                // Controlamos el estado de Registros, si es cero, se rechaza el Reporte
                if (registros == 0) {
                    reporte.setEstado(ESTADO_RECHAZADO);
                } else {
                    reporte.setEstado(ESTADO_PROCESADO);
                }
                reporte.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(reporte);
            } catch (Exception ex) {
                Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarReporteAfiliadosNuevosMS] Error acualizando AsegInforme con Id " + reporte.getId(), ex);                
            }
        }else {
            // si no hay registros en el reporte, procedemos a hacer la actualización del registro en 0
            // creamos un archivo vacio, por el momento
            try {
                //2.1ERR procedemos a la acualización del registro del Reporte (AsegInforme) como Rechazado con 0 registros
                reporte.setRegistros(0);
                reporte.setEstado(ESTADO_RECHAZADO);
                reporte.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(reporte);
            } catch (Exception ex) {
                Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarReporteAfiliadosNuevosMS] Error acualizando AsegInforme con Id " + reporte.getId(), ex);                
            }
        }
        
    }

    /**
     * Función que actualiza los registros de novedades asociados a cada registro del Reporte de novedades de Afiliados MS
     */
    private void actualizarEstadoNovedadesReporteMS() {
        AsegRegistroNovedad novedad = null;
        AsegAfiliado afiliado = null;
        // recorremos la lista actualizando el registro de novedad relacionado al registro en la vista
        for (VAsegMaestrosSubsidiado reg :listaAfiliadosNuevosMS){
            try {
                //consultamos el afiliado
               afiliado = getAfiliadoRemoto().consultar(reg.getContratoAfiliado());
                //consultamos el registro de novedad a actualizar
                novedad = getNovedadAfiliadoRemoto().consultar(afiliado.getId(),ESTADO_NOVEDAD_PENDIENTE,CODIGO_NOVEDAD_NUEVO_AFILIADO);
            } catch (Exception ex) {
                if (afiliado == null) {
                    Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[actualizarEstadoNovedadesReporteMS] Error Consultando afiliado con idAfiliado " + reg.getContratoAfiliado(), ex);
                } else {
                    Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[actualizarEstadoNovedadesReporteMS] Error Consultando novedad", ex);
                }
            }
            // validamos que se obtuvo una 
            if (novedad != null) {
                // actualizamos la novedad
                try {
                    novedad.setFechaMarcacion(reg.getFechaHoraCrea());
                    novedad.setMaeEstadoNovedad(ESTADO_NOVEDAD_REPORTADO);
                    // ponemos los campos de auditoria, tomados del objeto de Reporte
                    novedad.setUsuarioModifica(reporte.getUsuarioCrea());
                    novedad.setTerminalModifica(reporte.getTerminalCrea());
                    novedad.setFechaHoraModifica(reporte.getFechaHoraCrea());

                    getNovedadAfiliadoRemoto().actualizar(novedad);
                    reg.setNovedadActualizada(true);
                }catch(Exception ex) {
                    Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[actualizarEstadoNovedadesReporteMS] Error actualizando novedad con id " + novedad.getId(), ex);
                    //marcamos el registro si la novedad, por excepción no fué actualizada.
                    reg.setNovedadActualizada(false);
                }
            }else {
                reg.setNovedadActualizada(false);
            }
        }
    }

    private void generarReporteNovedadesAfiliadoNS() {
        int registros;
        try {
            //1. tomamos los datos del reporte, para realizar la consulta de la vista
            listaNovedadesAfiliadoNS = getReporteRemoto().consultarReporteNovedadesAfiliadoNS(this.reporte.getFechaDesde(),this.reporte.getFechaHasta());
        } catch (Exception ex) {
            Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, null, ex);
        }
        //2. validamos la cantidad de registros, que no sea nulo y no sean 0
        if (listaNovedadesAfiliadoNS != null && listaNovedadesAfiliadoNS.size() > 0) {
            //2.1 procedemos a realizar la marcación de los registros en el reporte
                actualizarEstadoNovedadesReporteNS();
                //2.2 una vez marcados los registros, procedemos a realizar el proceso de generación del reporte
                registros = generarArchivoReporte(REPORTE_NOVEDADES_AFILIADO_NS);
            try {
                //2.3 procedemos a la acualización del registro del Reporte (AsegInforme)
                reporte.setRegistros(registros);
                // Controlamos el estado de Registros, si es cero, se rechaza el Reporte
                if (registros == 0) {
                    reporte.setEstado(ESTADO_RECHAZADO);
                } else {
                    reporte.setEstado(ESTADO_PROCESADO);
                }
                reporte.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(reporte);
            } catch (Exception ex) {
                Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarReporteNovedadesAfiliadoNS] Error acualizando AsegInforme con Id " + reporte.getId(), ex);                
            }
        }else {
            // si no hay registros en el reporte, procedemos a hacer la actualización del registro en 0
            // creamos un archivo vacio, por el momento
            try {
                //2.1ERR procedemos a la acualización del registro del Reporte (AsegInforme) como Rechazado con 0 registros
                reporte.setRegistros(0);
                reporte.setEstado(ESTADO_RECHAZADO);
                reporte.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(reporte);
            } catch (Exception ex) {
                Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarReporteNovedadesAfiliadoNS] Error acualizando AsegInforme con Id " + reporte.getId(), ex);                
            }
        }
        
    }

    private void actualizarEstadoNovedadesReporteNS() {
        AsegRegistroNovedad novedad = null;
        AsegAfiliado afiliado = null;
        // recorremos la lista actualizando el registro de novedad relacionado al registro en la vista
        for (VAsegNovedadSubsidiado reg :listaNovedadesAfiliadoNS){
            try {
                //consultamos el afiliado
               afiliado = getAfiliadoRemoto().consultar(reg.getContratoAfiliado());
                //consultamos el registro de novedad a actualizar
                novedad = getNovedadAfiliadoRemoto().consultarPorReporteNovedad(afiliado.getId(),reg.getFechaHoraCrea(),reg.getCodigoNovedad());
            } catch (Exception ex) {
                if (afiliado == null) {
                    Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[actualizarEstadoNovedadesReporteNS] Error Consultando afiliado con idAfiliado " + reg.getContratoAfiliado(), ex);
                } else {
                    Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[actualizarEstadoNovedadesReporteNS] Error Consultando novedad", ex);
                }
            }
            // validamos que se obtuvo una 
            if (novedad != null) {
                // actualizamos la novedad
                try {
                    novedad.setFechaMarcacion(reporte.getFechaHoraCrea());
                    novedad.setMaeEstadoNovedad(ESTADO_NOVEDAD_REPORTADO);
                    // ponemos los campos de auditoria, tomados del objeto de Reporte
                    novedad.setUsuarioModifica(reporte.getUsuarioCrea());
                    novedad.setTerminalModifica(reporte.getTerminalCrea());
                    novedad.setFechaHoraModifica(reporte.getFechaHoraCrea());

                    getNovedadAfiliadoRemoto().actualizar(novedad);
                    reg.setNovedadActualizada(true);
                }catch(Exception ex) {
                    Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[actualizarEstadoNovedadesReporteNS] Error actualizando novedad con id " + novedad.getId(), ex);
                    //marcamos el registro si la novedad, por excepción no fué actualizada.
                    reg.setNovedadActualizada(false);
                }
            }else {
                reg.setNovedadActualizada(false);
            }
        }
    }

    private void generarReporteTrasladoAfiliadosS1() {
        int registros;
        try {
            //1. tomamos los datos del reporte, para realizar la consulta de la vista
            listaTrasladosAfiliadosS1 = getReporteRemoto().consultarReporteTrasladoS1(this.reporte.getFechaDesde(),this.reporte.getFechaHasta());
        } catch (Exception ex) {
            Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, null, ex);
        }
        //2. validamos la cantidad de registros, que no sea nulo y no sean 0
        if (listaTrasladosAfiliadosS1 != null && listaTrasladosAfiliadosS1.size() > 0) {
            //2.1 procedemos a realizar la marcación de los registros en el reporte
                actualizarEstadoNovedadesReporteS1();
                //2.2 una vez marcados los registros, procedemos a realizar el proceso de generación del reporte
                registros = generarArchivoReporte(REPORTE_SOLICITUD_TRASLADO_AFILIADOS_S1);
            try {
                //2.3 procedemos a la acualización del registro del Reporte (AsegInforme)
                reporte.setRegistros(registros);
                // Controlamos el estado de Registros, si es cero, se rechaza el Reporte
                if (registros == 0) {
                    reporte.setEstado(ESTADO_RECHAZADO);
                } else {
                    reporte.setEstado(ESTADO_PROCESADO);
                }
                reporte.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(reporte);
            } catch (Exception ex) {
                Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarReporteTrasladoAfiliadosS1] Error acualizando AsegInforme con Id " + reporte.getId(), ex);                
            }
        }else {
            // si no hay registros en el reporte, procedemos a hacer la actualización del registro en 0
            // creamos un archivo vacio, por el momento
            try {
                //2.1ERR procedemos a la acualización del registro del Reporte (AsegInforme) como Rechazado con 0 registros
                reporte.setRegistros(0);
                reporte.setEstado(ESTADO_RECHAZADO);
                reporte.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(reporte);
            } catch (Exception ex) {
                Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarReporteTrasladoAfiliadosS1] Error acualizando AsegInforme con Id " + reporte.getId(), ex);                
            }
        }
        
    }

    private void actualizarEstadoNovedadesReporteS1() {
        AsegRegistroNovedad novedad = null;
        AsegTraslado traslado = null;
        // recorremos la lista actualizando el registro de novedad relacionado al registro en la vista
        for (VAsegTraslado reg :listaTrasladosAfiliadosS1){
            try {
                //consultamos el traslado para obtener el id del afiliado
                traslado = getTrasladoRemoto().consultar(reg.getId());
                //consultamos el registro de novedad a actualizar  PENDIENTE VALIDACION
                novedad = getNovedadAfiliadoRemoto().consultar(traslado.getAsegAfiliado().getId(),ESTADO_NOVEDAD_PENDIENTE,CODIGO_NOVEDAD_NUEVO_AFILIADO);
            } catch (Exception ex) {
                if (traslado == null) {
                    // CAMBIAR
                    Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[actualizarEstadoNovedadesReporteS1] Error Consultando afiliado con id traslado "  + reg.getId(), ex);
                } else {
                    Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[actualizarEstadoNovedadesReporteS1] Error Consultando novedad", ex);
                }
            }
            // validamos que se obtuvo una 
            if (novedad != null) {
                // actualizamos la novedad
                try {
                    novedad.setFechaMarcacion(reporte.getFechaHoraCrea());
                    novedad.setMaeEstadoNovedad(ESTADO_NOVEDAD_REPORTADO);
                    // ponemos los campos de auditoria, tomados del objeto de Reporte
                    novedad.setUsuarioModifica(reporte.getUsuarioCrea());
                    novedad.setTerminalModifica(reporte.getTerminalCrea());
                    novedad.setFechaHoraModifica(reporte.getFechaHoraCrea());

                    getNovedadAfiliadoRemoto().actualizar(novedad);
                    reg.setNovedadActualizada(true);
                }catch(Exception ex) {
                    Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[actualizarEstadoNovedadesReporteS1] Error actualizando novedad con id " + novedad.getId(), ex);
                    //marcamos el registro si la novedad, por excepción no fué actualizada.
                    reg.setNovedadActualizada(false);
                }
            }else {
                reg.setNovedadActualizada(false);
            }
        }
    }

    private void generarReportePortabilidad() {
        int registros;
        try {
            //1. tomamos los datos del reporte, para realizar la consulta de la vista
            listaPortabilidad = getReporteRemoto().consultarReportePortabilidad(this.reporte.getFechaDesde(),this.reporte.getFechaHasta());
        } catch (Exception ex) {
            Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, null, ex);
        }
        //2. validamos la cantidad de registros, que no sea nulo y no sean 0
        if (listaPortabilidad != null && listaPortabilidad.size() > 0) {
                //2.1 procedemos a realizar el proceso de generación del reporte
                registros = generarArchivoReporte(REPORTE_PORTABILIDAD);
            try {
                //2.2 procedemos a la acualización del registro del Reporte (AsegInforme)
                reporte.setRegistros(registros);
                // Controlamos el estado de Registros, si es cero, se rechaza el Reporte
                if (registros == 0) {
                    reporte.setEstado(ESTADO_RECHAZADO);
                } else {
                    reporte.setEstado(ESTADO_PROCESADO);
                }
                reporte.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(reporte);
            } catch (Exception ex) {
                Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarReportePortabilidad] Error acualizando AsegInforme con Id " + reporte.getId(), ex);                
            }
        }else {
            // si no hay registros en el reporte, procedemos a hacer la actualización del registro en 0
            // creamos un archivo vacio, por el momento
            try {
                //2.1ERR procedemos a la acualización del registro del Reporte (AsegInforme) como Rechazado con 0 registros
                reporte.setRegistros(0);
                reporte.setEstado(ESTADO_RECHAZADO);
                reporte.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(reporte);
            } catch (Exception ex) {
                Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarReportePortabilidad] Error acualizando AsegInforme con Id " + reporte.getId(), ex);                
            }
        }
    }

    private void generarReporteDigitacionUsuarios() {
        int registros;
        try {
            //1. tomamos los datos del reporte, para realizar la consulta de la vista
            listaDigitacionUsuarios = getReporteRemoto().consultarReporteDigitacionUsuarios(this.reporte.getFechaDesde(),this.reporte.getFechaHasta());
        } catch (Exception ex) {
            Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, null, ex);
        }
        //2. validamos la cantidad de registros, que no sea nulo y no sean 0
        if (listaDigitacionUsuarios != null && listaDigitacionUsuarios.size() > 0) {
                //2.1 procedemos a realizar el proceso de generación del reporte
                registros = generarArchivoReporte(REPORTE_DIGITACION_USUARIOS);
            try {
                //2.2 procedemos a la acualización del registro del Reporte (AsegInforme)
                reporte.setRegistros(registros);
                // Controlamos el estado de Registros, si es cero, se rechaza el Reporte
                if (registros == 0) {
                    reporte.setEstado(ESTADO_RECHAZADO);
                } else {
                    reporte.setEstado(ESTADO_PROCESADO);
                }
                reporte.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(reporte);
            } catch (Exception ex) {
                Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarReporteDigitacionUsuarios] Error acualizando AsegInforme con Id " + reporte.getId(), ex);                
            }
        }else {
            // si no hay registros en el reporte, procedemos a hacer la actualización del registro en 0
            // creamos un archivo vacio, por el momento
            try {
                //2.1ERR procedemos a la acualización del registro del Reporte (AsegInforme) como Rechazado con 0 registros
                reporte.setRegistros(0);
                reporte.setEstado(ESTADO_RECHAZADO);
                reporte.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(reporte);
            } catch (Exception ex) {
                Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarReporteDigitacionUsuarios] Error acualizando AsegInforme con Id " + reporte.getId(), ex);                
            }
        }
    }

    private void generarReporteEncuestasAfiliados() {
        int registros;
        try {
            //1. tomamos los datos del reporte, para realizar la consulta de la vista
            listaEncuestaAfiliados = getReporteRemoto().consultarReporteEncuestasAfiliados(this.reporte.getFechaDesde(),this.reporte.getFechaHasta());
        } catch (Exception ex) {
            Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, null, ex);
        }
        //2. validamos la cantidad de registros, que no sea nulo y no sean 0
        if (listaEncuestaAfiliados != null && listaEncuestaAfiliados.size() > 0) {
                //2.1 procedemos a realizar el proceso de generación del reporte
                registros = generarArchivoReporte(REPORTE_ENCUESTAS_AFILIADOS);
            try {
                //2.2 procedemos a la acualización del registro del Reporte (AsegInforme)
                reporte.setRegistros(registros);
                // Controlamos el estado de Registros, si es cero, se rechaza el Reporte
                if (registros == 0) {
                    reporte.setEstado(ESTADO_RECHAZADO);
                } else {
                    reporte.setEstado(ESTADO_PROCESADO);
                }
                reporte.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(reporte);
            } catch (Exception ex) {
                Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarReporteEncuestasAfiliados] Error acualizando AsegInforme con Id " + reporte.getId(), ex);                
            }
        }else {
            // si no hay registros en el reporte, procedemos a hacer la actualización del registro en 0
            // creamos un archivo vacio, por el momento
            try {
                //2.1ERR procedemos a la acualización del registro del Reporte (AsegInforme) como Rechazado con 0 registros
                reporte.setRegistros(0);
                reporte.setEstado(ESTADO_RECHAZADO);
                reporte.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(reporte);
            } catch (Exception ex) {
                Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarReporteEncuestasAfiliados] Error acualizando AsegInforme con Id " + reporte.getId(), ex);                
            }
        }
    }

    private int generarArchivoReporte(int tipoReporte) {
        int cant = 0;
        File archivo;
        BufferedWriter bw= null;
        String encabezado;
        try {
            archivo = new File(reporte.getRuta(), reporte.getArchivo());
            // validamos que el archivo exista
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
            bw = new BufferedWriter (new FileWriter(archivo));
            //validamos el tipo de reporte, con el objetivo de obtener los registros de la lista
            switch (tipoReporte) {
                case REPORTE_AFILIADOS_NUEVOS_MS:
                    // empezamos a escribir cada linea de la vista del reporte que haya actualizado la novedad
                    // 2020-08-14 jyperez INC270 adicionarle los encabezados a los informes.
                    encabezado = "codigo_eps,tipo_documento,numero_documento,primer_apellido,segundo_apellido,primer_nombre,segundo_nombre,fecha_nacimiento,sexo,codigo_departamento,codigo_municipio,"
                            + "zona,fecha_afiliacion_eps,grupo_poblacional,nivel_sisben,codigo_habilitacion_sede,contrato_afiliado,estado_afiliacion,tipo_documento_bdua,numero_documento_bdua,"
                            + "origen_afiliado,fecha_hora_crea\n";
                    bw.write(encabezado);
                    for (VAsegMaestrosSubsidiado reg: listaAfiliadosNuevosMS) {
                        if (reg.isNovedadActualizada()) {
                            bw.write(reg.toString());
                            cant++;
                        }
                    }
                break;
                case REPORTE_NOVEDADES_AFILIADO_NS:
                    // 2020-08-14 jyperez INC270 adicionarle los encabezados a los informes.
                    encabezado = "id,codigo_eps,tipo_documento,numero_documento,primer_apellido,segundo_apellido,primer_nombre,segundo_nombre,fecha_nacimiento,"
                            + "codigo_departamento,codigo_municipio,codigo_novedad,fecha_novedad,valor_1,valor_2,valor_3,valor_4,valor_5,valor_6,valor_7,contrato_afiliado,"
                            + "estado_afiliacion,causa_novedad,ad,fecha_hora_crea,usuario_crea\n";
                    bw.write(encabezado);
                    // empezamos a escribir cada linea de la vista del reporte que haya actualizado la novedad
                    for (VAsegNovedadSubsidiado reg: listaNovedadesAfiliadoNS) {
                        if (reg.isNovedadActualizada()) {
                            bw.write(reg.toString());
                            cant++;
                        }
                    }
                break;
                case REPORTE_SOLICITUD_TRASLADO_AFILIADOS_S1:
                    // 2020-08-14 jyperez INC270 adicionarle los encabezados a los informes.
                    encabezado = "id,codigo_entidad,tipo_documento_bdua,numero_documento_bdua,primer_apellido_bdua,segundo_apellido_bdua,primer_nombre_bdua,segundo_nombre_bdua,fecha_nacimiento_bdua,genero_bdua,tipo_documento,numero_documento,primer_apellido,segundo_apellido,"
                            + "primer_nombre,segundo_nombre,fecha_nacimiento,genero,departamento_afiliacion,municipio_afiliacion,zona,fecha_afiliacion_eps,codigo_grupo_poblacional,nivel_sisben,"
                            + "tipo_traslado,estado_afiliado,fecha_hora_crea\n";
                    bw.write(encabezado);
                    // empezamos a escribir cada linea de la vista del reporte que haya actualizado la novedad
                    for (VAsegTraslado reg: listaTrasladosAfiliadosS1) {
                        if (reg.isNovedadActualizada()) {
                            bw.write(reg.toString());
                            cant++;
                        }
                    }
                break;
                case REPORTE_PORTABILIDAD:
                    // 2020-08-14 jyperez INC270 adicionarle los encabezados a los informes.
                    encabezado = "radicado_portabilidad,fecha_radicacion,contrato_afiliado,tipo_documento,numero_documento,primer_nombre,segundo_nombre,primer_apellido,segundo_apellido,fecha_nacimiento,"
                            + "departamento_afiliacion,municipio_afiliacion,direccion_residencia,telefono1_afiliado,telefono2_afiliado,telefono3_portabilidad,telefono4_portabilidad,correo_electronico_portabilidad,"
                            + "grupo_poblacional,estado_portabilidad,ips_primaria_sede,departamento_portabilidad,municipio_portabilidad,codigo_habilitacion_ips_portabilidad,"
                            + "ips_portabilidad,ficha_sisben,desc_migracion,periodo_inicial,periodo_final,duracion,usuario_crea,observacion_aseguramiento\n";
                    bw.write(encabezado);
                    for (VAsegPortabilidad reg: listaPortabilidad) {
                        bw.write(reg.toString());
                        cant++;
                    }
                break;
                case REPORTE_DIGITACION_USUARIOS:
                    // 2020-08-14 jyperez INC270 adicionarle los encabezados a los informes.
                    encabezado = "id_novedad,contrato_afiliado,primer_apellido,segundo_apellido,primer_nombre,segundo_nombre,fecha_nacimiento,divipola_municipio_afiliacion,descripcion_municipio_afiliacion,radicado_novedad,"
                            + "codigo_novedad,descripcion_novedad,fecha_novedad,valor_nuevo,valor_anterior,usuario_digita,fecha_digitacion\n";
                    bw.write(encabezado);
                    for (VAsegDigitacionesNovedad reg: listaDigitacionUsuarios) {
                        bw.write(reg.toString());
                        cant++;
                    }
                break;
                case REPORTE_ENCUESTAS_AFILIADOS:
                    // 2020-08-14 jyperez INC270 adicionarle los encabezados a los informes.
                    encabezado = "id,consecutivo_pregunta,tipo_documento,numero_documento,primer_apellido,segundo_apellido,primer_nombre,segundo_nombre,fecha_nacimiento,municipio_afiliacion,divipola_municipio_afiliacion,"
                            + "direccion_residencia,telefono_fijo,telefono_movil,pregunta,respuesta,fecha_hora_crea,usuario_crea\n";
                    bw.write(encabezado);
                    for (VAsegCartillaDerechoDeber reg: listaEncuestaAfiliados) {
                        bw.write(reg.toString());
                        cant++;
                    }
                break;
                case REPORTE_NOVEDADES_ASEGURAMIENTO:
                    // 2020-08-14 jyperez INC270 adicionarle los encabezados a los informes.
                    encabezado = "id,tipo_documento,numero_documento,fecha_expedicion_documento,primer_apellido,segundo_apellido,primer_nombre,segundo_nombre,fecha_nacimiento,sexo,departamento_afiliacion,municipio_afiliacion,"
                            + "estado_afiliacion,contrato_afiliado,zona,direccion_afiliado,telefono,celular,email,observacion,fecha_hora_notificacion\n";
                    bw.write(encabezado);
                    // empezamos a escribir cada linea de la vista del reporte que haya actualizado la novedad
                    for (VAsegNovedad reg: listaNovedadesAseguramiento) {
                        if (reg.isNovedadActualizada()) {
                            bw.write(reg.toString());
                            cant++;
                        }
                    }
                break;
            }
            bw.close();
        } catch (IOException ex) {
           // no se pdo crear el archivo
           Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarArchivoReporte - " + getTipoReporte(tipoReporte) +"] Error creando el archivo " + reporte.getRuta() + reporte.getArchivo() , ex);
           if ( bw != null ) {
               try {
                   bw.close();
               } catch (IOException ex1) {
                   Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarArchivoReporte - " + getTipoReporte(tipoReporte) +"] error cerrando archivo "+ reporte.getRuta() + reporte.getArchivo(), ex1);
               }
           }
        } catch (Exception e) {
            Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarArchivoReporte - " + getTipoReporte(tipoReporte) +"] Error escribiendo en el archivo " + reporte.getRuta() + reporte.getArchivo() , e);
            if ( bw != null ) {
               try {
                   bw.close();
               } catch (IOException ex1) {
                   Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarArchivoReporte - " + getTipoReporte(tipoReporte) +"] error cerrando archivo " + reporte.getRuta() + reporte.getArchivo(), ex1);
               }
           }
        }
        return cant;
    }
    
    public String getTipoReporte(int tipo) {
        String descripcion;
        switch(tipo) {
            case REPORTE_AFILIADOS_NUEVOS_MS:
                descripcion = "Afiliados Nuevos (MS)";
            break;
            case REPORTE_NOVEDADES_AFILIADO_NS:
                descripcion = "Novedades de Afiliado (NS)";
            break;
            case REPORTE_SOLICITUD_TRASLADO_AFILIADOS_S1:
                descripcion = "Solicitud Traslado de Afiliados (S1)";
            break;
            case REPORTE_PORTABILIDAD:
                descripcion = "Portabilidad";
            break;
            case REPORTE_DIGITACION_USUARIOS:
                descripcion = "Digitación de Usuarios";
            break;
            case REPORTE_ENCUESTAS_AFILIADOS:
                descripcion = "Encuestas Afiliados";
            break;
            case REPORTE_NOVEDADES_ASEGURAMIENTO:
                descripcion = "Novedades Aseguramiento";
            break;
            default:
                descripcion = "";
            break;
        }
        
        return descripcion;
    }
    
    
    private void generarReporteNovedadesAseguramiento() {
        int registros;
        try {
            //1. tomamos los datos del reporte, para realizar la consulta de la vista
            listaNovedadesAseguramiento = getReporteRemoto().consultarReporteNovedadesAseguramiento();
        } catch (Exception ex) {
            Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarReporteNovedadesAseguramiento] Error consultando vista", ex);
        }
        //2. validamos la cantidad de registros, que no sea nulo y no sean 0
        if (listaNovedadesAseguramiento != null && listaNovedadesAseguramiento.size() > 0) {
            //2.1 procedemos a realizar la marcación de los registros en el reporte
                actualizarNovedadesReporteNovedadesAseguramiento();
                //2.2 una vez marcados los registros, procedemos a realizar el proceso de generación del reporte
                registros = generarArchivoReporte(REPORTE_NOVEDADES_ASEGURAMIENTO);
            try {
                //2.3 procedemos a la acualización del registro del Reporte (AsegInforme)
                reporte.setRegistros(registros);
                // Controlamos el estado de Registros, si es cero, se rechaza el Reporte
                if (registros == 0) {
                    reporte.setEstado(ESTADO_RECHAZADO);
                } else {
                    reporte.setEstado(ESTADO_PROCESADO);
                }
                reporte.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(reporte);
            } catch (Exception ex) {
                Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarReporteNovedadesAseguramiento] Error acualizando AsegInforme con Id " + reporte.getId(), ex);                
            }
        }else {
            // si no hay registros en el reporte, procedemos a hacer la actualización del registro en 0
            // creamos un archivo vacio, por el momento
            try {
                //2.1ERR procedemos a la acualización del registro del Reporte (AsegInforme) como Rechazado con 0 registros
                reporte.setRegistros(0);
                reporte.setEstado(ESTADO_RECHAZADO);
                reporte.setFechaHoraFin(new Date());
                getReporteRemoto().actualizar(reporte);
            } catch (Exception ex) {
                Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[generarReporteNovedadesAseguramiento] Error acualizando AsegInforme con Id " + reporte.getId(), ex);                
            }
        }
    }

    private void actualizarNovedadesReporteNovedadesAseguramiento() {
        NovedadAseguramiento novedad = null;
        // recorremos la lista actualizando el registro de novedad relacionado al registro en la vista
        for (VAsegNovedad reg :listaNovedadesAseguramiento){
            try {
                //consultamos el traslado para obtener el id del afiliado
                novedad = getNovedadAseguramientoRemoto().consultar(reg.getId());
            } catch (Exception ex) {
                Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[actualizarNovedadesReporteNovedadesAseguramiento] Error Consultando novedad con id " + reg.getId(), ex);
            }
            // validamos que se obtuvo una y que esta, tiene la fecha de notificación nula
            if (novedad != null && novedad.getFechaHoraNotificacion() == null) {
                // actualizamos la novedad
                try {
                    novedad.setFechaHoraNotificacion(reporte.getFechaHoraCrea());
                    // ponemos los campos de auditoria, tomados del objeto de Reporte
                    novedad.setUsuarioModifica(reporte.getUsuarioCrea());
                    novedad.setTerminalModifica(reporte.getTerminalCrea());
                    novedad.setFechaHoraModifica(reporte.getFechaHoraCrea());

                    getNovedadAseguramientoRemoto().actualizar(novedad);
                    reg.setNovedadActualizada(true);
                }catch(Exception ex) {
                    Logger.getLogger(ReporteHilo.class.getName()).log(Level.SEVERE, "[actualizarNovedadesReporteNovedadesAseguramiento] Error actualizando novedad con id " + novedad.getId(), ex);
                    //marcamos el registro si la novedad, por excepción no fué actualizada.
                    reg.setNovedadActualizada(false);
                }
            }else {
                reg.setNovedadActualizada(false);
            }
        }
    }
}
