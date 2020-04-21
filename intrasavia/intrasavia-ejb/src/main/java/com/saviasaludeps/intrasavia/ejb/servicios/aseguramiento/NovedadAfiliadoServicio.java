/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliados;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegRegistroNovedades;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.NovedadAfiliadoRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author José Pérez Hernández
 */
@Stateless
@Remote(NovedadAfiliadoRemoto.class)
public class NovedadAfiliadoServicio extends GenericoServicio implements NovedadAfiliadoRemoto {

    /**
     * PENDIENTE IMPLEMENTACION
     * @param paramConsulta
     * @return
     * @throws Exception 
     */
    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        Long cant = 0L;

        try {
            StringBuilder strQuery = new StringBuilder();
            strQuery.append(" SELECT COUNT(a) FROM AsegRegistroNovedades a WHERE 1 = 1 ");

            if (paramConsulta.getFiltros() != null && !paramConsulta.getFiltros().isEmpty()) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            strQuery.append(" and a.id = :id");
                            break;
                        case "estadoPortabilidad":
                            strQuery.append(" and a.estadoPortabilidad = :estadoPortabilidad");
                            break;
                        case "asegAfiliadosId.maeTipoDocumentoId":
                            strQuery.append(" and a.asegAfiliadosId.maeTipoDocumentoId = :maeTipoDocumentoId");
                            break;
                        case "asegAfiliadosId.numeroDocumento":
                            strQuery.append(" and a.asegAfiliadosId.numeroDocumento = :numeroDocumento");
                            break;
                        case "asegAfiliadosId.primerNombre":
                            strQuery.append(" and a.asegAfiliadosId.primerNombre = :primerNombre");
                            break;
                        case "asegAfiliadosId.segundoNombre":
                            strQuery.append(" and a.asegAfiliadosId.segundoNombre = :segundoNombre");
                            break;
                        case "asegAfiliadosId.primerApellido":
                            strQuery.append(" and a.asegAfiliadosId.primerApellido = :primerApellido");
                            break;
                        case "asegAfiliadosId.segundoApellido":
                            strQuery.append(" and a.asegAfiliadosId.segundoApellido = :segundoApellido");
                            break;
                        case "asegAfiliadosId.genero":
                            strQuery.append(" and a.asegAfiliadosId.genero = :genero");
                            break;
                        case "periodoInicial":
                            strQuery.append(" and a.periodoInicial = :periodoInicial");
                            break;
                        case "periodoFinal":
                            strQuery.append(" and a.periodoFinal = :periodoFinal");
                            break;
                        case "tipoPortabilidad":
                            strQuery.append(" and a.tipoPortabilidad = :tipoPortabilidad");
                            break;
                        case "origenSolicitud":
                            strQuery.append(" and a.origenSolicitud = :origenSolicitud");
                            break;
                    }
                }
            }

            Query query = getEntityManager().createQuery(strQuery.toString());

            if (paramConsulta.getFiltros() != null && !paramConsulta.getFiltros().isEmpty()) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "id":
                            query.setParameter("id", e.getValue());
                            break;
                        case "estadoPortabilidad":
                            query.setParameter("estadoPortabilidad", e.getValue());
                            break;
                        case "asegAfiliadosId.maeTipoDocumentoId":
                            query.setParameter("maeTipoDocumentoId", e.getValue());
                            break;
                        case "asegAfiliadosId.numeroDocumento":
                            query.setParameter("numeroDocumento", e.getValue());
                            break;
                        case "asegAfiliadosId.primerNombre":
                            query.setParameter("primerNombre", e.getValue());
                            break;
                        case "asegAfiliadosId.segundoNombre":
                            query.setParameter("segundoNombre", e.getValue());
                            break;
                        case "asegAfiliadosId.primerApellido":
                            query.setParameter("primerApellido", e.getValue());
                            break;
                        case "asegAfiliadosId.segundoApellido":
                            query.setParameter("segundoApellido", e.getValue());
                            break;
                        case "asegAfiliadosId.genero":
                            query.setParameter("genero", e.getValue());
                            break;
                        case "periodoInicial":
                            query.setParameter("periodoInicial", e.getValue());
                            break;
                        case "periodoFinal":
                            query.setParameter("periodoFinal", e.getValue());
                            break;
                        case "tipoPortabilidad":
                            query.setParameter("tipoPortabilidad", e.getValue());
                            break;
                        case "origenSolicitud":
                            query.setParameter("origenSolicitud", e.getValue());
                            break;
                    }
                }
            }
            cant = (Long) query.getSingleResult();
        } catch (NoResultException e) {
            cant = 0L;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return cant.intValue();
    }

    /**
     * PENDIENTE IMPLEMENTACIÓN
     * @param paramConsulta
     * @return
     * @throws java.lang.Exception 
     */
    @Override
    public List<AsegRegistroNovedades> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades> list;
        List<AsegRegistroNovedades> resultado = new ArrayList<>();

        StringBuilder strQuery = new StringBuilder();
        strQuery.append("SELECT a FROM AsegRegistroNovedades a WHERE 1 = 1 ");

        if (paramConsulta.getFiltros() != null && !paramConsulta.getFiltros().isEmpty()) {
            for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                switch ((String) e.getKey()) {
                    case "id":
                        strQuery.append("and a.id = :id");
                        break;
                    case "estadoPortabilidad":
                        strQuery.append("and a.estadoPortabilidad = :estadoPortabilidad");
                        break;
                    case "asegAfiliadosId.maeTipoDocumentoId":
                        strQuery.append("and a.asegAfiliadosId.maeTipoDocumentoId = :maeTipoDocumentoId");
                        break;
                    case "asegAfiliadosId.numeroDocumento":
                        strQuery.append("and a.asegAfiliadosId.numeroDocumento = :numeroDocumento");
                        break;
                    case "asegAfiliadosId.primerNombre":
                        strQuery.append("and a.asegAfiliadosId.primerNombre = :primerNombre");
                        break;
                    case "asegAfiliadosId.segundoNombre":
                        strQuery.append("and a.asegAfiliadosId.segundoNombre = :segundoNombre");
                        break;
                    case "asegAfiliadosId.primerApellido":
                        strQuery.append("and a.asegAfiliadosId.primerApellido = :primerApellido");
                        break;
                    case "asegAfiliadosId.segundoApellido":
                        strQuery.append("and a.asegAfiliadosId.segundoApellido = :segundoApellido");
                        break;
                    case "asegAfiliadosId.genero":
                        strQuery.append("and a.asegAfiliadosId.genero = :genero");
                        break;
                    case "periodoInicial":
                        strQuery.append("and a.asegAfiliadosId.periodoInicial = :periodoInicial");
                        break;
                    case "periodoFinal":
                        strQuery.append("and a.asegAfiliadosId.periodoInicial = :periodoInicial");
                        break;
                    case "tipoPortabilidad":
                        strQuery.append("and a.asegAfiliadosId.periodoInicial = :periodoInicial");
                        break;
                    case "origenSolicitud":
                        strQuery.append("and a.asegAfiliadosId.origenSolicitud = :origenSolicitud");
                        break;
                }
            }
        }

        Query query = getEntityManager().createQuery(strQuery.toString());

        if (paramConsulta.getFiltros() != null && !paramConsulta.getFiltros().isEmpty()) {
            for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                switch ((String) e.getKey()) {
                    case "id":
                        query.setParameter("id", e.getValue());
                        break;
                    case "estadoPortabilidad":
                        query.setParameter("estadoPortabilidad", e.getValue());
                        break;
                    case "asegAfiliadosId.maeTipoDocumentoId":
                        query.setParameter("maeTipoDocumentoId", e.getValue());
                        break;
                    case "asegAfiliadosId.numeroDocumento":
                        query.setParameter("numeroDocumento", e.getValue());
                        break;
                    case "asegAfiliadosId.primerNombre":
                        query.setParameter("primerNombre", e.getValue());
                        break;
                    case "asegAfiliadosId.segundoNombre":
                        query.setParameter("segundoNombre", e.getValue());
                        break;
                    case "asegAfiliadosId.primerApellido":
                        query.setParameter("primerApellido", e.getValue());
                        break;
                    case "asegAfiliadosId.segundoApellido":
                        query.setParameter("segundoApellido", e.getValue());
                        break;
                    case "asegAfiliadosId.genero":
                        query.setParameter("genero", e.getValue());
                        break;
                    case "periodoInicial":
                        query.setParameter("periodoInicial", e.getValue());
                        break;
                    case "periodoFinal":
                        query.setParameter("periodoFinal", e.getValue());
                        break;
                    case "tipoPortabilidad":
                        query.setParameter("tipoPortabilidad", e.getValue());
                        break;
                    case "origenSolicitud":
                        query.setParameter("origenSolicitud", e.getValue());
                        break;
                }
            }
        }

        list = query.setFirstResult(paramConsulta.getPrimerRegistro())
                .setMaxResults(paramConsulta.getRegistrosPagina())
                .getResultList();
        
        if (list != null && !list.isEmpty()) {
            for (com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades asegPortabilidad : list) {
                resultado.add(castEntidadNegocio(asegPortabilidad));
            }
        }

        return resultado;
    }

    @Override
    public AsegRegistroNovedades consultar(int id) throws java.lang.Exception {
        AsegRegistroNovedades objRes = null;
        try {
            objRes = castEntidadNegocio((com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades) getEntityManager().find(com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades.class, id));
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
    public int insertar(AsegRegistroNovedades obj) throws java.lang.Exception {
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
    public void actualizar(AsegRegistroNovedades obj) throws java.lang.Exception {
        try {
            getEntityManager().merge(castNegocioEntidad(obj));
        } catch (NoResultException e) {

        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public AsegRegistroNovedades eliminar(int id) throws java.lang.Exception {
        AsegRegistroNovedades obj = null;
        try {
            com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades ent = getEntityManager().find(com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades.class, id);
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
    
    public static AsegRegistroNovedades castEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades per) {
        AsegRegistroNovedades obj = new AsegRegistroNovedades();
        
        obj.setId(per.getId());
        
        return obj;
    }

    @Override
    public List<AsegRegistroNovedades> consultarPorAfiliado(int id) throws java.lang.Exception {
        List<AsegRegistroNovedades> listResult = new ArrayList();
        try {
            String strQuery = "FROM AsegRegistroNovedades a "
                    + " WHERE a.asegAfiliadosId.id = " + id
                    + " ORDER BY a.fechaHoraCrea ASC";
            List<com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades per : list) {
                listResult.add(castEntidadNegocio(per));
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
    
    public static com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades castNegocioEntidad(AsegRegistroNovedades obj) {
        com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades per = new com.saviasaludeps.intrasavia.ejb.entidades.AsegRegistroNovedades();
        per.setId(obj.getId());
        //COMPLETAR
        return per;
    }

}
