/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.solicitud.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsAdjunto;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsGestion;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsMensaje;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsSolicitud;
import com.saviasaludeps.intrasavia.dominio.solicitud.GsZona;
import com.saviasaludeps.intrasavia.web.solicitud.servicio.GsSolicitudServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public final class GsSolicitudBean extends Url {

    private GsSolicitudServicioIface gsSolicitudServicio;
    private GsSolicitud objeto;
    private List<GsSolicitud> registros;
    private LazyDataModel<GsSolicitud> lazyRegistro;

    private GsGestion gsGestion;
    private GsMensaje gsMensaje;

    private HashMap<Integer, Ubicacion> ubicacionesRecursiva;

    private List<GsZona> listaZonas;

    private boolean refrescarGestion = false;

    public GsSolicitudBean() {
        this.objeto = new GsSolicitud();
        gsGestion = new GsGestion();
        Modulo mod = super.validarModulo(Modulo.ID_SOLICITUD_SOLICITUDES);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            lazyRegistro = new LazyDataModel<GsSolicitud>() {

                private List<GsSolicitud> lista;

                @Override
                public List<GsSolicitud> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(GsSolicitud caso) {
                    return caso.getId();
                }

                @Override
                public GsSolicitud getRowData(String personaId) {
                    Integer id = Integer.valueOf(personaId);
                    for (GsSolicitud gsSolicitud : lista) {
                        if (id.equals(gsSolicitud.getId())) {
                            return gsSolicitud;
                        }
                    }
                    return null;
                }
            };
        }
    }

    @PostConstruct
    public void postConstruct() {
//        new Thread(new SMS("3008332118", "Prueba")).start();
        getGsSolicitudServicio().cargaInial(this);
        listar();
    }

    public GsSolicitudServicioIface getGsSolicitudServicio() {
        return gsSolicitudServicio;
    }

    public void setGsSolicitudServicio(GsSolicitudServicioIface gsSolicitudServicio) {
        this.gsSolicitudServicio = gsSolicitudServicio;
    }

    public GsSolicitud getObjeto() {
        return objeto;
    }

    public void setObjeto(GsSolicitud objeto) {
        this.objeto = objeto;
    }

    public LazyDataModel<GsSolicitud> getLazyRegistro() {
        return lazyRegistro;
    }

    public void setLazyRegistro(LazyDataModel<GsSolicitud> lazyRegistro) {
        this.lazyRegistro = lazyRegistro;
    }

    public List<GsSolicitud> getRegistros() {
        return registros;
    }

    public void setRegistros(List<GsSolicitud> registros) {
        this.registros = registros;
    }

    public GsGestion getGsGestion() {
        return gsGestion;
    }

    public void setGsGestion(GsGestion gsGestion) {
        this.gsGestion = gsGestion;
    }

    public GsMensaje getGsMensaje() {
        return gsMensaje;
    }

    public void setGsMensaje(GsMensaje gsMensaje) {
        this.gsMensaje = gsMensaje;
    }

    public HashMap<Integer, Ubicacion> getUbicacionesRecursiva() {
        return ubicacionesRecursiva;
    }

    public void setUbicacionesRecursiva(HashMap<Integer, Ubicacion> ubicacionesRecursiva) {
        this.ubicacionesRecursiva = ubicacionesRecursiva;
    }

    public List<GsZona> getListaZonas() {
        return listaZonas;
    }

    public void setListaZonas(List<GsZona> listaZonas) {
        this.listaZonas = listaZonas;
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getGsSolicitudServicio().Accion(this);
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getGsSolicitudServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getGsSolicitudServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear");
        RequestContext.getCurrentInstance().update("frmCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getGsSolicitudServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
    }

    public void editar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_EDITAR);
        getGsSolicitudServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getGsSolicitudServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_BORRAR);
        getGsSolicitudServicio().Accion(this);
        procesoFinal();
    }

    public void gestionar(int id) {
        refrescarGestion = false;
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_LISTAR);
        getObjeto().setId(id);
        getGsSolicitudServicio().Accion(this);
        refrescarGestion = getObjeto().isCambioEstado();
        getObjeto().setCambioEstado(false);
        RequestContext.getCurrentInstance().reset("frmGestionar");
        RequestContext.getCurrentInstance().update("frmGestionar");
        RequestContext.getCurrentInstance().execute("PF('dialogoGestionar').show()");
        procesoFinal();
    }

    public void crearGestion() {
//        int activarGestion = 0;
//        if (objeto.getListaGsGestiones() != null) {
//            for (GsGestion gs : objeto.getListaGsGestiones()) {
//                if (gs.getEstado() == GsGestion.ESTADO_RESUELTO
//                        || gs.getEstado() == GsGestion.ESTADO_NO_TRAMITADO) {
//                    activarGestion = 1;
//                }
//            }
//        }
//        if (activarGestion != 0) {
//            this.addError("La solicitud ya finalizo su gestión");
//        } else {
        gsGestion = new GsGestion();
        listaMensajes = new ArrayList();
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_CREAR);
        getGsSolicitudServicio().Accion(this);
        if (!isError()) {            
            RequestContext.getCurrentInstance().reset("frmCrearGestion");
            RequestContext.getCurrentInstance().update("frmCrearGestion");
            RequestContext.getCurrentInstance().execute("PF('dialogoCrearGestion').show()");
        }
        procesoFinal();
    }

    public void guardarGestion() {
        refrescarGestion = false;
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_GUARDAR);
        getGsSolicitudServicio().Accion(this);
        if (!super.isError()) {
            refrescarGestion = getObjeto().isCambioEstado();
            getObjeto().setCambioEstado(false);
            RequestContext.getCurrentInstance().execute("PF('dialogoCrearGestion').hide();");
            RequestContext.getCurrentInstance().reset("frmGestionar");
            RequestContext.getCurrentInstance().update("frmGestionar");
        }
        procesoFinal();
    }

    public void crearReasignacion(int id) {
        setObjeto(getGsSolicitudServicio().consultarSolicitud(id));
        switch (getObjeto().getEstado()) {
            case GsSolicitud.ESTADO_RESUELTO:
                addError("Esta solicitud esta en RESUELTO, por lo cual no se puede reasignar");
                break;
            case GsSolicitud.ESTADO_NO_TRAMITADO:
                addError("Esta solicitud esta NO TRAMITADO, por lo cual no se puede reasignar");
                break;
            default:
                super.setAccion(ACCION_ADICIONAL_3);
                super.setDoAccion(ACCION_CREAR);
                getGsSolicitudServicio().Accion(this);
                RequestContext.getCurrentInstance().reset("frmReasignar");
                RequestContext.getCurrentInstance().update("frmReasignar");
                RequestContext.getCurrentInstance().execute("PF('dialogoReasignar').show()");
                break;
        }
        procesoFinal();
    }

    public void guardarReasignacion() {
        GsZona zona = getObjeto().getGsZona();
        setObjeto(getGsSolicitudServicio().consultarSolicitud(getObjeto().getId()));
        switch (getObjeto().getEstado()) {
            case GsSolicitud.ESTADO_RESUELTO:
                addError("Esta solicitud esta en RESUELTO, por lo cual no se puede reasignar");
                break;
            case GsSolicitud.ESTADO_NO_TRAMITADO:
                addError("Esta solicitud esta en NO TRAMITADO, por lo cual no se puede reasignar");
                break;
            default:
                super.setAccion(ACCION_ADICIONAL_3);
                super.setDoAccion(ACCION_GUARDAR);
                getObjeto().setGsZona(new GsZona(zona.getId()));
                getGsSolicitudServicio().Accion(this);
                if (!super.isError()) {
                    RequestContext.getCurrentInstance().execute("PF('dialogoReasignar').hide();");
                }
                procesoFinal();
                break;
        }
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
                    RequestContext.getCurrentInstance().update("frmSolicitudes");
                    break;
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    break;
                case Url.ACCION_ADICIONAL_2:
                    switch (getDoAccion()) {
                        case Url.ACCION_LISTAR:
                            crearLog("Gestionar", "Lista de Registro");
                            if (refrescarGestion) {
                                RequestContext.getCurrentInstance().update("frmSolicitudes");
                            }
                            break;
                        case Url.ACCION_CREAR:
                            crearLog("Crear Gestión", "Creación de Registro");
                            break;
                        case Url.ACCION_GUARDAR:
                            crearLog("Guardar Gestión", getGsGestion().toString());
                            if (refrescarGestion) {
                                RequestContext.getCurrentInstance().update("frmSolicitudes");
                            }
                            break;
                    }
//                    RequestContext.getCurrentInstance().update("frmSolicitudes");
                    break;
                case Url.ACCION_ADICIONAL_3:
                    switch (getDoAccion()) {
                        case Url.ACCION_GUARDAR:
                            crearLog("Reasignación", getObjeto().toString());
                            break;
                    }
                    RequestContext.getCurrentInstance().update("frmSolicitudes");
                    break;
            }
        }
        generarMensajes();
    }

    public void descargarAdjunto(GsAdjunto adjunto) {
        String rutaCompleta = adjunto.getRuta() + adjunto.getArchivo();
        try {
            File file = new File(rutaCompleta);
            byte[] exportContent = new byte[(int) file.length()];
            FileInputStream fis = new FileInputStream(file);
            fis.read(exportContent);
            int i = rutaCompleta.lastIndexOf(".");
            String ext = rutaCompleta.substring(i, rutaCompleta.length());
            FacesContext fc = FacesContext.getCurrentInstance();
            ExternalContext ec = fc.getExternalContext();
            ec.responseReset();
            ec.setResponseContentLength(exportContent.length);
            String attachmentName = "attachment; filename=\"" + adjunto.getNombre() + "\"";
            ec.setResponseHeader("Content-Disposition", attachmentName);
            if (ext.equalsIgnoreCase(".pdf")) {
                ec.setResponseContentType("application/pdf");
            } else if (ext.equalsIgnoreCase(".jpg")) {
                ec.setResponseContentType("image/jpg");
            } else if (ext.equalsIgnoreCase(".jpeg")) {
                ec.setResponseContentType("image/jpeg");
            } else if (ext.equalsIgnoreCase(".png")) {
                ec.setResponseContentType("image/png");
            } else {
                throw new Exception();
            }
            OutputStream output = ec.getResponseOutputStream();
            output.write(exportContent);
            output.close();
            fc.responseComplete();
        } catch (Exception e) {
            this.addError("Ocurrio un error al intentar descargar el archivo");
            gestionar(objeto.getId());
        }
        procesoFinal();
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

    private List<GsMensaje> listaMensajes;

    public List<GsMensaje> getListaMensajes() {
        return listaMensajes;
    }

    public void setListaMensajes(List<GsMensaje> listaMensajes) {
        this.listaMensajes = listaMensajes;
    }

    public void cargarMensajes() {
        listaMensajes = new ArrayList();
        if (getGsGestion().getEstado() == GsGestion.ESTADO_RESUELTO
                || getGsGestion().getEstado() == GsGestion.ESTADO_NO_TRAMITADO) {
            listaMensajes = getGsSolicitudServicio().consultarMenajesPorTipoEstado(getObjeto().getTipo(), getGsGestion().getEstado());
        }
    }

    public boolean isObligatorioPorCierre() {
        return getGsGestion().getEstado() == GsGestion.ESTADO_RESUELTO
                || getGsGestion().getEstado() == GsGestion.ESTADO_NO_TRAMITADO;
    }

}
