package com.saviasaludeps.intrasavia.ejb.servicios.gestion;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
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
        try {
            String nativeQuery = "SELECT COUNT(*), t.fecha_inicio, "
                    + "p.id AS id_proyecto, "
                    + "p.nombre AS nombre_proyecto, "
                    + "pr.id AS persona_id, "
                    + "pr.nombre_completo AS responsable, "
                    + "pc.id AS persona_id_crea, "
                    + "pc.nombre_completo AS creado_por, "
                    + "m.id AS id_sede, "
                    + "m.nombre AS sede, "
                    + "ar.id AS id_area_responsable, "
                    + "ar.nombre AS area_responsable_nombre, "
                    + "ac.id  AS id_area_creadora, "
                    + "ac.nombre AS area_responsable_crea "
                    + "FROM gp_tareas t "
                    + "INNER JOIN gp_agrupadores a ON a.id = t.gp_agrupadores_id "
                    + "INNER JOIN gp_proyectos p ON p.id = a.gp_proyectos_id "
                    + "INNER JOIN personas pr ON pr.id = t.personas_id "
                    + "INNER JOIN personas pc ON pc.id = t.personas_id_crea "
                    + "INNER JOIN areas ar ON ar.id = pr.areas_id "
                    + "INNER JOIN areas ac ON ac.id = pc.areas_id "
                    + "LEFT JOIN maestros m ON m.id = pr.mae_sede "
                    + "WHERE t.estado IN (0,1)  AND (t.fecha_fin_real IS NULL ) "
                    + "AND t.recurrencia = 0 "
                    + "AND t.fecha_fin >= CURDATE() "
                    + "AND p.empresas_id = :empresa_id ";
            //PARAMCONSULTA1 ESTADOS DE TAREA
            if (paramConsulta.getParametroConsulta1() != null) {
                Integer[] estados = (Integer[]) paramConsulta.getParametroConsulta4();
                boolean primero = true;
                for (int i = 0; i <= (estados.length - 1); i++) {
                    if (primero) {
                        nativeQuery += "AND (estado = " + estados[i] + " ";
                        primero = false;
                    } else {
                        nativeQuery += "OR estado = " + estados[i] + " ";
                    }
                }
                nativeQuery += ") ";
            }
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
                        nativeQuery += "AND (t.gpAgrupadoresId.gpProyectosId.estado = " + estados[i] + " ";
                        primero = false;
                    } else {
                        nativeQuery += "OR t.gpAgrupadoresId.gpProyectosId.estado = " + estados[i] + " ";
                    }
                }
                nativeQuery += ") ";
            }
            //PROYECTO
            if (paramConsulta.getParametroConsulta5() != null) {

            }
            //CARPETA
            if (paramConsulta.getParametroConsulta6() != null) {

            }
            //PERSONA
            if (paramConsulta.getParametroConsulta7() != null) {
                nativeQuery += "AND (t.personasId.id = :persona_id "
                        + "OR t.personasIdCrea.id = :persona_id "
                        + "OR t.personasId.areasId.personasId.id = :persona_cargo_id "
                        + "OR t.gpAgrupadoresId.gpProyectosId.personasId.id = :persona_proyecto_id "
                        + "OR t.gpAgrupadoresId.gpProyectosId.personasIdCrea.id = :persona_proyecto_id_crea "
                        + "OR t.personasIdCrea.areasId.id = :area_cargo_id "
                        + "OR t.gpAgrupadoresId.gpProyectosId.areasId.id = :area_proyecto_id) ";
            }
            //SEDE 
            if (paramConsulta.getParametroConsulta8() != null) {

            }
            //AREA DE LA TAREA
            if (paramConsulta.getParametroConsulta9() != null) {

            }
            nativeQuery += "GROUP BY t.fecha_inicio, p.id, p.nombre, pr.id, pr.nombre_completo, pc.id, pc.nombre_completo, pr.mae_sede,ar.id, ar.nombre, ac.id, ac.nombre ";
            nativeQuery += "ORDER BY t.fecha_inicio ASC ";
            Query query = em.createNativeQuery(nativeQuery);
            //PARAMETROS DE LA CONSULTA
            query.setParameter("empresa_id", empresaId);
            if (paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            }
            if (paramConsulta.getParametroConsulta3() != null) {
                query.setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta3()), TemporalType.TIMESTAMP);
            }
            if (paramConsulta.getParametroConsulta7() != null) {// Miiembro de un area (Persona)
                query.setParameter("persona_id", (int) paramConsulta.getParametroConsulta2());
                query.setParameter("persona_proyecto_id", (int) paramConsulta.getParametroConsulta2());
                query.setParameter("persona_proyecto_id_crea", (int) paramConsulta.getParametroConsulta2());
                if (paramConsulta.getParametroConsulta8() != null) {//Dueño de area (Persona)
                    query.setParameter("persona_cargo_id", (int) paramConsulta.getParametroConsulta2());
                    query.setParameter("area_proyecto_id", (int) paramConsulta.getParametroConsulta3());
                    query.setParameter("area_cargo_id", (int) paramConsulta.getParametroConsulta3());
                }
            }
            List<Object[]> lstObj = query.getResultList();
            for (Object[] per : lstObj) {
                listResult.add(castContadoresToContador(per));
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
        try {
            String nativeQuery = "SELECT COUNT(*), t.fecha_inicio, "
                    + "p.id AS id_proyecto, "
                    + "p.nombre AS nombre_proyecto, "
                    + "pr.id AS persona_id, "
                    + "pr.nombre_completo AS responsable, "
                    + "pc.id AS persona_id_crea, "
                    + "pc.nombre_completo AS creado_por, "
                    + "m.id AS id_sede, "
                    + "m.nombre AS sede, "
                    + "ar.id AS id_area_responsable, "
                    + "ar.nombre AS area_responsable_nombre, "
                    + "ac.id  AS id_area_creadora, "
                    + "ac.nombre AS area_responsable_crea "
                    + "FROM gp_tareas t "
                    + "INNER JOIN gp_agrupadores a ON a.id = t.gp_agrupadores_id "
                    + "INNER JOIN gp_proyectos p ON p.id = a.gp_proyectos_id "
                    + "INNER JOIN personas pr ON pr.id = t.personas_id "
                    + "INNER JOIN personas pc ON pc.id = t.personas_id_crea "
                    + "INNER JOIN areas ar ON ar.id = pr.areas_id "
                    + "INNER JOIN areas ac ON ac.id = pc.areas_id "
                    + "LEFT JOIN maestros m ON m.id = pr.mae_sede "
                    + "WHERE t.estado = 3 AND (t.fecha_fin_real IS NOT NULL ) "
                    + "AND t.recurrencia = 0 "
                    + "AND p.empresas_id = :empresa_id ";
            //PARAMCONSULTA1 ESTADOS DE TAREA
            if (paramConsulta.getParametroConsulta1() != null) {
                Integer[] estados = (Integer[]) paramConsulta.getParametroConsulta4();
                boolean primero = true;
                for (int i = 0; i <= (estados.length - 1); i++) {
                    if (primero) {
                        nativeQuery += "AND (estado = " + estados[i] + " ";
                        primero = false;
                    } else {
                        nativeQuery += "OR estado = " + estados[i] + " ";
                    }
                }
                nativeQuery += ") ";
            }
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
                        nativeQuery += "AND (t.gpAgrupadoresId.gpProyectosId.estado = " + estados[i] + " ";
                        primero = false;
                    } else {
                        nativeQuery += "OR t.gpAgrupadoresId.gpProyectosId.estado = " + estados[i] + " ";
                    }
                }
                nativeQuery += ") ";
            }
            //PROYECTO
            if (paramConsulta.getParametroConsulta5() != null) {

            }
            //CARPETA
            if (paramConsulta.getParametroConsulta6() != null) {

            }
            //PERSONA
            if (paramConsulta.getParametroConsulta7() != null) {
                nativeQuery += "AND (t.personasId.id = :persona_id "
                        + "OR t.personasIdCrea.id = :persona_id "
                        + "OR t.personasId.areasId.personasId.id = :persona_cargo_id "
                        + "OR t.gpAgrupadoresId.gpProyectosId.personasId.id = :persona_proyecto_id "
                        + "OR t.gpAgrupadoresId.gpProyectosId.personasIdCrea.id = :persona_proyecto_id_crea "
                        + "OR t.personasIdCrea.areasId.id = :area_cargo_id "
                        + "OR t.gpAgrupadoresId.gpProyectosId.areasId.id = :area_proyecto_id) ";
            }
            //SEDE 
            if (paramConsulta.getParametroConsulta8() != null) {

            }
            //AREA DE LA TAREA
            if (paramConsulta.getParametroConsulta9() != null) {

            }
            nativeQuery += "GROUP BY t.fecha_inicio, p.id, p.nombre, pr.id, pr.nombre_completo, pc.id, pc.nombre_completo, pr.mae_sede,ar.id, ar.nombre, ac.id, ac.nombre ";
            nativeQuery += "ORDER BY t.fecha_inicio ASC ";
            Query query = em.createNativeQuery(nativeQuery);
            //PARAMETROS DE LA CONSULTA
            query.setParameter("empresa_id", empresaId);
            if (paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            }
            if (paramConsulta.getParametroConsulta3() != null) {
                query.setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta3()), TemporalType.TIMESTAMP);
            }
            if (paramConsulta.getParametroConsulta7() != null) {// Miiembro de un area (Persona)
                query.setParameter("persona_id", (int) paramConsulta.getParametroConsulta2());
                query.setParameter("persona_proyecto_id", (int) paramConsulta.getParametroConsulta2());
                query.setParameter("persona_proyecto_id_crea", (int) paramConsulta.getParametroConsulta2());
                if (paramConsulta.getParametroConsulta8() != null) {//Dueño de area (Persona)
                    query.setParameter("persona_cargo_id", (int) paramConsulta.getParametroConsulta2());
                    query.setParameter("area_proyecto_id", (int) paramConsulta.getParametroConsulta3());
                    query.setParameter("area_cargo_id", (int) paramConsulta.getParametroConsulta3());
                }
            }
            List<Object[]> lstObj = query.getResultList();
            for (Object[] per : lstObj) {
                listResult.add(castContadoresToContador(per));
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
        try {
            String nativeQuery = "SELECT COUNT(*), t.fecha_inicio, "
                    + "p.id AS id_proyecto, "
                    + "p.nombre AS nombre_proyecto, "
                    + "pr.id AS persona_id, "
                    + "pr.nombre_completo AS responsable, "
                    + "pc.id AS persona_id_crea, "
                    + "pc.nombre_completo AS creado_por, "
                    + "m.id AS id_sede, "
                    + "m.nombre AS sede, "
                    + "ar.id AS id_area_responsable, "
                    + "ar.nombre AS area_responsable_nombre, "
                    + "ac.id  AS id_area_creadora, "
                    + "ac.nombre AS area_responsable_crea "
                    + "FROM gp_tareas t "
                    + "INNER JOIN gp_agrupadores a ON a.id = t.gp_agrupadores_id "
                    + "INNER JOIN gp_proyectos p ON p.id = a.gp_proyectos_id "
                    + "INNER JOIN personas pr ON pr.id = t.personas_id "
                    + "INNER JOIN personas pc ON pc.id = t.personas_id_crea "
                    + "INNER JOIN areas ar ON ar.id = pr.areas_id "
                    + "INNER JOIN areas ac ON ac.id = pc.areas_id "
                    + "LEFT JOIN maestros m ON m.id = pr.mae_sede "
                    + "WHERE t.estado = 0 AND (t.fecha_fin >= CURDATE()) "
                    + "AND t.recurrencia = 0 "
                    + "AND p.empresas_id = :empresa_id ";
            //PARAMCONSULTA1 ESTADOS DE TAREA
            if (paramConsulta.getParametroConsulta1() != null) {
                Integer[] estados = (Integer[]) paramConsulta.getParametroConsulta4();
                boolean primero = true;
                for (int i = 0; i <= (estados.length - 1); i++) {
                    if (primero) {
                        nativeQuery += "AND (estado = " + estados[i] + " ";
                        primero = false;
                    } else {
                        nativeQuery += "OR estado = " + estados[i] + " ";
                    }
                }
                nativeQuery += ") ";
            }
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
                        nativeQuery += "AND (t.gpAgrupadoresId.gpProyectosId.estado = " + estados[i] + " ";
                        primero = false;
                    } else {
                        nativeQuery += "OR t.gpAgrupadoresId.gpProyectosId.estado = " + estados[i] + " ";
                    }
                }
                nativeQuery += ") ";
            }
            //PROYECTO
            if (paramConsulta.getParametroConsulta5() != null) {

            }
            //CARPETA
            if (paramConsulta.getParametroConsulta6() != null) {

            }
            //PERSONA
            if (paramConsulta.getParametroConsulta7() != null) {
                nativeQuery += "AND (t.personasId.id = :persona_id "
                        + "OR t.personasIdCrea.id = :persona_id "
                        + "OR t.personasId.areasId.personasId.id = :persona_cargo_id "
                        + "OR t.gpAgrupadoresId.gpProyectosId.personasId.id = :persona_proyecto_id "
                        + "OR t.gpAgrupadoresId.gpProyectosId.personasIdCrea.id = :persona_proyecto_id_crea "
                        + "OR t.personasIdCrea.areasId.id = :area_cargo_id "
                        + "OR t.gpAgrupadoresId.gpProyectosId.areasId.id = :area_proyecto_id) ";
            }
            //SEDE 
            if (paramConsulta.getParametroConsulta8() != null) {

            }
            //AREA DE LA TAREA
            if (paramConsulta.getParametroConsulta9() != null) {

            }
            nativeQuery += "GROUP BY t.fecha_inicio, p.id, p.nombre, pr.id, pr.nombre_completo, pc.id, pc.nombre_completo, pr.mae_sede,ar.id, ar.nombre, ac.id, ac.nombre ";
            nativeQuery += "ORDER BY t.fecha_inicio ASC ";
            Query query = em.createNativeQuery(nativeQuery);
            //PARAMETROS DE LA CONSULTA
            query.setParameter("empresa_id", empresaId);
            if (paramConsulta.getParametroConsulta2() != null) {
                query.setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP);
            }
            if (paramConsulta.getParametroConsulta3() != null) {
                query.setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta3()), TemporalType.TIMESTAMP);
            }
            if (paramConsulta.getParametroConsulta7() != null) {// Miiembro de un area (Persona)
                query.setParameter("persona_id", (int) paramConsulta.getParametroConsulta2());
                query.setParameter("persona_proyecto_id", (int) paramConsulta.getParametroConsulta2());
                query.setParameter("persona_proyecto_id_crea", (int) paramConsulta.getParametroConsulta2());
                if (paramConsulta.getParametroConsulta8() != null) {//Dueño de area (Persona)
                    query.setParameter("persona_cargo_id", (int) paramConsulta.getParametroConsulta2());
                    query.setParameter("area_proyecto_id", (int) paramConsulta.getParametroConsulta3());
                    query.setParameter("area_cargo_id", (int) paramConsulta.getParametroConsulta3());
                }
            }
            List<Object[]> lstObj = query.getResultList();
            for (Object[] per : lstObj) {
                listResult.add(castContadoresToContador(per));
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

    private GpReporteTarea castContadoresToContador(Object[] contadores) throws Exception {
        GpReporteTarea contador = new GpReporteTarea();
        contador.setCantidad(Integer.parseInt(contadores[0].toString()));
        contador.setFechaInicio(new SimpleDateFormat("yyyy-MM-dd").parse(contadores[1].toString()));
        return contador;
    }

}
