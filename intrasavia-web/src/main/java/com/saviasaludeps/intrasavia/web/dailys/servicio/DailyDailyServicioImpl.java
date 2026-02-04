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
import com.saviasaludeps.intrasavia.negocio.administracion.CalendarioRemoto;
import com.saviasaludeps.intrasavia.dominio.administracion.GnDiaHabil;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;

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

    private CalendarioRemoto getCalendarioRemoto() throws Exception {
        return (CalendarioRemoto) RemotoEJB.getEJBRemoto("CalendarioServicio", CalendarioRemoto.class.getName());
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

            // Validaciones para reuniones (tipo == 1)
            if (bean.getObjeto().getTipo() != null && bean.getObjeto().getTipo().intValue() == 1) {
                if (bean.getObjeto().getPeriodicidad() == null || bean.getObjeto().getPeriodicidad().trim().isEmpty()) {
                    bean.addError("Debe seleccionar la periodicidad para reuniones");
                    return;
                }
                if (bean.getObjeto().getPeriodicidad().startsWith("2")) { // Semanal
                    if (bean.getObjeto().getDias() == null || bean.getObjeto().getDias().trim().length() != 1) {
                        bean.addError("Para periodicidad semanal debe seleccionar exactamente un día");
                        return;
                    }
                    if (bean.getObjeto().getFechaFin() == null) {
                        bean.addError("Debe ingresar la Fecha Fin para periodicidad semanal");
                        return;
                    }
                }
            }

            // Si la periodicidad es "Diaria" y no se enviaron días, fijar por defecto Lunes-Viernes ANTES de persistir
            if (bean.getObjeto().getPeriodicidad() != null && bean.getObjeto().getPeriodicidad().startsWith("1")) {
                if (bean.getObjeto().getDias() == null || bean.getObjeto().getDias().trim().isEmpty()) {
                    // Representación: Lunes(1),Martes(2),Miércoles(3),Jueves(4),Viernes(5)
                    bean.getObjeto().setDias("12345");
                }
            }

            int dailyId = getDailyDailyRemoto().insertar(bean.getObjeto());
            bean.getObjeto().setId(dailyId);

            // Generar o insertar días según periodicidad
            if (bean.getObjeto().getPeriodicidad() != null && bean.getObjeto().getPeriodicidad().startsWith("1")) {
                if (bean.getObjeto().getDias() == null || bean.getObjeto().getDias().trim().isEmpty()) {
                    bean.getObjeto().setDias("12345");
                }
                // Generar e insertar días automáticamente desde hoy hasta fechaFin (se saltan sábados, domingos y días no hábiles)
                insertarDiasDelDaily(bean, dailyId);
            } else if (bean.getObjeto().getPeriodicidad() != null && bean.getObjeto().getPeriodicidad().startsWith("2")) {
                // periodicidad semanal: generar días del día seleccionado hasta fechaFin
                insertarDiasDelDaily(bean, dailyId);
            } else if (bean.getDiasNuevos() != null && !bean.getDiasNuevos().isEmpty()) {
                insertarDiasDelDaily(bean, dailyId);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void insertarDiasDelDaily(DailyDailyBean bean, int dailyId) {
        try {
            // Obtener fechas existentes para evitar duplicados
            Set<Long> fechasExistentes = new HashSet<>();
            try {
                List<DailyDia> existentes = getDailyDiaRemoto().consultarListaPorDaily(dailyId);
                if (existentes != null) {
                    for (DailyDia d : existentes) {
                        fechasExistentes.add(truncateDate(d.getFecha()).getTime());
                    }
                }
            } catch (Exception ex) {
                // no interrumpir en caso de error al consultar existentes
            }

            // Si se enviaron días manuales, usarlos
            if (bean.getDiasNuevos() != null && !bean.getDiasNuevos().isEmpty()) {
                for (DailyDia dia : bean.getDiasNuevos()) {
                    Date fecha = dia.getFecha();
                    if (fecha == null) {
                        continue;
                    }
                    long fechaTrunc = truncateDate(fecha).getTime();
                    if (fechasExistentes.contains(fechaTrunc)) {
                        continue;
                    }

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
                    fechasExistentes.add(fechaTrunc);
                }
            } else {
                // Si periodicidad es diaria, generar automáticamente desde hoy hasta fechaFin
                if (bean.getObjeto().getPeriodicidad() != null && bean.getObjeto().getPeriodicidad().startsWith("1")) {
                    Date inicio = new Date();
                    Date fin = bean.getObjeto().getFechaFin();
                    if (fin == null) {
                        return;
                    }
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(inicio);
                    // Truncar inicio
                    cal.set(Calendar.HOUR_OF_DAY, 0);
                    cal.set(Calendar.MINUTE, 0);
                    cal.set(Calendar.SECOND, 0);
                    cal.set(Calendar.MILLISECOND, 0);

                    Calendar calFin = Calendar.getInstance();
                    calFin.setTime(fin);
                    calFin.set(Calendar.HOUR_OF_DAY, 0);
                    calFin.set(Calendar.MINUTE, 0);
                    calFin.set(Calendar.SECOND, 0);
                    calFin.set(Calendar.MILLISECOND, 0);

                    int autoInsertados = 0;
                    while (!cal.after(calFin)) {
                        Date fecha = cal.getTime();
                        int dow = cal.get(Calendar.DAY_OF_WEEK);
                        // Saltar sábados y domingos
                        if (dow != Calendar.SATURDAY && dow != Calendar.SUNDAY) {
                            // Consultar calendario: si existe entrada, se considera no hábil y se omite
                            if (isDiaHabil(fecha)) {
                                long fechaTrunc = truncateDate(fecha).getTime();
                                if (!fechasExistentes.contains(fechaTrunc)) {
                                    DailyDia d = new DailyDia();
                                    d.setId(null);

                                    DailyDailys dailyReference = new DailyDailys();
                                    dailyReference.setId(dailyId);
                                    d.setDailyDaily(dailyReference);

                                    if (bean.getObjeto().getArea() != null) {
                                        d.setArea(bean.getObjeto().getArea());
                                    }
                                    d.setFecha(fecha);
                                    d.setUsuarioCrea(bean.getConexion().getUsuario().getUsuarioNombre());
                                    d.setTerminalCrea(bean.getConexion().getIp());
                                    d.setFechaHoraCrea(new Date());
                                    getDailyDiaRemoto().insertar(d);
                                    fechasExistentes.add(fechaTrunc);
                                    autoInsertados++;
                                }
                            }
                        }
                        cal.add(Calendar.DAY_OF_MONTH, 1);
                    }
                    if (autoInsertados>0) {
                        bean.addMensaje("Se agregaron " + autoInsertados + " días automáticamente para la periodicidad diaria");
                    }
                }
                // Si periodicidad es semanal, generar sólo las fechas del día seleccionado entre hoy y fechaFin
                else if (bean.getObjeto().getPeriodicidad() != null && bean.getObjeto().getPeriodicidad().startsWith("2")) {
                    Date inicio = new Date();
                    Date fin = bean.getObjeto().getFechaFin();
                    if (fin == null) {
                        return;
                    }
                    String diasStr = bean.getObjeto().getDias();
                    if (diasStr == null || diasStr.trim().length() != 1) {
                        return;
                    }
                    char diaChar = diasStr.trim().charAt(0);
                    int desiredDow;
                    switch (diaChar) {
                        case '0': desiredDow = Calendar.SUNDAY; break;
                        case '1': desiredDow = Calendar.MONDAY; break;
                        case '2': desiredDow = Calendar.TUESDAY; break;
                        case '3': desiredDow = Calendar.WEDNESDAY; break;
                        case '4': desiredDow = Calendar.THURSDAY; break;
                        case '5': desiredDow = Calendar.FRIDAY; break;
                        case '6': desiredDow = Calendar.SATURDAY; break;
                        default: return;
                    }

                    Calendar cal = Calendar.getInstance();
                    cal.setTime(inicio);
                    cal.set(Calendar.HOUR_OF_DAY, 0);
                    cal.set(Calendar.MINUTE, 0);
                    cal.set(Calendar.SECOND, 0);
                    cal.set(Calendar.MILLISECOND, 0);

                    Calendar calFin = Calendar.getInstance();
                    calFin.setTime(fin);
                    calFin.set(Calendar.HOUR_OF_DAY, 0);
                    calFin.set(Calendar.MINUTE, 0);
                    calFin.set(Calendar.SECOND, 0);
                    calFin.set(Calendar.MILLISECOND, 0);

                    int autoInsertados = 0;
                    while (!cal.after(calFin)) {
                        Date fecha = cal.getTime();
                        int dow = cal.get(Calendar.DAY_OF_WEEK);
                        if (dow == desiredDow) {
                            if (isDiaHabil(fecha)) {
                                long fechaTrunc = truncateDate(fecha).getTime();
                                if (!fechasExistentes.contains(fechaTrunc)) {
                                    DailyDia d = new DailyDia();
                                    d.setId(null);

                                    DailyDailys dailyReference = new DailyDailys();
                                    dailyReference.setId(dailyId);
                                    d.setDailyDaily(dailyReference);

                                    if (bean.getObjeto().getArea() != null) {
                                        d.setArea(bean.getObjeto().getArea());
                                    }
                                    d.setFecha(fecha);
                                    d.setUsuarioCrea(bean.getConexion().getUsuario().getUsuarioNombre());
                                    d.setTerminalCrea(bean.getConexion().getIp());
                                    d.setFechaHoraCrea(new Date());
                                    getDailyDiaRemoto().insertar(d);
                                    fechasExistentes.add(fechaTrunc);
                                    autoInsertados++;
                                }
                            }
                        }
                        cal.add(Calendar.DAY_OF_MONTH, 1);
                    }
                    if (autoInsertados>0) {
                        bean.addMensaje("Se agregaron " + autoInsertados + " días automáticamente para la periodicidad semanal");
                    }
                }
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

            // Validaciones para reuniones (tipo == 1)
            if (bean.getObjeto().getTipo() != null && bean.getObjeto().getTipo().intValue() == 1) {
                if (bean.getObjeto().getPeriodicidad() == null || bean.getObjeto().getPeriodicidad().trim().isEmpty()) {
                    bean.addError("Debe seleccionar la periodicidad para reuniones");
                    return;
                }
                if (bean.getObjeto().getPeriodicidad().startsWith("2")) { // Semanal
                    if (bean.getObjeto().getDias() == null || bean.getObjeto().getDias().trim().length() != 1) {
                        bean.addError("Para periodicidad semanal debe seleccionar exactamente un día");
                        return;
                    }
                    if (bean.getObjeto().getFechaFin() == null) {
                        bean.addError("Debe ingresar la Fecha Fin para periodicidad semanal");
                        return;
                    }
                }
            }
            // Si la periodicidad es "Diaria" y no se enviaron días, fijar por defecto Lunes-Viernes ANTES de actualizar
            if (bean.getObjeto().getPeriodicidad() != null && bean.getObjeto().getPeriodicidad().startsWith("1")) {
                if (bean.getObjeto().getDias() == null || bean.getObjeto().getDias().trim().isEmpty()) {
                    bean.getObjeto().setDias("12345");
                }
            }

            getDailyDailyRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
            // Si se especificaron días nuevos, insertarlos
            if (bean.getDiasNuevos() != null && !bean.getDiasNuevos().isEmpty()) {
                bean.getObjeto().getId();
                insertarDiasDelDaily(bean, bean.getObjeto().getId());
            }
            // Si la periodicidad es diaria y no se pasaron días nuevos, generar automáticamente
            else if (bean.getObjeto().getPeriodicidad() != null && bean.getObjeto().getPeriodicidad().startsWith("1")) {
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

    private Date truncateDate(Date fecha) {
        if (fecha == null) return null;
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    private boolean isDiaHabil(Date fecha) {
        try {
            // Si no existe registro => hábil. Si existe, respetar el flag 'habil'.
            GnDiaHabil d = getCalendarioRemoto().consultarDia(fecha);
            if (d == null) {
                return true;
            }
            return d.isHabil();
        } catch (Exception ex) {
            // Si ocurre error al consultar el calendario, asumimos hábil para no bloquear la operación
            return true;
        }
    }

    @Override
    public boolean esDiaHabil(Date fecha) {
        return isDiaHabil(fecha);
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
