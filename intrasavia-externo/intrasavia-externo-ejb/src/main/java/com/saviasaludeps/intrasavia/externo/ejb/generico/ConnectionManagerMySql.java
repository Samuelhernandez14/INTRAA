package com.saviasaludeps.intrasavia.externo.ejb.generico;

import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * Copyright (c) 1998 by Gefion software.
 *
 * Permission to use, copy, and distribute this software for
 * NON-COMMERCIAL purposes and without fee is hereby granted
 * provided that this copyright notice appears in all copies.
 *
 */
/**
 * Esta clase permite el acceso a uno o varios pools de conexion, que son
 * definidos en un archivo de Propiedades (Pool.properties). Un cliente puede
 * conectarse al pool a traés del metodo getInstance(), lo cual le da la
 * posibilidad de registrar y comprobar conexiones del pool. Para desconectarse
 * completamente, el cliente debe llamar al metodo release() para cerrar todas
 * las conexiones abiertas y dejar el pool "limpio".
 */
public class ConnectionManagerMySql {

    private static ConnectionManagerMySql instance = null;
    private static String url = "";
    private static String name = "";
    private static String usr = "";
    private static String pass = "";

    /**
     * Retorna una instancia de conexion, creandola si es la primera vez que el
     * metodo es llamado.
     *
     * @return DBConnectionManager La instancia.
     * @throws java.lang.Exception
     */
    public static ConnectionManagerMySql getInstance() throws Exception/* throws SQLException*/ {
        if (instance == null) {
            instance = new ConnectionManagerMySql();
//            url = PropApl.getInstance().get("mysqlDbURL");
//            name = PropApl.getInstance().get("mysqlDdName");
//            usr = PropApl.getInstance().get("mysqlDbUser");
//            pass = PropApl.getInstance().get("mysqlDbPassword");
        }
        return instance;
    }

    /**
     * Carga el archivo de propiedades Pool.properties e inicializa las
     * instancias con dichos valores.
     */
    private ConnectionManagerMySql() throws Exception {
        try {
            Class.forName("com.mysql.jdbc.Driver").newInstance();
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException e) {
            throw e;
        }
    }

    /**
     * Retorna una conexion abierta. Si no hay conexion disponible, y no se ha
     * alcanzado el numero maximo de conexiones, se crea una nueva conexion.
     *
     * @return Connection Nombre de la conexion
     * @throws java.sql.SQLException
     */
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url + "/" + name, usr, pass);
    }

    public Connection getConnection(BaseDatos bd) throws SQLException {
        Connection conn = DriverManager.getConnection(bd.getCadena() + "/" + bd.getNombre(), bd.getUsuario(), bd.getContrasena());
        return conn;
    }
}
