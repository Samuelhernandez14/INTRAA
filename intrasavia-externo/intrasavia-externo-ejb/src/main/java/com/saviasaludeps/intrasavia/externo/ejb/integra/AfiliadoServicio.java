/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.externo.ejb.integra;

import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.dominio.webservices.Afiliado;
import com.saviasaludeps.intrasavia.externo.ejb.generico.ConnectionManagerMySql;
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
                    //                    + "AND (estado_afiliado = 'AC' OR estado_afiliado = 'RE' OR estado_afiliado = 'SU' OR estado_afiliado = '4') "
                    + "AND (estado_afiliado = '1' OR estado_afiliado = '2' OR estado_afiliado = '3 ' OR estado_afiliado = '4') "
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
//                switch (rs.getString("estado_afiliado")) {
//                    case "AC":
//                        afiliado.setEstadoAfiliadoCodigo(1);
//                        afiliado.setEstadoAfiliadoDescripcion("ACTIVO");
//                        break;
//                    case "RE":
//                        afiliado.setEstadoAfiliadoCodigo(2);
//                        afiliado.setEstadoAfiliadoDescripcion("RETIRADO");
//                        break;
//                    case "SU":
//                        afiliado.setEstadoAfiliadoCodigo(3);
//                        afiliado.setEstadoAfiliadoDescripcion("SUSPENDIDO");
//                        break;
//                    case "4":
//                        afiliado.setEstadoAfiliadoCodigo(4);
//                        afiliado.setEstadoAfiliadoDescripcion("INACTIVO");
//                        break;
//                    default:
//                        break;
//                }
                switch (rs.getString("estado_afiliado")) {
                    case "1":
                        afiliado.setEstadoAfiliadoCodigo(1);
                        afiliado.setEstadoAfiliadoDescripcion("ACTIVO");
                        break;
                    case "2":
                        afiliado.setEstadoAfiliadoCodigo(2);
                        afiliado.setEstadoAfiliadoDescripcion("RETIRADO");
                        break;
                    case "3":
                        afiliado.setEstadoAfiliadoCodigo(3);
                        afiliado.setEstadoAfiliadoDescripcion("SUSPENDIDO");
                        break;
                    case "4":
                        afiliado.setEstadoAfiliadoCodigo(4);
                        afiliado.setEstadoAfiliadoDescripcion("INACTIVO");
                        break;
                    default:
                        afiliado.setEstadoAfiliadoCodigo(0);
                        afiliado.setEstadoAfiliadoDescripcion("--");
                        break;
                }
//                afiliado.setEstadoAfiliadoCodigo(rs.getInt(""));
//                afiliado.setCausaEstadoCodigo(rs.getInt(""));
//                afiliado.setParentescoCodigo(rs.getInt(""));
                afiliado.setModeloLiquidacion(rs.getString("descr_liquidacion"));
                int intRegimen = 2;
                if (rs.getString("regimen").equals("Subsidiado")) {
                    intRegimen = 1;
                }
                afiliado.setPlanCodigo(intRegimen);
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
