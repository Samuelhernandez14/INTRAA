/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.registro.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Empresa;
import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.registro.Area;
import com.saviasaludeps.intrasavia.dominio.registro.Persona;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.PerfilRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.RolRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.UsuarioRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.negocio.registro.AreaRemoto;
import com.saviasaludeps.intrasavia.negocio.registro.PersonaRemoto;
import com.saviasaludeps.intrasavia.web.registro.bean.PersonaBean;
import com.saviasaludeps.intrasavia.web.utilidades.Correo;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;

/**
 *
 * @author raul-palacios
 */
public class PersonaServicioImpl extends AccionesBO implements PersonaServicioIface {

    private PersonaRemoto getPersonaRemoto() throws Exception {
        return (PersonaRemoto) RemotoEJB.getEJBRemoto("PersonaServicio", PersonaRemoto.class.getName());
    }

    private AreaRemoto getAreaRemoto() throws Exception {
        return (AreaRemoto) com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB.getEJBRemoto("AreaServicio", AreaRemoto.class.getName());
    }

    private UsuarioRemoto getUsuarioRemoto() throws Exception {
        return (UsuarioRemoto) RemotoEJB.getEJBRemoto("UsuarioServicio", UsuarioRemoto.class.getName());
    }

    private PerfilRemoto getPerfilRemoto() throws Exception {
        return (PerfilRemoto) RemotoEJB.getEJBRemoto("PerfilServicio", PerfilRemoto.class.getName());
    }

    private RolRemoto getRolRemoto() throws Exception {
        return (RolRemoto) RemotoEJB.getEJBRemoto("RolServicio", RolRemoto.class.getName());
    }

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    @Override
    public void Accion(PersonaBean bean) {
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
                    break;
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

    private void listar(PersonaBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getPersonaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getPersonaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(PersonaBean bean) {
        try {
            bean.setObjeto(getPersonaRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(PersonaBean bean) {
        try {
            bean.setObjeto(new Persona());
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(PersonaBean bean) {
        try {
            Persona persona = getPersonaRemoto().consultar(bean.getObjeto().getId());
            Area area = bean.getHashAreas().get(persona.getArea().getId());
            persona.setArea(area);
            if (persona.getUsuario() != null) {
                Usuario usuario = bean.getHashUsuarios().get(persona.getUsuario().getId());
                persona.setUsuario(usuario);
            }
            bean.setObjeto(persona);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(PersonaBean bean) {
        try {
            if (bean.getObjeto().isUsuarioAsignado()
                    && (bean.getObjeto().getUsuarioNombre() == null
                    || bean.getObjeto().getUsuarioNombre().equals("")
                    || bean.getObjeto().getPerfil() == null)) {
                throw new Exception("Para asignar un usuario, debe ingresar un Nombre de Usuario y seleccionar un Perfil");
            }
            //Generación de usuario
            if (bean.getObjeto().isUsuarioAsignado()) {
                Usuario usuario = getUsuarioRemoto().consultarPorUsuario(bean.getObjeto().getUsuarioNombre());
                if (usuario != null) {
                    throw new Exception("El usuario que intente crear ya existe");
                }
                Usuario usu = new Usuario();
                usu.setEmpresa(new Empresa(bean.getObjeto().getEmpresa().getId()));
                usu.setPerfil(bean.getObjeto().getPerfil());
                usu.setNombre(bean.getObjeto().getNombres() + " " + bean.getObjeto().getApellidos());
                usu.setUsuario(bean.getObjeto().getUsuarioNombre());
                usu.setContrasena(bean.getObjeto().getDocumento());
                usu.setCorreoElectronico(bean.getObjeto().getCorreoElectronico());
                usu.setTelefono(bean.getObjeto().getTelefono());
                usu.setCelular(bean.getObjeto().getCelular());
                usu.setActivo(true);
                usu.setFechaInicio(new Date());
                bean.auditoriaGuardar(usu);
                usu.setId(getUsuarioRemoto().insertar(usu));
                bean.getObjeto().setUsuario(usu);
                bean.addMensaje("Se creo un usuario de manera exitosa. "
                    + "En los póximos minutos el usuario recibirá un correo "
                    + "con los datos de acceso al sistema");
                enviarCorreoInsert(usu);
            }
            //Generador de códigos
            bean.auditoriaGuardar(bean.getObjeto());
            getPersonaRemoto().insertar(bean.getObjeto());
            bean.addMensaje("Se creo una persona de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(PersonaBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            if (bean.getObjeto().getUsuario() != null) {
                bean.getObjeto().setUsuarioAsignado(true);
            } else {
                bean.getObjeto().setUsuarioAsignado(false);
            }
            getPersonaRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(PersonaBean bean) {
        try {
            bean.setObjeto(getPersonaRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(PersonaBean bean) {
        try {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
//                    bean.setHashUsuarios(getUsuarioRemoto().consultarHashTodos(bean.getConexion().getEmpresa().getId()));
                    break;
                case Url.ACCION_VER:
//                    bean.setHashUsuarios(getUsuarioRemoto().consultarHashTodos(bean.getConexion().getEmpresa().getId()));
                    break;
                case Url.ACCION_CREAR:
                case Url.ACCION_EDITAR:
//                    //CARGAR USUARIOS
//                    HashMap<Integer, Usuario> hashUsuarios = new HashMap();
//                    List<Usuario> listaUsuarios = getUsuarioRemoto().consultarPorEmpresa(bean.getConexion().getEmpresa().getId());
//                    for (Usuario usuario : listaUsuarios) {
//                        hashUsuarios.put(usuario.getId(), usuario);
//                    }
//                    bean.setListaUsuarios(listaUsuarios);
//                    bean.setHashUsuarios(hashUsuarios);
                    break;
                default:
                    break;
            }
        } catch (Exception ex) {

        }
    }

    @Override
    public void cargaInial(PersonaBean bean) {
        try {
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.GN_TIPO_DOCUMENTO));
            bean.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.GN_TIPO_DOCUMENTO));
            bean.setListaCargos(getMaestroRemoto().consultarPorTipo(Maestro.REG_CARGO));
            bean.setHashCargos(getMaestroRemoto().consultarHashPorTipo(Maestro.REG_CARGO));
            bean.setListaTiposPersona(getMaestroRemoto().consultarPorTipo(Maestro.REG_TIPO_PERSONA));
            bean.setHashTiposPersona(getMaestroRemoto().consultarHashPorTipo(Maestro.REG_TIPO_PERSONA));
            bean.setListaSedes(getMaestroRemoto().consultarPorTipo(Maestro.REG_SEDES));
            bean.setHashSedes(getMaestroRemoto().consultarHashPorTipo(Maestro.REG_SEDES));
            bean.setListaEstados(getMaestroRemoto().consultarPorTipo(Maestro.REG_ESTADO_PERSONA));
            bean.setHashEstados(getMaestroRemoto().consultarHashPorTipo(Maestro.REG_ESTADO_PERSONA));
            //CARGAR AREAS
            HashMap<Integer, Area> hashAreas = new HashMap();
            List<Area> listaAreas = getAreaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId());
            for (Area area : listaAreas) {
                hashAreas.put(area.getId(), area);
            }
            bean.setListaAreas(listaAreas);
            bean.setHashAreas(hashAreas);
            bean.setListaPerfiles(getPerfilRemoto().consultarTodos());
            bean.setListaRoles(getRolRemoto().consultarTodos());
//            bean.setListaAreas(getAreaRemoto().consultarTodas(bean.getConexion().getEmpresa().getId()));
//            bean.setHashAreas(getAreaRemoto().consultarHashTodos(bean.getConexion().getEmpresa().getId()));
//            bean.setListaUsuarios(getUsuarioRemoto().consultarPorEmpresa(bean.getConexion().getEmpresa().getId()));
//            bean.setHashUsuarios(getUsuarioRemoto().consultarHashTodos(bean.getConexion().getEmpresa().getId()));
            //CARGAR USUARIOS
            HashMap<Integer, Usuario> hashUsuarios = new HashMap();
            List<Usuario> listaUsuarios = getUsuarioRemoto().consultarPorEmpresaSimplificado(bean.getConexion().getEmpresa().getId());
            for (Usuario usuario : listaUsuarios) {
                hashUsuarios.put(usuario.getId(), usuario);
            }
            bean.setListaUsuarios(listaUsuarios);
            bean.setHashUsuarios(hashUsuarios);
        } catch (Exception ex) {
        }
    }
    
    private void enviarCorreoInsert(Usuario usuario) {
        HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        String RequestURI = request.getRequestURI();
        String requiestURL = String.valueOf(request.getRequestURL());
        String ContextPath = request.getContextPath();
        String url = requiestURL.replace(RequestURI, "") + ContextPath + "/";
        String correo = usuario.getCorreoElectronico();
        String encabezado = "IntraSavia: Creación de nuevo Usuario";
        String mensaje = "Sr(a) " + usuario.getNombre() + "."
                + " El sistema intrasavia ha detectado la creación de un nuevo"
                + " Usuario, el cual tiene asignado este correo electrónico."
                + " Sus datos son. Usuario: " + "'" + usuario.getUsuario() + "'"
                + " y Contraseña: " + "'" + usuario.getContrasena() + "'."
                + " Para acceder al sistema lo puede hacer por la siguiente dirección '" + url + "'";
        //Se arranca el hilo, para que comiencen su ejecución
        new Thread(new Correo(correo, encabezado, mensaje)).start();
    }

}
