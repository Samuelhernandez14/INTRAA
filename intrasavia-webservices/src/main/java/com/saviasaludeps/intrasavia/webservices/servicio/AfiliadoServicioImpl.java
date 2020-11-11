/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.servicio;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.webservice.WsConexion;
import com.saviasaludeps.intrasavia.dominio.webservice.WsServicio;
import com.saviasaludeps.intrasavia.dominio.webservice.WsTransaccion;
import com.saviasaludeps.intrasavia.dominio.webservices.Afiliado;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AsegUbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PortabilidadRemoto;
import com.saviasaludeps.intrasavia.negocio.webservice.WebserviceRemoto;
import com.saviasaludeps.intrasavia.webservices.rest.dominio.AfiliadoLargoDTO;
import com.saviasaludeps.intrasavia.webservices.rest.objeto.afiliado.RespuestaAfiliadoInformacionSystemSavia;
import com.saviasaludeps.intrasavia.webservices.rest.objeto.afiliado.RespuestaAfiliadoSystemSavia;
import com.saviasaludeps.intrasavia.webservices.rest.objeto.afiliado.SolicitudAfiliado;
import com.saviasaludeps.intrasavia.webservices.rest.objeto.autenticacion.Token;
import com.saviasaludeps.intrasavia.webservices.rest.portabilidad.DetalleRespuestaPortabilidad;
import com.saviasaludeps.intrasavia.webservices.rest.portabilidad.DetalleRespuestaSolicitudPortabilidad;
import com.saviasaludeps.intrasavia.webservices.rest.portabilidad.RespuestaPortabilidad;
import com.saviasaludeps.intrasavia.webservices.rest.portabilidad.RespuestaSolicitudPortabilidad;
import com.saviasaludeps.intrasavia.webservices.rest.portabilidad.SolicitudConsultaPortabilidad;
import com.saviasaludeps.intrasavia.webservices.rest.portabilidad.SolicitudPortabilidad;
import com.saviasaludeps.intrasavia.webservices.utilidades.PropApl;
import com.saviasaludeps.intrasavia.webservices.utilidades.RemotoEJB;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.ws.rs.core.Response;

/**
 *
 * @author yjimeneh
 */
public class AfiliadoServicioImpl implements AfiliadoServicioIface {

    private AfiliadoRemoto getAfiliadoRemoto() throws Exception {
        return (AfiliadoRemoto) RemotoEJB.getEJBRemoto("AfiliadoServicio", AfiliadoRemoto.class.getName());
    }

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    private PortabilidadRemoto getPortabilidadRemoto() throws Exception {
        return (PortabilidadRemoto) RemotoEJB.getEJBRemoto("PortabilidadServicio", PortabilidadRemoto.class.getName());
    }

    private AsegUbicacionRemoto getUbicacionRemoto() throws Exception {
        return (AsegUbicacionRemoto) RemotoEJB.getEJBRemoto("AsegUbicacionServicio", AsegUbicacionRemoto.class.getName());
    }

    private WebserviceRemoto getWebserviceRemoto() throws Exception {
        return (WebserviceRemoto) RemotoEJB.getEJBRemoto("WebserviceServicio", WebserviceRemoto.class.getName());
    }

    @Override
    public Response solicitudPortabilidad(SolicitudPortabilidad solicitud, Integer idServicio, String bearerToken, String ipUsuario) throws Exception {
        Response response = null;
        GsonBuilder gsonBuilderRespuesta = new GsonBuilder();
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
        DateFormat dateFormat2 = new SimpleDateFormat("yyyy-MM-dd");
        gsonBuilderRespuesta.setDateFormat("yyyy-MM-dd"); //Formato fecha 
        gsonBuilderRespuesta.serializeNulls();
        Gson gson = gsonBuilderRespuesta.create();
        AsegPortabilidad portabilidad = null;
        boolean crearPortabilidad = true;
        try {
            WsConexion conexion = getWebserviceRemoto().consultaConexion(bearerToken, idServicio);
            if (conexion != null) {
                if (solicitud != null) {
                    Maestro mae = getMaestroRemoto().consultarPorValorTipo(solicitud.getTipoDocumento(), Maestro.ASEG_TIPO_DOCUMENTO);
                    if (mae != null) {

                        AsegAfiliado afiliado = getAfiliadoRemoto().consultar(mae.getId(), solicitud.getDocumento());
                        if (afiliado != null && afiliado.getMaeEstadoAfiliacion() == AsegAfiliado.MAE_ESTADO_AFILIACION__ID_ACTIVO) {

                            //validar fechas
                            if ((solicitud.getPeriodoInicial() == null && solicitud.getPeriodoFinal() == null)
                                    || (solicitud.getPeriodoInicial().equals("") && solicitud.getPeriodoFinal().equals(""))) {
                                RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                respuesta.setRc("2");
                                respuesta.setMsg("periodo inicial y periodo final son invalidos");
                                respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                response = Response.status(400).entity(gson.toJson(respuesta)).build();
                                crearPortabilidad = false;
                                return response;
                            } else {
                                try {
                                    Date periodoInicial = new SimpleDateFormat("yyyy-MM-dd").parse(solicitud.getPeriodoInicial());
                                    Date periodoFinal = new SimpleDateFormat("yyyy-MM-dd").parse(solicitud.getPeriodoFinal());
                                    long fechaInicialMs = periodoInicial.getTime();
                                    long fechaFinalMs = new Date().getTime();
                                    long diferencia = fechaFinalMs - fechaInicialMs;
                                    double dias = Math.floor(diferencia / (1000 * 60 * 60 * 24));
                                    if (dias > 15) {
                                        RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                        respuesta.setRc("2");
                                        respuesta.setMsg("periodo inicial debe ser maximo 15 dias antes de la fecha actual");
                                        respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                        response = Response.status(400).entity(gson.toJson(respuesta)).build();
                                        crearPortabilidad = false;
                                        return response;
                                    }

                                    if (!periodoInicial.before(periodoFinal)) {
                                        RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                        respuesta.setRc("2");
                                        respuesta.setMsg("periodo inicial debe ser ser inferior al periodo final");
                                        respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                        response = Response.status(400).entity(gson.toJson(respuesta)).build();
                                        crearPortabilidad = false;
                                        return response;
                                    }

                                } catch (ParseException e) {
                                    RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                    respuesta.setRc("2");
                                    respuesta.setMsg("periodo inicial y periodo final son invalidos");
                                    respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                    response = Response.status(400).entity(gson.toJson(respuesta)).build();
                                    crearPortabilidad = false;
                                    return response;
                                }
                            }

                            //valdar email
                            if (!solicitud.getCorreoContacto().equals("")) {
                                Pattern pattern = Pattern
                                        .compile("^[_a-z0-9-]+(\\.[_a-z0-9-]+)*@"
                                                + "[a-z0-9-]+(\\.[a-z0-9-]+)*(\\.[a-z]{2,4})$");

                                Matcher mather = pattern.matcher(solicitud.getCorreoContacto());

                                if (!mather.find() == true) {
                                    RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                    respuesta.setRc("2");
                                    respuesta.setMsg("Correo Electrónico es inválido");
                                    respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                    response = Response.status(400).entity(gson.toJson(respuesta)).build();
                                    crearPortabilidad = false;
                                    return response;
                                }
                            }

                            if (!solicitud.getTelefonoContacto().equals("")) {
                                if (solicitud.getTelefonoContacto().matches("[0-9]*")) {
                                    if (solicitud.getTelefonoContacto().length() != 7
                                            && solicitud.getTelefonoContacto().length() != 10) {
                                        RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                        respuesta.setRc("2");
                                        respuesta.setMsg("Teléfono o Celular invalido");
                                        respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                        response = Response.status(400).entity(gson.toJson(respuesta)).build();
                                        crearPortabilidad = false;
                                        return response;
                                    }
                                } else {
                                    RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                    respuesta.setRc("2");
                                    respuesta.setMsg("Teléfono o Celular invalido");
                                    respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                    response = Response.status(400).entity(gson.toJson(respuesta)).build();
                                    crearPortabilidad = false;
                                    return response;
                                }

                            }

                            if (!solicitud.getTelefonoContacto2().equals("")) {
                                if (solicitud.getTelefonoContacto2().matches("[0-9]*")) {
                                    if (solicitud.getTelefonoContacto2().length() != 7
                                            && solicitud.getTelefonoContacto2().length() != 10) {
                                        RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                        respuesta.setRc("2");
                                        respuesta.setMsg("Teléfono o Celular invalido");
                                        respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                        response = Response.status(400).entity(gson.toJson(respuesta)).build();
                                        crearPortabilidad = false;
                                        return response;
                                    }
                                } else {
                                    RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                    respuesta.setRc("2");
                                    respuesta.setMsg("Teléfono o Celular invalido");
                                    respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                    response = Response.status(400).entity(gson.toJson(respuesta)).build();
                                    crearPortabilidad = false;
                                    return response;
                                }

                            }

                            if (!solicitud.getMunicipioPortabilidad().equals("")) {
                                if (solicitud.getMunicipioPortabilidad().matches("[0-9]*")) {
                                    if (solicitud.getMunicipioPortabilidad().length() < 4) {
                                        RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                        respuesta.setRc("2");
                                        respuesta.setMsg("Municipio portabilidad invalido");
                                        respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                        response = Response.status(400).entity(gson.toJson(respuesta)).build();
                                        crearPortabilidad = false;
                                        return response;
                                    }
                                } else {
                                    RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                    respuesta.setRc("2");
                                    respuesta.setMsg("Municipio portabilidad invalido");
                                    respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                    response = Response.status(400).entity(gson.toJson(respuesta)).build();
                                    crearPortabilidad = false;
                                    return response;
                                }

                            } else {
                                RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                respuesta.setRc("2");
                                respuesta.setMsg("Municipio portabilidad invalido");
                                respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                response = Response.status(400).entity(gson.toJson(respuesta)).build();
                                crearPortabilidad = false;
                                return response;
                            }

                            //validar si el afiliado tiene portabilidad en estado aprobada, en tramite u o aprobada con prorroga
                            List<AsegPortabilidad> portabilidades = new ArrayList();
                            portabilidades = getPortabilidadRemoto().consultarPorAfiliado(afiliado.getId());
                            if (portabilidades != null && !portabilidades.isEmpty()) {
                                for (AsegPortabilidad portabilidadAfiliado : portabilidades) {
                                    if (portabilidadAfiliado.getEstadoPortabilidad() == AsegPortabilidad.ESTADO_EN_TRAMITE
                                            || portabilidadAfiliado.getEstadoPortabilidad() == AsegPortabilidad.ESTADO_APROBADA
                                            || portabilidadAfiliado.getEstadoPortabilidad() == AsegPortabilidad.ESTADO_PRORROGA) {

                                        RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                        respuesta.setRc("2");
                                        respuesta.setMsg("El Afiliado con número de documento , " + solicitud.getDocumento()
                                                + " tiene una portabilidad en estado " + portabilidadAfiliado.getEstadoPortabilidadString() + " ; si desea generar una nueva portabilidad deberá cancelar la actual.");
                                        respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                        response = Response.status(400).entity(gson.toJson(respuesta)).build();
                                        crearPortabilidad = false;
                                        return response;

                                    }
                                }

                            }

                            if (portabilidades == null || portabilidades.isEmpty() || crearPortabilidad) {

                                //validacion municipio de portabilidad
                                Date periodoInicial = new SimpleDateFormat("yyyy-MM-dd").parse(solicitud.getPeriodoInicial());
                                Date periodoFinal = new SimpleDateFormat("yyyy-MM-dd").parse(solicitud.getPeriodoFinal());
                                String departamentoPrefijo = solicitud.getMunicipioPortabilidad().substring(0, 2);
                                String municipioPrefijo = solicitud.getMunicipioPortabilidad().substring(2, solicitud.getMunicipioPortabilidad().length());
                                Ubicacion ubicacion = getUbicacionRemoto().consultarMunicipiosPorPrefijo(departamentoPrefijo, municipioPrefijo);
                                //construccion e insercion de objeto aseg portabilidad
                                if (ubicacion != null) {
                                    if (afiliado.getAfiliacionUbicacion().getId() == ubicacion.getId()) {
                                        RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                        respuesta.setRc("2");
                                        respuesta.setMsg("Municipio de portabilidad no puede ser el mismo al municipio de afiliacion.");
                                        respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                        response = Response.status(400).entity(gson.toJson(respuesta)).build();
                                        crearPortabilidad = false;
                                        return response;
                                    }
                                } else {
                                    RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                    respuesta.setRc("2");
                                    respuesta.setMsg("Municipio de portabilidad invalido.");
                                    respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                    response = Response.status(400).entity(gson.toJson(respuesta)).build();
                                    crearPortabilidad = false;
                                    return response;
                                }
                                portabilidad = new AsegPortabilidad();
                                CntPrestadorSede prestador = new CntPrestadorSede();
                                prestador.setId(1);
                                portabilidad.setCntPrestadorSede(prestador);
                                portabilidad.setAsegAfiliado(afiliado);
                                portabilidad.setUbicacion(ubicacion);
                                portabilidad.setPeriodoInicial(periodoInicial);
                                portabilidad.setPeriodoFinal(periodoFinal);
                                portabilidad.setOrigenSolicitud(AsegPortabilidad.ORIGEN_PAGINA_WEB);
                                portabilidad.setTipoPortabilidad(calcularTipoPortabilidadInt(periodoInicial, periodoFinal));
                                portabilidad.setEstadoPortabilidad(AsegPortabilidad.ESTADO_EN_TRAMITE);
                                portabilidad.setDireccion(solicitud.getDireccionContacto());
                                portabilidad.setTelefonoContacto(solicitud.getTelefonoContacto());
                                portabilidad.setTelefonoContacto2(solicitud.getTelefonoContacto2());
                                portabilidad.setCorreoElectronico(solicitud.getCorreoContacto());
                                portabilidad.setObservacionUsuario(solicitud.getObservacionPortabilidad());
                                portabilidad.setUsuarioCrea("web services");
                                portabilidad.setFechaHoraCrea(new Date());
                                portabilidad.setTerminalCrea(ipUsuario);
                                int idPortabilidad = getPortabilidadRemoto().insertar(portabilidad);
                                RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                                respuesta.setRc("0");
                                respuesta.setMsg("SUCCESS!!!");
                                respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                DetalleRespuestaPortabilidad detalle = new DetalleRespuestaPortabilidad();
                                detalle.setSolicitudPortabilidad(String.valueOf(idPortabilidad));
                                detalle.setTipoDocumento(solicitud.getTipoDocumento());
                                detalle.setDocumento(solicitud.getDocumento());
                                detalle.setPrimerNombre(afiliado.getPrimerNombre());
                                detalle.setSegundoNombre(afiliado.getSegundoNombre());
                                detalle.setPrimerApellido(afiliado.getPrimerApellido());
                                detalle.setSegundoApellido(afiliado.getSegundoApellido());
                                detalle.setFechaNacimiento(dateFormat2.format(afiliado.getFechaNacimiento()));
                                detalle.setTipoPortabilidad(calcularTipoPortabilidadString(periodoInicial, periodoFinal));
                                detalle.setEstadoSolicitud(AsegPortabilidad.ESTADO_EN_TRAMITE_STRING);
                                detalle.setCodigoRespuesta("1");
                                respuesta.setRespuesta(detalle);
                                response = Response.status(200).entity(gson.toJson(respuesta)).build();
                            }
                        } else {
                            RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                            respuesta.setRc("2");
                            respuesta.setMsg("AFILIADO NO ENCONTRADO");
                            respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                            response = Response.status(400).entity(gson.toJson(respuesta)).build();
                        }
                    } else {
                        RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                        respuesta.setRc("-1000");
                        respuesta.setMsg("AFILIADO NO ENCONTRADO");
                        respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                        response = Response.status(400).entity(gson.toJson(respuesta)).build();
                    }
                } else {
                    RespuestaPortabilidad respuesta = new RespuestaPortabilidad();
                    respuesta.setRc("-1000");
                    respuesta.setMsg("DATOS INVALIDOS.");
                    respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                    response = Response.status(400).entity(gson.toJson(respuesta)).build();

                }

            } else {
                throw new Exception("Token inválido");
            }

        } catch (Exception e) {

            throw new Exception("ERROR. " + "MENSAJE: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response consultarSolicitudPortabilidad(SolicitudConsultaPortabilidad solicitud, Integer idServicio, String bearerToken, String ipUsuario) throws Exception {
        Response response = null;
        GsonBuilder gsonBuilderRespuesta = new GsonBuilder();
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
        gsonBuilderRespuesta.setDateFormat("yyyy-MM-dd"); //Formato fecha 
        gsonBuilderRespuesta.serializeNulls();
        Gson gson = gsonBuilderRespuesta.create();
        try {
            WsConexion conexion = getWebserviceRemoto().consultaConexion(bearerToken, idServicio);
            if (conexion != null) {
                if (solicitud != null) {

                    if (solicitud.getSolicitudPortabilidad() != null && !solicitud.getSolicitudPortabilidad().equals("")) {
                        if (!solicitud.getSolicitudPortabilidad().matches("[0-9]*")) {
                            RespuestaSolicitudPortabilidad respuesta = new RespuestaSolicitudPortabilidad();
                            respuesta.setRc("-1000");
                            respuesta.setMsg("solicitud Portabilidad invalido");
                            respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                            response = Response.status(400).entity(gson.toJson(respuesta)).build();
                            return response;
                        }
                    }

                    if ((solicitud.getDocumento() != null && solicitud.getTipoDocumento() != null)
                            && (!solicitud.getDocumento().equals("") && !solicitud.getTipoDocumento().equals(""))
                            && solicitud.getSolicitudPortabilidad() == null || solicitud.getSolicitudPortabilidad().equals("")) {

                        Maestro mae = getMaestroRemoto().consultarPorValorTipo(solicitud.getTipoDocumento(), Maestro.ASEG_TIPO_DOCUMENTO);
                        if (mae != null) {
                            AsegAfiliado afiliado = getAfiliadoRemoto().consultar(mae.getId(), solicitud.getDocumento());
                            if (afiliado != null) {
                                List<AsegPortabilidad> listaPortabilidad = getPortabilidadRemoto().consultarPorAfiliado(afiliado.getId());
                                if (listaPortabilidad != null) {
                                    List<DetalleRespuestaSolicitudPortabilidad> respPortabilidades = new ArrayList<>();
                                    for (AsegPortabilidad asegPortabilidad : listaPortabilidad) {
                                        respPortabilidades.add(castDetalleRespuestaSolicitudPortabilidad(asegPortabilidad, afiliado, solicitud.getTipoDocumento()));
                                    }
                                    RespuestaSolicitudPortabilidad respuesta = new RespuestaSolicitudPortabilidad();
                                    respuesta.setRc("0");
                                    respuesta.setMsg("SUCCESS!!!");
                                    respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                    respuesta.setRespuesta(respPortabilidades);
                                    response = Response.status(200).entity(gson.toJson(respuesta)).build();

                                } else {
                                    RespuestaSolicitudPortabilidad respuesta = new RespuestaSolicitudPortabilidad();
                                    respuesta.setRc("-1000");
                                    respuesta.setMsg("No se encontraron resultados con la información recibida");
                                    respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                    response = Response.status(200).entity(gson.toJson(respuesta)).build();
                                }
                            } else {
                                RespuestaSolicitudPortabilidad respuesta = new RespuestaSolicitudPortabilidad();
                                respuesta.setRc("-1000");
                                respuesta.setMsg("No se encontraron resultados con la información recibida");
                                respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                response = Response.status(200).entity(gson.toJson(respuesta)).build();
                            }
                        } else {
                            RespuestaSolicitudPortabilidad respuesta = new RespuestaSolicitudPortabilidad();
                            respuesta.setRc("-1000");
                            respuesta.setMsg("No se encontraron resultados con la información recibida");
                            respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                            response = Response.status(200).entity(gson.toJson(respuesta)).build();
                        }
                    }

                    if ((solicitud.getDocumento() == null || solicitud.getTipoDocumento() == null)
                            || (solicitud.getDocumento().equals("") || solicitud.getTipoDocumento().equals(""))
                            && (solicitud.getSolicitudPortabilidad() != null && !solicitud.getSolicitudPortabilidad().equals(""))) {

                        AsegPortabilidad portabilidad = getPortabilidadRemoto().consultar(Integer.parseInt(solicitud.getSolicitudPortabilidad()));
                        if (portabilidad != null) {
                            List<DetalleRespuestaSolicitudPortabilidad> respPortabilidades = new ArrayList<>();
                            Maestro mae = getMaestroRemoto().consultar(portabilidad.getAsegAfiliado().getMaeTipoDocumento());
                            respPortabilidades.add(castDetalleRespuestaSolicitudPortabilidad(portabilidad, portabilidad.getAsegAfiliado(), mae.getValor()));
                            RespuestaSolicitudPortabilidad respuesta = new RespuestaSolicitudPortabilidad();
                            respuesta.setRc("0");
                            respuesta.setMsg("SUCCESS!!!");
                            respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                            respuesta.setRespuesta(respPortabilidades);
                            response = Response.status(200).entity(gson.toJson(respuesta)).build();
                        } else {
                            RespuestaSolicitudPortabilidad respuesta = new RespuestaSolicitudPortabilidad();
                            respuesta.setRc("-1000");
                            respuesta.setMsg("No se encontraron resultados con la información recibida");
                            respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                            response = Response.status(200).entity(gson.toJson(respuesta)).build();
                        }

                    }

                    if ((solicitud.getDocumento() != null && solicitud.getTipoDocumento() != null)
                            && (!solicitud.getDocumento().equals("") && !solicitud.getTipoDocumento().equals(""))
                            && (solicitud.getSolicitudPortabilidad() != null && !solicitud.getSolicitudPortabilidad().equals(""))) {

                        Maestro mae = getMaestroRemoto().consultarPorValorTipo(solicitud.getTipoDocumento(), Maestro.ASEG_TIPO_DOCUMENTO);
                        if (mae != null) {
                            AsegAfiliado afiliado = getAfiliadoRemoto().consultar(mae.getId(), solicitud.getDocumento());
                            if (afiliado != null) {

                                AsegPortabilidad portabilidad = getPortabilidadRemoto().consultarPorAfiliadoIdPortabilidad(afiliado.getId(), Integer.parseInt(solicitud.getSolicitudPortabilidad()));
                                if (portabilidad != null) {
                                    List<DetalleRespuestaSolicitudPortabilidad> respPortabilidades = new ArrayList<>();
                                    Maestro maestro = getMaestroRemoto().consultar(portabilidad.getAsegAfiliado().getMaeTipoDocumento());
                                    respPortabilidades.add(castDetalleRespuestaSolicitudPortabilidad(portabilidad, portabilidad.getAsegAfiliado(), maestro.getValor()));
                                    RespuestaSolicitudPortabilidad respuesta = new RespuestaSolicitudPortabilidad();
                                    respuesta.setRc("0");
                                    respuesta.setMsg("SUCCESS!!!");
                                    respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                    respuesta.setRespuesta(respPortabilidades);
                                    response = Response.status(200).entity(gson.toJson(respuesta)).build();
                                } else {
                                    RespuestaSolicitudPortabilidad respuesta = new RespuestaSolicitudPortabilidad();
                                    respuesta.setRc("-1000");
                                    respuesta.setMsg("No se encontraron resultados con la información recibida");
                                    respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                    response = Response.status(200).entity(gson.toJson(respuesta)).build();
                                }
                            } else {
                                RespuestaSolicitudPortabilidad respuesta = new RespuestaSolicitudPortabilidad();
                                respuesta.setRc("-1000");
                                respuesta.setMsg("No se encontraron resultados con la información recibida");
                                respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                                response = Response.status(200).entity(gson.toJson(respuesta)).build();
                            }
                        } else {
                            RespuestaSolicitudPortabilidad respuesta = new RespuestaSolicitudPortabilidad();
                            respuesta.setRc("-1000");
                            respuesta.setMsg("No se encontraron resultados con la información recibida");
                            respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                            response = Response.status(200).entity(gson.toJson(respuesta)).build();
                        }
                    }

                }

            } else {
                throw new Exception("Token inválido");
            }

        } catch (Exception e) {

            throw new Exception("ERROR. " + "MENSAJE: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response consultarAfiliado(SolicitudAfiliado solicitudAfiliado, Integer idServicio, String bearerToken, String ipUsuario) throws Exception {
        Response response = null;
        RespuestaAfiliadoSystemSavia respuesta = null;
        RespuestaAfiliadoInformacionSystemSavia afiliadoDto;
        RespuestaAfiliadoInformacionSystemSavia[] afiliados = null;
        GsonBuilder gsonBuilderRespuesta = new GsonBuilder();
        gsonBuilderRespuesta.setDateFormat("yyyy-MM-dd");
        gsonBuilderRespuesta.serializeNulls();
        Gson gson = gsonBuilderRespuesta.create();
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
        List<AsegAfiliado> asegAfiliados = null;
        try {
            WsConexion conexion = getWebserviceRemoto().consultaConexion(bearerToken, idServicio);
            if (conexion != null) {

                if (!solicitudAfiliado.getTipoDocumento().equals("") || !solicitudAfiliado.getNumeroDocumento().equals("")
                        || !solicitudAfiliado.getFechaNacimiento().equals("") || !solicitudAfiliado.getPrimerApellido().equals("")
                        || !solicitudAfiliado.getSegundoApellido().equals("") || !solicitudAfiliado.getPrimerNombre().equals("")) {

                    if (!solicitudAfiliado.getTipoDocumento().equals("")) {
                        Maestro mae = getMaestroRemoto().consultarPorValorTipo(solicitudAfiliado.getTipoDocumento(), Maestro.ASEG_TIPO_DOCUMENTO);
                        if (mae != null) {
                            asegAfiliados = getAfiliadoRemoto().consultarAfiliadoLargo(mae.getId().toString(), solicitudAfiliado.getNumeroDocumento(), solicitudAfiliado.getFechaNacimiento(), solicitudAfiliado.getPrimerNombre(), solicitudAfiliado.getSegundoNombre(), solicitudAfiliado.getPrimerApellido(), solicitudAfiliado.getSegundoApellido());
                        } else {
                            respuesta.setRegistros(0);
                            respuesta.setMensaje("Afiliado no encontrado");
                            respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                            response = Response.status(200).entity(gson.toJson(respuesta)).build();
                        }
                    } else {
                        asegAfiliados = getAfiliadoRemoto().consultarAfiliadoLargo("", solicitudAfiliado.getNumeroDocumento(), solicitudAfiliado.getFechaNacimiento(), solicitudAfiliado.getPrimerNombre(), solicitudAfiliado.getSegundoNombre(), solicitudAfiliado.getPrimerApellido(), solicitudAfiliado.getSegundoApellido());
                    }

                    if (asegAfiliados != null) {
                        int i = 0;
                        afiliados = new RespuestaAfiliadoInformacionSystemSavia[asegAfiliados.size()];
                        for (AsegAfiliado asegAfiliado : asegAfiliados) {
                            afiliadoDto = castAfiliadoInformacionSystemSavia(asegAfiliado);

                            afiliados[i] = afiliadoDto;
                            i++;
                        }

                        respuesta = new RespuestaAfiliadoSystemSavia();

                        respuesta.setRegistros(1);
                        respuesta.setMensaje("Afiliado encontrado");
                        respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                        respuesta.setAfiliados(afiliados);
                        response = Response.status(200).entity(gson.toJson(respuesta)).build();
                    } else {
                        respuesta.setRegistros(0);
                        respuesta.setMensaje("Afiliado no encontrado");
                        respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                        response = Response.status(200).entity(gson.toJson(respuesta)).build();
                    }

                } else {
                    respuesta.setRegistros(0);
                    respuesta.setMensaje("Afiliado no encontrado");
                    respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                    response = Response.status(200).entity(gson.toJson(respuesta)).build();
                }
            } else {
                respuesta.setRegistros(0);
                respuesta.setMensaje("Token invalido");
                respuesta.setFechaTransaccion(dateFormat.format(new Date()));
                response = Response.status(401).entity(gson.toJson(respuesta)).build();
            }

        } catch (Exception e) {
            respuesta.setRegistros(0);
            respuesta.setMensaje("ERROR. " + "MENSAJE: " + e.getMessage());
            respuesta.setFechaTransaccion(dateFormat.format(new Date()));
            response = Response.status(400).entity(gson.toJson(respuesta)).build();
        }
        return response;
    }

    public String calcularTipoPortabilidadString(Date periodoInicial, Date periodoFinal) {
        String tipoPortabilidad = "";
        if (periodoInicial != null
                && periodoFinal != null && !periodoInicial.equals("") && !periodoFinal.equals("")) {
            LocalDate periodoInicio = periodoInicial.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate periodoFin = periodoFinal.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            Long diasDuracion = Duration.between(periodoInicio.atStartOfDay(), periodoFin.atStartOfDay()).toDays();
            if (diasDuracion >= 0 && diasDuracion <= 30) {
                tipoPortabilidad = AsegPortabilidad.TIPO_OCASIONAL_STRING;
            } else if (diasDuracion > 30 && diasDuracion <= 365) {
                tipoPortabilidad = AsegPortabilidad.TIPO_TEMPORAL_STRING;
            } else if (diasDuracion > 365) {
                tipoPortabilidad = AsegPortabilidad.TIPO_PERMANENTE_STRING;
            }
        }
        return tipoPortabilidad;
    }

    public int calcularTipoPortabilidadInt(Date periodoInicial, Date periodoFinal) {
        int tipoPortabilidad = 0;
        if (periodoInicial != null
                && periodoFinal != null && !periodoInicial.equals("") && !periodoFinal.equals("")) {
            LocalDate periodoInicio = periodoInicial.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate periodoFin = periodoFinal.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            Long diasDuracion = Duration.between(periodoInicio.atStartOfDay(), periodoFin.atStartOfDay()).toDays();
            if (diasDuracion >= 0 && diasDuracion <= 30) {
                tipoPortabilidad = AsegPortabilidad.TIPO_OCASIONAL;
            } else if (diasDuracion > 30 && diasDuracion <= 365) {
                tipoPortabilidad = AsegPortabilidad.TIPO_TEMPORTAL;
            } else if (diasDuracion > 365) {
                tipoPortabilidad = AsegPortabilidad.TIPO_PERMANENTE;
            }
        }
        return tipoPortabilidad;
    }

    public String calcularDuracionDias(Date periodoInicial, Date periodoFinal) {
        String dias = "";
        if (periodoInicial != null && periodoFinal != null) {
            LocalDate periodoInicio = periodoInicial.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate periodoFin = periodoFinal.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            Long diasDuracion = Duration.between(periodoInicio.atStartOfDay(), periodoFin.atStartOfDay()).toDays();
            dias = diasDuracion.toString();
        }
        return dias;
    }

    public RespuestaAfiliadoInformacionSystemSavia castAfiliadoInformacionSystemSavia(AsegAfiliado afiliado) {

        RespuestaAfiliadoInformacionSystemSavia afiliadoDTO = new RespuestaAfiliadoInformacionSystemSavia();
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        try {

            if (afiliado.isRegistroBdua()) {
                afiliadoDTO.setConsecutivoBDUA(afiliado.getSerialBdua().toString());
            }
            Maestro mae = getMaestroRemoto().consultar(afiliado.getMaeTipoDocumentoCf());
            Maestro mae2 = getMaestroRemoto().consultar(afiliado.getMaeTipoDocumento());
            Maestro maeGenero = getMaestroRemoto().consultar(Integer.parseInt(afiliado.getGenero()));
            Maestro maePoblacion = getMaestroRemoto().consultar(afiliado.getMaeGrupoPoblacional());
            Maestro maeEstadoAfiliacion = getMaestroRemoto().consultar(afiliado.getMaeEstadoAfiliacion());
            Maestro maeOrigenAfiliado = getMaestroRemoto().consultar(afiliado.getMaeOrigenAfiliado());
            afiliadoDTO.setTipoDocumentoCabezaFamilia(mae.getValor());
            afiliadoDTO.setDocumentoCabezaFamilia(afiliado.getNumeroDocumentoCf());
            afiliadoDTO.setTipoDocumentoAfiliado(mae2.getValor());
            afiliadoDTO.setDocumentoAfiliado(afiliado.getNumeroDocumento());
            afiliadoDTO.setPrimerApellidoAfiliado(afiliado.getPrimerApellido());
            afiliadoDTO.setSegundoApellidoAfiliado(afiliado.getSegundoApellido());
            afiliadoDTO.setPrimerNombreAfiliado(afiliado.getPrimerNombre());
            afiliadoDTO.setSegundoNombreAfiliado(afiliado.getSegundoNombre());
            if (afiliado.getFechaNacimiento() != null) {
                afiliadoDTO.setFechaNacimientoAfiliado(dateFormat.format(afiliado.getFechaNacimiento()));
            }

            afiliadoDTO.setSexoAfiliado(maeGenero.getNombre());
            afiliadoDTO.setTipoAfiliado(afiliado.getTipoBeneficiario());
            afiliadoDTO.setParentescoCabezaFamilia(afiliado.getParentescoCotizante());
            afiliadoDTO.setGrupoPoblacional(maePoblacion.getNombre());
            afiliadoDTO.setNivelSisben(afiliado.getNivelSisben());
            afiliadoDTO.setCodDepartamentoAfiliacion(afiliado.getAfiliacionUbicacion().getPrefijo());
            afiliadoDTO.setCodMunicipioAfiliacion(afiliado.getAfiliacionUbicacion().getPrefijo());
            afiliadoDTO.setZonaAfiliacion(afiliado.getZona());
            if (afiliado.getFechaAfiliacionSgsss() != null) {
                afiliadoDTO.setFechaAfiliacionSGSSS(dateFormat.format(afiliado.getFechaAfiliacionSgsss()));
            }
            if (afiliado.getFechaAfiliacionEps() != null) {
                afiliadoDTO.setFechaAfiliacionEntidad(dateFormat.format(afiliado.getFechaAfiliacionEps()));
            }

            afiliadoDTO.setEstadoAfiliacion(maeEstadoAfiliacion.getNombre());
            afiliadoDTO.setDireccion(afiliado.getDireccionResidencia());
            afiliadoDTO.setOrigenAfiliado(maeOrigenAfiliado.getNombre());
            afiliadoDTO.setPuntajeSisben(afiliado.getPuntajeSisben().toString());
            afiliadoDTO.setTelefono(afiliado.getTelefonoFijo());
            afiliadoDTO.setCodigoIPS(afiliado.getPrimariaPrestadorSede().getCodigoHabilitacionSede());
            afiliadoDTO.setSedeIPSPortabilidad(afiliado.getPortabilidadPrestadorSede().getCodigoSede());
            if (afiliado.isDiscapacidad()) {
                afiliadoDTO.setDiscapacidad("SI");
            } else {
                afiliadoDTO.setDiscapacidad("NO");
            }

            afiliadoDTO.setRegimen(afiliado.getRegimen());
            if (afiliado.getFechaReactivacion() != null) {
                afiliadoDTO.setFechaReactivacion(dateFormat.format(afiliado.getFechaReactivacion()));
            }
            if (afiliado.getFechaEgresoEps() != null) {
                afiliadoDTO.setFechaRetiro(dateFormat.format(afiliado.getFechaEgresoEps()));
            }
            if (afiliado.getVictima()) {
                afiliadoDTO.setVictimaLey1448("SI");
            } else {
                afiliadoDTO.setVictimaLey1448("NO");
            }

            afiliadoDTO.setTipoDiscapacidad(afiliado.getTipoDiscapacidad());
            afiliadoDTO.setCodDepartamentoResidencia(afiliado.getResidenciaUbicacion().getPrefijo());
            afiliadoDTO.setCodCiudadResidencia(afiliado.getResidenciaUbicacion().getPrefijo());
            afiliadoDTO.setCodBarrioResidencia(afiliado.getBarrio());
            afiliadoDTO.setCiudadAfiliacion(afiliado.getAfiliacionUbicacion().getNombre());
            afiliadoDTO.setDepartamentoAfiliacion(afiliado.getAfiliacionUbicacion().getDescripcion());
            afiliadoDTO.setCodOrigenAfiliado(maeOrigenAfiliado.getValor());
            if (afiliado.getPortabilidadPrestadorSede() != null) {
                afiliadoDTO.setCodMunicipioPortabilidad(afiliado.getPortabilidadPrestadorSede().getDescMunicipio());
                afiliadoDTO.setCodDepartamentoPortabilidad(afiliado.getPortabilidadPrestadorSede().getDescDepartamento());
                afiliadoDTO.setDepartamentoPortabilidad(afiliado.getPortabilidadPrestadorSede().getDescDepartamento());
                afiliadoDTO.setIpsportabilidad(afiliado.getPortabilidadPrestadorSede().getNombreSede());
            }
            afiliadoDTO.setSedeIPSPrimaria(afiliado.getPrimariaPrestadorSede().getNombreSede());
            afiliadoDTO.setIpsprimaria(afiliado.getPrimariaPrestadorSede().getNombreSede());

        } catch (Exception ex) {

        }

        return afiliadoDTO;
    }

    public DetalleRespuestaSolicitudPortabilidad castDetalleRespuestaSolicitudPortabilidad(AsegPortabilidad asegPortabilidad, AsegAfiliado afiliado, String tipoDocumento) {
        DetalleRespuestaSolicitudPortabilidad detalle = new DetalleRespuestaSolicitudPortabilidad();
        try {
            java.util.Date periodoInicio = new java.util.Date(asegPortabilidad.getPeriodoInicial().getTime());
            java.util.Date periodoFin = new java.util.Date(asegPortabilidad.getPeriodoFinal().getTime());
            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            Ubicacion ubicacion = getUbicacionRemoto().consultar(asegPortabilidad.getUbicacion().getId());
            String municipio = ubicacion.getUbicacionPadre().getPrefijo() + ubicacion.getPrefijo();
            detalle.setSolicitudPortabilidad(String.valueOf(asegPortabilidad.getId()));
            detalle.setTipoDocumento(tipoDocumento);
            detalle.setDocumento(afiliado.getNumeroDocumento());
            detalle.setPrimerNombre(afiliado.getPrimerNombre());
            detalle.setSegundoNombre(afiliado.getSegundoNombre());
            detalle.setPrimerApellido(afiliado.getPrimerApellido());
            detalle.setSegundoApellido(afiliado.getSegundoApellido());
            detalle.setFechaNacimiento(dateFormat.format(afiliado.getFechaNacimiento()));
            detalle.setFechaSolicitud(dateFormat.format(asegPortabilidad.getFechaHoraCrea()));
            detalle.setTipoPortabilidad(asegPortabilidad.getTipoPortabilidadString());
            detalle.setPeriodoInicial(dateFormat.format(asegPortabilidad.getPeriodoInicial()));
            detalle.setDuracion(calcularDuracionDias(periodoInicio, periodoFin));
            detalle.setTipoSolcitud(AsegPortabilidad.TIPO_SOLICITUD_NUEVA);
            detalle.setOrigenSolicitud(asegPortabilidad.getOrigenSolicitudString());
            detalle.setMunicipioPortabilidad(municipio);
            detalle.setIPSPortabilidad(asegPortabilidad.getCntPrestadorSede().getNombreSede());
            detalle.setNombreDepartamento(ubicacion.getUbicacionPadre().getNombre());
            detalle.setNombreMunicipio(ubicacion.getNombre());
            detalle.setEstadoSolicitud(asegPortabilidad.getEstadoPortabilidadString());
            detalle.setCodigoRespuesta("0");

        } catch (Exception ex) {
            Logger.getLogger(AfiliadoServicioImpl.class
                    .getName()).log(Level.SEVERE, null, ex);
        }

        return detalle;
    }

}
