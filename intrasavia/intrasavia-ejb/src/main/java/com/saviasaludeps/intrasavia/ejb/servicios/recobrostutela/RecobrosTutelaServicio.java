/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.recobrostutela;

import com.saviasaludeps.intrasavia.dominio.administracion.Perfil;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.recobrostutela.RecobroTutela;
import com.saviasaludeps.intrasavia.ejb.entidades.Maestros;
import com.saviasaludeps.intrasavia.ejb.entidades.Perfiles;
import com.saviasaludeps.intrasavia.ejb.entidades.RecobrosTutela;
import com.saviasaludeps.intrasavia.ejb.entidades.Usuarios;
import com.saviasaludeps.intrasavia.ejb.servicios.administracion.MaestroServicio;
import com.saviasaludeps.intrasavia.ejb.servicios.administracion.UsuarioServicio;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.recobrostutelas.RecobroTutelaRemoto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(RecobroTutelaRemoto.class)
public class RecobrosTutelaServicio extends GenericoServicio implements RecobroTutelaRemoto {

    

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(r) FROM RecobrosTutela r "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "autorizacion":
                            strQuery += "AND r.autorizacion LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "documentoAfiliado":
                            strQuery += "AND r.documentoAfiliado LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "primerNombre":
                            strQuery += "AND r.primerNombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoNombre":
                            strQuery += "AND r.segundoNombre  LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "primerApellido":
                            strQuery += "AND r.primerApellido  LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoApellido":
                            strQuery += "AND r.segundoApellido  LIKE '" + (String) e.getValue() + "%' ";
                            break;
                           
                        case "idUsuario":
                            strQuery += " AND (  r.evaluador.id = " + e.getValue()
                                    + " OR r.medicoAuditor.id = "  + e.getValue()
                                    + " OR r.gestor.id = " + e.getValue() + " )  ";
                            break;
                        case "estadoRecobro":
                            strQuery += " AND  r.controlGestion.id = " + e.getValue() + "  ";
                            break;
                        case "tipoDocumento":
                            strQuery += " AND r.tipoDocumento = " + e.getValue() + "  ";
                            break;
                        case "controlGestion.id":
                            strQuery += " AND r.controlGestion.id = " + e.getValue() + "  ";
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
    public List<RecobroTutela> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<RecobroTutela> listResult = new ArrayList();
        try {
            String strQuery = "FROM RecobrosTutela r "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "autorizacion":
                            strQuery += "AND r.autorizacion LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "documentoAfiliado":
                            strQuery += "AND r.documentoAfiliado LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "primerNombre":
                            strQuery += "AND r.primerNombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoNombre":
                            strQuery += "AND r.segundoNombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "primerApellido":
                            strQuery += "AND r.primerApellido LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "segundoApellido":
                            strQuery += "AND r.segundoApellido LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "idUsuario":
                            strQuery += " AND ( r.evaluador.id = " + e.getValue()
                                    + " OR r.medicoAuditor.id = " + e.getValue()
                                    + " OR r.gestor.id = " + e.getValue() + " ) ";
                             break; 
                        case "estadoRecobro":
                            strQuery += " AND r.controlGestion.id = " + e.getValue()+ "  ";
                            break;  
                        case "tipoDocumento":
                            strQuery += " AND r.tipoDocumento = " + e.getValue() + "  ";
                            break; 
                        case "controlGestion.id":
                            strQuery += " AND r.controlGestion.id = " + e.getValue() + "  ";
                            break;
                    }
                }
            }
           strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "r." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {

                strQuery += "r.id DESC ";
            }
            List<RecobrosTutela> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (RecobrosTutela obj : list) {
                RecobroTutela recobroTutela = castEntidadNegocio(obj);
                asignarPermisoEdicionRegistro(paramConsulta, recobroTutela);
                listResult.add(recobroTutela);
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
    public RecobroTutela consultar(int id) throws Exception {
        RecobroTutela objRes = null;
        try {
            objRes = castEntidadNegocio((RecobrosTutela) getEntityManager().find(RecobrosTutela.class, id));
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
    public int insertar(RecobroTutela rol) throws Exception {
        int id = 0;
        try {
            RecobrosTutela roles = castNegocioEntidad(rol);
            id = (int) getEntityManager().merge(roles).getId();
            rol.setId(id);
            roles.setId(id);
        } catch (NoResultException e) {
            id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e, "El nombre de usuario ya existe.");
        } finally {
            cerrarEntityManager();
        }
        return id;
    }

    @Override
    public void actualizar(RecobroTutela rol) throws Exception {
        try {
            RecobrosTutela roles = castNegocioEntidad(rol);
            getEntityManager().merge(roles);
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public RecobroTutela eliminar(int id) throws Exception {
        RecobroTutela obj = null;
        try {
            RecobrosTutela ent = getEntityManager().find(RecobrosTutela.class, id);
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
    public RecobroTutela consultarPorRecobroTutela(String usuario) throws Exception {
        RecobroTutela obj = null;
        String strQuery = "FROM RecobrosTutela"
                + " WHERE usuario = :usuario";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("usuario", usuario);
            obj = castEntidadNegocio((RecobrosTutela) query.getSingleResult());
        } catch (NoResultException e) {
            obj = null;
        } catch (Exception e) {
            obj = null;
        } finally {
            cerrarEntityManager();
        }
        return obj;
    }

    @Override
    public HashMap<Integer, RecobroTutela> consultarHashTodos(int empresaId) throws Exception {
        HashMap<Integer, RecobroTutela> hashRecobrosTutela = new HashMap();
        String strQuery = "FROM RecobrosTutela u"
                + " LEFT JOIN u.perfilesId p"
                + " WHERE u.empresasId.id = :empresa_id";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("empresa_id", empresaId);
            List<Object> list = query.getResultList();
            for (Object obj : list) {
                RecobroTutela usu = RecobrosTutelaServicio.castEntidadNegocio((RecobrosTutela) ((Object[]) obj)[0]);
                hashRecobrosTutela.put(usu.getId(), usu);
            }
        } catch (NoResultException e) {
            hashRecobrosTutela = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return hashRecobrosTutela;
    }

    @Override
    public List<RecobroTutela> consultarTodos() throws Exception {
        List<RecobroTutela> listResult = new ArrayList();
        String strQuery = "FROM RecobrosTutela where activo = true";
        try {
            javax.persistence.Query query = getEntityManager().createQuery(strQuery);
            List<RecobrosTutela> list = query.getResultList();
            for (RecobrosTutela obj : list) {
                listResult.add(castEntidadNegocio2(obj));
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

    public static RecobroTutela castEntidadNegocio(RecobrosTutela ent) {
        RecobroTutela obj = new RecobroTutela();
        obj.setId(ent.getId());
        obj.setFechaAuto(ent.getFechaAuto());
        obj.setFechaNacimiento(ent.getFechaNacimiento());
        obj.setFechaGestion(ent.getFechaGestion());
        obj.setFechaFallo( ent.getFechaFallo());
        obj.setFechaIncidente(ent.getFechaIncidente());
        obj.setFechaPrescripcion(ent.getFechaPrescripcion());
        obj.setFechaHoraGestionMedicoAuditor(ent.getFechaHoraGestionMedicoAuditor());
        obj.setAutorizacion(ent.getAutorizacion());
        obj.setRegimen(ent.getRegimen());
        obj.setTipoDocumento(ent.getTipoDocumento());
        obj.setDocumentoAfiliado(ent.getDocumentoAfiliado());
        obj.setPrimerNombre(ent.getPrimerNombre());
        obj.setSegundoNombre(ent.getSegundoNombre());
        obj.setPrimerApellido(ent.getPrimerApellido());
        obj.setSegundoApellido(ent.getSegundoApellido());
        obj.setCodSexo(ent.getCodSexo());
       
        obj.setMunicipio(ent.getMunicipio());
        obj.setRegion(ent.getRegion());
        obj.setCobertura(ent.getCobertura());
        obj.setPrioridad(ent.getPrioridad());
        obj.setRazonSocialIpsOrigen(ent.getRazonSocialIpsOrigen());
        obj.setMunicipioIpsOrigen(ent.getMunicipioIpsOrigen());
        obj.setRegionIpsOrigen(ent.getRegionIpsOrigen());
        obj.setRazonSocialIpsAsignada(ent.getRazonSocialIpsAsignada());
        obj.setMunicipioIpsAsignada(ent.getMunicipioIpsAsignada());
        obj.setRegionIpsAsignada(ent.getRegionIpsAsignada());
        obj.setCodDx(ent.getCodDx());
        obj.setTecnologia(ent.getTecnologia());
        obj.setCostoTotal(ent.getCostoTotal());
        obj.setCantidadServicios(ent.getCantidadServicios());
       
        obj.setTutelaIntegra(ent.getTutelaIntegra());
        obj.setRedicadoJudicialFallo(ent.getRedicadoJudicialFallo());
      
        obj.setDetallePrescripcion(ent.getDetallePrescripcion());
        obj.setPrescripcionCubreHasta(ent.getPrescripcionCubreHasta());
        
        obj.setCorreosEnviadosGestion(ent.getCorreosEnviadosGestion());
        obj.setCorreosEnviadosGestion(ent.getCorreosEnviadosGestion());
        obj.setRedicadoJudicialFallo(ent.getRedicadoJudicialFallo());
        obj.setResumenFallo(ent.getResumenFallo());
        obj.setDiagnostico(ent.getDiagnostico());
        obj.setDxTutela(ent.getDxTutela());
        obj.setNumeroPrescripcionMipres(ent.getNumeroPrescripcionMipres());
        obj.setDetallePrescripcion(ent.getDetallePrescripcion());
        obj.setEntrega(ent.getEntrega());
        obj.setTiempoCubierto(ent.getTiempoCubierto());
        obj.setResumenClinico(ent.getResumenClinico());
        obj.setFechaHoraGestionQf(ent.getFechaHoraGestionQf());
        obj.setIndicacionesInvima(ent.getIndicacionesInvima());
        obj.setArgumentoFinal(ent.getArgumentoFinal());
        obj.setRegistroMipres(ent.getRegistroMipres());
        obj.setFechaHoraGestionMedicoAuditor(ent.getFechaHoraGestionMedicoAuditor());
        obj.setObservaciones(ent.getObservaciones());
        
        if (ent.getGrupoRiesgo()!= null){
            obj.setIdGrupoRiesgo(ent.getGrupoRiesgo().getId());       
        }
        
        if (ent.getAmbito()!= null){
            obj.setIdAmbito(ent.getAmbito().getId());
        }
        
        if (ent.getTecnologiaCubiertaFallo()!= null){
            obj.setIdTecnologiaCubirtaFallo(ent.getTecnologiaCubiertaFallo().getId());
        }
        
        if (ent.getFalloPlataforma()!= null){
           obj.setIdFalloPlataforma(ent.getFalloPlataforma().getId());
        }
       
        if (ent.getEstadoTecnologiaFallo()!= null){
            obj.setIdEstadoTecnologiaFallo(ent.getEstadoTecnologiaFallo().getId());
        }
        
        if (ent.getDecisionEvaluadorIntegra()!= null){
            obj.setIdDecisionEvaluadorIntegra(ent.getDecisionEvaluadorIntegra().getId());
        }
         
        if( ent.getEvaluador() != null &&  ent.getEvaluador().getId() != null){
           obj.setIdEvaluador(ent.getEvaluador().getId());
        }
        
        if( ent.getGestor() != null &&  ent.getGestor().getId() != null){
            obj.setIdGestor(ent.getGestor().getId());
        }
        
        if(ent.getMedicoAuditor() != null &&  ent.getMedicoAuditor().getId() != null){
            obj.setIdMedicoAuditor(ent.getMedicoAuditor().getId());
        }
       
        if(ent.getControlGestion() != null &&  ent.getControlGestion().getId() != null){
            obj.setIdEstado(ent.getControlGestion().getId());
        }
              
        if (ent.getTecnologiaSolicitada()!= null){
            obj.setIdTecnologiaSolicitada(ent.getTecnologiaSolicitada().getId());
        }
        
        if (ent.getPrescripcionFormula()!= null){
            obj.setIdPrescripcionFormula(ent.getPrescripcionFormula().getId());
        }
        
        if (ent.getDecisionRecobro()!= null){
            obj.setIdDecisionRecobro(ent.getDecisionRecobro().getId());
        }
        
        
        if (ent.getEvaluador()!= null){
            obj.setEvaluador(UsuarioServicio.castEntidadNegocio(ent.getEvaluador()));
        }
        if (ent.getControlGestion()!= null){
            obj.setControlGestion(MaestroServicio.castEntidadNegocio(ent.getControlGestion()));
        }
       
        if (ent.getGestor()!= null){
            obj.setGestor(UsuarioServicio.castEntidadNegocio(ent.getGestor()));
        }
      
        if (ent.getTecnologiaRecobrable()!= null){
            obj.setTecnologiaRecobrable(MaestroServicio.castEntidadNegocio(ent.getTecnologiaRecobrable()));
        }
        if (ent.getPrescripcionFormula()!= null){
            obj.setPrescripcionFormula(MaestroServicio.castEntidadNegocio(ent.getPrescripcionFormula()));
        }
        
        if (ent.getMedicoAuditor()!= null){
            obj.setMedicoAuditor(UsuarioServicio.castEntidadNegocio(ent.getMedicoAuditor()));
        }
        
        return obj;
    }

    public static RecobroTutela castEntidadNegocio2(RecobrosTutela ent) {
        RecobroTutela obj = new RecobroTutela();
        return obj;
    }

    public static Perfil castEntidadNegocio(Perfiles ent) {
        Perfil obj = new Perfil();
        obj.setId(ent.getId());
        obj.setNombre(ent.getNombre());
        return obj;
    }

    private RecobrosTutela castNegocioEntidad(RecobroTutela ent) {
        RecobrosTutela obj = new RecobrosTutela();
        obj.setId(ent.getId()); 
        obj.setAutorizacion(ent.getAutorizacion());
        obj.setRegimen(ent.getRegimen());
        obj.setTipoDocumento(ent.getTipoDocumento());
        obj.setDocumentoAfiliado(ent.getDocumentoAfiliado());
        obj.setPrimerNombre(ent.getPrimerNombre());
        obj.setSegundoNombre(ent.getSegundoNombre());
        obj.setPrimerApellido(ent.getPrimerApellido());
        obj.setSegundoApellido(ent.getSegundoApellido());
        obj.setCodSexo(ent.getCodSexo());
        obj.setFechaAuto(ent.getFechaAuto());
        obj.setFechaNacimiento(ent.getFechaNacimiento());
        obj.setFechaGestion(ent.getFechaGestion());
        obj.setFechaFallo(ent.getFechaFallo());
        obj.setFechaIncidente(ent.getFechaIncidente());
        obj.setFechaPrescripcion(ent.getFechaPrescripcion());
        obj.setMunicipio(ent.getMunicipio());
        obj.setRegion(ent.getRegion());
        obj.setCobertura(ent.getCobertura());
        obj.setPrioridad(ent.getPrioridad());
        obj.setRazonSocialIpsOrigen(ent.getRazonSocialIpsOrigen());
        obj.setMunicipioIpsOrigen(ent.getMunicipioIpsOrigen());
        obj.setRegionIpsOrigen(ent.getRegionIpsOrigen());
        obj.setRazonSocialIpsAsignada(ent.getRazonSocialIpsAsignada());
        obj.setMunicipioIpsAsignada(ent.getMunicipioIpsAsignada());
        obj.setRegionIpsAsignada(ent.getRegionIpsAsignada());
        obj.setCodDx(ent.getCodDx());
        obj.setTecnologia(ent.getTecnologia());
        obj.setCostoTotal(ent.getCostoTotal());
        obj.setCantidadServicios(ent.getCantidadServicios());
        obj.setCorreosEnviadosGestion(ent.getCorreosEnviadosGestion());
        obj.setTutelaIntegra(ent.getTutelaIntegra());
        obj.setRedicadoJudicialFallo(ent.getRedicadoJudicialFallo());
        obj.setResumenFallo(ent.getResumenFallo());
        obj.setDiagnostico(ent.getDiagnostico());
        obj.setDxTutela(ent.getDxTutela());
        obj.setNumeroPrescripcionMipres(ent.getNumeroPrescripcionMipres());
        obj.setDetallePrescripcion(ent.getDetallePrescripcion());
        obj.setEntrega(ent.getEntrega());
        obj.setTiempoCubierto(ent.getTiempoCubierto());
        obj.setPrescripcionCubreHasta(ent.getPrescripcionCubreHasta());
        obj.setResumenClinico(ent.getResumenClinico());
        obj.setFechaHoraGestionQf(ent.getFechaHoraGestionQf());
        obj.setIndicacionesInvima(ent.getIndicacionesInvima());
        obj.setArgumentoFinal(ent.getArgumentoFinal());
        obj.setRegistroMipres(ent.getRegistroMipres());
        obj.setFechaHoraGestionMedicoAuditor(ent.getFechaHoraGestionMedicoAuditor());
        obj.setObservaciones(ent.getObservaciones());
        
        if (ent.getIdEvaluador() != null) {
            obj.setEvaluador(new Usuarios(ent.getIdEvaluador()));
        }
        
        if (ent.getEvaluador() != null && ent.getEvaluador().getId() != null) {
            obj.setEvaluador(new Usuarios(ent.getEvaluador().getId()));
        }
        
        if (ent.getIdMedicoAuditor() != null) {
            obj.setMedicoAuditor(new Usuarios(ent.getIdMedicoAuditor()));
        }
        
        if (ent.getMedicoAuditor() != null && ent.getMedicoAuditor().getId() != null) {
            obj.setMedicoAuditor(new Usuarios(ent.getMedicoAuditor().getId()));
        }

        if (ent.getIdGestor() != null) {
            obj.setGestor(new Usuarios(ent.getIdGestor()));
        }
        
        if (ent.getGestor() != null && ent.getGestor().getId() != null) {
            obj.setGestor(new Usuarios(ent.getGestor().getId()));
        }

        if (ent.getIdEstado() > 0) {
            obj.setControlGestion(new Maestros(ent.getIdEstado()));
        }

        if (ent.getIdGrupoRiesgo() > 0) {
            obj.setGrupoRiesgo(new Maestros(ent.getIdGrupoRiesgo()));
        }

        if (ent.getIdAmbito() > 0) {
            obj.setAmbito(new Maestros(ent.getIdAmbito()));
        }

        if (ent.getIdTecnologiaCubirtaFallo() > 0) {
            obj.setTecnologiaCubiertaFallo(new Maestros(ent.getIdTecnologiaCubirtaFallo()));
        }

        if (ent.getIdFalloPlataforma() > 0) {
            obj.setFalloPlataforma(new Maestros(ent.getIdFalloPlataforma()));
        }

        if (ent.getIdEstadoTecnologiaFallo() > 0) {
            obj.setEstadoTecnologiaFallo(new Maestros(ent.getIdEstadoTecnologiaFallo()));
        }

        if (ent.getIdDecisionEvaluadorIntegra() > 0) {
            obj.setDecisionEvaluadorIntegra(new Maestros(ent.getIdDecisionEvaluadorIntegra()));
        }

        if (ent.getIdTecnologiaSolicitada() > 0) {
            obj.setTecnologiaSolicitada(new Maestros(ent.getIdTecnologiaSolicitada()));
        }

        if (ent.getIdPrescripcionFormula() > 0) {
            obj.setPrescripcionFormula(new Maestros(ent.getIdPrescripcionFormula()));
        }
        
        if (ent.getIdDecisionRecobro() > 0) {
            obj.setDecisionRecobro(new Maestros(ent.getIdDecisionRecobro()));
        }

        
        return obj;
    }
    
    private void asignarPermisoEdicionRegistro(ParamConsulta paramConsulta, RecobroTutela recobroTutela) {
        Integer idUsuarioEdicion = (Integer) paramConsulta.getFiltros().get("IdUsuarioPerfilarEdicion");
        if (idUsuarioEdicion != null) {
            boolean esEditableRegistro = false;
            if (Objects.equals(recobroTutela.getEvaluador().getId(), idUsuarioEdicion)
                    || Objects.equals(recobroTutela.getMedicoAuditor().getId(), idUsuarioEdicion)
                    || Objects.equals(recobroTutela.getGestor().getId(), idUsuarioEdicion)) {
                esEditableRegistro = true;
            }
            recobroTutela.setEsEditableRegistro(esEditableRegistro);
        }
    }

}
