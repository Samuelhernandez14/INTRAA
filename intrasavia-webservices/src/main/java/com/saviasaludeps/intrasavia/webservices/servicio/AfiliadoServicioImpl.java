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
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AsegUbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PortabilidadRemoto;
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

    @Override
    public Response solicitudPortabilidad(SolicitudPortabilidad solicitud, String bearerToken, String ipUsuario) throws Exception {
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
            String tokenWs = PropApl.getInstance().get(PropApl.WS_SERVIDOR_TOKEN);
            if (bearerToken != null && bearerToken.equals(tokenWs)) {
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
    public Response consultarSolicitudPortabilidad(SolicitudConsultaPortabilidad solicitud, String bearerToken, String ipUsuario) throws Exception {
        Response response = null;
        GsonBuilder gsonBuilderRespuesta = new GsonBuilder();
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
        gsonBuilderRespuesta.setDateFormat("yyyy-MM-dd"); //Formato fecha 
        gsonBuilderRespuesta.serializeNulls();
        Gson gson = gsonBuilderRespuesta.create();
        try {
            String tokenWs = PropApl.getInstance().get(PropApl.WS_SERVIDOR_TOKEN);
            if (bearerToken != null && bearerToken.equals(tokenWs)) {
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
