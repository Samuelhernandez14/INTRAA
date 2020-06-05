/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.utilidades;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegCarga;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegDetalleCarga;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegTraslado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.Ubicacion;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AsegUbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.CargaRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.DetalleCargaRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PrestadoresRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.TrasladoRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigInteger;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author rpalacios
 */
public class CargaMasivaHilo extends Thread {

    public static final int CARGA_AFILIADOS = 0;
    public static final int CARGA_NOVEDADES = 1;
    public static final String GENERO_MASCULINO = "M";
    public static final String GENERO_FEMENINO = "F";

    private final int tipoCarga;
    private List<AsegAfiliado> listaCarga;
    private AsegCarga carga;
    private AsegAfiliado objetoAnterior;
    private AfiliadoValidacion validacion;
    //Maestros para obtención de datos
    private HashMap<String, Maestro> hashValorGenero;
    private HashMap<String, Maestro> hashValorTipoDocumento;
    private HashMap<String, Maestro> hashValorEstadoAfiliacion;
    private HashMap<String, Maestro> hashValorOrigenAfiliado;
    private HashMap<String, Maestro> hashValorGrupoPoblacional;

    public CargaMasivaHilo(int tipoCarga,  AsegCarga carga) {
        this.tipoCarga = tipoCarga;
        this.carga = carga;
        validacion = new AfiliadoValidacion();
        try {
            //Cargar
            validacion.setHashCausaNovedad(getMaestroRemoto().consultarHashPorTipo(Maestro.TIPO_DOCUMENTO));
            validacion.setHashEstadosAfiliacion(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_ESTADO_AFILIACION));
            validacion.setHashGrupoPoblacional(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_GRUPO_POBLACIONAL));
            validacion.setHashOrigenAfiliado(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_ORIGEN_AFILIADO));
            validacion.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.TIPO_DOCUMENTO));
            this.hashValorGenero = getMaestroRemoto().consultarHashPorTipoValor(Maestro.SEXO);
            this.hashValorTipoDocumento = getMaestroRemoto().consultarHashPorTipoValor(Maestro.TIPO_DOCUMENTO);
            this.hashValorEstadoAfiliacion = getMaestroRemoto().consultarHashPorTipoValor(Maestro.ASEG_ESTADO_AFILIACION);
            this.hashValorOrigenAfiliado = getMaestroRemoto().consultarHashPorTipoValor(Maestro.ASEG_ORIGEN_AFILIADO);
            this.hashValorGrupoPoblacional = getMaestroRemoto().consultarHashPorTipoValor(Maestro.ASEG_GRUPO_POBLACIONAL);
            
        } catch (Exception ex) {

        }
    }

    private MaestroRemoto getMaestroRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
        return (MaestroRemoto) object;
    }

    private AfiliadoRemoto getAfiliadoRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("AfiliadoServicio", AfiliadoRemoto.class.getName());
        return (AfiliadoRemoto) object;
    }
    
    private CargaRemoto getCargaRemoto() throws Exception {
        return (CargaRemoto) RemotoEJB.getEJBRemoto(("CargaServicio"), CargaRemoto.class.getName());
    }
    
    private DetalleCargaRemoto getDetalleCargaRemoto() throws Exception {
        return (DetalleCargaRemoto) RemotoEJB.getEJBRemoto(("DetalleCargaServicio"), DetalleCargaRemoto.class.getName());
    }
    
    private AsegUbicacionRemoto getUbicacionRemoto() throws Exception {
        return (AsegUbicacionRemoto) RemotoEJB.getEJBRemoto("AsegUbicacionServicio", AsegUbicacionRemoto.class.getName());
    }
    
    private PrestadoresRemoto getPrestadoresRemoto() throws Exception {
        return (PrestadoresRemoto) RemotoEJB.getEJBRemoto("PrestadoresServicio", PrestadoresRemoto.class.getName());
    }
    
    private TrasladoRemoto getTrasladoRemoto() throws Exception {
        return (TrasladoRemoto) RemotoEJB.getEJBRemoto("TrasladoServicio", TrasladoRemoto.class.getName());
    }

    @Override
    public void run() {
        if (tipoCarga == CARGA_AFILIADOS) {
            cargaAfiliados();
        } else if (tipoCarga == CARGA_NOVEDADES) {
            cargaNovedades();
        }
    }

    private void cargaAfiliados() {
        int pos = 0;
        int exitosos = 0;
        int fallidos = 0;
        AsegDetalleCarga detalleCarga = null;
        listaCarga = new ArrayList<>();
        // Obtener registros de afiliado del archivo de AsegCarga
        obtenerListaCargaAfiliados();
        
        for (AsegAfiliado objeto : listaCarga) {
            try {
                detalleCarga = new AsegDetalleCarga();
                validacion.validarCreacion(objeto);
                if (validacion.isError()) {
                    throw new Exception(validacion.getErroresStr());
                }
                objeto.setId(getAfiliadoRemoto().insertar(objeto));
                //Aqui se controla el exitoso
                // se guarda el registro de asegDetalleCarga
                detalleCarga.setAsegCarga(carga);
                detalleCarga.setEstado(1);// Ingresado
                detalleCarga.setData(objeto.toString().getBytes());// validar que si se guarde como es
                detalleCarga.setFechaHoraProceso(new Date());
                getDetalleCargaRemoto().insertar(detalleCarga);
                exitosos++;
            } catch (Exception ex) {
                //Aqui se controla el error
                if (detalleCarga == null) {detalleCarga = new AsegDetalleCarga();}
                detalleCarga.setAsegCarga(carga);
                detalleCarga.setEstado(2);// Fallido
                detalleCarga.setDetalleFallo("Error: " + ex.getMessage());
                detalleCarga.setData(objeto.toString().getBytes());// validar que si se guarde como es
                detalleCarga.setFechaHoraProceso(new Date());
                try{
                    getDetalleCargaRemoto().insertar(detalleCarga);
                    fallidos++;
                } catch (Exception e) {
                    // no deberia fallar al insertar el detalleCarga
                }
            }
            if (pos++ == 100) {
                //Actualizar estado de carga
                carga.setExitosos(exitosos);
                carga.setFallidos(fallidos);
                try {
                    getCargaRemoto().actualizar(carga);
                } catch (Exception ex) {
                    Logger.getLogger(CargaMasivaHilo.class.getName()).log(Level.SEVERE, null, ex);
                }
                pos = 0;
            }
        }
        if (pos > 0) {
            //Actualizar estado de carga
                carga.setExitosos(exitosos);
                carga.setFallidos(fallidos);
                try {
                    getCargaRemoto().actualizar(carga);
                } catch (Exception ex) {
                    Logger.getLogger(CargaMasivaHilo.class.getName()).log(Level.SEVERE, null, ex);
                }
        }
    }

    private void cargaNovedades() {
        int pos = 0;
        for (AsegAfiliado objeto : listaCarga) {
            try {
                validacion.validarEdicion(objeto, objetoAnterior);
                if (validacion.isError()) {
                    throw new Exception(validacion.getErroresStr());
                }
                getAfiliadoRemoto().actualizar(objeto);
                //Aqui se controla el exitoso

            } catch (Exception ex) {
                //Aqui se controla el error

            }
            if (pos++ == 100) {
                //Actualizar estado de carga
                
                pos = 0;
            }
        }
        if (pos > 0) {
            //Actualizar estado de carga
            
        }
    }

    /**
     * Función que obtiene del archivo cargado, los registros y los transforma uno a uno en un objeto de Afiliado
     * 
     */
    private void obtenerListaCargaAfiliados() {
        try {
            FileReader archivo;
            BufferedReader buffer;
            AsegAfiliado objeto;
            // lectura del archivo en ruta
            String texto;
            archivo = new FileReader(this.carga.getRuta()+this.carga.getArchivo());
            buffer = new BufferedReader(archivo);
            // leemos la primera linea pero no se usará. esto debido a que es el encabezado.
            texto = buffer.readLine();
            while((texto = buffer.readLine())!=null) {
                objeto = obtenerAfiliado(texto);
            }
            buffer.close();
            // obtención de campo a campo del valor y transformación
            
            // se guarda el objeto afiliado creado a partir de la lista en listaCarga.
            
            // termina el proceso.
        } catch (FileNotFoundException ex) {
            Logger.getLogger(CargaMasivaHilo.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(CargaMasivaHilo.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            
        }
    }
    
    private AsegAfiliado obtenerAfiliado(String texto) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date fecha = new Date();
        Calendar cal;
        AsegAfiliado obj = new AsegAfiliado();
        int i=0;
        String [] campos;
        String aux;
        campos = texto.split(",");
        //consecutivo
        //existe_bdua
        if (campos[i].equals("1")) {
            obj.setRegistroBdua(true);
            obj.setAsegTraslado(new AsegTraslado());
            i++;
            //serial_bdua
            obj.setSerialBdua(BigInteger.valueOf(Long.valueOf(campos[i])));
            i++;
            //tipo_documento_bdua
            obj.getAsegTraslado().setTipoDocumentoBdua( String.valueOf(getTipoDocumento(campos[i])));
            i++;
            //numero_documento_bdua
            obj.getAsegTraslado().setNumeroDocumentoBdua(campos[i]);
            i++;
            //primer_apellido_bdua
            obj.getAsegTraslado().setPrimerApellidoBdua(campos[i]);
            i++;
            //segundo_apellido_bdua
            obj.getAsegTraslado().setSegundoApellidoBdua(campos[i]);
            i++;
            //primer_nombre_bdua
            obj.getAsegTraslado().setPrimerNombreBdua(campos[i]);
            i++;
            //segundo_nombre_bdua
            obj.getAsegTraslado().setSegundoNombreBdua(campos[i]);
            i++;
            //fecha_nacimiento_bdua
            try {
                obj.getAsegTraslado().setFechaNacimientoBdua(sdf.parse(campos[i]));
            } catch (ParseException ex) {
                Logger.getLogger(CargaMasivaHilo.class.getName()).log(Level.SEVERE, null, ex);
                obj.getAsegTraslado().setFechaNacimientoBdua(null);
            }
            i++;
            //genero_bdua
            obj.getAsegTraslado().setGeneroBdua(getGenero(campos[i]));
            i++;
        }else {
            obj.setRegistroBdua(false);
            i=i+10;// los campos que se corren porque no vendría la información del registro
        }
        //tipo_documento
        if (getTipoDocumento(campos[i]) != 0) {
            obj.setMaeTipoDocumento(getTipoDocumento(campos[i]));
        } else {
            aux = obj.getErrorCarga() + "[tipo_documento_bdua]: valor nulo.";
            obj.setErrorCarga(aux);
        }
        i++;
        //numero_documento
        obj.setNumeroDocumento(campos[i]);
        i++;
        //primer_apellido
        if (campos[i] != null || !campos[i].equals("")) {
            obj.setPrimerApellido(campos[i]);
        } else {
            aux = obj.getErrorCarga() + "[primer_apellido]: valor obligatorio.";
            obj.setErrorCarga(aux);
        }
        i++;
        //segundo_apellido
        obj.setSegundoApellido(campos[i]);
        i++;
        //primer_nombre
        if (campos[i] != null || !campos[i].equals("")) {
            obj.setPrimerNombre(campos[i]);
        } else {
            aux = obj.getErrorCarga() + "[primer_nombre]: valor obligatorio.";
            obj.setErrorCarga(aux);
        }
        i++;
        //segundo_nombre
        obj.setSegundoNombre(campos[i]);
        i++;
        //fecha_nacimiento
        try {
            obj.setFechaNacimiento(sdf.parse(campos[i]));
        } catch (ParseException ex) {
            Logger.getLogger(CargaMasivaHilo.class.getName()).log(Level.SEVERE, null, ex);
            obj.setFechaNacimiento(null);
            aux = obj.getErrorCarga() + "[fecha_nacimiento]: valor obligatorio.";
            obj.setErrorCarga(aux);
        }
        i++;
        //genero
        if (getGenero(campos[i]) != null) {
            obj.setGenero(getGenero(campos[i]));
        } else {
            aux = obj.getErrorCarga() + "[genero]: valor erróneo.";
            obj.setErrorCarga(aux);
        }
        i++;
        //fecha_expedicion_cedula
        try {
            obj.setFechaExpedicionCedula(sdf.parse(campos[i]));
        } catch (ParseException ex) {
            Logger.getLogger(CargaMasivaHilo.class.getName()).log(Level.SEVERE, null, ex);
            obj.setFechaExpedicionCedula(null);
        }
        i++;
        //tipo_documento_cf
        obj.setMaeTipoDocumentoCf(getTipoDocumento(campos[i]));
        i++;
        //numero_documento_cf
        obj.setNumeroDocumentoCf(campos[i]);
        i++;
        //fecha_afiliacion_sgsss
        try {
            obj.setFechaAfiliacionSgsss(sdf.parse(campos[i]));
        } catch (ParseException ex) {
            Logger.getLogger(CargaMasivaHilo.class.getName()).log(Level.SEVERE, null, ex);
            obj.setFechaAfiliacionSgsss(null);
        }
        i++;
        //fecha_afiliacion_eps
        try {
            obj.setFechaAfiliacionEps(sdf.parse(campos[i]));
        } catch (ParseException ex) {
            Logger.getLogger(CargaMasivaHilo.class.getName()).log(Level.SEVERE, null, ex);
            obj.setFechaAfiliacionEps(null);
        }
        i++;
        //tipo_beneficiario (tipo Afiliado)
        if (campos[i] != null || !campos[i].equals("")) {
            obj.setTipoBeneficiario(campos[i]);
        } else {
            aux = obj.getErrorCarga() + "[tipo_beneficiario]: valor erróneo.";
            obj.setErrorCarga(aux);
        }
        i++;
        //estado_afiliacion
        // VALIDAR QUE ME VA A LLEGAR
        obj.setMaeEstadoAfiliacion(getEstadoAfiliacion(campos[i]));
        i++;
        //origen_afiliado
        if (getOrigenAfiliado(campos[i]) != 0) {
            obj.setMaeOrigenAfiliado(getOrigenAfiliado(campos[i]));
        } else {
            aux = obj.getErrorCarga() + "[origen_afiliado]: valor erróneo.";
            obj.setErrorCarga(aux);
        }
        i++;
        //parentesco_cotizante
        if (campos[i] != null || !campos[i].equals("")) {
            obj.setParentescoCotizante(campos[i]);
        } else {
            aux = obj.getErrorCarga() + "[parentesco_cotizante]: valor erróneo.";
            obj.setErrorCarga(aux);
        }
        i++;
        //autoriza_envio_sms
        if (campos[i].equals("S")) {
            obj.setAutorizaEnvioSms(true);
        }else {
            obj.setAutorizaEnvioSms(false);
        }
        i++;
        //autoriza_envio_email
        if (campos[i].equals("S")) {
            obj.setAutorizaEnvioEmail(true);
        }else {
            obj.setAutorizaEnvioEmail(false);
        }
        i++;
        //telefono_fijo
        obj.setTelefonoFijo(campos[i]);
        i++;
        //telefono_movil
        obj.setTelefonoMovil(campos[i]);
        i++;
        //email
        obj.setEmail(campos[i]);
        i++;
        //afiliacion_ubicaciones
        obj.setAfiliacionUbicacion(obtenerUbicacion(campos[i]));
        if (obj.getAfiliacionUbicacion() == null) {
            aux = obj.getErrorCarga() + "[afiliacion_ubicaciones]: valor no válido.";
            obj.setErrorCarga(aux);
        }
        i++;
        //zona
        obj.setZona(campos[i]);
        i++;
        //direccion_residencia
        obj.setDireccionResidencia(campos[i]);
        i++;
        //nivel_sisben
        obj.setNivelSisben(campos[i]);
        i++;
        //puntaje_sisben
        try{
            obj.setPuntajeSisben(Double.parseDouble(campos[i]));
        }catch (Exception e) {
            
        }
        i++;
        //ficha_sisben
        obj.setFichaSisben(campos[i]);
        i++;
        //fecha_sisben
        try {
            obj.setFechaSisben(sdf.parse(campos[i]));
        } catch (ParseException ex) {
            Logger.getLogger(CargaMasivaHilo.class.getName()).log(Level.SEVERE, null, ex);
            obj.setFechaSisben(null);
        }
        i++;
        //primaria_prestador_sedes_id
        obj.setPrimariaPrestadorSede(getPrestadorSede(campos[i]));
        i++;
        //discapacidad
        if (campos[i].equals("S")) {
            obj.setDiscapacidad(true);
        } else {
            obj.setDiscapacidad(false);
        }
        i++;
        //tipo_discapacidad
        // VALIDAR
        obj.setTipoDiscapacidad(campos[i]);
        i++;
        //condicion_discapacidad
        // VALIDAR
        obj.setCondicionDiscapacidad(campos[i]);
        i++;
        //fecha_Inicio_discapacidad
        try {
            obj.setFechaIniciodiscapacidad(sdf.parse(campos[i]));
        } catch (ParseException ex) {
            Logger.getLogger(CargaMasivaHilo.class.getName()).log(Level.SEVERE, null, ex);
            obj.setFechaIniciodiscapacidad(null);
        }
        i++;
        //fecha_fin_discapacidad
        try {
            obj.setFechaFinDiscapacidad(sdf.parse(campos[i]));
        } catch (ParseException ex) {
            Logger.getLogger(CargaMasivaHilo.class.getName()).log(Level.SEVERE, null, ex);
            obj.setFechaFinDiscapacidad(null);
        }
        i++;
        //grupo_poblacional
        obj.setMaeGrupoPoblacional(getGrupoPoblacional(campos[i]));
        i++;
        //victima
        if (campos[i].equals("S")) {
            obj.setVictima(true);
        }else {
            obj.setVictima(false);
        }
        i++;
        //etnia
        //VALIDAR
        obj.setEtnia(campos[i]);
        i++;
        //estado_civil
        if (campos[i] != null || !campos[i].equals("")) {
            obj.setEstadoCivil(campos[i]);
        } else {
            aux = obj.getErrorCarga() + "[estado_civil]: valor obligatorio.";
            obj.setErrorCarga(aux);
        }
        i++;
        return obj;
    }
    
    /**
     * Función que obtiene del archivo cargado, los registros y los transforma uno a uno en un objeto de Afiliado
     * 
     */
    private void obtenerListaCargaNovedades() {
        // lectura del archivo en ruta
        
        // obtención de campo a campo del valor y transformación
        
        // se guarda el objeto afiliado creado a partir de la lista en listaCarga.
        
        // termina el proceso.
    }

    private String getGenero(String campo) {
        String mensaje = null;
        try{
            if (campo.equals("M")) {
                mensaje = this.hashValorGenero.get(GENERO_MASCULINO).getId().toString();

            } else if (campo.equals("F")) {
                mensaje = this.hashValorGenero.get(GENERO_FEMENINO).getId().toString();
            }
        }catch (Exception e) {
            mensaje = null;
        }
        return mensaje;
    }

    private int getTipoDocumento(String campo) {
        int resultado = 0;
        try{
            resultado = this.hashValorTipoDocumento.get(campo).getId();
        }catch (Exception e) {
            resultado = 0;
        }
        return resultado;
    }

    private int getEstadoAfiliacion(String campo) {
        int resultado = 0;
        try{
            resultado = this.hashValorEstadoAfiliacion.get(campo).getId();
        }catch (Exception e) {
            
        }
        return resultado;
    }

    private int getOrigenAfiliado(String campo) {
        int resultado = 0;
        try{
            resultado = this.hashValorOrigenAfiliado.get(campo).getId();
        }catch (Exception e) {
            
        }
        return resultado;
    }

    /**
     * Funcion para obtener el registro de Ubicacion, a partir del valor de divipola
     * @param campo valor de la divipola
     * @return Ubicacion ingresada
     */
    private Ubicacion obtenerUbicacion(String campo) {
        Ubicacion obj;
        String prefDepartamento;
        String prefMunicipio;
        prefDepartamento = campo.substring(0, 2);
        prefMunicipio = campo.substring(2, 5);
        try {
            obj = getUbicacionRemoto().consultarMunicipiosPorPrefijo(prefDepartamento, prefMunicipio);
        } catch (Exception ex) {
            obj = null;
        }
        return obj;
    }

    /**
     * Función para obtener el registro de CntPrestadorSede a partir del valor de codigo_habilitacion_sede
     * @param campo
     * @return 
     */
    private CntPrestadorSede getPrestadorSede(String campo) {
        CntPrestadorSede obj;
        try {
            obj = getPrestadoresRemoto().consultarSedePorCodigoHabilitacion(campo);
        } catch (Exception ex) {
            obj = null;
        }
        return obj;
    }

    private int getGrupoPoblacional(String campo) {
        int resultado = 0;
        try{
            resultado = this.hashValorGrupoPoblacional.get(campo).getId();
        }catch (Exception e) {
            
        }
        return resultado;
    }



}
