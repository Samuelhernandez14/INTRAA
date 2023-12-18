/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresEvaluacionComplementario;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresEvaluacionDispositivo;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresEvaluacionMedicamento;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresEvaluacionNutricional;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresEvaluacionProcedimiento;
import com.saviasaludeps.intrasavia.dominio.historico.CtMipresPrescripcionObj;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.web.historico.servicio.MipresServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.Util;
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
public class MipresBean extends Url {

    private MipresServicioIface vendedorServicio;
    private CtMipresPrescripcionObj objeto;
    private List<CtMipresPrescripcionObj> registros;
    private LazyDataModel<CtMipresPrescripcionObj> lazyMipres;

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
    private List<CtMipresEvaluacionProcedimiento> objetoFilter;
    private List<CtMipresEvaluacionMedicamento> objetoFilter2;
    private List<CtMipresEvaluacionDispositivo> objetoFilter3;
    private List<CtMipresEvaluacionNutricional> objetoFilter4;
    private List<CtMipresEvaluacionComplementario> objetoFilter5;

    public MipresBean() {
        this.objeto = new CtMipresPrescripcionObj();
        Modulo mod = super.validarModulo(Modulo.ID_MIPRES);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyMipres = new LazyDataModel<CtMipresPrescripcionObj>() {

                private List<CtMipresPrescripcionObj> vendedores;
                
                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<CtMipresPrescripcionObj> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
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
                public String getRowKey(CtMipresPrescripcionObj vendedor) {
                    return vendedor.getId().toString();
                }

                @Override
                public CtMipresPrescripcionObj getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (CtMipresPrescripcionObj vendedor : vendedores) {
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
        getMipresServicio().cargaInial(this);
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
        Util.mostrarAdvertencias("frmMipress");
    }

    public CtMipresPrescripcionObj getObjeto() {
        return objeto;
    }

    public void setObjeto(CtMipresPrescripcionObj objeto) {
        this.objeto = objeto;
    }

    public List<CtMipresPrescripcionObj> getRegistros() {
        return registros;
    }

    public void setRegistros(List<CtMipresPrescripcionObj> registros) {
        this.registros = registros;
    }

    public LazyDataModel<CtMipresPrescripcionObj> getLazyMipres() {
        return lazyMipres;
    }

    public void setLazyMipres(LazyDataModel<CtMipresPrescripcionObj> lazyMipres) {
        this.lazyMipres = lazyMipres;
    }

    public MipresServicioIface getVendedorServicio() {
        return vendedorServicio;
    }

    public void setVendedorServicio(MipresServicioIface vendedorServicio) {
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

    public MipresServicioIface getMipresServicio() {
        return vendedorServicio;
    }

    public void setMipresServicio(MipresServicioIface vendedorServicio) {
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

    public List<CtMipresEvaluacionProcedimiento> getObjetoFilter() {
        return objetoFilter;
    }

    public void setObjetoFilter(List<CtMipresEvaluacionProcedimiento> objetoFilter) {
        this.objetoFilter = objetoFilter;
    }

    public List<CtMipresEvaluacionMedicamento> getObjetoFilter2() {
        return objetoFilter2;
    }

    public void setObjetoFilter2(List<CtMipresEvaluacionMedicamento> objetoFilter2) {
        this.objetoFilter2 = objetoFilter2;
    }

    public List<CtMipresEvaluacionDispositivo> getObjetoFilter3() {
        return objetoFilter3;
    }

    public void setObjetoFilter3(List<CtMipresEvaluacionDispositivo> objetoFilter3) {
        this.objetoFilter3 = objetoFilter3;
    }

    public List<CtMipresEvaluacionNutricional> getObjetoFilter4() {
        return objetoFilter4;
    }

    public void setObjetoFilter4(List<CtMipresEvaluacionNutricional> objetoFilter4) {
        this.objetoFilter4 = objetoFilter4;
    }

    public List<CtMipresEvaluacionComplementario> getObjetoFilter5() {
        return objetoFilter5;
    }

    public void setObjetoFilter5(List<CtMipresEvaluacionComplementario> objetoFilter5) {
        this.objetoFilter5 = objetoFilter5;
    }
    
    public String getTipoGenero(String id) {
        try {
            return hashTiposGenero.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public String getTipoDocumento(String id) {
        try {
            return hashTiposDocumento.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getMipresServicio().Accion(this);
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getMipresServicio().Accion(this);
        if(getObjeto().getTecnologica().equals("Nutricionales")) {
            PrimeFaces.current().ajax().update("frmVerNutricionales");
            PrimeFaces.current().executeScript("PF('dialogoVerNutricionales').show()");
        } else if (getObjeto().getTecnologica().equals("Dispositivos")) {
            PrimeFaces.current().ajax().update("frmVerDispositivos");
            PrimeFaces.current().executeScript("PF('dialogoVerDispositivos').show()");
        } else if (getObjeto().getTecnologica().equals("Medicamentos")) {
            PrimeFaces.current().ajax().update("frmVerMedicamentos");
            PrimeFaces.current().executeScript("PF('dialogoVerMedicamentos').show()");
        } else if (getObjeto().getTecnologica().equals("Procedimientos")) {
            PrimeFaces.current().ajax().update("frmVer");
            PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        } else if (getObjeto().getTecnologica().equals("Complementarios")) {
            PrimeFaces.current().ajax().update("frmVerComplementarios");
            PrimeFaces.current().executeScript("PF('dialogoVerComplementarios').show()");
        }else {
            PrimeFaces.current().ajax().update("frmVer");
            PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        }
        procesoFinal();
    }

    public void verPlan(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getMipresServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmVerPlan");
        PrimeFaces.current().executeScript("PF('dialogoVerPlan').show()");
        procesoFinal();
    }

    public void verPortabilidades(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getMipresServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmVerPortabilidades");
        PrimeFaces.current().executeScript("PF('dialogoVerPortabilidades').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getMipresServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmCrear:panelCrear");
        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getMipresServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getMipresServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmEditar:panelEditar");
        PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getMipresServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getMipresServicio().Accion(this);
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    PrimeFaces.current().ajax().update("frmMipress");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();
    }

}
