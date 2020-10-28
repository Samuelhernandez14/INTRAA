/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.servicio;

import com.saviasaludeps.intrasavia.web.aseguramiento.utilidades.AfiliadoValidacion;
import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAdjunto;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegTabulacionEncuesta;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegTraslado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.ReporteAfiliacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.ReporteEncuesta016;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AdjuntoRemoto;
import com.saviasaludeps.intrasavia.web.aseguramiento.bean.AfiliadosBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.EncuestaRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.NovedadAfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PortabilidadRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PrestadoresRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.TrasladoRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.PropApl;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Date;
import java.util.List;
import org.apache.commons.io.IOUtils;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AsegUbicacionRemoto;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author José Pérez Hernández
 */
public class AfiliadosServicioImpl extends AccionesBO implements AfiliadosServicioIface {

    private AfiliadoRemoto getAfiliadoRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("AfiliadoServicio", AfiliadoRemoto.class.getName());
        return (AfiliadoRemoto) object;
    }

    private MaestroRemoto getMaestroRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
        return (MaestroRemoto) object;
    }

    private AsegUbicacionRemoto getUbicacionRemoto() throws Exception {
        return (AsegUbicacionRemoto) RemotoEJB.getEJBRemoto("AsegUbicacionServicio", AsegUbicacionRemoto.class.getName());
    }

    private PrestadoresRemoto getPrestadoresRemoto() throws Exception {
        return (PrestadoresRemoto) RemotoEJB.getEJBRemoto("PrestadoresServicio", PrestadoresRemoto.class.getName());
    }

    private PortabilidadRemoto getPortabilidadRemoto() throws Exception {
        return (PortabilidadRemoto) RemotoEJB.getEJBRemoto("PortabilidadServicio", PortabilidadRemoto.class.getName());
    }

    private TrasladoRemoto getTrasladoRemoto() throws Exception {
        return (TrasladoRemoto) RemotoEJB.getEJBRemoto("TrasladoServicio", TrasladoRemoto.class.getName());
    }

    private EncuestaRemoto getEncuestaRemoto() throws Exception {
        return (EncuestaRemoto) RemotoEJB.getEJBRemoto("EncuestaServicio", EncuestaRemoto.class.getName());
    }

    private NovedadAfiliadoRemoto getNovedadAfiliadoRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("NovedadAfiliadoServicio", NovedadAfiliadoRemoto.class.getName());
        return (NovedadAfiliadoRemoto) object;
    }

    private AdjuntoRemoto getAdjuntoRemoto() throws Exception {
        return (AdjuntoRemoto) RemotoEJB.getEJBRemoto("AdjuntoServicio", AdjuntoRemoto.class.getName());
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
                    verHistorialNovedades(bean);
                    break;
                case Url.ACCION_ADICIONAL_2:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_LISTAR:
                            listarAdjuntos(bean);
                            break;
                        case Url.ACCION_VER:
                            verAdjunto(bean);
                            break;
                        case Url.ACCION_CREAR:
                            crearAdjunto(bean);
                            break;
                        case Url.ACCION_GUARDAR:
                            guardarAdjunto(bean);
                            break;
                        case Url.ACCION_BORRAR:

                            break;
                    }
                    break;
                case Url.ACCION_ADICIONAL_3:
                    reporte016(bean);
                    break;
                case Url.ACCION_ADICIONAL_4:
                    reporteAfiliacion(bean);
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
            //obtenemos la información adicional a cargar para el afiliado
            bean.setListaGrupoFamiliarAfiliado(getAfiliadoRemoto().consultarGrupoFamiliar(bean.getObjeto().getMaeTipoDocumento(), bean.getObjeto().getNumeroDocumento()));
            bean.setListaPortabilidadAfiliado(getPortabilidadRemoto().consultarPorAfiliado(bean.getObjeto().getId()));

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void verHistorialNovedades(AfiliadosBean bean) {
        try {

            bean.getParamConsultaHistorial().setCantidadRegistros(getNovedadAfiliadoRemoto().consultarCantidadLista(bean.getParamConsultaHistorial()));
            bean.setListaHistorialNovedad(getNovedadAfiliadoRemoto().consultarLista(bean.getParamConsultaHistorial()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(AfiliadosBean bean) {
        try {
            bean.setObjeto(new AsegAfiliado());
            bean.getObjeto().setPrimariaPrestadorSede(new CntPrestadorSede());
            bean.setObjetoTraslado(new AsegTraslado());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(AfiliadosBean bean) {
        try {
            bean.setObjeto(getAfiliadoRemoto().consultar(bean.getObjeto().getId()));
            // consultal la ips primaria y cargarla. Asi con todos los objetos que necesite editar
            consultarSedesMunicipio(bean);
            actualizarListaEstadosAfiliado(bean);
            // 2020-07-14 jyperez se adiciona la inicialización del objeto traslado, en caso de que exista en la BD
            bean.setObjetoTraslado(getTrasladoRemoto().consultarPorAfiliado(bean.getObjeto().getId()));
            if (bean.getObjetoTraslado().getId() != null) {
                bean.setTrasladoExistente(true);
                //2020-08-19 jyperez se adiciona la carga del objeto maestro de eps anterior
                if (bean.getObjetoTraslado().getMaeEpsOrigenId() != null) {
                    bean.getObjetoTraslado().setMaestroEps(bean.getListadoEpsRecursiva().get(bean.getObjetoTraslado().getMaeEpsOrigenId()));
                }
            } else {
                bean.setTrasladoExistente(false);
            }
            //2020-08-18 jyperez INC 274 adicionar cmapos nombres CF y Apellidos CF
            // hacemos llamado a la funcion de consulta
            if (bean.getObjeto().getTipoBeneficiario().equals(AfiliadosBean.TIPO_AFILIADO_BENEFICIARIO)) {
                consultarAfiliadoCabezaFamiliaEditar(bean);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(AfiliadosBean bean) {
        try {
            // sección validaciones
            if (!bean.isAfiliadoExistente()) {
                //Proceso de validación
                AfiliadoValidacion validacion = new AfiliadoValidacion();
                validacion.setHashCausaNovedad(bean.getHashCausaNovedad());
                validacion.setHashEstadosAfiliacion(bean.getHashEstadosAfiliacion());
                validacion.setHashGrupoPoblacional(bean.getHashGrupoPoblacional());
                validacion.setHashOrigenAfiliado(bean.getHashOrigenAfiliado());
                validacion.setHashTiposDocumento(bean.getHashTiposDocumento());
                //2020-06-08 Se adiciona almacenamiento de objeto de traslado al objeto de afiliado.
                bean.getObjeto().setAsegTraslado(bean.getObjetoTraslado());
                validacion.validarCreacion(bean.getObjeto(), AfiliadoValidacion.TIPO_VALIDACION_APLICACION_WEB);
                bean.addErrores(validacion.getErrores());

                // validamos el vector de errores asi como lo preguntamos al inicio
                if (!bean.isError()) {
                    bean.auditoriaGuardar(bean.getObjeto());
                    bean.auditoriaGuardar(bean.getObjetoTraslado());
                    // 2020-04-15  jyperez aca se debe realizar la inserción del afiliado, la inserción de la encuesta
                    //   y la inserción del objeto de Traslado, en caso de que exista la BDUA seleccionada
                    int id = getAfiliadoRemoto().insertar(bean.getObjeto());
                    bean.getObjeto().setId(id);
                    if (bean.getObjeto().isRegistroBdua()) {
                        bean.getObjetoTraslado().setAsegAfiliado(new AsegAfiliado(id));
                        bean.getObjetoTraslado().setId(getTrasladoRemoto().insertar(bean.getObjetoTraslado()));
                    }
                    // aca se insertaria tambien la capa para la creación de la encuesta
                    if (bean.getListaEncuestaAfiliado() != null && !bean.getListaEncuestaAfiliado().isEmpty()) {
                        for (AsegTabulacionEncuesta enc : bean.getListaEncuestaAfiliado()) {
                            enc.setAsegAfiliado(new AsegAfiliado(id));
                            enc.setPrimerApellido(bean.getObjeto().getPrimerApellido());
                            enc.setSegundoApellido(bean.getObjeto().getSegundoApellido());
                            enc.setPrimerNombre(bean.getObjeto().getPrimerNombre());
                            enc.setSegundoNombre(bean.getObjeto().getSegundoNombre());
                            enc.setFechaNacimiento(bean.getObjeto().getFechaNacimiento());
                            //adicionar datos de auditoría
                            bean.auditoriaGuardar(enc);
                            enc.setId(getEncuestaRemoto().insertar(enc));
                        }
                    }
                    bean.addMensaje("Se creo un registro de manera exitosa");
                }
            } else {
                bean.addError("Existe un afiliado registrado con los datos ingresados");
            }

        } catch (Exception e) {
            bean.addError("Ocurrió un error. Contacte al administrador del sistema. Mensaje: " + e.toString());
        }
    }

    private void mostrarMensajePantalla(AfiliadosBean bean, String msj) {
        if (msj != null && !msj.trim().equals("")) {
            bean.addMensaje(msj);
        }
    }

    private void mostrarMensajeErrorPantalla(AfiliadosBean bean, String msj) {
        if (msj != null && !msj.trim().equals("")) {
            bean.addError(msj);
        }
    }

    private void modificar(AfiliadosBean bean) {
        try {
            char accionAdicional = 0;// Se inicializa en 0 que es un valor que no esta entre los que se definen para acciones adicionales
            //Proceso de validación
            AfiliadoValidacion validacion = new AfiliadoValidacion();
            validacion.setHashCausaNovedad(bean.getHashCausaNovedad());
            validacion.setHashEstadosAfiliacion(bean.getHashEstadosAfiliacion());
            validacion.setHashGrupoPoblacional(bean.getHashGrupoPoblacional());
            validacion.setHashOrigenAfiliado(bean.getHashOrigenAfiliado());
            validacion.setHashTiposDocumento(bean.getHashTiposDocumento());
            // 2020-07-14 jyperez se adiciona el objetoTraslado al objeto de Afiliado, para realizar su respectiva validación
            bean.getObjeto().setAsegTraslado(bean.getObjetoTraslado());
            //2020-08-13 jyperez Se adiciona campo con el valor de la acción adicional
            if (bean.isAccionAdicional5()) {
                accionAdicional = AfiliadosBean.ACCION_ADICIONAL_5;
            }
            validacion.validarEdicion(bean.getObjeto(), bean.getObjetoAnterior(), AfiliadoValidacion.TIPO_VALIDACION_APLICACION_WEB, accionAdicional);
            bean.addErrores(validacion.getErrores());

            // validamos el vector de errores asi como lo preguntamos al inicio
            if (!bean.isError()) {
                //actualizamos el prestadorSede si el objeto de consulta se modificó
                if (bean.getObjetoAnterior().getPrimariaPrestadorSede() != null
                        && bean.getObjetoAnterior().getPrimariaPrestadorSede().getId() != null
                        && bean.getObjetoAnterior().getPrimariaPrestadorSede().getId() != 0
                        && !Objects.equals(bean.getObjetoAnterior().getPrimariaPrestadorSede().getId(), bean.getObjeto().getPrimariaPrestadorSede().getId())) {
                    bean.getObjeto().setPrimariaPrestadorSede(bean.getObjetoAnterior().getPrimariaPrestadorSede());
                }

                bean.auditoriaModificar(bean.getObjeto());
                getAfiliadoRemoto().actualizar(bean.getObjeto());
                // 2020-07-14 jyperez se adiciona la actualización del objeto traslado
                if (bean.getObjeto().isRegistroBdua()) {
                    if (bean.getObjetoTraslado().getId() != null) {
                        bean.auditoriaModificar(bean.getObjetoTraslado());
                        getTrasladoRemoto().actualizar(bean.getObjetoTraslado());
                        bean.addMensaje("Se actualizó el registro de BDUA de manera exitosa");
                    } else {
                        bean.getObjetoTraslado().setAsegAfiliado(new AsegAfiliado(bean.getObjeto().getId()));
                        bean.auditoriaGuardar(bean.getObjetoTraslado());
                        getTrasladoRemoto().insertar(bean.getObjetoTraslado());
                        bean.addMensaje("Se creó el registro de BDUA de manera exitosa");
                    }
                }

                bean.addMensaje("Se actualizó un registro de manera exitosa");
            }
        } catch (Exception e) {
            bean.addError("Ocurrió un error. Contacte al administrador del sistema. Mensaje: " + e.toString());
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
                case Url.ACCION_ADICIONAL_1:
                    break;
                case Url.ACCION_ADICIONAL_2:
                    switch (bean.getDoAccion()) {
                        case ACCION_CREAR:
                            bean.setListaRadicados(getNovedadAfiliadoRemoto().consultarPorAfiliado(bean.getObjeto().getId()));
                            break;
                    }
                    break;
                default:
                    break;
            }
        } catch (Exception ex) {

        }
    }

    @Override
    public void cargaInicial(AfiliadosBean bean) {
        try {
            // carga de listas maestras
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_TIPO_DOCUMENTO));
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_TIPO_DOCUMENTO));
            bean.setListaTiposGenero(getMaestroRemoto().consultarPorTipo(Maestro.GN_SEXO));
            bean.setHashTiposGenero(getMaestroRemoto().consultarHashPorTipo(Maestro.GN_SEXO));
            bean.setListaEstadosAfiliacion(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_ESTADO_AFILIACION));
            bean.setListaEstadosAfiliacionListar(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_ESTADO_AFILIACION));
            bean.setHashEstadosAfiliacion(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_ESTADO_AFILIACION));
            bean.setHashValorEstadosAfiliacion(getMaestroRemoto().consultarHashPorTipoValor(Maestro.ASEG_ESTADO_AFILIACION));
            bean.setListaOrigenAfiliado(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_ORIGEN_AFILIADO));
            bean.setHashOrigenAfiliado(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_ORIGEN_AFILIADO));
            bean.setListaGrupoPoblacional(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_GRUPO_POBLACIONAL));
            bean.setHashGrupoPoblacional(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_GRUPO_POBLACIONAL));
            bean.setListaCausaNovedad(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_CAUSA_NOVEDAD_ACTIVACION));
            bean.setHashCausaNovedad(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_CAUSA_NOVEDAD_ACTIVACION));
            bean.setListaCajaCompensacion(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_CAJA_COMPENSACION));
            bean.setHashCajaCompensacion(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_CAJA_COMPENSACION));
            bean.setListaARL(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_ARL));
            bean.setHashARL(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_ARL));
            bean.setListaAFP(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_AFP));
            bean.setHashAFP(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_AFP));
            bean.setListaActividadEconomica(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_ACTIVIDAD_ECONOMICA));
            bean.setHashActividadEconomica(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_ACTIVIDAD_ECONOMICA));

            // carga de lista de valores de ubicacion
            bean.setUbicaciones(getUbicacionRemoto().consultarHijosSegunIdPadreCobertura(AfiliadosBean.IDENTIFICADOR_DEPARTAMENTO_POR_DEFECTO));
            bean.setUbicacionesRecursiva(getUbicacionRemoto().consultarMunicipiosSegunIdPadreCobertura(AfiliadosBean.IDENTIFICADOR_DEPARTAMENTO_POR_DEFECTO));
            //carga de listas de prestadores sedes prestadores, por defecto los de Medellin
            bean.setListaPrestadoresSedes(getPrestadoresRemoto().consultarListaSedes(AfiliadosBean.IDENTIFICADOR_DIVIPOLA_POR_DEFECTO));
            bean.setHashPrestadoresSedes(getPrestadoresRemoto().consultarHashSedesPorId(AfiliadosBean.IDENTIFICADOR_DIVIPOLA_POR_DEFECTO));

            // carga de listas para encuesta
            bean.setListaPreguntasEncuesta(getEncuestaRemoto().consultarPreguntasEncuesta());
            
            //2020-08-19 jyperez carga lista eps anteriores
            bean.setListadoEps(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_EPS));
            bean.setListadoEpsRecursiva(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_EPS));

        } catch (Exception ex) {
        }
    }

    // Funcionalidades adicionales - ASEGURAMIENTO
    /**
     * Funcionalidad que permite recargar la lista y el hash de Sedes teniendo
     * en cuenta el valor de divipola del municipio seleccionado por el usuario
     *
     * @param bean
     */
    @Override
    public void consultarSedesMunicipio(AfiliadosBean bean) {
        String divipola;
        Ubicacion padre;
        try {
            // 2020-05-20 adicionamos validación del campo consultarResidencia, para poder realizar el cambio en edición. Siempre consultará por residencia como se indica.
            if (bean.isConsultarResidencia()) {
                // validamos la existencia del objeto de ubicación. Esto porque el campo no es obligatorio y algunos datos puede no tenerlo
                // si es así, entonces cargará por afiliado inicialmente. En la edición si se modifica, este valor cargará con la ubicación de residencia
                if (bean.getObjeto().getResidenciaUbicacion() != null) {
                    // obtenemos valor del padre
                    padre = getUbicacionRemoto().consultar(AfiliadosBean.IDENTIFICADOR_DEPARTAMENTO_POR_DEFECTO);
                    //obtenemos el valor de divipola sumando padre.prefijo + hijo.prefijo, en este caso el hijo es el municipio de residencia seleccionado
                    divipola = padre.getPrefijo() + bean.getObjeto().getResidenciaUbicacion().getPrefijo();
                    // una vez obtenido el valor, recargamos nuevamente las listas
                    bean.setListaPrestadoresSedes(getPrestadoresRemoto().consultarListaSedes(divipola));
                    bean.setHashPrestadoresSedes(getPrestadoresRemoto().consultarHashSedesPorId(divipola));
                }
            } else {
                if (bean.getObjeto().getAfiliacionUbicacion() != null) {
                    // obtenemos valor del padre
                    padre = getUbicacionRemoto().consultar(AfiliadosBean.IDENTIFICADOR_DEPARTAMENTO_POR_DEFECTO);
                    //obtenemos el valor de divipola sumando padre.prefijo + hijo.prefijo, en este caso el hijo es el municipio de afiliación seleccionado
                    divipola = padre.getPrefijo() + bean.getObjeto().getAfiliacionUbicacion().getPrefijo();
                    // una vez obtenido el valor, recargamos nuevamente las listas
                    bean.setListaPrestadoresSedes(getPrestadoresRemoto().consultarListaSedes(divipola));
                    bean.setHashPrestadoresSedes(getPrestadoresRemoto().consultarHashSedesPorId(divipola));
                }
            }
        } catch (Exception ex) {
//            Logger.getLogger(AfiliadosServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    @Override
    public void consultarAfiliadoExistente(AfiliadosBean bean) {
        AsegAfiliado afiliadoResultado = null;
        List<AsegAfiliado> listaAfiliados= null;
        if (bean.getObjeto() != null) {
            try {
                listaAfiliados = getAfiliadoRemoto().consultarPorNumeroDocumento( bean.getObjeto().getNumeroDocumento());
                if (listaAfiliados != null && listaAfiliados.size() > 0) {
                    afiliadoResultado = listaAfiliados.get(0);
                }
                if (afiliadoResultado != null && afiliadoResultado.getId() != null && afiliadoResultado.getId() != 0) {
                    //se encontró un afiliado
                    //bean.addError("Existe un afiliado registrado con los datos ingresados");
                    bean.setMensajeAfiliadoExistente("Existe un afiliado registrado con el dato ingresado");
                    bean.setAfiliadoExistente(true);
                } else {
                    bean.setMensajeAfiliadoExistente("");
                    bean.setAfiliadoExistente(false);
                }

            } catch (Exception ex) {
                //bean.addError(ex.getMessage());
                bean.setMensajeAfiliadoExistente("");
                bean.setAfiliadoExistente(false);
            }
        }
    }

    @Override
    public void consultarAfiliadoCabezaFamilia(AfiliadosBean bean) {
        AsegAfiliado afiliadoResultado;
        if (bean.getObjeto() != null) {
            try {
                afiliadoResultado = getAfiliadoRemoto().consultar(bean.getObjeto().getMaeTipoDocumentoCf(), bean.getObjeto().getNumeroDocumentoCf());
                if (afiliadoResultado != null && afiliadoResultado.getId() != null && afiliadoResultado.getId() != 0
                        && bean.getValorEstadoAfiliacion(afiliadoResultado.getMaeEstadoAfiliacion()).equals(AfiliadosBean.ESTADO_AFILIACION_ACTIVO)) {
                    //se encontró un afiliado
                    bean.setMensajeAfiliadoCFExistente("");
                    bean.setAfiliadoCFExistente(false);
                    //2020-08-18 jyperez CC afiliado Se adicionan los campos nombres CF y apellidos CF
                    bean.getObjeto().setNombresCF(afiliadoResultado.getPrimerNombre() + " "+ afiliadoResultado.getSegundoNombre());
                    bean.getObjeto().setApellidosCF(afiliadoResultado.getPrimerApellido() + " " + afiliadoResultado.getSegundoApellido());
                    // copiamos los datos necesarios de las secciones Georeferenciacion, IPS Atención Primaria y Datos Socioeconómicos
                   copiarDatosAfiliadoCF(bean,afiliadoResultado);
                   //consultamos la lista de sedes del municipio
                   bean.setConsultarResidencia(false);
                   consultarSedesMunicipio(bean);
                } else {
                    //bean.addError("El afiliado registrado como Cabeza de Familia no se encuentra activo o registrado en el Sistema");
                    bean.setMensajeAfiliadoCFExistente("El afiliado registrado como Cabeza de Familia no se encuentra activo o registrado en el sistema");
                    bean.setAfiliadoCFExistente(true);
                    bean.getObjeto().setNombresCF("");
                    bean.getObjeto().setApellidosCF("");
                }

            } catch (Exception ex) {
                //bean.addError(ex.getMessage());
                bean.setMensajeAfiliadoCFExistente("");
                bean.setAfiliadoCFExistente(false);
                bean.getObjeto().setNombresCF("");
                bean.getObjeto().setApellidosCF("");
            }
        }
    }
    
    @Override
    public void consultarAfiliadoCabezaFamiliaEditar(AfiliadosBean bean) {
        AsegAfiliado afiliadoResultado;
        if (bean.getObjeto() != null) {
            try {
                afiliadoResultado = getAfiliadoRemoto().consultar(bean.getObjeto().getMaeTipoDocumentoCf(), bean.getObjeto().getNumeroDocumentoCf());
                if (afiliadoResultado != null && afiliadoResultado.getId() != null && afiliadoResultado.getId() != 0
                        && bean.getValorEstadoAfiliacion(afiliadoResultado.getMaeEstadoAfiliacion()).equals(AfiliadosBean.ESTADO_AFILIACION_ACTIVO)) {
                    //se encontró un afiliado
                    bean.setMensajeAfiliadoCFExistente("");
                    bean.setAfiliadoCFExistente(false);
                    //2020-08-18 jyperez CC afiliado Se adicionan los campos nombres CF y apellidos CF
                    bean.getObjeto().setNombresCF(afiliadoResultado.getPrimerNombre() + " "+ afiliadoResultado.getSegundoNombre());
                    bean.getObjeto().setApellidosCF(afiliadoResultado.getPrimerApellido() + " " + afiliadoResultado.getSegundoApellido());
                } else {
                    //bean.addError("El afiliado registrado como Cabeza de Familia no se encuentra activo o registrado en el Sistema");
                    bean.setMensajeAfiliadoCFExistente("El afiliado registrado como Cabeza de Familia no se encuentra activo o registrado en el sistema");
                    bean.setAfiliadoCFExistente(true);
                    bean.getObjeto().setNombresCF("");
                    bean.getObjeto().setApellidosCF("");
                }

            } catch (Exception ex) {
                //bean.addError(ex.getMessage());
                bean.setMensajeAfiliadoCFExistente("");
                bean.setAfiliadoCFExistente(false);
                bean.getObjeto().setNombresCF("");
                bean.getObjeto().setApellidosCF("");
            }
        }
    }

    @Override
    public void consultarListaCausaNovedad(AfiliadosBean bean) {

        try {
            switch (bean.getValorEstadoAfiliacion(bean.getObjeto().getMaeEstadoAfiliacion())) {

                case AfiliadosBean.ESTADO_AFILIACION_ACTIVO:
                    bean.setListaCausaNovedad(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_CAUSA_NOVEDAD_ACTIVACION));
                    bean.setHashCausaNovedad(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_CAUSA_NOVEDAD_ACTIVACION));
                    break;
                case AfiliadosBean.ESTADO_AFILIACION_FALLECIDO:
                    bean.setListaCausaNovedad(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_CAUSA_NOVEDAD_FALLECIDO));
                    bean.setHashCausaNovedad(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_CAUSA_NOVEDAD_FALLECIDO));
                    break;
                case AfiliadosBean.ESTADO_AFILIACION_RETIRADO:
                    bean.setListaCausaNovedad(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_CAUSA_NOVEDAD_RETIRO));
                    bean.setHashCausaNovedad(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_CAUSA_NOVEDAD_RETIRO));
                    break;
                case AfiliadosBean.ESTADO_AFILIACION_SUSPENDIDO:
                    bean.setListaCausaNovedad(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_CAUSA_NOVEDAD_SUSPENSION));
                    bean.setHashCausaNovedad(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_CAUSA_NOVEDAD_SUSPENSION));
                    break;
                case AfiliadosBean.ESTADO_AFILIACION_PENDIENTE_SOPORTE:
                    bean.setListaCausaNovedad(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_CAUSA_NOVEDAD_PENDIENTE_SOPORTE));
                    bean.setHashCausaNovedad(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_CAUSA_NOVEDAD_PENDIENTE_SOPORTE));
                    break;
                default:
                    bean.setListaCausaNovedad(new ArrayList<>());
                    bean.setHashCausaNovedad(new HashMap<>());
                    break;
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }

    }

    /**
     * Función que actualiza la lista de estados de Afiliación dependiendo del
     * estado de afiliado Esto para la opción de Editar Afiliado
     *
     * @param bean
     */
    private void actualizarListaEstadosAfiliado(AfiliadosBean bean) {
        // dependiendo del estado del usuario, se deberá 
        List<Maestro> listaEstadosActualizados = new ArrayList<>();
        try {
            // dependiendo del estado del usuario, se deberá
            switch (bean.getHashEstadosAfiliacion().get(bean.getObjeto().getMaeEstadoAfiliacion()).getValor()) {
                case AfiliadosBean.ESTADO_AFILIACION_ACTIVO:
                    listaEstadosActualizados.add(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_ACTIVO));
                    listaEstadosActualizados.add(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_SUSPENDIDO));
                    listaEstadosActualizados.add(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_RETIRADO));
                    listaEstadosActualizados.add(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_FALLECIDO));
                    // se adiciona la lista a la nueva lista de maestros
                    bean.setListaEstadosAfiliacion(listaEstadosActualizados);
                    break;
                case AfiliadosBean.ESTADO_AFILIACION_INACTIVO:
                    listaEstadosActualizados.add(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_INACTIVO));
                    listaEstadosActualizados.add(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_ACTIVO));
                    listaEstadosActualizados.add(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_RETIRADO));
                    // se adiciona la lista a la nueva lista de maestros
                    bean.setListaEstadosAfiliacion(listaEstadosActualizados);
                    break;
                case AfiliadosBean.ESTADO_AFILIACION_SUSPENDIDO:
                    listaEstadosActualizados.add(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_SUSPENDIDO));
                    listaEstadosActualizados.add(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_ACTIVO));
                    listaEstadosActualizados.add(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_RETIRADO));
                    // se adiciona la lista a la nueva lista de maestros
                    bean.setListaEstadosAfiliacion(listaEstadosActualizados);
                    break;
                case AfiliadosBean.ESTADO_AFILIACION_RETIRADO:
                    listaEstadosActualizados.add(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_RETIRADO));
                    listaEstadosActualizados.add(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_PENDIENTE_SOPORTE));
                    listaEstadosActualizados.add(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_FALLECIDO));
                    // se adiciona la lista a la nueva lista de maestros
                    bean.setListaEstadosAfiliacion(listaEstadosActualizados);
                    break;
                //2020-09-09 jyperez INC 298 permitir al rol analista poder editar un afiliado fallecido
                case AfiliadosBean.ESTADO_AFILIACION_FALLECIDO:
                    if (bean.isAccionAdicional5()) {
                        listaEstadosActualizados.add(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_FALLECIDO));
                        listaEstadosActualizados.add(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_RETIRADO));
                    } else {
                        // Se contemplan los estados Retirado, Fallecido y Pendiente de Soporte los cuales cargarán solo su propia opción
                        listaEstadosActualizados.add(bean.getHashEstadosAfiliacion().get(bean.getObjeto().getMaeEstadoAfiliacion()));
                    }
                    // se adiciona la lista a la nueva lista de maestros
                    bean.setListaEstadosAfiliacion(listaEstadosActualizados);
                    break;
                default:
                    // Se contemplan los estados Retirado, Fallecido y Pendiente de Soporte los cuales cargarán solo su propia opción
                    listaEstadosActualizados.add(bean.getHashEstadosAfiliacion().get(bean.getObjeto().getMaeEstadoAfiliacion()));
                    // se adiciona la lista a la nueva lista de maestros
                    bean.setListaEstadosAfiliacion(listaEstadosActualizados);
                    break;
            }
        } catch (Exception ex) {

        }
    }

    private void listarAdjuntos(AfiliadosBean bean) {
        try {
            bean.setObjeto(getAfiliadoRemoto().consultar(bean.getObjeto().getId()));
            bean.setListaAdjuntos(getAdjuntoRemoto().consultarListaPorAfiliado(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void verAdjunto(AfiliadosBean bean) {
        try {
            bean.setAdjunto(getAdjuntoRemoto().consultar(bean.getAdjunto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crearAdjunto(AfiliadosBean bean) {
        try {
            bean.setAdjunto(new AsegAdjunto());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    public void guardarAdjunto(AfiliadosBean bean) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmm");
        Date fecha = new Date();
        try {
            PropApl propiedades = new PropApl();
            String ruta = propiedades.get(PropApl.RUTA_ASEGURAMIENTO);
            //Validar origen de afiliado y actualizar 
            if (bean.getHashEstadosAfiliacion().get(bean.getObjeto().getMaeEstadoAfiliacion()).getValor().equals(AfiliadosBean.ESTADO_AFILIACION_PENDIENTE_SOPORTE)) {
                if (bean.getObjeto().getMaeOrigenAfiliado() != 0
                        && (bean.getHashOrigenAfiliado()).get(bean.getObjeto().getMaeOrigenAfiliado()).getValor().equals(AfiliadosBean.ORIGEN_AFILIADO_TRASLADO_OTRA_EPS)
                        || bean.getHashOrigenAfiliado().get(bean.getObjeto().getMaeOrigenAfiliado()).getValor().equals(AfiliadosBean.ORIGEN_AFILIADO_AFILIACION_TRANSACCIONAL_SAT)) {
                    bean.getObjeto().setMaeEstadoAfiliacion(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_INACTIVO).getId());
                } else {
                    bean.getObjeto().setMaeEstadoAfiliacion(bean.getHashValorEstadosAfiliacion().get(AfiliadosBean.ESTADO_AFILIACION_ACTIVO).getId());
                }
                bean.auditoriaModificar(bean.getObjeto());
                getAfiliadoRemoto().actualizar(bean.getObjeto());
            }
            String archivo = bean.getObjeto().getNumeroDocumento() + "_" + bean.getAdjunto().getTipoArchivo() + "_" + sdf.format(fecha) + bean.getAdjunto().getExtensionAdjunto();
            bean.getAdjunto().setArchivo(archivo);
            bean.auditoriaGuardar(bean.getAdjunto());
            bean.getAdjunto().setRuta(ruta);
            generarArchivo(bean.getAdjunto());
//            bean.getAdjunto().setRadicadoNovedadesId(bean.getObjetoRadicado());
            bean.getAdjunto().setAdjuntoStream(null);
            getAdjuntoRemoto().insertar(bean.getAdjunto());
            mostrarMensajePantalla(bean, "El archivo " + bean.getAdjunto().getNombreArchivo() + " se cargó con éxito.");
            mostrarMensajePantalla(bean, "Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private boolean generarArchivo(AsegAdjunto adjunto) throws Exception {
        boolean esArchivoGuardado = false;
        OutputStream destino = null;
        try {
            File archivo = new File(adjunto.getRuta(), adjunto.getArchivo());
            destino = new FileOutputStream(archivo);
            IOUtils.copy(adjunto.getAdjuntoStream(), destino);
            IOUtils.closeQuietly(adjunto.getAdjuntoStream());
            IOUtils.closeQuietly(destino);
            esArchivoGuardado = true;
        } catch (FileNotFoundException ex) {
            throw new Exception("Error al subir un adjunto " + ex.getMessage());
        } catch (IOException ex) {
            throw new Exception("Error al subir un adjunto " + ex.getMessage());
        } finally {
            try {
                destino.close();
            } catch (IOException ex) {
                
            }
        }

        return esArchivoGuardado;
    }

    @Override
    public void reporte016(AfiliadosBean bean) {
        try {
            ReporteEncuesta016 reporte = getAfiliadoRemoto().reporte016(bean.getReporte().getId());
            bean.setReporte(reporte);
        } catch (Exception ex) {
//            Logger.getLogger(AfiliadosServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void guardarAnexosNovedades(AfiliadosBean bean) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    /**
     * Función que valida un afiliado existente en función de Primer Nombre
     * Primer Apellido Fecha de Nacimiento
     * @param bean
     * @return
     */
    public String validarAfiliadoExistenteDatosBasicos(AfiliadosBean bean) {
        String mensaje;
        AsegAfiliado afiliadoConsulta;
        try {

            afiliadoConsulta = getAfiliadoRemoto().consultar(bean.getObjeto().getPrimerApellido(), bean.getObjeto().getPrimerNombre(), bean.getObjeto().getFechaNacimiento());
            if (afiliadoConsulta != null
                    && afiliadoConsulta.getId() != null) {
                mensaje = "Existe un afiliado registrado con los datos ingresados: Primer Apellido, Primer Nombre, Fecha de Nacimiento";
            } else {
                mensaje = "";
            }
        } catch (Exception ex) {
            mensaje = "Ocurrió un error consultando afliado Existente. Mensaje: " + ex.getMessage();
        }
        return mensaje;
    }

    /**
     * Función que valida un afiliado existente en función de Primer Nombre
     * Primer Apellido Fecha de Nacimiento Esta funcionalidad aplica para un
     * usuario que se está editando, al cual se le está cambiando sus datos
     * basicos
     * @param bean
     * @return
     */
    public String validarAfiliadoExistenteDatosBasicosEditar(AfiliadosBean bean) {
        String mensaje = "";
        AsegAfiliado afiliadoConsulta;
        try {
            //validamos que sus datos básicos hayan cambiado para ejecutar la consulta
            if (!bean.getObjeto().getPrimerApellido().equals(bean.getObjetoAnterior().getPrimerApellido())
                    || !bean.getObjeto().getPrimerNombre().equals(bean.getObjetoAnterior().getPrimerNombre())
                    || !(bean.getObjeto().getFechaNacimiento().compareTo(bean.getObjetoAnterior().getFechaNacimiento()) == 0)) {
                afiliadoConsulta = getAfiliadoRemoto().consultar(bean.getObjeto().getPrimerApellido(), bean.getObjeto().getPrimerNombre(), bean.getObjeto().getFechaNacimiento());
                if (afiliadoConsulta != null
                        && afiliadoConsulta.getId() != null
                        && afiliadoConsulta.getId().compareTo(bean.getObjeto().getId()) != 0) {
                    mensaje = "Existe un afiliado registrado con los datos ingresados: Primer Apellido, Primer Nombre, Fecha de Nacimiento";
                } else {
                    mensaje = "";
                }
            }
        } catch (Exception ex) {
            mensaje = "Ocurrió un error consultando afliado Existente. Mensaje: " + ex.getMessage();
        }
        return mensaje;
    }

    /**
     * Función para validar que cuando se editan los valores tipo documento y
     * número documento de un afiliado existente, que no exista un afliado
     * registrado con los valores a editar.
     * @param bean
     * @return
     */
    public String consultarAfiliadoExistenteEditar(AfiliadosBean bean) {
        String mensaje = "";
        AsegAfiliado afiliadoResultado;
        try {
            if (bean.getObjeto().getMaeTipoDocumento() != bean.getObjetoAnterior().getMaeTipoDocumento()
                    || !bean.getObjeto().getNumeroDocumento().equals(bean.getObjetoAnterior().getNumeroDocumento())) {
                afiliadoResultado = getAfiliadoRemoto().consultar(bean.getObjeto().getMaeTipoDocumento(), bean.getObjeto().getNumeroDocumento());
                if (afiliadoResultado != null
                        && afiliadoResultado.getId() != null && afiliadoResultado.getId() != 0) {
                    //se encontró un afiliado
                    //bean.addError("Existe un afiliado registrado con los datos ingresados");
                    mensaje = "Existe un afiliado registrado con los datos Tipo Documento y Número Documento ingresados";

                } else {
                    mensaje = "";
                }
            }

        } catch (Exception ex) {
            //bean.addError(ex.getMessage());
            mensaje = "Ocurrió un error consultando afliado Existente. Mensaje: " + ex.getMessage();
        }
        return mensaje;
    }

    @Override
    public void reporteAfiliacion(AfiliadosBean bean) {
        try {
            List<ReporteAfiliacion> listaReportes = getAfiliadoRemoto().reporteAfiliacion(bean.getReporteAfiliacion().getId());
            bean.setListaReporteAfiliacion(listaReportes);
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }

    private void copiarDatosAfiliadoCF(AfiliadosBean bean, AsegAfiliado afiliado) {
        
        // copiar datos GeoReferenciacion
        bean.getObjeto().setAfiliacionUbicacion(afiliado.getAfiliacionUbicacion());
        bean.getObjeto().setDireccionResidencia(afiliado.getDireccionResidencia());
        bean.getObjeto().setZona(afiliado.getZona());
        bean.getObjeto().setTelefonoFijo(afiliado.getTelefonoFijo());
        bean.getObjeto().setTelefonoMovil(afiliado.getTelefonoMovil());
        bean.getObjeto().setEmail(afiliado.getEmail());
        bean.getObjeto().setAutorizaEnvioEmail(afiliado.getAutorizaEnvioEmail());
        bean.getObjeto().setAutorizaEnvioSms(afiliado.getAutorizaEnvioSms());
        
        // copiar datos IPS Primaria
        bean.getObjeto().setPrimariaPrestadorSede(afiliado.getPrimariaPrestadorSede());
        
        // copiar datos socioeconómicos
        bean.getObjeto().setMaeGrupoPoblacional(afiliado.getMaeGrupoPoblacional());
        bean.getObjeto().setEtnia(afiliado.getEtnia());
        bean.getObjeto().setNivelSisben(afiliado.getNivelSisben());
        bean.getObjeto().setPuntajeSisben(afiliado.getPuntajeSisben());
        bean.getObjeto().setFichaSisben(afiliado.getFichaSisben());
        bean.getObjeto().setFechaSisben(afiliado.getFechaSisben());
        bean.getObjeto().setDiscapacidad(afiliado.isDiscapacidad());
        bean.getObjeto().setTipoDiscapacidad(afiliado.getTipoDiscapacidad());
        bean.getObjeto().setVictima(afiliado.getVictima());
        bean.getObjeto().setObservacionNovedad(afiliado.getObservacionNovedad());
    }

    @Override
    public void consultarAfiliadosHomonimos(AfiliadosBean bean) {
        List<AsegAfiliado> listaAfiliadosHomonimos;
        String mensaje = "";
        String registros = "";
        String encabezadoMensaje = "";
        int i= 0;
        try {
            listaAfiliadosHomonimos = getAfiliadoRemoto().consultarPorFoneticos(bean.getObjeto().getPrimerApellido(), bean.getObjeto().getSegundoApellido(), bean.getObjeto().getPrimerNombre(), bean.getObjeto().getSegundoNombre());
            if (listaAfiliadosHomonimos != null && listaAfiliadosHomonimos.size() > 0) {
                // generamos el mensaje para dar resultados
                for (AsegAfiliado reg: listaAfiliadosHomonimos) {
                    if (i < 2) {
                        registros = registros + bean.getHashTiposDocumento().get(reg.getMaeTipoDocumento()).getValor() + reg.getNumeroDocumento() + " - " +  reg.getPrimerNombre() +" " + reg.getSegundoNombre() + " " + reg.getPrimerApellido() + " " + reg.getSegundoApellido() + "\n";
                        i++;
                    }
                }
                mensaje = " El afiliado que està tratando de ingresar presenta simlitud fonética con los registros que se detallan a continuación. por favor."
                        + " Por favor valide el usuario y evite generar duplicidades. ¿Está seguro de guardar este registro?\n";
                mensaje = mensaje + registros;
                encabezadoMensaje = "Homónimo Fonético";
            } else {
                mensaje = "¿Desea continuar?";
                encabezadoMensaje = "Confirmación";
            }
            bean.setMensajeConfirmacion(mensaje);
            bean.setEncabezadoConfirmacion(encabezadoMensaje);
        } catch (Exception ex) {
            Logger.getLogger(AfiliadosServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
            bean.setMensajeConfirmacion("¿Desea continuar?");
            bean.setEncabezadoConfirmacion("Confirmación");
        } 
    }

}
