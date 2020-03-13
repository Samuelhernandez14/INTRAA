/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.contrato.servicio;

import com.saviasaludeps.intrasavia.dominio.contrato.Contrato;
import com.saviasaludeps.intrasavia.dominio.contrato.ContratoAdjunto;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.dominio.registro.Proveedor;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.gestion.ContratoRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.ProveedorRemoto;
import com.saviasaludeps.intrasavia.web.contrato.bean.ContratoBean;
import com.saviasaludeps.intrasavia.web.utilidades.PropApl;
import com.saviasaludeps.intrasavia.web.utilidades.Util;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.io.IOUtils;



/**
 *
 * @author raul-palacios
 */
public class ContratoServicioImpl extends AccionesBO implements ContratoServicioIface {

    private ContratoRemoto getContratoRemoto() throws Exception {
        return (ContratoRemoto) RemotoEJB.getEJBRemoto("ContratoServicio", ContratoRemoto.class.getName());
    }

    private ProveedorRemoto getProveedorRemoto() throws Exception {
        return (ProveedorRemoto) RemotoEJB.getEJBRemoto("ProveedorServicio", ProveedorRemoto.class.getName());
    }

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }

    private AreaRemoto getAreaRemoto() throws Exception {
        return (AreaRemoto) com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB.getEJBRemoto("AreaServicio", AreaRemoto.class.getName());
    }

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    @Override
    public void Accion(ContratoBean bean) {
        if (super.ValidarSesion(bean)) {
            bean.getObjeto().setEmpresa(bean.getConexion().getEmpresa());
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
                        case ACCION_LISTAR: {
                            try {
                                //Listar adjuntos
                                bean.setListaContratoAdjuntos(getContratoRemoto().consultarContratoAdjuntos(bean.getObjeto().getId()));
                                bean.setObjeto(getContratoRemoto().consultar(bean.getObjeto().getId()));
                            } catch (Exception ex) {
                                Logger.getLogger(ContratoServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
                                bean.addError(ex.getMessage());
                            }
                        }
                        break;
                        case ACCION_CREAR: {
                            
                        }
                        break;
                        case ACCION_GUARDAR:
                            //Crear Adjunto
                            //Crear Adjuntos
                            String ruta = PropApl.getInstance().get(PropApl.RUTA_ADJUNTOS_CONTRATOS);
                            
                            if (ruta == null || ruta.isEmpty()) {
                                bean.addError("No esta configurada la ruta para los adjuntos de contratos");
                                return;
                            }
                            
                            try {
                                 
                                
                                
                                StringBuilder nombreDestino = new StringBuilder();
                                
                                nombreDestino.append(Util.reemplazarCaracteresEspeciales(getContratoRemoto().consultar(bean.getObjeto().getId()).getNumero().trim()));
                                nombreDestino.append("_");
                                switch (bean.getTipoAdjunto()) {
                                    case 0:
                                        nombreDestino.append("Completo");
                                        break;
                                    case 2:
                                        nombreDestino.append("ACO");
                                        break;
                                    case 3:
                                        nombreDestino.append("Contrato");
                                        break;
                                    case 4:
                                        nombreDestino.append("Acta_Inicio");
                                        break;
                                    case 5:
                                        nombreDestino.append("Acta_Suspencion");
                                        break;
                                    case 6:
                                        nombreDestino.append("Acta_Cierre");
                                        break;
                                }
                                nombreDestino.append("_");
                                Calendar fechaActual = Calendar.getInstance();
                                nombreDestino.append(fechaActual.get(Calendar.YEAR));
                                nombreDestino.append(fechaActual.get(Calendar.MONTH) + 1 < 10 ? "0" : "");
                                nombreDestino.append(fechaActual.get(Calendar.MONTH) + 1);
                                nombreDestino.append(fechaActual.get(Calendar.DAY_OF_MONTH) < 10 ? "0" : "");
                                nombreDestino.append(fechaActual.get(Calendar.DAY_OF_MONTH));
                                nombreDestino.append(fechaActual.get(Calendar.HOUR_OF_DAY) < 10 ? "0" : "");
                                nombreDestino.append(fechaActual.get(Calendar.HOUR_OF_DAY));
                                nombreDestino.append(fechaActual.get(Calendar.MINUTE) < 10 ? "0" : "");
                                nombreDestino.append(fechaActual.get(Calendar.MINUTE));
                                nombreDestino.append(fechaActual.get(Calendar.SECOND) < 10 ? "0" : "");
                                nombreDestino.append(fechaActual.get(Calendar.SECOND));
                                nombreDestino.append(fechaActual.get(Calendar.MILLISECOND));
                                nombreDestino.append(".pdf");
                                
                                File archivoPdf = new File(ruta, nombreDestino.toString());
                                
                                OutputStream destino = new FileOutputStream(archivoPdf);
                                
                                IOUtils.copy(bean.getArchivoOrigen(), destino);
                                IOUtils.closeQuietly(bean.getArchivoOrigen());
                                IOUtils.closeQuietly(destino);    
                            
                            
                            //Guardar Adjuntos
                                
                                ContratoAdjunto con = new ContratoAdjunto(); 
                                con.setContrato(new Contrato());
                                con.getContrato().setId(bean.getObjeto().getId());
                                con.setTipoAdjunto(bean.getTipoAdjunto());
                                con.setAdjunto(archivoPdf.getPath());
                                bean.auditoriaGuardar(con);
                                
                                getContratoRemoto().insertarContratoAdjunto(con);
                                bean.setArchivo(null);
                                bean.setTipoAdjunto(null);
                                bean.addMensaje("Se creo un registro de manera exitosa");
                                try {
                                    bean.setListaContratoAdjuntos(getContratoRemoto().consultarContratoAdjuntos(bean.getObjeto().getId()));
                                } catch (Exception ex) {
                                    Logger.getLogger(ContratoServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
                                }
                            } catch (Exception ex) {
                                Logger.getLogger(ContratoServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
                                bean.addError(ex.getMessage());
                            }
                            break;
                        case ACCION_BORRAR:
                            //Borrar adjuntos
                            borrarAdjunto(bean);
                            try {
                                bean.setListaContratoAdjuntos(getContratoRemoto().consultarContratoAdjuntos(bean.getObjeto().getId()));
                            } catch (Exception ex) {
                                Logger.getLogger(ContratoServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
                            }

                            break;
                    }
                case Url.ACCION_ADICIONAL_2:
                    break;
                case Url.ACCION_ADICIONAL_3:
                    break;
                default:
                    break;
            }
            cargas(bean);
        } else {
            System.err.println("Sesion inactiva");
        }
    }

    private void listar(ContratoBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getContratoRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getContratoRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(ContratoBean bean) {
        try {
            bean.setObjeto(getContratoRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(ContratoBean bean) {
        try {
            bean.setObjeto(new Contrato());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(ContratoBean bean) {
        try {
            bean.setObjeto(getContratoRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(ContratoBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            getContratoRemoto().insertar(bean.getObjeto());
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(ContratoBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            getContratoRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(ContratoBean bean) {
        try {
            bean.setObjeto(getContratoRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void borrarAdjunto(ContratoBean bean) {
        try {
            bean.setObjectoAdjunto(getContratoRemoto().eliminarContratoAdjunto(bean.getObjectoAdjunto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(ContratoBean bean) {
        try {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
                    break;
                default:
                    break;
            }
        } catch (Exception ex) {

        }
    }

    @Override
    public void cargaInial(ContratoBean bean) {
        try {
            //CARGAR PROVEEDORES
            HashMap<Integer, Proveedor> hashProveedores = new HashMap();
            List<Proveedor> listaProveedores = getProveedorRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
            for (Proveedor proveedor : listaProveedores) {
                hashProveedores.put(proveedor.getId(), proveedor);
            }
            bean.setListaProveedores(listaProveedores);
            bean.setHashProveedores(hashProveedores);
            //CARGAR AREAS
            HashMap<Integer, Area> hashAreas = new HashMap();
            List<Area> listaAreas = getAreaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
            for (Area area : listaAreas) {
                hashAreas.put(area.getId(), area);
            }
            bean.setListaAreas(listaAreas);
            bean.setHashAreas(hashAreas);
            //CARGAR PERSONAS
            HashMap<Integer, Persona> hashPersonas = new HashMap();
            List<Persona> listaPersonas = getPersonaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
            for (Persona persona : listaPersonas) {
                hashPersonas.put(persona.getId(), persona);
            }
            bean.setListaPersonas(listaPersonas);
            bean.setHashPersonas(hashPersonas);
        } catch (Exception ex) {
        }
    }

}
