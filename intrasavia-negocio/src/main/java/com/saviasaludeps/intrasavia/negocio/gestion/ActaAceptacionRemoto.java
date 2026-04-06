package com.saviasaludeps.intrasavia.negocio.gestion;

import com.saviasaludeps.intrasavia.dominio.gestion.ActaAceptacion;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.gestion.Solicitud;
import java.util.List;
import javax.ejb.Remote;

/**
 * Interface remota para Actas de Aceptación.
 * Define el contrato del EJB remoto expuesto al módulo web.
 *
 * @author shernanb
 */
@Remote
public interface ActaAceptacionRemoto {

    int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception;
    List<ActaAceptacion> consultarLista(ParamConsulta paramConsulta) throws Exception;
    ActaAceptacion consultar(int id) throws Exception;
    ActaAceptacion consultarReporte(int id) throws Exception;
    int insertar(ActaAceptacion obj) throws Exception;
    void actualizar(ActaAceptacion obj) throws Exception;
    ActaAceptacion eliminar(int id) throws Exception;
    List<ActaAceptacion> consultarTodos(int empresaId) throws Exception;
    List<Solicitud> consultarSolicitudesPorActa(int actaId) throws Exception;
}