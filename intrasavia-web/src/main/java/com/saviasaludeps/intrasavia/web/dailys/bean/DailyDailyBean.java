/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.dailys.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import static com.saviasaludeps.intrasavia.dominio.administracion.Modulo.ID_DAILY;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyDailys;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyDia;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.web.dailys.servicio.DailyDailyServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.PrimeFaces;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

/**
 *
 * @author AYPUERTA03-0347
 */
@ManagedBean
@ViewScoped
public class DailyDailyBean extends Url {

    private DailyDailyServicioIface controlador;
    private DailyDailys objeto;
    private List<DailyDailys> registros;
    private LazyDataModel<DailyDailys> lazyDaily;

    private ParamConsulta paramConsultaDias;
    private List<DailyDia> listaDias;
    private HashMap<Integer, DailyDia> hashDias;
    private LazyDataModel<DailyDia> lazyDia;
    private DailyDia dia;
    private List<DailyDia> diasNuevos;
    private List<DailyDia> diasModificar;
    private List<DailyDia> diasEliminar = new ArrayList<>();
    private List<Area> listaAreas;
    private List<Area> listaAreasFiltro;
    private HashMap<Integer, Area> hashAreas;
    private HashMap<Integer, Area> hashAreasFiltro;
    private List<Map.Entry<String, String>> listaPeriodicidadFiltro;
    private List<Map.Entry<String, String>> listaDiasFiltro;
    private String tipoSeleccion = "unica";
    private Date fechaInicio;
    private Date fechaFin;

    private static final char UNICA = '0';
    private static final char DIARIA = '1';
    private static final char SEMANAL = '2';
    private static final char MENSUAL = '3';
    private static final char TRIMESTRAL = '4';
    private static final char SEMESTRAL = '5';
    private static final char ANUAL = '6';

    private static final char DOMINGO = '0';
    private static final char LUNES = '1';
    private static final char MARTES = '2';
    private static final char MIERCOLES = '3';
    private static final char JUEVES = '4';
    private static final char VIERNES = '5';
    private static final char SABADO = '6';

    private HashMap<String, String> dias;
    private HashMap<String, String> periodicidad;
    private int indiceDiaNuevoEnEdicion = -1;

    public Date getFechaMinimaFin() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    public DailyDailyBean() {
        this.objeto = new DailyDailys();
        this.paramConsultaDias = new ParamConsulta();
        this.diasNuevos = new ArrayList<>();
        this.diasEliminar = new ArrayList<>();
        Modulo mod = super.validarModulo(ID_DAILY);
        if (mod == null || getConexion().getUsuario().getPersona() == null || (getConexion().getUsuario().getPersona().isModProyectos() == false)) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyDaily = new LazyDataModel<DailyDailys>() {
                private List<DailyDailys> dailys;

                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<DailyDailys> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    registros = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return registros;
                }

                @Override
                public String getRowKey(DailyDailys vendedor) {
                    return vendedor.getId().toString();
                }

                @Override
                public DailyDailys getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (DailyDailys vendedor : dailys) {
                        if (id.equals(vendedor.getId())) {
                            return vendedor;
                        }
                    }
                    return null;
                }

            };

            lazyDia = new LazyDataModel<DailyDia>() {
                private List<DailyDia> dias2;

                @Override
                public int count(Map<String, FilterMeta> filterBy) {
                    int bd = (getParamConsultaDias() != null) ? getParamConsultaDias().getCantidadRegistros() : 0;
                    int nuevos = (diasNuevos != null) ? diasNuevos.size() : 0;
                    return bd + nuevos;
                }

                @Override
                public List<DailyDia> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsultaDias().setPrimerRegistro(primerRegistro);
                    getParamConsultaDias().setRegistrosPagina(registrosPagina);
                    getParamConsultaDias().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsultaDias().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescarDias();
                    listaDias = getListaDias();

                    int totalBD = (getParamConsultaDias() != null) ? getParamConsultaDias().getCantidadRegistros() : 0;
                    int totalNuevos = (diasNuevos != null) ? diasNuevos.size() : 0;
                    int total = totalBD + totalNuevos;

                    int start = primerRegistro;
                    int end = primerRegistro + registrosPagina;

                    List<DailyDia> combinado = new ArrayList<>();
                    if (listaDias != null && !listaDias.isEmpty()) {
                        for (DailyDia dia : listaDias) {
                            boolean estaEliminado = false;
                            if (diasEliminar != null) {
                                for (DailyDia eliminado : diasEliminar) {
                                    if (eliminado != null && dia != null && eliminado.getId().equals(dia.getId())) {
                                        estaEliminado = true;
                                        break;
                                    }
                                }
                            }
                            if (!estaEliminado) {
                                combinado.add(dia);
                            }
                        }
                    }
                    if (diasNuevos != null && !diasNuevos.isEmpty()) {
                        combinado.addAll(diasNuevos);
                    }

                    if (listaOrdenes != null && !listaOrdenes.isEmpty()) {
                        Map.Entry<String, SortMeta> firstOrder = listaOrdenes.entrySet().iterator().next();
                        String campo = firstOrder.getKey();
                        SortMeta sm = firstOrder.getValue();
                        final boolean asc = (sm != null && sm.getOrder() != null) ? sm.getOrder().isAscending() : true;
                        if ("fecha".equalsIgnoreCase(campo)) {
                            combinado.sort((a, b) -> {
                                Date da = a != null ? a.getFecha() : null;
                                Date db = b != null ? b.getFecha() : null;
                                if (da == null && db == null) {
                                    return 0;
                                }
                                if (da == null) {
                                    return asc ? -1 : 1;
                                }
                                if (db == null) {
                                    return asc ? 1 : -1;
                                }
                                return asc ? da.compareTo(db) : db.compareTo(da);
                            });
                        }
                    }

                    setRowCount(combinado.size());
                    int from = Math.max(0, start);
                    int to = Math.min(combinado.size(), end);
                    List<DailyDia> resultado = new ArrayList<>();
                    if (from < to) {
                        resultado.addAll(combinado.subList(from, to));
                    }

                    this.dias2 = resultado;
                    return resultado;
                }

                @Override
                public String getRowKey(DailyDia vendedor) {
                    return vendedor.getId().toString();
                }

                @Override
                public DailyDia getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (DailyDia vendedor : dias2) {
                        if (id.equals(vendedor.getId())) {
                            return vendedor;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getDailyDailyServicio().cargaInial(this);
        listar();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getDailyDailyServicio().Accion(this);
    }

    public void refrescarDias() {
        super.setAccion(Url.ACCION_EDITAR);
        super.setDoAccion(Url.ACCION_LISTAR);
        getDailyDailyServicio().Accion(this);
    }

    public void resetPaginaDias() {
        try {
            if (this.paramConsultaDias == null) {
                this.paramConsultaDias = new ParamConsulta();
            }
            this.paramConsultaDias.setPrimerRegistro(0);
            refrescarDias();
        } catch (Exception e) {
            addError("Error al reiniciar paginador de días: " + e.getMessage());
        }
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public void ver(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_VER);
        super.setDoAccion(Url.ACCION_LISTAR);

        if (getParamConsultaDias().getFiltros() == null) {
            getParamConsultaDias().setFiltros(new HashMap<>());
        }
        getParamConsultaDias().getFiltros().put("dailyDailyId", "= " + id);

        getDailyDailyServicio().Accion(this);

        if (!super.isError()) {
            PrimeFaces.current().ajax().update("frmVer");
            PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        }
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getDailyDailyServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmCrear");
        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void editar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_EDITAR);
        super.setDoAccion(Url.ACCION_LISTAR);

        if (getParamConsultaDias().getFiltros() == null) {
            getParamConsultaDias().setFiltros(new HashMap<>());
        }
        getParamConsultaDias().getFiltros().put("dailyDailyId", "= " + id);

        getDailyDailyServicio().Accion(this);

        if (!super.isError()) {
            PrimeFaces.current().ajax().update("frmEditar");
            PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
        }
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getDailyDailyServicio().Accion(this);
        if (!super.isError()) {
            diasNuevos = new ArrayList<>();
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void crearDia() {
        dia = new DailyDia();
        dia.setDailyDaily(objeto);
        dia.setFecha(new java.util.Date());
    }

    public void guardarDia() {
        try {
            if ("unica".equals(tipoSeleccion)) {
                guardarDiaUnico();
            } else if ("rango".equals(tipoSeleccion)) {
                guardarRangoFechas();
            }

            generarMensajes();
        } catch (Exception e) {
            addError("Error al agregar el día: " + e.getMessage());
        }

    }

    private void guardarDiaUnico() {
        if (dia == null || dia.getFecha() == null) {
            addError("Debe ingresar una fecha");
            return;
        }

        if (esFechaDuplicada(dia.getFecha())) {
            SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
            String fechaFormateada = formatoFecha.format(dia.getFecha());
            addError("La fecha " + fechaFormateada + " ya fue seleccionada. Seleccione una fecha diferente.");
        } else {
            // Validar día hábil
            try {
                if (!getDailyDailyServicio().esDiaHabil(dia.getFecha())) {
                    SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
                    String fechaFormateada = formatoFecha.format(dia.getFecha());
                    addError("La fecha " + fechaFormateada + " es no hábil y no puede ser agregada.");
                    return;
                }
            } catch (Exception ex) {
                // Si falla la consulta, asumimos hábil para no bloquear al usuario
            }

            // Si la periodicidad del objeto es semanal, verificar que la fecha corresponda al día seleccionado
            if (objeto != null && objeto.getPeriodicidad() != null && objeto.getPeriodicidad().startsWith(String.valueOf(SEMANAL))) {
                String diasStr = objeto.getDias();
                if (diasStr != null && !diasStr.trim().isEmpty()) {
                    char diaCharSeleccionado = diasStr.trim().charAt(0);
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(dia.getFecha());
                    int dow = cal.get(Calendar.DAY_OF_WEEK);
                    int desiredDow = -1;
                    switch (diaCharSeleccionado) {
                        case '0':
                            desiredDow = Calendar.SUNDAY;
                            break;
                        case '1':
                            desiredDow = Calendar.MONDAY;
                            break;
                        case '2':
                            desiredDow = Calendar.TUESDAY;
                            break;
                        case '3':
                            desiredDow = Calendar.WEDNESDAY;
                            break;
                        case '4':
                            desiredDow = Calendar.THURSDAY;
                            break;
                        case '5':
                            desiredDow = Calendar.FRIDAY;
                            break;
                        case '6':
                            desiredDow = Calendar.SATURDAY;
                            break;
                    }
                    if (desiredDow != -1 && dow != desiredDow) {
                        SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
                        String fechaFormateada = formatoFecha.format(dia.getFecha());
                        addError("La fecha " + fechaFormateada + " no corresponde al día seleccionado para periodicidad semanal");
                        return;
                    }
                }
            }

            dia.setPendienteGuardar(true);
            dia.setId(-(diasNuevos.size() + 1));
            if (diasNuevos == null) {
                diasNuevos = new ArrayList<>();
            }
            diasNuevos.add(dia);
            if (listaDias == null) {
                listaDias = new ArrayList<>();
            }
            listaDias.add(dia);
            if (getObjeto() != null) {
                if (getObjeto().getDailyDiasList() == null) {
                    getObjeto().setDailyDiasList(new ArrayList<>());
                }
                getObjeto().getDailyDiasList().add(dia);
            }

            try {
                PrimeFaces.current().ajax().update("frmCrear:tablaDias", "frmEditar:tablaDiasEditar", "frmEditar:pnlDias");
            } catch (Exception ex) {
            }

            actualizarTablas();

            addMensaje("Día agregado exitosamente");
            dia = null;
        }
    }

    private void guardarRangoFechas() {
        if (fechaInicio == null || fechaFin == null) {
            addError("Debe ingresar ambas fechas del rango");
            return;
        }

        if (fechaInicio.after(fechaFin)) {
            addError("La fecha de inicio debe ser anterior o igual a la fecha fin");
            return;
        }

        if (diasNuevos == null) {
            diasNuevos = new ArrayList<>();
        }

        SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
        List<Date> fechasDelRango = generarRangoFechas(fechaInicio, fechaFin);

        int diasAgregados = 0;
        int diasDuplicados = 0;
        List<String> fechasDuplicadasStr = new ArrayList<>();

        List<String> fechasNoHabilesStr = new ArrayList<>();
        List<String> fechasNoCoincidenStr = new ArrayList<>();

        for (Date fecha : fechasDelRango) {
            // Si periodicidad es semanal, sólo procesar las fechas que coincidan con el día seleccionado
            if (objeto != null && objeto.getPeriodicidad() != null && objeto.getPeriodicidad().startsWith(String.valueOf(SEMANAL))) {
                String diasStr = objeto.getDias();
                if (diasStr == null || diasStr.trim().isEmpty()) {
                    // si no hay día seleccionado, no agregamos
                    fechasNoCoincidenStr.add(formatoFecha.format(fecha));
                    continue;
                }
                char diaCharSeleccionado = diasStr.trim().charAt(0);
                Calendar cal = Calendar.getInstance();
                cal.setTime(fecha);
                int dow = cal.get(Calendar.DAY_OF_WEEK);
                int desiredDow = -1;
                switch (diaCharSeleccionado) {
                    case '0':
                        desiredDow = Calendar.SUNDAY;
                        break;
                    case '1':
                        desiredDow = Calendar.MONDAY;
                        break;
                    case '2':
                        desiredDow = Calendar.TUESDAY;
                        break;
                    case '3':
                        desiredDow = Calendar.WEDNESDAY;
                        break;
                    case '4':
                        desiredDow = Calendar.THURSDAY;
                        break;
                    case '5':
                        desiredDow = Calendar.FRIDAY;
                        break;
                    case '6':
                        desiredDow = Calendar.SATURDAY;
                        break;
                }
                if (desiredDow == -1 || dow != desiredDow) {
                    fechasNoCoincidenStr.add(formatoFecha.format(fecha));
                    continue;
                }
            }

            // Verificar día hábil
            try {
                if (!getDailyDailyServicio().esDiaHabil(fecha)) {
                    fechasNoHabilesStr.add(formatoFecha.format(fecha));
                    continue;
                }
            } catch (Exception ex) {
                // Si falla la consulta asumimos hábil para no bloquear la operación
            }

            if (esFechaDuplicada(fecha)) {
                diasDuplicados++;
                fechasDuplicadasStr.add(formatoFecha.format(fecha));
            } else {
                DailyDia nuevoDia = new DailyDia();
                nuevoDia.setFecha(fecha);
                nuevoDia.setPendienteGuardar(true);
                nuevoDia.setId(-(diasNuevos.size() + 1));

                nuevoDia.setDailyDaily(objeto);

                diasNuevos.add(nuevoDia);
                if (listaDias == null) {
                    listaDias = new ArrayList<>();
                }
                listaDias.add(nuevoDia);
                if (getObjeto() != null) {
                    if (getObjeto().getDailyDiasList() == null) {
                        getObjeto().setDailyDiasList(new ArrayList<>());
                    }
                    getObjeto().getDailyDiasList().add(nuevoDia);
                }

                diasAgregados++;
            }
        }

        if (diasAgregados > 0) {
            addMensaje(diasAgregados + " día(s) agregado(s) exitosamente");
            try {
                PrimeFaces.current().ajax().update("frmCrear:tablaDias", "frmEditar:tablaDiasEditar", "frmEditar:pnlDias");
            } catch (Exception ex) {
            }

            actualizarTablas();
        }

        if (diasDuplicados > 0) {
            String mensaje = diasDuplicados + " fecha(s) duplicada(s): "
                    + String.join(", ", fechasDuplicadasStr);
            addError(mensaje);
        }

        // Mensajes adicionales: no hábiles y no coincidentes con el día seleccionado (semanal)
        if (!fechasNoHabilesStr.isEmpty()) {
            addError("Fechas no hábiles omitidas: " + String.join(", ", fechasNoHabilesStr));
        }
        if (!fechasNoCoincidenStr.isEmpty()) {
            addError("Fechas omitidas por no corresponder al día seleccionado: " + String.join(", ", fechasNoCoincidenStr));
        }

        fechaInicio = null;
        fechaFin = null;
        tipoSeleccion = "unica";
        diasDuplicados = 0;
        fechasDuplicadasStr = new ArrayList<>();

    }

    public void eliminarDiaNuevoPorIndice(int indice) {
        try {
            DailyDia eliminado = null;
            if (diasNuevos != null && indice >= 0 && indice < diasNuevos.size()) {
                eliminado = diasNuevos.remove(indice);
            }

            if (eliminado != null && listaDias != null && !listaDias.isEmpty()) {
                for (int i = 0; i < listaDias.size(); i++) {
                    DailyDia d = listaDias.get(i);
                    if (d != null && eliminado.getId().equals(d.getId())) {
                        listaDias.remove(i);
                        break;
                    }
                }
            }

            if (eliminado != null) {
                try {
                    PrimeFaces.current().ajax().update("frmCrear:tablaDias frmEditar:tablaDiasEditar frmVer:tablaDiasVer");
                    if (lazyDia != null) {
                        int bd = (getParamConsultaDias() != null) ? getParamConsultaDias().getCantidadRegistros() : 0;
                        int nuevos = (diasNuevos != null) ? diasNuevos.size() : 0;
                        lazyDia.setRowCount(bd + nuevos);
                    }
                } catch (Exception e) {
                }
            }
            try {
                PrimeFaces.current().ajax().update("frmCrear:tablaDias frmEditar:tablaDiasEditar frmVer:tablaDiasVer");
                PrimeFaces.current().ajax().update("frmCrear:tablaDias");
                if (lazyDia != null) {
                    int bd = (getParamConsultaDias() != null) ? getParamConsultaDias().getCantidadRegistros() : 0;
                    int nuevos = (diasNuevos != null) ? diasNuevos.size() : 0;
                    lazyDia.setRowCount(bd + nuevos);
                }
            } catch (Exception e) {
            }
        } catch (Exception e) {
            addError("Error al eliminar día: " + e.getMessage());
        }
    }

    public void eliminarDiaNuevoPorId(Integer id) {
        try {
            if (id == null) {
                return;
            }
            DailyDia eliminado = null;
            if (diasNuevos != null && !diasNuevos.isEmpty()) {
                for (int i = 0; i < diasNuevos.size(); i++) {
                    DailyDia d = diasNuevos.get(i);
                    if (d != null && id.equals(d.getId())) {
                        eliminado = diasNuevos.remove(i);
                        break;
                    }
                }
            }

            if (eliminado != null && listaDias != null && !listaDias.isEmpty()) {
                for (int i = 0; i < listaDias.size(); i++) {
                    DailyDia d = listaDias.get(i);
                    if (d != null && eliminado.getId().equals(d.getId())) {
                        listaDias.remove(i);
                        break;
                    }
                }
            }

            if (eliminado != null) {
                try {
                    PrimeFaces.current().ajax().update("frmCrear:tablaDias frmEditar:tablaDiasEditar frmVer:tablaDiasVer");
                    if (lazyDia != null) {
                        int bd = (getParamConsultaDias() != null) ? getParamConsultaDias().getCantidadRegistros() : 0;
                        int nuevos = (diasNuevos != null) ? diasNuevos.size() : 0;
                        lazyDia.setRowCount(bd + nuevos);
                    }
                } catch (Exception e) {
                }
            }
        } catch (Exception e) {
            addError("Error al eliminar día: " + e.getMessage());
        }
    }

    public void editarDiaNuevo(DailyDia diaAEditar, int indice) {
        try {
            if (diaAEditar == null) {
                addError("Error: Día no encontrado");
                return;
            }

            if (indice < 0 || diasNuevos == null || indice >= diasNuevos.size()) {
                // Intentar recuperar el índice buscando por id o por fecha (días nuevos pueden no tener id)
                if (diasNuevos == null || diasNuevos.isEmpty()) {
                    // No hay días nuevos para editar
                    return;
                }

                int encontrado = -1;
                // Primera opción: coincidencia por id si existe
                if (diaAEditar.getId() != null) {
                    for (int i = 0; i < diasNuevos.size(); i++) {
                        DailyDia d = diasNuevos.get(i);
                        if (d != null && d.getId() != null && d.getId().equals(diaAEditar.getId())) {
                            encontrado = i;
                            break;
                        }
                    }
                }

                // Segunda opción: coincidencia por fecha (formato día)
                if (encontrado == -1 && diaAEditar.getFecha() != null) {
                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                    String target = formatter.format(diaAEditar.getFecha());
                    for (int i = 0; i < diasNuevos.size(); i++) {
                        DailyDia d = diasNuevos.get(i);
                        if (d != null && d.getFecha() != null) {
                            String f = formatter.format(d.getFecha());
                            if (f.equals(target)) {
                                encontrado = i;
                                break;
                            }
                        }
                    }
                }

                // Tercera opción: usar el índice recibido si ahora es válido (caso en que la tabla no cambió)
                if (encontrado == -1 && indice >= 0 && indice < diasNuevos.size()) {
                    encontrado = indice;
                }

                if (encontrado != -1) {
                    indice = encontrado;
                } else {
                    // No se encontró ninguna coincidencia: salir silenciosamente
                    return;
                }
            }

            indiceDiaNuevoEnEdicion = indice;

            dia = new DailyDia();
            dia.setId(diaAEditar.getId());
            dia.setFecha(diaAEditar.getFecha());
            dia.setArea(diaAEditar.getArea());
            dia.setDailyDaily(diaAEditar.getDailyDaily());
            dia.setPendienteGuardar(true);

            dia.setUsuarioCrea(diaAEditar.getUsuarioCrea());
            dia.setTerminalCrea(diaAEditar.getTerminalCrea());
            dia.setFechaHoraCrea(diaAEditar.getFechaHoraCrea());

        } catch (Exception e) {
            addError("Error al cargar día para edición: " + e.getMessage());
        }
    }

    public void editarDiaGuardado(DailyDia diaAEditar) {
        try {
            if (diaAEditar == null) {
                addError("Error: Día no encontrado");
                return;
            }

            dia = new DailyDia();
            dia.setId(diaAEditar.getId());
            dia.setFecha(diaAEditar.getFecha());
            dia.setArea(diaAEditar.getArea());
            dia.setDailyDaily(diaAEditar.getDailyDaily());
            dia.setPendienteGuardar(true);
            dia.setPendienteModificar(true);

            dia.setUsuarioCrea(diaAEditar.getUsuarioCrea());
            dia.setTerminalCrea(diaAEditar.getTerminalCrea());
            dia.setFechaHoraCrea(diaAEditar.getFechaHoraCrea());
        } catch (Exception e) {
            addError("Error al cargar día para edición: " + e.getMessage());
        }
    }

    public void eliminarDiaGuardado(DailyDia diaAEliminar) {
        try {
            if (diaAEliminar == null) {
                return;
            }
            if (diaAEliminar.isPendienteGuardar()) {
                if (diasNuevos != null && !diasNuevos.isEmpty()) {
                    diasNuevos.removeIf(d -> d != null && diaAEliminar.getId().equals(d.getId()));
                }
                if (listaDias != null && !listaDias.isEmpty()) {
                    listaDias.removeIf(d -> d != null && diaAEliminar.getId().equals(d.getId()));
                }
                actualizarTablas();
                return;
            }

            diasEliminar.add(diaAEliminar);

            // Eliminar de la lista de días gestionada en memoria
            if (listaDias != null) {
                listaDias.remove(diaAEliminar);
            }

            // Eliminar también del objeto principal para que la tabla de pnlDias
            // (value="#{dailyDailyBean.objeto.dailyDiasList}") se actualice de inmediato
            if (objeto != null && objeto.getDailyDiasList() != null) {
                objeto.getDailyDiasList().removeIf(d -> d != null && d.getId() != null
                        && d.getId().equals(diaAEliminar.getId()));
            }

            if (getParamConsultaDias() != null) {
                int cantidadActual = getParamConsultaDias().getCantidadRegistros();
                getParamConsultaDias().setCantidadRegistros(Math.max(0, cantidadActual - 1));
            }
            try {
                PrimeFaces.current().ajax().update("frmCrear:tablaDias", "frmEditar:tablaDiasEditar", "frmEditar:pnlDias");
            } catch (Exception ex) {
            }

            actualizarTablas();

        } catch (Exception e) {
            addError("Error al eliminar día: " + e.getMessage());
        }
    }


    public List<DailyDia> getDailyDiasOrdenadosEditar() {
        if (objeto == null || objeto.getDailyDiasList() == null) {
            return new ArrayList<>();
        }

        List<DailyDia> copia = new ArrayList<>(objeto.getDailyDiasList());
        Collections.sort(copia, (d1, d2) -> {
            boolean p1 = d1 != null && d1.isPendienteGuardar();
            boolean p2 = d2 != null && d2.isPendienteGuardar();

            // Pendientes por guardar primero
            if (p1 != p2) {
                return p1 ? -1 : 1;
            }

            // Si ambos son pendientes, el último agregado debe ir de primero.
            // Los días nuevos se crean con id negativo: -1, -2, -3... (entre más negativo, más reciente).
            if (p1 && p2) {
                Integer id1 = (d1 != null) ? d1.getId() : null;
                Integer id2 = (d2 != null) ? d2.getId() : null;
                if (id1 != null && id2 != null) {
                    // ascendente: -3, -2, -1  => el más reciente (más negativo) queda primero
                    return id1.compareTo(id2);
                }
                if (id1 == null && id2 == null) {
                    return 0;
                }
                return (id1 == null) ? 1 : -1;
            }

            Date f1 = (d1 != null) ? d1.getFecha() : null;
            Date f2 = (d2 != null) ? d2.getFecha() : null;

            if (f1 == null && f2 == null) {
                return 0;
            }
            if (f1 == null) {
                return 1;
            }
            if (f2 == null) {
                return -1;
            }
            return f1.compareTo(f2);
        });

        return copia;
    }

    private void actualizarTablas() {
        try {
            PrimeFaces.current().ajax().update(
                    "frmEditar:pnlDias",
                    "frmCrear:pnlDiasCrear",
                    "frmEditar:tablaDiasEditar",
                    "frmCrear:tablaDias",
                    "frmCrear",
                    "frmEditar",
                    "frmVer:tablaDiasVer",
                    "frmCrear:tablaDias", "frmEditar:tablaDiasEditar", "frmEditar:pnlDias"
            );

            if (lazyDia != null) {
                int bd = (getParamConsultaDias() != null) ? getParamConsultaDias().getCantidadRegistros() : 0;
                int nuevos = (diasNuevos != null) ? diasNuevos.size() : 0;
                lazyDia.setRowCount(Math.max(0, bd + nuevos));
            }
        } catch (Exception e) {
            System.err.println("Error actualizando tablas: " + e.getMessage());
        }
    }

    public void modificarDiaGuardado() {
        try {
            if (dia == null || dia.getFecha() == null) {
                addError("Debe ingresar una fecha");
                return;
            }

            dia.setUsuarioModifica(getConexion().getUsuario().getUsuario());
            dia.setTerminalModifica(getConexion().getIp());
            dia.setFechaHoraModifica(new Date());

            if (diasModificar == null) {
                diasModificar = new ArrayList<>();
            }

            boolean yaEnLista = false;
            for (int i = 0; i < diasModificar.size(); i++) {
                if (diasModificar.get(i).getId().equals(dia.getId())) {
                    diasModificar.set(i, dia);
                    yaEnLista = true;
                    break;
                }
            }

            if (!yaEnLista) {
                if (esFechaDuplicada(dia.getFecha())) {
                    SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
                    addError("La fecha " + formato.format(dia.getFecha()) + " ya fue seleccionada. Seleccione una fecha diferente.");
                    return;
                }
                diasModificar.add(dia);
            }

            if (listaDias != null) {
                for (int i = 0; i < listaDias.size(); i++) {
                    if (listaDias.get(i).getId().equals(dia.getId())) {
                        listaDias.set(i, dia);
                        break;
                    }
                }
            }

            if (lazyDia != null) {
                lazyDia.setRowCount(0);
            }

            addMensaje("Día marcado para modificación y actualizado visualmente");

            dia = null;

            generarMensajes();

        } catch (Exception e) {
            addError("Error al modificar día: " + e.getMessage());
        }
    }

    public void modificarDiaNuevo() {
        try {
            if (dia == null || dia.getFecha() == null) {
                addError("Debe ingresar una fecha");
                return;
            }

            if (diasNuevos == null) {
                diasNuevos = new ArrayList<>();
            }

            if (indiceDiaNuevoEnEdicion < 0 || indiceDiaNuevoEnEdicion >= diasNuevos.size()) {
                // Intentar recuperar el índice buscando por id (flujo UI puede enviar índices desactualizados)
                int encontrado = -1;
                Integer idDia = (dia != null) ? dia.getId() : null;
                if (idDia != null) {
                    for (int i = 0; i < diasNuevos.size(); i++) {
                        DailyDia d = diasNuevos.get(i);
                        if (d != null && d.getId() != null && d.getId().equals(idDia)) {
                            encontrado = i;
                            break;
                        }
                    }
                }
                if (encontrado != -1) {
                    indiceDiaNuevoEnEdicion = encontrado;
                } else {
                    // No se encontró; posible condición de carrera o acción inválida.
                    // Salir silenciosamente para no mostrar un error incorrecto al usuario.
                    dia = null;
                    indiceDiaNuevoEnEdicion = -1;
                    return;
                }
            }

            if (esFechaDuplicadaParaEdicionNuevos(dia.getFecha(), indiceDiaNuevoEnEdicion)) {
                SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
                addError("La fecha " + formato.format(dia.getFecha()) + " ya fue seleccionada. Seleccione una fecha diferente.");
                return;
            }

            dia.setUsuarioModifica(getConexion().getUsuario().getUsuario());
            dia.setTerminalModifica(getConexion().getIp());
            dia.setFechaHoraModifica(new Date());

            diasNuevos.set(indiceDiaNuevoEnEdicion, dia);

            addMensaje("Día actualizado exitosamente");

            dia = null;
            indiceDiaNuevoEnEdicion = -1;

            generarMensajes();

        } catch (Exception e) {
            addError("Error al modificar día: " + e.getMessage());
        }
    }

    public void borrar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_BORRAR);
        getDailyDailyServicio().Accion(this);
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getDailyDailyServicio().Accion(this);
        if (!super.isError()) {
            diasNuevos = new ArrayList<>();
            diasModificar = new ArrayList<>();
            diasEliminar = new ArrayList<>();
            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
        }
        procesoFinal();

    }

    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_CREAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_EDITAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_GUARDAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmDailys");
                case Url.ACCION_MODIFICAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmDailys");
                case Url.ACCION_BORRAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmDailys");
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmDailys");
                    break;
                case Url.ACCION_VER:
                    crearLog(getObjeto().toString());
                    break;
            }
        }
        generarMensajes();
    }

    /*------------------
    METODOS AUXILIARES--
    --------------------
     */
    public void limpiarDiasNuevos() {
        try {
            if (diasNuevos != null) {
                diasNuevos.clear();
            }
            diasNuevos = new ArrayList<>();

            if (objeto != null && objeto.getDailyDiasList() != null) {
                objeto.getDailyDiasList().removeIf(DailyDia::isPendienteGuardar);
            }

            if (listaDias != null) {
                listaDias.removeIf(DailyDia::isPendienteGuardar);
            }

            resetLazyModel();

            dia = null;
            fechaInicio = null;
            fechaFin = null;
            tipoSeleccion = "unica";

            PrimeFaces.current().ajax().update(
                    "frmEditar:tablaDiasEditar",
                    "frmEditar:pnlDias"
            );

            PrimeFaces.current().executeScript(
                    "PF('dialogoCrear').hide(); PF('dialogoEditar').hide();"
            );

        } catch (Exception e) {
            addError("Error limpiando días temporales");
        }
    }

    private void resetLazyModel() {
        if (lazyDia != null) {
            int bd = (getParamConsultaDias() != null) ? getParamConsultaDias().getCantidadRegistros() : 0;
            int nuevos = (diasNuevos != null) ? diasNuevos.size() : 0;
            lazyDia.setRowCount(bd + nuevos);
        }
    }

    private List<Date> generarRangoFechas(Date inicio, Date fin) {
        List<Date> fechas = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(inicio);

        while (!calendar.getTime().after(fin)) {
            fechas.add(calendar.getTime());
            calendar.add(Calendar.DAY_OF_MONTH, 1);
        }

        return fechas;
    }

    private boolean esFechaDuplicada(Date fecha) {

        if (fecha == null || objeto == null || objeto.getDailyDiasList() == null) {
            return false;
        }

        String fechaNueva = formatearFecha(fecha);

        for (DailyDia d : objeto.getDailyDiasList()) {

            // Ignorar días temporales
            if (Boolean.TRUE.equals(d.isPendienteGuardar())) {
                continue;
            }

            if (d.getFecha() != null
                    && fechaNueva.equals(formatearFecha(d.getFecha()))) {
                return true;
            }
        }

        return false;
    }

    private String formatearFecha(Date fecha) {
        return new SimpleDateFormat("yyyyMMdd").format(fecha);
    }

    private boolean esFechaDuplicadaParaEdicionNuevos(Date fechaNueva, int indiceExcluir) {
        if (fechaNueva == null || diasNuevos == null) {
            return false;
        }

        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        String fechaNuevaStr = formatter.format(fechaNueva);

        for (int i = 0; i < diasNuevos.size(); i++) {
            if (i != indiceExcluir && diasNuevos.get(i).getFecha() != null) {
                String fechaExistenteStr = formatter.format(diasNuevos.get(i).getFecha());
                if (fechaNuevaStr.equals(fechaExistenteStr)) {
                    return true;
                }
            }
        }

        if (listaDias != null) {
            for (DailyDia diaGuardado : listaDias) {
                if (diaGuardado.getFecha() != null) {
                    String fechaGuardadaStr = formatter.format(diaGuardado.getFecha());
                    if (fechaNuevaStr.equals(fechaGuardadaStr)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public String getNombrePeriodicidad(String periodicidad) {
        if (periodicidad == null || periodicidad.isEmpty()) {
            return "Desconocido";
        }

        char p = periodicidad.charAt(0);
        switch (p) {
            case DIARIA:
                return "Diaria";
            case SEMANAL:
                return "Semanal";
            case MENSUAL:
                return "Mensual";
            case TRIMESTRAL:
                return "Trimestral";
            case SEMESTRAL:
                return "Semestral";
            default:
                return "Desconocido";
        }
    }

    public static String getDias(String dias) {
        if (dias == null || dias.trim().isEmpty()) {
            return "";
        }

        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < dias.length(); i++) {
            char dia = dias.charAt(i);

            switch (dia) {
                case DOMINGO:
                    if (resultado.length() > 0) {
                        resultado.append(",");
                    }
                    resultado.append("Domingo");
                    break;
                case LUNES:
                    if (resultado.length() > 0) {
                        resultado.append(",");
                    }
                    resultado.append("Lunes");
                    break;
                case MARTES:
                    if (resultado.length() > 0) {
                        resultado.append(",");
                    }
                    resultado.append("Martes");
                    break;
                case MIERCOLES:
                    if (resultado.length() > 0) {
                        resultado.append(",");
                    }
                    resultado.append("Miércoles");
                    break;
                case JUEVES:
                    if (resultado.length() > 0) {
                        resultado.append(",");
                    }
                    resultado.append("Jueves");
                    break;
                case VIERNES:
                    if (resultado.length() > 0) {
                        resultado.append(",");
                    }
                    resultado.append("Viernes");
                    break;
                case SABADO:
                    if (resultado.length() > 0) {
                        resultado.append(",");
                    }
                    resultado.append("Sábado");
                    break;
                default:
                    break;
            }
        }

        return resultado.toString();
    }

    private void inicializarDias() {
        dias = new HashMap<>();
        dias.put(String.valueOf(DOMINGO), "Domingo");
        dias.put(String.valueOf(LUNES), "Lunes");
        dias.put(String.valueOf(MARTES), "Martes");
        dias.put(String.valueOf(MIERCOLES), "Miércoles");
        dias.put(String.valueOf(JUEVES), "Jueves");
        dias.put(String.valueOf(VIERNES), "Viernes");
        dias.put(String.valueOf(SABADO), "Sábado");
    }

    private void inicializarPeriodicidad() {
        periodicidad = new HashMap<>();
        periodicidad.put(String.valueOf(DIARIA), "Diaria");
        periodicidad.put(String.valueOf(SEMANAL), "Semanal");
        periodicidad.put(String.valueOf(MENSUAL), "Mensual");
        periodicidad.put(String.valueOf(TRIMESTRAL), "Trimestral");
        periodicidad.put(String.valueOf(SEMESTRAL), "Semestral");
    }

    public void onTipoChange() {
        try {
            if (objeto != null && objeto.getTipo() != null && objeto.getTipo().intValue() == 0) {
                // Set defaults for Daily: periodicidad = Diaria, dias = Lunes-Viernes
                objeto.setPeriodicidad(String.valueOf(DIARIA));

                List<String> seleccionados = new ArrayList<>();
                seleccionados.add(String.valueOf(LUNES));
                seleccionados.add(String.valueOf(MARTES));
                seleccionados.add(String.valueOf(MIERCOLES));
                seleccionados.add(String.valueOf(JUEVES));
                seleccionados.add(String.valueOf(VIERNES));
                setDiasSeleccionados(seleccionados);

                // Ensure objeto.dias reflects the selection
                objeto.setDias("12345");

                // Clear any staged days to avoid stale data when switching to Daily
                if (diasNuevos != null) {
                    diasNuevos = new ArrayList<>();
                }
                if (diasEliminar != null) {
                    diasEliminar = new ArrayList<>();
                }
                if (listaDias != null) {
                    listaDias.clear();
                }
            }
            PrimeFaces.current().ajax().update("frmCrear:periodicidad", "frmCrear:dias", "frmEditar:periodicidadEditar", "frmEditar:diasEditar");
        } catch (Exception e) {
            // ignore
        }
    }

    public void onPeriodicidadChange() {
        try {
            if (objeto != null && objeto.getPeriodicidad() != null && objeto.getPeriodicidad().startsWith(String.valueOf(SEMANAL))) {
                List<String> seleccionados = getDiasSeleccionados();
                if (seleccionados != null && seleccionados.size() > 1) {
                    List<String> single = new ArrayList<>();
                    single.add(seleccionados.get(0));
                    setDiasSeleccionados(single);
                    objeto.setDias(single.get(0));
                }
            }
            PrimeFaces.current().ajax().update("frmCrear:dias", "frmEditar:diasEditar");
        } catch (Exception e) {
            // ignore
        }
    }

    public List<String> getDiasSeleccionados() {
        List<String> seleccionados = new ArrayList<>();
        if (objeto != null && objeto.getDias() != null && !objeto.getDias().isEmpty()) {
            for (char c : objeto.getDias().toCharArray()) {
                seleccionados.add(String.valueOf(c));
            }
        }
        return seleccionados;
    }

    public void setDiasSeleccionados(List<String> seleccionados) {
        if (seleccionados == null || seleccionados.isEmpty()) {
            objeto.setDias("");
        } else {
            StringBuilder sb = new StringBuilder();
            for (String s : seleccionados) {
                sb.append(s);
            }
            objeto.setDias(sb.toString());
        }
    }

    public List<javax.faces.model.SelectItem> getListaDiasSelectItems() {
        List<javax.faces.model.SelectItem> items = new ArrayList<>();
        if (dias == null) {
            inicializarDias();
        }
        for (Map.Entry<String, String> entry : dias.entrySet()) {
            items.add(new javax.faces.model.SelectItem(entry.getKey(), entry.getValue()));
        }
        return items;
    }

    public List<javax.faces.model.SelectItem> getListaPeriodicidadSelectItems() {
        List<javax.faces.model.SelectItem> items = new ArrayList<>();
        if (periodicidad == null) {
            inicializarPeriodicidad();
        }
        for (Map.Entry<String, String> entry : periodicidad.entrySet()) {
            items.add(new javax.faces.model.SelectItem(entry.getKey(), entry.getValue()));
        }
        return items;
    }

    public List<String> getPeriodicidadSeleccionada() {
        List<String> seleccionados = new ArrayList<>();
        if (objeto != null && objeto.getPeriodicidad() != null && !objeto.getPeriodicidad().isEmpty()) {
            seleccionados.add(objeto.getPeriodicidad());
        }
        return seleccionados;
    }

    public void setPeriodicidadSeleccionada(List<String> seleccionados) {
        if (seleccionados != null && !seleccionados.isEmpty()) {
            objeto.setPeriodicidad(seleccionados.get(0));
        } else {
            objeto.setPeriodicidad("");
        }
    }

    public DailyDailyServicioIface getDailyDailyServicio() {
        return controlador;
    }

    public void setDailyDailyServicio(DailyDailyServicioIface dailyDailyServicio) {
        this.controlador = dailyDailyServicio;
    }

    public DailyDailyServicioIface getControlador() {
        return controlador;
    }

    public void setControlador(DailyDailyServicioIface controlador) {
        this.controlador = controlador;
    }

    public DailyDailys getObjeto() {
        return objeto;
    }

    public void setObjeto(DailyDailys objeto) {
        this.objeto = objeto;
    }

    public List<DailyDailys> getRegistros() {
        return registros;
    }

    public void setRegistros(List<DailyDailys> registros) {
        this.registros = registros;
    }

    public LazyDataModel<DailyDailys> getLazyDaily() {
        return lazyDaily;
    }

    public void setLazyDaily(LazyDataModel<DailyDailys> lazyDaily) {
        this.lazyDaily = lazyDaily;
    }

    public List<Area> getListaAreas() {
        return listaAreas;
    }

    public void setListaAreas(List<Area> listaAreas) {
        this.listaAreas = listaAreas;
    }

    public HashMap<Integer, Area> getHashAreas() {
        return hashAreas;
    }

    public void setHashAreas(HashMap<Integer, Area> hashAreas) {
        this.hashAreas = hashAreas;
    }

    public List<Area> getListaAreasFiltro() {
        return listaAreasFiltro;
    }

    public void setListaAreasFiltro(List<Area> listaAreasFiltro) {
        this.listaAreasFiltro = listaAreasFiltro;
    }

    public HashMap<Integer, Area> getHashAreasFiltro() {
        return hashAreasFiltro;
    }

    public void setHashAreasFiltro(HashMap<Integer, Area> hashAreasFiltro) {
        this.hashAreasFiltro = hashAreasFiltro;
    }

    public List<Map.Entry<String, String>> getListaPeriodicidadFiltro() {
        if (listaPeriodicidadFiltro == null) {
            listaPeriodicidadFiltro = new ArrayList<>();
            if (periodicidad == null) {
                inicializarPeriodicidad();
            }
            for (Map.Entry<String, String> entry : periodicidad.entrySet()) {
                listaPeriodicidadFiltro.add(entry);
            }
        }
        return listaPeriodicidadFiltro;
    }

    public void setListaPeriodicidadFiltro(List<Map.Entry<String, String>> listaPeriodicidadFiltro) {
        this.listaPeriodicidadFiltro = listaPeriodicidadFiltro;
    }

    public List<Map.Entry<String, String>> getListaDiasFiltro() {
        if (listaDiasFiltro == null) {
            listaDiasFiltro = new ArrayList<>();
            if (dias == null) {
                inicializarDias();
            }
            for (Map.Entry<String, String> entry : dias.entrySet()) {
                listaDiasFiltro.add(entry);
            }
        }
        return listaDiasFiltro;
    }

    public void setListaDiasFiltro(List<Map.Entry<String, String>> listaDiasFiltro) {
        this.listaDiasFiltro = listaDiasFiltro;
    }

    public HashMap<String, String> getDias() {
        if (dias == null) {
            inicializarDias();
        }
        return dias;
    }

    public void setDias(HashMap<String, String> dias) {
        this.dias = dias;
    }

    public HashMap<String, String> getPeriodicidad() {
        if (periodicidad == null) {
            inicializarPeriodicidad();
        }
        return periodicidad;
    }

    public void setPeriodicidad(HashMap<String, String> periodicidad) {
        this.periodicidad = periodicidad;
    }

    public ParamConsulta getParamConsultaDias() {
        return paramConsultaDias;
    }

    public void setParamConsultaDias(ParamConsulta paramConsultaDias) {
        this.paramConsultaDias = paramConsultaDias;
    }

    public List<DailyDia> getListaDias() {
        return listaDias;
    }

    public void setListaDias(List<DailyDia> listaDias) {
        this.listaDias = listaDias;
    }

    public HashMap<Integer, DailyDia> getHashDias() {
        return hashDias;
    }

    public void setHashDias(HashMap<Integer, DailyDia> hashDias) {
        this.hashDias = hashDias;
    }

    public LazyDataModel<DailyDia> getLazyDia() {
        return lazyDia;
    }

    public void setLazyDia(LazyDataModel<DailyDia> lazyDia) {
        this.lazyDia = lazyDia;
    }

    public DailyDia getDia() {
        return dia;
    }

    public void setDia(DailyDia dia) {
        this.dia = dia;
    }

    public List<DailyDia> getDiasNuevos() {
        return diasNuevos;
    }

    public void setDiasNuevos(List<DailyDia> diasNuevos) {
        this.diasNuevos = diasNuevos;
    }

    public int getIndiceDiaNuevoEnEdicion() {
        return indiceDiaNuevoEnEdicion;
    }

    public void setIndiceDiaNuevoEnEdicion(int indiceDiaNuevoEnEdicion) {
        this.indiceDiaNuevoEnEdicion = indiceDiaNuevoEnEdicion;
    }

    public List<DailyDia> getDiasModificar() {
        return diasModificar;
    }

    public void setDiasModificar(List<DailyDia> diasModificar) {
        this.diasModificar = diasModificar;
    }

    public List<DailyDia> getDiasEliminar() {
        return diasEliminar;
    }

    public void setDiasEliminar(List<DailyDia> diasEliminar) {
        this.diasEliminar = diasEliminar;
    }

    public String getTipoSeleccion() {
        return tipoSeleccion;
    }

    public void setTipoSeleccion(String tipoSeleccion) {
        this.tipoSeleccion = tipoSeleccion;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

}
