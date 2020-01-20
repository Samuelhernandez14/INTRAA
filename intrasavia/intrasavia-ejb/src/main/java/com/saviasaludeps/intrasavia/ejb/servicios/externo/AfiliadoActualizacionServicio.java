/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.externo;



import com.saviasaludeps.intrasavia.dominio.externo.AfiliadoActualizacion;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.NovedadesAseguramiento;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.externo.AfiliadoActualizacionRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(AfiliadoActualizacionRemoto.class)
public class AfiliadoActualizacionServicio extends GenericoServicio implements AfiliadoActualizacionRemoto {

  
    @Override
    public int insertar(AfiliadoActualizacion afiliado) throws Exception {
        int id = 0;
        try {
            NovedadesAseguramiento novedad = castNegocioEntidad(afiliado);
            id = (int) getEntityManager().merge(novedad).getId();
            afiliado.setId(id);
            afiliado.setId(id);
        } catch (NoResultException e) {
            id = 0;
        } catch (Exception e) {
            Exception(INSERTAR, e, "Error al insertar NovedadesAseguramiento.");
        } finally {
            cerrarEntityManager();
        }
        return id;
    }
    
    @Override
    public List<AfiliadoActualizacion> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<AfiliadoActualizacion> listResult = new ArrayList();
        try {
            String strQuery = "FROM NovedadesAseguramiento na "
                    + "WHERE 1 = 1 ";
         
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "contratoAfiliado":
                            strQuery += " AND na.contratoAfiliado = " +  e.getValue() + " ";
                            break;
                        case "direccion":
                            strQuery += " AND na.direccionAfiliado = '" + (String) e.getValue() + "' ";
                            break;                        
                    }
                }
            }
           
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "na." + paramConsulta.getOrden().replace("id", "id") + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "na.id DESC";
            }
            List<NovedadesAseguramiento> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (NovedadesAseguramiento novedadAseguramiento : list) {
                listResult.add(castEntidadNegocio(novedadAseguramiento));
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

    public static AfiliadoActualizacion castEntidadNegocio(NovedadesAseguramiento negocio) {
        AfiliadoActualizacion entidad = new AfiliadoActualizacion();   
        entidad.setContratoAfiliado(negocio.getContratoAfiliado());
        entidad.setId(negocio.getId());
        return entidad;
    }

    public static NovedadesAseguramiento castNegocioEntidad(AfiliadoActualizacion ent)  {
            
        NovedadesAseguramiento novedad = new NovedadesAseguramiento();

        novedad.setTipoDocumento(ent.getTipoDocumento());
        novedad.setNumeroDocumento(ent.getNumeroDocumento());
        novedad.setPrimerNombre(ent.getPrimerNombre());
        novedad.setSegundoNombre(ent.getSegundoNombre());
        novedad.setPrimerApellido(ent.getPrimerApellido());
        novedad.setSegundoApellido(ent.getSegundoApellido());
        novedad.setFechaNacimiento(ent.getFechaNacimiento());
        novedad.setSexo(ent.getCodigoSexo());

        novedad.setDepartamentoAfiliacion(ent.getDepartamentoAfiliacion());
        novedad.setMunicipioAfiliacion(ent.getMunicipioAfiliacion());
        novedad.setEstadoAfiliacion(ent.getEstadoAfiliacion());
        novedad.setContratoAfiliado(ent.getContratoAfiliado());
        novedad.setDepartamentoResidencia(ent.getDepartamentoResidencia());
        if( ent.getCiudadResidencia() != null &&  ent.getCiudadResidencia().getId() > 0){
             novedad.setMunicipioResidencia(String.valueOf(ent.getCiudadResidencia().getId()));
        }
        novedad.setZona(ent.getZona());
        novedad.setDireccionAfiliado(ent.getDireccionAfiliado());
        novedad.setTelefono(ent.getTelefono());
        novedad.setCelular(ent.getCelular());
        novedad.setEmail(ent.getEmail());
        novedad.setObservacion(ent.getObservacion());
        novedad.setFechaExpedicionDocumento(ent.getFechaExpedicionDocumento());
        novedad.setFechaHoraNotificacion(ent.getFechaHoraNotificacion());
        novedad.setTerminalCrea(ent.getTerminalCrea());
        novedad.setUsuarioCrea(ent.getUsuarioCrea());
        novedad.setFechaHoraCrea(ent.getFechaHoraCrea());

        return novedad;
    }
}
