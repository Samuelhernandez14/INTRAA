/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.servicios.dailys;

import com.saviasaludeps.intrasavia.dominio.dailys.DailyRegistro;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyTarea;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyTareaHistorico;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.DailyRegistros;
import com.saviasaludeps.intrasavia.ejb.entidades.DailyTareas;
import com.saviasaludeps.intrasavia.ejb.entidades.DailyTareasHistorico;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyTareaHistoricoRemoto;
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
@Remote(DailyTareaHistoricoRemoto.class)
@Local(DailyTareaHistoricoLocal.class)
public class DailyTareaHistoricoServicio extends GenericoServicio implements DailyTareaHistoricoLocal, DailyTareaHistoricoRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {

            String strQuery = "SELECT COUNT (d) FROM DailyTareasHistorico d"
                    + " WHERE 1 = 1";

            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND d.id = " + (String) e.getValue() + "";
                            break;
                        case "dailyTareasId":
                            strQuery += "AND  d.dailyTareasId  = " + (String) e.getValue() + "";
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
    public List<DailyTareaHistorico> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<DailyTareaHistorico> listResult = new ArrayList();
        try {

            // Consultar entidades de histórico (no COUNT)
            String strQuery = "SELECT d FROM DailyTareasHistorico d WHERE 1 = 1 ";

            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += "AND d.id = " + (String) e.getValue() + " ";
                            break;
                        case "dailyTareasId":
                            strQuery += "AND d.dailyTareasId = " + (String) e.getValue() + " ";
                            break;
                    }
                }
            }

            // Ordenar por fecha de creación descendente (requisito funcional)
            strQuery += "ORDER BY d.fechaHoraCrea DESC";

            Query query = getEntityManager().createQuery(strQuery);

            List<DailyTareasHistorico> list = query
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (DailyTareasHistorico per : list) {
                DailyTareaHistorico dailyTareaHistorico = castEntidadNegocio(per);
                listResult.add(dailyTareaHistorico);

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
    public int insertar(DailyTareaHistorico obj) throws java.lang.Exception {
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

    public static DailyTareaHistorico castEntidadNegocio(DailyTareasHistorico per) {
        DailyTareaHistorico obj = new DailyTareaHistorico();
        obj.setId(per.getId());
        // Tomar siempre la descripción propia del histórico
        obj.setDescripcion(per.getDescripcion());

        // Mapear auditoría de creación
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());

        if (per.getDailyTareasId() != null) {
            obj.setDailyTarea(castEntidadNegocio(per.getDailyTareasId()));
        }

        if (per.getDailyRegistrosId() != null) {
            obj.setDailyRegistro(castEntidadNegocio(per.getDailyRegistrosId()));
        }
        return obj;
    }

    public static DailyTarea castEntidadNegocio(DailyTareas per) {
        DailyTarea obj = new DailyTarea();
        obj.setId(per.getId());
        obj.setDescripcion(per.getDescripcion());
        obj.setNombre(per.getNombre());
        return obj;
    }

    public static DailyRegistro castEntidadNegocio(DailyRegistros per) {
        DailyRegistro obj = new DailyRegistro();
        obj.setId(per.getId());
        return obj;
    }

    public static DailyTareasHistorico castNegocioEntidad(DailyTareaHistorico obj) {
        DailyTareasHistorico per = new DailyTareasHistorico();
        per.setId(obj.getId());

        // Descripción del histórico
        per.setDescripcion(obj.getDescripcion());

        // Auditoría de creación
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());

        // Relación con registro (puede ser null cuando el histórico viene desde mantenimiento de tareas)
        if (obj.getDailyRegistro() != null) {
            per.setDailyRegistrosId(castNegocioEntidad(obj.getDailyRegistro()));
        } else {
            per.setDailyRegistrosId(null);
        }

        // Relación con tarea (obligatoria)
        if (obj.getDailyTarea() != null) {
            per.setDailyTareasId(castNegocioEntidad(obj.getDailyTarea()));
        } else {
            per.setDailyTareasId(null);
        }
        return per;
    }

    public static DailyRegistros castNegocioEntidad(DailyRegistro obj) {
        DailyRegistros per = new DailyRegistros();
        per.setId(obj.getId());
        return per;
    }

    public static DailyTareas castNegocioEntidad(DailyTarea obj) {
        DailyTareas per = new DailyTareas();
        per.setId(obj.getId());
        return per;
    }
}
