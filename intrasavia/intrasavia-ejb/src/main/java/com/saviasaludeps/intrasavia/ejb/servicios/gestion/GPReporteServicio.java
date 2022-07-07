package com.saviasaludeps.intrasavia.ejb.servicios.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.GpReporteActividad;
import com.saviasaludeps.intrasavia.dominio.gestion.GpReporteTarea;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.gestion.GpReporteRemoto;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TemporalType;

@Stateless
@Remote(GpReporteRemoto.class)
@Local(GPReporteLocal.class)
public class GPReporteServicio extends GenericoServicio implements GPReporteLocal, GpReporteRemoto {

    @Override
    public List<GpReporteTarea> consultarTareasVencidasSinTerminar(int empresaId, int tipo, ParamConsulta paramConsulta) throws Exception {
        List<GpReporteTarea> listResult = new ArrayList();
        String tipoFecha = "";
        try {
            switch (tipo) {
                case (GpReporteTarea.TIPO_DIARIO):
                    tipoFecha = "t.fecha_inicio";
                    break;
                case (GpReporteTarea.TIPO_MENSUAL):
                    tipoFecha = "DATE_FORMAT(t.fecha_inicio, '%Y-%m')";
                    break;
                case (GpReporteTarea.TIPO_ANUAL):
                    tipoFecha = "DATE_FORMAT(t.fecha_inicio, '%Y')";
                    break;
            }
            String nativeQuery = "SELECT COUNT(*), "
                    + tipoFecha + " "
                    + "FROM gp_tareas t "
                    + "INNER JOIN gp_agrupadores a ON a.id = t.gp_agrupadores_id "
                    + "INNER JOIN gp_proyectos p ON p.id = a.gp_proyectos_id "
                    + "INNER JOIN int_personas pr ON pr.id = t.personas_id "
                    + "INNER JOIN int_personas pc ON pc.id = t.personas_id_crea "
                    + "INNER JOIN int_areas ar ON ar.id = pr.areas_id "
                    + "INNER JOIN int_areas ac ON ac.id = pc.areas_id "
                    + "LEFT JOIN gn_maestros m ON m.id = pr.mae_sede_id "
                    + "WHERE t.estado IN (0,1)  AND (t.fecha_fin_real IS NULL ) "
                    + "AND t.recurrencia = 0 "
                    + "AND t.fecha_fin >= CURDATE() "
                    + "AND p.empresas_id = :empresa_id ";
            //PARAMCONSULTA2-3 RANGO FECHA INICIO
            if (paramConsulta.getParametroConsulta2() != null) {
                nativeQuery += "AND t.fecha_inicio >= :fh_inicio ";
            }
            if (paramConsulta.getParametroConsulta3() != null) {
                nativeQuery += "AND t.fecha_inicio <= :fh_fin ";
            }
            //ESTADOS DEL PROYECTO ASOCIADO A LA TAREA
            if (paramConsulta.getParametroConsulta4() != null) {
                Integer[] estados = (Integer[]) paramConsulta.getParametroConsulta4();
                boolean primero = true;
                for (int i = 0; i <= (estados.length - 1); i++) {
                    if (primero) {
                        nativeQuery += "AND (p.estado = " + estados[i] + " ";
                        primero = false;
                    } else {
                        nativeQuery += "OR p.estado = " + estados[i] + " ";
                    }
                }
                nativeQuery += ") ";
            }
            //PROYECTO
            if (paramConsulta.getParametroConsulta5() != null) {
                nativeQuery += "AND (p.id = :proyecto_id) ";
            }
            //CARPETA
            if (paramConsulta.getParametroConsulta6() != null) {
                nativeQuery += "AND (a.id = :agrupador_id) ";
            }
            //PERSONA
            if (paramConsulta.getParametroConsulta7() != null) {
                nativeQuery += "AND (t.personas_id = :persona_id) ";
            }
            //SEDE 
            if (paramConsulta.getParametroConsulta8() != null) {
                nativeQuery += "AND (m.id = :sede_id) ";
            }
            //AREA DE LA TAREA
            if (paramConsulta.getParametroConsulta9() != null) {
                nativeQuery += "AND (ar.id = :area_id) ";
            }
            nativeQuery += "GROUP BY " + tipoFecha + " ";
            nativeQuery += "ORDER BY " + tipoFecha + " ASC ";
            Query query = em.createNativeQuery(nativeQuery);
            //PARAMETROS DE LA CONSULTA
            query.setParameter("empresa_id", empresaId);
            if (paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            }
            if (paramConsulta.getParametroConsulta3() != null) {
                query.setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta3()), TemporalType.TIMESTAMP);
            }
            if (paramConsulta.getParametroConsulta5() != null) {
                query.setParameter("proyecto_id", (int) paramConsulta.getParametroConsulta5());
            }
            if (paramConsulta.getParametroConsulta6() != null) {
                query.setParameter("agrupador_id", (int) paramConsulta.getParametroConsulta6());
            }
            if (paramConsulta.getParametroConsulta7() != null) {
                query.setParameter("persona_id", (int) paramConsulta.getParametroConsulta7());
            }
            if (paramConsulta.getParametroConsulta8() != null) {
                query.setParameter("sede_id", (int) paramConsulta.getParametroConsulta8());
            }
            if (paramConsulta.getParametroConsulta9() != null) {
                query.setParameter("area_id", (int) paramConsulta.getParametroConsulta8());
            }
            List<Object[]> lstObj = query.getResultList();
            for (Object[] per : lstObj) {
                listResult.add(castTareaReportesToReporte(per, tipo));
            }
        } catch (NoResultException e) {
            listResult = null;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    @Override
    public List<GpReporteTarea> consultarTareasFinalizadas(int empresaId, int tipo, ParamConsulta paramConsulta) throws java.lang.Exception {
        List<GpReporteTarea> listResult = new ArrayList();
        String tipoFecha = "";
        try {
            switch (tipo) {
                case (GpReporteTarea.TIPO_DIARIO):
                    tipoFecha = "t.fecha_inicio";
                    break;
                case (GpReporteTarea.TIPO_MENSUAL):
                    tipoFecha = "DATE_FORMAT(t.fecha_inicio, '%Y-%m')";
                    break;
                case (GpReporteTarea.TIPO_ANUAL):
                    tipoFecha = "DATE_FORMAT(t.fecha_inicio, '%Y')";
                    break;
            }
            String nativeQuery = "SELECT COUNT(*), "
                    + tipoFecha + " "
                    + "FROM gp_tareas t "
                    + "INNER JOIN gp_agrupadores a ON a.id = t.gp_agrupadores_id "
                    + "INNER JOIN gp_proyectos p ON p.id = a.gp_proyectos_id "
                    + "INNER JOIN int_personas pr ON pr.id = t.personas_id "
                    + "INNER JOIN int_personas pc ON pc.id = t.personas_id_crea "
                    + "INNER JOIN int_areas ar ON ar.id = pr.areas_id "
                    + "INNER JOIN int_areas ac ON ac.id = pc.areas_id "
                    + "LEFT JOIN gn_maestros m ON m.id = pr.mae_sede_id "
                    + "WHERE t.estado = 3 AND (t.fecha_fin_real IS NOT NULL ) "
                    + "AND t.recurrencia = 0 "
                    + "AND p.empresas_id = :empresa_id ";
            //PARAMCONSULTA2-3 RANGO FECHA INICIO
            if (paramConsulta.getParametroConsulta2() != null) {
                nativeQuery += "AND t.fecha_inicio >= :fh_inicio ";
            }
            if (paramConsulta.getParametroConsulta3() != null) {
                nativeQuery += "AND t.fecha_inicio <= :fh_fin ";
            }
            //ESTADOS DEL PROYECTO ASOCIADO A LA TAREA
            if (paramConsulta.getParametroConsulta4() != null) {
                Integer[] estados = (Integer[]) paramConsulta.getParametroConsulta4();
                boolean primero = true;
                for (int i = 0; i <= (estados.length - 1); i++) {
                    if (primero) {
                        nativeQuery += "AND (p.estado = " + estados[i] + " ";
                        primero = false;
                    } else {
                        nativeQuery += "OR p.estado = " + estados[i] + " ";
                    }
                }
                nativeQuery += ") ";
            }
            //PROYECTO
            if (paramConsulta.getParametroConsulta5() != null) {
                nativeQuery += "AND (p.id = :proyecto_id) ";
            }
            //CARPETA
            if (paramConsulta.getParametroConsulta6() != null) {
                nativeQuery += "AND (a.id = :agrupador_id) ";
            }
            //PERSONA
            if (paramConsulta.getParametroConsulta7() != null) {
                nativeQuery += "AND (t.personas_id = :persona_id) ";
            }
            //SEDE 
            if (paramConsulta.getParametroConsulta8() != null) {
                nativeQuery += "AND (m.id = :sede_id) ";
            }
            //AREA DE LA TAREA
            if (paramConsulta.getParametroConsulta9() != null) {
                nativeQuery += "AND (ar.id = :area_id) ";
            }
            nativeQuery += "GROUP BY " + tipoFecha + " ";
            nativeQuery += "ORDER BY " + tipoFecha + " ASC ";
            Query query = em.createNativeQuery(nativeQuery);
            //PARAMETROS DE LA CONSULTA
            query.setParameter("empresa_id", empresaId);
            if (paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            }
            if (paramConsulta.getParametroConsulta3() != null) {
                query.setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta3()), TemporalType.TIMESTAMP);
            }
            if (paramConsulta.getParametroConsulta5() != null) {
                query.setParameter("proyecto_id", (int) paramConsulta.getParametroConsulta5());
            }
            if (paramConsulta.getParametroConsulta6() != null) {
                query.setParameter("agrupador_id", (int) paramConsulta.getParametroConsulta6());
            }
            if (paramConsulta.getParametroConsulta7() != null) {
                query.setParameter("persona_id", (int) paramConsulta.getParametroConsulta7());
            }
            if (paramConsulta.getParametroConsulta8() != null) {
                query.setParameter("sede_id", (int) paramConsulta.getParametroConsulta8());
            }
            if (paramConsulta.getParametroConsulta9() != null) {
                query.setParameter("area_id", (int) paramConsulta.getParametroConsulta8());
            }
            List<Object[]> lstObj = query.getResultList();
            for (Object[] per : lstObj) {
                listResult.add(castTareaReportesToReporte(per, tipo));
            }
        } catch (NoResultException e) {
            listResult = null;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    @Override
    public List<GpReporteTarea> consultarTareasPendientes(int empresaId, int tipo, ParamConsulta paramConsulta) throws java.lang.Exception {
        List<GpReporteTarea> listResult = new ArrayList();
        String tipoFecha = "";
        try {
            switch (tipo) {
                case (GpReporteTarea.TIPO_DIARIO):
                    tipoFecha = "t.fecha_inicio";
                    break;
                case (GpReporteTarea.TIPO_MENSUAL):
                    tipoFecha = "DATE_FORMAT(t.fecha_inicio, '%Y-%m')";
                    break;
                case (GpReporteTarea.TIPO_ANUAL):
                    tipoFecha = "DATE_FORMAT(t.fecha_inicio, '%Y')";
                    break;
            }
            String nativeQuery = "SELECT COUNT(*), "
                    + tipoFecha + " "
                    + "FROM gp_tareas t "
                    + "INNER JOIN gp_agrupadores a ON a.id = t.gp_agrupadores_id "
                    + "INNER JOIN gp_proyectos p ON p.id = a.gp_proyectos_id "
                    + "INNER JOIN int_personas pr ON pr.id = t.personas_id "
                    + "INNER JOIN int_personas pc ON pc.id = t.personas_id_crea "
                    + "INNER JOIN int_areas ar ON ar.id = pr.areas_id "
                    + "INNER JOIN int_areas ac ON ac.id = pc.areas_id "
                    + "LEFT JOIN gn_maestros m ON m.id = pr.mae_sede_id "
                    + "WHERE t.estado = 0 "
                    + "AND t.recurrencia = 0 "
                    + "AND p.empresas_id = :empresa_id ";
            //PARAMCONSULTA2-3 RANGO FECHA INICIO
            if (paramConsulta.getParametroConsulta2() != null) {
                nativeQuery += "AND t.fecha_inicio >= :fh_inicio ";
            }
            if (paramConsulta.getParametroConsulta3() != null) {
                nativeQuery += "AND t.fecha_inicio <= :fh_fin ";
            }
            //ESTADOS DEL PROYECTO ASOCIADO A LA TAREA
            if (paramConsulta.getParametroConsulta4() != null) {
                Integer[] estados = (Integer[]) paramConsulta.getParametroConsulta4();
                boolean primero = true;
                for (int i = 0; i <= (estados.length - 1); i++) {
                    if (primero) {
                        nativeQuery += "AND (p.estado = " + estados[i] + " ";
                        primero = false;
                    } else {
                        nativeQuery += "OR p.estado = " + estados[i] + " ";
                    }
                }
                nativeQuery += ") ";
            }
            //PROYECTO
            if (paramConsulta.getParametroConsulta5() != null) {
                nativeQuery += "AND (p.id = :proyecto_id) ";
            }
            //CARPETA
            if (paramConsulta.getParametroConsulta6() != null) {
                nativeQuery += "AND (a.id = :agrupador_id) ";
            }
            //PERSONA
            if (paramConsulta.getParametroConsulta7() != null) {
                nativeQuery += "AND (t.personas_id = :persona_id) ";
            }
            //SEDE 
            if (paramConsulta.getParametroConsulta8() != null) {
                nativeQuery += "AND (m.id = :sede_id) ";
            }
            //AREA DE LA TAREA
            if (paramConsulta.getParametroConsulta9() != null) {
                nativeQuery += "AND (ar.id = :area_id) ";
            }
            nativeQuery += "GROUP BY " + tipoFecha + " ";
            nativeQuery += "ORDER BY " + tipoFecha + " ASC ";
            Query query = em.createNativeQuery(nativeQuery);
            //PARAMETROS DE LA CONSULTA
            query.setParameter("empresa_id", empresaId);
            if (paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            }
            if (paramConsulta.getParametroConsulta3() != null) {
                query.setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta3()), TemporalType.TIMESTAMP);
            }
            if (paramConsulta.getParametroConsulta5() != null) {
                query.setParameter("proyecto_id", (int) paramConsulta.getParametroConsulta5());
            }
            if (paramConsulta.getParametroConsulta6() != null) {
                query.setParameter("agrupador_id", (int) paramConsulta.getParametroConsulta6());
            }
            if (paramConsulta.getParametroConsulta7() != null) {
                query.setParameter("persona_id", (int) paramConsulta.getParametroConsulta7());
            }
            if (paramConsulta.getParametroConsulta8() != null) {
                query.setParameter("sede_id", (int) paramConsulta.getParametroConsulta8());
            }
            if (paramConsulta.getParametroConsulta9() != null) {
                query.setParameter("area_id", (int) paramConsulta.getParametroConsulta8());
            }
            List<Object[]> lstObj = query.getResultList();
            for (Object[] per : lstObj) {
                listResult.add(castTareaReportesToReporte(per, tipo));
            }
        } catch (NoResultException e) {
            listResult = null;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    @Override
    public List<GpReporteActividad> consultarActividades(int empresaId, int tipo, ParamConsulta paramConsulta) throws java.lang.Exception {
        List<GpReporteActividad> listResult = new ArrayList<>();
        try {
            String nativeQuery = "SELECT p.nombre_completo, "
                    + "ROUND((SUM(tiempo)/60),1) AS Horas "
                    + "FROM gp_actividades a "
                    + "INNER JOIN int_personas p "
                    + "ON p.id = a.personas_id "
                    + "WHERE a.tipo = 0 "
                    + "AND a.fecha_hora >= '2010-01-01' "
                    + "GROUP BY a.personas_id, p.nombre_completo "
                    + "ORDER BY nombre_completo ASC";
            Query query = em.createNativeQuery(nativeQuery);
            List<Object[]> lstObj = query.getResultList();
            for (Object[] per : lstObj) {
                listResult.add(castActividadReportesToReporte(per, tipo));
            }
        } catch (NoResultException e) {
            listResult = null;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }

    private GpReporteTarea castTareaReportesToReporte(Object[] contadores, int tipo) throws Exception {
        GpReporteTarea contador = new GpReporteTarea();
        contador.setCantidad(Integer.parseInt(contadores[0].toString()));
        String format = "";
        switch (tipo) {
            case (GpReporteTarea.TIPO_DIARIO):
                format = "yyyy-MM-dd";
                break;
            case (GpReporteTarea.TIPO_MENSUAL):
                format = "yyyy-MM";
                break;
            case (GpReporteTarea.TIPO_ANUAL):
                format = "yyyy";
                break;
        }
        contador.setFechaInicio(new SimpleDateFormat(format).parse(contadores[1].toString()));
        return contador;
    }

    private GpReporteActividad castActividadReportesToReporte(Object[] contadores, int tipo) throws Exception {
        GpReporteActividad contador = new GpReporteActividad();
        contador.setNombreCompleto(contadores[0].toString());
        contador.setTotalHoras(Double.parseDouble(contadores[1].toString()));
        return contador;
    }

}
