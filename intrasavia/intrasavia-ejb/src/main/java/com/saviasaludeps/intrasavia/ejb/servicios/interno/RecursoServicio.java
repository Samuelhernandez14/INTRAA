/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.interno;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.interno.Recurso;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.ejb.entidades.Personas;
import com.saviasaludeps.intrasavia.ejb.entidades.IntRecursos;
import com.saviasaludeps.intrasavia.ejb.entidades.Sistemas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.gestion.RecursoRemoto;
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
 * @author raul-palacios
 */
@Stateless
@Remote(RecursoRemoto.class)
@Local(RecursoLocal.class)
public class RecursoServicio extends GenericoServicio implements RecursoLocal, RecursoRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(r) "
                    + "FROM IntRecursos r "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "persona.documento":
                            strQuery += "AND r.personasId.documento LIKE '" + e.getValue() + "%' ";
                            break;
                        case "persona.nombreCompleto":
                            strQuery += "AND r.personasId.nombreCompleto LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "sistema.id":
                            strQuery += "AND r.sistemasId.id = " + (String) e.getValue() + " ";
                            break;
                    }
                }
            }
            Query query = getEntityManager().createQuery(strQuery);
            if (paramConsulta.getPadreId() != null) {
                query.setParameter("proyecto_id", paramConsulta.getPadreId());
            }
            if (paramConsulta.getUsuarioId() != null) {
                query.setParameter("usuario_id", (int) paramConsulta.getUsuarioId());
            }
            cant = (int) (long) query.getSingleResult();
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
    public List<Recurso> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Recurso> listResult = new ArrayList();
        try {
            String strQuery = "FROM IntRecursos r "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "persona.documento":
                            strQuery += "AND r.personasId.documento LIKE '" + e.getValue() + "%' ";
                            break;
                        case "persona.nombreCompleto":
                            strQuery += "AND r.personasId.nombreCompleto LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "sistema.id":
                            strQuery += "AND r.sistemasId.id = " + (String) e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "r." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "r.fechaInicio ASC";
            }
            Query query = getEntityManager().createQuery(strQuery);
            query.setFirstResult(paramConsulta.getPrimerRegistro());
            query.setMaxResults(paramConsulta.getRegistrosPagina());
            if (paramConsulta.getPadreId() != null) {
                query.setParameter("proyecto_id", paramConsulta.getPadreId());
            }
            if (paramConsulta.getUsuarioId() != null) {
                query.setParameter("usuario_id", (int) paramConsulta.getUsuarioId());
            }
            List<IntRecursos> list = query.getResultList();
            for (IntRecursos per : list) {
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
    public Recurso consultar(int id) throws Exception {
        Recurso objRes = null;
        try {
            objRes = castEntidadNegocio((IntRecursos) getEntityManager().find(IntRecursos.class, id));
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
    public int insertar(Recurso obj) throws Exception {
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
    public void actualizar(Recurso obj) throws Exception {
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
    public Recurso eliminar(int id) throws Exception {
        Recurso obj = null;
        try {
            IntRecursos ent = getEntityManager().find(IntRecursos.class, id);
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

    public static Recurso castEntidadNegocio(IntRecursos per) {
        Recurso obj = new Recurso();
        obj.setId(per.getId());
        Persona persona = new Persona(
                per.getPersonasId().getId(), 
                per.getPersonasId().getMaeTipoDocumento(), 
                per.getPersonasId().getDocumento(), 
                per.getPersonasId().getNombreCompleto()
        );
        obj.setPersona(persona);
        Sistema sistema = new Sistema(
                per.getSistemasId().getId(), 
                per.getSistemasId().getNombre(), 
                per.getSistemasId().getDescripcion(), 
                per.getSistemasId().getMaeTipoSistema());
        obj.setSistema(sistema);
        obj.setUsuario(per.getUsuario());
        obj.setActivo(per.getActivo());
        obj.setFechaInicio(per.getFechaInicio());  
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static IntRecursos castNegocioEntidad(Recurso obj) {
        IntRecursos per = new IntRecursos();
        per.setId(obj.getId());
        per.setPersonasId(new Personas(obj.getPersona().getId()));
        per.setSistemasId(new Sistemas(obj.getSistema().getId()));
        per.setUsuario(obj.getUsuario());
        per.setActivo(obj.isActivo());
        per.setFechaInicio(obj.getFechaInicio());        
        //Auditoria
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        return per;
    }

}
