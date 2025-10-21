package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ReConciliacionRecobrosDetalles.class)
public abstract class ReConciliacionRecobrosDetalles_ {

	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, Integer> item;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, Date> fecServicio;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, String> contratoMunicipio;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, String> conciliado;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, String> numFactura;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, Double> valorRecobro;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, Long> numConciliacion;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, String> nomServicio;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, String> gruServicio;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, Double> valorAPagar;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, Double> valorConcepto;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, String> crefi;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, Integer> idReConciliacionRecobroDetalle;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, Long> numRadica;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, MaConceptosContables> idConceptoContable;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, Long> notaDebito;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, ReConciliacionRecobros> idReConciliacionRecobro;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, String> contratoAfil;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, String> codServicio;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, String> tipoRecobro;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, String> observacion;
	public static volatile SingularAttribute<ReConciliacionRecobrosDetalles, String> enviadoRecobro;

	public static final String ITEM = "item";
	public static final String FEC_SERVICIO = "fecServicio";
	public static final String CONTRATO_MUNICIPIO = "contratoMunicipio";
	public static final String CONCILIADO = "conciliado";
	public static final String NUM_FACTURA = "numFactura";
	public static final String VALOR_RECOBRO = "valorRecobro";
	public static final String NUM_CONCILIACION = "numConciliacion";
	public static final String NOM_SERVICIO = "nomServicio";
	public static final String GRU_SERVICIO = "gruServicio";
	public static final String VALOR_APAGAR = "valorAPagar";
	public static final String VALOR_CONCEPTO = "valorConcepto";
	public static final String CREFI = "crefi";
	public static final String ID_RE_CONCILIACION_RECOBRO_DETALLE = "idReConciliacionRecobroDetalle";
	public static final String NUM_RADICA = "numRadica";
	public static final String ID_CONCEPTO_CONTABLE = "idConceptoContable";
	public static final String NOTA_DEBITO = "notaDebito";
	public static final String ID_RE_CONCILIACION_RECOBRO = "idReConciliacionRecobro";
	public static final String CONTRATO_AFIL = "contratoAfil";
	public static final String COD_SERVICIO = "codServicio";
	public static final String TIPO_RECOBRO = "tipoRecobro";
	public static final String OBSERVACION = "observacion";
	public static final String ENVIADO_RECOBRO = "enviadoRecobro";

}

