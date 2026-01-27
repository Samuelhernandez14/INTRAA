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
import com.saviasaludeps.intrasavia.negocio.dailys.DailyRegistroRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.web.dailys.bean.DailyDailyBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.Date;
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

    private DailyRegistroRemoto getDailyRegistroRemoto() throws Exception {
        return (DailyRegistroRemoto) RemotoEJB.getEJBRemoto("DailyRegistroServicio", DailyRegistroRemoto.class.getName());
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
                    break;
                case Url.ACCION_CREAR:
                    crear(bean);
                    break;
                case Url.ACCION_GUARDAR:
                    guardar(bean);
                    break;
                case Url.ACCION_EDITAR:
                    editar(bean);
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_LISTAR:
                            listarDias(bean);
                            break;
                    }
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

            marcarRegistrosAsociados(bean);

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void listarDias(DailyDailyBean bean) {
        try {
            int dailyId = bean.getObjeto().getId();

            // Crear ParamConsulta limpio para pasar al remoto
            ParamConsulta pc = new ParamConsulta();
            pc.setRegistrosPagina(bean.getParamConsultaDias().getRegistrosPagina());
            pc.setPrimerRegistro(bean.getParamConsultaDias().getPrimerRegistro());

            // IMPORTANTE: Pasar los parámetros de ordenamiento
            pc.setListaOrden(bean.getParamConsultaDias().getListaOrden());

            if (pc.getFiltros() == null) {
                pc.setFiltros(new HashMap<>());
            } else {
                pc.setFiltros(new HashMap<>(bean.getParamConsultaDias().getFiltros() != null
                        ? bean.getParamConsultaDias().getFiltros() : new HashMap<>()));
            }

            pc.getFiltros().put("dailyDailyId", String.valueOf(dailyId));

            bean.getParamConsultaDias().setCantidadRegistros(
                    getDailyDiaRemoto().consultarCantidadPorDaily(dailyId)
            );

            // bean.setListaDias(getDailyDiaRemoto().consultarListaPorDaily(dailyId, pc));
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
            bean.getObjeto().setDailyDiasList(getDailyDiaRemoto().consultarListaPorDaily(daily.getId()));
        } catch (Exception e) {
            bean.addError("Error al cargar la información del daily: " + e.getMessage());
        }
    }

    private void guardar(DailyDailyBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            bean.getObjeto().setUsuarioCrea(bean.getConexion().getUsuario().getUsuarioNombre());
            bean.getObjeto().setTerminalCrea(bean.getConexion().getIp());
            bean.getObjeto().setFechaHoraCrea(new Date());
            int dailyId = getDailyDailyRemoto().insertar(bean.getObjeto());
            bean.getObjeto().setId(dailyId);
            if (bean.getDiasNuevos() != null && !bean.getDiasNuevos().isEmpty()) {
                bean.getObjeto().getId();
                insertarDiasDelDaily(bean, dailyId);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void insertarDiasDelDaily(DailyDailyBean bean, int dailyId) {
        try {
            for (DailyDia dia : bean.getDiasNuevos()) {
                dia.setId(null);

                DailyDailys dailyReference = new DailyDailys();
                dailyReference.setId(dailyId);
                dia.setDailyDaily(dailyReference);

                if (bean.getObjeto().getArea() != null) {
                    dia.setArea(bean.getObjeto().getArea());
                }
                dia.setUsuarioCrea(bean.getConexion().getUsuario().getUsuarioNombre());
                dia.setTerminalCrea(bean.getConexion().getIp());
                dia.setFechaHoraCrea(new Date());
                // Insertar el día
                getDailyDiaRemoto().insertar(dia);
            }

        } catch (Exception e) {
            bean.addError("Error al insertar los días: " + e.getMessage());
        }
    }

    private void modificarDiasDelDaily(DailyDailyBean bean) {
        try {
            for (DailyDia dia : bean.getDiasModificar()) {
                bean.auditoriaModificar(dia);
                getDailyDiaRemoto().actualizar(dia);
            }
        } catch (Exception e) {
            bean.addError("Error al insertar los días: " + e.getMessage());
        }
    }

    private void eliminarDiasDelDaily(DailyDailyBean bean) {
        try {
            for (DailyDia dia : bean.getDiasEliminar()) {
                getDailyDiaRemoto().eliminar(dia.getId());
            }
        } catch (Exception e) {
            bean.addError("Error al eliminar los días: " + e.getMessage());
        }
    }

    private void editar(DailyDailyBean bean) {
        try {

            DailyDailys daily = getDailyDailyRemoto().consultar(bean.getObjeto().getId());

            if (daily == null) {
                bean.addError("No se encontró el daily con ID: " + bean.getObjeto().getId());
                return;
            }

            bean.setObjeto(daily);
            bean.getObjeto().setDailyDiasList(getDailyDiaRemoto().consultarListaPorDaily(daily.getId()));
        } catch (Exception e) {
            bean.addError("Error al cargar la información del daily: " + e.getMessage());
        }
    }

    private void modificar(DailyDailyBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            bean.getObjeto().setUsuarioModifica(bean.getConexion().getUsuario().getUsuarioNombre());
            bean.getObjeto().setTerminalModifica(bean.getConexion().getIp());
            bean.getObjeto().setFechaHoraModifica(new Date());
            getDailyDailyRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
            if (bean.getDiasNuevos() != null && !bean.getDiasNuevos().isEmpty()) {
                bean.getObjeto().getId();
                insertarDiasDelDaily(bean, bean.getObjeto().getId());
            }
            if (bean.getDiasModificar() != null && !bean.getDiasModificar().isEmpty()) {
                bean.getObjeto().getId();
                modificarDiasDelDaily(bean);
            }
            if (bean.getDiasEliminar() != null && !bean.getDiasEliminar().isEmpty()) {
                eliminarDiasDelDaily(bean);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(DailyDailyBean bean) {
        try {
            bean.setObjeto(getDailyDailyRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se elimino un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void marcarRegistrosAsociados(DailyDailyBean bean) {
        try {
            if (bean.getRegistros() == null || bean.getRegistros().isEmpty()) {
                return;
            }
            DailyRegistroRemoto registroRemoto = getDailyRegistroRemoto();
            for (DailyDailys daily : bean.getRegistros()) {
                boolean tieneRegistros = false;

                // Crear ParamConsulta para consultar días
                ParamConsulta pcDias = new ParamConsulta();
                pcDias.setRegistrosPagina(Integer.MAX_VALUE);
                pcDias.setPrimerRegistro(0);
                pcDias.setListaOrden(new HashMap<>());

                List<DailyDia> dias = getDailyDiaRemoto().consultarListaPorDaily(daily.getId());

                if (dias != null && !dias.isEmpty()) {
                    for (DailyDia dia : dias) {
                        // Crear ParamConsulta para verificar registros
                        ParamConsulta pc = new ParamConsulta();
                        pc.setRegistrosPagina(Integer.MAX_VALUE);
                        pc.setPrimerRegistro(0);
                        if (pc.getFiltros() == null) {
                            pc.setFiltros(new HashMap<>());
                        }
                        pc.getFiltros().put("dailyDiasId", String.valueOf(dia.getId()));

                        int cant = registroRemoto.consultarCantidadLista(pc);
                        if (cant > 0) {
                            tieneRegistros = true;
                            break;
                        }
                    }
                }
                daily.setRegistros(!tieneRegistros);
            }
        } catch (Exception ex) {
            bean.addError("Error al verificar registros asociados: " + ex.getMessage());
        }
    }

    @Override
    public void cargaInial(DailyDailyBean bean) {
        try {
            //CARGAR AREAS
            HashMap<Integer, Area> hashAreas = new HashMap();
            List<Area> listaAreasFiltro = new ArrayList();
            List<Area> listaAreas = getAreaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
            for (Area area : listaAreas) {
                hashAreas.put(area.getId(), area);
            }
            for (Area area : listaAreas) {
                if (!isSetArea(listaAreasFiltro, area.getId())) {
                    listaAreasFiltro.add(area);
                }
            }
            bean.setListaAreas(listaAreas);
            bean.setHashAreas(hashAreas);
            bean.setListaAreasFiltro(listaAreasFiltro);
        } catch (Exception e) {
            bean.addError("Errror al consultar el listado de areas");
        }
    }

    public boolean isSetArea(final List<Area> list, final int id) {
        return list.stream().filter(o -> o.getId() == id).findFirst().isPresent();
    }

}
