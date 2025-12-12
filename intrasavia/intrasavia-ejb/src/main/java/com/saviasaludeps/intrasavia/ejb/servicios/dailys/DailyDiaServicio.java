/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.servicios.dailys;

import com.saviasaludeps.intrasavia.dominio.dailys.DailyDailys;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyDia;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.ejb.entidades.DailyDaily;
import com.saviasaludeps.intrasavia.ejb.entidades.DailyDias;
import com.saviasaludeps.intrasavia.ejb.entidades.IntAreas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyDiaRemoto;
import java.util.ArrayList;
import java.util.Date;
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
@Remote(DailyDiaRemoto.class)
@Local(DailyDiaLocal.class)
public class DailyDiaServicio extends GenericoServicio implements DailyDiaLocal, DailyDiaRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(d) FROM DailyDias d "
                    + "WHERE 1 = 1";

            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += " AND d.id " + (String) e.getValue() + " ";
                            break;
                        case "intAreasId":
                            strQuery += " AND d.intAreasId.id " + (String) e.getValue() + " ";
                            break;
                        case "dailyDailyId":
                            strQuery += " AND d.dailyDailyId.id " + (String) e.getValue() + " ";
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
    public List<DailyDia> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<DailyDia> listResult = new ArrayList();
        try {
            String strQuery = "FROM DailyDias d "
                    + "WHERE 1 = 1";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += " AND d.id " + (String) e.getValue() + " ";
                            break;
                        case "intAreasId":
                            strQuery += " AND d.intAreasId.id " + (String) e.getValue() + " ";
                            break;
                        case "dailyDailyId":
                            strQuery += " AND d.dailyDailyId = " + e.getValue().toString() + " ";
                            break;
                    }
                }
            }

            strQuery += " ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "d." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "d.fecha DESC";
            }

            Query query = getEntityManager().createQuery(strQuery);

            List<DailyDias> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();

            for (DailyDias per : list) {
                DailyDia dailyDia = castEntidadNegocio(per);
                listResult.add(dailyDia);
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
    public DailyDia consultar(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int insertar(DailyDia obj) throws java.lang.Exception {
        int id = 0;
        try {
            id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(id);
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }

        return id;
    }

    @Override
    public void actualizar(DailyDia obj) throws Exception {
        try {
            String hql = "UPDATE DailyDias SET fecha = :fecha";

            if (obj.getArea() != null) {
                hql += ", intAreasId = :intAreasId";
            }

            if (obj.getDailyDaily() != null) {
                hql += ", dailyDailyId = :dailyDailyId";
            }

            hql += ", usuarioCrea = :usuarioCrea"
                    + ", terminalCrea = :terminalCrea"
                    + ", fechaHoraCrea = :fechaHoraCrea"
                    + ", usuarioModifica = :usuarioModifica"
                    + ", terminalModifica = :terminalModifica"
                    + ", fechaHoraModifica = :fechaHoraModifica"
                    + " WHERE id = :id";

            Query query = getEntityManager().createQuery(hql);

            query.setParameter("fecha", obj.getFecha());
            if (obj.getArea() != null) {
                IntAreas area = getEntityManager().find(IntAreas.class, obj.getArea().getId());
                // si existe esa relación
                query.setParameter("intAreasId", area);

            }
            if (obj.getDailyDaily() != null) {
                DailyDaily daily = getEntityManager().find(DailyDaily.class, obj.getDailyDaily().getId());
                query.setParameter("dailyDailyId", daily);
            }
            query.setParameter("usuarioCrea", obj.getUsuarioCrea());
            query.setParameter("terminalCrea", obj.getTerminalCrea());
            query.setParameter("fechaHoraCrea", obj.getFechaHoraCrea());
            query.setParameter("usuarioModifica", obj.getUsuarioModifica());
            query.setParameter("terminalModifica", obj.getTerminalModifica());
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
    public DailyDia eliminar(int id) throws Exception {
        DailyDia obj = null;
        try {
            DailyDias ent = getEntityManager().find(DailyDias.class, id);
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
    public int consultarCantidadPorDaily(int dailyId) throws Exception {
        try {
            String strQuery = "SELECT COUNT(d) FROM DailyDias d WHERE d.dailyDailyId.id = :dailyId";
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("dailyId", dailyId);
            return (int) (long) query.getSingleResult();
        } catch (Exception e) {
            System.err.println("Error consultando cantidad por daily: " + e.getMessage());
            return 0;
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public List<DailyDia> consultarListaPorDaily(int dailyId, ParamConsulta pc) throws Exception {
        List<DailyDia> listResult = new ArrayList<>();
        try {
            String orderBy = "d.fecha DESC"; 

            if (pc.getListaOrden() != null && !pc.getListaOrden().isEmpty()) {
                StringBuilder orderClause = new StringBuilder();
                for (Map.Entry<String, String> entry : pc.getListaOrden().entrySet()) {
                    String campo = entry.getKey();
                    String orden = entry.getValue();

                    if (orderClause.length() > 0) {
                        orderClause.append(", ");
                    }

                    String campoEntidad = mapearCampo(campo);
                    orderClause.append(campoEntidad).append(" ").append(orden);
                }

                if (orderClause.length() > 0) {
                    orderBy = orderClause.toString();
                }
            }

            String strQuery = "FROM DailyDias d WHERE d.dailyDailyId.id = :dailyId ORDER BY " + orderBy;
            Query query = getEntityManager().createQuery(strQuery);
            query.setParameter("dailyId", dailyId);

            // Aplicar paginación
            if (pc.getRegistrosPagina() > 0) {
                query.setFirstResult(pc.getPrimerRegistro());
                query.setMaxResults(pc.getRegistrosPagina());
            }

            List<DailyDias> list = query.getResultList();
            for (DailyDias per : list) {
                DailyDia dailyDia = castEntidadNegocio(per);
                listResult.add(dailyDia);
            }
        } catch (Exception e) {
            System.err.println("Error consultando lista por daily: " + e.getMessage());
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    private String mapearCampo(String campoFrontend) {
        switch (campoFrontend) {
            case "fecha":
                return "d.fecha";

            default:
                return "d.fecha";
        }
    }

    public static DailyDia castEntidadNegocio(DailyDias per) {
        if (per == null) {
            return null;
        }

        DailyDia obj = new DailyDia();
        obj.setId(per.getId());
        obj.setFecha(per.getFecha());
        obj.setArea(castEntidadNegocio(per.getIntAreasId()));
        obj.setDailyDaily(castEntidadNegocio(per.getDailyDailyId()));
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        return obj;
    }

    public static Area castEntidadNegocio(IntAreas per) {

        Area obj = new Area();
        obj.setId(per.getId());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        return obj;

    }

    public static DailyDailys castEntidadNegocio(DailyDaily per) {
        DailyDailys obj = new DailyDailys();
        obj.setId(per.getId());
        obj.setNombre(per.getNombre());
        obj.setDias(per.getDias());
        if (per.getIntAreasId() != null) {
            obj.setArea(castEntidadNegocio(per.getIntAreasId()));
        }
        obj.setPeriodicidad(per.getPeriodicidad());
        return obj;
    }

    public static Area castEntidadNegocioArea(IntAreas per) {
        if (per == null) {
            return null;
        }

        Area obj = new Area();
        obj.setId(per.getId());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        return obj;
    }

    public static DailyDailys castEntidadNegocioDailyDaily(DailyDaily per) {
        if (per == null) {
            return null;
        }

        DailyDailys obj = new DailyDailys();
        obj.setId(per.getId());
        obj.setDias(per.getDias());
        obj.setPeriodicidad(per.getPeriodicidad());

        // Manejar área del daily si está cargada
        if (per.getIntAreasId() != null) {
            obj.setArea(castEntidadNegocioArea(per.getIntAreasId()));
        }

        return obj;
    }

    public static DailyDias castNegocioEntidad(DailyDia obj) {
        if (obj == null) {
            return null;
        }

        DailyDias entidad = new DailyDias();

        // Campos principales
        entidad.setFecha(obj.getFecha());

        // Asociar Daily
        if (obj.getDailyDaily() != null && obj.getDailyDaily().getId() != null) {
            DailyDaily daily = new DailyDaily();
            daily.setId(obj.getDailyDaily().getId());
            entidad.setDailyDailyId(daily);
        }

        // Asociar Área
        if (obj.getArea() != null && obj.getArea().getId() != null) {
            IntAreas area = new IntAreas();
            area.setId(obj.getArea().getId());
            entidad.setIntAreasId(area);
        }

        entidad.setUsuarioCrea(obj.getUsuarioCrea());
        entidad.setTerminalCrea(obj.getTerminalCrea());
        entidad.setFechaHoraCrea(obj.getFechaHoraCrea());

        return entidad;
    }
}
