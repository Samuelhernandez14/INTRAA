/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.bean;


import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.historico.AfAfiliadoAnexo;

import com.saviasaludeps.intrasavia.dominio.historico.Contrato;
import com.saviasaludeps.intrasavia.web.historico.servicio.RelacionContratoServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.Util;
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
public class RelacionContratoBean extends Url {
    
    private RelacionContratoServicioIface relacionContratoServicio;
    private Contrato objeto;

   
    private List<Contrato> registros;
    private List<AfAfiliadoAnexo> objetoFilter;
    private LazyDataModel<Contrato> lazyAfiliado;

   
           
    public RelacionContratoBean() {
        this.objeto = new Contrato();
        Modulo mod = super.validarModulo(Modulo.ID_RELACION_CONTRATOS);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyAfiliado = new LazyDataModel<Contrato>() {

                private List<Contrato> contratos;
                
                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<Contrato> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    contratos = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return contratos;
                }

                @Override
                public String getRowKey(Contrato contrato) {
                    return contrato.getId().toString();
                }

                @Override
                public Contrato getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (Contrato contrato : contratos) {
                        if (id.equals(contrato.getId())) {
                            return contrato;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
        Util.mostrarAdvertencias("frmRelacionContratos");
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

    public LazyDataModel<Contrato> getLazyAfiliado() {
        return lazyAfiliado;
    }

    public void setLazyAfiliado(LazyDataModel<Contrato> lazyAfiliado) {
        this.lazyAfiliado = lazyAfiliado;
    }


    public RelacionContratoServicioIface getRelacionContratoServicio() {
        return relacionContratoServicio;
    }

    public void setRelacionContratoServicio(RelacionContratoServicioIface relacionContratoServicio) {
        this.relacionContratoServicio = relacionContratoServicio;
    }

    public List<AfAfiliadoAnexo> getObjetoFilter() {
        return objetoFilter;
    }

    public void setObjetoFilter(List<AfAfiliadoAnexo> objetoFilter) {
        this.objetoFilter = objetoFilter;
    }
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getRelacionContratoServicio().Accion(this);
    }  

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                case Url.ACCION_LISTAR:
                    PrimeFaces.current().ajax().update("frmRelacionContratos");
                    break;
            }

        }
        generarMensajes();
    }

}
