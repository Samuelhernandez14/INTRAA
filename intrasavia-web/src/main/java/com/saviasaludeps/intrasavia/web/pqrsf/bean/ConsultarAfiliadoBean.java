/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.pqrsf.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegPortabilidad;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegRegistroNovedad;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.pqrsf.Afiliado;
import com.saviasaludeps.intrasavia.web.pqrsf.servicio.ConsultarAfiliadoServicioIface;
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
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public final class ConsultarAfiliadoBean extends Url {

    private ConsultarAfiliadoServicioIface consultarAfiliadoServicio;
    private Afiliado objeto;
    
    private List<Maestro> listaTiposDocumento;
    private HashMap<Integer, Maestro> hashTiposDocumento;
    private HashMap<Integer, Maestro> hashTiposGenero;
    private HashMap<Integer, Maestro> hashOrigenAfiliado;
    private HashMap<Integer, Maestro> hashEstadosAfiliacion;
    private HashMap<Integer, Maestro> hashGrupoPoblacional;
    
    private List<AsegAfiliado> listaGrupoFamiliarAfiliado;
    private List<AsegPortabilidad> listaPortabilidadAfiliado;
    
    private AsegAfiliado afiliadoCompleto;
    private List<Afiliado> listaAfiliadosDatosSimplificados;
    
    public static final char ACCION_BUSCAR_AFILIADOS= 'O';
    public static final char ACCION_VER_AFILIADO = 'P';
    public static final char ACCION_VER_HISTORICO_NOVEDADES = 'Q';
      
    private LazyDataModel<Afiliado> lazyAfiliado;
    private LazyDataModel<AsegRegistroNovedad> lazyHistorial;
    private List<Afiliado> registros;
    private ParamConsulta paramConsultaHistorial;
    private List<AsegRegistroNovedad> listaHistorialNovedad;
 
    public ConsultarAfiliadoBean() {
        this.objeto = new Afiliado();
        super.getParamConsulta().setEmpresaId(super.getConexion().getEmpresa().getId());
        Modulo mod = super.validarModulo(Modulo.ID_CONSULTAR_AFILIADO_PQRSF);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            inicializarTablaAfiliados();
        }
    }

    @PostConstruct
    public void postConstruct() {
        getConsultarAfiliadoServicio().cargaInial(this);
    }

    public Afiliado getObjeto() {
        return objeto;
    }

    public void setObjeto(Afiliado objeto) {
        this.objeto = objeto;
    }

  
    public ConsultarAfiliadoServicioIface getConsultarAfiliadoServicio() {
        return consultarAfiliadoServicio;
    }

    public void setConsultarAfiliadoServicio(ConsultarAfiliadoServicioIface consultarAfiliadoServicio) {
        this.consultarAfiliadoServicio = consultarAfiliadoServicio;
    }

    public List<Maestro> getListaTiposDocumento() {
        return listaTiposDocumento;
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

    public AsegAfiliado getAfiliadoCompleto() {
        return afiliadoCompleto;
    }

    public void setAfiliadoCompleto(AsegAfiliado afiliadoCompleto) {
        this.afiliadoCompleto = afiliadoCompleto;
    }

    public List<Afiliado> getListaAfiliadosDatosSimplificados() {
         if(listaAfiliadosDatosSimplificados == null){
            listaAfiliadosDatosSimplificados = new ArrayList<>();
        }
        return listaAfiliadosDatosSimplificados;
    }

    public void setListaAfiliadosDatosSimplificados(List<Afiliado> listaAfiliadosDatosSimplificados) {
        this.listaAfiliadosDatosSimplificados = listaAfiliadosDatosSimplificados;
    }
    

    public HashMap<Integer, Maestro> getHashEstadosAfiliacion() {
        return hashEstadosAfiliacion;
    }

    public void setHashEstadosAfiliacion(HashMap<Integer, Maestro> hashEstadosAfiliacion) {
        this.hashEstadosAfiliacion = hashEstadosAfiliacion;
    }

    public HashMap<Integer, Maestro> getHashGrupoPoblacional() {
        return hashGrupoPoblacional;
    }

    public void setHashGrupoPoblacional(HashMap<Integer, Maestro> hashGrupoPoblacional) {
        this.hashGrupoPoblacional = hashGrupoPoblacional;
    }
    
    public String getTipoDocumento(Integer id) {
        try {
            return hashTiposDocumento.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }
    
    public HashMap<Integer, Maestro> getHashTiposGenero() {
        return hashTiposGenero;
    }

    public void setHashTiposGenero(HashMap<Integer, Maestro> hashTiposGenero) {
        this.hashTiposGenero = hashTiposGenero;
    }
    
    public String getTipoGenero(Integer id) {
        try {
            return hashTiposGenero.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }

    public HashMap<Integer, Maestro> getHashOrigenAfiliado() {
        return hashOrigenAfiliado;
    }

    public void setHashOrigenAfiliado(HashMap<Integer, Maestro> hashOrigenAfiliado) {
        this.hashOrigenAfiliado = hashOrigenAfiliado;
    }
    
    public List<AsegAfiliado> getListaGrupoFamiliarAfiliado() {
        return listaGrupoFamiliarAfiliado;
    }

    public void setListaGrupoFamiliarAfiliado(List<AsegAfiliado> listaGrupoFamiliarAfiliado) {
        this.listaGrupoFamiliarAfiliado = listaGrupoFamiliarAfiliado;
    }

    public List<AsegPortabilidad> getListaPortabilidadAfiliado() {
        return listaPortabilidadAfiliado;
    }

    public void setListaPortabilidadAfiliado(List<AsegPortabilidad> listaPortabilidadAfiliado) {
        this.listaPortabilidadAfiliado = listaPortabilidadAfiliado;
    }
    

     public String getOrigenAfiliado(Integer id) {
        try {
            return hashOrigenAfiliado.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }
     
    public String getEstadoAfiliacion(Integer id) {
        try {
            return hashEstadosAfiliacion.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }
    
    public String getGrupoPoblacional(Integer id) {
        try {
            return hashGrupoPoblacional.get(id).getNombre();
        } catch (Exception e) {
            return "";
        }
    }
    
    public LazyDataModel<Afiliado> getLazyAfiliado() {
        return lazyAfiliado;
    }

    public void setLazyAfiliado(LazyDataModel<Afiliado> lazyAfiliado) {
        this.lazyAfiliado = lazyAfiliado;
    }

    public List<Afiliado> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Afiliado> registros) {
        this.registros = registros;
    }

    public LazyDataModel<AsegRegistroNovedad> getLazyHistorial() {
        return lazyHistorial;
    }

    public void setLazyHistorial(LazyDataModel<AsegRegistroNovedad> lazyHistorial) {
        this.lazyHistorial = lazyHistorial;
    }
    
    public ParamConsulta getParamConsultaHistorial() {
        if (paramConsultaHistorial == null) {
            paramConsultaHistorial = new ParamConsulta();
        }
        return paramConsultaHistorial;
    }
     
    public List<AsegRegistroNovedad> getListaHistorialNovedad() {
        return listaHistorialNovedad;
    }

    public void setListaHistorialNovedad(List<AsegRegistroNovedad> listaHistorialNovedad) {
        this.listaHistorialNovedad = listaHistorialNovedad;
    }

    public void setParamConsultaHistorial(ParamConsulta paramConsultaHistorial) {
        this.paramConsultaHistorial = paramConsultaHistorial;
    }
      
    public String getEstadoCivil(String valor) {
        String equivalente;
        switch (valor) {
            case "1":
                equivalente = "Soltero";
                break;
            case "2":
                equivalente = "Casado";
                break;
            case "3":
                equivalente = "Viudo";
                break;
            case "4":
                equivalente = "Divorciado";
                break;
            case "5":
                equivalente = "Unión Libre";
                break;
            case "6":
                equivalente = "Divorciado";
                break;
            case "7":
                equivalente = "No reportado";
                break;
            case "8":
                equivalente = "Otro";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }
    
    public String getTipoAfiliado(String valor) {
        String equivalente;
        switch (valor) {
            case "101":
                equivalente = "Cotizante";
                break;
            case "102":
                equivalente = "Beneficiario";
                break;
            case "103":
                equivalente = "Cabeza de Hogar";
                break;
            case "104":
                equivalente = "Adicional";
            break;
            default:
                equivalente = "";
            break;
        }
        return equivalente;
    }
    
    public String getParentescoCotizante(String valor) {
        String equivalente;
        switch (valor) {
            case "1":
                equivalente = "Cónyuge o compañero(a) permanente";
                break;
            case "2":
                equivalente = "Hijos del cotizante o del compañero(a) permanente, menores de veinticinco años que dependen económicamente del cotizante";
                break;
            case "3":
                equivalente = "Padre o madre del cotizante, cabeza de familia";
                break;
            case "4":
                equivalente = "Hijos de beneficiarios menores de 25 años o con incapacidad permanente";
                break;
            case "5":
                equivalente = "Hasta tercer grado de consanguinidad - Hijos de menores de 25 años o cualquier edad con incapacidad permanente";
                break;
            case "7":
                equivalente = "Padres que dependan económicamente de alguno de los cónyuges o compañero(a) permanente del cotizante, cuando ambos cotizan, cabeza de familia";
                break;
            case "8":
                equivalente = "Afiliado adicional";
                break;
            case "9":
                equivalente = "Hijos del cotizante o del compañero(a) permanente, de cualquier edad si tienen incapacidad permanente y depende económicamente del cotizante, cabeza de familia";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }
    
    public String getRegimen(String id) {
        String resultado;
        switch (id) {
            case "1":
                resultado = "Subsidiado";
                break;
            case "2":
                resultado = "Contributivo";
                break;
            default:
                resultado = "";
                break;
        }
        return resultado;
    }
    
    public String getCategoriaIbc(String valor) {
        String equivalente;
        switch (valor) {
            case "101":
                equivalente = "Categoría A";
                break;
            case "102":
                equivalente = "Categoría B";
                break;
            case "103":
                equivalente = "Categoría C";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }
    
    public String getZona(String valor) {
        String equivalente;
        switch (valor) {
            case "R":
                equivalente = "Rural";
                break;
            case "U":
                equivalente = "Urbana";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }
    
    public String getModeloLiquidacion(String valor) {
        String equivalente;
        switch (valor) {
            case "0":
                equivalente = "CAPITA";
                break;
            case "1":
                equivalente = "EVENTO";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }
    
    public String getGrupoEtnico(String valor) {
        String equivalente;
        switch (valor) {
            case "1":
                equivalente = "Indígena";
                break;
            case "2":
                equivalente = "ROM (Gitanos)";
                break;
            case "3":
                equivalente = "Raizal";
                break;
            case "4":
                equivalente = "Palenquero san jacinto";
                break;
            case "5":
                equivalente = "Afrocolombiano";
                break;
            case "6":
                equivalente = "Otras";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }
    
    public String getNivelSisben(String valor) {
        String equivalente;
        switch (valor) {
            case "1":
                equivalente = "Nivel 1";
                break;
            case "2":
                equivalente = "Nivel 2";
                break;
            case "3":
                equivalente = "Nivel 3";
                break;
            case "N":
                equivalente = "No Aplica";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }
    
    public String getTipoDiscapacidad(String valor) {
        String equivalente;
        switch (valor) {
            case "1":
                equivalente = "Física";
                break;
            case "2":
                equivalente = "Neuro-Sensorial";
                break;
            case "3":
                equivalente = "Mental";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }
    
    public String getEstadoPortabilidad(int valor) {
        String equivalente;
        switch (valor) {
            case 1:
                equivalente = "En Trámite";
                break;
            case 2:
                equivalente = "Aprobada";
                break;
            case 3:
                equivalente = "Rechazada";
                break;
            case 4:
                equivalente = "Cancelada x Usuario";
                break;
            case 5:
                equivalente = "Finalizada";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }
    
    public String getTipoPortabilidad(int valor) {
        String equivalente;
        switch (valor) {
            case 1:
                equivalente = "Ocasional";
                break;
            case 2:
                equivalente = "Temporal";
                break;
            case 3:
                equivalente = "Permanente";
                break;
            default:
                equivalente = "";
                break;
        }
        return equivalente;
    }
    

    public void refrescar() {
        super.setAccion(ACCION_VER);
        super.setDoAccion(ACCION_BUSCAR_AFILIADOS);
        getConsultarAfiliadoServicio().Accion(this);
    }
    
    public void refrescarHistorial() {
        super.setAccion(ACCION_VER);
        super.setDoAccion(ACCION_VER_HISTORICO_NOVEDADES);
        getConsultarAfiliadoServicio().Accion(this);
    }
    
    
    public void inicializarTablaAfiliados(){
          lazyAfiliado = new LazyDataModel<Afiliado>() {
                private List<Afiliado> vendedores;
                @Override
                public List<Afiliado> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, FilterMeta> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                    refrescar();
                    vendedores = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return vendedores;
                }

                @Override
                public Object getRowKey(Afiliado vendedor) {
                    return vendedor.getId();
                }

                @Override
                public Afiliado getRowData(String vendedorId) {
                    Integer id = Integer.valueOf(vendedorId);
                    for (Afiliado vendedor : vendedores) {
                        if (id.equals(vendedor.getId())) {
                            return vendedor;
                        }
                    }
                    return null;
                }

            };
    }
    
    public void buscarAfiliado( ) {
        
        boolean validarBusqueda = false;
        this.getParamConsulta().setParametroConsulta1(null);
        this.getParamConsulta().setParametroConsulta2(null);
        this.getParamConsulta().setParametroConsulta3(null);
        this.getParamConsulta().setParametroConsulta4(null);
        this.getParamConsulta().setParametroConsulta5(null);
        this.getParamConsulta().setParametroConsulta6(null);
        this.getParamConsulta().setParametroConsulta7(null);
        this.getParamConsulta().setParametroConsulta8(null);
        this.getParamConsulta().setFiltros(new HashMap<>());
        
        if (this.getObjeto().getTipDocumentoId() > 0) {
            this.getParamConsulta().setParametroConsulta1(this.getObjeto().getTipDocumentoId());
            if (this.getObjeto().getDocumento().equals("")) {
                this.addError("Para realizar la búsqueda por tipo documento debe digitar un número.");
                validarBusqueda = false;
            }
        }
      
        if (!this.getObjeto().getDocumento().trim().equals("")) {
            if(this.getObjeto().getDocumento().trim().length() > 4){
                 this.getParamConsulta().setParametroConsulta2(this.getObjeto().getDocumento().trim().toUpperCase());
                 validarBusqueda = true;
            }else{
                 this.addError("El número de caracteres del documento debe ser mayor a 4.");
                 validarBusqueda = false;
            }
           
        }
        
        if (!this.getObjeto().getPrimerNombre().trim().equals("")) {
            this.getParamConsulta().setParametroConsulta3(this.getObjeto().getPrimerNombre().trim().toUpperCase());
            validarBusqueda = true;
        }
        
        if( !this.getObjeto().getSeguindoNombre().trim().equals("") ){
          this.getParamConsulta().setParametroConsulta4(this.getObjeto().getSeguindoNombre().trim().toUpperCase());
          validarBusqueda = true;
        }
        
        if( !this.getObjeto().getPrimerApellido().trim().equals("") ){
          this.getParamConsulta().setParametroConsulta5(this.getObjeto().getPrimerApellido().trim().toUpperCase());
          validarBusqueda = true;
        }
        
        if( !this.getObjeto().getSeguindoApellido().trim().equals("") ){
          this.getParamConsulta().setParametroConsulta6(this.getObjeto().getSeguindoApellido().trim().toUpperCase());
          validarBusqueda = true;
        }
        
        if( this.getObjeto().getFechaNacimiento() != null ){
          this.getParamConsulta().setParametroConsulta7(this.getObjeto().getFechaNacimiento());
          validarBusqueda = true;
        }
        if ( !this.getObjeto().getIdAfiliado().trim().equals("") ) {
            if (this.getObjeto().getIdAfiliado().trim().length() > 4) {
                this.getParamConsulta().setParametroConsulta8(this.getObjeto().getIdAfiliado().trim());
                validarBusqueda = true;
            }else{
                this.addError("El número de caracteres ingresado del contrato afiliado debe ser mayor a 4.");
                validarBusqueda = false;
            }
        }
        
        if (validarBusqueda) {
            super.setAccion(ACCION_VER);
            super.setDoAccion(ACCION_BUSCAR_AFILIADOS);
            getConsultarAfiliadoServicio().Accion(this);
            if (!super.isError()) {
                int cantidadRegistros = this.getRegistros() != null ? this.getRegistros().size() : 0;
                if (cantidadRegistros > 0) {
                    if (cantidadRegistros == 1) {
                        int idAfiliado = this.getRegistros().get(0).getId();
                        verAfiliado(idAfiliado);
                    } else {
                        PrimeFaces.current().ajax().update("frmVerAfiliadosEncontrados");
                        PrimeFaces.current().executeScript("PF('dialogoAfiliadosEncontrados').show()");
                    }
                } else {
                    this.addMensaje("No se encontraron afiliados con los criterios usados.");
                }
            }
        }else{
            if(!super.isError()){
                this.addError("Para realizar la búsqueda debe ingresar un criterio.");
            }
        }
        
        procesoFinal();
    }

    public void verAfiliado(int _id ) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        super.setDoAccion(ACCION_VER_AFILIADO);
        getConsultarAfiliadoServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().ajax().update("frmVer");
            PrimeFaces.current().executeScript("PF('dialogoVer').show()");
        }
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
           String acciones = "";
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                   PrimeFaces.current().ajax().update("frmConsultarAfiliado");
                    break;
                case Url.ACCION_VER:
                    switch (this.getDoAccion()) {
                        case ConsultarAfiliadoBean.ACCION_BUSCAR_AFILIADOS:
                            PrimeFaces.current().ajax().update("frmConsultarAfiliado");
                            acciones = "Consultar afiliado";
                            break;
                            case ConsultarAfiliadoBean.ACCION_VER_AFILIADO:
                            acciones = "Ver Afiliado";
                            break;
                            case ConsultarAfiliadoBean.ACCION_VER_HISTORICO_NOVEDADES:
                            acciones = "Ver Historial";
                            break;
                    }  
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }
             crearLog(acciones, getObjeto().toString());
        }
        generarMensajes();
    }
 

     public void limpiarFormulario() {
        setObjeto(new Afiliado());
        PrimeFaces.current().ajax().update("frmConsultarAfiliado");
    }
     
     
    public void verHistorialNovedades(int _id) {
        super.setAccion(ACCION_VER);
        super.setDoAccion(ACCION_VER_HISTORICO_NOVEDADES);
        inicializarTablaHistorialAfiliados(_id);
        getConsultarAfiliadoServicio().Accion(this);
        if (!super.isError()) {
            PrimeFaces.current().ajax().update("frmHistorial");
            PrimeFaces.current().executeScript("PF('dialogoHistorial').show()");
        }
        procesoFinal();
    }
    
    public void inicializarTablaHistorialAfiliados(int id) {
        this.setParamConsultaHistorial(new ParamConsulta());
        this.getParamConsultaHistorial().setEmpresaId(id);// este valor será nuestro diferenciador a nivel de afiliado
        lazyHistorial = new LazyDataModel<AsegRegistroNovedad>() {

            private List<AsegRegistroNovedad> novedades;

            @Override
            public List<AsegRegistroNovedad> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, FilterMeta> filtros) {
                //usamos el mismo getParamConsulta pero validamos si debemos cambiarlo
                getParamConsultaHistorial().setPrimerRegistro(primerRegistro);
                getParamConsultaHistorial().setRegistrosPagina(registrosPagina);
                getParamConsultaHistorial().setOrden(orden);
                getParamConsultaHistorial().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                getParamConsultaHistorial().setFiltros(CompatibilidadPF.ConvertirFiltroMetaToHash(filtros));
                refrescarHistorial();
                novedades = getListaHistorialNovedad();
                setRowCount(getParamConsultaHistorial().getCantidadRegistros());
                return novedades;
            }

            @Override
            public Object getRowKey(AsegRegistroNovedad novedades) {
                return novedades.getId();
            }

            @Override
            public AsegRegistroNovedad getRowData(String novedadesId) {
                Integer id = Integer.valueOf(novedadesId);
                for (AsegRegistroNovedad novedad : novedades) {
                    if (id.equals(novedad.getId())) {
                        return novedad;
                    }
                }
                return null;
            }

        };

    }
 

}
