/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.auditoriaconcurrente;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.AcAuditoria;
import com.saviasaludeps.intrasavia.dominio.historico.AcAuditoriaAtencione;
import com.saviasaludeps.intrasavia.dominio.historico.AcAuditoriaCambioUbicacion;
import com.saviasaludeps.intrasavia.dominio.historico.AcAuditoriaEventoAdverso;
import com.saviasaludeps.intrasavia.dominio.historico.AcAuditoriaEvolucion;
import com.saviasaludeps.intrasavia.dominio.historico.AcAuditoriaObjecioneGlosa;
import com.saviasaludeps.intrasavia.dominio.historico.AcAuditoriaProcedimiento;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliado;
import com.saviasaludeps.intrasavia.dominio.historico.CoIpsObj;
import com.saviasaludeps.intrasavia.dominio.historico.CoIpsSede;
import com.saviasaludeps.intrasavia.dominio.historico.MaDiagnostico;
import com.saviasaludeps.intrasavia.dominio.historico.MaEspecialidad;
import com.saviasaludeps.intrasavia.dominio.historico.MaGrupoEtnico;
import com.saviasaludeps.intrasavia.dominio.historico.MaGrupoPoblacional;
import com.saviasaludeps.intrasavia.dominio.historico.MaMunicipio;
import com.saviasaludeps.intrasavia.dominio.historico.MaServicio;
import com.saviasaludeps.intrasavia.dominio.historico.MaTipoDiscapacidad;
import com.saviasaludeps.intrasavia.dominio.historico.MaTipoDocumento;
import com.saviasaludeps.intrasavia.dominio.historico.MaUsuarioSistema;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AcAuditorias;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AcAuditoriasAtenciones;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AcAuditoriasCambiosUbicaciones;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AcAuditoriasEventosAdversos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AcAuditoriasEvoluciones;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AcAuditoriasObjecionesGlosas;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AcAuditoriasProcedimientos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliados;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoIps;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CoIpsSedes;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaDiagnosticos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaEspecialidades;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaGruposEtnicos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaGruposPoblacionales;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaMunicipios;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaServicios;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposDiscapacidades;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposDocumentos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaUsuariosSistema;
import static com.saviasaludeps.intrasavia.historico.ejb.servicios.centroregulador.CentroReguladorServicio.castEntidadNegocio;
import com.saviasaludeps.intrasavia.negocio.historico.AuditoriaConcurrenteRemoto;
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
@Remote(AuditoriaConcurrenteRemoto.class)
@Local(AuditoriaConcurrenteLocal.class)
public class AuditoriaConcurrenteServicio extends GenericoServicio implements AuditoriaConcurrenteLocal, AuditoriaConcurrenteRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(a) FROM AcAuditorias a "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "afiliado.primerNombre":
                            strQuery += "AND concat(a.idAfiliado.primerNombre, ' ',a.idAfiliado.segundoNombre) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "afiliado.primerApellido":
                            strQuery += "AND concat(a.idAfiliado.primerApellido, ' ',a.idAfiliado.segundoApellido) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "municipio.nomMunicipio":
                            strQuery += "AND a.idMunicipio.nomMunicipio like '" + (String) e.getValue() + "%' ";
                            break;
                        case "afiliado.codGenero":
                            strQuery += "AND a.idAfiliado.codGenero like '" + (String) e.getValue() + "%' ";
                            break;
                        case "numAuditoria":
                            strQuery += "AND a.numAuditoria like '" + (String) e.getValue() + "%' ";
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
    public List<AcAuditoria> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<AcAuditoria> listResult = new ArrayList();
        try {
            String strQuery = "FROM AcAuditorias a "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "afiliado.primerNombre":
                            strQuery += "AND concat(a.idAfiliado.primerNombre, ' ',a.idAfiliado.segundoNombre) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "afiliado.primerApellido":
                            strQuery += "AND concat(a.idAfiliado.primerApellido, ' ',a.idAfiliado.segundoApellido) like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "municipio.nomMunicipio":
                            strQuery += "AND a.idMunicipio.nomMunicipio like '" + (String) e.getValue() + "%' ";
                            break;
                        case "afiliado.codGenero":
                            strQuery += "AND a.idAfiliado.codGenero like '" + (String) e.getValue() + "%' ";
                            break;
                        case "numAuditoria":
                            strQuery += "AND a.numAuditoria like '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }

            if (paramConsulta.getOrden() != null) {
                String paramCons = paramConsulta.getOrden().replace("municipio", "idMunicipio");
                paramCons = paramConsulta.getOrden().replace("afiliado", "idAfiliado");
                strQuery += "ORDER BY a." + paramCons + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            }
            List<AcAuditorias> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (AcAuditorias auditorias  : list) {
                listResult.add(castEntidadNegocio(auditorias,true));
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
    public AcAuditoria consultar(int id) throws java.lang.Exception {
        AcAuditoria objRes = null;
        try {
            objRes = castEntidadNegocio((AcAuditorias) getEntityManager().find(AcAuditorias.class, id), false);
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
    public int insertar(AcAuditoria obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void actualizar(AcAuditoria obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public AcAuditoria eliminar(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<AcAuditoria> consultarTodos(int empresaId) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public static AcAuditoria castEntidadNegocio(AcAuditorias ent, boolean list) {
        AcAuditoria obj = new AcAuditoria();
        obj.setId(ent.getIdAuditoria());
        obj.setNumAuditoria(ent.getNumAuditoria());
        obj.setContratoAfil(ent.getContratoAfil());
        obj.setFecAuditoria(ent.getFecAuditoria());
        obj.setEstadoAuditoria(ent.getEstadoAuditoria());
        obj.setDireccionRegistradaAuditoria(ent.getDireccionRegistradaAuditoria());
        obj.setTelefonoRegistradoAuditoria(ent.getTelefonoRegistradoAuditoria());
        obj.setUsuarioRegistraAuditoria(ent.getUsuarioRegistraAuditoria());
        obj.setCodMunicipioAuditoria(ent.getCodMunicipioAuditoria());
        obj.setNomDepartamentoAuditoria(ent.getNomDepartamentoAuditoria());
        obj.setNomCiudadAuditoria(ent.getNomCiudadAuditoria());
        obj.setFecCierreAuditoria(ent.getFecCierreAuditoria());
        obj.setFecProceso(ent.getFecProceso());
        obj.setUltimoUsuarioActualizaAuditoria(ent.getUltimoUsuarioActualizaAuditoria());
        obj.setFecEgreso(ent.getFecEgreso());
        obj.setAuditoriaReabierta(ent.getAuditoriaReabierta());
        obj.setAfiliado(castEntidadNegocio(ent.getIdAfiliado()));
        obj.setMunicipio(castEntidadNegocio(ent.getIdMunicipio()));
//        obj.setUsuarioSistema(castEntidadNegocio(ent.getIdUsuarioSistema()));
//        obj.setUsuarioSistemaUltreg(castEntidadNegocio(ent.getIdUsuarioSistemaUltreg()));
        if(!list){
            obj.setAcAuditoriasAtencionesList(castEntidadNegocio1(ent.getAcAuditoriasAtencionesList()));
        obj.setAcAuditoriasEventosAdversosList(castEntidadNegocio2(ent.getAcAuditoriasEventosAdversosList()));
//        obj.setAcAuditoriasProcedimientosList(castEntidadNegocio3(ent.getAcAuditoriasProcedimientosList()));
        obj.setAcAuditoriasObjecionesGlosasList(castEntidadNegocio4(ent.getAcAuditoriasObjecionesGlosasList()));
        obj.setAcAuditoriasEvolucionesList(castEntidadNegocio5(ent.getAcAuditoriasEvolucionesList()));
        obj.setAcAuditoriasCambiosUbicacionesList(castEntidadNegocio6(ent.getAcAuditoriasCambiosUbicacionesList()));
        }
        
        return obj;
    }

    private static List<AcAuditoriaAtencione> castEntidadNegocio1(List<AcAuditoriasAtenciones> acAuditoriasAtencionesList) {
        List<AcAuditoriaAtencione> objList = new ArrayList<>();
        for (AcAuditoriasAtenciones ent : acAuditoriasAtencionesList) {
            AcAuditoriaAtencione obj = new AcAuditoriaAtencione();
            obj.setId(ent.getIdAtencion());
            obj.setNumAuditoria(ent.getNumAuditoria());
            obj.setCodHabilitacionIps(ent.getCodHabilitacionIps());
            obj.setUbicacionAtencion(ent.getUbicacionAtencion());
            obj.setCamaAtencion(ent.getCamaAtencion());
            obj.setConductaAtencion(ent.getConductaAtencion());
            obj.setMotivoConsulta(ent.getMotivoConsulta());
            obj.setDiagnosticoMedico(ent.getDiagnosticoMedico());
            obj.setCondicion(ent.getCondicion());
            obj.setDestino(ent.getDestino());
            obj.setFecIngresoPaciente(ent.getFecIngresoPaciente());
            obj.setFecEgresoPaciente(ent.getFecEgresoPaciente());
            obj.setObsAtencion(ent.getObsAtencion());
            obj.setDescDiagnosticoEgreso(ent.getDescDiagnosticoEgreso());
            obj.setFecProcesoAtencion(ent.getFecProcesoAtencion());
            obj.setEstanciaProlonga(ent.getEstanciaProlonga());
            obj.setCodEspecialidad(ent.getCodEspecialidad());
            obj.setAltoCosto(ent.getAltoCosto());
            obj.setPatologiaAltoCosto(ent.getPatologiaAltoCosto());
            obj.setCostoCenso(ent.getCostoCenso());
            obj.setUsuarioRegistraAtencion(ent.getUsuarioRegistraAtencion());
            obj.setAltaTemprana(ent.getAltaTemprana());
            obj.setJustificacionAltaTemprana(ent.getJustificacionAltaTemprana());
            obj.setIndiceCharlson(ent.getIndiceCharlson());
            obj.setPeso(ent.getPeso());
            obj.setIps(castEntidadNegocio(ent.getIdIps()));
            obj.setEspecialidad(castEntidadNegocio(ent.getIdEspecialidad()));
            obj.setUsuarioSistema(castEntidadNegocio(ent.getIdUsuarioSistema()));
            objList.add(obj);
        }
        return objList;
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

    private static List<AcAuditoriaEventoAdverso> castEntidadNegocio2(List<AcAuditoriasEventosAdversos> acAuditoriasEventosAdversosList) {
        List<AcAuditoriaEventoAdverso> objList = new ArrayList<>();
        for (AcAuditoriasEventosAdversos ent : acAuditoriasEventosAdversosList) {
            AcAuditoriaEventoAdverso obj = new AcAuditoriaEventoAdverso();
            obj.setId(ent.getIdEventoAdverso());
            obj.setEventoAdverso(ent.getEventoAdverso());
            obj.setClasificacionEvento(ent.getClasificacionEvento());
            obj.setNumAuditoria(ent.getNumAuditoria());
            obj.setGravedad(ent.getGravedad());
            obj.setInfeccion(ent.getInfeccion());
            obj.setAccionAdministrativa(ent.getAccionAdministrativa());
            obj.setFecEvento(ent.getFecEvento());
            obj.setRespuestaIps(ent.getRespuestaIps());
            obj.setFecRespuestaIps(ent.getFecRespuestaIps());
            obj.setFecProceso(ent.getFecProceso());
            obj.setUsuarioSistema(ent.getUsuarioSistema());
//            obj.setAuditoria(castEntidadNegocio(ent.getIdAuditoria()));
            obj.setMaUsuarioSistema(castEntidadNegocio(ent.getIdUsuarioSistema()));
            objList.add(obj);
        }
        return objList;
    }

    private static List<AcAuditoriaProcedimiento> castEntidadNegocio3(List<AcAuditoriasProcedimientos> acAuditoriasProcedimientosList) {
        List<AcAuditoriaProcedimiento> objList = new ArrayList<>();
        for (AcAuditoriasProcedimientos ent : acAuditoriasProcedimientosList) {
            AcAuditoriaProcedimiento obj = new AcAuditoriaProcedimiento();
            obj.setId(ent.getIdProcedimiento());
            obj.setConsecutivoProcedimiento(ent.getConsecutivoProcedimiento());
            obj.setNumAuditoria(ent.getNumAuditoria());
            obj.setCodServicio(ent.getCodServicio());
            obj.setCodGrupo(ent.getCodGrupo());
            obj.setPatologia(ent.getPatologia());
            obj.setTratamiento(ent.getTratamiento());
            obj.setEstanciaProlongada(ent.getEstanciaProlongada());
            obj.setObsProcedimiento(ent.getObsProcedimiento());
            obj.setDescProcedimiento(ent.getDescProcedimiento());
            obj.setFecProcesoProcedimiento(ent.getFecProcesoProcedimiento());
            obj.setFecProcedimiento(ent.getFecProcedimiento());
            obj.setProcedimientoPrincipal(ent.getProcedimientoPrincipal());
            obj.setValorServicio(ent.getValorServicio());
//            obj.setAuditoria(castEntidadNegocio(ent.getIdAuditoria()));
//            obj.setGrupoServicio(castEntidadNegocio(ent.getIdGrupoServicio()));
            obj.setServicio(castEntidadNegocio(ent.getIdServicio()));
            objList.add(obj);
        }
        return objList;
    }

    private static AcAuditoriaProcedimiento castEntidadNegocio(AcAuditoriasProcedimientos ent) {
        AcAuditoriaProcedimiento obj = new AcAuditoriaProcedimiento();
        if (ent != null) {
            obj.setId(ent.getIdProcedimiento());
            obj.setConsecutivoProcedimiento(ent.getConsecutivoProcedimiento());
            obj.setNumAuditoria(ent.getNumAuditoria());
            obj.setCodServicio(ent.getCodServicio());
            obj.setCodGrupo(ent.getCodGrupo());
            obj.setPatologia(ent.getPatologia());
            obj.setTratamiento(ent.getTratamiento());
            obj.setEstanciaProlongada(ent.getEstanciaProlongada());
            obj.setObsProcedimiento(ent.getObsProcedimiento());
            obj.setDescProcedimiento(ent.getDescProcedimiento());
            obj.setFecProcesoProcedimiento(ent.getFecProcesoProcedimiento());
            obj.setFecProcedimiento(ent.getFecProcedimiento());
            obj.setProcedimientoPrincipal(ent.getProcedimientoPrincipal());
            obj.setValorServicio(ent.getValorServicio());
//            obj.setAuditoria(castEntidadNegocio(ent.getIdAuditoria()));
//            obj.setGrupoServicio(castEntidadNegocio(ent.getIdGrupoServicio()));
            obj.setServicio(castEntidadNegocio(ent.getIdServicio()));
        }
        
        return obj;
    }

    public static MaServicio castEntidadNegocio(MaServicios ent) {
        MaServicio obj = new MaServicio();
        if (ent != null) {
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

    private static List<AcAuditoriaObjecioneGlosa> castEntidadNegocio4(List<AcAuditoriasObjecionesGlosas> acAuditoriasObjecionesGlosasList) {
        List<AcAuditoriaObjecioneGlosa> objList = new ArrayList<>();
        for (AcAuditoriasObjecionesGlosas ent : acAuditoriasObjecionesGlosasList) {
            AcAuditoriaObjecioneGlosa obj = new AcAuditoriaObjecioneGlosa();
            obj.setId(ent.getIdObjecionGlosa());
            obj.setConsecutivoGlosa(ent.getConsecutivoGlosa());
            obj.setNumAuditoria(ent.getNumAuditoria());
            obj.setConsecutivoProcedimiento(ent.getConsecutivoProcedimiento());
            obj.setMedicoTratante(ent.getMedicoTratante());
            obj.setObjecion(ent.getObjecion());
            obj.setFactura(ent.getFactura());
            obj.setValor(ent.getValor());
            obj.setFecProcesoObjecion(ent.getFecProcesoObjecion());
            obj.setProcedimiento(castEntidadNegocio(ent.getIdProcedimiento()));
            objList.add(obj);
        }
        return objList;
    }

    private static List<AcAuditoriaEvolucion> castEntidadNegocio5(List<AcAuditoriasEvoluciones> acAuditoriasEvolucionesList) {
        List<AcAuditoriaEvolucion> objList = new ArrayList<>();
        for (AcAuditoriasEvoluciones ent : acAuditoriasEvolucionesList) {
            AcAuditoriaEvolucion obj = new AcAuditoriaEvolucion();
            obj.setId(ent.getIdEvolucion());
            obj.setObsEvolucion(ent.getObsEvolucion());
            obj.setNumAuditoria(ent.getNumAuditoria());
            obj.setCodServicioEvolucion(ent.getCodServicioEvolucion());
            obj.setCodGrupoEvolucion(ent.getCodGrupoEvolucion());
            obj.setServicioEvolucion(ent.getServicioEvolucion());
            obj.setCodDiagonosticoEvolucion(ent.getCodDiagonosticoEvolucion());
            obj.setDiagnosticoPrincipal(ent.getDiagnosticoPrincipal());
            obj.setFecProcesoEvolucion(ent.getFecProcesoEvolucion());
            obj.setUsuarioRegistraEvolucion(ent.getUsuarioRegistraEvolucion());
            obj.setFecRegistroEvolucion(ent.getFecRegistroEvolucion());
            obj.setValorServicioEvolucion(ent.getValorServicioEvolucion());
            obj.setDiagnostico(castEntidadNegocio(ent.getIdDiagnostico()));
            obj.setServicio(castEntidadNegocio(ent.getIdServicio()));
            obj.setUsuarioSistema(castEntidadNegocio(ent.getIdUsuarioSistema()));
            objList.add(obj);
        }
        return objList;
    }

    private static List<AcAuditoriaCambioUbicacion> castEntidadNegocio6(List<AcAuditoriasCambiosUbicaciones> acAuditoriasCambiosUbicacionesList) {
        List<AcAuditoriaCambioUbicacion> objList = new ArrayList<>();
        for (AcAuditoriasCambiosUbicaciones ent : acAuditoriasCambiosUbicacionesList) {
            AcAuditoriaCambioUbicacion obj = new AcAuditoriaCambioUbicacion();
            obj.setId(ent.getIdCambioUbicacion());
            obj.setConsecutivoCambioUbicacion(ent.getConsecutivoCambioUbicacion());
            obj.setNumAuditoria(ent.getNumAuditoria());
            obj.setUbicacionAnterior(ent.getUbicacionAnterior());
            obj.setCamaAnterior(ent.getCamaAnterior());
            obj.setUbicacionNueva(ent.getUbicacionNueva());
            obj.setCamaNueva(ent.getCamaNueva());
            obj.setFecCambioUbicacion(ent.getFecCambioUbicacion());
            obj.setUsuarioRealizaCambioUbicacion(ent.getUsuarioRealizaCambioUbicacion());
            obj.setFecProcesoUbicacion(ent.getFecProcesoUbicacion());
            objList.add(obj);
        }
        return objList;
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
        obj.setGrupoEtnico(castEntidadNegocio(ent.getIdGrupoEtnico()));
        obj.setGrupoPoblacional(castEntidadNegocio(ent.getIdGrupoPoblacional()));
        obj.setMunicipio(castEntidadNegocio(ent.getIdCodMunicipio()));
        obj.setTipoDiscapacidad(castEntidadNegocio(ent.getIdTipoDiscapacidad()));
        obj.setTipoDocumento(castEntidadNegocio(ent.getIdTipoDocumento()));
        return obj;
    }

    public static MaGrupoEtnico castEntidadNegocio(MaGruposEtnicos ent) {
        MaGrupoEtnico obj = new MaGrupoEtnico();
        if (ent != null) {
            obj.setId(ent.getIdGrupoEtnico());
            obj.setCodGrupoEtnico(ent.getCodGrupoEtnico());
            obj.setNomGrupoEtnico(ent.getNomGrupoEtnico());
        }
        return obj;
    }

    public static MaGrupoPoblacional castEntidadNegocio(MaGruposPoblacionales ent) {
        MaGrupoPoblacional obj = new MaGrupoPoblacional();
        if (ent != null) {
            obj.setId(ent.getIdGrupoPoblacional());
            obj.setCodGrupoPoblacional(ent.getCodGrupoPoblacional());
            obj.setNomGrupoPoblacional(ent.getNomGrupoPoblacional());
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
            //obj.setAcAuditoriaAltoCostoList(ent.getAcAuditoriaAltoCostoList());
        }

        return obj;
    }

    public static MaTipoDiscapacidad castEntidadNegocio(MaTiposDiscapacidades ent) {
        MaTipoDiscapacidad obj = new MaTipoDiscapacidad();
        if (ent != null) {
            obj.setId(ent.getIdTipoDiscapacidad());
            obj.setCodTipoDiscapacidad(ent.getCodTipoDiscapacidad());
            obj.setNomTipoDiscapacidad(ent.getNomTipoDiscapacidad());
        }

        return obj;
    }

    public static MaTipoDocumento castEntidadNegocio(MaTiposDocumentos ent) {
        MaTipoDocumento obj = new MaTipoDocumento();
        if (ent != null) {
            obj.setId(ent.getIdTipoDocumento());
            obj.setCodTipoDocumento(ent.getCodTipoDocumento());
            obj.setNomTipoDocumento(ent.getNomTipoDocumento());
            obj.setAltTipoDocumento(ent.getAltTipoDocumento());
            obj.setSomos(ent.getSomos());
            obj.setLonTipoDocumento(ent.getLonTipoDocumento());
        }

        return obj;
    }

}
