/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.especial;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.especial.PeAfiliadosPrograma;
import com.saviasaludeps.intrasavia.dominio.especial.PePrograma;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados;
import com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.ejb.entidades.PeAfiliadosProgramas;
import com.saviasaludeps.intrasavia.ejb.entidades.PeProgramas;
import com.saviasaludeps.intrasavia.ejb.entidades.Usuarios;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.especial.PeAfiliadosProgramaRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author Jaime Andres Olarte
 */
@Stateless
@Remote(PeAfiliadosProgramaRemoto.class)
@Local(PeAfiliadosProgramaLocal.class)
public class PeAfiliadosProgramaServicio extends GenericoServicio implements PeAfiliadosProgramaLocal, PeAfiliadosProgramaRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM PeAfiliadosProgramas p "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = '" + (String) e.getValue() + "' ";
                            break;
                        case "estado":
                            strQuery += "AND p.estado = '" + (String) e.getValue() + "' ";
                            break;
                        case "asegAfiliado.maeTipoDocumento":
                            strQuery += "AND p.asegAfiliadosId.maeTipoDocumentoId = '" + (String) e.getValue() + "' ";
                            break;
                        case "asegAfiliado.numeroDocumento":
                            strQuery += "AND p.asegAfiliadosId.numeroDocumento = '" + (String) e.getValue() + "' ";
                            break;
                        case "asegAfiliado.nombres":
                            strQuery += "AND (p.asegAfiliadosId.primerNombre = '" + e.getValue() + "' "
                                    + "OR p.asegAfiliadosId.segundoNombre = '" + e.getValue() + "') ";
                            break;
                        case "asegAfiliado.apellidos":
                            strQuery += "AND (p.asegAfiliadosId.primerApellido = '" + e.getValue() + "' "
                                    + "OR p.asegAfiliadosId.segundoApellido = '" + e.getValue() + "') ";
                            break;
                        case "asegAfiliado.genero":
                            strQuery += "AND p.asegAfiliadosId.genero = " + e.getValue() + " ";
                            break;
                        case "asegAfiliado.afiliacionUbicacion.nombre":
                            strQuery += "AND p.afiliacionUbicacionesId.nombre = '" + e.getValue() + "' ";
                            break;
                        case "asegAfiliado.maeEstadoAfiliacion":
                            strQuery += "AND p.asegAfiliadosId.maeEstadoAfiliacionId = '" + e.getValue() + "' ";
                            break;
                        case "asegAfiliado.regimen":
                            strQuery += "AND p.asegAfiliadosId.regimen = '" + e.getValue() + "' ";
                            break;
                        case "pePrograma.descripcionPrograma":
                            strQuery += "AND p.peProgramasId.descripcionPrograma = '" + e.getValue() + "' ";
                            break;
                        case "maeDxPrincipalId":
                            strQuery += "AND p.maeDxPrincipalId = '" + e.getValue() + "' ";
                            break;
                        case "maeDx2Id":
                            strQuery += "AND p.maeDx2Id = '" + e.getValue() + "' ";
                            break;
                        case "maeDx3Id":
                            strQuery += "AND p.maeDx3Id = '" + e.getValue() + "' ";
                            break;
                        case "maeRegionCorporalId":
                            strQuery += "AND p.maeRegionCorporalId = '" + e.getValue() + "' ";
                            break;
                        case "pePrograma.usuariosId.nombre":
                            strQuery += "AND p.peProgramasId.usuariosId.nombre = '" + e.getValue() + "' ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .getSingleResult();
        } catch (NoResultException e) {
            cant = 0;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return cant;
    }

    @Override
    public List<PeAfiliadosPrograma> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<PeAfiliadosPrograma> listResult = new ArrayList();
        try {
            String strQuery = "SELECT p FROM PeAfiliadosProgramas p "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = '" + (String) e.getValue() + "' ";
                            break;
                        case "activo":
                            strQuery += "AND p.activo = '" + (String) e.getValue() + "' ";
                            break;
                        case "asegAfiliado.maeTipoDocumento":
                            strQuery += "AND p.asegAfiliadosId.maeTipoDocumentoId = '" + (String) e.getValue() + "' ";
                            break;
                        case "asegAfiliado.numeroDocumento":
                            strQuery += "AND p.asegAfiliadosId.numeroDocumento = '" + (String) e.getValue() + "' ";
                            break;
                        case "asegAfiliado.nombres":
                            strQuery += "AND (p.asegAfiliadosId.primerNombre = '" + e.getValue() + "' "
                                    + "OR p.asegAfiliadosId.segundoNombre = '" + e.getValue() + "') ";
                            break;
                        case "asegAfiliado.apellidos":
                            strQuery += "AND (p.asegAfiliadosId.primerApellido = '" + e.getValue() + "' "
                                    + "OR p.asegAfiliadosId.segundoApellido = '" + e.getValue() + "') ";
                            break;
                        case "asegAfiliado.genero":
                            strQuery += "AND p.asegAfiliadosId.genero = " + e.getValue() + " ";
                            break;
                        case "asegAfiliado.afiliacionUbicacion.nombre":
                            strQuery += "AND p.afiliacionUbicacionesId.nombre = '" + e.getValue() + "' ";
                            break;
                        case "asegAfiliado.maeEstadoAfiliacion":
                            strQuery += "AND p.asegAfiliadosId.maeEstadoAfiliacionId = '" + e.getValue() + "' ";
                            break;
                        case "asegAfiliado.regimen":
                            strQuery += "AND p.asegAfiliadosId.regimen = '" + e.getValue() + "' ";
                            break;
                        case "pePrograma.descripcionPrograma":
                            strQuery += "AND p.peProgramasId.descripcionPrograma = '" + e.getValue() + "' ";
                            break;
                        case "maeDxPrincipalId":
                            strQuery += "AND p.maeDxPrincipalId = '" + e.getValue() + "' ";
                            break;
                        case "maeDx2Id":
                            strQuery += "AND p.maeDx2Id = '" + e.getValue() + "' ";
                            break;
                        case "maeDx3Id":
                            strQuery += "AND p.maeDx3Id = '" + e.getValue() + "' ";
                            break;
                        case "maeRegionCorporalId":
                            strQuery += "AND p.maeRegionCorporalId = '" + e.getValue() + "' ";
                            break;
                        case "pePrograma.usuariosId.nombre":
                            strQuery += "AND p.peProgramasId.usuariosId.nombre = '" + e.getValue() + "' ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "p." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "p.id DESC";
            }
            List<PeAfiliadosProgramas> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (PeAfiliadosProgramas per : list) {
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
    public PeAfiliadosPrograma consultar(int id) throws Exception {
        PeAfiliadosPrograma objResult = new PeAfiliadosPrograma();
        
        try {
            objResult = castEntidadNegocio((PeAfiliadosProgramas) getEntityManager().find(PeAfiliadosProgramas.class, id));
        } catch (NoResultException e) {
            objResult = null;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        
        return objResult;
    }
    
    @Override
    public List<PeAfiliadosPrograma> consultarAfiliados(int idAfiliado) throws Exception {
        List<PeAfiliadosPrograma> listResult = new ArrayList<>();
        try {
            String strQuery = "SELECT p FROM PeAfiliadosProgramas p WHERE p.asegAfiliadosId.id = :id ";

            List<PeAfiliadosProgramas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("id", idAfiliado)
                    .getResultList();
            for (PeAfiliadosProgramas per : list) {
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
    public int insertar(PeAfiliadosPrograma obj) throws Exception {
        int id = 0;
        try {
            id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(id);
        } catch (NoResultException e) {
            id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return id;
    }

    public void actualizar(PeAfiliadosPrograma obj) throws Exception {
        try {
            String sql = "UPDATE PeAfiliadosProgramas SET "
                    + "activo = :activo, "
                    + "maeCausaActivoId = :maeCausaActivoId, "
                    + "maeCausaInactivoId = :maeCausaInactivoId, "
                    + "fechaInicioPrograma = :fechaInicioPrograma, "
                    + "fechaFinPrograma = :fechaFinPrograma, "
                    + "maeDxPrincipalId = :maeDxPrincipalId, "
                    + "maeDx2Id = :maeDx2Id, "
                    + "maeDx3Id = :maeDx3Id, "
                    + "fechaDiagnostico = :fechaDiagnostico, "
                    + "maeRegionCorporalId = :maeRegionCorporalId, "
                    + "maeMedioDxId = :maeMedioDxId, "
                    + "usuarioCrea = :usuarioCrea, "
                    + "terminalCrea = :terminalCrea, "
                    + "fechaHoraCrea = :fechaHoraCrea, "
                    + "usuarioModifica = :usuarioModifica, "
                    + "terminalModifica = :terminalModifica, "
                    + "fechaHoraModifica = :fechaHoraModifica, "
                    + "peProgramasId.id = :peProgramasId, "
                    + "asegAfiliadosId.id = :asegAfiliadosId, "
                    + "usuariosId.id = :usuariosId, "
                    + "cntPrestadorSedesId.id = :cntPrestadorSedesId "
                    + "WHERE id = :id";

            Query query = getEntityManager().createQuery(sql);
            query.setParameter("id", obj.getId());
            query.setParameter("activo", obj.getActivo());
            query.setParameter("maeCausaActivoId", obj.getMaeCausaActivo());
            query.setParameter("maeCausaInactivoId", obj.getMaeCausaInactivo());
            query.setParameter("fechaInicioPrograma", obj.getFechaInicioPrograma());
            query.setParameter("fechaFinPrograma", obj.getFechaFinPrograma());
            query.setParameter("maeDxPrincipalId", obj.getMaeDxPrincipalId());
            query.setParameter("maeDx2Id", obj.getMaeDx2Id());
            query.setParameter("maeDx3Id", obj.getMaeDx3Id());
            query.setParameter("fechaDiagnostico", obj.getFechaDiagnostico());
            query.setParameter("maeRegionCorporalId", obj.getMaeRegionCorporalId());
            query.setParameter("maeMedioDxId", obj.getMaeMedioDxId());
            query.setParameter("usuarioCrea", obj.getUsuarioCrea());
            query.setParameter("terminalCrea", obj.getTerminalCrea());
            query.setParameter("fechaHoraCrea", obj.getFechaHoraCrea());
            query.setParameter("usuarioModifica", obj.getUsuarioModifica());
            query.setParameter("terminalModifica", obj.getTerminalModifica());
            query.setParameter("fechaHoraModifica", obj.getFechaHoraModifica());
            query.setParameter("peProgramasId", obj.getPePrograma().getId());
            query.setParameter("asegAfiliadosId", obj.getAsegAfiliado().getId());
            query.setParameter("usuariosId", obj.getUsuario().getId());
            query.setParameter("cntPrestadorSedesId", obj.getCntPrestadorSede().getId());
            query.executeUpdate();
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public PeAfiliadosPrograma eliminar(int id) throws Exception {
        PeAfiliadosPrograma obj = null;
        try {
            PeAfiliadosProgramas ent = getEntityManager().find(PeAfiliadosProgramas.class, id);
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

    public static PeAfiliadosPrograma castEntidadNegocio(PeAfiliadosProgramas ent) {
        PeAfiliadosPrograma obj = new PeAfiliadosPrograma();

        if (ent.getAsegAfiliadosId() != null) {
            obj.setAsegAfiliado(new AsegAfiliado(ent.getAsegAfiliadosId().getId()));
        }
        obj.setActivo(ent.getActivo());
        obj.setFechaDiagnostico(ent.getFechaDiagnostico());
        obj.setFechaFinPrograma(ent.getFechaFinPrograma());
        obj.setFechaHoraCrea(ent.getFechaHoraCrea());
        obj.setFechaHoraModifica(ent.getFechaHoraModifica());
        obj.setFechaInicioPrograma(ent.getFechaInicioPrograma());
        obj.setId(ent.getId());
        obj.setMaeDx2Id(ent.getMaeDx2Id());
        obj.setMaeDx3Id(ent.getMaeDx3Id());
        obj.setMaeDxPrincipalId(ent.getMaeDxPrincipalId());
        obj.setMaeMedioDxId(ent.getMaeMedioDxId());
        obj.setMaeRegionCorporalId(ent.getMaeRegionCorporalId());
        if (ent.getPeProgramasId() != null) {
            obj.setPePrograma(new PePrograma(ent.getPeProgramasId().getId()));
        }
        obj.setTerminalCrea(ent.getTerminalCrea());
        obj.setTerminalModifica(ent.getTerminalModifica());
        obj.setUsuarioCrea(ent.getUsuarioCrea());
        obj.setUsuarioModifica(ent.getUsuarioModifica());
        obj.setMaeCausaActivo(ent.getMaeCausaActivoId());
        obj.setMaeCausaInactivo(ent.getMaeCausaInactivoId());
        if (ent.getUsuariosId() != null) {
            obj.setUsuario(new Usuario(ent.getUsuariosId().getId()));
        }
        
        if (ent.getCntPrestadorSedesId() != null) {
            obj.setCntPrestadorSede(new CntPrestadorSede(ent.getCntPrestadorSedesId().getId()));
        }

        return obj;
    }

    public static PeAfiliadosProgramas castNegocioEntidad(PeAfiliadosPrograma obj) {
        PeAfiliadosProgramas ent = new PeAfiliadosProgramas();

        if (obj.getAsegAfiliado() != null) {
            ent.setAsegAfiliadosId(new AsegAfiliados(obj.getAsegAfiliado().getId()));
        }
        ent.setActivo(obj.getActivo());
        ent.setFechaDiagnostico(obj.getFechaDiagnostico());
        ent.setFechaFinPrograma(obj.getFechaFinPrograma());
        ent.setFechaHoraCrea(obj.getFechaHoraCrea());
        ent.setFechaHoraModifica(obj.getFechaHoraModifica());
        ent.setFechaInicioPrograma(obj.getFechaInicioPrograma());
        ent.setId(obj.getId());
        ent.setMaeDx2Id(obj.getMaeDx2Id());
        ent.setMaeDx3Id(obj.getMaeDx3Id());
        ent.setMaeDxPrincipalId(obj.getMaeDxPrincipalId());
        ent.setMaeMedioDxId(obj.getMaeMedioDxId());
        ent.setMaeRegionCorporalId(obj.getMaeRegionCorporalId());
        if (obj.getPePrograma() != null) {
            ent.setPeProgramasId(new PeProgramas(obj.getPePrograma().getId()));
        }
        ent.setTerminalCrea(obj.getTerminalCrea());
        ent.setTerminalModifica(obj.getTerminalModifica());
        ent.setUsuarioCrea(obj.getUsuarioCrea());
        ent.setUsuarioModifica(obj.getUsuarioModifica());
        ent.setMaeCausaActivoId(obj.getMaeCausaActivo());
        ent.setMaeCausaInactivoId(obj.getMaeCausaInactivo());
        if (obj.getUsuario() != null) {
            ent.setUsuariosId(new Usuarios(obj.getUsuario().getId()));
        }
        
        if (obj.getCntPrestadorSede() != null) {
            ent.setCntPrestadorSedesId(new CntPrestadorSedes(obj.getCntPrestadorSede().getId()));
        }

        return ent;
    }

}
