/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.dominio.dailys;

import com.saviasaludeps.intrasavia.dominio.administracion.Usuario;
import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.io.Serializable;

/**
 *
 * @author AYPUERTA03-0347
 */
public class DailyRegistro extends Auditoria implements Serializable {

    private Integer id;
    private DailyDia dailyDia;
    private Usuario usuario;
    private Integer tipo;
    private DailyTarea hice;
    private DailyTarea hace;
    private String impedimento;
    private String descripcion;

    public DailyRegistro() {
    }

    public DailyRegistro(Integer id) {
        this.id = id;
    }

    public DailyRegistro(Integer id, DailyDia dailyDia) {
        this.id = id;
        this.dailyDia = dailyDia;
    }

    public DailyRegistro(Integer id, DailyDia dailyDia, Usuario usuario) {
        this.id = id;
        this.dailyDia = dailyDia;
        this.usuario = usuario;
    }

    public DailyRegistro(Integer id, DailyDia dailyDia, Usuario usuario, Integer tipo) {
        this.id = id;
        this.dailyDia = dailyDia;
        this.usuario = usuario;
        this.tipo = tipo;
    }

    public DailyRegistro(Integer id, DailyDia dailyDia, Usuario usuario, Integer tipo, DailyTarea hice) {
        this.id = id;
        this.dailyDia = dailyDia;
        this.usuario = usuario;
        this.tipo = tipo;
        this.hice = hice;
    }

    public DailyRegistro(Integer id, DailyDia dailyDia, Usuario usuario, Integer tipo, DailyTarea hice, DailyTarea hace) {
        this.id = id;
        this.dailyDia = dailyDia;
        this.usuario = usuario;
        this.tipo = tipo;
        this.hice = hice;
        this.hace = hace;
    }

    public DailyRegistro(Integer id, DailyDia dailyDia, Usuario usuario, Integer tipo, DailyTarea hice, DailyTarea hace, String impedimento) {
        this.id = id;
        this.dailyDia = dailyDia;
        this.usuario = usuario;
        this.tipo = tipo;
        this.hice = hice;
        this.hace = hace;
        this.impedimento = impedimento;
    }

    public DailyRegistro(Integer id, DailyDia dailyDia, Usuario usuario, Integer tipo, DailyTarea hice, DailyTarea hace, String impedimento, String descripcion) {
        this.id = id;
        this.dailyDia = dailyDia;
        this.usuario = usuario;
        this.tipo = tipo;
        this.hice = hice;
        this.hace = hace;
        this.impedimento = impedimento;
        this.descripcion = descripcion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public DailyDia getDailyDia() {
        return dailyDia;
    }

    public void setDailyDia(DailyDia dailyDia) {
        this.dailyDia = dailyDia;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Integer getTipo() {
        return tipo;
    }

    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }

    public DailyTarea getHice() {
        return hice;
    }

    public void setHice(DailyTarea hice) {
        this.hice = hice;
    }

    public DailyTarea getHace() {
        return hace;
    }

    public void setHace(DailyTarea hace) {
        this.hace = hace;
    }

    public String getImpedimento() {
        return impedimento;
    }

    public void setImpedimento(String impedimento) {
        this.impedimento = impedimento;
    }


    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "DailyRegistro{" + "id=" + id + ", dailyDia=" + dailyDia + ", usuario=" + usuario + ", tipo=" + tipo + ", hice=" + hice + ", hace=" + hace + ", impedimento=" + impedimento + ", descripcion=" + descripcion + '}';
    }

}
