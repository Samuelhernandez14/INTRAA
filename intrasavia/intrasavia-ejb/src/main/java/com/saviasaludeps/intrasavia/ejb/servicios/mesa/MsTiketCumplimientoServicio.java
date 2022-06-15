/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.mesa;

import com.saviasaludeps.intrasavia.dominio.mesa.MsAns;
import com.saviasaludeps.intrasavia.dominio.mesa.MsTiket;
import com.saviasaludeps.intrasavia.dominio.mesa.MsTiketCumplimiento;
import com.saviasaludeps.intrasavia.ejb.entidades.MsAnss;
import com.saviasaludeps.intrasavia.ejb.entidades.MsTiketCumplimientos;
import com.saviasaludeps.intrasavia.ejb.entidades.MsTikets;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.mesa.MsTiketCumplimientoRemoto;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author sgiraldov
 */
@Stateless
@Remote(MsTiketCumplimientoRemoto.class)
public class MsTiketCumplimientoServicio extends GenericoServicio implements MsTiketCumplimientoRemoto {

    @Override
    public MsTiketCumplimiento consultar(int id) throws Exception {
        MsTiketCumplimiento objRes = null;
        try {
            objRes = castEntidadNegocio((MsTiketCumplimientos) getEntityManager().find(MsTiketCumplimientos.class, id));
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
    public int insertar(MsTiketCumplimiento obj) throws Exception {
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
    public MsTiketCumplimiento eliminar(int id) throws Exception {
        MsTiketCumplimiento obj = null;
        try {
            MsTiketCumplimientos ent = getEntityManager().find(MsTiketCumplimientos.class, id);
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

    @Override
    public List<MsTiketCumplimiento> consultarPorIdTiket(int idTiket) throws Exception {
        List<MsTiketCumplimiento> listaResultados = new ArrayList();
        try {
            String strQuery = "FROM MsTiketCumplimientos p "
                    + "WHERE p.msTiketsId.id = " + idTiket
                    + "ORDER BY p.id DESC";
                        
            List<MsTiketCumplimientos> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (MsTiketCumplimientos cumplimiento : list){
                listaResultados.add(castEntidadNegocio(cumplimiento));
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
    public List<MsTiketCumplimiento> consultarPorIdAns(int idAns) throws Exception {
        List<MsTiketCumplimiento> listaResultados = new ArrayList();
        try {
            String strQuery = "FROM MsTiketCumplimientos p "
                    + "WHERE p.msAnssId.id = " + idAns
                    + "ORDER BY p.id DESC";
                        
            List<MsTiketCumplimientos> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (MsTiketCumplimientos cumplimiento : list){
                listaResultados.add(castEntidadNegocio(cumplimiento));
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
    
    private MsTiketCumplimiento castEntidadNegocio(MsTiketCumplimientos entidad) {
        MsTiketCumplimiento negocio = new MsTiketCumplimiento();
        negocio.setId(entidad.getId());
        negocio.setMsTiketId(new MsTiket(entidad.getMsTiketsId().getId()));
        negocio.setMsAnsId(new MsAns(entidad.getMsAnssId().getId()));
        negocio.setFechaHoraInicio(entidad.getFechaHoraInicio());
        negocio.setFechaHoraFin(entidad.getFechaHoraFin());
        negocio.setFechaHoraFinReal(entidad.getFechaHoraFinReal());
        negocio.setSustituido(entidad.getSustituido());
        negocio.setMaeGrupoId(entidad.getMaeGrupoId());
        negocio.setMaeGrupoCodigo(entidad.getMaeGrupoCodigo());
        negocio.setMaeGrupoValor(entidad.getMaeGrupoValor());
        negocio.setMaeSubGrupoId(entidad.getMaeSubGrupoId());
        negocio.setMaeSubGrupoCodigo(entidad.getMaeSubGrupoCodigo());
        negocio.setMaeSubGrupoValor(entidad.getMaeSubGrupoValor());
        negocio.setMaePrioridadId(entidad.getMaePrioridadId());
        negocio.setMaePrioridadCodigo(entidad.getMaePrioridadCodigo());
        negocio.setMaePrioridadValor(entidad.getMaePrioridadValor());
        //Auditoria
        negocio.setTerminalCrea(entidad.getTerminalCrea());
        negocio.setFechaHoraCrea(entidad.getFechaHoraCrea());
        negocio.setUsuarioCrea(entidad.getUsuarioCrea());
        return negocio;
    }
    
    private MsTiketCumplimientos castNegocioEntidad(MsTiketCumplimiento negocio) {
        MsTiketCumplimientos entidad = new MsTiketCumplimientos();
        entidad.setId(negocio.getId());
        entidad.setMsTiketsId(new MsTikets(negocio.getMsTiketId().getId()));
        entidad.setMsAnssId(new MsAnss(negocio.getMsAnsId().getId()));
        entidad.setFechaHoraInicio(negocio.getFechaHoraInicio());
        entidad.setFechaHoraFin(negocio.getFechaHoraFin());
        entidad.setFechaHoraFinReal(negocio.getFechaHoraFinReal());
        entidad.setSustituido(negocio.isSustituido());
        entidad.setMaeGrupoId(negocio.getMaeGrupoId());
        entidad.setMaeGrupoCodigo(negocio.getMaeGrupoCodigo());
        entidad.setMaeGrupoValor(negocio.getMaeGrupoValor());
        entidad.setMaeSubGrupoId(negocio.getMaeSubGrupoId());
        entidad.setMaeSubGrupoCodigo(negocio.getMaeSubGrupoCodigo());
        entidad.setMaeSubGrupoValor(negocio.getMaeSubGrupoValor());
        entidad.setMaePrioridadId(negocio.getMaePrioridadId());
        entidad.setMaePrioridadCodigo(negocio.getMaePrioridadCodigo());
        entidad.setMaePrioridadValor(negocio.getMaePrioridadValor());
        //Auditoria
        entidad.setTerminalCrea(negocio.getTerminalCrea());
        entidad.setFechaHoraCrea(negocio.getFechaHoraCrea());
        entidad.setUsuarioCrea(negocio.getUsuarioCrea());
        return entidad;
    }
    
}
