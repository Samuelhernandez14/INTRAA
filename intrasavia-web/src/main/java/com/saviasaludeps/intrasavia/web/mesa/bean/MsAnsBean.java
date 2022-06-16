/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.mesa.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.mesa.MsAns;
import com.saviasaludeps.intrasavia.web.mesa.servicio.MsAnsServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.PrimeFaces;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author sgiraldov
 */
@ManagedBean
@ViewScoped
public class MsAnsBean extends Url {
    
    private MsAnsServicioIface msAnsServicio;
    private MsAns objeto;
    private List<MsAns> registros;
    private LazyDataModel<MsAns> lazyAns;
    
    //Maestros
    private List<GnMaestro> listaMaeGrupos;
    private List<GnMaestro> listaMaeSubgrupos;
    private List<GnMaestro> listaMaeTipoTikets;
    private List<GnMaestro> listaMaePrioridades;

    public MsAnsBean() {
        this.objeto = new MsAns();
        Modulo _mod = super.validarModulo(Modulo.ID_MS_ANS);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(_mod);
            lazyAns = new LazyDataModel<MsAns>() {
                
                private List<MsAns> lista;
                
                @Override
                public List<MsAns> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    lista = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return lista;
                }
                
                @Override
                public Object getRowKey(MsAns objeto) {
                    return objeto.getId();
                }
                
                @Override
                public MsAns getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (MsAns objeto : lista) {
                        if (id.equals(objeto.getId())) {
                            return objeto;
                        }
                    }
                    return null;
                }
            };
        }
        
    }
    
    @PostConstruct
    public void postConstruct() {
        getMsAnsServicio().cargaInicial(this);
        listar();
    }

    public MsAnsServicioIface getMsAnsServicio() {
        return msAnsServicio;
    }

    public void setMsAnsServicio(MsAnsServicioIface msAnsServicio) {
        this.msAnsServicio = msAnsServicio;
    }

    public MsAns getObjeto() {
        return objeto;
    }

    public void setObjeto(MsAns objeto) {
        this.objeto = objeto;
    }

    public List<MsAns> getRegistros() {
        return registros;
    }

    public void setRegistros(List<MsAns> registros) {
        this.registros = registros;
    }

    public LazyDataModel<MsAns> getLazyAns() {
        return lazyAns;
    }

    public void setLazyAns(LazyDataModel<MsAns> lazyAns) {
        this.lazyAns = lazyAns;
    }

    public List<GnMaestro> getListaMaeGrupos() {
        return listaMaeGrupos;
    }

    public void setListaMaeGrupos(List<GnMaestro> listaMaeGrupos) {
        this.listaMaeGrupos = listaMaeGrupos;
    }

    public List<GnMaestro> getListaMaeSubgrupos() {
        return listaMaeSubgrupos;
    }

    public void setListaMaeSubgrupos(List<GnMaestro> listaMaeSubgrupos) {
        this.listaMaeSubgrupos = listaMaeSubgrupos;
    }

    public List<GnMaestro> getListaMaeTipoTikets() {
        return listaMaeTipoTikets;
    }

    public void setListaMaeTipoTikets(List<GnMaestro> listaMaeTipoTikets) {
        this.listaMaeTipoTikets = listaMaeTipoTikets;
    }

    public List<GnMaestro> getListaMaePrioridades() {
        return listaMaePrioridades;
    }

    public void setListaMaePrioridades(List<GnMaestro> listaMaePrioridades) {
        this.listaMaePrioridades = listaMaePrioridades;
    }
    
    public void refrescar() {
        listar();        
    }
    
    public void listar() {
        super.setAccion(ACCION_LISTAR);
        getMsAnsServicio().Accion(this);
        procesoFinal();
    }
    
    public void ver(int id) {
        setObjeto(new MsAns(id));
        super.setAccion(ACCION_VER);
        getMsAnsServicio().Accion(this);
        procesoFinal();
    }
    
    public void crear() {
        super.setAccion(ACCION_CREAR);
        getMsAnsServicio().Accion(this);
        procesoFinal();
    }
    
    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getMsAnsServicio().Accion(this);
        procesoFinal();
    }
    
    public void editar(int id) {
        setObjeto(new MsAns(id));
        super.setAccion(ACCION_EDITAR);
        getMsAnsServicio().Accion(this);
        procesoFinal();
    }
    
    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getMsAnsServicio().Accion(this);
        procesoFinal();
    }
    
    public void borrar(int id) {
        setObjeto(new MsAns(id));
        super.setAccion(ACCION_BORRAR);
        getMsAnsServicio().Accion(this);
        procesoFinal();
    }
    
    public void procesoFinal() {
        if (!super.isError()) {
            switch(getAccion()) {
                case ACCION_LISTAR:
                    PrimeFaces.current().ajax().update("frmAns");
                    break;
                case ACCION_CREAR:
                    PrimeFaces.current().ajax().update("frmCrear");
                    PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
                    break;
                case ACCION_GUARDAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmAns");
                    PrimeFaces.current().executeScript("PF('dialogoCrear').hide()");
                    break;
                case ACCION_EDITAR:
                    PrimeFaces.current().ajax().update("frmEditar");
                    PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
                    break;
                case ACCION_MODIFICAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmAns");
                    PrimeFaces.current().executeScript("PF('dialogoEditar').hide()");
                    break;
                case ACCION_BORRAR:
                    PrimeFaces.current().ajax().update("frmAns");
                    break;
            }
        } else {
            generarMensajes();
        }
    }
    
}
