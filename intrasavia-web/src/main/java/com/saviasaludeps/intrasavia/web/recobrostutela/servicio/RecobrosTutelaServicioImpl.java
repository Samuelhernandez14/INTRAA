/*
 * To change this license header, choose License Headers in Project Proobjties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.recobrostutela.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.recobrostutela.RecobroTutela;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.UsuarioRemoto;
import com.saviasaludeps.intrasavia.negocio.recobrostutelas.RecobroTutelaRemoto;
import com.saviasaludeps.intrasavia.web.recobrostutela.bean.RecobrosTutelaBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.ConfigGetIdPerfil;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.Util;


/**
 *
 * @author raul-palacios
 */
public class RecobrosTutelaServicioImpl extends AccionesBO implements RecobrosTutelaServicioIface {

    private RecobroTutelaRemoto getRecobroTutelaRemoto() throws Exception {
        return (RecobroTutelaRemoto) RemotoEJB.getEJBRemoto("RecobrosTutelaServicio", RecobroTutelaRemoto.class.getName());
    }
    
    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }
    
    private UsuarioRemoto getUsuarioRemoto() throws Exception {
        return (UsuarioRemoto) RemotoEJB.getEJBRemoto("UsuarioServicio", UsuarioRemoto.class.getName());
    }

    @Override
    public void Accion(RecobrosTutelaBean bean) {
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

    private void listar(RecobrosTutelaBean bean) {
        try {
            asignarFiltrosSegunPerfil(bean);
            bean.getParamConsulta().setCantidadRegistros(getRecobroTutelaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getRecobroTutelaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    

    private void ver(RecobrosTutelaBean bean) {
        try {
            bean.setObjeto(getRecobroTutelaRemoto().consultar(bean.getObjeto().getId()));
            bean.getObjeto().setEdadCal(Util.calcularEdad(bean.getObjeto().getFechaNacimiento()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(RecobrosTutelaBean bean) {
        try {
            bean.setObjeto(new RecobroTutela());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(RecobrosTutelaBean bean) {
        try {
            bean.setObjeto(getRecobroTutelaRemoto().consultar(bean.getObjeto().getId()));
            bean.getObjeto().setEdadCal(Util.calcularEdad(bean.getObjeto().getFechaNacimiento()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(RecobrosTutelaBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getRecobroTutelaRemoto().insertar(bean.getObjeto());
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(RecobrosTutelaBean bean) {
        try {
            getRecobroTutelaRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(RecobrosTutelaBean bean) {
        try {
            bean.setObjeto(getRecobroTutelaRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(RecobrosTutelaBean bean) {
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
        } catch (Exception e) {
            bean.addError("No fue posible cargar las listas de apoyo");
        }
    }

    @Override
    public void cargaInial(RecobrosTutelaBean bean) {
        try {
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.GN_TIPO_DOCUMENTO));
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.GN_TIPO_DOCUMENTO));
            bean.setListaTiposGenero(getMaestroRemoto().consultarPorTipo (Maestro.GN_SEXO));
            bean.setHashTiposGenero(getMaestroRemoto().consultarHashPorTipo(Maestro.GN_SEXO));
            bean.setListaTiposAmbito(getMaestroRemoto().consultarPorTipo (Maestro.REC_TUT_AMBITO));
            bean.setHashTiposAmbito(getMaestroRemoto().consultarHashPorTipo(Maestro.REC_TUT_AMBITO));
            bean.setListaTiposFallo(getMaestroRemoto().consultarPorTipo (Maestro.REC_TUT_FALLO_PLATAFORMA));
            bean.setHashTiposFallo(getMaestroRemoto().consultarHashPorTipo(Maestro.REC_TUT_FALLO_PLATAFORMA));
            bean.setListaTiposTecnologiaCubiertaFallo(getMaestroRemoto().consultarPorTipo (Maestro.REC_TUT_TECNOLOGIA_CUBIERTA_FALLO));
            bean.setHashTiposTecnologiaCubiertaFallo(getMaestroRemoto().consultarHashPorTipo(Maestro.REC_TUT_TECNOLOGIA_CUBIERTA_FALLO));
            bean.setListaTiposEstadoTecnologia(getMaestroRemoto().consultarPorTipo (Maestro.REC_TUT_ESTADO_TECNOLOGIA));
            bean.setHashTiposEstadoTecnologia(getMaestroRemoto().consultarHashPorTipo(Maestro.REC_TUT_ESTADO_TECNOLOGIA));
            bean.setListaTiposGrupoDeRiesgo(getMaestroRemoto().consultarPorTipo (Maestro.REC_TUT_GRUPO_RIESGO_PACIENTE));
            bean.setHashTiposGrupoDeRiesgo(getMaestroRemoto().consultarHashPorTipo(Maestro.REC_TUT_GRUPO_RIESGO_PACIENTE));
            bean.setListaDecisionDelEvaluador(getMaestroRemoto().consultarPorTipo (Maestro.REC_TUT_DECICISION_EVALUADOR_INTEGRA));
            bean.setHashDecisionDelEvaluador(getMaestroRemoto().consultarHashPorTipo(Maestro.REC_TUT_DECICISION_EVALUADOR_INTEGRA));
            bean.setListaDecisionDelRecobro(getMaestroRemoto().consultarPorTipo (Maestro.REC_TUT_DECISION_RECOBRO));
            bean.setHashDecisionDelRecobro(getMaestroRemoto().consultarHashPorTipo(Maestro.REC_TUT_DECISION_RECOBRO));
            bean.setListaUsuariosEvaluador(getUsuarioRemoto().consultarPorPerfil(bean.getConexion().getEmpresa().getId(), ConfigGetIdPerfil.ID_PERFIL_EVALUADOR ));
            bean.setHashUsuariosEvaluador(getUsuarioRemoto().consultarHashPorPerfil(bean.getConexion().getEmpresa().getId(), ConfigGetIdPerfil.ID_PERFIL_EVALUADOR ));
            bean.setListaUsuariosGestor(getUsuarioRemoto().consultarPorPerfil(bean.getConexion().getEmpresa().getId(), ConfigGetIdPerfil.ID_PERFIL_GESTOR));
            bean.setHashUsuariosGestor(getUsuarioRemoto().consultarHashPorPerfil(bean.getConexion().getEmpresa().getId(), ConfigGetIdPerfil.ID_PERFIL_GESTOR));
            bean.setListaUsuariosMedico(getUsuarioRemoto().consultarPorPerfil(bean.getConexion().getEmpresa().getId(), ConfigGetIdPerfil.ID_PERFIL_MEDICO_AUDITOR));
            bean.setHashUsuariosMedico(getUsuarioRemoto().consultarHashPorPerfil(bean.getConexion().getEmpresa().getId(), ConfigGetIdPerfil.ID_PERFIL_MEDICO_AUDITOR));
            bean.setListaTiposTecnologiaSolicitada(getMaestroRemoto().consultarPorTipo (Maestro.REC_TUT_TECNOLOGIA));
            bean.setHashTiposTecnologiaSolicitada(getMaestroRemoto().consultarHashPorTipo(Maestro.REC_TUT_TECNOLOGIA));
            bean.setListaTiposPrescripcionFormula(getMaestroRemoto().consultarPorTipo (Maestro.REC_TUT_PRESCRIPCION_FORMULA));
            bean.setHashTiposPrescripcionFormula(getMaestroRemoto().consultarHashPorTipo(Maestro.REC_TUT_PRESCRIPCION_FORMULA));
        } catch (Exception ex) {
        }
    }
    
    private void asignarFiltroPorIdUsuario(RecobrosTutelaBean bean){
      int idUsuario = bean.getConexion().getUsuario().getId();
      bean.getParamConsulta().getFiltros().put("idUsuario", idUsuario ); 
    }
    
    private void asignarFiltroPorEstadoRecobro(RecobrosTutelaBean bean){
      int idPerfilUsuarioAutenticado = bean.getConexion().getUsuario().getPerfil().getId();
      int idEstado = 0;
      if( ConfigGetIdPerfil.ID_PERFIL_GESTOR ==  idPerfilUsuarioAutenticado){
          idEstado = RecobroTutela.ESTADO_NO_EVALUADO;
      }
      if( ConfigGetIdPerfil.ID_PERFIL_EVALUADOR ==  idPerfilUsuarioAutenticado){
          idEstado = RecobroTutela.ESTADO_GESTIONADO_POR_GESTOR;
      }
      if( ConfigGetIdPerfil.ID_PERFIL_MEDICO_AUDITOR==  idPerfilUsuarioAutenticado){
          idEstado = RecobroTutela.ESTADO_GESTIONADO_POR_EVALUADOR;
      }
      if(idEstado > 0 ){
           bean.getParamConsulta().getFiltros().put("estadoRecobro", idEstado );
      }
    }
    
    private void asignarFiltrosSegunPerfil(RecobrosTutelaBean bean){
        if ( ConfigGetIdPerfil.ID_PERFIL_ADMINISTRADOR
                != bean.getConexion().getUsuario().getPerfil().getId() ) {
            if ( asignarFiltrosPorCargaInicial(bean) ) {
                asignarFiltroPorIdUsuario(bean);
                asignarFiltroPorEstadoRecobro(bean);
            }else{
                asignarIdPerfilarEdicionRegistro(bean);
            }
        }
    }
    
    private boolean asignarFiltrosPorCargaInicial(RecobrosTutelaBean bean){
        return bean.getParamConsulta().getFiltros().isEmpty();
    }
    
    private void asignarIdPerfilarEdicionRegistro(RecobrosTutelaBean bean){
       int idUsuario = bean.getConexion().getUsuario().getId();
       bean.getParamConsulta().getFiltros().put("IdUsuarioPerfilarEdicion", idUsuario ); 
    }
    
}
