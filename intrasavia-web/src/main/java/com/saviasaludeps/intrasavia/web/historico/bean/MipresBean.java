/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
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
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.Util;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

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
    private List<Maestro> listaTiposDocumento;
    private HashMap<String, Maestro> hashTiposDocumento;
    private List<Maestro> listaTiposGenero;
    private HashMap<String, Maestro> hashTiposGenero;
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
                public List<CtMipresPrescripcionObj> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(CtMipresPrescripcionObj vendedor) {
                    return vendedor.getId();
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
            RequestContext.getCurrentInstance().update("frmVerNutricionales");
            RequestContext.getCurrentInstance().execute("PF('dialogoVerNutricionales').show()");
        } else if (getObjeto().getTecnologica().equals("Dispositivos")) {
            RequestContext.getCurrentInstance().update("frmVerDispositivos");
            RequestContext.getCurrentInstance().execute("PF('dialogoVerDispositivos').show()");
        } else if (getObjeto().getTecnologica().equals("Medicamentos")) {
            RequestContext.getCurrentInstance().update("frmVerMedicamentos");
            RequestContext.getCurrentInstance().execute("PF('dialogoVerMedicamentos').show()");
        } else if (getObjeto().getTecnologica().equals("Procedimientos")) {
            RequestContext.getCurrentInstance().update("frmVer");
            RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        } else if (getObjeto().getTecnologica().equals("Complementarios")) {
            RequestContext.getCurrentInstance().update("frmVerComplementarios");
            RequestContext.getCurrentInstance().execute("PF('dialogoVerComplementarios').show()");
        }else {
            RequestContext.getCurrentInstance().update("frmVer");
            RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        }
        procesoFinal();
    }

    public void verPlan(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getMipresServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVerPlan");
        RequestContext.getCurrentInstance().execute("PF('dialogoVerPlan').show()");
        procesoFinal();
    }

    public void verPortabilidades(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getMipresServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVerPortabilidades");
        RequestContext.getCurrentInstance().execute("PF('dialogoVerPortabilidades').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getMipresServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getMipresServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getMipresServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getMipresServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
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
                    RequestContext.getCurrentInstance().update("frmMipress");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }

        }
        generarMensajes();
    }

}
