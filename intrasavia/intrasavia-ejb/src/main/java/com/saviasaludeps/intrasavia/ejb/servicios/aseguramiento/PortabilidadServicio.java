/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestador;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.ReportePortabilidad;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados;
import com.saviasaludeps.intrasavia.ejb.entidades.AsegPortabilidades;
import com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.ejb.entidades.AsegUbicaciones;
import static com.saviasaludeps.intrasavia.ejb.servicios.aseguramiento.AfiliadoServicio.castPrestadorSedesEntidadNegocio;
import static com.saviasaludeps.intrasavia.ejb.servicios.aseguramiento.AfiliadoServicio.castUbicacionEntidadNegocio;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.ejb.utilidades.Util;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PortabilidadRemoto;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import org.hibernate.Session;

@Stateless
@Remote(PortabilidadRemoto.class)
@Local(PortabilidadLocal.class)
public class PortabilidadServicio extends GenericoServicio implements PortabilidadRemoto, PortabilidadLocal {

    @Override
    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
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
                            strQuery += "AND a.asegAfiliadosId.numeroDocumento = '" + e.getValue() + "' ";
                            break;
                        case "asegAfiliado.nombres":
                            strQuery += "AND (a.asegAfiliadosId.primerNombre = '" + e.getValue() + "' "
                                    + "OR a.asegAfiliadosId.segundoNombre = '" + e.getValue() + "') ";
                            break;
                        case "asegAfiliado.apellidos":
                            strQuery += "AND (a.asegAfiliadosId.primerApellido = '" + e.getValue() + "' "
                                    + "OR a.asegAfiliadosId.segundoApellido = '" + e.getValue() + "') ";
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
                        case "ubicacion.nombre":
                            strQuery += "AND a.ubicacionesId.nombre = '" + e.getValue() + "' ";
                            break;
                        case "cntPrestadorSede.nombreSede":
                            strQuery += "AND a.cntPrestadorSedesId.nombreSede = '" + e.getValue() + "' ";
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
    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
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
                        strQuery += "AND a.asegAfiliadosId.numeroDocumento = '" + e.getValue() + "' ";
                        break;
                    case "asegAfiliado.nombres":
                        strQuery += "AND (a.asegAfiliadosId.primerNombre = '" + e.getValue() + "' "
                                + "OR a.asegAfiliadosId.segundoNombre = '" + e.getValue() + "') ";
                        break;
                    case "asegAfiliado.apellidos":
                        strQuery += "AND (a.asegAfiliadosId.primerApellido = '" + e.getValue() + "' "
                                + "OR a.asegAfiliadosId.segundoApellido = '" + e.getValue() + "') ";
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
                    case "ubicacion.nombre":
                        strQuery += "AND a.ubicacionesId.nombre = '" + e.getValue() + "' ";
                        break;
                    case "cntPrestadorSede.nombreSede":
                        strQuery += "AND a.cntPrestadorSedesId.nombreSede = '" + e.getValue() + "' ";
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
            } else if (paramConsulta.getOrden().contains("ubicacion.nombre")) {
                strQuery += "a.ubicacionesId.nombre "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else if (paramConsulta.getOrden().contains("cntPrestadorSede.nombreSede")) {
                strQuery += "a.cntPrestadorSedesId.nombreSede "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "a." + paramConsulta.getOrden().replace("asegAfiliado.", "asegAfiliadosId.") + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            }
        } else {
            strQuery += "a.id DESC";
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
            AsegPortabilidades obj = (AsegPortabilidades) getEntityManager().find(AsegPortabilidades.class, id);
            if (obj != null) {
                objRes = castEntidadNegocio(obj);
            }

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
//            getEntityManager().merge(castNegocioEntidad(obj)).getId();            
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Session session = getEntityManager().unwrap(Session.class);
            String strQuery = "UPDATE AsegPortabilidades a SET ";
            strQuery += " a.cntPrestadorSedesId.id = '" + obj.getCntPrestadorSede().getId() + "',";
            strQuery += " a.estadoPortabilidad = " + obj.getEstadoPortabilidad() + ", ";
            strQuery += " a.observacionAseguramiento = '" + obj.getObservacionAseguramiento() + "', ";
            strQuery += " a.fechaHoraModifica = '" + sdf.format(obj.getFechaHoraModifica()) + "', ";
            strQuery += " a.usuarioModifica = '" + obj.getUsuarioModifica() + "', ";
            strQuery += " a.terminalModifica = '" + obj.getTerminalModifica() + "' ";
            // campos objetos 
            if (obj.getEstadoPortabilidad() == AsegPortabilidad.ESTADO_CANCELADA_USUARIO) {
                strQuery += ", a.fechaSolicitudCancelacion = '" + Util.fechaDateAString(obj.getFechaSolicitudCancelacion()) + "'";
                strQuery += ", a.fechaCancelacion = '" + Util.fechaDateAString(obj.getFechaCancelacion()) + "'";
                strQuery += ", a.usuarioCancela = '" + obj.getUsuarioCancela() + "'";
                strQuery += ", a.observacionCancelacion = '" + obj.getObservacionCancelacion() + "'";
            }

            if (obj.getEstadoPortabilidad() == AsegPortabilidad.ESTADO_PRORROGA) {
                strQuery += ", a.periodoFinal = '" + Util.fechaDateAString(obj.getPeriodoFinal()) + "' ";
                strQuery += ", a.tipoPortabilidad = '" + obj.getTipoPortabilidad() + "' ";
                strQuery += ", a.numeroProrroga = '" + obj.getNumeroProrroga() + "' ";
                strQuery += ", a.mesesProrroga = '" + obj.getMesesProrroga() + "' ";
                strQuery += ", a.fechaProrroga = '" + sdf.format(obj.getFechaSolicitudProrroga()) + "' ";
                strQuery += ", a.observacionAseguramiento = '" + obj.getObservacionProrroga() + "' ";
            }

            strQuery += " WHERE a.id = " + obj.getId();
            org.hibernate.Query query = session.createQuery(strQuery);
            query.executeUpdate();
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
    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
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

    @Override
    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public AsegPortabilidad consultarPorAfiliadoIdPortabilidad(int idAfiliado, int idPortabilidad) throws Exception {
        AsegPortabilidad objRes = null;
        try {
            String strQuery = "FROM AsegPortabilidades a "
                    + " WHERE a.asegAfiliadosId.id = " + idAfiliado
                    + " AND a.id = " + idPortabilidad
                    + " ORDER BY a.fechaHoraCrea DESC";
            List<AsegPortabilidades> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            if (!list.isEmpty()) {
                objRes = castEntidadNegocio(list.get(0));
            } else {
                objRes = null;
            }
        } catch (NoResultException e) {
            objRes = null;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return objRes;
    }

    @Override
    public AsegAfiliado consultarAfiliado(Integer tipodocumento, String numeroDocumento) throws Exception {
        AsegAfiliado afiliadoResult = null;
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + " WHERE p.maeTipoDocumentoId = " + tipodocumento
                    + " AND p.numeroDocumento = '" + numeroDocumento + "' "
                    + " ORDER BY p.maeEstadoAfiliacionId ASC";
            List<AsegAfiliados> list = getEntityManager().createQuery(strQuery).getResultList();
            if (!list.isEmpty()) {
                afiliadoResult = castEntidadNegocioLargo(list.get(0));
            } else {
                afiliadoResult = null;
            }
//            AsegAfiliados obj = (AsegAfiliados) getEntityManager().createQuery(strQuery).getSingleResult();
//            afiliadoResult = castEntidadNegocioLargo(obj);
        } catch (NoResultException e) {
            afiliadoResult = null;
        } catch (Exception e) {
            afiliadoResult = null;
        } finally {
            cerrarEntityManager();
        }
        return afiliadoResult;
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
            obj.setAsegAfiliado(AfiliadoServicio.castEntidadNegocioLargo(per.getAsegAfiliadosId()));
        }
        obj.setTipoPortabilidad(per.getTipoPortabilidad());
        obj.setOrigenSolicitud(per.getOrigenSolicitud());
        obj.setPeriodoInicial(per.getPeriodoInicial());
        obj.setPeriodoFinal(per.getPeriodoFinal());
        if (per.getUbicacionesId() != null) {
            obj.setUbicacion(new Ubicacion(per.getUbicacionesId().getId()));
            obj.getUbicacion().setNombre(per.getUbicacionesId().getNombre());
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
        obj.setObservacionProrrogaAnterior(per.getObservacionAseguramiento());
        obj.setNumeroProrroga(per.getNumeroProrroga());
        obj.setMesesProrrogaAnterior(per.getMesesProrroga());
        obj.setFechaSolicitudProrrogaAnterior(per.getFechaProrroga());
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
            per.setUbicacionesId(new AsegUbicaciones(obj.getUbicacion().getId()));
        }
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
        per.setNumeroProrroga(obj.getNumeroProrroga());
        per.setMesesProrroga(obj.getMesesProrroga());
        per.setFechaProrroga(obj.getFechaSolicitudProrroga());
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
        try {

            String strQuery = "SELECT "
                    + "af.primerNombre, "
                    + "af.segundoNombre, "
                    + "af.primerApellido, "
                    + "af.segundoApellido, "
                    + "af.idAfiliado, "
                    + "af.genero, "
                    + "af.numeroDocumento, "
                    + "DATE_FORMAT(af.fechaNacimiento, '%d-%m-%Y'), "
                    + "DATE_FORMAT(af.fechaSisben, '%d-%m-%Y'), "
                    + "ub.nombre, "
                    + "po.estadoPortabilidad, "
                    + "ips.nombreRazonSocial, "
                    + "sdr.nombreSede, "
                    + "DATE_FORMAT(po.periodoInicial, '%d-%m-%Y'), "
                    + "DATE_FORMAT(po.periodoFinal, '%d-%m-%Y') "
                    + "FROM AsegPortabilidades po "
                    + "INNER JOIN po.asegAfiliadosId af "
                    + "INNER JOIN po.ubicacionesId ub "
                    + "INNER JOIN po.cntPrestadorSedesId sdr "
                    + "INNER JOIN sdr.cntPrestadoresId ips "
                    + "WHERE po.id = " + id + " ";

            Query query = getEntityManager().createQuery(strQuery);
            List<Object[]> lista = query.getResultList();
            if (lista.size() > 0) {
                Object[] objeto = lista.get(0);
                reporte.setId(id);
                String nombreCompleto = objeto[0].toString() + " ";
                if (objeto[1] != null) {
                    nombreCompleto = nombreCompleto + objeto[1].toString() + " ";
                }
                nombreCompleto = nombreCompleto + objeto[2].toString() + " " + objeto[3].toString();
                reporte.setStrAfiliado(nombreCompleto);
                reporte.setStrIdentificacion(objeto[6].toString());
                reporte.setStrGenero(objeto[5].toString());
                reporte.setStrFechaNacimiento(objeto[7].toString());
                String fechaSisben = " ";
                if (objeto[8] != null) {
                    fechaSisben = objeto[8].toString();
                }
                reporte.setStrFechaSisben(fechaSisben);
                reporte.setStrMunicipioAfiliacion(objeto[9].toString());
                reporte.setStrEstadoAfiliacion(objeto[10].toString());
                reporte.setStrIpsPortabilidad(objeto[11].toString());
                reporte.setStrSedeIpsPortabilidad(objeto[12].toString());
                reporte.setStrFechaInicial(objeto[13].toString());
                reporte.setStrFechaFinal(objeto[14].toString());
            }

        } catch (NoResultException e) {
            reporte = new ReportePortabilidad();
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            cerrarEntityManager();
        }
        return reporte;
    }

    public static AsegAfiliado castEntidadNegocioLargo(AsegAfiliados per) {
        AsegAfiliado obj = new AsegAfiliado();
        obj.setId(per.getId());
        obj.setIdAfiliado(per.getIdAfiliado());
        obj.setSerialBdua(per.getSerialBdua());
        obj.setRegistroBdua(per.getRegistroBdua());
        obj.setPrimerNombre(per.getPrimerNombre());
        obj.setSegundoNombre(per.getSegundoNombre());
        obj.setPrimerApellido(per.getPrimerApellido());
        obj.setSegundoApellido(per.getSegundoApellido());
        obj.setFechaNacimiento(per.getFechaNacimiento());
        obj.setGenero(per.getGenero());
        obj.setFechaExpedicionCedula(per.getFechaExpedicionCedula());
        obj.setMaeTipoDocumento(per.getMaeTipoDocumentoId());
        obj.setNumeroDocumento(per.getNumeroDocumento());
        obj.setMaeTipoDocumentoCf(per.getMaeTipoDocumentoCfId());
        obj.setNumeroDocumentoCf(per.getNumeroDocumentoCf());
        obj.setFechaAfiliacionSgsss(per.getFechaAfiliacionSgsss());
        obj.setFechaAfiliacionEps(per.getFechaAfiliacionEps());
        obj.setFechaEgresoEps(per.getFechaEgresoEps());
        obj.setFechaCambioEstadoEps(per.getFechaCambioEstadoEps());
        obj.setTipoBeneficiario(per.getTipoBeneficiario());
        obj.setMaeEstadoAfiliacion(per.getMaeEstadoAfiliacionId());
        obj.setMaeOrigenAfiliado(per.getMaeOrigenAfiliadoId());
        obj.setParentescoCotizante(per.getParentescoCotizante());
        obj.setAutorizaEnvioSms(per.getAutorizaEnvioSms());
        obj.setAutorizaEnvioEmail(per.getAutorizaEnvioEmail());
        obj.setTelefonoFijo(per.getTelefonoFijo());
        obj.setTelefonoMovil(per.getTelefonoMovil());
        obj.setEmail(per.getEmail());
        obj.setZona(per.getZona());
        obj.setDireccionResidencia(per.getDireccionResidencia());
        obj.setBarrio(per.getBarrio());
        obj.setRegimen(per.getRegimen());
        obj.setNivelSisben(per.getNivelSisben());
        if (per.getPuntajeSisben() != null) {
            obj.setPuntajeSisben(per.getPuntajeSisben().doubleValue());
        }
        obj.setFichaSisben(per.getFichaSisben());
        obj.setFechaSisben(per.getFechaSisben());
        obj.setCategoriaIbc(per.getCategoriaIbc());
        obj.setTienePortabilidad(per.getTienePortabilidad());
        obj.setFechaPortabilidad(per.getFechaPortabilidad());
        obj.setTipoCotizante(per.getTipoCotizante());
        obj.setDiscapacidad(per.getDiscapacidad());
        obj.setTipoDiscapacidad(per.getTipoDiscapacidad());
        obj.setCondicionDiscapacidad(per.getCondicionDiscapacidad());
        obj.setFechaIniciodiscapacidad(per.getFechaIniciodiscapacidad());
        obj.setFechaFinDiscapacidad(per.getFechaFinDiscapacidad());
        obj.setMaeGrupoPoblacional(per.getMaeGrupoPoblacionalId());
        obj.setVictima(per.getVictima());
        obj.setEtnia(per.getEtnia());
        obj.setMaeCausaNovedad(per.getMaeCausaNovedadId());
        obj.setFechaReactivacion(per.getFechaReactivacion());
        obj.setEstadoCivil(per.getEstadoCivil());
        obj.setFechaMovilidad(per.getFechaMovilidad());
        obj.setModeloLiquidacion(per.getModeloLiquidacion());
        obj.setMaeTipoDocumentoAportante(per.getMaeTipoDocumentoAportanteId());
        obj.setNumeroDocumentoAportante(per.getNumeroDocumentoAportante());
        obj.setMaeActividadEconomica(per.getMaeActividadEconomicaId());
        obj.setMaeArl(per.getMaeArlId());
        obj.setMaeAfp(per.getMaeAfpId());
        obj.setMaeCajaCompensacion(per.getMaeCajaCompensacionId());
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setObservacionNovedad(per.getObservacion());
        if (per.getPrimariaCntPrestadorSedesId() != null) {
            obj.setPrimariaPrestadorSede(castPrestadorSedesEntidadNegocio(per.getPrimariaCntPrestadorSedesId()));
        }
        if (per.getPortabilidadCntPrestadorSedesId() != null) {
            obj.setPortabilidadPrestadorSede(castPrestadorSedesEntidadNegocio(per.getPortabilidadCntPrestadorSedesId()));
        }
        if (per.getNacimientoUbicacionesId() != null) {
            obj.setNacimientoUbicacion(castUbicacionEntidadNegocio(per.getNacimientoUbicacionesId()));
        }
        if (per.getAfiliacionUbicacionesId() != null) {
            obj.setAfiliacionUbicacion(castUbicacionEntidadNegocio(per.getAfiliacionUbicacionesId()));
        }
        return obj;
    }

}
