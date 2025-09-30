/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.autorizacion;

import com.saviasaludeps.intrasavia.dominio.administracion.GnConfiguracion;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliado;
import com.saviasaludeps.intrasavia.dominio.historico.AuAnexo3Obj;
import com.saviasaludeps.intrasavia.dominio.historico.AuAnexo4AnexosObj;
import com.saviasaludeps.intrasavia.dominio.historico.CoIpsObj;
import com.saviasaludeps.intrasavia.dominio.historico.CoIpsSede;
import com.saviasaludeps.intrasavia.dominio.historico.CrAccion;
import com.saviasaludeps.intrasavia.dominio.historico.CrContacto;
import com.saviasaludeps.intrasavia.dominio.historico.CrContactoAnexo;
import com.saviasaludeps.intrasavia.dominio.historico.AuAnexo4Obj;
import com.saviasaludeps.intrasavia.dominio.historico.HistDescarga;
import com.saviasaludeps.intrasavia.dominio.historico.MaDiagnostico;
import com.saviasaludeps.intrasavia.dominio.historico.MaEspecialidad;
import com.saviasaludeps.intrasavia.dominio.historico.MaMunicipio;
import com.saviasaludeps.intrasavia.dominio.historico.MaServicio;
import com.saviasaludeps.intrasavia.dominio.historico.MaTiposAnexosObj;
import com.saviasaludeps.intrasavia.dominio.historico.MaUsuarioSistema;
import com.saviasaludeps.intrasavia.dominio.historico.MaGrupoEtnico;
import com.saviasaludeps.intrasavia.dominio.historico.MaGrupoPoblacional;
import com.saviasaludeps.intrasavia.dominio.historico.MaTipoDiscapacidad;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliados;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AuAnexo3;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoIps;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoIpsSedes;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CrAcciones;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CrContactos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CrContactosAnexos;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AuAnexo4;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AuAnexo4Anexos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaDiagnosticos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaEspecialidades;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaGruposEtnicos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaGruposPoblacionales;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaMunicipios;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaServicios;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposAnexos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposDiscapacidades;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaUsuariosSistema;
import com.saviasaludeps.intrasavia.historico.ejb.servicios.afiliados.AfiliadoServicio;
import com.saviasaludeps.intrasavia.historico.ejb.servicios.contratos.ContratoIpsServicio;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.negocio.administracion.HistDescargasRemoto;
import com.saviasaludeps.intrasavia.negocio.historico.AutorizacionRemoto;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.TemporalType;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import com.saviasaludeps.intrasavia.negocio.administracion.ConfiguracionRemoto;

/**
 *
 * @author Fabian Coronel
 */
@Stateless
@Remote(AutorizacionRemoto.class)
@Local(AutorizacionLocal.class)
public class AutorizacionServicio extends GenericoServicio implements AutorizacionLocal, AutorizacionRemoto {

    private Date convertToDate(Object dateParam) {
        if (dateParam == null) {
            return null;
        }
        if (dateParam instanceof Date) {
            return (Date) dateParam;
        }
        if (dateParam instanceof LocalDate) {
            LocalDate localDate = (LocalDate) dateParam;
            return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        }
        throw new IllegalArgumentException("Tipo de fecha no soportado: " + dateParam.getClass());
    }

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(c) FROM AuAnexo4 c "
                    + "WHERE c.fechaYHoraSolicitud BETWEEN :fh_inicio AND :fh_fin ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "anexo3.afiliado.codTipoDocumento":
                            strQuery += "AND c.idAnexo3.idAfiliado.codTipoDocumento LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.afiliado.documento":
                            strQuery += "AND c.idAnexo3.idAfiliado.documento LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.afiliado.primerNombre":
                            strQuery += "AND concat(c.idAnexo3.idAfiliado.primerNombre, ' ',c.idAnexo3.idAfiliado.segundoNombre) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.afiliado.primerApellido":
                            strQuery += "AND concat(c.idAnexo3.idAfiliado.primerApellido, ' ',c.idAnexo3.idAfiliado.segundoApellido) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.ipsSede.nomSede":
                            strQuery += "AND c.idAnexo3.idIpsSede.nomSede LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.autorizacion":
                            strQuery += "AND c.idAnexo3.autorizacion LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.vinculo":
                            strQuery += "AND c.idContacto.vinculo LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "ipsSede.nomSede":
                            strQuery += "AND c.idIpsSede.nomSede LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.planAnexo3":
                            strQuery += "AND c.idAnexo3.planAnexo3 LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "codServicio":
                            strQuery += "AND c.codServicio LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "descrServicio":
                            strQuery += "AND c.descrServicio LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "cantidadAut":
                            strQuery += "AND c.cantidadAut LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "especialidad.nomEspecialidad":
                            strQuery += "AND c.idEspecialidad.nomEspecialidad LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.motivoConsulta":
                            strQuery += "AND c.idAnexo3.motivoConsulta LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "codDiagnostico":
                            strQuery += "AND c.codDiagnostico LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.estadoSolicitud":
                            strQuery += "AND c.idAnexo3.estadoSolicitud LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "ordenPaga":
                            strQuery += "AND c.ordenPaga LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "usuarioAutoriza":
                            strQuery += "AND c.usuarioAutoriza LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "notaAuditor":
                            strQuery += "AND c.notaAuditor LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "observaciones":
                            strQuery += "AND c.observaciones LIKE '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .setParameter("fh_inicio", convertToDate(paramConsulta.getParametroConsulta1()), TemporalType.DATE)
                    .setParameter("fh_fin", convertToDate(paramConsulta.getParametroConsulta2()), TemporalType.DATE)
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
    public List<AuAnexo4Obj> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<AuAnexo4Obj> listResult = new ArrayList();
        try {
            String strQuery = "FROM AuAnexo4 c "
                    + "WHERE c.fechaYHoraSolicitud BETWEEN :fh_inicio AND :fh_fin ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "anexo3.afiliado.codTipoDocumento":
                            strQuery += "AND c.idAnexo3.idAfiliado.codTipoDocumento LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.afiliado.documento":
                            strQuery += "AND c.idAnexo3.idAfiliado.documento LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.afiliado.primerNombre":
                            strQuery += "AND concat(c.idAnexo3.idAfiliado.primerNombre, ' ',c.idAnexo3.idAfiliado.segundoNombre) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.afiliado.primerApellido":
                            strQuery += "AND concat(c.idAnexo3.idAfiliado.primerApellido, ' ',c.idAnexo3.idAfiliado.segundoApellido) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.ipsSede.nomSede":
                            strQuery += "AND c.idAnexo3.idIpsSede.nomSede LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.autorizacion":
                            strQuery += "AND c.idAnexo3.autorizacion LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.vinculo":
                            strQuery += "AND c.idContacto.vinculo LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "ipsSede.nomSede":
                            strQuery += "AND c.idIpsSede.nomSede LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.planAnexo3":
                            strQuery += "AND c.idAnexo3.planAnexo3 LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "codServicio":
                            strQuery += "AND c.codServicio LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "descrServicio":
                            strQuery += "AND c.descrServicio LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "cantidadAut":
                            strQuery += "AND c.cantidadAut LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "especialidad.nomEspecialidad":
                            strQuery += "AND c.idEspecialidad.nomEspecialidad LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.motivoConsulta":
                            strQuery += "AND c.idAnexo3.motivoConsulta LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "codDiagnostico":
                            strQuery += "AND c.codDiagnostico LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "anexo3.estadoSolicitud":
                            strQuery += "AND c.idAnexo3.estadoSolicitud LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "ordenPaga":
                            strQuery += "AND c.ordenPaga LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "usuarioAutoriza":
                            strQuery += "AND c.usuarioAutoriza LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "notaAuditor":
                            strQuery += "AND c.notaAuditor LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "observaciones":
                            strQuery += "AND c.observaciones LIKE '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            if (paramConsulta.getOrden() != null) {
                String replaceString = paramConsulta.getOrden().replace("anexo3", "idAnexo3");
                replaceString = replaceString.replace(".afiliado", ".idAfiliado");
                replaceString = replaceString.replace(".ipsSede", ".idIpsSede");
                replaceString = replaceString.replace(".municipio", ".idMunicipio");
                replaceString = replaceString.replace("especialidad", "idEspecialidad");
                strQuery += "ORDER BY  c." + replaceString + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            }
            List<AuAnexo4> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("fh_inicio", convertToDate(paramConsulta.getParametroConsulta1()), TemporalType.DATE)
                    .setParameter("fh_fin", convertToDate(paramConsulta.getParametroConsulta2()), TemporalType.DATE)
                    .getResultList();
            for (AuAnexo4 crDatosClinicos : list) {
                listResult.add(castEntidadNegocio(crDatosClinicos, true));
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

    public static AuAnexo4Obj castEntidadNegocio(AuAnexo4 ent, boolean lista) {
        AuAnexo4Obj obj = new AuAnexo4Obj();
        if (ent != null) {
            obj.setId(ent.getIdAnexo4());
            obj.setNumeroDeSolicitud(ent.getNumeroDeSolicitud());
            obj.setAutorizacion(ent.getAutorizacion());
            //obj.setContratoAfil(ent.getContratoAfil());
            obj.setCodHabilitacionSede(ent.getCodHabilitacionSede());
            obj.setFechaYHoraSolicitud(ent.getFechaYHoraSolicitud());
            obj.setFechaAutorizacion(ent.getFechaAutorizacion());
            obj.setTipoAutorizacion(ent.getTipoAutorizacion());
            obj.setCodEps(ent.getCodEps());
            obj.setNombreEps(ent.getNombreEps());
            obj.setPrimerApe(ent.getPrimerApe());
            obj.setSegundoApe(ent.getSegundoApe());
            obj.setPrimerNom(ent.getPrimerNom());
            obj.setSegundoNom(ent.getSegundoNom());
            obj.setCodTipoDocumento(ent.getCodTipoDocumento());
            obj.setDocAfiliado(ent.getDocAfiliado());
            obj.setFechaNacAfil(ent.getFechaNacAfil());
            obj.setCodGenero(ent.getCodGenero());
            obj.setDireccionafiliado(ent.getDireccionafiliado());
            obj.setNomDeparAfil(ent.getNomDeparAfil());
            obj.setNomCiudadAfil(ent.getNomCiudadAfil());
            obj.setTelresAfil(ent.getTelresAfil());
            obj.setEmailAfil(ent.getEmailAfil());
            obj.setUbicacionDePaciente(ent.getUbicacionDePaciente());
            obj.setGuia(ent.getGuia());
            obj.setCantidadAut(ent.getCantidadAut());
            obj.setCodServicio(ent.getCodServicio());
            obj.setCodGrupo(ent.getCodGrupo());
            obj.setObservaciones(ent.getObservaciones());
            obj.setDescrServicio(ent.getDescrServicio());
            obj.setCodDiagnostico(ent.getCodDiagnostico());
            obj.setDescrDiagnostico(ent.getDescrDiagnostico());
            obj.setCodEspecialidad(ent.getCodEspecialidad());
            obj.setValorCopago(ent.getValorCopago());
            obj.setValorCuotaModeradora(ent.getValorCuotaModeradora());
            obj.setNombreSolicitante(ent.getNombreSolicitante());
            obj.setTelefonoSolicitante(ent.getTelefonoSolicitante());
            obj.setCargoSolicitante(ent.getCargoSolicitante());
            obj.setCelularSolicitante(ent.getCelularSolicitante());
            obj.setSemanasAfiliado(ent.getSemanasAfiliado());
            obj.setRegimen(ent.getRegimen());
            obj.setCama(ent.getCama());
            obj.setUsuarioAutoriza(ent.getUsuarioAutoriza());
            obj.setOrdenPaga(ent.getOrdenPaga());
            obj.setNotaAuditor(ent.getNotaAuditor());
            obj.setFechaProcesoNota(ent.getFechaProcesoNota());
            obj.setAnexo3(castEntidadNegocio(ent.getIdAnexo3()));
            obj.setIpsSede(castEntidadNegocio(ent.getIdIpsSede()));
            obj.setEspecialidad(castEntidadNegocio(ent.getIdEspecialidad()));
            obj.setServicio(castEntidadNegocio(ent.getIdServicio()));
            if (!lista) {
                obj.setMunicipio(castEntidadNegocio(ent.getIdMunicipio()));
                obj.setDiagnostico(castEntidadNegocio(ent.getIdDiagnostico()));
//            obj.setGrupoServicio(castEntidadNegocio(ent.getIdGrupoServicio()));
                // Validación de null para evitar NullPointerException
//                if (ent.getIdAfiliado() != null) {
//                    obj.setAfiliado(castEntidadNegocio(ent.getIdAfiliado()));
//                }
                obj.setAuAnexo4AnexosList(castEntidadNegocio5(ent.getAuAnexo4AnexosList()));
            }
        }

        return obj;
    }

    // CAST ENTIDAD NEGOCIO 

    public static List<CrContacto> castEntidadNegocio2(List<CrContactos> entList) {
        List<CrContacto> objList = new ArrayList<>();
        for (CrContactos ent : entList) {
            CrContacto obj = new CrContacto();
            obj.setId(ent.getIdContacto());
            obj.setNumContacto(ent.getNumContacto());
            obj.setContratoAfil(ent.getContratoAfil());
            obj.setCodHabilitacionSede(ent.getCodHabilitacionSede());
            obj.setNumAutorizacion(ent.getNumAutorizacion());
            obj.setOtraIps(ent.getOtraIps());
            obj.setNomQuienReporta(ent.getNomQuienReporta());
            obj.setCodMunicipioReporte(ent.getCodMunicipioReporte());
            obj.setTelefono(ent.getTelefono());
            obj.setVinculo(ent.getVinculo());
            obj.setFecEvento(ent.getFecEvento());
            obj.setEstadoRemision(ent.getEstadoRemision());
            obj.setNomUsuario(ent.getNomUsuario());
            obj.setFecLlamada(ent.getFecLlamada());
            obj.setRemisionPertinente(ent.getRemisionPertinente());
            obj.setRemisionElectiva(ent.getRemisionElectiva());
            obj.setRemisionOportuna(ent.getRemisionOportuna());
            obj.setRemisionCompleta(ent.getRemisionCompleta());
            objList.add(obj);
        }
        return objList;
    }

    public static List<AuAnexo4AnexosObj> castEntidadNegocio5(List<AuAnexo4Anexos> entList) {
        List<AuAnexo4AnexosObj> objList = new ArrayList<>();
        for (AuAnexo4Anexos ent : entList) {
            AuAnexo4AnexosObj obj = new AuAnexo4AnexosObj();
            obj.setId(ent.getIdAnexo4Anexo());
            obj.setNumAutorizacion(ent.getNumAutorizacion());
            obj.setRutAnexo(ent.getRutAnexo());
            obj.setNomAnexo(ent.getNomAnexo());
            obj.setFecAnexo(ent.getFecAnexo());
            obj.setObsAnexo(ent.getObsAnexo());
//            obj.setAnexo4(ent.getIdAnexo4());
            obj.setTipoAnexo(castEntidadNegocio(ent.getIdTipoAnexo()));
            obj.setUsuarioSistema(castEntidadNegocio(ent.getIdUsuarioSistema()));
            objList.add(obj);

        }
        return objList;
    }

    public static MaTiposAnexosObj castEntidadNegocio(MaTiposAnexos ent) {
        MaTiposAnexosObj obj = new MaTiposAnexosObj();
        if (ent != null) {
            obj.setId(ent.getIdTipoAnexo());
            obj.setCodTipoAnexo(ent.getCodTipoAnexo());
            obj.setNomTipoAnexo(ent.getNomTipoAnexo());
            obj.setAltTipoAnexo(ent.getAltTipoAnexo());
        }
        return obj;
    }

    public static MaUsuarioSistema castEntidadNegocio(MaUsuariosSistema ent) {
        MaUsuarioSistema obj = new MaUsuarioSistema();
        if (ent != null) {
            obj.setId(ent.getIdUsuarioSistema());
            obj.setNomUsuarioSistema(ent.getNomUsuarioSistema());
            obj.setCodUsuarioSistema(ent.getCodUsuarioSistema());
        }
        return obj;
    }

    private static MaServicio castEntidadNegocio(MaServicios ent) {
        MaServicio obj = new MaServicio();
        if (null != ent) {
            obj.setId(ent.getIdServicio());
            obj.setCodServicio(ent.getCodServicio());
            obj.setCodGrupo(ent.getCodGrupo());
            obj.setNomServicio(ent.getNomServicio());
            obj.setAbreviatura(ent.getAbreviatura());
            obj.setCodEntidad(ent.getCodEntidad());
            obj.setClasificacionContable(ent.getClasificacionContable());
            obj.setAplicaEspecialidad(ent.getAplicaEspecialidad());
            obj.setCodEntidadSinPuntos(ent.getCodEntidadSinPuntos());
            obj.setComplejidad(ent.getComplejidad());
            obj.setRegistroSanitario(ent.getRegistroSanitario());
            obj.setTipoServicio(ent.getTipoServicio());
            obj.setEstadoServicio(ent.getEstadoServicio());
            obj.setCum(ent.getCum());
            obj.setObsServicio(ent.getObsServicio());
            obj.setFormulaMagistral(ent.getFormulaMagistral());
            obj.setVitalDisponible(ent.getVitalDisponible());
            obj.setDescTecnologia(ent.getDescTecnologia());
        }
        return obj;
    }

    private static AuAnexo3Obj castEntidadNegocio(AuAnexo3 ent) {
        AuAnexo3Obj obj = new AuAnexo3Obj();
        if (null != ent) {
            obj.setId(ent.getIdAnexo3());
            //obj.setContratoAfil(ent.getContratoAfil());
            obj.setCodHabilitacionSede(ent.getCodHabilitacionSede());
            obj.setAutorizacion(ent.getAutorizacion());
            obj.setNumeroDeSolicitud(ent.getNumeroDeSolicitud());
            obj.setFechaYHora(ent.getFechaYHora());
            obj.setNomDepartamento(ent.getNomDepartamento());
            obj.setNomMunicipio(ent.getNomMunicipio());
            obj.setCodEps(ent.getCodEps());
            obj.setPrimerApellido(ent.getPrimerApellido());
            obj.setSegundoApellido(ent.getSegundoApellido());
            obj.setPrimerNombre(ent.getPrimerNombre());
            obj.setSegundoNombre(ent.getSegundoNombre());
            obj.setCodTipoDocumento(ent.getCodTipoDocumento());
            obj.setDocumentoAfiliado(ent.getDocumentoAfiliado());
            obj.setFechaNacimientoAfiliado(ent.getFechaNacimientoAfiliado());
            obj.setCodGenero(ent.getCodGenero());
            obj.setCodMunicipioAfiliado(ent.getCodMunicipioAfiliado());
            obj.setDireccionAfiliado(ent.getDireccionAfiliado());
            obj.setTelefonoResidenciaAfiliado(ent.getTelefonoResidenciaAfiliado());
            obj.setTelefonoContacto(ent.getTelefonoContacto());
            obj.setCorreoAfiliado(ent.getCorreoAfiliado());
            obj.setPlanAnexo3(ent.getPlanAnexo3());
            obj.setMotivoConsulta(ent.getMotivoConsulta());
            obj.setTipoDeServiciosSolicitados(ent.getTipoDeServiciosSolicitados());
            obj.setPrioridadDeLaAutorizacion(ent.getPrioridadDeLaAutorizacion());
            obj.setUbicacionDePaciente(ent.getUbicacionDePaciente());
            obj.setGuia(ent.getGuia());
            obj.setCodServicio(ent.getCodServicio());
            obj.setJustificacionClinica(ent.getJustificacionClinica());
            obj.setCantidad(ent.getCantidad());
            obj.setDescServicio(ent.getDescServicio());
            obj.setCodDiagnostico(ent.getCodDiagnostico());
            obj.setDescDiagnostico(ent.getDescDiagnostico());
            obj.setCodDiagnosticoRelacionado1(ent.getCodDiagnosticoRelacionado1());
            obj.setDescDiagnosticoRelacionado1(ent.getDescDiagnosticoRelacionado1());
            obj.setCodDiagnosticoRelacionado2(ent.getCodDiagnosticoRelacionado2());
            obj.setDescDiagnosticoRelacionado2(ent.getDescDiagnosticoRelacionado2());
            obj.setNombreSolicitante(ent.getNombreSolicitante());
            obj.setCargoSolicitante(ent.getCargoSolicitante());
            obj.setTelefonoSolicitante(ent.getTelefonoSolicitante());
            obj.setCelularSolicitante(ent.getCelularSolicitante());
            obj.setEstadoSolicitud(ent.getEstadoSolicitud());
            obj.setCama(ent.getCama());
            obj.setNombreUsuarioIngresaAlSistema(ent.getNombreUsuarioIngresaAlSistema());
//            if (ent.getIdAfiliado() != null) {
//                obj.setAfiliado(castEntidadNegocio(ent.getIdAfiliado()));
//            }

            obj.setIpsSede(castEntidadNegocio(ent.getIdIpsSede()));
            obj.setDiagnostico(castEntidadNegocio(ent.getIdDiagnostico()));
            obj.setDiagnostico1(castEntidadNegocio(ent.getIdDiagnostico1()));
            obj.setDiagnostico2(castEntidadNegocio(ent.getIdDiagnostico2()));
            obj.setMunicipio(castEntidadNegocio(ent.getIdMunicipio()));
            obj.setServicio(castEntidadNegocio(ent.getIdServicio()));
        }
        return obj;
    }

    public static MaMunicipio castEntidadNegocio(MaMunicipios ent) {
        MaMunicipio obj = new MaMunicipio();
        if (ent != null) {
            obj.setId(ent.getIdMunicipio());
            obj.setCodMunicipio(ent.getCodMunicipio());
            obj.setNomMunicipio(ent.getNomMunicipio());
            obj.setDescRegion(ent.getDescRegion());
            obj.setCodDepartamento(ent.getCodDepartamento());
        }
        return obj;
    }

    public static MaEspecialidad castEntidadNegocio(MaEspecialidades ent) {
        MaEspecialidad obj = new MaEspecialidad();
        if (null != ent) {
            obj.setId(ent.getIdEspecialidad());
            obj.setCodEspecialidad(ent.getCodEspecialidad());
            obj.setNomEspecialidad(ent.getNomEspecialidad());
            obj.setEstEspecialidad(ent.getEstEspecialidad());
            obj.setSomEspecialidad(ent.getSomEspecialidad());
            //obj.setAuAnexo4List(ent.getAuAnexo4List());
            //obj.setCrAccionesList(ent.getCrAccionesList());
        }

        return obj;
    }

    public static MaDiagnostico castEntidadNegocio(MaDiagnosticos ent) {
        MaDiagnostico obj = new MaDiagnostico();
        if (ent != null) {
            obj.setId(ent.getIdDiagnostico());
            obj.setCodDiagnostico(ent.getCodDiagnostico());
            obj.setNomDiagnostico(ent.getNomDiagnostico());
            obj.setCodCategoria(ent.getCodCategoria());
            obj.setAsterisco(ent.getAsterisco());
            obj.setDaga(ent.getDaga());
            obj.setEstado(ent.getEstado());
            obj.setCaInfantil(ent.getCaInfantil());
        }
        return obj;
    }

    public static CrContacto castEntidadNegocio(CrContactos ent) {
        CrContacto obj = new CrContacto();
        obj.setId(ent.getIdContacto());
        obj.setNumContacto(ent.getNumContacto());
        obj.setContratoAfil(ent.getContratoAfil());
        obj.setCodHabilitacionSede(ent.getCodHabilitacionSede());
        obj.setNumAutorizacion(ent.getNumAutorizacion());
        obj.setOtraIps(ent.getOtraIps());
        obj.setNomQuienReporta(ent.getNomQuienReporta());
        obj.setCodMunicipioReporte(ent.getCodMunicipioReporte());
        obj.setTelefono(ent.getTelefono());
        obj.setVinculo(ent.getVinculo());
        obj.setFecEvento(ent.getFecEvento());
        obj.setEstadoRemision(ent.getEstadoRemision());
        obj.setNomUsuario(ent.getNomUsuario());
        obj.setFecLlamada(ent.getFecLlamada());
        obj.setRemisionPertinente(ent.getRemisionPertinente());
        obj.setRemisionElectiva(ent.getRemisionElectiva());
        obj.setRemisionOportuna(ent.getRemisionOportuna());
        obj.setRemisionCompleta(ent.getRemisionCompleta());
        // Validación de null para evitar NullPointerException
//        if (ent.getIdAfiliado() != null) {
//            obj.setAfiliado(castEntidadNegocio(ent.getIdAfiliado()));
//        }
        obj.setIpsSede(castEntidadNegocio(ent.getIdIpsSede()));
        obj.setMunicipio(castEntidadNegocio(ent.getIdMunicipio()));
        obj.setCrAccionesList(castEntidadNegocio4(ent.getCrAccionesList()));
//        obj.setCrContactosAnexosList(castEntidadNegocio(ent.getCrContactosAnexosList()));
//        obj.setCrContactosFallidosList(castEntidadNegocio2(ent.getCrContactosFallidosList()));
//        obj.setAuAnexo4List(castEntidadNegocio3(ent.getAuAnexo4List()));

        return obj;
    }
    
    public static AfAfiliado castEntidadNegocio(AfAfiliados ent) {
        AfAfiliado obj = new AfAfiliado();
        if (null != ent) {
             obj.setId(ent.getIdAfiliado());
            obj.setContratoAfil(ent.getContratoAfil());
            obj.setCodTipoDocumento(ent.getCodTipoDocumento());
            obj.setDocumento(ent.getDocumento());
            obj.setPrimerNombre(ent.getPrimerNombre());
            obj.setSegundoNombre(ent.getSegundoNombre());
            obj.setPrimerApellido(ent.getPrimerApellido());
            obj.setSegundoApellido(ent.getSegundoApellido());
            obj.setCodGenero(ent.getCodGenero());
            obj.setFecNacimiento(ent.getFecNacimiento());
            obj.setNomBarrio(ent.getNomBarrio());
            obj.setDiscapacitado(ent.getDiscapacitado());
            obj.setEstadoCivil(ent.getEstadoCivil());
            obj.setProfesion(ent.getProfesion());
            obj.setCodZonaGeografica(ent.getCodZonaGeografica());
            obj.setNomZonaGeografica(ent.getNomZonaGeografica());
            obj.setCodMunicipio(ent.getCodMunicipio());
            obj.setCodGrupoPoblacional(ent.getCodGrupoPoblacional());
            obj.setCodGrupoEtnico(ent.getCodGrupoEtnico());
            obj.setFichaSisben(ent.getFichaSisben());
            obj.setNucleo(ent.getNucleo());
            obj.setPersona(ent.getPersona());
            obj.setConsecutivoBdua(ent.getConsecutivoBdua());
            obj.setFecSisben(ent.getFecSisben());
            obj.setPuntajeSisben(ent.getPuntajeSisben());
            obj.setNivelSisben(ent.getNivelSisben());
            obj.setFecAfiliacionSgss(ent.getFecAfiliacionSgss());
            obj.setSector(ent.getSector());
            obj.setSeccion(ent.getSeccion());
            obj.setManzana(ent.getManzana());
            obj.setCarnetizado(ent.getCarnetizado());
            obj.setFecCarnetizado(ent.getFecCarnetizado());
            obj.setContratoMunicipio(ent.getContratoMunicipio());
            obj.setNumAdicionContratoMunicipio(ent.getNumAdicionContratoMunicipio());
            obj.setDireccionAfiliado(ent.getDireccionAfiliado());
            obj.setTelefonoAfiliado(ent.getTelefonoAfiliado());
            obj.setDocumentoContacto(ent.getDocumentoContacto());
            obj.setNombreContacto(ent.getNombreContacto());
            obj.setTelefonoContacto(ent.getTelefonoContacto());
            obj.setRhAfiliado(ent.getRhAfiliado());
            obj.setGrupoSanguineoAfiliado(ent.getGrupoSanguineoAfiliado());
            obj.setCorreoElectronico(ent.getCorreoElectronico());
            obj.setNivelEducativo(ent.getNivelEducativo());
            obj.setUltimoAnoAprobado(ent.getUltimoAnoAprobado());
            obj.setCodTipoDocumentoCabezaFamilia(ent.getCodTipoDocumentoCabezaFamilia());
            obj.setDocumentoCabezaFamilia(ent.getDocumentoCabezaFamilia());
            obj.setIdMunicipioNacimiento(ent.getIdMunicipioNacimiento());
            obj.setVictimaLey1448(ent.getVictimaLey1448());
            
            // Ahora con JOIN FETCH, las entidades relacionadas estarán cargadas
            // Validación de null para entidades relacionadas
            if (ent.getIdGrupoEtnico() != null) {
                obj.setGrupoEtnico(castEntidadNegocio(ent.getIdGrupoEtnico()));
            }
            if (ent.getIdGrupoPoblacional() != null) {
                obj.setGrupoPoblacional(castEntidadNegocio(ent.getIdGrupoPoblacional()));
            }
            if (ent.getIdCodMunicipio() != null) {
                obj.setMunicipio(castEntidadNegocio(ent.getIdCodMunicipio()));
            }
            if (ent.getIdTipoDiscapacidad() != null) {
                obj.setTipoDiscapacidad(castEntidadNegocio(ent.getIdTipoDiscapacidad()));
            }
            // Validación de null para evitar NullPointerException
            if (ent.getIdTipoDocumento() != null) {
                obj.setTipoDocumento(AfiliadoServicio.castEntidadNegocio(ent.getIdTipoDocumento()));
        }
//        obj.setAfAfiliadoDatoAdicional(castEntidadNegocio(ent.getAfAfiliadosDatosAdicionalesList()));
//        obj.setAfAfiliadoPortabilidad(castEntidadNegocio2(ent.getAfAfiliadosPortabilidadList()));
//        obj.setAfAfiliadoPlan(castEntidadNegocio3(ent.getAfAfiliadosPlanList()));
//        obj.setAfAfiliadoContributivo(castEntidadNegocio4(ent.getAfAfiliadosContributivoList()));
//        obj.setAfAfiliadoAltoCosto(castEntidadNegocio5(ent.getAfAfiliadosAltoCostoList()));
        }

        return obj;
    }

    public static CoIpsSede castEntidadNegocio(CoIpsSedes ent) {
        CoIpsSede obj = new CoIpsSede();
        if (null != ent) {
            obj.setId(ent.getIdIpsSede());
            obj.setCodHabilitacionSede(ent.getCodHabilitacionSede());
            obj.setCodHabilitacionIps(ent.getCodHabilitacionIps());
            obj.setNomSede(ent.getNomSede());
            obj.setTipoPrestador(ent.getTipoPrestador());
            obj.setLocalidad(ent.getLocalidad());
            obj.setMunicipio(castEntidadNegocio(ent.getIdMunicipio()));
            obj.setCodMunicipioSede(ent.getCodMunicipioSede());
            obj.setBarrioSede(ent.getBarrioSede());
            obj.setDireccionSede(ent.getDireccionSede());
            obj.setTelefonoSede(ent.getTelefonoSede());
            obj.setFaxSede(ent.getFaxSede());
            obj.setEmailSede(ent.getEmailSede());
            obj.setNumSede(ent.getNumSede());
            obj.setActividadEconomica(ent.getActividadEconomica());
            obj.setDirector(ent.getDirector());
            obj.setFecIncripcion(ent.getFecIncripcion());
            obj.setFecVencimiento(ent.getFecVencimiento());
            obj.setNumActo(ent.getNumActo());
            obj.setFechaActo(ent.getFechaActo());
            obj.setFecRenovacion(ent.getFecRenovacion());
            obj.setInterrupcionVoluntariaEmbarazo(ent.getInterrupcionVoluntariaEmbarazo());
            obj.setSedePrincipal(ent.getSedePrincipal());
            obj.setCodZonaGeografica(ent.getCodZonaGeografica());
            obj.setAutorizaSinContrato(ent.getAutorizaSinContrato());
            obj.setEstadoSedeIps(ent.getEstadoSedeIps());
            obj.setEmailAlterno1(ent.getEmailAlterno1());
            obj.setEmailAlterno2(ent.getEmailAlterno2());
            obj.setPrefijoFacturacionDian(ent.getPrefijoFacturacionDian());
            obj.setObsIpsSede(ent.getObsIpsSede());
            obj.setIdIps(castEntidadNegocio(ent.getIdIps()));
        }
        return obj;
    }

    public static CoIpsObj castEntidadNegocio(CoIps ent) {
        CoIpsObj obj = new CoIpsObj();
        if (null != ent) {
            obj.setId(ent.getIdIps());
            obj.setCodHabilitacionIps(ent.getCodHabilitacionIps());
            obj.setRazonSocial(ent.getRazonSocial());
//        obj.setActividadEconomica(castEntidadNegocio(ent.getIdActividadEconomica()));
            obj.setDireccion(ent.getDireccion());
            obj.setTelefono(ent.getTelefono());
            obj.setFax(ent.getFax());
            obj.setContacto(ent.getContacto());
            obj.setEmail(ent.getEmail());
            obj.setNit(ent.getNit());
            obj.setTipoIdentificacion(ent.getTipoIdentificacion());
            obj.setDigitoChequeo(ent.getDigitoChequeo());
            obj.setEstadoIps(ent.getEstadoIps());
            obj.setSectorEmpresa(ent.getSectorEmpresa());
            obj.setRelacionIps(ent.getRelacionIps());
            obj.setRepresentanteLegal(ent.getRepresentanteLegal());
            obj.setDocumentoRepresentanteLegal(ent.getDocumentoRepresentanteLegal());
            obj.setTipoDocumentoRepresentanteLegal(ent.getTipoDocumentoRepresentanteLegal());
            obj.setClasePrestador(ent.getClasePrestador());
            obj.setAuditoriaConcurrente(ent.getAuditoriaConcurrente());
            obj.setNivelComplejidad(ent.getNivelComplejidad());
            obj.setCaracterTerritorial(ent.getCaracterTerritorial());
            obj.setCodMunicipioIps(ent.getCodMunicipioIps());
            obj.setPrefijoIps(ent.getPrefijoIps());
            obj.setTipoPersona(ent.getTipoPersona());
            obj.setFormaVinculacion(ent.getFormaVinculacion());
            obj.setPrimerNombreRepresentanteLegal(ent.getPrimerNombreRepresentanteLegal());
            obj.setSegundoNombreRepresentanteLegal(ent.getSegundoNombreRepresentanteLegal());
            obj.setPrimerApellidoRepresentanteLegal(ent.getPrimerApellidoRepresentanteLegal());
            obj.setSegundoApellidoRepresentanteLegal(ent.getSegundoApellidoRepresentanteLegal());
            obj.setNombreCompletoRepresentanteLegal(ent.getPrimerNombreRepresentanteLegal() + " " + ent.getSegundoNombreRepresentanteLegal() + " " + ent.getPrimerApellidoRepresentanteLegal() + " " + ent.getSegundoApellidoRepresentanteLegal());
            obj.setSitioWeb(ent.getSitioWeb());
            obj.setCargoRepresentanteLegal(ent.getCargoRepresentanteLegal());
            obj.setIpsCertificadaMinistroGiroDirecto(ent.getIpsCertificadaMinistroGiroDirecto());
//        obj.setCoIpsSedesList(castEntidadNegocio5(ent.getCoIpsSedesList()));
        }
        return obj;
    }

    public static List<CrContactoAnexo> castEntidadNegocio(List<CrContactosAnexos> entList) {
        List<CrContactoAnexo> objList = new ArrayList<>();
        for (CrContactosAnexos ent : entList) {
            CrContactoAnexo obj = new CrContactoAnexo();
            obj.setId(ent.getIdContactoAnexo());
            obj.setNumContacto(ent.getNumContacto());
            obj.setNomUsuario(ent.getNomUsuario());
            obj.setTipoAnexo(ent.getTipoAnexo());
            obj.setRutAnexo(ent.getRutAnexo());
            obj.setNomAnexo(ent.getNomAnexo());
            obj.setFecAnexo(ent.getFecAnexo());
            obj.setObsAnexo(ent.getObsAnexo());
            obj.setMaTipoAnexo(ContratoIpsServicio.castEntidadNegocio(ent.getIdTipoAnexo()));
            obj.setUsuarioSistema(ContratoIpsServicio.castEntidadNegocio(ent.getIdUsuarioSistema()));
            objList.add(obj);
        }
        return objList;
    }

    public static List<AuAnexo4Obj> castEntidadNegocio3(List<AuAnexo4> entList) {
        List<AuAnexo4Obj> objList = new ArrayList<>();
        for (AuAnexo4 ent : entList) {
            AuAnexo4Obj obj = new AuAnexo4Obj();
            objList.add(obj);
        }
        return objList;
    }

    public static List<CrAccion> castEntidadNegocio4(List<CrAcciones> entList) {
        List<CrAccion> objList = new ArrayList<>();
        for (CrAcciones ent : entList) {
            CrAccion obj = new CrAccion();
            obj.setId(ent.getIdAccion());
            obj.setNumContacto(ent.getNumContacto());
            obj.setFecAccion(ent.getFecAccion());
            obj.setCodMunicipioReporte(ent.getCodMunicipioReporte());
            obj.setCodHabilitacionSede(ent.getCodHabilitacionSede());
            obj.setOtraIps(ent.getOtraIps());
            obj.setMedico(ent.getMedico());
            obj.setRespuesta(ent.getRespuesta());
            obj.setRemitido(ent.getRemitido());
            obj.setNomUsuarioAccion(ent.getNomUsuarioAccion());
            obj.setMotivoCierre(ent.getMotivoCierre());
            obj.setFecLlegadaIps(ent.getFecLlegadaIps());
            obj.setCodEspecialidad(ent.getCodEspecialidad());
            obj.setObsAccion(ent.getObsAccion());
            obj.setTelefonoQuienAceptaRemision(ent.getTelefonoQuienAceptaRemision());
            obj.setCelularQuienAceptaRemision(ent.getCelularQuienAceptaRemision());
            obj.setCargoQuienAceptaRemision(ent.getCargoQuienAceptaRemision());
            obj.setEstadoRemision(ent.getEstadoRemision());
            obj.setNomQuienRecibePaciente(ent.getNomQuienRecibePaciente());
            obj.setTelefonoQuienRecibePaciente(ent.getTelefonoQuienRecibePaciente());
            obj.setCelularQuienRecibePaciente(ent.getCelularQuienRecibePaciente());
            obj.setCargoQuienRecibePaciente(ent.getCargoQuienRecibePaciente());
            obj.setFecIngreso(ent.getFecIngreso());
            obj.setMotivoCancelacion(ent.getMotivoCancelacion());
            obj.setIpsSede(castEntidadNegocio(ent.getIdIpsSede()));
//            obj.setContacto(castEntidadNegocio(ent.getIdContacto()));
            obj.setEspecialidad(castEntidadNegocio(ent.getIdEspecialidad()));
            obj.setMunicipio(castEntidadNegocio(ent.getIdMunicipio()));
            try {
                obj.setAceptaRemisionString(
                        (null != ent.getCargoQuienAceptaRemision() ? ent.getCargoQuienAceptaRemision().trim() + "-" : "")
                        + (null != ent.getCelularQuienAceptaRemision() ? ent.getCelularQuienAceptaRemision().trim() + "-" : "")
                        + (null != ent.getTelefonoQuienAceptaRemision() ? ent.getTelefonoQuienAceptaRemision().trim() + "-" : "")
                );
            } catch (Exception e) {
                obj.setAceptaRemisionString("");
            }
            try {
                obj.setRecibePacienteString(
                        (null != ent.getCargoQuienRecibePaciente() ? ent.getCargoQuienAceptaRemision().trim() + "-" : "")
                        + (null != ent.getNomQuienRecibePaciente() ? ent.getNomQuienRecibePaciente().trim() + "-" : "")
                        + (null != ent.getCelularQuienRecibePaciente() ? ent.getCelularQuienRecibePaciente().trim() + "-" : "")
                        + (null != ent.getTelefonoQuienRecibePaciente() ? ent.getTelefonoQuienRecibePaciente().trim() + "-" : "")
                );
            } catch (Exception e) {
                obj.setRecibePacienteString("");
            }

            objList.add(obj);
        }
        return objList;
    }

    @Override
    public AuAnexo4Obj consultar(int id) throws java.lang.Exception {
        AuAnexo4Obj objRes = null;
        try {
            objRes = castEntidadNegocio((AuAnexo4) getEntityManager().find(AuAnexo4.class, id), false);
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
    public int insertar(AuAnexo4Obj obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void actualizar(AuAnexo4Obj obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public AuAnexo4Obj eliminar(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<AuAnexo4Obj> consultarTodos(int empresaId) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean filtoXconciliacion(ParamConsulta paramConsulta) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void extracion(ParamConsulta paramConsulta) throws java.lang.Exception {
        MiThread miThread = new MiThread(paramConsulta);
    }

    private HistDescargasRemoto getHistDescargasRemoto() throws Exception {
        return (HistDescargasRemoto) RemotoEJB.getEJBRemoto("HistDescargasServicio", HistDescargasRemoto.class.getName());
    }

    private ConfiguracionRemoto getGnConfiguracionObjRemoto() throws Exception {
        return (ConfiguracionRemoto) RemotoEJB.getEJBRemoto("ConfiguracionServicio", ConfiguracionRemoto.class.getName());
    }

    public void extracionRun(ParamConsulta paramConsulta) throws java.lang.Exception {
        int segmento = 2000;
        HistDescarga histDescarga = (HistDescarga) paramConsulta.getParametroConsulta4();
        int cantidad = histDescarga.getResgistrosTotal();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String nombre = "Autorizaciones" + sdf.format(new Date()) + "_.xls";
        GnConfiguracion configuracionObj = getGnConfiguracionObjRemoto().consultar(GnConfiguracion.RUTA_HISTORICO);
        String ruta = configuracionObj.getValor();
        boolean finalizo = true;
        try {
            paramConsulta.setCantidadRegistros(cantidad);
            int ciclos = cantidad / segmento;
            Workbook wb = new HSSFWorkbook();
            Cell dataTipoDocumento;
            Cell dataDocumento;
            Cell dataNombre;
            Cell dataApellido;
            Cell dataAutorizacion;
            Cell dataFechaSolicitud;
            Cell dataFechaAutorizacion;
            Cell dataIpsSolicitante;
            Cell dataIpsAsignada;
            Cell dataTipoRegimen;
            Cell dataCodigoServicio;
            Cell dataNombreServicio;
            Cell dataCantidad;
            Cell dataNombreEspecialidad;
            Cell dataMotivoConsulta;
            Cell dataCodigoDiagnóstico;
            Cell dataEstadoAutorización;
            Cell dataOrdenPaga;
            Cell dataNombreAutorizador;
            Cell dataNotasAuditoria;
            Cell dataObservaciones;
            for (int i = 0; i <= ciclos; i++) {
                paramConsulta.setPrimerRegistro(segmento * i);
                paramConsulta.setRegistrosPagina(segmento);
                List<AuAnexo4Obj> anexo4Objs = consultarLista(paramConsulta);
                int page = i + 1;
                int row = 1;
                Sheet informeSheet = wb.createSheet("Pagina " + page);
                Row headerRow = informeSheet.createRow(0);
                dataTipoDocumento = headerRow.createCell(0);
                dataTipoDocumento.setCellValue("Tipo de documento");
                dataDocumento = headerRow.createCell(1);
                dataDocumento.setCellValue("Documento del afiliado");
                dataNombre = headerRow.createCell(2);
                dataNombre.setCellValue("Nombres de afiliado");
                dataApellido = headerRow.createCell(3);
                dataApellido.setCellValue("Apellidos de afiliado");
                dataAutorizacion = headerRow.createCell(4);
                dataAutorizacion.setCellValue("Autorización");
                dataFechaSolicitud = headerRow.createCell(5);
                dataFechaSolicitud.setCellValue("Fecha de solicitud");
                dataFechaAutorizacion = headerRow.createCell(6);
                dataFechaAutorizacion.setCellValue("Fecha de autorización");
                dataIpsSolicitante = headerRow.createCell(7);
                dataIpsSolicitante.setCellValue("IPS solicitante");
                dataIpsAsignada = headerRow.createCell(8);
                dataIpsAsignada.setCellValue("IPS asignada");
                dataTipoRegimen = headerRow.createCell(9);
                dataTipoRegimen.setCellValue("Tipo de régimen");
                dataCodigoServicio = headerRow.createCell(10);
                dataCodigoServicio.setCellValue("Código del servicio");
                dataNombreServicio = headerRow.createCell(11);
                dataNombreServicio.setCellValue("Nombre del servicio");
                dataCantidad = headerRow.createCell(12);
                dataCantidad.setCellValue("Cantidad");
                dataNombreEspecialidad = headerRow.createCell(13);
                dataNombreEspecialidad.setCellValue("Nombre especialidad");
                dataMotivoConsulta = headerRow.createCell(14);
                dataMotivoConsulta.setCellValue("Motivo consulta");
                dataCodigoDiagnóstico = headerRow.createCell(15);
                dataCodigoDiagnóstico.setCellValue("Código diagnóstico");
                dataEstadoAutorización = headerRow.createCell(16);
                dataEstadoAutorización.setCellValue("Estado autorización");
                dataOrdenPaga = headerRow.createCell(17);
                dataOrdenPaga.setCellValue("Orden paga");
                dataNombreAutorizador = headerRow.createCell(18);
                dataNombreAutorizador.setCellValue("Nombre autorizador");
                dataNotasAuditoria = headerRow.createCell(19);
                dataNotasAuditoria.setCellValue("Notas auditoria");
                dataObservaciones = headerRow.createCell(20);
                dataObservaciones.setCellValue("Observaciones");
                for (AuAnexo4Obj anexo4Obj : anexo4Objs) {
                    Row dataRow = informeSheet.createRow(row);
                    dataTipoDocumento = dataRow.createCell(0);
                    dataTipoDocumento.setCellValue(anexo4Obj.getAnexo3().getAfiliado().getTipoDocumento().getNomTipoDocumento());
                    dataDocumento = dataRow.createCell(1);
                    dataDocumento.setCellValue(anexo4Obj.getAnexo3().getAfiliado().getDocumento());
                    dataNombre = dataRow.createCell(2);
                    dataNombre.setCellValue(anexo4Obj.getAnexo3().getAfiliado().getPrimerNombre() + " " + anexo4Obj.getAnexo3().getAfiliado().getSegundoNombre());
                    dataApellido = dataRow.createCell(3);
                    dataApellido.setCellValue(anexo4Obj.getAnexo3().getAfiliado().getPrimerApellido() + " " + anexo4Obj.getAnexo3().getAfiliado().getSegundoApellido());
                    dataAutorizacion = dataRow.createCell(4);
                    dataAutorizacion.setCellValue(anexo4Obj.getAutorizacion());
                    dataFechaSolicitud = dataRow.createCell(5);
                    dataFechaSolicitud.setCellValue(anexo4Obj.getFechaYHoraSolicitud());
                    dataFechaAutorizacion = dataRow.createCell(6);
                    dataFechaAutorizacion.setCellValue(anexo4Obj.getFechaAutorizacion());
                    dataIpsSolicitante = dataRow.createCell(7);
                    dataIpsSolicitante.setCellValue(anexo4Obj.getAnexo3().getIpsSede().getNomSede());
                    dataIpsAsignada = dataRow.createCell(8);
                    dataIpsAsignada.setCellValue(anexo4Obj.getIpsSede().getNomSede());
                    dataTipoRegimen = dataRow.createCell(9);
                    dataTipoRegimen.setCellValue(anexo4Obj.getAnexo3().getPlanAnexo3());
                    dataCodigoServicio = dataRow.createCell(10);
                    dataCodigoServicio.setCellValue(anexo4Obj.getCodServicio());
                    dataNombreServicio = dataRow.createCell(11);
                    dataNombreServicio.setCellValue(anexo4Obj.getDescrDiagnostico());
                    dataCantidad = dataRow.createCell(12);
                    dataCantidad.setCellValue(anexo4Obj.getCantidadAut());
                    dataNombreEspecialidad = dataRow.createCell(13);
                    dataNombreEspecialidad.setCellValue(anexo4Obj.getEspecialidad().getNomEspecialidad());
                    dataMotivoConsulta = dataRow.createCell(14);
                    dataMotivoConsulta.setCellValue(anexo4Obj.getAnexo3().getMotivoConsulta());
                    dataCodigoDiagnóstico = dataRow.createCell(15);
                    dataCodigoDiagnóstico.setCellValue(anexo4Obj.getCodDiagnostico());
                    dataEstadoAutorización = dataRow.createCell(16);
                    dataEstadoAutorización.setCellValue(anexo4Obj.getAnexo3().getEstadoSolicitud());
                    dataOrdenPaga = dataRow.createCell(17);
                    dataOrdenPaga.setCellValue(anexo4Obj.getOrdenPaga());
                    dataNombreAutorizador = dataRow.createCell(18);
                    dataNombreAutorizador.setCellValue(anexo4Obj.getNombreSolicitante());
                    dataNotasAuditoria = dataRow.createCell(19);
                    dataNotasAuditoria.setCellValue(anexo4Obj.getNotaAuditor());
                    dataObservaciones = dataRow.createCell(20);
                    dataObservaciones.setCellValue(anexo4Obj.getObservaciones());
                    row++;
                }
                if (getHistDescargasRemoto().consultar(histDescarga.getId()).getEstado() == 3) {
                    finalizo = false;
                    break;
                }
                histDescarga.setRegistrosProceso(page * segmento);
                getHistDescargasRemoto().actualizar(histDescarga);
            }
            if (finalizo) {
                FileOutputStream fileOut = new FileOutputStream(ruta + nombre);
                wb.write(fileOut);
                fileOut.close();
            }
        } catch (Exception e) {
            finalizo = false;
            histDescarga.setMensaje(e.getMessage());
            histDescarga.setEstado(2);
            getHistDescargasRemoto().actualizar(histDescarga);
        } finally {
            if (finalizo) {
                histDescarga.setEstado(0);
                histDescarga.setRuta(ruta);
                histDescarga.setNombre(nombre);
                histDescarga.setRegistrosProceso(cantidad);
                StringBuilder filtros = new StringBuilder("");
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    filtros.append(e.getKey() + ":" + e.getValue() + "|");
                }
                histDescarga.setFiltros(filtros.toString());
                getHistDescargasRemoto().actualizar(histDescarga);
            }
        }
    }

    public class MiThread extends Thread {

        private ParamConsulta paramConsulta;
        private Thread hilo;

        public MiThread(ParamConsulta paramConsulta) {
            this.paramConsulta = paramConsulta;
            hilo = new Thread(this);
            hilo.setName("hiloPing-" + paramConsulta.getUsuarioId()); // Puedes hacer un 'Profile' por ejemplo con NetBeans y ver como se comporto tu hilo.
            hilo.start();
        }

        public void run() {
            try {
                extracionRun(this.paramConsulta);
            } catch (java.lang.Exception ex) {
                Logger.getLogger(AutorizacionServicio.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    // Métodos de casting para entidades relacionadas
    public static MaGrupoEtnico castEntidadNegocio(MaGruposEtnicos ent) {
        if (ent == null) {
            return null;
        }
        MaGrupoEtnico obj = new MaGrupoEtnico();
        obj.setId(ent.getIdGrupoEtnico());
        obj.setCodGrupoEtnico(ent.getCodGrupoEtnico());
        obj.setNomGrupoEtnico(ent.getNomGrupoEtnico());
        return obj;
    }
    
    public static MaGrupoPoblacional castEntidadNegocio(MaGruposPoblacionales ent) {
        if (ent == null) {
            return null;
        }
        MaGrupoPoblacional obj = new MaGrupoPoblacional();
        obj.setId(ent.getIdGrupoPoblacional());
        obj.setCodGrupoPoblacional(ent.getCodGrupoPoblacional());
        obj.setNomGrupoPoblacional(ent.getNomGrupoPoblacional());
        return obj;
    }
    
    public static MaTipoDiscapacidad castEntidadNegocio(MaTiposDiscapacidades ent) {
        if (ent == null) {
            return null;
        }
        MaTipoDiscapacidad obj = new MaTipoDiscapacidad();
        obj.setId(ent.getIdTipoDiscapacidad());
        obj.setCodTipoDiscapacidad(ent.getCodTipoDiscapacidad());
        obj.setNomTipoDiscapacidad(ent.getNomTipoDiscapacidad());
        return obj;
    }
}
