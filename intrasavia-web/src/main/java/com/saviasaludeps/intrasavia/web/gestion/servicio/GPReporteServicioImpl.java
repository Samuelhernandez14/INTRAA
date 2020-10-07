package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ActividadRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.AgrupadorRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.TareaRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.GpReporteRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.GPReporteBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class GPReporteServicioImpl extends AccionesBO implements GPReporteServicioIface { 
    
    private GpReporteRemoto getReporteRemoto() throws Exception {
        return (GpReporteRemoto) RemotoEJB.getEJBRemoto("GPReporteServicio", GpReporteRemoto.class.getName());
    }
    
    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    @Override
    public void Accion(GPReporteBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:
                    break;
                case Url.ACCION_GUARDAR:
                    break;
                case Url.ACCION_EDITAR:
                    break;
                case Url.ACCION_MODIFICAR:
                    break;
                case Url.ACCION_BORRAR:
                    break;
                case Url.ACCION_ADICIONAL_1:
                    break;
                case Url.ACCION_ADICIONAL_2:
                    break;
                case Url.ACCION_ADICIONAL_3:
                    break;
                case Url.ACCION_ADICIONAL_4:
                    break;
                case Url.ACCION_ADICIONAL_5:
                    break;
                default:
                    break;
            }
            //cargas(bean);
        } else {
            System.err.println("Sesion inactiva");
        }
    }
    
    private void listar(GPReporteBean bean) {
        try {
           
            //Consultar por registros
            ParamConsulta paramConsulta = new ParamConsulta();
            bean.setListaTareasVencidaSinTerminar(getReporteRemoto().consultarTareasVencidasSinTerminar(paramConsulta));
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void cargaInial(GPReporteBean bean) {
        try {
            if (bean.getConexion().getUsuario().getPersona() == null) {
                bean.addError("Su usuario no cuenta con una persona asignada");
                return;
            }
            //CARGAR SEDES
            bean.setListaSedes(getMaestroRemoto().consultarPorTipo(Maestro.REG_SEDES));
            //CARGAR PERSONAS
            //CARGAR PROYECTOS
            
        } catch (Exception ex) {
            bean.addError(ex.toString());
        }
        
    }

    @Override
    public void consultarPorEstado(ParamConsulta paramConsulta) {

    }
}
