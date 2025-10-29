/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.dailys.servicio;

import com.saviasaludeps.intrasavia.dominio.dailys.DailyDailys;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyDailyRemoto;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyDiaRemoto;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyRegistroRemoto;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyTareaRemoto;
import com.saviasaludeps.intrasavia.web.dailys.bean.DailyRegistroBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author AYPUERTA03-0347
 */
public class DailyRegistroServicioImpl extends AccionesBO implements DailyRegistroServicioIface {

    private DailyRegistroRemoto getDailyRegistroRemoto() throws Exception {
        return (DailyRegistroRemoto) RemotoEJB.getEJBRemoto("DailyRegistroServicio", DailyRegistroRemoto.class.getName());
    }

    private DailyDailyRemoto getDailyDailyRemoto() throws Exception {
        return (DailyDailyRemoto) RemotoEJB.getEJBRemoto("DailyDailyServicio", DailyDailyRemoto.class.getName());
    }

    private DailyDiaRemoto getDailyDiaRemoto() throws Exception {
        return (DailyDiaRemoto) RemotoEJB.getEJBRemoto("DailyDiaServicio", DailyDiaRemoto.class.getName());
    }

    private DailyTareaRemoto getDailyTareaRemoto() throws Exception {
        return (DailyTareaRemoto) RemotoEJB.getEJBRemoto("DailyTareaServicio", DailyTareaRemoto.class.getName());
    }

    @Override
    public void Accion(DailyRegistroBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_ADICIONAL_1:
                            listarDailys(bean);
                            break;
                        case Url.ACCION_ADICIONAL_2:
                            listarDias(bean);
                            break;
                        case Url.ACCION_ADICIONAL_3:
                            listarTareas(bean);
                            break;
                    }
                    listar(bean);

                    break;
                case Url.ACCION_VER:
                    ver(bean);
                    break;
                case Url.ACCION_CREAR:
                    crear(bean);
                    break;
                case Url.ACCION_GUARDAR:
                    guardar(bean);
                    break;
                case Url.ACCION_EDITAR:
                    editar(bean);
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

    private void listar(DailyRegistroBean bean) {
        try {
            // Buscamos el daily en el hashDailys 

             bean.getParamConsulta().setFiltros(new HashMap<>());
             bean.getParamConsulta().setListaOrden(new HashMap<>());
             bean.getParamConsulta().setPrimerRegistro(0);
             bean.getParamConsulta().setRegistrosPagina(Integer.MAX_VALUE);
            if (bean.getDailySeleccionado() != 0 && bean.getDiaSeleccionado()!=0) {
                DailyDailys daily = bean.getHashDailys().get(bean.getDailySeleccionado());
                
                if (daily.getArea().getPersona().getId().equals(bean.getConexion().getUsuario().getPersona().getId())) {
                    bean.getParamConsulta().setCantidadRegistros(getDailyRegistroRemoto().consultarCantidadListaTodos(bean.getParamConsulta()));
                    bean.setRegistros(getDailyRegistroRemoto().consultarListaTodos(bean.getParamConsulta()));
                } else {
                    bean.getParamConsulta().setCantidadRegistros(getDailyRegistroRemoto().consultarCantidadLista(bean.getParamConsulta()));
                    bean.setRegistros(getDailyRegistroRemoto().consultarLista(bean.getParamConsulta()));
                }
            } else {
                bean.getParamConsulta().setCantidadRegistros(getDailyRegistroRemoto().consultarCantidadLista(bean.getParamConsulta()));
                bean.setRegistros(getDailyRegistroRemoto().consultarLista(bean.getParamConsulta()));
            }

        } catch (Exception e) {
            bean.addError("Error listando los registros" + e);
        }
    }

    private void listarDailys(DailyRegistroBean bean) {
        try {
            bean.setListaDailys(getDailyDailyRemoto().consultarLista(bean.getParamConsultaDailys()));
        } catch (Exception e) {

        }
    }

    private void listarDias(DailyRegistroBean bean) {
        try {
            if (bean.getParamConsultaDias() == null) {
                bean.setParamConsultaDias(new ParamConsulta());
            }

            if (bean.getParamConsultaDias().getFiltros() == null) {
                bean.getParamConsultaDias().setFiltros(new HashMap<>());
            }

            bean.getParamConsultaDias().getFiltros().put("dailyDailyId", bean.getDailySeleccionado());
            bean.getParamConsultaDias().setRegistrosPagina(Integer.MAX_VALUE);
            bean.setListaDias(getDailyDiaRemoto().consultarLista(bean.getParamConsultaDias()));
        } catch (Exception e) {
            bean.addError("Errror al listar dias" + e);
        }
    }

    private void listarTareas(DailyRegistroBean bean) {
        try {
            bean.setListaTareas(getDailyTareaRemoto().consultarLista(bean.getParamConsultaTareas()));
        } catch (Exception e) {

        }
    }

    private void ver(DailyRegistroBean bean) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void crear(DailyRegistroBean bean) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void guardar(DailyRegistroBean bean) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void editar(DailyRegistroBean bean) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void modificar(DailyRegistroBean bean) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void borrar(DailyRegistroBean bean) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void cargaInial(DailyRegistroBean bean) {
        try {
            // CARGAMOS LOS DAILYS
            HashMap<Integer, DailyDailys> hashDailys = new HashMap<>();
            List<DailyDailys> listaDailys = new ArrayList<>();
            ParamConsulta paramDailys = new ParamConsulta();
            paramDailys.setRegistrosPagina(Integer.MAX_VALUE);
            // Cargamos todos los dailys
            listaDailys.addAll(getDailyDailyRemoto().consultarLista(paramDailys));
            bean.setListaDailys(listaDailys);

            // Creamos el hash para busquedas rapidas
            for (DailyDailys daily : listaDailys) {
                hashDailys.put(daily.getId(), daily);
            }
            bean.setHashDailys(hashDailys);
        } catch (Exception ex) {
            bean.addError("Error cargando dailys: " + ex.getMessage());

        }

    }
}
