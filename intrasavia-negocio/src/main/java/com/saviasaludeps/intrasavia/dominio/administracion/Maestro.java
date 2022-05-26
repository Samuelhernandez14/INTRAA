/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.administracion;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.LinkedHashMap;
import java.util.List;

/**
 *
 * @author rpalacic
 */
public class Maestro extends Auditoria {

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

    private Integer id;
    private String tipo = "";
    private String valor = "";
    private String nombre = "";
    private String descripcion = "";
    private boolean activo = true;
    private List<MaestroAccion> maestroAcciones;

    public Maestro() {
    }

    public Maestro(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public String getTipoStr() {
        return Maestro.getTipoStr(getTipo());
    }

    public static String getTipoStr(String tipo) {
        String str;
        switch (tipo) {
            case GN_SEXO:
                str = "GN Sexo";
                break;
            case GN_TIPO_DOCUMENTO:
                str = "GN Tipo Documento";
                break;
            case REG_CARGO:
                str = "REG Cargo";
                break;
            case REG_TIPO_PERSONA:
                str = "REG Tipo Persona";
                break;
            case REG_TIPO_SISTEMA:
                str = "REG Tipo Sistema";
                break;
            case REG_TIPO_HISTORICO_PERSONA:
                str = "REG Tipo Historico Persona";
                break;
            case REG_TIPO_AREA:
                str = "REG Tipo Área";
                break;
            case REG_SEDES:
                str = "REG Sede";
                break;
            case REG_ESTADO_PERSONA:
                str = "REG Estado Persona";
                break;
            case FI_TIPO_ORDEN:
                str = "FI Tipo Orden";
                break;
            case FI_TIPO_ACTA:
                str = "FI Tipo Acta";
                break;
            case FI_UNIDAD_MEDIDA:
                str = "FI Unidad Medida";
                break;
            case REC_TUT_AMBITO:
                str = "REC-TUT Ambito";
                break;
            case REC_TUT_TECNOLOGIA:
                str = "REC-TUT Tecnología";
                break;
            case REC_TUT_FALLO_PLATAFORMA:
                str = "REC-TUT Fallo Plataforma";
                break;
            case REC_TUT_ESTADO_TECNOLOGIA:
                str = "REC-TUT Estado Tecnología";
                break;
            case REC_TUT_DECICISION_EVALUADOR_INTEGRA:
                str = "REC-TUT Decisión Evaluador Integra";
                break;
            case REC_TUT_GRUPO_RIESGO_PACIENTE:
                str = "REC-TUT Grupo Riesgo Paciente";
                break;
            case REC_TUT_TECNOLOGIA_CUBIERTA_FALLO:
                str = "REC-TUT Tecnología Cubierta por Fallo";
                break;
            case REC_TUT_DECISION_RECOBRO:
                str = "REC-TUT Decisión Recobro";
                break;
            case REC_TUT_PRESCRIPCION_FORMULA:
                str = "REC-TUT Prescripción Formula";
                break;
            case GES_SOL_TIPO_ESTADO_SOLICITUD:
                str = "GES-SOL Tipo Estado Solicitud";
                break;
            case ASEG_ESTADO_AFILIACION:
                str = "ASEG Estado Afiliación";
                break;
            case ASEG_GRUPO_POBLACIONAL:
                str = "ASEG Grupo Poblacional";
                break;
            case ASEG_ORIGEN_AFILIADO:
                str = "ASEG Origen Afiliado";
                break;
            case ASEG_CAUSA_NOVEDAD_ACTIVACION:
                str = "ASEG Causa Novedad";
                break;
            case ASEG_CAUSA_NOVEDAD_RETIRO:
                str = "ASEG Causa Novedad";
                break;
            case ASEG_CAUSA_NOVEDAD_SUSPENSION:
                str = "ASEG Causa Novedad";
                break;
            case ASEG_CAUSA_NOVEDAD_FALLECIDO:
                str = "ASEG Causa Novedad";
                break;
            case ASEG_CAJA_COMPENSACION:
                str = "ASEG Caja de Compensación";
                break;
            case ASEG_ARL:
                str = "ASEG ARL";
                break;
            case ASEG_AFP:
                str = "ASEG AFP";
                break;
            case ASEG_ACTIVIDAD_ECONOMICA:
                str = "ASEG Actividad Económica";
                break;
            case ASEG_CAUSA_NOVEDAD_PENDIENTE_SOPORTE:
                str = "ASEG Causa Novedad";
                break;
            case ASEG_TIPO_DOCUMENTO:
                str = "ASEG Tipo Documento";
                break;
            case ASEG_EPS:
                str = "ASEG EPS's";
                break;
            case PE_REGION_CORPORAL:
                str = "PE Region Corporal";
                break;
            case PE_MEDIO_DIAGNOSTICO:
                str = "PE Medio Diagnostico";
                break;
            case PE_DIAGNOSTICO:
                str = "PE Diagnosticos";
                break;
            case PE_CAUSA_ESTADO_ACTIVO:
                str = "PE Causa Activo";
                break;
            case PE_CAUSA_ESTADO_INACTIVO:
                str = "PE Causa Inactivo";
                break; 
            default:
                str = "NINGUNO";
                break;
        }
        return str;
    }

    public static LinkedHashMap<String, String> getTipos() {
        LinkedHashMap<String, String> tipos = new LinkedHashMap<>();
        tipos.put(Maestro.getTipoStr(Maestro.GN_TIPO_DOCUMENTO), Maestro.GN_TIPO_DOCUMENTO);
        tipos.put(Maestro.getTipoStr(Maestro.GN_SEXO), Maestro.GN_SEXO);

        tipos.put(Maestro.getTipoStr(Maestro.REG_CARGO), Maestro.REG_CARGO);
        tipos.put(Maestro.getTipoStr(Maestro.REG_TIPO_PERSONA), Maestro.REG_TIPO_PERSONA);
        tipos.put(Maestro.getTipoStr(Maestro.REG_TIPO_SISTEMA), Maestro.REG_TIPO_SISTEMA);
        tipos.put(Maestro.getTipoStr(Maestro.REG_TIPO_HISTORICO_PERSONA), Maestro.REG_TIPO_HISTORICO_PERSONA);
        tipos.put(Maestro.getTipoStr(Maestro.REG_TIPO_AREA), Maestro.REG_TIPO_AREA);
        tipos.put(Maestro.getTipoStr(Maestro.REG_SEDES), Maestro.REG_SEDES);
        tipos.put(Maestro.getTipoStr(Maestro.REG_ESTADO_PERSONA), Maestro.REG_ESTADO_PERSONA);

        tipos.put(Maestro.getTipoStr(Maestro.FI_TIPO_ORDEN), Maestro.FI_TIPO_ORDEN);
        tipos.put(Maestro.getTipoStr(Maestro.FI_TIPO_ACTA), Maestro.FI_TIPO_ACTA);
        tipos.put(Maestro.getTipoStr(Maestro.FI_UNIDAD_MEDIDA), Maestro.FI_UNIDAD_MEDIDA);

        tipos.put(Maestro.getTipoStr(Maestro.REC_TUT_AMBITO), Maestro.REC_TUT_AMBITO);
        tipos.put(Maestro.getTipoStr(Maestro.REC_TUT_TECNOLOGIA), Maestro.REC_TUT_TECNOLOGIA);
        tipos.put(Maestro.getTipoStr(Maestro.REC_TUT_FALLO_PLATAFORMA), Maestro.REC_TUT_FALLO_PLATAFORMA);
        tipos.put(Maestro.getTipoStr(Maestro.REC_TUT_ESTADO_TECNOLOGIA), Maestro.REC_TUT_ESTADO_TECNOLOGIA);
        tipos.put(Maestro.getTipoStr(Maestro.REC_TUT_DECICISION_EVALUADOR_INTEGRA), Maestro.REC_TUT_DECICISION_EVALUADOR_INTEGRA);
        tipos.put(Maestro.getTipoStr(Maestro.REC_TUT_GRUPO_RIESGO_PACIENTE), Maestro.REC_TUT_GRUPO_RIESGO_PACIENTE);
        tipos.put(Maestro.getTipoStr(Maestro.REC_TUT_TECNOLOGIA_CUBIERTA_FALLO), Maestro.REC_TUT_TECNOLOGIA_CUBIERTA_FALLO);
        tipos.put(Maestro.getTipoStr(Maestro.REC_TUT_DECISION_RECOBRO), Maestro.REC_TUT_DECISION_RECOBRO);
        tipos.put(Maestro.getTipoStr(Maestro.REC_TUT_PRESCRIPCION_FORMULA), Maestro.REC_TUT_PRESCRIPCION_FORMULA);
        tipos.put(Maestro.getTipoStr(Maestro.GES_SOL_TIPO_ESTADO_SOLICITUD), Maestro.GES_SOL_TIPO_ESTADO_SOLICITUD);
        // 2020-04-16 jyperez Aseguramiento
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_ESTADO_AFILIACION), Maestro.ASEG_ESTADO_AFILIACION);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_GRUPO_POBLACIONAL), Maestro.ASEG_GRUPO_POBLACIONAL);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_ORIGEN_AFILIADO), Maestro.ASEG_ORIGEN_AFILIADO);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_CAUSA_NOVEDAD_ACTIVACION), Maestro.ASEG_CAUSA_NOVEDAD_ACTIVACION);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_CAUSA_NOVEDAD_RETIRO), Maestro.ASEG_CAUSA_NOVEDAD_RETIRO);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_CAUSA_NOVEDAD_SUSPENSION), Maestro.ASEG_CAUSA_NOVEDAD_SUSPENSION);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_CAUSA_NOVEDAD_FALLECIDO), Maestro.ASEG_CAUSA_NOVEDAD_FALLECIDO);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_CAJA_COMPENSACION), Maestro.ASEG_CAJA_COMPENSACION);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_ARL), Maestro.ASEG_ARL);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_AFP), Maestro.ASEG_AFP);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_ACTIVIDAD_ECONOMICA), Maestro.ASEG_ACTIVIDAD_ECONOMICA);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_CAUSA_NOVEDAD_PENDIENTE_SOPORTE), Maestro.ASEG_CAUSA_NOVEDAD_PENDIENTE_SOPORTE);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_TIPO_DOCUMENTO), Maestro.ASEG_TIPO_DOCUMENTO);
        tipos.put(Maestro.getTipoStr(Maestro.ASEG_EPS), Maestro.ASEG_EPS);

        return tipos;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getDescripcionCorta() {
        if (descripcion != null && descripcion.length() > 32) {
            return descripcion.substring(0, 32);
        } else {
            return descripcion;
        }
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isActivo() {
        return activo;
    }

    public String getActivoStr() {
        return (isActivo()) ? "SI" : "NO";
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public List<MaestroAccion> getMaestroAcciones() {
        return maestroAcciones;
    }

    public void setMaestroAcciones(List<MaestroAccion> maestroAcciones) {
        this.maestroAcciones = maestroAcciones;
    }
    
    public boolean contieneAccion(int id) {
        boolean contiene = false;
        if (maestroAcciones != null) {
            for (MaestroAccion accion : maestroAcciones) {
                if (accion.getId() == id) {
                    contiene = true;
                    break;
                }
            }
        }
        return contiene;
    }

    @Override
    public String toString() {
        return "Maestro{" + "id=" + id + ", tipo=" + getTipoStr() + ", valor=" + valor + ", nombre=" + nombre + ", descripcion=" + descripcion + ", activo=" + getActivoStr() + '}';
    }

}
