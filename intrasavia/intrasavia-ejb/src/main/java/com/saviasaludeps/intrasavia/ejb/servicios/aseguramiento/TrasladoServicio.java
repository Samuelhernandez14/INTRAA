/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliados;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegTraslados;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.TrasladoRemoto;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(TrasladoRemoto.class)
public class TrasladoServicio extends GenericoServicio implements TrasladoRemoto {

    /**
     * Consulta de cantidad de registros en una lista - PENDIENTE IMPLEMENTACION
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        int i=0;
        try {
            String strQuery = "SELECT COUNT(p) FROM AsegTraslados p ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "maeEstadoAfiliacionId":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.maeEstadoAfiliacionId = " + e.getValue() + " ";
                            break;
                        case "regimen":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.regimen LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "idAfiliado":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.idAfiliado LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "maeTipoDocumentoId":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.maeTipoDocumentoId = " + (String) e.getValue() + " ";
                            break;
                        case "numeroDocumento":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.numeroDocumento LIKE '%" + (String) e.getValue() + "&' ";
                            break;
                        case "primerNombre":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.primerNombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoNombre":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.segundoNombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "primerApellido":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.primerApellido LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoApellido":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.segundoApellido LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "genero":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.genero LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaNacimiento":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.fechaNacimiento = '" + (String) e.getValue() + "' ";
                            break;
                        case "afiliacionUbicacionesId.nombre":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "UPPER(p.afiliacionUbicacionesId.nombre) LIKE UPPER('%" + (String) e.getValue() + "%') ";
                            break;
                        case "nivelSisben":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.nivelSisben LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "categoriaIbc"://validar
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.categoriaIbc LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaAfiliacionEps":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.fechaAfiliacionEps = '" + (String) e.getValue() + "' ";
                            break;
                        case "fechaEgresoEps":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.fechaEgresoEps = '" + (String) e.getValue() + "' ";
                            break;
                        case "modeloLiquidacion":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.modeloLiquidacion LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "primariaPrestadorSedesId.nombreSede":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += " UPPER(p.primariaCntPrestadorSedesId.nombreSede) LIKE  UPPER('%" + (String) e.getValue() + "%') ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    //.setParameter("empresa_id", paramConsulta.getEmpresaId())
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
    
    /**
     * Consultar lista de registros -PENDIENTE IMPLEMENTACION
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    @Override
    public List<AsegTraslados> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<AsegTraslados> listResult = new ArrayList();
        int i = 0;
        try {
            String strQuery = "FROM AsegTraslados p ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "maeEstadoAfiliacionId":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.maeEstadoAfiliacionId = " + e.getValue() + " ";
                            break;
                        case "regimen":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.regimen LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "idAfiliado":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.idAfiliado LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "maeTipoDocumentoId":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.maeTipoDocumentoId = " + (String) e.getValue() + " ";
                            break;
                        case "numeroDocumento":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.numeroDocumento LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "primerNombre":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.primerNombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoNombre":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.segundoNombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "primerApellido":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.primerApellido LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoApellido":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.segundoApellido LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "genero":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.genero LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaNacimiento":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.fechaNacimiento = '" + (String) e.getValue() + "' ";
                            break;
                        case "afiliacionUbicacionesId.nombre":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "UPPER(p.afiliacionUbicacionesId.nombre) LIKE UPPER('%" + (String) e.getValue() + "%') ";
                            break;
                        case "nivelSisben":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.nivelSisben LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "categoriaIbc"://validar
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.categoriaIbc LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaAfiliacionEps":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.fechaAfiliacionEps = '" + (String) e.getValue() + "' ";
                            break;
                        case "fechaEgresoEps":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.fechaEgresoEps = '" + (String) e.getValue() + "' ";
                            break;
                        case "modeloLiquidacion":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.modeloLiquidacion LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "primariaPrestadorSedesId.nombreSede":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += " UPPER(p.primariaCntPrestadorSedesId.nombreSede) LIKE  UPPER('%" + (String) e.getValue() + "%') ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "p." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "p.fechaHoraCrea DESC";
            }
            List<com.saviasaludeps.intrasavia.ejb.entidades.AsegTraslados> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    //.setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.AsegTraslados per : list) {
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
    public AsegTraslados consultar(int id) throws Exception {
        AsegTraslados objRes = null;
        try {
            objRes = castEntidadNegocio((com.saviasaludeps.intrasavia.ejb.entidades.AsegTraslados) getEntityManager().find(com.saviasaludeps.intrasavia.ejb.entidades.AsegTraslados.class, id));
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
    public int insertar(AsegTraslados obj) throws Exception {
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
    public void actualizar(AsegTraslados obj) throws Exception {
        try {
            getEntityManager().merge(castNegocioEntidad(obj));
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public AsegTraslados eliminar(int id) throws Exception {
        AsegTraslados obj = null;
        try {
            com.saviasaludeps.intrasavia.ejb.entidades.AsegTraslados ent = getEntityManager().find(com.saviasaludeps.intrasavia.ejb.entidades.AsegTraslados.class, id);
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
    public List<AsegTraslados> consultarTodos() throws Exception {
        List<AsegTraslados> listResult = new ArrayList();
        try {
            String strQuery = "FROM AsegTraslados p "
                    + "ORDER BY p.fechaHoraCrea DESC";
            List<com.saviasaludeps.intrasavia.ejb.entidades.AsegTraslados> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.AsegTraslados per : list) {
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

    public static AsegTraslados castEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.AsegTraslados per) {
        AsegTraslados obj = new AsegTraslados();
        obj.setId(per.getId());
        obj.setCodigoEps(per.getCodigoEps());
        obj.setTipoDocumentoBdua(per.getTipoDocumentoBdua());
        obj.setNumeroDocumentoBdua(per.getNumeroDocumentoBdua());
        obj.setPrimerApellidoBdua(per.getPrimerNombreBdua());
        obj.setSegundoApellidoBdua(per.getSegundoApellidoBdua());
        obj.setPrimerNombreBdua(per.getPrimerNombreBdua());
        obj.setSegundoNombreBdua(per.getSegundoNombreBdua());
        obj.setFechaNacimientoBdua(per.getFechaNacimientoBdua());
        obj.setGeneroBdua(per.getGeneroBdua());
        obj.setFechaReporte(per.getFechaReporte());
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setUsuarioModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setUbicacionesId(per.getUbicacionesId());
        if (per.getAsegAfiliadosId()!= null) {
            obj.setAsegAfiliadosId(new AsegAfiliados(per.getAsegAfiliadosId().getId()));
        }
        return obj;
    }
    
    public static Ubicacion castUbicacionEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.Ubicaciones per) {
        Ubicacion obj = new Ubicacion();
        if (per != null) {
            obj.setId(per.getId());
            obj.setNombre(per.getNombre());
            obj.setTipo(per.getTipo());
            obj.setPrefijo(per.getPrefijo());
        }
        return obj;
    }
    
    public static CntPrestadorSedes castPrestadorSedesEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes per) {
        CntPrestadorSedes obj = new CntPrestadorSedes();
        if (per != null) {
            obj.setId(Integer.SIZE);
            obj.setCodigoPrestador(per.getCodigoPrestador());
            obj.setNombreSede(per.getNombreSede());
            obj.setCodigoSede(per.getCodigoSede());
            obj.setEstadoSede(per.getEstadoSede());
            obj.setMunicipioDivipola(per.getMunicipioDivipola());
            obj.setClasePrestador(per.getClasePrestador());
            obj.setCodigoHabilitacionSede(per.getCodigoHabilitacionSede());
            obj.setNivelAtencion(per.getNivelAtencion());
            obj.setDescEstadoSede(per.getDescEstadoSede());
            obj.setDescClasePrestador(per.getDescClasePrestador());
        }
        return obj;
    }

    public static com.saviasaludeps.intrasavia.ejb.entidades.AsegTraslados castNegocioEntidad(AsegTraslados obj) {
        com.saviasaludeps.intrasavia.ejb.entidades.AsegTraslados per = new com.saviasaludeps.intrasavia.ejb.entidades.AsegTraslados();
        per.setId(obj.getId());
        per.setCodigoEps(obj.getCodigoEps());
        per.setTipoDocumentoBdua(obj.getTipoDocumentoBdua());
        per.setNumeroDocumentoBdua(obj.getNumeroDocumentoBdua());
        per.setPrimerApellidoBdua(obj.getPrimerNombreBdua());
        per.setSegundoApellidoBdua(obj.getSegundoApellidoBdua());
        per.setPrimerNombreBdua(obj.getPrimerNombreBdua());
        per.setSegundoNombreBdua(obj.getSegundoNombreBdua());
        per.setFechaNacimientoBdua(obj.getFechaNacimientoBdua());
        per.setGeneroBdua(obj.getGeneroBdua());
        per.setFechaReporte(obj.getFechaReporte());
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setUsuarioModifica(obj.getTerminalModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setUbicacionesId(obj.getUbicacionesId());
        if (obj.getAsegAfiliadosId()!= null) {
            per.setAsegAfiliadosId(new com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados(obj.getAsegAfiliadosId().getId()));
        }
        return per;
    }

    //funciones utliidad
    
    public String retornarConector(int i) {
        if (i == 0) {
            return "WHERE ";
        } else {
            return "AND ";
        }
    }

    @Override
    public AsegTraslados consultar(Integer tipodocumento, String numeroDocumento) throws java.lang.Exception {
        AsegTraslados afiliadoResult = new AsegTraslados();
        try {
            String strQuery = "FROM AsegTraslados p "
                    + " WHERE p.tipoDocumentoBdua = " + tipodocumento
                    + " AND p.numeroDocumentoBdua = '" + numeroDocumento + "' ";
            com.saviasaludeps.intrasavia.ejb.entidades.AsegTraslados obj = (com.saviasaludeps.intrasavia.ejb.entidades.AsegTraslados) getEntityManager().createQuery(strQuery).getSingleResult();
            afiliadoResult = castEntidadNegocio(obj);
        } catch (NoResultException e) {
            afiliadoResult = new AsegTraslados();
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return afiliadoResult;
    }

}
