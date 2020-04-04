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
    private static final String MENSAJE_CORRECTO = "SUCCESS";
    private BaseDatos baseDatosSqlServer = null;
    
    private DiagnosticoRemoto getDiagnosticoRemoto() throws Exception {
        return (DiagnosticoRemoto) RemotoEJB.getEJBRemotoExterno("DiagnosticoServicio", DiagnosticoRemoto.class.getName());
    }
    
    private BaseDatosRemoto getBaseDatosRemoto() throws Exception {
        return (BaseDatosRemoto) RemotoEJB.getEJBRemoto("BaseDatosServicio", BaseDatosRemoto.class.getName());
    }

    public BaseDatos getBaseDatosSqlServer() {
        if (baseDatosSqlServer == null) {
            try {
                baseDatosSqlServer = getBaseDatosRemoto().consultar(BASE_DATOS_SQL);
            } catch (Exception ex) {
                Logger.getLogger(DiagnosticoServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return baseDatosSqlServer;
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
                        
                        String mensaje = getDiagnosticoRemoto().editar(bean.getObjeto(), getBaseDatosSqlServer());
                        
                        if (mensaje.equals(MENSAJE_CORRECTO)) {
                            bean.addMensaje("El registro se actualizo correctamente.");
                        } else {
                            bean.addError("Error al intentar actualizar, por favor contacte con el administrador.");
                        }
                    } catch (Exception ex) {
                        Logger.getLogger(DiagnosticoServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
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
            bean.setRegistros(getDiagnosticoRemoto().consultarDiagnosticos(bean.getParamConsulta(), getBaseDatosSqlServer()));
            bean.getParamConsulta().setCantidadRegistros(getDiagnosticoRemoto().contarDiagnosticos(bean.getParamConsulta(), getBaseDatosSqlServer()));
        } catch (Exception ex) {
            Logger.getLogger(DiagnosticoServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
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
            Logger.getLogger(DiagnosticoServicioImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
