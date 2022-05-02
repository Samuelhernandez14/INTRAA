/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.servicio;


import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmConciliacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmFactura;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuesta;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmGlosaRespuestaDetalle;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacionPaquete;
//import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CmSincronizacion;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.CntPrestador;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.Reporte;
import com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion.ReporteConciliacion;
//import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmConciliacionRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmDetalleRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmFacturaRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmGlosaRespuestaDetalleRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmGlosaRespuestaRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionDetalleRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionEncabezadoRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionPaqueteRemoto;
import com.saviasaludeps.intrasavia.negocio.cuentamedica.conciliacion.CmSincronizacionRemoto;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.bean.CargaMasivaConciliacionBean;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.utilidades.CargaMasivaConciliacionHilo;
import com.saviasaludeps.intrasavia.web.cuentamedica.conciliacion.utilidades.EjecucionRegistroTablasSincronizacionHilo;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.primefaces.shaded.json.JSONArray;
import org.primefaces.shaded.json.JSONObject;

/**
 *
 * @author Admin
 */
public class CargaMasivaConciliacionServicioImpl extends AccionesBO implements CargaMasivaConciliacionServicioIface {

    public static final int TIPO_CONCILIACION_MASIVA = 2;
     
    public static final int TIPO_AJUSTE_EPS = 1;
    public static final int TIPO_AJUSTE_IPS = 2;
    public static final int TIPO_AJUSTE_EPS_MENOR = 3;
    public static final int TIPO_AJUSTE_IPS_MENOR = 4;
    
    private Map<Integer, CmFactura> hashFactura;
    private List<String> listaRadicadosAcargar;
    private Map<Integer, BigDecimal> mapAjuste;

    public Map<Integer, BigDecimal> getMapAjuste() {
         if (mapAjuste == null) {
            mapAjuste = new HashMap<>();
        }
        return mapAjuste;
    }

    public void setMapAjuste(Map<Integer, BigDecimal> mapAjuste) {
        this.mapAjuste = mapAjuste;
    } 
    
    public List<String> getListaRadicadosAcargar() {
        if (listaRadicadosAcargar == null) {
            listaRadicadosAcargar = new ArrayList<>();
        }
        return listaRadicadosAcargar;
    }

    public void setListaRadicadosAcargar(List<String> listaRadicadosAcargar) {
        this.listaRadicadosAcargar = listaRadicadosAcargar;
    }
    
    public Map<Integer, CmFactura> getHashFactura() {
        if( hashFactura == null ){
            hashFactura = new HashMap<>();
        }
        return hashFactura;
    }

    public void setHashFactura(Map<Integer, CmFactura> hashFactura) {
        this.hashFactura = hashFactura;
    }
    
    private CmFacturaRemoto getCmFacturaRemoto() throws Exception {
        return (CmFacturaRemoto) RemotoEJB.getEJBRemoto("CmFacturaServicio", CmFacturaRemoto.class.getName());
    }   
    
    private CmConciliacionRemoto getCmConciliacionRemoto() throws Exception {
        return (CmConciliacionRemoto) RemotoEJB.getEJBRemoto("CmConciliacionServicio", CmConciliacionRemoto.class.getName());
    }
    
    private CmDetalleRemoto getCmDetalleRemoto() throws Exception {
        return (CmDetalleRemoto) RemotoEJB.getEJBRemoto("CmDetalleServicio", CmDetalleRemoto.class.getName());
    }
    
    private CmGlosaRespuestaRemoto getCmGlosaRespuestaRemoto() throws Exception {
        return (CmGlosaRespuestaRemoto) RemotoEJB.getEJBRemoto("CmGlosaRespuestaServicio", CmGlosaRespuestaRemoto.class.getName());
    }
    
    private CmGlosaRespuestaDetalleRemoto getCmGlosaRespuestaDetalleRemoto() throws Exception {
        return (CmGlosaRespuestaDetalleRemoto) RemotoEJB.getEJBRemoto("CmGlosaRespuestaDetalleServicio", CmGlosaRespuestaDetalleRemoto.class.getName());
    }
    
     private CmSincronizacionRemoto getCmSincronizacionRemoto() throws Exception {
        return (CmSincronizacionRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionServicio", CmSincronizacionRemoto.class.getName());
    }
         
    private CmSincronizacionPaqueteRemoto getCmSincronizacionPaqueteRemoto() throws Exception {
        return (CmSincronizacionPaqueteRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionPaqueteServicio", CmSincronizacionPaqueteRemoto.class.getName());
    }
    
    private CmSincronizacionEncabezadoRemoto getCmSincronizacionEncabezadoRemoto() throws Exception {
        return (CmSincronizacionEncabezadoRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionEncabezadoServicio", CmSincronizacionEncabezadoRemoto.class.getName());
    }

    private CmSincronizacionDetalleRemoto getCmSincronizacionDetalleRemoto() throws Exception {
        return (CmSincronizacionDetalleRemoto) RemotoEJB.getEJBRemoto("CmSincronizacionDetalleServicio", CmSincronizacionDetalleRemoto.class.getName());
    }

    @Override
    public void Accion(CargaMasivaConciliacionBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    switch (bean.getDoAccion()) {
                        case CargaMasivaConciliacionBean.ACCION_BUSCAR_IPS:
                            buscarIps(bean);
                            break;
                         case CargaMasivaConciliacionBean.ACCION_CARGAR_CONCILIACIONES:
                            cargarConciliaciones(bean);
                            break;
                          case CargaMasivaConciliacionBean.ACCION_BLOQUEAR_FACTURA:
                            actualizarBloqueoFacturas(bean);
                            break;                    
                    }
                    break;
                case Url.ACCION_CREAR:
                    crear(bean);
                    break;
                case Url.ACCION_GUARDAR:
                    guardarConciliacionMasiva(bean);
                    break;
                case Url.ACCION_EDITAR:
                    editar(bean);
                    break;
                case Url.ACCION_MODIFICAR:
                    modificar(bean);
                    break;
                case Url.ACCION_BORRAR:
                    borrar(bean);
                    break;
                case Url.ACCION_ADICIONAL_1:
                    reporteConciliacion(bean);
                    break;
                case Url.ACCION_ADICIONAL_2:
                    registrarEjecucionSincronizacion(bean);
                    break;
                case Url.ACCION_ADICIONAL_3:
                    switch(bean.getDoAccion()){
                        case CargaMasivaConciliacionBean.ACCION_VER_ENCABEZADOS:
                            verEncabezados(bean);
                        break;
                        case CargaMasivaConciliacionBean.ACCION_VER_CUENTAS_CONTABLES:
                            verCuentasContables(bean);
                        break;
                    }
                    break; 
                    
                case Url.ACCION_ADICIONAL_4:
                        reporteErroresConciliacion(bean);
                    break;
            }
            cargas(bean);
        }
    }
 
    private void buscarIps(CargaMasivaConciliacionBean bean){
      try {
            bean.getParamConsulta().setParametroConsulta1(bean.getObjeto().getNit());
            bean.getParamConsulta().setParametroConsulta2(bean.getObjeto().getRazonSocial());
            bean.setListaIps(getCmFacturaRemoto().consultarIps(bean.getParamConsulta()));
            bean.getParamConsulta().setParametroConsulta1(null);
            bean.getParamConsulta().setParametroConsulta2(null);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
      private void listar(CargaMasivaConciliacionBean bean) {
        try {
            int PARAMETRO_CONSULTA_ESTADOS_FACTURA = 1;
            bean.getParamConsultaListaConciliaciones().setParametroConsulta3(PARAMETRO_CONSULTA_ESTADOS_FACTURA);
            bean.getParamConsultaListaConciliaciones().setCantidadRegistros(getCmConciliacionRemoto().consultarCantidadLista(bean.getParamConsultaListaConciliaciones()));
            bean.setRegistros(getCmConciliacionRemoto().consultarLista(bean.getParamConsultaListaConciliaciones()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void actualizarBloqueoFacturas(CargaMasivaConciliacionBean bean) {
        try {
            getCmFacturaRemoto().actualizarEstadoGestion(bean.getParamConsultaUtilitario());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void crear(CargaMasivaConciliacionBean bean) {
        try {
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private boolean validarDatosArchivoConciliar(CargaMasivaConciliacionBean bean){
    
        boolean esArchivoValido = true;
        try {
            String idsRadicado = String.join(",",getListaRadicadosAcargar());
            bean.getParamConsulta().setParametroConsulta1(idsRadicado);
            Map<String, CmFactura> mapFacturasEnSistema =  getCmFacturaRemoto().hashCosultarPorRadicado(bean.getParamConsulta());
            StringBuilder builderMensajeError = new StringBuilder();   
            List<CmFactura> facturasAconciliar = bean.getFacturasEncontradas();
             
            for (String radicadoSugerido : getListaRadicadosAcargar()) {
                int numeroLinea = 0;
                StringBuilder builderErrorPorFactura = new StringBuilder();
                boolean existeFactura = true;
                boolean facturaConciliada = false;
                CmFactura facturaEncontrada = mapFacturasEnSistema.get(radicadoSugerido);
                if (facturaEncontrada == null) {
                    existeFactura = false;
                    builderErrorPorFactura.append(" - La factura no existen en el sistema ");
                }
                
                if (existeFactura && CmGlosaRespuesta.TIPO_RESPUESTA_CONCILIACION == facturaEncontrada.getTipoRespuesta()) {
                    builderErrorPorFactura.append(" - La factura ya fue conciliada ");
                    facturaConciliada = true;
                }
                
                if (existeFactura && (!bean.getObjeto().getIps().equals(facturaEncontrada.getNit()) ||
                        !getHashFactura().get(facturaEncontrada.getNumeroRadicado()).getNit().equals(facturaEncontrada.getNit()))  ) {
                    builderErrorPorFactura.append(" - La factura esta asociada a un nit diferente al seleccionado inicialmente, ");
                    builderErrorPorFactura.append("nit asociado a carga archivo : ");
                    builderErrorPorFactura.append(bean.getObjeto().getIps());
                    builderErrorPorFactura.append(", nit asociado a factura : ");
                    builderErrorPorFactura.append(getHashFactura().get(facturaEncontrada.getNumeroRadicado()).getNit());
                    builderErrorPorFactura.append(" , nit encontrado en sistema para la factura : ");
                    builderErrorPorFactura.append(facturaEncontrada.getNit());
                }
                
                String usuarioGestiona = bean.getConexion().getUsuario().getUsuario()
                        + " (" + bean.getConexion().getUsuario().getNombre() + ")";

                String usuarioGestionaFactura = "";
                if (facturaEncontrada != null && !facturaConciliada) {
                    usuarioGestionaFactura = facturaEncontrada.getUsuarioGestiona() == null ? "" :
                            facturaEncontrada.getUsuarioGestiona();
                }

                if (existeFactura &&  !facturaConciliada && !usuarioGestionaFactura.equals("")
                        && !usuarioGestionaFactura.equals("NULL")
                        && !usuarioGestionaFactura.equals(usuarioGestiona)) {
                    builderErrorPorFactura.append(" - La factura esta bloqueada o siendo usada actualemente por el usuario : ");
                    builderErrorPorFactura.append(usuarioGestionaFactura);
                }
                
                int tipoMarcacion = facturaEncontrada != null ? facturaEncontrada.getMarcacion() : 0;
                if (existeFactura && !facturaConciliada &&  CmFactura.TIPO_BLOQUEO_GLOSA == tipoMarcacion)  {
                    builderErrorPorFactura.append(" - La Factura esta marcada en estos momentos ");
                }
                
                if (facturaEncontrada != null && !facturaConciliada) {
                    String numeroFacturado = getHashFactura().get(facturaEncontrada.getNumeroRadicado()).getNumeroFacturado();
                    if (!numeroFacturado.equals(facturaEncontrada.getNumeroFacturado())) {
                        builderErrorPorFactura.append(" - El número facturado enviado en el archivo es diferente al encontrado en el sistema, ");
                        builderErrorPorFactura.append(" número facturado enviado en el archivo :  ");
                        builderErrorPorFactura.append(numeroFacturado);
                        builderErrorPorFactura.append(" , número facturado encontrado en sistema :  ");
                        builderErrorPorFactura.append(facturaEncontrada.getNumeroFacturado());
                    }
                }

                if (facturaEncontrada != null && !facturaConciliada) {
                    BigDecimal valorPendienteActual = getHashFactura().get(facturaEncontrada.getNumeroRadicado()).getValorPendienteActual();
                    if (valorPendienteActual.compareTo(facturaEncontrada.getValorPendienteActual()) != 0) {
                        builderErrorPorFactura.append(" - El valor pendiente actual es diferente al encontrado en el sistema, ");
                        builderErrorPorFactura.append(" valor encontrado en sistema :  ");
                        builderErrorPorFactura.append(facturaEncontrada.getValorPendienteActual());
                        builderErrorPorFactura.append(" ,valor a conciliar : ");
                        builderErrorPorFactura.append(valorPendienteActual);
                    }
                }
                
                if(getHashFactura().get(Integer.valueOf(radicadoSugerido)) != null){
                    numeroLinea = getHashFactura().get(Integer.valueOf(radicadoSugerido)).getNumeroLineaArchivo();         
                }    
                
                if (builderErrorPorFactura.length() <= 0) {
                    BigDecimal valorEPS = getHashFactura().get(facturaEncontrada.getNumeroRadicado()) != null ? 
                            getHashFactura().get(facturaEncontrada.getNumeroRadicado()).getValorPagadoEPS() :
                            new BigDecimal("0");
                     BigDecimal valorIPS = getHashFactura().
                            get(facturaEncontrada.getNumeroRadicado()) != null ? getHashFactura().
                            get(facturaEncontrada.getNumeroRadicado()).getValorAceptadoIPS() :
                            new BigDecimal("0");
                    facturaEncontrada.setValorPagadoEPS(valorEPS);
                    facturaEncontrada.setValorAceptadoIPS(valorIPS);
                    facturasAconciliar.add(facturaEncontrada);
                }else{
                    esArchivoValido = false;
                    StringBuilder builderMensajeErrorEncabezado = new StringBuilder(); 
                    builderMensajeErrorEncabezado.append("Se presentan errores en la linea : ");
                    builderMensajeErrorEncabezado.append(numeroLinea);
                    builderMensajeErrorEncabezado.append(" en la factura de radicado : ");
                    builderMensajeErrorEncabezado.append( radicadoSugerido );
                    builderMensajeErrorEncabezado.append( " ( " );
                    builderMensajeErrorEncabezado.append(builderErrorPorFactura);
                    builderMensajeErrorEncabezado.append( " ) " );
                    builderMensajeErrorEncabezado.append("\r\n");
                    builderMensajeError.append(builderMensajeErrorEncabezado);
                }   
            }
            
            if (builderMensajeError.length() > 0) {
                 bean.setMensajeErrorFormatoConciliacion(builderMensajeError);
            }
            bean.getParamConsulta().setParametroConsulta1(null);
        } catch (Exception e) {
            bean.addError("Error en función validarDatosArchivoConciliar "+e.toString());
            esArchivoValido = false;
        }

        return esArchivoValido;
    }
    
    private boolean validarEstructuraArchivoConciliar(CargaMasivaConciliacionBean bean) {
        final int INDICE_COLUMNA_RADICADO = 0;
        final int INDICE_COLUMNA_NUMERO_FACTURADO = 1;
        final int INDICE_COLUMNA_NIT = 2;
        final int INDICE_COLUMNA_PENDIENTE_ACTUAL = 3;
        final int INDICE_COLUMNA_VALOR_EPS = 4;
        final int INDICE_COLUMNA_VALOR_IPS = 5;
        boolean esArchivoValido = true;
        BufferedReader br = null;
        InputStream is;
        int numeroLinea = 1;
        String [] camposArchivo;
        try {
            is = bean.getObjeto().getAdjuntoStream();
            br = new BufferedReader(new InputStreamReader(is));
            String linea ; 
            StringBuilder builderMensajeError = new StringBuilder();
           
            getHashFactura().clear();
            getListaRadicadosAcargar().clear();
            while ((linea = br.readLine()) != null) {
                CmFactura factura = new CmFactura();
                StringBuilder builderErrorPorFactura = new StringBuilder();
                camposArchivo = linea.split(";");
                if (CargaMasivaConciliacionBean.NUMERO_CAMPOS_POR_FILA_CONCILIACION != camposArchivo.length) {
                    builderErrorPorFactura.append(" - La cantidad de columnas o datos no es igual a ");
                    builderErrorPorFactura.append(CargaMasivaConciliacionBean.NUMERO_CAMPOS_POR_FILA_CONCILIACION);
                    builderErrorPorFactura.append(" , además todos las columnas deben tener un valor.");
                }else{
                    int radicado;
                    BigDecimal valorPagadoIPS;
                    BigDecimal valorPagadoEPS;
                    BigDecimal pendienteActual;
                    BigDecimal valorEpsSumaIps  = new BigDecimal("0");
                    BigDecimal valorPagadoIpsTemp = new BigDecimal("0");
                    BigDecimal valorPagadoEpsTemp = new BigDecimal("0");
                    BigDecimal pendienteActualTemp = new BigDecimal("0");
                     
                    try {
                        radicado =  Integer.parseInt(camposArchivo[INDICE_COLUMNA_RADICADO]);
                        factura.setNumeroRadicado(radicado);
                    } catch (NumberFormatException e) {
                        builderErrorPorFactura.append(" - Se presenta un error de datos, el valor radicado ");
                        builderErrorPorFactura.append(camposArchivo[INDICE_COLUMNA_RADICADO]);
                        builderErrorPorFactura.append(" debe ser un número mayor o igual a cero.");
                    }
                    
                    String numeroFacturado = camposArchivo[INDICE_COLUMNA_NUMERO_FACTURADO];
                    factura.setNumeroFacturado(numeroFacturado);
                                       
                    String nit = camposArchivo[INDICE_COLUMNA_NIT];
                    factura.setNit(nit);
                    boolean esVerificableSuma = true;
                    
                    try {
                        pendienteActual = new BigDecimal(camposArchivo[INDICE_COLUMNA_PENDIENTE_ACTUAL]);
                        factura.setValorPendienteActual(pendienteActual);
                        pendienteActualTemp = pendienteActualTemp.add(pendienteActual);
                    } catch (NumberFormatException e) {
                        builderErrorPorFactura.append(" - Se presenta un error de datos, el valor pendiente ");
                        builderErrorPorFactura.append(camposArchivo[INDICE_COLUMNA_PENDIENTE_ACTUAL]);
                        builderErrorPorFactura.append(" debe ser un número mayor o igual a cero, los decimales deben separarse con punto(.)");
                        esVerificableSuma = false;
                    }

                    try {
                        valorPagadoEPS = new BigDecimal(camposArchivo[INDICE_COLUMNA_VALOR_EPS]);
                        factura.setValorPagadoEPS(valorPagadoEPS);
                        valorPagadoEpsTemp = valorPagadoEpsTemp.add(valorPagadoEPS);
                    } catch (NumberFormatException e) {
                        builderErrorPorFactura.append(" - Se presenta un error de datos, el valor EPS ");
                        builderErrorPorFactura.append(camposArchivo[INDICE_COLUMNA_VALOR_EPS]);
                        builderErrorPorFactura.append(" debe ser un número mayor o igual a cero, los decimales deben separarse con punto(.)");
                        esVerificableSuma = false;
                    }

                    try {
                        valorPagadoIPS = new BigDecimal(camposArchivo[INDICE_COLUMNA_VALOR_IPS]);
                        factura.setValorAceptadoIPS(valorPagadoIPS);
                        valorPagadoIpsTemp = valorPagadoIpsTemp.add(valorPagadoIPS);
                    } catch (NumberFormatException e) {
                        builderErrorPorFactura.append(" - Se presenta un error de datos, el valor IPS ");
                        builderErrorPorFactura.append(camposArchivo[INDICE_COLUMNA_VALOR_IPS]);
                        builderErrorPorFactura.append(" debe ser un número mayor o igual a cero, los decimales deben separarse con punto(.)");
                        esVerificableSuma = false;
                    }
                    
                    if (esVerificableSuma) {
                        valorEpsSumaIps = valorEpsSumaIps.add(valorPagadoEpsTemp).
                                add(valorPagadoIpsTemp);
                        if (valorEpsSumaIps.compareTo(pendienteActualTemp) > 0) {
                            builderErrorPorFactura.append(" - Se presenta un error de datos, la suma de EPS e IPS supera el valor pendiente ");
                            builderErrorPorFactura.append(pendienteActualTemp);
                            builderErrorPorFactura.append(" por favor verifique.");
                        }
                    }
                    
                }
                
                if (builderErrorPorFactura.length() > 0) {
                    StringBuilder builderMensajeErrorEncabezado = new StringBuilder(); 
                    builderMensajeErrorEncabezado.append("Se presentan errores en la línea : ");
                    builderMensajeErrorEncabezado.append(numeroLinea);
                    if (factura.getNumeroRadicado() > 0) {
                        builderMensajeErrorEncabezado.append(" en la factura de radicado : ");
                        builderMensajeErrorEncabezado.append(factura.getNumeroRadicado());
                    }
                    builderMensajeErrorEncabezado.append( " ( " );
                    builderMensajeErrorEncabezado.append(builderErrorPorFactura);
                    builderMensajeErrorEncabezado.append( " ) " );
                    builderMensajeErrorEncabezado.append("\r\n");
                    builderMensajeError.append(builderMensajeErrorEncabezado);
                }
                
                factura.setNumeroLineaArchivo(numeroLinea);  
                String radicado = String.valueOf(factura.getNumeroRadicado());
                getListaRadicadosAcargar().add(radicado);
                //getHashNumeroRadicado().put(radicado, radicado);
                getHashFactura().put(factura.getNumeroRadicado(), factura);
                numeroLinea++;
            }
            
            if (builderMensajeError.length() > 0) {
                esArchivoValido = false;
                bean.setMensajeErrorFormatoConciliacion(builderMensajeError);
            }
            
            if(getHashFactura().size() <= 0){
                builderMensajeError.append("El archivo ");
                builderMensajeError.append(bean.getObjeto().getNombreArchivo());
                builderMensajeError.append(" no presenta datos o contenido que pueda ser conciliable.");
                esArchivoValido = false;
                bean.setMensajeErrorFormatoConciliacion(builderMensajeError);
            }

        } catch (IOException ioe) {
           bean.addError("Error en función validarEstructuraArchivoConciliar "+ ioe.getMessage());
           esArchivoValido = false;
        } finally {
            try {
                if (br != null) {
                    br.close();
                }
            } catch (IOException ioe) {
                bean.addError("Error en función validarEstructuraArchivoConciliar "+ ioe.getMessage());
                esArchivoValido = false;
            }
        }
        return esArchivoValido;
    }

    private void cargarConciliaciones(CargaMasivaConciliacionBean bean) {
        try {
            if (validarEstructuraArchivoConciliar(bean)) {
                if (validarDatosArchivoConciliar(bean)) {
                       bean.addMensaje("Se ha realizado el cargue de facturas conciliación de manera exitosa, por favor espere un momento.");
                } else {
                    String error = bean.getErrores().size() > 0 ? bean.getErrores().get(0): "";
                    bean.getErrores().clear();
                    bean.addError("Se han presentado errores en el archivo conciliación masiva." + error);
                }
            } else {
                String error = bean.getErrores().size() > 0 ? bean.getErrores().get(0): "";
                bean.getErrores().clear();
                bean.addError("Se han presentado errores en el archivo conciliación masiva." + error);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void guardarConciliacionMasiva(CargaMasivaConciliacionBean bean) {
        try {
               if (verificarBloqueoFacturas(bean)) {

                CmConciliacion cmConciliacion = new CmConciliacion();
                //calculo valor ips y eps para tabla conciliacion
                calcularValoresConciliacion(bean.getCmConciliacion(), cmConciliacion);
                cmConciliacion.setValorPagadoEps(bean.getCmConciliacion().getValorPagadoEps());
                cmConciliacion.setValorAceptadoIps(bean.getCmConciliacion().getValorAceptadoIps());
                //Tomamos el primer prestador y asignamos a conciliacion
                int idPrestador = (bean.getFacturasEncontradas() != null
                        && !bean.getFacturasEncontradas().isEmpty())
                        ? bean.getFacturasEncontradas().get(0).getCntPrestador().getId() : 0;
                cmConciliacion.setCntPrestadores(new CntPrestador(idPrestador));
                bean.auditoriaGuardar(cmConciliacion);

                String observacionConciliacion = bean.getCmConciliacion().getObservacion() == null
                        || bean.getCmConciliacion().getObservacion().equals("") ? " "
                        : bean.getCmConciliacion().getObservacion();
                cmConciliacion.setObservacion(observacionConciliacion);
                
                int totalFacturasPorProcesar = bean.getFacturasEncontradas() != null ? 
                                    bean.getFacturasEncontradas().size() : 0 ;
                cmConciliacion.setCantidadFacturas(totalFacturasPorProcesar);
                cmConciliacion.setEstadoProceso(CmConciliacion.ESTADO_EN_PROCESO);


                int idConciliacion = getCmConciliacionRemoto().insertar(cmConciliacion);
                
                /**** Inicio nueva forma carga***/
                CargaMasivaConciliacionBean copiaBean = (CargaMasivaConciliacionBean) bean.clone();
                List<CmFactura> facuras = new ArrayList<>( bean.getFacturasEncontradas().size());
                for (CmFactura facturasEncontrada : bean.getFacturasEncontradas()) {
                    facuras.add((CmFactura) facturasEncontrada.clone());
                }
                copiaBean.setFacturasEncontradas(facuras);
                copiaBean.setCmConciliacion((CmConciliacion) bean.getCmConciliacion().clone());
                CargaMasivaConciliacionHilo cargaMasivaHilo = new CargaMasivaConciliacionHilo(copiaBean, idConciliacion, bean.getConexion());
                cargaMasivaHilo.start();
                /***** Fin nueva forma carga*****/
               
                /***** Inicio viaja forma carga*****/
                /**
                String representanteEPS = bean.getCmConciliacion().getRepresentanteEps();
                String representanteIPS = bean.getCmConciliacion().getRepresentanteIps();
                
                for (CmFactura cmFactura : bean.getFacturasEncontradas()) {

                    if (cmFactura.getValorPendienteActual() != null
                            && cmFactura.getValorPendienteActual().compareTo(BigDecimal.ZERO) > 0) {

                        List<CmDetalle> detallesPorFactura = listarDetallesSinPaginar(bean, cmFactura.getId());

                        if (!detallesPorFactura.isEmpty()) {
                            setMapAjuste(new HashMap<>());
                            ajusteValores(detallesPorFactura, cmFactura);
                            
                            BigDecimal valorPendienteTotalRespuestaDetalle = new BigDecimal("0");
                            BigDecimal valorPagadoTotalRespuestaDetalle = new BigDecimal("0");
                            BigDecimal valorFacturadoTotalRespuestaDetalle = new BigDecimal("0");
                            BigDecimal valorTotalPagadoEPS = new BigDecimal("0");
                            BigDecimal valorTotalAceptadoIPS = new BigDecimal("0");
                            String observacionFactura = cmFactura.getObservacion() == null
                                    || cmFactura.getObservacion().equals("") ? " "
                                    : cmFactura.getObservacion();

                            CmGlosaRespuesta respuesta = new CmGlosaRespuesta();
                            respuesta.setCmFactura(new CmFactura(cmFactura.getId()));
                            respuesta.setCmConciliacion(new CmConciliacion(idConciliacion));
                            respuesta.setTipoRespuesta(bean.getCmConciliacion().getTipoEstadoRespuesta());
                            respuesta.setValorCobroDetalle(new BigDecimal("0"));
                            respuesta.setValorPagado(new BigDecimal("0"));
                            respuesta.setValorPendiente(new BigDecimal("0"));
                            respuesta.setValorFacturado(cmFactura.getValorFactura());
                            respuesta.setValorPagadoEps(new BigDecimal("0"));
                            respuesta.setValorAceptadoIps(new BigDecimal("0"));
                            respuesta.setObservacion(observacionConciliacion);
                            respuesta.setRepresentanteEps(representanteEPS);
                            respuesta.setRepresentanteIps(representanteIPS);
                            respuesta.setEstadoSincronizacion(CmGlosaRespuesta.ESTADO_SINCRONIZACION_CREADA);
                            bean.auditoriaGuardar(respuesta);
                            int idRespuestaGlosa = getCmGlosaRespuestaRemoto().insertar(respuesta);
                            respuesta.setId(idRespuestaGlosa);

                            CmGlosaRespuestaDetalle respuestaDetalle = new CmGlosaRespuestaDetalle();
                            respuestaDetalle.setPorcentajePagadoEps(cmFactura.getPorcentajePagadoEPS());
                            respuestaDetalle.setPorcentajeAceptadoIps(cmFactura.getPorcentajeAceptadoIPS());
                            respuestaDetalle.setObservacion(observacionFactura);
                                 
                            for (CmDetalle detalle : detallesPorFactura) {

                                if (detalle.getValorPendienteActual().compareTo(new BigDecimal(BigInteger.ZERO)) > 0) {
                                    respuestaDetalle.setDocumento(detalle.getDocumento());
                                    respuestaDetalle.setCmGlosaRespuesta(new CmGlosaRespuesta(idRespuestaGlosa));
                                    respuestaDetalle.setCmDetalle(new CmDetalle(detalle.getId()));
                                    // se toman estos valores de detalle
                                    respuestaDetalle.setValorCobroDetalle(detalle.getValorTotalDetalle());
                                    respuestaDetalle.setValorFacturado(detalle.getValorFacturado());

                                    //se calculan y asignan valores para CMGLOSA_RESPUESTA_DETALLE
                                    //(valor pagadoEps, valor aceptado Ips, valorPagado, valor pendiente)
                                    calcularPorcentajesRespuestaDetalle(detalle, respuestaDetalle, TIPO_CONCILIACION_MASIVA);

                                    valorPagadoTotalRespuestaDetalle = valorPagadoTotalRespuestaDetalle.
                                            add(respuestaDetalle.getValorPagado()).
                                            setScale(4, RoundingMode.HALF_UP);

                                    valorPendienteTotalRespuestaDetalle = valorPendienteTotalRespuestaDetalle.
                                            add(respuestaDetalle.getValorPendiente()).
                                            setScale(4, RoundingMode.HALF_UP);

                                    valorFacturadoTotalRespuestaDetalle = valorFacturadoTotalRespuestaDetalle.
                                            add(respuestaDetalle.getValorFacturado()).
                                            setScale(4, RoundingMode.HALF_UP);

                                    valorTotalPagadoEPS = valorTotalPagadoEPS.
                                            add(respuestaDetalle.getValorPagadoEps()).
                                            setScale(4, RoundingMode.HALF_UP);

                                    valorTotalAceptadoIPS = valorTotalAceptadoIPS.
                                            add(respuestaDetalle.getValorAceptadoIps()).
                                            setScale(4, RoundingMode.HALF_UP);

                                    bean.auditoriaGuardar(respuestaDetalle);
                                    getCmGlosaRespuestaDetalleRemoto().insertar(respuestaDetalle);

                                    //actualiza: valor pendiente actual detalle - valor pagado respuesta detalle
                                    actualizarValorPendienteActualDetalles(detalle, respuestaDetalle, bean);
                                }
                            }

                            //actualiza : respuesta con acumulados de sumas de detalles
                            respuesta.setValorCobroDetalle(valorFacturadoTotalRespuestaDetalle);
                            respuesta.setValorFacturado(valorFacturadoTotalRespuestaDetalle);
                            respuesta.setValorPagado(valorPagadoTotalRespuestaDetalle);
                            respuesta.setValorPendiente(valorPendienteTotalRespuestaDetalle);
                            respuesta.setValorPagadoEps(valorTotalPagadoEPS);
                            respuesta.setValorAceptadoIps(valorTotalAceptadoIPS);
                            getCmGlosaRespuestaRemoto().actualizar(respuesta);
                            //actualizo pendiente actual CMFACTURAS
                            actualizarValorPendienteActualFactura(cmFactura, respuesta, bean);
                        }
                    }
                }
                CmEnviosGlosasServicioImpl cmEnviosGlosasServicioImpl = new CmEnviosGlosasServicioImpl();
                cmEnviosGlosasServicioImpl.crearRadicadoXConciliaciones(idConciliacion);
                **/
                /***** Fin vieja forma carga*****/
                 
                bean.addMensaje(" En este momento se realiza el proceso de conciliación de id " + idConciliacion);
                ReporteConciliacion reporteConciliacion = new ReporteConciliacion();
                reporteConciliacion.setId(idConciliacion);
                bean.setReporteConciliacion(reporteConciliacion);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    
    public void ajusteValores(List<CmDetalle> detallesPorFactura, CmFactura cmFactura ) {
        BigDecimal valorTotalPagadoEPS = new BigDecimal("0");
        BigDecimal valorTotalAceptadoIPS = new BigDecimal("0");
        CmGlosaRespuestaDetalle respuestaDetalle = new CmGlosaRespuestaDetalle();
        respuestaDetalle.setPorcentajePagadoEps(cmFactura.getPorcentajePagadoEPS());
        respuestaDetalle.setPorcentajeAceptadoIps(cmFactura.getPorcentajeAceptadoIPS());
        int numeroDetallesCalculados = 0;
        for (CmDetalle detalle : detallesPorFactura) {
            if (detalle.getValorPendienteActual().compareTo(new BigDecimal(BigInteger.ZERO)) > 0) {
                calcularPorcentajesRespuestaDetalle(detalle, respuestaDetalle, TIPO_CONCILIACION_MASIVA);

                valorTotalPagadoEPS = valorTotalPagadoEPS.
                        add(respuestaDetalle.getValorPagadoEps()).
                        setScale(4, RoundingMode.HALF_UP);

                valorTotalAceptadoIPS = valorTotalAceptadoIPS.
                        add(respuestaDetalle.getValorAceptadoIps()).
                        setScale(4, RoundingMode.HALF_UP);
                numeroDetallesCalculados++;
            }
        }

        if ( valorTotalPagadoEPS.compareTo(new BigDecimal("0.0")) > 0 ) {
            if ( valorTotalPagadoEPS.compareTo(cmFactura.getValorPagadoEPS()) > 0) {
                BigDecimal camparacion = valorTotalPagadoEPS.subtract(cmFactura.getValorPagadoEPS());
                BigDecimal agrearIpsPorRegistro = camparacion.divide(new BigDecimal(numeroDetallesCalculados),5, RoundingMode.CEILING);
                getMapAjuste().put(TIPO_AJUSTE_EPS, agrearIpsPorRegistro);
            }else{
                if ( cmFactura.getValorPagadoEPS()!= null && cmFactura.getValorPagadoEPS().compareTo(valorTotalPagadoEPS) > 0) {
                     BigDecimal camparacion = cmFactura.getValorPagadoEPS().subtract(valorTotalPagadoEPS);
                     BigDecimal agrearIpsPorRegistro = camparacion.divide(new BigDecimal(numeroDetallesCalculados),5, RoundingMode.CEILING);
                     getMapAjuste().put(TIPO_AJUSTE_EPS_MENOR, agrearIpsPorRegistro);
                }
            }
        }

        if (valorTotalAceptadoIPS.compareTo(new BigDecimal("0.0")) > 0) {
            if (valorTotalAceptadoIPS.compareTo(cmFactura.getValorAceptadoIPS()) > 0) {
                BigDecimal camparacion = valorTotalAceptadoIPS.subtract(cmFactura.getValorAceptadoIPS());
                BigDecimal agrearEpsPorRegistro = camparacion.divide(new BigDecimal(numeroDetallesCalculados),5, RoundingMode.CEILING);
                getMapAjuste().put(TIPO_AJUSTE_IPS, agrearEpsPorRegistro);
            }else{
                if (cmFactura.getValorAceptadoIPS() != null && cmFactura.getValorAceptadoIPS().compareTo(valorTotalAceptadoIPS) > 0) {
                    BigDecimal camparacion = cmFactura.getValorAceptadoIPS().subtract(valorTotalAceptadoIPS);
                    BigDecimal agrearEpsPorRegistro = camparacion.divide(new BigDecimal(numeroDetallesCalculados),5, RoundingMode.CEILING);
                    getMapAjuste().put(TIPO_AJUSTE_IPS_MENOR, agrearEpsPorRegistro);
                }
            }
        }
    }

    private void calcularValoresConciliacion(CmConciliacion conciliacionIn, CmConciliacion conciliacionOut ){
    
        BigDecimal procentajeTotal = new BigDecimal("0");
        BigDecimal procentajeCalculadoIPS = new BigDecimal("0");
        BigDecimal procentajeCalculadoEPS = new BigDecimal("0");
        BigDecimal promedioIPS;
        BigDecimal promedioEPS;
        BigDecimal valorLimite = conciliacionIn.getValorFacturasPendienteActualPrecalculado();
        BigDecimal valorPropuestoIPS = conciliacionIn.getValorAceptadoIps();
        BigDecimal valorPropuestoEPS = conciliacionIn.getValorPagadoEps();
        BigDecimal valorTotal ;
        
        if (valorPropuestoIPS.compareTo(new BigDecimal("0")) > 0) {
            promedioIPS = valorPropuestoIPS.divide(valorLimite, 5, RoundingMode.CEILING);
            procentajeCalculadoIPS = promedioIPS.multiply(new BigDecimal(100)).setScale(2, RoundingMode.HALF_DOWN);
        }
        conciliacionOut.setPorcentajeAceptadoIps(procentajeCalculadoIPS);
         
        if (valorPropuestoEPS.compareTo(new BigDecimal("0")) > 0) {
            promedioEPS = valorPropuestoEPS.divide(valorLimite, 5, RoundingMode.CEILING);
            procentajeCalculadoEPS = promedioEPS.multiply(new BigDecimal(100)).setScale(2, RoundingMode.HALF_DOWN);
        }  
        conciliacionOut.setPorcentajePagadoEps(procentajeCalculadoEPS);
        
        valorTotal = valorPropuestoIPS.
                add(valorPropuestoEPS).setScale(4, RoundingMode.HALF_UP);
        conciliacionOut.setValor(valorTotal);

        if (valorTotal.compareTo(new BigDecimal("0")) > 0) {
            promedioEPS = valorTotal.divide(valorLimite, 5, RoundingMode.CEILING);
            procentajeTotal = promedioEPS.multiply(new BigDecimal(100)).setScale(2, RoundingMode.HALF_DOWN);
        }
        conciliacionOut.setPorcentaje(procentajeTotal);

    }
    
    private List<CmDetalle> listarDetallesSinPaginar(CargaMasivaConciliacionBean bean, int idFactura) {
        List<CmDetalle> lista = new ArrayList<>();
        try {
            int CONSULTAR_SIN_PAGINAR = 1;
            bean.getParamConsulta().setParametroConsulta1(idFactura);
            bean.getParamConsulta().setParametroConsulta2(CONSULTAR_SIN_PAGINAR);
            lista = getCmDetalleRemoto().consultarListaDetallesPorFactura(bean.getParamConsulta());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
        return lista;
    }
    
    private void calcularPorcentajesRespuestaDetalle(CmDetalle detalle, CmGlosaRespuestaDetalle respuestaDetalle, int tipoConciliacion){

        BigDecimal valorPendientePagoDetalle = detalle.getValorPendienteActual() == null ? 
                                         new BigDecimal("0") : detalle.getValorPendienteActual() ;
        
        BigDecimal porcentajePagadoEPS = new BigDecimal(BigInteger.ZERO);
        BigDecimal porcentajeAceptadoIPS = new BigDecimal(BigInteger.ZERO);
        respuestaDetalle.setValorPagadoEps(new BigDecimal(BigInteger.ZERO));
        respuestaDetalle.setValorAceptadoIps(new BigDecimal(BigInteger.ZERO));

        if (TIPO_CONCILIACION_MASIVA == tipoConciliacion) {
            porcentajePagadoEPS = respuestaDetalle.getPorcentajePagadoEps();
            porcentajeAceptadoIPS = respuestaDetalle.getPorcentajeAceptadoIps();
        }
        
        respuestaDetalle.setPorcentajeAceptadoIps(porcentajeAceptadoIPS);
        respuestaDetalle.setPorcentajePagadoEps(porcentajePagadoEPS);
        
         BigDecimal ajuste ;
         BigDecimal valorAjuste = new BigDecimal("0.0");
        //se calcula porcentaje(ips,eps)  con base al valor pendiente de cada detalle
        if( porcentajePagadoEPS != null ){
            BigDecimal promedio = porcentajePagadoEPS.divide(new  BigDecimal(100), 4, RoundingMode.CEILING);
            respuestaDetalle.setValorPagadoEps(promedio.multiply(valorPendientePagoDetalle).setScale(4, RoundingMode.HALF_UP));
            
            if( porcentajeAceptadoIPS != null ){
              BigDecimal promedioIps = porcentajeAceptadoIPS.divide(new  BigDecimal(100), 4, RoundingMode.CEILING);
              respuestaDetalle.setValorAceptadoIps( promedioIps.multiply(valorPendientePagoDetalle).setScale(4, RoundingMode.HALF_UP));
            } 
             
            if(!getMapAjuste().isEmpty()){
                boolean noHayAjusteAceptadoIps = true;
                if (getMapAjuste().get(TIPO_AJUSTE_EPS) != null) {
                    ajuste = respuestaDetalle.getValorPagadoEps().subtract(getMapAjuste().get(TIPO_AJUSTE_EPS));
                    respuestaDetalle.setValorPagadoEps(ajuste);
                    valorAjuste = getMapAjuste().get(TIPO_AJUSTE_EPS);
                }
                if (getMapAjuste().get(TIPO_AJUSTE_IPS) != null) {
                    ajuste = respuestaDetalle.getValorPagadoEps().add(getMapAjuste().get(TIPO_AJUSTE_IPS));
                    respuestaDetalle.setValorPagadoEps(ajuste);
                    valorAjuste = getMapAjuste().get(TIPO_AJUSTE_IPS);
                    noHayAjusteAceptadoIps = false;
                }
                if (getMapAjuste().get(TIPO_AJUSTE_EPS_MENOR) != null && noHayAjusteAceptadoIps) {
                    ajuste = respuestaDetalle.getValorPagadoEps().add(getMapAjuste().get(TIPO_AJUSTE_EPS_MENOR));
                    respuestaDetalle.setValorPagadoEps(ajuste);
                    valorAjuste = getMapAjuste().get(TIPO_AJUSTE_EPS_MENOR);
                }
                
            }  
        }
        if( porcentajeAceptadoIPS != null ){
            BigDecimal promedio = porcentajeAceptadoIPS.divide(new  BigDecimal(100), 4, RoundingMode.CEILING);
            respuestaDetalle.setValorAceptadoIps( promedio.multiply(valorPendientePagoDetalle).setScale(4, RoundingMode.HALF_UP));
      
            if (!getMapAjuste().isEmpty()) {
                boolean noHayAjusteAceptadoIps = true;
                if (getMapAjuste().get(TIPO_AJUSTE_EPS) != null) {
                    ajuste = respuestaDetalle.getValorAceptadoIps().add(getMapAjuste().get(TIPO_AJUSTE_EPS));
                    respuestaDetalle.setValorAceptadoIps(ajuste);
                    valorAjuste = getMapAjuste().get(TIPO_AJUSTE_EPS);
                    noHayAjusteAceptadoIps = false;
                }
                if (getMapAjuste().get(TIPO_AJUSTE_IPS) != null) {
                    ajuste = respuestaDetalle.getValorAceptadoIps().subtract(getMapAjuste().get(TIPO_AJUSTE_IPS));
                    respuestaDetalle.setValorAceptadoIps(ajuste);
                    valorAjuste = getMapAjuste().get(TIPO_AJUSTE_IPS);
                }
                if (getMapAjuste().get(TIPO_AJUSTE_IPS_MENOR) != null && noHayAjusteAceptadoIps) {
                    ajuste = respuestaDetalle.getValorAceptadoIps().add(getMapAjuste().get(TIPO_AJUSTE_IPS_MENOR));
                    respuestaDetalle.setValorAceptadoIps(ajuste);
                    valorAjuste = getMapAjuste().get(TIPO_AJUSTE_IPS_MENOR);
                }
            }
        }
        
        // Valor pagado = valor aceptado ips + valor pagado eps
         BigDecimal valorPagado = respuestaDetalle.getValorAceptadoIps().
                    add(respuestaDetalle.getValorPagadoEps()).setScale(4, RoundingMode.HALF_UP);
         respuestaDetalle.setValorPagado(valorPagado);
        
         //Valor pendiente = valor pendiente en detalle -  valor pagado(eps+ips)
         BigDecimal valorPendiente = valorPendientePagoDetalle.subtract(respuestaDetalle.getValorPagado())
                                     .setScale(4, RoundingMode.HALF_UP);
         
         
         if(valorPendiente.compareTo( new BigDecimal("0.0") ) < 0){
             BigDecimal deuda = valorPendiente.abs();
             if(valorAjuste.compareTo(new BigDecimal("0.0")) > 0 &&  valorAjuste.compareTo(deuda) >= 0 ){
                 valorPendiente = new BigDecimal("0.0");
             }
         }
         
         //para distribucion de valores 50% con decimales impares se equilibra a cero
         if(valorPendiente.equals(new BigDecimal("-0.0001"))){
            valorPendiente = new BigDecimal(BigInteger.ZERO);
         }
         respuestaDetalle.setValorPendiente(valorPendiente);
              
     }
     
    private void actualizarValorPendienteActualDetalles(CmDetalle detalle,
               CmGlosaRespuestaDetalle respuestaDetalle, CargaMasivaConciliacionBean bean) throws Exception{ 
            //MathContext mc  = new MathContext(4);
            BigDecimal valorPendienteActual = detalle.getValorPendienteActual() == null ? 
                                              new BigDecimal("0") : detalle.getValorPendienteActual();
            BigDecimal nuevoPendientaActual = valorPendienteActual.subtract(respuestaDetalle.getValorPagado())
                  .setScale(4, RoundingMode.HALF_UP);
            
            BigDecimal ajuste = new BigDecimal("0.0");
            
            if (!getMapAjuste().isEmpty()) {
               if(getMapAjuste().get(TIPO_AJUSTE_EPS) != null){
                  ajuste = getMapAjuste().get(TIPO_AJUSTE_EPS);
               }
               if (getMapAjuste().get(TIPO_AJUSTE_IPS) != null) {
                  ajuste = getMapAjuste().get(TIPO_AJUSTE_IPS);
               }
            }

            if (nuevoPendientaActual.compareTo(new BigDecimal("0.0")) < 0) {
                BigDecimal deuda = nuevoPendientaActual.abs();
                if (ajuste.compareTo(new BigDecimal("0.0")) > 0 && ajuste.compareTo(deuda) >= 0) {
                    nuevoPendientaActual = new BigDecimal("0.0");
                }
            }
            
            if(nuevoPendientaActual.equals(new BigDecimal("-0.0001"))){
              nuevoPendientaActual = new BigDecimal(BigInteger.ZERO);
            }
            detalle.setValorPendienteActual(nuevoPendientaActual);
            bean.auditoriaModificar(detalle);
            getCmDetalleRemoto().actualizar(detalle);
     }
   
    
    private void actualizarValorPendienteActualFactura(CmFactura factura,
                                                       CmGlosaRespuesta respuesta,
            CargaMasivaConciliacionBean bean) throws Exception {
        
        BigDecimal valorPendienteActual = factura.getValorPendienteActual() == null
                ? new BigDecimal("0") : factura.getValorPendienteActual();

        BigDecimal nuevoPendientaActual = valorPendienteActual.subtract(respuesta.getValorPagado())
                .setScale(4, RoundingMode.HALF_UP);
        
        if( nuevoPendientaActual.compareTo(new BigDecimal("0.1")) <= 0 && 
            nuevoPendientaActual.compareTo(new BigDecimal("0.0001")) >= 0){
            nuevoPendientaActual = new BigDecimal(BigInteger.ZERO);
        }
        if( nuevoPendientaActual.compareTo(new BigDecimal("0.1")) <= 0 && 
            nuevoPendientaActual.compareTo(new BigDecimal("-0.0001")) >= 0){
            nuevoPendientaActual = new BigDecimal(BigInteger.ZERO);
        }
        
        factura.setValorPendienteActual(nuevoPendientaActual);

        bean.auditoriaModificar(factura);
        getCmFacturaRemoto().actualizar(factura);
     }
        
    private void editar(CargaMasivaConciliacionBean bean) {
        try {
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(CargaMasivaConciliacionBean bean) {
        try {
            
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(CargaMasivaConciliacionBean bean) {
        try {
            
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(CargaMasivaConciliacionBean bean) {
        try {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:
                    break;
                case Url.ACCION_EDITAR:
                    //Estado
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
        }
    }

    @Override
    public void cargaInicial(CargaMasivaConciliacionBean bean) {
        try {

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void reporteConciliacion(CargaMasivaConciliacionBean bean){
        try {
            List<ReporteConciliacion> lista = getCmConciliacionRemoto().reporteConciliacionEnvioSapExitoso(bean.getReporteConciliacion().getId());
            bean.setListaReporteConciliacion(lista);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
     private void reporteErroresConciliacion(CargaMasivaConciliacionBean bean){
         ByteArrayOutputStream byteOutput = new ByteArrayOutputStream();
         try {
             Map<String, Object> filtro = new HashMap<>();
             filtro.put("cmSincronizacionesId", bean.getParamConsultaUtilitario().getParametroConsulta1());
             bean.getParamConsultaUtilitario().setFiltros(filtro);
             bean.getParamConsultaUtilitario().setRegistrosPagina(getCmSincronizacionPaqueteRemoto().consultarCantidadLista(bean.getParamConsultaUtilitario()));
             List<CmSincronizacionPaquete> paquetes = getCmSincronizacionPaqueteRemoto().consultarLista(bean.getParamConsultaUtilitario());

             Reporte reporte = new Reporte();
             SimpleDateFormat sdf = new SimpleDateFormat("YYYYMMddHHmmss");
             String postname = sdf.format(new Date());
             HSSFWorkbook libro = new HSSFWorkbook();
             Sheet hoja = libro.createSheet("Pagina " + 1);
             Row fila = hoja.createRow(0);
             
            int idConciliacionMasivo = bean.getObjeto().getIdConciliacionMasiva() == null
                         ? 0 : bean.getObjeto().getIdConciliacionMasiva();

             if (!paquetes.isEmpty()) {

                 String[] columns = {
                     "Consecutivo", "NITProveedor", "Tipo Documento", "Numero Documento", "Numero Radicado",
                     "Resultado", "Codigo Resultado"
                 };

                 int tam = columns.length;
                 for (int i = 0; i < tam; i++) {
                     fila.createCell(i).setCellValue(columns[i]);
                 }

                 int filaExcel = 1;
                 for (CmSincronizacionPaquete paquete : paquetes) {
                     if (paquete.getEstadoTransacion() != CmSincronizacionPaquete.ESTADO_TRANSACCION_TERMINADA_EXITOSA) {
                         String respuestaSap = new String(paquete.getJsonRespuesta());
                         boolean estructuraCorrecta = respuestaSap.contains("{");

                         if (estructuraCorrecta) {
                             JSONObject json = new JSONObject(respuestaSap);
                             if (json.has("facturas")) {
                                 JSONArray arrayAfiliado = (JSONArray) json.get("facturas");
                                 for (int fi = 0; fi < arrayAfiliado.length(); fi++) {
                                     JSONObject afiliado = arrayAfiliado.getJSONObject(fi);
                                     if (afiliado.has("codigoResultado") && !afiliado.getString("codigoResultado").equals("13")) {
                                         Row dataRow = hoja.createRow(filaExcel);
                                         dataRow.createCell(0).setCellValue(afiliado.getString("consecutivo"));
                                         dataRow.createCell(1).setCellValue(afiliado.getString("NITProveedor"));
                                         dataRow.createCell(2).setCellValue(afiliado.getString("tipodocumento"));
                                         dataRow.createCell(3).setCellValue(afiliado.getString("numeroDocumento"));
                                         dataRow.createCell(4).setCellValue(afiliado.getString("numeroRadicado"));
                                         dataRow.createCell(5).setCellValue(afiliado.getString("resultado"));
                                         dataRow.createCell(6).setCellValue(afiliado.getString("codigoResultado"));
                                         filaExcel++;
                                     }
                                 }
                             }
                         } else {
                             Row dataRow = hoja.createRow(filaExcel);
                             dataRow.createCell(0).setCellValue("El paquete " + paquete.getId() + " posee un error en su estructura :" + paquete.getJsonRespuestaStr());
                             filaExcel++;
                         }
                     }
                 }

                 libro.write(byteOutput);
                 reporte.setContenidoEnBytes(byteOutput.toByteArray());         
                 reporte.setNombreReporte("ErroresConciliacion_" + idConciliacionMasivo + "_" + postname + ".xls");
                 generarSalidaInforme(bean, reporte);
             } else {
                   Row dataRow = hoja.createRow(1);
                   dataRow.createCell(0).setCellValue("Ha ocurrido un error en la radicación "
                           + "y sincronización de la conciliación masiva de id : "+idConciliacionMasivo);
                   libro.write(byteOutput);
                   reporte.setContenidoEnBytes(byteOutput.toByteArray());
                   reporte.setNombreReporte("ErroresConciliacion_" + idConciliacionMasivo + "_" + postname + ".xls");
                   bean.addMensaje("No se han encontrado respuestas relacionadas.");
                   generarSalidaInforme(bean, reporte);      
             }
         } catch (Exception e) {
             bean.addError(e.getMessage());
         } finally {
             try {
                 byteOutput.close();
             } catch (IOException ex) {
                 bean.addError(ex.getMessage());
             }
         }
    
    }
    
    private boolean verificarBloqueoFacturas(CargaMasivaConciliacionBean bean) {
        boolean facturaPermitida = true;
        try {
            String usuarioGestiona = bean.getConexion().getUsuario().getUsuario() +
                    " (" + bean.getConexion().getUsuario().getNombre() + ")";
            List<String> listIdFacturasEncontradas = new ArrayList<>();
            for (CmFactura cmFactura : bean.getFacturasEncontradas()) {
                listIdFacturasEncontradas.add(String.valueOf(cmFactura.getId()));
            }
            String idsFacturas = String.join(",", listIdFacturasEncontradas);
            bean.getParamConsultaUtilitario().setParametroConsulta1(idsFacturas);
            bean.getParamConsultaUtilitario().setParametroConsulta2(usuarioGestiona);
            String facturasEncontradasBloqueadas = getCmFacturaRemoto().consultarFacturasBloquedas(bean.getParamConsultaUtilitario());
            bean.getParamConsultaUtilitario().setParametroConsulta1(null);
            bean.getParamConsultaUtilitario().setParametroConsulta2(null);
            if (facturasEncontradasBloqueadas != null && facturasEncontradasBloqueadas.length() > 0) {
                    bean.addError("Las siguentes facturas estan bloquedas por favor contacte administrador, "
                            + facturasEncontradasBloqueadas);
                    facturaPermitida = false;
            }
            
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
        return facturaPermitida;
    }
     
    private void registrarEjecucionSincronizacion( CargaMasivaConciliacionBean bean ) {
        try {

            CmConciliacion conciliacion = getCmConciliacionRemoto().consultar(bean.getObjeto().getIdConciliacionMasiva());       
            if (conciliacion != null) {
                if ( conciliacion.getEstadoProceso() == null || 
                     conciliacion.getEstadoProceso() != CmConciliacion.ESTADO_REGISTRADA) {
                    
                    CargaMasivaConciliacionBean copiaBean = (CargaMasivaConciliacionBean) bean.clone();
                    int numeroSincronizacionesAsociadas =  getCmSincronizacionRemoto().consultarCantidadPorConciliacion(bean.getObjeto().getIdConciliacionMasiva());
                   
                    if (numeroSincronizacionesAsociadas > 0) {
                        bean.addError("El identificador ya ha participado en proceso de envío a Sap.");
                    }else{
                        
                        int numeroFacturasAsociadas = getCmGlosaRespuestaRemoto().consultarCantidadPorConciliacion(bean.getObjeto().getIdConciliacionMasiva());
                        CmConciliacion obj = getCmConciliacionRemoto().consultar(bean.getObjeto().getIdConciliacionMasiva());
                        if (obj != null) {
                            obj.setCantidadFacturas(numeroFacturasAsociadas);
                            obj.setEstadoProceso(CmConciliacion.ESTADO_EN_PROCESO);
                            getCmConciliacionRemoto().actualizar(obj);
                        }     
                        EjecucionRegistroTablasSincronizacionHilo ejecucionRegistroHilo = new EjecucionRegistroTablasSincronizacionHilo(copiaBean);
                        ejecucionRegistroHilo.start();
                        bean.addMensaje("Se ha lanzado el proceso de manera exitosa.");
                    }      
                } else {
                    if (conciliacion.getEstadoProceso() == CmConciliacion.ESTADO_REGISTRADA) {
                       bean.addError("El identificador ya sido procesado en el registro de encabezados sincronizados.");
                    }
                }
            } else {
                bean.addError("El identificador de conciliación masiva no existe, por favor verifique.");
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void generarSalidaInforme(CargaMasivaConciliacionBean bean, Reporte reporte) {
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
      
    private void verEncabezados(CargaMasivaConciliacionBean bean) {
        try {
            bean.getParamConsultaSincEncabezado().setParametroConsulta1(bean.getObjeto().getIdRadicado());
            bean.getParamConsultaSincEncabezado().setCantidadRegistros(getCmSincronizacionEncabezadoRemoto().consultarCantidadLista(bean.getParamConsultaSincEncabezado()));
            bean.setRegistrosSincEncabezado(getCmSincronizacionEncabezadoRemoto().consultarLista(bean.getParamConsultaSincEncabezado()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
     
    private void verCuentasContables(CargaMasivaConciliacionBean bean) {
        try {
            bean.getParamConsultaSincDetalle().setCantidadRegistros(getCmSincronizacionDetalleRemoto().consultarCantidadLista(bean.getParamConsultaSincDetalle()));
            bean.setRegistrosSincDetalle(getCmSincronizacionDetalleRemoto().consultarLista(bean.getParamConsultaSincDetalle()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
}
