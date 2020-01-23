/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.afiliados;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliado;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliadoAltoCosto;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliadoAnexo;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliadoContributivo;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliadoDatoAdicional;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliadoNovedades;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliadoPlan;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliadoPortabilidad;
import com.saviasaludeps.intrasavia.dominio.historico.CoIpsSede;
import com.saviasaludeps.intrasavia.dominio.historico.MaDiagnostico;
import com.saviasaludeps.intrasavia.dominio.historico.MaGrupoEtnico;
import com.saviasaludeps.intrasavia.dominio.historico.MaGrupoPoblacional;
import com.saviasaludeps.intrasavia.dominio.historico.MaMunicipio;
import com.saviasaludeps.intrasavia.dominio.historico.MaTipoDiscapacidad;
import com.saviasaludeps.intrasavia.dominio.historico.MaTipoDocumento;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliados;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliadosAltoCosto;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliadosAnexos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliadosContributivo;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliadosDatosAdicionales;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliadosNovedades;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliadosPlan;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliadosPortabilidad;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoIpsSedes;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaDiagnosticos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaGruposEtnicos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaGruposPoblacionales;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaMunicipios;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposDiscapacidades;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposDocumentos;
import com.saviasaludeps.intrasavia.historico.ejb.servicios.contratos.ContratoIpsServicio;
import com.saviasaludeps.intrasavia.negocio.historico.AfiliadoRemoto;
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
@Remote(AfiliadoRemoto.class)
@Local(AfiliadoLocal.class)
public class AfiliadoServicio extends GenericoServicio implements AfiliadoLocal, AfiliadoRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(a) FROM AfAfiliados a "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "contratoAfil":
                            strQuery += "AND a.contratoAfil like '" + (String) e.getValue() + "%' ";
                            break;
                        case "primerNombre":
                            strQuery += "AND concat(a.primerNombre, ' ',a.segundoNombre) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoNombre":
                            strQuery += "AND a.segundoNombre like '" + (String) e.getValue() + "%' ";
                            break;
                        case "primerApellido":
                            strQuery += "AND concat(a.primerApellido, ' ',a.segundoApellido) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoApellido":
                            strQuery += "AND a.segundoApellido like '" + (String) e.getValue() + "%' ";
                            break;
                        case "codGenero":
                            strQuery += "AND a.codGenero like '" + (String) e.getValue() + "%' ";
                            break;
                        case "estadoCivil":
                            strQuery += "AND a.estadoCivil like '" + (String) e.getValue() + "%' ";
                            break;
                        case "municipio.nomMunicipio":
                            strQuery += "AND a.idCodMunicipio.nomMunicipio like '" + (String) e.getValue() + "%' ";
                            break;
                        case "nomZonaGeografica":
                            strQuery += "AND a.nomZonaGeografica like '" + (String) e.getValue() + "%' ";
                            break;
                        case "tipoDiscapacidad.nomTipoDiscapacidad":
                            strQuery += "AND a.tipoDiscapacidad.nomTipoDiscapacidad like '" + (String) e.getValue() + "%' ";
                            break;
                        case "profesion":
                            strQuery += "AND a.profesion like '" + (String) e.getValue() + "%' ";
                            break;
                        case "direccionAfiliado":
                            strQuery += "AND a.direccionAfiliado like '" + (String) e.getValue() + "%' ";
                            break;
                        case "telefonoAfiliado":
                            strQuery += "AND a.telefonoAfiliado like '" + (String) e.getValue() + "%' ";
                            break;
                        case "codTipoDocumento":
                            strQuery += "AND a.codTipoDocumento = '" + (String) e.getValue() + "' ";
                            break;
                        case "documento":
                            strQuery += "AND a.documento like '" + (String) e.getValue() + "%' ";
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
    public List<AfAfiliado> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<AfAfiliado> listResult = new ArrayList();
        try {
            String strQuery = "FROM AfAfiliados a "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "contratoAfil":
                            strQuery += "AND a.contratoAfil like '" + (String) e.getValue() + "%' ";
                            break;
                        case "primerNombre":
                            strQuery += "AND concat(a.primerNombre, ' ',a.segundoNombre) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoNombre":
                            strQuery += "AND a.segundoNombre like '" + (String) e.getValue() + "%' ";
                            break;
                        case "primerApellido":
                            strQuery += "AND concat(a.primerApellido, ' ',a.segundoApellido) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoApellido":
                            strQuery += "AND a.segundoApellido like '" + (String) e.getValue() + "%' ";
                            break;
                        case "codGenero":
                            strQuery += "AND a.codGenero like '" + (String) e.getValue() + "%' ";
                            break;
                        case "estadoCivil":
                            strQuery += "AND a.estadoCivil like '" + (String) e.getValue() + "%' ";
                            break;
                        case "municipio.nomMunicipio":
                            strQuery += "AND a.idCodMunicipio.nomMunicipio like '" + (String) e.getValue() + "%' ";
                            break;
                        case "nomZonaGeografica":
                            strQuery += "AND a.nomZonaGeografica like '" + (String) e.getValue() + "%' ";
                            break;
                        case "tipoDiscapacidad.nomTipoDiscapacidad":
                            strQuery += "AND a.tipoDiscapacidad.nomTipoDiscapacidad like '" + (String) e.getValue() + "%' ";
                            break;
                        case "profesion":
                            strQuery += "AND a.profesion like '" + (String) e.getValue() + "%' ";
                            break;
                        case "direccionAfiliado":
                            strQuery += "AND a.direccionAfiliado like '" + (String) e.getValue() + "%' ";
                            break;
                        case "telefonoAfiliado":
                            strQuery += "AND a.telefonoAfiliado like '" + (String) e.getValue() + "%' ";
                            break;
                        case "codTipoDocumento":
                            strQuery += "AND a.codTipoDocumento like '" + (String) e.getValue() + "%' ";
                            break;
                        case "documento":
                            strQuery += "AND a.documento like '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }

            if (paramConsulta.getOrden() != null) {
                String paramCons = paramConsulta.getOrden().replace("municipio", "idCodMunicipio");
                paramCons = paramConsulta.getOrden().replace("tipoDiscapacidad", "idTipoDiscapacidad");
                strQuery += "ORDER BY a." + paramCons + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            }
            List<AfAfiliados> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (AfAfiliados afiliados : list) {
                listResult.add(castEntidadNegocio(afiliados, true));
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
    public AfAfiliado consultar(int id) throws java.lang.Exception {
        AfAfiliado objRes = null;
        try {
            objRes = castEntidadNegocio((AfAfiliados) getEntityManager().find(AfAfiliados.class, id), false);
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
    public List<AfAfiliadoNovedades>  consultarHistorialNovedad(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<AfAfiliadoNovedades> listResult = new ArrayList();
        String strQuery = "FROM AfAfiliados a "
                + "WHERE 1 = 1 ";
        
         if (paramConsulta.getFiltros() != null) {
            for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
               switch ((String) e.getKey()) {
               case "idAfiliado":
                            strQuery += " AND a.idAfiliado = " + e.getValue() + " ";
                            break;
               }
            }
         }
        List<AfAfiliados> list = getEntityManager().createQuery(strQuery)
                .setFirstResult(paramConsulta.getPrimerRegistro())
                .setMaxResults(paramConsulta.getRegistrosPagina())
                .getResultList();
        for (AfAfiliados afiliado : list) {
            for ( AfAfiliadosNovedades afiliadoNovedadEntidad: afiliado.getAfAfiliadosNovedadesList()) {
              AfAfiliadoNovedades novedad = new AfAfiliadoNovedades();
              String nombreNovedad =  afiliadoNovedadEntidad.getIdMaNovedadesAfiliaciones().getNomNovedad();
              novedad.setNomNovedad(nombreNovedad);
              novedad.setEstNovedad(afiliadoNovedadEntidad.getEstNovedad());
              novedad.setFecNovedad(afiliadoNovedadEntidad.getFecNovedad());
              novedad.setFecAfiliacion(afiliadoNovedadEntidad.getFecAfiliacion());
              novedad.setAntiguoValor(afiliadoNovedadEntidad.getAntiguoValor());
              novedad.setNuevoValor(afiliadoNovedadEntidad.getNuevoValor());
              novedad.setObsNovedad(afiliadoNovedadEntidad.getObsNovedad());
              listResult.add(novedad);
            }
        }
        return listResult;
    }

    @Override
    public int insertar(AfAfiliado obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void actualizar(AfAfiliado obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public AfAfiliado eliminar(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<AfAfiliado> consultarTodos(int empresaId) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public static AfAfiliado castEntidadNegocio(AfAfiliados ent, boolean list) {
        AfAfiliado obj = new AfAfiliado();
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
        obj.setGrupoEtnico(castEntidadNegocio(ent.getIdGrupoEtnico()));
        obj.setGrupoPoblacional(castEntidadNegocio(ent.getIdGrupoPoblacional()));
        obj.setMunicipio(castEntidadNegocio(ent.getIdCodMunicipio()));
        obj.setTipoDiscapacidad(castEntidadNegocio(ent.getIdTipoDiscapacidad()));
        obj.setTipoDocumento(castEntidadNegocio(ent.getIdTipoDocumento()));
        if (!list) {
            obj.setAfAfiliadoDatoAdicional(castEntidadNegocio(ent.getAfAfiliadosDatosAdicionalesList()));
            obj.setAfAfiliadoPortabilidad(castEntidadNegocio2(ent.getAfAfiliadosPortabilidadList()));
            obj.setAfAfiliadoPlan(castEntidadNegocio3(ent.getAfAfiliadosPlanList()));
            obj.setAfAfiliadoContributivo(castEntidadNegocio4(ent.getAfAfiliadosContributivoList()));
            obj.setAfAfiliadoAltoCosto(castEntidadNegocio5(ent.getAfAfiliadosAltoCostoList()));
            obj.setAfAfiliadosAnexosList(castEntidadNegocio6(ent.getAfAfiliadosAnexosList()));
        }
        return obj;
    }

    public static MaGrupoEtnico castEntidadNegocio(MaGruposEtnicos ent) {
        MaGrupoEtnico obj = new MaGrupoEtnico();
        obj.setId(ent.getIdGrupoEtnico());
        obj.setCodGrupoEtnico(ent.getCodGrupoEtnico());
        obj.setNomGrupoEtnico(ent.getNomGrupoEtnico());
        return obj;
    }

    public static MaGrupoPoblacional castEntidadNegocio(MaGruposPoblacionales ent) {
        MaGrupoPoblacional obj = new MaGrupoPoblacional();
        obj.setId(ent.getIdGrupoPoblacional());
        obj.setCodGrupoPoblacional(ent.getCodGrupoPoblacional());
        obj.setNomGrupoPoblacional(ent.getNomGrupoPoblacional());
        return obj;
    }

    public static MaMunicipio castEntidadNegocio(MaMunicipios ent) {
        MaMunicipio obj = new MaMunicipio();
        obj.setId(ent.getIdMunicipio());
        obj.setCodMunicipio(ent.getCodMunicipio());
        obj.setNomMunicipio(ent.getNomMunicipio());
        obj.setDescRegion(ent.getDescRegion());
        obj.setCodDepartamento(ent.getCodDepartamento());
        return obj;
    }

    public static MaDiagnostico castEntidadNegocio(MaDiagnosticos ent) {
        MaDiagnostico obj = new MaDiagnostico();
        obj.setId(ent.getIdDiagnostico());
        obj.setCodDiagnostico(ent.getCodDiagnostico());
        obj.setNomDiagnostico(ent.getNomDiagnostico());
        obj.setCodCategoria(ent.getCodCategoria());
        obj.setAsterisco(ent.getAsterisco());
        obj.setDaga(ent.getDaga());
        obj.setEstado(ent.getEstado());
        obj.setCaInfantil(ent.getCaInfantil());
        //obj.setAfAfiliadoAltoCostoList(ent.getAfAfiliadoAltoCostoList());
        return obj;
    }

    public static MaTipoDiscapacidad castEntidadNegocio(MaTiposDiscapacidades ent) {
        MaTipoDiscapacidad obj = new MaTipoDiscapacidad();
        obj.setId(ent.getIdTipoDiscapacidad());
        obj.setCodTipoDiscapacidad(ent.getCodTipoDiscapacidad());
        obj.setNomTipoDiscapacidad(ent.getNomTipoDiscapacidad());
        return obj;
    }

    public static MaTipoDocumento castEntidadNegocio(MaTiposDocumentos ent) {
        MaTipoDocumento obj = new MaTipoDocumento();
        obj.setId(ent.getIdTipoDocumento());
        obj.setCodTipoDocumento(ent.getCodTipoDocumento());
        obj.setNomTipoDocumento(ent.getNomTipoDocumento());
        obj.setAltTipoDocumento(ent.getAltTipoDocumento());
        obj.setSomos(ent.getSomos());
        obj.setLonTipoDocumento(ent.getLonTipoDocumento());
        return obj;
    }

    public static CoIpsSede castEntidadNegocio(CoIpsSedes ent) {
        CoIpsSede obj = new CoIpsSede();
        obj.setId(ent.getIdIpsSede());
        obj.setCodHabilitacionSede(ent.getCodHabilitacionSede());
        obj.setCodHabilitacionIps(ent.getCodHabilitacionIps());
        obj.setNomSede(ent.getNomSede());
        obj.setTipoPrestador(ent.getTipoPrestador());
        obj.setLocalidad(ent.getLocalidad());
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
        obj.setMunicipio(castEntidadNegocio(ent.getIdMunicipio()));
//        obj.setIdIps(ent.getIdIps());
        return obj;
    }

    public static List<AfAfiliadoDatoAdicional> castEntidadNegocio(List<AfAfiliadosDatosAdicionales> entList) {
        List<AfAfiliadoDatoAdicional> objList = new ArrayList<>();
        for (AfAfiliadosDatosAdicionales ent : entList) {
            AfAfiliadoDatoAdicional obj = new AfAfiliadoDatoAdicional();
            obj.setId(ent.getIdDatosAdicionales());
            obj.setContratoAfil(ent.getContratoAfil());
            obj.setCabildo(ent.getCabildo());
            obj.setTelefono(ent.getTelefono());
            obj.setDireccion(ent.getDireccion());
            obj.setFcReg(ent.getFcReg());
            obj.setCodMunicipioExpedicionDocAfil(ent.getCodMunicipioExpedicionDocAfil());
            obj.setFecExpedicionDocumentoAfil(ent.getFecExpedicionDocumentoAfil());
            obj.setEmbarazada(ent.getEmbarazada());
            obj.setFecAproximadaParto(ent.getFecAproximadaParto());
            obj.setCelular(ent.getCelular());
            objList.add(obj);
        }
        return objList;
    }

    public static List<AfAfiliadoPortabilidad> castEntidadNegocio2(List<AfAfiliadosPortabilidad> entList) {
        List<AfAfiliadoPortabilidad> objList = new ArrayList<>();
        for (AfAfiliadosPortabilidad ent : entList) {
            AfAfiliadoPortabilidad obj = new AfAfiliadoPortabilidad();
            obj.setId(ent.getIdPortabilidad());
            obj.setContratoAfil(ent.getContratoAfil());
            obj.setCodIps(ent.getCodIps());
            obj.setNomIps(ent.getNomIps());
            obj.setDescPortabilidad(ent.getDescPortabilidad());
            obj.setPeriodo(ent.getPeriodo());
            obj.setProrroga(ent.getProrroga());
            obj.setFecSolicitud(ent.getFecSolicitud());
            obj.setFecIngreso(ent.getFecIngreso());
            obj.setFecFinaliza(ent.getFecFinaliza());
            obj.setObsPortabilidad(ent.getObsPortabilidad());
            obj.setCodMunicipioPortabilidad(ent.getCodMunicipioPortabilidad());
            obj.setMedioComunicacion(ent.getMedioComunicacion());
            obj.setEstadoTramite(ent.getEstadoTramite());
            obj.setTelContacto(ent.getTelContacto());
            obj.setTel2Contacto(ent.getTel2Contacto());
            obj.setEmail(ent.getEmail());
            obj.setAcudiente(ent.getAcudiente());
            //obj.setAfiliado(ent.getAfiliado());
            objList.add(obj);
        }
        return objList;
    }

    private static List<AfAfiliadoPlan> castEntidadNegocio3(List<AfAfiliadosPlan> entList) {
        List<AfAfiliadoPlan> objList = new ArrayList<>();
        for (AfAfiliadosPlan ent : entList) {
            AfAfiliadoPlan obj = new AfAfiliadoPlan();
            obj.setId(ent.getIdAfiliadosPlan());
            obj.setContratoAfil(ent.getContratoAfil());
            obj.setNomRegional(ent.getNomRegional());
            obj.setEqu1149Estadoafil(ent.getEqu1149Estadoafil());
            obj.setDescEstadoAfiliado(ent.getDescEstadoAfiliado());
            obj.setCodHabilitacionIpsPrimaria(ent.getCodHabilitacionIpsPrimaria());
            obj.setDescCausa(ent.getDescCausa());
            obj.setCodEps(ent.getCodEps());
            obj.setEntidadPensional(ent.getEntidadPensional());
            obj.setEntidadAnterior(ent.getEntidadAnterior());
            obj.setTipoUsuario(ent.getTipoUsuario());
            obj.setTipoContratoAfiliado(ent.getTipoContratoAfiliado());
            obj.setTipoAfiliado(ent.getTipoAfiliado());
            obj.setIngBaseCotizacion(ent.getIngBaseCotizacion());
            obj.setParentesco(ent.getParentesco());
            obj.setFechaAfiliacionEps(ent.getFechaAfiliacionEps());
            obj.setTiempoAfil(ent.getTiempoAfil());
            obj.setDescuentoAfil(ent.getDescuentoAfil());
            obj.setOrigenAfiliado(ent.getOrigenAfiliado());
            obj.setAfiliadoMayor18Anios(ent.getAfiliadoMayor18Anios());
            obj.setModeloLiquidacion(ent.getModeloLiquidacion());
            obj.setModalidadDeCobro(ent.getModalidadDeCobro());
            obj.setSubsidioParcial(ent.getSubsidioParcial());
            obj.setObs(ent.getObs());
            obj.setExisteEnBdua(ent.getExisteEnBdua());
            obj.setAfiliadoAsociado(ent.getAfiliadoAsociado());
            obj.setFecVencimiento(ent.getFecVencimiento());
            obj.setFecRegistroSistema(ent.getFecRegistroSistema());
            obj.setFecRetiro(ent.getFecRetiro());
            obj.setFecActivacion(ent.getFecActivacion());
            obj.setFecVerificacion(ent.getFecVerificacion());
            obj.setIpsSede(castEntidadNegocio(ent.getIdIpsSede()));
            //obj.setAfiliado(ent.getAfiliado());
            objList.add(obj);
        }
        return objList;
    }

    private static List<AfAfiliadoContributivo> castEntidadNegocio4(List<AfAfiliadosContributivo> entList) {
        List<AfAfiliadoContributivo> objList = new ArrayList<>();
        for (AfAfiliadosContributivo ent : entList) {
            AfAfiliadoContributivo obj = new AfAfiliadoContributivo();
            obj.setId(ent.getIdAfiliadosContributivo());
            obj.setContratoAfil(ent.getContratoAfil());
            obj.setTipoAfiliado(ent.getTipoAfiliado());
            obj.setTipoTraslado(ent.getTipoTraslado());
            obj.setTipoCotizante(ent.getTipoCotizante());
            obj.setCotizantePrincipal(ent.getCotizantePrincipal());
            obj.setCodTipoDocumentoAportante(ent.getCodTipoDocumentoAportante());
            obj.setDocumentoAportante(ent.getDocumentoAportante());
            obj.setDigitoVerificacion(ent.getDigitoVerificacion());
            obj.setActividadEconomica(ent.getActividadEconomica());
            obj.setCodTipoDocumentoCotizante(ent.getCodTipoDocumentoCotizante());
            obj.setDocumentoCotizante(ent.getDocumentoCotizante());
            obj.setParentesco(ent.getParentesco());
            obj.setFecMovilidadContributivo(ent.getFecMovilidadContributivo());
            obj.setCondicionBeneficiarioMayor18(ent.getCondicionBeneficiarioMayor18());
            obj.setSalario(ent.getSalario());
            obj.setEstadoRegimenContributivo(ent.getEstadoRegimenContributivo());
            obj.setCodTipoDiscapacidad(ent.getIdTipoDiscapacidad().getIdTipoDiscapacidad());
            obj.setPorcDiscapacidadContributivo(ent.getPorcDiscapacidadContributivo());
            obj.setFecMovilidadSubsidiado(ent.getFecMovilidadSubsidiado());
            obj.setObsContributivo(ent.getObsContributivo());
            obj.setCargo(ent.getCargo());
            obj.setTipoContrato(ent.getTipoContrato());
            obj.setAdministradoraRiesgoLaboral(ent.getAdministradoraRiesgoLaboral());
            obj.setFondoPension(ent.getFondoPension());
            obj.setCodMunicipioDesempenaCargo(ent.getCodMunicipioDesempenaCargo());
            obj.setProductorAgropecuario(ent.getProductorAgropecuario());
            obj.setViviendaPropia(ent.getViviendaPropia());
            obj.setNivelEducativo(ent.getNivelEducativo());
            obj.setUltimoAnoAprobado(ent.getUltimoAnoAprobado());
            obj.setFecInicioLaboral(ent.getFecInicioLaboral());
            obj.setUpcAdicional(ent.getUpcAdicional());
            obj.setValorIbc(ent.getValorIbc());
            obj.setValorCotizacion(ent.getValorCotizacion());
            //obj.setAfiliado(ent.getAfiliado());
            objList.add(obj);
        }

        return objList;
    }

    private static List<AfAfiliadoAltoCosto> castEntidadNegocio5(List<AfAfiliadosAltoCosto> entList) {
        List<AfAfiliadoAltoCosto> objList = new ArrayList<>();
        for (AfAfiliadosAltoCosto ent : entList) {
            AfAfiliadoAltoCosto obj = new AfAfiliadoAltoCosto();
            obj.setId(ent.getIdAfiliadoAltoCosto());
            obj.setContratoAfil(ent.getContratoAfil());
            obj.setPatologia(ent.getPatologia());
            obj.setFecIngresoAltoCosto(ent.getFecIngresoAltoCosto());
            //obj.setIdAfiliado(ent.getIdAfiliado());
            obj.setDiagnostico(castEntidadNegocio(ent.getIdDiagnostico()));
            obj.setMunicipio(castEntidadNegocio(ent.getIdMunicipio()));
            objList.add(obj);
        }
        return objList;
    }

    private static List<AfAfiliadoAnexo> castEntidadNegocio6(List<AfAfiliadosAnexos> entList) {
        List<AfAfiliadoAnexo> objList = new ArrayList<>();
        for (AfAfiliadosAnexos ent : entList) {
            AfAfiliadoAnexo obj = new AfAfiliadoAnexo();
            obj.setId(ent.getIdAfAfiliadosAnexos());
            obj.setContratoAfil(ent.getContratoAfil());
            obj.setRutAnexo(ent.getRutAnexo());
            obj.setNomAnexo(ent.getNomAnexo());
            obj.setFecAnexo(ent.getFecAnexo());
            obj.setObsAnexo(ent.getObsAnexo());
            obj.setTipoAnexo(ContratoIpsServicio.castEntidadNegocio(ent.getIdTipoAnexo()));
            objList.add(obj);
        }
        return objList;
    }

}
