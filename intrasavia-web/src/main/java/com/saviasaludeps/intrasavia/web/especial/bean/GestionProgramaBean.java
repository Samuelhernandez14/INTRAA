/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.especial.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.especial.PeIpsPrograma;
import com.saviasaludeps.intrasavia.dominio.especial.PePrograma;
import com.saviasaludeps.intrasavia.dominio.especial.PeUsuariosPrograma;
import com.saviasaludeps.intrasavia.web.especial.servicio.GestionProgramaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.PrimeFaces;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author Jaime Andres Olarte
 */
@ManagedBean
@ViewScoped
public class GestionProgramaBean extends Url {
    
    private GestionProgramaServicioIface gestionProgramaServicio;
    private PePrograma objeto;
    private List<PePrograma> registros;
    private LazyDataModel<PePrograma> lazyProgramas;
    private PeUsuariosPrograma objetoUsuario;
    private PeIpsPrograma objetoIps;
    
    private List<Usuario> listaUsuario;
    private HashMap<Integer, Usuario> usuarioRecursiva;
    
    private List<CntPrestadorSede> listSede;
    private HashMap<Integer, CntPrestadorSede> sedeRecursiva;
    
    public final static String IDENTIFICADOR_DIVIPOLA_POR_DEFECTO = "05001";    

    public GestionProgramaBean() {
        this.objeto = new PePrograma();
        Modulo mod = super.validarModulo(Modulo.ID_GESTION_PROGRAMA);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
            lazyProgramas = new LazyDataModel<PePrograma>() {
                private List<PePrograma> programas;

                @Override
                public List<PePrograma> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    programas = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return programas;
                }

                @Override
                public Object getRowKey(PePrograma programa) {
                    return programa.getId();
                }

                @Override
                public PePrograma getRowData(String programaId) {
                    Integer id = Integer.valueOf(programaId);
                    for (PePrograma programa : programas) {
                        if (id.equals(programa.getId())) {
                            return programa;
                        }
                    }
                    return null;
                }

            };
        }
    }
    
    @PostConstruct
    public void iniciar() {        
        getGestionProgramaServicio().cargaInicial(this);
    }

    public GestionProgramaServicioIface getGestionProgramaServicio() {
        return gestionProgramaServicio;
    }

    public void setGestionProgramaServicio(GestionProgramaServicioIface gestionProgramaServicio) {
        this.gestionProgramaServicio = gestionProgramaServicio;
    }

    public PePrograma getObjeto() {
        return objeto;
    }

    public void setObjeto(PePrograma objeto) {
        this.objeto = objeto;
    }

    public List<PePrograma> getRegistros() {
        return registros;
    }

    public void setRegistros(List<PePrograma> registros) {
        this.registros = registros;
    }

    public LazyDataModel<PePrograma> getLazyProgramas() {
        return lazyProgramas;
    }

    public void setLazyProgramas(LazyDataModel<PePrograma> lazyProgramas) {
        this.lazyProgramas = lazyProgramas;
    }

    public PeUsuariosPrograma getObjetoUsuario() {
        return objetoUsuario;
    }

    public void setObjetoUsuario(PeUsuariosPrograma objetoUsuario) {
        this.objetoUsuario = objetoUsuario;
    }

    public PeIpsPrograma getObjetoIps() {
        return objetoIps;
    }

    public void setObjetoIps(PeIpsPrograma objetoIps) {
        this.objetoIps = objetoIps;
    }
    
    public void listar() {
        super.setAccion(Url.ACCION_LISTAR);
        procesoFinal();
    }
    
    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getGestionProgramaServicio().Accion(this);
    }

    public List<Usuario> getListaUsuario() {
        return listaUsuario;
    }

    public void setListaUsuario(List<Usuario> listaUsuario) {
        this.listaUsuario = listaUsuario;
    }

    public HashMap<Integer, Usuario> getUsuarioRecursiva() {
        return usuarioRecursiva;
    }

    public void setUsuarioRecursiva(HashMap<Integer, Usuario> usuarioRecursiva) {
        this.usuarioRecursiva = usuarioRecursiva;
    }

    public List<CntPrestadorSede> getListSede() {
        return listSede;
    }

    public void setListSede(List<CntPrestadorSede> listSede) {
        this.listSede = listSede;
    }

    public HashMap<Integer, CntPrestadorSede> getSedeRecursiva() {
        return sedeRecursiva;
    }

    public void setSedeRecursiva(HashMap<Integer, CntPrestadorSede> sedeRecursiva) {
        this.sedeRecursiva = sedeRecursiva;
    }
    
    public void ver(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_VER);
        getGestionProgramaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmVer");
        PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getGestionProgramaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmCrear");
        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        getGestionProgramaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
        }
        procesoFinal();
    }

    public void editar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_EDITAR);
        getGestionProgramaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmEditar");
        PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getGestionProgramaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int id) {
        getObjeto().setId(id);
        super.setAccion(ACCION_BORRAR);
        getGestionProgramaServicio().Accion(this);
        procesoFinal();
    }
    
    private void procesoFinal() {
        switch (getAccion()) {
            case Url.ACCION_VER:
            case Url.ACCION_CREAR:
            case Url.ACCION_EDITAR:
                crearLog(getObjeto().toString());
                break;
            case Url.ACCION_GUARDAR:
            case Url.ACCION_MODIFICAR:
            case Url.ACCION_BORRAR:
                crearLog(getObjeto().toString());
                PrimeFaces.current().ajax().update("frmGestion");
                break;
            case Url.ACCION_LISTAR:
                crearLog(getObjeto().toString());
                break;
            case Url.ACCION_ADICIONAL_1:
                crearLog(getObjetoUsuario().toString());
                break;
            case Url.ACCION_ADICIONAL_2:
                crearLog(getObjetoIps().toString());
                break;
            case Url.ACCION_ADICIONAL_3:
                crearLog("Borrar", getObjetoUsuario().toString());
                break;
            case Url.ACCION_ADICIONAL_4:
                    crearLog("Borrar",getObjetoIps().toString());
                break;
        }
        generarMensajes();
    }
    
    public List<Usuario> completarUsuarios(String query) {
        List<Usuario> usuariosFiltrados = new ArrayList<>();
        for (Usuario usuario : getListaUsuario()) {
            if (usuario.getNombre().toLowerCase().contains(query.toLowerCase())) {
                usuariosFiltrados.add(usuario);
            }
        }
        
        if (usuariosFiltrados.size() == 1) {
            getObjetoUsuario().setUsuariosId(usuariosFiltrados.get(0));
        }
        return usuariosFiltrados;
    }
    
    public String getUsuarioRecursiva(int id) {
        String usuarioStr = "";
        Usuario usuario = usuarioRecursiva.get(id);
        if (usuario != null && usuario.getId() != null) {
            usuarioStr = usuario.getNombre();
        }        
        return usuarioStr;
    }
    
    public void crearUsuario() {
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_CREAR);
        getGestionProgramaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmCrearUsuario");
        PrimeFaces.current().executeScript("PF('dialogoCrearUsuario').show()");
        procesoFinal();
    }
    
    
    public void agregarUsuario() {        
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_GUARDAR);
        getGestionProgramaServicio().Accion(this);        
        PrimeFaces.current().ajax().update("frmCrear");
        PrimeFaces.current().ajax().update("frmEditar");
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrearUsuario').hide();");
        }
        procesoFinal();
    }
    
    public void quitarUsuario(int usuarioId) {
        PeUsuariosPrograma borrarObj = new PeUsuariosPrograma();
        for(PeUsuariosPrograma peUsuariosPrograma : getObjeto().getPeUsuariosProgramaList()) {
            if (peUsuariosPrograma.getUsuariosId().getId().intValue() == usuarioId) {
                borrarObj = peUsuariosPrograma;
            }
        }
        getObjeto().getPeUsuariosProgramaList().remove(borrarObj);
        PrimeFaces.current().ajax().update("frmCrear");
        
    }
    
    public void editarUsuario() {
        PrimeFaces.current().ajax().update("frmEditarUsuario");
        PrimeFaces.current().executeScript("PF('dialogoEditarUsuario').show()");
        procesoFinal();
    }
    
    public void modificarUsuario() {        
        super.setAccion(ACCION_ADICIONAL_1);
        super.setDoAccion(ACCION_MODIFICAR);
        getGestionProgramaServicio().Accion(this);        
        PrimeFaces.current().ajax().update("frmEditar");
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditarUsuario').hide();");
        }
        procesoFinal();
    }
    
    public void borrarUsuario(int id) {
        setObjetoUsuario(new PeUsuariosPrograma());
        getObjetoUsuario().setId(id);
        super.setAccion(ACCION_ADICIONAL_3);
        super.setDoAccion(ACCION_BORRAR);
        getGestionProgramaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmEditar");
        procesoFinal();
    }
    
    public List<CntPrestadorSede> completarIps(String query) {
        List<CntPrestadorSede> ipsFiltrados = new ArrayList<>();
        for (CntPrestadorSede cntPrestadorSede : getListSede()) {
            if (cntPrestadorSede.getNombreSede().toLowerCase().contains(query.toLowerCase())) {
                ipsFiltrados.add(cntPrestadorSede);
            }
        }
        
        if (ipsFiltrados.size() == 1) {
            getObjetoIps().setCntPrestadorSedesId(ipsFiltrados.get(0));
        }
        return ipsFiltrados;
    }
    
    public String getIpsRecursiva(int id) {
        String sedeStr = "";
        CntPrestadorSede sede = sedeRecursiva.get(id);
        if (sede != null && sede.getId() != null) {
            sedeStr = sede.getNombreSede();
        }   
        return sedeStr;
    }
    
    public void crearIps() {
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_CREAR);
        getGestionProgramaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmCrearIps");
        PrimeFaces.current().executeScript("PF('dialogoCrearIps').show()");
        procesoFinal();
    }
    
    public void agregarIps() {        
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_GUARDAR);
        getGestionProgramaServicio().Accion(this);        
        PrimeFaces.current().ajax().update("frmCrear");
        PrimeFaces.current().ajax().update("frmEditar");
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrearIps').hide();");
        }
        procesoFinal();
    }
    
    public void quitarIps(int sedeId) {
        PeIpsPrograma borrarObj = new PeIpsPrograma();
        for(PeIpsPrograma ipsPrograma : getObjeto().getPeIpsProgramaList()) {
            if (ipsPrograma.getCntPrestadorSedesId().getId().intValue() == sedeId) {
                borrarObj = ipsPrograma;
            }
        }
        getObjeto().getPeIpsProgramaList().remove(borrarObj);
        PrimeFaces.current().ajax().update("frmCrear");     
    }
    
    public void editarIps() {
        PrimeFaces.current().ajax().update("frmEditarIps");
        PrimeFaces.current().executeScript("PF('dialogoEditarIps').show()");
        procesoFinal();
    }
    
    public void modificarIps() {        
        super.setAccion(ACCION_ADICIONAL_2);
        super.setDoAccion(ACCION_MODIFICAR);
        getGestionProgramaServicio().Accion(this);        
        PrimeFaces.current().ajax().update("frmEditar");
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditarIps').hide();");
        }
        procesoFinal();
    }
    
    public void borrarIps(int id) {
        setObjetoIps(new PeIpsPrograma());
        getObjetoIps().setId(id);
        super.setAccion(ACCION_ADICIONAL_4);
        super.setDoAccion(ACCION_BORRAR);
        getGestionProgramaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmEditar");
        procesoFinal();
    }
}
