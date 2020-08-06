/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.aseguramiento.NovedadAseguramiento;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.NovedadesAseguramiento;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.NovedadAseguramientoRemoto;
import java.util.List;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import org.hibernate.Session;

@Stateless
@Remote(NovedadAseguramientoRemoto.class)
public class NovedadAseguramientoServicio extends GenericoServicio implements NovedadAseguramientoRemoto {
    
    @Override
    public NovedadAseguramiento consultar(int id) throws java.lang.Exception {
        NovedadAseguramiento objRes = null;
        try {
            objRes = castEntidadNegocio((NovedadesAseguramiento) getEntityManager().find(NovedadesAseguramiento.class, id));
        } catch (NoResultException e) {
            objRes = null;
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return objRes;
    }

    @Override
    public int insertar(NovedadAseguramiento obj) throws java.lang.Exception {
        int _id = 0;
        try {
            _id = (int) getEntityManager().merge(castNegocioEntidad(obj)).getId();
            obj.setId(_id);
        } catch (NoResultException e) {
            _id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return _id;
    }

    @Override
    public void actualizar(NovedadAseguramiento obj) throws java.lang.Exception {
        try {
            //getEntityManager().merge(castNegocioEntidad(obj));
            NovedadesAseguramiento regn = castNegocioEntidad(obj);
            Session session = getEntityManager().unwrap(Session.class);
            String strQuery = "UPDATE NovedadesAseguramiento a SET ";
            strQuery += " a.tipoDocumento = :tipoDocumento ,";
            strQuery += " a.numeroDocumento = :numeroDocumento ,";
            strQuery += " a.primerApellido = :primerApellido ,";
            strQuery += " a.segundoApellido = :segundoApellido ,";
            strQuery += " a.primerNombre = :primerNombre ,";
            strQuery += " a.segundoNombre = :segundoNombre ,";
            strQuery += " a.fechaNacimiento = :fechaNacimiento ,";
            strQuery += " a.sexo = :sexo ,";
            strQuery += " a.departamentoAfiliacion = :departamentoAfiliacion ,";
            strQuery += " a.municipioAfiliacion = :municipioAfiliacion ,";
            strQuery += " a.estadoAfiliacion = :estadoAfiliacion ,";
            strQuery += " a.contratoAfiliado = :contratoAfiliado ,";
            strQuery += " a.departamentoResidencia = :departamentoResidencia ,";
            strQuery += " a.municipioResidencia = :municipioResidencia ,";
            strQuery += " a.zona = :zona ,";
            strQuery += " a.direccionAfiliado = :direccionAfiliado ,";
            strQuery += " a.telefono = :telefono ,";
            strQuery += " a.celular = :celular ,";
            strQuery += " a.email = :email ,";
            strQuery += " a.fechaExpedicionDocumento = :fechaExpedicionDocumento ,";
            strQuery += " a.observacion = :observacion ,";
            //auditoria
            strQuery += " a.fechaHoraNotificacion = :fechaHoraNotificacion ,";
            strQuery += " a.usuarioCrea = :usuarioCrea ,";
            strQuery += " a.fechaHoraCrea = :fechaHoraCrea ,";
            strQuery += " a.terminalCrea = :terminalCrea ";
            //campos objetos
            
            strQuery += " WHERE a.id = :id ";
            org.hibernate.Query query = session.createQuery(strQuery);
            query.setProperties(regn);
            query.executeUpdate();
            
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public NovedadAseguramiento eliminar(int id) throws java.lang.Exception {
        NovedadAseguramiento obj = null;
        try {
            NovedadesAseguramiento ent = getEntityManager().find(NovedadesAseguramiento.class, id);
            if (ent != null) {
                obj = castEntidadNegocio(ent);
                getEntityManager().remove(ent);
            }
        } catch (NoResultException e) {
            obj = null;
        } catch (Exception e) {
            Exception(ELIMINAR, e);
        } finally {
            cerrarEntityManager();
        }
        return obj;
    }

    public static NovedadAseguramiento castEntidadNegocio(NovedadesAseguramiento per) {
        NovedadAseguramiento obj = new NovedadAseguramiento();
        obj.setId(per.getId());
        obj.setTipoDocumento(per.getTipoDocumento());
        obj.setNumeroDocumento(per.getNumeroDocumento());
        obj.setPrimerApellido(per.getPrimerApellido());
        obj.setSegundoApellido(per.getSegundoApellido());
        obj.setPrimerNombre(per.getPrimerNombre());
        obj.setSegundoNombre(per.getSegundoNombre());
        obj.setFechaNacimiento(per.getFechaNacimiento());
        obj.setSexo(per.getSexo());
        obj.setDepartamentoAfiliacion(per.getDepartamentoAfiliacion());
        obj.setMunicipioAfiliacion(per.getMunicipioAfiliacion());
        obj.setEstadoAfiliacion(per.getEstadoAfiliacion());
        obj.setContratoAfiliado(per.getContratoAfiliado());
        obj.setDepartamentoResidencia(per.getDepartamentoResidencia());
        obj.setMunicipioResidencia(per.getMunicipioResidencia());
        obj.setZona(per.getZona());
        obj.setDireccionAfiliado(per.getDireccionAfiliado());
        obj.setTelefono(per.getTelefono());
        obj.setCelular(per.getCelular());
        obj.setEmail(per.getEmail());
        obj.setFechaExpedicionDocumento(per.getFechaExpedicionDocumento());
        obj.setObservacion(per.getObservacion());
        //auditoria
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraNotificacion(per.getFechaHoraNotificacion());
        //objetos

        return obj;
    }

    public static NovedadesAseguramiento castNegocioEntidad(NovedadAseguramiento obj) {
        NovedadesAseguramiento per = new NovedadesAseguramiento();
        per.setId(obj.getId());
        per.setTipoDocumento(obj.getTipoDocumento());
        per.setNumeroDocumento(obj.getNumeroDocumento());
        per.setPrimerApellido(obj.getPrimerApellido());
        per.setSegundoApellido(obj.getSegundoApellido());
        per.setPrimerNombre(obj.getPrimerNombre());
        per.setSegundoNombre(obj.getSegundoNombre());
        per.setFechaNacimiento(obj.getFechaNacimiento());
        per.setSexo(obj.getSexo());
        per.setDepartamentoAfiliacion(obj.getDepartamentoAfiliacion());
        per.setMunicipioAfiliacion(obj.getMunicipioAfiliacion());
        per.setEstadoAfiliacion(obj.getEstadoAfiliacion());
        per.setContratoAfiliado(obj.getContratoAfiliado());
        per.setDepartamentoResidencia(obj.getDepartamentoResidencia());
        per.setMunicipioResidencia(obj.getMunicipioResidencia());
        per.setZona(obj.getZona());
        per.setDireccionAfiliado(obj.getDireccionAfiliado());
        per.setTelefono(obj.getTelefono());
        per.setCelular(obj.getCelular());
        per.setEmail(obj.getEmail());
        per.setFechaExpedicionDocumento(obj.getFechaExpedicionDocumento());
        per.setObservacion(obj.getObservacion());
        //auditoria
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraNotificacion(obj.getFechaHoraNotificacion());
        //objetos
        
        return per;
    }

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<NovedadAseguramiento> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}
