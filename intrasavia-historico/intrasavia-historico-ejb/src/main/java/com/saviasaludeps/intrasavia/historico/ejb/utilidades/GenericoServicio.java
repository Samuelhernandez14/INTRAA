/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.utilidades;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author ripalacios
 */
public class GenericoServicio {
    
    protected static final String CONSULTAR = "CONSULTAR";
    protected static final String CONSULTAR_TODOS = "CONSULTAR_TODOS";
    protected static final String INSERTAR = "INSERTAR";
    protected static final String ACTUALIZAR = "ACTUALIZAR";
    protected static final String ELIMINAR = "ELIMINAR";

    @PersistenceContext(unitName = "mssqlConnection")
    protected EntityManager em;
    protected EntityManager getEntityManager() {
        return em;
    }
    protected void cerrarEntityManager() {
//        if(em!=null && em.isOpen())em.close();
    }
    
//    public Connection getConnection() throws SQLException {
//        Session session = em.unwrap(Session.class);
//        SessionImplementor sessionImplementor = (SessionImplementor) session;
//        return sessionImplementor.getJdbcConnectionAccess().obtainConnection();
//    }
    
    protected void Exception(String mensaje, String ...values) throws Exception {
        throw new Exception(getMessageException("", new Exception(mensaje), values));
    }

    protected void Exception(String key, Exception ex, String ...values) throws Exception {
        throw new Exception(getMessageException(key, ex, values));
    }

    private String getMessageException(String key, Exception e, String ...values) {
        String _mensaje;
        switch(key){
            case CONSULTAR_TODOS:
                _mensaje = "Error al consultar una lista de registros";
                break;
            case CONSULTAR:
                _mensaje = "Error al consultar un registro";
                break;
            case INSERTAR:
                _mensaje = "Error al insertar un registro";
                break;
            case ACTUALIZAR:
                _mensaje = "Error al editar un registro";
                break;
            case ELIMINAR:
                _mensaje = "Error al eliminar un registro";
                break;
            default:
                _mensaje = "Error "+key;
                break;
        }
        _mensaje += " ("+e.getMessage()+")";
        for (String value : values) {
            _mensaje += "\n - "+value;
        }
        return _mensaje;
    }

}
