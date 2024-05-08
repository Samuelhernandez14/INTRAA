package com.saviasaludeps.intrasavia.web.gestion.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import com.saviasaludeps.intrasavia.web.gestion.servicio.GPReporteServicioIface;
import java.util.List;
import javax.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
@ManagedBean
@ViewScoped
public class GPReporteBean extends Url {

    @Autowired
    private GPReporteServicioIface gpReporteServicio;
    private List<Persona> listaPersonas;
    private List<Proyecto> listaProyectos;

    public GPReporteBean() {
        Modulo mod = super.validarModulo(Modulo.ID_GP_REPORTES);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            if (super.isAccionAdicional1()) {
                super.getParamConsulta().setUsuarioId(null);
            } else {
                super.getParamConsulta().setUsuarioId(super.getConexion().getUsuario().getId());
            }
        }
    }

    @PostConstruct
    public void postConstruct() {
        getGpReporteServicio().cargaInial(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        getGpReporteServicio().Accion(this);
    }

    public GPReporteServicioIface getGpReporteServicio() {
        return gpReporteServicio;
    }

    public void setGpReporteServicio(GPReporteServicioIface gpReporteServicio) {
        this.gpReporteServicio = gpReporteServicio;
    }

    public List<Persona> getListaPersonas() {
        return listaPersonas;
    }

    public void setListaPersonas(List<Persona> listaPersonas) {
        this.listaPersonas = listaPersonas;
    }

    public List<Proyecto> getListaProyectos() {
        return listaProyectos;
    }

    public void setListaProyectos(List<Proyecto> listaProyectos) {
        this.listaProyectos = listaProyectos;
    }
    
}