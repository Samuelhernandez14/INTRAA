/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.interno.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.interno.Recurso;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.web.interno.servicio.RecursoServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.Date;
import java.util.HashMap;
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
public class RecursoBean extends Url {

    private RecursoServicioIface recursoServicio;
    private Recurso objeto;
    private List<Recurso> registros;
    private LazyDataModel<Recurso> lazyRecurso;

    private List<Persona> listaPersonas;
    private HashMap<Integer, Persona> hashPersonas;
    private List<Sistema> listaSistemas;
    private HashMap<Integer, Sistema> hashSistemas;

    private HashMap<Integer, Maestro> hashTiposDocumento;
    private HashMap<Integer, Maestro> hashTiposSistema;

    public RecursoBean() {
        this.objeto = new Recurso();
        Modulo _mod = super.validarModulo(Modulo.ID_INT_RECURSOS);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(_mod);
            lazyRecurso = new LazyDataModel<Recurso>() {

                private List<Recurso> lista;

                @Override
                public List<Recurso> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(Recurso objeto) {
                    return objeto.getId();
                }

                @Override
                public Recurso getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (Recurso objeto : lista) {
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
        getRecursoServicio().cargaInicial(this);
        listar();
    }

    public Recurso getObjeto() {
        return objeto;
    }

    public void setObjeto(Recurso objeto) {
        this.objeto = objeto;
    }

    public List<Recurso> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Recurso> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Recurso> getLazyRecurso() {
        return lazyRecurso;
    }

    public void setLazyRecurso(LazyDataModel<Recurso> lazyRecurso) {
        this.lazyRecurso = lazyRecurso;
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

    public List<Sistema> getListaSistemas() {
        return listaSistemas;
    }

    public void setListaSistemas(List<Sistema> listaSistemas) {
        this.listaSistemas = listaSistemas;
    }

    public HashMap<Integer, Sistema> getHashSistemas() {
        return hashSistemas;
    }

    public void setHashSistemas(HashMap<Integer, Sistema> hashSistemas) {
        this.hashSistemas = hashSistemas;
    }

    public HashMap<Integer, Maestro> getHashTiposDocumento() {
        return hashTiposDocumento;
    }

    public String getTipoDocumentoCorto(int id) {
        try {
            return hashTiposDocumento.get(id).getValor();
        } catch (Exception e) {
            return "";
        }
    }

    public void setHashTiposDocumento(HashMap<Integer, Maestro> hashTiposDocumento) {
        this.hashTiposDocumento = hashTiposDocumento;
    }

    public HashMap<Integer, Maestro> getHashTiposSistema() {
        return hashTiposSistema;
    }

    public String getTipoSistema(int id) {
        try {
            return hashTiposSistema.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public void setHashTiposSistema(HashMap<Integer, Maestro> hashTiposSistema) {
        this.hashTiposSistema = hashTiposSistema;
    }

    public RecursoServicioIface getRecursoServicio() {
        return recursoServicio;
    }

    public void setRecursoServicio(RecursoServicioIface recursoServicio) {
        this.recursoServicio = recursoServicio;
    }

    public void listar() {
        super.setAccion(ACCION_LISTAR);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getRecursoServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer:panelVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getRecursoServicio().Accion(this);
        RequestContext.getCurrentInstance().reset("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().update("frmCrear:panelCrear");
        RequestContext.getCurrentInstance().execute("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        getObjeto().setFechaInicio(new Date());
        super.setAccion(ACCION_GUARDAR);
        getRecursoServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getRecursoServicio().Accion(this);
        if (getObjeto().getSistema()!= null) {
            getObjeto().setSistema(getHashSistemas().get(getObjeto().getSistema().getId()));
        }
        if (getObjeto().getPersona() != null) {
            getObjeto().setPersona(getHashPersonas().get(getObjeto().getPersona().getId()));
        }
        RequestContext.getCurrentInstance().reset("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().update("frmEditar:panelEditar");
        RequestContext.getCurrentInstance().execute("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getRecursoServicio().Accion(this);
        if (!super.isError()) {
            RequestContext.getCurrentInstance().execute("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getRecursoServicio().Accion(this);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getRecursoServicio().Accion(this);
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
                    RequestContext.getCurrentInstance().update("frmRecursos");
                    break;
            }
//            refrescar();
        }
        generarMensajes();
    }

}
