/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.externo.ejb.integra;

import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.dominio.webservices.Afiliado;
import com.saviasaludeps.intrasavia.externo.ejb.generico.ConnectionManagerMySql;
//import com.saviasaludeps.intrasavia.externo.ejb.generico.ConnectionManagerSqlServer;
//import com.saviasaludeps.intrasavia.externo.ejb.generico.ContextManager;
//import com.saviasaludeps.intrasavia.externo.ejb.generico.ParamsSQL;
import com.saviasaludeps.intrasavia.externo.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.externo.negocio.integra.AfiliadoRemoto;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(AfiliadoRemoto.class)
@Local(AfiliadoLocal.class)
public class AfiliadoServicio extends GenericoServicio implements AfiliadoLocal, AfiliadoRemoto {

//    private final String RUTA_SQL_INTEGRA = "integra/";
//    @Override
//    public Afiliado consultarAfiliado(String tipoDocumento, String numeroDocumento, BaseDatos baseDatos) throws Exception {
//        Afiliado afiliado = null;
//        Connection conn = null;
//        PreparedStatement pstmt = null;
//        ResultSet rs = null;
//        try {
//            conn = ConnectionManagerSqlServer.getInstance().getConnection(baseDatos);
////            ParamsSQL params = new ParamsSQL();
////            params.setString("tipo_documento_pre", tipoDocumento);
////            params.setString("documento_pre", numeroDocumento);
////            String sql = "SELECT "
////                    + " CONTRATO_AFIL,"
////                    + " DOC_AFILIADO,"
////                    + " TIPO_DOC,"
////                    + " FICHA_SISBEN,"
////                    + " NUCLEO,"
////                    + " PERSONA,"
////                    + " FECHA_SISBEN,"
////                    + " PUNTAJE_SISBEN,"
////                    + " PRIMER_NOM,"
////                    + " SEGUNDO_NOM,"
////                    + " PRIMER_APE,"
////                    + " SEGUNDO_APE,"
////                    + " COD_SEXO,"
////                    + " FECHA_NAC_AFIL,"
////                    + " DIREC_AFIL,"
////                    + " TELRES_AFIL,"
////                    //                    + " CELULAR,"
////                    + " COD_PLAN,"
////                    + " CARNETIZADO,"
////                    + " COD_GRUPO_ETNICO,"
////                    + " DISCAPACIDAD,"
////                    + " COD_ESTADO_CIVIL,"
////                    + " CONSECUTIVO,"
////                    + " COD_BARRIO,"
////                    + " COD_LOCAL,"
////                    + " COD_CIUDAD,"
////                    + " COD_DEPAR,"
////                    + " COD_ZONA,"
////                    + " FECHA_CARNETIZADO,"
////                    + " CONTRATO_MUNICIPIO,"
////                    + " TIPO_DOC_CABEZA_FAMILIA,"
////                    + " DOC_CABEZA_FAMILIA,"
////                    + " GRUPO_POBLACIONAL,"
////                    + " FECHA_AFIL_SGSS,"
////                    + " TIPO_DISCAPACIDAD,"
////                    + " EMAIL_2,"
////                    + " NIVEL_SISBEN,"
////                    + " COD_TIPO_AFIL,"
////                    + " FEC_AFILIACION_ADMINISTRADORA,"
////                    + " FECHA_RETIRO,"
////                    + " BENEFICIARIO_MAYOR18,"
////                    + " COD_ORIGEN_AFIL,"
////                    + " COD_ESTADO_AFILIADO,"
////                    + " COD_CAUSA_ESTADO,"
////                    + " COD_PARENTESCO,"
////                    + " MODELO_LIQUIDACION,"
////                    + " SUBSIDIO_PARCIAL,"
////                    + " OBSERVACIONES,"
////                    + " COD_ENTIDAD_PENSIONAL,"
////                    + " COD_ENTIDAD_ANTERIOR,"
////                    + " FEC_REG_SIST,"
////                    + " FECHA_ACTIVACION,"
////                    + " COD_EPS,"
////                    + " COD_REGIONAL,"
////                    + " COD_IPS,"
////                    + " COD_SEDE_IPS,"
////                    + " CONTRATO_MUNICIPIO_LEGAL,"
////                    + " COD_CIUDAD_CXM,"
////                    + " COD_DEPAR_CXM,"
////                    + " CREFI,"
////                    + " COD_CATEGORIA,"
////                    + " NOMBRE_CIUDAD_CXM,"
////                    + " COD_REGIONAL_CXM,"
////                    + " DESCRIP_CIU,"
////                    + " DESCRIPCION,"
////                    + " RAZON_SOCIAL,"
////                    + " TIPO_IDENTIFICACION,"
////                    + " COD_CIUDAD_IPS,"
////                    + " NOMBRE_SEDE,"
////                    + " COD_DEPAR_IPS,"
////                    + " NOMBRE_DEPTO_CXM,"
////                    + " DESCR_BARRIO,"
////                    + " DESCRIP_LOCAL,"
////                    + " COD_REGION,"
////                    + " CIUDAD_RES,"
////                    + " DEPAR_RES,"
////                    + " DESC_ESTADO_AFILIADO,"
////                    + " DESCR_CAUSA,"
////                    + " DESC_PARENTESCO,"
////                    + " DESC_ESTADO_CARNET,"
////                    + " ESTADO_CARNET,"
////                    + " DESC_SEXO,"
////                    + " DESC_TIPO_DOC,"
////                    + " TIPODOC_IPS,"
////                    + " DES_TIPODOC_IPS,"
////                    + " DESC_ESTADO_CIVIL,"
////                    + " DESC_PLAN,"
////                    + " NOMBRE_EPS,"
////                    + " DESC_ZONA,"
////                    + " DESC_ORIGEN_AFILIADO,"
////                    + " DESC_CATEGORIA,"
////                    + " APLICA_SUB_PARCIAL,"
////                    + " DESC_ENTIDAD_PENSIONAL,"
////                    + " DESC_DISCAPACIDAD,"
////                    + " DESC_DISCAPACIDAD2,"
////                    + " EQU195_PARENTESCO,"
////                    + " DESC_NIVEL_SISBEN,"
////                    + " AFILIADO_ASOCIADO,"
////                    + " DESC_TIPO_AFIL,"
////                    + " VERIFICA_BDUA,"
////                    + " COD_DEPAR_NAC,"
////                    + " COD_CIUDAD_NAC,"
////                    + " CABILDO,"
////                    + " COMUNIDAD,"
////                    + " IPS_PORTABILIDAD,"
////                    + " DESC_EMIGRACION,"
////                    + " FECHA_SISTEMA_PORTABILIDAD,"
////                    + " COD_ESTADO_PORTABILIDAD,"
////                    + " CARNETIZADO_ES,"
////                    + " GRUPO_ETNICO,"
////                    + " GRUPO_POBLACIONAL_ES,"
////                    + " NIVEL_SISBEN_ES,"
////                    + " DEPARTAMENTO_ES,"
////                    + " VICTIMA,"
////                    + " consecutivo_his"
////                    + " FROM V_AF_DATOSAFILIADOS WITH(NOLOCK) "
////                    + " WHERE TIPO_DOC = '" + tipoDocumento + "' "
////                    + " AND DOC_AFILIADO = '" + numeroDocumento + "' "
////                    + " AND (COD_ESTADO_AFILIADO = 1 OR COD_ESTADO_AFILIADO = 2 OR COD_ESTADO_AFILIADO = 3 OR COD_ESTADO_AFILIADO = 4)"
////                    + " ORDER BY COD_ESTADO_AFILIADO ASC";
//            String sql = "SELECT "
//                    + " CONTRATO_AFIL,"
//                    + " DOC_AFILIADO,"
//                    + " TIPO_DOC,"
//                    + " FICHA_SISBEN,"
//                    + " NUCLEO,"
//                    + " PERSONA,"
//                    + " FECHA_SISBEN,"
//                    + " PUNTAJE_SISBEN,"
//                    + " PRIMER_NOM,"
//                    + " SEGUNDO_NOM,"
//                    + " PRIMER_APE,"
//                    + " SEGUNDO_APE,"
//                    + " COD_SEXO,"
//                    + " FECHA_NAC_AFIL,"
//                    + " DIREC_AFIL,"
//                    + " TELRES_AFIL,"
//                    //                    + " CELULAR,"
//                    + " CASE"
//                    + " ISNULL((SELECT TOP 1 S.ESTADO FROM CONT_MOVILIDAD_DECRETO_3047 S WHERE S.CONTRATO_AFIL = V_AF_DATOSAFILIADOS.CONTRATO_AFIL),'0')"
//                    + " WHEN 0 THEN 1 ELSE 2 END"
//                    + " COD_PLAN,"
//                    + " CARNETIZADO,"
//                    + " COD_GRUPO_ETNICO,"
//                    + " DISCAPACIDAD,"
//                    + " COD_ESTADO_CIVIL,"
//                    + " CONSECUTIVO,"
//                    + " COD_BARRIO,"
//                    + " COD_LOCAL,"
//                    + " COD_CIUDAD,"
//                    + " COD_DEPAR,"
//                    + " COD_ZONA,"
//                    + " FECHA_CARNETIZADO,"
//                    + " CONTRATO_MUNICIPIO,"
//                    + " TIPO_DOC_CABEZA_FAMILIA,"
//                    + " DOC_CABEZA_FAMILIA,"
//                    + " GRUPO_POBLACIONAL,"
//                    + " FECHA_AFIL_SGSS,"
//                    + " TIPO_DISCAPACIDAD,"
//                    + " EMAIL_2,"
//                    + " NIVEL_SISBEN,"
//                    + " COD_TIPO_AFIL,"
//                    + " FEC_AFILIACION_ADMINISTRADORA,"
//                    + " FECHA_RETIRO,"
//                    + " BENEFICIARIO_MAYOR18,"
//                    + " COD_ORIGEN_AFIL,"
//                    + " COD_ESTADO_AFILIADO,"
//                    + " COD_CAUSA_ESTADO,"
//                    + " COD_PARENTESCO,"
//                    + " MODELO_LIQUIDACION,"
//                    + " SUBSIDIO_PARCIAL,"
//                    + " OBSERVACIONES,"
//                    + " COD_ENTIDAD_PENSIONAL,"
//                    + " COD_ENTIDAD_ANTERIOR,"
//                    + " FEC_REG_SIST,"
//                    + " FECHA_ACTIVACION,"
//                    + " COD_EPS,"
//                    + " COD_REGIONAL,"
//                    + " COD_IPS,"
//                    + " COD_SEDE_IPS,"
//                    + " CONTRATO_MUNICIPIO_LEGAL,"
//                    + " COD_CIUDAD_CXM,"
//                    + " COD_DEPAR_CXM,"
//                    + " CREFI,"
//                    + " COD_CATEGORIA,"
//                    + " NOMBRE_CIUDAD_CXM,"
//                    + " COD_REGIONAL_CXM,"
//                    + " DESCRIP_CIU,"
//                    + " DESCRIPCION,"
//                    + " RAZON_SOCIAL,"
//                    + " TIPO_IDENTIFICACION,"
//                    + " COD_CIUDAD_IPS,"
//                    + " NOMBRE_SEDE,"
//                    + " COD_DEPAR_IPS,"
//                    + " NOMBRE_DEPTO_CXM,"
//                    + " DESCR_BARRIO,"
//                    + " DESCRIP_LOCAL,"
//                    + " COD_REGION,"
//                    + " CIUDAD_RES,"
//                    + " DEPAR_RES,"
//                    + " DESC_ESTADO_AFILIADO,"
//                    + " DESCR_CAUSA,"
//                    + " DESC_PARENTESCO,"
//                    + " DESC_ESTADO_CARNET,"
//                    + " ESTADO_CARNET,"
//                    + " DESC_SEXO,"
//                    + " DESC_TIPO_DOC,"
//                    + " TIPODOC_IPS,"
//                    + " DES_TIPODOC_IPS,"
//                    + " DESC_ESTADO_CIVIL,"
//                    + " DESC_PLAN,"
//                    + " NOMBRE_EPS,"
//                    + " DESC_ZONA,"
//                    + " DESC_ORIGEN_AFILIADO,"
//                    + " DESC_CATEGORIA,"
//                    + " APLICA_SUB_PARCIAL,"
//                    + " DESC_ENTIDAD_PENSIONAL,"
//                    + " DESC_DISCAPACIDAD,"
//                    + " DESC_DISCAPACIDAD2,"
//                    + " EQU195_PARENTESCO,"
//                    + " DESC_NIVEL_SISBEN,"
//                    + " AFILIADO_ASOCIADO,"
//                    + " DESC_TIPO_AFIL,"
//                    + " VERIFICA_BDUA,"
//                    + " COD_DEPAR_NAC,"
//                    + " COD_CIUDAD_NAC,"
//                    + " CABILDO,"
//                    + " COMUNIDAD,"
//                    + " CASE WHEN COD_ESTADO_PORTABILIDAD = 0 THEN '' ELSE IPS_PORTABILIDAD END IPS_PORTABILIDAD,"
//                    + " CASE WHEN COD_ESTADO_PORTABILIDAD = 0 THEN '' ELSE DESC_EMIGRACION END DESC_EMIGRACION,"
//                    + " CASE WHEN COD_ESTADO_PORTABILIDAD = 0 THEN '' ELSE FECHA_SISTEMA_PORTABILIDAD END FECHA_SISTEMA_PORTABILIDAD,"
//                    + " CASE WHEN COD_ESTADO_PORTABILIDAD = 0 THEN '' ELSE COD_ESTADO_PORTABILIDAD END COD_ESTADO_PORTABILIDAD,"
//                    + " CARNETIZADO_ES,"
//                    + " GRUPO_ETNICO,"
//                    + " GRUPO_POBLACIONAL_ES,"
//                    + " NIVEL_SISBEN_ES,"
//                    + " DEPARTAMENTO_ES,"
//                    + " VICTIMA,"
//                    + " consecutivo_his"
//                    + " FROM V_AF_DATOSAFILIADOS WITH(NOLOCK) "
//                    + " WHERE TIPO_DOC = '" + tipoDocumento + "' "
//                    + " AND DOC_AFILIADO = '" + numeroDocumento + "' "
//                    + " AND (COD_ESTADO_AFILIADO = 1 OR COD_ESTADO_AFILIADO = 2 OR COD_ESTADO_AFILIADO = 3 OR COD_ESTADO_AFILIADO = 4)"
//                    + " ORDER BY COD_ESTADO_AFILIADO ASC,"
//                    + " COD_ESTADO_PORTABILIDAD DESC";
//            pstmt = conn.prepareStatement(sql);
////            pstmt = conn.prepareStatement(ContextManager.getInstance().getQuery(RUTA_SQL_INTEGRA + "afiliado_consultar.sql", params).toString());
//            rs = pstmt.executeQuery();
//            if (rs.next()) {
//                afiliado = new Afiliado();
//                afiliado.setContratoAfiliado(rs.getString("CONTRATO_AFIL"));
//                afiliado.setDocumento(rs.getString("DOC_AFILIADO"));
//                afiliado.setTipoDocumento(rs.getString("TIPO_DOC"));
//                afiliado.setFichaSisben(rs.getString("FICHA_SISBEN"));
//                afiliado.setNucleo(rs.getString("NUCLEO"));
//                afiliado.setPersona(rs.getString("PERSONA"));
//                afiliado.setFechaSisben(rs.getDate("FECHA_SISBEN"));
//                afiliado.setPuntajeSisben(rs.getString("PUNTAJE_SISBEN"));
//                afiliado.setPrimerNombre(rs.getString("PRIMER_NOM"));
//                afiliado.setSegundoNombre(rs.getString("SEGUNDO_NOM"));
//                afiliado.setPrimerApellido(rs.getString("PRIMER_APE"));
//                afiliado.setSegundoApellido(rs.getString("SEGUNDO_APE"));
//                afiliado.setCodigoSexo(rs.getString("COD_SEXO"));
//                afiliado.setFechaNacimiento(rs.getDate("FECHA_NAC_AFIL"));
//                afiliado.setDireccion(rs.getString("DIREC_AFIL"));
//                afiliado.setTelefono(rs.getString("TELRES_AFIL"));
//                afiliado.setPlanCodigo(rs.getInt("COD_PLAN"));
//                afiliado.setCarnetizado(rs.getBoolean("CARNETIZADO"));
//                try {
//                    afiliado.setGrupoEtnicoCodigo(rs.getInt("COD_GRUPO_ETNICO"));
//                } catch (Exception e) {
//                    afiliado.setGrupoEtnicoCodigo(0);
//                }
//                afiliado.setDiscapacidad(rs.getBoolean("DISCAPACIDAD"));
//                afiliado.setEstadoCivilCodigo(rs.getInt("COD_ESTADO_CIVIL"));
//                afiliado.setConsecutivo(rs.getString("CONSECUTIVO"));
//                afiliado.setCodigoBarrio(rs.getInt("COD_BARRIO"));
//                afiliado.setLocalCodigo(rs.getInt("COD_LOCAL"));
//                afiliado.setCodigoCiudad(rs.getInt("COD_CIUDAD"));
//                afiliado.setCodigoDepartamento(rs.getInt("COD_DEPAR"));
//                afiliado.setCodigoZona(rs.getString("COD_ZONA"));
//                afiliado.setFechaCarnetizado(rs.getDate("FECHA_CARNETIZADO"));
//                afiliado.setMunicipioContrato(rs.getString("CONTRATO_MUNICIPIO"));
//                afiliado.setCabezaFamiliaTipoDocumento(rs.getString("TIPO_DOC_CABEZA_FAMILIA"));
//                afiliado.setCabezaFamiliaDocumento(rs.getString("DOC_CABEZA_FAMILIA"));
//                afiliado.setPoblacionGrupo(rs.getString("GRUPO_POBLACIONAL"));
//                afiliado.setFechaAfilSGSS(rs.getDate("FECHA_AFIL_SGSS"));
//                afiliado.setFechaAfiliadoAdministradora(rs.getDate("FEC_AFILIACION_ADMINISTRADORA"));
//                afiliado.setFechaRetiro(rs.getDate("FECHA_RETIRO"));
//                afiliado.setDiscapacidadTipo(rs.getString("TIPO_DISCAPACIDAD"));
//                afiliado.setEmail2(rs.getString("EMAIL_2"));
//                afiliado.setNivelSisben(rs.getString("NIVEL_SISBEN"));
//                afiliado.setTipoAfiliadoCodigo(rs.getInt("COD_TIPO_AFIL"));
//                afiliado.setBeneficiarioMayor18(rs.getString("BENEFICIARIO_MAYOR18"));
//                afiliado.setOrigenAfiliadoCodigo(rs.getString("COD_ORIGEN_AFIL"));
//                afiliado.setEstadoAfiliadoCodigo(rs.getInt("COD_ESTADO_AFILIADO"));
//                afiliado.setCausaEstadoCodigo(rs.getInt("COD_CAUSA_ESTADO"));
//                afiliado.setParentescoCodigo(rs.getInt("COD_PARENTESCO"));
//                afiliado.setModeloLiquidacion(rs.getString("MODELO_LIQUIDACION"));
//                afiliado.setSubsidioParcial(rs.getString("SUBSIDIO_PARCIAL"));
//                afiliado.setObservaciones(rs.getString("OBSERVACIONES"));
//                afiliado.setEntidadPensionalCodigo(rs.getString("COD_ENTIDAD_PENSIONAL"));
//                afiliado.setEntidadAnteriorCodigo(rs.getString("COD_ENTIDAD_ANTERIOR").trim());
//                afiliado.setFechaRegistroSistema(rs.getDate("FEC_REG_SIST"));
//                afiliado.setFechaActivacion(rs.getDate("FECHA_ACTIVACION"));
//                afiliado.setEpsCodigo(rs.getString("COD_EPS"));
//                afiliado.setRegionalCodigo(rs.getInt("COD_REGIONAL"));
//                afiliado.setIpsCodigo(rs.getString("COD_IPS"));
//                afiliado.setIpsSedeCodigo(rs.getInt("COD_SEDE_IPS"));
//                afiliado.setContratoMunicipioLegal(rs.getString("CONTRATO_MUNICIPIO_LEGAL"));
//                afiliado.setCiudadCXMCodigo(rs.getInt("COD_CIUDAD_CXM"));
//                afiliado.setDepartamentoCXMCodigo(rs.getInt("COD_DEPAR_CXM"));
//                afiliado.setCrecfi(rs.getString("CREFI"));
//                afiliado.setCategoriaCodigo(rs.getInt("COD_CATEGORIA"));
//                afiliado.setCiudadCXMNombre(rs.getString("NOMBRE_CIUDAD_CXM"));
//                afiliado.setRegionalCXMCodigo(rs.getInt("COD_REGIONAL_CXM"));
//                afiliado.setCiudadDescripcion(rs.getString("DESCRIP_CIU"));
////                afiliado.setDes(rs.getString("DESCRIPCION"));
//                afiliado.setRazonSocial(rs.getString("RAZON_SOCIAL"));
//                afiliado.setTipoIdentificacion(rs.getBoolean("TIPO_IDENTIFICACION"));
//                afiliado.setIpsCiudadCodigo(rs.getInt("COD_CIUDAD_IPS"));
//                afiliado.setSedeNombre(rs.getString("NOMBRE_SEDE"));
//                afiliado.setIpsDepartamentoCodigo(rs.getInt("COD_DEPAR_IPS"));
//                afiliado.setDepartamentoCXMNombre(rs.getString("NOMBRE_DEPTO_CXM"));
//                afiliado.setBarrioDescripcion(rs.getString("DESCR_BARRIO"));
//                afiliado.setLocalDescripcion(rs.getString("DESCRIP_LOCAL"));
//                afiliado.setRegionCodigo(rs.getString("COD_REGION"));
//                afiliado.setCiudadResidencia(rs.getString("CIUDAD_RES"));
//                afiliado.setDepartamentoResidencia(rs.getString("DEPAR_RES"));
//                afiliado.setEstadoAfiliadoDescripcion(rs.getString("DESC_ESTADO_AFILIADO"));
//                afiliado.setCausaDescripcion(rs.getString("DESCR_CAUSA"));
//                afiliado.setParentescoDescripcion(rs.getString("DESC_PARENTESCO"));
//                afiliado.setEstadoCarnetDescripcion(rs.getString("DESC_ESTADO_CARNET"));
//                afiliado.setEstadoCarnet(rs.getString("ESTADO_CARNET"));
//                afiliado.setSexoDescripcion(rs.getString("DESC_SEXO"));
//                afiliado.setIpsTipoDocumentoDescripcion(rs.getString("DESC_TIPO_DOC"));
//                afiliado.setIpsTipoDocumento(rs.getString("TIPODOC_IPS"));
//                afiliado.setIpsTipoDocumentoDescripcion(rs.getString("DES_TIPODOC_IPS"));
//                afiliado.setEstadoCivilDescripcion(rs.getString("DESC_ESTADO_CIVIL"));
//                afiliado.setZonaDescripcion(rs.getString("DESC_ZONA"));
//                afiliado.setOrigenAfiliadioDescripcion(rs.getString("DESC_ORIGEN_AFILIADO"));
//                afiliado.setCategoriaDescripcion(rs.getString("DESC_CATEGORIA"));
//                afiliado.setAplicaSubsidioParcial(rs.getString("APLICA_SUB_PARCIAL"));
//                afiliado.setEntidadPencionalDescripcion(rs.getString("DESC_ENTIDAD_PENSIONAL"));
//                afiliado.setDiscapacidadDescripcion(rs.getString("DESC_DISCAPACIDAD"));
//                afiliado.setDiscapacidad2Descripcion(rs.getString("DESC_DISCAPACIDAD2"));
//                afiliado.setNivelSisbenDescripcion(rs.getString("DESC_NIVEL_SISBEN"));
//                afiliado.setAfiliadoAsociado(rs.getBoolean("AFILIADO_ASOCIADO"));
//                afiliado.setTipoAfiliadoDescripcion(rs.getString("DESC_TIPO_AFIL"));
//                afiliado.setBDUADescripcion(rs.getString("VERIFICA_BDUA"));
//                afiliado.setDepartamentoNacimientoCodigo(rs.getInt("COD_DEPAR_NAC"));
//                afiliado.setCiudadNacimientoCodigo(rs.getInt("COD_CIUDAD_NAC"));
//                afiliado.setCabildo(rs.getString("CABILDO"));
//                afiliado.setComunidad(rs.getString("COMUNIDAD"));
//                afiliado.setIpsPortabilidad(rs.getString("IPS_PORTABILIDAD"));
//                afiliado.setEmigracionDescripcion(rs.getString("DESC_EMIGRACION"));
//                afiliado.setFechaSistemaPortabilidad(rs.getDate("FECHA_SISTEMA_PORTABILIDAD"));
//                afiliado.setCarnetizadoEs(rs.getString("CARNETIZADO_ES"));
//                afiliado.setGrupoEtnico(rs.getString("GRUPO_ETNICO"));
//                afiliado.setGrupoPoblacionalEs(rs.getString("GRUPO_POBLACIONAL_ES"));
//                afiliado.setDepartamentoEs(rs.getString("DEPARTAMENTO_ES"));
//                afiliado.setVictima(rs.getString("VICTIMA"));
//                afiliado.setConsecutivoHistoria(rs.getBoolean("consecutivo_his"));
//
//            }
//        } catch (Exception e) {
//            throw new Exception(e.getMessage());
//        } finally {
//            try {
//                if (rs != null) {
//                    rs.close();
//                }
//            } catch (SQLException ex) {
//            }
//            try {
//                if (pstmt != null) {
//                    pstmt.close();
//                }
//            } catch (SQLException ex) {
//            }
//            try {
//                if (conn != null) {
//                    conn.close();
//                }
//            } catch (SQLException ex) {
//            }
//        }
//        return afiliado;
//    }
    @Override
    public Afiliado consultarAfiliado(String tipoDocumento, String numeroDocumento, BaseDatos baseDatos) throws Exception {
        Afiliado afiliado = null;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = ConnectionManagerMySql.getInstance().getConnection(baseDatos);
            String sql = "SELECT "
                    + "tipo_documento_afiliado, "
                    + "documento_afiliado, "
                    + "primer_nombre_afiliado, "
                    + "segundo_nombre_afiliado, "
                    + "primer_apellido_afiliado, "
                    + "segundo_apellido_afiliado, "
                    + "sexo_afiliado, "
                    + "contrato_afiliado, "
                    + "direccion_afiliado, "
                    + "ips_portabilidad, "
                    + "nivel_sisben, "
                    + "cod_departamento_afiliacion, "
                    + "departamento_afiliacion, "
                    + "cod_municipio_afiliacion, "
                    + "ciudad_afiliacion, "
                    + "codigo_zona, "
                    + "victima_ley_1448, "
                    + "ips_primaria, "
                    + "estado_afiliado, "
                    + "semanas_cotizadas, "
                    + "regimen, "
                    + "descr_liquidacion, "
                    + "telefono, "
                    + "fechaactivacion, "
                    + "fechaafilsgss, "
                    + "fechaafiliadoadministradora, "
                    + "fechacarnetizado, "
                    + "fechanacimiento, "
                    + "fecharegistrosistema,"
                    + "fecha_retiro "
                    + "FROM v_afiliados "
                    + "WHERE tipo_documento_afiliado = '" + tipoDocumento + "' "
                    + "AND documento_afiliado = '" + numeroDocumento + "' "
                    + "AND (estado_afiliado = 'AC' OR estado_afiliado = 'RE' OR estado_afiliado = 'SU' OR estado_afiliado = '4') "
                    + "ORDER BY estado_afiliado ASC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                afiliado = new Afiliado();
                afiliado.setContratoAfiliado(rs.getString("contrato_afiliado"));
                afiliado.setDocumento(rs.getString("documento_afiliado"));
                afiliado.setTipoDocumento(rs.getString("tipo_documento_afiliado"));
//                afiliado.setFichaSisben(rs.getString(""));
//                afiliado.setNucleo(rs.getString(""));
//                afiliado.setPersona(rs.getString(""));
//                afiliado.setFechaSisben(rs.getDate(""));
//                afiliado.setPuntajeSisben(rs.getString(""));
                afiliado.setPrimerNombre(rs.getString("primer_nombre_afiliado"));
                afiliado.setSegundoNombre(rs.getString("segundo_nombre_afiliado"));
                afiliado.setPrimerApellido(rs.getString("primer_apellido_afiliado"));
                afiliado.setSegundoApellido(rs.getString("segundo_apellido_afiliado"));
                afiliado.setCodigoSexo(rs.getString("sexo_afiliado"));
                try {
                    afiliado.setFechaNacimiento(rs.getDate("fechanacimiento"));
                } catch (Exception e) {

                }
                afiliado.setDireccion(rs.getString("direccion_afiliado"));
                afiliado.setTelefono(rs.getString("telefono"));
//                afiliado.setPlanCodigo(rs.getInt(""));
//                afiliado.setCarnetizado(rs.getBoolean(""));
//                try {
//                    afiliado.setGrupoEtnicoCodigo(rs.getInt(""));
//                } catch (Exception e) {
                afiliado.setGrupoEtnicoCodigo(0);
//                }
//                afiliado.setDiscapacidad(rs.getBoolean(""));
//                afiliado.setEstadoCivilCodigo(rs.getInt(""));
//                afiliado.setConsecutivo(rs.getString(""));
//                afiliado.setCodigoBarrio(rs.getInt(""));
//                afiliado.setLocalCodigo(rs.getInt(""));
                afiliado.setCodigoCiudad(rs.getInt("cod_municipio_afiliacion"));
                afiliado.setCodigoDepartamento(rs.getInt("cod_departamento_afiliacion"));
                afiliado.setCodigoZona(rs.getString("codigo_zona"));
                try {
                    afiliado.setFechaCarnetizado(rs.getDate("fechacarnetizado"));
                } catch (Exception e) {

                }
//                afiliado.setMunicipioContrato(rs.getString(""));
//                afiliado.setCabezaFamiliaTipoDocumento(rs.getString(""));
//                afiliado.setCabezaFamiliaDocumento(rs.getString(""));
//                afiliado.setPoblacionGrupo(rs.getString(""));
                try {
                    afiliado.setFechaAfilSGSS(rs.getDate("fechaafilsgss"));
                } catch (Exception e) {

                }
                try {
                    afiliado.setFechaAfiliadoAdministradora(rs.getDate("fechaafiliadoadministradora"));
                } catch (Exception e) {

                }
                try {
                    afiliado.setFechaRetiro(rs.getDate("fecha_retiro"));
                } catch (Exception e) {

                }
//                afiliado.setDiscapacidadTipo(rs.getString(""));
//                afiliado.setEmail2(rs.getString(""));
                afiliado.setNivelSisben(rs.getString("nivel_sisben"));
                afiliado.setNivelSisbenDescripcion("NIVEL " + rs.getString("nivel_sisben"));
//                afiliado.setTipoAfiliadoCodigo(rs.getInt(""));
//                afiliado.setBeneficiarioMayor18(rs.getString(""));
//                afiliado.setOrigenAfiliadoCodigo(rs.getString(""));
                switch (rs.getString("estado_afiliado")) {
                    case "AC":
                        afiliado.setEstadoAfiliadoCodigo(1);
                        afiliado.setEstadoAfiliadoDescripcion("ACTIVO");
                        break;
                    case "RE":
                        afiliado.setEstadoAfiliadoCodigo(2);
                        afiliado.setEstadoAfiliadoDescripcion("RETIRADO");
                        break;
                    case "SU":
                        afiliado.setEstadoAfiliadoCodigo(3);
                        afiliado.setEstadoAfiliadoDescripcion("SUSPENDIDO");
                        break;
                    case "4":
                        afiliado.setEstadoAfiliadoCodigo(4);
                        afiliado.setEstadoAfiliadoDescripcion("INACTIVO");
                        break;
                    default:
                        break;
                }
//                afiliado.setEstadoAfiliadoCodigo(rs.getInt(""));
//                afiliado.setCausaEstadoCodigo(rs.getInt(""));
//                afiliado.setParentescoCodigo(rs.getInt(""));
//                afiliado.setModeloLiquidacion(rs.getString(""));
//                afiliado.setSubsidioParcial(rs.getString(""));
//                afiliado.setObservaciones(rs.getString(""));
//                afiliado.setEntidadPensionalCodigo(rs.getString(""));
//                afiliado.setEntidadAnteriorCodigo(rs.getString("").trim());
                try {
                    afiliado.setFechaRegistroSistema(rs.getDate("fecharegistrosistema"));
                } catch (Exception e) {

                }
                try {
                    afiliado.setFechaActivacion(rs.getDate("fechaactivacion"));
                } catch (Exception e) {

                }
//                afiliado.setEpsCodigo(rs.getString(""));
//                afiliado.setRegionalCodigo(rs.getInt(""));
//                afiliado.setIpsCodigo(rs.getString(""));
//                afiliado.setIpsSedeCodigo(rs.getInt(""));
//                afiliado.setContratoMunicipioLegal(rs.getString(""));
//                afiliado.setCiudadCXMCodigo(rs.getInt(""));
//                afiliado.setDepartamentoCXMCodigo(rs.getInt(""));
//                afiliado.setCrecfi(rs.getString(""));
//                afiliado.setCategoriaCodigo(rs.getInt(""));
                afiliado.setCiudadCXMNombre(rs.getString("ciudad_afiliacion"));
//                afiliado.setRegionalCXMCodigo(rs.getInt(""));
                afiliado.setCiudadDescripcion(rs.getString("ciudad_afiliacion"));
//                afiliado.setDes(rs.getString("DESCRIPCION"));
                afiliado.setRazonSocial(rs.getString("ips_primaria"));
//                afiliado.setTipoIdentificacion(rs.getBoolean(""));
//                afiliado.setIpsCiudadCodigo(rs.getInt(""));
                afiliado.setSedeNombre(rs.getString("ips_primaria"));
//                afiliado.setIpsDepartamentoCodigo(rs.getInt(""));
//                afiliado.setDepartamentoCXMNombre(rs.getString(""));
//                afiliado.setBarrioDescripcion(rs.getString(""));
//                afiliado.setLocalDescripcion(rs.getString(""));
//                afiliado.setRegionCodigo(rs.getString(""));
//                afiliado.setCiudadResidencia(rs.getString(""));
//                afiliado.setDepartamentoResidencia(rs.getString(""));
//                afiliado.setCausaDescripcion(rs.getString(""));
//                afiliado.setParentescoDescripcion(rs.getString(""));
//                afiliado.setEstadoCarnetDescripcion(rs.getString(""));
//                afiliado.setEstadoCarnet(rs.getString(""));
//                afiliado.setSexoDescripcion(rs.getString(""));
//                afiliado.setIpsTipoDocumentoDescripcion(rs.getString(""));
//                afiliado.setIpsTipoDocumento(rs.getString(""));
//                afiliado.setIpsTipoDocumentoDescripcion(rs.getString(""));
//                afiliado.setEstadoCivilDescripcion(rs.getString(""));
//                afiliado.setZonaDescripcion(rs.getString(""));
//                afiliado.setOrigenAfiliadioDescripcion(rs.getString(""));
//                afiliado.setCategoriaDescripcion(rs.getString(""));
//                afiliado.setAplicaSubsidioParcial(rs.getString(""));
//                afiliado.setEntidadPencionalDescripcion(rs.getString(""));
//                afiliado.setDiscapacidadDescripcion(rs.getString(""));
//                afiliado.setDiscapacidad2Descripcion(rs.getString(""));
//                afiliado.setAfiliadoAsociado(rs.getBoolean(""));
//                afiliado.setTipoAfiliadoDescripcion(rs.getString(""));
//                afiliado.setBDUADescripcion(rs.getString(""));
//                afiliado.setDepartamentoNacimientoCodigo(rs.getInt(""));
//                afiliado.setCiudadNacimientoCodigo(rs.getInt(""));
//                afiliado.setCabildo(rs.getString(""));
//                afiliado.setComunidad(rs.getString(""));
                afiliado.setIpsPortabilidad(rs.getString("ips_portabilidad"));
//                afiliado.setEmigracionDescripcion(rs.getString(""));
//                afiliado.setFechaSistemaPortabilidad(rs.getDate(""));
//                afiliado.setCarnetizadoEs(rs.getString(""));
//                afiliado.setGrupoEtnico(rs.getString(""));
//                afiliado.setGrupoPoblacionalEs(rs.getString(""));
                afiliado.setDepartamentoEs(rs.getString("departamento_afiliacion"));
                afiliado.setVictima(rs.getString("victima_ley_1448"));
//                afiliado.setConsecutivoHistoria(rs.getBoolean(""));
            }
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (SQLException ex) {
            }
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
            } catch (SQLException ex) {
            }
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
            }
        }
        return afiliado;
    }

}
