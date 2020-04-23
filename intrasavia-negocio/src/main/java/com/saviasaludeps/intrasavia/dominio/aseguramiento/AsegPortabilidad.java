/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

/**
 *
 * @author jyperez
 */
public class AsegPortabilidad extends Auditoria {

    public static final int ESTADO_EN_TRAMITE = 1;
    public static final int ESTADO_APROBADA = 2;
    public static final int ESTADO_RECHAZADA = 3;
    public static final int ESTADO_CANCELADA_USUARIO = 4;
    public static final int ESTADO_FINALIZADA = 5;
    public static final String TIPO_TRANSITORIA = "1";
    public static final String TIPO_TEMPORTAL = "2";
    public static final String TIPO_PERMANENTE = "3";
    public static final String ORIGEN_PAGINA_WEB = "pagina web";
    public static final String ORIGEN_MAIL = "mail";
    public static final String ORIGEN_PERSONAL = "personal";
    public static final String ORIGEN_TELEFONICA = "telefonica";

    private Integer id;
    private Date periodoInicial;
    private Date periodoFinal;
    private String origenSolicitud;
    private String tipoPortabilidad;
    private String estadoPortabilidad;
    private String direccion;
    private String telefonoContacto;
    private String telefonoContacto2;
    private String observacionUsuario;
    private String observacionAseguramiento;
    private Date fechaSolicitudCancelacion;
    private Date fechaCancelacion;
    private String usuarioCancela;
    private String observacionCancelacion;
    private String usuarioCrea;
    private Date fechaHoraCrea;
    private String terminalCrea;
    private String usuarioModifica;
    private Date fechaHoraModifica;
    private String terminalModifica;
    private AsegAfiliados asegAfiliadosId;
    private CntPrestadorSedes cntPrestadorSedesId;
    private Ubicacion ubicacionesId;

    // Campos para Manejo de Dirección
    private String direccionVia;
    private String direccionNro;
    private String direccionOrd1;
    private String direccionOrientacion;
    private String direccionPlaca1;
    private String direccionOrd2;
    private String direccionPlaca2;
    private String direccionDescripcion;

    public AsegPortabilidad() {
    }

    public AsegPortabilidad(Integer id) {
        this.id = id;
    }

    public AsegPortabilidad(Integer id, Date periodoInicial, Date periodoFinal, String origenSolicitud, String tipoPortabilidad, String estadoPortabilidad, String direccion, String telefonoContacto, String telefonoContacto2, String usuarioCrea, Date fechaHoraCrea, String terminalCrea) {
        this.id = id;
        this.periodoInicial = periodoInicial;
        this.periodoFinal = periodoFinal;
        this.origenSolicitud = origenSolicitud;
        this.tipoPortabilidad = tipoPortabilidad;
        this.estadoPortabilidad = estadoPortabilidad;
        this.direccion = direccion;
        this.telefonoContacto = telefonoContacto;
        this.telefonoContacto2 = telefonoContacto2;
        this.usuarioCrea = usuarioCrea;
        this.fechaHoraCrea = fechaHoraCrea;
        this.terminalCrea = terminalCrea;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getPeriodoInicial() {
        return periodoInicial;
    }

    public void setPeriodoInicial(Date periodoInicial) {
        this.periodoInicial = periodoInicial;
    }

    public Date getPeriodoFinal() {
        return periodoFinal;
    }

    public void setPeriodoFinal(Date periodoFinal) {
        this.periodoFinal = periodoFinal;
    }

    public String getOrigenSolicitud() {
        return origenSolicitud;
    }

    public void setOrigenSolicitud(String origenSolicitud) {
        this.origenSolicitud = origenSolicitud;
    }

    public String getTipoPortabilidad() {
        return tipoPortabilidad;
    }

    public void setTipoPortabilidad(String tipoPortabilidad) {
        this.tipoPortabilidad = tipoPortabilidad;
    }

    public String getEstadoPortabilidad() {
        return estadoPortabilidad;
    }

    public void setEstadoPortabilidad(String estadoPortabilidad) {
        this.estadoPortabilidad = estadoPortabilidad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public String getTelefonoContacto2() {
        return telefonoContacto2;
    }

    public void setTelefonoContacto2(String telefonoContacto2) {
        this.telefonoContacto2 = telefonoContacto2;
    }

    public String getObservacionUsuario() {
        return observacionUsuario;
    }

    public void setObservacionUsuario(String observacionUsuario) {
        this.observacionUsuario = observacionUsuario;
    }

    public String getObservacionAseguramiento() {
        return observacionAseguramiento;
    }

    public void setObservacionAseguramiento(String observacionAseguramiento) {
        this.observacionAseguramiento = observacionAseguramiento;
    }

    public Date getFechaSolicitudCancelacion() {
        return fechaSolicitudCancelacion;
    }

    public void setFechaSolicitudCancelacion(Date fechaSolicitudCancelacion) {
        this.fechaSolicitudCancelacion = fechaSolicitudCancelacion;
    }

    public Date getFechaCancelacion() {
        return fechaCancelacion;
    }

    public void setFechaCancelacion(Date fechaCancelacion) {
        this.fechaCancelacion = fechaCancelacion;
    }

    public String getUsuarioCancela() {
        return usuarioCancela;
    }

    public void setUsuarioCancela(String usuarioCancela) {
        this.usuarioCancela = usuarioCancela;
    }

    public String getObservacionCancelacion() {
        return observacionCancelacion;
    }

    public void setObservacionCancelacion(String observacionCancelacion) {
        this.observacionCancelacion = observacionCancelacion;
    }

    @Override
    public String getUsuarioCrea() {
        return usuarioCrea;
    }

    @Override
    public void setUsuarioCrea(String usuarioCrea) {
        this.usuarioCrea = usuarioCrea;
    }

    @Override
    public Date getFechaHoraCrea() {
        return fechaHoraCrea;
    }

    @Override
    public void setFechaHoraCrea(Date fechaHoraCrea) {
        this.fechaHoraCrea = fechaHoraCrea;
    }

    @Override
    public String getTerminalCrea() {
        return terminalCrea;
    }

    @Override
    public void setTerminalCrea(String terminalCrea) {
        this.terminalCrea = terminalCrea;
    }

    @Override
    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    @Override
    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    @Override
    public Date getFechaHoraModifica() {
        return fechaHoraModifica;
    }

    @Override
    public void setFechaHoraModifica(Date fechaHoraModifica) {
        this.fechaHoraModifica = fechaHoraModifica;
    }

    @Override
    public String getTerminalModifica() {
        return terminalModifica;
    }

    @Override
    public void setTerminalModifica(String terminalModifica) {
        this.terminalModifica = terminalModifica;
    }

    public AsegAfiliados getAsegAfiliadosId() {
        return asegAfiliadosId;
    }

    public void setAsegAfiliadosId(AsegAfiliados asegAfiliadosId) {
        this.asegAfiliadosId = asegAfiliadosId;
    }

    public CntPrestadorSedes getCntPrestadorSedesId() {
        return cntPrestadorSedesId;
    }

    public void setCntPrestadorSedesId(CntPrestadorSedes cntPrestadorSedesId) {
        this.cntPrestadorSedesId = cntPrestadorSedesId;
    }

    public Ubicacion getUbicacionesId() {
        return ubicacionesId;
    }

    public void setUbicacionesId(Ubicacion ubicacionesId) {
        this.ubicacionesId = ubicacionesId;
    }

    public String getDireccionVia() {
        return direccionVia;
    }

    public void setDireccionVia(String direccionVia) {
        this.direccionVia = direccionVia;
    }

    public String getDireccionNro() {
        return direccionNro;
    }

    public void setDireccionNro(String direccionNro) {
        this.direccionNro = direccionNro;
    }

    public String getDireccionOrd1() {
        return direccionOrd1;
    }

    public void setDireccionOrd1(String direccionOrd1) {
        this.direccionOrd1 = direccionOrd1;
    }

    public String getDireccionOrientacion() {
        return direccionOrientacion;
    }

    public void setDireccionOrientacion(String direccionOrientacion) {
        this.direccionOrientacion = direccionOrientacion;
    }

    public String getDireccionPlaca1() {
        return direccionPlaca1;
    }

    public void setDireccionPlaca1(String direccionPlaca1) {
        this.direccionPlaca1 = direccionPlaca1;
    }

    public String getDireccionOrd2() {
        return direccionOrd2;
    }

    public void setDireccionOrd2(String direccionOrd2) {
        this.direccionOrd2 = direccionOrd2;
    }

    public String getDireccionPlaca2() {
        return direccionPlaca2;
    }

    public void setDireccionPlaca2(String direccionPlaca2) {
        this.direccionPlaca2 = direccionPlaca2;
    }

    public String getDireccionDescripcion() {
        return direccionDescripcion;
    }

    public void setDireccionDescripcion(String direccionDescripcion) {
        this.direccionDescripcion = direccionDescripcion;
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
        if (!(object instanceof AsegPortabilidad)) {
            return false;
        }
        AsegPortabilidad other = (AsegPortabilidad) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.ejb.entidades.AsegPortabilidad[ id=" + id + " ]";
    }

}
