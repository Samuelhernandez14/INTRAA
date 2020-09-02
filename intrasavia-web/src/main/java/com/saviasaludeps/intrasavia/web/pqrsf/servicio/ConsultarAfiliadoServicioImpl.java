/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.pqrsf.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.NovedadAfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PortabilidadRemoto;
import com.saviasaludeps.intrasavia.negocio.pqrsf.ConsultarAfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.pqrsf.PqrsfRemoto;
import com.saviasaludeps.intrasavia.negocio.reporteador.BaseDatosRemoto;
import com.saviasaludeps.intrasavia.web.pqrsf.bean.ConsultarAfiliadoBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
/**
 *
 * @author jperez
 */
public class ConsultarAfiliadoServicioImpl extends AccionesBO implements ConsultarAfiliadoServicioIface {
    
    private static final int BASE_DATOS_PQRSF = 3;

    private BaseDatosRemoto getBaseDatosRemoto() throws Exception {
        return (BaseDatosRemoto) RemotoEJB.getEJBRemoto("BaseDatosServicio", BaseDatosRemoto.class.getName());
    }
    
    private PqrsfRemoto getPqrsfRemotoExterno() throws Exception {
        return (PqrsfRemoto) RemotoEJB.getEJBRemotoExterno("PqrsfServicio", PqrsfRemoto.class.getName());
    }
    
    private MaestroRemoto getMaestroRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
        return (MaestroRemoto) object;
    }
    
    private AfiliadoRemoto getAfiliadoRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("AfiliadoServicio", AfiliadoRemoto.class.getName());
        return (AfiliadoRemoto) object;
    }

    private PortabilidadRemoto getPortabilidadRemoto() throws Exception {
        return (PortabilidadRemoto) RemotoEJB.getEJBRemoto("PortabilidadServicio", PortabilidadRemoto.class.getName());
    }
    
    private ConsultarAfiliadoRemoto getConsultarAfiliadoRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("ConsultarAfiliadoServicio", ConsultarAfiliadoRemoto.class.getName());
        return (ConsultarAfiliadoRemoto) object;
    }
    
    private NovedadAfiliadoRemoto getNovedadAfiliadoRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("NovedadAfiliadoServicio", NovedadAfiliadoRemoto.class.getName());
        return (NovedadAfiliadoRemoto) object;
    }

    @Override
    public void Accion(ConsultarAfiliadoBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                     switch (bean.getDoAccion()) {
                        case ConsultarAfiliadoBean.ACCION_BUSCAR_AFILIADOS:
                            buscarAfiliados(bean);
                            break;
                        case ConsultarAfiliadoBean.ACCION_VER_AFILIADO:
                            buscarAfiliado(bean);
                            break;
                        case ConsultarAfiliadoBean.ACCION_VER_HISTORICO_NOVEDADES:
                            buscarHistorialNovedades(bean);
                            break;
                    }                  
                    break;
                default:
                    break;
            }
            cargas(bean);
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    private void listar(ConsultarAfiliadoBean bean) {
        try {
            BaseDatos baseDatos = getBaseDatosRemoto().consultar(BASE_DATOS_PQRSF);
            bean.getParamConsulta().setCantidadRegistros(getPqrsfRemotoExterno().consultarCantidadLista(bean.getParamConsulta(), baseDatos));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void buscarAfiliado(ConsultarAfiliadoBean bean) {
        try {
              bean.setAfiliadoCompleto(getAfiliadoRemoto().consultar(bean.getObjeto().getId()));
              bean.setListaGrupoFamiliarAfiliado(getAfiliadoRemoto().consultarGrupoFamiliar(bean.getAfiliadoCompleto().getMaeTipoDocumento(), bean.getAfiliadoCompleto().getNumeroDocumento()));
              bean.setListaPortabilidadAfiliado(getPortabilidadRemoto().consultarPorAfiliado(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void buscarAfiliados(ConsultarAfiliadoBean bean) {
        try {
              bean.getParamConsulta().setCantidadRegistros(getConsultarAfiliadoRemoto().consultarCantidadLista(bean.getParamConsulta()));
              bean.setRegistros(getConsultarAfiliadoRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    
    private void cargas(ConsultarAfiliadoBean bean) {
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
    
    private void buscarHistorialNovedades(ConsultarAfiliadoBean bean) {
        try {
            bean.getParamConsultaHistorial().setCantidadRegistros(getNovedadAfiliadoRemoto().consultarCantidadLista(bean.getParamConsultaHistorial()));
            bean.setListaHistorialNovedad(getNovedadAfiliadoRemoto().consultarLista(bean.getParamConsultaHistorial()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void cargaInial(ConsultarAfiliadoBean bean) {
        try {
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_TIPO_DOCUMENTO));
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_TIPO_DOCUMENTO));    
            bean.setHashTiposGenero(getMaestroRemoto().consultarHashPorTipo(Maestro.GN_SEXO));
            bean.setHashOrigenAfiliado(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_ORIGEN_AFILIADO));
            bean.setHashEstadosAfiliacion(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_ESTADO_AFILIACION));
            bean.setHashGrupoPoblacional(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_GRUPO_POBLACIONAL));
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }


}
