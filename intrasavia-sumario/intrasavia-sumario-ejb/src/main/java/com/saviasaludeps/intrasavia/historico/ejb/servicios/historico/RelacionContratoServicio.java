/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.historico;

import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.Contrato;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.Contratos;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.historico.RelacionContratoRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author Fabian Coronel
 */
@Stateless
@Remote(RelacionContratoRemoto.class)
@Local(RelacionContratoLocal.class)
public class RelacionContratoServicio extends GenericoServicio implements RelacionContratoLocal, RelacionContratoRemoto {

    
    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
                       
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(c) FROM Contratos c "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                       case "nitPrestador":
                           strQuery += "AND c.nitPrestador like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "nombrePrestador":
                           strQuery += "AND c.nombrePrestador like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "codigoHabilitacion":
                          strQuery += "AND c.codigoHabilitacion like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "codigoServicio":
                          strQuery += "AND c.codigoServicio like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "servicioHabilitado":
                           strQuery += "AND c.servicioHabilitado like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "tecnologia":
                        strQuery += "AND c.tecnologia like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "nombreTecnologia":
                          strQuery += "AND c.nombreTecnologia like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "numeroContrato":
                            strQuery += "AND c.numeroContrato like '%" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .getSingleResult();
        } catch (NoResultException e) {
            cant = 0;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return cant;
    }

    @Override
    public List<Contrato> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<Contrato> listResult = new ArrayList();
        try {
            String strQuery = "FROM Contratos c "
                    + "WHERE 1 = 1 ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                         case "nitPrestador":
                           strQuery += "AND c.nitPrestador like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "nombrePrestador":
                           strQuery += "AND c.nombrePrestador like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "codigoHabilitacion":
                          strQuery += "AND c.codigoHabilitacion like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "codigoServicio":
                          strQuery += "AND c.codigoServicio like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "servicioHabilitado":
                           strQuery += "AND c.servicioHabilitado like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "tecnologia":
                        strQuery += "AND c.tecnologia like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "nombreTecnologia":
                          strQuery += "AND c.nombreTecnologia like '%" + (String) e.getValue() + "%' ";
                            break;
                        case "numeroContrato":
                            strQuery += "AND c.numeroContrato like '%" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }

            if (paramConsulta.getOrden() != null) {
                String paramCons = paramConsulta.getOrden();
                strQuery += "ORDER BY c." + paramCons + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            }
            List<Contratos> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .getResultList();
            for (Contratos contrato : list) {
                listResult.add(castEntidadNegocio(contrato));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }
    
     public static Contrato castEntidadNegocio(Contratos negocio) {
        Contrato entidad  = new Contrato();
        entidad.setId(negocio.getId());
        entidad.setNitPrestador(negocio.getNitPrestador());
        entidad.setNombrePrestador(negocio.getNombrePrestador());
        entidad.setCodigoHabilitacion(negocio.getCodigoHabilitacion());
        entidad.setCodigoServicio(negocio.getCodigoServicio());
        entidad.setServicioHabilitado(negocio.getServicioHabilitado());
        entidad.setTecnologia(negocio.getTecnologia());
        entidad.setNombreTecnologia(negocio.getNombreTecnologia());
        entidad.setNumeroContrato(negocio.getNumeroContrato());
        return entidad;
    }
     
      public static Contratos castNegocioEntidad(Contratos entidad) {
        Contratos negocio  = new Contratos();
        negocio.setId(entidad.getId());
        negocio.setNitPrestador(entidad.getNitPrestador());
        negocio.setNombrePrestador(entidad.getNombrePrestador());
        negocio.setCodigoHabilitacion(entidad.getCodigoHabilitacion());
        negocio.setCodigoServicio(entidad.getCodigoServicio());
        negocio.setServicioHabilitado(entidad.getServicioHabilitado());
        negocio.setTecnologia(entidad.getTecnologia());
        negocio.setNombreTecnologia(entidad.getNombreTecnologia());
        negocio.setNumeroContrato(entidad.getNumeroContrato());
        return negocio;
    }

}
