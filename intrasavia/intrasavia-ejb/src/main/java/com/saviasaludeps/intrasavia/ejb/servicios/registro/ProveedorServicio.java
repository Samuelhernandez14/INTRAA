/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.ejb.servicios.registro;

import com.saviasaludeps.intrasavia.dominio.administracion.Empresa;
import com.saviasaludeps.intrasavia.dominio.administracion.Ubicacion;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.ejb.entidades.Empresas;
import com.saviasaludeps.intrasavia.ejb.entidades.Proveedores;
import com.saviasaludeps.intrasavia.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.ejb.entidades.Ubicaciones;
import com.saviasaludeps.intrasavia.negocio.registro.ProveedorRemoto;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.Query;

/**
 *
 * @author raul-palacios
 */
@Stateless
@Remote(ProveedorRemoto.class)
@Local(ProveedorLocal.class)
public class ProveedorServicio extends GenericoServicio implements ProveedorLocal, ProveedorRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(p) FROM Proveedores p "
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
    public List<Proveedor> consultarLista(ParamConsulta paramConsulta) throws Exception {
        List<Proveedor> listResult = new ArrayList();
        try {
            String strQuery = "FROM Proveedores p "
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
            List<Proveedores> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("empresa_id", paramConsulta.getEmpresaId())
                    .getResultList();
            for (Proveedores per : list) {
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
    public Proveedor consultar(int id) throws Exception {
        Proveedor objRes = null;
        try {
            objRes = castEntidadNegocio((Proveedores) getEntityManager().find(Proveedores.class, id));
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
    public int insertar(Proveedor obj) throws Exception {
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
    public void actualizar(Proveedor obj) throws Exception {
        try {
//            getEntityManager().merge(castNegocioEntidad(obj));
            String hql = "UPDATE Proveedores SET "
                    + "maeTipoDocumento = :maeTipoDocumento, "
                    + "documento = :documento, "
                    + "razonSocial = :razonSocial, "
                    + "nombreComercial = :nombreComercial, "
                    + "ubicacionesId.id = :ubicacionesId, "
                    + "telefono = :telefono, "
                    + "direccion = :direccion, "
                    + "maeTipoDocumentoRepresentante = :maeTipoDocumentoRepresentante, "
                    + "documentoRepresentante = :documentoRepresentante, "
                    + "nombreRepresentante = :nombreRepresentante, "
                    + "contactoNombre = :contactoNombre, "
                    + "contactoCorreoElectronico = :contactoCorreoElectronico, "
                    + "contactoTelefono = :contactoTelefono, "
                    + "usuarioModifica = :usuarioModifica, "
                    + "terminalModifica = :terminalModifica, "
                    + "fechaHoraModifica = :fechaHoraModifica "
                    + "WHERE id = :id";
            Query query = getEntityManager().createQuery(hql);
            query.setParameter("maeTipoDocumento", obj.getMaeTipoDocumento());
            query.setParameter("documento", obj.getDocumento());
            query.setParameter("razonSocial", obj.getRazonSocial());
            query.setParameter("nombreComercial", obj.getNombreComercial());
            query.setParameter("ubicacionesId", obj.getUbicacion().getId());
            query.setParameter("telefono", obj.getTelefono());
            query.setParameter("direccion", obj.getDireccion());
            query.setParameter("maeTipoDocumentoRepresentante", obj.getMaeTipoDocumentoRepresentante());
            query.setParameter("documentoRepresentante", obj.getDocumentoRepresentante());
            query.setParameter("nombreRepresentante", obj.getNombreRepresentante());
            query.setParameter("contactoNombre", obj.getContactoNombre());
            query.setParameter("contactoCorreoElectronico", obj.getContactoCorreoElectronico());
            query.setParameter("contactoTelefono", obj.getContactoTelefono());
            query.setParameter("usuarioModifica", obj.getUsuarioModifica());
            query.setParameter("terminalModifica", obj.getTerminalModifica());
            query.setParameter("fechaHoraModifica", obj.getFechaHoraModifica());
            query.setParameter("id", obj.getId());
            query.executeUpdate();
        } catch (NoResultException e) {
            Exception(ACTUALIZAR, "No se encontro registro para editar");
        } catch (Exception e) {
            Exception(ACTUALIZAR, e);
        } finally {
            cerrarEntityManager();
        }
    }

    @Override
    public Proveedor eliminar(int id) throws Exception {
        Proveedor obj = null;
        try {
            Proveedores ent = getEntityManager().find(Proveedores.class, id);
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
    public List<Proveedor> consultarTodas(int empresaId) throws Exception {
        List<Proveedor> listResult = new ArrayList();
        try {
            String strQuery = "FROM Proveedores p "
                    + "WHERE p.empresasId.id = :empresa_id "
                    + "ORDER BY p.razonSocial ASC";
            List<Proveedores> list = getEntityManager().createQuery(strQuery)
                    .setParameter("empresa_id", empresaId)
                    .getResultList();
            for (Proveedores per : list) {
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

    public static Proveedor castEntidadNegocio(Proveedores per) {
        Proveedor obj = new Proveedor();
        obj.setId(per.getId());
        obj.setEmpresa(new Empresa(per.getEmpresasId().getId()));
        obj.setMaeTipoDocumento(per.getMaeTipoDocumento());
        obj.setDocumento(per.getDocumento());
        obj.setRazonSocial(per.getRazonSocial());
        obj.setNombreComercial(per.getNombreComercial());
        obj.setUbicacion(new Ubicacion(per.getUbicacionesId().getId()));
        obj.setTelefono(per.getTelefono());
        obj.setDireccion(per.getDireccion());
        obj.setMaeTipoDocumentoRepresentante(per.getMaeTipoDocumentoRepresentante());
        obj.setDocumentoRepresentante(per.getDocumentoRepresentante());
        obj.setNombreRepresentante(per.getNombreRepresentante());
        obj.setContactoNombre(per.getContactoNombre());
        obj.setContactoCorreoElectronico(per.getContactoCorreoElectronico());
        obj.setContactoTelefono(per.getContactoTelefono());
        //Auditoría
        obj.setUsuarioCrea(per.getUsuarioCrea());
        obj.setTerminalCrea(per.getTerminalCrea());
        obj.setFechaHoraCrea(per.getFechaHoraCrea());
        obj.setUsuarioModifica(per.getUsuarioModifica());
        obj.setTerminalModifica(per.getTerminalModifica());
        obj.setFechaHoraModifica(per.getFechaHoraModifica());
        return obj;
    }

    public static Proveedores castNegocioEntidad(Proveedor obj) {
        Proveedores per = new Proveedores();
        per.setId(obj.getId());
        per.setEmpresasId(new Empresas(obj.getEmpresa().getId()));
        per.setMaeTipoDocumento(obj.getMaeTipoDocumento());
        per.setDocumento(obj.getDocumento());
        per.setRazonSocial(obj.getRazonSocial());
        per.setNombreComercial(obj.getNombreComercial());
        per.setUbicacionesId(new Ubicaciones(obj.getUbicacion().getId()));
        per.setTelefono(obj.getTelefono());
        per.setDireccion(obj.getDireccion());
        per.setMaeTipoDocumentoRepresentante(obj.getMaeTipoDocumentoRepresentante());
        per.setDocumentoRepresentante(obj.getDocumentoRepresentante());
        per.setNombreRepresentante(obj.getNombreRepresentante());
        per.setContactoNombre(obj.getContactoNombre());
        per.setContactoCorreoElectronico(obj.getContactoCorreoElectronico());
        per.setContactoTelefono(obj.getContactoTelefono());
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
