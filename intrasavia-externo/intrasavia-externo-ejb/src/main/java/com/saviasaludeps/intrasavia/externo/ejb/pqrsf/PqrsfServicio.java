/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.externo.ejb.pqrsf;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.pqrsf.Pqrsf;
import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.dominio.pqrsf.Afiliado;
import com.saviasaludeps.intrasavia.dominio.pqrsf.Anexo;
import com.saviasaludeps.intrasavia.dominio.pqrsf.Seguimiento;
import com.saviasaludeps.intrasavia.negocio.pqrsf.PqrsfRemoto;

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
@Remote(PqrsfRemoto.class)
@Local(PqrsfLocal.class)
public class PqrsfServicio extends GenericoServicio implements PqrsfLocal, PqrsfRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta, BaseDatos baseDatos) throws Exception {
        int cant = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = ConnectionManagerMySql.getInstance().getConnection(baseDatos);
            String strQuery = "SELECT COUNT(1) cant "
                    + "FROM casos c "
                    + "LEFT JOIN personas p ON p.id = c.personas_id "
                    //      + "LEFT JOIN tipos_identificacion ti ON ti.id = a.tipo_identificacion_id "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "personas.documento":
                            strQuery += "AND p.documento LIKE  '" + (String) e.getValue() + "%' ";
                            break;
                        case "id":
                            strQuery += "AND c.id LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "radicado":
                            strQuery += "AND c.radicado LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "afiliado.documento":
                            strQuery += "AND p.documento LIKE  '" + (String) e.getValue() + "%' ";
                            break;
                        case "numeroRadicado":
                            strQuery += "AND c.radicado LIKE '" + (String) e.getValue() + "%' ";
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
    public List<Pqrsf> consultarLista(ParamConsulta paramConsulta, BaseDatos baseDatos) throws Exception {
        List<Pqrsf> listResult = new ArrayList();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = ConnectionManagerMySql.getInstance().getConnection(baseDatos);
            String strQuery = "SELECT "
                    + "c.id AS id, "
                    + "c.personas_id AS afiliado_id, "
                    + "c.radicado AS numero_radicado, "
                    + "c.mae_solicitud_origen AS estado_actual_id, "
                    + "c.mae_solicitud_estado AS estado_tutela_actual_id, "
                    + "u_departamento.ubicaciones_id  AS pais_id, "
                    + "u_municipio.ubicaciones_id  AS departamento_id, "
                    + "u_municipio.id  AS municipio_id, "
                    + "c.usuario_crea, "
                    + "c.terminal_crea, "
                    + "DATE_FORMAT(c.fecha_hora_crea, '%Y-%m-%d %T') fecha_hora_crea, "
                    + "c.usuario_modifica, "
                    + "c.terminal_modifica, "
                    + "DATE_FORMAT(c.fecha_hora_modifica, '%Y-%m-%d %T') fecha_hora_crea, "
                    + "m_tipo_documento.id AS tipo_identificacion_id, "
                    + "m_tipo_documento.valor AS tipo_identificacion_nombre, "
                    + "p.documento AS identificacion, "
                    + "p.nombres, "
                    + "DATE_FORMAT(p.fecha_nacimiento, '%Y-%m-%d') fecha_nacimiento, "
                    + "p.apellidos, "
                    + "p.direccion AS direccion "
                    + "FROM simsa.casos c INNER JOIN simsa.maestros m_estado ON c.mae_solicitud_origen = m_estado.id "
                    + "INNER JOIN simsa.ubicaciones u_municipio ON c.ubicaciones_id = u_municipio.id "
                    + "INNER JOIN simsa.ubicaciones u_departamento ON u_municipio.ubicaciones_id = u_departamento.id "
                    + "INNER JOIN simsa.personas p ON c.personas_id = p.id "
                    + "INNER JOIN simsa.maestros m_tipo_documento ON p.mae_tipo_documento = m_tipo_documento.id "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                       case "personas.documento":
                            strQuery += "AND p.documento LIKE  '" + (String) e.getValue() + "%' ";
                            break;
                        case "id":
                            strQuery += "AND c.id LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "radicado":
                            strQuery += "AND c.radicado LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "afiliado.documento":
                            strQuery += "AND p.documento LIKE  '" + (String) e.getValue() + "%' ";
                            break;
                        case "numeroRadicado":
                            strQuery += "AND c.radicado LIKE '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                switch (paramConsulta.getOrden()) {
                    case "persona.documento":
                        strQuery += "a.identificacion "
                                + (paramConsulta.isAscendente() ? "ASC" : "DESC");
                        break;
                    case "id":
                        strQuery += "c.id "
                                + (paramConsulta.isAscendente() ? "ASC" : "DESC");
                        break;
                    case "radicado":
                        strQuery += "c.radicado "
                                + (paramConsulta.isAscendente() ? "ASC" : "DESC");
                        break;
                    case "fechaHoraCrea":
                        strQuery += "c.fecha_hora_crea "
                                + (paramConsulta.isAscendente() ? "ASC" : "DESC");
                        break;
                }
                strQuery += " ";
            } else {
                strQuery += "c.id DESC ";
            }
            strQuery += "LIMIT " + paramConsulta.getPrimerRegistro() + ", " + paramConsulta.getRegistrosPagina();
            pstmt = conn.prepareStatement(strQuery);
            rs = pstmt.executeQuery();
            Pqrsf tutela;
            while (rs.next()) {
                tutela = new Pqrsf();
                tutela.setId(rs.getInt("id"));
                tutela.setNumeroTutela(rs.getInt("id"));
                Afiliado afiliado = new Afiliado();
                afiliado.setDocumento(rs.getString("identificacion"));
                afiliado.setPrimerNombre(rs.getString("nombres"));
                afiliado.setSeguindoNombre(rs.getString("apellidos"));
                afiliado.setDireccion(rs.getString("direccion"));
                tutela.setAfiliado(afiliado);
                tutela.setNumeroRadicado(rs.getString("numero_radicado"));
                tutela.setProcesoId((rs.getString("estado_actual_id") == null) ? null : rs.getInt("estado_actual_id"));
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
    public Pqrsf consultar(int id, BaseDatos baseDatos) throws Exception {
        Pqrsf tutela = new Pqrsf();
        Connection conn = null;
        PreparedStatement pstmt = null;
        PreparedStatement pstmtInt = null;
        ResultSet rs = null;
        ResultSet rsInt = null;
        try {
            conn = ConnectionManagerMySql.getInstance().getConnection(baseDatos);
            String strQuery = "SELECT "
                    + "c.id AS id, "
                    + "c.personas_id AS afiliado_id, "
                    + "c.radicado AS numero_radicado, "
                    + "c.mae_solicitud_origen AS estado_actual_id, "
                    + "c.mae_solicitud_estado AS estado_tutela_actual_id, "
                    + "u_departamento.ubicaciones_id  AS pais_id, "
                    + "u_municipio.ubicaciones_id  AS departamento_id, "
                    + "u_municipio.id  AS municipio_id, "
                    + "c.usuario_crea, "
                    + "c.terminal_crea, "
                    + "DATE_FORMAT(c.fecha_hora_crea, '%Y-%m-%d %T') fecha_hora_crea, "
                    + "c.usuario_modifica, "
                    + "c.terminal_modifica, "
                    + "DATE_FORMAT(c.fecha_hora_modifica, '%Y-%m-%d %T') fecha_hora_crea, "
                    + "m_tipo_documento.id AS tipo_identificacion_id, "
                    + "m_tipo_documento.valor AS tipo_identificacion_nombre, "
                    + "p.documento AS identificacion, "
                    + "p.nombres, "
                    + "DATE_FORMAT(p.fecha_nacimiento, '%Y-%m-%d') fecha_nacimiento, "
                    + "p.apellidos, "
                    + "p.direccion AS direccion "
                    + "FROM simsa.casos c INNER JOIN simsa.maestros m_estado ON c.mae_solicitud_origen = m_estado.id "
                    + "INNER JOIN simsa.ubicaciones u_municipio ON c.ubicaciones_id = u_municipio.id "
                    + "INNER JOIN simsa.ubicaciones u_departamento ON u_municipio.ubicaciones_id = u_departamento.id "
                    + "INNER JOIN simsa.personas p ON c.personas_id = p.id "
                    + "INNER JOIN simsa.maestros m_tipo_documento ON p.mae_tipo_documento = m_tipo_documento.id "
                    + "WHERE c.id = '" + String.valueOf(id) + "' "
                    + "ORDER BY c.id DESC "
                    + "LIMIT 1";
            pstmt = conn.prepareStatement(strQuery);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                //Carga Tutela
                tutela = new Pqrsf();
                tutela.setId(rs.getInt("id"));
                tutela.setNumeroTutela(rs.getInt("id"));
                Afiliado afiliado = new Afiliado();
                afiliado.setDocumento(rs.getString("identificacion"));
                afiliado.setPrimerNombre(rs.getString("nombres"));
                afiliado.setSeguindoNombre(rs.getString("apellidos"));
                //afiliado.setPrimerNombre(rs.getString("primer_nombre") + " " + rs.getString("segundo_nombre") + " " + rs.getString("primer_apellido") + " " + rs.getString("segundo_apellido"));
                tutela.setAfiliado(afiliado);
                tutela.setNumeroRadicado(rs.getString("numero_radicado"));
                //tutela.setResponasbleActual(rs.getString("responsable_actual_primer_nombre") + " " + rs.getString("responsable_actual_segundo_nombre") + " " + rs.getString("responsable_actual_primer_apellido") + " " + rs.getString("responsable_actual_Segundo_apellido"));
                //tutela.setAbogadoActual(rs.getString("abogado_primer_nombre") + " " + rs.getString("abogado_segundo_nombre") + " " + rs.getString("abogado_primer_apellido") + " " + rs.getString("abogado_Segundo_apellido"));
                //tutela.setIntegralidad(rs.getBoolean("integralidad"));
                //tutela.setExoneracion(rs.getBoolean("exoneracion"));
                //tutela.setEntregaSucesiva(rs.getBoolean("entrega_sucesiva"));
                tutela.setUsuarioCrea(rs.getString("usuario_crea"));
              //  tutela.setProcesoId((rs.getString("proceso_id") == null) ? null : rs.getInt("proceso_id"));
               // tutela.setEstadoNombre(rsInt.getString("estado"));
               tutela.setEstadoNombre(rs.getString("estado_actual_id"));
                tutela.setEstadoId((rs.getString("estado_actual_id") == null) ? null : rs.getInt("estado_actual_id"));
                tutela.setFechaHoraCrea(rs.getTimestamp("fecha_hora_crea"));
//                Consulta y Carga de Seguimientos
                conn = ConnectionManagerMySql.getInstance().getConnection(baseDatos);
                strQuery = "SELECT "
                        + "mo.nombre as estado, "
                        + "DATE_FORMAT(st.fecha_hora_crea, '%Y-%m-%d %T') fecha_hora_crea, "
                        + "st.id, "
                        + "mt.valor as tipo_seguimiento_tutela_id, "
                        + "mt.nombre as tipo_seguimiento_tutela_nombre, "
                        + "st.usuario_crea as gestor_id, "
                        + "DATE_FORMAT(st.fecha_hora_crea, '%Y-%m-%d')  fecha_seguimiento, "
                        + "st.observacion "
                        + "from simsa.casos t "
                        + "inner join simsa.maestros mo on t.mae_solicitud_origen = mo.id "
                        + "inner join simsa.maestros mt on t.mae_solicitud_estado = mt.id "
                        + "left join simsa.seguimientos st on st.casos_id = t.id "
                        + "WHERE t.id = '" + String.valueOf(id) + "' "
                        + "ORDER BY st.fecha_hora_crea DESC ";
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
//                //Consulta y Carga de Anexos
                strQuery = "SELECT "
                        + "m.nombre as estado_nombre, "
                        + "a.nombre, "
                        + "DATE_FORMAT(a.fecha_hora_crea, '%Y-%m-%d %T') fecha_hora_crea, "
                        + "a.ruta as ruta_archivo "
                        + "from simsa.adjuntos a "
                        + "inner join simsa.casos c on a.casos_id = c.id "
                        + "inner join simsa.maestros m on c.mae_solicitud_origen = m.id "
                        + "WHERE c.id = '" + String.valueOf(id) + "' "
                        + "ORDER BY a.fecha_hora_crea DESC ";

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
