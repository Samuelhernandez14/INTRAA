/*
 * To change this license header, choose License Headers in Project Proobjties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.recobrostutela.servicio;


import com.saviasaludeps.intrasavia.dominio.recobrostutela.RecobroTutela;
import com.saviasaludeps.intrasavia.negocio.recobrostutelas.RecobroTutelaRemoto;
import com.saviasaludeps.intrasavia.web.recobrostutela.bean.RecobrosTutelaBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;

/**
 *
 * @author raul-palacios
 */
public class RecobrosTutelaServicioImpl extends AccionesBO implements RecobrosTutelaServicioIface{
     
    private RecobroTutelaRemoto getRecobroTutelaRemoto() throws Exception {
        return (RecobroTutelaRemoto) RemotoEJB.getEJBRemoto("RecobrosTutelaServicio", RecobroTutelaRemoto.class.getName());
    }
    
    @Override
    public void Accion(RecobrosTutelaBean bean) {
        if(super.ValidarSesion(bean)){
            switch(bean.getAccion()){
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
                case Url.ACCION_ADICIONAL_2:
                    break;
                case Url.ACCION_ADICIONAL_3:
                    break;
                default:
                    break;
            }
            cargas(bean);
        }else{
            System.err.println("Sesion inactiva");
        }
    }
    
    private void listar(RecobrosTutelaBean bean){
        try{
            bean.getParamConsulta().setCantidadRegistros(getRecobroTutelaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getRecobroTutelaRemoto().consultarLista(bean.getParamConsulta()));
        }catch(Exception e){
            bean.addError(e.getMessage());
        }
    }
    
    private void ver(RecobrosTutelaBean bean){
        try{
            bean.setObjeto(getRecobroTutelaRemoto().consultar(bean.getObjeto().getId()));
        }catch(Exception e){
            bean.addError(e.getMessage());
        }
    }
    
    private void crear(RecobrosTutelaBean bean){
        try{
            bean.setObjeto(new RecobroTutela());
        }catch(Exception e){
            bean.addError(e.getMessage());
        }
    }
    
    private void editar(RecobrosTutelaBean bean){
        try{
            bean.setObjeto(getRecobroTutelaRemoto().consultar(bean.getObjeto().getId()));
        }catch(Exception e){
            bean.addError(e.getMessage());
        }
    }
    
    private void guardar(RecobrosTutelaBean bean){
        try{
           
        }catch(Exception e){
            bean.addError(e.getMessage());
        }
    }
    
    private void modificar(RecobrosTutelaBean bean){
        try{
            getRecobroTutelaRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        }catch(Exception e){
            bean.addError(e.getMessage());
        }
    }
    
    private void borrar(RecobrosTutelaBean bean){
        try{
            bean.setObjeto(getRecobroTutelaRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        }catch(Exception e){
            bean.addError(e.getMessage());
        }
    }
    

    
    private void cargas(RecobrosTutelaBean bean){
        try{
            switch(bean.getAccion()){
                case Url.ACCION_LISTAR:
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    break;
                default:
                    break;
            }
        }catch(Exception e){
            bean.addError("No fue posible cargar las listas de apoyo");
        }
    }   
}
