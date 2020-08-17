/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.interno.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.interno.Recurso;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Sistema;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.RecursoRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.SistemaRemoto;
import com.saviasaludeps.intrasavia.web.interno.bean.RecursoBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author raul-palacios
 */
public class RecursoServicioImpl extends AccionesBO implements RecursoServicioIface {

    private RecursoRemoto getRecursoRemoto() throws Exception {
        return (RecursoRemoto) RemotoEJB.getEJBRemoto("RecursoServicio", RecursoRemoto.class.getName());
    }

    private SistemaRemoto getSistemaRemoto() throws Exception {
        return (SistemaRemoto) RemotoEJB.getEJBRemoto("SistemaServicio", SistemaRemoto.class.getName());
    }

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    @Override
    public void Accion(RecursoBean bean) {
        if (super.ValidarSesion(bean)) {
//            bean.getObjeto().setEmpresa(bean.getConexion().getEmpresa());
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
                default:
                    break;
            }
            cargas(bean);
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    private void listar(RecursoBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getRecursoRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getRecursoRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(RecursoBean bean) {
        try {
            bean.setObjeto(getRecursoRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(RecursoBean bean) {
        try {
            bean.setObjeto(new Recurso());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(RecursoBean bean) {
        try {
            bean.setObjeto(getRecursoRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(RecursoBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            bean.getObjeto().setId(getRecursoRemoto().insertar(bean.getObjeto()));
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(RecursoBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getRecursoRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó el registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(RecursoBean bean) {
        try {
            bean.setObjeto(getRecursoRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void cargaInicial(RecursoBean bean) {
        try {
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.GN_TIPO_DOCUMENTO));
            bean.setHashTiposSistema(getMaestroRemoto().consultarHashPorTipo(Maestro.REG_TIPO_SISTEMA));            
//            bean.setListaSistemas(getSistemaRemoto().consultarTodos(bean.getParamConsulta().getEmpresaId()));
//            bean.setListaPersonas(getPersonaRemoto().consultarInternas(bean.getParamConsulta().getEmpresaId()));
            //Carga personas
            HashMap<Integer, Persona> hashPersonas = new HashMap();
            List<Persona> listaPersonas = getPersonaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
            for (Persona persona : listaPersonas) {
                hashPersonas.put(persona.getId(), persona);
            }
            bean.setListaPersonas(listaPersonas);
            bean.setHashPersonas(hashPersonas);
            //Carga sistemas
            HashMap<Integer, Sistema> hashSistemas = new HashMap();
            List<Sistema> listaSistemas = getSistemaRemoto().consultarTodos(bean.getConexion().getEmpresa().getId());
            for (Sistema sistema : listaSistemas) {
                hashSistemas.put(sistema.getId(), sistema);
            }
            bean.setListaSistemas(listaSistemas);
            bean.setHashSistemas(hashSistemas);
        } catch (Exception ex) {

        }
    }

    private void cargas(RecursoBean bean) {
        try {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
//                    bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_DOCUMENTO));
//                    bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.TIPO_DOCUMENTO));
//                    bean.setHashUbicaciones(getUbicacionRemoto().consultarMunicipios());
//                    bean.setListaUbicaciones(getUbicacionRemoto().consultarPorTipo(Ubicacion.TIPO_MUNICIPIO));
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
//                    bean.setHashUbicaciones(getUbicacionRemoto().consultarMunicipios());
//                    bean.setListaUbicaciones(getUbicacionRemoto().consultarPorTipo(Ubicacion.TIPO_MUNICIPIO));
                    break;
                default:
                    break;
            }
        } catch (Exception ex) {

        }
    }

}
