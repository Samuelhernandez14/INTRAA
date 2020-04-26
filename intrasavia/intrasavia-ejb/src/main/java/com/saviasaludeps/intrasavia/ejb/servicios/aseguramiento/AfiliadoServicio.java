/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliados;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegRadicadoNovedades;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(AfiliadoRemoto.class)
public class AfiliadoServicio extends GenericoServicio implements AfiliadoRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        int i=0;
        try {
            String strQuery = "SELECT COUNT(p) FROM AsegAfiliados p ";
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

    @Override
    public List<AsegAfiliados> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<AsegAfiliados> listResult = new ArrayList();
        int i = 0;
        try {
            String strQuery = "FROM AsegAfiliados p ";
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
            List<com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    //.setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados per : list) {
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
    public AsegAfiliados consultar(int id) throws Exception {
        AsegAfiliados objRes = null;
        try {
            objRes = castEntidadNegocio((com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados) getEntityManager().find(com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados.class, id));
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
    public int insertar(AsegAfiliados obj) throws Exception {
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
    public void actualizar(AsegAfiliados obj) throws Exception {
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
    public AsegAfiliados eliminar(int id) throws Exception {
        AsegAfiliados obj = null;
        try {
            com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados ent = getEntityManager().find(com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados.class, id);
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
    public List<AsegAfiliados> consultarTodos() throws Exception {
        List<AsegAfiliados> listResult = new ArrayList();
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + "ORDER BY p.fechaHoraCrea DESC";
            List<com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados per : list) {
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

    public static AsegAfiliados castEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados per) {
        AsegAfiliados obj = new AsegAfiliados();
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
        obj.setMaeTipoDocumentoId(per.getMaeTipoDocumentoId());
        obj.setNumeroDocumento(per.getNumeroDocumento());
        obj.setMaeTipoDocumentoCfId(per.getMaeTipoDocumentoCfId());
        obj.setNumeroDocumentoCf(per.getNumeroDocumentoCf());
        obj.setFechaAfiliacionSgsss(per.getFechaAfiliacionSgsss());
        obj.setFechaAfiliacionEps(per.getFechaAfiliacionEps());
        obj.setFechaEgresoEps(per.getFechaEgresoEps());
        obj.setFechaCambioEstadoEps(per.getFechaCambioEstadoEps());
        obj.setTipoBeneficiario(per.getTipoBeneficiario());
        obj.setMaeEstadoAfiliacionId(per.getMaeEstadoAfiliacionId());
        obj.setMaeOrigenAfiliadoId(per.getMaeOrigenAfiliadoId());
        obj.setParentescoCotizante(per.getParentescoCotizante());
        obj.setAutorizaEnvioSms(per.getAutorizaEnvioSms());
        obj.setAutorizaEnvioEmail(per.getAutorizaEnvioEmail());
        if (per.getTelefonoFijo() != null) {
                obj.setTelefonoFijo(per.getTelefonoFijo().toString());
        }
        if (per.getTelefonoMovil() != null) {
                obj.setTelefonoMovil(per.getTelefonoMovil().toString());
        }
        obj.setEmail(per.getEmail());
        obj.setZona(per.getZona());
        obj.setDireccionResidencia(per.getDireccionResidencia());
        obj.setBarrio(per.getBarrio());
        obj.setRegimen(per.getRegimen());
        obj.setNivelSisben(per.getNivelSisben());
        if (per.getPuntajeSisben() != null) {
            obj.setPuntajeSisben(per.getPuntajeSisben().doubleValue());
        }
        if (per.getFichaSisben() != null) {
                obj.setFichaSisben(per.getFichaSisben().toString());
        }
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
        obj.setMaeGrupoPoblacionalId(per.getMaeGrupoPoblacionalId());
        obj.setVictima(per.getVictima());
        obj.setEtnia(per.getEtnia());
        obj.setMaeCausaNovedadId(per.getMaeCausaNovedadId());
        obj.setFechaReactivacion(per.getFechaReactivacion());
        obj.setEstadoCivil(per.getEstadoCivil());
        obj.setFechaMovilidad(per.getFechaMovilidad());
        obj.setModeloLiquidacion(per.getModeloLiquidacion());
        obj.setMaeTipoDocumentoAportanteId(per.getMaeTipoDocumentoAportanteId());
        obj.setNumeroDocumentoAportante(per.getNumeroDocumentoAportante());
        obj.setMaeActividadEconomicaId(per.getMaeActividadEconomicaId());
        obj.setMaeArlId(per.getMaeArlId());
        obj.setMaeAfpId(per.getMaeAfpId());
        obj.setMaeCajaCompensacionId(per.getMaeCajaCompensacionId());
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setUsuarioModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        if(per.getPrimariaCntPrestadorSedesId() != null) {
            obj.setPrimariaPrestadorSedesId(castPrestadorSedesEntidadNegocio(per.getPrimariaCntPrestadorSedesId()));
        }
        if (per.getPortabilidadCntPrestadorSedesId()!= null) {
            obj.setPortabilidadPrestadorSedesId(castPrestadorSedesEntidadNegocio(per.getPortabilidadCntPrestadorSedesId()));
        }
        if (per.getNacimientoUbicacionesId()!= null) {
            obj.setNacimientoUbicacionesId(castUbicacionEntidadNegocio(per.getNacimientoUbicacionesId()));
        }
        if (per.getAfiliacionUbicacionesId()!= null) {
            obj.setAfiliacionUbicacionesId(castUbicacionEntidadNegocio(per.getAfiliacionUbicacionesId()));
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

    public static com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados castNegocioEntidad(AsegAfiliados obj) {
        com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados per = new com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados();
        per.setId(obj.getId());
        per.setId(obj.getId());
        per.setIdAfiliado(obj.getIdAfiliado());
        per.setSerialBdua(obj.getSerialBdua());
        per.setRegistroBdua(obj.getRegistroBdua());
        per.setPrimerNombre(obj.getPrimerNombre());
        per.setSegundoNombre(obj.getSegundoNombre());
        per.setPrimerApellido(obj.getPrimerApellido());
        per.setSegundoApellido(obj.getSegundoApellido());
        per.setFechaNacimiento(obj.getFechaNacimiento());
        per.setGenero(obj.getGenero());
        per.setFechaExpedicionCedula(obj.getFechaExpedicionCedula());
        per.setMaeTipoDocumentoId(obj.getMaeTipoDocumentoId());
        per.setNumeroDocumento(obj.getNumeroDocumento());
        per.setMaeTipoDocumentoCfId(obj.getMaeTipoDocumentoCfId());
        per.setNumeroDocumentoCf(obj.getNumeroDocumentoCf());
        per.setFechaAfiliacionSgsss(obj.getFechaAfiliacionSgsss());
        per.setFechaAfiliacionEps(obj.getFechaAfiliacionEps());
        per.setFechaEgresoEps(obj.getFechaEgresoEps());
        per.setFechaCambioEstadoEps(obj.getFechaCambioEstadoEps());
        per.setTipoBeneficiario(obj.getTipoBeneficiario());
        per.setMaeEstadoAfiliacionId(obj.getMaeEstadoAfiliacionId());
        per.setMaeOrigenAfiliadoId(obj.getMaeOrigenAfiliadoId());
        per.setParentescoCotizante(obj.getParentescoCotizante());
        per.setAutorizaEnvioSms(obj.getAutorizaEnvioSms());
        per.setAutorizaEnvioEmail(obj.getAutorizaEnvioEmail());
        if (obj.getTelefonoFijo() != null && !obj.getTelefonoFijo().trim().equals("")) {
            try {
            per.setTelefonoFijo(Integer.valueOf(obj.getTelefonoFijo()));
            } catch (Exception e) {
            }
        }
        if (obj.getTelefonoMovil() != null && !obj.getTelefonoMovil().trim().equals("")) {
            try {
            per.setTelefonoMovil(Integer.valueOf(obj.getTelefonoMovil()));
            } catch (Exception e) {
            }
        }
        per.setEmail(obj.getEmail());
        per.setZona(obj.getZona());
        per.setDireccionResidencia(obj.getDireccionResidencia());
        per.setBarrio(obj.getBarrio());
        per.setRegimen(obj.getRegimen());
        per.setNivelSisben(obj.getNivelSisben());
        if (obj.getPuntajeSisben() != null) {
            per.setPuntajeSisben(obj.getPuntajeSisben().shortValue());
        }
        if (obj.getFichaSisben() != null && !obj.getFichaSisben().trim().equals("")) {
            try {
            per.setFichaSisben(Integer.valueOf(obj.getFichaSisben()));
            } catch (Exception e) {
            }
        }
        per.setFechaSisben(obj.getFechaSisben());
        per.setCategoriaIbc(obj.getCategoriaIbc());
        per.setTienePortabilidad(obj.getTienePortabilidad());
        per.setFechaPortabilidad(obj.getFechaPortabilidad());
        per.setTipoCotizante(obj.getTipoCotizante());
        per.setDiscapacidad(obj.getDiscapacidad());
        per.setTipoDiscapacidad(obj.getTipoDiscapacidad());
        per.setCondicionDiscapacidad(obj.getCondicionDiscapacidad());
        per.setFechaIniciodiscapacidad(obj.getFechaIniciodiscapacidad());
        per.setFechaFinDiscapacidad(obj.getFechaFinDiscapacidad());
        per.setMaeGrupoPoblacionalId(obj.getMaeGrupoPoblacionalId());
        per.setVictima(obj.getVictima());
        per.setEtnia(obj.getEtnia());
        per.setMaeCausaNovedadId(obj.getMaeCausaNovedadId());
        per.setFechaReactivacion(obj.getFechaReactivacion());
        per.setEstadoCivil(obj.getEstadoCivil());
        per.setFechaMovilidad(obj.getFechaMovilidad());
        per.setModeloLiquidacion(obj.getModeloLiquidacion());
        per.setMaeTipoDocumentoAportanteId(obj.getMaeTipoDocumentoAportanteId());
        per.setNumeroDocumentoAportante(obj.getNumeroDocumentoAportante());
        per.setMaeActividadEconomicaId(obj.getMaeActividadEconomicaId());
        per.setMaeArlId(obj.getMaeArlId());
        per.setMaeAfpId(obj.getMaeAfpId());
        per.setMaeCajaCompensacionId(obj.getMaeCajaCompensacionId());
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setUsuarioModifica(obj.getTerminalModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        if(obj.getPrimariaPrestadorSedesId() != null) {
            per.setPrimariaCntPrestadorSedesId(new com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes(obj.getPrimariaPrestadorSedesId().getId()));
        }
        if (obj.getPortabilidadPrestadorSedesId() != null) {
            per.setPortabilidadCntPrestadorSedesId(new com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes(obj.getPortabilidadPrestadorSedesId().getId()));
        }
        if (obj.getNacimientoUbicacionesId()!= null) {
            per.setNacimientoUbicacionesId(new com.saviasaludeps.intrasavia.ejb.entidades.Ubicaciones(obj.getNacimientoUbicacionesId().getId()));
        }
        if (obj.getAfiliacionUbicacionesId()!= null) {
            per.setAfiliacionUbicacionesId(new com.saviasaludeps.intrasavia.ejb.entidades.Ubicaciones(obj.getAfiliacionUbicacionesId().getId()));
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
    public List<AsegAfiliados> consultarGrupoFamiliar(Integer tipoDocumentoCF,String numeroDocumentoCF ) throws java.lang.Exception {
        List<AsegAfiliados> listResult = new ArrayList();
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + " WHERE p.maeTipoDocumentoCfId = " + tipoDocumentoCF
                    + " AND p.numeroDocumentoCf = '" + numeroDocumentoCF + "' "
                    + " ORDER BY p.id ASC";
            List<com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados per : list) {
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
    public AsegAfiliados consultar(Integer tipodocumento, String numeroDocumento) throws java.lang.Exception {
        AsegAfiliados afiliadoResult = new AsegAfiliados();
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + " WHERE p.maeTipoDocumentoId = " + tipodocumento
                    + " AND p.numeroDocumento = '" + numeroDocumento + "' ";
            com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados obj = (com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados) getEntityManager().createQuery(strQuery).getSingleResult();
            afiliadoResult = castEntidadNegocio(obj);
        } catch (NoResultException e) {
            afiliadoResult = new AsegAfiliados();
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return afiliadoResult;
    }

}
