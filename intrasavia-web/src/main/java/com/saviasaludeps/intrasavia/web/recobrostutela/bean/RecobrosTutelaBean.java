/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.recobrostutela.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.administracion.Perfil;
import com.saviasaludeps.intrasavia.dominio.administracion.Rol;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.recobrostutela.RecobroTutela;
import com.saviasaludeps.intrasavia.web.recobrostutela.servicio.RecobrosTutelaServicioIface;
import com.saviasaludeps.intrasavia.web.recobrostutela.servicio.RecobrosTutelaServicioImpl;
import com.saviasaludeps.intrasavia.web.utilidades.CompatibilidadPF;
import com.saviasaludeps.intrasavia.web.utilidades.ConfigGetIdPerfil;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.HashMap;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.util.Map;
import org.primefaces.PrimeFaces;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class RecobrosTutelaBean extends Url {

    private RecobrosTutelaServicioIface vendedorServicio;
    private RecobroTutela objeto;
    private List<RecobroTutela> registros;
    private LazyDataModel<RecobroTutela> lazyRecobroTutela;

    private List<Perfil> perfilesList;
    private List<Rol> rolesList;
    private List<Maestro> maestros;
    
    private List<Maestro> listaTiposDocumento;
    private HashMap<Integer, Maestro> hashTiposDocumento;
    private List<Maestro> listaTiposGenero;
    private HashMap<Integer, Maestro> hashTiposGenero;
    private List<Maestro> listaTiposAmbito;
    private HashMap<Integer, Maestro> hashTiposAmbito;
    private List<Maestro> listaTiposFallo;
    private HashMap<Integer, Maestro> hashTiposFallo;
    private List<Maestro> listaTiposTecnologiaCubiertaFallo;
    private HashMap<Integer, Maestro> hashTiposTecnologiaCubiertaFallo;
    private List<Maestro> listaTiposEstadoTecnologia;
    private HashMap<Integer, Maestro> hashTiposEstadoTecnologia;
    private List<Maestro> listaTiposGrupoDeRiesgo;
    private HashMap<Integer, Maestro> hashTiposGrupoDeRiesgo;
    private List<Maestro> listaDecisionDelEvaluador;
    private HashMap<Integer, Maestro> hashDecisionDelEvaluador;
    private List<Maestro> listaDecisionDelRecobro;
    private HashMap<Integer, Maestro> hashDecisionDelRecobro;

    private List<Usuario> listaUsuariosGestor;
    private HashMap<Integer, Usuario> hashUsuariosGestor;
    private List<Usuario> listaUsuariosEvaluador;
    private HashMap<Integer, Usuario> hashUsuariosEvaluador;
    private List<Usuario> listaUsuariosMedico;
    private HashMap<Integer, Usuario> hashUsuariosMedico;
 
    private List<Maestro> listaTiposTecnologiaSolicitada;
    private HashMap<Integer, Maestro> hashTiposTecnologiaSolicitada;
    
    private List<Maestro> listaTiposPrescripcionFormula;
    private HashMap<Integer, Maestro> hashTiposPrescripcionFormula;  
    
    private final static Map< String , Integer> listaTiposEstadoRecobro;
    private final static Map<Integer, String> hashTiposHashEstadoRecobro;
      
    static{
       listaTiposEstadoRecobro =  RecobroTutela.getTiposEstadoRecobro();
       hashTiposHashEstadoRecobro = RecobroTutela.getTiposHashEstadoRecobro();
    }
     
    private boolean esPerfilSeccionElegible = true;

    public RecobrosTutelaBean() {
        this.objeto = new RecobroTutela();
        Modulo _mod = super.validarModulo(Modulo.ID_RECOBROS_TUTELA);
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        if (_mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(_mod);
            lazyRecobroTutela = new LazyDataModel<RecobroTutela>() {

                private List<RecobroTutela> lista;
                @Override
                
                public List<RecobroTutela> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    lista = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return lista;
                }

                @Override
                public Object getRowKey(RecobroTutela objeto) {
                    return objeto.getId();
                }

                @Override
                public RecobroTutela getRowData(String objetoId) {
                    Integer id = Integer.valueOf(objetoId);
                    for (RecobroTutela objeto : lista) {
                        if (id.equals(objeto.getId())) {
                            return objeto;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getRecobrosTutelaServicio().cargaInial(this);
        listar();
    }

    public RecobrosTutelaServicioIface getRecobrosTutelaServicio() {
        if (vendedorServicio == null) {
            vendedorServicio = new RecobrosTutelaServicioImpl();
        }
        return vendedorServicio;
    }

    public void setRecobrosTutelaServicio(RecobrosTutelaServicioIface vendedorServicio) {
        this.vendedorServicio = vendedorServicio;
    }

    public RecobroTutela getObjeto() {
        return objeto;
    }

    public void setObjeto(RecobroTutela objeto) {
        this.objeto = objeto;
    }

    public List<RecobroTutela> getRegistros() {
        return registros;
    }

    public void setRegistros(List<RecobroTutela> registros) {
        this.registros = registros;
    }

    public LazyDataModel<RecobroTutela> getLazyRecobroTutela() {
        return lazyRecobroTutela;
    }

    public void setLazyRecobroTutela(LazyDataModel<RecobroTutela> lazyRecobroTutela) {
        this.lazyRecobroTutela = lazyRecobroTutela;
    }

    public List<Perfil> getPerfilesList() {
        return perfilesList;
    }

    public void setPerfilesList(List<Perfil> perfilesList) {
        this.perfilesList = perfilesList;
    }

    public List<Rol> getRolesList() {
        return rolesList;
    }

    public void setRolesList(List<Rol> rolesList) {
        this.rolesList = rolesList;
    }

    public List<Maestro> getMaestros() {
        return maestros;
    }

    public void setMaestros(List<Maestro> maestros) {
        this.maestros = maestros;
    }

    public List<Maestro> getListaTiposDocumento() {
        return listaTiposDocumento;
    }
    
    public String getTipoDocumento(int id) {
        try{
            return hashTiposDocumento.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }
    
    public String getTipoEstadoRecobro(int id) {
        try{
            return hashTiposHashEstadoRecobro.get(id);
        }catch(Exception e){
            return "";
        }
    }
    
     public String getTipoGenero(int id) {
        try{
            return hashTiposGenero.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }
     
    public Map<Integer, String> getHashTiposHashEstadoRecobro() {
        return hashTiposHashEstadoRecobro;
    }

    public void setListaTiposDocumento(List<Maestro> listaTiposDocumento) {
        this.listaTiposDocumento = listaTiposDocumento;
    }

    public HashMap<Integer, Maestro> getHashTiposDocumento() {
        return hashTiposDocumento;
    }

    public void setHashTiposDocumento(HashMap<Integer, Maestro> hashTiposDocumento) {
        this.hashTiposDocumento = hashTiposDocumento;
    }
    
        public List<Maestro> getListaTiposGenero() {
        return listaTiposGenero;
    }
    
    public String getTiposGenero(int id) {
        try{
            return hashTiposGenero.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public void setListaTiposGenero(List<Maestro> listaTiposGenero) {
        this.listaTiposGenero = listaTiposGenero;
    }

    public HashMap<Integer, Maestro> getHashTiposGenero() {
        return hashTiposGenero;
    }

    public void setHashTiposGenero(HashMap<Integer, Maestro> hashTiposGenero) {
        this.hashTiposGenero = hashTiposGenero;
    }
    
    public List<Maestro> getListaTiposAmbito() {
        return listaTiposAmbito;
    }
    
    public String getTiposAmbito(int id) {
        try{
            return hashTiposAmbito.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public void setListaTiposAmbito(List<Maestro> listaTiposAmbito) {
        this.listaTiposAmbito = listaTiposAmbito;
    }

    public HashMap<Integer, Maestro> getHashTiposAmbito() {
        return hashTiposAmbito;
    }

    public void setHashTiposAmbito(HashMap<Integer, Maestro> hashTiposAmbito) {
        this.hashTiposAmbito = hashTiposAmbito;
    }
    
    
     public List<Maestro> getListaTiposFallo() {
        return listaTiposFallo;
    }
    
    public String getTiposFallo(int id) {
        try{
            return hashTiposFallo.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public void setListaTiposFallo(List<Maestro> listaTiposFallo) {
        this.listaTiposFallo = listaTiposFallo;
    }

    public HashMap<Integer, Maestro> getHashTiposFallo() {
        return hashTiposFallo;
    }

    public void setHashTiposFallo(HashMap<Integer, Maestro> hashTiposFallo) {
        this.hashTiposFallo = hashTiposFallo;
    }

    public List<Maestro> getListaTiposTecnologiaCubiertaFallo() {
        return listaTiposTecnologiaCubiertaFallo;
    }
    
    public String getTiposTecnologiaCubiertaFallo(int id) {
        try{
            return hashTiposTecnologiaCubiertaFallo.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public void setListaTiposTecnologiaCubiertaFallo(List<Maestro> listaTiposTecnologiaCubiertaFallo) {
        this.listaTiposTecnologiaCubiertaFallo = listaTiposTecnologiaCubiertaFallo;
    }

    public HashMap<Integer, Maestro> getHashTiposTecnologiaCubiertaFallo() {
        return hashTiposTecnologiaCubiertaFallo;
    }

    public void setHashTiposTecnologiaCubiertaFallo(HashMap<Integer, Maestro> hashTiposTecnologiaCubiertaFallo) {
        this.hashTiposTecnologiaCubiertaFallo = hashTiposTecnologiaCubiertaFallo;
    }
    
    public List<Maestro> getListaTiposEstadoTecnologia() {
        return listaTiposEstadoTecnologia;
    }
    
    public String getTiposEstadoTecnologia (int id) {
        try{
            return hashTiposEstadoTecnologia.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public void setListaTiposEstadoTecnologia(List<Maestro> listaTiposEstadoTecnologia) {
        this.listaTiposEstadoTecnologia = listaTiposEstadoTecnologia;
    }

    public HashMap<Integer, Maestro> getHashTiposEstadoTecnologia() {
        return hashTiposEstadoTecnologia;
    }

    public void setHashTiposEstadoTecnologia(HashMap<Integer, Maestro> hashTiposEstadoTecnologia) {
        this.hashTiposEstadoTecnologia = hashTiposEstadoTecnologia;
    }
    
    public List<Maestro> getListaTiposGrupoDeRiesgo() {
        return listaTiposGrupoDeRiesgo;
    }
    
    public String getTiposGrupoDeRiesgo(int id) {
        try{
            return hashTiposGrupoDeRiesgo.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public void setListaTiposGrupoDeRiesgo(List<Maestro> listaTiposGrupoDeRiesgo) {
        this.listaTiposGrupoDeRiesgo = listaTiposGrupoDeRiesgo;
    }

    public HashMap<Integer, Maestro> getHashTiposGrupoDeRiesgo() {
        return hashTiposGrupoDeRiesgo;
    }
    
    public void setHashTiposGrupoDeRiesgo(HashMap<Integer, Maestro> hashTiposGrupoDeRiesgo) {
        this.hashTiposGrupoDeRiesgo = hashTiposGrupoDeRiesgo;
    }
    
    public List<Maestro> getListaDecisionDelEvaluador() {
        return listaDecisionDelEvaluador;
    }
    
    public String getDecisionDelEvaluador(int id) {
        try{
            return hashDecisionDelEvaluador.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public void setListaDecisionDelEvaluador(List<Maestro> listaDecisionDelEvaluador) {
        this.listaDecisionDelEvaluador = listaDecisionDelEvaluador;
    }

    public HashMap<Integer, Maestro> getHashDecisionDelEvaluador() {
        return hashDecisionDelEvaluador;
    }

    public void setHashDecisionDelEvaluador(HashMap<Integer, Maestro> hashDecisionDelEvaluador) {
        this.hashDecisionDelEvaluador = hashDecisionDelEvaluador;
    }
    
    public List<Maestro> getListaDecisionDelRecobro() {
        return listaDecisionDelRecobro;
    }
    
    public String getDecisionDelRecobro(int id) {
        try{
            return hashDecisionDelRecobro.get(id).getNombre();
        }catch(Exception e){
            return "";
        }
    }

    public void setListaDecisionDelRecobro(List<Maestro> listaDecisionDelRecobro) {
        this.listaDecisionDelRecobro = listaDecisionDelRecobro;
    }

    public HashMap<Integer, Maestro> getHashDecisionDelRecobro() {
        return hashDecisionDelRecobro;
    }

    public void setHashDecisionDelRecobro(HashMap<Integer, Maestro> hashDecisionDelRecobro) {
        this.hashDecisionDelRecobro = hashDecisionDelRecobro;
    }
    
    public List<Usuario> getListaUsuariosGestor() {
        return listaUsuariosGestor;
    }

    public void setListaUsuariosGestor(List<Usuario> listaUsuariosGestor) {
        this.listaUsuariosGestor = listaUsuariosGestor;
    }

    public List<Usuario> getListaUsuariosEvaluador() {
        return listaUsuariosEvaluador;
    }

    public void setListaUsuariosEvaluador(List<Usuario> listaUsuariosEvaluador) {
        this.listaUsuariosEvaluador = listaUsuariosEvaluador;
    }

    public List<Usuario> getListaUsuariosMedico() {
        return listaUsuariosMedico;
    }

    public void setListaUsuariosMedico(List<Usuario> listaUsuariosMedico) {
        this.listaUsuariosMedico = listaUsuariosMedico;
    }
    
    public HashMap<Integer, Usuario> getHashUsuariosGestor() {
        return hashUsuariosGestor;
    }

    public void setHashUsuariosGestor(HashMap<Integer, Usuario> hashUsuariosGestor) {
        this.hashUsuariosGestor = hashUsuariosGestor;
    }
    
    public String getUsuarioGestor(int id) {
        try {
            return hashUsuariosGestor.get(id).getNombre() + " " + hashUsuariosGestor.get(id).getUsuario();
        } catch (Exception e) {
            return "";
        }
    }

    public HashMap<Integer, Usuario> getHashUsuariosEvaluador() {
        return hashUsuariosEvaluador;
    }
    
    public String getUsuarioEvaluador(int id) {
        try {
            return hashUsuariosEvaluador.get(id).getNombre() + " " + hashUsuariosEvaluador.get(id).getUsuario();
        } catch (Exception e) {
            return "";
        }
    }
    
  
    public void setHashUsuariosEvaluador(HashMap<Integer, Usuario> hashUsuariosEvaluador) {
        this.hashUsuariosEvaluador = hashUsuariosEvaluador;
    }

    public HashMap<Integer, Usuario> getHashUsuariosMedico() {
        return hashUsuariosMedico;
    }

    public void setHashUsuariosMedico(HashMap<Integer, Usuario> hashUsuariosMedico) {
        this.hashUsuariosMedico = hashUsuariosMedico;
    }
    
    public String getUsuarioMedico(int id) {
        try {
            return hashUsuariosMedico.get(id).getNombre() + " " + hashUsuariosMedico.get(id).getUsuario();
        } catch (Exception e) {
            return "";
        }
    }
    
    public List<Maestro> getListaTiposTecnologiaSolicitada() {
        return listaTiposTecnologiaSolicitada;
    }

    public void setListaTiposTecnologiaSolicitada(List<Maestro> listaTiposTecnologiaSolicitada) {
        this.listaTiposTecnologiaSolicitada = listaTiposTecnologiaSolicitada;
    }

    public HashMap<Integer, Maestro> getHashTiposTecnologiaSolicitada() {
        return hashTiposTecnologiaSolicitada;
    }

    public void setHashTiposTecnologiaSolicitada(HashMap<Integer, Maestro> hashTiposTecnologiaSolicitada) {
        this.hashTiposTecnologiaSolicitada = hashTiposTecnologiaSolicitada;
    }
    
    public List<Maestro> getListaTiposPrescripcionFormula() {
        return listaTiposPrescripcionFormula;
    }

    public void setListaTiposPrescripcionFormula(List<Maestro> listaTiposPrescripcionFormula) {
        this.listaTiposPrescripcionFormula = listaTiposPrescripcionFormula;
    }

    public HashMap<Integer, Maestro> getHashTiposPrescripcionFormula() {
        return hashTiposPrescripcionFormula;
    }

    public void setHashTiposPrescripcionFormula(HashMap<Integer, Maestro> hashTiposPrescripcionFormula) {
        this.hashTiposPrescripcionFormula = hashTiposPrescripcionFormula;
    }
    
    public Map< String , Integer> getListaTiposEstadoRecobro() {
        return listaTiposEstadoRecobro;
    }
    
    public boolean isEsPerfilSeccionElegible() {
        return esPerfilSeccionElegible;
    }

    public void setEsPerfilSeccionElegible(boolean esPerfilSeccionElegible) {
        this.esPerfilSeccionElegible = esPerfilSeccionElegible;
    }

    public void listar() {
        super.setAccion(ACCION_LISTAR);
        procesoFinal();
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getRecobrosTutelaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmVer:panelVer");
        PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        procesoFinal();
    }

    public void crear() {
        super.setAccion(ACCION_CREAR);
        getRecobrosTutelaServicio().Accion(this);
        PrimeFaces.current().ajax().update("frmCrear:panelCrear");
        PrimeFaces.current().executeScript("PF('dialogoCrear').show()");
        procesoFinal();
    }

    public void guardar() {
        super.setAccion(ACCION_GUARDAR);
        this.getObjeto().setIdEstado(RecobroTutela.ESTADO_NO_EVALUADO);
        getRecobrosTutelaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoCrear').hide();");
        }
        procesoFinal();
        refrescar();
     }

    public void editar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_EDITAR);
        getRecobrosTutelaServicio().Accion(this);
        habilitarCamposEdicionSegunPerfil();
        PrimeFaces.current().ajax().update("frmEditar:panelEditar");
        PrimeFaces.current().executeScript("PF('dialogoEditar').show()");
        procesoFinal();
    }

    public void modificar() {
        super.setAccion(ACCION_MODIFICAR);
        getRecobrosTutelaServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().executeScript("PF('dialogoEditar').hide();");
        }
        procesoFinal();
    }

    public void borrar(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_BORRAR);
        getRecobrosTutelaServicio().Accion(this);
        procesoFinal();
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getRecobrosTutelaServicio().Accion(this);
    }
    
    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    PrimeFaces.current().ajax().update("frmRecobrosTutela");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }
        }
        generarMensajes();
    }
    
    public Map< String , Integer> obtenerEstadoRecobroTutela(){
        Map< String, Integer> tipos =  RecobroTutela.getTiposEstadoRecobro();

        Integer idPerfilUsuarioAutenticado = this.getConexion().getUsuario().getPerfil().getId();
        
        if ( ConfigGetIdPerfil.ID_PERFIL_ADMINISTRADOR  != idPerfilUsuarioAutenticado ) {
            
            if ( ConfigGetIdPerfil.ID_PERFIL_GESTOR == idPerfilUsuarioAutenticado ) {
                tipos.clear();
                tipos.put(RecobroTutela.getEstadoRecobroStr(RecobroTutela.ESTADO_NO_EVALUADO),
                        RecobroTutela.ESTADO_NO_EVALUADO);
                tipos.put(RecobroTutela.getEstadoRecobroStr(RecobroTutela.ESTADO_GESTIONADO_POR_GESTOR),
                        RecobroTutela.ESTADO_GESTIONADO_POR_GESTOR);
            }

            if ( ConfigGetIdPerfil.ID_PERFIL_EVALUADOR == idPerfilUsuarioAutenticado ) {
                tipos.clear();
                tipos.put(RecobroTutela.getEstadoRecobroStr(RecobroTutela.ESTADO_GESTIONADO_POR_GESTOR), 
                        RecobroTutela.ESTADO_GESTIONADO_POR_GESTOR);
                tipos.put(RecobroTutela.getEstadoRecobroStr(RecobroTutela.ESTADO_GESTIONADO_POR_EVALUADOR), 
                        RecobroTutela.ESTADO_GESTIONADO_POR_EVALUADOR);
            }
            
            if ( ConfigGetIdPerfil.ID_PERFIL_MEDICO_AUDITOR == idPerfilUsuarioAutenticado ) {
                tipos.clear();
                tipos.put(RecobroTutela.getEstadoRecobroStr(RecobroTutela.ESTADO_GESTIONADO_POR_EVALUADOR), 
                        RecobroTutela.ESTADO_GESTIONADO_POR_EVALUADOR);
                tipos.put(RecobroTutela.getEstadoRecobroStr(RecobroTutela.ESTADO_GESTIONADO_POR_MEDICO), 
                        RecobroTutela.ESTADO_GESTIONADO_POR_MEDICO);
            }
        }
        return tipos;
      
    }
    
    public void habilitarCamposEdicionSegunPerfil(){
        Integer idPerfilUsuarioAutenticado = this.getConexion().getUsuario().getPerfil().getId();
        if ( ConfigGetIdPerfil.ID_PERFIL_ADMINISTRADOR == idPerfilUsuarioAutenticado) {
             this.setEsPerfilSeccionElegible(false);
        }
    }
}
