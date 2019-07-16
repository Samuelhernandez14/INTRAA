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
import com.saviasaludeps.intrasavia.dominio.webservice.WsExternoUsuario;
import com.saviasaludeps.intrasavia.dominio.webservice.WsServicio;
import com.saviasaludeps.intrasavia.ejb.entidades.WsConexiones;
import com.saviasaludeps.intrasavia.ejb.entidades.WsExternoServicios;
import com.saviasaludeps.intrasavia.ejb.entidades.WsServicios;
import com.saviasaludeps.intrasavia.ejb.entidades.WsTokens;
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
//        WsConexion conexion = null;
//        try {
//            String sql = "FROM WsConexionesServicios AS cose "
//                    + "INNER JOIN cose.wsConexionesId AS co "
//                    + "INNER JOIN cose.wsServiciosId AS se "
//                    + "LEFT JOIN se.wsExternoServiciosId AS exse "
//                    + "INNER JOIN exse.wsExternoUsuariosId AS exus "
//                    + "WHERE co.usuario = :usuario "
//                    + "AND co.contrasena = :contrasena "
//                    + "AND se.id = :servicio_id ";
//            Query query = getEntityManager().createQuery(sql)
//                    .setParameter("usuario", usuario)
//                    .setParameter("contrasena", Encrypt.sha512(contrasena))
//                    .setParameter("servicio_id", idServicio);
//            List<Object> list = query.getResultList();
//            if (list != null && list.size() > 0) {
//                WsConexiones conexiones = (WsConexiones) ((Object[]) list.get(0))[1];
//                WsServicios servicios = (WsServicios) ((Object[]) list.get(0))[2];
//                WsExternoServicio servicioExterno = null;
//                if (servicios.getWsExternoServiciosId() != null) {
//                    //Cargar Externo Usuario
//                    WsExternoUsuario usuarioExterno = new WsExternoUsuario(
//                            servicios.getWsExternoServiciosId().getWsExternoUsuariosId().getId(),
//                            servicios.getWsExternoServiciosId().getWsExternoUsuariosId().getNombre(),
//                            servicios.getWsExternoServiciosId().getWsExternoUsuariosId().getUsuario(),
//                            servicios.getWsExternoServiciosId().getWsExternoUsuariosId().getContrasena(),
//                            servicios.getWsExternoServiciosId().getWsExternoUsuariosId().getUrl()
//                    );
//                    //Cargar Externo Servicio
//                    servicioExterno = new WsExternoServicio(
//                            servicios.getWsExternoServiciosId().getId(),
//                            servicios.getWsExternoServiciosId().getNombre(),
//                            servicios.getWsExternoServiciosId().getUrl(),
//                            usuarioExterno
//                    );
//                }
//                //Cargar Servicio
//                WsServicio servicio = new WsServicio(
//                        servicios.getId(),
//                        servicios.getNombre(),
//                        servicios.getUrl(),
//                        servicioExterno
//                );
//                //Cargar Conexion
//                conexion = new WsConexion(
//                        conexiones.getId(),
//                        conexiones.getNombre(),
//                        conexiones.getUsuario(),
//                        conexiones.getContrasena(),
//                        conexiones.getIp(),
//                        conexiones.getActivo(),
//                        servicio
//                );
//                //Carga de base de datos
//                if (conexiones.getBasesDatosId() != null) {
//                    BaseDatos baseDatos = new BaseDatos(
//                            conexiones.getBasesDatosId().getId(),
//                            conexiones.getBasesDatosId().getCadena(),
//                            conexiones.getBasesDatosId().getNombre(),
//                            conexiones.getBasesDatosId().getUsuario(),
//                            conexiones.getBasesDatosId().getContrasena()
//                    );
//                    conexion.setBaseDatos(baseDatos);
//                }
//            }
//        } catch (NoResultException e) {
//            Exception("Usuario y/o contraseña invalido para este servicio", e);
//        } catch (Exception e) {
//            Exception("Usuario y/o contraseña invalido para este servicio", e);
//        } finally {
//            cerrarEntityManager();
//        }
//        return conexion;
        WsConexion conexion = null;
        try {
            String sql = "FROM WsConexionesServicios AS cose "
                    + "INNER JOIN cose.wsConexionesId AS co "
                    + "WHERE co.usuario = :usuario "
                    + "AND co.contrasena = :contrasena "
                    + "AND cose.wsServiciosId.id = :servicio_id ";
            Query query = getEntityManager().createQuery(sql)
                    .setParameter("usuario", usuario)
                    .setParameter("contrasena", Encrypt.sha512(contrasena))
                    .setParameter("servicio_id", idServicio);
            List<Object> list = query.getResultList();
            if (list != null && list.size() > 0) {
                WsConexiones conexiones = (WsConexiones) ((Object[]) list.get(0))[1];
                conexion = new WsConexion();
                conexion.setId(conexiones.getId());
                conexion.setNombre(conexiones.getNombre());
                conexion.setUsuario(conexiones.getUsuario());
                conexion.setContrasena(conexiones.getContrasena());
                conexion.setActivo(conexiones.getActivo());
                conexion.setBaseDatos(new BaseDatos(conexiones.getBasesDatosId().getId()));
                conexion.setUsuarioCrea(conexiones.getUsuarioCrea());
                conexion.setTerminalCrea(conexiones.getTerminalCrea());
                conexion.setFechaHoraCrea(conexiones.getFechaHoraCrea());
                conexion.setUsuarioModifica(conexiones.getUsuarioModifica());
                conexion.setTerminalModifica(conexiones.getTerminalModifica());
                conexion.setFechaHoraModifica(conexiones.getFechaHoraModifica());
            }
        } catch (NoResultException e) {
            Exception("Usuario y/ contraseña invalido para este servicio", e);
        } catch (Exception e) {
            Exception("Usuario y/ contraseña invalido para este servicio", e);
        } finally {
            cerrarEntityManager();
        }
        return conexion;
    }

    @Override
    public WsExternoServicio consultarServicioExterno(int id) throws Exception {
        WsExternoServicio objRes = null;
        try {
            WsExternoServicios per = (WsExternoServicios) getEntityManager().find(WsExternoServicios.class, id);
            objRes = new WsExternoServicio();
            objRes.setId(per.getId());
            objRes.setNombre(per.getNombre());
            objRes.setUrl(per.getUrl());
            objRes.setWsExternoUsuario(new WsExternoUsuario(
                    per.getWsExternoUsuariosId().getId(),
                    per.getWsExternoUsuariosId().getNombre(),
                    per.getWsExternoUsuariosId().getUsuario(),
                    per.getWsExternoUsuariosId().getContrasena(),
                    per.getWsExternoUsuariosId().getUrl()
            ));
        } catch (NoResultException e) {
            objRes = null;
        } catch (Exception e) {
            objRes = null;
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return objRes;
    }

    @Override
    public void insertarToken(Integer idConexion, Integer idServcicio, String token, int tiempo) throws Exception {
        try {
            WsTokens wsToken = new WsTokens();
            wsToken.setWsConexionesId(new WsConexiones(idConexion));
            wsToken.setWsServiciosId(new WsServicios(idServcicio));
            wsToken.setTiempo(tiempo);
            wsToken.setFechaHoraCrea(new Date());
            getEntityManager().merge(token);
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
            WsExternoServicio servicioExterno = null;
            if (servicios.getWsExternoServiciosId() != null) {
                //Cargar Externo Usuario
                WsExternoUsuario usuarioExterno = new WsExternoUsuario(
                        servicios.getWsExternoServiciosId().getWsExternoUsuariosId().getId(),
                        servicios.getWsExternoServiciosId().getWsExternoUsuariosId().getNombre(),
                        servicios.getWsExternoServiciosId().getWsExternoUsuariosId().getUsuario(),
                        servicios.getWsExternoServiciosId().getWsExternoUsuariosId().getContrasena(),
                        servicios.getWsExternoServiciosId().getWsExternoUsuariosId().getUrl()
                );
                //Cargar Externo Servicio
                servicioExterno = new WsExternoServicio(
                        servicios.getWsExternoServiciosId().getId(),
                        servicios.getWsExternoServiciosId().getNombre(),
                        servicios.getWsExternoServiciosId().getUrl(),
                        usuarioExterno
                );
            }
            //Cargar Servicio
            servicio = new WsServicio(
                    servicios.getId(),
                    servicios.getNombre(),
                    servicios.getUrl(),
                    servicioExterno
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

}
