/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.registro;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.ejb.entidades.Sistemas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.ejb.entidades.Empresas;
import com.saviasaludeps.intrasavia.ejb.entidades.Personas;
import com.saviasaludeps.intrasavia.negocio.registro.SistemaRemoto;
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
@Remote(SistemaRemoto.class)
@Local(SistemaLocal.class)
public class SistemaServicio extends GenericoServicio implements SistemaLocal, SistemaRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(s) FROM Sistemas s "
                    + "WHERE s.empresasId.id = :empresaid ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "maeTipoSistema":
                            strQuery += "AND s.maeTipoSistema = " + (String) e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND s.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "persona.id":
                            strQuery += "AND s.personasId.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .setParameter("empresaid", paramConsulta.getEmpresaId())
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
    public List<Sistema> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Sistema> listResult = new ArrayList();
        try {
            String strQuery = "FROM Sistemas s "
                    + "WHERE s.empresasId.id = :empresaid ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "maeTipoSistema":
                            strQuery += "AND s.maeTipoSistema = " + (String) e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND s.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "persona.id":
                            strQuery += "AND s.personasId.id = " + e.getValue() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "s." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "s.fechaHoraCrea DESC";
            }
            List<Sistemas> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("empresaid", paramConsulta.getEmpresaId())
                    .getResultList();
            for (Sistemas per : list) {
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
    public Sistema consultar(int id) throws Exception {
        Sistema objRes = null;
        try {
            Object pp = getEntityManager().find(Sistemas.class, id);
            objRes = castEntidadNegocio((Sistemas) getEntityManager().find(Sistemas.class, id));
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
    public int insertar(Sistema obj) throws Exception {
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
    public void actualizar(Sistema obj) throws Exception {
        try {
//            getEntityManager().merge(castNegocioEntidad(obj));
            String hql = "UPDATE Sistemas SET "
                    + "maeTipoSistema = :maeTipoSistema, "
                    + "nombre = :nombre, "
                    + "descripcion = :descripcion, "
                    + "personasId.id = :personasId, "
                    + "usuarioModifica = :usuarioModifica, "
                    + "terminalModifica = :terminalModifica, "
                    + "fechaHoraModifica = :fechaHoraModifica "
                    + "WHERE id = :id";
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("maeTipoSistema", obj.getMaeTipoSistema());
            query.setParameter("nombre", obj.getNombre());
            query.setParameter("descripcion", obj.getDescripcion());
            query.setParameter("personasId", obj.getPersona().getId());
            query.setParameter("usuarioModifica", obj.getUsuarioModifica());
            query.setParameter("terminalModifica", obj.getTerminalModifica());
            query.setParameter("fechaHoraModifica", obj.getFechaHoraModifica());
            query.setParameter("id", obj.getId());
            query.executeUpdate();
        } catch (NoResultException e) {
            Exception(ACTUALIZAR, "No se encontro registro para editar");
        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public Sistema eliminar(int id) throws Exception {
        Sistema obj = null;
        try {
            Sistemas ent = getEntityManager().find(Sistemas.class, id);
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
    public List<Sistema> consultarTodos(int empresaId) throws Exception {
        List<Sistema> listResult = new ArrayList();
        try {
            String strQuery = "FROM Sistemas p "
                    + "WHERE p.empresasId.id = :empresaid "
                    + "ORDER BY p.nombre ASC";
            List<Sistemas> list = getEntityManager().createQuery(strQuery)
                    .setParameter("empresaid", empresaId)
                    .getResultList();
            for (Sistemas per : list) {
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

    public static Sistema castEntidadNegocio(Sistemas per) {
        Sistema obj = new Sistema();
        obj.setId(per.getId());
        obj.setMaeTipoSistema(per.getMaeTipoSistema());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        if (per.getPersonasId() != null) {
            Persona persona = new Persona(per.getPersonasId().getId());
            persona.setNombres(per.getPersonasId().getNombres());
            persona.setApellidos(per.getPersonasId().getApellidos());
            persona.setNombreCompleto(per.getPersonasId().getNombreCompleto());
            persona.setMaeEstado(per.getPersonasId().getMaeEstado());
//            if (per.getPersonasId().getAreasId() != null) {
//                Area area = new Area(per.getPersonasId().getId());
//                area.setNombre(per.getPersonasId().getAreasId().getNombre());
//                area.setId(per.getPersonasId().getAreasId().getId());
//                persona.setArea(area);
//            }
            obj.setPersona(persona);
        }

        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static Sistemas castNegocioEntidad(Sistema obj) {
        Sistemas per = new Sistemas();
        per.setId(obj.getId());
        per.setEmpresasId(new Empresas(obj.getEmpresa().getId()));
        per.setMaeTipoSistema(obj.getMaeTipoSistema());
        per.setNombre(obj.getNombre());
        per.setDescripcion(obj.getDescripcion());
        if (obj.getPersona() != null) {
            per.setPersonasId(new Personas(obj.getPersona().getId()));
        }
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
