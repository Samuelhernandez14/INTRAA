/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.ctc;

import com.saviasaludeps.intrasavia.historico.ejb.servicios.mipres.*;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.CtCtcMedicamento;
import com.saviasaludeps.intrasavia.dominio.historico.CtCtcProcedimiento;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CtCtcMedicamentos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.CtCtcProcedimientos;
import com.saviasaludeps.intrasavia.historico.ejb.servicios.autorizacion.AutorizacionServicio;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.historico.CtcRemoto;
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
@Remote(CtcRemoto.class)
@Local(CtcLocal.class)
public class CtcServicio extends GenericoServicio implements CtcLocal, CtcRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(c) FROM CtCtcProcedimientos c "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "afiliado.codTipoDocumento":
                            strQuery += "AND c.idAfiliado.codTipoDocumento = '" + (String) e.getValue() + "' ";
                            break;
                        case "afiliado.documento":
                            strQuery += "AND c.idAfiliado.documento like '" + (String) e.getValue() + "%' ";
                            break;
                        case "numeroActa":
                            strQuery += "AND c.numeroActa like '" + (String) e.getValue() + "%' ";
                            break;
                        case "numeroCaso":
                            strQuery += "AND c.numeroCaso like '" + (String) e.getValue() + "%' ";
                            break;
                        case "nomServicio":
                            strQuery += "AND c.nomServicio like '" + (String) e.getValue() + "%' ";
                            break;
                        case "ipsSedeTratante":
                            strQuery += "AND c.ipsSedeTratante like '" + (String) e.getValue() + "%' ";
                            break;
                        case "tratamiento":
                            strQuery += "AND c.tratamiento like '" + (String) e.getValue() + "%' ";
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
    public List<CtCtcProcedimiento> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<CtCtcProcedimiento> listResult = new ArrayList();
        try {
            String strQuery = "FROM CtCtcProcedimientos c "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "afiliado.codTipoDocumento":
                            strQuery += "AND c.idAfiliado.codTipoDocumento = '" + (String) e.getValue() + "' ";
                            break;
                        case "afiliado.documento":
                            strQuery += "AND c.idAfiliado.documento like '" + (String) e.getValue() + "%' ";
                            break;
                        case "numeroActa":
                            strQuery += "AND c.numeroActa like '" + (String) e.getValue() + "%' ";
                            break;
                        case "numeroCaso":
                            strQuery += "AND c.numeroCaso like '" + (String) e.getValue() + "%' ";
                            break;
                        case "nomServicio":
                            strQuery += "AND c.nomServicio like '" + (String) e.getValue() + "%' ";
                            break;
                        case "ipsSedeTratante":
                            strQuery += "AND c.ipsSedeTratante like '" + (String) e.getValue() + "%' ";
                            break;
                        case "tratamiento":
                            strQuery += "AND c.tratamiento like '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }

            if (paramConsulta.getOrden() != null) {
                String paramCons = paramConsulta.getOrden().replace("afiliado", "idAfiliado");
                strQuery += "ORDER BY c." + paramCons + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            }
            List<CtCtcProcedimientos> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (CtCtcProcedimientos prescripcion : list) {
                listResult.add(castEntidadNegocio(prescripcion));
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
    public int consultarCantidadListaMedicamentos(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(c) FROM CtCtcMedicamentos c "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "afiliado.codTipoDocumento":
                            strQuery += "AND c.idAfiliado.codTipoDocumento = '" + (String) e.getValue() + "' ";
                            break;
                        case "afiliado.documento":
                            strQuery += "AND c.idAfiliado.documento like '" + (String) e.getValue() + "%' ";
                            break;
                        case "numeroActa":
                            strQuery += "AND c.numeroActa like '" + (String) e.getValue() + "%' ";
                            break;
                        case "numeroCaso":
                            strQuery += "AND c.numeroCaso like '" + (String) e.getValue() + "%' ";
                            break;
                        case "nomServicio":
                            strQuery += "AND c.nomServicio like '" + (String) e.getValue() + "%' ";
                            break;
                        case "posologia":
                            strQuery += "AND c.posologia like '" + (String) e.getValue() + "%' ";
                            break;
                        case "tratamiento":
                            strQuery += "AND c.tratamiento like '" + (String) e.getValue() + "%' ";
                            break;
                        case "formaFarmaceutica":
                            strQuery += "AND c.formaFarmaceutica like '" + (String) e.getValue() + "%' ";
                            break;
                        case "ipsSedeTratante":
                            strQuery += "AND c.ipsSedeTratante like '" + (String) e.getValue() + "%' ";
                            break;
                        case "enfermedadAltocosto":
                            strQuery += "AND c.enfermedadAltocosto like '" + (String) e.getValue() + "%' ";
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
    public List<CtCtcMedicamento> consultarListaMedicamentos(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<CtCtcMedicamento> listResult = new ArrayList();
        try {
            String strQuery = "FROM CtCtcMedicamentos c "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "afiliado.codTipoDocumento":
                            strQuery += "AND c.idAfiliado.codTipoDocumento = '" + (String) e.getValue() + "' ";
                            break;
                        case "afiliado.documento":
                            strQuery += "AND c.idAfiliado.documento like '" + (String) e.getValue() + "%' ";
                            break;
                        case "numeroActa":
                            strQuery += "AND c.numeroActa like '" + (String) e.getValue() + "%' ";
                            break;
                        case "numeroCaso":
                            strQuery += "AND c.numeroCaso like '" + (String) e.getValue() + "%' ";
                            break;
                        case "nomServicio":
                            strQuery += "AND c.nomServicio like '" + (String) e.getValue() + "%' ";
                            break;
                        case "posologia":
                            strQuery += "AND c.posologia like '" + (String) e.getValue() + "%' ";
                            break;
                        case "tratamiento":
                            strQuery += "AND c.tratamiento like '" + (String) e.getValue() + "%' ";
                            break;
                        case "formaFarmaceutica":
                            strQuery += "AND c.formaFarmaceutica like '" + (String) e.getValue() + "%' ";
                            break;
                        case "ipsSedeTratante":
                            strQuery += "AND c.ipsSedeTratante like '" + (String) e.getValue() + "%' ";
                            break;
                        case "enfermedadAltocosto":
                            strQuery += "AND c.enfermedadAltocosto like '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }

            if (paramConsulta.getOrden() != null) {
                String paramCons = paramConsulta.getOrden().replace("afiliado", "idAfiliado");
                strQuery += "ORDER BY c." + paramCons + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            }
            List<CtCtcMedicamentos> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (CtCtcMedicamentos medicamentos : list) {
                listResult.add(castEntidadNegocio(medicamentos));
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
    public CtCtcProcedimiento consultar(int id) throws java.lang.Exception {
        CtCtcProcedimiento objRes = null;
        try {
            objRes = castEntidadNegocio((CtCtcProcedimientos) getEntityManager().find(CtCtcProcedimientos.class, id));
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
    public int insertar(CtCtcProcedimiento obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void actualizar(CtCtcProcedimiento obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public CtCtcProcedimiento eliminar(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<CtCtcProcedimiento> consultarTodos(int empresaId) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public static CtCtcMedicamento castEntidadNegocio(CtCtcMedicamentos ent) {
        CtCtcMedicamento obj = new CtCtcMedicamento();
        obj.setId(ent.getIdCtcMedicamento());
        obj.setIdServicioHomologo(ent.getIdServicioHomologo());
        obj.setNumActa(ent.getNumActa());
        obj.setNumCaso(ent.getNumCaso());
        obj.setFecActa(ent.getFecActa());
        obj.setFecRadicacion(ent.getFecRadicacion());
        obj.setNomEps(ent.getNomEps());
        obj.setNumActaEps(ent.getNumActaEps());
        obj.setTipoDocumento(ent.getTipoDocumento());
        obj.setDocumentoAfiliado(ent.getDocumentoAfiliado());
        obj.setNomAfiliado(ent.getNomAfiliado());
        obj.setSexo(ent.getSexo());
        obj.setFecNacimiento(ent.getFecNacimiento());
        obj.setMunicipioAfiliado(ent.getMunicipioAfiliado());
        obj.setIpsSedeTratante(ent.getIpsSedeTratante());
        obj.setCodigoHabilitacion(ent.getCodigoHabilitacion());
        obj.setNumeroHistoriaClinica(ent.getNumeroHistoriaClinica());
        obj.setResumenHistoriaClinica(ent.getResumenHistoriaClinica());
        obj.setAnalisisCaso(ent.getAnalisisCaso());
        obj.setFecOrdenMedica(ent.getFecOrdenMedica());
        obj.setMedicoTratante(ent.getMedicoTratante());
        obj.setRegistroMedico(ent.getRegistroMedico());
        obj.setEspecialidad(ent.getEspecialidad());
        obj.setCodDiagnostico(ent.getCodDiagnostico());
        obj.setNomDiagnostico(ent.getNomDiagnostico());
        obj.setEnfermedadAltocosto(ent.getEnfermedadAltocosto());
        obj.setTratamiento(ent.getTratamiento());
        obj.setCodServicio(ent.getCodServicio());
        obj.setNomServicio(ent.getNomServicio());
        obj.setPosologia(ent.getPosologia());
        obj.setFormaFarmaceutica(ent.getFormaFarmaceutica());
        obj.setDosisDia(ent.getDosisDia());
        obj.setCantidad(ent.getCantidad());
        obj.setTiempoMes(ent.getTiempoMes());
        obj.setCodigocum(ent.getCodigocum());
        obj.setCodServicioHomologo(ent.getCodServicioHomologo());
        obj.setNomServicioHomologo(ent.getNomServicioHomologo());
        obj.setPosologiaHomologo(ent.getPosologiaHomologo());
        obj.setFormaFarmaHomologo(ent.getFormaFarmaHomologo());
        obj.setDosisDiaHomologo(ent.getDosisDiaHomologo());
        obj.setCantidadHomologo(ent.getCantidadHomologo());
        obj.setTiempoMesHomologo(ent.getTiempoMesHomologo());
        obj.setObjetivo(ent.getObjetivo());
        obj.setJustificacion(ent.getJustificacion());
        obj.setObservacion(ent.getObservacion());
        obj.setConclusion(ent.getConclusion());
        obj.setNumeroAutorizacion(ent.getNumeroAutorizacion());
        obj.setAfiliado(MipresServicio.castEntidadNegocio(ent.getIdAfiliado()));
        obj.setAnexo4(AutorizacionServicio.castEntidadNegocio(ent.getIdAnexo4(), true));
        obj.setIpsSede(MipresServicio.castEntidadNegocio(ent.getIdIpsSede()));
        obj.setDiagnostico(MipresServicio.castEntidadNegocio(ent.getIdDiagnostico()));
//        obj.setMaEspecialidad(MipresServicio.castEntidadNegocio(ent.getEspecialidad()));
        obj.setMunicipio(MipresServicio.castEntidadNegocio(ent.getIdMunicipio()));
        obj.setServicio(MipresServicio.castEntidadNegocio(ent.getIdServicio()));

        return obj;
    }

    public static CtCtcProcedimiento castEntidadNegocio(CtCtcProcedimientos ent) {
        CtCtcProcedimiento obj = new CtCtcProcedimiento();
        obj.setId(ent.getIdCtcProcedimiento());
        obj.setNomEps(ent.getNomEps());
        obj.setTipoDocumento(ent.getTipoDocumento());
        obj.setDocumentoAfiliado(ent.getDocumentoAfiliado());
        obj.setNomAfiliado(ent.getNomAfiliado());
        obj.setSexo(ent.getSexo());
        obj.setFechaNacimiento(ent.getFechaNacimiento());
        obj.setMunicipioAfiliado(ent.getMunicipioAfiliado());
        obj.setFecRadicacion(ent.getFecRadicacion());
        obj.setNumeroActa(ent.getNumeroActa());
        obj.setNumeroCaso(ent.getNumeroCaso());
        obj.setFecActa(ent.getFecActa());
        obj.setNumActaeps(ent.getNumActaeps());
        obj.setIpsSedeTratante(ent.getIpsSedeTratante());
        obj.setCodigoHabilitacion(ent.getCodigoHabilitacion());
        obj.setNumHistoriaClinica(ent.getNumHistoriaClinica());
        obj.setResHistoriaClinica(ent.getResHistoriaClinica());
        obj.setAnalisisCaso(ent.getAnalisisCaso());
        obj.setFecOrdenMedica(ent.getFecOrdenMedica());
        obj.setMedicoTratante(ent.getMedicoTratante());
        obj.setRegMedico(ent.getRegMedico());
        obj.setNomEspecialidad(ent.getNomEspecialidad());
        obj.setNomDiagnostico(ent.getNomDiagnostico());
        obj.setCodDiagnostico(ent.getCodDiagnostico());
        obj.setEnfermedadAltocosto(ent.getEnfermedadAltocosto());
        obj.setTratamiento(ent.getTratamiento());
        obj.setCodServicio(ent.getCodServicio());
        obj.setNomServicio(ent.getNomServicio());
        obj.setFrecuenciaUso(ent.getFrecuenciaUso());
        obj.setCantidad(ent.getCantidad());
        obj.setNomServicioHomologo(ent.getNomServicioHomologo());
        obj.setCodServicioHomologo(ent.getCodServicioHomologo());
        obj.setFrecuenciaHomologo(ent.getFrecuenciaHomologo());
        obj.setCantidadHomologo(ent.getCantidadHomologo());
        obj.setPactObjUnicoHomologo(ent.getPactObjUnicoHomologo());
        obj.setPactObjReptHomologo(ent.getPactObjReptHomologo());
        obj.setPactMotivoHomologo(ent.getPactMotivoHomologo());
        obj.setObjetivo(ent.getObjetivo());
        obj.setJustificacion(ent.getJustificacion());
        obj.setObservacion(ent.getObservacion());
        obj.setConclusion(ent.getConclusion());
        obj.setNumAutorizacion(ent.getNumAutorizacion());
        obj.setAfiliado(MipresServicio.castEntidadNegocio(ent.getIdAfiliado()));
//        obj.setAnexo4(ent.getAnexo4());
        obj.setIpsSede(MipresServicio.castEntidadNegocio(ent.getIdIpsSede()));
        obj.setDiagnostico(MipresServicio.castEntidadNegocio(ent.getIdDiagnostico()));
        obj.setEspecialidad(MipresServicio.castEntidadNegocio(ent.getIdEspecialidad()));
        obj.setMunicipio(MipresServicio.castEntidadNegocio(ent.getIdMunicipio()));
        obj.setServicio(MipresServicio.castEntidadNegocio(ent.getIdServicio()));
        obj.setIdServicioHomologo(ent.getIdServicioHomologo());
        return obj;
    }

}
