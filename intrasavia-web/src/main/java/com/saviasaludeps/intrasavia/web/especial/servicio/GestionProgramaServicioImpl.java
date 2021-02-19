/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.especial.servicio;

import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.especial.PeIpsPrograma;
import com.saviasaludeps.intrasavia.dominio.especial.PePrograma;
import com.saviasaludeps.intrasavia.dominio.especial.PeUsuariosPrograma;
import com.saviasaludeps.intrasavia.negocio.administracion.UsuarioRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PrestadoresRemoto;
import com.saviasaludeps.intrasavia.negocio.especial.PeIpsProgramaRemoto;
import com.saviasaludeps.intrasavia.negocio.especial.PeProgramaRemoto;
import com.saviasaludeps.intrasavia.negocio.especial.PeUsuariosProgramaRemoto;
import com.saviasaludeps.intrasavia.web.especial.bean.GestionProgramaBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Jaime Andres Olarte
 */
public class GestionProgramaServicioImpl extends AccionesBO implements GestionProgramaServicioIface {
    
    private PeProgramaRemoto getPeProgramaRemoto() throws Exception {
        return (PeProgramaRemoto) RemotoEJB.getEJBRemoto("PeProgramaServicio", PeProgramaRemoto.class.getName());
    }
    
    private PeUsuariosProgramaRemoto getPeUsuariosProgramaRemoto() throws Exception {
        return (PeUsuariosProgramaRemoto) RemotoEJB.getEJBRemoto("PeUsuariosProgramaServicio", PeUsuariosProgramaRemoto.class.getName());
    }
    
    private PeIpsProgramaRemoto getPeIpsProgramaRemoto() throws Exception {
        return (PeIpsProgramaRemoto) RemotoEJB.getEJBRemoto("PeIpsProgramaServicio", PeIpsProgramaRemoto.class.getName());
    }
    
    private UsuarioRemoto getUsuarioRemoto() throws Exception {
        return (UsuarioRemoto) RemotoEJB.getEJBRemoto("UsuarioServicio", UsuarioRemoto.class.getName());
    }
    
    private PrestadoresRemoto getPrestadoresRemoto() throws Exception {
        return (PrestadoresRemoto) RemotoEJB.getEJBRemoto("PrestadoresServicio", PrestadoresRemoto.class.getName());
    }
    
    @Override
    public void Accion(GestionProgramaBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    ver(bean);
                    break;
                case Url.ACCION_CREAR:
                    crear(bean);
                    break;
                case Url.ACCION_GUARDAR:
                    guardar(bean);
                    break;
                case Url.ACCION_EDITAR:
                    editar(bean);
                    break;
                case Url.ACCION_MODIFICAR:
                    modificar(bean);
                    break;
                case Url.ACCION_BORRAR:
                    borrar(bean);
                    break;
                case Url.ACCION_ADICIONAL_1:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_CREAR:
                            crearUsuario(bean);
                            break;
                        case Url.ACCION_GUARDAR:
                            agregarUsuario(bean);
                            break;
                        case Url.ACCION_MODIFICAR:
                            modificarUsuario(bean);
                            break;
                    }
                    break;
                case Url.ACCION_ADICIONAL_2:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_CREAR:
                            crearIps(bean);
                            break;
                        case Url.ACCION_GUARDAR:
                            agregarIps(bean);
                            break;
                        case Url.ACCION_MODIFICAR:
                            modificarIps(bean);
                            break;
                    }
                    break;
                case Url.ACCION_ADICIONAL_3:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_BORRAR:
                            borrarUsuario(bean);
                            break;
                    }
                    break;
                case Url.ACCION_ADICIONAL_4:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_BORRAR:
                            borrarIps(bean);
                            break;
                    }
                    break;
            }
        }
    }
    
    @Override
    public void cargaInicial(GestionProgramaBean bean) {
        try {
            bean.setUsuarioRecursiva(getUsuarioRemoto().consultarHashTodosSimplificado(bean.getConexion().getEmpresa().getId()));
            bean.setListaUsuario(getUsuarioRemoto().consultarPorEmpresaSimplificado(bean.getConexion().getEmpresa().getId()));
            bean.setSedeRecursiva(new HashMap<>());
            bean.setListSede(getPrestadoresRemoto().consultarListaSedesTodos());
            
            for (CntPrestadorSede cntPrestadorSede : bean.getListSede()) {
                bean.getSedeRecursiva().put(cntPrestadorSede.getId(), cntPrestadorSede);
            }
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }
    
    private void listar(GestionProgramaBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getPeProgramaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getPeProgramaRemoto().consultarLista(bean.getParamConsulta()));
            for (PePrograma registro : bean.getRegistros()) {
                registro.setUsuariosId(bean.getUsuarioRecursiva().get(registro.getUsuariosId().getId()));
            }
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }
    
    private void ver(GestionProgramaBean bean) {
        try {
            bean.setObjeto(getPeProgramaRemoto().consultar(bean.getObjeto().getId()));
            bean.getObjeto().setPeUsuariosProgramaList(getPeUsuariosProgramaRemoto().consultarPorPrograma(bean.getObjeto().getId()));
            bean.getObjeto().setUsuariosId(bean.getUsuarioRecursiva().get(bean.getObjeto().getUsuariosId().getId()));
            for (PeUsuariosPrograma peUsuariosPrograma : bean.getObjeto().getPeUsuariosProgramaList()) {
                peUsuariosPrograma.setUsuariosId(bean.getUsuarioRecursiva().get(peUsuariosPrograma.getUsuariosId().getId()));
            }
            bean.getObjeto().setPeIpsProgramasList(getPeIpsProgramaRemoto().consultarPorPrograma(bean.getObjeto().getId()));
            for (PeIpsPrograma peIpsPrograma : bean.getObjeto().getPeIpsProgramaList()) {
                peIpsPrograma.setCntPrestadorSedesId(bean.getSedeRecursiva().get(peIpsPrograma.getCntPrestadorSedesId().getId()));
            }
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }
    
    private void crear(GestionProgramaBean bean) {
        try {
            bean.setObjeto(new PePrograma());
            bean.getObjeto().setPeIpsProgramasList(new ArrayList());
            bean.getObjeto().setPeUsuariosProgramaList(new ArrayList());
            bean.setObjetoUsuario(new PeUsuariosPrograma());
            bean.setObjetoIps(new PeIpsPrograma());
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }
    
    private void guardar(GestionProgramaBean bean) {
        try {
            if (bean.getObjeto().getCodigoPrograma().trim().isEmpty()) {
                bean.addError("Código: Error de validación: se necesita un valor.");
            }
            
            if (bean.getObjeto().getDescripcionPrograma().trim().isEmpty()) {
                bean.addError("Descripción: Error de validación: se necesita un valor.");
            }
            
            if (bean.getObjeto().getTipo() == 0) {
                bean.addError("Tipo: Error de validación: se necesita un valor.");
            }
            
            if (bean.getObjeto().getUsuariosId() == null || bean.getObjeto().getUsuariosId().getId() == null) {
                bean.addError("Lider de Programa: Error de validación: se necesita un valor.");
            }
            
            if (!bean.getErrores().isEmpty()) {
                return;
            }
            
            bean.auditoriaGuardar(bean.getObjeto());
            List<PeUsuariosPrograma> usuariosPrograma = new ArrayList<>();
            usuariosPrograma.addAll(bean.getObjeto().getPeUsuariosProgramaList());
            bean.getObjeto().setPeUsuariosProgramaList(null);
            
            List<PeIpsPrograma> listIpsPrograma = new ArrayList<>();
            listIpsPrograma.addAll(bean.getObjeto().getPeIpsProgramaList());
            bean.getObjeto().setPeIpsProgramasList(null);
            
            int peProgramaid = getPeProgramaRemoto().insertar(bean.getObjeto());
            
            for (PeUsuariosPrograma peUsuariosPrograma : usuariosPrograma) {
                peUsuariosPrograma.setPeProgramasId(new PePrograma(peProgramaid));
                bean.auditoriaGuardar(peUsuariosPrograma);
                getPeUsuariosProgramaRemoto().insertar(peUsuariosPrograma);
            }
            
            for (PeIpsPrograma ipsPrograma : listIpsPrograma) {
                ipsPrograma.setPeProgramasId(new PePrograma(peProgramaid));
                bean.auditoriaGuardar(ipsPrograma);
                getPeIpsProgramaRemoto().insertar(ipsPrograma);
            }
            
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }
    
    private void editar(GestionProgramaBean bean) {
        try {
            bean.setObjeto(getPeProgramaRemoto().consultar(bean.getObjeto().getId()));            
            bean.getObjeto().setPeUsuariosProgramaList(getPeUsuariosProgramaRemoto().consultarPorPrograma(bean.getObjeto().getId()));
            bean.getObjeto().setUsuariosId(bean.getUsuarioRecursiva().get(bean.getObjeto().getUsuariosId().getId()));
            for (PeUsuariosPrograma peUsuariosPrograma : bean.getObjeto().getPeUsuariosProgramaList()) {
                peUsuariosPrograma.setUsuariosId(bean.getUsuarioRecursiva().get(peUsuariosPrograma.getUsuariosId().getId()));
            }
            bean.getObjeto().setPeIpsProgramasList(getPeIpsProgramaRemoto().consultarPorPrograma(bean.getObjeto().getId()));
            for (PeIpsPrograma peIpsPrograma : bean.getObjeto().getPeIpsProgramaList()) {
                peIpsPrograma.setCntPrestadorSedesId(bean.getSedeRecursiva().get(peIpsPrograma.getCntPrestadorSedesId().getId()));
            }
            bean.setObjetoIps(new PeIpsPrograma());
            bean.setObjetoUsuario(new PeUsuariosPrograma());
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }
    
    private void modificar(GestionProgramaBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            List<PeUsuariosPrograma> usuariosPrograma = new ArrayList<>();
            usuariosPrograma.addAll(bean.getObjeto().getPeUsuariosProgramaList());
            bean.getObjeto().setPeUsuariosProgramaList(null);
            
            List<PeIpsPrograma> listIpsPrograma = new ArrayList<>();
            listIpsPrograma.addAll(bean.getObjeto().getPeIpsProgramaList());
            bean.getObjeto().setPeIpsProgramasList(null);
            
            getPeProgramaRemoto().actualizar(bean.getObjeto());
            
            for (PeUsuariosPrograma peUsuariosPrograma : usuariosPrograma) {
                if (peUsuariosPrograma.getId() == null) {
                    peUsuariosPrograma.setPeProgramasId(new PePrograma(bean.getObjeto().getId()));
                    bean.auditoriaGuardar(peUsuariosPrograma);
                    getPeUsuariosProgramaRemoto().insertar(peUsuariosPrograma);
                } else {
                    bean.auditoriaModificar(peUsuariosPrograma);
                    getPeUsuariosProgramaRemoto().actualizar(peUsuariosPrograma);
                }
            }
            
            for (PeIpsPrograma ipsPrograma : listIpsPrograma) {
                if (ipsPrograma.getId() == null) {
                    ipsPrograma.setPeProgramasId(new PePrograma(bean.getObjeto().getId()));
                    bean.auditoriaGuardar(ipsPrograma);
                    getPeIpsProgramaRemoto().insertar(ipsPrograma);
                } else {
                    bean.auditoriaModificar(ipsPrograma);
                    getPeIpsProgramaRemoto().actualizar(ipsPrograma);
                }
            }
            
            bean.addMensaje("Se modifico un registro de manera exitosa");
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }
    
    private void borrar(GestionProgramaBean bean) {
        try {
            bean.setObjeto(getPeProgramaRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void crearUsuario(GestionProgramaBean bean) {
        try {
            bean.setObjetoUsuario(new PeUsuariosPrograma());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void agregarUsuario(GestionProgramaBean bean) {
        try {
            boolean validado = true;
            for (PeUsuariosPrograma peUsuariosPrograma : bean.getObjeto().getPeUsuariosProgramaList()) {
                if (peUsuariosPrograma.getUsuariosId().getId().intValue() == bean.getObjetoUsuario().getUsuariosId().getId()) {
                    validado = false;
                }
            }

            if (!validado) {
                bean.addError("El usuario " + bean.getObjetoUsuario().getUsuariosId().getNombre() + " ya fue agregado.");
                return;
            }
            
            bean.getObjeto().getPeUsuariosProgramaList().add(bean.getObjetoUsuario());
            
            if (bean.getObjeto().getId() != null) {
                bean.getObjetoUsuario().setPeProgramasId(new PePrograma(bean.getObjeto().getId()));
                bean.auditoriaGuardar(bean.getObjetoUsuario());
                getPeUsuariosProgramaRemoto().insertar(bean.getObjetoUsuario());
            }
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void modificarUsuario(GestionProgramaBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjetoUsuario());
            getPeUsuariosProgramaRemoto().actualizar(bean.getObjetoUsuario());
//            PeUsuariosPrograma objBorrar = null;
//            for (PeUsuariosPrograma peUsuariosPrograma : bean.getObjeto().getPeUsuariosProgramaList()) {
//                if (peUsuariosPrograma.getId().intValue() == bean.getObjetoUsuario().getId().intValue()) {
//                    objBorrar = peUsuariosPrograma;
//                }
//            }
//            
//            if (objBorrar != null) {
//                bean.getObjeto().getPeUsuariosProgramaList().remove(objBorrar);
//                bean.getObjeto().getPeUsuariosProgramaList().add(bean.getObjetoUsuario());
//            }
            bean.addMensaje("Se modifico un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void borrarUsuario(GestionProgramaBean bean) {
        try {
            bean.setObjetoUsuario(getPeUsuariosProgramaRemoto().eliminar(bean.getObjetoUsuario().getId()));
            PeUsuariosPrograma objBorrar = null;
            for (PeUsuariosPrograma peUsuariosPrograma : bean.getObjeto().getPeUsuariosProgramaList()) {
                if (peUsuariosPrograma.getId().intValue() == bean.getObjetoUsuario().getId().intValue()) {
                    objBorrar = peUsuariosPrograma;
                }
            }
            if (objBorrar != null) {
                bean.getObjeto().getPeUsuariosProgramaList().remove(objBorrar);
            }
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void crearIps(GestionProgramaBean bean) {
        try {
            bean.setObjetoIps(new PeIpsPrograma());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void agregarIps(GestionProgramaBean bean) {
        try {
            
            boolean validado = true;
            for (PeIpsPrograma ipsPrograma : bean.getObjeto().getPeIpsProgramaList()) {
                if (ipsPrograma.getCntPrestadorSedesId().getId().intValue() == bean.getObjetoIps().getCntPrestadorSedesId().getId()) {
                    validado = false;
                }
            }
            
            if (!validado) {
                bean.addError("La IPS " + bean.getObjetoIps().getCntPrestadorSedesId().getNombreSede() + " ya fue agregada.");
                return;
            }
            
            bean.getObjeto().getPeIpsProgramaList().add(bean.getObjetoIps());
            
            if (bean.getObjeto().getId() != null) {
                bean.getObjetoIps().setPeProgramasId(new PePrograma(bean.getObjeto().getId()));
                bean.auditoriaGuardar(bean.getObjetoIps());
                getPeIpsProgramaRemoto().insertar(bean.getObjetoIps());
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void modificarIps(GestionProgramaBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjetoIps());
            getPeIpsProgramaRemoto().actualizar(bean.getObjetoIps());
            bean.addMensaje("Se modifico un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void borrarIps(GestionProgramaBean bean) {
        try {
            bean.setObjetoIps(getPeIpsProgramaRemoto().eliminar(bean.getObjetoIps().getId()));
            PeIpsPrograma objBorrar = null;
            for (PeIpsPrograma peIpsPrograma : bean.getObjeto().getPeIpsProgramaList()) {
                if (peIpsPrograma.getId().intValue() == bean.getObjetoIps().getId().intValue()) {
                    objBorrar = peIpsPrograma;
                }
            }
            if (objBorrar != null) {
                bean.getObjeto().getPeIpsProgramaList().remove(objBorrar);
            }
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
}
