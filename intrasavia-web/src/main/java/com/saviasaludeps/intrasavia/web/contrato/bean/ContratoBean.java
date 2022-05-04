/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.contrato.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.contrato.ContratoAdjunto;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.web.contrato.servicio.ContratoServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.PrimeFaces;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.StreamedContent;
import org.primefaces.model.file.UploadedFile;



/**
 *
 * @author sgiraldov
 */
@ManagedBean
@ViewScoped
public class ContratoBean extends Url {
    
    private ContratoServicioIface vendedorServicio;
    private Contrato objeto;
    private List<Contrato> registros;
    private LazyDataModel<Contrato> lazyContrato;

    private List<Area> listaAreas;
    private HashMap<Integer, Area> hashAreas;
    private List<Proveedor> listaProveedores;
    private HashMap<Integer, Proveedor> hashProveedores;
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;
    private List<ContratoAdjunto> listaContratoAdjuntos;
    private UploadedFile archivo;
    private Integer tipoAdjunto;
    private ContratoAdjunto objectoAdjunto;   
    private InputStream archivoOrigen;
    
    public ContratoBean() {
        this.objeto = new Contrato();
        Modulo mod = super.validarModulo(Modulo.ID_CONTRATOS);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyContrato = new LazyDataModel<Contrato>() {

                private List<Contrato> vendedores;

                @Override
                public List<Contrato> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    vendedores = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return vendedores;
                }

                @Override
                public Object getRowKey(Contrato vendedor) {
                    return vendedor.getId();
                }

                @Override
                public Contrato getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (Contrato vendedor : vendedores) {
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
        getContratoServicio().cargaInial(this);
        listar();
    }

    public Contrato getObjeto() {
        return objeto;
    }

    public void setObjeto(Contrato objeto) {
        this.objeto = objeto;
    }

    public List<Contrato> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Contrato> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Contrato> getLazyContrato() {
        return lazyContrato;
    }

    public void setLazyContrato(LazyDataModel<Contrato> lazyContrato) {
        this.lazyContrato = lazyContrato;
    }

    public ContratoServicioIface getVendedorServicio() {
        return vendedorServicio;
    }

    public void setVendedorServicio(ContratoServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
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

    public List<Proveedor> getListaProveedores() {
        return listaProveedores;
    }

    public void setListaProveedores(List<Proveedor> listaProveedores) {
        this.listaProveedores = listaProveedores;
    }

    public HashMap<Integer, Proveedor> getHashProveedores() {
        return hashProveedores;
    }

    public void setHashProveedores(HashMap<Integer, Proveedor> hashProveedores) {
        this.hashProveedores = hashProveedores;
    }

    public List<Persona> getListaPersonas() {
        return listaPersonas;
    }

    public void setListaPersonas(List<Persona> listaPersonas) {
        this.listaPersonas = listaPersonas;
    }

    public HashMap<Integer, Persona> getHashPersonas() {
        return hashPersonas;
    }

    public void setHashPersonas(HashMap<Integer, Persona> hashPersonas) {
        this.hashPersonas = hashPersonas;
    }

    public ContratoServicioIface getContratoServicio() {
        return vendedorServicio;
    }

    public void setContratoServicio(ContratoServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public List<ContratoAdjunto> getListaContratoAdjuntos() {
        return listaContratoAdjuntos;
    }

    public void setListaContratoAdjuntos(List<ContratoAdjunto> listaContratoAdjuntos) {
        this.listaContratoAdjuntos = listaContratoAdjuntos;
    }

    public UploadedFile getArchivo() {
        return archivo;
    }

    public void setArchivo(UploadedFile archivo) {
        this.archivo = archivo;
    }

    public Integer getTipoAdjunto() {
        return tipoAdjunto;
    }

    public void setTipoAdjunto(Integer tipoAdjunto) {
        this.tipoAdjunto = tipoAdjunto;
    }

    public ContratoAdjunto getObjectoAdjunto() {
        return objectoAdjunto;
    }

    public void setObjectoAdjunto(ContratoAdjunto objectoAdjunto) {
        this.objectoAdjunto = objectoAdjunto;
    }
    
    public InputStream getArchivoOrigen() {
        return archivoOrigen;
    }

    public void setArchivoOrigen(InputStream archivoOrigen) {
        this.archivoOrigen = archivoOrigen;
    }
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getContratoServicio().Accion(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        getContratoServicio().Accion(this);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getContratoServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmVer:panelVer");
        PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getContratoServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmCrear:panelCrear");
        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getContratoServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getContratoServicio().Accion(this);
        if (getObjeto().getProveedor() != null) {
            getObjeto().setProveedor(getHashProveedores().get(getObjeto().getProveedor().getId()));
        }
        if (getObjeto().getPersona() != null) {
            getObjeto().setPersona(getHashPersonas().get(getObjeto().getPersona().getId()));
        }
        PrimeFaces.current().ajax().update("frmEditar:panelEditar");
        PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getContratoServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getContratoServicio().Accion(this);
        procesoFinal();
    }
    
    public void listarAdjuntos(Integer _id) {
        getObjeto().setId(_id);
        super.setAccion(Url.ACCION_ADICIONAL_1);
        super.setDoAccion(Url.ACCION_LISTAR);
        getContratoServicio().Accion(this);
        procesoFinal();
    }
    
    public StreamedContent verPdfAdjunto(String urlPdf) {
        super.setAccion(Url.ACCION_ADICIONAL_1);
        super.setDoAccion(Url.ACCION_LISTAR);
        InputStream salida = null;
        StreamedContent pdf = null;
        try {
            salida = new FileInputStream(urlPdf);
            String nombreArchivo = new File(urlPdf).getName();
            pdf = new DefaultStreamedContent(salida, "application/pdf", nombreArchivo);
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(ContratoBean.class.getName()).log(Level.SEVERE, null, ex);
            addError("No se encontro el archivo especificado.");
            procesoFinal();
        }         
        return pdf;
    }
    
    public void cargarArchivo(FileUploadEvent event) throws IOException {
        archivo = event.getFile();
        
        try {
            archivoOrigen = archivo.getInputStream();
        } catch (IOException ex) {
            Logger.getLogger(ContratoBean.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void borrarAdjunto(int _id) {
        setObjectoAdjunto(new ContratoAdjunto());
        getObjectoAdjunto().setId(_id);
        super.setAccion(Url.ACCION_ADICIONAL_1);
        super.setDoAccion(Url.ACCION_BORRAR);
        getContratoServicio().Accion(this);
        procesoFinal();
    }
    
    public void guardarAdjunto() {
        
        if (getArchivoOrigen() == null) {
            addError("Debe seleccionar el archivo y subirlo antes de guardar");
            generarMensajes();
            return;
        }
        
        super.setAccion(Url.ACCION_ADICIONAL_1);
        super.setDoAccion(Url.ACCION_GUARDAR);
        getContratoServicio().Accion(this);
        procesoFinal();
    }
    
    public void abrirAdjunto() {
        super.setAccion(Url.ACCION_ADICIONAL_1);
        super.setDoAccion(Url.ACCION_VER);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    PrimeFaces.current().ajax().update("frmContratos");
                    break;
                case Url.ACCION_LISTAR:                    
                    break;
                case Url.ACCION_ADICIONAL_1:
                    switch (getDoAccion()) {
                        case Url.ACCION_LISTAR:
                            PrimeFaces.current().ajax().update("frmAdjuntos");
                            break;
                        case Url.ACCION_BORRAR:
                            PrimeFaces.current().ajax().update("frmAdjuntos");
                            break;
                        case Url.ACCION_GUARDAR:
                            PrimeFaces.current().ajax().update("frmAdjuntos");
                            PrimeFaces.current().ajax().update("dlgAdjuntarContrato");                            
                            PrimeFaces.current().executeScript("PF('dlgAdjuntarWV').hide();");
                            PrimeFaces.current().executeScript("PF('archivoSubir').reset();");
                            break;
                        case Url.ACCION_VER:
                            setArchivo(null);
                            setTipoAdjunto(null);
                            PrimeFaces.current().executeScript("PF('dlgAdjuntarWV').show();");
                            PrimeFaces.current().executeScript("PF('archivoSubir').reset();");
                            PrimeFaces.current().ajax().update("frmAdjuntar");                            
                            break;
                    }
                    break;
            }

        }
        generarMensajes();
    }
    
}
