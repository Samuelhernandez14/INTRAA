/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.tutela.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.tutela.Tutela;
import com.saviasaludeps.intrasavia.web.tutela.servicio.TutelaServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import org.primefaces.context.RequestContext;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.StreamedContent;

/**
 *
 * @author rpalacic (SystemTech Integral)
 */
@ManagedBean
@ViewScoped
public class TutelaBean extends Url {

    private TutelaServicioIface tutelaServicio;
    private Tutela objeto;
    private List<Tutela> registros;
    private LazyDataModel<Tutela> lazyTutela;

    private HashMap<Integer, String> hashEstados;
    private HashMap<Integer, String> hashProcesos;

    public TutelaBean() {
        this.objeto = new Tutela();
        Modulo mod = super.validarModulo(Modulo.ID_TUTELAS);
        if (mod == null) {
            super.redireccionar("/intrasavia/home.faces");
        } else {
            super.setModulo(mod);
            lazyTutela = new LazyDataModel<Tutela>() {

                private List<Tutela> tutelas;

                @Override
                public List<Tutela> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
                    getParamConsulta().setPrimerRegistro(primerRegistro);
                    getParamConsulta().setRegistrosPagina(registrosPagina);
                    getParamConsulta().setOrden(orden);
                    getParamConsulta().setAscendente(SortOrder.ASCENDING.equals(formaOrden));
                    getParamConsulta().setFiltros(filtros);
                    refrescar();
                    tutelas = getRegistros();
                    setRowCount(getParamConsulta().getCantidadRegistros());
                    return tutelas;
                }

                @Override
                public Object getRowKey(Tutela tutela) {
                    return tutela.getId();
                }

                @Override
                public Tutela getRowData(String tutelaId) {
                    Integer id = Integer.valueOf(tutelaId);
                    for (Tutela tutela : tutelas) {
                        if (id.equals(tutela.getId())) {
                            return tutela;
                        }
                    }
                    return null;
                }

            };
        }
    }

    @PostConstruct
    public void postConstruct() {
        getTutelaServicio().cargaInial(this);
        super.setAccion(ACCION_LISTAR);
        crearLog(getObjeto().toString());
    }

    public Tutela getObjeto() {
        return objeto;
    }

    public void setObjeto(Tutela objeto) {
        this.objeto = objeto;
    }

    public List<Tutela> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Tutela> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Tutela> getLazyTutela() {
        return lazyTutela;
    }

    public void setLazyTutela(LazyDataModel<Tutela> lazyTutela) {
        this.lazyTutela = lazyTutela;
    }

    public HashMap<Integer, String> getHashEstados() {
        return hashEstados;
    }

    public String getEstado(Integer key) {
        try {
            return hashEstados.get(key);
        } catch (Exception e) {
            return " -- ";
        }
    }

    public void setHashEstados(HashMap<Integer, String> hashEstados) {
        this.hashEstados = hashEstados;
    }

    public HashMap<Integer, String> getHashProcesos() {
        return hashProcesos;
    }

    public String getProceso(Integer key) {
        try {
            return hashProcesos.get(key);
        } catch (Exception e) {
            return "";
        }
    }

    public void setHashProcesos(HashMap<Integer, String> hashProcesos) {
        this.hashProcesos = hashProcesos;
    }

    public TutelaServicioIface getTutelaServicio() {
        return tutelaServicio;
    }

    public void setTutelaServicio(TutelaServicioIface tutelaServicio) {
        this.tutelaServicio = tutelaServicio;
    }

    public TutelaServicioIface getTutelasServicio() {
        return tutelaServicio;
    }

    public void setTutelasServicio(TutelaServicioIface tutelaServicio) {
        this.tutelaServicio = tutelaServicio;
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getTutelasServicio().Accion(this);
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getTutelasServicio().Accion(this);
        RequestContext.getCurrentInstance().update("frmVer");
        RequestContext.getCurrentInstance().execute("PF('dialogoVer').show()");
        procesoFinal();
    }

    private void procesoFinal() {
        if (!super.isError()) {
            crearLog(getObjeto().toString());
            switch (getAccion()) {
                case Url.ACCION_GUARDAR:
                case Url.ACCION_MODIFICAR:
                case Url.ACCION_BORRAR:
                    RequestContext.getCurrentInstance().update("frmTutelas");
                    break;
                case Url.ACCION_LISTAR:
                    break;
            }
        }
        generarMensajes();
    }

    public void mostrarMensaje(String mensaje) {
        setMensaje(mensaje);
        RequestContext.getCurrentInstance().execute("PF('dlg1').show()");
    }

    private String mensaje;

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public void mostrarPdf(String ruta, String nombre) {
        streamedContent = generarPDF(ruta, nombre);
        RequestContext.getCurrentInstance().execute("PF('dlgPdf').show()");
    }

    public StreamedContent generarPDF(String ruta, String nombre) {
//        StreamedContent streamedContent;
//        FileInputStream fis = null;
//        try {
//            ruta = ruta.replace(" ", "");
        String archivo = ruta + nombre;
//            nombre = "envio_01.pdf";
//        String archivo = "E:\\SERVICIOS\\intersavia\\adjuntos_enviar\\envio_01.pdf";
////        File file = new File(archivo);
////        InputStream is = null;
////        try {
////            is = new FileInputStream(file);
////        } catch (FileNotFoundException e) {
////            e.printStackTrace();
////        }
////        streamedContent = new DefaultStreamedContent(is, "application/pdf", nombre);
//            fis = new FileInputStream(new File(archivo));
//            streamedContent = new DefaultStreamedContent(fis, "application/pdf", nombre);
//        } catch (FileNotFoundException ex) {
//            streamedContent = null;
//        } finally {
//            try {
//                fis.close();
//            } catch (IOException ex) {
//
//            }
//        }
//        return streamedContent;
        return descargarAdjunto(ruta, nombre);
    }

    public StreamedContent descargarAdjunto(String ruta, String nombre) {
        StreamedContent streamedContent2 = null;
        try {
            String archivo = ruta + nombre;
//            archivo = "E:\\SERVICIOS\\intersavia\\adjuntos_enviar\\envio_01.pdf";
            Path path = Paths.get(archivo);
            byte[] bytes = Files.readAllBytes(path);
            InputStream stream = new ByteArrayInputStream(bytes);
            stream.mark(0); //remember to this position!
            streamedContent2 = new DefaultStreamedContent(stream, "application/pdf", nombre);
        } catch (IOException ex) {
            streamedContent2 = null;
        }
        return streamedContent2;
    }

    StreamedContent streamedContent;

    public StreamedContent getStreamedContent() {
        return streamedContent;
    }

    public void setStreamedContent(StreamedContent streamedContent) {
        this.streamedContent = streamedContent;
    }

}
