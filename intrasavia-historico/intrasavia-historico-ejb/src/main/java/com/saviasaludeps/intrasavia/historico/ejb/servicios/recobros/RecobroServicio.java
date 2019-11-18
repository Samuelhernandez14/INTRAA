/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.historico.ejb.servicios.recobros;

import com.saviasaludeps.intrasavia.dominio.administracion.GnConfiguracionObj;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.ParamConsulta;
import com.saviasaludeps.intrasavia.dominio.historico.AuAnexo4Obj;
import com.saviasaludeps.intrasavia.dominio.historico.HistDescarga;
import com.saviasaludeps.intrasavia.dominio.historico.MaConceptoContable;
import com.saviasaludeps.intrasavia.dominio.historico.ReConciliacionRecobro;
import com.saviasaludeps.intrasavia.dominio.historico.ReConciliacionRecobroDetalle;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.MaConceptosContables;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.GenericoServicio;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.ReConciliacionRecobros;
import com.saviasaludeps.intrasavia.historico.ejb.entidades.ReConciliacionRecobrosDetalles;
import com.saviasaludeps.intrasavia.historico.ejb.servicios.autorizacion.AutorizacionServicio;
import com.saviasaludeps.intrasavia.historico.ejb.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.negocio.administracion.GnConfiguracionObjRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.HistDescargasRemoto;
import com.saviasaludeps.intrasavia.negocio.historico.RecobroRemoto;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.Local;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import javax.persistence.TemporalType;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

/**
 *
 * @author Fabian Coronel
 */
@Stateless
@Remote(RecobroRemoto.class)
@Local(RecobroLocal.class)
public class RecobroServicio extends GenericoServicio implements RecobroLocal, RecobroRemoto {

    @Override
    public int consultarCantidadLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        int cant = 0;
        try {
            String strQuery = "SELECT COUNT(rd) FROM ReConciliacionRecobrosDetalles rd "
                    + "WHERE rd.idReConciliacionRecobro.fecProceso BETWEEN :fh_inicio AND :fh_fin ";
             if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numConciliacion":
                            strQuery += "AND rd.numConciliacion LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "reConciliacionRecobro.razonSocial":
                            strQuery += "AND rd.idReConciliacionRecobro.razonSocial LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numRadica":
                            strQuery += "AND rd.numRadica LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numFactura":
                            strQuery += "AND rd.numFactura LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "reConciliacionRecobro.nomUsuario":
                            strQuery += "AND rd.idReConciliacionRecobro.nomUsuario LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "reConciliacionRecobro.nitIps":
                            strQuery += "AND rd.idReConciliacionRecobro.nitIps LIKE '" + (String) e.getValue() + "%' ";
                            break;
                    }
                }
            }
            cant = (int) (long) getEntityManager().createQuery(strQuery)
                    .setParameter("fh_inicio", ((Date)paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP)
                    .setParameter("fh_fin",((Date)paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP)
                    .getSingleResult();
        } catch (NoResultException e) {
            cant = 0;
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return cant;
    }

    @Override
    public List<ReConciliacionRecobroDetalle> consultarLista(ParamConsulta paramConsulta) throws java.lang.Exception {
        List<ReConciliacionRecobroDetalle> listResult = new ArrayList();
        try {
            String strQuery = "FROM ReConciliacionRecobrosDetalles rd "
                    + "WHERE rd.idReConciliacionRecobro.fecProceso BETWEEN :fh_inicio AND :fh_fin ";
            
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    switch ((String) e.getKey()) {
                        case "numConciliacion":
                            strQuery += "AND rd.numConciliacion LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "reConciliacionRecobro.razonSocial":
                            strQuery += "AND rd.idReConciliacionRecobro.razonSocial LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numRadica":
                            strQuery += "AND rd.numRadica LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "numFactura":
                            strQuery += "AND rd.numFactura LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "reConciliacionRecobro.nomUsuario":
                            strQuery += "AND rd.idReConciliacionRecobro.nomUsuario LIKE '" + (String) e.getValue() + "%' ";
                            break;
                        case "reConciliacionRecobro.nitIps":
                            strQuery += "AND rd.idReConciliacionRecobro.nitIps LIKE '" + (String) e.getValue() + "%' ";
                            break;
                          
                    }
                }
            }
            strQuery += "ORDER BY ";
            if (paramConsulta.getOrden() != null) {
                strQuery += "rd." + paramConsulta.getOrden().replace("reConciliacionRecobro", "idReConciliacionRecobro") + " "
                        + (paramConsulta.isAscendente() ? "ASC" : "DESC");
            } else {
                strQuery += "rd.numConciliacion DESC";
            }
            List<ReConciliacionRecobrosDetalles> list = getEntityManager().createQuery(strQuery)
                    .setFirstResult(paramConsulta.getPrimerRegistro())
                    .setMaxResults(paramConsulta.getRegistrosPagina())
                    .setParameter("fh_inicio", ((Date)paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP)
                    .setParameter("fh_fin", ((Date)paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP)
                    .getResultList();
            for (ReConciliacionRecobrosDetalles conciliacionRecobros : list) {
                conciliacionRecobros.getIdReConciliacionRecobro().toString();
                listResult.add(castEntidadNegocio(conciliacionRecobros));
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return listResult;
    }
    
    @Override
    public ReConciliacionRecobroDetalle consultar(int id) throws java.lang.Exception {
        ReConciliacionRecobroDetalle objRes = null;
        try {
            objRes = castEntidadNegocio((ReConciliacionRecobrosDetalles) getEntityManager().find(ReConciliacionRecobrosDetalles.class, id));
        } catch (NoResultException e) {
            objRes = null;
        } catch (Exception e) {
            Exception(CONSULTAR, e);
        } finally {
            cerrarEntityManager();
        }
        return objRes;
    }
    
    @Override
    public int insertar(ReConciliacionRecobroDetalle obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void actualizar(ReConciliacionRecobroDetalle obj) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public ReConciliacionRecobroDetalle eliminar(int id) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<ReConciliacionRecobroDetalle> consultarTodos(int empresaId) throws java.lang.Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    @Override
    public boolean filtoXconciliacion(ParamConsulta paramConsulta) throws java.lang.Exception {
        boolean res = false;
        List<ReConciliacionRecobroDetalle> listResult = new ArrayList();
        try {
            String strQuery = "";
            if (paramConsulta.getFiltros() != null) {
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    if ("numConciliacion".equals((String) e.getKey())) {
                        strQuery += "FROM ReConciliacionRecobrosDetalles rd "
                                + "WHERE rd.idReConciliacionRecobro.fecProceso BETWEEN :fh_inicio AND :fh_fin AND rd.numConciliacion = '" + (String) e.getValue() + "' ";
                        List<ReConciliacionRecobrosDetalles> list = getEntityManager().createQuery(strQuery)
                                .setFirstResult(paramConsulta.getPrimerRegistro())
                                .setMaxResults(paramConsulta.getRegistrosPagina())
                                .setParameter("fh_inicio", ((Date) paramConsulta.getParametroConsulta1()), TemporalType.TIMESTAMP)
                                .setParameter("fh_fin", ((Date) paramConsulta.getParametroConsulta2()), TemporalType.TIMESTAMP)
                                .getResultList();
                        if (list.size() > 0) {
                            res = true;
                        }
                    }
                }
            }
        } catch (NoResultException e) {
            listResult = new ArrayList();
        } catch (Exception e) {
            Exception(CONSULTAR_TODOS, e);
        } finally {
            cerrarEntityManager();
        }
        return res;
    }
    
    public static ReConciliacionRecobroDetalle castEntidadNegocio(ReConciliacionRecobrosDetalles ent) {
        ReConciliacionRecobroDetalle obj = new ReConciliacionRecobroDetalle();
        obj.setId(ent.getIdReConciliacionRecobroDetalle());
        obj.setNumConciliacion(ent.getNumConciliacion());
        obj.setTipoRecobro(ent.getTipoRecobro());
        obj.setItem(ent.getItem());
        obj.setNumRadica(ent.getNumRadica());
        obj.setNumFactura(ent.getNumFactura());
        obj.setContratoAfil(ent.getContratoAfil());
        obj.setCodConceptoContable(castEntidadNegocio(ent.getIdConceptoContable()));
        obj.setCrefi(ent.getCrefi());
        obj.setValorRecobro(ent.getValorRecobro());
        obj.setValorAPagar(ent.getValorAPagar());
        obj.setValorConcepto(ent.getValorConcepto());
        obj.setGruServicio(ent.getGruServicio());
        obj.setCodServicio(ent.getCodServicio());
        obj.setNomServicio(ent.getNomServicio());
        obj.setFecServicio(ent.getFecServicio());
        obj.setConciliado(ent.getConciliado());
        obj.setEnviadoRecobro(ent.getEnviadoRecobro());
        obj.setNotaDebito(ent.getNotaDebito());
        obj.setObservacion(ent.getObservacion());
        obj.setContratoMunicipio(ent.getContratoMunicipio());
        obj.setReConciliacionRecobro(castEntidadNegocio(ent.getIdReConciliacionRecobro()));
         DecimalFormat formato = new DecimalFormat("###,###.###");
         obj.setValorRecobroFormat("$"+formato.format(ent.getValorRecobro()));
        return obj;
    }
    
    public static ReConciliacionRecobro castEntidadNegocio(ReConciliacionRecobros ent) {
        ReConciliacionRecobro obj = new ReConciliacionRecobro();
        obj.setId(ent.getIdReConciliacionRecobros());
        obj.setNumConciliacion(ent.getNumConciliacion());
        obj.setTipoRecobro(ent.getTipoRecobro());
        obj.setNitIps(ent.getNitIps());
        obj.setRazonSocial(ent.getRazonSocial());
        obj.setFecCorte(ent.getFecCorte());
        obj.setFecProceso(ent.getFecProceso());
        obj.setFecReunion(ent.getFecReunion());
        obj.setHorReunion(ent.getHorReunion());
        obj.setRepresentanteIps(ent.getRepresentanteIps());
        obj.setRepresentanteEps(ent.getRepresentanteEps());
        obj.setMunicipioConciliacion(ent.getMunicipioConciliacion());
        obj.setNomUsuario(ent.getNomUsuario());
        obj.setObservacion(obj.getObservacion());
        return obj;
    }
    
    private static MaConceptoContable castEntidadNegocio(MaConceptosContables ent) {
        MaConceptoContable obj = new MaConceptoContable();
        if(ent != null){
            obj.setId(ent.getIdConceptoContable());
            obj.setNomConceptoContable(ent.getNomConceptoContable());
        }
        return obj;
    }

    public static ReConciliacionRecobrosDetalles castNegocioEntidad(ReConciliacionRecobroDetalle obj) {
        ReConciliacionRecobrosDetalles per = new ReConciliacionRecobrosDetalles();
        per.setIdReConciliacionRecobroDetalle(obj.getId());
        per.setNumConciliacion(obj.getNumConciliacion());
        per.setTipoRecobro(obj.getTipoRecobro());
        per.setItem(obj.getItem());
        per.setNumRadica(obj.getNumRadica());
        per.setNumFactura(obj.getNumFactura());
        per.setContratoAfil(obj.getContratoAfil());
        //per.setIdConceptoContable(obj.getCodConceptoContable());
        per.setCrefi(obj.getCrefi());
        per.setValorRecobro(obj.getValorRecobro());
        per.setValorAPagar(obj.getValorAPagar());
        per.setValorConcepto(obj.getValorConcepto());
        per.setGruServicio(obj.getGruServicio());
        per.setCodServicio(obj.getCodServicio());
        per.setNomServicio(obj.getNomServicio());
        per.setFecServicio(obj.getFecServicio());
        return per;
    }

    @Override
    public void extracion(ParamConsulta paramConsulta) throws java.lang.Exception {
        MiThread miThread = new MiThread(paramConsulta);
    }
    
    public class MiThread extends Thread {

        private ParamConsulta paramConsulta;
        private Thread hilo;

        public MiThread(ParamConsulta paramConsulta) {
            this.paramConsulta = paramConsulta;
            hilo = new Thread(this);
            hilo.setName("hiloPing-" + paramConsulta.getUsuarioId()); // Puedes hacer un 'Profile' por ejemplo con NetBeans y ver como se comporto tu hilo.
            hilo.start();
        }

        public void run() {
            try {
                extracionRun(this.paramConsulta);
            } catch (java.lang.Exception ex) {
                Logger.getLogger(AutorizacionServicio.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    private HistDescargasRemoto getHistDescargasRemoto() throws Exception {
        return (HistDescargasRemoto) RemotoEJB.getEJBRemoto("HistDescargasServicio", HistDescargasRemoto.class.getName());
    }
    
    private GnConfiguracionObjRemoto getGnConfiguracionObjRemoto() throws Exception {
        return (GnConfiguracionObjRemoto) RemotoEJB.getEJBRemoto("ConfiguracionServicio", GnConfiguracionObjRemoto.class.getName());
    }
    
    public void extracionRun(ParamConsulta paramConsulta) throws java.lang.Exception {
        int segmento = 2000;
        int cantidad = consultarCantidadLista(paramConsulta);
        HistDescarga histDescarga = new HistDescarga();
        histDescarga.setUsuariosId(new Usuario(paramConsulta.getUsuarioId()));
        histDescarga.setTipo((int) paramConsulta.getParametroConsulta3());
        histDescarga.setEstado(1);
        histDescarga.setFechaHoraInicio(new Date());
        histDescarga.setResgistrosTotal(cantidad);
        int id = getHistDescargasRemoto().insertar(histDescarga);
        histDescarga.setId(id);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String nombre = "Recobros" + sdf.format(new Date()) + "_.xls";
        GnConfiguracionObj configuracionObj = getGnConfiguracionObjRemoto().consultar(GnConfiguracionObj.RUTA_HISTORICO);
        String ruta = configuracionObj.getValor();
        boolean finalizo = true;
        try {
            paramConsulta.setCantidadRegistros(cantidad);
            int ciclos = cantidad / segmento;
            Workbook wb = new HSSFWorkbook();
            Cell dataConciliación;
            Cell dataRadicado;
            Cell dataFactura;
            Cell dataItem;
            Cell dataCodServicio;
            Cell dataNomServicio;
            Cell dataFechaServicio;
            Cell dataTipoRecobro;
            Cell dataValorRecobro;
            Cell dataNotaDebito;
            Cell dataConceptoContable;
            Cell dataRecobro;
            Cell dataConciliado;
            Cell dataObservaciones;
            for (int i = 0; i <= ciclos; i++) {
                paramConsulta.setPrimerRegistro(segmento * i);
                paramConsulta.setRegistrosPagina(segmento);
                List<ReConciliacionRecobroDetalle> recobroDetalles = consultarLista(paramConsulta);
                int page = i + 1;
                int row = 1;
                Sheet informeSheet = wb.createSheet("Pagina " + page);
                Row headerRow = informeSheet.createRow(0);
                dataConciliación = headerRow.createCell(0);
                dataConciliación.setCellValue("Número conciliación");
                dataRadicado = headerRow.createCell(1);
                dataRadicado.setCellValue("Número radicado");
                dataFactura = headerRow.createCell(2);
                dataFactura.setCellValue("Numero de factura");
                dataItem = headerRow.createCell(3);
                dataItem.setCellValue("Ítem");
                dataCodServicio = headerRow.createCell(4);
                dataCodServicio.setCellValue("Código servicio");
                dataNomServicio = headerRow.createCell(5);
                dataNomServicio.setCellValue("Nombre servicio");
                dataFechaServicio = headerRow.createCell(6);
                dataFechaServicio.setCellValue("Fecha servicio");
                dataTipoRecobro = headerRow.createCell(7);
                dataTipoRecobro.setCellValue("Tipo recobro");
                dataValorRecobro = headerRow.createCell(8);
                dataValorRecobro.setCellValue("Valor recobro");
                dataNotaDebito = headerRow.createCell(9);
                dataNotaDebito.setCellValue("Número nota debito");
                dataConceptoContable = headerRow.createCell(10);
                dataConceptoContable.setCellValue("Concepto contable");
                dataRecobro = headerRow.createCell(11);
                dataRecobro.setCellValue("Enviado a recobro");
                dataConciliado = headerRow.createCell(12);
                dataConciliado.setCellValue("Conciliado");
                dataObservaciones = headerRow.createCell(13);
                dataObservaciones.setCellValue("Observaciones");
                for (ReConciliacionRecobroDetalle ReConciliacionRecobroDetalle : recobroDetalles) {
                    Row dataRow = informeSheet.createRow(row);
                    dataConciliación = dataRow.createCell(0);
                    dataConciliación.setCellValue(ReConciliacionRecobroDetalle.getNumConciliacion());
                    dataRadicado = dataRow.createCell(1);
                    dataRadicado.setCellValue(ReConciliacionRecobroDetalle.getNumRadica());
                    dataFactura = dataRow.createCell(2);
                    dataFactura.setCellValue(ReConciliacionRecobroDetalle.getNumFactura());
                    dataItem = dataRow.createCell(3);
                    dataItem.setCellValue(ReConciliacionRecobroDetalle.getItem());
                    dataCodServicio = dataRow.createCell(4);
                    dataCodServicio.setCellValue(ReConciliacionRecobroDetalle.getCodServicio());
                    dataNomServicio = dataRow.createCell(5);
                    dataNomServicio.setCellValue(ReConciliacionRecobroDetalle.getNomServicio());
                    dataFechaServicio = dataRow.createCell(6);
                    dataFechaServicio.setCellValue(ReConciliacionRecobroDetalle.getFecServicio());
                    dataTipoRecobro = dataRow.createCell(7);
                    dataTipoRecobro.setCellValue(ReConciliacionRecobroDetalle.getTipoRecobro());
                    dataValorRecobro = dataRow.createCell(8);
                    dataValorRecobro.setCellValue(ReConciliacionRecobroDetalle.getValorRecobro().toString());
                    dataNotaDebito = dataRow.createCell(9);
                    dataNotaDebito.setCellValue(ReConciliacionRecobroDetalle.getNotaDebito());
                    dataConceptoContable = dataRow.createCell(10);
                    dataConceptoContable.setCellValue(ReConciliacionRecobroDetalle.getCodConceptoContable().getNomConceptoContable());
                    dataRecobro = dataRow.createCell(11);
                    dataRecobro.setCellValue(ReConciliacionRecobroDetalle.getEnviadoRecobro());
                    dataConciliado = dataRow.createCell(12);
                    dataConciliado.setCellValue(ReConciliacionRecobroDetalle.getConciliado());
                    dataObservaciones = dataRow.createCell(13);
                    dataObservaciones.setCellValue(ReConciliacionRecobroDetalle.getConciliado());
                   
                    row++;
                }
                if (getHistDescargasRemoto().consultar(histDescarga.getId()).getEstado() == 3) {
                    finalizo = false;
                    break;
                }
                histDescarga.setRegistrosProceso(page * segmento);
                getHistDescargasRemoto().actualizar(histDescarga);
            }
            if (finalizo) {
                FileOutputStream fileOut = new FileOutputStream(ruta + nombre);
                wb.write(fileOut);
                fileOut.close();
            }
        } catch (Exception e) {
            histDescarga.setMensaje(e.getMessage());
            histDescarga.setEstado(0);
            getHistDescargasRemoto().actualizar(histDescarga);
        } finally {
            if (finalizo) {
                histDescarga.setEstado(0);
                histDescarga.setRuta(ruta);
                histDescarga.setNombre(nombre);
                histDescarga.setRegistrosProceso(cantidad);
                StringBuilder filtros = new StringBuilder("");
                for (Map.Entry e : paramConsulta.getFiltros().entrySet()) {
                    filtros.append(e.getKey() + ":" + e.getValue() + "|");
                }
                histDescarga.setFiltros(filtros.toString());
                getHistDescargasRemoto().actualizar(histDescarga);
            }
        }
    }
    
    

}
