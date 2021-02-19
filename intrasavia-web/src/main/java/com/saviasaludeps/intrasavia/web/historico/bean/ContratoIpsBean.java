/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.historico.CoContratoIps;
import com.saviasaludeps.intrasavia.dominio.historico.CoContratoIpsAnexo;
import com.saviasaludeps.intrasavia.dominio.historico.CoContratoIpsCobertura;
import com.saviasaludeps.intrasavia.dominio.historico.CoContratoIpsServicioHabilitado;
import com.saviasaludeps.intrasavia.dominio.historico.CoIpsSede;
import com.saviasaludeps.intrasavia.dominio.historico.HistDescarga;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import com.saviasaludeps.intrasavia.web.historico.servicio.ContratoIpsServicioIface;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_ADICIONAL_1;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_ADICIONAL_3;
import com.saviasaludeps.intrasavia.web.utilidades.Util;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;

/**
 *
 * @author Fabian Coronel
 */
@ManagedBean
@ViewScoped
public class ContratoIpsBean extends Url {

    private ContratoIpsServicioIface vendedorServicio;
    private CoContratoIps objeto;
    private HistDescarga objetoDescarga;
    private List<CoIpsSede> objetoFilter3;
    private List<CoContratoIpsCobertura> objetoFilter;
    private List<CoContratoIpsServicioHabilitado> objetoFilter2;
    private List<CoContratoIpsAnexo> objetoFilter4;
    private List<CoContratoIpsCobertura> objetoFilter5;
    private List<CoContratoIps> registros;
    private LazyDataModel<CoContratoIps> lazyContrato;
    private List<HistDescarga> listaDescargas;

    private List<CoContratoIps> listaContratos;
    private HashMap<Integer, CoContratoIps> hashContratos;
    private List<Area> listaAreas;
    private HashMap<Integer, Area> hashAreas;
    private List<Proveedor> listaProveedores;
    private HashMap<Integer, Proveedor> hashProveedores;
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;

    public ContratoIpsBean() {
        this.objeto = new CoContratoIps();
        Modulo mod = super.validarModulo(Modulo.ID_CONTRATOSIPS);
        if (mod == null) {
            super.redireccionar("/system/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setUsuarioId(super.getConexion().getUsuario().getId());
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            super.getParamConsulta().setParametroConsulta3(Modulo.ID_CONTRATOSIPS);
            lazyContrato = new LazyDataModel<CoContratoIps>() {

                private List<CoContratoIps> vendedores;

                @Override
                public List<CoContratoIps> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(CoContratoIps vendedor) {
                    return vendedor.getId();
                }

                @Override
                public CoContratoIps getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (CoContratoIps vendedor : vendedores) {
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
        getcontratoIpsServicio().cargaInial(this);
        Util.mostrarAdvertencias("frmContrato");
    }

    public CoContratoIps getObjeto() {
        return objeto;
    }

    public void setObjeto(CoContratoIps objeto) {
        this.objeto = objeto;
    }

    public List<CoContratoIps> getRegistros() {
        return registros;
    }

    public void setRegistros(List<CoContratoIps> registros) {
        this.registros = registros;
    }

    public LazyDataModel<CoContratoIps> getLazyContrato() {
        return lazyContrato;
    }

    public void setLazyContrato(LazyDataModel<CoContratoIps> lazyContrato) {
        this.lazyContrato = lazyContrato;
    }

    public ContratoIpsServicioIface getVendedorServicio() {
        return vendedorServicio;
    }

    public void setVendedorServicio(ContratoIpsServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public List<CoContratoIps> getListaContratos() {
        return listaContratos;
    }

    public void setListaContratos(List<CoContratoIps> listaContratos) {
        this.listaContratos = listaContratos;
    }

    public HashMap<Integer, CoContratoIps> getHashContratos() {
        return hashContratos;
    }

    public void setHashContratos(HashMap<Integer, CoContratoIps> hashContratos) {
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

    public ContratoIpsServicioIface getcontratoIpsServicio() {
        return vendedorServicio;
    }

    public void setcontratoIpsServicio(ContratoIpsServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public List<CoContratoIpsCobertura> getObjetoFilter() {
        return objetoFilter;
    }

    public void setObjetoFilter(List<CoContratoIpsCobertura> objetoFilter) {
        this.objetoFilter = objetoFilter;
    }

    public List<CoContratoIpsServicioHabilitado> getObjetoFilter2() {
        return objetoFilter2;
    }

    public void setObjetoFilter2(List<CoContratoIpsServicioHabilitado> objetoFilter2) {
        this.objetoFilter2 = objetoFilter2;
    }

    public List<CoIpsSede> getObjetoFilter3() {
        return objetoFilter3;
    }

    public void setObjetoFilter3(List<CoIpsSede> objetoFilter3) {
        this.objetoFilter3 = objetoFilter3;
    }

    public List<CoContratoIpsAnexo> getObjetoFilter4() {
        return objetoFilter4;
    }

    public void setObjetoFilter4(List<CoContratoIpsAnexo> objetoFilter4) {
        this.objetoFilter4 = objetoFilter4;
    }

    public List<CoContratoIpsCobertura> getObjetoFilter5() {
        return objetoFilter5;
    }

    public void setObjetoFilter5(List<CoContratoIpsCobertura> objetoFilter5) {
        this.objetoFilter5 = objetoFilter5;
    }

    public HistDescarga getObjetoDescarga() {
        return objetoDescarga;
    }

    
    public void setObjetoDescarga(HistDescarga objetoDescarga) {
        this.objetoDescarga = objetoDescarga;
    }

    public List<HistDescarga> getListaDescargas() {
        return listaDescargas;
    }

    public void setListaDescargas(List<HistDescarga> listaDescargas) {
        this.listaDescargas = listaDescargas;
    }
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getcontratoIpsServicio().Accion(this);
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getcontratoIpsServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void verServiciosDetalle(int _id) {
        setObjeto(new CoContratoIps());
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_1);
        getcontratoIpsServicio().Accion(this);
        if (this.objeto.getCoContratosIpsDetalleList() != null && this.objeto.getCoContratosIpsDetalleList().size() > 0) {
            RequestContext.getCurrentInstance().update("frmVerServiciosDetalle");
            RequestContext.getCurrentInstance().execute("PF('dialogoVerServiciosDetalle').show()");
        } else {
            addMensaje("No hay información de los detalle servicios");
        }
        procesoFinal();
    }

    public void verServicios(int _id) {
        setObjeto(new CoContratoIps());
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_2);
        getcontratoIpsServicio().Accion(this);
        if (this.objeto.getCoContratoIpsServicioHabilitadoList() != null && this.objeto.getCoContratoIpsServicioHabilitadoList().size() > 0) {
            RequestContext.getCurrentInstance().update("frmVerServicios");
            RequestContext.getCurrentInstance().execute("PF('dialogoVerServicios').show()");
        } else {
            addMensaje("No hay información de los servicios");
        }
        procesoFinal();
    }

    public void verCobertura(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_3);
        getcontratoIpsServicio().Accion(this);
        if (this.objeto.getCoContratoIpsCoberturaList() != null && this.objeto.getCoContratoIpsCoberturaList().size() > 0) {
            RequestContext.getCurrentInstance().update("frmVerCobertura");
            RequestContext.getCurrentInstance().execute("PF('dialogoVerCobertura').show()");
        } else {
            addMensaje("No hay información de cobertura");
        }
        procesoFinal();
    }

    public void verIPS(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_4);
        getcontratoIpsServicio().Accion(this);
        if (this.objeto.getIpsSede() != null && this.objeto.getIpsSede().getIdIps() != null && this.objeto.getIpsSede().getIdIps().getNit() != null) {
            RequestContext.getCurrentInstance().update("frmVerIPS");
            RequestContext.getCurrentInstance().execute("PF('dialogoVerIPS').show()");
        } else {
            addMensaje("No hay información de la IPS");
        }
        procesoFinal();
    }

    public void verArchivosAnexos(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_5);
        getcontratoIpsServicio().Accion(this);
        if (this.objeto.getCoContratoIpsAnexoList() != null && this.objeto.getCoContratoIpsAnexoList().size() > 0) {
            RequestContext.getCurrentInstance().update("frmVerArchivosAnexos");
            RequestContext.getCurrentInstance().execute("PF('dialogoVerArchivosAnexos').show()");
        } else {
            addMensaje("No hay información archivos anexos");
        } 
        procesoFinal();
    }

    public void verCoberturaMunicipios(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_6);
        getcontratoIpsServicio().Accion(this);
        if (this.objeto.getCoContratoIpsCoberturaList() != null && this.objeto.getCoContratoIpsCoberturaList().size() > 0) {
            RequestContext.getCurrentInstance().update("frmVerMunicipios");
            RequestContext.getCurrentInstance().execute("PF('dialogoVerCoberturaMunicipios').show()");
        } else {
            addMensaje("No hay información cobertura por municipios");
        }
        procesoFinal();
    }
    
    public void extraer() {
        super.setAccion(Url.ACCION_ADICIONAL_9);
        getcontratoIpsServicio().Accion(this);
        verExtraer();
    }

    public void verExtraer() {
        super.setAccion(ACCION_ADICIONAL_8);
        getcontratoIpsServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmExtracciones");
        RequestContext.getCurrentInstance().execute("PF('dialogoExtracciones').show()");
        procesoFinal();
    }
    
    public void cancelarExtraer(HistDescarga descarga) {
        setObjetoDescarga(descarga);
        getObjetoDescarga().setEstado(3);
        super.setAccion(ACCION_ADICIONAL_10);
        getcontratoIpsServicio().Accion(this);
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
    
    public void crear() {
        super.setAccion(ACCION_CREAR);
        getcontratoIpsServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getcontratoIpsServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getcontratoIpsServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getcontratoIpsServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getcontratoIpsServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmContrato");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();
    }

}