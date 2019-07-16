/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.facturacion.servicio;

import com.saviasaludeps.intrasavia.dominio.facturacion.FeFactura;
import com.saviasaludeps.intrasavia.dominio.facturacion.FeProveedor;
import com.saviasaludeps.intrasavia.negocio.facturacion.FeFacturaRemoto;
import com.saviasaludeps.intrasavia.negocio.facturacion.FeProveedorRemoto;
import com.saviasaludeps.intrasavia.web.facturacion.bean.FeFacturaBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author raul-palacios
 */
public class FeFacturaServicioImpl extends AccionesBO implements FeFacturaServicioIface {

    private FeFacturaRemoto getFeFacturaRemoto() throws Exception {
        return (FeFacturaRemoto) RemotoEJB.getEJBRemoto("FeFacturaServicio", FeFacturaRemoto.class.getName());
    }

    private FeProveedorRemoto getFeProveedorRemoto() throws Exception {
        return (FeProveedorRemoto) RemotoEJB.getEJBRemoto("FeProveedorServicio", FeProveedorRemoto.class.getName());
    }

    @Override
    public void Accion(FeFacturaBean bean) {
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
                default:
                    break;
            }
            cargas(bean);
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    private void listar(FeFacturaBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getFeFacturaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getFeFacturaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(FeFacturaBean bean) {
        try {
            bean.setObjeto(getFeFacturaRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(FeFacturaBean bean) {
        try {
            bean.setObjeto(new FeFactura());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(FeFacturaBean bean) {
        try {
            bean.setObjeto(getFeFacturaRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(FeFacturaBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            bean.getObjeto().setId(getFeFacturaRemoto().insertar(bean.getObjeto()));
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(FeFacturaBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getFeFacturaRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó el registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(FeFacturaBean bean) {
        try {
            bean.setObjeto(getFeFacturaRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void cargaInicial(FeFacturaBean bean) {
        try {
            //Cargar perfiles
            HashMap<Integer, FeProveedor> hashProveedores = new HashMap();
            List<FeProveedor> listaProveedores = getFeProveedorRemoto().consultarTodas(bean.getParamConsulta().getEmpresaId());
            for (FeProveedor proveedor : listaProveedores) {
                hashProveedores.put(proveedor.getId(), proveedor);
            }
            bean.setListaProveedores(listaProveedores);
            bean.setHashProveedores(hashProveedores);
        } catch (Exception ex) {

        }
    }

    private void cargas(FeFacturaBean bean) {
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
