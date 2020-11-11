/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.especial;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.especial.PePrograma;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.PeProgramas;
import com.saviasaludeps.intrasavia.ejb.entidades.Usuarios;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.especial.PeProgramaRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author Jaime Andres Olarte
 */
@Stateless
@Remote(PeProgramaRemoto.class)
@Local(PeProgramaLocal.class)
public class PeProgramaServicio extends GenericoServicio implements PeProgramaLocal, PeProgramaRemoto {
    
    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM PeProgramas p "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = '" + (String) e.getValue() + "' ";
                            break;
                        case "codigoPrograma":
                            strQuery += "AND p.codigoPrograma = '" + (String) e.getValue() + "' ";
                            break;
                        case "descripcionPrograma":
                            strQuery += "AND p.descripcionPrograma = '" + (String) e.getValue() + "' ";
                            break;
                        case "activo":
                            strQuery += "AND p.activo = '" + (String) e.getValue() + "' ";
                            break;
                        case "tipo":
                            strQuery += "AND p.tipo = '" + (String) e.getValue() + "' ";
                            break;
                        case "usuarioCrea":
                            strQuery += "AND p.usuarioCrea = '" + (String) e.getValue() + "' ";
                            break;
                        case "usuariosId.nombre":
                            strQuery += "AND p.usuariosId.nombre LIKE '" + (String) e.getValue() + "%' ";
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
    public List<PePrograma> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<PePrograma> listResult = new ArrayList();
        try {
            String strQuery = "SELECT p FROM PeProgramas p "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = '" + (String) e.getValue() + "' ";
                            break;
                        case "codigoPrograma":
                            strQuery += "AND p.codigoPrograma = '" + (String) e.getValue() + "' ";
                            break;
                        case "descripcionPrograma":
                            strQuery += "AND p.descripcionPrograma = '" + (String) e.getValue() + "' ";
                            break;
                        case "activo":
                            strQuery += "AND p.activo = '" + (String) e.getValue() + "' ";
                            break;
                        case "tipo":
                            strQuery += "AND p.tipo = '" + (String) e.getValue() + "' ";
                            break;
                        case "usuarioCrea":
                            strQuery += "AND p.usuarioCrea = '" + (String) e.getValue() + "' ";
                            break;
                        case "usuariosId.nombre":
                            strQuery += "AND p.usuariosId.nombre LIKE '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "p." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "p.id";
            }
            List<PeProgramas> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (PeProgramas per : list) {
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
    public List<PePrograma> consultarTodos() throws Exception {
        List<PePrograma> listResult = new ArrayList();
        try {
            String strQuery = "SELECT p FROM PeProgramas p ";
            
            List<PeProgramas> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (PeProgramas per : list) {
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
    public PePrograma consultar(int id) throws Exception {
        PePrograma objResult = new PePrograma();
        
        try {
            objResult = castEntidadNegocio((PeProgramas) getEntityManager().find(PeProgramas.class, id));
        } catch (NoResultException e) {
            objResult = null;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        
        return objResult;
    }
    
    @Override
    public PePrograma consultarPorCodigo(String codigoPrograma) throws Exception {
        PePrograma objResult = new PePrograma();
         String strQuery = "SELECT p FROM PeProgramas p WHERE p.codigoPrograma = :codigoPrograma";
         
         try {
         PeProgramas resultado = (PeProgramas) getEntityManager().createQuery(strQuery)
                    .setParameter("codigoPrograma", codigoPrograma)
                    .setMaxResults(1)
                    .getSingleResult();
         
         objResult = castEntidadNegocio(resultado);
         
         } catch (NoResultException e) {
             objResult = null;
         }
        return objResult;
    }
    
    @Override
    public int insertar(PePrograma obj) throws Exception {
        int id = 0;
        try {
            id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(id);
        } catch (NoResultException e) {
            id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return id;
    }
    
    @Override
    public void actualizar(PePrograma obj) throws Exception {
        try {
            String sql = "UPDATE PeProgramas SET codigoPrograma = :codigoPrograma, "
                    + "descripcionPrograma = :descripcionPrograma, "
                    + "tipo = :tipo, "
                    + "activo = :activo, "
                    + "usuarioModifica = :usuarioModifica, "
                    + "terminalModifica = :terminalModifica, "
                    + "fechaHoraModifica = :fechaHoraModifica, "
                    + "usuariosId.id = :usuariosId "
                    + "WHERE id = :id";
            
            Query query = getEntityManager().createQuery(sql);
            query.setParameter("codigoPrograma", obj.getCodigoPrograma());
            query.setParameter("descripcionPrograma", obj.getDescripcionPrograma());
            query.setParameter("tipo", obj.getTipo());
            query.setParameter("activo", obj.isActivo());
            query.setParameter("usuarioModifica", obj.getUsuarioModifica());
            query.setParameter("terminalModifica", obj.getTerminalModifica());
            query.setParameter("fechaHoraModifica", obj.getFechaHoraModifica());
            query.setParameter("usuariosId", obj.getUsuariosId().getId());
            query.setParameter("id", obj.getId());
            query.executeUpdate();
        } catch (NoResultException e) {
            
        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public PePrograma eliminar(int id) throws Exception {
        PePrograma obj = null;
        try {
            PeProgramas ent = getEntityManager().find(PeProgramas.class, id);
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
    
    public static PePrograma castEntidadNegocio(PeProgramas ent) {
        PePrograma obj = new PePrograma();
        
        obj.setActivo(ent.getActivo());
        obj.setCodigoPrograma(ent.getCodigoPrograma());
        obj.setDescripcionPrograma(ent.getDescripcionPrograma());
        obj.setFechaHoraCrea(ent.getFechaHoraCrea());
        obj.setFechaHoraModifica(ent.getFechaHoraModifica());
        obj.setId(ent.getId());
        obj.setTerminalCrea(ent.getTerminalCrea());
        obj.setTerminalModifica(ent.getTerminalModifica());
        obj.setTipo(ent.getTipo());
        obj.setUsuarioCrea(ent.getUsuarioCrea());
        obj.setUsuarioModifica(ent.getUsuarioModifica());
        
        if (ent.getUsuariosId() != null) {
            obj.setUsuariosId(new Usuario(ent.getUsuariosId().getId()));
        }
        
        return obj;
    }
    
    public static PeProgramas castNegocioEntidad(PePrograma obj) {
        PeProgramas ent = new PeProgramas();
        
        ent.setActivo(obj.isActivo());
        ent.setCodigoPrograma(obj.getCodigoPrograma());
        ent.setDescripcionPrograma(obj.getDescripcionPrograma());
        ent.setFechaHoraCrea(obj.getFechaHoraCrea());
        ent.setFechaHoraModifica(obj.getFechaHoraModifica());
        ent.setId(obj.getId());
        ent.setTerminalCrea(obj.getTerminalCrea());
        ent.setTerminalModifica(obj.getTerminalModifica());
        ent.setTipo(obj.getTipo());
        ent.setUsuarioCrea(obj.getUsuarioCrea());
        ent.setUsuarioModifica(obj.getUsuarioModifica());        
        
        if (obj.getUsuariosId() != null) {
            ent.setUsuariosId(new Usuarios(obj.getUsuariosId().getId()));
        }
        
        return ent;
    }
}
