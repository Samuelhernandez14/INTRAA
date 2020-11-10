/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.especial.utilidades;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.especial.PeAfiliadosPrograma;
import com.saviasaludeps.intrasavia.dominio.especial.PeCarga;
import com.saviasaludeps.intrasavia.dominio.especial.PeIpsPrograma;
import com.saviasaludeps.intrasavia.dominio.especial.PePrograma;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PrestadoresRemoto;
import com.saviasaludeps.intrasavia.negocio.especial.PeAfiliadosProgramaRemoto;
import com.saviasaludeps.intrasavia.negocio.especial.PeCargaMasivaRemoto;
import com.saviasaludeps.intrasavia.negocio.especial.PeIpsProgramaRemoto;
import com.saviasaludeps.intrasavia.negocio.especial.PeProgramaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Jaime Andres Olarte
 */
public class CargaMasivaProgramaHilo extends Thread {

    public static final int CARGA_PROGRAMAS_ESPECIALES = 3;
    public static final String REGIMEN_SUBSIDIADO = "1";
    public static final String MODELO_LIQUIDACION_EVENTO = "1";
    public static final String EXITOSO_STR = "Exitoso";
    public static final String FALLIDO_STR = "Fallido";
    public static final int ESTADO_CARGA_PROCESANDO = 1;
    public static final int ESTADO_CARGA_PROCESADO = 2;
    public static final int ESTADO_CARGA_ABORTADO = 3;

    private HashMap<String, Maestro> hashValorTipoDocumento;
    private HashMap<String, Maestro> hashValorEstadoAfiliacion;
    private HashMap<Integer, Maestro> hashEstadoAfiliacion;
    private HashMap<Integer, Maestro> hashOrigenAfiliado;
    private HashMap<String, Maestro> hashDiagnosticos;
    private HashMap<String, Maestro> hashCausaActivo;
    private HashMap<String, Maestro> hashCausaInactivo;

    private PeCarga carga;
    private List<PeAfiliadosPrograma> listaCarga;
    private List<Maestro> listCausasActivo;
    private List<Maestro> listCausasInActivo;
    private Date fechaActual;

    public CargaMasivaProgramaHilo(PeCarga carga) {
        try {
            this.fechaActual = new Date();
            this.carga = carga;
            this.hashValorTipoDocumento = getMaestroRemoto().consultarHashPorTipoValor(Maestro.ASEG_TIPO_DOCUMENTO);
            this.hashValorEstadoAfiliacion = getMaestroRemoto().consultarHashPorTipoValor(Maestro.ASEG_ESTADO_AFILIACION);
            this.hashEstadoAfiliacion = getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_ESTADO_AFILIACION);
            this.hashOrigenAfiliado = getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_ORIGEN_AFILIADO);
            this.listCausasActivo = getMaestroRemoto().consultarPorTipo(Maestro.PE_CAUSA_ESTADO_ACTIVO);
            this.listCausasInActivo = getMaestroRemoto().consultarPorTipo(Maestro.PE_CAUSA_ESTADO_INACTIVO);

            for (Maestro maestro : listCausasActivo) {
                hashCausaActivo.put(maestro.getValor(), maestro);
            }

            for (Maestro maestro : listCausasInActivo) {
                hashCausaInactivo.put(maestro.getValor(), maestro);
            }
        } catch (Exception ex) {
            Logger.getLogger(CargaMasivaProgramaHilo.class.getName()).log(Level.SEVERE, null, ex);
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

    private PeProgramaRemoto getPeProgramaRemoto() throws Exception {
        return (PeProgramaRemoto) RemotoEJB.getEJBRemoto("PeProgramaServicio", PeProgramaRemoto.class.getName());
    }

    private PrestadoresRemoto getPrestadoresRemoto() throws Exception {
        return (PrestadoresRemoto) RemotoEJB.getEJBRemoto("PrestadoresServicio", PrestadoresRemoto.class.getName());
    }

    private PeAfiliadosProgramaRemoto getPeAfiliadosProgramaRemoto() throws Exception {
        return (PeAfiliadosProgramaRemoto) RemotoEJB.getEJBRemoto("PeAfiliadosProgramaServicio", PeAfiliadosProgramaRemoto.class.getName());
    }

    private PeIpsProgramaRemoto getPeIpsProgramaRemoto() throws Exception {
        return (PeIpsProgramaRemoto) RemotoEJB.getEJBRemoto("PeIpsProgramaServicio", PeIpsProgramaRemoto.class.getName());
    }

    private PeCargaMasivaRemoto getCargaMasivaRemoto() throws Exception {
        return (PeCargaMasivaRemoto) RemotoEJB.getEJBRemoto("PeCargaMasivaServicio", PeCargaMasivaRemoto.class.getName());
    }

    @Override
    public void run() {
        cargaProgramasEspeciales();
    }

    private void cargaProgramasEspeciales() {
        int pos = 0;
        int exitosos = 0;
        int fallidos = 0;
        StringBuilder error = new StringBuilder();
        StringBuilder contenidoArchivo = new StringBuilder();
        // Obtener registros de afiliado del archivo de AsegCarga
        obtenerListaCargaAfiliados();

        for (PeAfiliadosPrograma objeto : listaCarga) {
            try {
                // validamos si el registro en la lista, no contiene errores
                if (objeto.getAsegAfiliado().getErrorCarga().equals("")) {
                    //ejecutamos validaciones de negocio
                    error = new StringBuilder();
                    objeto.setAsegAfiliado(getAfiliadoRemoto().consultar(objeto.getAsegAfiliado().getMaeTipoDocumento(), objeto.getAsegAfiliado().getNumeroDocumento()));

                    if (objeto.getAsegAfiliado() == null) {
                        error.append("No se encontro ningún afiliado. ");
                    }

                    objeto.setPePrograma(getPeProgramaRemoto().consultarPorCodigo(objeto.getPePrograma().getCodigoPrograma()));

                    if (objeto.getPePrograma() == null) {
                        error.append("No se encontro ningún programa especial. ");
                    } else {
                        objeto.setUsuario(new Usuario(objeto.getPePrograma().getUsuariosId().getId()));
                    }

                    objeto.setMaeDxPrincipal(getMaestroRemoto().consultarPorValor(objeto.getMaeDxPrincipal().getValor()));
                    if (objeto.getMaeDxPrincipal() == null) {
                        error.append("No se encontro ningún diagnóstico. ");
                    } else {
                        objeto.setMaeDxPrincipalId(objeto.getMaeDxPrincipal().getId());
                    }

                    Maestro estado_causa = null;
                    if (objeto.getActivo()) {
                        estado_causa = hashCausaActivo.get(objeto.getMaeCausaActivoObj().getValor());
                    } else {
                        estado_causa = hashCausaInactivo.get(objeto.getMaeCausaInactivoObj().getValor());
                    }

                    if (estado_causa != null) {
                        if (objeto.getActivo()) {
                            objeto.setMaeCausaActivo(estado_causa.getId());
                        } else {
                            objeto.setMaeCausaInactivo(estado_causa.getId());
                        }
                    } else {
                        error.append("No se encontro ningún causa estado. ");
                    }

                    objeto.setCntPrestadorSede(getPrestadoresRemoto().consultarSedePorCodigoHabilitacion(objeto.getCntPrestadorSede().getCodigoHabilitacionSede()));

                    if (objeto.getCntPrestadorSede() == null) {
                        error.append("No se encontro ningúna IPS. ");
                    }

                    boolean actulizar = false;
                    if (objeto.getAsegAfiliado() != null) {
                        List<PeAfiliadosPrograma> listAfiliadoProgramas = getPeAfiliadosProgramaRemoto().consultarAfiliados(objeto.getAsegAfiliado().getId());

                        for (PeAfiliadosPrograma afiliadoPrograma : listAfiliadoProgramas) {
                            if (afiliadoPrograma.getPePrograma().getId().intValue() == objeto.getPePrograma().getId().intValue()) {
                                if (afiliadoPrograma.getFechaFinPrograma() == null || afiliadoPrograma.getFechaFinPrograma().after(fechaActual)) {
                                    if (afiliadoPrograma.getActivo() && objeto.getActivo()) {
                                        error.append("El afiliado tiene una matrícula para el programa. ");
                                    } else if (afiliadoPrograma.getActivo() && !objeto.getActivo()) {
                                        actulizar = true;
                                    }
                                }
                            }
                        }
                    }

                    if (objeto.getPePrograma() != null && objeto.getCntPrestadorSede() != null) {
                        List<PeIpsPrograma> listIpsProgramas = getPeIpsProgramaRemoto().consultarPorProgramaEIPS(objeto.getPePrograma().getId(), objeto.getCntPrestadorSede().getId());

                        if (listIpsProgramas.isEmpty()) {
                            error.append("El programa no cuenta no esta Ips matriculada. ");
                        }
                    }

                    if (!error.toString().isEmpty()) {
                        throw new Exception(error.toString());
                    }

                    if (objeto.getMaeDx2() != null) {
                        objeto.setMaeDx2(getMaestroRemoto().consultarPorValor(objeto.getMaeDx2().getValor()));

                        if (objeto.getMaeDx2() != null) {
                            objeto.setMaeDx2Id(objeto.getMaeDx2().getId());
                        }
                    }

                    if (objeto.getMaeDx3() != null) {
                        objeto.setMaeDx3(getMaestroRemoto().consultarPorValor(objeto.getMaeDx3().getValor()));

                        if (objeto.getMaeDx3() != null) {
                            objeto.setMaeDx3Id(objeto.getMaeDx3().getId());
                        }
                    }

                    if (objeto.getMaeRegionCorporal() != null) {
                        objeto.setMaeRegionCorporal(getMaestroRemoto().consultarPorValor(objeto.getMaeRegionCorporal().getValor()));

                        if (objeto.getMaeRegionCorporal() != null) {
                            objeto.setMaeRegionCorporalId(objeto.getMaeRegionCorporal().getId());
                        }
                    }

                    if (objeto.getMaeMedioDx() != null) {
                        objeto.setMaeMedioDx(getMaestroRemoto().consultarPorValor(objeto.getMaeMedioDx().getValor()));

                        if (objeto.getMaeMedioDx() != null) {
                            objeto.setMaeMedioDxId(objeto.getMaeMedioDx().getId());
                        }
                    }

                    if (!actulizar) {
                        getPeAfiliadosProgramaRemoto().insertar(objeto);
                    } else {
                        getPeAfiliadosProgramaRemoto().actualizar(objeto);
                    }
                    contenidoArchivo.append(objeto.getProgramaCargaMasiva());
                    contenidoArchivo.append(" ");
                    contenidoArchivo.append(EXITOSO_STR);
                    contenidoArchivo.append(" ");
                    contenidoArchivo.append("\n");
                    exitosos++;
                } else {
                    fallidos++;
                    contenidoArchivo.append(objeto.getProgramaCargaMasiva());
                    contenidoArchivo.append(" ");
                    contenidoArchivo.append(FALLIDO_STR);
                    contenidoArchivo.append(" ");
                    contenidoArchivo.append("\n");
                }
            } catch (Exception ex) {
                //Aqui se controla el error                
                fallidos++;
                contenidoArchivo.append(objeto.getProgramaCargaMasiva());
                contenidoArchivo.append(" ");
                contenidoArchivo.append(FALLIDO_STR);
                contenidoArchivo.append(" ");
                contenidoArchivo.append(ex.getMessage());
                contenidoArchivo.append("\n");
            }
            if (pos++ == 50) {
                try {
                    //2020-07-17 jyperez Se valida el estado de carga. Si es Abortado, entonces se procede a finalizar la carga
                    PeCarga cargaAux = getCargaMasivaRemoto().consultar(carga.getId());
                    if (cargaAux.getEstado() == ESTADO_CARGA_ABORTADO) {
                        carga.setEstado(ESTADO_CARGA_ABORTADO);
                        carga.setUsuarioModifica(cargaAux.getUsuarioModifica());
                        carga.setExitosos(exitosos);
                        carga.setFallidos(fallidos);
                        carga.setFechaHoraFin(new Date());
                        getCargaMasivaRemoto().actualizar(carga);
                        return;
                    }
                } catch (Exception ex) {
                    Logger.getLogger(CargaMasivaProgramaHilo.class.getName()).log(Level.SEVERE, null, ex);
                }
                //Actualizar estado de carga
                carga.setExitosos(exitosos);
                carga.setFallidos(fallidos);
                carga.setEstado(ESTADO_CARGA_PROCESANDO);
                try {
                    getCargaMasivaRemoto().actualizar(carga);
                } catch (Exception ex) {
                    Logger.getLogger(CargaMasivaProgramaHilo.class.getName()).log(Level.SEVERE, null, ex);
                }
                pos = 1;
            }
        }

        generarArchivo(contenidoArchivo);
        if (pos > 0) {
            //Actualizar estado de carga
            carga.setExitosos(exitosos);
            carga.setFallidos(fallidos);
            carga.setFechaHoraFin(new Date());
            carga.setEstado(ESTADO_CARGA_PROCESADO);
            try {
                getCargaMasivaRemoto().actualizar(carga);
            } catch (Exception ex) {
                Logger.getLogger(CargaMasivaProgramaHilo.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    private void obtenerListaCargaAfiliados() {
        try {
            listaCarga = new ArrayList<>();
            FileReader archivo;
            BufferedReader buffer;
            PeAfiliadosPrograma objeto;
            // lectura del archivo en ruta
            String texto;
            archivo = new FileReader(this.carga.getRuta() + this.carga.getArchivo());
            buffer = new BufferedReader(new InputStreamReader(new FileInputStream(this.carga.getRuta() + this.carga.getArchivo()), "utf-8"));
            // leemos la primera linea pero no se usará. esto debido a que es el encabezado.
            texto = buffer.readLine();
            while ((texto = buffer.readLine()) != null) {
                // obtención de campo a campo del valor y transformación
                objeto = new PeAfiliadosPrograma();
                objeto = obtenerAfiliadoPrograma(texto);
                objeto.setProgramaCargaMasiva(texto);
                objeto.setSincronizado(0);
                objeto.setUsuarioCrea(this.carga.getUsuarioCrea());
                objeto.setTerminalCrea(this.carga.getTerminalCrea());
                objeto.setFechaHoraCrea(this.carga.getFechaHoraCrea());
                // se guarda el objeto afiliado creado a partir de la lista en listaCarga.
                listaCarga.add(objeto);
            }
            // termina el proceso.
            buffer.close();
        } catch (FileNotFoundException ex) {
            Logger.getLogger(CargaMasivaProgramaHilo.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(CargaMasivaProgramaHilo.class.getName()).log(Level.SEVERE, null, ex);
        } finally {

        }
    }

    private PeAfiliadosPrograma obtenerAfiliadoPrograma(String texto) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        PeAfiliadosPrograma obj = new PeAfiliadosPrograma();
        obj.setAsegAfiliado(new AsegAfiliado());
        int i = 0;
        String[] campos;
        String aux;
        obj.getAsegAfiliado().setErrorCarga("");
        // valores por defecto de los campos obligatorios
        obj.getAsegAfiliado().setRegimen(REGIMEN_SUBSIDIADO);
        obj.getAsegAfiliado().setModeloLiquidacion(MODELO_LIQUIDACION_EVENTO);
        obj.getAsegAfiliado().setIdAfiliado("0");

        //guardamos el registro completo en el objeto
        obj.getAsegAfiliado().setRegistroArchivo(texto);
        campos = texto.split(",", 50);
        //consecutivo
        i++;
        //tipo_documento
        if (getTipoDocumento(campos[i].trim()) != 0) {
            obj.getAsegAfiliado().setMaeTipoDocumento(getTipoDocumento(campos[i].trim()));
        } else {
            aux = obj.getErrorCarga() + "[tipo_documento]: valor nulo.";
            obj.setErrorCarga(aux);
        }
        i++;

        //numero_documento
        if (campos[i] != null && !campos[i].trim().equals("")) {
            obj.getAsegAfiliado().setNumeroDocumento(campos[i].trim());
        } else {
            aux = obj.getErrorCarga() + "[numero_documento]: " + "valor obligatorio.";
            obj.setErrorCarga(aux);
        }
        i++;

        //primer_apellido
        if (campos[i] != null && !campos[i].trim().equals("")) {
            aux = validarCampoTexto(campos[i].trim());
            if (aux.equals("")) {
                obj.getAsegAfiliado().setPrimerApellido(campos[i].trim());
            } else {
                aux = obj.getAsegAfiliado().getErrorCarga() + "[primer_apellido]: " + aux;
                obj.getAsegAfiliado().setErrorCarga(aux);
            }
        } else {
            aux = obj.getErrorCarga() + "[primer_apellido]: valor obligatorio.";
            obj.setErrorCarga(aux);
        }
        i++;

        //segundo_apellido
        if (campos[i] != null && !campos[i].trim().equals("")) {
            aux = validarCampoTexto(campos[i].trim());
            if (aux.equals("")) {
                obj.getAsegAfiliado().setSegundoApellido(campos[i].trim());
            } else {
                aux = obj.getErrorCarga() + "[segundo_apellido]: " + aux;
                obj.setErrorCarga(aux);
            }
        }
        i++;

        //primer_nombre
        if (campos[i] != null && !campos[i].trim().equals("")) {
            aux = validarCampoTexto(campos[i].trim());
            if (aux.equals("")) {
                obj.getAsegAfiliado().setPrimerNombre(campos[i].trim());
            } else {
                aux = obj.getErrorCarga() + "[primer_nombre]: " + aux;
                obj.setErrorCarga(aux);
            }
        } else {
            aux = obj.getErrorCarga() + "[primer_nombre]: valor obligatorio.";
            obj.setErrorCarga(aux);
        }
        i++;

        //segundo_nombre
        if (campos[i] != null && !campos[i].trim().equals("")) {
            aux = validarCampoTexto(campos[i].trim());
            if (aux.equals("")) {
                obj.getAsegAfiliado().setSegundoNombre(campos[i].trim());
            } else {
                aux = obj.getErrorCarga() + "[segundo_nombre]: " + aux;
                obj.setErrorCarga(aux);
            }
        }
        i++;

        //fecha_nacimiento
        try {
            obj.getAsegAfiliado().setFechaNacimiento(sdf.parse(campos[i].trim()));
        } catch (ParseException ex) {
            obj.getAsegAfiliado().setFechaNacimiento(null);
            aux = obj.getErrorCarga() + "[fecha_nacimiento]: valor obligatorio.";
            obj.setErrorCarga(aux);
        }
        i++;

        //numero_telefono
        if (campos[i] != null && !campos[i].trim().equals("")) {
            aux = validarCampoNumerico(campos[i].trim(), 7);
            if (aux.equals("")) {
                obj.getAsegAfiliado().setTelefonoFijo(campos[i].trim());
            } else {
                aux = obj.getErrorCarga() + "[telefono_fijo]: " + aux;
                obj.setErrorCarga(aux);
            }
        }
        i++;

        //numero_movil
        if (campos[i] != null && !campos[i].trim().equals("")) {
            aux = validarCampoNumerico(campos[i].trim(), 10);
            if (aux.equals("")) {
                obj.getAsegAfiliado().setTelefonoMovil(campos[i].trim());
            } else {
                aux = obj.getErrorCarga() + "[telefono_movil]: " + aux;
                obj.setErrorCarga(aux);
            }
        }
        i++;

        //programa
        if (campos[i] != null && !campos[i].trim().equals("")) {
            aux = validarCampoTexto(campos[i].trim());
            if (aux.equals("")) {
                obj.setPePrograma(new PePrograma());
                obj.getPePrograma().setCodigoPrograma(campos[i].trim());
            } else {
                aux = obj.getErrorCarga() + "[programa_especial]: " + aux;
                obj.setErrorCarga(aux);
            }
        } else {
            aux = obj.getErrorCarga() + "[programa_especial]: valor obligatorio.";
            obj.setErrorCarga(aux);
        }
        i++;

        //diagnosito principal
        if (campos[i] != null && !campos[i].trim().equals("")) {
            aux = validarCampoTexto(campos[i].trim());
            if (aux.equals("")) {
                obj.setMaeDxPrincipal(new Maestro());
                obj.getMaeDxPrincipal().setValor(campos[i].trim());
            } else {
                aux = obj.getErrorCarga() + "[diagnostico_principal]: " + aux;
                obj.setErrorCarga(aux);
            }
        } else {
            aux = obj.getErrorCarga() + "[diagnostico_principal]: " + "valor obligatorio.";
            obj.setErrorCarga(aux);
        }
        i++;

        //diagnostico_2
        if (campos[i] != null && !campos[i].trim().equals("")) {
            aux = validarCampoTexto(campos[i].trim());
            if (aux.equals("")) {
                obj.setMaeDx2(new Maestro());
                obj.getMaeDx2().setValor(campos[i].trim());
            } else {
                aux = obj.getErrorCarga() + "[diagnostico_2]: " + aux;
                obj.setErrorCarga(aux);
            }
        }
        i++;

        //diagnostico_3
        if (campos[i] != null && !campos[i].trim().equals("")) {
            aux = validarCampoTexto(campos[i].trim());
            if (aux.equals("")) {
                obj.setMaeDx3(new Maestro());
                obj.getMaeDx3().setValor(campos[i].trim());
            } else {
                aux = obj.getErrorCarga() + "[diagnostico_3]: " + aux;
                obj.setErrorCarga(aux);
            }
        }
        i++;

        //fecha_diagnostico
        try {
            obj.setFechaDiagnostico(sdf.parse(campos[i].trim()));
        } catch (ParseException ex) {
            obj.setFechaDiagnostico(null);
            aux = obj.getErrorCarga() + "[fecha_diagnostico]: valor obligatorio.";
            obj.setErrorCarga(aux);
        }
        i++;

        //region_corporal
        if (campos[i] != null && !campos[i].trim().equals("")) {
            aux = validarCampoTexto(campos[i].trim());
            if (aux.equals("")) {
                obj.setMaeRegionCorporal(new Maestro());
                obj.getMaeRegionCorporal().setValor(campos[i].trim());
            } else {
                aux = obj.getErrorCarga() + "[region_corporal]: " + aux;
                obj.setErrorCarga(aux);
            }
        }
        i++;

        //medio_diagnostico
        if (campos[i] != null && !campos[i].trim().equals("")) {
            aux = validarCampoTexto(campos[i].trim());
            if (aux.equals("")) {
                obj.setMaeMedioDx(new Maestro());
                obj.getMaeMedioDx().setValor(campos[i].trim());
            } else {
                aux = obj.getErrorCarga() + "[medio_diagnostico]: " + aux;
                obj.setErrorCarga(aux);
            }
        }
        i++;

        //estado_programa
        if (campos[i] != null && !campos[i].trim().equals("")) {
            aux = validarCampoBoolean(campos[i].trim());
            if (aux.equals("")) {
                obj.setActivo(campos[i].trim().equals("0") ? false : true);
            } else {
                aux = obj.getErrorCarga() + "[estado_programa]: " + aux;
                obj.setErrorCarga(aux);
            }
        } else {
            aux = obj.getErrorCarga() + "[estado_programa]: " + "valor obligatorio.";
            obj.setErrorCarga(aux);
        }
        i++;

        //causa_estado
        if (campos[i] != null && !campos[i].trim().equals("")) {
            aux = validarCampoNumerico(campos[i].trim(), 1);
            if (aux.equals("")) {
                if (obj.getActivo()) {
                    obj.setMaeCausaActivoObj(new Maestro());
                    obj.getMaeCausaActivoObj().setValor(campos[i].trim());
                } else {
                    obj.setMaeCausaInactivoObj(new Maestro());
                    obj.getMaeCausaInactivoObj().setValor(campos[i].trim());
                }
            } else {
                aux = obj.getErrorCarga() + "[medio_diagnostico]: " + aux;
                obj.setErrorCarga(aux);
            }
        }
        i++;

        //fecha_ingreso
        try {
            obj.setFechaInicioPrograma(sdf.parse(campos[i].trim()));
        } catch (ParseException ex) {
            obj.setFechaDiagnostico(null);
            aux = obj.getErrorCarga() + "[fecha_ingreso]: valor obligatorio.";
            obj.setErrorCarga(aux);
        }
        i++;

        //fecha_egreso
        try {
            if (!campos[i].trim().equals("")) {
                obj.setFechaFinPrograma(sdf.parse(campos[i].trim()));
            }
        } catch (ParseException ex) {
            obj.setFechaDiagnostico(null);
            aux = obj.getErrorCarga() + "[fecha_ingreso]: valor obligatorio.";
            obj.setErrorCarga(aux);
        }
        i++;

        //codigo_ips
        if (campos[i] != null && !campos[i].trim().equals("")) {
            aux = validarCampoTexto(campos[i].trim());
            if (aux.equals("")) {
                obj.setCntPrestadorSede(new CntPrestadorSede());
                obj.getCntPrestadorSede().setCodigoHabilitacionSede(campos[i].trim());
            } else {
                aux = obj.getErrorCarga() + "[codigo_habilitacion_ips]: " + aux;
                obj.setErrorCarga(aux);
            }
        } else {
            aux = obj.getErrorCarga() + "[codigo_habilitacion_ips]: " + "valor obligatorio.";
            obj.setErrorCarga(aux);
        }
        i++;
        return obj;
    }

    private int getTipoDocumento(String campo) {
        int resultado = 0;
        try {
            resultado = this.hashValorTipoDocumento.get(campo).getId();
        } catch (Exception e) {
            resultado = 0;
        }
        return resultado;
    }

    private int getEstadoAfiliacion(String campo) {
        int resultado = 0;
        try {
            resultado = this.hashValorEstadoAfiliacion.get(campo).getId();
        } catch (Exception e) {

        }
        return resultado;
    }

    private int getOrigenAfiliado(String campo) {
        int resultado = 0;
        Integer valor;
        try {
            valor = Integer.valueOf(campo);
            resultado = this.hashOrigenAfiliado.get(valor).getId();
        } catch (Exception e) {

        }
        return resultado;
    }

    private String validarCampoTexto(String texto) {
        String mensaje = "";
        Pattern patron = Pattern.compile("[A-ZÑÁÀÂÄÉÈÊËÍÌÎÏÓÒÔÖÚÙÛÜ.\\s]+");
        Matcher emparejador = patron.matcher(texto);
        if (!emparejador.matches()) {
            mensaje = "no cumple con el formato Texto.";
        }
        return mensaje;
    }

    private String validarCampoNumerico(String numero, int tamanio) {
        String mensaje;
        if (numero.matches("\\d*") && numero.length() == tamanio) {
            mensaje = "";
        } else if (!numero.matches("\\d*")) {
            mensaje = "no cumple con el formato numérico.";
        } else {
            mensaje = "no cumple con el formato igual a " + tamanio + " dígitos.";
        }

        return mensaje;
    }

    private String validarCampoBoolean(String numero) {
        String mensaje;
        if (numero.matches("\\d*") && (numero.equals("1") || numero.equals("0"))) {
            mensaje = "";
        } else if (!numero.matches("\\d*")) {
            mensaje = "no cumple con el formato boolean.";
        } else {
            mensaje = "no cumple con el formato igual a " + 1 + " dígito.";
        }

        return mensaje;
    }

    private void generarArchivo(StringBuilder contenidoArchivo) {
        File archivo;
        BufferedWriter bw = null;
        try {
            archivo = new File(carga.getRuta(), carga.getNombre());
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
            bw = new BufferedWriter(new FileWriter(archivo));
            bw.write(contenidoArchivo.toString());
            bw.close();
        } catch (Exception e) {
            Logger.getLogger(CargaMasivaProgramaHilo.class.getName()).log(Level.SEVERE, null, "Error creando el archivo " + carga.getRuta() + e.getMessage());
            if (bw != null) {
                try {
                    bw.close();
                } catch (IOException ex1) {
                }
            }
        }
    }
}
