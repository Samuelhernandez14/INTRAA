/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.externo.ejb.tutela;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.dominio.tutela.Afiliado;
import com.saviasaludeps.intrasavia.dominio.tutela.Anexo;
import com.saviasaludeps.intrasavia.dominio.tutela.Seguimiento;
import com.saviasaludeps.intrasavia.dominio.tutela.Tutela;
import com.saviasaludeps.intrasavia.negocio.tutela.TutelaRemoto;

import com.saviasaludeps.intrasavia.externo.ejb.generico.ConnectionManagerMySql;
import com.saviasaludeps.intrasavia.externo.ejb.utilidades.GenericoServicio;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.persistence.NoResultException;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(TutelaRemoto.class)
@Local(TutelaLocal.class)
public class TutelaServicio extends GenericoServicio implements TutelaLocal, TutelaRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta, BaseDatos baseDatos) throws Exception {
        int cant = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = ConnectionManagerMySql.getInstance().getConnection(baseDatos);
            String strQuery = "SELECT COUNT(1) cant "
                    + "FROM tutelas t "
                    + "LEFT JOIN afiliados a ON a.id = t.afiliado_id "
                    + "LEFT JOIN tipos_identificacion ti ON ti.id = a.tipo_identificacion_id "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "afiliado.documento":
                            strQuery += "AND a.identificacion LIKE  '" + (String) e.getValue() + "%' ";
                            break;
                        case "id":
                            strQuery += "AND t.id LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numeroRadicado":
                            strQuery += "AND t.numero_radicado LIKE '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            pstmt = conn.prepareStatement(strQuery);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                cant = rs.getInt("cant");
            }
        } catch (NoResultException e) {
            cant = 0;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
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
        return cant;
    }

    @Override
    public List<Tutela> consultarLista(ParamConsulta paramConsulta, BaseDatos baseDatos) throws Exception {
        List<Tutela> listResult = new ArrayList();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = ConnectionManagerMySql.getInstance().getConnection(baseDatos);
            String strQuery = "SELECT "
                    + "t.id, "
                    + "t.afiliado_id, "
                    + "t.numero_radicado, "
                    + "t.estado_actual_id, "
                    + "t.estado_tutela_actual_id, "
                    + "t.pais_id, "
                    + "t.departamento_id, "
                    + "t.municipio_id, "
                    + "t.usuario_crea, "
                    + "t.terminal_crea, "
                    + "DATE_FORMAT(t.fecha_hora_crea, '%Y-%m-%d %T') fecha_hora_crea, "
                    + "t.usuario_modifica, "
                    + "t.terminal_modifica, "
                    + "DATE_FORMAT(t.fecha_hora_modifica, '%Y-%m-%d %T') fecha_hora_modifica, "
                    + "a.tipo_identificacion_id, "
                    + "ti.nombre tipo_identificacion_nombre, "
                    + "a.identificacion, "
                    + "a.primer_nombre, "
                    + "a.segundo_nombre, "
                    + "a.primer_apellido, "
                    + "a.segundo_apellido, "
                    + "DATE_FORMAT(a.fecha_nacimiento, '%Y-%m-%d') fecha_nacimiento, "
                    + "a.direccion "
                    + "FROM tutelas t "
                    + "LEFT JOIN afiliados a ON a.id = t.afiliado_id "
                    + "LEFT JOIN tipos_identificacion ti ON ti.id = a.tipo_identificacion_id "
                    //                    + "LEFT JOIN estados_tutela e ON e.id = e.proceso_id "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "afiliado.documento":
                            strQuery += "AND a.identificacion LIKE  '" + (String) e.getValue() + "%' ";
                            break;
                        case "id":
                            strQuery += "AND t.id LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numeroRadicado":
                            strQuery += "AND t.numero_radicado LIKE '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                switch (paramConsulta.getOrden()) {
                    case "afiliado.documento":
                        strQuery += "a.identificacion "
                                + (paramConsulta.isAscendente() ? "ASC" : "DESC");
                        break;
                    case "id":
                        strQuery += "t.id "
                                + (paramConsulta.isAscendente() ? "ASC" : "DESC");
                        break;
                    case "numeroRadicado":
                        strQuery += "t.numero_radicado "
                                + (paramConsulta.isAscendente() ? "ASC" : "DESC");
                        break;
                    case "fechaHoraCrea":
                        strQuery += "t.fecha_hora_crea "
                                + (paramConsulta.isAscendente() ? "ASC" : "DESC");
                        break;
                }
                strQuery += " ";
            } else {
                strQuery += "t.id DESC ";
            }
            strQuery += "LIMIT " + paramConsulta.getPrimerRegistro() + ", " + paramConsulta.getRegistrosPagina();
            pstmt = conn.prepareStatement(strQuery);
            rs = pstmt.executeQuery();
            Tutela tutela;
            while (rs.next()) {
                tutela = new Tutela();
                tutela.setId(rs.getInt("id"));
                tutela.setNumeroTutela(rs.getInt("id"));
                Afiliado afiliado = new Afiliado();
                afiliado.setDocumento(rs.getString("identificacion"));
                afiliado.setPrimerNombre(rs.getString("primer_nombre"));
                afiliado.setSeguindoNombre(rs.getString("segundo_nombre"));
                afiliado.setPrimerApellido(rs.getString("primer_apellido"));
                afiliado.setSeguindoApellido(rs.getString("segundo_apellido"));
                afiliado.setDireccion(rs.getString("direccion"));
                tutela.setAfiliado(afiliado);
                tutela.setNumeroRadicado(rs.getString("numero_radicado"));
//                tutela.setProcesoId((rs.getString("proceso_id") == null) ? null : rs.getInt("proceso_id"));
                tutela.setEstadoId((rs.getString("estado_actual_id") == null) ? null : rs.getInt("estado_actual_id"));
                tutela.setFechaHoraCrea(rs.getTimestamp("fecha_hora_crea"));
                tutela.setUsuarioCrea(rs.getString("usuario_crea"));
                listResult.add(tutela);
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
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
        return listResult;
    }

//    private final String RUTA_SQL_INTEGRA = "integra/";
    @Override
    public Tutela consultar(int id, BaseDatos baseDatos) throws Exception {
        Tutela tutela = null;
        Connection conn = null;
        PreparedStatement pstmt = null;
        PreparedStatement pstmtInt = null;
        ResultSet rs = null;
        ResultSet rsInt = null;
        try {
            conn = ConnectionManagerMySql.getInstance().getConnection(baseDatos);
            String strQuery = "SELECT "
                    + "t.id, "
                    + "t.afiliado_id, "
                    + "t.numero_radicado, "
                    + "t.estado_actual_id, "
                    + "t.estado_tutela_actual_id, "
                    + "t.pais_id, "
                    + "t.departamento_id, "
                    + "t.municipio_id, "
                    + "CONCAT(uc.primer_nombre,' ', uc.segundo_nombre, ' ', uc.primer_apellido, ' ', uc.segundo_apellido) AS usuario_crea, "
                    + "t.terminal_crea, "
                    + "DATE_FORMAT(t.fecha_hora_crea, '%Y-%m-%d %T') fecha_hora_crea, "
                    + "t.usuario_modifica, t.terminal_modifica, "
                    + "DATE_FORMAT(t.fecha_hora_modifica, '%Y-%m-%d %T') fecha_hora_modifica, "
                    + "a.tipo_identificacion_id, "
                    + "ti.nombre tipo_identificacion_nombre, "
                    + "a.identificacion, "
                    + "a.primer_nombre, "
                    + "a.segundo_nombre, "
                    + "a.primer_apellido, "
                    + "a.segundo_apellido, "
                    + "DATE_FORMAT(a.fecha_nacimiento, '%Y-%m-%d') fecha_nacimiento, "
                    + "a.fecha_nacimiento, "
                    + "a.direccion, "
                    + "p.nombre nombre_proceso, "
                    + "u.primer_nombre responsable_actual_primer_nombre, "
                    + "u.segundo_nombre responsable_actual_segundo_nombre, "
                    + "u.primer_apellido responsable_actual_primer_apellido, "
                    + "u.segundo_apellido responsable_actual_segundo_apellido, "
                    + "ua.primer_nombre abogado_primer_nombre, "
                    + "ua.segundo_nombre abogado_segundo_nombre, "
                    + "ua.primer_apellido abogado_primer_apellido, "
                    + "ua.segundo_apellido abogado_segundo_apellido, "
                    + "e.integralidad integralidad, "
                    + "e.exoneracion exoneracion, "
                    + "e.entrega_sucesiva entrega_sucesiva, "
                    + "e.proceso_id "
                    + "FROM tutelas t "
                    + "LEFT JOIN afiliados a ON a.id = t.afiliado_id "
                    + "INNER JOIN tipos_identificacion ti ON ti.id = a.tipo_identificacion_id "
                    + "LEFT JOIN estados_tutela e ON e.tutela_id = t.id "
                    + "INNER JOIN procesos p ON p.id = e.proceso_id "
                    + "INNER JOIN usuarios u ON u.id = e.responsable_actual "
                    + "INNER JOIN usuarios ua ON ua.id = e.abogado_asignado_id "
                    + "INNER JOIN usuarios uc ON t.usuario_crea = uc.usuario "
                    + "WHERE t.id = '" + String.valueOf(id) + "' "
                    + "ORDER BY e.id DESC "
                    + "LIMIT 1";
            pstmt = conn.prepareStatement(strQuery);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                //Carga Tutela
                tutela = new Tutela();
                tutela.setId(rs.getInt("id"));
                tutela.setNumeroTutela(rs.getInt("id"));
                Afiliado afiliado = new Afiliado();
                afiliado.setDocumento(rs.getString("identificacion"));
                afiliado.setPrimerNombre(rs.getString("primer_nombre") + " " + rs.getString("segundo_nombre") + " " + rs.getString("primer_apellido") + " " + rs.getString("segundo_apellido"));
                tutela.setAfiliado(afiliado);
                tutela.setNumeroRadicado(rs.getString("numero_radicado"));
                tutela.setResponasbleActual(rs.getString("responsable_actual_primer_nombre") + " " + rs.getString("responsable_actual_segundo_nombre") + " " + rs.getString("responsable_actual_primer_apellido") + " " + rs.getString("responsable_actual_Segundo_apellido"));
                tutela.setAbogadoActual(rs.getString("abogado_primer_nombre") + " " + rs.getString("abogado_segundo_nombre") + " " + rs.getString("abogado_primer_apellido") + " " + rs.getString("abogado_Segundo_apellido"));
                tutela.setIntegralidad(rs.getBoolean("integralidad"));
                tutela.setExoneracion(rs.getBoolean("exoneracion"));
                tutela.setEntregaSucesiva(rs.getBoolean("entrega_sucesiva"));
                tutela.setUsuarioCrea(rs.getString("usuario_crea"));
                tutela.setProcesoId((rs.getString("proceso_id") == null) ? null : rs.getInt("proceso_id"));
                tutela.setEstadoId((rs.getString("estado_actual_id") == null) ? null : rs.getInt("estado_actual_id"));
                tutela.setFechaHoraCrea(rs.getTimestamp("fecha_hora_crea"));
//                Consulta y Carga de Seguimientos
                conn = ConnectionManagerMySql.getInstance().getConnection(baseDatos);
                strQuery = "SELECT "
                        + "e.nombre estado, "
                        + "DATE_FORMAT(et.fecha_hora_crea, '%Y-%m-%d %T') fecha_hora_crea, "
                        + "st.id, "
                        + "st.estado_tutela_id, "
                        + "st.tipo_seguimiento_tutela_id, "
                        + "ts.nombre tipo_seguimiento_tutela_nombre, "
                        + "st.gestor_id, "
                        + "DATE_FORMAT(st.fecha_seguimiento, '%Y-%m-%d') fecha_seguimiento, "
                        + "st.notificado_id, "
                        + "st.observacion "
                        + "FROM seguimientos_tutela st "
                        + "INNER JOIN estados_tutela et ON et.id = st.estado_tutela_id "
                        + "INNER JOIN tutelas t ON t.id = et.tutela_id "
                        + "INNER JOIN estados e ON e.id = et.estado_id "
                        + "LEFT JOIN tipos_seguimiento_tutela ts ON ts.id = st.tipo_seguimiento_tutela_id "
                        + "WHERE t.id = '" + String.valueOf(id) + "' "
                        + "ORDER BY et.fecha_hora_crea DESC ";
                pstmtInt = conn.prepareStatement(strQuery);
                rsInt = pstmtInt.executeQuery();
                List<Seguimiento> listaSeguimientos = new ArrayList();
                while (rsInt.next()) {
                    Seguimiento seguimiento = new Seguimiento();
                    seguimiento.setTipoSeguimiento(rsInt.getString("tipo_seguimiento_tutela_nombre"));
                    seguimiento.setEstadoNombre(rsInt.getString("estado"));
                    seguimiento.setFechaSseguimiento(rsInt.getString("fecha_seguimiento"));
                    seguimiento.setEstadoFechaHora(rsInt.getTimestamp("fecha_hora_crea"));
                    seguimiento.setObservacion(rsInt.getString("observacion"));
                    listaSeguimientos.add(seguimiento);
                }
                tutela.setListaSeguimientos(listaSeguimientos);
                //Consulta y Carga de Anexos
                strQuery = "SELECT "
                        + "e.nombre estado_nombre, "
                        + "a.nombre, "
                        + "DATE_FORMAT(a.fecha_hora_crea, '%Y-%m-%d %T') fecha_hora_crea, "
                        + "a.ruta_archivo "
                        + "FROM anexos a "
                        + "INNER JOIN estados_tutela et ON et.id = a.estado_tutela_id "
                        + "INNER JOIN estados e ON e.id = et.estado_id "
                        + "INNER JOIN tutelas t ON t.id = et.tutela_id "
                        + "WHERE t.id = '" + String.valueOf(id) + "' "
                        + "ORDER BY et.fecha_hora_crea DESC ";

                pstmtInt = conn.prepareStatement(strQuery);
                rsInt = pstmtInt.executeQuery();
                List<Anexo> listaAnexos = new ArrayList();
                while (rsInt.next()) {
                    Anexo anexo = new Anexo();
                    anexo.setEstadoNombre(rsInt.getString("estado_nombre"));
                    anexo.setNombre(rsInt.getString("nombre"));
                    String ruta = rsInt.getString("ruta_archivo");
                    if (ruta != null) {
                        anexo.setRuta(ruta.replace(" ", ""));
                    }
//                    anexo.setRuta(rsInt.getString("ruta_archivo"));
                    anexo.setEstadoFechaHora(rsInt.getTimestamp("fecha_hora_crea"));
                    listaAnexos.add(anexo);
                }
                tutela.setListaAnexos(listaAnexos);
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
        return tutela;
    }

    @Override
    public HashMap<Integer, String> consultarEstados(BaseDatos baseDatos) throws Exception {
        HashMap<Integer, String> hashResult = new HashMap();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = ConnectionManagerMySql.getInstance().getConnection(baseDatos);
            String strQuery = "SELECT "
                    + "id, "
                    + "nombre "
                    + "FROM estados ";
            pstmt = conn.prepareStatement(strQuery);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                hashResult.put(rs.getInt("id"), rs.getString("nombre"));
            }
        } catch (NoResultException e) {
            hashResult = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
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
        return hashResult;
    }

    @Override
    public HashMap<Integer, String> consultarProcesos(BaseDatos baseDatos) throws Exception {
        HashMap<Integer, String> hashResult = new HashMap();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = ConnectionManagerMySql.getInstance().getConnection(baseDatos);
            String strQuery = "SELECT "
                    + "id, "
                    + "nombre "
                    + "FROM procesos ";
            pstmt = conn.prepareStatement(strQuery);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                hashResult.put(rs.getInt("id"), rs.getString("nombre"));
            }
        } catch (NoResultException e) {
            hashResult = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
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
        return hashResult;
    }

}
