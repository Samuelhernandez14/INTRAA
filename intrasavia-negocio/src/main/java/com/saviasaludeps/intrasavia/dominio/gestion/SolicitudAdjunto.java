package com.saviasaludeps.intrasavia.dominio.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.InputStream;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SolicitudAdjunto extends Auditoria implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer id;
    private int maeTipoAdjunto;
    private String archivo;
    private String ruta;
    private String usuarioCrea;
    private String terminalCrea;
    private Date fechaHoraCrea;
    private SolicitudHistorico solicitudHistoricos;
    private Solicitud solicitud;
    private Integer idInsertar;
    private String tipo;
    private String nombre;
    private transient InputStream inputStream;
    
    public SolicitudAdjunto() {
    }

    public SolicitudAdjunto(Integer id) {
        this.id = id;
    }

    public SolicitudAdjunto(Integer id, int maeTipoAdjunto, String archivo, String ruta, String usuarioCrea, String terminalCrea, Date fechaHoraCrea) {
        this.id = id;
        this.maeTipoAdjunto = maeTipoAdjunto;
        this.archivo = archivo;
        this.ruta = ruta;
        this.usuarioCrea = usuarioCrea;
        this.terminalCrea = terminalCrea;
        this.fechaHoraCrea = fechaHoraCrea;
    }
    
    public SolicitudAdjunto(String nombre, String ruta, InputStream inputStream) {
        this.nombre = nombre;
        this.ruta = ruta;
        this.inputStream = inputStream;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getMaeTipoAdjunto() {
        return maeTipoAdjunto;
    }

    public void setMaeTipoAdjunto(int maeTipoAdjunto) {
        this.maeTipoAdjunto = maeTipoAdjunto;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    public String getTerminalCrea() {
        return terminalCrea;
    }

    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    public SolicitudHistorico getSolicitudHistoricos() {
        return solicitudHistoricos;
    }

    public void setSolicitudHistoricos(SolicitudHistorico solicitudHistoricos) {
        this.solicitudHistoricos = solicitudHistoricos;
    }

    public Solicitud getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(Solicitud solicitud) {
        this.solicitud = solicitud;
    }

    public Integer getIdInsertar() {
        return idInsertar;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    public String getGenerarArchivo() {
       SimpleDateFormat df = new SimpleDateFormat("YYYYMMddHHmmss");
       int indiceExtension = getNombre().lastIndexOf(".");
       String ext = getNombre().substring(indiceExtension, getNombre().length());
       archivo = "solicitud_" + getSolicitud().getId() + "_" + getIdInsertar() + "_" + df.format(getFechaHoraCrea()) + ext;
       return archivo;
   }

    public void setIdInsertar(Integer idInsertar) {
        this.idInsertar = idInsertar;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public InputStream getInputStream() {
        return inputStream;
    }

    public void setInputStream(InputStream inputStream) {
        this.inputStream = inputStream;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof SolicitudAdjunto)) {
            return false;
        }
        SolicitudAdjunto other = (SolicitudAdjunto) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "SolicitudAdjuntos{" + "id=" + id + ", maeTipoAdjunto=" + maeTipoAdjunto + ", archivo=" + archivo + ", ruta=" + ruta + ", usuarioCrea=" + usuarioCrea + ", terminalCrea=" + terminalCrea + ", fechaHoraCrea=" + fechaHoraCrea + ", solicitudHistoricos=" + solicitudHistoricos + ", solicitud=" + solicitud + '}';
    }

}
