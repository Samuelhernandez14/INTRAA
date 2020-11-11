/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.especial.servicio;

import com.saviasaludeps.intrasavia.dominio.especial.PeCarga;
import com.saviasaludeps.intrasavia.negocio.especial.PeCargaMasivaRemoto;
import com.saviasaludeps.intrasavia.web.especial.bean.GestionCargaMasivaBean;
import com.saviasaludeps.intrasavia.web.especial.utilidades.CargaMasivaProgramaHilo;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.PropApl;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.Date;
import org.apache.commons.io.IOUtils;

/**
 *
 * @author Jaime Andres Olarte
 */
public class GestionCargaMasivaImpl extends AccionesBO implements GestionCargaMasivaIface {
    
    private PeCargaMasivaRemoto getPeCargaMasivaRemoto() throws Exception {
        return (PeCargaMasivaRemoto) RemotoEJB.getEJBRemoto(("PeCargaMasivaServicio"), PeCargaMasivaRemoto.class.getName());
    }

    @Override
    public void Accion(GestionCargaMasivaBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
//                    ver(bean);
                    break;
                case Url.ACCION_CREAR:
                    crear(bean);
                    break;
                case Url.ACCION_GUARDAR:
                    guardar(bean);
                    break;
                case Url.ACCION_EDITAR:
//                    editar(bean);
                    break;
                case Url.ACCION_MODIFICAR:
//                    modificar(bean);
                    break;
                case Url.ACCION_BORRAR:
//                    borrar(bean);
                    break;
                case Url.ACCION_ADICIONAL_1:
                    descargar(bean);
                    break;
                case Url.ACCION_ADICIONAL_2:
                    abortar(bean);
                    break;
            }
        }
    }

    @Override
    public void cargaInicial(GestionCargaMasivaBean bean) {
        
    }
    
    private void listar(GestionCargaMasivaBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getPeCargaMasivaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getPeCargaMasivaRemoto().consultarLista(bean.getParamConsulta()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void crear(GestionCargaMasivaBean bean) {
         try {
            bean.setObjeto(new PeCarga());           
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private void guardar(GestionCargaMasivaBean bean) {
        try {
            int id = 0;
            int indiceExtension;
            String extension;
            String nombre;
            Date fecha = new Date();
            PropApl propiedades = new PropApl();
            CargaMasivaProgramaHilo cargaMasivaProgramaHilo;
            String ruta = propiedades.get(PropApl.RUTA_ADJUNTOS_GESTIONES_CARGA_MASIVA);
            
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
                bean.getObjeto().setArchivo(nombre + "_" + extension);
                
                // guardamos el estado
                //2020-07-17 jyperez los registros, iniciaran en el estado Procesando, debido a que automáticamente quedan
                // trabajando sobre un hilo
                bean.getObjeto().setEstado(GestionCargaMasivaBean.ESTADO_PROCESANDO);
                // guardamos la fecha
                bean.getObjeto().setFechaHoraInicio(fecha);
                //guardamos el archivo en la ruta
                generarArchivo(bean);
                //generamos la auditoria para el objeto nuevo
                bean.auditoriaGuardar(bean.getObjeto());
                //guardamos el registro en PeCarga
                id = getPeCargaMasivaRemoto().insertar(bean.getObjeto());
                bean.getObjeto().setId(id);
                
                bean.getObjeto().setArchivo(nombre + "_" + id + extension);
                getPeCargaMasivaRemoto().actualizar(bean.getObjeto());
                bean.addMensaje("El archivo " + bean.getObjeto().getNombre() + " se cargó con exito, con número de radicado " + bean.getObjeto().getId());
                // aca se llama al proceso que ejecutará el hilo
                if (id != 0) {
                    cargaMasivaProgramaHilo = new CargaMasivaProgramaHilo(bean.getObjeto());
                    cargaMasivaProgramaHilo.start();
                    //el procesamiento del archivo se realiza en el hilo, y se actualiza solo.
                }
            } else {
                bean.addError("Error en formato del archivo: " + mensaje);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }
    
    private boolean generarArchivo(GestionCargaMasivaBean bean) throws Exception {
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
            } catch (IOException e) {
                bean.addError(e.getMessage());
            }
        }

        return esArchivoGuardado;
    }
    
    
    private String validarArchivo(GestionCargaMasivaBean bean) {
        int i = 0;
        String mensaje = "";
        String encabezado = "consecutivo,tipo_documento,numero_documento,primer_apellido,segundo_apellido,primer_nombre,segundo_nombre,fecha_nacimiento,numero_telefono,numero_celular,programa,dx_principal,dx_2,dx_3,fecha_diagnostico,region_corporal,medio_diagnostico,estado_programa,causa_estado,fecha_ingreso,fecha_egreso,codigo_hibilitacion_ips";
        int cantidadCampos = 21;
        InputStream aux;
        BufferedReader br;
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
            
            br = new BufferedReader(new InputStreamReader(copia));

            while ((line = br.readLine()) != null) {
                // validamos el encabezado
                if( i == 0) {
                    if (!encabezado.equals(line)) {
                        mensaje = "*El encabezado del archivo no se encontró o es erróneo";
                        //break;
                    }
                }
                if (contarCaracteres(line, ',') != cantidadCampos) {
                    mensaje = mensaje + "*linea " + (i+1) +  ": la cantidad de campos no corresponde a " + (cantidadCampos+1);
                }
                i++;
            }
            // copiamos la cantidad de registros en el objeto de carga
            bean.getObjeto().setRegistros(i-1);
            bean.getObjeto().setExitosos(0);
            bean.getObjeto().setFallidos(0);
        } catch (IOException  e) {
            bean.addError(e.getMessage());
        }
        return mensaje;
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
    
    
    private void abortar(GestionCargaMasivaBean bean) {
        try {
            bean.setObjeto(getPeCargaMasivaRemoto().consultar(bean.getObjeto().getId()));
            bean.getObjeto().setEstado(GestionCargaMasivaBean.ESTADO_ABORTADO);
            bean.getObjeto().setFechaHoraFin(new Date());
            getPeCargaMasivaRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se abortó la carga masiva con éxito. Recuerde esperar unos minutos antes de descargar los resultados, debido a que hay procesos internos que están finalizando.");
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }
    
    private void descargar(GestionCargaMasivaBean bean) {
        try {
            bean.setObjeto(getPeCargaMasivaRemoto().consultar(bean.getObjeto().getId()));
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }
    
}
