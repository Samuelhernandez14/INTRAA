/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliados;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.UbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PortabilidadRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PrestadoresRemoto;
import com.saviasaludeps.intrasavia.web.aseguramiento.bean.PortabilidadBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jaime Andres Olarte
 */
public class PortabilidadServicioImpl extends AccionesBO implements PortabilidadServicioIface {

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    private PortabilidadRemoto getPortabilidadRemoto() throws Exception {
        return (PortabilidadRemoto) RemotoEJB.getEJBRemoto(("PortabilidadServicio"), PortabilidadRemoto.class.getName());
    }

    private UbicacionRemoto getUbicacionRemoto() throws Exception {
        return (UbicacionRemoto) RemotoEJB.getEJBRemoto(("UbicacionServicio"), UbicacionRemoto.class.getName());
    }

    private PrestadoresRemoto getPrestadoresRemoto() throws Exception {
        return (PrestadoresRemoto) RemotoEJB.getEJBRemoto("PrestadoresServicio", PrestadoresRemoto.class.getName());
    }

    private AfiliadoRemoto getAfiliadoRemoto() throws Exception {
        return (AfiliadoRemoto) RemotoEJB.getEJBRemoto("AfiliadoServicio", AfiliadoRemoto.class.getName());
    }

    @Override
    public void Accion(PortabilidadBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_ADICIONAL_2:
                    consultarAfiliado(bean);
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
                case Url.ACCION_VER:
                    ver(bean);
                    break;
            }
        }
    }

    @Override
    public void cargaInial(PortabilidadBean bean) {
        try {
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setListaTiposGenero(getMaestroRemoto().consultarPorTipo(Maestro.SEXO));
            bean.setHashTiposGenero(getMaestroRemoto().consultarHashPorTipo(Maestro.SEXO));
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.TIPO_DOCUMENTO));
            bean.setHashMapMunicipio(getUbicacionRemoto().consultarMunicipios());
            bean.setUbicaciones(getUbicacionRemoto().consultarTodosMunicipios());
//            bean.setListCntPrestadorSedes(getPrestadoresRemoto().consultarListaSedes(PortabilidadBean.IDENTIFICADOR_DIVIPOLA_POR_DEFECTO));
            bean.setListaEstadosAfiliacion(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_ESTADO_AFILIACION));
            bean.setHashEstadoPortabilidad(new HashMap<Integer, String>());
            bean.getHashEstadoPortabilidad().put(1, "En Trámite");
            bean.getHashEstadoPortabilidad().put(2, "Aprobada");
            bean.getHashEstadoPortabilidad().put(3, "Rechazada");
            bean.getHashEstadoPortabilidad().put(4, "Cancelada x Usuario");
            bean.getHashEstadoPortabilidad().put(5, "Finalizada");
            bean.setHashOrigenPortabilidad(new HashMap<Integer, String>());
            bean.getHashOrigenPortabilidad().put(1, "Correo Electrónico");
            bean.getHashOrigenPortabilidad().put(2, "Telefónica");
            bean.getHashOrigenPortabilidad().put(3, "Página web");
            bean.getHashOrigenPortabilidad().put(4, "Solicitud Personal");
            bean.setHashTipoPortabilidad(new HashMap<Integer, String>());
            bean.getHashTipoPortabilidad().put(1, "Transitoria");
            bean.getHashTipoPortabilidad().put(2, "Temporal");
            bean.getHashTipoPortabilidad().put(3, "Permenente");

        } catch (Exception ex) {
            Logger.getLogger(PortabilidadServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void listar(PortabilidadBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getPortabilidadRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getPortabilidadRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void listarSedesMunicpio(PortabilidadBean bean, String divipoliMunicipio) {
        try {
            bean.setListCntPrestadorSedes(getPrestadoresRemoto().consultarListaSedes(divipoliMunicipio));
        } catch (Exception ex) {
            Logger.getLogger(PortabilidadServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void consultarAfiliado(PortabilidadBean bean) {
        try {
            if (super.ValidarSesion(bean)) {
                boolean validado = true;
                AsegAfiliados asegAfiliados = getAfiliadoRemoto().consultar(bean.getObjeto().getAsegAfiliadosId().getMaeTipoDocumentoId(),
                        bean.getObjeto().getAsegAfiliadosId().getNumeroDocumento());

                if (asegAfiliados == null || asegAfiliados.getId() == null || asegAfiliados.getId() == 0) {
                    validado = false;
                    bean.addError("No se encontro ningún afiliado.");
                }

                if (asegAfiliados.getId() != null && asegAfiliados.getMaeEstadoAfiliacionId() != PortabilidadBean.IDENTIFICADOR_ESTADO_ACTIVO_AFILIACION) {
                    validado = false;
                    bean.addError("El afiliado con número de documento " + asegAfiliados.getNumeroDocumento() + ", no se encuentra en estado activo.");
                }

//                if (!asegAfiliados.getRegimen().equals(PortabilidadBean.IDENTIFICADOR_REGIMEN_SUBSIDIADO)) {
//                    validado = false;
//                    bean.addError("El afiliado con número de documento " + asegAfiliados.getNumeroDocumento() + ", no es regimen Subsidiado");
//                }

                List<AsegPortabilidad> listPortabilidad = getPortabilidadRemoto().consultarPorAfiliado(asegAfiliados.getId());
                if (listPortabilidad.size() != 0) {
                    for (AsegPortabilidad asegPortabilidad : listPortabilidad) {
                        if (asegPortabilidad.getEstadoPortabilidad().equals("" + AsegPortabilidad.ESTADO_APROBADA)) {
                            validado = false;
                            bean.addError("El Afiliado con número de documento " + asegAfiliados.getNumeroDocumento() + ", tiene una portabilidad en estado aprobada; si desea generar una nueva portabilidad deberá cancelar la actual.");
                            break;
                        }
                    }
                }

                if (validado) {
                    bean.getObjeto().setAsegAfiliadosId(asegAfiliados);
                }

            }

        } catch (Exception ex) {
            Logger.getLogger(PortabilidadServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void guardar(PortabilidadBean bean) {
        try {
            int id = 0;
            bean.auditoriaGuardar(bean.getObjeto());
            id = getPortabilidadRemoto().insertar(bean.getObjeto());

            bean.auditoriaModificar(bean.getObjeto().getAsegAfiliadosId());
            if (id != 0 && bean.getObjeto().getEstadoPortabilidad().equals("" + AsegPortabilidad.ESTADO_APROBADA)) {                
                bean.getObjeto().getAsegAfiliadosId().setTienePortabilidad(Boolean.TRUE);
                bean.getObjeto().getAsegAfiliadosId().setFechaPortabilidad(bean.getObjeto().getPeriodoFinal());
                bean.getObjeto().getAsegAfiliadosId().setPortabilidadPrestadorSedesId(new CntPrestadorSedes(bean.getObjeto().getCntPrestadorSedesId().getId()));           
            }
            getAfiliadoRemoto().actualizar(bean.getObjeto().getAsegAfiliadosId());

            if (id != 0) {
                String estado = "";

                switch (bean.getObjeto().getEstadoPortabilidad()) {
                    case "" + AsegPortabilidad.ESTADO_EN_TRAMITE:
                        estado = "En Trámite";
                        break;
                    case "" + AsegPortabilidad.ESTADO_APROBADA:
                        estado = "Aprobada";
                        break;
                    case "" + AsegPortabilidad.ESTADO_RECHAZADA:
                        estado = "Rechazada";
                        break;
                    case "" + AsegPortabilidad.ESTADO_CANCELADA_USUARIO:
                        estado = "Cancelada x Usuario";
                        break;                    
                    case "" + AsegPortabilidad.ESTADO_FINALIZADA:
                        estado = "Finalizada";
                        break;
                    
                }

                bean.addMensaje("Portabilidad #" + id + " guardada de manera exitosa con estado " + estado);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(PortabilidadBean bean) {
        if (super.ValidarSesion(bean)) {
            try {
                bean.setObjeto(getPortabilidadRemoto().consultar(bean.getPortabilidadSeleccionada().getId()));

                if (bean.getObjeto() != null) {
                    bean.getObjeto().setAsegAfiliadosId(getAfiliadoRemoto().consultar(bean.getPortabilidadSeleccionada().getAsegAfiliadosId().getMaeTipoDocumentoId(),
                            bean.getPortabilidadSeleccionada().getAsegAfiliadosId().getNumeroDocumento()));
                } else {
                    bean.setObjeto(new AsegPortabilidad());
                }
            } catch (Exception ex) {
                Logger.getLogger(PortabilidadServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    private void modificar(PortabilidadBean bean) {
        if (super.ValidarSesion(bean)) {
            try {
                bean.auditoriaModificar(bean.getObjeto());
                bean.getObjeto().setUsuarioCancela(bean.getObjeto().getUsuarioModifica());
                getPortabilidadRemoto().actualizar(bean.getObjeto());

                if (bean.getObjeto().getEstadoPortabilidad().equals("" + AsegPortabilidad.ESTADO_CANCELADA_USUARIO)
                        || bean.getObjeto().getEstadoPortabilidad().equals("" + AsegPortabilidad.ESTADO_RECHAZADA)
                        || bean.getObjeto().getEstadoPortabilidad().equals("" + AsegPortabilidad.ESTADO_FINALIZADA)) {
                    bean.auditoriaModificar(bean.getObjeto().getAsegAfiliadosId());
                    bean.getObjeto().getAsegAfiliadosId().setTienePortabilidad(null);
                    bean.getObjeto().getAsegAfiliadosId().setFechaPortabilidad(null);
                    bean.getObjeto().getAsegAfiliadosId().setPortabilidadPrestadorSedesId(null);
                    getAfiliadoRemoto().actualizar(bean.getObjeto().getAsegAfiliadosId());
                }

                if (bean.getObjeto().getEstadoPortabilidad().equals("" + AsegPortabilidad.ESTADO_APROBADA)) {
                    bean.auditoriaModificar(bean.getObjeto().getAsegAfiliadosId());
                    bean.getObjeto().getAsegAfiliadosId().setTienePortabilidad(Boolean.TRUE);
                    bean.getObjeto().getAsegAfiliadosId().setFechaPortabilidad(bean.getObjeto().getPeriodoFinal());
                    bean.getObjeto().getAsegAfiliadosId().setPortabilidadPrestadorSedesId(new CntPrestadorSedes(bean.getObjeto().getCntPrestadorSedesId().getId()));
                    getAfiliadoRemoto().actualizar(bean.getObjeto().getAsegAfiliadosId());
                }

                bean.addMensaje("Se actualizó un registro de manera exitosa");
            } catch (Exception ex) {
                Logger.getLogger(PortabilidadServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    private void borrar(PortabilidadBean bean) {

        if (super.ValidarSesion(bean)) {
            try {
                AsegPortabilidad asegPortabilidad = getPortabilidadRemoto().eliminar(bean.getPortabilidadSeleccionada().getId());

                if (asegPortabilidad != null) {
                    bean.addMensaje("Se eliminó un registro de manera exitosa");
                }
            } catch (Exception ex) {
                Logger.getLogger(PortabilidadServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    private void ver(PortabilidadBean bean) {
        if (super.ValidarSesion(bean)) {
            try {
                bean.setObjeto(getPortabilidadRemoto().consultar(bean.getPortabilidadSeleccionada().getId()));

                if (bean.getObjeto() != null) {
                    bean.getObjeto().setAsegAfiliadosId(getAfiliadoRemoto().consultar(bean.getPortabilidadSeleccionada().getAsegAfiliadosId().getMaeTipoDocumentoId(),
                            bean.getPortabilidadSeleccionada().getAsegAfiliadosId().getNumeroDocumento()));
                } else {
                    bean.setObjeto(new AsegPortabilidad());
                }
            } catch (Exception ex) {
                Logger.getLogger(PortabilidadServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

}
