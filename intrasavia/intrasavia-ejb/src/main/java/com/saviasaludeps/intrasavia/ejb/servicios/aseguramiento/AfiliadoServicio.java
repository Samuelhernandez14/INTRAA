/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.ReporteAfiliacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.ReporteEncuesta016;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados;
import com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.ejb.entidades.AsegUbicaciones;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.ejb.utilidades.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.persistence.Query;
import org.hibernate.Session;

/**
 *
 * @author jose perez hernandez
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
                            strQuery += "AND p.numeroDocumento = '" + (String) e.getValue() + "' ";
                            break;
                        case "primerNombre":
                            strQuery += "AND p.primerNombre = '" + (String) e.getValue() + "' ";
                            break;
                        case "segundoNombre":
                            strQuery += "AND p.segundoNombre = '" + (String) e.getValue() + "' ";
                            break;
                        case "primerApellido":
                            strQuery += "AND p.primerApellido = '" + (String) e.getValue() + "' ";
                            break;
                        case "segundoApellido":
                            strQuery += "AND p.segundoApellido = '" + (String) e.getValue() + "' ";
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
                            strQuery += "AND p.numeroDocumento = '" + (String) e.getValue() + "' ";
                            break;
                        case "primerNombre":
                            strQuery += "AND p.primerNombre = '" + (String) e.getValue() + "' ";
                            break;
                        case "segundoNombre":
                            strQuery += "AND p.segundoNombre = '" + (String) e.getValue() + "' ";
                            break;
                        case "primerApellido":
                            strQuery += "AND p.primerApellido = '" + (String) e.getValue() + "' ";
                            break;
                        case "segundoApellido":
                            strQuery += "AND p.segundoApellido = '" + (String) e.getValue() + "' ";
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
                listResult.add(castEntidadNegocioCorto(per));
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
            objRes = castEntidadNegocioLargo((AsegAfiliados) getEntityManager().find(AsegAfiliados.class, id));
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
            _id = (int) getEntityManager().merge(castNegocioEntidadLargo(obj)).getId();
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
            AsegAfiliados per = castNegocioEntidadLargo(obj);
            //getEntityManager().merge(castNegocioEntidadLargo(obj));
            Session session = getEntityManager().unwrap(Session.class);
            //session.update(per);
            String strQuery = "UPDATE AsegAfiliados a SET ";
            //strQuery += " a.id = :id";
            strQuery += " a.idAfiliado = :idAfiliado ,";
            strQuery += " a.serialBdua = :serialBdua ,";
            strQuery += " a.registroBdua = :registroBdua ,";
            strQuery += " a.primerNombre = :primerNombre ,";
            strQuery += " a.segundoNombre = :segundoNombre ,";
            strQuery += " a.primerApellido = :primerApellido ,";
            strQuery += " a.segundoApellido = :segundoApellido ,";
            strQuery += " a.fechaNacimiento = :fechaNacimiento ,";
            strQuery += " a.genero = :genero ,";
            strQuery += " a.fechaExpedicionCedula = :fechaExpedicionCedula ,";
            strQuery += " a.maeTipoDocumentoId = :maeTipoDocumentoId ,";
            strQuery += " a.numeroDocumento = :numeroDocumento ,";
            strQuery += " a.maeTipoDocumentoCfId = :maeTipoDocumentoCfId ,";
            strQuery += " a.numeroDocumentoCf = :numeroDocumentoCf ,";
            strQuery += " a.fechaAfiliacionSgsss = :fechaAfiliacionSgsss ,";
            strQuery += " a.fechaAfiliacionEps = :fechaAfiliacionEps ,";
            strQuery += " a.afiliacionLegalizada = :afiliacionLegalizada ,";
            strQuery += " a.fechaEgresoEps = :fechaEgresoEps ,";
            strQuery += " a.fechaCambioEstadoEps = :fechaCambioEstadoEps ,";
            strQuery += " a.tipoBeneficiario = :tipoBeneficiario ,";
            strQuery += " a.maeEstadoAfiliacionId = :maeEstadoAfiliacionId ,";
            strQuery += " a.maeOrigenAfiliadoId = :maeOrigenAfiliadoId ,";
            strQuery += " a.parentescoCotizante = :parentescoCotizante ,";
            strQuery += " a.autorizaEnvioSms = :autorizaEnvioSms ,";
            strQuery += " a.autorizaEnvioEmail = :autorizaEnvioEmail ,";
            strQuery += " a.telefonoFijo = :telefonoFijo ,";
            strQuery += " a.telefonoMovil = :telefonoMovil ,";
            strQuery += " a.email = :email ,";
            strQuery += " a.zona = :zona ,";
            strQuery += " a.direccionResidencia = :direccionResidencia ,";
            strQuery += " a.barrio = :barrio ,";
            strQuery += " a.regimen = :regimen ,";
            strQuery += " a.nivelSisben = :nivelSisben ,";
            strQuery += " a.puntajeSisben = :puntajeSisben ,";
            strQuery += " a.fichaSisben = :fichaSisben ,";
            strQuery += " a.fechaSisben = :fechaSisben ,";
            strQuery += " a.categoriaIbc = :categoriaIbc ,";
            strQuery += " a.tienePortabilidad = :tienePortabilidad ,";
            strQuery += " a.fechaPortabilidad = :fechaPortabilidad ,";
            strQuery += " a.tipoCotizante = :tipoCotizante ,";
            strQuery += " a.discapacidad = :discapacidad ,";
            strQuery += " a.tipoDiscapacidad = :tipoDiscapacidad ,";
            strQuery += " a.condicionDiscapacidad = :condicionDiscapacidad ,";
            strQuery += " a.fechaIniciodiscapacidad = :fechaIniciodiscapacidad ,";
            strQuery += " a.fechaFinDiscapacidad = :fechaFinDiscapacidad ,";
            strQuery += " a.maeGrupoPoblacionalId = :maeGrupoPoblacionalId ,";
            strQuery += " a.victima = :victima ,";
            strQuery += " a.etnia = :etnia ,";
            strQuery += " a.maeCausaNovedadId = :maeCausaNovedadId ,";
            strQuery += " a.fechaReactivacion = :fechaReactivacion ,";
            strQuery += " a.estadoCivil = :estadoCivil ,";
            strQuery += " a.fechaMovilidad = :fechaMovilidad ,";
            strQuery += " a.modeloLiquidacion = :modeloLiquidacion ,";
            strQuery += " a.maeTipoDocumentoAportanteId = :maeTipoDocumentoAportanteId ,";
            strQuery += " a.numeroDocumentoAportante = :numeroDocumentoAportante ,";
            strQuery += " a.maeActividadEconomicaId = :maeActividadEconomicaId ,";
            strQuery += " a.maeArlId = :maeArlId ,";
            strQuery += " a.maeAfpId = :maeAfpId ,";
            strQuery += " a.maeCajaCompensacionId = :maeCajaCompensacionId ,";
            strQuery += " a.sincronizado = :sincronizado ,";
            strQuery += " a.observacion = :observacion ,";
            strQuery += " a.sincronizado = :sincronizado,";
            strQuery += " a.historicoAfiliado = :historicoAfiliado ,";
            strQuery += " a.usuarioModifica = :usuarioModifica ,";
            strQuery += " a.fechaHoraModifica = :fechaHoraModifica ,";
            strQuery += " a.terminalModifica = :terminalModifica ";
            // campos objetos 
            if (per.getPrimariaCntPrestadorSedesId() != null) {
                strQuery += ", a.primariaCntPrestadorSedesId.id = " + per.getPrimariaCntPrestadorSedesId().getId() + " ";
            }
            if (per.getPortabilidadCntPrestadorSedesId() != null) {
                strQuery += ", a.portabilidadCntPrestadorSedesId.id = " + per.getPortabilidadCntPrestadorSedesId().getId() + " ";
            }
            if (per.getNacimientoUbicacionesId() != null) {
                strQuery += ", a.nacimientoUbicacionesId.id = " + per.getNacimientoUbicacionesId().getId() + " ";
            }
            if (per.getAfiliacionUbicacionesId() != null) {
                strQuery += ", a.afiliacionUbicacionesId.id = " + per.getAfiliacionUbicacionesId().getId() + " ";
            }
            if (per.getResidenciaUbicacionId() != null) {
                strQuery += ", a.residenciaUbicacionId.id = " + per.getResidenciaUbicacionId().getId() + " ";
            }
            strQuery += " WHERE a.id = :id ";
            org.hibernate.Query query = session.createQuery(strQuery);
            query.setProperties(per);
            query.executeUpdate();
            //session.beginTransaction().commit();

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
                obj = castEntidadNegocioLargo(ent);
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
                listResult.add(castEntidadNegocioLargo(per));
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
        obj.setSincronizado(per.getSincronizado());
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
        if (per.getResidenciaUbicacionId() != null) {
            obj.setResidenciaUbicacion(castUbicacionEntidadNegocio(per.getResidenciaUbicacionId()));
        }
        return obj;
    }

    public static Ubicacion castUbicacionEntidadNegocio(AsegUbicaciones per) {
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
            obj.setId(per.getId());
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

    public static AsegAfiliados castNegocioEntidadLargo(AsegAfiliado obj) {
        AsegAfiliados per = new AsegAfiliados();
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
        per.setSincronizado(obj.getSincronizado());
        if (obj.getPrimariaPrestadorSede() != null) {
            per.setPrimariaCntPrestadorSedesId(new CntPrestadorSedes(obj.getPrimariaPrestadorSede().getId()));
        }
        if (obj.getPortabilidadPrestadorSede() != null) {
            per.setPortabilidadCntPrestadorSedesId(new CntPrestadorSedes(obj.getPortabilidadPrestadorSede().getId()));
        }
        if (obj.getNacimientoUbicacion() != null) {
            per.setNacimientoUbicacionesId(new AsegUbicaciones(obj.getNacimientoUbicacion().getId()));
        }
        if (obj.getAfiliacionUbicacion() != null) {
            per.setAfiliacionUbicacionesId(new AsegUbicaciones(obj.getAfiliacionUbicacion().getId()));
        }
        if (obj.getResidenciaUbicacion() != null) {
            per.setResidenciaUbicacionId(new AsegUbicaciones(obj.getResidenciaUbicacion().getId()));
        }
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setObservacion(obj.getObservacionNovedad());
        return per;
    }

    @Override
    public List<AsegAfiliado> consultarGrupoFamiliar(Integer tipoDocumentoCF, String numeroDocumentoCF) throws Exception {
        List<AsegAfiliado> listResult = new ArrayList();
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + " WHERE p.maeTipoDocumentoCfId = " + tipoDocumentoCF
                    + " AND p.numeroDocumentoCf = '" + numeroDocumentoCF + "' "
                    + " ORDER BY p.id ASC";
            List<AsegAfiliados> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (AsegAfiliados per : list) {
                listResult.add(castEntidadNegocioLargo(per));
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
    public AsegAfiliado consultar(Integer tipodocumento, String numeroDocumento) throws Exception {
        AsegAfiliado afiliadoResult = null;
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + " WHERE p.maeTipoDocumentoId = " + tipodocumento
                    + " AND p.numeroDocumento = '" + numeroDocumento + "' ";
            AsegAfiliados obj = (AsegAfiliados) getEntityManager().createQuery(strQuery).getSingleResult();
            afiliadoResult = castEntidadNegocioCorto(obj);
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
    public AsegAfiliado consultar(String primerApellido, String primerNombre, Date fechaNacimiento) throws Exception {
        AsegAfiliado afiliadoResult = null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + " WHERE p.fechaNacimiento = '" + sdf.format(fechaNacimiento) + "' "
                    + " AND UPPER(p.primerApellido) = UPPER('" + primerApellido + "') "
                    + " AND UPPER(p.primerNombre) = UPPER('" + primerNombre + "') ";
            AsegAfiliados obj = (AsegAfiliados) getEntityManager().createQuery(strQuery).getSingleResult();
            afiliadoResult = castEntidadNegocioCorto(obj);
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
    public ReporteEncuesta016 reporte016(String id) throws Exception {
        ReporteEncuesta016 reporte = new ReporteEncuesta016();
        try {
            String strQuery = "SELECT "
                    + "en.primerNombre , "
                    + "en.segundoNombre , "
                    + "en.primerApellido , "
                    + "en.segundoApellido , "
                    + "af.numeroDocumento , "
                    + "DATE_FORMAT(en.fechaHoraCrea, '%d-%m-%Y') , "
                    + "ub.nombre , "
                    + "en.observacion , "
                    + "(SELECT respuesta FROM AsegTabulacionEncuestas p1 "
                    + "WHERE p1.asegEncuestaPreguntasId = 8 AND p1.asegAfiliadosId = en.asegAfiliadosId), "
                    + "(SELECT respuesta FROM AsegTabulacionEncuestas p2 "
                    + "WHERE p2.asegEncuestaPreguntasId = 9 AND p2.asegAfiliadosId = en.asegAfiliadosId), "
                    + "(SELECT respuesta FROM AsegTabulacionEncuestas p3 "
                    + "WHERE p3.asegEncuestaPreguntasId = 10 AND p3.asegAfiliadosId = en.asegAfiliadosId), "
                    + "(SELECT respuesta FROM AsegTabulacionEncuestas p4 "
                    + "WHERE p4.asegEncuestaPreguntasId = 11 AND p4.asegAfiliadosId = en.asegAfiliadosId), "
                    + "(SELECT respuesta FROM AsegTabulacionEncuestas p5 "
                    + "WHERE p5.asegEncuestaPreguntasId = 12 AND p5.asegAfiliadosId = en.asegAfiliadosId) "
                    + "FROM AsegTabulacionEncuestas en "
                    + "INNER JOIN en.asegAfiliadosId af "
                    + "INNER JOIN af.afiliacionUbicacionesId ub "
                    + "WHERE en.asegAfiliadosId = " + id + " ";
            Query q = getEntityManager().createQuery(strQuery);
            List<Object[]> lista = q.getResultList();
            if (lista.size() > 0) {
                Object[] objeto = lista.get(0);
                String nombreCompleto = objeto[0].toString() + " ";
                if (objeto[1] != null) {
                    nombreCompleto = nombreCompleto + objeto[1].toString() + " ";
                }
                nombreCompleto = nombreCompleto + objeto[2].toString() + " " + objeto[3].toString();
                reporte.setStrNombre(nombreCompleto.toUpperCase());
                reporte.setId(id);
                reporte.setStrDocumento(objeto[4].toString());
                reporte.setStrFecha(objeto[5].toString());
                reporte.setStrMunicipio(objeto[6].toString());
                String observacion = "";
                if (objeto[7] != null) {
                    observacion = objeto[7].toString();
                }
                reporte.setStrObservaciones(observacion);
                reporte.setBlnRespuesta1((Boolean) objeto[8]);
                reporte.setBlnRespuesta2((Boolean) objeto[9]);
                reporte.setBlnRespuesta3((Boolean) objeto[10]);
                reporte.setBlnRespuesta4((Boolean) objeto[11]);
                reporte.setBlnRespuesta5((Boolean) objeto[12]);
            }
        } catch (NoResultException e) {
            reporte = new ReporteEncuesta016();
        } catch (Exception e) {
            reporte = new ReporteEncuesta016();
        } finally {
            cerrarEntityManager();
        }
        return reporte;
    }

    @Override
    public void actualizarAfiliadoPortabilidad(AsegAfiliado obj) throws Exception {
        try {
            Session session = getEntityManager().unwrap(Session.class);
            String strQuery = "UPDATE AsegAfiliados a SET ";
            strQuery += " a.tienePortabilidad = " + (obj.getTienePortabilidad() ? "1" : "0") + ",";
            strQuery += " a.fechaPortabilidad = " + (obj.getFechaPortabilidad() != null ? "'" + Util.fechaDateAString(obj.getFechaPortabilidad()) + "'" : "NULL") + ", ";
            strQuery += " a.modeloLiquidacion = " + (obj.getModeloLiquidacion()) + ", ";
            // campos objetos 
            if (obj.getPortabilidadPrestadorSede() != null) {
                strQuery += " a.portabilidadCntPrestadorSedesId.id = " + obj.getPortabilidadPrestadorSede().getId() + ", ";
            } else {
                strQuery += " a.portabilidadCntPrestadorSedesId.id = NULL, ";
            }
            strQuery += " a.usuarioModifica = '" + obj.getUsuarioModifica() + "' ,";
            strQuery += " a.fechaHoraModifica = '" + Util.fechaDateAString(obj.getFechaHoraModifica()) + "' ,";
            strQuery += " a.terminalModifica = '" + obj.getTerminalModifica() + "' ";
            strQuery += " WHERE a.id = " + obj.getId();
            org.hibernate.Query query = session.createQuery(strQuery);
            query.executeUpdate();
            //session.beginTransaction().commit();
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    public static AsegAfiliado castEntidadNegocioCorto(AsegAfiliados per) {
        AsegAfiliado obj = new AsegAfiliado();
        obj.setId(per.getId());
        obj.setIdAfiliado(per.getIdAfiliado());//Contrato
        obj.setPrimerNombre(per.getPrimerNombre());
        obj.setSegundoNombre(per.getSegundoNombre());
        obj.setPrimerApellido(per.getPrimerApellido());
        obj.setSegundoApellido(per.getSegundoApellido());
        obj.setFechaNacimiento(per.getFechaNacimiento());
        obj.setGenero(per.getGenero());
        obj.setMaeTipoDocumento(per.getMaeTipoDocumentoId());
        obj.setNumeroDocumento(per.getNumeroDocumento());
        obj.setFechaAfiliacionEps(per.getFechaAfiliacionEps());
        obj.setFechaEgresoEps(per.getFechaEgresoEps());
        obj.setTipoBeneficiario(per.getTipoBeneficiario());
        obj.setMaeEstadoAfiliacion(per.getMaeEstadoAfiliacionId());
        obj.setRegimen(per.getRegimen());
        obj.setNivelSisben(per.getNivelSisben());
        obj.setCategoriaIbc(per.getCategoriaIbc());
        obj.setModeloLiquidacion(per.getModeloLiquidacion());
        if (per.getPrimariaCntPrestadorSedesId() != null) {
            obj.setPrimariaPrestadorSede(new CntPrestadorSede(per.getPrimariaCntPrestadorSedesId().getId(), per.getPrimariaCntPrestadorSedesId().getNombreSede(), null));
            //obj.setPrimariaPrestadorSede(castPrestadorSedesEntidadNegocio(per.getPrimariaCntPrestadorSedesId()));
        }
        if (per.getAfiliacionUbicacionesId() != null) {
            obj.setAfiliacionUbicacion(castUbicacionEntidadNegocio(per.getAfiliacionUbicacionesId()));
        }
        return obj;
    }

    @Override
    public List<ReporteAfiliacion> reporteAfiliacion(String id) throws Exception {
        ReporteAfiliacion reporte =  new ReporteAfiliacion();
        List<ReporteAfiliacion> listaReportes = new ArrayList();
        try {            
            String strQuery = "SELECT "
                            + "rad.id, "
                            + "DATE_FORMAT(rad.fechaHoraCrea, '%d-%m-%Y'), "
                            + "af.regimen, "
                            + "af.primerApellido, "
                            + "af.segundoApellido, "
                            + "af.primerNombre, "
                            + "af.segundoNombre, "
                            + "(SELECT ma.nombre FROM Maestros ma WHERE ma.id = af.maeTipoDocumentoId), "
                            + "af.numeroDocumento, "
                            + "(SELECT ma.nombre FROM Maestros ma WHERE ma.id = af.genero), "
                            + "DATE_FORMAT(af.fechaNacimiento, '%d-%m-%Y'), "
                            + "(SELECT ma.nombre FROM Maestros ma WHERE ma.id = af.etnia), "
                            + "af.tipoDiscapacidad, "
                            + "af.condicionDiscapacidad, "
                            + "af.puntajeSisben, "
                            + "(SELECT ma.nombre FROM Maestros ma WHERE ma.id = af.maeGrupoPoblacionalId), "
                            + "(SELECT ma.nombre FROM Maestros ma WHERE ma.id = af.maeArlId), "
                            + "af.direccionResidencia, "
                            + "af.telefonoFijo, "
                            + "af.telefonoMovil, "
                            + "af.email, "
                            + "(SELECT au.nombre FROM AsegUbicaciones au WHERE au.id = af.afiliacionUbicacionesId), "
                            + "af.zona,  "
                            + "(SELECT ub.nombre FROM AsegUbicaciones au, Ubicaciones ub  WHERE au.id = af.afiliacionUbicacionesId AND ub.id = au.ubicacionesId), "
                            + "(SELECT cp.nombreRazonSocial FROM CntPrestadorSedes cps, CntPrestadores cp WHERE cps.id = af.primariaCntPrestadorSedesId AND cp.id = cps.cntPrestadoresId), "
                            + "(SELECT cps.codigoPrestador FROM CntPrestadorSedes cps WHERE cps.id = af.primariaCntPrestadorSedesId) "
                            + "FROM AsegAfiliados af, AsegRadicadoNovedades rad  "
                            + "WHERE af.id = "+id+" AND af.id = rad.asegAfiliadosId";
            
            Query q = getEntityManager().createQuery(strQuery);
            List<Object[]> lista = q.getResultList();
            SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy");
            if(lista.size()>0){
                for(Object[] row : lista){
                    reporte.setId(id);
                    reporte.setStrNumeroRadicacion(row[0].toString());
                    reporte.setDtmFechaRadicacion(formato.parse(row[1].toString()));
                    //reporte.setStrTipoTramite(row[2].toString());
                    //reporte.setStrTipoAfiliacion(row[3].toString());
                    reporte.setStrRegimen(row[2].toString());
                    //reporte.setStrTipoAfiliado(row[5].toString());
                    //reporte.setStrCodigo(row[6].toString());
                    reporte.setStrPrimerApellido(row[3].toString());
                    reporte.setStrSegundoApellido(row[4].toString());
                    reporte.setStrPrimerNombre(row[5].toString());
                    reporte.setStrSegundoNombre(row[6].toString());
                    reporte.setStrTipoDocumento(row[7].toString());
                    reporte.setStrNumeroDocumento(row[8].toString());
                    reporte.setStrSexo(row[9].toString());
                    reporte.setDtmFechaNacimiento(formato.parse(row[10].toString()));
                    reporte.setStrEtnia(row[11].toString());
                    reporte.setStrTipoDiscapacidad(row[12].toString());
                    reporte.setStrCondicionDiscapacidad(row[13].toString());
                    if(row[14] != null){
                        reporte.setStrPuntajeSisben(row[14].toString());
                    }
                    
                    reporte.setStrGrupoPoblacionEspecial(row[15].toString());
                    
                    if(row[16] != null){
                        reporte.setStrNombreARL(row[16].toString());
                    }
                    
                    //reporte.setStrNombrePensiones(row[21].toString());
                    reporte.setStrDireccionResidencia(row[17].toString());
                    reporte.setStrTelefono(row[18].toString());
                    reporte.setStrCelular(row[19].toString());
                    reporte.setStrCorreoElectronico(row[20].toString());
                    reporte.setStrMunicipio(row[21].toString());
                    reporte.setStrTipoZona(row[22].toString());
                    reporte.setStrDepartamento(row[23].toString());
                    //reporte.setStrPrimerApellidoCompanero(row[29].toString());
                    //reporte.setStrSegundoApellidoCompanero(row[30].toString());
                    //reporte.setStrPrimerNombreCompanero(row[31].toString());
                    //reporte.setStrSegundoNombreCompanero(row[32].toString());
                    //reporte.setStrTipoDocumentoCompanero(row[33].toString());
                    //reporte.setStrNumeroDocumentoCompanero(row[34].toString());
                    //reporte.setStrSexoCompanero(row[35].toString());
                    //reporte.setDtmFechaNacimientoCompanero(formato.parse(row[36].toString()));
                    //reporte.setStrPrimerApellidoBeneficiario(row[37].toString());
                    //reporte.setStrSegundoApellidoBeneficiario(row[38].toString());
                    //reporte.setStrPrimerNombreBeneficiario(row[39].toString());
                    //reporte.setStrSegundoNombreBeneficiario(row[40].toString());
                    //reporte.setStrTipoDocumentoBeneficiario(row[41].toString());
                    //reporte.setStrNumeroDocumentoBeneficiario(row[42].toString());
                    //reporte.setStrSexoBeneficiario(row[43].toString());
                    //reporte.setDtmFechaNacimientoBeneficiario(formato.parse(row[44].toString()));
                    //reporte.setStrParentescoBeneficiario(row[45].toString());
                    //reporte.setStrEtniaBeneficiario(row[46].toString());
                    //reporte.setStrTipoDiscapacidadBeneficiario(row[47].toString());
                    //reporte.setStrCondicionDiscapacidadBeneficiario(row[48].toString());
                    //reporte.setStrMunicipioBeneficiario(row[49].toString());
                    //reporte.setStrZonaBeneficiario(row[50].toString());
                    //reporte.setStrDepartamentoBeneficiario(row[51].toString());
                    //reporte.setStrTelefonoBeneficiario(row[52].toString());
                    reporte.setStrIpsPrimaria(row[24].toString());
                    reporte.setStrCodigoIpsPrimaria(row[25].toString());
                    
                    listaReportes.add(reporte);
                }
                
            }

        } catch (NoResultException e) {
            listaReportes = new ArrayList();
        } catch (Exception e) {
            listaReportes = new ArrayList();
        }finally {
            cerrarEntityManager();
        }
        return listaReportes;
    }

}
