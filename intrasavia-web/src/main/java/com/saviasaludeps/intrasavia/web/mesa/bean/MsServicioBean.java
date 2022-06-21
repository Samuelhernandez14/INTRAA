/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.mesa.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.mesa.MsServicio;
import com.saviasaludeps.intrasavia.web.mesa.servicio.MsServicioServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import org.primefaces.PrimeFaces;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author sgiraldov
 */
public class MsServicioBean extends Url {
    
    private MsServicioServicioIface msServicioServicio;
    private MsServicio objeto;
    private List<MsServicio> registros;
    private LazyDataModel<MsServicio> lazyServicios;

    public MsServicioBean() {
        this.objeto = new MsServicio();
        Modulo _mod = super.validarModulo(Modulo.ID_MS_CATEGORIA);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(_mod);
            lazyServicios = new LazyDataModel<MsServicio>() {
                
                private List<MsServicio> lista;
                
                @Override
                public List<MsServicio> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, FilterMeta> filtros) {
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
                public Object getRowKey(MsServicio objeto) {
                    return objeto.getId();
                }
                
                @Override
                public MsServicio getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (MsServicio objeto : lista) {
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
        getMsServicioServicio().cargaInicial(this);
        listar();
    }

    public MsServicioServicioIface getMsServicioServicio() {
        return msServicioServicio;
    }

    public void setMsServicioServicio(MsServicioServicioIface msServicioServicio) {
        this.msServicioServicio = msServicioServicio;
    }

    public MsServicio getObjeto() {
        return objeto;
    }

    public void setObjeto(MsServicio objeto) {
        this.objeto = objeto;
    }

    public List<MsServicio> getRegistros() {
        return registros;
    }

    public void setRegistros(List<MsServicio> registros) {
        this.registros = registros;
    }

    public LazyDataModel<MsServicio> getLazyCategorias() {
        return lazyServicios;
    }

    public void setLazyCategorias(LazyDataModel<MsServicio> lazyServicios) {
        this.lazyServicios = lazyServicios;
    }
    
    public void refrescar() {
        listar();        
    }
    
    public void listar() {
        super.setAccion(ACCION_LISTAR);
        getMsServicioServicio().Accion(this);
        procesoFinal();
    }
    
    public void ver(int id) {
        setObjeto(new MsServicio(id));
        super.setAccion(ACCION_VER);
        getMsServicioServicio().Accion(this);
        procesoFinal();
    }
    
    public void crear() {
        super.setAccion(ACCION_CREAR);
        getMsServicioServicio().Accion(this);
        procesoFinal();
    }
    
    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getMsServicioServicio().Accion(this);
        procesoFinal();
    }
    
    public void editar(int id) {
        setObjeto(new MsServicio(id));
        super.setAccion(ACCION_EDITAR);
        getMsServicioServicio().Accion(this);
        procesoFinal();
    }
    
    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getMsServicioServicio().Accion(this);
        procesoFinal();
    }
    
    public void borrar(int id) {
        setObjeto(new MsServicio(id));
        super.setAccion(ACCION_BORRAR);
        getMsServicioServicio().Accion(this);
        procesoFinal();
    }
    
    public void procesoFinal() {
        if (!super.isError()) {
            switch(getAccion()) {
                case ACCION_LISTAR:
                    PrimeFaces.current().ajax().update("frmServicios");
                    break;
                case ACCION_CREAR:
                    PrimeFaces.current().ajax().update("frmCrear");
                    PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
                    break;
                case ACCION_GUARDAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmServicios");
                    PrimeFaces.current().executeScript("PF('dialogoCrear').hide()");
                    break;
                case ACCION_EDITAR:
                    PrimeFaces.current().ajax().update("frmEditar");
                    PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
                    break;
                case ACCION_MODIFICAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmServicios");
                    PrimeFaces.current().executeScript("PF('dialogoEditar').hide()");
                    break;
                case ACCION_BORRAR:
                    PrimeFaces.current().ajax().update("frmServicios");
                    break;
            }
        } else {
            generarMensajes();
        }
    }
    
}
