package com.saviasaludeps.intrasavia.web.administracion.servicio;

import com.saviasaludeps.intrasavia.web.administracion.bean.ModuloBean;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.negocio.administracion.ModuloRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.ModuloVersionRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.List;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;

/**
 *
 * @author raul-palacios
 */
public class ModuloServicioImpl extends AccionesBO implements ModuloServicioIface {

    private ModuloRemoto getModuloRemoto() throws Exception {
        return (ModuloRemoto) RemotoEJB.getEJBRemoto("ModuloServicio", ModuloRemoto.class.getName());
    }

    private ModuloVersionRemoto getModuloVersionRemoto() throws Exception {
        return (ModuloVersionRemoto) RemotoEJB.getEJBRemoto("ModuloVersionServicio", ModuloVersionRemoto.class.getName());
    }

    @Override
    public void Accion(ModuloBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    ver(bean);
                    break;
                case Url.ACCION_EDITAR:
                    editar(bean);
                    break;
                case Url.ACCION_MODIFICAR:
                    modificar(bean);
                    break;
                case Url.ACCION_ADICIONAL_1:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_LISTAR:
                            listarModuloVersion(bean);
                            break;
                        case Url.ACCION_GUARDAR:
                            guardarVersion(bean);
                            break;
                    }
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

    private void listar(ModuloBean bean) {
        try {
            Modulo modulo = getModuloRemoto().consultarArbolModulo();
            List<Modulo> listModulo = new ArrayList<>();
            listModulo.add(modulo);
            Modulo aplicativoModulos = new Modulo();
            aplicativoModulos.setModulosHijos(listModulo);
            bean.setRaizArbol(construirTodosArbol(aplicativoModulos, null));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(ModuloBean bean) {
        try {
            bean.setObjeto(getModuloRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(ModuloBean bean) {
        try {
            bean.setObjeto(getModuloRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(ModuloBean bean) {
        try {
            getModuloRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(ModuloBean bean) {
        switch (bean.getAccion()) {
            case Url.ACCION_LISTAR:
                break;
            case Url.ACCION_VER:
                break;
            case Url.ACCION_CREAR:
            case Url.ACCION_EDITAR:
                bean.setModulosPadres(padres());
                break;
            default:
                break;
        }
    }

    public List<Modulo> padres() {
        List<Modulo> padres = new ArrayList();
        try {
            for (Modulo _obj : getModuloRemoto().consultarPorTipo(Modulo.TIPO_APLICACION)) {
                padres.add(_obj);
            }
            for (Modulo _obj : getModuloRemoto().consultarPorTipo(Modulo.TIPO_MODULO)) {
                padres.add(_obj);
            }
        } catch (Exception e) {
        }
        return padres;
    }

    /**
     * Método para realizar la construcción de un argol de menú tipo TreeNode
     *
     * @param raiz
     * @param padre
     * @return
     * @throws Exception
     */
    private TreeNode construirTodosArbol(Modulo raiz, TreeNode padre) throws Exception {
        TreeNode nuevoNodo = new DefaultTreeNode(raiz, padre);
        for (Modulo moduloNodo : raiz.getModulosHijos()) {
            construirTodosArbol(moduloNodo, nuevoNodo);
        }
        return nuevoNodo;
    }

    private void listarModuloVersion(ModuloBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getModuloVersionRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setListModuloVersion(getModuloVersionRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardarVersion(ModuloBean bean) {
        try {
            bean.getObjetoModVer().setModulo(new Modulo(bean.getObjeto().getId()));
            bean.auditoriaGuardar(bean.getObjetoModVer());
            bean.getObjetoModVer().setId(getModuloVersionRemoto().insertar(bean.getObjetoModVer()));
            bean.addMensaje("El registro se creo correctamente");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

}
