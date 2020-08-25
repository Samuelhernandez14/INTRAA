/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.funcion.servicio;

import com.saviasaludeps.intrasavia.dominio.reporteador.BaseDatos;
import com.saviasaludeps.intrasavia.integra.funcion.DiagnosticoRemoto;
import com.saviasaludeps.intrasavia.negocio.reporteador.BaseDatosRemoto;
import com.saviasaludeps.intrasavia.web.funcion.bean.DiagnosticoBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Jaime Andres Olarte
 */
public class DiagnosticoServicioImpl extends AccionesBO implements DiagnosticoServicioIface {
    
    private static final int BASE_DATOS_SQL = 4;
    private static final String MENSAJE_ERROR = "error";
    
    private DiagnosticoRemoto getDiagnosticoRemoto() throws Exception {
        return (DiagnosticoRemoto) RemotoEJB.getEJBRemotoExterno("DiagnosticoServicio", DiagnosticoRemoto.class.getName());
    }
    
    private BaseDatosRemoto getBaseDatosRemoto() throws Exception {
        return (BaseDatosRemoto) RemotoEJB.getEJBRemoto("BaseDatosServicio", BaseDatosRemoto.class.getName());
    }

    @Override
    public void Accion(DiagnosticoBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    ver(bean);
                    break;
                case Url.ACCION_CREAR:
                    break;
                case Url.ACCION_GUARDAR:
                    break;
                case Url.ACCION_EDITAR: {
                    try {
                        Pattern pat = Pattern.compile("[0-9]{1,4}[M|A]");
                        Matcher matInf = pat.matcher(bean.getObjeto().getEdadInferior());
                        
                        boolean validado = true;
                        if (!matInf.matches()) {                           
                            bean.addError("El campo edad inferior no contiene un formato valido. 10A(Año) o 10M(Mes)");
                            validado = false;
                        }
                        
                        Matcher matSup = pat.matcher(bean.getObjeto().getEdadSuperior());
                        if (!matSup.matches()) {                           
                            bean.addError("El campo edad superior no contiene un formato valido. 10A(Año) o 10M(Mes)");
                            validado = false;
                        }
                        
                        if (!validado) {
                            return;
                        }
                        
                        BaseDatos baseDatos = getBaseDatosRemoto().consultar(BASE_DATOS_SQL);
                        String mensaje = getDiagnosticoRemoto().editar(bean.getObjeto(), baseDatos);
                        
                        if (mensaje.contains(MENSAJE_ERROR)) {                            
                            bean.addError(mensaje);
                        } else {
                            bean.addMensaje(mensaje);
                        }
                    } catch (Exception ex) {
                        bean.addError("Error al momento de realizar el guardado.");
                        bean.crearLog(ex.getMessage());
                    }
                }
                    break;
                case Url.ACCION_MODIFICAR:
                    break;
                case Url.ACCION_BORRAR:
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
        } else {
            System.err.println("Sesion inactiva");
        }
    }
    
    private void listar(DiagnosticoBean bean) {
        try {
            BaseDatos baseDatos = getBaseDatosRemoto().consultar(BASE_DATOS_SQL);
            bean.setRegistros(getDiagnosticoRemoto().consultarDiagnosticos(bean.getParamConsulta(), baseDatos));
            bean.getParamConsulta().setCantidadRegistros(getDiagnosticoRemoto().contarDiagnosticos(bean.getParamConsulta(), baseDatos));
        } catch (Exception ex) {
            bean.addError("Error al momento de realizar la acción.");
            bean.crearLog(ex.getMessage());
        }
    }   
    

    @Override
    public void cargaInial(DiagnosticoBean bean) {
        
    }
    
    private void ver(DiagnosticoBean bean) {
        try {
           BaseDatos baseDatos = getBaseDatosRemoto().consultar(BASE_DATOS_SQL);
           bean.setMensaje(getDiagnosticoRemoto().consultarByCodigo(bean.getObjeto().getCodigoCIE4(), baseDatos));
        } catch (Exception ex) {
            bean.addError("Error al momento de realizar la acción.");
            bean.crearLog(ex.getMessage());
        }
    }
    
}
