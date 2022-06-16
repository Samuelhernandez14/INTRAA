/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.administracion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.List;

/**
 *
 * @author sgiraldov
 */
public class GnMaestroTipo extends Auditoria  {
    
    //General
    public static final String GN_NINGUNO = "00";
    public static final String GN_SEXO = "01";
    public static final String GN_TIPO_DOCUMENTO = "02";

    //Registros
    public static final String REG_CARGO = "03";
    public static final String REG_TIPO_PERSONA = "04";
    public static final String REG_TIPO_SISTEMA = "05";
    public static final String REG_TIPO_HISTORICO_PERSONA = "06";
    public static final String REG_TIPO_AREA = "10";
    public static final String REG_SEDES = "35";
    public static final String REG_ESTADO_PERSONA = "36";

    //Financiero
    public static final String FI_TIPO_ORDEN = "07";
    public static final String FI_TIPO_ACTA = "08";
    public static final String FI_UNIDAD_MEDIDA = "09";

    //Recobros tutelas
    public static final String REC_TUT_AMBITO = "11";
    public static final String REC_TUT_TECNOLOGIA = "12";
    public static final String REC_TUT_FALLO_PLATAFORMA = "13";
    public static final String REC_TUT_ESTADO_TECNOLOGIA = "14";
    public static final String REC_TUT_DECICISION_EVALUADOR_INTEGRA = "15";
    public static final String REC_TUT_GRUPO_RIESGO_PACIENTE = "16";
    public static final String REC_TUT_TECNOLOGIA_CUBIERTA_FALLO = "17";
    public static final String REC_TUT_DECISION_RECOBRO = "18";
    public static final String REC_TUT_PRESCRIPCION_FORMULA = "19";

    //Gestón de solicitudes
    public static final String GES_SOL_TIPO_ESTADO_SOLICITUD = "20";

    //2020-04-13 jyperez Aseguramiento
    public static final String ASEG_ESTADO_AFILIACION = "21";
    public static final String ASEG_GRUPO_POBLACIONAL = "22";
    public static final String ASEG_ORIGEN_AFILIADO = "23";
    public static final String ASEG_CAUSA_NOVEDAD_ACTIVACION = "24";
    public static final String ASEG_CAJA_COMPENSACION = "25";
    public static final String ASEG_ARL = "26";
    public static final String ASEG_AFP = "27";
    public static final String ASEG_ACTIVIDAD_ECONOMICA = "28";
    public static final String ASEG_CAUSA_NOVEDAD_RETIRO = "29";
    public static final String ASEG_CAUSA_NOVEDAD_SUSPENSION = "30";
    public static final String ASEG_CAUSA_NOVEDAD_FALLECIDO = "31";
    public static final String ASEG_CAUSA_NOVEDAD_PENDIENTE_SOPORTE = "32";
    public static final String ASEG_TIPO_DOCUMENTO = "33";
    public static final String ASEG_EPS = "34";

    //Programas Especiales
    public static final String PE_DIAGNOSTICO = "39";
    public static final String PE_REGION_CORPORAL = "37";
    public static final String PE_MEDIO_DIAGNOSTICO = "38";
    public static final String PE_CAUSA_ESTADO_ACTIVO = "40";
    public static final String PE_CAUSA_ESTADO_INACTIVO = "41";
    
    //Mesa
    public static final String MS_GRUPO = "42";
    public static final String MS_SUBGRUPO = "43";
    public static final String MS_TIPO_TIKET = "44";
    public static final String MS_PRIORIDAD = "45";
    
    private String tipo;
    private String nombre;
    private boolean activo;
    List<GnMaestroTipo> maestroTipo;
    private Perfil perfil;

    public GnMaestroTipo() {
    }

    public GnMaestroTipo(String tipo) {
        this.tipo = tipo;
    }

    public GnMaestroTipo(String tipo, String nombre, boolean activo) {
        this.tipo = tipo;
        this.nombre = nombre;
        this.activo = activo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isActivo() {
        return activo;
    }

    public String getActivoStr() {
        return (activo) ? "SI" : "NO";
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public List<GnMaestroTipo> getMaestroTipo() {
        return maestroTipo;
    }

    public void setMaestroTipo(List<GnMaestroTipo> maestroTipo) {
        this.maestroTipo = maestroTipo;
    }

    public Perfil getPerfil() {
        if (perfil == null) {
            perfil = new Perfil();
        }
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    @Override
    public String toString() {
        return "GnMaestroTipo{" + "tipo=" + tipo + ", nombre=" + nombre + ", activo=" + activo + ", maestroTipo=" + maestroTipo + ", perfil=" + perfil + '}';
    }
    
}
