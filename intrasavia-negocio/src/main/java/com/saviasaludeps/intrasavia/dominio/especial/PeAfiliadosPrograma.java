/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.especial;

import com.saviasaludeps.intrasavia.dominio.administracion.Maestro;
import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;
import com.saviasaludeps.intrasavia.dominio.aseguramiento.CntPrestadorSede;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Jaime Andres Olarte
 */
public class PeAfiliadosPrograma extends Auditoria implements Serializable {

    private Integer id;
    private Boolean activo;
    private int maeCausaActivo;
    private Integer maeCausaInactivo;
    private Date fechaInicioPrograma;
    private Date fechaFinPrograma;
    private int maeDxPrincipalId;
    private Integer maeDx2Id;
    private Integer maeDx3Id;
    private Date fechaDiagnostico;
    private Integer maeRegionCorporalId;
    private Integer maeMedioDxId;
    private PePrograma pePrograma;
    private AsegAfiliado asegAfiliado;
    private Usuario usuario;
    private List<PeGestion> listPeGestion;
    private List<PeAdjunto> listPeAdjunto;
    private CntPrestadorSede cntPrestadorSede;
    private Maestro maeDxPrincipal;
    private Maestro maeDx2;
    private Maestro maeDx3;
    private Maestro maeRegionCorporal;
    private Maestro maeMedioDx;
    private Maestro maeCausaActivoObj;
    private Maestro maeCausaInactivoObj;    
    private transient Integer sincronizado;
    private transient String programaCargaMasiva;
    private String errorCarga;
    

    public PeAfiliadosPrograma() {
    }

    public PeAfiliadosPrograma(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public int getMaeCausaActivo() {
        return maeCausaActivo;
    }

    public void setMaeCausaActivo(int maeCausaActivo) {
        this.maeCausaActivo = maeCausaActivo;
    }

    public Date getFechaInicioPrograma() {
        return fechaInicioPrograma;
    }

    public Integer getMaeCausaInactivo() {
        return maeCausaInactivo;
    }

    public void setMaeCausaInactivo(Integer maeCausaInactivo) {
        this.maeCausaInactivo = maeCausaInactivo;
    }

    public void setFechaInicioPrograma(Date fechaInicioPrograma) {
        this.fechaInicioPrograma = fechaInicioPrograma;
    }

    public Date getFechaFinPrograma() {
        return fechaFinPrograma;
    }

    public void setFechaFinPrograma(Date fechaFinPrograma) {
        this.fechaFinPrograma = fechaFinPrograma;
    }

    public int getMaeDxPrincipalId() {
        return maeDxPrincipalId;
    }

    public void setMaeDxPrincipalId(int maeDxPrincipalId) {
        this.maeDxPrincipalId = maeDxPrincipalId;
    }

    public Integer getMaeDx2Id() {
        return maeDx2Id;
    }

    public void setMaeDx2Id(Integer maeDx2Id) {
        this.maeDx2Id = maeDx2Id;
    }

    public Integer getMaeDx3Id() {
        return maeDx3Id;
    }

    public void setMaeDx3Id(Integer maeDx3Id) {
        this.maeDx3Id = maeDx3Id;
    }

    public Date getFechaDiagnostico() {
        return fechaDiagnostico;
    }

    public void setFechaDiagnostico(Date fechaDiagnostico) {
        this.fechaDiagnostico = fechaDiagnostico;
    }

    public Integer getMaeRegionCorporalId() {
        return maeRegionCorporalId;
    }

    public void setMaeRegionCorporalId(Integer maeRegionCorporalId) {
        this.maeRegionCorporalId = maeRegionCorporalId;
    }

    public Integer getMaeMedioDxId() {
        return maeMedioDxId;
    }

    public void setMaeMedioDxId(Integer maeMedioDxId) {
        this.maeMedioDxId = maeMedioDxId;
    }

    public PePrograma getPePrograma() {
        return pePrograma;
    }

    public void setPePrograma(PePrograma pePrograma) {
        this.pePrograma = pePrograma;
    }

    public AsegAfiliado getAsegAfiliado() {
        return asegAfiliado;
    }

    public void setAsegAfiliado(AsegAfiliado asegAfiliado) {
        this.asegAfiliado = asegAfiliado;
    }

    public List<PeGestion> getListPeGestion() {
        return listPeGestion;
    }

    public void setListPeGestion(List<PeGestion> listPeGestion) {
        this.listPeGestion = listPeGestion;
    }

    public List<PeAdjunto> getListPeAdjunto() {
        return listPeAdjunto;
    }

    public void setListPeAdjunto(List<PeAdjunto> listPeAdjunto) {
        this.listPeAdjunto = listPeAdjunto;
    }

    public Maestro getMaeDxPrincipal() {
        return maeDxPrincipal;
    }

    public void setMaeDxPrincipal(Maestro maeDxPrincipal) {
        this.maeDxPrincipal = maeDxPrincipal;
    }

    public Maestro getMaeDx2() {
        return maeDx2;
    }

    public void setMaeDx2(Maestro maeDx2) {
        this.maeDx2 = maeDx2;
    }

    public Maestro getMaeDx3() {
        return maeDx3;
    }

    public void setMaeDx3(Maestro maeDx3) {
        this.maeDx3 = maeDx3;
    }

    public Maestro getMaeRegionCorporal() {
        return maeRegionCorporal;
    }

    public void setMaeRegionCorporal(Maestro maeRegionCorporal) {
        this.maeRegionCorporal = maeRegionCorporal;
    }

    public Maestro getMaeMedioDx() {
        return maeMedioDx;
    }

    public void setMaeMedioDx(Maestro maeMedioDx) {
        this.maeMedioDx = maeMedioDx;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getProgramaCargaMasiva() {
        return programaCargaMasiva;
    }

    public void setProgramaCargaMasiva(String programaCargaMasiva) {
        this.programaCargaMasiva = programaCargaMasiva;
    }

    public Integer getSincronizado() {
        return sincronizado;
    }

    public void setSincronizado(Integer sincronizado) {
        this.sincronizado = sincronizado;
    }    

    public String getErrorCarga() {
        return errorCarga;
    }

    public void setErrorCarga(String errorCarga) {
        this.errorCarga = errorCarga;
    }

    public Maestro getMaeCausaActivoObj() {
        return maeCausaActivoObj;
    }

    public void setMaeCausaActivoObj(Maestro maeCausaActivoObj) {
        this.maeCausaActivoObj = maeCausaActivoObj;
    }

    public Maestro getMaeCausaInactivoObj() {
        return maeCausaInactivoObj;
    }

    public void setMaeCausaInactivoObj(Maestro maeCausaInactivoObj) {
        this.maeCausaInactivoObj = maeCausaInactivoObj;
    }

    public CntPrestadorSede getCntPrestadorSede() {
        return cntPrestadorSede;
    }

    public void setCntPrestadorSede(CntPrestadorSede cntPrestadorSede) {
        this.cntPrestadorSede = cntPrestadorSede;
    }

    @Override
    public String toString() {
            return "PeAfiliadosPrograma{" + "id=" + id + ", activo=" + activo + ", FechaInicioPrograma=" + fechaInicioPrograma + ", fechaFinPrograma=" + fechaFinPrograma + ", Dxrincipal=" + maeDxPrincipalId
                    + ", Dx2=" + maeDx2Id + ", Dx3=" + maeDx3Id + ", FechaDiagnostico=" + fechaDiagnostico + ", RegiónCorporal=" + maeRegionCorporalId + ", MedioDx=" + maeMedioDxId
                    + ", Programa=" + pePrograma + ", Afiliado=" + asegAfiliado + ", CntPrestadorSede=" + cntPrestadorSede + '}';
    }

}
