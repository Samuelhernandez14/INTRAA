/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.dailys.servicio;

import com.saviasaludeps.intrasavia.dominio.dailys.DailyDailys;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyDia;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyDailyRemoto;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyDiaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.web.dailys.bean.DailyDailyBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author AYPUERTA03-0347
 */
public class DailyDailyServicioImpl extends AccionesBO implements DailyDailyServicioIface {

    private DailyDailyRemoto getDailyDailyRemoto() throws Exception {
        return (DailyDailyRemoto) RemotoEJB.getEJBRemoto("DailyDailyServicio", DailyDailyRemoto.class.getName());
    }

    private DailyDiaRemoto getDailyDiaRemoto() throws Exception {
        return (DailyDiaRemoto) RemotoEJB.getEJBRemoto("DailyDiaServicio", DailyDiaRemoto.class.getName());
    }

    private AreaRemoto getAreaRemoto() throws Exception {
        return (AreaRemoto) com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB.getEJBRemoto("AreaServicio", AreaRemoto.class.getName());
    }

    @Override
    public void Accion(DailyDailyBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    ver(bean);
                    //listarDias(bean);
                    break;
                case Url.ACCION_CREAR:
                    crear(bean);
                    listarDias(bean);
                    break;
                case Url.ACCION_GUARDAR:
                    guardar(bean);
                    break;
                case Url.ACCION_EDITAR:
                    editar(bean);
                    listarDias(bean);
                    break;
                case Url.ACCION_MODIFICAR:
                    modificar(bean);
                    break;
                case Url.ACCION_BORRAR:
                    borrar(bean);
                    break;
            }
        }
    }

    ;

    
    
    private void listar(DailyDailyBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getDailyDailyRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getDailyDailyRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void listarDias(DailyDailyBean bean) {
        try {
            int dailyId = bean.getObjeto().getId();

            // Usar métodos simples sin ParamConsulta
            int cantidad = getDailyDiaRemoto().consultarCantidadPorDaily(dailyId);
            bean.getParamConsultaDias().setCantidadRegistros(cantidad);

            List<DailyDia> lista = getDailyDiaRemoto().consultarListaPorDaily(
                    dailyId,
                    bean.getParamConsultaDias().getPrimerRegistro(),
                    10
            );
            bean.setListaDias(lista);

        } catch (Exception e) {
            bean.addError("Error al cargar los días: " + e.getMessage());
        }
    }

    private void crear(DailyDailyBean bean) {
        try {
            bean.setObjeto(new DailyDailys());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(DailyDailyBean bean) {
        try {
            DailyDailys daily = getDailyDailyRemoto().consultar(bean.getObjeto().getId());
            bean.setObjeto(daily);
        } catch (Exception e) {
            bean.addError("Error al cargar la información del daily: " + e.getMessage());
        }
    }

    private void guardar(DailyDailyBean bean) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void editar(DailyDailyBean bean) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void modificar(DailyDailyBean bean) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void borrar(DailyDailyBean bean) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void cargaInial(DailyDailyBean bean) {
        try {
            //CARGAR AREAS
            HashMap<Integer, Area> hashAreas = new HashMap();
            List<Area> listaAreas = getAreaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
            for (Area area : listaAreas) {
                hashAreas.put(area.getId(), area);
            }
            bean.setListaAreas(listaAreas);
            bean.setHashAreas(hashAreas);
        } catch (Exception e) {
            bean.addError("Errror al consultar el listado de areas");
        }
    }

}
