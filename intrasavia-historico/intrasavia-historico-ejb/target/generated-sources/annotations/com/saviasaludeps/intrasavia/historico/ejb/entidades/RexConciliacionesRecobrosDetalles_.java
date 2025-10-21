package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(RexConciliacionesRecobrosDetalles.class)
public abstract class RexConciliacionesRecobrosDetalles_ {

	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, String> conciliado;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, String> numFactura;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, Double> valorRecobro;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, Long> numConciliacion;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, String> nomServicio;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, Double> valorAPagar;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, Integer> idConciliacionRecobroDetalle;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, Long> notaDebito;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, String> contratoAfil;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, String> tipoRecobro;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, String> observacion;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, String> enviadoRecobro;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, Integer> item;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, Date> fecServicio;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, String> contratoMunicipio;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, MaMunicipios> idMunicipio;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, RexConciliacionesRecobros> idConciliacionRecobro;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, String> gruServicio;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, Double> valorConcepto;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, String> crefi;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, Long> numRadica;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, Integer> idAfiliado;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, Integer> idConceptoContable;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, MaServicios> idServicio;
	public static volatile SingularAttribute<RexConciliacionesRecobrosDetalles, String> codServicio;

	public static final String CONCILIADO = "conciliado";
	public static final String NUM_FACTURA = "numFactura";
	public static final String VALOR_RECOBRO = "valorRecobro";
	public static final String NUM_CONCILIACION = "numConciliacion";
	public static final String NOM_SERVICIO = "nomServicio";
	public static final String VALOR_APAGAR = "valorAPagar";
	public static final String ID_CONCILIACION_RECOBRO_DETALLE = "idConciliacionRecobroDetalle";
	public static final String NOTA_DEBITO = "notaDebito";
	public static final String CONTRATO_AFIL = "contratoAfil";
	public static final String TIPO_RECOBRO = "tipoRecobro";
	public static final String OBSERVACION = "observacion";
	public static final String ENVIADO_RECOBRO = "enviadoRecobro";
	public static final String ITEM = "item";
	public static final String FEC_SERVICIO = "fecServicio";
	public static final String CONTRATO_MUNICIPIO = "contratoMunicipio";
	public static final String ID_MUNICIPIO = "idMunicipio";
	public static final String ID_CONCILIACION_RECOBRO = "idConciliacionRecobro";
	public static final String GRU_SERVICIO = "gruServicio";
	public static final String VALOR_CONCEPTO = "valorConcepto";
	public static final String CREFI = "crefi";
	public static final String NUM_RADICA = "numRadica";
	public static final String ID_AFILIADO = "idAfiliado";
	public static final String ID_CONCEPTO_CONTABLE = "idConceptoContable";
	public static final String ID_SERVICIO = "idServicio";
	public static final String COD_SERVICIO = "codServicio";

}

