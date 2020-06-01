/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PrestadoresRemoto;
import com.saviasaludeps.intrasavia.web.aseguramiento.bean.CargaMasivaBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AsegUbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.CargaRemoto;

/**
 *
 * @author Jaime Andres Olarte
 */
public class CargaMasivaServicioImpl extends AccionesBO implements CargaMasivaServicioIface {

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }
    
    private CargaRemoto getCargaRemoto() throws Exception {
        return (CargaRemoto) RemotoEJB.getEJBRemoto(("CargaServicio"), CargaRemoto.class.getName());
    }

    private AsegUbicacionRemoto getUbicacionRemoto() throws Exception {
        return (AsegUbicacionRemoto) RemotoEJB.getEJBRemoto(("AsegUbicacionServicio"), AsegUbicacionRemoto.class.getName());
    }

    private PrestadoresRemoto getPrestadoresRemoto() throws Exception {
        return (PrestadoresRemoto) RemotoEJB.getEJBRemoto("PrestadoresServicio", PrestadoresRemoto.class.getName());
    }

    private AfiliadoRemoto getAfiliadoRemoto() throws Exception {
        return (AfiliadoRemoto) RemotoEJB.getEJBRemoto("AfiliadoServicio", AfiliadoRemoto.class.getName());
    }

    @Override
    public void Accion(CargaMasivaBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    ver(bean);
                    break;
                case Url.ACCION_CREAR:
                    crear(bean);
                    break;
                case Url.ACCION_GUARDAR:
                    guardar(bean);
                    break;
                case Url.ACCION_EDITAR:
                    editar(bean);
                    break;
                case Url.ACCION_MODIFICAR:
                    modificar(bean);
                    break;
                case Url.ACCION_BORRAR:
                    borrar(bean);
                    break;
                case Url.ACCION_ADICIONAL_1:
                    break;
                case Url.ACCION_ADICIONAL_3:
                    break;
                
            }
            cargas(bean);
        }
    }

    private void listar(CargaMasivaBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getCargaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getCargaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public List<CntPrestadorSede> listarSedesPorMunicipio(String divipoliMunicipio) throws Exception{
        return getPrestadoresRemoto().consultarListaSedes(divipoliMunicipio);
    }


    private void ver(CargaMasivaBean bean) {
        try {
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(CargaMasivaBean bean) {
        try {
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(CargaMasivaBean bean) {
        try {
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(CargaMasivaBean bean) {
        try {
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(CargaMasivaBean bean) {
        try {
            
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(CargaMasivaBean bean) {
        try {
            
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(CargaMasivaBean bean) {
        try {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:
                    //Estado
                    bean.setHashEstadoPortabilidadInterno(new LinkedHashMap());
                    bean.getHashEstadoPortabilidadInterno().put(AsegPortabilidad.ESTADO_EN_TRAMITE, "En Trámite");
                    bean.getHashEstadoPortabilidadInterno().put(AsegPortabilidad.ESTADO_APROBADA, "Aprobada");
                    break;
                case Url.ACCION_EDITAR:
                    //Estado
                    bean.setHashEstadoPortabilidadInterno(new LinkedHashMap());

                    break;
                default:
                    break;
            }
        } catch (Exception e) {
        }
    }

    @Override
    public void cargaInicial(CargaMasivaBean bean) {
        try {

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
}
