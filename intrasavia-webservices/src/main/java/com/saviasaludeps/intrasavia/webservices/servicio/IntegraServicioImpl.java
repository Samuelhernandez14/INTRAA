/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.webservices.servicio;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.dominio.webservice.WsConexion;
import com.saviasaludeps.intrasavia.dominio.webservice.WsExternoServicio;
import com.saviasaludeps.intrasavia.dominio.webservices.Afiliado;
import com.saviasaludeps.intrasavia.externo.negocio.integra.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.reporteador.BaseDatosRemoto;
import com.saviasaludeps.intrasavia.negocio.webservice.WebserviceRemoto;
import com.saviasaludeps.intrasavia.webservices.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.webservices.rest.dominio.AfiliadoLargoDTO;
import com.saviasaludeps.intrasavia.webservices.rest.dominio.AfiliadoCortoDTO;
import com.saviasaludeps.intrasavia.webservices.rest.objeto.afiliado.RespuestaAfiliado;
import com.saviasaludeps.intrasavia.webservices.rest.objeto.afiliado.RespuestaAfiliadoInformacion;
import com.saviasaludeps.intrasavia.webservices.rest.objeto.afiliado.RespuestaListaAfiliados;
import com.saviasaludeps.intrasavia.webservices.rest.objeto.afiliado.SolicitudAfiliado;
import com.saviasaludeps.intrasavia.webservices.rest.objeto.autenticacion.Token;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import javax.ws.rs.core.MediaType;
import org.primefaces.json.JSONException;
import sun.misc.BASE64Decoder;

/**
 *
 * @author raul-palacios
 */
public class IntegraServicioImpl implements IntegraServicioIface {

    private static final int SERVICIO_TOKEN = 1;
    private static final int SERVICIO_CONSUMO = 2;

    private AfiliadoRemoto getAfiliadoRemoto() throws Exception {
        return (AfiliadoRemoto) RemotoEJB.getEJBRemotoExterno("AfiliadoServicio", AfiliadoRemoto.class.getName());
    }

    private WebserviceRemoto getWebserviceRemoto() throws Exception {
        return (WebserviceRemoto) RemotoEJB.getEJBRemoto("WebserviceServicio", WebserviceRemoto.class.getName());
    }

    private BaseDatosRemoto getBaseDatosRemoto() throws Exception {
        return (BaseDatosRemoto) RemotoEJB.getEJBRemoto("BaseDatosServicio", BaseDatosRemoto.class.getName());
    }

    @Override
    public WsConexion isAutenticado(String cadenaAutentecacion, Integer servicioAfiliado) throws Exception {
        WsConexion conexion;
        try {
            String[] partes = cadenaAutentecacion.split("\\s+");
            byte[] bytes = new BASE64Decoder().decodeBuffer(partes[1]);
            String decodificado = new String(bytes);
            String usuario = decodificado.split(":")[0];
            String contrasena = decodificado.split(":")[1];
            conexion = getWebserviceRemoto().validarConexion(usuario, contrasena, servicioAfiliado);
        } catch (IOException e) {
            throw new Exception("ERROR interno del sistema, comuniquese con el administrador (Autenticación 1)");
        } catch (Exception ex) {
            throw new Exception("ERROR interno del sistema, comuniquese con el administrador (Autenticación 2)");
        }
        return conexion;
    }

    @Override
    public AfiliadoCortoDTO consultarAfiliadoCorto(String tipoDocumento, String documento, Integer baseDatosId) throws Exception {
//        SimpleDateFormat fhSF = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        SimpleDateFormat fSF = new SimpleDateFormat("yyyy-MM-dd");
        AfiliadoCortoDTO afiliadoDto = null;
        try {
            BaseDatos baseDatos = getBaseDatosRemoto().consultar(baseDatosId);
            if (baseDatos != null) {
                Afiliado afiliado = getAfiliadoRemoto().consultarAfiliado(tipoDocumento, documento, baseDatos);
                if (afiliado != null) {
                    afiliadoDto = new AfiliadoCortoDTO();
                    afiliadoDto.setContrato(afiliado.getContratoAfiliado());
                    afiliadoDto.setDocumento(afiliado.getDocumento());
                    afiliadoDto.setTipoDocumento(afiliado.getTipoDocumento());
                    afiliadoDto.setPrimerNombre(afiliado.getPrimerNombre());
                    afiliadoDto.setSegundoNombre(afiliado.getSegundoNombre());
                    afiliadoDto.setPrimerApellido(afiliado.getPrimerApellido());
                    afiliadoDto.setSegundoApellido(afiliado.getSegundoApellido());
                    afiliadoDto.setCodigoSexo(afiliado.getCodigoSexo());
                    afiliadoDto.setFechaNacimiento(fSF.format(afiliado.getFechaNacimiento()));
                    afiliadoDto.setDireccion(afiliado.getDireccion());
                    afiliadoDto.setTelefono(afiliado.getTelefono());
                    afiliadoDto.setCodigoDepartamento(afiliado.getCodigoDepartamento());
                    afiliadoDto.setCodigoCiudad(afiliado.getCodigoCiudad());
                    afiliadoDto.setCodigoBarrio(afiliado.getCodigoBarrio());
                    afiliadoDto.setCodigoZona(afiliado.getCodigoZona());
                    afiliadoDto.setEstadoCodigo(afiliado.getEstadoAfiliadoCodigo());
                    afiliadoDto.setEstado(afiliado.getEstadoAfiliadoDescripcion());
                    afiliadoDto.setRespuesta(AfiliadoCortoDTO.CODIGO_RESPUESTA_AFILIADO_ENCONTRADO);
                }
            } else {
                throw new Exception("ERROR interno del sistema, comuniquese con el administrador");
            }
        } catch (Exception e) {
            throw new Exception("ERROR interno del sistema, comuniquese con el administrador");
        }
        return afiliadoDto;
    }

    @Override
    public AfiliadoLargoDTO consultarAfiliadoLargo(String tipoDocumento, String documento, Integer baseDatosId) throws Exception {
//        SimpleDateFormat fhSF = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//        SimpleDateFormat fSF = new SimpleDateFormat("yyyy-MM-dd");
        AfiliadoLargoDTO afiliadoDto = null;
        try {
            BaseDatos baseDatos = getBaseDatosRemoto().consultar(baseDatosId);
            if (baseDatos != null) {
                Afiliado afiliado = getAfiliadoRemoto().consultarAfiliado(tipoDocumento, documento, baseDatos);
                if (afiliado != null) {
                    afiliadoDto = new AfiliadoLargoDTO();
                    afiliadoDto.setContratoAfiliado(afiliado.getContratoAfiliado());
                    afiliadoDto.setTipoDocumento(afiliado.getTipoDocumento());
                    afiliadoDto.setDocumento(afiliado.getDocumento());
                    afiliadoDto.setFichaSisben(afiliado.getFichaSisben());
                    afiliadoDto.setNucleo(afiliado.getNucleo());
                    afiliadoDto.setPersona(afiliado.getPersona());
                    afiliadoDto.setPuntajeSisben(afiliado.getPuntajeSisben());
                    afiliadoDto.setPrimerNombre(afiliado.getPrimerNombre());
                    afiliadoDto.setSegundoNombre(afiliado.getSegundoNombre());
                    afiliadoDto.setPrimerApellido(afiliado.getPrimerApellido());
                    afiliadoDto.setSegundoApellido(afiliado.getSegundoApellido());
                    afiliadoDto.setSexoCodigo(afiliado.getCodigoSexo());
                    afiliadoDto.setSexoDescripcion(afiliado.getSexoDescripcion());
                    afiliadoDto.setFechaNacimiento(afiliado.getFechaNacimiento());
                    afiliadoDto.setDireccion(afiliado.getDireccion());
                    afiliadoDto.setTelefono(afiliado.getTelefono());
//                    afiliadoDto.setCelular(afiliado.getCelular()); 
                    afiliadoDto.setEstadoCivilDescripcion(afiliado.getEstadoCivilDescripcion());
                    afiliadoDto.setPlanCodigo(afiliado.getPlanCodigo());
//                    afiliadoDto.setCarnetizado(afiliado.isCarnetizado());
                    afiliadoDto.setGrupoEtnicoCodigo(afiliado.getGrupoEtnicoCodigo());
//                    afiliadoDto.setDiscapacidad(afiliado.isDiscapacidad());
                    afiliadoDto.setEstadoCivilCodigo(afiliado.getEstadoCivilCodigo());
                    afiliadoDto.setConsecutivo(afiliado.getConsecutivo());
                    afiliadoDto.setBarrioCodigo(afiliado.getCodigoBarrio());
//                    afiliadoDto.setDiscapacidad(afiliado.isDiscapacidad());
                    afiliadoDto.setLocalCodigo(afiliado.getLocalCodigo());
                    afiliadoDto.setDepartamentoCodigo(afiliado.getCodigoDepartamento());
                    afiliadoDto.setCiudadCodigo(afiliado.getCodigoCiudad());
                    afiliadoDto.setZonaCodigo(afiliado.getCodigoZona());
                    afiliadoDto.setFechaCarnetizado(afiliado.getFechaCarnetizado());
                    afiliadoDto.setMunicipioContrato(afiliado.getMunicipioContrato());
                    afiliadoDto.setCabezaFamiliaTipoDocumento(afiliado.getCabezaFamiliaTipoDocumento());
                    afiliadoDto.setCabezaFamiliaDocumento(afiliado.getCabezaFamiliaDocumento());
                    afiliadoDto.setPoblacionGrupo(afiliado.getPoblacionGrupo());
                    afiliadoDto.setFechaAfilSGSS(afiliado.getFechaAfilSGSS());
                    afiliadoDto.setDiscapacidadTipo(afiliado.getDiscapacidadTipo());
                    afiliadoDto.setEmail2(afiliado.getEmail2());
                    afiliadoDto.setNivelSisben(afiliado.getNivelSisben());
                    afiliadoDto.setTipoAfiliadoCodigo(afiliado.getTipoAfiliadoCodigo());
                    afiliadoDto.setFechaAfiliadoAdministradora(afiliado.getFechaAfiliadoAdministradora());
                    afiliadoDto.setFechaRetiro(afiliado.getFechaRetiro());
                    afiliadoDto.setBeneficiarioMayor18(afiliado.getBeneficiarioMayor18());
                    afiliadoDto.setOrigenAfiliadoCodigo(afiliado.getOrigenAfiliadoCodigo());
                    afiliadoDto.setEstadoAfiliadoCodigo(afiliado.getEstadoAfiliadoCodigo());
                    afiliadoDto.setCausaEstadoCodigo(afiliado.getCausaEstadoCodigo());
                    afiliadoDto.setParentescoCodigo(afiliado.getParentescoCodigo());
                    try {
                        afiliadoDto.setModeloLiquidacion(afiliado.getModeloLiquidacion().trim());
                    } catch (Exception e) {
                        afiliadoDto.setModeloLiquidacion(afiliado.getModeloLiquidacion());
                    }
                    afiliadoDto.setSubsidioParcial(afiliado.getSubsidioParcial());
                    afiliadoDto.setObservaciones(afiliado.getObservaciones());
                    afiliadoDto.setEntidadPensionalCodigo(afiliado.getEntidadPensionalCodigo());
                    afiliadoDto.setEntidadAnteriorCodigo(afiliado.getEntidadAnteriorCodigo());
                    afiliadoDto.setFechaRegistroSistema(afiliado.getFechaRegistroSistema());
                    afiliadoDto.setFechaActivacion(afiliado.getFechaActivacion());
                    afiliadoDto.setEpsCodigo(afiliado.getEpsCodigo());
                    afiliadoDto.setRegionalCodigo(afiliado.getRegionalCodigo());
                    afiliadoDto.setIpsCodigo(afiliado.getIpsCodigo());
                    afiliadoDto.setIpsSedeCodigo(afiliado.getIpsSedeCodigo());
                    afiliadoDto.setContratoMunicipioLegal(afiliado.getContratoMunicipioLegal());
                    afiliadoDto.setCiudadCXMCodigo(afiliado.getCiudadCXMCodigo());
                    afiliadoDto.setDepartamentoCXMCodigo(afiliado.getDepartamentoCXMCodigo());
                    afiliadoDto.setCrecfi(afiliado.getCrecfi());
                    afiliadoDto.setCategoriaCodigo(afiliado.getCategoriaCodigo());
                    afiliadoDto.setCiudadCXMNombre(afiliado.getCiudadCXMNombre());
                    afiliadoDto.setRegionalCXMCodigo(afiliado.getRegionalCXMCodigo());
                    afiliadoDto.setCiudadDescripcion(afiliado.getCiudadDescripcion());
                    afiliadoDto.setRazonSocial(afiliado.getRazonSocial());
//                    afiliadoDto.setTipoIdentificacion(afiliado.isTipoIdentificacion());
                    afiliadoDto.setIpsCiudadCodigo(afiliado.getIpsCiudadCodigo());
                    afiliadoDto.setSedeNombre(afiliado.getSedeNombre());
                    afiliadoDto.setIpsDepartamentoCodigo(afiliado.getIpsDepartamentoCodigo());
                    afiliadoDto.setDepartamentoCXMNombre(afiliado.getDepartamentoCXMNombre());
                    afiliadoDto.setBarrioDescripcion(afiliado.getBarrioDescripcion());
                    afiliadoDto.setLocalDescripcion(afiliado.getLocalDescripcion());
                    afiliadoDto.setRegionCodigo(afiliado.getRegionCodigo());
                    afiliadoDto.setCiudadResidencia(afiliado.getCiudadResidencia());
                    afiliadoDto.setDepartamentoResidencia(afiliado.getDepartamentoResidencia());
                    afiliadoDto.setEstadoAfiliadoDescripcion(afiliado.getEstadoAfiliadoDescripcion());
                    afiliadoDto.setCausaDescripcion(afiliado.getCausaDescripcion());
                    afiliadoDto.setParentescoDescripcion(afiliado.getParentescoDescripcion());
                    afiliadoDto.setEstadoCarnetDescripcion(afiliado.getEstadoCarnetDescripcion());
                    afiliadoDto.setEstadoCarnet(afiliado.getEstadoCarnet());
                    afiliadoDto.setIpsTipoDocumento(afiliado.getIpsTipoDocumento());
                    afiliadoDto.setIpsTipoDocumentoDescripcion(afiliado.getIpsTipoDocumentoDescripcion());
                    afiliadoDto.setPlanDescripcion(afiliado.getPlanDescripcion());
                    afiliadoDto.setEpsNombre(afiliado.getEpsNombre());
                    afiliadoDto.setZonaDescripcion(afiliado.getZonaDescripcion());
                    afiliadoDto.setOrigenAfiliadioDescripcion(afiliado.getOrigenAfiliadioDescripcion());
                    afiliadoDto.setCategoriaDescripcion(afiliado.getCategoriaDescripcion());
                    afiliadoDto.setAplicaSubsidioParcial(afiliado.getAplicaSubsidioParcial());
                    afiliadoDto.setEntidadPencionalDescripcion(afiliado.getEntidadPencionalDescripcion());
                    afiliadoDto.setDiscapacidadDescripcion(afiliado.getDiscapacidadDescripcion());
                    afiliadoDto.setDiscapacidad2Descripcion(afiliado.getDiscapacidad2Descripcion());
                    afiliadoDto.setNivelSisbenEs(afiliado.getNivelSisbenEs());
                    afiliadoDto.setNivelSisbenDescripcion(afiliado.getNivelSisbenDescripcion());
//                    afiliadoDto.setAfiliadoAsociado(afiliado.isAfiliadoAsociado());
                    afiliadoDto.setTipoAfiliadoDescripcion(afiliado.getTipoAfiliadoDescripcion());
//                    afiliadoDto.setBDUA(afiliado.isBDUA());
                    afiliadoDto.setBDUADescripcion(afiliado.getBDUADescripcion());
                    afiliadoDto.setDepartamentoNacimientoCodigo(afiliado.getDepartamentoNacimientoCodigo());
                    afiliadoDto.setCiudadNacimientoCodigo(afiliado.getCiudadNacimientoCodigo());
                    afiliadoDto.setCabildo(afiliado.getCabildo());
                    afiliadoDto.setComunidad(afiliado.getComunidad());
                    afiliadoDto.setIpsPortabilidad(afiliado.getIpsPortabilidad());
                    afiliadoDto.setEmigracionDescripcion(afiliado.getEmigracionDescripcion());
                    afiliadoDto.setFechaSistemaPortabilidad(afiliado.getFechaSistemaPortabilidad());
                    afiliadoDto.setCarnetizadoEs(afiliado.getCarnetizadoEs());
                    afiliadoDto.setGrupoEtnico(afiliado.getGrupoEtnico());
                    afiliadoDto.setGrupoPoblacionalEs(afiliado.getGrupoPoblacionalEs());
                    afiliadoDto.setDepartamentoEs(afiliado.getDepartamentoEs());
                    afiliadoDto.setVictima(afiliado.getVictima());
//                    afiliadoDto.setConsecutivoHistoria(afiliado.isConsecutivoHistoria());
                }
            } else {
                throw new Exception("ERROR interno del sistema, comuniquese con el administrador (Afiliado 1) - No encontro la BD destino");
            }
        } catch (Exception e) {
            throw new Exception("ERROR interno del sistema, comuniquese con el administrador (Afiliado 2) - " + "MENSAJE: " + e.getMessage());
        }
        return afiliadoDto;
    }

    @Override
    public AfiliadoCortoDTO consultarAfiliadoCortoWebServices(String tipoDocumento, String documento) throws Exception {
        AfiliadoCortoDTO afiliadoDto = new AfiliadoCortoDTO();;
        try {
            //CONSUMO TOKEN
            Token token;
            WsExternoServicio servicioToken = getWebserviceRemoto().consultarServicioExterno(SERVICIO_TOKEN);
            WsExternoServicio servicioConsumo = getWebserviceRemoto().consultarServicioExterno(SERVICIO_CONSUMO);
            if (servicioToken != null && servicioConsumo != null) {
                if (servicioToken.getWsExternoUsuario() == null) {
                    throw new Exception("Asignación de servicio inválido, comuniquese con el administrador");
                }
                String httpURL
                        = servicioToken.getWsExternoUsuario().getUrl()
                        + servicioToken.getUrl();
                token = consumoToken(
                        httpURL,
                        servicioToken.getWsExternoUsuario().getUsuario(),
                        servicioToken.getWsExternoUsuario().getContrasena()
                );
                httpURL
                        = servicioConsumo.getWsExternoUsuario().getUrl()
                        + servicioConsumo.getUrl();
                SolicitudAfiliado solicituid = new SolicitudAfiliado();
                solicituid.setTipoDocumento(tipoDocumento);
                solicituid.setNumeroDocumento(documento);
                RespuestaAfiliado respuestaAfiliado = consumoSolicitud(httpURL, token, solicituid);
                if (respuestaAfiliado != null && respuestaAfiliado.getAfiliados() != null) {
                    if (respuestaAfiliado.getCodigoRespuesta() == RespuestaAfiliado.CODIGO_RESPUESTA_ERROR_AUTENTICACION
                            || respuestaAfiliado.getCodigoRespuesta() == RespuestaAfiliado.CODIGO_RESPUESTA_ERROR_COMUNICACION) {
                        throw new Exception("Error interno de comunicación");
                    }
                    if (respuestaAfiliado.getCodigoRespuesta() == RespuestaAfiliado.CODIGO_RESPUESTA_AFILIADO_ENCONTRADO) {
                        RespuestaListaAfiliados respListAfil = respuestaAfiliado.getAfiliados()[0];
                        RespuestaAfiliadoInformacion afiliado = respListAfil.getAfiliado()[0];
                        afiliadoDto.setContrato(afiliado.getContratoAfiliado());
                        afiliadoDto.setDocumento(afiliado.getDocumento());
                        afiliadoDto.setTipoDocumento(afiliado.getTipoDocumento());
                        afiliadoDto.setPrimerNombre(afiliado.getPrimerNombre());
                        afiliadoDto.setSegundoNombre(afiliado.getSegundoNombre());
                        afiliadoDto.setPrimerApellido(afiliado.getPrimerApellido());
                        afiliadoDto.setSegundoApellido(afiliado.getSegundoApellido());
                        afiliadoDto.setCodigoSexo(afiliado.getSexoCodigo());
                        afiliadoDto.setFechaNacimiento(afiliado.getFechaNacimiento());
                        afiliadoDto.setDireccion(afiliado.getDireccion());
                        afiliadoDto.setTelefono(afiliado.getTelefono());
                        afiliadoDto.setCodigoDepartamento(Integer.parseInt(afiliado.getDepartamentoCodigo()));
                        afiliadoDto.setCodigoCiudad(Integer.parseInt(afiliado.getCiudadCodigo()));
//                        afiliadoDto.setCodigoBarrio(afiliado.getCodigoBarrio());
                        afiliadoDto.setCodigoZona(afiliado.getZonaCodigo());
//                        afiliadoDto.setEstadoCodigo(afiliado.getEstadoAfiliadoCodigo());
                        afiliadoDto.setEstado(afiliado.getEstadoAfiliadoDescripcion());
                        afiliadoDto.setRespuesta(AfiliadoCortoDTO.CODIGO_RESPUESTA_AFILIADO_ENCONTRADO);
                    }
                } else {
                    throw new Exception("Error interno de comunicación");
                }
            } else {
                throw new Exception("No se logro la autenticación");
            }
        } catch (Exception e) {
            throw new Exception("ERROR. " + "MENSAJE: " + e.getMessage());
        }
        return afiliadoDto;
    }

    @Override
    public AfiliadoLargoDTO consultarAfiliadoLargoWebServices(String tipoDocumento, String documento) throws Exception {
        AfiliadoLargoDTO afiliadoDto = null;
        try {
            //CONSUMO TOKEN
            Token token;
            WsExternoServicio servicioToken = getWebserviceRemoto().consultarServicioExterno(SERVICIO_TOKEN);
            WsExternoServicio servicioConsumo = getWebserviceRemoto().consultarServicioExterno(SERVICIO_CONSUMO);
            if (servicioToken != null && servicioConsumo != null) {
                if (servicioToken.getWsExternoUsuario() == null) {
                    throw new Exception("Asignación de servicio inválido, comuniquese con el administrador");
                }
                String httpURL
                        = servicioToken.getWsExternoUsuario().getUrl()
                        + servicioToken.getUrl();
                token = consumoToken(
                        httpURL,
                        servicioToken.getWsExternoUsuario().getUsuario(),
                        servicioToken.getWsExternoUsuario().getContrasena()
                );
                httpURL
                        = servicioConsumo.getWsExternoUsuario().getUrl()
                        + servicioConsumo.getUrl();
                SolicitudAfiliado solicituid = new SolicitudAfiliado();
                solicituid.setTipoDocumento(tipoDocumento);
                solicituid.setNumeroDocumento(documento);
                RespuestaAfiliado respuestaAfiliado = consumoSolicitud(httpURL, token, solicituid);
                if (respuestaAfiliado != null && respuestaAfiliado.getAfiliados() != null) {
                    if (respuestaAfiliado.getCodigoRespuesta() == RespuestaAfiliado.CODIGO_RESPUESTA_ERROR_AUTENTICACION
                            || respuestaAfiliado.getCodigoRespuesta() == RespuestaAfiliado.CODIGO_RESPUESTA_ERROR_COMUNICACION) {
                        throw new Exception("Error interno de comunicación");
                    }
                    if (respuestaAfiliado.getCodigoRespuesta() == RespuestaAfiliado.CODIGO_RESPUESTA_AFILIADO_ENCONTRADO) {
                        RespuestaListaAfiliados respListAfil = respuestaAfiliado.getAfiliados()[0];
                        RespuestaAfiliadoInformacion afiliado = respListAfil.getAfiliado()[0];
                        afiliadoDto = new AfiliadoLargoDTO();
                        afiliadoDto.setContratoAfiliado(afiliado.getContratoAfiliado());
                        afiliadoDto.setTipoDocumento(afiliado.getTipoDocumento());
                        afiliadoDto.setDocumento(afiliado.getDocumento());
                        afiliadoDto.setFichaSisben(afiliado.getFichaSisben());
                        afiliadoDto.setNucleo(afiliado.getNucleo());
                        afiliadoDto.setPersona(afiliado.getPersona());
                        afiliadoDto.setPuntajeSisben(afiliado.getPuntajeSisben());
                        afiliadoDto.setPrimerNombre(afiliado.getPrimerNombre());
                        afiliadoDto.setSegundoNombre(afiliado.getSegundoNombre());
                        afiliadoDto.setPrimerApellido(afiliado.getPrimerApellido());
                        afiliadoDto.setSegundoApellido(afiliado.getSegundoApellido());
                        afiliadoDto.setSexoCodigo(afiliado.getSexoCodigo());
                        afiliadoDto.setSexoDescripcion(afiliado.getSexoDescripcion());
                        afiliadoDto.setFechaNacimiento(afiliado.getFechaNacimiento());
                        afiliadoDto.setDireccion(afiliado.getDireccion());
                        afiliadoDto.setTelefono(afiliado.getTelefono());
                        afiliadoDto.setEstadoCivilDescripcion(afiliado.getEstadoCivilDescripcion());
                        afiliadoDto.setPlanCodigo(Integer.parseInt(afiliado.getPlanCodigo()));
                        afiliadoDto.setDepartamentoCodigo(Integer.parseInt(afiliado.getDepartamentoCodigo()));
                        afiliadoDto.setCiudadCodigo(Integer.parseInt(afiliado.getCiudadCodigo()));
                        afiliadoDto.setZonaCodigo(afiliado.getZonaCodigo());
                        afiliadoDto.setMunicipioContrato(afiliado.getMunicipioContrato());
                        afiliadoDto.setCabezaFamiliaTipoDocumento(afiliado.getCabezaFamiliaTipoDocumento());
                        afiliadoDto.setCabezaFamiliaDocumento(afiliado.getCabezaFamiliaDocumento());
                        afiliadoDto.setPoblacionGrupo(afiliado.getGrupoPoblacionales());
                        afiliadoDto.setFechaAfilSGSS(afiliado.getFechaAfilSGSS());
                        afiliadoDto.setDiscapacidadTipo(afiliado.getDiscapacidadTipo());
                        afiliadoDto.setNivelSisben(afiliado.getNivelSisben());
                        afiliadoDto.setFechaAfiliadoAdministradora(afiliado.getFechaAfiliadoAdministradora());
                        afiliadoDto.setBeneficiarioMayor18(afiliado.getBeneficiarioMayor18());
                        try {
                            afiliadoDto.setModeloLiquidacion(afiliado.getModeloLiquidacion().trim());
                        } catch (Exception e) {
                            afiliadoDto.setModeloLiquidacion(afiliado.getModeloLiquidacion());
                        }
                        afiliadoDto.setFechaRegistroSistema(afiliado.getFechaRegistroSistema());
                        afiliadoDto.setFechaActivacion(afiliado.getFechaActivacion());
                        afiliadoDto.setEpsCodigo(afiliado.getEpsCodigo());
                        afiliadoDto.setContratoMunicipioLegal(afiliado.getContratoMunicipioLegal());
                        afiliadoDto.setCiudadCXMCodigo(Integer.parseInt(afiliado.getCiudadCXMCodigo()));
                        afiliadoDto.setDepartamentoCXMCodigo(Integer.parseInt(afiliado.getDepartamentoCXMCodigo()));
                        afiliadoDto.setCrecfi(afiliado.getCrefi());
                        afiliadoDto.setCiudadCXMNombre(afiliado.getCiudadCXMNombre());
                        afiliadoDto.setCiudadDescripcion(afiliado.getCiudadDescripcion());
                        afiliadoDto.setRazonSocial(afiliado.getRazonSocial());
                        afiliadoDto.setIpsCiudadCodigo(Integer.parseInt(afiliado.getIpsCiudadCodigo()));
                        afiliadoDto.setSedeNombre(afiliado.getSedeNombre());
                        afiliadoDto.setIpsDepartamentoCodigo(Integer.parseInt(afiliado.getIpsDepartamentoCodigo()));
                        afiliadoDto.setDepartamentoCXMNombre(afiliado.getDepartamentoCXMNombre());
                        afiliadoDto.setBarrioDescripcion(afiliado.getBarrioDescripcion());
                        afiliadoDto.setLocalDescripcion(afiliado.getLocalDescripcion());
                        afiliadoDto.setCiudadResidencia(afiliado.getCiudadResidencia());
                        afiliadoDto.setDepartamentoResidencia(afiliado.getDepartamentoResidencia());
                        afiliadoDto.setEstadoAfiliadoDescripcion(afiliado.getEstadoAfiliadoDescripcion());
                        afiliadoDto.setCausaDescripcion(afiliado.getCausaDescripcion());
                        afiliadoDto.setParentescoDescripcion(afiliado.getParentescoDescripcion());
                        afiliadoDto.setIpsTipoDocumento(afiliado.getIpsTipoDocumento());
                        afiliadoDto.setIpsTipoDocumentoDescripcion(afiliado.getIpsTipoDocumentoDescripcion());
                        afiliadoDto.setPlanDescripcion(afiliado.getDescPlan());
                        afiliadoDto.setZonaDescripcion(afiliado.getZonaDescripcion());
                        afiliadoDto.setOrigenAfiliadioDescripcion(afiliado.getOrigenAfiliadioDescripcion());
                        afiliadoDto.setCategoriaDescripcion(afiliado.getCategoriaDescripcion());
                        afiliadoDto.setDiscapacidadDescripcion(afiliado.getDiscapacidadDescripcion());
                        afiliadoDto.setDiscapacidad2Descripcion(afiliado.getDiscapacidad2Descripcion());
                        afiliadoDto.setNivelSisbenDescripcion(afiliado.getNivelSisbenDescripcion());
                        afiliadoDto.setTipoAfiliadoDescripcion(afiliado.getTipoAfiliadoDescripcion());
                        afiliadoDto.setBDUADescripcion(afiliado.getBduaDescripcion());
                        afiliadoDto.setDepartamentoNacimientoCodigo(Integer.parseInt(afiliado.getDepartamentoNacimientoCodigo()));
                        afiliadoDto.setCiudadNacimientoCodigo(Integer.parseInt(afiliado.getCiudadNacimientoCodigo()));
                        afiliadoDto.setIpsPortabilidad(afiliado.getIpsPortabilidad());
                        afiliadoDto.setGrupoPoblacionalEs(afiliado.getGrupoPoblacionales());
                        afiliadoDto.setDepartamentoEs(afiliado.getDepartamentoEs());
                        afiliadoDto.setVictima(afiliado.getVictima());
                    }
                } else {
                    throw new Exception("Error interno de comunicación");
                }
            } else {
                throw new Exception("No se logro la autenticación");
            }
        } catch (Exception e) {
            throw new Exception("ERROR. " + "MENSAJE: " + e.getMessage());
        }
        return afiliadoDto;
    }

    private static Token consumoToken(String httpURL, String usuario, String contrasena) throws Exception {
        Token token = null;
        try {
            URL url = new URL(httpURL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", MediaType.APPLICATION_FORM_URLENCODED);
            conn.setRequestProperty("Connection", "Keep-Alive");
            conn.setDoOutput(true);
            //Conexion y carga de variables
            String input = "grant_type=" + "password&username=" + usuario + "&password=" + contrasena;
            int len = input.length();
            conn.setRequestProperty("Content-Length", Integer.toString(len));
            conn.connect();
            OutputStreamWriter osw = new OutputStreamWriter(conn.getOutputStream());
            osw.write(input, 0, len);
            osw.flush();
            //Lectura por linea
            InputStream ins = conn.getInputStream();
            InputStreamReader isr = new InputStreamReader(ins);
            try (BufferedReader in = new BufferedReader(isr)) {
                String inputLine;
                token = null;
                if ((inputLine = in.readLine()) != null) {
                    Gson gson = new Gson();
                    token = gson.fromJson(inputLine, Token.class);
                }
            }
        } catch (JsonSyntaxException | IOException ex) {
            throw new Exception("Ip, Usuario o Cantraseña Incorrecta");
        }
        return token;
    }

    private static RespuestaAfiliado consumoSolicitud(String httpUrl, Token token, SolicitudAfiliado solicitud) {
        RespuestaAfiliado respuesta = null;
        try {
            //Objeto GSON
            GsonBuilder gsonBuilderRespuesta = new GsonBuilder();
            gsonBuilderRespuesta.setDateFormat("yyyy-MM-dd"); //Formato fecha 
            gsonBuilderRespuesta.serializeNulls();
            Gson gson = gsonBuilderRespuesta.create();
            //Inicio consumos
            URL url = new URL(httpUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Authorization", "Bearer " + token.getAccessToken()); // Autenticacion 
            conn.setRequestProperty("Connection", "Keep-Alive");
            conn.setRequestMethod("POST");
            String jsonEntrada = gson.toJson(solicitud);
            InputStreamReader read;
            int len = jsonEntrada.length();
            conn.connect();
            OutputStreamWriter outStr = new OutputStreamWriter(conn.getOutputStream());
            outStr.write(jsonEntrada, 0, len);
            outStr.flush();
            try {
                read = new InputStreamReader(conn.getInputStream(), "UTF-8");
            } catch (IOException exception) {
                read = new InputStreamReader(conn.getErrorStream(), "UTF-8");
            }
            //Lectura por linea
            InputStream ins = conn.getInputStream();
            InputStreamReader isr = new InputStreamReader(ins);
            try (BufferedReader in = new BufferedReader(isr)) {
                String inputLine;
                String result = "";
                while ((inputLine = in.readLine()) != null) {
                    result += inputLine;
                }
                final RespuestaAfiliado respuestasAfiliado[] = gson.fromJson(result, RespuestaAfiliado[].class);
                if (respuestasAfiliado.length == 0) {
                    System.err.println("ERROR: Sin respuesta");
                } else {
                    respuesta = respuestasAfiliado[0];
                }
            }
        } catch (MalformedURLException ex) {
            System.err.println("ERROR: " + ex.getMessage());
        } catch (IOException ex) {
            System.err.println("ERROR: " + ex.getMessage());
        } catch (JsonSyntaxException | JSONException ex) {
            System.err.println("ERROR: " + ex.toString());
        }
        return respuesta;
    }

}
