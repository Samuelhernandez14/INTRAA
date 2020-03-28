/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.solicitud.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsZona;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsZonaUsuario;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.solicitud.servicio.GsZonaServicioIface;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class GsZonaBean extends Url {

    private GsZonaServicioIface gsZonaServicio;
    private GsZona objeto;
    private List<GsZona> registros;
    private LazyDataModel<GsZona> lazyGsZona;
    private GsZonaUsuario zonaUsuario;

    private List<Ubicacion> ubicaciones;
    private HashMap<Integer, Ubicacion> ubicacionesRecursiva;

    private List<Usuario> usuarios;

    public GsZonaBean() {
        this.objeto = new GsZona();
        Modulo _mod = super.validarModulo(Modulo.ID_SOLICITUD_ZONAS);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(_mod);
            lazyGsZona = new LazyDataModel<GsZona>() {

                private List<GsZona> lista;

                @Override
                public List<GsZona> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    lista = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return lista;
                }

                @Override
                public Object getRowKey(GsZona objeto) {
                    return objeto.getId();
                }

                @Override
                public GsZona getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (GsZona objeto : lista) {
                        if (id.equals(objeto.getId())) {
                            return objeto;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getGsZonaServicio().cargaInicial(this);
        listar();
    }

    public GsZonaServicioIface getGsZonaServicio() {
        return gsZonaServicio;
    }

    public void setGsZonaServicio(GsZonaServicioIface gsZonaServicio) {
        this.gsZonaServicio = gsZonaServicio;
    }

    public GsZona getObjeto() {
        return objeto;
    }

    public void setObjeto(GsZona objeto) {
        this.objeto = objeto;
    }

    public List<GsZona> getRegistros() {
        return registros;
    }

    public void setRegistros(List<GsZona> registros) {
        this.registros = registros;
    }

    public LazyDataModel<GsZona> getLazyGsZona() {
        return lazyGsZona;
    }

    public void setLazyGsZona(LazyDataModel<GsZona> lazyGsZona) {
        this.lazyGsZona = lazyGsZona;
    }

    public GsZonaUsuario getZonaUsuario() {
        return zonaUsuario;
    }

    public void setZonaUsuario(GsZonaUsuario zonaUsuario) {
        this.zonaUsuario = zonaUsuario;
    }

    public List<Ubicacion> getUbicaciones() {
        return ubicaciones;
    }

    public void setUbicaciones(List<Ubicacion> ubicaciones) {
        this.ubicaciones = ubicaciones;
    }

    public HashMap<Integer, Ubicacion> getUbicacionesRecursiva() {
        return ubicacionesRecursiva;
    }

    public void setUbicacionesRecursiva(HashMap<Integer, Ubicacion> ubicacionesRecursiva) {
        this.ubicacionesRecursiva = ubicacionesRecursiva;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public void listar() {
        super.setAccion(ACCION_LISTAR);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getGsZonaServicio().Accion(this);
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getGsZonaServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getGsZonaServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getGsZonaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_EDITAR);
        getGsZonaServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getGsZonaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_BORRAR);
        getGsZonaServicio().Accion(this);
        procesoFinal();
    }

    public void listarUsuarios(int id) {
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_LISTAR);
        getObjeto().setId(id);
//        objeto = getGsZonaServicio().consultar(id);
        getGsZonaServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmZonaUsuarios");
        RequestContext.getCurrentInstance().update("frmZonaUsuarios");
        RequestContext.getCurrentInstance().execute("PF('dialogoZonaUsuarios').show()");
        //procesoFinal();
    }

    public void crearUsuario() {
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_CREAR);
        getGsZonaServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmZonaUsuarioCrear:panelZonaUsuarioCrear");
        RequestContext.getCurrentInstance().update("frmZonaUsuarioCrear:panelZonaUsuarioCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoZonaUsuarioCrear').show()");
        procesoFinal();
    }

    public void guardarUsuario() {
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_GUARDAR);
        getGsZonaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoZonaUsuarioCrear').hide();");
            RequestContext.getCurrentInstance().reset("frmZonaUsuarios");
            RequestContext.getCurrentInstance().update("frmZonaUsuarios");
        } else {
            procesoFinal();
        }
    }

    public void editarUsuario(int id) {
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_EDITAR);
        setZonaUsuario(new GsZonaUsuario(id));
        getGsZonaServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmZonaUsuarioEditar:panelZonaUsuarioEditar");
        RequestContext.getCurrentInstance().update("frmZonaUsuarioEditar:panelZonaUsuarioEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoZonaUsuarioEditar').show()");
        procesoFinal();
    }

    public void modificarUsuario() {
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_MODIFICAR);
        getGsZonaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoZonaUsuarioEditar').hide();");
            RequestContext.getCurrentInstance().reset("frmZonaUsuarios");
            RequestContext.getCurrentInstance().update("frmZonaUsuarios");
        } else {
            procesoFinal();
        }
    }

    public void borrarUsuario(int id) {
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_BORRAR);
        setZonaUsuario(new GsZonaUsuario(id));
        getGsZonaServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmZonaUsuarios");
        RequestContext.getCurrentInstance().update("frmZonaUsuarios");
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_VER:
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    crearLog(getObjeto().toString());
                    RequestContext.getCurrentInstance().update("frmZonas");
                    break;
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_ADICIONAL_1:
                    switch (getDoAccion()) {
                        case Url.ACCION_GUARDAR:
                        case Url.ACCION_MODIFICAR:
                        case Url.ACCION_CREAR:
                        case Url.ACCION_EDITAR:
                            RequestContext.getCurrentInstance().update("frmZonaUsuarios");
                            crearLog(getAccionStr(getDoAccion()) + " ZonaUsuario", getZonaUsuario().toString());
                            break;
                        case Url.ACCION_LISTAR:
                            crearLog(getAccionStr(getDoAccion()) + " ZonaUsuario", getZonaUsuario().toString());
                            break;
                        case Url.ACCION_BORRAR:
                            crearLog(getAccionStr(getDoAccion()) + " ZonaUsuario", getZonaUsuario().toString());
                            break;
                    }
                    break;
            }
        }
        generarMensajes();
    }

    public String getUbicacionRecursiva(int id) {
        String ubicacionStr = "";
        Ubicacion _municipio = ubicacionesRecursiva.get(id);
        if (_municipio != null && _municipio.getUbicacionPadre() != null) {
            Ubicacion _departamento = _municipio.getUbicacionPadre();
            if (_departamento.getUbicacionPadre() != null) {
                Ubicacion _pais = _departamento.getUbicacionPadre();
                ubicacionStr = _pais.getNombre();
            }
            ubicacionStr = _departamento.getNombre() + " - " + ubicacionStr;
            ubicacionStr = _municipio.getNombre() + " - " + ubicacionStr;
        }
        return ubicacionStr;
    }

    public List<Ubicacion> completarUbicacion(String query) {
        List<Ubicacion> ubicacionesFiltradas = new ArrayList<>();
        for (Ubicacion ubicacion : this.getUbicaciones()) {
            if (ubicacion.getNombre().toLowerCase().contains(query.toLowerCase())) {
                ubicacionesFiltradas.add(ubicacion);
            }
        }
        if (ubicacionesFiltradas.size() == 1) {
            getObjeto().setUbicacion(ubicacionesFiltradas.get(0));
        }
        return ubicacionesFiltradas;
    }

    public List<Usuario> completarUsuario(String query) {
        getGsZonaServicio().consultaUsuariosCarga(this, query);
        return getUsuarios();
    }

    public String fechaActual() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date date = new Date();
        return sdf.format(date);
    }
}
