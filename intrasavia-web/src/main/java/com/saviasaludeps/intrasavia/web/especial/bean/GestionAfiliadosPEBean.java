/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.especial.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.especial.PeAdjunto;
import com.saviasaludeps.intrasavia.dominio.especial.PeAfiliadosPrograma;
import com.saviasaludeps.intrasavia.dominio.especial.PeGestion;
import com.saviasaludeps.intrasavia.dominio.especial.PeIpsPrograma;
import com.saviasaludeps.intrasavia.dominio.especial.PePrograma;
import com.saviasaludeps.intrasavia.dominio.especial.PeUsuariosPrograma;
import com.saviasaludeps.intrasavia.web.especial.servicio.GestionAfiliadosPEServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import org.apache.commons.io.FilenameUtils;
import org.primefaces.context.RequestContext;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.UploadedFile;

/**
 *
 * @author Jaime Andres Olarte
 */
@ManagedBean
@ViewScoped
public class GestionAfiliadosPEBean extends Url {

    private GestionAfiliadosPEServicioIface afiliadosPEServicio;
    private PeAfiliadosPrograma objeto;
    private PeAdjunto objectoAdjunto;
    private List<PeAfiliadosPrograma> registros;
    private LazyDataModel<PeAfiliadosPrograma> lazyAfiliadosPE;
    private PeGestion objetoGestion;

    private UploadedFile archivoAdjunto;

    private HashMap<Integer, Maestro> hashTiposDocumento;
    private List<Maestro> listaTiposDocumento;
    private List<Maestro> listaTiposGenero;
    private HashMap<Integer, Maestro> hashTiposGenero;
    private List<Maestro> listaEstadosAfiliacion;
    private HashMap<Integer, Maestro> hashEstadosAfiliacion;
    private List<Maestro> listaEstadosAfiliadoPrograma;
    private HashMap<Integer, Maestro> hashEstadosAfiliadoPrograma;
    private List<Maestro> listaDiagnostico;
    private HashMap<Integer, Maestro> hashDiagnostico;
    private List<Maestro> listaRegionCorporal;
    private HashMap<Integer, Maestro> hashRegionCorporal;
    private List<Maestro> listaMedioDiagnostico;
    private HashMap<Integer, Maestro> hashMedioDiagnostico;
    private List<PePrograma> listaPePrograma;
    private HashMap<Integer, PePrograma> hashPePrograma;
    private List<Ubicacion> listaUbicacion;
    private HashMap<Integer, Ubicacion> hashUbicacion;
    private List<PeAdjunto> peAdjuntos;
    private List<PeUsuariosPrograma> listResponsablesProg;
    private List<PeAfiliadosPrograma> listAfiliadoProgramas;
    private List<PeIpsPrograma> listPrestadorSede;
    private List<Maestro> listCausasActivo;
    private HashMap<Integer, Maestro> hashCausasActivo;
    private List<Maestro> listCausasInactivo;
    private HashMap<Integer, Maestro> hashCausasInActivo;
    private List<PeUsuariosPrograma> listPrograma;

    private String estadoAfiliado;
    private String mensajeConfirma;
    private Date fechaHoy;
    private String causaActivo="";
    private String causaInActivo="";

    public final static int IDENTIFICADOR_ESTADO_ACTIVO_AFILIACION = 134;

    public GestionAfiliadosPEBean() {
        fechaHoy = new Date();
        this.objeto = new PeAfiliadosPrograma();
        this.objeto.setAsegAfiliado(new AsegAfiliado());
        this.objeto.setCntPrestadorSede(new CntPrestadorSede());
        this.objeto.setUsuario(new Usuario());
        this.objectoAdjunto = new PeAdjunto();
        this.objetoGestion = new PeGestion();
        peAdjuntos = new ArrayList<>();
        Modulo mod = super.validarModulo(Modulo.ID_GESTION_AFILIADOS_PROGRAMAS_ESPECIALES);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyAfiliadosPE = new LazyDataModel<PeAfiliadosPrograma>() {
                private List<PeAfiliadosPrograma> listAfiliadosProgramas;

                @Override
                public List<PeAfiliadosPrograma> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    listAfiliadosProgramas = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return listAfiliadosProgramas;
                }

                @Override
                public Object getRowKey(PeAfiliadosPrograma afiliadosPrograma) {
                    return afiliadosPrograma.getId();
                }

                @Override
                public PeAfiliadosPrograma getRowData(String programaId) {
                    Integer id = Integer.valueOf(programaId);
                    for (PeAfiliadosPrograma programa : listAfiliadosProgramas) {
                        if (id.equals(programa.getId())) {
                            return programa;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void cargaInicial() {
        getAfiliadosPEServicio().cargaInicial(this);
    }

    public PeAfiliadosPrograma getObjeto() {
        return objeto;
    }

    public void setObjeto(PeAfiliadosPrograma objeto) {
        this.objeto = objeto;
    }

    public List<PeAfiliadosPrograma> getRegistros() {
        return registros;
    }

    public void setRegistros(List<PeAfiliadosPrograma> registros) {
        this.registros = registros;
    }

    public LazyDataModel<PeAfiliadosPrograma> getLazyAfiliadosPE() {
        return lazyAfiliadosPE;
    }

    public void setLazyAfiliadosPE(LazyDataModel<PeAfiliadosPrograma> lazyAfiliadosPE) {
        this.lazyAfiliadosPE = lazyAfiliadosPE;
    }

    public GestionAfiliadosPEServicioIface getAfiliadosPEServicio() {
        return afiliadosPEServicio;
    }

    public void setAfiliadosPEServicio(GestionAfiliadosPEServicioIface afiliadosPEServicio) {
        this.afiliadosPEServicio = afiliadosPEServicio;
    }

    public HashMap<Integer, Maestro> getHashTiposDocumento() {
        return hashTiposDocumento;
    }

    public void setHashTiposDocumento(HashMap<Integer, Maestro> hashTiposDocumento) {
        this.hashTiposDocumento = hashTiposDocumento;
    }

    public List<Maestro> getListaTiposDocumento() {
        return listaTiposDocumento;
    }

    public void setListaTiposDocumento(List<Maestro> listaTiposDocumento) {
        this.listaTiposDocumento = listaTiposDocumento;
    }

    public List<Maestro> getListaTiposGenero() {
        return listaTiposGenero;
    }

    public void setListaTiposGenero(List<Maestro> listaTiposGenero) {
        this.listaTiposGenero = listaTiposGenero;
    }

    public HashMap<Integer, Maestro> getHashTiposGenero() {
        return hashTiposGenero;
    }

    public void setHashTiposGenero(HashMap<Integer, Maestro> hashTiposGenero) {
        this.hashTiposGenero = hashTiposGenero;
    }

    public List<Maestro> getListaEstadosAfiliacion() {
        return listaEstadosAfiliacion;
    }

    public void setListaEstadosAfiliacion(List<Maestro> listaEstadosAfiliacion) {
        this.listaEstadosAfiliacion = listaEstadosAfiliacion;
    }

    public HashMap<Integer, Maestro> getHashEstadosAfiliacion() {
        return hashEstadosAfiliacion;
    }

    public void setHashEstadosAfiliacion(HashMap<Integer, Maestro> hashEstadosAfiliacion) {
        this.hashEstadosAfiliacion = hashEstadosAfiliacion;
    }

    public List<Maestro> getListaEstadosAfiliadoPrograma() {
        return listaEstadosAfiliadoPrograma;
    }

    public void setListaEstadosAfiliadoPrograma(List<Maestro> listaEstadosAfiliadoPrograma) {
        this.listaEstadosAfiliadoPrograma = listaEstadosAfiliadoPrograma;
    }

    public HashMap<Integer, Maestro> getHashEstadosAfiliadoPrograma() {
        return hashEstadosAfiliadoPrograma;
    }

    public void setHashEstadosAfiliadoPrograma(HashMap<Integer, Maestro> hashEstadosAfiliadoPrograma) {
        this.hashEstadosAfiliadoPrograma = hashEstadosAfiliadoPrograma;
    }

    public List<Maestro> getListaDiagnostico() {
        return listaDiagnostico;
    }

    public void setListaDiagnostico(List<Maestro> listaDiagnostico) {
        this.listaDiagnostico = listaDiagnostico;
    }

    public HashMap<Integer, Maestro> getHashDiagnostico() {
        return hashDiagnostico;
    }

    public void setHashDiagnostico(HashMap<Integer, Maestro> hashDiagnostico) {
        this.hashDiagnostico = hashDiagnostico;
    }

    public List<Maestro> getListaRegionCorporal() {
        return listaRegionCorporal;
    }

    public void setListaRegionCorporal(List<Maestro> listaRegionCorporal) {
        this.listaRegionCorporal = listaRegionCorporal;
    }

    public HashMap<Integer, Maestro> getHashRegionCorporal() {
        return hashRegionCorporal;
    }

    public void setHashRegionCorporal(HashMap<Integer, Maestro> hashRegionCorporal) {
        this.hashRegionCorporal = hashRegionCorporal;
    }

    public List<Maestro> getListaMedioDiagnostico() {
        return listaMedioDiagnostico;
    }

    public void setListaMedioDiagnostico(List<Maestro> listaMedioDiagnostico) {
        this.listaMedioDiagnostico = listaMedioDiagnostico;
    }

    public HashMap<Integer, Maestro> getHashMedioDiagnostico() {
        return hashMedioDiagnostico;
    }

    public void setHashMedioDiagnostico(HashMap<Integer, Maestro> hashMedioDiagnostico) {
        this.hashMedioDiagnostico = hashMedioDiagnostico;
    }

    public String getEstadoAfiliado() {
        return estadoAfiliado;
    }

    public void setEstadoAfiliado(String estadoAfiliado) {
        this.estadoAfiliado = estadoAfiliado;
    }

    public HashMap<Integer, PePrograma> getHashPePrograma() {
        return hashPePrograma;
    }

    public void setHashPePrograma(HashMap<Integer, PePrograma> hashPePrograma) {
        this.hashPePrograma = hashPePrograma;
    }

    public List<PePrograma> getListaPePrograma() {
        return listaPePrograma;
    }

    public void setListaPePrograma(List<PePrograma> listaPePrograma) {
        this.listaPePrograma = listaPePrograma;
    }

    public List<Ubicacion> getListaUbicacion() {
        return listaUbicacion;
    }

    public void setListaUbicacion(List<Ubicacion> listaUbicacion) {
        this.listaUbicacion = listaUbicacion;
    }

    public HashMap<Integer, Ubicacion> getHashUbicacion() {
        return hashUbicacion;
    }

    public void setHashUbicacion(HashMap<Integer, Ubicacion> hashUbicacion) {
        this.hashUbicacion = hashUbicacion;
    }

    public UploadedFile getArchivoAdjunto() {
        return archivoAdjunto;
    }

    public void setArchivoAdjunto(UploadedFile archivoAdjunto) {
        this.archivoAdjunto = archivoAdjunto;
    }

    public List<PeAdjunto> getPeAdjuntos() {
        return peAdjuntos;
    }

    public void setPeAdjuntos(List<PeAdjunto> peAdjuntos) {
        this.peAdjuntos = peAdjuntos;
    }

    public PeAdjunto getObjectoAdjunto() {
        return objectoAdjunto;
    }

    public void setObjectoAdjunto(PeAdjunto objectoAdjunto) {
        this.objectoAdjunto = objectoAdjunto;
    }

    public PeGestion getObjetoGestion() {
        return objetoGestion;
    }

    public void setObjetoGestion(PeGestion objetoGestion) {
        this.objetoGestion = objetoGestion;
    }

    public List<PeUsuariosPrograma> getListResponsablesProg() {
        return listResponsablesProg;
    }

    public void setListResponsablesProg(List<PeUsuariosPrograma> listResponsablesProg) {
        this.listResponsablesProg = listResponsablesProg;
    }

    public List<PeAfiliadosPrograma> getListAfiliadoProgramas() {
        return listAfiliadoProgramas;
    }

    public void setListAfiliadoProgramas(List<PeAfiliadosPrograma> listAfiliadoProgramas) {
        this.listAfiliadoProgramas = listAfiliadoProgramas;
    }

    public String getMensajeConfirma() {
        return mensajeConfirma;
    }

    public void setMensajeConfirma(String mensajeConfirma) {
        this.mensajeConfirma = mensajeConfirma;
    }

    public Date getFechaHoy() {
        return fechaHoy;
    }

    public void setFechaHoy(Date fechaHoy) {
        this.fechaHoy = fechaHoy;
    }

    public List<Maestro> getListCausasActivo() {
        return listCausasActivo;
    }

    public void setListCausasActivo(List<Maestro> listCausasActivo) {
        this.listCausasActivo = listCausasActivo;
    }

    public List<Maestro> getListCausasInactivo() {
        return listCausasInactivo;
    }

    public void setListCausasInactivo(List<Maestro> listCausasInactivo) {
        this.listCausasInactivo = listCausasInactivo;
    }

    public HashMap<Integer, Maestro> getHashCausasActivo() {
        return hashCausasActivo;
    }

    public void setHashCausasActivo(HashMap<Integer, Maestro> hashCausasActivo) {
        this.hashCausasActivo = hashCausasActivo;
    }

    public HashMap<Integer, Maestro> getHashCausasInActivo() {
        return hashCausasInActivo;
    }

    public void setHashCausasInActivo(HashMap<Integer, Maestro> hashCausasInActivo) {
        this.hashCausasInActivo = hashCausasInActivo;
    }

    public String getCausaActivo() {
        return causaActivo;
    }

    public void setCausaActivo(String causaActivo) {
        this.causaActivo = causaActivo;
    }

    public String getCausaInActivo() {
        return causaInActivo;
    }

    public void setCausaInActivo(String causaInActivo) {
        this.causaInActivo = causaInActivo;
    }

    public List<PeUsuariosPrograma> getListPrograma() {
        return listPrograma;
    }

    public void setListPrograma(List<PeUsuariosPrograma> listPrograma) {
        this.listPrograma = listPrograma;
    }
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getAfiliadosPEServicio().Accion(this);
    }

    public List<PeIpsPrograma> getListPrestadorSede() {
        return listPrestadorSede;
    }

    public void setListPrestadorSede(List<PeIpsPrograma> listPrestadorSede) {
        this.listPrestadorSede = listPrestadorSede;
    }
    
    public void ver(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_VER);
        getAfiliadosPEServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmVerAfiliado");
        RequestContext.getCurrentInstance().update("frmVerAfiliado");
        RequestContext.getCurrentInstance().reset("frmVer");
        RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        super.setDoAccion(ACCION_CREAR);
        getAfiliadosPEServicio().Accion(this);
        cambiarCausas();
        RequestContext.getCurrentInstance().reset("frmCrear");
        RequestContext.getCurrentInstance().update("frmCrear");
        RequestContext.getCurrentInstance().reset("frmAfiliado");
        RequestContext.getCurrentInstance().update("frmAfiliado");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void validarGuardar() {
        super.setAccion(ACCION_GUARDAR);
        super.setDoAccion(ACCION_CREAR);
        setMensajeConfirma("");
        getAfiliadosPEServicio().Accion(this);

        if (!mensajeConfirma.isEmpty()) {
            RequestContext.getCurrentInstance().update("frmConfirmaPA");
            RequestContext.getCurrentInstance().execute("PF('dialogoProgAfil').show()");
        }
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        super.setDoAccion(ACCION_GUARDAR);
        getAfiliadosPEServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide()");
        }
        procesoFinal();
    }

    public void editar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_EDITAR);
        getAfiliadosPEServicio().Accion(this);
        cambiarCausas();
        RequestContext.getCurrentInstance().reset("frmEditarAfiliado");
        RequestContext.getCurrentInstance().update("frmEditarAfiliado");
        RequestContext.getCurrentInstance().reset("frmEditar");
        RequestContext.getCurrentInstance().update("frmEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getAfiliadosPEServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_BORRAR);
        getAfiliadosPEServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmGestion");
        procesoFinal();
    }

    public String getTipoGenero(String id) {
        try {
            return hashTiposGenero.get(Integer.parseInt(id)).getNombre();
        } catch (Exception e) {
            return id;
        }
    }

    public String getTipoDocumento(Integer id) {
        try {
            return hashTiposDocumento.get(id).getNombre();
        } catch (Exception e) {
            return String.valueOf(id);
        }
    }

    public String getEstadoAfiliacion(int id) {
        try {
            return hashEstadosAfiliacion.get(id).getNombre();
        } catch (Exception e) {
            return String.valueOf(id);
        }
    }

    public String getEstadoAfiliadoPrograma(int id) {
        try {
            return hashEstadosAfiliadoPrograma.get(id).getNombre();
        } catch (Exception e) {
            return String.valueOf(id);
        }
    }

    public String getRegimen(String id) {
        String resultado;
        switch (id) {
            case "1":
                resultado = "Subsidiado";
                break;
            case "2":
                resultado = "Contributivo";
                break;
            default:
                resultado = id;
                break;
        }
        return resultado;
    }

    public void consultarAfiliado() {
        try {
            super.setAccion(ACCION_CREAR);
            super.setDoAccion(ACCION_VER);
            getAfiliadosPEServicio().Accion(this);
            if (getObjeto().getAsegAfiliado() == null) {
                this.addError("No se encontro ningún afiliado");
                getObjeto().setAsegAfiliado(new AsegAfiliado());
                RequestContext.getCurrentInstance().update("frmAfiliado:panelAfiliado");
                generarMensajes();
            } else if (getObjeto().getAsegAfiliado().getId() != null && getObjeto().getAsegAfiliado().getMaeEstadoAfiliacion() != IDENTIFICADOR_ESTADO_ACTIVO_AFILIACION) {
                setEstadoAfiliado(hashEstadosAfiliacion.get(getObjeto().getAsegAfiliado().getMaeEstadoAfiliacion()).getNombre());
                RequestContext.getCurrentInstance().update("frmConfirma");
                RequestContext.getCurrentInstance().execute("PF('dialogoConfirma').show()");
            } else if (getObjeto().getAsegAfiliado() != null && getObjeto().getAsegAfiliado().getMaeEstadoAfiliacion() == IDENTIFICADOR_ESTADO_ACTIVO_AFILIACION) {
                RequestContext.getCurrentInstance().update("frmAfiliado:panelAfiliado");
            }
        } catch (Exception ex) {
            getObjeto().setAsegAfiliado(new AsegAfiliado());
            addError(ex.getMessage());
        }
    }

    public void consultarResponsablesProg(int idPrograma) {
        super.setAccion(ACCION_CREAR);
        super.setDoAccion(ACCION_LISTAR);
        getAfiliadosPEServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmCrear:SomResponsable");
        RequestContext.getCurrentInstance().update("frmCrear:SomIps");
    }

    public void continuar() {
        RequestContext.getCurrentInstance().execute("PF('dialogoConfirma').hide()");
        RequestContext.getCurrentInstance().update("frmAfiliado:panelAfiliado");
    }

    public void cancelar() {
        getObjeto().setAsegAfiliado(new AsegAfiliado());
        RequestContext.getCurrentInstance().execute("PF('dialogoConfirma').hide()");
        RequestContext.getCurrentInstance().update("frmAfiliado:panelAfiliado");
    }

    public void agregarAfiliado() {
        RequestContext.getCurrentInstance().update("frmAfiliado:panelAfiliado");
    }

    public void quitarAfiliado() {
        getObjeto().setAsegAfiliado(new AsegAfiliado());
        RequestContext.getCurrentInstance().update("frmAfiliado:panelAfiliado");
    }

    public List<Maestro> completarDx(String query) {
        List<Maestro> dxFiltrados = new ArrayList<>();
        for (Maestro dx : getListaDiagnostico()) {
            if (dx.getNombre().toLowerCase().contains(query.toLowerCase())
                    || dx.getValor().toLowerCase().contains(query.toLowerCase())) {
                dxFiltrados.add(dx);
            }
        }
        return dxFiltrados;
    }

    public String getDxRecursiva(int id) {
        String dxStr = "";
        Maestro maestroDx = hashDiagnostico.get(id);
        if (maestroDx != null && maestroDx.getId() != null) {
            dxStr = maestroDx.getValor() + " - " + maestroDx.getNombre();
        }
        return dxStr;
    }

    public List<Maestro> completarRegionCorporal(String query) {
        List<Maestro> regionCorporalFiltrados = new ArrayList<>();
        for (Maestro region : getListaRegionCorporal()) {
            if (region.getNombre().toLowerCase().contains(query.toLowerCase())) {
                regionCorporalFiltrados.add(region);
            }
        }

        if (regionCorporalFiltrados.size() == 1) {
            getObjeto().setMaeRegionCorporalId(regionCorporalFiltrados.get(0).getId());
        }
        return regionCorporalFiltrados;
    }

    public String getRegionCorporalRecursiva(int id) {
        String regionStr = "";
        Maestro maestroRegionCor = hashRegionCorporal.get(id);
        if (maestroRegionCor != null && maestroRegionCor.getId() != null) {
            regionStr = maestroRegionCor.getNombre();
        }
        return regionStr;
    }

    public List<Maestro> completarMedioDx(String query) {
        List<Maestro> medioDxFiltrados = new ArrayList<>();
        for (Maestro region : getListaMedioDiagnostico()) {
            if (region.getNombre().toLowerCase().contains(query.toLowerCase())) {
                medioDxFiltrados.add(region);
            }
        }

        if (medioDxFiltrados.size() == 1) {
            getObjeto().setMaeMedioDxId(medioDxFiltrados.get(0).getId());
        }
        return medioDxFiltrados;
    }

    public List<PePrograma> completarPePrograma(String query) {
        List<PePrograma> programasFiltrados = new ArrayList<>();
        for (PePrograma programa : getListaPePrograma()) {
            if (programa.getDescripcionPrograma().toLowerCase().contains(query.toLowerCase())) {
                programasFiltrados.add(programa);
            }
        }
        return programasFiltrados;
    }

    public String getPeProgramaRecursiva(int id) {
        String programaStr = "";
        PePrograma pePrograma = hashPePrograma.get(id);
        if (pePrograma != null && pePrograma.getId() != null) {
            programaStr = pePrograma.getDescripcionPrograma();
        }
        return programaStr;
    }

    public String getMedioDxRecursiva(int id) {
        String medioDxStr = "";
        Maestro maestroMedioDx = hashMedioDiagnostico.get(id);
        if (maestroMedioDx != null && maestroMedioDx.getId() != null) {
            medioDxStr = maestroMedioDx.getNombre();
        }
        return medioDxStr;
    }

    public String getEstadoRecursiva(Boolean estado) {
        if (estado != null && estado) {
            return "Si";
        } else {
            return "No";
        } 
    }

    public String getTipoAdjuntoRecursiva(int id) {
        if (PeAdjunto.DOCUMENTO_IDENTIDAD == id) {
            return "Documento de identidad";
        } else if (PeAdjunto.EXAMEN_LABORATORIO == id) {
            return "Exámenes de laboratorio";
        } else if (PeAdjunto.HISTORIA_CLINICA == id) {
            return "Historia clínica";
        } else if (PeAdjunto.EXAMEN_CONFIRMA_PATOLOGIA == id) {
            return "Examen confirma patologia";
        } else {
            return "";
        }
    }
    
    public String getTipoGestionRecursiva(int id) {
        if (PeGestion.LLAMADA_TELEFONICA == id) {
            return "Llamada telefonica";
        } else if (PeGestion.CORREO_ELECTRONICO == id) {
            return "Correo Electronico";
        } else if (PeGestion.NOTIFICACION_OFICIO == id) {
            return "Notificacion de Oficio";
        } else if (PeGestion.GESTION_CITA == id) {
            return "Gestion de citas";
        } else {
            return "";
        }
    }

    /**
     * Metodo que retona el nombre completo mde la ubicacion a partir de un ID
     *
     * @param id
     * @return
     */
    public String getUbicacionRecursiva(int id) {
        String ubicacionStr = "";
        Ubicacion municipio = hashUbicacion.get(id);
        if (getHashUbicacion() != null) {
            municipio = getHashUbicacion().get(id);
        }
        if (municipio != null && municipio.getUbicacionPadre() != null) {
            Ubicacion departamento = municipio.getUbicacionPadre();
            ubicacionStr = departamento.getNombre();
            ubicacionStr = municipio.getNombre() + " - " + ubicacionStr;
        }
        return ubicacionStr;
    }

    public String getProgramaRecursiva(int id) {
        String programaStr = "";

        for (PePrograma pePrograma : listaPePrograma) {
            if (pePrograma.getId().intValue() == id) {
                programaStr = pePrograma.getDescripcionPrograma();
                break;
            }
        }

        return programaStr;
    }
    
    public String getCausasRecursiva(int id) {
        String causasStr = "";

        for (Maestro maestro : listCausasActivo) {
            if (maestro.getId().intValue() == id) {
                causasStr = maestro.getNombre();
                break;
            }
        }   
        
        for (Maestro maestro : listCausasInactivo) {
            if (maestro.getId().intValue() == id) {
                causasStr = maestro.getNombre();
                break;
            }
        }

        return causasStr;
    }

    public void cargarArchivoDocumento(FileUploadEvent event) throws IOException {
        archivoAdjunto = event.getFile();
        try {
            if (objectoAdjunto.getMaeTipoArchivoId() == 0) {
                addError("Tipo: Error de validación: se necesita un valor.");
                generarMensajes();
                return;
            }

            PeAdjunto borrarObj = new PeAdjunto();
            for (PeAdjunto peAdjunto : peAdjuntos) {
                if (peAdjunto.getMaeTipoArchivoId() == objectoAdjunto.getMaeTipoArchivoId()) {
                    borrarObj = peAdjunto;
                    break;
                }
            }

            peAdjuntos.remove(borrarObj);

            objectoAdjunto.setAdjuntoStream(archivoAdjunto.getInputstream());
            String nombreAdjunto = FilenameUtils.getName(event.getFile().getFileName());
            int indiceExtension = nombreAdjunto.lastIndexOf(".");
            objectoAdjunto.setExtensión(nombreAdjunto.substring(indiceExtension, nombreAdjunto.length()));
            objectoAdjunto.setNombre(nombreAdjunto.substring(0, indiceExtension));
            peAdjuntos.add(objectoAdjunto);
            objectoAdjunto = new PeAdjunto();
            RequestContext.getCurrentInstance().update("frmAdjunto");
        } catch (IOException ex) {
            this.addError(ex.toString());
            generarMensajes();
        }
    }

    public void borrarAdjunto(String nombre) {
        PeAdjunto borraObjecto = new PeAdjunto();
        for (PeAdjunto peAdjunto : peAdjuntos) {
            if (peAdjunto.getNombre().equals(nombre)) {
                borraObjecto = peAdjunto;
                break;
            }
        }

        peAdjuntos.remove(borraObjecto);
        RequestContext.getCurrentInstance().update("frmAdjunto");
    }

    public void abrirAdjuntos() {
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_CREAR);
        getAfiliadosPEServicio().Accion(this);
        setPeAdjuntos(new ArrayList<>());
        RequestContext.getCurrentInstance().reset("frmAdjunto");
        RequestContext.getCurrentInstance().update("frmAdjunto");
        RequestContext.getCurrentInstance().execute("PF('dialogoAdjuntos').show()");
    }

    public void guardarAdjunto() {
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_GUARDAR);
        getAfiliadosPEServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmAdjunto");
        procesoFinal();
        setPeAdjuntos(new ArrayList<>());
    }

    public void descargarAdjunto(PeAdjunto adjunto) {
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
            } else {
                throw new Exception();
            }
            OutputStream output = ec.getResponseOutputStream();
            output.write(exportContent);
            output.close();
            fc.responseComplete();
        } catch (Exception e) {
            this.addError("Ocurrio un error al intentar descargar el archivo");
        }
        procesoFinal();
    }

    public void abrirGestion() {
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_CREAR);
        getAfiliadosPEServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmGestionAfiliado");
        RequestContext.getCurrentInstance().update("frmGestionAfiliado");
        RequestContext.getCurrentInstance().reset("frmGestionPrograma");
        RequestContext.getCurrentInstance().update("frmGestionPrograma");
        RequestContext.getCurrentInstance().execute("PF('dialogoGestiones').show()");
    }

    public void crearGestion() {
        setObjetoGestion(new PeGestion());
        RequestContext.getCurrentInstance().reset("frmGestiones");
        RequestContext.getCurrentInstance().update("frmGestiones");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrearGestion').show()");
    }

    public void guardarGestiones() {
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_GUARDAR);
        getAfiliadosPEServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmGestionAfiliado");
        RequestContext.getCurrentInstance().update("frmGestionPrograma");
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrearGestion').hide();");
        }
        procesoFinal();
    }
    
    public void cambiarCausas() {
        if (getObjeto().getActivo() != null && getObjeto().getActivo()) {
            causaActivo = "visible";
            causaInActivo ="noVisible";
        } else {
            causaActivo = "noVisible";
            causaInActivo ="visible";
        }
    }

    private void procesoFinal() {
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
                RequestContext.getCurrentInstance().update("frmGestion");
                break;
            case Url.ACCION_LISTAR:
                crearLog(getObjeto().toString());
                break;
            case Url.ACCION_ADICIONAL_1:
                for (PeAdjunto peAdjunto : getPeAdjuntos()) {
                    crearLog(peAdjunto.toString());
                }
                break;
            case Url.ACCION_ADICIONAL_2:
                crearLog("Se crea la gestión " + getObjetoGestion().toString());
                break;
        }
        generarMensajes();
    }

}
