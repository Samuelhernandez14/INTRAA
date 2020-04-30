/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegMaNovedades;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegRadicadoNovedades;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegRegistroNovedades;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegReporteNovedades;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.NovedadAfiliadoRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author José Pérez Hernández
 */
@Stateless
@Remote(NovedadAfiliadoRemoto.class)
public class NovedadAfiliadoServicio extends GenericoServicio implements NovedadAfiliadoRemoto {

    
    /**
     * 
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        int i=0;
        try {
            String strQuery = "SELECT COUNT(p) FROM AsegRegistroNovedades p ";
           if (paramConsulta.getEmpresaId() != null && paramConsulta.getEmpresaId() != 0) {
               strQuery += retornarConector(i);
               i++;
               strQuery += "p.radicadoNovedadesId.asegAfiliadosId.id =  " + paramConsulta.getEmpresaId() + " ";
           }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "radicadoNovedadesId.asegAfiliadosId.id":// siempre se enviará en la pantalla de historial
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.radicadoNovedadesId.asegAfiliadosId.id = " + e.getValue() + " ";
                            break;
                        case "asegMaNovedadesId.descripcionNovedad": 
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.asegMaNovedadesId.descripcionNovedad LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "asegMaNovedadesId.codigoNovedad":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.asegMaNovedadesId.codigoNovedad LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "radicadoNovedadesId.id":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.radicadoNovedadesId.id = " + e.getValue() + " ";
                            break;
                        case "maeEstadoNovedad":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.maeEstadoNovedad LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaNovedad":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.fechaNovedad = '" + (String) e.getValue() + "' ";
                            break;
                        case "fechaHoraCrea":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.fechaHoraCrea = '" + (String) e.getValue() + "' ";
                            break;
                        case "fechaMarcacion":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.fechaMarcacion = '" + (String) e.getValue() + "' ";
                            break;
                        case "valorAnterior":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.valorAnterior LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "valorNuevo":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.valorNuevo LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "usuarioCrea":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.usuarioCrea LIKE '%" + (String) e.getValue() + "%' ";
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

    /**
     * 
     * @param paramConsulta
     * @return
     * @throws java.lang.Exception 
     */
    @Override
    public List<AsegRegistroNovedades> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<AsegRegistroNovedades> listResult = new ArrayList();
        int i = 0;
        try {
            String strQuery = "FROM AsegRegistroNovedades p ";
            if (paramConsulta.getEmpresaId() != null && paramConsulta.getEmpresaId() != 0) {
               strQuery += retornarConector(i);
               i++;
               strQuery += "p.radicadoNovedadesId.asegAfiliadosId.id =  " + paramConsulta.getEmpresaId() + " ";
           }
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "radicadoNovedadesId.asegAfiliadosId.id":// siempre se enviará en la pantalla de historial
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.radicadoNovedadesId.asegAfiliadosId.id = " + e.getValue() + " ";
                            break;
                        case "asegMaNovedadesId.descripcionNovedad": 
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.asegMaNovedadesId.descripcionNovedad LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "asegMaNovedadesId.codigoNovedad":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.asegMaNovedadesId.codigoNovedad LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "radicadoNovedadesId.id":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.radicadoNovedadesId.id = " + e.getValue() + " ";
                            break;
                        case "maeEstadoNovedad":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.maeEstadoNovedad LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "fechaNovedad":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.fechaNovedad = '" + (String) e.getValue() + "' ";
                            break;
                        case "fechaHoraCrea":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.fechaHoraCrea = '" + (String) e.getValue() + "' ";
                            break;
                        case "fechaMarcacion":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.fechaMarcacion = '" + (String) e.getValue() + "' ";
                            break;
                        case "valorAnterior":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.valorAnterior LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "valorNuevo":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.valorNuevo LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "usuarioCrea":
                            strQuery += retornarConector(i);
                            i++;
                            strQuery += "p.usuarioCrea LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "p." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "p.fechaHoraCrea DESC";
            }
            List<com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    //.setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades per : list) {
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
    public AsegRegistroNovedades consultar(int id) throws java.lang.Exception {
        AsegRegistroNovedades objRes = null;
        try {
            objRes = castEntidadNegocio((com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades) getEntityManager().find(com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades.class, id));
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
    public int insertar(AsegRegistroNovedades obj) throws java.lang.Exception {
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
    public void actualizar(AsegRegistroNovedades obj) throws java.lang.Exception {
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
    public AsegRegistroNovedades eliminar(int id) throws java.lang.Exception {
        AsegRegistroNovedades obj = null;
        try {
            com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades ent = getEntityManager().find(com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades.class, id);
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
    
    public static AsegRegistroNovedades castEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades per) {
        AsegRegistroNovedades obj = new AsegRegistroNovedades();
        obj.setId(per.getId());
        obj.setIdAfiliado(per.getIdAfiliado());
        obj.setFechaNovedad(per.getFechaNovedad());
        obj.setValorAnterior(per.getValorAnterior());
        obj.setValorNuevo(per.getValorNuevo());
        obj.setFechaMarcacion(per.getFechaMarcacion());
        obj.setMaeEstadoNovedad(per.getMaeEstadoNovedad());// validar porqué esta este campo si tenemos una relación con la tabla maestra
        obj.setObservacion(per.getObservacion());
        obj.setSincronizado(per.getSincronizado());
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        //objetos
        if(per.getRadicadoNovedadesId() != null) {
            obj.setRadicadoNovedadesId(castRadicadoNovedadesEntidadNegocio(per.getRadicadoNovedadesId()));
        }
        if(per.getAsegMaNovedadesId()!= null) {
            obj.setAsegMaNovedadesId(castMaestroNovedadesEntidadNegocio(per.getAsegMaNovedadesId()));
        }
        if(per.getAsegReporteNovedadesId()!= null) { // este no necesitamos maoy información
            obj.setAsegReporteNovedadesId(new AsegReporteNovedades(per.getAsegReporteNovedadesId().getId()));
        }
        
        return obj;
    }

    @Override
    public List<AsegRadicadoNovedades> consultarPorAfiliado(int id) throws java.lang.Exception {
        List<AsegRadicadoNovedades> listResult = new ArrayList();
        try {
            String strQuery = "FROM AsegRadicadoNovedades a "
                    + " WHERE a.asegAfiliadosId.id = " + id
                    + " ORDER BY a.fechaHoraCrea DESC";
            List<com.saviasaludeps.intrasavia.ejb.entidades.AsegRadicadoNovedades> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.AsegRadicadoNovedades per : list) {
                listResult.add(castRadicadoNovedadesEntidadNegocio(per));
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
    
    public static com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades castNegocioEntidad(AsegRegistroNovedades obj) {
        com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades per = new com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades();
        per.setId(obj.getId());
        //COMPLETAR
        return per;
    }
    
    public String retornarConector(int i) {
        if (i == 0) {
            return "WHERE ";
        } else {
            return "AND ";
        }
    }
    
    public static AsegRadicadoNovedades castRadicadoNovedadesEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.AsegRadicadoNovedades per) {
        AsegRadicadoNovedades obj = new AsegRadicadoNovedades();
        obj.setId(per.getId());
        obj.setSoporteNovedad(per.getSoporteNovedad());
        obj.setHistoricoAfiliado(per.getHistoricoAfiliado());
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        if (per.getAsegAfiliadosId() != null) {
            obj.setAsegAfiliadosId(AfiliadoServicio.castEntidadNegocio(per.getAsegAfiliadosId()));
        }
        return obj;
    }

    public static AsegMaNovedades castMaestroNovedadesEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.AsegMaNovedades per) {
        AsegMaNovedades obj = new AsegMaNovedades();
        obj.setId(per.getId());
        obj.setCodigoNovedad(per.getCodigoNovedad());
        obj.setDescripcionNovedad(per.getDescripcionNovedad());
        obj.setRegimen(per.getRegimen());
        obj.setActivo(per.getActivo());
        obj.setCodigoNovedadPadre(per.getCodigoNovedadPadre());
        obj.setReporteNormativo(per.getReporteNormativo());
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        obj.setTerminalModifica(per.getTerminalMofica());// nombre malo
        return obj;
    }


}
