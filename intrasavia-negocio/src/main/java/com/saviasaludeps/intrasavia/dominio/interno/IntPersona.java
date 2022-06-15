/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.interno;

import com.saviasaludeps.intrasavia.dominio.administracion.GnEmpresa;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.contrato.PcContrato;
import com.saviasaludeps.intrasavia.dominio.contrato.PcContratoSupervision;
import com.saviasaludeps.intrasavia.dominio.contrato.PcContratoSupervisor;
import com.saviasaludeps.intrasavia.dominio.financiero.FiOrden;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import com.saviasaludeps.intrasavia.dominio.gestion.GpActividad;
import com.saviasaludeps.intrasavia.dominio.gestion.GpProyecto;
import com.saviasaludeps.intrasavia.dominio.gestion.GpSolicitud;
import com.saviasaludeps.intrasavia.dominio.gestion.GpSolicitudHistorico;
import com.saviasaludeps.intrasavia.dominio.gestion.GpTarea;
import com.saviasaludeps.intrasavia.dominio.mesa.MsSolicitud;
import com.saviasaludeps.intrasavia.dominio.registro.GpConfiguracion;
import java.util.Date;
import java.util.List;

/**
 *
 * @author sgiraldov
 */
public class IntPersona extends Auditoria {
    
    private Integer id;
    private boolean usuarioAsignado;
    private int maeTipoId;
    private String maeTipoCodigo;
    private String maeTipoValor;
    private int maeTipoDocumentoId;
    private String maeTipoDocumentoCodigo;
    private String maeTipoDocumentoValor;
    private String documento;
    private String nombres;
    private String apellidos;
    private String nombreCompleto;
    private Integer maeEstadoId;
    private String maeEstadoCodigo;
    private String maeEstadoValor;
    private int maeCargoId;
    private String maeCargoCodigo;
    private String maeCargoValor;
    private Integer maeSedeId;
    private String maeSedeCodigo;
    private String maeSedeValor;
    private String correoElectronico;
    private String telefono;
    private String celular;
    private Date fechaNacimiento;
    private Date fechaIngreso;
    private boolean modProyectos;
    private boolean modSolicitudesDesarrollo;
    private boolean modContratos;
    private boolean modSistemas;
    private boolean modMesaServicio;
    private List<FiOrden> fiOrdenList;
    private List<FiOrden> fiOrdenList1;
    private List<FiOrden> fiOrdenList2;
    private List<IntTarea> intTareaList;
    private List<IntPersonaHistorico> intPersonaHistoricoList;
    private IntArea areaId;
    private GnEmpresa empresaId;
    private Usuario usuarioId;
    private List<PcContratoSupervision> pcContratoSupervisionList;
    private List<GpProyecto> gpProyectoList;
    private List<GpProyecto> gpProyectoList1;
    private List<IntPersonaNovedad> intPersonaNovedadList;
    private List<GpActividad> gpActividadList;
    private List<PcContratoSupervisor> pcContratoSupervisorList;
    private List<GpSolicitudHistorico> gpSolicitudHistoricoList;
    private List<GpTarea> gpTareaList;
    private List<GpTarea> gpTareaList1;
    private List<IntSistema> intSistemasList;
    private List<PcContrato> pcContratosList;
    private List<GpSolicitud> gpSolicitudList;
    private List<GpSolicitud> gpSolicitudList1;
    private List<GpSolicitud> gpSolicitudList2;
    private List<GpSolicitud> gpSolicitudList3;
    private List<IntRecurso> intRecursoList;
    private List<IntSistemaModulo> intSistemaModuloList;
    private List<MsSolicitud> msSolicitudList;
    private List<IntArea> intAreaList;
    private List<GpConfiguracion> gpConfiguracionList;

    public IntPersona() {
    }

    public IntPersona(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public boolean isUsuarioAsignado() {
        return usuarioAsignado;
    }

    public void setUsuarioAsignado(boolean usuarioAsignado) {
        this.usuarioAsignado = usuarioAsignado;
    }

    public int getMaeTipoId() {
        return maeTipoId;
    }

    public void setMaeTipoId(int maeTipoId) {
        this.maeTipoId = maeTipoId;
    }

    public String getMaeTipoCodigo() {
        return maeTipoCodigo;
    }

    public void setMaeTipoCodigo(String maeTipoCodigo) {
        this.maeTipoCodigo = maeTipoCodigo;
    }

    public String getMaeTipoValor() {
        return maeTipoValor;
    }

    public void setMaeTipoValor(String maeTipoValor) {
        this.maeTipoValor = maeTipoValor;
    }

    public int getMaeTipoDocumentoId() {
        return maeTipoDocumentoId;
    }

    public void setMaeTipoDocumentoId(int maeTipoDocumentoId) {
        this.maeTipoDocumentoId = maeTipoDocumentoId;
    }

    public String getMaeTipoDocumentoCodigo() {
        return maeTipoDocumentoCodigo;
    }

    public void setMaeTipoDocumentoCodigo(String maeTipoDocumentoCodigo) {
        this.maeTipoDocumentoCodigo = maeTipoDocumentoCodigo;
    }

    public String getMaeTipoDocumentoValor() {
        return maeTipoDocumentoValor;
    }

    public void setMaeTipoDocumentoValor(String maeTipoDocumentoValor) {
        this.maeTipoDocumentoValor = maeTipoDocumentoValor;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public Integer getMaeEstadoId() {
        return maeEstadoId;
    }

    public void setMaeEstadoId(Integer maeEstadoId) {
        this.maeEstadoId = maeEstadoId;
    }

    public String getMaeEstadoCodigo() {
        return maeEstadoCodigo;
    }

    public void setMaeEstadoCodigo(String maeEstadoCodigo) {
        this.maeEstadoCodigo = maeEstadoCodigo;
    }

    public String getMaeEstadoValor() {
        return maeEstadoValor;
    }

    public void setMaeEstadoValor(String maeEstadoValor) {
        this.maeEstadoValor = maeEstadoValor;
    }

    public int getMaeCargoId() {
        return maeCargoId;
    }

    public void setMaeCargoId(int maeCargoId) {
        this.maeCargoId = maeCargoId;
    }

    public String getMaeCargoCodigo() {
        return maeCargoCodigo;
    }

    public void setMaeCargoCodigo(String maeCargoCodigo) {
        this.maeCargoCodigo = maeCargoCodigo;
    }

    public String getMaeCargoValor() {
        return maeCargoValor;
    }

    public void setMaeCargoValor(String maeCargoValor) {
        this.maeCargoValor = maeCargoValor;
    }

    public Integer getMaeSedeId() {
        return maeSedeId;
    }

    public void setMaeSedeId(Integer maeSedeId) {
        this.maeSedeId = maeSedeId;
    }

    public String getMaeSedeCodigo() {
        return maeSedeCodigo;
    }

    public void setMaeSedeCodigo(String maeSedeCodigo) {
        this.maeSedeCodigo = maeSedeCodigo;
    }

    public String getMaeSedeValor() {
        return maeSedeValor;
    }

    public void setMaeSedeValor(String maeSedeValor) {
        this.maeSedeValor = maeSedeValor;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public boolean isModProyectos() {
        return modProyectos;
    }

    public void setModProyectos(boolean modProyectos) {
        this.modProyectos = modProyectos;
    }

    public boolean isModSolicitudesDesarrollo() {
        return modSolicitudesDesarrollo;
    }

    public void setModSolicitudesDesarrollo(boolean modSolicitudesDesarrollo) {
        this.modSolicitudesDesarrollo = modSolicitudesDesarrollo;
    }

    public boolean isModContratos() {
        return modContratos;
    }

    public void setModContratos(boolean modContratos) {
        this.modContratos = modContratos;
    }

    public boolean isModSistemas() {
        return modSistemas;
    }

    public void setModSistemas(boolean modSistemas) {
        this.modSistemas = modSistemas;
    }

    public boolean isModMesaServicio() {
        return modMesaServicio;
    }

    public void setModMesaServicio(boolean modMesaServicio) {
        this.modMesaServicio = modMesaServicio;
    }

    public List<FiOrden> getFiOrdenList() {
        return fiOrdenList;
    }

    public void setFiOrdenList(List<FiOrden> fiOrdenList) {
        this.fiOrdenList = fiOrdenList;
    }

    public List<FiOrden> getFiOrdenList1() {
        return fiOrdenList1;
    }

    public void setFiOrdenList1(List<FiOrden> fiOrdenList1) {
        this.fiOrdenList1 = fiOrdenList1;
    }

    public List<FiOrden> getFiOrdenList2() {
        return fiOrdenList2;
    }

    public void setFiOrdenList2(List<FiOrden> fiOrdenList2) {
        this.fiOrdenList2 = fiOrdenList2;
    }

    public List<IntTarea> getIntTareaList() {
        return intTareaList;
    }

    public void setIntTareaList(List<IntTarea> intTareaList) {
        this.intTareaList = intTareaList;
    }

    public List<IntPersonaHistorico> getIntPersonaHistoricoList() {
        return intPersonaHistoricoList;
    }

    public void setIntPersonaHistoricoList(List<IntPersonaHistorico> intPersonaHistoricoList) {
        this.intPersonaHistoricoList = intPersonaHistoricoList;
    }

    public IntArea getAreaId() {
        return areaId;
    }

    public void setAreaId(IntArea areaId) {
        this.areaId = areaId;
    }

    public GnEmpresa getEmpresaId() {
        return empresaId;
    }

    public void setEmpresaId(GnEmpresa empresaId) {
        this.empresaId = empresaId;
    }

    public Usuario getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Usuario usuarioId) {
        this.usuarioId = usuarioId;
    }

    public List<PcContratoSupervision> getPcContratoSupervisionList() {
        return pcContratoSupervisionList;
    }

    public void setPcContratoSupervisionList(List<PcContratoSupervision> pcContratoSupervisionList) {
        this.pcContratoSupervisionList = pcContratoSupervisionList;
    }

    public List<GpProyecto> getGpProyectoList() {
        return gpProyectoList;
    }

    public void setGpProyectoList(List<GpProyecto> gpProyectoList) {
        this.gpProyectoList = gpProyectoList;
    }

    public List<GpProyecto> getGpProyectoList1() {
        return gpProyectoList1;
    }

    public void setGpProyectoList1(List<GpProyecto> gpProyectoList1) {
        this.gpProyectoList1 = gpProyectoList1;
    }

    public List<IntPersonaNovedad> getIntPersonaNovedadList() {
        return intPersonaNovedadList;
    }

    public void setIntPersonaNovedadList(List<IntPersonaNovedad> intPersonaNovedadList) {
        this.intPersonaNovedadList = intPersonaNovedadList;
    }

    public List<GpActividad> getGpActividadList() {
        return gpActividadList;
    }

    public void setGpActividadList(List<GpActividad> gpActividadList) {
        this.gpActividadList = gpActividadList;
    }

    public List<PcContratoSupervisor> getPcContratoSupervisorList() {
        return pcContratoSupervisorList;
    }

    public void setPcContratoSupervisorList(List<PcContratoSupervisor> pcContratoSupervisorList) {
        this.pcContratoSupervisorList = pcContratoSupervisorList;
    }

    public List<GpSolicitudHistorico> getGpSolicitudHistoricoList() {
        return gpSolicitudHistoricoList;
    }

    public void setGpSolicitudHistoricoList(List<GpSolicitudHistorico> gpSolicitudHistoricoList) {
        this.gpSolicitudHistoricoList = gpSolicitudHistoricoList;
    }

    public List<GpTarea> getGpTareaList() {
        return gpTareaList;
    }

    public void setGpTareaList(List<GpTarea> gpTareaList) {
        this.gpTareaList = gpTareaList;
    }

    public List<GpTarea> getGpTareaList1() {
        return gpTareaList1;
    }

    public void setGpTareaList1(List<GpTarea> gpTareaList1) {
        this.gpTareaList1 = gpTareaList1;
    }

    public List<IntSistema> getIntSistemasList() {
        return intSistemasList;
    }

    public void setIntSistemasList(List<IntSistema> intSistemasList) {
        this.intSistemasList = intSistemasList;
    }

    public List<PcContrato> getPcContratosList() {
        return pcContratosList;
    }

    public void setPcContratosList(List<PcContrato> pcContratosList) {
        this.pcContratosList = pcContratosList;
    }

    public List<GpSolicitud> getGpSolicitudList() {
        return gpSolicitudList;
    }

    public void setGpSolicitudList(List<GpSolicitud> gpSolicitudList) {
        this.gpSolicitudList = gpSolicitudList;
    }

    public List<GpSolicitud> getGpSolicitudList1() {
        return gpSolicitudList1;
    }

    public void setGpSolicitudList1(List<GpSolicitud> gpSolicitudList1) {
        this.gpSolicitudList1 = gpSolicitudList1;
    }

    public List<GpSolicitud> getGpSolicitudList2() {
        return gpSolicitudList2;
    }

    public void setGpSolicitudList2(List<GpSolicitud> gpSolicitudList2) {
        this.gpSolicitudList2 = gpSolicitudList2;
    }

    public List<GpSolicitud> getGpSolicitudList3() {
        return gpSolicitudList3;
    }

    public void setGpSolicitudList3(List<GpSolicitud> gpSolicitudList3) {
        this.gpSolicitudList3 = gpSolicitudList3;
    }

    public List<IntRecurso> getIntRecursoList() {
        return intRecursoList;
    }

    public void setIntRecursoList(List<IntRecurso> intRecursoList) {
        this.intRecursoList = intRecursoList;
    }

    public List<IntSistemaModulo> getIntSistemaModuloList() {
        return intSistemaModuloList;
    }

    public void setIntSistemaModuloList(List<IntSistemaModulo> intSistemaModuloList) {
        this.intSistemaModuloList = intSistemaModuloList;
    }

    public List<MsSolicitud> getMsSolicitudList() {
        return msSolicitudList;
    }

    public void setMsSolicitudList(List<MsSolicitud> msSolicitudList) {
        this.msSolicitudList = msSolicitudList;
    }

    public List<IntArea> getIntAreaList() {
        return intAreaList;
    }

    public void setIntAreaList(List<IntArea> intAreaList) {
        this.intAreaList = intAreaList;
    }

    public List<GpConfiguracion> getGpConfiguracionList() {
        return gpConfiguracionList;
    }

    public void setGpConfiguracionList(List<GpConfiguracion> gpConfiguracionList) {
        this.gpConfiguracionList = gpConfiguracionList;
    }

    @Override
    public String toString() {
        return "IntPersona{" + "id=" + id + ", usuarioAsignado=" + usuarioAsignado + ", maeTipoId=" + maeTipoId + ", maeTipoCodigo=" + maeTipoCodigo + ", maeTipoValor=" + maeTipoValor + ", maeTipoDocumentoId=" + maeTipoDocumentoId + ", maeTipoDocumentoCodigo=" + maeTipoDocumentoCodigo + ", maeTipoDocumentoValor=" + maeTipoDocumentoValor + ", documento=" + documento + ", nombres=" + nombres + ", apellidos=" + apellidos + ", nombreCompleto=" + nombreCompleto + ", maeEstadoId=" + maeEstadoId + ", maeEstadoCodigo=" + maeEstadoCodigo + ", maeEstadoValor=" + maeEstadoValor + ", maeCargoId=" + maeCargoId + ", maeCargoCodigo=" + maeCargoCodigo + ", maeCargoValor=" + maeCargoValor + ", maeSedeId=" + maeSedeId + ", maeSedeCodigo=" + maeSedeCodigo + ", maeSedeValor=" + maeSedeValor + ", correoElectronico=" + correoElectronico + ", telefono=" + telefono + ", celular=" + celular + ", fechaNacimiento=" + fechaNacimiento + ", fechaIngreso=" + fechaIngreso + ", modProyectos=" + modProyectos + ", modSolicitudesDesarrollo=" + modSolicitudesDesarrollo + ", modContratos=" + modContratos + ", modSistemas=" + modSistemas + ", modMesaServicio=" + modMesaServicio + ", areaId=" + areaId + ", empresaId=" + empresaId + ", usuarioId=" + usuarioId + '}';
    }
    
}
