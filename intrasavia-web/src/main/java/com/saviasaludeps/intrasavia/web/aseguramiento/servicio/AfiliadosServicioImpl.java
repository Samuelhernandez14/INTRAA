/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliados;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.UbicacionRemoto;
import com.saviasaludeps.intrasavia.web.aseguramiento.bean.AfiliadosBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PrestadoresRemoto;

/**
 *
 * @author Fabian Coronel
 */
public class AfiliadosServicioImpl extends AccionesBO implements AfiliadosServicioIface {

    private AfiliadoRemoto getAfiliadoRemoto() throws Exception {
        return (AfiliadoRemoto) RemotoEJB.getEJBRemoto("AfiliadoServicio", AfiliadoRemoto.class.getName());
    }
    
    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }
    
    private UbicacionRemoto getUbicacionRemoto() throws Exception {
        return (UbicacionRemoto) RemotoEJB.getEJBRemoto("UbicacionServicio", UbicacionRemoto.class.getName());
    }
    
    private PrestadoresRemoto getPrestadoresRemoto() throws Exception {
        return (PrestadoresRemoto) RemotoEJB.getEJBRemoto("UbicacionServicio", PrestadoresRemoto.class.getName());
    }
    
    // pendiente completar
    private UbicacionRemoto getTrasladoRemoto() throws Exception {
        return (UbicacionRemoto) RemotoEJB.getEJBRemoto("PrestadoresServicio", UbicacionRemoto.class.getName());
    }

    @Override
    public void Accion(AfiliadosBean bean) {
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
                    ver(bean);
                    break;
                case Url.ACCION_ADICIONAL_2:
                    verHistorialNovedades(bean);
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

    private void listar(AfiliadosBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getAfiliadoRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getAfiliadoRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(AfiliadosBean bean) {
        try {
            bean.setObjeto(getAfiliadoRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
     private void verHistorialNovedades(AfiliadosBean bean) {
        try {
            asignarParametroConsultaHistorialNovedad( bean );
            //bean.setListaHistorialNovedad(getAfiliadoRemoto().consultarHistorialNovedad(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
     
    private void crear(AfiliadosBean bean) {
        try {
            bean.setObjeto(new AsegAfiliados());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(AfiliadosBean bean) {
        try {
            bean.setObjeto(getAfiliadoRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(AfiliadosBean bean) {
        try {
            int id = 0;
            bean.auditoriaGuardar(bean.getObjeto());
            // 2020-04-15  jyperez aca se debe realizar la inserción del afiliado, la inserción de la encuesta
            //   y la inserción del objeto de Traslado, en caso de que exista la BDUA seleccionada
            id = getAfiliadoRemoto().insertar(bean.getObjeto());
            if (bean.getObjeto().getRegistroBdua()) {
                bean.getObjetoTraslado().setAsegAfiliadosId(new AsegAfiliados(id));
                // pendiente generar el TrasladoRemoto para guardar los datos de objeto traslado
            }
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(AfiliadosBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getAfiliadoRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(AfiliadosBean bean) {
        try {
            bean.setObjeto(getAfiliadoRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(AfiliadosBean bean) {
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
    public void cargaInial(AfiliadosBean bean) {
        try {
            // carga de listas maestras
           bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_DOCUMENTO));
           bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipoValor(Maestro.TIPO_DOCUMENTO));
           bean.setListaTiposGenero(getMaestroRemoto().consultarPorTipo(Maestro.SEXO));
           bean.setHashTiposGenero(getMaestroRemoto().consultarHashPorTipoValor(Maestro.SEXO));
           bean.setListaEstadosAfiliacion(getMaestroRemoto().consultarPorTipo(Maestro.ESTADO_AFILIACION));
           bean.setHashEstadosAfiliacion(getMaestroRemoto().consultarHashPorTipoValor(Maestro.ESTADO_AFILIACION));
           bean.setListaOrigenAfiliado(getMaestroRemoto().consultarPorTipo(Maestro.ORIGEN_AFILIADO));
           bean.setHashOrigenAfiliado(getMaestroRemoto().consultarHashPorTipoValor(Maestro.ORIGEN_AFILIADO));
           bean.setListaGrupoPoblacional(getMaestroRemoto().consultarPorTipo(Maestro.GRUPO_POBLACIONAL));
           bean.setHashGrupoPoblacional(getMaestroRemoto().consultarHashPorTipoValor(Maestro.GRUPO_POBLACIONAL));
           bean.setListaCausaNovedad(getMaestroRemoto().consultarPorTipo(Maestro.CAUSA_NOVEDAD));
           bean.setHashCausaNovedad(getMaestroRemoto().consultarHashPorTipoValor(Maestro.CAUSA_NOVEDAD));
           bean.setListaCajaCompensacion(getMaestroRemoto().consultarPorTipo(Maestro.CAJA_COMPENSACION));
           bean.setHashCajaCompensacion(getMaestroRemoto().consultarHashPorTipoValor(Maestro.CAJA_COMPENSACION));
           bean.setListaARL(getMaestroRemoto().consultarPorTipo(Maestro.ARL));
           bean.setHashARL(getMaestroRemoto().consultarHashPorTipoValor(Maestro.ARL));
           bean.setListaAFP(getMaestroRemoto().consultarPorTipo(Maestro.AFP));
           bean.setHashAFP(getMaestroRemoto().consultarHashPorTipoValor(Maestro.AFP));
           bean.setListaActividadEconomica(getMaestroRemoto().consultarPorTipo(Maestro.ACTIVIDAD_ECONOMICA));
           bean.setHashActividadEconomica(getMaestroRemoto().consultarHashPorTipoValor(Maestro.ACTIVIDAD_ECONOMICA));
           
           // carga de lista de valores de ubicacion
           bean.setUbicaciones(getUbicacionRemoto().consultarHijosSegunIdPadreCobertura(AfiliadosBean.
                    IDENTIFICADOR_DEPARTMENTO_POR_DEFECTO));
           bean.setUbicacionesRecursiva(getUbicacionRemoto().consultarMunicipiosSegunIdPadreCobertura(AfiliadosBean.
                    IDENTIFICADOR_DEPARTMENTO_POR_DEFECTO));
           //carga de listas de prestadores
           bean.setListaPrestadores(getPrestadoresRemoto().consultarTodos());
           bean.setHashPrestadores(getPrestadoresRemoto().consultarHashPorId());
        } catch (Exception ex) {
        }
    }
    
    private void asignarParametroConsultaHistorialNovedad(AfiliadosBean bean) {
        bean.getParamConsulta().setParametroConsulta1(bean.getObjeto().getId());
    }

}
