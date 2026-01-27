/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.servicios.dailys;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyDailys;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyDia;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyRegistro;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyTarea;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.ejb.entidades.DailyDias;
import com.saviasaludeps.intrasavia.ejb.entidades.DailyRegistros;
import com.saviasaludeps.intrasavia.ejb.entidades.DailyTareas;
import com.saviasaludeps.intrasavia.ejb.entidades.GnUsuarios;
import com.saviasaludeps.intrasavia.ejb.entidades.IntAreas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyRegistroRemoto;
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
 * @author AYPUERTA03-0347
 */
@Stateless
@Remote(DailyRegistroRemoto.class)
@Local(DailyRegistroLocal.class)
public class DailyRegistroServicio extends GenericoServicio implements DailyRegistroLocal, DailyRegistroRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(d) FROM DailyRegistros d"
                    + " WHERE 1 = 1";

            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND d.id = " + (String) e.getValue() + "";
                            break;
                        case "dailyDiasId":
                            strQuery += "AND  d.dailyDiasId = " + (String) e.getValue() + "";
                            break;
                        case "gnUsuariosId":
                            strQuery += " AND d.gnUsuariosId =  " + (String) e.getValue() + "";
                            break;
                    }
                }
            }

            Query query = getEntityManager().createQuery(strQuery);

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
    public List<DailyRegistro> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<DailyRegistro> listResult = new ArrayList();
        try {
            String strQuery = " FROM DailyRegistros d "
                    + " WHERE 1 = 1 ";

            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND d.id" + (String) e.getValue() + "";
                            break;
                        case "dailyDiasId":
                            strQuery += "AND  d.dailyDiasId = " + (String) e.getValue() + "";
                            break;
                        case "gnUsuariosId":
                            strQuery += "AND d.gnUsuariosId = " + (String) e.getValue() + "";
                            break;
                    }
                }
            }

            strQuery += " ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "d." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "DESC" : "ASC");
            } else {
                strQuery += "d.id DESC";
            }

            Query query = getEntityManager().createQuery(strQuery);

            List<DailyRegistros> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();

            for (DailyRegistros per : list) {
                DailyRegistro dailyRegistro = castEntidadNegocio(per);
                listResult.add(dailyRegistro);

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
    public int consultarCantidadListaTodos(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(d) FROM DailyRegistros d"
                    + "WHERE 1 = 1";

            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "dailyDiasId":
                            strQuery += "AND  d.dailyDiasId.id" + (String) e.getValue() + "";
                            break;
                    }
                }
            }

            Query query = getEntityManager().createQuery(strQuery);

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
    public List<DailyRegistro> consultarListaTodos(ParamConsulta paramConsulta) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public DailyRegistro consultar(int id) throws java.lang.Exception {
        DailyRegistro objRes = null;
        try {
            DailyRegistros entity = (DailyRegistros) getEntityManager().find(DailyRegistros.class, id);
            if (entity != null) {
                objRes = castEntidadNegocio(entity);
            }
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return objRes;
    }

    @Override
    public int insertar(DailyRegistro obj) throws java.lang.Exception {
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
    public void actualizar(DailyRegistro obj) throws java.lang.Exception {
        try {
            String hql = "UPDATE DailyRegistros SET "
                    + " descripcion = :descripcion,"
                    + " impedimento = :impedimento,"
                    + " dailyDiasId = :dailyDiasId,"
                    + " dailyTareasIdHice = :dailyTareasIdHice,"
                    + " dailyTareasIdHace = :dailyTareasIdHace,"
                    + " usuarioModifica = :usuarioModifica, "
                    + " terminalModifica = :terminalModifica, "
                    + " fechaHoraModifica = :fechaHoraModifica, "
                    + " terminalModifica = :terminalModifica "
                    + " WHERE id = :id";

             Query query = getEntityManager().createQuery(hql);
            query.setParameter("descripcion", obj.getDescripcion());
            query.setParameter("impedimento", obj.getImpedimento());
            DailyDias dia = getEntityManager().find(DailyDias.class, obj.getDailyDia().getId());
            query.setParameter("dailyDiasId", dia);
            DailyTareas tarea = getEntityManager().find(DailyTareas.class, obj.getHice().getId());
            query.setParameter("dailyTareasIdHice", tarea);
            query.setParameter("dailyTareasIdHace", tarea);
            query.setParameter("usuarioModifica", obj.getUsuarioModifica());
            query.setParameter("terminalModifica", obj.getTerminalModifica());
            query.setParameter("fechaHoraModifica", obj.getFechaHoraModifica());
            query.setParameter("fechaHoraModifica", obj.getFechaHoraModifica());

            query.setParameter("id", obj.getId());

            query.executeUpdate();
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public DailyRegistro eliminar(int id) throws java.lang.Exception {
        DailyRegistro obj = null;
        try {
            DailyRegistros ent = getEntityManager().find(DailyRegistros.class, id);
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

    public static DailyRegistro castEntidadNegocio(DailyRegistros per) {
        DailyRegistro obj = new DailyRegistro();
        obj.setId(per.getId());
        obj.setImpedimento(per.getImpedimento());
        obj.setTipo(per.getTipo());
        if (per.getDailyDiasId() != null) {
            obj.setDailyDia(castEntidadNegocio(per.getDailyDiasId()));
        }

        if (per.getGnUsuariosId() != null) {
            obj.setUsuario(castEntidadNegocio(per.getGnUsuariosId()));

        }

        if (per.getDailyTareasIdHace() != null) {
            obj.setHace(castEntidadNegocio(per.getDailyTareasIdHace()));
        }

        if (per.getDailyTareasIdHice() != null) {
            obj.setHice(castEntidadNegocio(per.getDailyTareasIdHice()));

        }

        obj.setDescripcion(per.getDescripcion());
        return obj;

    }

    public static Usuario castEntidadNegocio(GnUsuarios per) {
        Usuario obj = new Usuario();
        obj.setId(per.getId());
        obj.setActivo(per.getActivo());
        obj.setNombre(per.getNombre());
        return obj;
    }

    public static DailyDia castEntidadNegocio(DailyDias per) {
        DailyDia obj = new DailyDia();
        obj.setId(per.getId());
        obj.setFecha(per.getFecha());
        if (per.getIntAreasId() != null) {
            obj.setArea(castEntidadNegocio(per.getIntAreasId()));
        }

        if (per.getDailyDailyId() != null) {
            obj.setDailyDaily(new DailyDailys(per.getDailyDailyId().getId()));
        }

        return obj;
    }

    public static Area castEntidadNegocio(IntAreas per) {

        Area obj = new Area();
        obj.setId(per.getId());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        return obj;

    }

    public static DailyDailys castEntidadNegocio(DailyDailys per) {
        DailyDailys obj = new DailyDailys();
        obj.setId(per.getId());
        obj.setDias(per.getDias());
        obj.setPeriodicidad(per.getPeriodicidad());
        return obj;
    }

    public static DailyTarea castEntidadNegocio(DailyTareas per) {
        DailyTarea obj = new DailyTarea();
        obj.setId(per.getId());
        obj.setDescripcion(per.getDescripcion());
        obj.setEstado(per.getEstado());
        obj.setFechaFin(per.getFechaFin());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        obj.setFechaInicio(per.getFechaInicio());
        obj.setNombre(per.getNombre());
        obj.setPersona(new Persona(per.getPersonasId().getId()));
        return obj;
    }

    public static DailyRegistros castNegocioEntidad(DailyRegistro obj) {
        DailyRegistros per = new DailyRegistros();
        per.setId(obj.getId());
        if (obj.getDailyDia() != null) {
            DailyDias dia = new DailyDias();
            dia.setId(obj.getDailyDia().getId());
            per.setDailyDiasId(dia);
        }
        if (obj.getUsuario() != null) {
            GnUsuarios usuario = new GnUsuarios();
            usuario.setId(obj.getUsuario().getId());
            per.setGnUsuariosId(usuario);
        }

        if (obj.getHice() != null) {
            DailyTareas hice = new DailyTareas();
            hice.setId(obj.getHice().getId());
            per.setDailyTareasIdHace(hice);
            per.setDailyTareasIdHice(hice);
        }

        per.setImpedimento(obj.getImpedimento());
        per.setDescripcion(obj.getDescripcion());
        //AUDITORIA
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        per.setTipo(0);
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setTerminalModifica(obj.getTerminalModifica());

        return per;
    }

}
