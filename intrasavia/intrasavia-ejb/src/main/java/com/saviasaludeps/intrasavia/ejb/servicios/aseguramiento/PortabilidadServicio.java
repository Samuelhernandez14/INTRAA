/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestador;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.ReportePortabilidad;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados;
import com.saviasaludeps.intrasavia.ejb.entidades.AsegPortabilidades;
import com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.ejb.entidades.Ubicaciones;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PortabilidadRemoto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

@Stateless
@Remote(PortabilidadRemoto.class)
@Local(PortabilidadLocal.class)
public class PortabilidadServicio extends GenericoServicio implements PortabilidadRemoto, PortabilidadLocal {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(a) FROM AsegPortabilidades a "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null && !paramConsulta.getFiltros().isEmpty()) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND a.id = " + e.getValue() + " ";
                            break;
                        case "estadoPortabilidad":
                            strQuery += "AND a.estadoPortabilidad = " + e.getValue() + " ";
                            break;
                        case "asegAfiliado.maeTipoDocumento":
                            strQuery += "AND a.asegAfiliadosId.maeTipoDocumentoId = " + e.getValue() + " ";
                            break;
                        case "asegAfiliado.numeroDocumento":
                            strQuery += "AND a.asegAfiliadosId.numeroDocumento LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "asegAfiliado.nombres":
                            strQuery += "AND (a.asegAfiliadosId.primerNombre LIKE '%" + e.getValue() + "%' "
                                    + "OR a.asegAfiliadosId.segundoNombre LIKE '%" + e.getValue() + "%') ";
                            break;
                        case "asegAfiliado.apellidos":
                            strQuery += "AND (a.asegAfiliadosId.primerApellido LIKE '%" + e.getValue() + "%' "
                                    + "OR a.asegAfiliadosId.segundoApellido LIKE '%" + e.getValue() + "%') ";
                            break;
                        case "asegAfiliado.genero":
                            strQuery += "AND a.asegAfiliadosId.genero = " + e.getValue() + " ";
                            break;
                        case "periodoInicial":
                            strQuery += "AND a.periodoInicial = " + e.getValue() + " ";
                            break;
                        case "periodoFinal":
                            strQuery += "AND a.periodoFinal = " + e.getValue() + " ";
                            break;
                        case "tipoPortabilidad":
                            strQuery += "AND a.tipoPortabilidad = " + e.getValue() + " ";
                            break;
                        case "origenSolicitud":
                            strQuery += "AND a.origenSolicitud = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .getSingleResult();
        } catch (NoResultException e) {
            cant = 0;
        } catch (NumberFormatException e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return cant;
    }

    @Override
    public List<AsegPortabilidad> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<AsegPortabilidad> listResult = new ArrayList();
        String strQuery = "FROM AsegPortabilidades a "
                + "WHERE 1 = 1 ";
        if (paramConsulta.getFiltros() != null && !paramConsulta.getFiltros().isEmpty()) {
            for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                switch ((String) e.getKey()) {
                    case "id":
                        strQuery += "AND a.id = " + e.getValue() + " ";
                        break;
                    case "estadoPortabilidad":
                        strQuery += "AND a.estadoPortabilidad = " + e.getValue() + " ";
                        break;
                    case "asegAfiliado.maeTipoDocumento":
                        strQuery += "AND a.asegAfiliadosId.maeTipoDocumentoId = " + e.getValue() + " ";
                        break;
                    case "asegAfiliado.numeroDocumento":
                        strQuery += "AND a.asegAfiliadosId.numeroDocumento LIKE '%" + e.getValue() + "%' ";
                        break;
                    case "asegAfiliado.nombres":
                        strQuery += "AND (a.asegAfiliadosId.primerNombre LIKE '%" + e.getValue() + "%' "
                                + "OR a.asegAfiliadosId.segundoNombre LIKE '%" + e.getValue() + "%') ";
                        break;
                    case "asegAfiliado.apellidos":
                        strQuery += "AND (a.asegAfiliadosId.primerApellido LIKE '%" + e.getValue() + "%' "
                                + "OR a.asegAfiliadosId.segundoApellido LIKE '%" + e.getValue() + "%') ";
                        break;
                    case "asegAfiliado.genero":
                        strQuery += "AND a.asegAfiliadosId.genero = " + e.getValue() + " ";
                        break;
                    case "periodoInicial":
                        strQuery += "AND a.periodoInicial = " + e.getValue() + " ";
                        break;
                    case "periodoFinal":
                        strQuery += "AND a.periodoFinal = " + e.getValue() + " ";
                        break;
                    case "tipoPortabilidad":
                        strQuery += "AND a.tipoPortabilidad = " + e.getValue() + " ";
                        break;
                    case "origenSolicitud":
                        strQuery += "AND a.origenSolicitud = " + e.getValue() + " ";
                        break;
                }
            }
        }
        strQuery += "ORDER BY ";
        if (paramConsulta.getOrden() != null) {
            if (paramConsulta.getOrden().contains("asegAfiliado.nombres")) {
                strQuery += "a.asegAfiliadosId.primerNombre "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
                strQuery += ", a.asegAfiliadosId.segundoNombre "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else if (paramConsulta.getOrden().contains("asegAfiliado.apellidos")) {
                strQuery += "a.asegAfiliadosId.primerApellido "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
                strQuery += ", a.asegAfiliadosId.segundoApellido "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else if (paramConsulta.getOrden().contains("asegAfiliado.maeTipoDocumento")) {
                strQuery += "a.asegAfiliadosId.maeTipoDocumentoId "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "a." + paramConsulta.getOrden().replace("asegAfiliado.", "asegAfiliadosId.") + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            }
        } else {
            strQuery += "a.fechaHoraCrea DESC";
        }
        List<AsegPortabilidades> list = getEntityManager().createQuery(strQuery)
                .setFirstResult(paramConsulta.getPrimerRegistro())
                .setMaxResults(paramConsulta.getRegistrosPagina())
                .getResultList();
        for (AsegPortabilidades per : list) {
            listResult.add(castEntidadNegocioLista(per));
        }
        return listResult;
    }

    @Override
    public AsegPortabilidad consultar(int id) throws Exception {
        AsegPortabilidad objRes = null;
        try {
            objRes = castEntidadNegocio((AsegPortabilidades) getEntityManager().find(AsegPortabilidades.class, id));
        } catch (NoResultException e) {
            objRes = null;
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return objRes;
    }

    @Override
    public int insertar(AsegPortabilidad obj) throws Exception {
        int _id = 0;
        try {
            _id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(_id);
        } catch (NoResultException e) {
            _id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return _id;
    }

    @Override
    public void actualizar(AsegPortabilidad obj) throws Exception {
        try {
            getEntityManager().merge(castNegocioEntidad(obj)).getId();
        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public AsegPortabilidad eliminar(int id) throws Exception {
        AsegPortabilidad obj = null;
        try {
            AsegPortabilidades ent = getEntityManager().find(AsegPortabilidades.class, id);
            if (ent != null) {
                obj = castEntidadNegocio(ent);
                getEntityManager().remove(ent);
            }
        } catch (NoResultException e) {
            obj = null;
        } catch (Exception e) {
            Exception(ELIMINAR, e);
        } finally {
            cerrarEntityManager();
        }
        return obj;
    }

    @Override
    public List<AsegPortabilidad> consultarPorAfiliado(int id) throws Exception {
        List<AsegPortabilidad> listResult = new ArrayList();
        try {
            String strQuery = "FROM AsegPortabilidades a "
                    + " WHERE a.asegAfiliadosId.id = " + id
                    + " ORDER BY a.fechaHoraCrea DESC";
            List<AsegPortabilidades> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (AsegPortabilidades per : list) {
                listResult.add(castEntidadNegocio(per));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    
    public static AsegPortabilidad castEntidadNegocioLista(AsegPortabilidades per) {
        AsegPortabilidad obj = new AsegPortabilidad();
        obj.setId(per.getId());
        obj.setPeriodoInicial(per.getPeriodoInicial());
        obj.setPeriodoFinal(per.getPeriodoFinal());
        obj.setOrigenSolicitud(per.getOrigenSolicitud());
        obj.setTipoPortabilidad(per.getTipoPortabilidad());
        obj.setEstadoPortabilidad(per.getEstadoPortabilidad());
        if (per.getAsegAfiliadosId() != null) {
            obj.setAsegAfiliado(
                    new AsegAfiliado(
                            per.getAsegAfiliadosId().getId(),
                            per.getAsegAfiliadosId().getIdAfiliado(),
                            per.getAsegAfiliadosId().getPrimerNombre(),
                            per.getAsegAfiliadosId().getSegundoNombre(),
                            per.getAsegAfiliadosId().getPrimerApellido(),
                            per.getAsegAfiliadosId().getSegundoApellido(),
                            per.getAsegAfiliadosId().getGenero(),
                            per.getAsegAfiliadosId().getMaeTipoDocumentoId(),
                            per.getAsegAfiliadosId().getNumeroDocumento()
                    )
            );
        }
        if (per.getUbicacionesId() != null) {
            obj.setUbicacion(new Ubicacion(per.getUbicacionesId().getId()));
        }
        if (per.getCntPrestadorSedesId() != null) {
            CntPrestador prestador = new CntPrestador(
                    per.getCntPrestadorSedesId().getCntPrestadoresId().getId(),
                    per.getCntPrestadorSedesId().getCntPrestadoresId().getNombreRazonSocial()
            );
            obj.setCntPrestadorSede(
                    new CntPrestadorSede(
                            per.getCntPrestadorSedesId().getId(),
                            per.getCntPrestadorSedesId().getNombreSede(),
                            prestador
                    )
            );
        }
        return obj;
    }

    public static AsegPortabilidad castEntidadNegocio(AsegPortabilidades per) {
        AsegPortabilidad obj = new AsegPortabilidad();
        obj.setId(per.getId());
        if (per.getAsegAfiliadosId() != null) {
            obj.setAsegAfiliado(AfiliadoServicio.castEntidadNegocio(per.getAsegAfiliadosId()));
        }
        obj.setTipoPortabilidad(per.getTipoPortabilidad());
        obj.setOrigenSolicitud(per.getOrigenSolicitud());
        obj.setPeriodoInicial(per.getPeriodoInicial());
        obj.setPeriodoFinal(per.getPeriodoFinal());        
        if (per.getUbicacionesId() != null) {
            obj.setUbicacion(new Ubicacion(per.getUbicacionesId().getId()));
        }
        obj.setDireccion(per.getDireccion());
        obj.setTelefonoContacto(per.getTelefonoContacto());
        obj.setTelefonoContacto2(per.getTelefonoContacto2());
        obj.setCorreoElectronico(per.getCorreoElectronico());
        obj.setObservacionUsuario(per.getObservacionUsuario());        
        if (per.getCntPrestadorSedesId() != null) {
            CntPrestador prestador = new CntPrestador(
                    per.getCntPrestadorSedesId().getCntPrestadoresId().getId(),
                    per.getCntPrestadorSedesId().getCntPrestadoresId().getNombreRazonSocial()
            );
            obj.setCntPrestadorSede(
                    new CntPrestadorSede(
                            per.getCntPrestadorSedesId().getId(),
                            per.getCntPrestadorSedesId().getNombreSede(),
                            prestador
                    )
            );
        }
        obj.setEstadoPortabilidad(per.getEstadoPortabilidad());
        obj.setObservacionAseguramiento(per.getObservacionAseguramiento());
        obj.setFechaSolicitudCancelacion(per.getFechaSolicitudCancelacion());
        obj.setFechaCancelacion(per.getFechaCancelacion());
        obj.setUsuarioCancela(per.getUsuarioCancela());
        obj.setObservacionCancelacion(per.getObservacionCancelacion());
        //Auditoría
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        return obj;
    }

    public static AsegPortabilidades castNegocioEntidad(AsegPortabilidad obj) {
        AsegPortabilidades per = new AsegPortabilidades();
        per.setId(obj.getId());
        if (obj.getAsegAfiliado() != null) {
            per.setAsegAfiliadosId(new AsegAfiliados(obj.getAsegAfiliado().getId()));
        }
        per.setTipoPortabilidad(obj.getTipoPortabilidad());
        per.setOrigenSolicitud(obj.getOrigenSolicitud());
        per.setPeriodoInicial(obj.getPeriodoInicial());
        per.setPeriodoFinal(obj.getPeriodoFinal());
        if (obj.getUbicacion() != null) {
            per.setUbicacionesId(new Ubicaciones(obj.getUbicacion().getId()));        }
        per.setDireccion(obj.getDireccion());
        per.setTelefonoContacto(obj.getTelefonoContacto());
        per.setTelefonoContacto2(obj.getTelefonoContacto2());
        per.setCorreoElectronico(obj.getCorreoElectronico());
        per.setObservacionUsuario(obj.getObservacionUsuario());        
        if (obj.getCntPrestadorSede() != null) {
            per.setCntPrestadorSedesId(new CntPrestadorSedes(obj.getCntPrestadorSede().getId()));
        }
        per.setEstadoPortabilidad(obj.getEstadoPortabilidad());
        per.setObservacionAseguramiento(obj.getObservacionAseguramiento());
        per.setFechaSolicitudCancelacion(obj.getFechaSolicitudCancelacion());
        per.setFechaCancelacion(obj.getFechaCancelacion());
        per.setUsuarioCancela(obj.getUsuarioCancela());
        per.setObservacionCancelacion(obj.getObservacionCancelacion());
        //Audotiría
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setUsuarioModifica(obj.getUsuarioModifica());
        return per;
    }

    @Override
    public ReportePortabilidad reportePortabilidad(String id) {
        ReportePortabilidad reporte = new ReportePortabilidad();
        Connection dbConnection = null;
        try {
            
            String strQuery = "SELECT "
                            +  "af.primer_nombre AS primer_nombre, "
                            +  "af.segundo_nombre AS segundo_nombre, "
                            +  "af.primer_apellido AS primer_apellido, "
                            +  "af.segundo_apellido AS segundo_apellido, "
                            +  "af.id_afiliado AS identificacion, "
                            +  "ge.nombre AS genero, "
                            +  "af.numero_documento AS documento, "
                            +  "af.fecha_nacimiento AS fecha_nacimiento, "
                            +  "af.fecha_sisben AS fecha_sisben, "
                            +  "ua.nombre AS ubicacion, "
                            +  "po.estado_portabilidad AS estado, "
                            +  "ips.nombre_razon_social AS ips_nombre, "
                            +  "sdpr.nombre_sede AS ips_sede, "
                            +  "po.periodo_inicial AS fecha_inicial, "
                            +  "po.periodo_final AS fecha_final "
                            +  "FROM intra_savia.aseg_portabilidades po " 
                            +  "INNER JOIN intra_savia.aseg_afiliados af ON po.aseg_afiliados_id = af.id "
                            +  "INNER JOIN intra_savia.ubicaciones ua ON po.ubicaciones_id = ua.id "
                            +  "INNER JOIN intra_savia.maestros ge ON af.genero = ge.id "
                            +  "INNER JOIN intra_savia.cnt_prestador_sedes sdpr ON po.cnt_prestador_sedes_id = sdpr.id "
                            +  "INNER JOIN intra_savia.cnt_prestadores ips ON sdpr.cnt_prestadores_id = ips.id "
                            +  "WHERE po.id = "+id+" "
                            +  "LIMIT 1; ";
            
            dbConnection = getConnection();
            PreparedStatement preparedStatement = dbConnection.prepareStatement(strQuery);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            while(resultSet.next()){
                reporte.setId(id);
                String nombreCompleto = resultSet.getString("primer_nombre") + " "
                                        + resultSet.getString("segundo_nombre") + " "
                                        + resultSet.getString("primer_apellido") + " "
                                        + resultSet.getString("segundo_apellido") + " ";
                reporte.setStrAfiliado(nombreCompleto);
                reporte.setStrIdentificacion(resultSet.getString("documento"));
                reporte.setStrGenero(resultSet.getString("genero"));
                reporte.setDtmFechaNacimiento(resultSet.getDate("fecha_nacimiento"));
                reporte.setDtmFechaSisben(resultSet.getDate("fecha_sisben"));
                reporte.setStrMunicipioAfiliacion(resultSet.getString("ubicacion"));
                reporte.setStrEstadoAfiliacion(resultSet.getString("estado"));
                reporte.setStrIpsPortabilidad(resultSet.getString("ips_nombre"));
                reporte.setStrSedeIpsPortabilidad(resultSet.getString("ips_sede"));
                reporte.setDtmFechaInicial(resultSet.getDate("fecha_inicial"));
                reporte.setDtmFechaFinal(resultSet.getDate("fecha_final"));
                
            }
            
            
        } catch (NoResultException e) {
            reporte = new ReportePortabilidad();
        } catch (Exception e) {
            System.out.println(e);
        }finally {
            cerrarEntityManager();
            if(dbConnection != null){
                try {
                    dbConnection.close();
                } catch (SQLException ex) {
                    Logger.getLogger(AfiliadoServicio.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            
        }
        return reporte;
    }

}
