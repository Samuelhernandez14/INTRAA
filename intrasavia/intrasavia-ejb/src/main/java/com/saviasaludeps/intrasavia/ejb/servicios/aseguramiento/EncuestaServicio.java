/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliados;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegEncuestaPreguntas;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegTabulacionEncuestas;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.EncuestaRemoto;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(EncuestaRemoto.class)
public class EncuestaServicio extends GenericoServicio implements EncuestaRemoto {

    @Override
    public AsegTabulacionEncuestas consultar(int id) throws Exception {
        AsegTabulacionEncuestas objRes = null;
        try {
            objRes = castEntidadNegocio((com.saviasaludeps.intrasavia.ejb.entidades.AsegTabulacionEncuestas) getEntityManager().find(com.saviasaludeps.intrasavia.ejb.entidades.AsegTabulacionEncuestas.class, id));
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
    public int insertar(AsegTabulacionEncuestas obj) throws Exception {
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
    public void actualizar(AsegTabulacionEncuestas obj) throws Exception {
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
    public AsegTabulacionEncuestas eliminar(int id) throws Exception {
        AsegTabulacionEncuestas obj = null;
        try {
            com.saviasaludeps.intrasavia.ejb.entidades.AsegTabulacionEncuestas ent = getEntityManager().find(com.saviasaludeps.intrasavia.ejb.entidades.AsegTabulacionEncuestas.class, id);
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
    public List<AsegTabulacionEncuestas> consultarTodos() throws Exception {
        List<AsegTabulacionEncuestas> listResult = new ArrayList();
        try {
            String strQuery = "FROM AsegTabulacionEncuestas p "
                    + "ORDER BY p.fechaHoraCrea DESC";
            List<com.saviasaludeps.intrasavia.ejb.entidades.AsegTabulacionEncuestas> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.AsegTabulacionEncuestas per : list) {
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

    public static AsegTabulacionEncuestas castEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.AsegTabulacionEncuestas per) {
        AsegTabulacionEncuestas obj = new AsegTabulacionEncuestas();
        obj.setId(per.getId());
        obj.setPrimerApellido(per.getPrimerApellido());
        obj.setSegundoApellido(per.getSegundoApellido());
        obj.setPrimerNombre(per.getPrimerNombre());
        obj.setSegundoNombre(per.getSegundoNombre());
        obj.setFechaNacimiento(per.getFechaNacimiento());
        obj.setUbicacionesId(per.getUbicacionesId());
        obj.setRespuesta(per.getRespuesta());
        obj.setObservacion(per.getObservacion());
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setUsuarioModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setUbicacionesId(per.getUbicacionesId());
        if (per.getAsegAfiliadosId()!= null) {
            obj.setAsegAfiliadosId(new AsegAfiliados(per.getAsegAfiliadosId().getId()));
        }
        if (per.getAsegEncuestaPreguntasId()!= null) {
            obj.setEncuestaPreguntasId(castEncuestaPreguntasEntidadNegocio(per.getAsegEncuestaPreguntasId()));
        }
        return obj;
    }
    
    public static Ubicacion castUbicacionEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.Ubicaciones per) {
        Ubicacion obj = new Ubicacion();
        if (per != null) {
            obj.setId(per.getId());
            obj.setNombre(per.getNombre());
            obj.setTipo(per.getTipo());
            obj.setPrefijo(per.getPrefijo());
        }
        return obj;
    }
    
    public static CntPrestadorSedes castPrestadorSedesEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes per) {
        CntPrestadorSedes obj = new CntPrestadorSedes();
        if (per != null) {
            obj.setId(Integer.SIZE);
            obj.setCodigoPrestador(per.getCodigoPrestador());
            obj.setNombreSede(per.getNombreSede());
            obj.setCodigoSede(per.getCodigoSede());
            obj.setEstadoSede(per.getEstadoSede());
            obj.setMunicipioDivipola(per.getMunicipioDivipola());
            obj.setClasePrestador(per.getClasePrestador());
            obj.setCodigoHabilitacionSede(per.getCodigoHabilitacionSede());
            obj.setNivelAtencion(per.getNivelAtencion());
            obj.setDescEstadoSede(per.getDescEstadoSede());
            obj.setDescClasePrestador(per.getDescClasePrestador());
        }
        return obj;
    }

    public static com.saviasaludeps.intrasavia.ejb.entidades.AsegTabulacionEncuestas castNegocioEntidad(AsegTabulacionEncuestas obj) {
        com.saviasaludeps.intrasavia.ejb.entidades.AsegTabulacionEncuestas per = new com.saviasaludeps.intrasavia.ejb.entidades.AsegTabulacionEncuestas();
        per.setId(obj.getId());
        per.setPrimerApellido(obj.getPrimerApellido());
        per.setSegundoApellido(obj.getSegundoApellido());
        per.setPrimerNombre(obj.getPrimerNombre());
        per.setSegundoNombre(obj.getSegundoNombre());
        per.setFechaNacimiento(obj.getFechaNacimiento());
        per.setUbicacionesId(obj.getUbicacionesId());
        per.setRespuesta(obj.getRespuesta());
        per.setObservacion(obj.getObservacion());
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setUsuarioModifica(obj.getTerminalModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setUbicacionesId(obj.getUbicacionesId());
        if (obj.getAsegAfiliadosId()!= null) {
            per.setAsegAfiliadosId(new com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados(obj.getAsegAfiliadosId().getId()));
        }
        if (obj.getEncuestaPreguntasId()!= null) {
            per.setAsegEncuestaPreguntasId(new com.saviasaludeps.intrasavia.ejb.entidades.AsegEncuestaPreguntas(obj.getEncuestaPreguntasId().getId()));
        }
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
    public List<AsegEncuestaPreguntas> consultarPreguntasEncuesta() throws Exception {
        List<AsegEncuestaPreguntas> listResult = new ArrayList();
        try {
            String strQuery = "FROM AsegEncuestaPreguntas p WHERE p.estado = 1 "
                    + "ORDER BY p.fechaHoraCrea DESC";
            List<com.saviasaludeps.intrasavia.ejb.entidades.AsegEncuestaPreguntas> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.AsegEncuestaPreguntas per : list) {
                listResult.add(castEncuestaPreguntasEntidadNegocio(per));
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

    public static AsegEncuestaPreguntas castEncuestaPreguntasEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.AsegEncuestaPreguntas per) {
        AsegEncuestaPreguntas obj = new AsegEncuestaPreguntas();
        obj.setId(per.getId());
        obj.setPregunta(per.getPregunta());
        obj.setNorma(per.getNorma());
        obj.setEstado(per.getEstado());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setUsuarioCrea(per.getUsuarioCrea());
        return obj;
    }
    
    @Override
    public List<AsegTabulacionEncuestas> consultarPorAfiliado(int id) throws Exception {
        List<AsegTabulacionEncuestas> listResult = new ArrayList();
        try {
            String strQuery = "FROM AsegTabulacionEncuestas p "
                    + " WHERE p.asegAfiliadosId.id = " + id
                    + "ORDER BY p.fechaHoraCrea DESC";
            List<com.saviasaludeps.intrasavia.ejb.entidades.AsegTabulacionEncuestas> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.AsegTabulacionEncuestas per : list) {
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

}
