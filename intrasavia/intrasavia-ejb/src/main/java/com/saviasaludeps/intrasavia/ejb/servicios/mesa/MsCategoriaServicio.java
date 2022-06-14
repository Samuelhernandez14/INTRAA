/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.mesa;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.mesa.MsCategoria;
import com.saviasaludeps.intrasavia.dominio.mesa.MsServicio;
import com.saviasaludeps.intrasavia.ejb.entidades.MsCategorias;
import com.saviasaludeps.intrasavia.ejb.entidades.MsServicios;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.mesa.MsCategoriaRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import org.hibernate.Query;
import org.hibernate.Session;

/**
 *
 * @author sgiraldov
 */
@Stateless
@Remote(MsCategoriaRemoto.class)
public class MsCategoriaServicio extends GenericoServicio implements MsCategoriaRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cantidad = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM MsCategorias p "
                    + "WHERE 1 = 1";
            if(paramConsulta.getFiltros() != null){
                for(Map.Entry e : paramConsulta.getFiltros().entrySet()){
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = " + e.getValue() + " ";
                            break;
                        case "msServicioId.nombre":
                            strQuery += "AND p.msServicioId.nombre LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "nombre":
                            strQuery += "AND p.nombre LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "descripcion":
                            strQuery += "AND p.descripcion LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "activo":
                            strQuery += "AND p.activo = " + e.getValue() + " ";
                            break;
                    }
                }
            }            
            cantidad = (int) (long) getEntityManager().createQuery(strQuery).getSingleResult();
        } catch (NoResultException e){
            cantidad = 0;
        }catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally{
            cerrarEntityManager();
        }
        return cantidad;
    }

    @Override
    public List<MsCategoria> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<MsCategoria> listaResultados = new ArrayList();
        try {
            String strQuery = "FROM MsCategorias p "
                    + "WHERE 1 = 1";
            if(paramConsulta.getFiltros() != null){
                for(Map.Entry e : paramConsulta.getFiltros().entrySet()){
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = " + e.getValue() + " ";
                            break;
                        case "msServicioId.nombre":
                            strQuery += "AND p.msServicioId.nombre LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "nombre":
                            strQuery += "AND p.nombre LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "descripcion":
                            strQuery += "AND p.descripcion LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "activo":
                            strQuery += "AND p.activo = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null){
                strQuery += "p." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "p.id DESC";
            }
            
            List<MsCategorias> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (MsCategorias anexo3Afiliado : list){
                listaResultados.add(castEntidadNegocio(anexo3Afiliado));
            }
        } catch (NoResultException e){
            listaResultados = new ArrayList();
        }catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally{
            cerrarEntityManager();
        }
        return listaResultados;
    }

    @Override
    public MsCategoria consultar(int id) throws Exception {
        MsCategoria objRes = null;
        try {
            objRes = castEntidadNegocio((MsCategorias) getEntityManager().find(MsCategorias.class, id));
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
    public int insertar(MsCategoria obj) throws Exception {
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
    public void actualizar(MsCategoria obj) throws Exception {
        try {
            Session session = getEntityManager().unwrap(Session.class);
            String strQuery = "UPDATE MsCategorias a SET ";
            strQuery += "a.msServiciosId.id = :msServiciosId ,";
            strQuery += "a.nombre = :nombre ,";
            strQuery += "a.descripcion = :descripcion ,";
            strQuery += "a.activo = :activo ,";
            strQuery += "a.usuarioCrea = :usuarioCrea ,";
            strQuery += "a.fechaHoraCrea = :fechaHoraCrea ,";
            strQuery += "a.terminalCrea = :terminalCrea ,";
            strQuery += "a.usuarioModifica = :usuarioModifica ,";
            strQuery += "a.fechaHoraModifica = :fechaHoraModifica ,";
            strQuery += "a.terminalModifica = :terminalModifica ";
            strQuery += " WHERE a.id = :id ";            
            Query query = session.createQuery(strQuery);
            query.setParameter("msServiciosId", obj.getMsServicioId().getId());
            query.setParameter("nombre", obj.getNombre());
            query.setParameter("descripcion", obj.getDescripcion());
            query.setParameter("activo", obj.isActivo());
            query.setParameter("usuarioCrea", obj.getUsuarioCrea());
            query.setParameter("fechaHoraCrea", obj.getFechaHoraCrea());
            query.setParameter("terminalCrea", obj.getTerminalCrea());
            query.setParameter("usuarioModifica", obj.getUsuarioModifica());
            query.setParameter("fechaHoraModifica", obj.getFechaHoraModifica());
            query.setParameter("terminalModifica", obj.getTerminalModifica());
            query.setParameter("id", obj.getId());
            query.executeUpdate();
        } catch (NoResultException e) {
            Exception(ACTUALIZAR, e);
        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public MsCategoria eliminar(int id) throws Exception {
        MsCategoria obj = null;
        try {
            MsCategorias ent = getEntityManager().find(MsCategorias.class, id);
            if (ent != null){
                obj = castEntidadNegocio(ent);
                getEntityManager().remove(ent);
            }        
        } catch (NoResultException e) {
            Exception(ACTUALIZAR, e);
        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
        return obj;
    }
    
    private MsCategoria castEntidadNegocio(MsCategorias entidad) {
        MsCategoria negocio = new MsCategoria();
        negocio.setId(entidad.getId());
        negocio.setMsServicioId(new MsServicio(entidad.getMsServiciosId().getId()));
        negocio.setNombre(entidad.getNombre());
        negocio.setDescripcion(entidad.getDescripcion());
        negocio.setActivo(entidad.getActivo());
        //Auditoria
        negocio.setTerminalCrea(entidad.getTerminalCrea());
        negocio.setFechaHoraCrea(entidad.getFechaHoraCrea());
        negocio.setUsuarioCrea(entidad.getUsuarioCrea());
        negocio.setTerminalModifica(entidad.getTerminalModifica());
        negocio.setFechaHoraModifica(entidad.getFechaHoraModifica());
        negocio.setUsuarioModifica(entidad.getUsuarioModifica());
        return negocio;
    }
    
    private MsCategorias castNegocioEntidad(MsCategoria negocio) {
        MsCategorias entidad = new MsCategorias();
        entidad.setId(negocio.getId());
        entidad.setMsServiciosId(new MsServicios(negocio.getMsServicioId().getId()));
        entidad.setNombre(negocio.getNombre());
        entidad.setDescripcion(negocio.getDescripcion());
        entidad.setActivo(negocio.isActivo());
        //Auditoria
        entidad.setTerminalCrea(negocio.getTerminalCrea());
        entidad.setFechaHoraCrea(negocio.getFechaHoraCrea());
        entidad.setUsuarioCrea(negocio.getUsuarioCrea());
        entidad.setTerminalModifica(negocio.getTerminalModifica());
        entidad.setFechaHoraModifica(negocio.getFechaHoraModifica());
        entidad.setUsuarioModifica(negocio.getUsuarioModifica());
        return entidad;
    }
    
}
