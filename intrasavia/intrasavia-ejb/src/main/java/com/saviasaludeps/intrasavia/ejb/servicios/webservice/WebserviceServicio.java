/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.webservice;

import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import java.util.List;
import com.saviasaludeps.intrasavia.dominio.webservice.WsConexion;
import com.saviasaludeps.intrasavia.dominio.webservice.WsExternoServicio;
import com.saviasaludeps.intrasavia.dominio.webservice.WsExternoToken;
import com.saviasaludeps.intrasavia.dominio.webservice.WsExternoUsuario;
import com.saviasaludeps.intrasavia.dominio.webservice.WsServicio;
import com.saviasaludeps.intrasavia.dominio.webservice.WsTransaccion;
import com.saviasaludeps.intrasavia.ejb.entidades.BasesDatos;
import com.saviasaludeps.intrasavia.ejb.entidades.WsConexiones;
import com.saviasaludeps.intrasavia.ejb.entidades.WsExternoTokens;
import com.saviasaludeps.intrasavia.ejb.entidades.WsExternoUsuarios;
import com.saviasaludeps.intrasavia.ejb.entidades.WsServicios;
import com.saviasaludeps.intrasavia.ejb.entidades.WsTokens;
import com.saviasaludeps.intrasavia.ejb.entidades.WsTransacciones;
import com.saviasaludeps.intrasavia.ejb.utilidades.Encrypt;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.webservice.WebserviceRemoto;
import java.util.Date;

/**
 *
 * @author ripalacios
 */
@Stateless
@Remote(WebserviceRemoto.class)
public class WebserviceServicio extends GenericoServicio implements WebserviceRemoto {

    @Override
    public WsConexion validarConexion(String usuario, String contrasena, Integer idServicio) throws Exception {
        WsConexion conexion = null;
        try {
            String sql = "FROM WsConexionesServicios AS cose "
                    + "INNER JOIN cose.wsConexionesId AS co "
                    + "INNER JOIN cose.wsServiciosId AS se "
                    + "LEFT JOIN se.wsExternoServiciosId AS exse "
                    + "INNER JOIN exse.wsExternoUsuariosId AS exus "
                    + "WHERE co.usuario = :usuario "
                    + "AND co.contrasena = :contrasena "
                    + "AND se.id = :servicio_id ";
            Query query = getEntityManager().createQuery(sql)
                    .setParameter("usuario", usuario)
                    .setParameter("contrasena", Encrypt.sha512(contrasena))
                    .setParameter("servicio_id", idServicio);
            List<Object> list = query.getResultList();
            if (list != null && list.size() > 0) {
                WsConexiones conexiones = (WsConexiones) ((Object[]) list.get(0))[1];
                WsServicios servicios = (WsServicios) ((Object[]) list.get(0))[2];
                //Servicio Principal
                WsExternoServicio servicioExterno = null;
                if (servicios.getWsExternoServiciosId() != null) {
                    //Cargar Externo Usuario
                    WsExternoUsuario usuarioExterno = null;
                    if (servicios.getWsExternoServiciosId().getWsExternoUsuariosId() != null && servicios.getWsExternoServiciosId().getTipo() == WsExternoServicio.TIPO_WEB_SERVICES) {
                        WsExternoUsuarios usuarios = servicios.getWsExternoServiciosId().getWsExternoUsuariosId();
                        WsExternoToken tokenExterno = null;
                        if (usuarios.getWsExternoTokensId() != null) {
                            WsExternoTokens tokens = usuarios.getWsExternoTokensId();
                            tokenExterno = new WsExternoToken(
                                    tokens.getId(),
                                    tokens.getNombre(),
                                    tokens.getDescripcion(),
                                    tokens.getUrl(),
                                    tokens.getUsuario(),
                                    tokens.getContrasena(),
                                    tokens.getLlave(),
                                    tokens.getIp(),
                                    tokens.getToken(),
                                    tokens.getFechaHoraInicio(),
                                    tokens.getTiempo(),
                                    tokens.getFechaHoraFin()
                            );
                        }
                        usuarioExterno = new WsExternoUsuario(
                                usuarios.getId(),
                                usuarios.getNombre(),
                                usuarios.getDescripcion(),
                                usuarios.getUrl(),
                                tokenExterno
                        );
                    }
                    BaseDatos baseDatos = null;
                    if (servicios.getWsExternoServiciosId().getBasesDatosId() != null && servicios.getWsExternoServiciosId().getTipo() == WsExternoServicio.TIPO_BASE_DATOS) {
                        BasesDatos basesDatos = servicios.getWsExternoServiciosId().getBasesDatosId();
                        baseDatos = new BaseDatos(
                                basesDatos.getId(),
                                basesDatos.getCadena(),
                                basesDatos.getNombre(),
                                basesDatos.getUsuario(),
                                basesDatos.getContrasena()
                        );
                    }
                    //Cargar Externo Servicio
                    servicioExterno = new WsExternoServicio(
                            servicios.getWsExternoServiciosId().getId(),
                            servicios.getWsExternoServiciosId().getNombre(),
                            servicios.getWsExternoServiciosId().getTipo(),
                            baseDatos,
                            usuarioExterno
                    );
                }
                //Servicio Contingencia            
                WsExternoServicio servicioExternoCont = null;
                if (servicios.getWsExternoServiciosIdCont() != null) {
                    //Cargar Externo Usuario
                    WsExternoUsuario usuarioExterno = null;
                    if (servicios.getWsExternoServiciosIdCont().getWsExternoUsuariosId() != null && servicios.getWsExternoServiciosIdCont().getTipo() == WsExternoServicio.TIPO_WEB_SERVICES) {
                        WsExternoUsuarios usuarios = servicios.getWsExternoServiciosIdCont().getWsExternoUsuariosId();
                        WsExternoToken tokenExterno = null;
                        if (usuarios.getWsExternoTokensId() != null) {
                            WsExternoTokens tokens = usuarios.getWsExternoTokensId();
                            tokenExterno = new WsExternoToken(
                                    tokens.getId(),
                                    tokens.getNombre(),
                                    tokens.getDescripcion(),
                                    tokens.getUrl(),
                                    tokens.getUsuario(),
                                    tokens.getContrasena(),
                                    tokens.getLlave(),
                                    tokens.getIp(),
                                    tokens.getToken(),
                                    tokens.getFechaHoraInicio(),
                                    tokens.getTiempo(),
                                    tokens.getFechaHoraFin()
                            );
                        }
                        usuarioExterno = new WsExternoUsuario(
                                usuarios.getId(),
                                usuarios.getNombre(),
                                usuarios.getDescripcion(),
                                usuarios.getUrl(),
                                tokenExterno
                        );
                    }
                    BaseDatos baseDatos = null;
                    if (servicios.getWsExternoServiciosIdCont().getBasesDatosId() != null && servicios.getWsExternoServiciosIdCont().getTipo() == WsExternoServicio.TIPO_BASE_DATOS) {
                        BasesDatos basesDatos = servicios.getWsExternoServiciosIdCont().getBasesDatosId();
                        baseDatos = new BaseDatos(
                                basesDatos.getId(),
                                basesDatos.getCadena(),
                                basesDatos.getNombre(),
                                basesDatos.getUsuario(),
                                basesDatos.getContrasena()
                        );
                    }
                    //Cargar Externo Servicio
                    servicioExternoCont = new WsExternoServicio(
                            servicios.getWsExternoServiciosIdCont().getId(),
                            servicios.getWsExternoServiciosIdCont().getNombre(),
                            servicios.getWsExternoServiciosIdCont().getTipo(),
                            baseDatos,
                            usuarioExterno
                    );
                }
                //Cargar Servicio
                WsServicio servicio = new WsServicio(
                        servicios.getId(),
                        servicios.getNombre(),
                        servicios.getDescripcion(),
                        servicios.getTiempoCont(),
                        servicios.getCont(),
                        servicios.getActivo(),
                        servicioExterno,
                        servicioExternoCont
                );
                //Cargar Conexion
                conexion = new WsConexion(
                        conexiones.getId(),
                        conexiones.getNombre(),
                        conexiones.getTipoAutenticacion(),
                        conexiones.getUsuario(),
                        conexiones.getContrasena(),
                        conexiones.getLlave(),
                        conexiones.getIp(),
                        conexiones.getActivo(),
                        servicio
                );
            }
        } catch (NoResultException e) {
            Exception("Usuario y/o contraseña invalido para este servicio", e);
        } catch (Exception e) {
            Exception("Usuario y/o contraseña invalido para este servicio", e);
        } finally {
            cerrarEntityManager();
        }
        return conexion;
    }
        

    @Override
    public WsExternoServicio consultarServicioExterno(int id) throws Exception {
        WsExternoServicio objRes = null;
        
        return objRes;
    }

    @Override
    public void insertarToken(Integer idConexion, Integer idServcicio, String token, int tiempo) throws Exception {
        try {
            
        } catch (NoResultException e) {
        } catch (Exception e) {
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public WsServicio consultarServicio(Integer id) throws Exception {
        WsServicio servicio = null;
        try {
            WsServicios servicios = (WsServicios) getEntityManager().find(WsServicios.class, id);
            //Servicio Principal
            WsExternoServicio servicioExterno = null;
            if (servicios.getWsExternoServiciosId() != null) {
                //Cargar Externo Usuario
                WsExternoUsuario usuarioExterno = null;
                if (servicios.getWsExternoServiciosId().getWsExternoUsuariosId() != null && servicios.getWsExternoServiciosId().getTipo() == WsExternoServicio.TIPO_WEB_SERVICES) {
                    WsExternoUsuarios usuarios = servicios.getWsExternoServiciosId().getWsExternoUsuariosId();
                    WsExternoToken tokenExterno = null;
                    if (usuarios.getWsExternoTokensId() != null) {
                        WsExternoTokens tokens = usuarios.getWsExternoTokensId();
                        tokenExterno = new WsExternoToken(
                                tokens.getId(),
                                tokens.getNombre(),
                                tokens.getDescripcion(),
                                tokens.getUrl(),
                                tokens.getUsuario(),
                                tokens.getContrasena(),
                                tokens.getLlave(),
                                tokens.getIp(),
                                tokens.getToken(),
                                tokens.getFechaHoraInicio(),
                                tokens.getTiempo(),
                                tokens.getFechaHoraFin()
                        );
                    }
                    usuarioExterno = new WsExternoUsuario(
                            usuarios.getId(),
                            usuarios.getNombre(),
                            usuarios.getDescripcion(),
                            usuarios.getUrl(),
                            tokenExterno
                    );
                }
                BaseDatos baseDatos = null;
                if (servicios.getWsExternoServiciosId().getBasesDatosId() != null && servicios.getWsExternoServiciosId().getTipo() == WsExternoServicio.TIPO_BASE_DATOS) {
                    BasesDatos basesDatos = servicios.getWsExternoServiciosId().getBasesDatosId();
                    baseDatos = new BaseDatos(
                            basesDatos.getId(),
                            basesDatos.getCadena(),
                            basesDatos.getNombre(),
                            basesDatos.getUsuario(),
                            basesDatos.getContrasena()
                    );
                }
                //Cargar Externo Servicio
                servicioExterno = new WsExternoServicio(
                        servicios.getWsExternoServiciosId().getId(),
                        servicios.getWsExternoServiciosId().getNombre(),
                        servicios.getWsExternoServiciosId().getTipo(),
                        baseDatos,
                        usuarioExterno
                );
            }
            //Servicio Contingencia            
            WsExternoServicio servicioExternoCont = null;
            if (servicios.getWsExternoServiciosIdCont() != null) {
                //Cargar Externo Usuario
                WsExternoUsuario usuarioExterno = null;
                if (servicios.getWsExternoServiciosIdCont().getWsExternoUsuariosId() != null && servicios.getWsExternoServiciosIdCont().getTipo() == WsExternoServicio.TIPO_WEB_SERVICES) {
                    WsExternoUsuarios usuarios = servicios.getWsExternoServiciosIdCont().getWsExternoUsuariosId();
                    WsExternoToken tokenExterno = null;
                    if (usuarios.getWsExternoTokensId() != null) {
                        WsExternoTokens tokens = usuarios.getWsExternoTokensId();
                        tokenExterno = new WsExternoToken(
                                tokens.getId(),
                                tokens.getNombre(),
                                tokens.getDescripcion(),
                                tokens.getUrl(),
                                tokens.getUsuario(),
                                tokens.getContrasena(),
                                tokens.getLlave(),
                                tokens.getIp(),
                                tokens.getToken(),
                                tokens.getFechaHoraInicio(),
                                tokens.getTiempo(),
                                tokens.getFechaHoraFin()
                        );
                    }
                    usuarioExterno = new WsExternoUsuario(
                            usuarios.getId(),
                            usuarios.getNombre(),
                            usuarios.getDescripcion(),
                            usuarios.getUrl(),
                            tokenExterno
                    );
                }
                BaseDatos baseDatos = null;
                if (servicios.getWsExternoServiciosIdCont().getBasesDatosId() != null && servicios.getWsExternoServiciosIdCont().getTipo() == WsExternoServicio.TIPO_BASE_DATOS) {
                    BasesDatos basesDatos = servicios.getWsExternoServiciosIdCont().getBasesDatosId();
                    baseDatos = new BaseDatos(
                            basesDatos.getId(),
                            basesDatos.getCadena(),
                            basesDatos.getNombre(),
                            basesDatos.getUsuario(),
                            basesDatos.getContrasena()
                    );
                }
                //Cargar Externo Servicio
                servicioExternoCont = new WsExternoServicio(
                        servicios.getWsExternoServiciosIdCont().getId(),
                        servicios.getWsExternoServiciosIdCont().getNombre(),
                        servicios.getWsExternoServiciosIdCont().getTipo(),
                        baseDatos,
                        usuarioExterno
                );
            }
            //Cargar Servicio
            servicio = new WsServicio(
                    servicios.getId(),
                    servicios.getNombre(),
                    servicios.getDescripcion(),
                    servicios.getTiempoCont(),
                    servicios.getCont(),
                    servicios.getActivo(),
                    servicioExterno,
                    servicioExternoCont
            );
        } catch (NoResultException e) {
            servicio = null;
        } catch (Exception e) {
            servicio = null;
        } finally {
            cerrarEntityManager();
        }
        return servicio;
    }
    
    
    @Override
    public WsConexion consultaConexion(String token, Integer idServicioInterno) throws Exception {
        WsConexion conexion = null;
        try {
            //Consulta Token
            String sql1 = "FROM WsTokens "
                    + "WHERE token = '" + token + "' ";
            Query query1 = getEntityManager().createQuery(sql1);
//                    .setParameter("token", 9);
            WsTokens token1 = (WsTokens) query1.getSingleResult();
            if (token1.getFechaHoraFin().before(new Date())) {
                throw new Exception("Token inválido");
            }
            String sql = "FROM WsConexionesServicios AS cose "//0
                    + "INNER JOIN cose.wsConexionesId AS co "//1
                    + "INNER JOIN cose.wsServiciosId AS se "//2
                    + "WHERE se.id = :servicio_interno_id "
                    + "AND co.id = :conexion_id "
                    + "AND co.activo = true "
                    + "AND se.activo = true ";
            Query query = getEntityManager().createQuery(sql)
                    .setParameter("conexion_id", token1.getWsConexionesId().getId())
                    .setParameter("servicio_interno_id", idServicioInterno);
            List<Object> list = query.getResultList();
            if (list != null && list.size() > 0) {
                WsConexiones conexiones = (WsConexiones) ((Object[]) list.get(0))[1];
                WsServicios servicios = (WsServicios) ((Object[]) list.get(0))[2];
                //Servicio Principal
                WsExternoServicio servicioExterno = null;
                if (servicios.getWsExternoServiciosId() != null) {
                    //Cargar Externo Usuario
                    WsExternoUsuario usuarioExterno = null;
                    if (servicios.getWsExternoServiciosId().getWsExternoUsuariosId() != null && servicios.getWsExternoServiciosId().getTipo() == WsExternoServicio.TIPO_WEB_SERVICES) {
                        WsExternoUsuarios usuarios = servicios.getWsExternoServiciosId().getWsExternoUsuariosId();
                        WsExternoToken tokenExterno = null;
                        if (usuarios.getWsExternoTokensId() != null) {
                            WsExternoTokens tokens = usuarios.getWsExternoTokensId();
                            tokenExterno = new WsExternoToken(
                                    tokens.getId(),
                                    tokens.getNombre(),
                                    tokens.getDescripcion(),
                                    tokens.getUrl(),
                                    tokens.getUsuario(),
                                    tokens.getContrasena(),
                                    tokens.getLlave(),
                                    tokens.getIp(),
                                    tokens.getToken(),
                                    tokens.getFechaHoraInicio(),
                                    tokens.getTiempo(),
                                    tokens.getFechaHoraFin()
                            );
                        }
                        usuarioExterno = new WsExternoUsuario(
                                usuarios.getId(),
                                usuarios.getNombre(),
                                usuarios.getDescripcion(),
                                usuarios.getUrl(),
                                tokenExterno
                        );
                    }
                    BaseDatos baseDatos = null;
                    if (servicios.getWsExternoServiciosId().getBasesDatosId() != null && servicios.getWsExternoServiciosId().getTipo() == WsExternoServicio.TIPO_BASE_DATOS) {
                        BasesDatos basesDatos = servicios.getWsExternoServiciosId().getBasesDatosId();
                        baseDatos = new BaseDatos(
                                basesDatos.getId(),
                                basesDatos.getCadena(),
                                basesDatos.getNombre(),
                                basesDatos.getUsuario(),
                                basesDatos.getContrasena()
                        );
                    }
                    //Cargar Externo Servicio
                    servicioExterno = new WsExternoServicio(
                            servicios.getWsExternoServiciosId().getId(),
                            servicios.getWsExternoServiciosId().getNombre(),
                            servicios.getWsExternoServiciosId().getTipo(),
                            baseDatos,
                            usuarioExterno
                    );
                }
                //Servicio Contingencia            
                WsExternoServicio servicioExternoCont = null;
                if (servicios.getWsExternoServiciosIdCont() != null) {
                    //Cargar Externo Usuario
                    WsExternoUsuario usuarioExterno = null;
                    if (servicios.getWsExternoServiciosIdCont().getWsExternoUsuariosId() != null && servicios.getWsExternoServiciosIdCont().getTipo() == WsExternoServicio.TIPO_WEB_SERVICES) {
                        WsExternoUsuarios usuarios = servicios.getWsExternoServiciosIdCont().getWsExternoUsuariosId();
                        WsExternoToken tokenExterno = null;
                        if (usuarios.getWsExternoTokensId() != null) {
                            WsExternoTokens tokens = usuarios.getWsExternoTokensId();
                            tokenExterno = new WsExternoToken(
                                    tokens.getId(),
                                    tokens.getNombre(),
                                    tokens.getDescripcion(),
                                    tokens.getUrl(),
                                    tokens.getUsuario(),
                                    tokens.getContrasena(),
                                    tokens.getLlave(),
                                    tokens.getIp(),
                                    tokens.getToken(),
                                    tokens.getFechaHoraInicio(),
                                    tokens.getTiempo(),
                                    tokens.getFechaHoraFin()
                            );
                        }
                        usuarioExterno = new WsExternoUsuario(
                                usuarios.getId(),
                                usuarios.getNombre(),
                                usuarios.getDescripcion(),
                                usuarios.getUrl(),
                                tokenExterno
                        );
                    }
                    BaseDatos baseDatos = null;
                    if (servicios.getWsExternoServiciosIdCont().getBasesDatosId() != null && servicios.getWsExternoServiciosIdCont().getTipo() == WsExternoServicio.TIPO_BASE_DATOS) {
                        BasesDatos basesDatos = servicios.getWsExternoServiciosIdCont().getBasesDatosId();
                        baseDatos = new BaseDatos(
                                basesDatos.getId(),
                                basesDatos.getCadena(),
                                basesDatos.getNombre(),
                                basesDatos.getUsuario(),
                                basesDatos.getContrasena()
                        );
                    }
                    //Cargar Externo Servicio
                    servicioExternoCont = new WsExternoServicio(
                            servicios.getWsExternoServiciosIdCont().getId(),
                            servicios.getWsExternoServiciosIdCont().getNombre(),
                            servicios.getWsExternoServiciosIdCont().getTipo(),
                            baseDatos,
                            usuarioExterno
                    );
                }
                //Cargar Servicio
                WsServicio servicio = new WsServicio(
                        servicios.getId(),
                        servicios.getNombre(),
                        servicios.getDescripcion(),
                        servicios.getTiempoCont(),
                        servicios.getCont(),
                        servicios.getActivo(),
                        servicioExterno,
                        servicioExternoCont
                );
                //Cargar Conexion
                conexion = new WsConexion(
                        conexiones.getId(),
                        conexiones.getNombre(),
                        conexiones.getTipoAutenticacion(),
                        conexiones.getUsuario(),
                        conexiones.getContrasena(),
                        conexiones.getLlave(),
                        conexiones.getIp(),
                        conexiones.getActivo(),
                        servicio
                );
            }
        } catch (NoResultException e) {
            Exception("Token inválido", e);
        } catch (Exception e) {
            Exception("Token inválido", e);
        } finally {
            cerrarEntityManager();
        }
        return conexion;
    }
    
    @Override
    public int insertarTransaccion(WsTransaccion obj) throws Exception {
        int id = 0;
        try {
            WsTransacciones per = new WsTransacciones();
            per.setWsServiciosId(new WsServicios(obj.getWsServicio().getId()));
            per.setWsConexionesId(new WsConexiones(obj.getWsConexion().getId()));
            per.setEstado(obj.getEstado());
            per.setIpSolicitud(obj.getIpSolicitud());
            per.setUsuario(obj.getUsuario());
            per.setToken(obj.getToken());
            per.setFechaHoraSolicitud(obj.getFechaHoraSolicitud());
            per.setFechaHoraRespuesta(obj.getFechaHoraRespuesta());
            per.setContingencia(obj.getContingencia());
            per.setJsonSolicitud(obj.getJsonSolicitud());
            per.setJsonRespuesta(obj.getJsonRespuesta());
            id = (int) getEntityManager().merge(per).getId();
            obj.setId(id);
        } catch (NoResultException e) {
            id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return id;
    }

    @Override
    public void actualizarTransaccion(WsTransaccion obj) throws Exception {
        try {
            WsTransacciones per = new WsTransacciones();
            per.setId(obj.getId());
            per.setWsServiciosId(new WsServicios(obj.getWsServicio().getId()));
            per.setWsConexionesId(new WsConexiones(obj.getWsConexion().getId()));
            per.setEstado(obj.getEstado());
            per.setIpSolicitud(obj.getIpSolicitud());
            per.setUsuario(obj.getUsuario());
            per.setToken(obj.getToken());
            per.setFechaHoraSolicitud(obj.getFechaHoraSolicitud());
            per.setFechaHoraRespuesta(obj.getFechaHoraRespuesta());
            per.setContingencia(obj.getContingencia());
            per.setJsonSolicitud(obj.getJsonSolicitud());
            per.setJsonRespuesta(obj.getJsonRespuesta());
            getEntityManager().merge(per);
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

}
