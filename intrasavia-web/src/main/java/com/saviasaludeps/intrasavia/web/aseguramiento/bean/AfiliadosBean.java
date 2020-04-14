/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliados;
import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliadoAnexo;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliadoNovedades;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.AfiliadosServicioIface;
import com.saviasaludeps.intrasavia.web.aseguramiento.servicio.AfiliadosServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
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
public class AfiliadosBean extends Url {

    private AfiliadosServicioIface afiliadoServicio;
    private AsegAfiliados objeto;
    private List<AsegAfiliados> registros;
    private List<AfAfiliadoAnexo> objetoFilter;
    private LazyDataModel<AsegAfiliados> lazyAfiliado;

    private List<Contrato> listaContratos;
    private HashMap<Integer, Contrato> hashContratos;
    private List<Area> listaAreas;
    private HashMap<Integer, Area> hashAreas;
    private List<Proveedor> listaProveedores;
    private HashMap<Integer, Proveedor> hashProveedores;
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;
    private List<Maestro> listaTiposDocumento;
    private HashMap<String, Maestro> hashTiposDocumento;
    private List<Maestro> listaTiposGenero;
    private HashMap<String, Maestro> hashTiposGenero;
    private List<Maestro> listaEstadosAfiliacion;
    private HashMap<String, Maestro> hashEstadosAfiliacion;
    
    private List<AfAfiliadoNovedades> listaHistorialNovedad;
           
    public AfiliadosBean() {
        this.objeto = new AsegAfiliados();
        Modulo mod = super.validarModulo(Modulo.ID_ASEGURAMIENTO);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyAfiliado = new LazyDataModel<AsegAfiliados>() {

                private List<AsegAfiliados> vendedores;

                @Override
                public List<AsegAfiliados> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(AsegAfiliados vendedor) {
                    return vendedor.getId();
                }

                @Override
                public AsegAfiliados getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (AsegAfiliados vendedor : vendedores) {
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
        //jyperez aca se llama la carga inicial
        getAfiliadosServicio().cargaInial(this);
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }

    public AsegAfiliados getObjeto() {
        return objeto;
    }

    public void setObjeto(AsegAfiliados objeto) {
        this.objeto = objeto;
    }

    public List<AsegAfiliados> getRegistros() {
        return registros;
    }

    public void setRegistros(List<AsegAfiliados> registros) {
        this.registros = registros;
    }

    public LazyDataModel<AsegAfiliados> getLazyAfiliado() {
        return lazyAfiliado;
    }

    public void setLazyAfiliado(LazyDataModel<AsegAfiliados> lazyAfiliado) {
        this.lazyAfiliado = lazyAfiliado;
    }

    public AfiliadosServicioIface getVendedorServicio() {
        return afiliadoServicio;
    }

    public void setVendedorServicio(AfiliadosServicioIface afiliadoServicio) {
        this.afiliadoServicio = afiliadoServicio;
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

    public AfiliadosServicioIface getAfiliadosServicio() {
        if (afiliadoServicio == null) {
            afiliadoServicio = new AfiliadosServicioImpl();
        }
        return afiliadoServicio;
    }

    public void setAfiliadoServicio(AfiliadosServicioIface afiliadoServicio) {
        this.afiliadoServicio = afiliadoServicio;
    }

    public List<Maestro> getListaTiposDocumento() {
        return listaTiposDocumento;
    }

    public void setListaTiposDocumento(List<Maestro> listaTiposDocumento) {
        this.listaTiposDocumento = listaTiposDocumento;
    }

    public HashMap<String, Maestro> getHashTiposDocumento() {
        return hashTiposDocumento;
    }

    public void setHashTiposDocumento(HashMap<String, Maestro> hashTiposDocumento) {
        this.hashTiposDocumento = hashTiposDocumento;
    }

    public List<Maestro> getListaTiposGenero() {
        return listaTiposGenero;
    }

    public void setListaTiposGenero(List<Maestro> listaTiposGenero) {
        this.listaTiposGenero = listaTiposGenero;
    }

    public HashMap<String, Maestro> getHashTiposGenero() {
        return hashTiposGenero;
    }

    public void setHashTiposGenero(HashMap<String, Maestro> hashTiposGenero) {
        this.hashTiposGenero = hashTiposGenero;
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

    public List<AfAfiliadoAnexo> getObjetoFilter() {
        return objetoFilter;
    }

    public void setObjetoFilter(List<AfAfiliadoAnexo> objetoFilter) {
        this.objetoFilter = objetoFilter;
    }
    
    public List<AfAfiliadoNovedades> getListaHistorialNovedad() {
        return listaHistorialNovedad;
    }

    public void setListaHistorialNovedad(List<AfAfiliadoNovedades> listaHistorialNovedad) {
        this.listaHistorialNovedad = listaHistorialNovedad;
    }
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getAfiliadosServicio().Accion(this);
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getAfiliadosServicio().Accion(this);
        /*RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();*/
    }
    
    public void verArchivosAnexos(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_1);
        getAfiliadosServicio().Accion(this);/*
        if (this.objeto.getAfAfiliadosAnexosList() != null && this.objeto.getAfAfiliadosAnexosList().size() > 0) {
            RequestContext.getCurrentInstance().update("frmVerArchivosAnexos");
            RequestContext.getCurrentInstance().execute("PF('dialogoVerArchivosAnexos').show()");
        } else {
            addMensaje("No hay información archivos anexos");
        } */
        procesoFinal();
    }
    
    public void verHistorialNovedades(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_2);
        getAfiliadosServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().update("frmVerHistorialNovedades");
            RequestContext.getCurrentInstance().execute("PF('dialogoHistoarialNovedades').show()");
        }
        procesoFinal();
    }
    
    public StreamedContent descargarAdjunto(String ruta, String nombre) {
        StreamedContent streamedContent2 = null;
        try {
            String archivo = ruta + nombre;
//            archivo = "E:\\SERVICIOS\\intersavia\\adjuntos_enviar\\envio_01.pdf";
            Path path = Paths.get(archivo);
            byte[] bytes = Files.readAllBytes(path);
            InputStream stream = new ByteArrayInputStream(bytes);
            stream.mark(0); //remember to this position!
            streamedContent2 = new DefaultStreamedContent(stream, "application/pdf", nombre);
        } catch (IOException ex) {
            streamedContent2 = null;
        }
        return streamedContent2;
    }

    
    public void crear() {
        super.setAccion(ACCION_CREAR);
        getAfiliadosServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getAfiliadosServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getAfiliadosServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getAfiliadosServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getAfiliadosServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmAfiliados");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();
    }

    /**
     * @return the listaEstadosAfiliacion
     */
    public List<Maestro> getListaEstadosAfiliacion() {
        return listaEstadosAfiliacion;
    }

    /**
     * @param listaEstadosAfiliacion the listaEstadosAfiliacion to set
     */
    public void setListaEstadosAfiliacion(List<Maestro> listaEstadosAfiliacion) {
        this.listaEstadosAfiliacion = listaEstadosAfiliacion;
    }

    /**
     * @return the hashEstadosAfiliacion
     */
    public HashMap<String, Maestro> getHashEstadosAfiliacion() {
        return hashEstadosAfiliacion;
    }

    /**
     * @param hashEstadosAfiliacion the hashEstadosAfiliacion to set
     */
    public void setHashEstadosAfiliacion(HashMap<String, Maestro> hashEstadosAfiliacion) {
        this.hashEstadosAfiliacion = hashEstadosAfiliacion;
    }

}
