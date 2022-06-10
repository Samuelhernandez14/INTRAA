/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.gestion.servicio;

import com.saviasaludeps.intrasavia.dominio.gestion.Agrupador;
import com.saviasaludeps.intrasavia.dominio.gestion.Proyecto;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.AgrupadorRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ContratoRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ProyectoRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.ProveedorRemoto;
import com.saviasaludeps.intrasavia.web.gestion.bean.AgrupadorBean;
import java.util.HashMap;
import java.util.List;
import javax.faces.model.SelectItemGroup;

public class AgrupadorServicioImpl extends AccionesBO implements AgrupadorServicioIface {

    private AgrupadorRemoto getAgrupadorRemoto() throws Exception {
        return (AgrupadorRemoto) RemotoEJB.getEJBRemoto("AgrupadorServicio", AgrupadorRemoto.class.getName());
    }
    
    private ContratoRemoto getContratoRemoto() throws Exception {
        return (ContratoRemoto) RemotoEJB.getEJBRemoto("ContratoServicio", ContratoRemoto.class.getName());
    }

    private ProveedorRemoto getProveedorRemoto() throws Exception {
        return (ProveedorRemoto) RemotoEJB.getEJBRemoto("ProveedorServicio", ProveedorRemoto.class.getName());
    }

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }

    private AreaRemoto getAreaRemoto() throws Exception {
        return (AreaRemoto) com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB.getEJBRemoto("AreaServicio", AreaRemoto.class.getName());
    }

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }
    
    private ProyectoRemoto getProyectoRemoto() throws Exception {
        return (ProyectoRemoto) RemotoEJB.getEJBRemoto("ProyectoServicio", ProyectoRemoto.class.getName());
    }


    @Override
    public void Accion(AgrupadorBean bean) {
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

    private void listar(AgrupadorBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getAgrupadorRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getAgrupadorRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(AgrupadorBean bean) {
        try {
            bean.setObjeto(getAgrupadorRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(AgrupadorBean bean) {
        try {
            bean.setObjeto(new Agrupador());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(AgrupadorBean bean) {
        try {
            bean.setObjeto(getAgrupadorRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(AgrupadorBean bean) {
        try {
            bean.auditoriaGuardar( bean.getObjeto() );
            getAgrupadorRemoto().insertar( bean.getObjeto() );
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
      

    private void modificar(AgrupadorBean bean) {
        try {
            bean.auditoriaModificar( bean.getObjeto());
            getAgrupadorRemoto().actualizar( bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(AgrupadorBean bean) {
        try {
            bean.setObjeto(getAgrupadorRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    @Override
    public void consultarPorProyecto(AgrupadorBean bean){
     try {
         if ( bean.getTipoBusquedaAgrupacion() == AgrupadorBean.BUSQUEDA_AGRUPACION_CREACION ) {
             Integer agrupadorId = bean.getObjeto() != null  && 
                                   bean.getObjeto().getId() != null ?
                                   bean.getObjeto().getId() : null;
             bean.setListaAgrupadoresPadre(getAgrupadorRemoto().consultarTodos(bean.getObjeto().getProyecto().getId(), agrupadorId));
             armarSelectorAgrupador(bean);
         }
         if ( bean.getTipoBusquedaAgrupacion() == AgrupadorBean.BUSQUEDA_AGRUPACION_FILTRO ) {
             Integer idProyecto = Integer.parseInt((String) bean.getParamConsulta().getFiltros().get("proyecto.id"));
             bean.setListaAgrupadoresPadreFiltro(getAgrupadorRemoto().consultarTodos(idProyecto, null));
         }
           
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void  armarSelectorAgrupador(AgrupadorBean bean){
        
         for (Proyecto proyectos : bean.getListaProyectos()) {
               SelectItemGroup proyectosGrupo = new SelectItemGroup(proyectos.getNombre());
               proyectosGrupo.setValue(proyectos.getId());
               bean.getCategoriasAgrupadores().add(proyectosGrupo);
        }
         
        /*
        SelectItemGroup proyectosGrupo = new SelectItemGroup("Proyectos");
        proyectosGrupo.setValue(1);
        List<SelectItem> lista = new ArrayList<>();
        SelectItem[] selectProyectos = new SelectItem[ bean.getListaProyectos().size()];
        int incremento = 0;
        for (Proyecto proyectos : bean.getListaProyectos()) {
              SelectItem item = new SelectItem(proyectos.getId(), proyectos.getNombre());
              lista.add(item);
              selectProyectos[incremento] = item;
              incremento++;
        }
        proyectosGrupo.setSelectItems(selectProyectos);
        */
        /*
        SelectItemGroup group1 = new SelectItemGroup("Proyecto");
        SelectItem item = new SelectItem(1, "Simsa");
        SelectItem item1 = new SelectItem(2, "Simsa1");
        SelectItem item2 = new SelectItem(3, "Simsa2");
        SelectItem item3 = new SelectItem(4, "Simsa3");
        SelectItemGroup group2 = new SelectItemGroup("Proyecto2");
        group1.setSelectItems(new SelectItem[]{item, item1, item2, item3});
        group2.setSelectItems(new SelectItem[]{item, item1, item2, item3});
        bean.getCategoriasAgrupadores().add(group1);
        */
        //bean.getCategoriasAgrupadores().add(proyectosGrupo);
    }

    private void cargas(AgrupadorBean bean) {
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
            bean.addError(ex.getMessage());
        }
    }

    @Override
    public void cargaInial(AgrupadorBean bean) {
        try {
            HashMap<Integer, Proyecto> hashProyectos = new HashMap();
            Integer[] estados = {Proyecto.ESTADO_EN_PROCESO, Proyecto.ESTADO_FINALIZADO};
            Integer usuarioProyectoId = null;
            if (!bean.isAccionAdicional1()) {
                usuarioProyectoId = bean.getConexion().getUsuario().getId();
            }
            List<Proyecto> listaProyectos = getProyectoRemoto().consultarTodos(bean.getConexion().getEmpresa().getId(),
                    null/*bean.getConexion().getUsuario().getPersona().getId()*/, null, null, estados);
//            List<Proyecto> listaProyectos = getProyectoRemoto().consultarTodos(bean.getConexion().getEmpresa().getId(), (Integer) bean.getParamConsulta().getUsuarioId(), null);
            for (Proyecto proyecto : listaProyectos) {
                hashProyectos.put(proyecto.getId(), proyecto);
            }
            bean.setListaProyectos(listaProyectos);
            bean.setHashProyectos(hashProyectos);
            List<Agrupador> listaAgrupadores = getAgrupadorRemoto().consultarTodos(null, null);
            bean.setListaAgrupadoresPadreFiltro(listaAgrupadores);
            
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }

}
