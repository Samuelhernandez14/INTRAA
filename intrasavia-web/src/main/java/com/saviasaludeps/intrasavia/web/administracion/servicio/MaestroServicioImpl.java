/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.administracion.servicio;

import com.saviasaludeps.intrasavia.web.administracion.bean.MaestroBean;
import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.MaestroAccion;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author raul-palacios
 */
public class MaestroServicioImpl extends AccionesBO implements MaestroServicioIface{
    private Maestro per = new Maestro();
    
    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }
    
    @Override
    public void Accion(MaestroBean bean) {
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
                    bean.setListaAcciones(consultarAcciones(bean.getObjeto().getTipo()));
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
        }else{
            System.err.println("Sesion inactiva");
        }
    }
    
    private void listar(MaestroBean bean){
        try{
            bean.getParamConsulta().setCantidadRegistros(getMaestroRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getMaestroRemoto().consultarLista(bean.getParamConsulta()));
        }catch(Exception e){
            bean.addError(e.getMessage());
        }
    }
    
    private void ver(MaestroBean bean){
        try{
            bean.setObjeto(getMaestroRemoto().consultar(bean.getObjeto().getId()));
        }catch(Exception e){
            bean.addError(e.getMessage());
        }
    }
    
    private void crear(MaestroBean bean){
        try{
            bean.setObjeto(new Maestro());
        }catch(Exception e){
            bean.addError(e.getMessage());
        }
    }
    
    private void editar(MaestroBean bean){
        try{
            per.setId(bean.getObjeto().getId());
            bean.setObjeto(getMaestroRemoto().consultar(per.getId()));
        }catch(Exception e){
            bean.addError(e.getMessage());
        }
    }
    
    private void guardar(MaestroBean bean){
        try{
            bean.auditoriaGuardar(bean.getObjeto());
            getMaestroRemoto().insertar(bean.getObjeto());
            bean.addMensaje("Se creo un registro de manera exitosa");
        }catch(Exception e){
            bean.addError(e.getMessage());
        }
    }
    
    private void modificar(MaestroBean bean){
        try{
            bean.auditoriaModificar(bean.getObjeto());
            getMaestroRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        }catch(Exception e){
            bean.addError(e.getMessage());
        }
    }
    
    private void borrar(MaestroBean bean){
        try{
            per = new Maestro();
            per.setId(bean.getObjeto().getId());
            bean.setObjeto(getMaestroRemoto().eliminar(per.getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        }catch(Exception e){
            bean.addError(e.getMessage());
        }
    }
    
    @Override
    public List<MaestroAccion> consultarAcciones(String _tipo){
        List<MaestroAccion> lista = new ArrayList();
        try {
            lista = getMaestroRemoto().consultarAccionesPorTipo(_tipo);
        } catch (Exception ex) {}
        return lista;
    }
    
//    @Override
//    public Maestro consultarPorID(String _id){
//        Maestro _obj = new Maestro();
//        try {
//            _obj = getMaestroRemoto().consultar(_obj.getId());
//        } catch (Exception ex) {}
//        return _obj;
//    }
    
}
