/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.web.dailys.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import static com.saviasaludeps.intrasavia.dominio.administracion.Modulo.ID_DAILY;
import com.saviasaludeps.intrasavia.dominio.dailys.DailyDaily;
import com.saviasaludeps.intrasavia.web.dailys.servicio.DailyDailyServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import java.util.Map;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.PrimeFaces;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

/**
 *
 * @author AYPUERTA03-0347
 */

@ManagedBean
@ViewScoped
public class DailyDailyBean extends Url {

    private DailyDailyServicioIface controlador;
    private DailyDaily objeto;
    private List<DailyDaily> registros;
    private LazyDataModel<DailyDaily> lazyDaily;

    //Areas
    public DailyDailyBean() {
        this.objeto = new DailyDaily();
        Modulo mod = super.validarModulo(ID_DAILY);
        if (mod == null || getConexion().getUsuario().getPersona() == null || (getConexion().getUsuario().getPersona().isModProyectos() == false)) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());

            lazyDaily = new LazyDataModel<DailyDaily>() {
                @Override
                public int count(Map<String, FilterMeta> filtros) {
                    return getParamConsulta().getCantidadRegistros();
                }

                @Override
                public List<DailyDaily> load(int primerRegistro, int registrosPagina, Map<String, SortMeta> listaOrdenes, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setListaOrden(CompatibilidadPF.convertirFiltrosOrdenToHash(listaOrdenes));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    registros = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return registros;
                }

            };
        }
    }

    /*
     * METODOS
     */
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getDailyDailyServicio().Accion(this);
    }

    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }
    
        private void procesoFinal() {
        if (!super.isError()) {
            switch (getAccion()) {
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    break;
                case Url.ACCION_GUARDAR:
                    PrimeFaces.current().ajax().update("frmDailys");
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                case Url.ACCION_LISTAR:
                    crearLog(getObjeto().toString());
                    PrimeFaces.current().ajax().update("frmDailys");
                    break;
            }
        }
        generarMensajes();
    }

    /*----------------------
     * GETTERS AND SETTERS--
     *----------------------
     */
    public DailyDailyServicioIface getDailyDailyServicio() {
        return controlador;
    }

    public DailyDailyServicioIface getControlador() {
        return controlador;
    }

    public void setControlador(DailyDailyServicioIface controlador) {
        this.controlador = controlador;
    }

    public DailyDaily getObjeto() {
        return objeto;
    }

    public void setObjeto(DailyDaily objeto) {
        this.objeto = objeto;
    }

    public List<DailyDaily> getRegistros() {
        return registros;
    }

    public void setRegistros(List<DailyDaily> registros) {
        this.registros = registros;
    }

    public LazyDataModel<DailyDaily> getLazyDaily() {
        return lazyDaily;
    }

    public void setLazyDaily(LazyDataModel<DailyDaily> lazyDaily) {
        this.lazyDaily = lazyDaily;
    }

}
