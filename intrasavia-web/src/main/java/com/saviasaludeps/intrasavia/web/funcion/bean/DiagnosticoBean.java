/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.funcion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.integra.funcion.Diagnostico;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import com.saviasaludeps.intrasavia.web.funcion.servicio.DiagnosticoServicioIface;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author Jaime Andres Olarte
 */
@ManagedBean
@ViewScoped
public class DiagnosticoBean extends Url {
        
    private DiagnosticoServicioIface diagnosticoServicio;
    private Diagnostico objeto;
    private List<Diagnostico> registros;
    private LazyDataModel<Diagnostico> lazyDiagnosticos;
    private String mensaje;

    public DiagnosticoBean() {
        this.objeto = new Diagnostico();
        Modulo mod = super.validarModulo(Modulo.ID_MODULOS);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            lazyDiagnosticos = new LazyDataModel<Diagnostico>() {

                private List<Diagnostico> diagnosticos;

                @Override
                public List<Diagnostico> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    listar();
                    diagnosticos = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return diagnosticos;
                }

                @Override
                public Object getRowKey(Diagnostico diagnostico) {
                    return diagnostico.getCodigoCIE4();
                }

                @Override
                public Diagnostico getRowData(String codigoCie4) {
                    Integer id = Integer.valueOf(codigoCie4);
                    for (Diagnostico diag : diagnosticos) {
                        if (id.equals(diag.getCodigoCIE4())) {
                            return diag;
                        }
                    }
                    return null;
                }

            };
        }
    }
    
    @PostConstruct
    public void postConstruct() {
        objeto = new Diagnostico();
//        listar();
    }
    
    public void listar() {
        
//        registros = new ArrayList<>();
        super.setAccion(Url.ACCION_LISTAR);
        getDiagnosticoServicio().Accion(this);
//        procesoFinal();
//        return registros;
    }
    
    public void editar(Diagnostico diagnostico) {
        setObjeto(diagnostico);
        RequestContext.getCurrentInstance().update("dlgEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show();");
    }
    
    public void actualizar() {
        super.setAccion(Url.ACCION_EDITAR);
        getDiagnosticoServicio().Accion(this);
        procesoFinal();
    }

    public DiagnosticoServicioIface getDiagnosticoServicio() {
        return diagnosticoServicio;
    }

    public void setDiagnosticoServicio(DiagnosticoServicioIface diagnosticoServicio) {
        this.diagnosticoServicio = diagnosticoServicio;
    }

    public Diagnostico getObjeto() {
        return objeto;
    }

    public void setObjeto(Diagnostico objeto) {
        this.objeto = objeto;
    }

    public List<Diagnostico> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Diagnostico> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Diagnostico> getLazyDiagnosticos() {
        return lazyDiagnosticos;
    }

    public void setLazyDiagnosticos(LazyDataModel<Diagnostico> lazyDiagnosticos) {
        this.lazyDiagnosticos = lazyDiagnosticos;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
    
    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                    break;
                case Url.ACCION_EDITAR:
                    RequestContext.getCurrentInstance().update("frmDiagnostico");
                    RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
                    break;
                case Url.ACCION_BORRAR:
                    break;
                case Url.ACCION_LISTAR:                    
                    break;
                case Url.ACCION_ADICIONAL_1:
                    switch (getDoAccion()) {
                        case Url.ACCION_LISTAR:
                            break;
                        case Url.ACCION_BORRAR:
                            break;
                        case Url.ACCION_GUARDAR:
                            break;
                        case Url.ACCION_VER:                           
                            break;
                    }
                    break;
            }

        }
        generarMensajes();
    }
    
    
}
