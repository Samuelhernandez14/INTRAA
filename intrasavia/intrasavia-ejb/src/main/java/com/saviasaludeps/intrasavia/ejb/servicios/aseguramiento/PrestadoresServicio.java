/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadores;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PrestadoresRemoto;
import java.util.HashMap;
import javax.persistence.Query;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(PrestadoresRemoto.class)
public class PrestadoresServicio extends GenericoServicio implements PrestadoresRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        int i=0;
        try {
            String strQuery = "SELECT COUNT(p) FROM CntPrestadores p ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "codigoMinSalud":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.codigoMinSalud LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "tipoDocumento":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.tipoDocumento LIKE '%" + e.getValue() + "%' ";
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
    public List<CntPrestadores> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<CntPrestadores> listResult = new ArrayList();
        int i = 0;
        try {
            String strQuery = "FROM CntPrestadores p ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "codigoMinSalud":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.codigoMinSalud LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "tipoDocumento":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.tipoDocumento LIKE '%" + e.getValue() + "%' ";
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
            List<com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    //.setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores per : list) {
                listResult.add(castEntidadNegocio(per));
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
    public CntPrestadores consultar(int id) throws Exception {
        CntPrestadores objRes = null;
        try {
            objRes = castEntidadNegocio((com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores) getEntityManager().find(com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores.class, id));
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
    public int insertar(CntPrestadores obj) throws Exception {
        int _id = 0;
        try {
            _id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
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
    public void actualizar(CntPrestadores obj) throws Exception {
        try {
            getEntityManager().merge(castNegocioEntidad(obj));
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public CntPrestadores eliminar(int id) throws Exception {
        CntPrestadores obj = null;
        try {
            com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores ent = getEntityManager().find(com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores.class, id);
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
    public List<CntPrestadores> consultarTodos() throws Exception {
        List<CntPrestadores> listResult = new ArrayList();
        try {
            String strQuery = "FROM CntPrestadores p "
                    + "ORDER BY p.id ";
            List<com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores per : list) {
                listResult.add(castEntidadNegocio(per));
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

    public static CntPrestadores castEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores per) {
        CntPrestadores obj = new CntPrestadores();
        obj.setId(per.getId());
        obj.setCodigoMinSalud(per.getCodigoMinSalud());
        obj.setTipoDocumento(per.getTipoDocumento());
        obj.setIdnumeroDocumento(per.getIdnumeroDocumento());
        obj.setDigitoDeVerificacion(per.getDigitoDeVerificacion());
        obj.setNombreRazonSocial(per.getNombreRazonSocial());
        obj.setNaturalezaJuridicaId(per.getNaturalezaJuridicaId());
        obj.setPrefijo(per.getPrefijo());
        obj.setClasePrestadorId(per.getClasePrestadorId());
        obj.setCategoriaPrestador(per.getCategoriaPrestador());
        obj.setNivelAtencion(per.getNivelAtencion());
        obj.setTipDocumentoRepresentante(per.getTipDocumentoRepresentante());
        obj.setIdnumeroDocumentoRepresentante(per.getIdnumeroDocumentoRepresentante());
        obj.setDescTipoDocumento(per.getDescTipoDocumento());
        obj.setNaturalezaJuridicaId(per.getNaturalezaJuridicaId());
        obj.setDescClasePrestadorId(per.getDescClasePrestadorId());
        obj.setDescNivelAtencion(per.getDescNivelAtencion());
        obj.setDescCategoriaPrestador(per.getDescCategoriaPrestador());
        obj.setDescTipDocumentoRepresentante(per.getDescTipDocumentoRepresentante());
        obj.setNombreRepresentanteLegal(per.getNombreRepresentanteLegal());
        return obj;
    }

    public static com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores castNegocioEntidad(CntPrestadores obj) {
        com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores per = new com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores();
        per.setId(obj.getId());
        per.setId(obj.getId());
        per.setCodigoMinSalud(obj.getCodigoMinSalud());
        per.setTipoDocumento(obj.getTipoDocumento());
        per.setIdnumeroDocumento(obj.getIdnumeroDocumento());
        per.setDigitoDeVerificacion(obj.getDigitoDeVerificacion());
        per.setNombreRazonSocial(obj.getNombreRazonSocial());
        per.setNaturalezaJuridicaId(obj.getNaturalezaJuridicaId());
        per.setPrefijo(obj.getPrefijo());
        per.setClasePrestadorId(obj.getClasePrestadorId());
        per.setCategoriaPrestador(obj.getCategoriaPrestador());
        per.setNivelAtencion(obj.getNivelAtencion());
        per.setTipDocumentoRepresentante(obj.getTipDocumentoRepresentante());
        per.setIdnumeroDocumentoRepresentante(obj.getIdnumeroDocumentoRepresentante());
        per.setDescTipoDocumento(obj.getDescTipoDocumento());
        per.setNaturalezaJuridicaId(obj.getNaturalezaJuridicaId());
        per.setDescClasePrestadorId(obj.getDescClasePrestadorId());
        per.setDescNivelAtencion(obj.getDescNivelAtencion());
        per.setDescCategoriaPrestador(obj.getDescCategoriaPrestador());
        per.setDescTipDocumentoRepresentante(obj.getDescTipDocumentoRepresentante());
        per.setNombreRepresentanteLegal(obj.getNombreRepresentanteLegal());
        return per;
    }
    
    //funciones utliidad
    
    public String retornarConector(int i) {
        if (i == 0) {
            return "WHERE ";
        } else {
            return "AND ";
        }
    }

    @Override
    public List<CntPrestadorSedes> consultarListaSedes(String divipola) throws java.lang.Exception {
        List<CntPrestadorSedes> listResult = new ArrayList();
        int i = 0;
        try {
            String strQuery = "FROM CntPrestadorSedes p "
                 + " WHERE p.municipioDivipola = '" + divipola + "' "
                 + " AND p.estadoSede = 'ACTIVO' "
                 + " AND p.nivelAtencion = 1"
                 + " ORDER BY p.id ";
            List<com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes> list = getEntityManager().createQuery(strQuery).getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes per : list) {
                listResult.add(castPrestadorSedesEntidadNegocio(per));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }
    
    @Override
    public HashMap<String, CntPrestadorSedes> consultarHashSedesPorId(String divipola) throws Exception {
        HashMap<String, CntPrestadorSedes> hashResult = new HashMap();
        String strQuery = "FROM CntPrestadorSedes p "
                                 + " WHERE p.municipioDivipola = '" + divipola + "' "
                                 + " AND p.estadoSede LIKE 'ACTIVO'"
                                 + " ORDER BY p.id ";
        try {
            Query query = getEntityManager().createQuery(strQuery);
            List<com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes> list = query.getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes per : list) {
                CntPrestadorSedes obj = castPrestadorSedesEntidadNegocio(per);
                hashResult.put(obj.getId().toString(), obj);
            }
        } catch (NoResultException e) {
            hashResult = new HashMap();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return hashResult;
    }
    
    public CntPrestadorSedes castPrestadorSedesEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes per) {
        CntPrestadorSedes obj = new CntPrestadorSedes();
        obj.setId(per.getId());
        obj.setMunicipioDivipola(per.getMunicipioDivipola());
        obj.setCodigoPrestador(per.getCodigoPrestador());
        obj.setDireccion(per.getDireccion());
        obj.setNombreSede(per.getNombreSede());
        obj.setCodigoSede(per.getCodigoSede());
        obj.setCodigoHabilitacionSede(per.getCodigoHabilitacionSede());
        obj.setZonaPrecedencia(per.getZonaPrecedencia());
        obj.setEstadoSede(per.getEstadoSede());
        obj.setNivelAtencion(per.getNivelAtencion());
        obj.setClasePrestador(per.getClasePrestador());
        obj.setDescMunicipio(per.getDescMunicipio());
        obj.setDescDepartamento(per.getDescDepartamento());
        obj.setDescZonaPrecedencia(per.getDescZonaPrecedencia());
        obj.setDescEstadoSede(per.getDescEstadoSede());
        obj.setDescNivelAtencion(per.getDescNivelAtencion());
        obj.setDescClasePrestador(per.getDescClasePrestador());
        obj.setFax(per.getFax());
        obj.setTelefonoCitas(per.getTelefonoCitas());
        obj.setCorreoElectronico(per.getCorreoElectronico());
        obj.setTelefonoAdministrativo(per.getTelefonoAdministrativo());
        if (per.getCntPrestadoresId() != null) {
            obj.setPrestadoresId(new CntPrestadores(per.getCntPrestadoresId().getId()));
        }
        return obj;
    }
    
    public com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes castPrestadorSedesNegocioEntidad(CntPrestadorSedes obj) {
        com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes per = new com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes();
        per.setId(obj.getId());
        per.setMunicipioDivipola(obj.getMunicipioDivipola());
        per.setCodigoPrestador(obj.getCodigoPrestador());
        per.setDireccion(obj.getDireccion());
        per.setNombreSede(obj.getNombreSede());
        per.setCodigoSede(obj.getCodigoSede());
        per.setCodigoHabilitacionSede(obj.getCodigoHabilitacionSede());
        per.setZonaPrecedencia(obj.getZonaPrecedencia());
        per.setEstadoSede(obj.getEstadoSede());
        per.setNivelAtencion(obj.getNivelAtencion());
        per.setClasePrestador(obj.getClasePrestador());
        per.setDescMunicipio(obj.getDescMunicipio());
        per.setDescDepartamento(obj.getDescDepartamento());
        per.setDescZonaPrecedencia(obj.getDescZonaPrecedencia());
        per.setDescEstadoSede(obj.getDescEstadoSede());
        per.setDescNivelAtencion(obj.getDescNivelAtencion());
        per.setDescClasePrestador(obj.getDescClasePrestador());
        per.setFax(obj.getFax());
        per.setTelefonoCitas(obj.getTelefonoCitas());
        per.setCorreoElectronico(obj.getCorreoElectronico());
        per.setTelefonoAdministrativo(obj.getTelefonoAdministrativo());
        if (obj.getPrestadoresId() != null) {
            per.setCntPrestadoresId(new com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadores(obj.getPrestadoresId().getId()));
        }
        return per;
    }

}
