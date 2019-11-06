/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.centroregulador;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliado;
import com.saviasaludeps.intrasavia.dominio.historico.CoIpsObj;
import com.saviasaludeps.intrasavia.dominio.historico.CoIpsSede;
import com.saviasaludeps.intrasavia.dominio.historico.CrAccion;
import com.saviasaludeps.intrasavia.dominio.historico.CrContacto;
import com.saviasaludeps.intrasavia.dominio.historico.CrContactoAnexo;
import com.saviasaludeps.intrasavia.dominio.historico.CrContactoFallido;
import com.saviasaludeps.intrasavia.dominio.historico.CrContactoDatoClinico;
import com.saviasaludeps.intrasavia.dominio.historico.MaDiagnostico;
import com.saviasaludeps.intrasavia.dominio.historico.MaEspecialidad;
import com.saviasaludeps.intrasavia.dominio.historico.MaMunicipio;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliados;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoIps;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoIpsSedes;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CrAcciones;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CrContactos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CrContactosAnexos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CrContactosDatosClinicos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CrContactosFallidos;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaDiagnosticos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaEspecialidades;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaMunicipios;
import com.saviasaludeps.intrasavia.historico.ejb.servicios.contratos.ContratoIpsServicio;
import com.saviasaludeps.intrasavia.negocio.historico.CentroReguladorRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author Fabian Coronel
 */
@Stateless
@Remote(CentroReguladorRemoto.class)
@Local(CentroReguladorLocal.class)
public class CentroReguladorServicio extends GenericoServicio implements CentroReguladorLocal, CentroReguladorRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(c) FROM CrContactosDatosClinicos c "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "contacto.numContacto":
                            strQuery += "AND c.idContacto.numContacto LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "especialidad.nomEspecialidad":
                            strQuery += "AND c.idEspecialidad.nomEspecialidad LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "tipoRemision":
                            strQuery += "AND c.tipoRemision LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.afiliado.codTipoDocumento":
                            strQuery += "AND c.idContacto.idAfiliado.codTipoDocumento = '" + (String) e.getValue() + "' ";
                            break;
                        case "contacto.afiliado.documento":
                            strQuery += "AND c.idContacto.idAfiliado.documento LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.afiliado.primerNombre":
                            strQuery += "AND concat(c.idContacto.idAfiliado.primerNombre, ' ',c.idContacto.idAfiliado.segundoNombre) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.afiliado.primerApellido":
                            strQuery += "AND concat(c.idContacto.idAfiliado.primerApellido, ' ',c.idContacto.idAfiliado.segundoApellido) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.ipsSede.nomSede":
                            strQuery += "AND c.idContacto.idIpsSede.nomSede LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.municipio.nomMunicipio":
                            strQuery += "AND c.idContacto.idMunicipio.nomMunicipio LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.vinculo":
                            strQuery += "AND c.idContacto.vinculo LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.estadoRemision":
                            strQuery += "AND c.idContacto.estadoRemision LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.numAutorizacion":
                            strQuery += "AND c.idContacto.numAutorizacion LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.nomUsuario":
                            strQuery += "AND c.idContacto.nomUsuario LIKE '" + (String) e.getValue() + "%' ";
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
    public List<CrContactoDatoClinico> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<CrContactoDatoClinico> listResult = new ArrayList();
        try {
            String strQuery = "FROM CrContactosDatosClinicos c "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "contacto.numContacto":
                            strQuery += "AND c.idContacto.numContacto LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "especialidad.nomEspecialidad":
                            strQuery += "AND c.idEspecialidad.nomEspecialidad LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "tipoRemision":
                            strQuery += "AND c.tipoRemision LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.afiliado.codTipoDocumento":
                            strQuery += "AND c.idContacto.idAfiliado.codTipoDocumento = '" + (String) e.getValue() + "' ";
                            break;
                        case "contacto.afiliado.documento":
                            strQuery += "AND c.idContacto.idAfiliado.documento LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.afiliado.primerNombre":
                            strQuery += "AND concat(c.idContacto.idAfiliado.primerNombre, ' ',c.idContacto.idAfiliado.segundoNombre) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.afiliado.primerApellido":
                            strQuery += "AND concat(c.idContacto.idAfiliado.primerApellido, ' ',c.idContacto.idAfiliado.segundoApellido) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.ipsSede.nomSede":
                            strQuery += "AND c.idContacto.idIpsSede.nomSede LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.municipio.nomMunicipio":
                            strQuery += "AND c.idContacto.idMunicipio.nomMunicipio LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.vinculo":
                            strQuery += "AND c.idContacto.vinculo LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.estadoRemision":
                            strQuery += "AND c.idContacto.estadoRemision LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.numAutorizacion":
                            strQuery += "AND c.idContacto.numAutorizacion LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "contacto.nomUsuario":
                            strQuery += "AND c.idContacto.nomUsuario LIKE '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            if (paramConsulta.getOrden() != null) {
                String replaceString = paramConsulta.getOrden().replace("contacto", "idContacto");
                replaceString = replaceString.replace(".afiliado", ".idAfiliado");
                replaceString = replaceString.replace(".ipsSede", ".idIpsSede");
                replaceString = replaceString.replace(".municipio", ".idMunicipio");
                replaceString = replaceString.replace("especialidad", "idEspecialidad");
                strQuery += "ORDER BY  c." + replaceString + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            }
            List<CrContactosDatosClinicos> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (CrContactosDatosClinicos crDatosClinicos : list) {
                listResult.add(castEntidadNegocio(crDatosClinicos));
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

    public static CrContactoDatoClinico castEntidadNegocio(CrContactosDatosClinicos ent) {
        CrContactoDatoClinico obj = new CrContactoDatoClinico();
        obj.setId(ent.getIdContactoDatoClinico());
        obj.setNumContacto(ent.getNumContacto());
        obj.setDocumentoMedico(ent.getDocumentoMedico());
        obj.setRegistroMedico(ent.getRegistroMedico());
        obj.setNombreMedico(ent.getNombreMedico());
        obj.setApellidoMedico(ent.getApellidoMedico());
        obj.setCodDiagnostico(ent.getCodDiagnostico());
        obj.setCodDiagnosticoRelacionado1(ent.getCodDiagnosticoRelacionado1());
        obj.setCodDiagnosticoRelacionado2(ent.getCodDiagnosticoRelacionado2());
        obj.setCodEspecialidad(ent.getCodEspecialidad());
        obj.setTipoRemision(ent.getTipoRemision());
        obj.setObsDatosClinicos(ent.getObsDatosClinicos());
        obj.setFrecuenciaCardiaca(ent.getFrecuenciaCardiaca());
        obj.setFrecuenciaRespiratoria(ent.getFrecuenciaRespiratoria());
        obj.setTemperatura(ent.getTemperatura());
        obj.setPresionArterial(ent.getPresionArterial());
        obj.setSistemaNeurologico(ent.getSistemaNeurologico());
        obj.setSistemaOrgSentidos(ent.getSistemaOrgSentidos());
        obj.setSistemaCardiovascular(ent.getSistemaCardiovascular());
        obj.setSistemaRespiratorio(ent.getSistemaRespiratorio());
        obj.setSistemaDigestivo(ent.getSistemaDigestivo());
        obj.setSistemaGenitoUrinario(ent.getSistemaGenitoUrinario());
        obj.setSistemaOsteomuscular(ent.getSistemaOsteomuscular());
        obj.setAyudaDiagnostica(ent.getAyudaDiagnostica());
        obj.setTratamiento(ent.getTratamiento());
        obj.setConductaRemision(ent.getConductaRemision());
        obj.setPresionArterialDiastolica(ent.getPresionArterialDiastolica());
        obj.setTalla(ent.getTalla());
        obj.setPeso(ent.getPeso());
        obj.setMaterna(ent.getMaterna());
        obj.setNeonato(ent.getNeonato());
        obj.setContacto(castEntidadNegocio(ent.getIdContacto()));
        obj.setDiagnostico(castEntidadNegocio(ent.getIdDiagnostico()));
        obj.setDiagnostico1(castEntidadNegocio(ent.getIdDiagnostico1()));
        obj.setDiagnostico2(castEntidadNegocio(ent.getIdDiagnostico2()));
        obj.setEspecialidad(castEntidadNegocio(ent.getIdEspecialidad()));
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
            //obj.setCrContactosDatosClinicosList(ent.getCrContactosDatosClinicosList());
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
        obj.setAfiliado(castEntidadNegocio(ent.getIdAfiliado()));
        obj.setIpsSede(castEntidadNegocio(ent.getIdIpsSede()));
        obj.setMunicipio(castEntidadNegocio(ent.getIdMunicipio()));
        obj.setCrAccionesList(castEntidadNegocio4(ent.getCrAccionesList()));
        obj.setCrContactosAnexosList(castEntidadNegocio(ent.getCrContactosAnexosList()));
//        obj.setCrContactosFallidosList(castEntidadNegocio2(ent.getCrContactosFallidosList()));
//        obj.setCrContactosDatosClinicosList(castEntidadNegocio3(ent.getCrContactosDatosClinicosList()));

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
//        obj.setGrupoEtnico(castEntidadNegocio(ent.getIdGrupoEtnico()));
//        obj.setGrupoPoblacional(castEntidadNegocio(ent.getIdGrupoPoblacional()));
//        obj.setMunicipio(castEntidadNegocio(ent.getIdCodMunicipio()));
//        obj.setTipoDiscapacidad(castEntidadNegocio(ent.getIdTipoDiscapacidad()));
//        obj.setTipoDocumento(castEntidadNegocio(ent.getIdTipoDocumento()));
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

    public static MaMunicipio castEntidadNegocio(MaMunicipios ent) {
        MaMunicipio obj = new MaMunicipio();
        if (null != ent) {
            obj.setId(ent.getIdMunicipio());
            obj.setCodMunicipio(ent.getCodMunicipio());
            obj.setNomMunicipio(ent.getNomMunicipio());
            obj.setDescRegion(ent.getDescRegion());
            obj.setCodDepartamento(ent.getCodDepartamento());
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
            objList.add(obj);
        }
        return objList;
    }

    public static List<CrContactoFallido> castEntidadNegocio2(List<CrContactosFallidos> entList) {
        List<CrContactoFallido> objList = new ArrayList<>();
        for (CrContactosFallidos ent : entList) {
            CrContactoFallido obj = new CrContactoFallido();
            obj.setNumContactoFallido(ent.getNumContactoFallido());
            obj.setContratoAfil(ent.getContratoAfil());
            obj.setCodTipoDocumento(ent.getCodTipoDocumento());
            obj.setDocumentoAfiliado(ent.getDocumentoAfiliado());
            obj.setNombreAfiliado(ent.getNombreAfiliado());
            obj.setCodHabilitacionSede(ent.getCodHabilitacionSede());
            obj.setOtraIps(ent.getOtraIps());
            obj.setNombreReporta(ent.getNombreReporta());
            obj.setCodDaneCiudadReprota(ent.getCodDaneCiudadReprota());
            obj.setCodDaneDepartamentoReporta(ent.getCodDaneDepartamentoReporta());
            obj.setCodMunicipioReporta(ent.getCodMunicipioReporta());
            obj.setTelefono(ent.getTelefono());
            obj.setVinculo(ent.getVinculo());
            obj.setFechaLlamada(ent.getFechaLlamada());
            obj.setFechaEvento(ent.getFechaEvento());
            obj.setNombreUsuario(ent.getNombreUsuario());
            obj.setObsContactoFallido(ent.getObsContactoFallido());
//            obj.setAfiliado(ent.getAfiliado());
//            obj.setIpsSede(ent.getIpsSede());
//            obj.setMunicipio(ent.getMunicipio());
//            obj.setContacto(ent.getContacto());
            objList.add(obj);
        }
        return objList;
    }

    public static List<CrContactoDatoClinico> castEntidadNegocio3(List<CrContactosDatosClinicos> entList) {
        List<CrContactoDatoClinico> objList = new ArrayList<>();
        for (CrContactosDatosClinicos ent : entList) {
            CrContactoDatoClinico obj = new CrContactoDatoClinico();
            obj.setId(ent.getIdContactoDatoClinico());
            obj.setNumContacto(ent.getNumContacto());
            obj.setDocumentoMedico(ent.getDocumentoMedico());
            obj.setRegistroMedico(ent.getRegistroMedico());
            obj.setNombreMedico(ent.getNombreMedico());
            obj.setApellidoMedico(ent.getApellidoMedico());
            obj.setCodDiagnostico(ent.getCodDiagnostico());
            obj.setCodDiagnosticoRelacionado1(ent.getCodDiagnosticoRelacionado1());
            obj.setCodDiagnosticoRelacionado2(ent.getCodDiagnosticoRelacionado2());
            obj.setCodEspecialidad(ent.getCodEspecialidad());
            obj.setTipoRemision(ent.getTipoRemision());
            obj.setObsDatosClinicos(ent.getObsDatosClinicos());
            obj.setFrecuenciaCardiaca(ent.getFrecuenciaCardiaca());
            obj.setFrecuenciaRespiratoria(ent.getFrecuenciaRespiratoria());
            obj.setTemperatura(ent.getTemperatura());
            obj.setPresionArterial(ent.getPresionArterial());
            obj.setSistemaNeurologico(ent.getSistemaNeurologico());
            obj.setSistemaOrgSentidos(ent.getSistemaOrgSentidos());
            obj.setSistemaCardiovascular(ent.getSistemaCardiovascular());
            obj.setSistemaRespiratorio(ent.getSistemaRespiratorio());
            obj.setSistemaDigestivo(ent.getSistemaDigestivo());
            obj.setSistemaGenitoUrinario(ent.getSistemaGenitoUrinario());
            obj.setSistemaOsteomuscular(ent.getSistemaOsteomuscular());
            obj.setAyudaDiagnostica(ent.getAyudaDiagnostica());
            obj.setTratamiento(ent.getTratamiento());
            obj.setConductaRemision(ent.getConductaRemision());
            obj.setPresionArterialDiastolica(ent.getPresionArterialDiastolica());
            obj.setTalla(ent.getTalla());
            obj.setPeso(ent.getPeso());
            obj.setMaterna(ent.getMaterna());
            obj.setNeonato(ent.getNeonato());
            obj.setContacto(castEntidadNegocio(ent.getIdContacto()));
            obj.setDiagnostico(castEntidadNegocio(ent.getIdDiagnostico()));
            obj.setDiagnostico1(castEntidadNegocio(ent.getIdDiagnostico1()));
            obj.setDiagnostico2(castEntidadNegocio(ent.getIdDiagnostico2()));
            obj.setEspecialidad(castEntidadNegocio(ent.getIdEspecialidad()));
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
    public CrContactoDatoClinico consultar(int id) throws java.lang.Exception {
        CrContactoDatoClinico objRes = null;
        try {
            objRes = castEntidadNegocio((CrContactosDatosClinicos) getEntityManager().find(CrContactosDatosClinicos.class, id));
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
    public int insertar(CrContactoDatoClinico obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void actualizar(CrContactoDatoClinico obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public CrContactoDatoClinico eliminar(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<CrContactoDatoClinico> consultarTodos(int empresaId) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean filtoXconciliacion(ParamConsulta paramConsulta) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
