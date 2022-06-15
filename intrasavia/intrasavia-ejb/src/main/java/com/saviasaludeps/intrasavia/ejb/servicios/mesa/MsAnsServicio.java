/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.mesa;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.mesa.MsAns;
import com.saviasaludeps.intrasavia.ejb.entidades.MsAnss;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.mesa.MsAnsRemoto;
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
@Remote(MsAnsRemoto.class)
public class MsAnsServicio extends GenericoServicio implements MsAnsRemoto {
    
    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cantidad = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM MsAnss p "
                    + "WHERE 1 = 1";
            if(paramConsulta.getFiltros() != null){
                for(Map.Entry e : paramConsulta.getFiltros().entrySet()){
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = " + e.getValue() + " ";
                            break;
                        case "maeGrupoValor":
                            strQuery += "AND p.maeGrupoValor LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "maeSubGrupoValor":
                            strQuery += "AND p.maeSubGrupoValor LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "maeTipoTiketValor":
                            strQuery += "AND p.maeTipoTiketValor LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "maePrioridadValor":
                            strQuery += "AND p.maePrioridadValor LIKE '%"+ e.getValue() + "%' ";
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
    public List<MsAns> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<MsAns> listaResultados = new ArrayList();
        try {
            String strQuery = "FROM MsAnss p "
                    + "WHERE 1 = 1";
            if(paramConsulta.getFiltros() != null){
                for(Map.Entry e : paramConsulta.getFiltros().entrySet()){
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND p.id = " + e.getValue() + " ";
                            break;
                        case "maeGrupoValor":
                            strQuery += "AND p.maeGrupoValor LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "maeSubGrupoValor":
                            strQuery += "AND p.maeSubGrupoValor LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "maeTipoTiketValor":
                            strQuery += "AND p.maeTipoTiketValor LIKE '%"+ e.getValue() + "%' ";
                            break;
                        case "maePrioridadValor":
                            strQuery += "AND p.maePrioridadValor LIKE '%"+ e.getValue() + "%' ";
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
            
            List<MsAnss> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (MsAnss anexo3Afiliado : list){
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
    public MsAns consultar(int id) throws Exception {
        MsAns objRes = null;
        try {
            objRes = castEntidadNegocio((MsAnss) getEntityManager().find(MsAnss.class, id));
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
    public int insertar(MsAns obj) throws Exception {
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
    public void actualizar(MsAns obj) throws Exception {
        try {
            Session session = getEntityManager().unwrap(Session.class);
            String strQuery = "UPDATE MsAnss a SET ";
            strQuery += "a.maeGrupoId = :maeGrupoId ,";
            strQuery += "a.maeGrupoCodigo = :maeGrupoCodigo ,";
            strQuery += "a.maeGrupoValor = :maeGrupoValor ,";
            strQuery += "a.maeSubGrupoId = :maeSubGrupoId ,";
            strQuery += "a.maeSubGrupoCodigo = :maeSubGrupoCodigo ,";
            strQuery += "a.maeSubGrupoValor = :maeSubGrupoValor ,";
            strQuery += "a.maeTipoTiketId = :maeTipoTiketId ,";
            strQuery += "a.maeTipoTiketCodigo = :maeTipoTiketCodigo ,";
            strQuery += "a.maeTipoTiketValor = :maeTipoTiketValor ,";
            strQuery += "a.maePrioridadId = :maePrioridadId ,";
            strQuery += "a.maePrioridadCodigo = :maePrioridadCodigo ,";
            strQuery += "a.maePrioridadValor = :maePrioridadValor ,";
            strQuery += "a.activo = :activo ,";
            strQuery += "a.horas = :horas ,";
            strQuery += "a.minutos = :minutos ,";
            strQuery += "a.usuarioCrea = :usuarioCrea ,";
            strQuery += "a.fechaHoraCrea = :fechaHoraCrea ,";
            strQuery += "a.terminalCrea = :terminalCrea ,";
            strQuery += "a.usuarioModifica = :usuarioModifica ,";
            strQuery += "a.fechaHoraModifica = :fechaHoraModifica ,";
            strQuery += "a.terminalModifica = :terminalModifica, ";
            strQuery += "a.usuarioElimina = :usuarioElimina ,";
            strQuery += "a.fechaHoraElimina = :fechaHoraElimina ,";
            strQuery += "a.terminalElimina = :terminalElimina ";
            strQuery += " WHERE a.id = :id ";            
            Query query = session.createQuery(strQuery);
            query.setParameter("maeGrupoId", obj.getMaeGrupoId());
            query.setParameter("maeGrupoCodigo", obj.getMaeGrupoCodigo());
            query.setParameter("maeGrupoValor", obj.getMaeGrupoValor());
            query.setParameter("maeSubgrupoId", obj.getMaeSubGrupoId());
            query.setParameter("maeSubgrupoCodigo", obj.getMaeSubGrupoCodigo());
            query.setParameter("maeSubgrupoValor", obj.getMaeSubGrupoValor());
            query.setParameter("maeTipoTiketId", obj.getMaeTipoTiketId());
            query.setParameter("maeTipoTiketCodigo", obj.getMaeTipoTiketCodigo());
            query.setParameter("maeTipoTiketValor", obj.getMaeTipoTiketValor());
            query.setParameter("maePrioridadId", obj.getMaePrioridadId());
            query.setParameter("maePrioridadCodigo", obj.getMaePrioridadCodigo());
            query.setParameter("maePrioridadValor", obj.getMaePrioridadValor());
            query.setParameter("activo", obj.isActivo());
            query.setParameter("horas", obj.getHoras());
            query.setParameter("minutos", obj.getMinutos());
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
    public MsAns eliminar(int id) throws Exception {
        MsAns obj = null;
        try {
            MsAnss ent = getEntityManager().find(MsAnss.class, id);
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
    
    private MsAns castEntidadNegocio(MsAnss entidad) {
        MsAns negocio = new MsAns();
        negocio.setId(entidad.getId());
        negocio.setMaeGrupoId(entidad.getMaeGrupoId());
        negocio.setMaeGrupoCodigo(entidad.getMaeGrupoCodigo());
        negocio.setMaeGrupoValor(entidad.getMaeGrupoValor());
        negocio.setMaeSubGrupoId(entidad.getMaeSubGrupoId());
        negocio.setMaeSubGrupoCodigo(entidad.getMaeSubGrupoCodigo());
        negocio.setMaeSubGrupoValor(entidad.getMaeSubGrupoValor());
        negocio.setMaeTipoTiketId(entidad.getMaeTipoTiketId());
        negocio.setMaeTipoTiketCodigo(entidad.getMaeTipoTiketCodigo());
        negocio.setMaeTipoTiketValor(entidad.getMaeTipoTiketValor());
        negocio.setMaePrioridadId(entidad.getMaePrioridadId());
        negocio.setMaeSubGrupoCodigo(entidad.getMaeSubGrupoCodigo());
        negocio.setMaeSubGrupoValor(entidad.getMaeSubGrupoValor());
        negocio.setActivo(entidad.getActivo());
        negocio.setHoras(entidad.getHoras());
        negocio.setMinutos(entidad.getMinutos());
        //Auditoria
        negocio.setTerminalCrea(entidad.getTerminalCrea());
        negocio.setFechaHoraCrea(entidad.getFechaHoraCrea());
        negocio.setUsuarioCrea(entidad.getUsuarioCrea());
        negocio.setTerminalModifica(entidad.getTerminalModifica());
        negocio.setFechaHoraModifica(entidad.getFechaHoraModifica());
        negocio.setUsuarioModifica(entidad.getUsuarioModifica());
        negocio.setUsuarioElimina(entidad.getUsuarioElimina());
        negocio.setFechaHoraElimina(entidad.getFechaHoraElimina());
        negocio.setTerminalElimina(entidad.getTerminalElimina());
        return negocio;
    }
    
    private MsAnss castNegocioEntidad(MsAns negocio) {
        MsAnss entidad = new MsAnss();
        entidad.setId(negocio.getId());
        entidad.setMaeGrupoId(negocio.getMaeGrupoId());
        entidad.setMaeGrupoCodigo(negocio.getMaeGrupoCodigo());
        entidad.setMaeGrupoValor(negocio.getMaeGrupoValor());
        entidad.setMaeSubGrupoId(negocio.getMaeSubGrupoId());
        entidad.setMaeSubGrupoCodigo(negocio.getMaeSubGrupoCodigo());
        entidad.setMaeSubGrupoValor(negocio.getMaeSubGrupoValor());
        entidad.setMaeTipoTiketId(negocio.getMaeTipoTiketId());
        entidad.setMaeTipoTiketCodigo(negocio.getMaeTipoTiketCodigo());
        entidad.setMaeTipoTiketValor(negocio.getMaeTipoTiketValor());
        entidad.setMaePrioridadId(negocio.getMaePrioridadId());
        entidad.setMaeSubGrupoCodigo(negocio.getMaeSubGrupoCodigo());
        entidad.setMaeSubGrupoValor(negocio.getMaeSubGrupoValor());
        entidad.setActivo(negocio.isActivo());
        entidad.setHoras(negocio.getHoras());
        entidad.setMinutos(negocio.getMinutos());
        //Auditoria
        entidad.setTerminalCrea(negocio.getTerminalCrea());
        entidad.setFechaHoraCrea(negocio.getFechaHoraCrea());
        entidad.setUsuarioCrea(negocio.getUsuarioCrea());
        entidad.setTerminalModifica(negocio.getTerminalModifica());
        entidad.setFechaHoraModifica(negocio.getFechaHoraModifica());
        entidad.setUsuarioModifica(negocio.getUsuarioModifica());
        entidad.setUsuarioElimina(negocio.getUsuarioElimina());
        entidad.setFechaHoraElimina(negocio.getFechaHoraElimina());
        entidad.setTerminalElimina(negocio.getTerminalElimina());
        return entidad;
    }
    
}
