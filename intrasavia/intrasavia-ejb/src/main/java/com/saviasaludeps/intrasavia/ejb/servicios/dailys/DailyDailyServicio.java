/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.servicios.dailys;

import com.saviasaludeps.intrasavia.dominio.dailys.DailyDailys;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.ejb.entidades.DailyDaily;
import com.saviasaludeps.intrasavia.ejb.entidades.IntAreas;
import com.saviasaludeps.intrasavia.ejb.entidades.IntPersonas;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyDailyRemoto;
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
@Remote(DailyDailyRemoto.class)
@Local(DailyDailyLocal.class)
public class DailyDailyServicio extends GenericoServicio implements DailyDailyLocal, DailyDailyRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(d) FROM DailyDaily d "
                    + "WHERE 1 = 1";

            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += " AND d.id = " + (int) e.getValue() + " ";
                            break;
                        case "periodicidad":
                            strQuery += " AND d.periodicidad = '" + (String) e.getValue() + "' ";
                            break;
                        case "area.id":
                            strQuery += " AND d.intAreasId = " + (String) e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += " AND d.nombre LIKE '%" + (String) e.getValue() + "%' ";
                        case "dias":
                            strQuery += construirFiltroDias(e.getValue());
                            break;
                        case "tipo":
                            strQuery += "AND d.tipo LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "aplicaMensajeInicio":
                            strQuery += " AND d.aplicaMensajeInicio = '" + e.getValue().toString() + "' ";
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
    public List<DailyDailys> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<DailyDailys> listResult = new ArrayList();
        try {
            String strQuery = "FROM DailyDaily d "
                    + "WHERE 1 = 1";

            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += " AND d.id = " + (String) e.getValue() + " ";
                            break;
                        case "periodicidad":
                            strQuery += " AND d.periodicidad = '" + (String) e.getValue() + "' ";
                            break;
                        case "area.id":
                            strQuery += " AND d.intAreasId = " + (String) e.getValue() + " ";
                            break;
                        case "nombre":
                            strQuery += "AND d.nombre LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "dias":
                            strQuery += construirFiltroDias(e.getValue());
                            break;
                        case "tipo":
                            strQuery += " AND d.tipo LIKE '%" + (String) e.getValue() + "%' ";
                            break;
                        case "aplicaMensajeInicio":
                            strQuery += " AND d.aplicaMensajeInicio = '" + e.getValue().toString() + "' ";
                            break;

                    }
                }
            }

            strQuery += " ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "d." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "d.id DESC";
            }

            Query query = getEntityManager().createQuery(strQuery);

            List<DailyDaily> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();

            for (DailyDaily per : list) {
                DailyDailys dailyDaily = castEntidadNegocio(per);
                listResult.add(dailyDaily);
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
    public DailyDailys consultar(int id) throws Exception {
        DailyDailys objRes = null;
        try {
            DailyDaily entity = (DailyDaily) getEntityManager().find(DailyDaily.class, id);
            if (entity != null) {
                if (entity.getIntAreasId() != null) {
                    entity.getIntAreasId().getNombre();
                }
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
    public int insertar(DailyDailys obj) throws Exception {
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
    public void actualizar(DailyDailys obj) throws Exception {
        try {
            String hql = "UPDATE DailyDaily SET "
                    + " nombre = :nombre, "
                    + " periodicidad = :periodicidad, "
                    + " dias = :dias, "
                    + " intAreasId = :intAreasId, "
                    + " tipo = :tipo, "
                    + " fechaFin =:fechaFin, "
                    + " aplicaMensajeInicio =: aplicaMensajeInicio, "
                    + " usuarioModifica = :usuarioModifica, "
                    + " terminalModifica = :terminalModifica, "
                    + " fechaHoraModifica = :fechaHoraModifica, "
                    + " terminalModifica = :terminalModifica "
                    + " WHERE id = :id";

            Query query = getEntityManager().createQuery(hql);
            query.setParameter("nombre", obj.getNombre());
            query.setParameter("periodicidad", obj.getPeriodicidad());
            query.setParameter("dias", obj.getDias());
            IntAreas area = getEntityManager().find(IntAreas.class, obj.getArea().getId());
            query.setParameter("intAreasId", area);
            query.setParameter("tipo", obj.getTipo());
            query.setParameter("fechaFin", obj.getFechaFin());
            query.setParameter("aplicaMensajeInicio", obj.isAplicaMensaje());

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
    public DailyDailys eliminar(int id) throws Exception {
        DailyDailys obj = null;
        try {
            DailyDaily ent = getEntityManager().find(DailyDaily.class, id);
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

    public static DailyDailys castEntidadNegocio(DailyDaily per) {
        DailyDailys obj = new DailyDailys();
        obj.setId(per.getId());
        obj.setNombre(per.getNombre());
        obj.setDias(per.getDias());
        if (per.getIntAreasId() != null) {
            obj.setArea(castEntidadNegocio(per.getIntAreasId()));
        }
        obj.setTipo(per.getTipo());
        obj.setFechaFin(per.getFechaFin());
        obj.setPeriodicidad(per.getPeriodicidad());
        obj.setAplicaMensaje(per.getAplicaMensajeInicio());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static Area castEntidadNegocio(IntAreas per) {

        Area obj = new Area();
        obj.setId(per.getId());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        obj.setPersona(castEntidadNegocio(per.getPersonasId()));
        return obj;

    }

    public static Persona castEntidadNegocio(IntPersonas per) {
        Persona obj = new Persona();
        obj.setId(per.getId());
        obj.setNombreCompleto(per.getNombreCompleto());
        return obj;
    }

    public static DailyDaily castNegocioEntidad(DailyDailys obj) {
        DailyDaily per = new DailyDaily();
        per.setId(obj.getId());
        per.setNombre(obj.getNombre());
        per.setPeriodicidad(obj.getPeriodicidad());
        per.setDias(obj.getDias());

        // Manejar área con validación de null
        if (obj.getArea() != null) {
            IntAreas area = new IntAreas();
            area.setId(obj.getArea().getId());
            per.setIntAreasId(area);
        }

        per.setTipo(obj.getTipo());
        per.setFechaFin(obj.getFechaFin());
        per.setAplicaMensajeInicio(obj.isAplicaMensaje());
        // Campos de auditoría
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());

        return per;
    }

    private String construirFiltroDias(Object diasValue) {
        if (diasValue == null) {
            return "";
        }

        String[] diasSeleccionados;

        // Manejar tanto array como string
        if (diasValue instanceof String[]) {
            diasSeleccionados = (String[]) diasValue;
        } else if (diasValue instanceof String) {
            String stringValue = (String) diasValue;
            if (stringValue.trim().isEmpty()) {
                return "";
            }
            diasSeleccionados = stringValue.split(",");
        } else {
            return "";
        }

        if (diasSeleccionados.length == 0) {
            return "";
        }

        StringBuilder filtro = new StringBuilder(" AND (");
        boolean primerElemento = true;

        for (String dia : diasSeleccionados) {
            dia = dia.trim();
            if (!dia.isEmpty()) {
                if (!primerElemento) {
                    filtro.append(" OR ");
                }
                filtro.append("d.dias LIKE '%").append(dia).append("%'");
                primerElemento = false;
            }
        }

        filtro.append(")");
        return primerElemento ? "" : filtro.toString(); // Si no hay elementos válidos, retornar vacío
    }

}
