package com.saviasaludeps.intrasavia.dominio.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

public class AsegPortabilidad extends Auditoria {

    public static final int ESTADO_EN_TRAMITE = 1;
    public static final int ESTADO_APROBADA = 2;
    public static final int ESTADO_RECHAZADA = 3;
    public static final int ESTADO_CANCELADA_USUARIO = 4;
    public static final int ESTADO_FINALIZADA = 5;
    
    public static final int TIPO_OCASIONAL = 1;
    public static final int TIPO_TEMPORTAL = 2;
    public static final int TIPO_PERMANENTE = 3;
    
    public static final int ORIGEN_CORREO_ELECTRONICO = 1;
    public static final int ORIGEN_TELEFOO = 2;
    public static final int ORIGEN_PAGINA_WEB = 3;
    public static final int ORIGEN_SOLICITUD_PERSONAL = 4;

    private Integer id;
    private Date periodoInicial;
    private Date periodoFinal;
    private int origenSolicitud;
    private int tipoPortabilidad;
    private int estadoPortabilidad;
    private String direccion;
    private String telefonoContacto;
    private String telefonoContacto2;
    private String observacionUsuario;
    private String observacionAseguramiento;
    private Date fechaSolicitudCancelacion;
    private Date fechaCancelacion;
    private String usuarioCancela;
    private String observacionCancelacion;
    private AsegAfiliado asegAfiliado;
    private CntPrestadorSede cntPrestadorSede;
    private Ubicacion ubicacion;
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

    public AsegPortabilidad(Integer id, Date periodoInicial, Date periodoFinal, int origenSolicitud, int tipoPortabilidad, int estadoPortabilidad, String direccion, String telefonoContacto, String telefonoContacto2) {
        this.id = id;
        this.periodoInicial = periodoInicial;
        this.periodoFinal = periodoFinal;
        this.origenSolicitud = origenSolicitud;
        this.tipoPortabilidad = tipoPortabilidad;
        this.estadoPortabilidad = estadoPortabilidad;
        this.direccion = direccion;
        this.telefonoContacto = telefonoContacto;
        this.telefonoContacto2 = telefonoContacto2;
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

    public int getOrigenSolicitud() {
        return origenSolicitud;
    }
    
    public String getOrigenSolicitudStr() {
        switch (origenSolicitud){
            case ORIGEN_CORREO_ELECTRONICO:
                return "Correo Electrónico";
            case ORIGEN_TELEFOO:
                return "Teléfono";
            case ORIGEN_PAGINA_WEB:
                return "Página Web";
            case ORIGEN_SOLICITUD_PERSONAL:
                return "Solicitud Personal";
            default:
                return "";
        }
    }

    public void setOrigenSolicitud(int origenSolicitud) {
        this.origenSolicitud = origenSolicitud;
    }

    public int getTipoPortabilidad() {
        return tipoPortabilidad;
    }

    public void setTipoPortabilidad(int tipoPortabilidad) {
        this.tipoPortabilidad = tipoPortabilidad;
    }

    public int getEstadoPortabilidad() {
        return estadoPortabilidad;
    }

    public String getEstadoPortabilidadStr() {
        String str;
        switch (getEstadoPortabilidad()) {
            case AsegPortabilidad.ESTADO_EN_TRAMITE:
                str = "En Trámite";
                break;
            case AsegPortabilidad.ESTADO_APROBADA:
                str = "Aprobada";
                break;
            case AsegPortabilidad.ESTADO_RECHAZADA:
                str = "Rechazada";
                break;
            case AsegPortabilidad.ESTADO_CANCELADA_USUARIO:
                str = "Cancelada x Usuario";
                break;
            case AsegPortabilidad.ESTADO_FINALIZADA:
                str = "Finalizada";
                break;
            default:
                str = "";
                break;
        }
        return str;
    }

    public void setEstadoPortabilidad(int estadoPortabilidad) {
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

    public AsegAfiliado getAsegAfiliado() {
        return asegAfiliado;
    }

    public void setAsegAfiliado(AsegAfiliado asegAfiliado) {
        this.asegAfiliado = asegAfiliado;
    }

    public CntPrestadorSede getCntPrestadorSede() {
        return cntPrestadorSede;
    }

    public void setCntPrestadorSede(CntPrestadorSede cntPrestadorSede) {
        this.cntPrestadorSede = cntPrestadorSede;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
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
    public String toString() {
        return "AsegPortabilidad{" + "id=" + id + ", periodoInicial=" + periodoInicial + ", periodoFinal=" + periodoFinal + ", origenSolicitud=" + origenSolicitud + ", tipoPortabilidad=" + tipoPortabilidad + ", estadoPortabilidad=" + estadoPortabilidad + ", direccion=" + direccion + ", telefonoContacto=" + telefonoContacto + ", telefonoContacto2=" + telefonoContacto2 + ", observacionUsuario=" + observacionUsuario + ", observacionAseguramiento=" + observacionAseguramiento + ", fechaSolicitudCancelacion=" + fechaSolicitudCancelacion + ", fechaCancelacion=" + fechaCancelacion + ", usuarioCancela=" + usuarioCancela + ", observacionCancelacion=" + observacionCancelacion + ", asegAfiliado=" + asegAfiliado + ", cntPrestadorSede=" + cntPrestadorSede + ", ubicacion=" + ubicacion + '}';
    }

}
