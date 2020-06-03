/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.aseguramiento.utilidades;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.CargaRemoto;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import java.util.List;

/**
 *
 * @author rpalacios
 */
public class CargaMasivaHilo extends Thread {

    public static final int CARGA_AFILIADOS = 0;
    public static final int CARGA_NOVEDADES = 1;

    private final int tipoCarga;
    private List<AsegAfiliado> listaCarga;
    private AsegAfiliado objetoAnterior;
    private AfiliadoValidacion validacion;

    public CargaMasivaHilo(int tipoCarga, List<AsegAfiliado> listaCarga, AsegAfiliado objetoAnterior) {
        this.tipoCarga = tipoCarga;
        this.listaCarga = listaCarga;
        this.objetoAnterior = objetoAnterior;
        validacion = new AfiliadoValidacion();
        try {
            //Cargar
            validacion.setHashCausaNovedad(getMaestroRemoto().consultarHashPorTipo(Maestro.TIPO_DOCUMENTO));
            validacion.setHashEstadosAfiliacion(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_ESTADO_AFILIACION));
            validacion.setHashGrupoPoblacional(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_GRUPO_POBLACIONAL));
            validacion.setHashOrigenAfiliado(getMaestroRemoto().consultarHashPorTipo(Maestro.ASEG_ORIGEN_AFILIADO));
            validacion.setHashTiposDocumento(getMaestroRemoto().consultarHashPorTipo(Maestro.TIPO_DOCUMENTO));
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
        for (AsegAfiliado objeto : listaCarga) {
            try {
                validacion.validarCreacion(objeto);
                if (validacion.isError()) {
                    throw new Exception(validacion.getErroresStr());
                }
                getAfiliadoRemoto().insertar(objeto);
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

}
