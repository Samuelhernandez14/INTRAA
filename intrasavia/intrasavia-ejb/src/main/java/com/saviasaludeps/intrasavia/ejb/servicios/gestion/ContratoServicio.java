/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.gestion;

import com.saviasaludeps.intrasavia.dominio.administracion.GnEmpresa;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.contrato.ContratoAdjunto;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.ejb.entidades.GnEmpresas;
import com.saviasaludeps.intrasavia.ejb.entidades.IntPersonas;
import com.saviasaludeps.intrasavia.ejb.entidades.IntProveedores;
import com.saviasaludeps.intrasavia.ejb.entidades.PcContratos;
import com.saviasaludeps.intrasavia.ejb.entidades.PcContratoAdjuntos;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.gestion.ContratoRemoto;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(ContratoRemoto.class)
@Local(ContratoLocal.class)
public class ContratoServicio extends GenericoServicio implements ContratoLocal, ContratoRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(c) FROM PcContratos c "
                    + "WHERE c.gnEmpresasId.id = :gnEmpresasId ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numero":
                            strQuery += "AND c.numero LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "estado":
                            strQuery += "AND c.estado = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            strQuery += "AND c.personasId.id = " + e.getValue() + " ";
                            break;
                        case "proveedor.id":
                            strQuery += "AND c.proveedoresId.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .setParameter("gnEmpresasId", paramConsulta.getEmpresaId())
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
    public List<Contrato> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Contrato> listResult = new ArrayList();
        try {
            String strQuery = "FROM PcContratos c "
                    + "WHERE c.gnEmpresasId.id = :gnEmpresasId ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numero":
                            strQuery += "AND c.numero LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "estado":
                            strQuery += "AND c.estado = " + e.getValue() + " ";
                            break;
                        case "persona.id":
                            strQuery += "AND c.personasId.id = " + e.getValue() + " ";
                            break;
                        case "proveedor.id":
                            strQuery += "AND c.proveedoresId.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "c." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "c.fechaInicio DESC";
            }
            List<PcContratos> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("gnEmpresasId", paramConsulta.getEmpresaId())
                    .getResultList();
            for (PcContratos per : list) {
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
    public Contrato consultar(int id) throws Exception {
        Contrato objRes = null;
        try {
            objRes = castEntidadNegocio((PcContratos) getEntityManager().find(PcContratos.class, id));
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
    public int insertar(Contrato obj) throws Exception {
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
    public void actualizar(Contrato obj) throws Exception {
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
    public Contrato eliminar(int id) throws Exception {
        Contrato obj = null;
        try {
            PcContratos ent = getEntityManager().find(PcContratos.class, id);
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
    public List<Contrato> consultarTodos(int empresaId) throws Exception {
        List<Contrato> listResult = new ArrayList();
        try {
            String strQuery = "FROM PcContratos c "
                    + "WHERE c.empresasId.id = :empresa_id "
                    + "ORDER BY c.fechaHoraCrea DESC";
            List<PcContratos> list = getEntityManager().createQuery(strQuery)
                    .setParameter("empresa_id", empresaId)
                    .getResultList();
            for (PcContratos per : list) {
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

    public static Contrato castEntidadNegocio(PcContratos per) {
        Contrato obj = new Contrato();
        obj.setId(per.getId());
        obj.setEmpresa(new GnEmpresa(per.getGnEmpresasId().getId()));
        obj.setProveedor(new Proveedor(per.getIntProveedoresId().getId(), per.getIntProveedoresId().getRazonSocial(), per.getIntProveedoresId().getNombreComercial()));
        obj.setPersona(new Persona(per.getIntPersonasId().getId(), per.getIntPersonasId().getNombreCompleto()));
        obj.setNumero(per.getNumero());
        obj.setTipoContrato(per.getTipoContrato());
        obj.setObjeto(per.getObjeto());
        obj.setFechaInicio(per.getFechaInicio());
        obj.setFechaFin(per.getFechaFin());
        obj.setValorTotal(per.getValorTotal().doubleValue());
        obj.setDescripcion(per.getDescripcion());
        obj.setEstado(per.getEstado());
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static PcContratos castNegocioEntidad(Contrato obj) {
        PcContratos per = new PcContratos();
        per.setId(obj.getId());
        per.setGnEmpresasId(new GnEmpresas(obj.getEmpresa().getId()));
        per.setIntProveedoresId(new IntProveedores(obj.getProveedor().getId()));
        per.setIntPersonasId(new IntPersonas(obj.getPersona().getId()));
        per.setNumero(obj.getNumero());
        per.setTipoContrato(obj.getTipoContrato());
        per.setObjeto(obj.getObjeto());
        per.setFechaInicio(obj.getFechaInicio());
        per.setFechaFin(obj.getFechaFin());
        per.setValorTotal(new BigDecimal(obj.getValorTotal()));
        per.setDescripcion(obj.getDescripcion());
        per.setEstado(obj.getEstado());
        //Auditoria
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        return per;
    }
    
    @Override
    public List<ContratoAdjunto> consultarContratoAdjuntos(int pcContratosId) throws Exception {
        List<ContratoAdjunto> listResult = new ArrayList<>();
        
        try {
        String strQuery = "SELECT ca FROM PcContratoAdjuntos ca "
                    + "WHERE ca.pcContratosId.id = :id "
                    + "ORDER BY ca.fechaHoraCrea ";
        
        List<PcContratoAdjuntos> contratoAdjuntos = getEntityManager().createQuery(strQuery)
                .setParameter("id", pcContratosId)
                .getResultList();
        
            for (PcContratoAdjuntos pcContratoAdjuntos : contratoAdjuntos) {
                listResult.add(castEntidadNegocioAdjunto(pcContratoAdjuntos));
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
    
    public static ContratoAdjunto castEntidadNegocioAdjunto(PcContratoAdjuntos pcContratoAdjuntos) {
        ContratoAdjunto contratoAdjuntos = new ContratoAdjunto();
        
        contratoAdjuntos.setId(pcContratoAdjuntos.getId());
        contratoAdjuntos.setContrato(new Contrato(pcContratoAdjuntos.getId()));
        contratoAdjuntos.setTipoAdjunto(pcContratoAdjuntos.getTipoAdjunto());
        contratoAdjuntos.setAdjunto(pcContratoAdjuntos.getAdjunto());
        String nombreArchivo = new File(pcContratoAdjuntos.getAdjunto()).getName();
        contratoAdjuntos.setNombreAdjunto(nombreArchivo);
        //Auditoria
        contratoAdjuntos.setUsuarioCrea(pcContratoAdjuntos.getUsuarioCrea());
        contratoAdjuntos.setTerminalCrea(pcContratoAdjuntos.getTerminalCrea());
        contratoAdjuntos.setFechaHoraCrea(pcContratoAdjuntos.getFechaHoraCrea());       
        
        return contratoAdjuntos;
    } 

    
    @Override
    public int insertarContratoAdjunto(ContratoAdjunto obj) throws Exception {
        int _id = 0;
        
        try {
            _id = (int) getEntityManager().merge(castNegocioEntidadAdjunto(obj)).getId();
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
    
    
    public static PcContratoAdjuntos castNegocioEntidadAdjunto(ContratoAdjunto contratoAdjunto) {
        PcContratoAdjuntos pcContratoAdjuntos = new PcContratoAdjuntos();
        
        pcContratoAdjuntos.setTipoAdjunto(contratoAdjunto.getTipoAdjunto());
        pcContratoAdjuntos.setPcContratosId(new PcContratos(contratoAdjunto.getContrato().getId()));
        pcContratoAdjuntos.setAdjunto(contratoAdjunto.getAdjunto());
        //Auditoria
        pcContratoAdjuntos.setUsuarioCrea(contratoAdjunto.getUsuarioCrea());
        pcContratoAdjuntos.setTerminalCrea(contratoAdjunto.getTerminalCrea());
        pcContratoAdjuntos.setFechaHoraCrea(contratoAdjunto.getFechaHoraCrea());
        
        return pcContratoAdjuntos;
    }
    
    @Override
    public ContratoAdjunto eliminarContratoAdjunto(int id) throws Exception {
        ContratoAdjunto obj = null;
        try {
            PcContratoAdjuntos ent = getEntityManager().find(PcContratoAdjuntos.class, id);
            if (ent != null) {
                obj = castEntidadNegocioAdjunto(ent);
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
}
