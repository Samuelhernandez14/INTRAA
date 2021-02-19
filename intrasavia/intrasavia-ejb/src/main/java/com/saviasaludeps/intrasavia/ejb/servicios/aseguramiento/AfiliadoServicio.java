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
import com.saviasaludeps.intrasavia.ejb.entidades.AsegRadicadoNovedades;
import com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.ejb.entidades.AsegUbicaciones;
import com.saviasaludeps.intrasavia.ejb.entidades.Maestros;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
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
                            strQuery += "AND p.idAfiliado = '" + e.getValue() + "' ";
                            break;
                        case "serialBdua":
                            strQuery += "AND p.serialBdua LIKE '%" + e.getValue() + "%' ";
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
                            strQuery += "AND p.afiliacionUbicacionesId.nombre LIKE '%" + (String) e.getValue() + "%' ";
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
                            strQuery += "AND p.primariaCntPrestadorSedesId.nombreSede LIKE  '%" + (String) e.getValue() + "%' ";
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
                            strQuery += "AND p.idAfiliado = '" + e.getValue() + "' ";
                            break;
                        case "serialBdua":
                            strQuery += "AND p.serialBdua LIKE '%" + e.getValue() + "%' ";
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
                            strQuery += "AND p.afiliacionUbicacionesId.nombre LIKE '%" + (String) e.getValue() + "%' ";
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
                            strQuery += "AND p.primariaCntPrestadorSedesId.nombreSede LIKE  '%" + (String) e.getValue() + "%' ";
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
            //Cambio fecha nacimiento
            SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd");
            String fechaNacimiento = formatoFecha.format(obj.getFechaNacimiento());
            strQuery += " a.fechaNacimiento = '" + fechaNacimiento + "', ";
//            strQuery += " a.fechaNacimiento = :fechaNacimiento ,";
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
            // 2020-10-21 jyperez ajuste para soportar datos de la ubicación padre - Req Validacion Derechos de Afiliado
            if (per.getUbicacionesId() != null) {
                obj.setUbicacionPadre(new Ubicacion(null, per.getUbicacionesId().getId(), per.getUbicacionesId().getTipo(), per.getUbicacionesId().getCodigoPostal(), per.getUbicacionesId().getNombre()));
                obj.getUbicacionPadre().setPrefijo(per.getUbicacionesId().getPrefijo());
            }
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
    public List<AsegAfiliado> consultarAfiliadoLargo(String tipodocumento, String numeroDocumento, String fechaNacimiento, String primerNombre, String segundoNombre, String primerApellido, String segundoApellido) throws Exception {
        List<AsegAfiliado> listResult = new ArrayList();
        int i = 0;
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + "WHERE 1 = 1 ";

            if (!tipodocumento.equals("")) {
                strQuery += "AND p.maeTipoDocumentoId = " + tipodocumento + " ";
            }

            if (!numeroDocumento.equals("")) {
                strQuery += "AND p.numeroDocumento = '" + numeroDocumento + "' ";
            }

            if (!primerNombre.equals("")) {
                strQuery += "AND p.primerNombre = '" + primerNombre + "' ";
            }

            if (!segundoNombre.equals("")) {
                strQuery += "AND p.segundoNombre = '" + segundoNombre + "' ";
            }

            if (!primerApellido.equals("")) {
                strQuery += "AND p.primerApellido = '" + primerApellido + "' ";
            }

            if (!segundoApellido.equals("")) {
                strQuery += "AND p.segundoApellido = '" + segundoApellido + "' ";
            }

            if (!fechaNacimiento.equals("")) {
                strQuery += "AND p.fechaNacimiento = '" + fechaNacimiento + "' ";
            }

            strQuery += "ORDER BY p.id DESC";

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
    public AsegAfiliado consultar(String primerApellido, String primerNombre, Date fechaNacimiento) throws Exception {
        AsegAfiliado afiliadoResult = null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + " WHERE p.fechaNacimiento = '" + sdf.format(fechaNacimiento) + "' "
                    + " AND p.primerApellido = '" + primerApellido + "' "
                    + " AND p.primerNombre = '" + primerNombre + "' ";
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
        obj.setSerialBdua(per.getSerialBdua());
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
        //2020-08-18 jyperez nuevos campos solicitados
        obj.setDireccionResidencia(per.getDireccionResidencia());
        obj.setZona(per.getZona());
        obj.setTelefonoFijo(per.getTelefonoFijo());
        obj.setTelefonoMovil(per.getTelefonoMovil());
        obj.setEmail(per.getEmail());
        obj.setAutorizaEnvioEmail(per.getAutorizaEnvioEmail());
        obj.setAutorizaEnvioSms(per.getAutorizaEnvioSms());
        obj.setMaeGrupoPoblacional(per.getMaeGrupoPoblacionalId());
        obj.setEtnia(per.getEtnia());
        if (per.getPuntajeSisben() != null) {
            obj.setPuntajeSisben(per.getPuntajeSisben().doubleValue());
        }
        obj.setFichaSisben(per.getFichaSisben());
        obj.setFechaSisben(per.getFechaSisben());
        obj.setDiscapacidad(per.getDiscapacidad());
        obj.setTipoDiscapacidad(per.getTipoDiscapacidad());
        obj.setVictima(per.getVictima());
        obj.setObservacionNovedad(per.getObservacion());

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
        List<ReporteAfiliacion> listaReportes = new ArrayList();
        AsegAfiliados afiliado;
        Set<String> listaMae = new HashSet();
        try {
            String strQuery = "SELECT rad FROM AsegRadicadoNovedades rad WHERE rad.asegAfiliadosId = " + id;

            List<AsegRadicadoNovedades> lista = getEntityManager().createQuery(strQuery).getResultList();
            if (lista.size() > 0) {
                afiliado = lista.get(lista.size() - 1).getAsegAfiliadosId();

                listaMae.add("" + afiliado.getMaeTipoDocumentoId());
                listaMae.add(afiliado.getGenero());
                listaMae.add("" + afiliado.getMaeGrupoPoblacionalId());

                strQuery = "SELECT rad FROM AsegAfiliados rad WHERE rad.numeroDocumentoCf = '" + afiliado.getNumeroDocumento() + "'";
                List<AsegAfiliados> listaGrupoFamiliar = getEntityManager().createQuery(strQuery).getResultList();

                if (listaGrupoFamiliar.size() > 0) {
                    for (AsegAfiliados familiar : listaGrupoFamiliar) {
                        listaMae.add("" + familiar.getMaeTipoDocumentoId());
                        listaMae.add(familiar.getGenero());
                    }
                }

                strQuery = "SELECT m FROM Maestros m WHERE m.id IN (" + listaMae.toString().replace("[", "").replace("]", "") + ")";;

                List<Maestros> listaMaestros = getEntityManager().createQuery(strQuery).getResultList();
                HashMap<String, String> listadoMaestros = new HashMap<String, String>();
                for (Maestros maestro : listaMaestros) {
                    listadoMaestros.put(maestro.getId().toString(), maestro.getValor());
                }

                //Novedades
                String strNumeroRadicacion = lista.get(lista.size() - 1).getId().toString();
                Date dtmFechaRadicacion = lista.get(lista.size() - 1).getFechaHoraCrea();
                String strTipoTramite = "";
                if (afiliado.getFechaAfiliacionEps() != null) {
                    Date fechaInicial = afiliado.getFechaAfiliacionEps();
                    Date fechaFinal = new Date();
                    int dias = (int) ((fechaFinal.getTime() - fechaInicial.getTime()) / 86400000);
                    if (dias <= 15) {
                        strTipoTramite = "A";
                    } else {
                        strTipoTramite = "R";
                    }
                }
                String strTipoAfiliacion = afiliado.getTipoBeneficiario() == null ? "" : afiliado.getTipoBeneficiario();
                String strTipoAfiliado = afiliado.getTipoBeneficiario() == null ? "" : afiliado.getTipoBeneficiario();

                //Afiliado
                String strRegimen = afiliado.getRegimen() == null ? "" : afiliado.getRegimen();
                String strPrimerApellido = afiliado.getPrimerApellido() == null ? "" : afiliado.getPrimerApellido();
                String strSegundoApellido = afiliado.getSegundoApellido() == null ? "" : afiliado.getSegundoApellido();
                String strPrimerNombre = afiliado.getPrimerNombre() == null ? "" : afiliado.getPrimerNombre();
                String strSegundoNombre = afiliado.getSegundoNombre() == null ? "" : afiliado.getSegundoNombre();
                String strTipoDocumento = listadoMaestros.get("" + afiliado.getMaeTipoDocumentoId());
                String strNumeroDocumento = afiliado.getNumeroDocumento() == null ? "" : afiliado.getNumeroDocumento();
                String strSexo = listadoMaestros.get(afiliado.getGenero());
                Date dtmFechaNacimiento = afiliado.getFechaNacimiento();
                String strEtnia = afiliado.getEtnia() == null ? "" : afiliado.getEtnia();
                String strTipoDiscapacidad = afiliado.getTipoDiscapacidad() == null ? "" : afiliado.getTipoDiscapacidad();
                String strCondicionDiscapacidad = afiliado.getCondicionDiscapacidad() == null ? "" : afiliado.getCondicionDiscapacidad();
                String strPuntajeSisben = afiliado.getPuntajeSisben() == null ? "0" : afiliado.getPuntajeSisben().toString();
                String strGrupoPoblacionEspecial = "" + afiliado.getMaeGrupoPoblacionalId() == null ? "" : listadoMaestros.get("" + afiliado.getMaeGrupoPoblacionalId());
                String strNombreARL = afiliado.getMaeArlId() == null ? "" : afiliado.getMaeArlId().toString();
                String strNombrePensiones = "";
                String strDireccionResidencia = afiliado.getDireccionResidencia() == null ? "" : afiliado.getDireccionResidencia();
                String strTelefono = afiliado.getTelefonoFijo() == null ? "" : afiliado.getTelefonoFijo();
                String strCelular = afiliado.getTelefonoMovil() == null ? "" : afiliado.getTelefonoMovil();
                String strCorreoElectronico = afiliado.getEmail() == null ? "" : afiliado.getEmail();
                String strMunicipio = afiliado.getAfiliacionUbicacionesId() == null ? "" : afiliado.getAfiliacionUbicacionesId().getNombre();
                String strTipoZona = afiliado.getZona() == null ? "" : afiliado.getZona();
                String strDepartamento = afiliado.getAfiliacionUbicacionesId() == null ? "" : afiliado.getAfiliacionUbicacionesId().getUbicacionesId().getNombre();
                String strIpsPrimaria = afiliado.getPrimariaCntPrestadorSedesId() == null ? "" : afiliado.getPrimariaCntPrestadorSedesId().getNombreSede();
                String strCodigoIpsPrimaria = afiliado.getPrimariaCntPrestadorSedesId() == null ? "" : afiliado.getPrimariaCntPrestadorSedesId().getCodigoHabilitacionSede();

                //Compañero
                String strPrimerApellidoCompanero = null;
                String strSegundoApellidoCompanero = null;
                String strPrimerNombreCompanero = null;
                String strSegundoNombreCompanero = null;
                String strTipoDocumentoCompanero = null;
                String strNumeroDocumentoCompanero = null;
                String strSexoCompanero = null;
                Date dtmFechaNacimientoCompanero = null;
                if (listaGrupoFamiliar.size() > 0) {
                    for (AsegAfiliados familiar : listaGrupoFamiliar) {
                        if (familiar.getParentescoCotizante() != null && familiar.getParentescoCotizante().equals("1")) {
                            strPrimerApellidoCompanero = familiar.getPrimerApellido();
                            strSegundoApellidoCompanero = familiar.getSegundoApellido();
                            strPrimerNombreCompanero = familiar.getPrimerNombre();
                            strSegundoNombreCompanero = familiar.getSegundoNombre();
                            strTipoDocumentoCompanero = listadoMaestros.get("" + familiar.getMaeTipoDocumentoId());
                            strNumeroDocumentoCompanero = familiar.getNumeroDocumento();
                            strSexoCompanero = listadoMaestros.get(familiar.getGenero());
                            dtmFechaNacimientoCompanero = familiar.getFechaNacimiento();
                        }
                    }
                }

                int contador = 0;
                if (listaGrupoFamiliar.size() > 1) {
                    for (AsegAfiliados familiar : listaGrupoFamiliar) {
                        ReporteAfiliacion reporte = new ReporteAfiliacion();

                        //Novedades
                        reporte.setStrNumeroRadicacion(strNumeroRadicacion);
                        reporte.setDtmFechaRadicacion(dtmFechaRadicacion);
                        reporte.setStrTipoTramite(strTipoTramite);
                        reporte.setStrTipoAfiliacion(strTipoAfiliacion);
                        reporte.setStrTipoAfiliado(strTipoAfiliado);

                        //Afiliado
                        reporte.setStrRegimen(strRegimen);
                        reporte.setStrPrimerApellido(strPrimerApellido);
                        reporte.setStrSegundoApellido(strSegundoApellido);
                        reporte.setStrPrimerNombre(strPrimerNombre);
                        reporte.setStrSegundoNombre(strSegundoNombre);
                        reporte.setStrTipoDocumento(strTipoDocumento);
                        reporte.setStrNumeroDocumento(strNumeroDocumento);
                        reporte.setStrSexo(strSexo);
                        reporte.setDtmFechaNacimiento(dtmFechaNacimiento);
                        reporte.setStrEtnia(strEtnia);
                        reporte.setStrTipoDiscapacidad(strTipoDiscapacidad);
                        reporte.setStrCondicionDiscapacidad(strCondicionDiscapacidad);
                        reporte.setStrPuntajeSisben(strPuntajeSisben);
                        reporte.setStrGrupoPoblacionEspecial(strGrupoPoblacionEspecial);
                        reporte.setStrNombreARL(strNombreARL);
                        reporte.setStrNombrePensiones(strNombrePensiones);
                        reporte.setStrDireccionResidencia(strDireccionResidencia);
                        reporte.setStrTelefono(strTelefono);
                        reporte.setStrCelular(strCelular);
                        reporte.setStrCorreoElectronico(strCorreoElectronico);
                        reporte.setStrMunicipio(strMunicipio);
                        reporte.setStrTipoZona(strTipoZona);
                        reporte.setStrDepartamento(strDepartamento);
                        reporte.setStrIpsPrimaria(strIpsPrimaria);
                        reporte.setStrCodigoIpsPrimaria(strCodigoIpsPrimaria);

                        //Compañero
                        reporte.setStrPrimerApellidoCompanero(strPrimerApellidoCompanero);
                        reporte.setStrSegundoApellidoCompanero(strSegundoApellidoCompanero);
                        reporte.setStrPrimerNombreCompanero(strPrimerNombreCompanero);
                        reporte.setStrSegundoNombreCompanero(strSegundoNombreCompanero);
                        reporte.setStrTipoDocumentoCompanero(strTipoDocumentoCompanero);
                        reporte.setStrNumeroDocumentoCompanero(strNumeroDocumentoCompanero);
                        reporte.setStrSexoCompanero(strSexoCompanero);
                        reporte.setDtmFechaNacimientoCompanero(dtmFechaNacimientoCompanero);

                        if (familiar.getParentescoCotizante() != null && !familiar.getParentescoCotizante().equals("1") && contador < 1) {
                            String primerApellido = familiar.getPrimerApellido();
                            String segundoApellido = familiar.getSegundoApellido();
                            String primerNombre = familiar.getPrimerNombre();
                            String segundoNombre = familiar.getSegundoNombre();
                            String tipoDocumento = listadoMaestros.get("" + familiar.getMaeTipoDocumentoId());
                            String numeroDocumento = familiar.getNumeroDocumento();
                            String genero = listadoMaestros.get(familiar.getGenero());
                            Date fechaNacimiento = familiar.getFechaNacimiento();
                            String parentezco = familiar.getParentescoCotizante();
                            String etnia = familiar.getEtnia();
                            String discapacidad = familiar.getTipoDiscapacidad() == null ? "" : familiar.getTipoDiscapacidad();
                            String condicion = familiar.getCondicionDiscapacidad() == null ? "" : familiar.getCondicionDiscapacidad();
                            String municipio = familiar.getAfiliacionUbicacionesId() == null ? null : familiar.getAfiliacionUbicacionesId().getNombre();
                            String zona = familiar.getZona();
                            String departamento = familiar.getAfiliacionUbicacionesId() == null ? null : familiar.getAfiliacionUbicacionesId().getUbicacionesId().getNombre();
                            String telefono = familiar.getTelefonoMovil();

                            //Beneficiario
                            reporte.setStrPrimerApellidoBeneficiario(primerApellido);
                            reporte.setStrSegundoApellidoBeneficiario(segundoApellido);
                            reporte.setStrPrimerNombreBeneficiario(primerNombre);
                            reporte.setStrSegundoNombreBeneficiario(segundoNombre);
                            reporte.setStrTipoDocumentoBeneficiario(tipoDocumento);
                            reporte.setStrNumeroDocumentoBeneficiario(numeroDocumento);
                            reporte.setStrSexoBeneficiario(genero);
                            reporte.setDtmFechaNacimientoBeneficiario(fechaNacimiento);
                            reporte.setStrParentescoBeneficiario(parentezco);
                            reporte.setStrEtniaBeneficiario(etnia);
                            reporte.setStrTipoDiscapacidadBeneficiario(discapacidad);
                            reporte.setStrCondicionDiscapacidadBeneficiario(condicion);
                            reporte.setStrMunicipioBeneficiario(municipio);
                            reporte.setStrZonaBeneficiario(zona);
                            reporte.setStrDepartamentoBeneficiario(departamento);
                            reporte.setStrTelefonoBeneficiario(telefono);
                            if (contador < 1) {
                                listaReportes.add(reporte);
                                contador++;
                            }

                        }

                    }
                } else {
                    ReporteAfiliacion reporte = new ReporteAfiliacion();

                    //Novedades
                    reporte.setStrNumeroRadicacion(strNumeroRadicacion);
                    reporte.setDtmFechaRadicacion(dtmFechaRadicacion);
                    reporte.setStrTipoTramite(strTipoTramite);
                    reporte.setStrTipoAfiliacion(strTipoAfiliacion);
                    reporte.setStrTipoAfiliado(strTipoAfiliado);

                    //Afiliado
                    reporte.setStrRegimen(strRegimen);
                    reporte.setStrPrimerApellido(strPrimerApellido);
                    reporte.setStrSegundoApellido(strSegundoApellido);
                    reporte.setStrPrimerNombre(strPrimerNombre);
                    reporte.setStrSegundoNombre(strSegundoNombre);
                    reporte.setStrTipoDocumento(strTipoDocumento);
                    reporte.setStrNumeroDocumento(strNumeroDocumento);
                    reporte.setStrSexo(strSexo);
                    reporte.setDtmFechaNacimiento(dtmFechaNacimiento);
                    reporte.setStrEtnia(strEtnia);
                    reporte.setStrTipoDiscapacidad(strTipoDiscapacidad);
                    reporte.setStrCondicionDiscapacidad(strCondicionDiscapacidad);
                    reporte.setStrPuntajeSisben(strPuntajeSisben);
                    reporte.setStrGrupoPoblacionEspecial(strGrupoPoblacionEspecial);
                    reporte.setStrNombreARL(strNombreARL);
                    reporte.setStrNombrePensiones(strNombrePensiones);
                    reporte.setStrDireccionResidencia(strDireccionResidencia);
                    reporte.setStrTelefono(strTelefono);
                    reporte.setStrCelular(strCelular);
                    reporte.setStrCorreoElectronico(strCorreoElectronico);
                    reporte.setStrMunicipio(strMunicipio);
                    reporte.setStrTipoZona(strTipoZona);
                    reporte.setStrDepartamento(strDepartamento);
                    reporte.setStrIpsPrimaria(strIpsPrimaria);
                    reporte.setStrCodigoIpsPrimaria(strCodigoIpsPrimaria);

                    //Compañero
                    reporte.setStrPrimerApellidoCompanero(strPrimerApellidoCompanero);
                    reporte.setStrSegundoApellidoCompanero(strSegundoApellidoCompanero);
                    reporte.setStrPrimerNombreCompanero(strPrimerNombreCompanero);
                    reporte.setStrSegundoNombreCompanero(strSegundoNombreCompanero);
                    reporte.setStrTipoDocumentoCompanero(strTipoDocumentoCompanero);
                    reporte.setStrNumeroDocumentoCompanero(strNumeroDocumentoCompanero);
                    reporte.setStrSexoCompanero(strSexoCompanero);
                    reporte.setDtmFechaNacimientoCompanero(dtmFechaNacimientoCompanero);

                    //Beneficiario
                    reporte.setStrPrimerApellidoBeneficiario("");
                    reporte.setStrSegundoApellidoBeneficiario("");
                    reporte.setStrPrimerNombreBeneficiario("");
                    reporte.setStrSegundoNombreBeneficiario("");
                    reporte.setStrTipoDocumentoBeneficiario("");
                    reporte.setStrNumeroDocumentoBeneficiario("");
                    reporte.setStrSexoBeneficiario("");
                    reporte.setDtmFechaNacimientoBeneficiario(null);
                    reporte.setStrParentescoBeneficiario("");
                    reporte.setStrEtniaBeneficiario("");
                    reporte.setStrTipoDiscapacidadBeneficiario("");
                    reporte.setStrCondicionDiscapacidadBeneficiario("");
                    reporte.setStrMunicipioBeneficiario("");
                    reporte.setStrZonaBeneficiario("");
                    reporte.setStrDepartamentoBeneficiario("");
                    reporte.setStrTelefonoBeneficiario("");

                    if (listaGrupoFamiliar.size() > 0) {
                        if (listaGrupoFamiliar.get(0).getParentescoCotizante() != null && !listaGrupoFamiliar.get(0).getParentescoCotizante().equals("1")) {
                            String primerApellido = listaGrupoFamiliar.get(0).getPrimerApellido();
                            String segundoApellido = listaGrupoFamiliar.get(0).getSegundoApellido();
                            String primerNombre = listaGrupoFamiliar.get(0).getPrimerNombre();
                            String segundoNombre = listaGrupoFamiliar.get(0).getSegundoNombre();
                            String tipoDocumento = listadoMaestros.get("" + listaGrupoFamiliar.get(0).getMaeTipoDocumentoId());
                            String numeroDocumento = listaGrupoFamiliar.get(0).getNumeroDocumento();
                            String genero = listadoMaestros.get(listaGrupoFamiliar.get(0).getGenero());
                            Date fechaNacimiento = listaGrupoFamiliar.get(0).getFechaNacimiento();
                            String parentezco = listaGrupoFamiliar.get(0).getParentescoCotizante();
                            String etnia = listaGrupoFamiliar.get(0).getEtnia();
                            String discapacidad = listaGrupoFamiliar.get(0).getTipoDiscapacidad() == null ? "" : listaGrupoFamiliar.get(0).getTipoDiscapacidad();
                            String condicion = listaGrupoFamiliar.get(0).getCondicionDiscapacidad() == null ? "" : listaGrupoFamiliar.get(0).getCondicionDiscapacidad();
                            String municipio = listaGrupoFamiliar.get(0).getAfiliacionUbicacionesId() == null ? null : listaGrupoFamiliar.get(0).getAfiliacionUbicacionesId().getNombre();
                            String zona = listaGrupoFamiliar.get(0).getZona();
                            String departamento = listaGrupoFamiliar.get(0).getAfiliacionUbicacionesId() == null ? null : listaGrupoFamiliar.get(0).getAfiliacionUbicacionesId().getUbicacionesId().getNombre();
                            String telefono = listaGrupoFamiliar.get(0).getTelefonoMovil();

                            //Beneficiario
                            reporte.setStrPrimerApellidoBeneficiario(primerApellido);
                            reporte.setStrSegundoApellidoBeneficiario(segundoApellido);
                            reporte.setStrPrimerNombreBeneficiario(primerNombre);
                            reporte.setStrSegundoNombreBeneficiario(segundoNombre);
                            reporte.setStrTipoDocumentoBeneficiario(tipoDocumento);
                            reporte.setStrNumeroDocumentoBeneficiario(numeroDocumento);
                            reporte.setStrSexoBeneficiario(genero);
                            reporte.setDtmFechaNacimientoBeneficiario(fechaNacimiento);
                            reporte.setStrParentescoBeneficiario(parentezco);
                            reporte.setStrEtniaBeneficiario(etnia);
                            reporte.setStrTipoDiscapacidadBeneficiario(discapacidad);
                            reporte.setStrCondicionDiscapacidadBeneficiario(condicion);
                            reporte.setStrMunicipioBeneficiario(municipio);
                            reporte.setStrZonaBeneficiario(zona);
                            reporte.setStrDepartamentoBeneficiario(departamento);
                            reporte.setStrTelefonoBeneficiario(telefono);
                        }
                    }
                    listaReportes.add(reporte);
                }
            }

        } catch (NoResultException e) {
            listaReportes = new ArrayList();
        } catch (Exception e) {
            listaReportes = new ArrayList();
        } finally {
            cerrarEntityManager();
        }
        return listaReportes;
    }

    @Override
    public AsegAfiliado consultar(String idAfiliado) throws java.lang.Exception {
        AsegAfiliado afiliadoResult = null;
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + " WHERE p.idAfiliado = '" + idAfiliado + "' ";
            AsegAfiliados obj = (AsegAfiliados) getEntityManager().createQuery(strQuery).getSingleResult();
            afiliadoResult = castEntidadNegocioLargo(obj);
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
    public AsegAfiliado consultar(String primerApellido, String segundoApellido, String primerNombre, String segundoNombre, Date fechaNacimiento) throws java.lang.Exception {
        AsegAfiliado afiliadoResult = null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + " WHERE p.fechaNacimiento = '" + sdf.format(fechaNacimiento) + "' "
                    + " AND p.primerApellido = '" + primerApellido + "' ";
            //2020-10-26 jyperez INC 319 incluimos la validación por valor NULO
            if (segundoApellido == null) {
                strQuery = strQuery + " AND p.segundoApellido IS NULL ";
            } else if (segundoApellido.equals("")) {
                strQuery = strQuery + " AND (p.segundoApellido IS NULL OR p.segundoApellido = '" + segundoApellido + "') ";
            } else {
                strQuery = strQuery + " AND p.segundoApellido = '" + segundoApellido + "' ";
            }
            strQuery = strQuery + " AND p.primerNombre = '" + primerNombre + "' ";
            if (segundoNombre == null) {
                strQuery = strQuery + " AND p.segundoNombre IS NULL ";
            } else if (segundoNombre.equals("")) {
                strQuery = strQuery + " AND (p.segundoNombre IS NULL OR p.segundoNombre = '" + segundoNombre + "') ";
            } else {
                strQuery = strQuery + " AND p.segundoNombre = '" + segundoNombre + "' ";
            }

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
    public AsegAfiliado consultar(int codigoDocumento, String numeroDocumento, String primerApellido, String segundoApellido, String primerNombre, String segundoNombre, Date fechaNacimiento) throws java.lang.Exception {
        AsegAfiliado afiliadoResult = null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + " WHERE p.fechaNacimiento = '" + sdf.format(fechaNacimiento) + "' "
                    + " AND p.primerApellido = '" + primerApellido + "' "
                    + " AND p.segundoApellido = '" + segundoApellido + "' "
                    + " AND p.primerNombre = '" + primerNombre + "' "
                    + " AND p.segundoNombre = '" + segundoNombre + "' "
                    + " AND p.maeTipoDocumentoId = " + codigoDocumento + " "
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
    public List<AsegAfiliado> consultarPorNumeroDocumento(String numeroDocumento) throws Exception {
        List<AsegAfiliado> listResult = new ArrayList();
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + " WHERE p.numeroDocumento = '" + numeroDocumento + "' "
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
    public List<AsegAfiliado> consultarPorFoneticos(String primerApellido, String segundoApellido, String primerNombre, String segundoNombre) throws java.lang.Exception {
        List<AsegAfiliado> listResult = new ArrayList();
        try {
            String strQuery = "FROM AsegAfiliados p "
                    + " WHERE SOUNDEX(CONCAT(p.primerNombre,IFNULL(p.segundoNombre,''),p.primerApellido,IFNULL(p.segundoApellido,''))) "
                    + " = SOUNDEX('" + primerNombre + segundoNombre + primerApellido + segundoApellido + "') ";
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

}
