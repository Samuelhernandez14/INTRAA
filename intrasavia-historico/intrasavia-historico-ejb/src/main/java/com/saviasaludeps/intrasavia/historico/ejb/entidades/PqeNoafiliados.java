/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "pqe_noafiliados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PqeNoafiliados.findAll", query = "SELECT p FROM PqeNoafiliados p"),
    @NamedQuery(name = "PqeNoafiliados.findByIdPqeNoafiliado", query = "SELECT p FROM PqeNoafiliados p WHERE p.idPqeNoafiliado = :idPqeNoafiliado"),
    @NamedQuery(name = "PqeNoafiliados.findByContratoNoafil", query = "SELECT p FROM PqeNoafiliados p WHERE p.contratoNoafil = :contratoNoafil"),
    @NamedQuery(name = "PqeNoafiliados.findByCodTipoDocumento", query = "SELECT p FROM PqeNoafiliados p WHERE p.codTipoDocumento = :codTipoDocumento"),
    @NamedQuery(name = "PqeNoafiliados.findByDocNoafiliado", query = "SELECT p FROM PqeNoafiliados p WHERE p.docNoafiliado = :docNoafiliado"),
    @NamedQuery(name = "PqeNoafiliados.findByPrimerNombre", query = "SELECT p FROM PqeNoafiliados p WHERE p.primerNombre = :primerNombre"),
    @NamedQuery(name = "PqeNoafiliados.findBySegundoNombre", query = "SELECT p FROM PqeNoafiliados p WHERE p.segundoNombre = :segundoNombre"),
    @NamedQuery(name = "PqeNoafiliados.findByPrimerApellido", query = "SELECT p FROM PqeNoafiliados p WHERE p.primerApellido = :primerApellido"),
    @NamedQuery(name = "PqeNoafiliados.findBySegundoApellido", query = "SELECT p FROM PqeNoafiliados p WHERE p.segundoApellido = :segundoApellido"),
    @NamedQuery(name = "PqeNoafiliados.findByCodMunicipio", query = "SELECT p FROM PqeNoafiliados p WHERE p.codMunicipio = :codMunicipio"),
    @NamedQuery(name = "PqeNoafiliados.findByDirNoafiliado", query = "SELECT p FROM PqeNoafiliados p WHERE p.dirNoafiliado = :dirNoafiliado"),
    @NamedQuery(name = "PqeNoafiliados.findByTelNoafiliado", query = "SELECT p FROM PqeNoafiliados p WHERE p.telNoafiliado = :telNoafiliado"),
    @NamedQuery(name = "PqeNoafiliados.findByEmailNoafiliado", query = "SELECT p FROM PqeNoafiliados p WHERE p.emailNoafiliado = :emailNoafiliado"),
    @NamedQuery(name = "PqeNoafiliados.findBySexoNoafiliado", query = "SELECT p FROM PqeNoafiliados p WHERE p.sexoNoafiliado = :sexoNoafiliado"),
    @NamedQuery(name = "PqeNoafiliados.findByEdadNoafiliado", query = "SELECT p FROM PqeNoafiliados p WHERE p.edadNoafiliado = :edadNoafiliado")})
public class PqeNoafiliados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_pqe_noafiliado")
    private Integer idPqeNoafiliado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "contrato_noafil")
    private int contratoNoafil;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 3)
    @Column(name = "cod_tipo_documento")
    private String codTipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "doc_noafiliado")
    private String docNoafiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "primer_nombre")
    private String primerNombre;
    @Size(max = 30)
    @Column(name = "segundo_nombre")
    private String segundoNombre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "cod_municipio")
    private String codMunicipio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "dir_noafiliado")
    private String dirNoafiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "tel_noafiliado")
    private String telNoafiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "email_noafiliado")
    private String emailNoafiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1)
    @Column(name = "sexo_noafiliado")
    private String sexoNoafiliado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "edad_noafiliado")
    private int edadNoafiliado;
    @OneToMany(mappedBy = "idPqeNoafiliado", fetch = FetchType.LAZY)
    private List<PqeCasos> pqeCasosList;

    public PqeNoafiliados() {
    }

    public PqeNoafiliados(Integer idPqeNoafiliado) {
        this.idPqeNoafiliado = idPqeNoafiliado;
    }

    public PqeNoafiliados(Integer idPqeNoafiliado, int contratoNoafil, String codTipoDocumento, String docNoafiliado, String primerNombre, String primerApellido, String segundoApellido, String codMunicipio, String dirNoafiliado, String telNoafiliado, String emailNoafiliado, String sexoNoafiliado, int edadNoafiliado) {
        this.idPqeNoafiliado = idPqeNoafiliado;
        this.contratoNoafil = contratoNoafil;
        this.codTipoDocumento = codTipoDocumento;
        this.docNoafiliado = docNoafiliado;
        this.primerNombre = primerNombre;
        this.primerApellido = primerApellido;
        this.segundoApellido = segundoApellido;
        this.codMunicipio = codMunicipio;
        this.dirNoafiliado = dirNoafiliado;
        this.telNoafiliado = telNoafiliado;
        this.emailNoafiliado = emailNoafiliado;
        this.sexoNoafiliado = sexoNoafiliado;
        this.edadNoafiliado = edadNoafiliado;
    }

    public Integer getIdPqeNoafiliado() {
        return idPqeNoafiliado;
    }

    public void setIdPqeNoafiliado(Integer idPqeNoafiliado) {
        this.idPqeNoafiliado = idPqeNoafiliado;
    }

    public int getContratoNoafil() {
        return contratoNoafil;
    }

    public void setContratoNoafil(int contratoNoafil) {
        this.contratoNoafil = contratoNoafil;
    }

    public String getCodTipoDocumento() {
        return codTipoDocumento;
    }

    public void setCodTipoDocumento(String codTipoDocumento) {
        this.codTipoDocumento = codTipoDocumento;
    }

    public String getDocNoafiliado() {
        return docNoafiliado;
    }

    public void setDocNoafiliado(String docNoafiliado) {
        this.docNoafiliado = docNoafiliado;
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

    public String getCodMunicipio() {
        return codMunicipio;
    }

    public void setCodMunicipio(String codMunicipio) {
        this.codMunicipio = codMunicipio;
    }

    public String getDirNoafiliado() {
        return dirNoafiliado;
    }

    public void setDirNoafiliado(String dirNoafiliado) {
        this.dirNoafiliado = dirNoafiliado;
    }

    public String getTelNoafiliado() {
        return telNoafiliado;
    }

    public void setTelNoafiliado(String telNoafiliado) {
        this.telNoafiliado = telNoafiliado;
    }

    public String getEmailNoafiliado() {
        return emailNoafiliado;
    }

    public void setEmailNoafiliado(String emailNoafiliado) {
        this.emailNoafiliado = emailNoafiliado;
    }

    public String getSexoNoafiliado() {
        return sexoNoafiliado;
    }

    public void setSexoNoafiliado(String sexoNoafiliado) {
        this.sexoNoafiliado = sexoNoafiliado;
    }

    public int getEdadNoafiliado() {
        return edadNoafiliado;
    }

    public void setEdadNoafiliado(int edadNoafiliado) {
        this.edadNoafiliado = edadNoafiliado;
    }

    @XmlTransient
    public List<PqeCasos> getPqeCasosList() {
        return pqeCasosList;
    }

    public void setPqeCasosList(List<PqeCasos> pqeCasosList) {
        this.pqeCasosList = pqeCasosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPqeNoafiliado != null ? idPqeNoafiliado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PqeNoafiliados)) {
            return false;
        }
        PqeNoafiliados other = (PqeNoafiliados) object;
        if ((this.idPqeNoafiliado == null && other.idPqeNoafiliado != null) || (this.idPqeNoafiliado != null && !this.idPqeNoafiliado.equals(other.idPqeNoafiliado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.PqeNoafiliados[ idPqeNoafiliado=" + idPqeNoafiliado + " ]";
    }
    
}
