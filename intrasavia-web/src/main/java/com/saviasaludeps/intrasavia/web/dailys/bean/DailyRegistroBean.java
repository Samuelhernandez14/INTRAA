/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.dailys.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyRegistro;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyTarea;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.web.dailys.servicio.DailyRegistroServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

/**
 *
 * @author AYPUERTA03-0347
 */
@ManagedBean
@ViewScoped
public class DailyRegistroBean extends Url {

    private DailyRegistroServicioIface controlador;
    private DailyRegistro objeto;
    private List<DailyRegistro> registros;
    private LazyDataModel<DailyRegistro> lazyRegistro;

    // Tareas 
    private ParamConsulta paramConsultaTareas;
    private List<DailyTarea> listaTareas;
    private HashMap<Integer, DailyTarea> hashTareas;
    private LazyDataModel<DailyTarea> lazyTarea;
    private DailyTarea dailyTarea;

    public DailyRegistroBean() {
        this.objeto = new DailyRegistro();
        Modulo mod = super.validarModulo(Modulo.ID_DAILY_REGISTROS);
        if (mod == null || getConexion().getUsuario().getPersona() == null || (getConexion().getUsuario().getPersona().isModProyectos() == false)) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            
            lazyRegistro = new LazyDataModel<DailyRegistro>(){
                private List<DailyRegistro> registros;

                @Override
                public int count(Map<String, FilterMeta> filterBy) {
                    throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
                }

                @Override
                public List<DailyRegistro> load(int first, int pageSize, Map<String, SortMeta> sortBy, Map<String, FilterMeta> filterBy) {
                    throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
                }
                
            };
            
            lazyTarea = new LazyDataModel<DailyTarea>(){
                private List<DailyTarea> listaTareas;

                @Override
                public int count(Map<String, FilterMeta> filterBy) {
                    throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
                }

                @Override
                public List<DailyTarea> load(int first, int pageSize, Map<String, SortMeta> sortBy, Map<String, FilterMeta> filterBy) {
                    throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
                }
                
            };
                    
        }
    }
}
