/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliados;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.ReporteEncuesta016;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados;
import com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.ejb.entidades.Ubicaciones;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.logging.Logger;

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
        try {
            String strQuery = "SELECT COUNT(p) FROM AsegAfiliados p "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "maeEstadoAfiliacion":
                            strQuery += "AND p.maeEstadoAfiliacionId = " + e.getValue() + " ";
                            break;
                        case "regimen":
                            strQuery += "AND p.regimen LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "idAfiliado":
                            strQuery += "AND p.idAfiliado LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "maeTipoDocumento":
                            strQuery += "AND p.maeTipoDocumentoId = " + (String) e.getValue() + " ";
                            break;
                        case "numeroDocumento":
                            strQuery += "AND p.numeroDocumento LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "primerNombre":
                            strQuery += "AND p.primerNombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoNombre":
                            strQuery += "AND p.segundoNombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "primerApellido":
                            strQuery += "AND p.primerApellido LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoApellido":
                            strQuery += "AND p.segundoApellido LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "genero":
                            strQuery += "AND p.genero LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaNacimiento":
                            strQuery += "AND p.fechaNacimiento = '" + (String) e.getValue() + "' ";
                            break;
                        case "afiliacionUbicacion.nombre":
                            strQuery += "AND UPPER(p.afiliacionUbicacionesId.nombre) LIKE UPPER('%" + (String) e.getValue() + "%') ";
                            break;
                        case "nivelSisben":
                            strQuery += "AND p.nivelSisben LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "categoriaIbc"://validar
                            strQuery += "AND p.categoriaIbc LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaAfiliacionEps":
                            strQuery += "AND p.fechaAfiliacionEps = '" + (String) e.getValue() + "' ";
                            break;
                        case "fechaEgresoEps":
                            strQuery += "AND p.fechaEgresoEps = '" + (String) e.getValue() + "' ";
                            break;
                        case "modeloLiquidacion":
                            strQuery += "AND p.modeloLiquidacion LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "primariaPrestadorSede.nombreSede":
                            strQuery += "AND UPPER(p.primariaCntPrestadorSedesId.nombreSede) LIKE  UPPER('%" + (String) e.getValue() + "%') ";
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
    public List<AsegAfiliado> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<AsegAfiliado> listResult = new ArrayList();
        int i = 0;
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "maeEstadoAfiliacion":
                            strQuery += "AND p.maeEstadoAfiliacionId = " + e.getValue() + " ";
                            break;
                        case "regimen":
                            strQuery += "AND p.regimen LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "idAfiliado":
                            strQuery += "AND p.idAfiliado LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "maeTipoDocumento":
                            strQuery += "AND p.maeTipoDocumentoId = " + (String) e.getValue() + " ";
                            break;
                        case "numeroDocumento":
                            strQuery += "AND p.numeroDocumento LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "primerNombre":
                            strQuery += "AND p.primerNombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoNombre":
                            strQuery += "AND p.segundoNombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "primerApellido":
                            strQuery += "AND p.primerApellido LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoApellido":
                            strQuery += "AND p.segundoApellido LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "genero":
                            strQuery += "AND p.genero LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaNacimiento":
                            strQuery += "AND p.fechaNacimiento = '" + (String) e.getValue() + "' ";
                            break;
                        case "afiliacionUbicacion.nombre":
                            strQuery += "AND UPPER(p.afiliacionUbicacionesId.nombre) LIKE UPPER('%" + (String) e.getValue() + "%') ";
                            break;
                        case "nivelSisben":
                            strQuery += "AND p.nivelSisben LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "categoriaIbc"://validar
                            strQuery += "AND p.categoriaIbc LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaAfiliacionEps":
                            strQuery += "AND p.fechaAfiliacionEps = '" + (String) e.getValue() + "' ";
                            break;
                        case "fechaEgresoEps":
                            strQuery += "AND p.fechaEgresoEps = '" + (String) e.getValue() + "' ";
                            break;
                        case "modeloLiquidacion":
                            strQuery += "AND p.modeloLiquidacion LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "primariaPrestadorSede.nombreSede":
                            strQuery += "AND UPPER(p.primariaCntPrestadorSedesId.nombreSede) LIKE  UPPER('%" + (String) e.getValue() + "%') ";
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
            List<AsegAfiliados> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    //.setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (AsegAfiliados per : list) {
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
    public AsegAfiliado consultar(int id) throws Exception {
        AsegAfiliado objRes = null;
        try {
            objRes = castEntidadNegocio((AsegAfiliados) getEntityManager().find(AsegAfiliados.class, id));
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
    public int insertar(AsegAfiliado obj) throws Exception {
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
    public void actualizar(AsegAfiliado obj) throws Exception {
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
    public AsegAfiliado eliminar(int id) throws Exception {
        AsegAfiliado obj = null;
        try {
            AsegAfiliados ent = getEntityManager().find(AsegAfiliados.class, id);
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
    public List<AsegAfiliado> consultarTodos() throws Exception {
        List<AsegAfiliado> listResult = new ArrayList();
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + "ORDER BY p.fechaHoraCrea DESC";
            List<AsegAfiliados> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (AsegAfiliados per : list) {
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

    public static AsegAfiliado castEntidadNegocio(AsegAfiliados per) {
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
        if(per.getPrimariaCntPrestadorSedesId() != null) {
            obj.setPrimariaPrestadorSede(castPrestadorSedesEntidadNegocio(per.getPrimariaCntPrestadorSedesId()));
        }
        if (per.getPortabilidadCntPrestadorSedesId()!= null) {
            obj.setPortabilidadPrestadorSede(castPrestadorSedesEntidadNegocio(per.getPortabilidadCntPrestadorSedesId()));
        }
        if (per.getNacimientoUbicacionesId()!= null) {
            obj.setNacimientoUbicacion(castUbicacionEntidadNegocio(per.getNacimientoUbicacionesId()));
        }
        if (per.getAfiliacionUbicacionesId()!= null) {
            obj.setAfiliacionUbicacion(castUbicacionEntidadNegocio(per.getAfiliacionUbicacionesId()));
        }        
        return obj;
    }
    
    public static Ubicacion castUbicacionEntidadNegocio(Ubicaciones per) {
        Ubicacion obj = new Ubicacion();
        if (per != null) {
            obj.setId(per.getId());
            obj.setNombre(per.getNombre());
            obj.setTipo(per.getTipo());
            obj.setPrefijo(per.getPrefijo());
        }
        return obj;
    }
    
    public static CntPrestadorSede castPrestadorSedesEntidadNegocio(CntPrestadorSedes per) {
        CntPrestadorSede obj = new CntPrestadorSede();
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

    public static AsegAfiliados castNegocioEntidad(AsegAfiliado obj) {
        AsegAfiliados per = new AsegAfiliados();
        per.setId(obj.getId());
        per.setId(obj.getId());
        per.setIdAfiliado(obj.getIdAfiliado());
        per.setSerialBdua(obj.getSerialBdua());
        per.setRegistroBdua(obj.isRegistroBdua());
        per.setPrimerNombre(obj.getPrimerNombre());
        per.setSegundoNombre(obj.getSegundoNombre());
        per.setPrimerApellido(obj.getPrimerApellido());
        per.setSegundoApellido(obj.getSegundoApellido());
        per.setFechaNacimiento(obj.getFechaNacimiento());
        per.setGenero(obj.getGenero());
        per.setFechaExpedicionCedula(obj.getFechaExpedicionCedula());
        per.setMaeTipoDocumentoId(obj.getMaeTipoDocumento());
        per.setNumeroDocumento(obj.getNumeroDocumento());
        per.setMaeTipoDocumentoCfId(obj.getMaeTipoDocumentoCf());
        per.setNumeroDocumentoCf(obj.getNumeroDocumentoCf());
        per.setFechaAfiliacionSgsss(obj.getFechaAfiliacionSgsss());
        per.setFechaAfiliacionEps(obj.getFechaAfiliacionEps());
        per.setFechaEgresoEps(obj.getFechaEgresoEps());
        per.setFechaCambioEstadoEps(obj.getFechaCambioEstadoEps());
        per.setTipoBeneficiario(obj.getTipoBeneficiario());
        per.setMaeEstadoAfiliacionId(obj.getMaeEstadoAfiliacion());
        per.setMaeOrigenAfiliadoId(obj.getMaeOrigenAfiliado());
        per.setParentescoCotizante(obj.getParentescoCotizante());
        per.setAutorizaEnvioSms(obj.getAutorizaEnvioSms());
        per.setAutorizaEnvioEmail(obj.getAutorizaEnvioEmail());
        per.setTelefonoFijo(obj.getTelefonoFijo());
        per.setTelefonoMovil(obj.getTelefonoMovil());
        per.setEmail(obj.getEmail());
        per.setZona(obj.getZona());
        per.setDireccionResidencia(obj.getDireccionResidencia());
        per.setBarrio(obj.getBarrio());
        per.setRegimen(obj.getRegimen());
        per.setNivelSisben(obj.getNivelSisben());
        if (obj.getPuntajeSisben() != null) {
            //per.setPuntajeSisben(obj.getPuntajeSisben().floatValue());
            per.setPuntajeSisben(new BigDecimal(obj.getPuntajeSisben()));
        }
        per.setFichaSisben(obj.getFichaSisben());
        per.setFechaSisben(obj.getFechaSisben());
        per.setCategoriaIbc(obj.getCategoriaIbc());
        per.setTienePortabilidad(obj.getTienePortabilidad());
        per.setFechaPortabilidad(obj.getFechaPortabilidad());
        per.setTipoCotizante(obj.getTipoCotizante());
        per.setDiscapacidad(obj.isDiscapacidad());
        per.setTipoDiscapacidad(obj.getTipoDiscapacidad());
        per.setCondicionDiscapacidad(obj.getCondicionDiscapacidad());
        per.setFechaIniciodiscapacidad(obj.getFechaIniciodiscapacidad());
        per.setFechaFinDiscapacidad(obj.getFechaFinDiscapacidad());
        per.setMaeGrupoPoblacionalId(obj.getMaeGrupoPoblacional());
        per.setVictima(obj.getVictima());
        per.setEtnia(obj.getEtnia());
        per.setMaeCausaNovedadId(obj.getMaeCausaNovedad());
        per.setFechaReactivacion(obj.getFechaReactivacion());
        per.setEstadoCivil(obj.getEstadoCivil());
        per.setFechaMovilidad(obj.getFechaMovilidad());
        per.setModeloLiquidacion(obj.getModeloLiquidacion());
        per.setMaeTipoDocumentoAportanteId(obj.getMaeTipoDocumentoAportante());
        per.setNumeroDocumentoAportante(obj.getNumeroDocumentoAportante());
        per.setMaeActividadEconomicaId(obj.getMaeActividadEconomica());
        per.setMaeArlId(obj.getMaeArl());
        per.setMaeAfpId(obj.getMaeAfp());
        per.setMaeCajaCompensacionId(obj.getMaeCajaCompensacion());
        per.setObservacion(obj.getObservacionNovedad());
        if(obj.getPrimariaPrestadorSede() != null) {
            per.setPrimariaCntPrestadorSedesId(new CntPrestadorSedes(obj.getPrimariaPrestadorSede().getId()));
        }
        if (obj.getPortabilidadPrestadorSede() != null) {
            per.setPortabilidadCntPrestadorSedesId(new CntPrestadorSedes(obj.getPortabilidadPrestadorSede().getId()));
        }
        if (obj.getNacimientoUbicacion()!= null) {
            per.setNacimientoUbicacionesId(new Ubicaciones(obj.getNacimientoUbicacion().getId()));
        }
        if (obj.getAfiliacionUbicacion()!= null) {
            per.setAfiliacionUbicacionesId(new Ubicaciones(obj.getAfiliacionUbicacion().getId()));
        }
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setObservacion(obj.getObservacionNovedad());
        if(obj.getPrimariaPrestadorSede() != null) {
            per.setPrimariaCntPrestadorSedesId(new CntPrestadorSedes(obj.getPrimariaPrestadorSede().getId()));
        }
        if (obj.getPortabilidadPrestadorSede() != null) {
            per.setPortabilidadCntPrestadorSedesId(new CntPrestadorSedes(obj.getPortabilidadPrestadorSede().getId()));
        }
        if (obj.getNacimientoUbicacion()!= null) {
            per.setNacimientoUbicacionesId(new Ubicaciones(obj.getNacimientoUbicacion().getId()));
        }
        if (obj.getAfiliacionUbicacion()!= null) {
            per.setAfiliacionUbicacionesId(new Ubicaciones(obj.getAfiliacionUbicacion().getId()));
        }        
        return per;
    }

    @Override
    public List<AsegAfiliado> consultarGrupoFamiliar(Integer tipoDocumentoCF,String numeroDocumentoCF ) throws java.lang.Exception {
        List<AsegAfiliado> listResult = new ArrayList();
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + " WHERE p.maeTipoDocumentoCfId = " + tipoDocumentoCF
                    + " AND p.numeroDocumentoCf = '" + numeroDocumentoCF + "' "
                    + " ORDER BY p.id ASC";
            List<AsegAfiliados> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (AsegAfiliados per : list) {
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
    public AsegAfiliado consultar(Integer tipodocumento, String numeroDocumento) throws java.lang.Exception {
        AsegAfiliado afiliadoResult = null;
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + " WHERE p.maeTipoDocumentoId = " + tipodocumento
                    + " AND p.numeroDocumento = '" + numeroDocumento + "' ";
            AsegAfiliados obj = (AsegAfiliados) getEntityManager().createQuery(strQuery).getSingleResult();
            afiliadoResult = castEntidadNegocio(obj);
        } catch (NoResultException e) {
            afiliadoResult = null;
        } catch (Exception e) {
            afiliadoResult = null;
        } finally {
            cerrarEntityManager();
        }
        return afiliadoResult;
    }

    @Override
    public ReporteEncuesta016 reporte016(String id) {
        ReporteEncuesta016 reporte = new ReporteEncuesta016();
        Connection dbConnection = null;
        try {
            
            String strQuery = "SELECT "
                        +  "en.primer_nombre AS nombre, "
                        +  "en.primer_apellido AS primer_apellido, "
                        +  "en.segundo_apellido AS segundo_apellido, "
                        +  "af.numero_documento AS documento, "
                        +  "en.fecha_hora_crea AS fecha, "
                        +  "ub.nombre AS ubicacion, "
                        +  "en.observacion AS observacion, "
                        +  "(SELECT respuesta FROM aseg_tabulacion_encuestas p1 "
                        +  "WHERE p1.aseg_encuesta_preguntas_id = 8 AND p1.aseg_afiliados_id = en.aseg_afiliados_id) p1, "
                        +  "(SELECT respuesta FROM aseg_tabulacion_encuestas p2 "
                        +  "WHERE p2.aseg_encuesta_preguntas_id = 9 AND p2.aseg_afiliados_id = en.aseg_afiliados_id) p2, "
                        +  "(SELECT respuesta FROM aseg_tabulacion_encuestas p3 "
                        +  "WHERE p3.aseg_encuesta_preguntas_id = 10 AND p3.aseg_afiliados_id = en.aseg_afiliados_id) p3, "
                        +  "(SELECT respuesta FROM aseg_tabulacion_encuestas p4 "
                        +  "WHERE p4.aseg_encuesta_preguntas_id = 11 AND p4.aseg_afiliados_id = en.aseg_afiliados_id) p4, "
                        +  "(SELECT respuesta FROM aseg_tabulacion_encuestas p5 "
                        +  "WHERE p5.aseg_encuesta_preguntas_id = 12 AND p5.aseg_afiliados_id = en.aseg_afiliados_id) p5 "
                        +  "FROM intra_savia.aseg_tabulacion_encuestas en "
                        +  "INNER JOIN intra_savia.aseg_afiliados af ON en.aseg_afiliados_id = af.id "
                        +  "INNER JOIN intra_savia.ubicaciones ub ON af.afiliacion_ubicaciones_id = ub.id "
                        +  "WHERE en.aseg_afiliados_id = "+id+" "
                        +  "LIMIT 1; ";
            
            dbConnection = getConnection();
            PreparedStatement preparedStatement = dbConnection.prepareStatement(strQuery);
            ResultSet resultSet = preparedStatement.executeQuery();

            while(resultSet.next()){
                reporte.setId(id);
                String nombreCompleto = resultSet.getString("nombre") + " "
                                        + resultSet.getString("primer_apellido") + " "
                                        + resultSet.getString("segundo_apellido") + " ";
                reporte.setStrNombre(nombreCompleto);
                reporte.setDtmFecha(resultSet.getDate("fecha"));
                reporte.setStrDocumento(resultSet.getString("documento"));
                reporte.setStrMunicipio(resultSet.getString("ubicacion"));
                String observacion = resultSet.getString("observacion");
                if(observacion == null || observacion.equals("null")){
                    observacion = "";
                }
                reporte.setStrObservaciones(observacion);
                reporte.setBlnRespuesta1(resultSet.getBoolean("p1"));
                reporte.setBlnRespuesta2(resultSet.getBoolean("p2"));
                reporte.setBlnRespuesta3(resultSet.getBoolean("p3"));
                reporte.setBlnRespuesta4(resultSet.getBoolean("p4"));
                reporte.setBlnRespuesta5(resultSet.getBoolean("p5"));
            }
            
            
        } catch (NoResultException e) {
            reporte = new ReporteEncuesta016();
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
