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
import com.saviasaludeps.intrasavia.dominio.mesa.MsUsuarioSubgrupo;
import com.saviasaludeps.intrasavia.ejb.entidades.GnUsuarios;
import com.saviasaludeps.intrasavia.ejb.entidades.MsCategorias;
import com.saviasaludeps.intrasavia.ejb.entidades.MsServicios;
import com.saviasaludeps.intrasavia.ejb.entidades.MsSolicitudes;
import com.saviasaludeps.intrasavia.ejb.entidades.MsTikets;
import com.saviasaludeps.intrasavia.ejb.entidades.MsUsuarioSubgrupos;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.mesa.MsUsuarioSubgrupoRemoto;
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
@Remote(MsUsuarioSubgrupoRemoto.class)
public class MsUsuarioSubgrupoServicio extends GenericoServicio implements MsUsuarioSubgrupoRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cantidad = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM MsUsuarioSubgrupos p "
                    + "WHERE 1 = 1";
            if(paramConsulta.getFiltros() != null){
                for(Map.Entry e : paramConsulta.getFiltros().entrySet()){
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = " + e.getValue() + " ";
                            break;
                        case "gnUsuariosId.nombre":
                            strQuery += "AND p.gnUsuariosId.nombre LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "maeGrupoId":
                            strQuery += "AND p.maeGrupoId = "+ e.getValue() + " ";
                            break;
                        case "maeSubGrupoId":
                            strQuery += "AND p.maeSubGrupoId = "+ e.getValue() + " ";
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
    public List<MsUsuarioSubgrupo> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<MsUsuarioSubgrupo> listaResultados = new ArrayList();
        try {
            String strQuery = "FROM MsUsuarioSubgrupos p "
                    + "WHERE 1 = 1";
            if(paramConsulta.getFiltros() != null){
                for(Map.Entry e : paramConsulta.getFiltros().entrySet()){
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = " + e.getValue() + " ";
                            break;
                        case "gnUsuariosId.nombre":
                            strQuery += "AND p.gnUsuariosId.nombre LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "maeGrupoId":
                            strQuery += "AND p.maeGrupoId = "+ e.getValue() + " ";
                            break;
                        case "maeSubGrupoId":
                            strQuery += "AND p.maeSubGrupoId = "+ e.getValue() + " ";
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
            
            List<MsUsuarioSubgrupos> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (MsUsuarioSubgrupos subgrupo : list){
                listaResultados.add(castEntidadNegocio(subgrupo));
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
    public MsUsuarioSubgrupo consultar(int id) throws Exception {
        MsUsuarioSubgrupo objRes = null;
        try {
            objRes = castEntidadNegocio((MsUsuarioSubgrupos) getEntityManager().find(MsUsuarioSubgrupos.class, id));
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
    public int insertar(MsUsuarioSubgrupo obj) throws Exception {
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
    public void actualizar(MsUsuarioSubgrupo obj) throws Exception {
        try {
            Session session = getEntityManager().unwrap(Session.class);
            String strQuery = "UPDATE MsUsuarioSubgrupos a SET ";
            strQuery += "a.gnUsuariosId.id = :gnUsuariosId ,";
            strQuery += "a.maeGrupoId = :maeGrupoId ,";
            strQuery += "a.maeGrupoCodigo = :maeGrupoCodigo ,";
            strQuery += "a.maeGrupoValor = :maeGrupoValor ,";
            strQuery += "a.maeSubGrupoId = :maeSubGrupoId ,";
            strQuery += "a.maeSubGrupoCodigo = :maeSubGrupoCodigo ,";
            strQuery += "a.maeSubGrupoValor = :maeSubGrupoValor ,";
            strQuery += "a.activo = :activo ,";
            strQuery += "a.usuarioCrea = :usuarioCrea ,";
            strQuery += "a.fechaHoraCrea = :fechaHoraCrea ,";
            strQuery += "a.terminalCrea = :terminalCrea ,";
            strQuery += "a.usuarioModifica = :usuarioModifica ,";
            strQuery += "a.fechaHoraModifica = :fechaHoraModifica ,";
            strQuery += "a.terminalModifica = :terminalModifica ,";
            strQuery += "a.usuarioElimina = :usuarioElimina ,";
            strQuery += "a.fechaHoraElimina = :fechaHoraElimina ,";
            strQuery += "a.terminalElimina = :terminalElimina ";
            strQuery += " WHERE a.id = :id ";            
            Query query = session.createQuery(strQuery);
            query.setParameter("gnUsuariosId", obj.getGnUsuarioId().getId());
            query.setParameter("maeGrupoId", obj.getMaeGrupoId());
            query.setParameter("maeGrupoCodigo", obj.getMaeGrupoCodigo());
            query.setParameter("maeGrupoValor", obj.getMaeGrupoValor());
            query.setParameter("maeSubGrupoId", obj.getMaeSubGrupoId());
            query.setParameter("maeSubGrupoCodigo", obj.getMaeSubGrupoCodigo());
            query.setParameter("maeSubGrupoValor", obj.getMaeSubGrupoValor());
            query.setParameter("activo", obj.isActivo());
            query.setParameter("usuarioCrea", obj.getUsuarioCrea());
            query.setParameter("fechaHoraCrea", obj.getFechaHoraCrea());
            query.setParameter("terminalCrea", obj.getTerminalCrea());
            query.setParameter("usuarioModifica", obj.getUsuarioModifica());
            query.setParameter("fechaHoraModifica", obj.getFechaHoraModifica());
            query.setParameter("terminalModifica", obj.getTerminalModifica());
            query.setParameter("usuarioElimina", obj.getUsuarioElimina());
            query.setParameter("fechaHoraElimina", obj.getFechaHoraElimina());
            query.setParameter("terminalElimina", obj.getTerminalElimina());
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
    public MsUsuarioSubgrupo eliminar(int id) throws Exception {
        MsUsuarioSubgrupo obj = null;
        try {
            MsUsuarioSubgrupos ent = getEntityManager().find(MsUsuarioSubgrupos.class, id);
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
    
    private MsUsuarioSubgrupo castEntidadNegocio(MsUsuarioSubgrupos entidad) {
        MsUsuarioSubgrupo negocio = new MsUsuarioSubgrupo();
        negocio.setId(entidad.getId());
        negocio.setGnUsuarioId(new Usuario(entidad.getGnUsuariosId().getId()));
        negocio.setMaeGrupoId(entidad.getMaeGrupoId());
        negocio.setMaeGrupoCodigo(entidad.getMaeGrupoCodigo());
        negocio.setMaeGrupoValor(entidad.getMaeGrupoValor());
        negocio.setMaeSubGrupoId(entidad.getMaeSubGrupoId());
        negocio.setMaeSubGrupoCodigo(entidad.getMaeSubGrupoCodigo());
        negocio.setMaeSubGrupoValor(entidad.getMaeSubGrupoValor());
        negocio.setActivo(entidad.getActivo());
        //Auditoria
        negocio.setUsuarioCrea(entidad.getUsuarioCrea());
        negocio.setFechaHoraCrea(entidad.getFechaHoraCrea());
        negocio.setTerminalCrea(entidad.getTerminalCrea());
        negocio.setUsuarioModifica(entidad.getUsuarioModifica());
        negocio.setFechaHoraModifica(entidad.getFechaHoraModifica());
        negocio.setTerminalModifica(entidad.getTerminalModifica());
        negocio.setUsuarioElimina(entidad.getUsuarioElimina());
        negocio.setFechaHoraElimina(entidad.getFechaHoraElimina());
        negocio.setTerminalElimina(entidad.getTerminalElimina());
        return negocio;
    }
    
    private MsUsuarioSubgrupos castNegocioEntidad(MsUsuarioSubgrupo negocio) {
        MsUsuarioSubgrupos entidad = new MsUsuarioSubgrupos();
        entidad.setId(negocio.getId());
        entidad.setGnUsuariosId(new GnUsuarios(negocio.getGnUsuarioId().getId()));
        entidad.setMaeGrupoId(negocio.getMaeGrupoId());
        entidad.setMaeGrupoCodigo(negocio.getMaeGrupoCodigo());
        entidad.setMaeGrupoValor(negocio.getMaeGrupoValor());
        entidad.setMaeSubGrupoId(negocio.getMaeSubGrupoId());
        entidad.setMaeSubGrupoCodigo(negocio.getMaeSubGrupoCodigo());
        entidad.setMaeSubGrupoValor(negocio.getMaeSubGrupoValor());
        entidad.setActivo(negocio.isActivo());
        //Auditoria
        entidad.setUsuarioCrea(negocio.getUsuarioCrea());
        entidad.setFechaHoraCrea(negocio.getFechaHoraCrea());
        entidad.setTerminalCrea(negocio.getTerminalCrea());
        entidad.setUsuarioModifica(negocio.getUsuarioModifica());
        entidad.setFechaHoraModifica(negocio.getFechaHoraModifica());
        entidad.setTerminalModifica(negocio.getTerminalModifica());
        entidad.setUsuarioElimina(negocio.getUsuarioElimina());
        entidad.setFechaHoraElimina(negocio.getFechaHoraElimina());
        entidad.setTerminalElimina(negocio.getTerminalElimina());
        return entidad;
    }
    
}
