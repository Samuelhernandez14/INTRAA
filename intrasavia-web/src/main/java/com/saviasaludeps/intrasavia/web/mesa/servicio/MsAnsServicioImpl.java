/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.mesa.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestro;
import com.saviasaludeps.intrasavia.dominio.administracion.GnMaestroTipo;
import com.saviasaludeps.intrasavia.dominio.mesa.MsAns;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.mesa.MsAnsRemoto;
import com.saviasaludeps.intrasavia.web.mesa.bean.MsAnsBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.Date;

/**
 *
 * @author sgiraldov
 */
public class MsAnsServicioImpl extends AccionesBO implements MsAnsServicioIface {
    
    private MsAnsRemoto getMsAnsRemoto() throws Exception {
        return (MsAnsRemoto) RemotoEJB.getEJBRemoto("MsAnsServicio", MsAnsRemoto.class.getName());
    }
    
    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    @Override
    public void Accion(MsAnsBean bean) {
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
                default:
                    break;
            }
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    @Override
    public void cargaInicial(MsAnsBean bean) {
        try {
            bean.setListaMaeGrupos(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.MS_GRUPO));
            bean.setListaMaeSubgrupos(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.MS_SUBGRUPO));
            bean.setListaMaeTipoTikets(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.MS_TIPO_TIKET));
            bean.setListaMaePrioridades(getMaestroRemoto().consultarPorTipo(GnMaestroTipo.MS_PRIORIDAD));
        } catch (Exception e) {
        }
    }

    private void listar(MsAnsBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getMsAnsRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getMsAnsRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError("Hubo un error al listar, favor contactar al adminitrador");
        }
    }

    private void ver(MsAnsBean bean) {
        try {
            bean.setObjeto(getMsAnsRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError("Hubo un error al ver, favor contactar al adminitrador");
        }
    }

    private void crear(MsAnsBean bean) {
        try {
            bean.setObjeto(new MsAns());
            bean.getObjeto().setActivo(true);
        } catch (Exception e) {
            bean.addError("Hubo un error al crear, favor contactar con el adminitrador");
        }
    }

    private void guardar(MsAnsBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            if (bean.getObjeto().getMaeGrupo() != null) {
                bean.getObjeto().setMaeGrupoId(bean.getObjeto().getMaeGrupo().getId());
                bean.getObjeto().setMaeGrupoCodigo(bean.getObjeto().getMaeGrupo().getValor());
                bean.getObjeto().setMaeGrupoValor(bean.getObjeto().getMaeGrupo().getNombre());              
            }
            if (bean.getObjeto().getMaeSubGrupo() != null) {
                bean.getObjeto().setMaeSubGrupoId(bean.getObjeto().getMaeSubGrupo().getId());
                bean.getObjeto().setMaeSubGrupoCodigo(bean.getObjeto().getMaeSubGrupo().getValor());
                bean.getObjeto().setMaeSubGrupoValor(bean.getObjeto().getMaeSubGrupo().getNombre());              
            }
            if (bean.getObjeto().getMaeTipoTiket() != null) {
                bean.getObjeto().setMaeTipoTiketId(bean.getObjeto().getMaeTipoTiket().getId());
                bean.getObjeto().setMaeTipoTiketCodigo(bean.getObjeto().getMaeTipoTiket().getValor());
                bean.getObjeto().setMaeTipoTiketValor(bean.getObjeto().getMaeTipoTiket().getNombre());              
            }
            if (bean.getObjeto().getMaePrioridad() != null) {
                bean.getObjeto().setMaePrioridadId(bean.getObjeto().getMaePrioridad().getId());
                bean.getObjeto().setMaePrioridadCodigo(bean.getObjeto().getMaePrioridad().getValor());
                bean.getObjeto().setMaePrioridadValor(bean.getObjeto().getMaePrioridad().getNombre());              
            }
            getMsAnsRemoto().insertar(bean.getObjeto());
        } catch (Exception e) {
            bean.addError("Hubo un error guardando, favor contactar al adminitrador");
        }
    }

    private void editar(MsAnsBean bean) {
        try {
            bean.setObjeto(getMsAnsRemoto().consultar(bean.getObjeto().getId()));
            if (bean.getObjeto().getMaeGrupoId() > 0) {
                bean.getObjeto().setMaeGrupo(new GnMaestro(bean.getObjeto().getMaeGrupoId()));
                bean.getObjeto().getMaeGrupo().setNombre(bean.getObjeto().getMaeGrupoValor());
                bean.getObjeto().getMaeGrupo().setValor(bean.getObjeto().getMaeGrupoCodigo());
            }
            if (bean.getObjeto().getMaeSubGrupoId() > 0) {
                bean.getObjeto().setMaeSubGrupo(new GnMaestro(bean.getObjeto().getMaeSubGrupoId()));
                bean.getObjeto().getMaeSubGrupo().setNombre(bean.getObjeto().getMaeSubGrupoValor());
                bean.getObjeto().getMaeSubGrupo().setValor(bean.getObjeto().getMaeSubGrupoCodigo());
            }
            if (bean.getObjeto().getMaeTipoTiketId() > 0) {
                bean.getObjeto().setMaeTipoTiket(new GnMaestro(bean.getObjeto().getMaeTipoTiketId()));
                bean.getObjeto().getMaeTipoTiket().setNombre(bean.getObjeto().getMaeTipoTiketValor());
                bean.getObjeto().getMaeTipoTiket().setValor(bean.getObjeto().getMaeTipoTiketCodigo());
            }
            if (bean.getObjeto().getMaePrioridadId() > 0) {
                bean.getObjeto().setMaePrioridad(new GnMaestro(bean.getObjeto().getMaePrioridadId()));
                bean.getObjeto().getMaePrioridad().setNombre(bean.getObjeto().getMaePrioridadValor());
                bean.getObjeto().getMaePrioridad().setValor(bean.getObjeto().getMaePrioridadCodigo());
            }
        } catch (Exception e) {
            bean.addError("Hubo un error al editar, favor contactar con el adminitrador");
        }
    }

    private void modificar(MsAnsBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            if (bean.getObjeto().getMaeGrupo() != null) {
                bean.getObjeto().setMaeGrupoId(bean.getObjeto().getMaeGrupo().getId());
                bean.getObjeto().setMaeGrupoCodigo(bean.getObjeto().getMaeGrupo().getValor());
                bean.getObjeto().setMaeGrupoValor(bean.getObjeto().getMaeGrupo().getNombre());              
            }
            if (bean.getObjeto().getMaeSubGrupo() != null) {
                bean.getObjeto().setMaeSubGrupoId(bean.getObjeto().getMaeSubGrupo().getId());
                bean.getObjeto().setMaeSubGrupoCodigo(bean.getObjeto().getMaeSubGrupo().getValor());
                bean.getObjeto().setMaeSubGrupoValor(bean.getObjeto().getMaeSubGrupo().getNombre());              
            }
            if (bean.getObjeto().getMaeTipoTiket() != null) {
                bean.getObjeto().setMaeTipoTiketId(bean.getObjeto().getMaeTipoTiket().getId());
                bean.getObjeto().setMaeTipoTiketCodigo(bean.getObjeto().getMaeTipoTiket().getValor());
                bean.getObjeto().setMaeTipoTiketValor(bean.getObjeto().getMaeTipoTiket().getNombre());              
            }
            if (bean.getObjeto().getMaePrioridad() != null) {
                bean.getObjeto().setMaePrioridadId(bean.getObjeto().getMaePrioridad().getId());
                bean.getObjeto().setMaePrioridadCodigo(bean.getObjeto().getMaePrioridad().getValor());
                bean.getObjeto().setMaePrioridadValor(bean.getObjeto().getMaePrioridad().getNombre());              
            }
            getMsAnsRemoto().actualizar(bean.getObjeto());
        } catch (Exception e) {
            bean.addError("Hubo un error al modificar, favor contactar con el adminitrador");
        }
    }

    private void borrar(MsAnsBean bean) {
        try {
            bean.setObjeto(getMsAnsRemoto().consultar(bean.getObjeto().getId()));
            bean.getObjeto().setActivo(false);
            bean.getObjeto().setUsuarioElimina(bean.getConexion().getUsuario().getUsuarioNombre());
            bean.getObjeto().setFechaHoraElimina(new Date());
            bean.getObjeto().setTerminalElimina(bean.getConexion().getIp());
            bean.auditoriaModificar(bean.getObjeto());
            getMsAnsRemoto().actualizar(bean.getObjeto());
        } catch (Exception e) {
            bean.addError("Hubo un error al borrar, favor contactar con el adminitrador");
        }
    }
    
}
