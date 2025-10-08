/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.ejb.servicios.dailys;

import com.saviasaludeps.intrasavia.dominio.dailys.DailyDailys;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyTarea;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.ejb.entidades.DailyDaily;
import com.saviasaludeps.intrasavia.ejb.entidades.IntAreas;
import static com.saviasaludeps.intrasavia.ejb.servicios.dailys.DailyRegistroServicio.castEntidadNegocio;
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
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(d) FROM DailyDaily d "
                    + "WHERE 1 = 1";

            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += " AND d.id " + (String) e.getValue() + " ";
                            break;
                        case "periodicidad":
                            strQuery += " AND d.periodicidad " + (String) e.getValue() + " ";
                            break;
                        case "intAreasId":
                            strQuery += " AND d.intAreasId.id " + (String) e.getValue() + " ";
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
    public List<DailyDailys> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<DailyDailys> listResult = new ArrayList();
        try {
            String strQuery = "FROM DailyDaily d "
                    + "WHERE 1 = 1";

            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery += " AND d.id " + (String) e.getValue() + " ";
                            break;
                        case "periodicidad":
                            strQuery += " AND d.periodicidad " + (String) e.getValue() + " ";
                            break;
                        case "intAreasId":
                            strQuery += " AND d.intAreasId.id " + (String) e.getValue() + " ";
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
    public DailyDailys consultar(int id) throws java.lang.Exception {
        DailyDailys objRes = null;
        try {
            objRes = castEntidadNegocio((DailyDaily) getEntityManager().find(DailyDaily.class, id));
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return objRes;
    }

    @Override
    public int insertar(DailyDailys obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void actualizar(DailyDailys obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public DailyDailys eliminar(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public static DailyDailys castEntidadNegocio(DailyDaily per) {
        DailyDailys obj = new DailyDailys();
        obj.setId(per.getId());
        obj.setDias(per.getDias());
        if (per.getIntAreasId() != null) {
            obj.setArea(castEntidadNegocio(per.getIntAreasId()));

        }
        obj.setPeriodicidad(per.getPeriodicidad());
        return obj;
    }

    public static Area castEntidadNegocio(IntAreas per) {

        Area obj = new Area();
        obj.setId(per.getId());
        obj.setNombre(per.getNombre());
        obj.setDescripcion(per.getDescripcion());
        return obj;

    }

}
