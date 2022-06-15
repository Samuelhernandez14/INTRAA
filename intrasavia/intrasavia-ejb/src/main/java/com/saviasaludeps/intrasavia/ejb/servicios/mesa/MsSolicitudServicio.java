/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.mesa;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.interno.IntPersona;
import com.saviasaludeps.intrasavia.dominio.mesa.MsCategoria;
import com.saviasaludeps.intrasavia.dominio.mesa.MsServicio;
import com.saviasaludeps.intrasavia.dominio.mesa.MsSolicitud;
import com.saviasaludeps.intrasavia.ejb.entidades.GnUsuarios;
import com.saviasaludeps.intrasavia.ejb.entidades.IntPersonas;
import com.saviasaludeps.intrasavia.ejb.entidades.MsCategorias;
import com.saviasaludeps.intrasavia.ejb.entidades.MsServicios;
import com.saviasaludeps.intrasavia.ejb.entidades.MsSolicitudes;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.mesa.MsSolicitudRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import org.hibernate.Session;
import org.hibernate.query.Query;

/**
 *
 * @author sgiraldov
 */
@Stateless
@Remote(MsSolicitudRemoto.class)
public class MsSolicitudServicio extends GenericoServicio implements MsSolicitudRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cantidad = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM MsSolicitudes p "
                    + "WHERE 1 = 1";
            if(paramConsulta.getFiltros() != null){
                for(Map.Entry e : paramConsulta.getFiltros().entrySet()){
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = " + e.getValue() + " ";
                            break;
                        case "intPersonasIdSolicita.nombreCompleto":
                            strQuery += "AND p.intPersonasIdSolicita.nombreCompleto LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "gnUsuariosIdResponsable.nombre":
                            strQuery += "AND p.gnUsuariosidResponsable.nombre LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "msServiciosId.id":
                            strQuery += "AND p.msServiciosId.id = " + e.getValue() + " ";
                            break;
                        case "msCategoriasId":
                            strQuery += "AND p.msCategoriasId.id = " + e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND p.nombre LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "descripcion":
                            strQuery += "AND p.descripcion LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "maeEstadoId":
                            strQuery += "AND p.maeEstadoId = " + e.getValue() +  " ";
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
    public List<MsSolicitud> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<MsSolicitud> listaResultados = new ArrayList();
        try {
            String strQuery = "FROM MsSolicitudes p "
                    + "WHERE 1 = 1";
            if(paramConsulta.getFiltros() != null){
                for(Map.Entry e : paramConsulta.getFiltros().entrySet()){
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = " + e.getValue() + " ";
                            break;
                        case "intPersonasIdSolicita.nombreCompleto":
                            strQuery += "AND p.intPersonasIdSolicita.nombreCompleto LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "gnUsuariosIdResponsable.nombre":
                            strQuery += "AND p.gnUsuariosidResponsable.nombre LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "msServiciosId.id":
                            strQuery += "AND p.msServiciosId.id = " + e.getValue() + " ";
                            break;
                        case "msCategoriasId":
                            strQuery += "AND p.msCategoriasId.id = " + e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND p.nombre LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "descripcion":
                            strQuery += "AND p.descripcion LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "maeEstadoId":
                            strQuery += "AND p.maeEstadoId = " + e.getValue() +  " ";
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
            
            List<MsSolicitudes> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (MsSolicitudes solicitud : list){
                listaResultados.add(castEntidadNegocio(solicitud));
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
    public MsSolicitud consultar(int id) throws Exception {
        MsSolicitud objRes = null;
        try {
            objRes = castEntidadNegocio((MsSolicitudes) getEntityManager().find(MsSolicitudes.class, id));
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
    public int insertar(MsSolicitud obj) throws Exception {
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
    public void actualizar(MsSolicitud obj) throws Exception {
        try {
            Session session = getEntityManager().unwrap(Session.class);
            String strQuery = "UPDATE MsSolicitudes a SET ";
            strQuery += "a.intPersonasIdSolicita.id = :intPersonasIdSolicita ,";
            strQuery += "a.correoElectronico = :correoElectronico ,";
            strQuery += "a.gnUsuariosIdResponsable.id = :gnUsuariosIdResponsable ,";
            if (obj.getMsServicioId() != null) {
                strQuery += "a.msServiciosId.id = :msServiciosId ,";
            }
            if (obj.getMsCategoriaId() != null) {
                strQuery += "a.msCategoriasId.id = :msCategoriasId ,";
            }
            strQuery += "a.nombre = :nombre ,";
            strQuery += "a.descripcion = :descripcion ,";
            strQuery += "a.maeEstadoId = :maeEstadoId ,";
            strQuery += "a.maeEstadoCodigo = :maeEstadoCodigo ,";
            strQuery += "a.maeEstadoValor = :maeEstadoValor ,";
            strQuery += "a.usuarioCrea = :usuarioCrea ,";
            strQuery += "a.fechaHoraCrea = :fechaHoraCrea ,";
            strQuery += "a.terminalCrea = :terminalCrea ,";
            strQuery += "a.usuarioModifica = :usuarioModifica ,";
            strQuery += "a.fechaHoraModifica = :fechaHoraModifica ,";
            strQuery += "a.terminalModifica = :terminalModifica ";
            strQuery += " WHERE a.id = :id ";            
            Query query = session.createQuery(strQuery);
            query.setParameter("intPersonasIdSolicita", obj.getIntPersonaIdSolicita().getId());
            query.setParameter("correoElectronico", obj.getCorreoElectronico());
            query.setParameter("gnUsuariosIdResponsable", obj.getGnUsuarioIdResponsable().getId());
            if (obj.getMsServicioId() != null) {
                query.setParameter("msServiciosId", obj.getMsServicioId().getId());
            }
            if (obj.getMsCategoriaId() != null) {
                query.setParameter("msCategoriasId", obj.getMsCategoriaId().getId());
            }
            query.setParameter("nombre", obj.getNombre());
            query.setParameter("descripcion", obj.getDescripcion());
            query.setParameter("maeEstadoId", obj.getMaeEstadoId());
            query.setParameter("maeEstadoCodigo", obj.getMaeEstadoCodigo());
            query.setParameter("maeEstadoValor", obj.getMaeEstadoValor());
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
    public MsSolicitud eliminar(int id) throws Exception {
        MsSolicitud obj = null;
        try {
            MsSolicitudes ent = getEntityManager().find(MsSolicitudes.class, id);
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
    
    private MsSolicitud castEntidadNegocio(MsSolicitudes entidad) {
        MsSolicitud negocio = new MsSolicitud();
        negocio.setId(entidad.getId());
        negocio.setIntPersonaIdSolicita(new IntPersona(entidad.getIntPersonasIdSolicita().getId()));
        negocio.setCorreoElectronico(entidad.getCorreoElectronico());
        negocio.setGnUsuarioIdResponsable(new Usuario(entidad.getGnUsuariosIdResponsable().getId()));
        if (entidad.getMsServiciosId() != null) {
            negocio.setMsServicioId(new MsServicio(entidad.getMsServiciosId().getId()));
        }
        if (entidad.getMsCategoriasId() != null) {
            negocio.setMsCategoriaId(new MsCategoria(entidad.getMsCategoriasId().getId()));
        }
        negocio.setNombre(entidad.getNombre());
        negocio.setDescripcion(entidad.getDescripcion());
        negocio.setMaeEstadoId(entidad.getMaeEstadoId());
        negocio.setMaeEstadoCodigo(entidad.getMaeEstadoCodigo());
        negocio.setMaeEstadoValor(entidad.getMaeEstadoValor());
        //Auditoria
        negocio.setTerminalCrea(entidad.getTerminalCrea());
        negocio.setFechaHoraCrea(entidad.getFechaHoraCrea());
        negocio.setUsuarioCrea(entidad.getUsuarioCrea());
        negocio.setTerminalModifica(entidad.getTerminalModifica());
        negocio.setFechaHoraModifica(entidad.getFechaHoraModifica());
        negocio.setUsuarioModifica(entidad.getUsuarioModifica());
        return negocio;
    }
    
    private MsSolicitudes castNegocioEntidad(MsSolicitud negocio) {
        MsSolicitudes entidad = new MsSolicitudes();
        entidad.setId(negocio.getId());
        entidad.setIntPersonasIdSolicita(new IntPersonas(negocio.getIntPersonaIdSolicita().getId()));
        entidad.setCorreoElectronico(negocio.getCorreoElectronico());
        entidad.setGnUsuariosIdResponsable(new GnUsuarios(negocio.getGnUsuarioIdResponsable().getId()));
        if (negocio.getMsServicioId() != null) {
            entidad.setMsServiciosId(new MsServicios(negocio.getMsServicioId().getId()));
        }
        if (negocio.getMsCategoriaId() != null) {
            entidad.setMsCategoriasId(new MsCategorias(negocio.getMsCategoriaId().getId()));
        }
        entidad.setNombre(negocio.getNombre());
        entidad.setDescripcion(negocio.getDescripcion());
        entidad.setMaeEstadoId(negocio.getMaeEstadoId());
        entidad.setMaeEstadoCodigo(negocio.getMaeEstadoCodigo());
        entidad.setMaeEstadoValor(negocio.getMaeEstadoValor());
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
