/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.ReportePortabilidad;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PortabilidadRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PrestadoresRemoto;
import com.saviasaludeps.intrasavia.web.aseguramiento.bean.PortabilidadBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AsegUbicacionRemoto;
import java.util.Calendar;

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

    private AsegUbicacionRemoto getUbicacionRemoto() throws Exception {
        return (AsegUbicacionRemoto) RemotoEJB.getEJBRemoto(("AsegUbicacionServicio"), AsegUbicacionRemoto.class.getName());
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
                    generarCertificado(bean);
                    break;
                case Url.ACCION_ADICIONAL_3:
                    reportePortabilidad(bean);
                    break;
                
            }
            cargas(bean);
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
    public List<CntPrestadorSede> listarSedesPorMunicipio(String divipoliMunicipio) throws Exception{
        return getPrestadoresRemoto().consultarListaSedes(divipoliMunicipio);
    }

    @Override
    public AsegAfiliado consultarAfiliado(int tipoDocumento, String numeroDocumento) throws Exception{
        AsegAfiliado asegAfiliados = getPortabilidadRemoto().consultarAfiliado(tipoDocumento, numeroDocumento);
            if (asegAfiliados == null) {
                throw new Exception("No se encontro ningún afiliado");
            } else {
                if (asegAfiliados.getId() != null && asegAfiliados.getMaeEstadoAfiliacion() != PortabilidadBean.IDENTIFICADOR_ESTADO_ACTIVO_AFILIACION) {
                    throw new Exception("El afiliado con número de documento " + asegAfiliados.getNumeroDocumento() + ", no se encuentra en estado activo");
                }
                List<AsegPortabilidad> listPortabilidad = getPortabilidadRemoto().consultarPorAfiliado(asegAfiliados.getId());
                if (!listPortabilidad.isEmpty()) {
                    for (AsegPortabilidad asegPortabilidad : listPortabilidad) {
                        if (asegPortabilidad.getEstadoPortabilidad() == AsegPortabilidad.ESTADO_APROBADA) {
                            throw new Exception("El Afiliado con número de documento " + asegAfiliados.getNumeroDocumento() + ", tiene una portabilidad en estado aprobada; si desea generar una nueva portabilidad deberá cancelar la actual.");
                        }
                    }
                }
            }
            return asegAfiliados;        
    }


    private void ver(PortabilidadBean bean) {
        try {
            bean.setObjeto(getPortabilidadRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(PortabilidadBean bean) {
        try {
            bean.setObjeto(new AsegPortabilidad());
            bean.getObjeto().setAsegAfiliado(new AsegAfiliado());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(PortabilidadBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            bean.getObjeto().setId(getPortabilidadRemoto().insertar(bean.getObjeto()));
            //Actualizar afiliado            
            if (bean.getObjeto().getEstadoPortabilidad() == AsegPortabilidad.ESTADO_APROBADA) {
                bean.auditoriaModificar(bean.getObjeto().getAsegAfiliado());
                bean.getObjeto().getAsegAfiliado().setTienePortabilidad(true);
                bean.getObjeto().getAsegAfiliado().setFechaPortabilidad(bean.getObjeto().getPeriodoFinal());
                bean.getObjeto().getAsegAfiliado().setPortabilidadPrestadorSede(new CntPrestadorSede(bean.getObjeto().getCntPrestadorSede().getId()));
                bean.getObjeto().getAsegAfiliado().setModeloLiquidacion("1");
                getAfiliadoRemoto().actualizarAfiliadoPortabilidad(bean.getObjeto().getAsegAfiliado());
            }            
            bean.addMensaje("Portabilidad con radicado #" + bean.getObjeto().getId() + " fue guardada de manera exitosa con estado " + bean.getEstadoPortabilidad(bean.getObjeto().getEstadoPortabilidad()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(PortabilidadBean bean) {
        try {
            bean.setObjeto(getPortabilidadRemoto().consultar(bean.getObjeto().getId()));
            Date fecha = bean.getObjeto().getFechaSolicitudProrroga() == null ? new Date()
                                    : bean.getObjeto().getFechaSolicitudProrroga();
             bean.getObjeto().setFechaSolicitudProrroga(fecha);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(PortabilidadBean bean) {
        try {
            if(bean.getObjeto().getEstadoPortabilidad() == AsegPortabilidad.ESTADO_CANCELADA_USUARIO){
                bean.getObjeto().setFechaCancelacion(new Date());
                bean.getObjeto().setUsuarioCancela(bean.getConexion().getUsuario().getUsuarioNombre());
            }
            bean.auditoriaModificar(bean.getObjeto());
            getPortabilidadRemoto().actualizar(bean.getObjeto());
            switch (bean.getObjeto().getEstadoPortabilidad()) {
                case AsegPortabilidad.ESTADO_CANCELADA_USUARIO:
                    bean.getObjeto().setUsuarioCancela(bean.getObjeto().getUsuarioModifica());
                    if (bean.getObjeto().getEstadoInicialPortab() == AsegPortabilidad.ESTADO_APROBADA) {
                        bean.getObjeto().getAsegAfiliado().setTienePortabilidad(false);
                        bean.getObjeto().getAsegAfiliado().setFechaPortabilidad(null);
                        bean.getObjeto().getAsegAfiliado().setPortabilidadPrestadorSede(null);
                        getAfiliadoRemoto().actualizarAfiliadoPortabilidad(bean.getObjeto().getAsegAfiliado());
                    }
                    break;
                case AsegPortabilidad.ESTADO_FINALIZADA:
                    bean.auditoriaModificar(bean.getObjeto().getAsegAfiliado());
                    bean.getObjeto().getAsegAfiliado().setTienePortabilidad(false);
                    bean.getObjeto().getAsegAfiliado().setFechaPortabilidad(null);
                    bean.getObjeto().getAsegAfiliado().setPortabilidadPrestadorSede(null);
                    getAfiliadoRemoto().actualizarAfiliadoPortabilidad(bean.getObjeto().getAsegAfiliado());
                    break;
                case AsegPortabilidad.ESTADO_APROBADA:
                    bean.auditoriaModificar(bean.getObjeto().getAsegAfiliado());
                    bean.getObjeto().getAsegAfiliado().setTienePortabilidad(true);
                    bean.getObjeto().getAsegAfiliado().setFechaPortabilidad(bean.getObjeto().getPeriodoFinal());
                    bean.getObjeto().getAsegAfiliado().setPortabilidadPrestadorSede(new CntPrestadorSede(bean.getObjeto().getCntPrestadorSede().getId()));
                    bean.getObjeto().getAsegAfiliado().setModeloLiquidacion("1");
                    getAfiliadoRemoto().actualizarAfiliadoPortabilidad(bean.getObjeto().getAsegAfiliado());
                    break;
                case AsegPortabilidad.ESTADO_PRORROGA:
                    AsegAfiliado asegAfiliados = bean.getObjeto().getAsegAfiliado();
                    if (asegAfiliados == null) {
                        throw new Exception("No se encontro ningún afiliado");
                    } else {
                        if (asegAfiliados.getId() != null && asegAfiliados.getMaeEstadoAfiliacion() != PortabilidadBean.IDENTIFICADOR_ESTADO_ACTIVO_AFILIACION) {
                            throw new Exception("El afiliado con número de documento " + asegAfiliados.getNumeroDocumento() + ", no se encuentra en estado activo");
                        }
                        List<AsegPortabilidad> listPortabilidad = getPortabilidadRemoto().consultarPorAfiliado(asegAfiliados.getId());
                        if (!listPortabilidad.isEmpty()) {
                            for (AsegPortabilidad asegPortabilidad : listPortabilidad) {
                                if (asegPortabilidad.getEstadoPortabilidad() == AsegPortabilidad.ESTADO_APROBADA) {
                                    throw new Exception("El Afiliado con número de documento " + asegAfiliados.getNumeroDocumento() + ", tiene una portabilidad en estado aprobada; si desea generar una nueva portabilidad deberá cancelar la actual.");
                                }
                            }
                        }
                    }
                    break;
            }
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(PortabilidadBean bean) {
        try {
            bean.setObjeto(getPortabilidadRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void generarCertificado(PortabilidadBean bean) {
        try {
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(PortabilidadBean bean) {
        try {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:
                    //Estado
                    bean.setHashEstadoPortabilidadInterno(new LinkedHashMap());
                    bean.getHashEstadoPortabilidadInterno().put(AsegPortabilidad.ESTADO_EN_TRAMITE, "En Trámite");
                    bean.getHashEstadoPortabilidadInterno().put(AsegPortabilidad.ESTADO_APROBADA, "Aprobada");
                    break;
                case Url.ACCION_EDITAR:
                    //Estado
                    bean.setHashEstadoPortabilidadInterno(new LinkedHashMap());

                    switch (bean.getObjeto().getEstadoPortabilidad()) {
                        case AsegPortabilidad.ESTADO_APROBADA:
                            Date fecha = bean.getObjeto().getFechaSolicitudProrroga() == null ? new Date()
                                    : bean.getObjeto().getFechaSolicitudProrroga();
                            bean.getObjeto().setFechaSolicitudProrroga(fecha);
                            bean.getObjeto().setObservacionProrroga("");

                            Date fechaActual = new Date();
                            Date fechFinalizacion = bean.getObjeto().getPeriodoFinal();
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(fechFinalizacion);
                            calendar.add(Calendar.HOUR_OF_DAY, 23);
                            calendar.add(Calendar.MINUTE, 59);
                            fechFinalizacion = calendar.getTime();

                            if (fechFinalizacion.after(fechaActual)) {
                                long diff = fechFinalizacion.getTime() - fechaActual.getTime();
                                long diasVencimiento = diff / 1000 / 60 / 60 / 24;
                                if (diasVencimiento >= 0 && PortabilidadBean.LIMITE_HABILITACION_ESTADO_APROBADO >= diasVencimiento) {
                                    bean.getHashEstadoPortabilidadInterno().put(AsegPortabilidad.ESTADO_PRORROGA, AsegPortabilidad.ESTADO_PRORROGA_STRING);
                                }
                            }
                            bean.getHashEstadoPortabilidadInterno().put(AsegPortabilidad.ESTADO_CANCELADA_USUARIO, "Cancelada x Usuario");
                            break;
                        case AsegPortabilidad.ESTADO_EN_TRAMITE:
                            bean.getHashEstadoPortabilidadInterno().put(AsegPortabilidad.ESTADO_APROBADA, "Aprobada");
                            bean.getHashEstadoPortabilidadInterno().put(AsegPortabilidad.ESTADO_RECHAZADA, "Rechazada");
                            bean.getHashEstadoPortabilidadInterno().put(AsegPortabilidad.ESTADO_CANCELADA_USUARIO, "Cancelada x Usuario");
                            break;
                        case AsegPortabilidad.ESTADO_FINALIZADA:
                            bean.getHashEstadoPortabilidadInterno().put(AsegPortabilidad.ESTADO_PRORROGA, AsegPortabilidad.ESTADO_PRORROGA_STRING);
                            break;
                        case AsegPortabilidad.ESTADO_PRORROGA:
                            if (bean.getObjeto().getFechaSolicitudProrrogaAnterior() != null
                                    && (bean.getObjeto().getMesesProrrogaAnterior()!= null &&
                                    bean.getObjeto().getMesesProrrogaAnterior() > 0)) {
                                bean.getObjeto().setHayProrrogaAnterior(true);
                                bean.getObjeto().setFechaSolicitudProrroga(new Date());
                            }
                            bean.getHashEstadoPortabilidadInterno().put(AsegPortabilidad.ESTADO_PRORROGA, AsegPortabilidad.ESTADO_PRORROGA_STRING);
                            bean.getHashEstadoPortabilidadInterno().put(AsegPortabilidad.ESTADO_CANCELADA_USUARIO, "Cancelada x Usuario");
                            break;
                        default:
                            break;
                    }
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
             bean.addError(e.getMessage());
        }
    }

    @Override
    public void cargaInial(PortabilidadBean bean) {
        try {
            //Maestro Tipo Documento
            List<Maestro> listaTipoDocumentos = getMaestroRemoto().consultarPorTipo(Maestro.ASEG_TIPO_DOCUMENTO);
            HashMap<Integer, Maestro> hashTipoDocumentos = new HashMap();
            for (Maestro m : listaTipoDocumentos) {
                hashTipoDocumentos.put(m.getId(), m);
            }
            bean.setListaTiposDocumento(listaTipoDocumentos);
            bean.setHashTiposDocumento(hashTipoDocumentos);
            //Maestro Sexo(Genero)
            List<Maestro> listaSexos = getMaestroRemoto().consultarPorTipo(Maestro.GN_SEXO);
            HashMap<Integer, Maestro> hashSexos = new HashMap();
            for (Maestro m : listaSexos) {
                hashSexos.put(m.getId(), m);
            }
            bean.setListaTiposGenero(listaSexos);
            bean.setHashTiposGenero(hashSexos);
            //Maestro Estado afiliación
            List<Maestro> listaEstadoAfiliacion = getMaestroRemoto().consultarPorTipo(Maestro.ASEG_ESTADO_AFILIACION);
            HashMap<Integer, Maestro> hashEstadoAfiliacion = new HashMap();
            for (Maestro m : listaEstadoAfiliacion) {
                hashEstadoAfiliacion.put(m.getId(), m);
            }
            bean.setListaEstadosAfiliacion(listaEstadoAfiliacion);
            bean.setHashEstadosAfiliacion(hashEstadoAfiliacion);
            
            //Ubicaciones
            bean.setHashUbicaciones(getUbicacionRemoto().consultarMunicipios());
            bean.setListaUbicaciones(getUbicacionRemoto().consultarTodosMunicipios());
//            bean.setListCntPrestadorSedes(getPrestadoresRemoto().consultarListaSedes(PortabilidadBean.IDENTIFICADOR_DIVIPOLA_POR_DEFECTO));
            
            //Tipo
            bean.setHashTipoPortabilidad(new LinkedHashMap());
            bean.getHashTipoPortabilidad().put(AsegPortabilidad.TIPO_OCASIONAL, "Ocasional");
            bean.getHashTipoPortabilidad().put(AsegPortabilidad.TIPO_TEMPORTAL, "Temporal");
            bean.getHashTipoPortabilidad().put(AsegPortabilidad.TIPO_PERMANENTE, "Permanente");
            //Origen
            bean.setHashOrigenPortabilidad(new LinkedHashMap());
            bean.getHashOrigenPortabilidad().put(AsegPortabilidad.ORIGEN_CORREO_ELECTRONICO, "Correo Electrónico");
            bean.getHashOrigenPortabilidad().put(AsegPortabilidad.ORIGEN_TELEFOO, "Telefónica");
            bean.getHashOrigenPortabilidad().put(AsegPortabilidad.ORIGEN_PAGINA_WEB, "Página Web");
            bean.getHashOrigenPortabilidad().put(AsegPortabilidad.ORIGEN_SOLICITUD_PERSONAL, "Solicitud Personal");
            //Estado
            bean.setHashEstadoPortabilidad(new LinkedHashMap());
            bean.getHashEstadoPortabilidad().put(AsegPortabilidad.ESTADO_EN_TRAMITE, "En Trámite");
            bean.getHashEstadoPortabilidad().put(AsegPortabilidad.ESTADO_APROBADA, "Aprobada");
            bean.getHashEstadoPortabilidad().put(AsegPortabilidad.ESTADO_RECHAZADA, "Rechazada");
            bean.getHashEstadoPortabilidad().put(AsegPortabilidad.ESTADO_CANCELADA_USUARIO, "Cancelada x Usuario");
            bean.getHashEstadoPortabilidad().put(AsegPortabilidad.ESTADO_PRORROGA, AsegPortabilidad.ESTADO_PRORROGA_STRING);
            bean.getHashEstadoPortabilidad().put(AsegPortabilidad.ESTADO_FINALIZADA, "Finalizada");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public void reportePortabilidad(PortabilidadBean bean) {
        try {
            ReportePortabilidad reporte = getPortabilidadRemoto().reportePortabilidad(bean.getReporte().getId());
            bean.setReporte(reporte);
        } catch (Exception ex) {
            //Logger.getLogger(AfiliadosServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println("Exception: "+ex);
        }
    }

    

}
