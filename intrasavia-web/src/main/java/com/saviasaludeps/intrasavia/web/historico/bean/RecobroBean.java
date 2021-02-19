/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.historico.HistDescarga;
import com.saviasaludeps.intrasavia.dominio.historico.ReConciliacionRecobroDetalle;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.web.historico.servicio.RecobroServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.Util;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.StreamedContent;

/**
 *
 * @author Fabian Coronel
 */
@ManagedBean
@ViewScoped
public class RecobroBean extends Url {

    private RecobroServicioIface vendedorServicio;
    private ReConciliacionRecobroDetalle objeto;
    private HistDescarga objetoDescarga;
    private List<ReConciliacionRecobroDetalle> registros;
    private LazyDataModel<ReConciliacionRecobroDetalle> lazyRecobro;
    private List<Contrato> listaContratos;
    private HashMap<Integer, Contrato> hashContratos;
    private List<Area> listaAreas;
    private HashMap<Integer, Area> hashAreas;
    private List<Proveedor> listaProveedores;
    private HashMap<Integer, Proveedor> hashProveedores;
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;
    private boolean filtroXConciliacion= false;
    private List<HistDescarga> listaDescargas;

    public RecobroBean() {
        this.objeto = new ReConciliacionRecobroDetalle();
        Modulo mod = super.validarModulo(Modulo.ID_RECOBROS);
        Calendar cal = Calendar.getInstance();
        Calendar calIni = (Calendar)cal.clone();
        calIni.set(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), 1, 00, 00, 00);
        Calendar calFin = (Calendar)cal.clone();
        calFin.set(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH)+1, cal.get(Calendar.DAY_OF_MONTH), 23, 59, 59);
        calFin.add(Calendar.MONTH, -1);
        super.getParamConsulta().setParametroConsulta1(calIni.getTime());
        super.getParamConsulta().setParametroConsulta2(calFin.getTime());
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setUsuarioId(super.getConexion().getUsuario().getId());
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            super.getParamConsulta().setParametroConsulta3(Modulo.ID_RECOBROS);
            lazyRecobro = new LazyDataModel<ReConciliacionRecobroDetalle>() {

                private List<ReConciliacionRecobroDetalle> vendedores;

                @Override
                public List<ReConciliacionRecobroDetalle> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    vendedores = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return vendedores;
                }

                @Override
                public Object getRowKey(ReConciliacionRecobroDetalle vendedor) {
                    return vendedor.getId();
                }

                @Override
                public ReConciliacionRecobroDetalle getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (ReConciliacionRecobroDetalle vendedor : vendedores) {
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
        getRecobroServicio().cargaInial(this);
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
        Util.mostrarAdvertencias("frmRecobros");
    }

    public ReConciliacionRecobroDetalle getObjeto() {
        return objeto;
    }

    public void setObjeto(ReConciliacionRecobroDetalle objeto) {
        this.objeto = objeto;
    }

    public List<ReConciliacionRecobroDetalle> getRegistros() {
        return registros;
    }

    public void setRegistros(List<ReConciliacionRecobroDetalle> registros) {
        this.registros = registros;
    }

    public LazyDataModel<ReConciliacionRecobroDetalle> getLazyRecobro() {
        return lazyRecobro;
    }

    public void setLazyRecobro(LazyDataModel<ReConciliacionRecobroDetalle> lazyRecobro) {
        this.lazyRecobro = lazyRecobro;
    }

    public RecobroServicioIface getVendedorServicio() {
        return vendedorServicio;
    }

    public void setVendedorServicio(RecobroServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public List<Contrato> getListaContratos() {
        return listaContratos;
    }

    public void setListaContratos(List<Contrato> listaContratos) {
        this.listaContratos = listaContratos;
    }

    public HashMap<Integer, Contrato> getHashContratos() {
        return hashContratos;
    }

    public void setHashContratos(HashMap<Integer, Contrato> hashContratos) {
        this.hashContratos = hashContratos;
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

    public RecobroServicioIface getRecobroServicio() {
        return vendedorServicio;
    }

    public void setRecobroServicio(RecobroServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public boolean isFiltroXConciliacion() {
        return filtroXConciliacion;
    }

    public void setFiltroXConciliacion(boolean filtroXConciliacion) {
        this.filtroXConciliacion = filtroXConciliacion;
    }
    
    public List<HistDescarga> getListaDescargas() {
        return listaDescargas;
    }

    public void setListaDescargas(List<HistDescarga> listaDescargas) {
        this.listaDescargas = listaDescargas;
    }
    
    public HistDescarga getObjetoDescarga() {
        return objetoDescarga;
    }

    public void setObjetoDescarga(HistDescarga objetoDescarga) {
        this.objetoDescarga = objetoDescarga;
    }
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getRecobroServicio().Accion(this);
    }
    
    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getRecobroServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getRecobroServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getRecobroServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getRecobroServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getRecobroServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getRecobroServicio().Accion(this);
        procesoFinal();
    }
    
    public void extraer() {
        super.setAccion(Url.ACCION_ADICIONAL_2);
        getRecobroServicio().Accion(this);
        verExtraer();
    }

    public void verExtraer() {
        super.setAccion(ACCION_ADICIONAL_1);
        getRecobroServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmExtracciones");
        RequestContext.getCurrentInstance().execute("PF('dialogoExtracciones').show()");
        procesoFinal();
    }
    
    public void cancelarExtraer(HistDescarga descarga) {
        setObjetoDescarga(descarga);
        getObjetoDescarga().setEstado(3);
        super.setAccion(ACCION_ADICIONAL_3);
        getRecobroServicio().Accion(this);
        if (!super.isError()) {
            verExtraer();
        }else{
            procesoFinal();
        }
        
    }

    
    public StreamedContent descargarAdjunto(String ruta, String nombre) {
        StreamedContent streamedContent2 = null;
        try {
            String archivo = ruta + nombre;
            Path path = Paths.get(archivo);
            byte[] bytes = Files.readAllBytes(path);
            InputStream stream = new ByteArrayInputStream(bytes);
            stream.mark(0); //remember to this position!
            if(nombre.contains("pdf")|| nombre.contains("PDF")){
                streamedContent2 = new DefaultStreamedContent(stream, "application/pdf", nombre);
            }else{
                streamedContent2 = new DefaultStreamedContent(stream, "application/xls", nombre);
            }
            
            
        } catch (IOException ex) {
            streamedContent2 = null;
        }
        return streamedContent2;
    }
    
    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmRecobros");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();
    }

}
