package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.gestion.Tarea;
import com.saviasaludeps.intrasavia.dominio.gestion.Actividad;
import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.gestion.servicio.ActividadServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.primefaces.PrimeFaces;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class ActividadBean extends Url {

    private ActividadServicioIface vendedorServicio;
    private Actividad objeto;
    private List<Actividad> registros;
    private LazyDataModel<Actividad> lazyActividad;
    private List<Proyecto> listaProyectos;
    private List<Proyecto> listaProyectosFiltro;
    private List<Agrupador> listaAgrupadoresFiltro;
    private HashMap<Integer, Proyecto> hashProyectos;
    private List<Tarea> listaTareas;
    private List<Tarea> listaTareasFiltro;
    private List<Tarea> listaTareasCrear;
    private HashMap<Integer, Tarea> hashTareas;
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;
    private HashMap<Integer, Persona> hashPersonasUsuario;

    public ActividadBean() {
        this.objeto = new Actividad();
        Modulo mod = super.validarModulo(Modulo.ID_ACTIVIDADES);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            if (super.isAccionAdicional1()) {
                super.getParamConsulta().setUsuarioId(null);
            } else {
                super.getParamConsulta().setUsuarioId(super.getConexion().getUsuario().getId());
            }
            lazyActividad = new LazyDataModel<Actividad>() {

                private List<Actividad> actividades;
                
                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<Actividad> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    actividades = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return actividades;
                }

                @Override
                public String getRowKey(Actividad actividad) {
                    return actividad.getId().toString();
                }

                @Override
                public Actividad getRowData(String actividadId) {
                    Integer id = Integer.valueOf(actividadId);
                    for (Actividad actividad : actividades) {
                        if (id.equals(actividad.getId())) {
                            return actividad;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getActividadServicio().cargaInial(this);
        listar();
    }

    public Actividad getObjeto() {
        return objeto;
    }

    public void setObjeto(Actividad objeto) {
        this.objeto = objeto;
    }

    public List<Actividad> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Actividad> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Actividad> getLazyActividad() {
        return lazyActividad;
    }

    public void setLazyActividad(LazyDataModel<Actividad> lazyActividad) {
        this.lazyActividad = lazyActividad;
    }

    public ActividadServicioIface getVendedorServicio() {
        return vendedorServicio;
    }

    public void setVendedorServicio(ActividadServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public List<Proyecto> getListaProyectos() {
        return listaProyectos;
    }

    public void setListaProyectos(List<Proyecto> listaProyectos) {
        this.listaProyectos = listaProyectos;
    }

    public List<Proyecto> getListaProyectosFiltro() {
        return listaProyectosFiltro;
    }

    public void setListaProyectosFiltro(List<Proyecto> listaProyectosFiltro) {
        this.listaProyectosFiltro = listaProyectosFiltro;
    }

    public HashMap<Integer, Proyecto> getHashProyectos() {
        return hashProyectos;
    }

    public void setHashProyectos(HashMap<Integer, Proyecto> hashProyectos) {
        this.hashProyectos = hashProyectos;
    }

    public List<Tarea> getListaTareas() {
        return listaTareas;
    }

    public void setListaTareas(List<Tarea> listaTareas) {
        this.listaTareas = listaTareas;
    }

    public List<Tarea> getListaTareasFiltro() {
        return listaTareasFiltro;
    }

    public void setListaTareasFiltro(List<Tarea> listaTareasFiltro) {
        this.listaTareasFiltro = listaTareasFiltro;
    }

    public List<Tarea> getListaTareasCrear() {
        return listaTareasCrear;
    }

    public void setListaTareasCrear(List<Tarea> listaTareasCrear) {
        this.listaTareasCrear = listaTareasCrear;
    }

    public HashMap<Integer, Tarea> getHashTareas() {
        return hashTareas;
    }

    public void setHashTareas(HashMap<Integer, Tarea> hashTareas) {
        this.hashTareas = hashTareas;
    }

    public List<Persona> getListaPersonas() {
        return listaPersonas;
    }

    public void setListaPersonas(List<Persona> listaPersonas) {
        this.listaPersonas = listaPersonas;
    }

    public HashMap<Integer, Persona> getHashPersonasUsuario() {
        return hashPersonasUsuario;
    }

    public Persona getPersonaUsuario(Integer id) {
        try {
            return hashPersonasUsuario.get(id);
        } catch (Exception e) {
            return null;
        }
    }

    public void setHashPersonasUsuario(HashMap<Integer, Persona> hashPersonasUsuario) {
        this.hashPersonasUsuario = hashPersonasUsuario;
    }

    public HashMap<Integer, Persona> getHashPersonas() {
        return hashPersonas;
    }

    public void setHashPersonas(HashMap<Integer, Persona> hashPersonas) {
        this.hashPersonas = hashPersonas;
    }

    public ActividadServicioIface getActividadServicio() {
        return vendedorServicio;
    }

    public void setActividadServicio(ActividadServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getActividadServicio().Accion(this);
        procesoFinal();
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);        
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getActividadServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmVer:panelVer");
        PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getActividadServicio().Accion(this);
        String proyectoId = (String) getParamConsulta().getFiltros().get("proyecto.id");
        if (proyectoId != null) {
            getObjeto().setProyecto(getHashProyectos().get(Integer.parseInt(proyectoId)));
        }
        cargarTareas();
        String tareaId = (String) getParamConsulta().getFiltros().get("tarea.id");
        if (tareaId != null) {
            getObjeto().setTarea(getHashTareas().get(Integer.parseInt(tareaId)));
        }
        PrimeFaces.current().ajax().update("frmCrear:panelCrear");
        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getActividadServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getActividadServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmEditar");
        PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getActividadServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getActividadServicio().Accion(this);
        procesoFinal();
    }

    public void cargarTareas() {
        List<Tarea> lista = new ArrayList();
        if (getObjeto().getProyecto() != null) {
            for (Tarea tar : this.listaTareas) {
//                if (Objects.equals(tar.getProyecto().getId(), getObjeto().getProyecto().getId())
//                        && Objects.equals(tar.getPersona().getUsuario().getId(), getConexion().getUsuario().getId())) {
                if (Objects.equals(tar.getProyecto().getId(), getObjeto().getProyecto().getId())) {
                    lista.add(tar);
                }
            }
        }
        setListaTareasCrear(lista);
    }

    public void cargarTareasFiltro() {
        List<Tarea> lista = new ArrayList();
        String proyectoId = (String) getParamConsulta().getFiltros().get("proyecto.id");
        if (proyectoId != null) {
            for (Tarea tar : listaTareas) {
//                if (Objects.equals(tar.getProyecto().getId(), (Integer) Integer.parseInt(proyectoId))
//                        && (Objects.equals(tar.getPersona().getUsuario().getId(), getConexion().getUsuario().getId())
//                        || isAccionAdicional1())) {
                if (Objects.equals(tar.getProyecto().getId(), (Integer) Integer.parseInt(proyectoId))) {
                    lista.add(tar);
                }
            }
        }
        setListaTareasFiltro(lista);
    }

    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    break;
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmActividades");
                    break;
                case Url.ACCION_ADICIONAL_1:                    
                    break;
                case Url.ACCION_ADICIONAL_2:
                    crearLog("", getObjeto().toString());
                    break;
                case Url.ACCION_ADICIONAL_3:
                    crearLog("", getObjeto().toString());
                    break;
            }
        }
        generarMensajes();
    }

    public List<Tarea> autoCompletarTarea(String txtInput) {
        this.getParamConsulta().setParametroConsulta1(txtInput);
        getActividadServicio().consultarTodasPorNombre(this);
        generarMensajes();
        return this.listaTareas;
    }
    
    public void cargarAgrupacionesFiltro() {
        listaAgrupadoresFiltro = new ArrayList<>(); // Inicializa por defecto

        try {
            Object idObj = getParamConsulta().getFiltros().get("proyecto.id");

            if (idObj != null) {
                String idStr = idObj.toString().trim();

                if (!idStr.isEmpty()) {
                    Integer proyectoId = Integer.valueOf(idStr);
                    listaAgrupadoresFiltro = getActividadServicio().consultarAgrupadoresPorProyecto(proyectoId);
                }
            }
        } catch (NumberFormatException ex) {
            addError("Error cargando las carpetas: ID de proyecto inválido. " + ex.getMessage());
        } catch (Exception ex) {
            addError("Error inesperado al cargar las carpetas: " + ex.getMessage());
        }
    }

    public void postProcessXLS(Object document) {
        HSSFWorkbook wb = (HSSFWorkbook) document;
        HSSFSheet sheet = wb.getSheetAt(0);

        CellStyle style = wb.createCellStyle();
        style.setFillBackgroundColor(IndexedColors.AQUA.getIndex());
        /*
        String[] borrar = new String[this.registros.size()+1];
        int y = 0;
        
        for (Row row : sheet) {
            int x = -1;
            for (Cell cell : row) {
                ++x;
                if (x==1 && row.getRowNum()!=0){
                    String valor = cell.getStringCellValue();
                    if (!valor.equals("Tiempos")) {
                        borrar[y]=(Integer.toString(cell.getRowIndex()));
                    }
                }
                cell.setCellValue(cell.getStringCellValue().toUpperCase());
                cell.setCellStyle(style);
            }
            y++;
        }
        
        for (int x=0;x <= borrar.length-1;x++) {
            if (borrar[x]!=null)
                removeRow(sheet,x);
        }
         */
    }

    public static void removeRow(HSSFSheet sheet, int rowIndex) {
        int lastRowNum = sheet.getLastRowNum();
        if (rowIndex >= 0 && rowIndex < lastRowNum) {
            sheet.shiftRows(rowIndex + 1, lastRowNum, -1);
        }
        if (rowIndex == lastRowNum) {
            HSSFRow removingRow = sheet.getRow(rowIndex);
            if (removingRow != null) {
                sheet.removeRow(removingRow);
            }
        }
    }

    public List<Agrupador> getListaAgrupadoresFiltro() {
        return listaAgrupadoresFiltro;
    }

    public void setListaAgrupadoresFiltro(List<Agrupador> listaAgrupadoresFiltro) {
        this.listaAgrupadoresFiltro = listaAgrupadoresFiltro;
    }

}
