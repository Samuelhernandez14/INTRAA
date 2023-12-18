/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.historico.CmCuentaMedica;
import com.saviasaludeps.intrasavia.dominio.historico.CmCuentaMedicaDetalle;
import com.saviasaludeps.intrasavia.dominio.historico.CmRespuestaGlosa;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.web.historico.servicio.CuentaMedicaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.Util;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.PrimeFaces;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

/**
 *
 * @author Fabian Coronel
 */
@ManagedBean
@ViewScoped
public class CuentaMedicaBean extends Url {

    private CuentaMedicaServicioIface vendedorServicio;
    private CmCuentaMedica objeto;
    private List<CmCuentaMedicaDetalle> objetoFilter;
    private List<CmRespuestaGlosa> objetoFilter2;
    private List<CmCuentaMedica> registros;
    private LazyDataModel<CmCuentaMedica> lazyCuentaMedica;
    private List<Contrato> listaContratos;
    private HashMap<Integer, Contrato> hashContratos;
    private List<Area> listaAreas;
    private HashMap<Integer, Area> hashAreas;
    private List<Proveedor> listaProveedores;
    private HashMap<Integer, Proveedor> hashProveedores;
    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;
    private boolean filtroXConciliacion= false;

    public CuentaMedicaBean() {
        this.objeto = new CmCuentaMedica();
        Modulo mod = super.validarModulo(Modulo.ID_CUENTAS_MEDICAS);
        Calendar cal = Calendar.getInstance();
        Calendar calIni = (Calendar)cal.clone();
        calIni.set(cal.get(Calendar.YEAR) - 1, cal.get(Calendar.MONTH), 1, 00, 00, 00);
        Calendar calFin = (Calendar)cal.clone();
        calFin.set(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH)+1, cal.get(Calendar.DAY_OF_MONTH), 23, 59, 59);
        calFin.add(Calendar.MONTH, -1);
        super.getParamConsulta().setParametroConsulta1(calIni.getTime());
        super.getParamConsulta().setParametroConsulta2(calFin.getTime());
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyCuentaMedica = new LazyDataModel<CmCuentaMedica>() {

                private List<CmCuentaMedica> vendedores;
                
                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<CmCuentaMedica> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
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
                public String getRowKey(CmCuentaMedica vendedor) {
                    return vendedor.getId().toString();
                }

                @Override
                public CmCuentaMedica getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (CmCuentaMedica vendedor : vendedores) {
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
        getCuentaMedicaServicio().cargaInial(this);
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
        Util.mostrarAdvertencias("frmCuentaMedicas");
    }

    public CmCuentaMedica getObjeto() {
        return objeto;
    }

    public void setObjeto(CmCuentaMedica objeto) {
        this.objeto = objeto;
    }

    public List<CmCuentaMedica> getRegistros() {
        return registros;
    }

    public void setRegistros(List<CmCuentaMedica> registros) {
        this.registros = registros;
    }

    public LazyDataModel<CmCuentaMedica> getLazyCuentaMedica() {
        return lazyCuentaMedica;
    }

    public void setLazyCuentaMedica(LazyDataModel<CmCuentaMedica> lazyCuentaMedica) {
        this.lazyCuentaMedica = lazyCuentaMedica;
    }

    public CuentaMedicaServicioIface getVendedorServicio() {
        return vendedorServicio;
    }

    public void setVendedorServicio(CuentaMedicaServicioIface vendedorServicio) {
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

    public CuentaMedicaServicioIface getCuentaMedicaServicio() {
        return vendedorServicio;
    }

    public void setCuentaMedicaServicio(CuentaMedicaServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public boolean isFiltroXConciliacion() {
        return filtroXConciliacion;
    }

    public void setFiltroXConciliacion(boolean filtroXConciliacion) {
        this.filtroXConciliacion = filtroXConciliacion;
    }
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getCuentaMedicaServicio().Accion(this);
    }

    public List<CmCuentaMedicaDetalle> getObjetoFilter() {
        return objetoFilter;
    }

    public void setObjetoFilter(List<CmCuentaMedicaDetalle> objetoFilter) {
        this.objetoFilter = objetoFilter;
    }

    public List<CmRespuestaGlosa> getObjetoFilter2() {
        return objetoFilter2;
    }

    public void setObjetoFilter2(List<CmRespuestaGlosa> objetoFilter2) {
        this.objetoFilter2 = objetoFilter2;
    }
    
    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getCuentaMedicaServicio().Accion(this);
        if(this.objeto.getCmCuentasMedicasDetallesList() != null && this.objeto.getCmCuentasMedicasDetallesList().size() > 0) {
            PrimeFaces.current().ajax().update("frmVer");
            PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        }else{
            addMensaje("No hay detalle de la cuenta medica");
        }
        procesoFinal();
    }
    
    public void verRespuesta(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_1);
        getCuentaMedicaServicio().Accion(this);
        if(this.objeto.getCmRespuestasGlosasList() != null && this.objeto.getCmRespuestasGlosasList().size() > 0) {
            PrimeFaces.current().ajax().update("frmVerGlosas");
            PrimeFaces.current().executeScript("PF('dialogoVerGlosas').show()");
        }else{
            addMensaje("No hay respuestas a glosa");
        }
        procesoFinal();
    }
    

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getCuentaMedicaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmCrear:panelCrear");
        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getCuentaMedicaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getCuentaMedicaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmEditar:panelEditar");
        PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getCuentaMedicaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getCuentaMedicaServicio().Accion(this);
        procesoFinal();
    }
    
    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    PrimeFaces.current().ajax().update("frmCuentaMedicas");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();
    }

}
