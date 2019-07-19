/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.historico.servicio;

import com.saviasaludeps.intrasavia.web.gestion.servicio.*;
import com.saviasaludeps.intrasavia.dominio.gestion.Contrato;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.negocio.gestion.ContratoRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.ProveedorRemoto;
import com.saviasaludeps.intrasavia.web.historico.bean.RecobroBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class RecobroServicioImpl extends AccionesBO implements RecobroServicioIface {

    private ProyectoRemoto getProyectoRemoto() throws Exception {
        return (ProyectoRemoto) RemotoEJB.getEJBRemoto("ProyectoServicio", ProyectoRemoto.class.getName());
    }

    private ProveedorRemoto getProveedorRemoto() throws Exception {
        return (ProveedorRemoto) RemotoEJB.getEJBRemoto("ProveedorServicio", ProveedorRemoto.class.getName());
    }

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }
    
    private ContratoRemoto getContratoRemoto() throws Exception {
        return (ContratoRemoto) com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB.getEJBRemoto("ContratoServicio", ContratoRemoto.class.getName());
    }

    private AreaRemoto getAreaRemoto() throws Exception {
        return (AreaRemoto) com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB.getEJBRemoto("AreaServicio", AreaRemoto.class.getName());
    }

    @Override
    public void Accion(RecobroBean bean) {
        if (super.ValidarSesion(bean)) {
            bean.getObjeto().setEmpresa(bean.getConexion().getEmpresa());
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
                case Url.ACCION_ADICIONAL_2:
                    break;
                case Url.ACCION_ADICIONAL_3:
                    break;
                default:
                    break;
            }
            cargas(bean);
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    private void listar(RecobroBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getProyectoRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getProyectoRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(RecobroBean bean) {
        try {
            bean.setObjeto(getProyectoRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(RecobroBean bean) {
        try {
            bean.setObjeto(new Proyecto());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(RecobroBean bean) {
        try {
            bean.setObjeto(getProyectoRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(RecobroBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getProyectoRemoto().insertar(bean.getObjeto());
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(RecobroBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getProyectoRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(RecobroBean bean) {
        try {
            bean.setObjeto(getProyectoRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(RecobroBean bean) {
        try {
            switch (bean.getAccion()) {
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
        } catch (Exception ex) {

        }
    }

    @Override
    public void cargaInial(RecobroBean bean) {
        try {
            //CARGAR PROVEEDORES
            HashMap<Integer, Proveedor> hashProveedores = new HashMap();
            List<Proveedor> listaProveedores = getProveedorRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
            for (Proveedor proveedor : listaProveedores) {
                hashProveedores.put(proveedor.getId(), proveedor);
            }
            bean.setListaProveedores(listaProveedores);
            bean.setHashProveedores(hashProveedores);
            //CARGAR CONTRATOS
            HashMap<Integer, Contrato> hashContratos = new HashMap();
            List<Contrato> listaContratos = getContratoRemoto().consultarTodos(bean.getConexion().getEmpresa().getId());
            for (Contrato area : listaContratos) {
                hashContratos.put(area.getId(), area);
            }
            bean.setListaContratos(listaContratos);
            bean.setHashContratos(hashContratos);
            //CARGAR AREAS
            HashMap<Integer, Area> hashAreas = new HashMap();
            List<Area> listaAreas = new ArrayList();
            if(bean.getParamConsulta().getAreaId() == null){
                listaAreas = getAreaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
            }else{
                listaAreas.add(getAreaRemoto().consultar(bean.getParamConsulta().getAreaId()));
            }
            for (Area area : listaAreas) {
                hashAreas.put(area.getId(), area);
            }
            bean.setListaAreas(listaAreas);
            bean.setHashAreas(hashAreas);
            //CARGAR PERSONAS
            HashMap<Integer, Persona> hashPersonas = new HashMap();
            List<Persona> listaPersonas = getPersonaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
            for (Persona persona : listaPersonas) {
                hashPersonas.put(persona.getId(), persona);
            }
            bean.setListaPersonas(listaPersonas);
            bean.setHashPersonas(hashPersonas);
        } catch (Exception ex) {
        }
    }


}
