/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.saviasaludeps.intrasavia.dominio.especial;

import com.saviasaludeps.intrasavia.dominio.aseguramiento.AsegAfiliado;

/**
 *
 * @author Jaime Andres Olarte
 */
public class PeTelefono {
    
    private Integer id;
    private int tipo;
    private String numero;
    private String observacion;
    private AsegAfiliado asegAfiliadosId;

    public PeTelefono() {
    }

    public PeTelefono(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public AsegAfiliado getAsegAfiliadosId() {
        return asegAfiliadosId;
    }

    public void setAsegAfiliadosId(AsegAfiliado asegAfiliadosId) {
        this.asegAfiliadosId = asegAfiliadosId;
    }
    
    @Override
    public String toString() {
        return "PeAdjunto{" + "id=" + id + ", Tipo=" + tipo + ", Numero=" + numero + ", Observacion=" + observacion + ", Afiliado=" + asegAfiliadosId + '}';
    }
    
}
