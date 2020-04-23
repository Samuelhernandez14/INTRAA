/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.aseguramiento;

import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliados;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSedes;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.ejb.utilidades.Util;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PortabilidadRemoto;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author Jaime Andres Olarte
 */
@Stateless
@Remote(PortabilidadRemoto.class)
@Local(PortabilidadLocal.class)
public class PortabilidadServicio extends GenericoServicio implements PortabilidadRemoto, PortabilidadLocal {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        Long cant = 0L;

        try {
            StringBuilder strQuery = new StringBuilder();
            strQuery.append(" SELECT COUNT(a) FROM AsegPortabilidad a WHERE 1 = 1 ");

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
                            strQuery.append(" and a.asegAfiliadosId.primerNombre LIKE :primerNombre");
                            break;
                        case "asegAfiliadosId.segundoNombre":
                            strQuery.append(" and a.asegAfiliadosId.segundoNombre LIKE :segundoNombre");
                            break;
                        case "asegAfiliadosId.primerApellido":
                            strQuery.append(" and a.asegAfiliadosId.primerApellido LIKE :primerApellido");
                            break;
                        case "asegAfiliadosId.segundoApellido":
                            strQuery.append(" and a.asegAfiliadosId.segundoApellido LIKE :segundoApellido");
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
                            query.setParameter("id", Integer.parseInt(e.getValue().toString()));
                            break;
                        case "estadoPortabilidad":
                            query.setParameter("estadoPortabilidad", e.getValue());
                            break;
                        case "asegAfiliadosId.maeTipoDocumentoId":
                            query.setParameter("maeTipoDocumentoId", Integer.parseInt(e.getValue().toString()));
                            break;
                        case "asegAfiliadosId.numeroDocumento":
                            query.setParameter("numeroDocumento", e.getValue());
                            break;
                        case "asegAfiliadosId.primerNombre":
                            query.setParameter("primerNombre", "%" + e.getValue() + "%");
                            break;
                        case "asegAfiliadosId.segundoNombre":
                            query.setParameter("segundoNombre", "%" + e.getValue() + "%");
                            break;
                        case "asegAfiliadosId.primerApellido":
                            query.setParameter("primerApellido", "%" + e.getValue() + "%");
                            break;
                        case "asegAfiliadosId.segundoApellido":
                            query.setParameter("segundoApellido", "%" + e.getValue() + "%");
                            break;
                        case "asegAfiliadosId.genero":
                            query.setParameter("genero", e.getValue());
                            break;
                        case "periodoInicial":
                            query.setParameter("periodoInicial", Util.fechaStringADate(e.getValue().toString()));
                            break;
                        case "periodoFinal":
                            query.setParameter("periodoFinal", Util.fechaStringADate(e.getValue().toString()));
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

    @Override
    public List<AsegPortabilidad> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<com.saviasaludeps.intrasavia.ejb.entidades.AsegPortabilidad> list;
        List<AsegPortabilidad> resultado = new ArrayList<>();

        StringBuilder strQuery = new StringBuilder();
        strQuery.append("SELECT a FROM AsegPortabilidad a WHERE 1 = 1 ");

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
                        strQuery.append(" and a.asegAfiliadosId.primerNombre LIKE :primerNombre");
                        break;
                    case "asegAfiliadosId.segundoNombre":
                        strQuery.append(" and a.asegAfiliadosId.segundoNombre LIKE :segundoNombre");
                        break;
                    case "asegAfiliadosId.primerApellido":
                        strQuery.append(" and a.asegAfiliadosId.primerApellido LIKE :primerApellido");
                        break;
                    case "asegAfiliadosId.segundoApellido":
                        strQuery.append(" and a.asegAfiliadosId.segundoApellido LIKE :segundoApellido");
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
                        query.setParameter("id", Integer.parseInt(e.getValue().toString()));
                        break;
                    case "estadoPortabilidad":
                        query.setParameter("estadoPortabilidad", e.getValue());
                        break;
                    case "asegAfiliadosId.maeTipoDocumentoId":
                        query.setParameter("maeTipoDocumentoId", Integer.parseInt(e.getValue().toString()));
                        break;
                    case "asegAfiliadosId.numeroDocumento":
                        query.setParameter("numeroDocumento", e.getValue());
                        break;
                    case "asegAfiliadosId.primerNombre":
                        query.setParameter("primerNombre", "%" + e.getValue() + "%");
                        break;
                    case "asegAfiliadosId.segundoNombre":
                        query.setParameter("segundoNombre", "%" + e.getValue() + "%");
                        break;
                    case "asegAfiliadosId.primerApellido":
                        query.setParameter("primerApellido", "%" + e.getValue() + "%");
                        break;
                    case "asegAfiliadosId.segundoApellido":
                        query.setParameter("segundoApellido", "%" + e.getValue() + "%");
                        break;
                    case "asegAfiliadosId.genero":
                        query.setParameter("genero", e.getValue());
                        break;
                    case "periodoInicial":
                        query.setParameter("periodoInicial", Util.fechaStringADate(e.getValue().toString()));
                        break;
                    case "periodoFinal":
                        query.setParameter("periodoFinal", Util.fechaStringADate(e.getValue().toString()));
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
            for (com.saviasaludeps.intrasavia.ejb.entidades.AsegPortabilidad asegPortabilidad : list) {
                resultado.add(castEntidadNegocio(asegPortabilidad));
            }
        }

        return resultado;
    }

    @Override
    public AsegPortabilidad consultar(int id) throws java.lang.Exception {
        AsegPortabilidad asegPortabilidad = new AsegPortabilidad();

        return asegPortabilidad;
    }

    @Override
    public int insertar(AsegPortabilidad obj) throws java.lang.Exception {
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
    public void actualizar(AsegPortabilidad obj) throws java.lang.Exception {

    }

    @Override
    public AsegPortabilidad eliminar(int id) throws java.lang.Exception {
        AsegPortabilidad asegPortabilidad = new AsegPortabilidad();

        return asegPortabilidad;
    }

    public static AsegPortabilidad castEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.AsegPortabilidad per) {
        AsegPortabilidad asegPortabilidad = new AsegPortabilidad();

        asegPortabilidad.setId(per.getId());
        asegPortabilidad.setEstadoPortabilidad(per.getEstadoPortabilidad());
        asegPortabilidad.setPeriodoInicial(per.getPeriodoInicial());
        asegPortabilidad.setPeriodoFinal(per.getPeriodoFinal());
        asegPortabilidad.setTipoPortabilidad(per.getTipoPortabilidad());
        asegPortabilidad.setOrigenSolicitud(per.getOrigenSolicitud());

        if (per.getAsegAfiliadosId() != null) {
            asegPortabilidad.setAsegAfiliadosId(new AsegAfiliados(per.getAsegAfiliadosId().getId(), per.getAsegAfiliadosId().getIdAfiliado(),
                    per.getAsegAfiliadosId().getPrimerNombre(), per.getAsegAfiliadosId().getSegundoNombre(), per.getAsegAfiliadosId().getPrimerApellido(),
                    per.getAsegAfiliadosId().getSegundoApellido(), per.getAsegAfiliadosId().getGenero(),
                    per.getAsegAfiliadosId().getMaeTipoDocumentoId(), per.getAsegAfiliadosId().getNumeroDocumento()));
        }

        if (per.getUbicacionesId() != null) {
            asegPortabilidad.setUbicacionesId(castUbicacionEntidadNegocio(per.getUbicacionesId()));
        }
        if (per.getCntPrestadorSedesId() != null) {
            asegPortabilidad.setCntPrestadorSedesId(castPrestadorSedesEntidadNegocio(per.getCntPrestadorSedesId()));
        }

        return asegPortabilidad;
    }

    public static Ubicacion castUbicacionEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.Ubicaciones per) {
        Ubicacion obj = new Ubicacion();
        if (per != null) {
            obj.setId(per.getId());
            obj.setNombre(per.getNombre());
            obj.setTipo(per.getTipo());
            obj.setPrefijo(per.getPrefijo());
        }
        return obj;
    }

    public static CntPrestadorSedes castPrestadorSedesEntidadNegocio(com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes per) {
        CntPrestadorSedes obj = new CntPrestadorSedes();
        if (per != null) {
            obj.setId(Integer.SIZE);
            obj.setCodigoPrestador(per.getCodigoPrestador());
            obj.setNombreSede(per.getNombreSede());
            obj.setCodigoSede(per.getCodigoSede());
            obj.setEstadoSede(per.getEstadoSede());
            obj.setMunicipioDivipola(per.getMunicipioDivipola());
            obj.setClasePrestador(per.getClasePrestador());
            obj.setCodigoHabilitacionSede(per.getCodigoHabilitacionSede());
            obj.setNivelAtencion(per.getNivelAtencion());
            obj.setDescEstadoSede(per.getDescEstadoSede());
            obj.setDescClasePrestador(per.getDescClasePrestador());
        }
        return obj;
    }
    
    public static com.saviasaludeps.intrasavia.ejb.entidades.AsegPortabilidad castNegocioEntidad(AsegPortabilidad obj) {
        com.saviasaludeps.intrasavia.ejb.entidades.AsegPortabilidad asegPortabilidad = new com.saviasaludeps.intrasavia.ejb.entidades.AsegPortabilidad();
        
        asegPortabilidad.setId(obj.getId());
        asegPortabilidad.setDireccion(obj.getDireccion());
        asegPortabilidad.setEstadoPortabilidad(obj.getEstadoPortabilidad());
        asegPortabilidad.setObservacionAseguramiento(obj.getObservacionAseguramiento());
        asegPortabilidad.setObservacionUsuario(obj.getObservacionUsuario());
        asegPortabilidad.setOrigenSolicitud(obj.getOrigenSolicitud());
        asegPortabilidad.setPeriodoFinal(obj.getPeriodoInicial());
        asegPortabilidad.setPeriodoInicial(obj.getPeriodoInicial());
        asegPortabilidad.setTelefonoContacto(obj.getTelefonoContacto());
        asegPortabilidad.setTelefonoContacto2(obj.getTelefonoContacto2());
        asegPortabilidad.setTipoPortabilidad(obj.getTipoPortabilidad());
        asegPortabilidad.setTerminalCrea(obj.getTerminalCrea());
        asegPortabilidad.setFechaHoraCrea(obj.getFechaHoraCrea());
        asegPortabilidad.setUsuarioCrea(obj.getUsuarioCrea());
        
        if(obj.getCntPrestadorSedesId() != null) {
            asegPortabilidad.setCntPrestadorSedesId(new com.saviasaludeps.intrasavia.ejb.entidades.CntPrestadorSedes(obj.getCntPrestadorSedesId().getId()));
        }
        
        if (obj.getAsegAfiliadosId() != null) {
            asegPortabilidad.setAsegAfiliadosId(new com.saviasaludeps.intrasavia.ejb.entidades.AsegAfiliados(obj.getAsegAfiliadosId().getId()));
        }
        
        if (obj.getUbicacionesId() != null) {
            asegPortabilidad.setUbicacionesId(new com.saviasaludeps.intrasavia.ejb.entidades.Ubicaciones(obj.getUbicacionesId().getId()));
        }
        
        return asegPortabilidad;
    }

    @Override
    public List<AsegPortabilidad> consultarPorAfiliado(int id) throws java.lang.Exception {
        List<AsegPortabilidad> listResult = new ArrayList();
        try {
            String strQuery = "FROM AsegPortabilidad a "
                    + " WHERE a.asegAfiliadosId.id = " + id
                    + " ORDER BY a.fechaHoraCrea DESC";
            List<com.saviasaludeps.intrasavia.ejb.entidades.AsegPortabilidad> list = getEntityManager().createQuery(strQuery)
                    .getResultList();
            for (com.saviasaludeps.intrasavia.ejb.entidades.AsegPortabilidad per : list) {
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

}
