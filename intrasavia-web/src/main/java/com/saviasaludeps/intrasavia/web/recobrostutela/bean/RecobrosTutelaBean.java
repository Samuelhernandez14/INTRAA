/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.recobrostutela.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Perfil;
import com.saviasaludeps.intrasavia.dominio.administracion.Rol;
import com.saviasaludeps.intrasavia.dominio.recobrostutela.RecobroTutela;
import com.saviasaludeps.intrasavia.web.recobrostutela.servicio.RecobrosTutelaServicioIface;
import com.saviasaludeps.intrasavia.web.recobrostutela.servicio.RecobrosTutelaServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import java.util.Map;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class RecobrosTutelaBean extends Url {

    private RecobrosTutelaServicioIface vendedorServicio;
    private RecobroTutela objeto;
    private List<RecobroTutela> registros;
    private LazyDataModel<RecobroTutela> lazyRecobroTutela;

    private List<Perfil> perfilesList;
    private List<Rol> rolesList;
    private List<Maestro> maestros;

    public RecobrosTutelaBean() {
        this.objeto = new RecobroTutela();
        Modulo _mod = super.validarModulo(Modulo.ID_RECOBROS_TUTELA);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(_mod);
            lazyRecobroTutela = new LazyDataModel<RecobroTutela>() {

                private List<RecobroTutela> lista;

                @Override
                public List<RecobroTutela> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    lista = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return lista;
                }

                @Override
                public Object getRowKey(RecobroTutela objeto) {
                    return objeto.getId();
                }

                @Override
                public RecobroTutela getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (RecobroTutela objeto : lista) {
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
        listar();
    }

    public RecobrosTutelaServicioIface getRecobrosTutelaServicio() {
        if (vendedorServicio == null) {
            vendedorServicio = new RecobrosTutelaServicioImpl();
        }
        return vendedorServicio;
    }

    public void setRecobrosTutelaServicio(RecobrosTutelaServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public RecobroTutela getObjeto() {
        return objeto;
    }

    public void setObjeto(RecobroTutela objeto) {
        this.objeto = objeto;
    }

    public List<RecobroTutela> getRegistros() {
        return registros;
    }

    public void setRegistros(List<RecobroTutela> registros) {
        this.registros = registros;
    }

    public LazyDataModel<RecobroTutela> getLazyRecobroTutela() {
        return lazyRecobroTutela;
    }

    public void setLazyRecobroTutela(LazyDataModel<RecobroTutela> lazyRecobroTutela) {
        this.lazyRecobroTutela = lazyRecobroTutela;
    }

    public List<Perfil> getPerfilesList() {
        return perfilesList;
    }

    public void setPerfilesList(List<Perfil> perfilesList) {
        this.perfilesList = perfilesList;
    }

    public List<Rol> getRolesList() {
        return rolesList;
    }

    public void setRolesList(List<Rol> rolesList) {
        this.rolesList = rolesList;
    }

    public List<Maestro> getMaestros() {
        return maestros;
    }

    public void setMaestros(List<Maestro> maestros) {
        this.maestros = maestros;
    }

    public void listar() {
        super.setAccion(ACCION_LISTAR);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getRecobrosTutelaServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getRecobrosTutelaServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getRecobrosTutelaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getRecobrosTutelaServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getRecobrosTutelaServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getRecobrosTutelaServicio().Accion(this);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getRecobrosTutelaServicio().Accion(this);
    }

    public void restaurarContrasena(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_ADICIONAL_1);
        getRecobrosTutelaServicio().Accion(this);
        crearLog("Restauración de Contraseña", getObjeto().toString());
        procesoFinal();
    }

    
    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmAfiliados");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }
        }
        generarMensajes();
    }
}
