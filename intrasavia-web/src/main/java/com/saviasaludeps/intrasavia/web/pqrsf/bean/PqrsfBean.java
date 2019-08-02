/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.pqrsf.bean;

import com.saviasaludeps.intrasavia.dominio.administracion.Modulo;
import com.saviasaludeps.intrasavia.dominio.pqrsf.Pqrsf;
import com.saviasaludeps.intrasavia.web.pqrsf.servicio.PqrsfServicioIface;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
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
public class PqrsfBean extends Url {

    private PqrsfServicioIface tutelaServicio;
    private Pqrsf objeto;
    private List<Pqrsf> registros;
    private LazyDataModel<Pqrsf> lazyPqrsf;

    public PqrsfBean() {
        this.objeto = new Pqrsf();
        Modulo mod = super.validarModulo(Modulo.ID_PQRSF);
        if (mod == null) {
            super.redireccionar("/system/home.faces");
        } else {
            super.setModulo(mod);
            lazyPqrsf = new LazyDataModel<Pqrsf>() {

                private List<Pqrsf> tutelas;

                @Override
                public List<Pqrsf> load(int primerRegistro, int registrosPagina, String orden, SortOrder formaOrden, Map<String, Object> filtros) {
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
                public Object getRowKey(Pqrsf tutela) {
                    return tutela.getId();
                }

                @Override
                public Pqrsf getRowData(String tutelaId) {
                    Integer id = Integer.valueOf(tutelaId);
                    for (Pqrsf tutela : tutelas) {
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
        getPqrsfServicio().cargaInial(this);
    }

    public Pqrsf getObjeto() {
        return objeto;
    }

    public void setObjeto(Pqrsf objeto) {
        this.objeto = objeto;
    }

    public List<Pqrsf> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Pqrsf> registros) {
        this.registros = registros;
    }

    public LazyDataModel<Pqrsf> getLazyPqrsf() {
        return lazyPqrsf;
    }

    public void setLazyPqrsf(LazyDataModel<Pqrsf> lazyPqrsf) {
        this.lazyPqrsf = lazyPqrsf;
    }

    public PqrsfServicioIface getPqrsfServicio() {
        return tutelaServicio;
    }

    public void setPqrsfServicio(PqrsfServicioIface tutelaServicio) {
        this.tutelaServicio = tutelaServicio;
    }

    public PqrsfServicioIface getPqrsfsServicio() {
        return tutelaServicio;
    }

    public void setPqrsfsServicio(PqrsfServicioIface tutelaServicio) {
        this.tutelaServicio = tutelaServicio;
    }

    public void refrescar() {
        super.setAccion(Url.ACCION_LISTAR);
        getPqrsfsServicio().Accion(this);
    }

    public void ver(int _id) {
        getObjeto().setId(_id);
        super.setAccion(ACCION_VER);
        getPqrsfsServicio().Accion(this);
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
                    RequestContext.getCurrentInstance().update("frmPqrsf");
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
