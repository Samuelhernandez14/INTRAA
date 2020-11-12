/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.web.especial.servicio;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.especial.PeAdjunto;
import com.saviasaludeps.intrasavia.dominio.especial.PeAfiliadosPrograma;
import com.saviasaludeps.intrasavia.dominio.especial.PeGestion;
import com.saviasaludeps.intrasavia.dominio.especial.PeIpsPrograma;
import com.saviasaludeps.intrasavia.dominio.especial.PePrograma;
import com.saviasaludeps.intrasavia.dominio.especial.PeUsuariosPrograma;
import com.saviasaludeps.intrasavia.negocio.administracion.MaestroRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.UbicacionRemoto;
import com.saviasaludeps.intrasavia.negocio.administracion.UsuarioRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.AfiliadoRemoto;
import com.saviasaludeps.intrasavia.negocio.aseguramiento.PrestadoresRemoto;
import com.saviasaludeps.intrasavia.negocio.especial.PeAdjuntoProgramaRemoto;
import com.saviasaludeps.intrasavia.negocio.especial.PeAfiliadosProgramaRemoto;
import com.saviasaludeps.intrasavia.negocio.especial.PeGestionProgramaRemoto;
import com.saviasaludeps.intrasavia.negocio.especial.PeIpsProgramaRemoto;
import com.saviasaludeps.intrasavia.negocio.especial.PeProgramaRemoto;
import com.saviasaludeps.intrasavia.negocio.especial.PeUsuariosProgramaRemoto;
import com.saviasaludeps.intrasavia.web.especial.bean.GestionAfiliadosPEBean;
import com.saviasaludeps.intrasavia.web.utilidades.AccionesBO;
import com.saviasaludeps.intrasavia.web.utilidades.PropApl;
import com.saviasaludeps.intrasavia.web.utilidades.RemotoEJB;
import com.saviasaludeps.intrasavia.web.utilidades.Url;
import com.saviasaludeps.intrasavia.web.utilidades.Util;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import org.apache.commons.io.IOUtils;

/**
 *
 * @author Jaime Andres Olarte
 */
public class GestionAfiliadosPEServicioImpl extends AccionesBO implements GestionAfiliadosPEServicioIface {

    private PeAfiliadosProgramaRemoto getPeAfiliadosProgramaRemoto() throws Exception {
        return (PeAfiliadosProgramaRemoto) RemotoEJB.getEJBRemoto("PeAfiliadosProgramaServicio", PeAfiliadosProgramaRemoto.class.getName());
    }

    private AfiliadoRemoto getAfiliadoRemoto() throws Exception {
        Object object = RemotoEJB.getEJBRemoto("AfiliadoServicio", AfiliadoRemoto.class.getName());
        return (AfiliadoRemoto) object;
    }

    private MaestroRemoto getMaestroRemoto() throws Exception {
        return (MaestroRemoto) RemotoEJB.getEJBRemoto("MaestroServicio", MaestroRemoto.class.getName());
    }

    private PeProgramaRemoto getPeProgramaRemoto() throws Exception {
        return (PeProgramaRemoto) RemotoEJB.getEJBRemoto("PeProgramaServicio", PeProgramaRemoto.class.getName());
    }

    private UsuarioRemoto getUsuarioRemoto() throws Exception {
        return (UsuarioRemoto) RemotoEJB.getEJBRemoto("UsuarioServicio", UsuarioRemoto.class.getName());
    }

    private UbicacionRemoto getUbicacionRemoto() throws Exception {
        return (UbicacionRemoto) RemotoEJB.getEJBRemoto("UbicacionServicio", UbicacionRemoto.class.getName());
    }

    private PeGestionProgramaRemoto getGestionProgramaRemoto() throws Exception {
        return (PeGestionProgramaRemoto) RemotoEJB.getEJBRemoto("PeGestionProgramaServicio", PeGestionProgramaRemoto.class.getName());
    }

    private PeAdjuntoProgramaRemoto getPeAdjuntoProgramaRemoto() throws Exception {
        return (PeAdjuntoProgramaRemoto) RemotoEJB.getEJBRemoto("PeAdjuntoProgramaServicio", PeAdjuntoProgramaRemoto.class.getName());
    }

    private PeUsuariosProgramaRemoto getPeUsuariosProgramaRemoto() throws Exception {
        return (PeUsuariosProgramaRemoto) RemotoEJB.getEJBRemoto("PeUsuariosProgramaServicio", PeUsuariosProgramaRemoto.class.getName());
    }

    private PeIpsProgramaRemoto getPeIpsProgramaRemoto() throws Exception {
        return (PeIpsProgramaRemoto) RemotoEJB.getEJBRemoto("PeIpsProgramaServicio", PeIpsProgramaRemoto.class.getName());
    }
    
    private PrestadoresRemoto getPrestadoresRemoto() throws Exception {
        return (PrestadoresRemoto) RemotoEJB.getEJBRemoto("PrestadoresServicio", PrestadoresRemoto.class.getName());
    }

    @Override
    public void Accion(GestionAfiliadosPEBean bean) {
        if (super.ValidarSesion(bean)) {
            switch (bean.getAccion()) {
                case Url.ACCION_LISTAR:
                    listar(bean);
                    break;
                case Url.ACCION_VER:
                    ver(bean);
                    break;
                case Url.ACCION_CREAR:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_VER:
                            consultarAfiliado(bean);
                            break;
                        case Url.ACCION_LISTAR:
                            consultarResponsablesPrograma(bean);
                            consultarCntPrestadoresPrograma(bean);
                            break;
                        case Url.ACCION_CREAR:
                            crear(bean);
                            break;
                    }

                    break;
                case Url.ACCION_GUARDAR:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_CREAR:
                            validarAfiliadoPrograma(bean);
                            break;
                        case Url.ACCION_GUARDAR:
                            guardar(bean);
                            break;
                    }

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
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_CREAR:
                            crearAdjunto(bean);
                            break;
                        case Url.ACCION_GUARDAR:
                            guardarAdjunto(bean);
                            break;
                    }
                    break;
                case Url.ACCION_ADICIONAL_2:
                    switch (bean.getDoAccion()) {
                        case Url.ACCION_CREAR:
                            crearGestion(bean);
                            break;
                        case Url.ACCION_GUARDAR:
                            guardarGestion(bean);
                            break;
                    }
                    break;
            }
        }
    }

    @Override
    public void cargaInicial(GestionAfiliadosPEBean bean) {
        try {
            //Maestro Tipo Documento
            bean.setListaTiposDocumento(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_TIPO_DOCUMENTO));
            bean.setHashTiposDocumento(new HashMap());
            for (Maestro m : bean.getListaTiposDocumento()) {
                bean.getHashTiposDocumento().put(m.getId(), m);
            }

            //Maestro Sexo(Genero)
            bean.setListaTiposGenero(getMaestroRemoto().consultarPorTipo(Maestro.GN_SEXO));
            bean.setHashTiposGenero(new HashMap());
            for (Maestro m : bean.getListaTiposGenero()) {
                bean.getHashTiposGenero().put(m.getId(), m);
            }

            //Maestro Estado afiliación
            bean.setListaEstadosAfiliacion(getMaestroRemoto().consultarPorTipo(Maestro.ASEG_ESTADO_AFILIACION));
            bean.setHashEstadosAfiliacion(new HashMap());
            for (Maestro m : bean.getListaEstadosAfiliacion()) {
                bean.getHashEstadosAfiliacion().put(m.getId(), m);
            }

            //Maestro Diagnostico
            bean.setListaDiagnostico(getMaestroRemoto().consultarPorTipo(Maestro.PE_DIAGNOSTICO));
            bean.setHashDiagnostico(new HashMap());
            for (Maestro m : bean.getListaDiagnostico()) {
                bean.getHashDiagnostico().put(m.getId(), m);
            }

            //Maestro Region corporal
            bean.setListaRegionCorporal(getMaestroRemoto().consultarPorTipo(Maestro.PE_REGION_CORPORAL));
            bean.setHashRegionCorporal(new HashMap());
            for (Maestro m : bean.getListaRegionCorporal()) {
                bean.getHashRegionCorporal().put(m.getId(), m);
            }

            //Maestro Medio Diagnostico
            bean.setListaMedioDiagnostico(getMaestroRemoto().consultarPorTipo(Maestro.PE_MEDIO_DIAGNOSTICO));
            bean.setHashMedioDiagnostico(new HashMap());
            for (Maestro m : bean.getListaMedioDiagnostico()) {
                bean.getHashMedioDiagnostico().put(m.getId(), m);
            }

            //Programa Especiales
            bean.setListaPePrograma(getPeProgramaRemoto().consultarTodos());
            bean.setHashPePrograma(new HashMap<>());
            for (PePrograma pePrograma : bean.getListaPePrograma()) {
                bean.getHashPePrograma().put(pePrograma.getId(), pePrograma);
            }

            //Ubicacion
            bean.setHashUbicacion(getUbicacionRemoto().consultarMunicipiosAseg());
            bean.getObjeto().setPePrograma(new PePrograma());

            //Causas Activo
            bean.setListCausasActivo(getMaestroRemoto().consultarPorTipo(Maestro.PE_CAUSA_ESTADO_ACTIVO));
            bean.setHashCausasActivo(new HashMap<>());
            for (Maestro m : bean.getListCausasActivo()) {
                bean.getHashCausasActivo().put(m.getId(), m);
            }

            //Causas InActivo
            bean.setListCausasInactivo(getMaestroRemoto().consultarPorTipo(Maestro.PE_CAUSA_ESTADO_INACTIVO));
            bean.setHashCausasInActivo(new HashMap<>());
            for (Maestro m : bean.getListCausasInactivo()) {
                bean.getHashCausasInActivo().put(m.getId(), m);
            }
            
            //Usuarios por programa
            bean.setListResponsablesProg(getPeUsuariosProgramaRemoto().consultarTodos());
            for (PeUsuariosPrograma peUsuariosPrograma : bean.getListResponsablesProg()) {
                peUsuariosPrograma.setUsuariosId(getUsuarioRemoto().consultar(peUsuariosPrograma.getUsuariosId().getId()));
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void consultarResponsablesPrograma(GestionAfiliadosPEBean bean) {
        List<PeUsuariosPrograma> listResponsablesPrograma = new ArrayList<>();
        try {
            listResponsablesPrograma = getPeUsuariosProgramaRemoto().consultarPorProgramaActivo(bean.getObjeto().getPePrograma().getId());
            for (PeUsuariosPrograma peUsuariosPrograma : listResponsablesPrograma) {
                peUsuariosPrograma.setUsuariosId(getUsuarioRemoto().consultar(peUsuariosPrograma.getUsuariosId().getId()));
            }

            bean.setListResponsablesProg(listResponsablesPrograma);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }

    }

    private void consultarCntPrestadoresPrograma(GestionAfiliadosPEBean bean) {
        try {
            List<PeIpsPrograma> listIpsProgramas = getPeIpsProgramaRemoto().consultarPorProgramaActivo(bean.getObjeto().getPePrograma().getId());
            
            for (PeIpsPrograma ipsPrograma : listIpsProgramas) {
                ipsPrograma.setCntPrestadorSedesId(getPrestadoresRemoto().consultarSedePorId(ipsPrograma.getCntPrestadorSedesId().getId()));
            }
            
            bean.setListPrestadorSede(listIpsProgramas);

        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void consultarAfiliado(GestionAfiliadosPEBean bean) {
        try {
            bean.getObjeto().setAsegAfiliado(getAfiliadoRemoto().consultar(bean.getObjeto().getAsegAfiliado().getMaeTipoDocumento(), bean.getObjeto().getAsegAfiliado().getNumeroDocumento()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void ver(GestionAfiliadosPEBean bean) {
        try {
            bean.setObjeto(getPeAfiliadosProgramaRemoto().consultar(bean.getObjeto().getId()));
            if (bean.getObjeto() != null) {
                bean.getObjeto().setAsegAfiliado(getAfiliadoRemoto().consultar(bean.getObjeto().getAsegAfiliado().getId()));
                bean.getObjeto().setPePrograma(getPeProgramaRemoto().consultar(bean.getObjeto().getPePrograma().getId()));
                bean.getObjeto().getPePrograma().setUsuariosId(getUsuarioRemoto().consultar(bean.getObjeto().getPePrograma().getUsuariosId().getId()));
                bean.getObjeto().getAsegAfiliado().setAfiliacionUbicacion(getUbicacionRemoto().consultarPorId(bean.getObjeto().getAsegAfiliado().getAfiliacionUbicacion().getId()));
                bean.getObjeto().setCntPrestadorSede(getPrestadoresRemoto().consultarSedePorId(bean.getObjeto().getCntPrestadorSede().getId()));
                bean.getObjeto().setUsuario(getUsuarioRemoto().consultar(bean.getObjeto().getUsuario().getId()));
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crear(GestionAfiliadosPEBean bean) {
        try {
            bean.setObjeto(new PeAfiliadosPrograma());
            bean.getObjeto().setAsegAfiliado(new AsegAfiliado());
            bean.getObjeto().setPePrograma(new PePrograma());
            bean.getObjeto().setUsuario(new Usuario());
            bean.getObjeto().setCntPrestadorSede(new CntPrestadorSede());
            bean.getObjeto().setActivo(Boolean.TRUE);
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void listar(GestionAfiliadosPEBean bean) {
        try {
            bean.getParamConsulta().setCantidadRegistros(getPeAfiliadosProgramaRemoto().consultarCantidadLista(bean.getParamConsulta()));
            bean.setRegistros(getPeAfiliadosProgramaRemoto().consultarLista(bean.getParamConsulta()));
            for (PeAfiliadosPrograma registro : bean.getRegistros()) {
                registro.setAsegAfiliado(getAfiliadoRemoto().consultar(registro.getAsegAfiliado().getId()));
                registro.setPePrograma(getPeProgramaRemoto().consultar(registro.getPePrograma().getId()));
                registro.getPePrograma().setUsuariosId(getUsuarioRemoto().consultar(registro.getPePrograma().getUsuariosId().getId()));
                registro.getAsegAfiliado().setAfiliacionUbicacion(getUbicacionRemoto().consultarPorId(registro.getAsegAfiliado().getAfiliacionUbicacion().getId()));
                registro.setMaeDxPrincipal(getMaestroRemoto().consultar(registro.getMaeDxPrincipalId()));
                if (registro.getUsuario() != null) {
                    registro.setUsuario(getUsuarioRemoto().consultar(registro.getUsuario().getId()));
                }
                if (registro.getMaeDx2Id() != null) {
                    registro.setMaeDx2(getMaestroRemoto().consultar(registro.getMaeDx2Id()));
                }
                if (registro.getMaeDx3Id() != null) {
                    registro.setMaeDx3(getMaestroRemoto().consultar(registro.getMaeDx3Id()));
                }
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void validarAfiliadoPrograma(GestionAfiliadosPEBean bean) {
        try {
            if (bean.getObjeto().getAsegAfiliado() == null || bean.getObjeto().getAsegAfiliado().getPrimerNombre() == null || bean.getObjeto().getAsegAfiliado().getPrimerNombre().trim().isEmpty()) {
                bean.addError("Debe seleccionar un afiliado");
                return;
            }

            List<PeAfiliadosPrograma> listAfiliadoProgramas = getPeAfiliadosProgramaRemoto().consultarAfiliados(bean.getObjeto().getAsegAfiliado().getId());

            boolean validaPrograma = true;

            for (PeAfiliadosPrograma afiliadoPrograma : listAfiliadoProgramas) {
                if (afiliadoPrograma.getPePrograma().getId().intValue() == bean.getObjeto().getPePrograma().getId().intValue()) {
                    if (afiliadoPrograma.getFechaFinPrograma() != null && afiliadoPrograma.getFechaFinPrograma().before(bean.getFechaHoy())) {
                        validaPrograma = false;
                        bean.setMensajeConfirma("El afiliado tiene una matrícula finalizada para este programa.");
                    } else {
                        if (afiliadoPrograma.getActivo()) {
                            validaPrograma = false;
                            bean.setMensajeConfirma("El afiliado ya tiene una matrícula para este programa.");
                        } else {
                            validaPrograma = false;
                            bean.setMensajeConfirma("El afiliado tiene una matrícula inactiva para este programa.");
                        }
                    }
                }
            }

            if (validaPrograma) {
                bean.guardar();
            } else {
                return;
            }
        } catch (Exception ex) {
            bean.addError(ex.getMessage());
        }
    }

    private void guardar(GestionAfiliadosPEBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjeto());
            bean.getObjeto().setMaeDxPrincipalId(bean.getObjeto().getMaeDxPrincipal().getId());
            if (bean.getObjeto().getMaeDx2() != null) {
                bean.getObjeto().setMaeDx2Id(bean.getObjeto().getMaeDx2().getId());
            }

            if (bean.getObjeto().getMaeDx3() != null) {
                bean.getObjeto().setMaeDx3Id(bean.getObjeto().getMaeDx3().getId());
            }

            if (bean.getObjeto().getMaeRegionCorporal() != null) {
                bean.getObjeto().setMaeRegionCorporalId(bean.getObjeto().getMaeRegionCorporal().getId());
            }

            if (bean.getObjeto().getMaeMedioDx() != null) {
                bean.getObjeto().setMaeMedioDxId(bean.getObjeto().getMaeMedioDx().getId());
            }
            bean.getObjeto().setId(getPeAfiliadosProgramaRemoto().insertar(bean.getObjeto()));
            bean.addMensaje("Se creo un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void editar(GestionAfiliadosPEBean bean) {
        try {
            bean.setObjeto(getPeAfiliadosProgramaRemoto().consultar(bean.getObjeto().getId()));
            if (bean.getObjeto() != null) {
                bean.getObjeto().setAsegAfiliado(getAfiliadoRemoto().consultar(bean.getObjeto().getAsegAfiliado().getId()));
                bean.getObjeto().setPePrograma(getPeProgramaRemoto().consultar(bean.getObjeto().getPePrograma().getId()));
                bean.getObjeto().getPePrograma().setUsuariosId(getUsuarioRemoto().consultar(bean.getObjeto().getPePrograma().getUsuariosId().getId()));
                bean.getObjeto().getAsegAfiliado().setAfiliacionUbicacion(getUbicacionRemoto().consultarPorId(bean.getObjeto().getAsegAfiliado().getAfiliacionUbicacion().getId()));
                bean.getObjeto().setMaeDxPrincipal(new Maestro(bean.getObjeto().getMaeDxPrincipalId()));
                if (bean.getObjeto().getUsuario() != null) {
                    bean.getObjeto().setUsuario(getUsuarioRemoto().consultar(bean.getObjeto().getUsuario().getId()));
                } else {
                    bean.getObjeto().setUsuario(new Usuario());
                }
                if (bean.getObjeto().getMaeDx2Id() != null) {
                    bean.getObjeto().setMaeDx2(new Maestro(bean.getObjeto().getMaeDx2Id()));
                }

                if (bean.getObjeto().getMaeDx3Id() != null) {
                    bean.getObjeto().setMaeDx3(new Maestro(bean.getObjeto().getMaeDx3Id()));
                }

                if (bean.getObjeto().getMaeRegionCorporalId() != null) {
                    bean.getObjeto().setMaeRegionCorporal(new Maestro(bean.getObjeto().getMaeRegionCorporalId()));
                }

                if (bean.getObjeto().getMaeMedioDxId() != null) {
                    bean.getObjeto().setMaeMedioDx(new Maestro(bean.getObjeto().getMaeMedioDxId()));
                }
                consultarResponsablesPrograma(bean);
                consultarCntPrestadoresPrograma(bean);
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void modificar(GestionAfiliadosPEBean bean) {
        try {
            bean.auditoriaModificar(bean.getObjeto());
            bean.getObjeto().setMaeDxPrincipalId(bean.getObjeto().getMaeDxPrincipal().getId());
            if (bean.getObjeto().getMaeDx2() != null) {
                bean.getObjeto().setMaeDx2Id(bean.getObjeto().getMaeDx2().getId());
            }

            if (bean.getObjeto().getMaeDx3() != null) {
                bean.getObjeto().setMaeDx3Id(bean.getObjeto().getMaeDx3().getId());
            }

            if (bean.getObjeto().getMaeRegionCorporal() != null) {
                bean.getObjeto().setMaeRegionCorporalId(bean.getObjeto().getMaeRegionCorporal().getId());
            }

            if (bean.getObjeto().getMaeMedioDx() != null) {
                bean.getObjeto().setMaeMedioDxId(bean.getObjeto().getMaeMedioDx().getId());
            }
            getPeAfiliadosProgramaRemoto().actualizar(bean.getObjeto());
            bean.addMensaje("Se modifico un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void borrar(GestionAfiliadosPEBean bean) {
        try {
            bean.setObjeto(getPeAfiliadosProgramaRemoto().eliminar(bean.getObjeto().getId()));
            bean.addMensaje("Se eliminó un registro de manera exitosa");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void crearAdjunto(GestionAfiliadosPEBean bean) {
        try {
            bean.getObjeto().setListPeAdjunto(getPeAdjuntoProgramaRemoto().consultarPorIdAfiliadoPrograma(bean.getObjeto().getId()));
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardarAdjunto(GestionAfiliadosPEBean bean) {
        try {
            String ruta = PropApl.getInstance().get(PropApl.RUTA_MANUALES_AYUDA);

            if (ruta == null || ruta.isEmpty()) {
                bean.addError("No esta configurada la ruta para los manuales del sistema");
            }

            if (bean.getPeAdjuntos().isEmpty()) {
                bean.addError("No hay adjuntos para guardar");
                return;
            }

            //Generar nombre del archivo
            SimpleDateFormat sdf = new SimpleDateFormat("YYYYMMddHHmmssSSS");
            StringBuilder nombreArchivo = new StringBuilder();

            bean.auditoriaGuardar(bean.getObjectoAdjunto());
            bean.getObjectoAdjunto().setPeAfiliadosId(new PeAfiliadosPrograma(bean.getObjeto().getId()));

            PeGestion peGestion = new PeGestion();
            peGestion.setPeAfiliadosProgramasId(new PeAfiliadosPrograma(bean.getObjeto().getId()));
            peGestion.setUsuariosId(new Usuario(bean.getConexion().getUsuario().getId()));
            peGestion.setTipo(1); // OJO quemado mientras tanto

            String tipoAdjunto = "";
            for (PeAdjunto peAdjunto : bean.getPeAdjuntos()) {
                nombreArchivo = new StringBuilder();
                if (PeAdjunto.DOCUMENTO_IDENTIDAD == peAdjunto.getMaeTipoArchivoId()) {
                    nombreArchivo
                            .append("DOCUMENTOIDENTIDAD");
                    tipoAdjunto = "DOCUMENTOIDENTIDAD";
                } else if (PeAdjunto.EXAMEN_LABORATORIO == peAdjunto.getMaeTipoArchivoId()) {
                    nombreArchivo
                            .append("EXAMENESLABORATIO");
                    tipoAdjunto = "EXAMENESLABORATIO";
                } else if (PeAdjunto.HISTORIA_CLINICA == peAdjunto.getMaeTipoArchivoId()) {
                    nombreArchivo
                            .append("HISTORIACLINICA");
                    tipoAdjunto = "HISTORIACLINICA";
                } else if (PeAdjunto.EXAMEN_CONFIRMA_PATOLOGIA == peAdjunto.getMaeTipoArchivoId()) {
                    nombreArchivo
                            .append("EXAMENCONFIRMAPATOLOGIA");
                    tipoAdjunto = "EXAMENCONFIRMAPATOLOGIA";
                }

                nombreArchivo
                        .append("_")
                        .append(bean.getObjeto().getAsegAfiliado().getNumeroDocumento())
                        .append("_")
                        .append(sdf.format(new Date()));
                nombreArchivo = new StringBuilder(Util.reemplazarCaracteresEspeciales(nombreArchivo.toString()));

                bean.auditoriaGuardar(peAdjunto);
                bean.auditoriaGuardar(peGestion);
                peAdjunto.setPeAfiliadosId(new PeAfiliadosPrograma(bean.getObjeto().getId()));
                peAdjunto.setNombre(nombreArchivo.toString());
                peAdjunto.setRuta(ruta);
                peAdjunto.setArchivo(nombreArchivo.append(".").append(peAdjunto.getExtensión()).toString());

                File archivo = new File(ruta, peAdjunto.getArchivo());
                OutputStream destino = new FileOutputStream(archivo);
                IOUtils.copy(peAdjunto.getAdjuntoStream(), destino);
                IOUtils.closeQuietly(peAdjunto.getAdjuntoStream());
                IOUtils.closeQuietly(destino);

                peGestion.setDescripcion("Se adjunta el archivo de tipo " + tipoAdjunto + " con el nombre " + peAdjunto.getNombre() + "." + peAdjunto.getExtensión());
                peAdjunto.setPeGestionesId(new PeGestion(getGestionProgramaRemoto().insertar(peGestion)));
                peAdjunto.setId(getPeAdjuntoProgramaRemoto().insertar(peAdjunto));
            }
            bean.getObjeto().setListPeAdjunto(getPeAdjuntoProgramaRemoto().consultarPorIdAfiliadoPrograma(bean.getObjeto().getId()));
            bean.addMensaje("El registro se creo correctamente");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    private void guardarGestion(GestionAfiliadosPEBean bean) {
        try {
            bean.auditoriaGuardar(bean.getObjetoGestion());
            bean.getObjetoGestion().setPeAfiliadosProgramasId(new PeAfiliadosPrograma(bean.getObjeto().getId()));
            bean.getObjetoGestion().setUsuariosId(new Usuario(bean.getConexion().getUsuario().getId()));
            bean.getObjetoGestion().setId(getGestionProgramaRemoto().insertar(bean.getObjetoGestion()));
            bean.getObjeto().setListPeGestion(getGestionProgramaRemoto().consultarPorIdAfiliadoPrograma(bean.getObjeto().getId()));
            for (PeGestion peGestion : bean.getObjeto().getListPeGestion()) {
                peGestion.setUsuariosId(getUsuarioRemoto().consultar(peGestion.getUsuariosId().getId()));
            }
            bean.addMensaje("El registro se creo correctamente");
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

    public void crearGestion(GestionAfiliadosPEBean bean) {
        try {
            bean.setObjeto(getPeAfiliadosProgramaRemoto().consultar(bean.getObjeto().getId()));
            if (bean.getObjeto() != null) {
                bean.getObjeto().setAsegAfiliado(getAfiliadoRemoto().consultar(bean.getObjeto().getAsegAfiliado().getId()));
                bean.getObjeto().setPePrograma(getPeProgramaRemoto().consultar(bean.getObjeto().getPePrograma().getId()));
                bean.getObjeto().getPePrograma().setUsuariosId(getUsuarioRemoto().consultar(bean.getObjeto().getPePrograma().getUsuariosId().getId()));
                bean.getObjeto().getAsegAfiliado().setAfiliacionUbicacion(getUbicacionRemoto().consultarPorId(bean.getObjeto().getAsegAfiliado().getAfiliacionUbicacion().getId()));
                bean.getObjeto().setListPeGestion(getGestionProgramaRemoto().consultarPorIdAfiliadoPrograma(bean.getObjeto().getId()));
                for (PeGestion peGestion : bean.getObjeto().getListPeGestion()) {
                    peGestion.setUsuariosId(getUsuarioRemoto().consultar(peGestion.getUsuariosId().getId()));
                }
            }
        } catch (Exception e) {
            bean.addError(e.getMessage());
        }
    }

}
