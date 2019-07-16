/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.facturacion;

import com.saviasaludeps.intrasavia.dominio.administracion.Empresa;
import com.saviasaludeps.intrasavia.dominio.administracion.Perfil;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.Empresas;
import com.saviasaludeps.intrasavia.ejb.entidades.FeProveedores;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.dominio.facturacion.FeProveedor;
import com.saviasaludeps.intrasavia.ejb.entidades.Perfiles;
import com.saviasaludeps.intrasavia.ejb.entidades.Ubicaciones;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import com.saviasaludeps.intrasavia.negocio.facturacion.FeProveedorRemoto;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(FeProveedorRemoto.class)
@Local(FeProveedorLocal.class)
public class FeProveedorServicio extends GenericoServicio implements FeProveedorLocal, FeProveedorRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM FeProveedores p "
                    + "WHERE p.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "documento":
                            strQuery += "AND p.documento LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "razonSocial":
                            strQuery += "AND p.razonSocial LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "nombreComercial":
                            strQuery += "AND p.nombreComercial LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "ubicacion.id":
                            Ubicacion ubi = (Ubicacion) e.getValue();
                            strQuery += "AND p.ubicacionesId.id = " + ubi.getId() + " ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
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
    public List<FeProveedor> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<FeProveedor> listResult = new ArrayList();
        try {
            String strQuery = "FROM FeProveedores p "
                    + "WHERE p.empresasId.id = :empresa_id ";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "documento":
                            strQuery += "AND p.documento LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "razonSocial":
                            strQuery += "AND p.razonSocial LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "nombreComercial":
                            strQuery += "AND p.nombreComercial LIKE '%" + e.getValue() + "%' ";
                            break;
                        case "ubicacion.id":
                            Ubicacion ubi = (Ubicacion) e.getValue();
                            strQuery += "AND p.ubicacionesId.id = " + ubi.getId() + " ";
                            break;
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "p." + paramConsulta.getOrden() + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "p.razonSocial ASC";
            }
            List<FeProveedores> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (FeProveedores per : list) {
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

    @Override
    public FeProveedor consultar(int id) throws Exception {
        FeProveedor objRes = null;
        try {
            objRes = castEntidadNegocio((FeProveedores) getEntityManager().find(FeProveedores.class, id));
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
    public int insertar(FeProveedor obj) throws Exception {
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
    public void actualizar(FeProveedor obj) throws Exception {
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
    public FeProveedor eliminar(int id) throws Exception {
        FeProveedor obj = null;
        try {
            FeProveedores ent = getEntityManager().find(FeProveedores.class, id);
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

    @Override
    public List<FeProveedor> consultarTodas(int empresaId) throws Exception {
        List<FeProveedor> listResult = new ArrayList();
        try {
            String strQuery = "FROM FeProveedores p "
                    + "WHERE p.empresasId.id = :empresa_id "
                    + "ORDER BY p.razonSocial ASC";
            List<FeProveedores> list = getEntityManager().createQuery(strQuery)
                    .setParameter("empresa_id", empresaId)
                    .getResultList();
            for (FeProveedores per : list) {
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

    public static FeProveedor castEntidadNegocio(FeProveedores per) {
        FeProveedor obj = new FeProveedor();
        obj.setId(per.getId());
        obj.setEmpresa(new Empresa(per.getEmpresasId().getId()));
        obj.setMaeTipoDocumento(per.getMaeTipoDocumento());
        obj.setDocumento(per.getDocumento());
        obj.setRazonSocial(per.getRazonSocial());
        obj.setNombreComercial(per.getNombreComercial());
        obj.setUbicacion(new Ubicacion(per.getUbicacionesId().getId()));
        obj.setTelefono(per.getTelefono());
        obj.setDireccion(per.getDireccion());
        obj.setCorreoElectronico(per.getCorreoElectronico());
        if (per.getPerfilesId() != null) {
            obj.setPerfil(new Perfil(per.getPerfilesId().getId()));
        }
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static FeProveedores castNegocioEntidad(FeProveedor obj) {
        FeProveedores per = new FeProveedores();
        per.setId(obj.getId());
        per.setEmpresasId(new Empresas(obj.getEmpresa().getId()));
        per.setMaeTipoDocumento(obj.getMaeTipoDocumento());
        per.setDocumento(obj.getDocumento());
        per.setRazonSocial(obj.getRazonSocial());
        per.setNombreComercial(obj.getNombreComercial());
        per.setUbicacionesId(new Ubicaciones(obj.getUbicacion().getId()));
        per.setTelefono(obj.getTelefono());
        per.setDireccion(obj.getDireccion());
        per.setCorreoElectronico(obj.getCorreoElectronico());
        if (obj.getPerfil() != null) {
            per.setPerfilesId(new Perfiles(obj.getPerfil().getId()));
        }
        //Auditoria
        per.setUsuarioCrea(obj.getUsuarioCrea());
        per.setTerminalCrea(obj.getTerminalCrea());
        per.setFechaHoraCrea(obj.getFechaHoraCrea());
        per.setUsuarioModifica(obj.getUsuarioModifica());
        per.setTerminalModifica(obj.getTerminalModifica());
        per.setFechaHoraModifica(obj.getFechaHoraModifica());
        return per;
    }

}
