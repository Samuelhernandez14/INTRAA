/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.mesa;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.mesa.MsCategoria;
import com.saviasaludeps.intrasavia.dominio.mesa.MsServicio;
import com.saviasaludeps.intrasavia.dominio.mesa.MsSolicitud;
import com.saviasaludeps.intrasavia.dominio.mesa.MsTiket;
import com.saviasaludeps.intrasavia.ejb.entidades.GnUsuarios;
import com.saviasaludeps.intrasavia.ejb.entidades.MsCategorias;
import com.saviasaludeps.intrasavia.ejb.entidades.MsServicios;
import com.saviasaludeps.intrasavia.ejb.entidades.MsSolicitudes;
import com.saviasaludeps.intrasavia.ejb.entidades.MsTikets;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.mesa.MsTiketRemoto;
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
@Remote(MsTiketRemoto.class)
public class MsTiketServicio extends GenericoServicio implements MsTiketRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cantidad = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM MsTikets p "
                    + "WHERE 1 = 1";
            if(paramConsulta.getFiltros() != null){
                for(Map.Entry e : paramConsulta.getFiltros().entrySet()){
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = " + e.getValue() + " ";
                            break;
                        case "msSolicitudesId.id":
                            strQuery += "AND p.msSolicitudesId.id = "+ e.getValue() + " ";
                            break;
                        case "msServiciosId.nombre":
                            strQuery += "AND p.msServiciosId.nombre LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "msCategoriasId.nombre":
                            strQuery += "AND p.msCategoriasId.nombre LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "gnUsuariosIdResponsable.nombre":
                            strQuery += "AND gnUsuariosIdResponsable.nombre LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "maeGrupoId":
                            strQuery += "AND maeGrupoId = " + e.getValue() + " ";
                            break;
                        case "maeSubGrupoId":
                            strQuery += "AND maeSubGrupoId = " + e.getValue() + " ";
                            break;
                        case "gnUsuariosIdAsignado.nombre":
                            strQuery += "AND gnUsuariosIdAsignado.nombre LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "maeTipoTiketId":
                            strQuery += "AND maeTipoTiketId = " + e.getValue() + " ";
                            break;
                        case "maePrioridadId":
                            strQuery += "AND maePrioridadId = " + e.getValue() + " ";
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
    public List<MsTiket> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<MsTiket> listaResultados = new ArrayList();
        try {
            String strQuery = "FROM MsTikets p "
                    + "WHERE 1 = 1";
            if(paramConsulta.getFiltros() != null){
                for(Map.Entry e : paramConsulta.getFiltros().entrySet()){
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = " + e.getValue() + " ";
                            break;
                        case "msSolicitudesId.id":
                            strQuery += "AND p.msSolicitudesId.id = "+ e.getValue() + " ";
                            break;
                        case "msServiciosId.nombre":
                            strQuery += "AND p.msServiciosId.nombre LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "msCategoriasId.nombre":
                            strQuery += "AND p.msCategoriasId.nombre LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "gnUsuariosIdResponsable.nombre":
                            strQuery += "AND gnUsuariosIdResponsable.nombre LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "maeGrupoId":
                            strQuery += "AND maeGrupoId = " + e.getValue() + " ";
                            break;
                        case "maeSubGrupoId":
                            strQuery += "AND maeSubGrupoId = " + e.getValue() + " ";
                            break;
                        case "gnUsuariosIdAsignado.nombre":
                            strQuery += "AND gnUsuariosIdAsignado.nombre LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "maeTipoTiketId":
                            strQuery += "AND maeTipoTiketId = " + e.getValue() + " ";
                            break;
                        case "maePrioridadId":
                            strQuery += "AND maePrioridadId = " + e.getValue() + " ";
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
            
            List<MsTikets> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (MsTikets tiket : list){
                listaResultados.add(castEntidadNegocio(tiket));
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
    public MsTiket consultar(int id) throws Exception {
        MsTiket objRes = null;
        try {
            objRes = castEntidadNegocio((MsTikets) getEntityManager().find(MsTikets.class, id));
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
    public int insertar(MsTiket obj) throws Exception {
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
    public void actualizar(MsTiket obj) throws Exception {
        try {
            Session session = getEntityManager().unwrap(Session.class);
            String strQuery = "UPDATE MsTikets a SET ";
            strQuery += "a.msSolicitudesId.id = :msSolicitudesId ,";
            strQuery += "a.msServiciosId.id = :msServiciosId ,";
            strQuery += "a.msCategoriasId.id = :msCategoriasId ,";
            strQuery += "a.gnUsuariosIdResponsable.id = :gnUsuariosIdResponsable ,";
            strQuery += "a.maeGrupoId = :maeGrupoId ,";
            strQuery += "a.maeGrupoCodigo = :maeGrupoCodigo ,";
            strQuery += "a.maeGrupoValor = :maeGrupoValor ,";
            strQuery += "a.maeSubGrupoId = :maeSubGrupoId ,";
            strQuery += "a.maeSubGrupoCodigo = :maeSubGrupoCodigo ,";
            strQuery += "a.maeSubGrupoValor = :maeSubGrupoValor ,";
            strQuery += "a.gnUsuariosIdAsignado.id = :gnUsuariosIdAsignado ,";
            strQuery += "a.maeTipoTiketId = :maeTipoTiketId ,";
            strQuery += "a.maeTipoTiketCodigo = :maeTipoTiketCodigo ,";
            strQuery += "a.maeTipoTiketValor = :maeTipoTiketValor ,";
            strQuery += "a.maePrioridadId = :maePrioridadId ,";
            strQuery += "a.maePrioridadCodigo = :maePrioridadCodigo ,";
            strQuery += "a.maePrioridadValor = :maePrioridadValor ,";
            strQuery += "a.usuarioCrea = :usuarioCrea ,";
            strQuery += "a.fechaHoraCrea = :fechaHoraCrea ,";
            strQuery += "a.terminalCrea = :terminalCrea ,";
            strQuery += "a.usuarioModifica = :usuarioModifica ,";
            strQuery += "a.fechaHoraModifica = :fechaHoraModifica ,";
            strQuery += "a.terminalModifica = :terminalModifica ";
            strQuery += " WHERE a.id = :id ";            
            Query query = session.createQuery(strQuery);
            query.setParameter("msSolicitudesId", obj.getMsSolicitudId().getId());
            query.setParameter("msServiciosId", obj.getMsServicioId().getId());
            query.setParameter("msCategoriasId", obj.getMsCategoriaId().getId());
            query.setParameter("gnUsuariosIdResponsable", obj.getGnUsuarioIdResponsable().getId());
            query.setParameter("maeGrupoId", obj.getMaeGrupoId());
            query.setParameter("maeGrupoCodigo", obj.getMaeGrupoCodigo());
            query.setParameter("maeGrupoValor", obj.getMaeGrupoValor());
            query.setParameter("maeSubGrupoId", obj.getMaeSubGrupoId());
            query.setParameter("maeSubGrupoCodigo", obj.getMaeSubGrupoCodigo());
            query.setParameter("maeSubGrupoValor", obj.getMaeSubGrupoValor());
            query.setParameter("gnUsuariosIdAsignado", obj.getGnUsuarioIdAsignado().getId());
            query.setParameter("maeTipoTiketId", obj.getMaeTipoTiketId());
            query.setParameter("maeTipoTiketCodigo", obj.getMaeTipoTiketCodigo());
            query.setParameter("maeTipoTiketValor", obj.getMaeTipoTiketValor());
            query.setParameter("maePrioridadId", obj.getMaePrioridadId());
            query.setParameter("maePrioridadCodigo", obj.getMaePrioridadCodigo());
            query.setParameter("maePrioridadValor", obj.getMaePrioridadValor());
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
    public MsTiket eliminar(int id) throws Exception {
        MsTiket obj = null;
        try {
            MsTikets ent = getEntityManager().find(MsTikets.class, id);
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
    
    private MsTiket castEntidadNegocio(MsTikets entidad) {
        MsTiket negocio = new MsTiket();
        negocio.setId(entidad.getId());
        negocio.setMsSolicitudId(new MsSolicitud(entidad.getMsSolicitudesId().getId()));
        negocio.setMsServicioId(new MsServicio(entidad.getMsServiciosId().getId()));
        negocio.setMsCategoriaId(new MsCategoria(entidad.getMsCategoriasId().getId()));
        negocio.setGnUsuarioIdResponsable(new Usuario(entidad.getGnUsuariosIdResponsable().getId()));
        negocio.setMaeGrupoId(entidad.getMaeGrupoId());
        negocio.setMaeGrupoCodigo(entidad.getMaeGrupoCodigo());
        negocio.setMaeGrupoValor(entidad.getMaeGrupoValor());
        negocio.setMaeSubGrupoId(entidad.getMaeSubGrupoId());
        negocio.setMaeSubGrupoCodigo(entidad.getMaeSubGrupoCodigo());
        negocio.setMaeSubGrupoValor(entidad.getMaeSubGrupoValor());
        negocio.setGnUsuarioIdAsignado(new Usuario(entidad.getGnUsuariosIdAsignado().getId()));
        negocio.setMaeTipoTiketId(entidad.getMaeTipoTiketId());
        negocio.setMaeTipoTiketCodigo(entidad.getMaeTipoTiketCodigo());
        negocio.setMaeTipoTiketValor(entidad.getMaeTipoTiketValor());
        negocio.setMaePrioridadId(entidad.getMaePrioridadId());
        negocio.setMaePrioridadCodigo(entidad.getMaePrioridadCodigo());
        negocio.setMaePrioridadValor(entidad.getMaePrioridadValor());
        //Auditoria
        negocio.setUsuarioCrea(entidad.getUsuarioCrea());
        negocio.setFechaHoraCrea(entidad.getFechaHoraCrea());
        negocio.setTerminalCrea(entidad.getTerminalCrea());
        negocio.setUsuarioModifica(entidad.getUsuarioModifica());
        negocio.setFechaHoraModifica(entidad.getFechaHoraModifica());
        negocio.setTerminalModifica(entidad.getTerminalModifica());
        return negocio;
    }
    
    private MsTikets castNegocioEntidad(MsTiket negocio) {
        MsTikets entidad = new MsTikets();
        entidad.setId(negocio.getId());
        entidad.setMsSolicitudesId(new MsSolicitudes(negocio.getMsSolicitudId().getId()));
        entidad.setMsServiciosId(new MsServicios(negocio.getMsServicioId().getId()));
        entidad.setMsCategoriasId(new MsCategorias(negocio.getMsCategoriaId().getId()));
        entidad.setGnUsuariosIdResponsable(new GnUsuarios(negocio.getGnUsuarioIdResponsable().getId()));
        entidad.setMaeGrupoId(negocio.getMaeGrupoId());
        entidad.setMaeGrupoCodigo(negocio.getMaeGrupoCodigo());
        entidad.setMaeGrupoValor(negocio.getMaeGrupoValor());
        entidad.setMaeSubGrupoId(negocio.getMaeSubGrupoId());
        entidad.setMaeSubGrupoCodigo(negocio.getMaeSubGrupoCodigo());
        entidad.setMaeSubGrupoValor(negocio.getMaeSubGrupoValor());
        entidad.setGnUsuariosIdAsignado(new GnUsuarios(negocio.getGnUsuarioIdAsignado().getId()));
        entidad.setMaeTipoTiketId(negocio.getMaeTipoTiketId());
        entidad.setMaeTipoTiketCodigo(negocio.getMaeTipoTiketCodigo());
        entidad.setMaeTipoTiketValor(negocio.getMaeTipoTiketValor());
        entidad.setMaePrioridadId(negocio.getMaePrioridadId());
        entidad.setMaePrioridadCodigo(negocio.getMaePrioridadCodigo());
        entidad.setMaePrioridadValor(negocio.getMaePrioridadValor());
        //Auditoria
        entidad.setUsuarioCrea(negocio.getUsuarioCrea());
        entidad.setFechaHoraCrea(negocio.getFechaHoraCrea());
        entidad.setTerminalCrea(negocio.getTerminalCrea());
        entidad.setUsuarioModifica(negocio.getUsuarioModifica());
        entidad.setFechaHoraModifica(negocio.getFechaHoraModifica());
        entidad.setTerminalModifica(negocio.getTerminalModifica());
        return entidad;
    }
    
}
