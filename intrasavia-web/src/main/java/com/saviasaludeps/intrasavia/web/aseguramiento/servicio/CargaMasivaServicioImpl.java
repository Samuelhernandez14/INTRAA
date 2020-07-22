/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.servicio;

import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegCarga;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PrestadoresRemoto;
import com.saviasaludeps.intrasavia.web.aseguramiento.bean.CargaMasivaBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.List;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AsegUbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.CargaRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.DetalleCargaRemoto;
import com.saviasaludeps.intrasavia.web.aseguramiento.utilidades.CargaMasivaHilo;
import com.saviasaludeps.intrasavia.web.utilidades.PropApl;
import java.io.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.io.IOUtils;

/**
 *
 * @author Jaime Andres Olarte
 */
public class CargaMasivaServicioImpl extends AccionesBO implements CargaMasivaServicioIface {

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }
    
    private CargaRemoto getCargaRemoto() throws Exception {
        return (CargaRemoto) RemotoEJB.getEJBRemoto(("CargaServicio"), CargaRemoto.class.getName());
    }
    
    private DetalleCargaRemoto getDetalleCargaRemoto() throws Exception {
        return (DetalleCargaRemoto) RemotoEJB.getEJBRemoto(("DetalleCargaServicio"), DetalleCargaRemoto.class.getName());
    }

    private AsegUbicacionRemoto getUbicacionRemoto() throws Exception {
        return (AsegUbicacionRemoto) RemotoEJB.getEJBRemoto(("AsegUbicacionServicio"), AsegUbicacionRemoto.class.getName());
    }

    private PrestadoresRemoto getPrestadoresRemoto() throws Exception {
        return (PrestadoresRemoto) RemotoEJB.getEJBRemoto("PrestadoresServicio", PrestadoresRemoto.class.getName());
    }

    private AfiliadoRemoto getAfiliadoRemoto() throws Exception {
        return (AfiliadoRemoto) RemotoEJB.getEJBRemoto("AfiliadoServicio", AfiliadoRemoto.class.getName());
    }

    @Override
    public void Accion(CargaMasivaBean bean) {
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
                    cargarListaDetalleCarga(bean);
                    break;
                case Url.ACCION_ADICIONAL_2:
                    abortar(bean);
                    break;
                
            }
            cargas(bean);
        }
    }

    private void listar(CargaMasivaBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getCargaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getCargaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    @Override
    public List<CntPrestadorSede> listarSedesPorMunicipio(String divipoliMunicipio) throws Exception{
        return getPrestadoresRemoto().consultarListaSedes(divipoliMunicipio);
    }


    private void ver(CargaMasivaBean bean) {
        try {
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(CargaMasivaBean bean) {
        try {
            bean.setObjeto(new AsegCarga());
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardar(CargaMasivaBean bean) {
        try {
            int id = 0;
            int indiceExtension;
            String extension;
            String nombre;
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
            Date fecha = new Date();
            PropApl propiedades = new PropApl();
            CargaMasivaHilo cargaMasivaHilo;
            String ruta;
            if (bean.getObjeto().getTipo() == CargaMasivaBean.TIPO_ARCHIVO_AFILIADOS) {
                ruta = propiedades.get(PropApl.RUTA_ASEGURAMIENTO_CARGA_MASIVA_AFILIADOS);
            } else {
                ruta = propiedades.get(PropApl.RUTA_ASEGURAMIENTO_CARGA_MASIVA_NOVEDADES);
            }
            // validamos si el archivo cargado es correcto
            String mensaje = validarArchivo(bean);
            if (mensaje.trim().equals("")) {
                // actualizamos valores del objeto a guardar
                // el id de radicado es autoincremental, por eso no se asigna valor. El tipo se seleccionó en la lista de la pantalla
                bean.getObjeto().setRuta(ruta);
                // obtenemos la extensión del archivo, y el nombre separado
                indiceExtension = bean.getObjeto().getNombre().lastIndexOf(".");
                extension = bean.getObjeto().getNombre().substring(indiceExtension, bean.getObjeto().getNombre().length());
                nombre = bean.getObjeto().getNombre().substring(0, indiceExtension);
                // generamos el nombre de archivo
                bean.getObjeto().setArchivo(nombre + "_" + sdf.format(fecha) + extension);
                // guardamos el estado
                //2020-07-17 jyperez los registros, iniciaran en el estado Procesando, debido a que automáticamente quedan
                // trabajando sobre un hilo
                bean.getObjeto().setEstado(CargaMasivaBean.ESTADO_PROCESANDO);
                // guardamos la fecha
                bean.getObjeto().setFechaHoraInicio(fecha);
                //guardamos el archivo en la ruta
                generarArchivo(bean);
                //generamos la auditoria para el objeto nuevo
                bean.auditoriaGuardar(bean.getObjeto());
                //generamos la auditoria para el objeto modificado
                bean.auditoriaModificar(bean.getObjeto());
                //guardamos el registro en asegCarga
                id = getCargaRemoto().insertar(bean.getObjeto());
                bean.getObjeto().setId(id);
                bean.addMensaje("El archivo " + bean.getObjeto().getNombre() + " se cargó con exito, con número de radicado " + bean.getObjeto().getId());
                // aca se llama al proceso que ejecutará el hilo
                if (id != 0) {
                    cargaMasivaHilo = new CargaMasivaHilo(bean.getObjeto().getTipo(), bean.getObjeto());
                    cargaMasivaHilo.start();
                    //el procesamiento del archivo se realiza en el hilo, y se actualiza solo.
                }
            } else {
                bean.addError("Error en formato del archivo: " + mensaje);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(CargaMasivaBean bean) {
        try {
            
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(CargaMasivaBean bean) {
        try {
            
            bean.addMensaje("Se actualizó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(CargaMasivaBean bean) {
        try {
            
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void cargas(CargaMasivaBean bean) {
        try {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    break;
                case Url.ACCION_VER:
                    break;
                case Url.ACCION_CREAR:
                    break;
                case Url.ACCION_EDITAR:
                    //Estado
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
        }
    }

    @Override
    public void cargaInicial(CargaMasivaBean bean) {
        try {

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private boolean generarArchivo(CargaMasivaBean bean) throws Exception {
        boolean esArchivoGuardado = false;
        OutputStream destino = null;
        try {
            File archivo = new File(bean.getObjeto().getRuta(), bean.getObjeto().getArchivo());
            destino = new FileOutputStream(archivo);
            IOUtils.copy(bean.getObjeto().getAdjuntoStream(), destino);
            IOUtils.closeQuietly(bean.getObjeto().getAdjuntoStream());
            IOUtils.closeQuietly(destino);
            esArchivoGuardado = true;
        } catch (FileNotFoundException ex) {
            throw new Exception("Error al subir un adjunto " + ex.getMessage());
        } catch (IOException ex) {
            throw new Exception("Error al subir un adjunto " + ex.getMessage());
        } finally {
            try {
                destino.close();
            } catch (IOException ex) {
                Logger.getLogger(CargaMasivaServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        return esArchivoGuardado;
    }
    
    /**
     * Función que validará el archivo teniendo los siguientes aspectos
     * - registros separados por comas
     * - cantidad de campos en cada registro correctos
     * 
     * @param bean
     * @return Se retorna un mensaje vacio si la validación es correcta, de lo contrario se retorna un mensaje
     * indicando el problema.
     */
    private String validarArchivo(CargaMasivaBean bean) {
        int i = 0;
        String mensaje = "";
        String encabezado = "consecutivo,existe_bdua,serial_bdua,tipo_documento_bdua,numero_documento_bdua,primer_apellido_bdua,segundo_apellido_bdua,primer_nombre_bdua,segundo_nombre_bdua,fecha_nacimiento_bdua,genero_bdua,tipo_documento,numero_documento,primer_apellido,segundo_apellido,primer_nombre,segundo_nombre,fecha_nacimiento,genero,fecha_expedicion_cedula,tipo_documento_cf,numero_documento_cf,fecha_afiliacion_sgsss,fecha_afiliacion_eps,tipo_beneficiario,estado_afiliacion,origen_afiliado,parentesco_cotizante,autoriza_envio_sms,autoriza_envio_email,telefono_fijo,telefono_movil,email,afiliacion_ubicaciones,zona,direccion_residencia,nivel_sisben,puntaje_sisben,ficha_sisben,fecha_sisben,primaria_prestador_sedes_id,discapacidad,tipo_discapacidad,condicion_discapacidad,fecha_Inicio_discapacidad,fecha_fin_discapacidad,grupo_poblacional,victima,etnia,estado_civil";
        int cantidadCampos = 49;
        InputStream aux;
        BufferedReader br;
        String [] campos;
        InputStream copia;
        // variables para clonar el inputStream
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int len;
        String line;
        try {
            aux = bean.getObjeto().getAdjuntoStream();
            while ((len = aux.read(buffer)) > -1 ) {
                baos.write(buffer, 0, len);
            }
            baos.flush();
            copia = new ByteArrayInputStream(baos.toByteArray());
            //hacemos copia nuevamente en el inputStream que clonamos
            bean.getObjeto().setAdjuntoStream(new ByteArrayInputStream(baos.toByteArray()));
            // validamos los valores de cantidad maxima y encabezado según el tipo de archivo. Inicialmente se cargan para tipo Afiliado
            if(bean.getObjeto().getTipo() == CargaMasivaBean.TIPO_ARCHIVO_NOVEDADES){
                encabezado = "Consecutivo,contrato_afiliado,registro_bdua,serial_bdua,tipo_documento,numero_documento,fecha_expedicion_cedula,primer_apellido,segundo_apellido,primer_nombre,segundo_nombre,fecha_nacimiento,genero,estado_civil,origen_afiliado,tipo_beneficiario,parentesco_cotizante,tipo_documento_cf,numero_documento_cf,regimen,fecha_movilidad,categoria_ibc,tipo_cotizante,tipo_documento_aportante,numero_documento_aportante,actividad_economica,arl,afp,ccf,fecha_afiliacion_sgsss,fecha_afiliacion_eps,municipio_afiliacion,municipio_residencia,direccion_residencia,barrio,zona,telefono_fijo,telefono_movil,email,autoriza_envio_sms,autoriza_envio_email,codigo_habilitacion_ips_primaria,grupo_poblacional,victima,etnia,nivel_sisben,puntaje_sisben,ficha_sisben,fecha_sisben,discapacidad,tipo_discapacidad,condicion_discapacidad,fecha_Inicio_discapacidad,fecha_fin_discapacidad,modelo_liquidacion,estado_afiliacion,fecha_novedad,causa_novedad,observacion";
                cantidadCampos = 58;
            }
            
            br = new BufferedReader(new InputStreamReader(copia));

            while ((line = br.readLine()) != null) {
                // validamos el encabezado
                if( i == 0) {
                    if (!encabezado.equals(line)) {
                        mensaje = "*El encabezado del archivo no se encontró o es erróneo";
                        //break;
                    }
                }
                // contar los campos dividos por coma
                 //campos = line.split(",");
                // contarCaracteres 
                //if (campos.length != cantidadCampos) {
                if (contarCaracteres(line, ',') != cantidadCampos) {
                    mensaje = mensaje + "*linea " + (i+1) +  ": la cantidad de campos no corresponde a " + (cantidadCampos+1);
                    //break;
                }
                i++;
            }
            // copiamos la cantidad de registros en el objeto de carga
            bean.getObjeto().setRegistros(i-1);
            bean.getObjeto().setExitosos(0);
            bean.getObjeto().setFallidos(0);
        } catch (IOException  ex) {
            Logger.getLogger(CargaMasivaServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return mensaje;
    }

    private void cargarListaDetalleCarga(CargaMasivaBean bean) {
        try {
            bean.setObjeto(getCargaRemoto().consultar(bean.getObjeto().getId()));
            bean.setListaDetalleCarga(getDetalleCargaRemoto().consultarPorRadicado(bean.getObjeto().getId()));
        } catch (Exception ex) {
            Logger.getLogger(CargaMasivaServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private int contarCaracteres(String cadena, char caracter) {
        int posicion, contador = 0;
        //se busca la primera vez que aparece
        posicion = cadena.indexOf(caracter);
        while (posicion != -1) { //mientras se encuentre el caracter
            contador++;           //se cuenta
            //se sigue buscando a partir de la posición siguiente a la encontrada                                 
            posicion = cadena.indexOf(caracter, posicion + 1);
        }
        return contador;
    }

    private void abortar(CargaMasivaBean bean) {
        try {
            bean.setObjeto(getCargaRemoto().consultar(bean.getObjeto().getId()));
            bean.getObjeto().setEstado(CargaMasivaBean.ESTADO_ABORTADO);
            //2020-07-21 jyperez adicionamos los valores de registros solicitados en el incidente mantis 256
            bean.getObjeto().setExitosos(getCargaRemoto().consultarCantidadRegistrosProcesadosPorEstado(bean.getObjeto().getId(), CargaMasivaBean.ESTADO_DETALLE_CARGA_INGRESADO));
            bean.getObjeto().setFallidos(getCargaRemoto().consultarCantidadRegistrosProcesadosPorEstado(bean.getObjeto().getId(), CargaMasivaBean.ESTADO_DETALLE_CARGA_FALLIDO));            
            //generamos la auditoria para el objeto modificado
            bean.auditoriaModificar(bean.getObjeto());
            bean.getObjeto().setFechaHoraFin(new Date());
            getCargaRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se abortó la carga masiva con éxito. Recuerde esperar unos minutos antes de descargar los resultados, debido a que hay procesos internos que estan finalizando.");
        } catch (Exception ex) {
            Logger.getLogger(CargaMasivaServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
            bean.addError(ex.getMessage());
        }
    }
}
