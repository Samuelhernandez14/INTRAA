/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.interno.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.interno.SomosUsuario;
import com.saviasaludeps.intrasavia.web.interno.servicio.SomosUsuarioServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.util.Map;
import org.primefaces.PrimeFaces;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class SomosUsuarioBean extends Url {

    private SomosUsuarioServicioIface somosUsuarioServicio;
    private SomosUsuario objeto;
    private List<SomosUsuario> registros;
    private LazyDataModel<SomosUsuario> lazySomosUsuario;
    
    private List<String> listaTiposDocumento = new ArrayList();
    private List<String> listaTiposUsuario = new ArrayList();

    public SomosUsuarioBean() {
        this.objeto = new SomosUsuario();
        Modulo _mod = super.validarModulo(Modulo.ID_SOMOS_USUARIO);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(_mod);
            lazySomosUsuario = new LazyDataModel<SomosUsuario>() {

                private List<SomosUsuario> lista;

                @Override
                public List<SomosUsuario> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, FilterMeta> filtros) {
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
                public Object getRowKey(SomosUsuario objeto) {
                    return objeto.getId();
                }

                @Override
                public SomosUsuario getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (SomosUsuario objeto : lista) {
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
        getSomosUsuarioServicio().cargaInicial(this);
        listar();
    }

    public SomosUsuario getObjeto() {
        return objeto;
    }

    public void setObjeto(SomosUsuario objeto) {
        this.objeto = objeto;
    }

    public List<SomosUsuario> getRegistros() {
        return registros;
    }

    public void setRegistros(List<SomosUsuario> registros) {
        this.registros = registros;
    }

    public LazyDataModel<SomosUsuario> getLazySomosUsuario() {
        return lazySomosUsuario;
    }

    public void setLazySomosUsuario(LazyDataModel<SomosUsuario> lazySomosUsuario) {
        this.lazySomosUsuario = lazySomosUsuario;
    }

    public List<String> getListaTiposDocumento() {
        return listaTiposDocumento;
    }

    public void setListaTiposDocumento(List<String> listaTiposDocumento) {
        this.listaTiposDocumento = listaTiposDocumento;
    }

    public List<String> getListaTiposUsuario() {
        return listaTiposUsuario;
    }

    public void setListaTiposUsuario(List<String> listaTiposUsuario) {
        this.listaTiposUsuario = listaTiposUsuario;
    }

    public SomosUsuarioServicioIface getSomosUsuarioServicio() {
        return somosUsuarioServicio;
    }

    public void setSomosUsuarioServicio(SomosUsuarioServicioIface somosUsuarioServicio) {
        this.somosUsuarioServicio = somosUsuarioServicio;
    }

    public void listar() {
        super.setAccion(ACCION_LISTAR);
        procesoFinal();
    }

    public void ver(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_VER);
        getSomosUsuarioServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmVer:panelVer");
        PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void verOperaciones(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_ADICIONAL_1);
        getSomosUsuarioServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmVerOperaciones");
        PrimeFaces.current().executeScript("PF('dialogoVerOperaciones').show()");
        procesoFinal();
    }
    
    public void verAccesos(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_ADICIONAL_2);
        getSomosUsuarioServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmVerAccesos");
        PrimeFaces.current().executeScript("PF('dialogoVerAccesos').show()");
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getSomosUsuarioServicio().Accion(this);
    }

    private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                case Url.ACCION_LISTAR:
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmSomosUsuarios");
                    break;
            }
        }
        generarMensajes();
    }

}
