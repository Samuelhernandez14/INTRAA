/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "afe_bdua_ms_subsidiados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AfeBduaMsSubsidiados.findAll", query = "SELECT a FROM AfeBduaMsSubsidiados a"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByIdBduaMsSubsidiado", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.idBduaMsSubsidiado = :idBduaMsSubsidiado"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByOrden", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.orden = :orden"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByIdArs", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.idArs = :idArs"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByTipoDocCabeza", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.tipoDocCabeza = :tipoDocCabeza"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByDocumentoCabeza", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.documentoCabeza = :documentoCabeza"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByTipoDocumento", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.tipoDocumento = :tipoDocumento"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByDocumento", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.documento = :documento"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByPrimerApellido", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.primerApellido = :primerApellido"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findBySegundoApellido", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.segundoApellido = :segundoApellido"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByPrimerNombre", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.primerNombre = :primerNombre"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findBySegundoNombre", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.segundoNombre = :segundoNombre"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByFechaNacimiento", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.fechaNacimiento = :fechaNacimiento"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findBySexo", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.sexo = :sexo"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByTipoAfiliado", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.tipoAfiliado = :tipoAfiliado"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByParentesco", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.parentesco = :parentesco"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByGrupoPoblacional", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.grupoPoblacional = :grupoPoblacional"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByNivel", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.nivel = :nivel"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByFicha", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.ficha = :ficha"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByCondicionMayorEdad", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.condicionMayorEdad = :condicionMayorEdad"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByIdDepto", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.idDepto = :idDepto"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByIdMunicipio", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.idMunicipio = :idMunicipio"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByZona", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.zona = :zona"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByFecAfil", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.fecAfil = :fecAfil"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByFecAfilArs", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.fecAfilArs = :fecAfilArs"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByContrato", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.contrato = :contrato"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByFecContrato", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.fecContrato = :fecContrato"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByGrupoPoblacion", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.grupoPoblacion = :grupoPoblacion"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByGrupoEtnico", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.grupoEtnico = :grupoEtnico"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByModalidadSubsidio", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.modalidadSubsidio = :modalidadSubsidio"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByEstadoUsuarioBdua", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.estadoUsuarioBdua = :estadoUsuarioBdua"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByFecAfiliacionEpsBdua", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.fecAfiliacionEpsBdua = :fecAfiliacionEpsBdua"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByFecRetiro", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.fecRetiro = :fecRetiro"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByContratoAfil", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.contratoAfil = :contratoAfil"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByClave", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.clave = :clave"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByCoincidenciaDatoBdua", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.coincidenciaDatoBdua = :coincidenciaDatoBdua"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByEstadoEps", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.estadoEps = :estadoEps"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByObservacion", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.observacion = :observacion"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByEdad", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.edad = :edad"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByIpsIntegra", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.ipsIntegra = :ipsIntegra"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByBdPgp", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.bdPgp = :bdPgp"),
    @NamedQuery(name = "AfeBduaMsSubsidiados.findByPagadoLma", query = "SELECT a FROM AfeBduaMsSubsidiados a WHERE a.pagadoLma = :pagadoLma")})
public class AfeBduaMsSubsidiados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_bdua_ms_subsidiado")
    private Integer idBduaMsSubsidiado;
    @Size(max = 50)
    @Column(name = "orden")
    private String orden;
    @Size(max = 50)
    @Column(name = "id_ars")
    private String idArs;
    @Size(max = 50)
    @Column(name = "tipo_doc_cabeza")
    private String tipoDocCabeza;
    @Size(max = 50)
    @Column(name = "documento_cabeza")
    private String documentoCabeza;
    @Size(max = 50)
    @Column(name = "tipo_documento")
    private String tipoDocumento;
    @Size(max = 50)
    @Column(name = "documento")
    private String documento;
    @Size(max = 50)
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Size(max = 50)
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Size(max = 50)
    @Column(name = "primer_nombre")
    private String primerNombre;
    @Size(max = 50)
    @Column(name = "segundo_nombre")
    private String segundoNombre;
    @Size(max = 50)
    @Column(name = "fecha_nacimiento")
    private String fechaNacimiento;
    @Size(max = 15)
    @Column(name = "sexo")
    private String sexo;
    @Size(max = 50)
    @Column(name = "tipo_afiliado")
    private String tipoAfiliado;
    @Size(max = 50)
    @Column(name = "parentesco")
    private String parentesco;
    @Size(max = 50)
    @Column(name = "grupo_poblacional")
    private String grupoPoblacional;
    @Size(max = 50)
    @Column(name = "nivel")
    private String nivel;
    @Size(max = 50)
    @Column(name = "ficha")
    private String ficha;
    @Size(max = 50)
    @Column(name = "condicion_mayor_edad")
    private String condicionMayorEdad;
    @Size(max = 50)
    @Column(name = "id_depto")
    private String idDepto;
    @Size(max = 50)
    @Column(name = "id_municipio")
    private String idMunicipio;
    @Size(max = 50)
    @Column(name = "zona")
    private String zona;
    @Size(max = 50)
    @Column(name = "fec_afil")
    private String fecAfil;
    @Column(name = "fec_afil_ars")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecAfilArs;
    @Size(max = 50)
    @Column(name = "contrato")
    private String contrato;
    @Size(max = 50)
    @Column(name = "fec_contrato")
    private String fecContrato;
    @Size(max = 50)
    @Column(name = "grupo_poblacion")
    private String grupoPoblacion;
    @Size(max = 50)
    @Column(name = "grupo_etnico")
    private String grupoEtnico;
    @Size(max = 50)
    @Column(name = "modalidad_subsidio")
    private String modalidadSubsidio;
    @Size(max = 50)
    @Column(name = "estado_usuario_bdua")
    private String estadoUsuarioBdua;
    @Size(max = 50)
    @Column(name = "fec_afiliacion_eps_bdua")
    private String fecAfiliacionEpsBdua;
    @Size(max = 50)
    @Column(name = "fec_retiro")
    private String fecRetiro;
    @Size(max = 50)
    @Column(name = "contrato_afil")
    private String contratoAfil;
    @Size(max = 50)
    @Column(name = "clave")
    private String clave;
    @Size(max = 50)
    @Column(name = "coincidencia_dato_bdua")
    private String coincidenciaDatoBdua;
    @Size(max = 50)
    @Column(name = "estado_eps")
    private String estadoEps;
    @Size(max = 50)
    @Column(name = "observacion")
    private String observacion;
    @Size(max = 50)
    @Column(name = "edad")
    private String edad;
    @Size(max = 50)
    @Column(name = "ips_integra")
    private String ipsIntegra;
    @Size(max = 50)
    @Column(name = "bd_pgp")
    private String bdPgp;
    @Size(max = 50)
    @Column(name = "pagado_lma")
    private String pagadoLma;

    public AfeBduaMsSubsidiados() {
    }

    public AfeBduaMsSubsidiados(Integer idBduaMsSubsidiado) {
        this.idBduaMsSubsidiado = idBduaMsSubsidiado;
    }

    public Integer getIdBduaMsSubsidiado() {
        return idBduaMsSubsidiado;
    }

    public void setIdBduaMsSubsidiado(Integer idBduaMsSubsidiado) {
        this.idBduaMsSubsidiado = idBduaMsSubsidiado;
    }

    public String getOrden() {
        return orden;
    }

    public void setOrden(String orden) {
        this.orden = orden;
    }

    public String getIdArs() {
        return idArs;
    }

    public void setIdArs(String idArs) {
        this.idArs = idArs;
    }

    public String getTipoDocCabeza() {
        return tipoDocCabeza;
    }

    public void setTipoDocCabeza(String tipoDocCabeza) {
        this.tipoDocCabeza = tipoDocCabeza;
    }

    public String getDocumentoCabeza() {
        return documentoCabeza;
    }

    public void setDocumentoCabeza(String documentoCabeza) {
        this.documentoCabeza = documentoCabeza;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getTipoAfiliado() {
        return tipoAfiliado;
    }

    public void setTipoAfiliado(String tipoAfiliado) {
        this.tipoAfiliado = tipoAfiliado;
    }

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }

    public String getGrupoPoblacional() {
        return grupoPoblacional;
    }

    public void setGrupoPoblacional(String grupoPoblacional) {
        this.grupoPoblacional = grupoPoblacional;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getFicha() {
        return ficha;
    }

    public void setFicha(String ficha) {
        this.ficha = ficha;
    }

    public String getCondicionMayorEdad() {
        return condicionMayorEdad;
    }

    public void setCondicionMayorEdad(String condicionMayorEdad) {
        this.condicionMayorEdad = condicionMayorEdad;
    }

    public String getIdDepto() {
        return idDepto;
    }

    public void setIdDepto(String idDepto) {
        this.idDepto = idDepto;
    }

    public String getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(String idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getFecAfil() {
        return fecAfil;
    }

    public void setFecAfil(String fecAfil) {
        this.fecAfil = fecAfil;
    }

    public Date getFecAfilArs() {
        return fecAfilArs;
    }

    public void setFecAfilArs(Date fecAfilArs) {
        this.fecAfilArs = fecAfilArs;
    }

    public String getContrato() {
        return contrato;
    }

    public void setContrato(String contrato) {
        this.contrato = contrato;
    }

    public String getFecContrato() {
        return fecContrato;
    }

    public void setFecContrato(String fecContrato) {
        this.fecContrato = fecContrato;
    }

    public String getGrupoPoblacion() {
        return grupoPoblacion;
    }

    public void setGrupoPoblacion(String grupoPoblacion) {
        this.grupoPoblacion = grupoPoblacion;
    }

    public String getGrupoEtnico() {
        return grupoEtnico;
    }

    public void setGrupoEtnico(String grupoEtnico) {
        this.grupoEtnico = grupoEtnico;
    }

    public String getModalidadSubsidio() {
        return modalidadSubsidio;
    }

    public void setModalidadSubsidio(String modalidadSubsidio) {
        this.modalidadSubsidio = modalidadSubsidio;
    }

    public String getEstadoUsuarioBdua() {
        return estadoUsuarioBdua;
    }

    public void setEstadoUsuarioBdua(String estadoUsuarioBdua) {
        this.estadoUsuarioBdua = estadoUsuarioBdua;
    }

    public String getFecAfiliacionEpsBdua() {
        return fecAfiliacionEpsBdua;
    }

    public void setFecAfiliacionEpsBdua(String fecAfiliacionEpsBdua) {
        this.fecAfiliacionEpsBdua = fecAfiliacionEpsBdua;
    }

    public String getFecRetiro() {
        return fecRetiro;
    }

    public void setFecRetiro(String fecRetiro) {
        this.fecRetiro = fecRetiro;
    }

    public String getContratoAfil() {
        return contratoAfil;
    }

    public void setContratoAfil(String contratoAfil) {
        this.contratoAfil = contratoAfil;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getCoincidenciaDatoBdua() {
        return coincidenciaDatoBdua;
    }

    public void setCoincidenciaDatoBdua(String coincidenciaDatoBdua) {
        this.coincidenciaDatoBdua = coincidenciaDatoBdua;
    }

    public String getEstadoEps() {
        return estadoEps;
    }

    public void setEstadoEps(String estadoEps) {
        this.estadoEps = estadoEps;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public String getIpsIntegra() {
        return ipsIntegra;
    }

    public void setIpsIntegra(String ipsIntegra) {
        this.ipsIntegra = ipsIntegra;
    }

    public String getBdPgp() {
        return bdPgp;
    }

    public void setBdPgp(String bdPgp) {
        this.bdPgp = bdPgp;
    }

    public String getPagadoLma() {
        return pagadoLma;
    }

    public void setPagadoLma(String pagadoLma) {
        this.pagadoLma = pagadoLma;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idBduaMsSubsidiado != null ? idBduaMsSubsidiado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AfeBduaMsSubsidiados)) {
            return false;
        }
        AfeBduaMsSubsidiados other = (AfeBduaMsSubsidiados) object;
        if ((this.idBduaMsSubsidiado == null && other.idBduaMsSubsidiado != null) || (this.idBduaMsSubsidiado != null && !this.idBduaMsSubsidiado.equals(other.idBduaMsSubsidiado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.AfeBduaMsSubsidiados[ idBduaMsSubsidiado=" + idBduaMsSubsidiado + " ]";
    }
    
}
