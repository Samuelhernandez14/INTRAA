/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.historico;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.List;

/**
 *
 * @author Fabian Coronel
 */
public class MaEspecialidad extends Auditoria{

    private Integer id;
    private String codEspecialidad;
    private String nomEspecialidad;
    private String estEspecialidad;
    private Integer somEspecialidad;
    private List<CrContactoDatoClinico> crDatosClinicosList;
    private List<CrAccion> crAccionesList;
//    private List<AuAnexo4> auAnexo4List;

    public MaEspecialidad() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodEspecialidad() {
        return codEspecialidad;
    }

    public void setCodEspecialidad(String codEspecialidad) {
        this.codEspecialidad = codEspecialidad;
    }

    public String getNomEspecialidad() {
        return nomEspecialidad;
    }

    public void setNomEspecialidad(String nomEspecialidad) {
        this.nomEspecialidad = nomEspecialidad;
    }

    public String getEstEspecialidad() {
        return estEspecialidad;
    }

    public void setEstEspecialidad(String estEspecialidad) {
        this.estEspecialidad = estEspecialidad;
    }

    public Integer getSomEspecialidad() {
        return somEspecialidad;
    }

    public void setSomEspecialidad(Integer somEspecialidad) {
        this.somEspecialidad = somEspecialidad;
    }

    public List<CrContactoDatoClinico> getCrDatosClinicosList() {
        return crDatosClinicosList;
    }

    public void setCrDatosClinicosList(List<CrContactoDatoClinico> crDatosClinicosList) {
        this.crDatosClinicosList = crDatosClinicosList;
    }

    public List<CrAccion> getCrAccionesList() {
        return crAccionesList;
    }

    public void setCrAccionesList(List<CrAccion> crAccionesList) {
        this.crAccionesList = crAccionesList;
    }
    

    @Override
    public String toString() {
        return "MaEspecialidad{" + "id=" + id + ", codEspecialidad=" + codEspecialidad + ", nomEspecialidad=" + nomEspecialidad + ", estEspecialidad=" + estEspecialidad + ", somEspecialidad=" + somEspecialidad + ", crDatosClinicosList=" + crDatosClinicosList + ", crAccionesList=" + crAccionesList + '}';
    }
    
    

    
    
}
