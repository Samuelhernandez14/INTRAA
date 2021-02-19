/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.cuentamedica.conciliacion;

import com.saviasaludeps.intrasavia.dominio.administracion.Empresa;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 *
 * @author rpalacios
 */
public class CmFactura extends Auditoria implements Cloneable{

    private Integer id;
    private int numeroRadicado;
    private String nit;
    private String ips;
    private String numeroFacturado;
    private Date fechaRadicacion;
    private Date fechaPrestacion;
    private String tipoContrato;
    private String regimen;
    private BigDecimal valorFactura;
    private String estadoFactura;
    private boolean multiUsuario;
    private BigDecimal valorInicialGlosa;
    private List<CmGlosaRespuesta> listaGlosaRespuesta;
    private List<CmGlosa> listaCmGlosas;
    private List<CmDetalle> listaCmDetalles;
    private String documentoMonoUsuario;
    private String nombreMonoUsuario;
    private CmGlosaRespuestaDetalle cmGlosaRespuestaDetalle;
    private BigDecimal valorPendienteActual;
    private String usuarioGestiona;
    private Empresa empresa;
    private CntPrestador CntPrestador;
    private BigDecimal valorPagadoEPS;
    private BigDecimal porcentajePagadoEPS;
    private BigDecimal valorAceptadoIPS;
    private BigDecimal porcentajeAceptadoIPS;
    private boolean estadoRespuestaConciliada;
    private int  tipoRespuesta;
    private String tipoRespuestaStr;
    private String observacion;
    private int tipoAuditoria;
    private Date fechaVencimiento;
    private Date fechaMarcacion;
    private int marcacion;
    private int cantidadProcesosEjecutados;
    
    public static final int ID_PRESTADOR_DEFECTO = 1;
    public static final int TAMANIO_OBSERVACION = 20;  
    public static final int TIPO_CALCULO_CONCILIACION_IND = 1;
    public static final int TIPO_CALCULO_CONCILIACION_MAS = 2;
    public static final int TIPO_CALCULO_CONCILIACION_CON = 3;
    public static final int TIPO_AUDITORIA_SIN_AUDITORIA = 0;
    public static final int TIPO_AUDITORIA_TECNICA    = 1;
    public static final int TIPO_AUDITORIA_MEDICA     = 2;
    public static final int TIPO_AUDITORIA_PARA_PAGO  = 3;
    public static final int TIPO_BLOQUEO_GLOSA  = 1;
    public static final int MAXIMO_PROCESOS_EJECUTADOS  = 2;
     
    private int tipoCalculoConciliacion;
    private boolean bloqueda;
    private int numeroLineaArchivo;
    private String historialProceso;
    
    public CmFactura() {
    }

    public CmFactura(Integer id) {
        this.id = id;
    }
    
     @Override
    public Object clone()throws CloneNotSupportedException{  
        CmFactura clone;
           try {
              clone = (CmFactura)super.clone(); 
           }
           catch (CloneNotSupportedException e) {
               throw new Error("Error al clonar objeto CmFactura");
           }
	 return clone;
    }
    
    public CmFactura(Integer id, String estadoFactura, int numeroRadicado, String nit, String ips) {
        this.id = id;
        this.estadoFactura = estadoFactura;
        this.numeroRadicado = numeroRadicado;
        this.nit = nit;
        this.ips = ips;
    }
    
    public CmFactura(Integer id, String estadoFactura, int numeroRadicado, String nit, String ips, String regimen, Date fechaRadicacion, Date fechaPrestacion) {
        this.id = id;
        this.estadoFactura = estadoFactura;
        this.numeroRadicado = numeroRadicado;
        this.nit = nit;
        this.ips = ips;
        this.regimen = regimen;
        this.fechaRadicacion = fechaRadicacion;
        this.fechaPrestacion = fechaPrestacion;
    }

    public CmFactura(Integer id, int numeroRadicado, String nit, String ips, String numeroFacturado, Date fechaRadicacion, Date fechaPrestacion, String tipoContrato, String regimen, BigDecimal valorFactura, String estadoFactura, boolean multiUsuario, BigDecimal valorInicialGlosa) {
        this.id = id;
        this.numeroRadicado = numeroRadicado;
        this.nit = nit;
        this.ips = ips;
        this.numeroFacturado = numeroFacturado;
        this.fechaRadicacion = fechaRadicacion;
        this.fechaPrestacion = fechaPrestacion;
        this.tipoContrato = tipoContrato;
        this.regimen = regimen;
        this.valorFactura = valorFactura;
        this.estadoFactura = estadoFactura;
        this.multiUsuario = multiUsuario;
        this.valorInicialGlosa = valorInicialGlosa;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getNumeroRadicado() {
        return numeroRadicado;
    }

    public void setNumeroRadicado(int numeroRadicado) {
        this.numeroRadicado = numeroRadicado;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getIps() {
        return ips;
    }

    public void setIps(String ips) {
        this.ips = ips;
    }

    public String getNumeroFacturado() {
        return numeroFacturado;
    }

    public void setNumeroFacturado(String numeroFacturado) {
        this.numeroFacturado = numeroFacturado;
    }

    public Date getFechaRadicacion() {
        return fechaRadicacion;
    }

    public void setFechaRadicacion(Date fechaRadicacion) {
        this.fechaRadicacion = fechaRadicacion;
    }

    public Date getFechaPrestacion() {
        return fechaPrestacion;
    }

    public void setFechaPrestacion(Date fechaPrestacion) {
        this.fechaPrestacion = fechaPrestacion;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        this.regimen = regimen;
    }

    public BigDecimal getValorFactura() {
        return valorFactura;
    }

    public void setValorFactura(BigDecimal valorFactura) {
        this.valorFactura = valorFactura;
    }

    public String getEstadoFactura() {
        return estadoFactura;
    }

    public void setEstadoFactura(String estadoFactura) {
        this.estadoFactura = estadoFactura;
    }

    public boolean isMultiUsuario() {
        return multiUsuario;
    }

    public void setMultiUsuario(boolean multiUsuario) {
        this.multiUsuario = multiUsuario;
    }

    public BigDecimal getValorInicialGlosa() {
        return valorInicialGlosa;
    }

    public void setValorInicialGlosa(BigDecimal valorInicialGlosa) {
        this.valorInicialGlosa = valorInicialGlosa;
    }

    public List<CmGlosaRespuesta> getListaGlosaRespuesta() {
        return listaGlosaRespuesta;
    }

    public void setListaGlosaRespuesta(List<CmGlosaRespuesta> listaGlosaRespuesta) {
        this.listaGlosaRespuesta = listaGlosaRespuesta;
    }

    public BigDecimal getValorPendienteActual() {
        return valorPendienteActual;
    }

    public void setValorPendienteActual(BigDecimal valorPendienteActual) {
        this.valorPendienteActual = valorPendienteActual;
    }

    public String getUsuarioGestiona() {
        return usuarioGestiona;
    }

    public void setUsuarioGestiona(String usuarioGestiona) {
        this.usuarioGestiona = usuarioGestiona;
    }
    
    public List<CmGlosa> getListaCmGlosas() {
        return listaCmGlosas;
    }

    public void setListaCmGlosas(List<CmGlosa> listaCmGlosas) {
        this.listaCmGlosas = listaCmGlosas;
    }

    public List<CmDetalle> getListaCmDetalles() {
        return listaCmDetalles;
    }

    public void setListaCmDetalles(List<CmDetalle> listaCmDetalles) {
        this.listaCmDetalles = listaCmDetalles;
    }

    public String getDocumentoMonoUsuario() {
        return documentoMonoUsuario;
    }

    public void setDocumentoMonoUsuario(String documentoMonoUsuario) {
        this.documentoMonoUsuario = documentoMonoUsuario;
    }

    public String getNombreMonoUsuario() {
        return nombreMonoUsuario;
    }

    public boolean isEstadoRespuestaConciliada() {
        if( getTipoRespuesta() > 0 &&
            CmGlosaRespuesta.TIPO_RESPUESTA_CONCILIACION == getTipoRespuesta()){
            estadoRespuestaConciliada = true;
        }
        return estadoRespuestaConciliada;
    }

    public void setEstadoRespuestaConciliada(boolean estadoRespuestaConciliada) {
        this.estadoRespuestaConciliada = estadoRespuestaConciliada;
    }
    

    public void setNombreMonoUsuario(String nombreMonoUsuario) {
        this.nombreMonoUsuario = nombreMonoUsuario;
    }

    public CmGlosaRespuestaDetalle getCmGlosaRespuestaDetalle() {
        if (cmGlosaRespuestaDetalle == null) {
            cmGlosaRespuestaDetalle = new CmGlosaRespuestaDetalle();
        }
        return cmGlosaRespuestaDetalle;
    }

    public void setCmGlosaRespuestaDetalle(CmGlosaRespuestaDetalle cmGlosaRespuestaDetalle) {
        this.cmGlosaRespuestaDetalle = cmGlosaRespuestaDetalle;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    public CntPrestador getCntPrestador() {
        return CntPrestador;
    }

    public void setCntPrestador(CntPrestador CntPrestador) {
        this.CntPrestador = CntPrestador;
    }

    public BigDecimal getValorPagadoEPS() {
        return valorPagadoEPS;
    }

    public void setValorPagadoEPS(BigDecimal valorPagadoEPS) {
        this.valorPagadoEPS = valorPagadoEPS;
    }

    public BigDecimal getPorcentajePagadoEPS() {
        return porcentajePagadoEPS;
    }

    public void setPorcentajePagadoEPS(BigDecimal porcentajePagadoEPS) {
        this.porcentajePagadoEPS = porcentajePagadoEPS;
    }

    public BigDecimal getValorAceptadoIPS() {
        return valorAceptadoIPS;
    }

    public void setValorAceptadoIPS(BigDecimal valorAceptadoIPS) {
        this.valorAceptadoIPS = valorAceptadoIPS;
    }

    public BigDecimal getPorcentajeAceptadoIPS() {
        return porcentajeAceptadoIPS;
    }

    public void setPorcentajeAceptadoIPS(BigDecimal porcentajeAceptadoIPS) {
        this.porcentajeAceptadoIPS = porcentajeAceptadoIPS;
    }

    public int getTipoRespuesta() {
        return tipoRespuesta;
    }

    public void setTipoRespuesta(int tipoRespuesta) {
        this.tipoRespuesta = tipoRespuesta;
    }

    public int getNumeroLineaArchivo() {
        return numeroLineaArchivo;
    }

    public void setNumeroLineaArchivo(int numeroLineaArchivo) {
        this.numeroLineaArchivo = numeroLineaArchivo;
    }

    public String getTipoRespuestaStr() {
        if (getTipoRespuesta() >= 0) {
            CmGlosaRespuesta respuesta = new CmGlosaRespuesta();
            respuesta.setTipoRespuesta(getTipoRespuesta());
            tipoRespuestaStr = respuesta.getTipoRespuestaStr();
        }
        return tipoRespuestaStr;
    }

    public void setTipoRespuestaStr(String tipoRespuestaStr) {
        this.tipoRespuestaStr = tipoRespuestaStr;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
    public String getObservacionCorto() {
        if (observacion != null && observacion.length() >= TAMANIO_OBSERVACION) {
            return observacion.substring(0, TAMANIO_OBSERVACION) + "...   ";
        } else {
            return observacion;
        } 
    }

    public int getTipoCalculoConciliacion() {
        return tipoCalculoConciliacion;
    }

    public void setTipoCalculoConciliacion(int tipoCalculoConciliacion) {
        this.tipoCalculoConciliacion = tipoCalculoConciliacion;
    }
    
    public String getMultiUsuarioStr(){
       return this.isMultiUsuario() ? "Si" : "No";
    }
      
    public String getTipoAuditoriaStr() {
        switch (tipoAuditoria) {
            case TIPO_AUDITORIA_SIN_AUDITORIA:
                return "Sin auditoría";
            case TIPO_AUDITORIA_TECNICA:
                return "Técnica";
            case TIPO_AUDITORIA_MEDICA:
                return "Médica";
            case TIPO_AUDITORIA_PARA_PAGO:
                return "Para pago";
            default:
                return "";
        }
    }

    public int getTipoAuditoria() {
        return tipoAuditoria;
    }

    public void setTipoAuditoria(int tipoAuditoria) {
        this.tipoAuditoria = tipoAuditoria;
    }

    public boolean isBloqueda() {
        if(CmFactura.TIPO_BLOQUEO_GLOSA == getMarcacion()){
            bloqueda = true;
        }
        return bloqueda;
    }

    public void setBloqueda(boolean bloqueda) {
        this.bloqueda = bloqueda;
    }    

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public Date getFechaMarcacion() {
        return fechaMarcacion;
    }

    public void setFechaMarcacion(Date fechaMarcacion) {
        this.fechaMarcacion = fechaMarcacion;
    }

    public int getMarcacion() {
        return marcacion;
    }

    public void setMarcacion(int marcacion) {
        this.marcacion = marcacion;
    }

    public String getHistorialProceso() {
        return historialProceso;
    }

    public void setHistorialProceso(String historialProceso) {
        this.historialProceso = historialProceso;
    }

    public int getCantidadProcesosEjecutados() {
        return cantidadProcesosEjecutados;
    }

    public void setCantidadProcesosEjecutados(int cantidadProcesosEjecutados) {
        this.cantidadProcesosEjecutados = cantidadProcesosEjecutados;
    }
    
    public boolean getMaximoProcesosRegistrados(){
       return this.getCantidadProcesosEjecutados() > MAXIMO_PROCESOS_EJECUTADOS;
    }
    
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmFactura)) {
            return false;
        }
        CmFactura other = (CmFactura) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CmFactura{" + "id=" + id + ", numeroRadicado=" + numeroRadicado + ", nit=" + nit + ", ips=" + ips + ", numeroFacturado=" + numeroFacturado + ", fechaRadicacion=" + fechaRadicacion + ", fechaPrestacion=" + fechaPrestacion + ", tipoContrato=" + tipoContrato + ", regimen=" + regimen + ", valorFactura=" + valorFactura + ", estadoFactura=" + estadoFactura + ", multiUsuario=" + multiUsuario + ", valorInicialGlosa=" + valorInicialGlosa + ", listaGlosaRespuesta=" + listaGlosaRespuesta + ", listaCmGlosas=" + listaCmGlosas + ", listaCmDetalles=" + listaCmDetalles + ", documentoMonoUsuario=" + documentoMonoUsuario + ", nombreMonoUsuario=" + nombreMonoUsuario + ", cmGlosaRespuestaDetalle=" + cmGlosaRespuestaDetalle + ", valorPendienteActual=" + valorPendienteActual + ", usuarioGestiona=" + usuarioGestiona + ", empresa=" + empresa + ", CntPrestador=" + CntPrestador + '}';
    }

  
}
