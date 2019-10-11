/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.mipres;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliado;
import com.saviasaludeps.intrasavia.dominio.historico.CoIpsObj;
import com.saviasaludeps.intrasavia.dominio.historico.CoIpsSede;
import com.saviasaludeps.intrasavia.dominio.historico.CtCtcProcedimiento;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresEvaluacionComplementario;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresEvaluacionDispositivo;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresEvaluacionMedicamento;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresEvaluacionNutricional;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresEvaluacionProcedimiento;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresPrescripcionObj;
import com.saviasaludeps.intrasavia.dominio.historico.MaDiagnostico;
import com.saviasaludeps.intrasavia.dominio.historico.MaEspecialidad;
import com.saviasaludeps.intrasavia.dominio.historico.MaGrupoServicio;
import com.saviasaludeps.intrasavia.dominio.historico.MaMunicipio;
import com.saviasaludeps.intrasavia.dominio.historico.MaServicio;
import com.saviasaludeps.intrasavia.dominio.historico.MaUsuarioSistema;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliados;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoIps;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoIpsSedes;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaDiagnosticos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaEspecialidades;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaMunicipios;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaServicios;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaUsuariosSistema;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.historico.MipresRemoto;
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
@Remote(MipresRemoto.class)
@Local(MipresLocal.class)
public class MipresServicio extends GenericoServicio implements MipresLocal, MipresRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(a) FROM CtMipresPrescripcion a "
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
                            strQuery += "AND a.municipio.nomMunicipio like '" + (String) e.getValue() + "%' ";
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
                        case "direccionMipres":
                            strQuery += "AND a.direccionMipres like '" + (String) e.getValue() + "%' ";
                            break;
                        case "telefonoMipres":
                            strQuery += "AND a.telefonoMipres like '" + (String) e.getValue() + "%' ";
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
    public List<CtMipresPrescripcionObj> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<CtMipresPrescripcionObj> listResult = new ArrayList();
        try {
            String strQuery = "FROM CtMipresPrescripcion a "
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
                            strQuery += "AND a.municipio.nomMunicipio like '" + (String) e.getValue() + "%' ";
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
                        case "direccionMipres":
                            strQuery += "AND a.direccionMipres like '" + (String) e.getValue() + "%' ";
                            break;
                        case "telefonoMipres":
                            strQuery += "AND a.telefonoMipres like '" + (String) e.getValue() + "%' ";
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
    public CtMipresPrescripcionObj consultar(int id) throws java.lang.Exception {
        CtMipresPrescripcionObj objRes = null;
       
        return objRes;
    }

    @Override
    public int insertar(CtMipresPrescripcionObj obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void actualizar(CtMipresPrescripcionObj obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public CtMipresPrescripcionObj eliminar(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<CtMipresPrescripcionObj> consultarTodos(int empresaId) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    

    

   
    
    
    
    

    

   

    

   

    public static MaServicio castEntidadNegocio(MaServicios ent) {
        MaServicio obj = new MaServicio();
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
            //obj.setCrDatosClinicosList(ent.getCrDatosClinicosList());
            //obj.setCrAccionesList(ent.getCrAccionesList());
        }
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

    public static AfAfiliado castEntidadNegocio(AfAfiliados ent) {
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
//        obj.setGrupoEtnico(castEntidadNegocio(ent.getIdGrupoEtnico()));
//        obj.setGrupoPoblacional(castEntidadNegocio(ent.getIdGrupoPoblacional()));
//        obj.setMunicipio(castEntidadNegocio(ent.getIdCodMunicipio()));
//        obj.setTipoDiscapacidad(castEntidadNegocio(ent.getIdTipoDiscapacidad()));
//        obj.setTipoDocumento(castEntidadNegocio(ent.getIdTipoDocumento()));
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
        return obj;
    }

    public static CoIpsObj castEntidadNegocio(CoIps ent) {
        CoIpsObj obj = new CoIpsObj();
        obj.setId(ent.getIdIps());
        obj.setCodHabilitacionIps(ent.getCodHabilitacionIps());
        obj.setRazonSocial(ent.getRazonSocial());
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
        obj.setMunicipio(castEntidadNegocio(ent.getIdMunicipio()));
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

}
