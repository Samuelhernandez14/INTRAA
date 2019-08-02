/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.afiliados;

import com.saviasaludeps.intrasavia.historico.ejb.servicios.recobros.*;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.ReConciliacionRecobro;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliado;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliadoDatoAdicional;
import com.saviasaludeps.intrasavia.dominio.historico.MaGrupoEtnico;
import com.saviasaludeps.intrasavia.dominio.historico.MaGrupoPoblacionale;
import com.saviasaludeps.intrasavia.dominio.historico.MaMunicipio;
import com.saviasaludeps.intrasavia.dominio.historico.MaTipoDiscapacidade;
import com.saviasaludeps.intrasavia.dominio.historico.MaTipoDocumento;
import com.saviasaludeps.intrasavia.dominio.historico.ReRecobro;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliados;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.ReConciliacionRecobros;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliados;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.AfAfiliadosDatosAdicionales;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaGruposEtnicos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaGruposPoblacionales;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaMunicipios;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposDiscapacidades;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaTiposDocumentos;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.ReRecobros;
import com.saviasaludeps.intrasavia.negocio.historico.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.historico.RecobroRemoto;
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
                        case "numConciliacion":
                            strQuery += "AND rd.numConciliacion = '" + (String) e.getValue() + "' ";
                            break;
                        case "reConciliacionRecobro.razonSocial":
                            strQuery += "AND rd.idReConciliacionRecobro.razonSocial LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numRadica":
                            strQuery += "AND rd.numRadica LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numFactura":
                            strQuery += "AND rd.numFactura LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "reConciliacionRecobro.nomUsuario":
                            strQuery += "AND rd.idReConciliacionRecobro.nomUsuario = " + (String) e.getValue() + " ";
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
                        case "numConciliacion":
                            strQuery += "AND rd.numConciliacion = '" + (String) e.getValue() + "' ";
                            break;
                        case "reConciliacionRecobro.razonSocial":
                            strQuery += "AND rd.idReConciliacionRecobro.razonSocial LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numRadica":
                            strQuery += "AND rd.numRadica LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numFactura":
                            strQuery += "AND rd.numFactura LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "reConciliacionRecobro.nomUsuario":
                            strQuery += "AND rd.idReConciliacionRecobro.nomUsuario = " + (String) e.getValue() + " ";
                            break;
                    }
                }
            }
            //strQuery += "ORDER BY rd.numConciliacion DESC ";
            List<AfAfiliados> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (AfAfiliados afiliados : list) {
                listResult.add(castEntidadNegocio(afiliados));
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
            objRes = castEntidadNegocio((AfAfiliados) getEntityManager().find(AfAfiliados.class, id));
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
        obj.setAfAfiliadosDatoAdicional(castEntidadNegocio(ent.getAfAfiliadosDatosAdicionalesList()));
        
        return obj;
    }
    
    public static MaGrupoEtnico castEntidadNegocio(MaGruposEtnicos ent) {
        MaGrupoEtnico obj = new MaGrupoEtnico();
        obj.setId(ent.getIdGrupoEtnico());
        obj.setCodGrupoEtnico(ent.getCodGrupoEtnico());
        obj.setNomGrupoEtnico(ent.getNomGrupoEtnico());
        return obj;
    }
    public static MaGrupoPoblacionale castEntidadNegocio(MaGruposPoblacionales ent) {
        MaGrupoPoblacionale obj = new MaGrupoPoblacionale();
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
    public static MaTipoDiscapacidade castEntidadNegocio(MaTiposDiscapacidades ent) {
        MaTipoDiscapacidade obj = new MaTipoDiscapacidade();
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
    
    
    public static AfAfiliadoDatoAdicional castEntidadNegocio(List<AfAfiliadosDatosAdicionales> entList) {
        AfAfiliadoDatoAdicional obj = new AfAfiliadoDatoAdicional();
        if(entList.size() > 0){
            AfAfiliadosDatosAdicionales ent = entList.get(0);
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
        }
        
        return obj;
    }
    public static AfAfiliados castNegocioEntidad(AfAfiliado obj) {
        AfAfiliados per = new AfAfiliados();
        return per;
    }
}
