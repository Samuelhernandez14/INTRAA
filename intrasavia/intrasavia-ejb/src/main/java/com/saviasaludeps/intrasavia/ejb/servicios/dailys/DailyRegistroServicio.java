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
                            strQuery += "AND d.id" + (String) e.getValue() + "";
                            break;
                        case "dailyDiasId":
                            strQuery += "AND  d.dailyDiasId.id" + (String) e.getValue() + "";
                            break;
                        case "gnUsuariosId":
                            strQuery += "AND d.gnUsuariosId.id " + (String) e.getValue() + "";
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
                            strQuery += "AND  d.dailyDiasId.id" + (String) e.getValue() + "";
                            break;
                        case "gnUsuariosId":
                            strQuery += "AND d.gnUsuariosId.id " + (String) e.getValue() + "";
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
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int insertar(DailyRegistro obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void actualizar(DailyRegistro obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public DailyRegistro eliminar(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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
            obj.setUsuario(new Usuario(per.getGnUsuariosId().getId()));

        }

        if (per.getDailyTareasIdHace() != null) {
            obj.setHace(castEntidadNegocio(per.getDailyTareasIdHace()));
        }

        if (per.getDailyTareasIdHice() != null) {
            obj.setHice(castEntidadNegocio(per.getDailyTareasIdHice()));

        }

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

}
