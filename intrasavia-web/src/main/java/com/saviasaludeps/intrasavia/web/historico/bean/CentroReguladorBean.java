/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.historico.CrAccion;
import com.saviasaludeps.intrasavia.dominio.historico.CrContactoAnexo;
import com.saviasaludeps.intrasavia.dominio.historico.CrContactoDatoClinico;
import com.saviasaludeps.intrasavia.dominio.historico.HistDescarga;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.web.historico.servicio.CentroReguladorServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_ADICIONAL_1;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_ADICIONAL_2;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_ADICIONAL_4;
import com.saviasaludeps.intrasavia.web.utilidades.Util;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.PrimeFaces;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;
import org.primefaces.model.StreamedContent;

/**
 *
 * @author Fabian Coronel
 */
@ManagedBean
@ViewScoped
public class CentroReguladorBean extends Url {

    private CentroReguladorServicioIface vendedorServicio;
    private CrContactoDatoClinico objeto;
    private HistDescarga objetoDescarga;
    private List<CrAccion> objetoFilter;
    private List<CrContactoAnexo> objetoFilter2;
    private List<CrContactoDatoClinico> registros;
    private LazyDataModel<CrContactoDatoClinico> lazyCrDatoClinico;

    private List<Contrato> listaContratos;
    private HashMap<Integer, Contrato> hashContratos;
    private List<Area> listaAreas;
    private HashMap<Integer, Area> hashAreas;
    private List<Proveedor> listaProveedores;
    private HashMap<Integer, Proveedor> hashProveedores;
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;
    private List<GnMaestro> listaTiposDocumento;
    private HashMap<String, GnMaestro> hashTiposDocumento;
    private List<GnMaestro> listaTiposGenero;
    private HashMap<String, GnMaestro> hashTiposGenero;
    private List<HistDescarga> listaDescargas;
    
    public CentroReguladorBean() {
        this.objeto = new CrContactoDatoClinico();
        Modulo mod = super.validarModulo(Modulo.ID_CENTRO_REGULADOR);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setUsuarioId(super.getConexion().getUsuario().getId());
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            super.getParamConsulta().setParametroConsulta3(Modulo.ID_CENTRO_REGULADOR);
            lazyCrDatoClinico = new LazyDataModel<CrContactoDatoClinico>() {

                private List<CrContactoDatoClinico> vendedores;
                
                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<CrContactoDatoClinico> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    vendedores = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return vendedores;
                }

                @Override
                public String getRowKey(CrContactoDatoClinico vendedor) {
                    return vendedor.getId().toString();
                }

                @Override
                public CrContactoDatoClinico getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (CrContactoDatoClinico vendedor : vendedores) {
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
        getCentroReguladorServicio().cargaInial(this);
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
        Util.mostrarAdvertencias("frmCentroRegulador");
    }

    public CrContactoDatoClinico getObjeto() {
        return objeto;
    }

    public void setObjeto(CrContactoDatoClinico objeto) {
        this.objeto = objeto;
    }

    public List<CrContactoDatoClinico> getRegistros() {
        return registros;
    }

    public void setRegistros(List<CrContactoDatoClinico> registros) {
        this.registros = registros;
    }

    public LazyDataModel<CrContactoDatoClinico> getLazyCrDatoClinico() {
        return lazyCrDatoClinico;
    }

    public void setLazyCrDatoClinico(LazyDataModel<CrContactoDatoClinico> lazyCrDatoClinico) {
        this.lazyCrDatoClinico = lazyCrDatoClinico;
    }

    public CentroReguladorServicioIface getVendedorServicio() {
        return vendedorServicio;
    }

    public void setVendedorServicio(CentroReguladorServicioIface vendedorServicio) {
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

    public CentroReguladorServicioIface getCentroReguladorServicio() {
        return vendedorServicio;
    }

    public void setCentroReguladorServicio(CentroReguladorServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public List<GnMaestro> getListaTiposDocumento() {
        return listaTiposDocumento;
    }

    public void setListaTiposDocumento(List<GnMaestro> listaTiposDocumento) {
        this.listaTiposDocumento = listaTiposDocumento;
    }

    public HashMap<String, GnMaestro> getHashTiposDocumento() {
        return hashTiposDocumento;
    }

    public void setHashTiposDocumento(HashMap<String, GnMaestro> hashTiposDocumento) {
        this.hashTiposDocumento = hashTiposDocumento;
    }

    public List<GnMaestro> getListaTiposGenero() {
        return listaTiposGenero;
    }

    public void setListaTiposGenero(List<GnMaestro> listaTiposGenero) {
        this.listaTiposGenero = listaTiposGenero;
    }

    public HashMap<String, GnMaestro> getHashTiposGenero() {
        return hashTiposGenero;
    }

    public void setHashTiposGenero(HashMap<String, GnMaestro> hashTiposGenero) {
        this.hashTiposGenero = hashTiposGenero;
    }

    public List<CrAccion> getObjetoFilter() {
        return objetoFilter;
    }

    public void setObjetoFilter(List<CrAccion> objetoFilter) {
        this.objetoFilter = objetoFilter;
    }
    
    
    public String getTipoGenero(String id) {
        try{
            return hashTiposGenero.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }
    
    public String getTipoDocumento(String id) {
        try{
            return hashTiposDocumento.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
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

    public List<CrContactoAnexo> getObjetoFilter2() {
        return objetoFilter2;
    }

    public void setObjetoFilter2(List<CrContactoAnexo> objetoFilter2) {
        this.objetoFilter2 = objetoFilter2;
    }
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getCentroReguladorServicio().Accion(this);
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getCentroReguladorServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmVer");
        PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        procesoFinal();
    }
    
    public void verArchivosAnexos(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_2);
        getCentroReguladorServicio().Accion(this);
        if (this.objeto.getContacto().getCrContactosAnexosList() != null && this.objeto.getContacto().getCrContactosAnexosList().size() > 0) {
            PrimeFaces.current().ajax().update("frmVerArchivosAnexos");
            PrimeFaces.current().executeScript("PF('dialogoVerArchivosAnexos').show()");
        } else {
            addMensaje("No hay información archivos anexos");
        } 
        procesoFinal();
    }
    
    
    public void verBitacora(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_1);
        getCentroReguladorServicio().Accion(this);
        if(null != this.objeto.getContacto().getCrAccionesList() && this.objeto.getContacto().getCrAccionesList().size() >0 ){
            PrimeFaces.current().ajax().update("frmVerBitacora");
            PrimeFaces.current().executeScript("PF('dialogoVerBitacora').show()");
        }else{
            addMensaje("No hay información de las bitácoras");
        }
        
        procesoFinal(); 
    }
    
    

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getCentroReguladorServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmCrear:panelCrear");
        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getCentroReguladorServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getCentroReguladorServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmEditar:panelEditar");
        PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getCentroReguladorServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getCentroReguladorServicio().Accion(this);
        procesoFinal();
    }
    
    public void extraer() {
        super.setAccion(Url.ACCION_ADICIONAL_5);
        getCentroReguladorServicio().Accion(this);
        verExtraer();
    }

    public void verExtraer() {
        super.setAccion(ACCION_ADICIONAL_4);
        getCentroReguladorServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmExtracciones");
        PrimeFaces.current().executeScript("PF('dialogoExtracciones').show()");
        procesoFinal();
    }
    
    public void cancelarExtraer(HistDescarga descarga) {
        setObjetoDescarga(descarga);
        getObjetoDescarga().setEstado(3);
        super.setAccion(ACCION_ADICIONAL_6);
        getCentroReguladorServicio().Accion(this);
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
                streamedContent2 = DefaultStreamedContent.builder().stream(()-> stream).contentType("application/pdf").name(nombre).build();
            }else{
                streamedContent2 = DefaultStreamedContent.builder().stream(()-> stream).contentType("application/xls").name(nombre).build();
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
                    PrimeFaces.current().ajax().update("frmCentroRegulador");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();
    }

}
