/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.conexion.bean;

import com.saviasaludeps.intrasavia.web.administracion.bean.EmpresaBean;
import com.saviasaludeps.intrasavia.dominio.administracion.GnEmpresa;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.ModuloManual;
import com.saviasaludeps.intrasavia.dominio.administracion.ModuloVersion;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.web.utilidades.Conexion;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyDailys;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyDia;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyDailyRemoto;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyDiaRemoto;
import com.saviasaludeps.intrasavia.negocio.dailys.DailyRegistroRemoto;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;
import com.saviasaludeps.intrasavia.web.administracion.servicio.ConexionServicioIface;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Objects;
import javax.annotation.PostConstruct;
import javax.faces.bean.ViewScoped;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;
import javax.faces.event.AjaxBehaviorEvent;
import org.primefaces.PrimeFaces;

/**
 *
 * @author raul-palacios
 */
@ManagedBean
@ViewScoped
public class HomeBean extends Url implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private Usuario usuario = new Usuario();
    private GnEmpresa empresa = new GnEmpresa();
    private ModuloVersion moduloVersion;
    private GregorianCalendar fechaHoraConexion = null;
    private List<EmpresaBean> empresas = new ArrayList();
    private List<GnEmpresa> empresasConFiltro;
    private int moduloAbierto;

    private String textoModulo;
    private transient java.util.Map<String, Modulo> moduloPorTexto = new java.util.HashMap<>();
    private List<String> listaModulosDisponibles = new ArrayList<>();
    private int mostro;

    private List<String> dailysPendientesRegistro;

    @PostConstruct
    public void init() {
        try {
            Map<String, Object> sessionMap = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();
            moduloVersion = (ModuloVersion) sessionMap.get("version");
            cargarModulosDisponibles();
            Boolean yaMostrado = (Boolean) sessionMap.get("dailyDialogMostrado");

            if ((yaMostrado == null || !yaMostrado) && isTieneDailyPendiente()) {

                sessionMap.put("dailyDialogMostrado", true);

                PrimeFaces.current().executeScript("PF('dlgMensaje').show()");
            }
        } catch (Exception e) {
            moduloVersion = null;
        }
    }

    private void cargarModulosDisponibles() {
        moduloPorTexto.clear();
        listaModulosDisponibles.clear();

        List<Modulo> raiz = getConexion() != null ? getConexion().getModulos() : null;
        if (raiz == null) {
            return;
        }

        for (Modulo padre : raiz) {
            if (padre == null) {
                continue;
            }

            Modulo nav = primerNavegable(padre);
            if (nav != null && padre.getNombre() != null && padre.isActivo()) {
                String label = padre.getNombre();
                if (!moduloPorTexto.containsKey(label)) {
                    moduloPorTexto.put(label, nav);
                    listaModulosDisponibles.add(label);
                }
            }

            if (padre.getModulosHijos() != null) {
                for (Modulo hijo : padre.getModulosHijos()) {
                    if (hijo == null || hijo.getNombre() == null || !hijo.isActivo()) {
                        continue;
                    }

                    String label = (padre.getNombre() != null) ? (padre.getNombre() + " > " + hijo.getNombre()) : hijo.getNombre();
                    Modulo navHijo = primerNavegable(hijo);
                    if (navHijo != null && !moduloPorTexto.containsKey(label)) {
                        moduloPorTexto.put(label, navHijo);
                        listaModulosDisponibles.add(label);
                    }
                }
            }
        }
    }

    public void onSelectModulo() {
        if (textoModulo == null || textoModulo.trim().isEmpty()) {
            return;
        }

        Modulo nav = moduloPorTexto.get(textoModulo);

        if (nav == null || nav.getUrl() == null || nav.getUrl().trim().isEmpty()) {
            addError("No se encontró la URL del módulo seleccionado.");
            generarMensajes();
            return;
        }

        FacesContext fc = FacesContext.getCurrentInstance();
        ExternalContext ec = fc.getExternalContext();

        try {
            ec.getSessionMap().put("Modulo", nav.getId());
            ec.redirect(ec.getRequestContextPath() + nav.getUrl());
            fc.responseComplete();
        } catch (IOException e) {
            addError("Error al abrir el módulo.");
            generarMensajes();
        }
    }

    public void onSelectModuloAjax(AjaxBehaviorEvent event) {
        onSelectModulo();
    }

    private Modulo primerNavegable(Modulo m) {
        if (m == null) {
            return null;
        }

        if (m.getUrl() != null && !m.getUrl().trim().isEmpty()) {
            return m;
        }

        if (m.getModulosHijos() != null) {
            for (Modulo h : m.getModulosHijos()) {
                if (h == null) {
                    continue;
                }

                if (h.getUrl() != null && !h.getUrl().trim().isEmpty()) {
                    return h;
                }

                if (h.getModulosHijos() != null) {
                    for (Modulo n : h.getModulosHijos()) {
                        if (n != null && n.getUrl() != null && !n.getUrl().trim().isEmpty()) {
                            return n;
                        }
                    }
                }
            }
        }

        return null;
    }

    private ConexionServicioIface conexionServicio;

    public ConexionServicioIface getConexionServicio() {
        return conexionServicio;
    }

    public void setConexionServicio(ConexionServicioIface conexionServicio) {
        this.conexionServicio = conexionServicio;
    }

    public Usuario getUsuario() {
        if (usuario == null) {
            usuario = new Usuario();
        }
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public GnEmpresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(GnEmpresa empresa) {
        this.empresa = empresa;
    }

    public GregorianCalendar getFechaHoraConexion() {
        return fechaHoraConexion;
    }

    public void setFechaHoraConexion(GregorianCalendar fechaHoraConexion) {
        this.fechaHoraConexion = fechaHoraConexion;
    }

    public ModuloVersion getModuloVersion() {
        return moduloVersion;
    }

    public void setModuloVersion(ModuloVersion moduloVersion) {
        this.moduloVersion = moduloVersion;
    }

    public List<GnEmpresa> getEmpresasActivas() {
        List<GnEmpresa> list = new ArrayList();
        try {
            list = getConexionServicio().consultarEmpresasActivas();
        } catch (Exception ex) {
            addError("No fue posible cargar la lista de lista de Empresdas (" + ex.getMessage() + ")");
        }
        generarMensajes();
        return list;
    }

    public List<EmpresaBean> getEmpresas() {
        return empresas;
    }

    public void setEmpresas(List<EmpresaBean> empresas) {
        this.empresas = empresas;
    }

    public int getModuloAbierto() {
        return moduloAbierto;
    }

    public void setModuloAbierto(int moduloAbierto) {
        this.moduloAbierto = moduloAbierto;
    }

    public List<GnEmpresa> getEmpresasConFiltro() {
        empresasConFiltro = new ArrayList();
        FacesContext context = javax.faces.context.FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(false);
        Conexion conexion = (Conexion) session.getAttribute("conexion");
        for (GnEmpresa emp : conexion.getEmpresas()) {
            if (!Objects.equals(conexion.getEmpresa().getId(), emp.getId())) {
                empresasConFiltro.add(emp);
            }
        }
        return empresasConFiltro;
    }

    public String aperturaOpcion(String _url) {
        return _url;
    }

    public String aperturaOpcion(int _id) {
        FacesContext context = javax.faces.context.FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(false);
        Conexion conexion = (Conexion) session.getAttribute("conexion");

        for (Modulo _mod : conexion.getModulos()) {
            if (_mod.getId() == _id) {
                return _mod.getUrl() + "?faces-redirect=true";
            }
        }
        return "/home?faces-redirect=true";
    }

    public void construccion() {
        addMessage("En Construcción", "Opción en construcción");
        generarMensajes();
    }

    public String refrescar() {
        FacesContext context = javax.faces.context.FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(false);
        Conexion conexion = (Conexion) session.getAttribute("conexion");
        setEmpresa(conexion.getEmpresa());
        return "/home?faces-redirect=true";
    }

    public void cambioEmpresa() {
        FacesContext context = javax.faces.context.FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(false);
        Conexion conexion = (Conexion) session.getAttribute("conexion");
        for (GnEmpresa _empresa : getConexion().getEmpresas()) {
            if (Objects.equals(_empresa.getId(), getEmpresa().getId())) {
                setEmpresa(_empresa);
                conexion.setEmpresa(_empresa);
                break;
            }
        }
//        conexion.setEmpresa(getEmpresa());
        ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
        Map<String, Object> sessionMap = externalContext.getSessionMap();
        sessionMap.put("conexion", conexion);
        try {
            externalContext.redirect("/intrasavia/home.faces");
        } catch (IOException ex) {
        }
    }

    public String cambiarContrasena() {
        return "/contrasena?faces-redirect=true";
    }

    public String salir() {
        FacesContext context = javax.faces.context.FacesContext.getCurrentInstance();
        HttpSession session = (HttpSession) context.getExternalContext().getSession(false);
        session.removeAttribute("conexion");
        session.invalidate();
        return "/login?faces-redirect=true";
    }

    public void addMessage(String summary, String detail) {
        FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, summary, detail);
        FacesContext.getCurrentInstance().addMessage(null, message);
    }

    public StreamedContent generarManual() {
        StreamedContent streamedContent = null;
        try {
            //Validar si es Usuario Interno o Externo
            ModuloManual moduloManual = null;
            if (super.getConexion().getEmpresa().getId() == 1) {
                moduloManual = getConexionServicio().consultarManual(moduloAbierto == 0 ? 1 : moduloAbierto, ModuloManual.TIPO_MANUAL_INTERNO);
            } else {
                moduloManual = getConexionServicio().consultarManual(moduloAbierto == 0 ? 1 : moduloAbierto, ModuloManual.TIPO_MANUAL_EXTERNO);
            }
            if (moduloManual.getArchivo() != null) {
                File manual = new File(moduloManual.getRuta().concat(moduloManual.getArchivo()));
                InputStream stream = new FileInputStream(manual);
                stream.mark(0); //remember to this position!
                streamedContent = DefaultStreamedContent.builder().stream(() -> stream).contentType("application/pdf").name(moduloManual.getArchivo()).build();
            } else {
                this.addError("No se encontró manual interno para descargar en esta opción");
                generarMensajes();
                return null;
            }
        } catch (Exception ex) {
            streamedContent = null;
            this.addError("Error al descargar el manual: " + ex.toString() + ex.getMessage());
            generarMensajes();
        }
        return streamedContent;
    }

    public String actionDone() {
        return "done?faces-redirect=true";
    }

    //bean
    public String navigate(String url) {
        return url + ".xhtml?faces-redirect=true";
    }

    public String getTextoModulo() {
        return textoModulo;
    }

    public void setTextoModulo(String textoModulo) {
        this.textoModulo = textoModulo;
    }

    public Map<String, Modulo> getModuloPorTexto() {
        return moduloPorTexto;
    }

    public void setModuloPorTexto(Map<String, Modulo> moduloPorTexto) {
        this.moduloPorTexto = moduloPorTexto;
    }

    public List<String> getListaModulosDisponibles() {
        if (listaModulosDisponibles == null || listaModulosDisponibles.isEmpty()) {
            cargarModulosDisponibles();
        }
        return listaModulosDisponibles;
    }

    public void setListaModulosDisponibles(List<String> listaModulosDisponibles) {
        this.listaModulosDisponibles = listaModulosDisponibles;
    }

    private boolean tienePermisoRegistros() {
        if (getConexion() == null || getConexion().getModulos() == null) {
            return false;
        }

        Usuario usu = getConexion().getUsuario();
        if (usu == null || usu.getPersona() == null || !usu.getPersona().isModProyectos()) {
            return false;
        }

        for (Modulo mod : getConexion().getModulos()) {
            if (mod != null && mod.getId() != null && mod.getId() == Modulo.ID_DAILY_REGISTROS) {

                if (mod.isListarPermiso()
                        || mod.isVerPermiso()
                        || mod.isCrearPermiso()
                        || mod.isEditarPermiso()
                        || mod.isBorrarPermiso()) {
                    return true;
                }

                return false;
            }
        }

        return false;
    }

    public List<String> getDailysPendientesRegistro() {
        if (!tienePermisoRegistros()) {
            dailysPendientesRegistro = new ArrayList<>();
            return dailysPendientesRegistro;
        }

        if (dailysPendientesRegistro != null) {
            return dailysPendientesRegistro;
        }

        dailysPendientesRegistro = new ArrayList<>();
        try {

            Usuario usu = getConexion() != null ? getConexion().getUsuario() : null;
            if (usu == null || usu.getPersona() == null || usu.getPersona().getArea() == null || usu.getId() == null) {
                return dailysPendientesRegistro;
            }
            int areaId = usu.getPersona().getArea().getId();
            int usuarioId = usu.getId();
            Date hoy = truncarFecha(new Date());

            DailyDailyRemoto dailyDailyRemoto = (DailyDailyRemoto) RemotoEJB.getEJBRemoto("DailyDailyServicio", DailyDailyRemoto.class.getName());
            DailyDiaRemoto dailyDiaRemoto = (DailyDiaRemoto) RemotoEJB.getEJBRemoto("DailyDiaServicio", DailyDiaRemoto.class.getName());
            DailyRegistroRemoto dailyRegistroRemoto = (DailyRegistroRemoto) RemotoEJB.getEJBRemoto("DailyRegistroServicio", DailyRegistroRemoto.class.getName());

            ParamConsulta pcDaily = new ParamConsulta();
            pcDaily.setFiltros(new HashMap<>());
            pcDaily.getFiltros().put("area.id", String.valueOf(areaId));
            pcDaily.getFiltros().put("aplicaMensajeInicio", 1);
            
            pcDaily.setRegistrosPagina(500);
            pcDaily.setPrimerRegistro(0);

            List<DailyDailys> dailys = dailyDailyRemoto.consultarLista(pcDaily);
            if (dailys == null) {
                return dailysPendientesRegistro;
            }

            for (DailyDailys daily : dailys) {
                List<DailyDia> dias = dailyDiaRemoto.consultarListaPorDaily(daily.getId());
                if (dias == null) {
                    continue;
                }
                for (DailyDia dia : dias) {
                    if (!mismaFecha(dia.getFecha(), hoy)) {
                        continue;
                    }
                    ParamConsulta pcReg = new ParamConsulta();
                    pcReg.setFiltros(new HashMap<>());
                    pcReg.getFiltros().put("dailyDiasId", String.valueOf(dia.getId()));
                    pcReg.getFiltros().put("gnUsuariosId", String.valueOf(usuarioId));
                    int cant = dailyRegistroRemoto.consultarCantidadLista(pcReg);
                    if (cant == 0) {
                        String nombre = daily.getNombre() != null ? daily.getNombre() : "Daily";
                        if (!dailysPendientesRegistro.contains(nombre)) {
                            dailysPendientesRegistro.add(nombre);
                        }
                        break;
                    }
                }
            }
        } catch (Exception e) {
            dailysPendientesRegistro = new ArrayList<>();
        }
        return dailysPendientesRegistro;
    }

    public void setDailysPendientesRegistro(List<String> dailysPendientesRegistro) {
        this.dailysPendientesRegistro = dailysPendientesRegistro;
    }

    public boolean isTieneDailyPendiente() {
        if (!tienePermisoRegistros()) {
            return false;
        }

        List<String> pendientes = getDailysPendientesRegistro();
        return pendientes != null && !pendientes.isEmpty();
    }

    private static Date truncarFecha(Date fecha) {
        if (fecha == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    private static boolean mismaFecha(Date a, Date b) {
        if (a == null || b == null) {
            return false;
        }
        return truncarFecha(a).equals(truncarFecha(b));
    }

    public int getMostro() {
        return mostro;
    }

    public void setMostro(int mostro) {
        this.mostro = mostro;
    }

}
