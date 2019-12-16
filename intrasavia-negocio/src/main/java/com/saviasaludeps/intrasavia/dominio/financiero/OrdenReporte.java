package com.saviasaludeps.intrasavia.dominio.financiero;

import com.saviasaludeps.intrasavia.dominio.generico.Auditoria;
import java.util.Date;

public class OrdenReporte extends Auditoria{
    
    private Integer row_num;
    private Integer id;
    private String tipo_orden;
    private Date fecha_orden;
    private String acta_tipo;
    private String acta_numero;
    private Date acta_fecha;
    private String proveedor_id;
    private String solicito;
    private String reviso;
    
    private String aprobo;
    private Double valor_descuento = 0.0;
    private Double sub_total_sin_iva = 0.0;
    private Double valor_adicional = 0.0;
    private Double sub_total;
    private Double valor_impuesto_consumo;
    private Double valor_retefuente;
    private Double valor_iva;
    private Double total = 0.0;
    private Double anticipo;
    private Integer plazo;
    
    private String nombre_comercial;
    private String contacto_proveedor;
    private String telefono;
    private String departamento;
    private String municipio;
    private String direccion;
    private String email;
    private String mae_tipo_documento_representante;
    private String documento;
    private String digito_verificacion;

    private String clasificacion_proveedor;
    private String naturaleza_proveedor;
    private String descripcion;
    private String unidad_medida;
    private Integer cantidad;
    private Double valor_unitario = 0.0;
    private Double detalle_sub_total = 0.0;
    private Double detalle_valor_iva = 0.0;
    private Double porcentaje_iva = 0.0;
    private Double detalle_total = 0.0;

    private String proceso;
    private String subgerencia;
    private String nit;
    private String digito;
    private String clasificacion;
    private String naturaleza;
    private String observaciones;
    private String tipo_identificacion;
    /*  
    private Integer maeUnidadMedida;
    private Double valorUnitario = 0.0;
    private Double subTotal = 0.0;
    private Integer porcentajeIva = 0;
    private Double valorIva = 0.0;
    private Orden orden;
    private Integer pos;
    */

    public Double getValor_unitario() {
        return valor_unitario;
    }

    public void setValor_unitario(Double valor_unitario) {
        this.valor_unitario = valor_unitario;
    }
    
    public String getAprobo() {
        return aprobo;
    }

    public void setAprobo(String aprobo) {
        this.aprobo = aprobo;
    }

    public String getSolicito() {
        return solicito;
    }

    public void setSolicito(String solicito) {
        this.solicito = solicito;
    }

    public String getReviso() {
        return reviso;
    }

    public void setReviso(String reviso) {
        this.reviso = reviso;
    }

    public OrdenReporte() {
    }

    public OrdenReporte(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

   

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public Date getActa_fecha() {
        return acta_fecha;
    }

    public void setActa_fecha(Date acta_fecha) {
        this.acta_fecha = acta_fecha;
    }

    public String getActa_tipo() {
        return acta_tipo;
    }

    public void setActa_tipo(String acta_tipo) {
        this.acta_tipo = acta_tipo;
    }

    public String getActa_numero() {
        return acta_numero;
    }

    public void setActa_numero(String acta_numero) {
        this.acta_numero = acta_numero;
    }

    public Double getAnticipo() {
        return anticipo;
    }

    public void setAnticipo(Double anticipo) {
        this.anticipo = anticipo;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    public String getContacto_proveedor() {
        return contacto_proveedor;
    }

    public void setContacto_proveedor(String contacto_proveedor) {
        this.contacto_proveedor = contacto_proveedor;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getClasificacion_proveedor() {
        return clasificacion_proveedor;
    }

    public void setClasificacion_proveedor(String clasificacion_proveedor) {
        this.clasificacion_proveedor = clasificacion_proveedor;
    }

    public Double getDetalle_sub_total() {
        return detalle_sub_total;
    }

    public void setDetalle_sub_total(Double detalle_sub_total) {
        this.detalle_sub_total = detalle_sub_total;
    }

    public Double getDetalle_valor_iva() {
        return detalle_valor_iva;
    }

    public void setDetalle_valor_iva(Double detalle_valor_iva) {
        this.detalle_valor_iva = detalle_valor_iva;
    }

    public Double getDetalle_total() {
        return detalle_total;
    }

    public void setDetalle_total(Double detalle_total) {
        this.detalle_total = detalle_total;
    }

    public String getDigito() {
        return digito;
    }

    public void setDigito(String digito) {
        this.digito = digito;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getDigito_verificacion() {
        return digito_verificacion;
    }

    public void setDigito_verificacion(String digito_verificacion) {
        this.digito_verificacion = digito_verificacion;
    }

    public Date getFecha_orden() {
        return fecha_orden;
    }

    public void setFecha_orden(Date fecha_orden) {
        this.fecha_orden = fecha_orden;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getMae_tipo_documento_representante() {
        return mae_tipo_documento_representante;
    }

    public void setMae_tipo_documento_representante(String mae_tipo_documento_representante) {
        this.mae_tipo_documento_representante = mae_tipo_documento_representante;
    }

    public String getNaturaleza() {
        return naturaleza;
    }

    public void setNaturaleza(String naturaleza) {
        this.naturaleza = naturaleza;
    }

    public String getNombre_comercial() {
        return nombre_comercial;
    }

    public void setNombre_comercial(String nombre_comercial) {
        this.nombre_comercial = nombre_comercial;
    }

    public String getNaturaleza_proveedor() {
        return naturaleza_proveedor;
    }

    public void setNaturaleza_proveedor(String naturaleza_proveedor) {
        this.naturaleza_proveedor = naturaleza_proveedor;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Integer getPlazo() {
        return plazo;
    }

    public void setPlazo(Integer plazo) {
        this.plazo = plazo;
    }

    public Integer getRow_num() {
        return row_num;
    }

    public void setRow_num(Integer row_num) {
        this.row_num = row_num;
    }

    public String getProveedor_id() {
        return proveedor_id;
    }

    public void setProveedor_id(String proveedor_id) {
        this.proveedor_id = proveedor_id;
    }

    public Double getSub_total() {
        return sub_total;
    }

    public void setSub_total(Double sub_total) {
        this.sub_total = sub_total;
    }

    public Double getPorcentaje_iva() {
        return porcentaje_iva;
    }

    public void setPorcentaje_iva(Double porcentaje_iva) {
        this.porcentaje_iva = porcentaje_iva;
    }

    public String getProceso() {
        return proceso;
    }

    public void setProceso(String proceso) {
        this.proceso = proceso;
    }

    public String getTipo_orden() {
        return tipo_orden;
    }

    public void setTipo_orden(String tipo_orden) {
        this.tipo_orden = tipo_orden;
    }

    public Double getSub_total_sin_iva() {
        return sub_total_sin_iva;
    }

    public void setSub_total_sin_iva(Double sub_total_sin_iva) {
        this.sub_total_sin_iva = sub_total_sin_iva;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getSubgerencia() {
        return subgerencia;
    }

    public void setSubgerencia(String subgerencia) {
        this.subgerencia = subgerencia;
    }

    public String getTipo_identificacion() {
        return tipo_identificacion;
    }

    public void setTipo_identificacion(String tipo_identificacion) {
        this.tipo_identificacion = tipo_identificacion;
    }

    public Double getValor_impuesto_consumo() {
        return valor_impuesto_consumo;
    }

    public void setValor_impuesto_consumo(Double valor_impuesto_consumo) {
        this.valor_impuesto_consumo = valor_impuesto_consumo;
    }

    public Double getValor_retefuente() {
        return valor_retefuente;
    }

    public void setValor_retefuente(Double valor_retefuente) {
        this.valor_retefuente = valor_retefuente;
    }

    public Double getValor_iva() {
        return valor_iva;
    }

    public void setValor_iva(Double valor_iva) {
        this.valor_iva = valor_iva;
    }

    public String getUnidad_medida() {
        return unidad_medida;
    }

    public void setUnidad_medida(String unidad_medida) {
        this.unidad_medida = unidad_medida;
    }

    public Double getValor_descuento() {
        return valor_descuento;
    }

    public void setValor_descuento(Double valor_descuento) {
        this.valor_descuento = valor_descuento;
    }
    
    public Double getValor_adicional() {
        return valor_adicional;
    }

    public void setValor_adicional(Double valor_adicional) {
        this.valor_adicional = valor_adicional;
    }
    
    
    
    @Override
    public String toString() {
        return "OrdenReporte{" + "id=" + id + ", descripcion=" + descripcion +  ", cantidad=" + cantidad + ",valor_unitario=" +valor_unitario + ",valor_adicional=" + valor_adicional + ",acta_fecha=" + acta_fecha + '}';
    }
    
}
