/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "gr_cargas_archivos_4505_errores")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GrCargasArchivos4505Errores.findAll", query = "SELECT g FROM GrCargasArchivos4505Errores g"),
    @NamedQuery(name = "GrCargasArchivos4505Errores.findByIdCargaArchivo4505Error", query = "SELECT g FROM GrCargasArchivos4505Errores g WHERE g.idCargaArchivo4505Error = :idCargaArchivo4505Error"),
    @NamedQuery(name = "GrCargasArchivos4505Errores.findByIdCarga", query = "SELECT g FROM GrCargasArchivos4505Errores g WHERE g.idCarga = :idCarga"),
    @NamedQuery(name = "GrCargasArchivos4505Errores.findByColumnaCarga", query = "SELECT g FROM GrCargasArchivos4505Errores g WHERE g.columnaCarga = :columnaCarga"),
    @NamedQuery(name = "GrCargasArchivos4505Errores.findByFilaCarga", query = "SELECT g FROM GrCargasArchivos4505Errores g WHERE g.filaCarga = :filaCarga"),
    @NamedQuery(name = "GrCargasArchivos4505Errores.findByTipoError", query = "SELECT g FROM GrCargasArchivos4505Errores g WHERE g.tipoError = :tipoError"),
    @NamedQuery(name = "GrCargasArchivos4505Errores.findByDesError", query = "SELECT g FROM GrCargasArchivos4505Errores g WHERE g.desError = :desError"),
    @NamedQuery(name = "GrCargasArchivos4505Errores.findByValor", query = "SELECT g FROM GrCargasArchivos4505Errores g WHERE g.valor = :valor")})
public class GrCargasArchivos4505Errores implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_carga_archivo_4505_error")
    private Integer idCargaArchivo4505Error;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_carga")
    private int idCarga;
    @Basic(optional = false)
    @NotNull
    @Column(name = "columna_carga")
    private int columnaCarga;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fila_carga")
    private int filaCarga;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "tipo_error")
    private String tipoError;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 250)
    @Column(name = "des_error")
    private String desError;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "valor")
    private String valor;
    @JoinColumn(name = "id_carga_archivo_4505", referencedColumnName = "id_carga_archivo_4505")
    @ManyToOne(fetch = FetchType.LAZY)
    private GrCargasArchivos4505 idCargaArchivo4505;

    public GrCargasArchivos4505Errores() {
    }

    public GrCargasArchivos4505Errores(Integer idCargaArchivo4505Error) {
        this.idCargaArchivo4505Error = idCargaArchivo4505Error;
    }

    public GrCargasArchivos4505Errores(Integer idCargaArchivo4505Error, int idCarga, int columnaCarga, int filaCarga, String tipoError, String desError, String valor) {
        this.idCargaArchivo4505Error = idCargaArchivo4505Error;
        this.idCarga = idCarga;
        this.columnaCarga = columnaCarga;
        this.filaCarga = filaCarga;
        this.tipoError = tipoError;
        this.desError = desError;
        this.valor = valor;
    }

    public Integer getIdCargaArchivo4505Error() {
        return idCargaArchivo4505Error;
    }

    public void setIdCargaArchivo4505Error(Integer idCargaArchivo4505Error) {
        this.idCargaArchivo4505Error = idCargaArchivo4505Error;
    }

    public int getIdCarga() {
        return idCarga;
    }

    public void setIdCarga(int idCarga) {
        this.idCarga = idCarga;
    }

    public int getColumnaCarga() {
        return columnaCarga;
    }

    public void setColumnaCarga(int columnaCarga) {
        this.columnaCarga = columnaCarga;
    }

    public int getFilaCarga() {
        return filaCarga;
    }

    public void setFilaCarga(int filaCarga) {
        this.filaCarga = filaCarga;
    }

    public String getTipoError() {
        return tipoError;
    }

    public void setTipoError(String tipoError) {
        this.tipoError = tipoError;
    }

    public String getDesError() {
        return desError;
    }

    public void setDesError(String desError) {
        this.desError = desError;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public GrCargasArchivos4505 getIdCargaArchivo4505() {
        return idCargaArchivo4505;
    }

    public void setIdCargaArchivo4505(GrCargasArchivos4505 idCargaArchivo4505) {
        this.idCargaArchivo4505 = idCargaArchivo4505;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCargaArchivo4505Error != null ? idCargaArchivo4505Error.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof GrCargasArchivos4505Errores)) {
            return false;
        }
        GrCargasArchivos4505Errores other = (GrCargasArchivos4505Errores) object;
        if ((this.idCargaArchivo4505Error == null && other.idCargaArchivo4505Error != null) || (this.idCargaArchivo4505Error != null && !this.idCargaArchivo4505Error.equals(other.idCargaArchivo4505Error))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.GrCargasArchivos4505Errores[ idCargaArchivo4505Error=" + idCargaArchivo4505Error + " ]";
    }
    
}
