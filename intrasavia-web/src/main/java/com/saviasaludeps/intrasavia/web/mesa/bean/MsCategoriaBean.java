/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.mesa.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.mesa.MsCategoria;
import com.saviasaludeps.intrasavia.web.mesa.servicio.MsCategoriaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_BORRAR;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_CREAR;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_EDITAR;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_GUARDAR;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_LISTAR;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_MODIFICAR;
import static com.saviasaludeps.intrasavia.web.utilidades.Url.ACCION_VER;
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
public class MsCategoriaBean extends Url {
    
    private MsCategoriaServicioIface msCategoriaServicio;
    private MsCategoria objeto;
    private List<MsCategoria> registros;
    private LazyDataModel<MsCategoria> lazyCategorias;

    public MsCategoriaBean() {
        this.objeto = new MsCategoria();
        Modulo _mod = super.validarModulo(Modulo.ID_MS_CATEGORIA);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(_mod);
            lazyCategorias = new LazyDataModel<MsCategoria>() {
                
                private List<MsCategoria> lista;
                
                @Override
                public List<MsCategoria> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, FilterMeta> filtros) {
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
                public Object getRowKey(MsCategoria objeto) {
                    return objeto.getId();
                }
                
                @Override
                public MsCategoria getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (MsCategoria objeto : lista) {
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
        getMsCategoriaServicio().cargaInicial(this);
        listar();
    }

    public MsCategoriaServicioIface getMsCategoriaServicio() {
        return msCategoriaServicio;
    }

    public void setMsCategoriaServicio(MsCategoriaServicioIface msCategoriaServicio) {
        this.msCategoriaServicio = msCategoriaServicio;
    }

    public MsCategoria getObjeto() {
        return objeto;
    }

    public void setObjeto(MsCategoria objeto) {
        this.objeto = objeto;
    }

    public List<MsCategoria> getRegistros() {
        return registros;
    }

    public void setRegistros(List<MsCategoria> registros) {
        this.registros = registros;
    }

    public LazyDataModel<MsCategoria> getLazyCategorias() {
        return lazyCategorias;
    }

    public void setLazyCategorias(LazyDataModel<MsCategoria> lazyCategorias) {
        this.lazyCategorias = lazyCategorias;
    }
    
    public void refrescar() {
        listar();        
    }
    
    public void listar() {
        super.setAccion(ACCION_LISTAR);
        getMsCategoriaServicio().Accion(this);
        procesoFinal();
    }
    
    public void ver(int id) {
        setObjeto(new MsCategoria(id));
        super.setAccion(ACCION_VER);
        getMsCategoriaServicio().Accion(this);
        procesoFinal();
    }
    
    public void crear() {
        super.setAccion(ACCION_CREAR);
        getMsCategoriaServicio().Accion(this);
        procesoFinal();
    }
    
    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getMsCategoriaServicio().Accion(this);
        procesoFinal();
    }
    
    public void editar(int id) {
        setObjeto(new MsCategoria(id));
        super.setAccion(ACCION_EDITAR);
        getMsCategoriaServicio().Accion(this);
        procesoFinal();
    }
    
    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getMsCategoriaServicio().Accion(this);
        procesoFinal();
    }
    
    public void borrar(int id) {
        setObjeto(new MsCategoria(id));
        super.setAccion(ACCION_BORRAR);
        getMsCategoriaServicio().Accion(this);
        procesoFinal();
    }
    
    public void procesoFinal() {
        if (!super.isError()) {
            switch(getAccion()) {
                case ACCION_LISTAR:
                    PrimeFaces.current().ajax().update("frmCategorias");
                    break;
                case ACCION_CREAR:
                    PrimeFaces.current().ajax().update("frmCrear");
                    PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
                    break;
                case ACCION_GUARDAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmCategorias");
                    PrimeFaces.current().executeScript("PF('dialogoCrear').hide()");
                    break;
                case ACCION_EDITAR:
                    PrimeFaces.current().ajax().update("frmEditar");
                    PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
                    break;
                case ACCION_MODIFICAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmCategorias");
                    PrimeFaces.current().executeScript("PF('dialogoEditar').hide()");
                    break;
                case ACCION_BORRAR:
                    PrimeFaces.current().ajax().update("frmCategorias");
                    break;
            }
        } else {
            generarMensajes();
        }
    }
    
    
    
}
