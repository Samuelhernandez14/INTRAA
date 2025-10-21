package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ReRecobros.class)
public abstract class ReRecobros_ {

	public static volatile SingularAttribute<ReRecobros, Integer> idReRecobros;
	public static volatile SingularAttribute<ReRecobros, String> conciliado;
	public static volatile SingularAttribute<ReRecobros, String> numFactura;
	public static volatile SingularAttribute<ReRecobros, Long> valorRecobro;
	public static volatile SingularAttribute<ReRecobros, String> nomServicio;
	public static volatile SingularAttribute<ReRecobros, String> numFacturaEntidad;
	public static volatile SingularAttribute<ReRecobros, String> razonSocial;
	public static volatile SingularAttribute<ReRecobros, Long> numAutorizacion;
	public static volatile SingularAttribute<ReRecobros, String> origenRecobro;
	public static volatile SingularAttribute<ReRecobros, Integer> numEnvio;
	public static volatile SingularAttribute<ReRecobros, Date> fecAuditoria;
	public static volatile SingularAttribute<ReRecobros, String> contratoAfil;
	public static volatile SingularAttribute<ReRecobros, Date> fecProceso;
	public static volatile SingularAttribute<ReRecobros, String> auditoria;
	public static volatile SingularAttribute<ReRecobros, String> tipoRecobro;
	public static volatile SingularAttribute<ReRecobros, String> enviadoRecobro;
	public static volatile SingularAttribute<ReRecobros, String> codMunicipio;
	public static volatile SingularAttribute<ReRecobros, String> nitIps;
	public static volatile SingularAttribute<ReRecobros, Date> fechaRecuperacion;
	public static volatile SingularAttribute<ReRecobros, Integer> item;
	public static volatile SingularAttribute<ReRecobros, Date> fecServicio;
	public static volatile SingularAttribute<ReRecobros, String> contratoMunicipio;
	public static volatile SingularAttribute<ReRecobros, MaMunicipios> idMunicipio;
	public static volatile SingularAttribute<ReRecobros, Date> fecRecobro;
	public static volatile SingularAttribute<ReRecobros, String> clasificado;
	public static volatile SingularAttribute<ReRecobros, Long> valorRecuperado;
	public static volatile SingularAttribute<ReRecobros, Long> numRadica;
	public static volatile SingularAttribute<ReRecobros, String> observaciones;
	public static volatile ListAttribute<ReRecobros, ReRecobrosDetalle> reRecobrosDetalleList;
	public static volatile SingularAttribute<ReRecobros, String> codGrupo;
	public static volatile SingularAttribute<ReRecobros, Integer> cantidad;
	public static volatile SingularAttribute<ReRecobros, String> codServicio;

	public static final String ID_RE_RECOBROS = "idReRecobros";
	public static final String CONCILIADO = "conciliado";
	public static final String NUM_FACTURA = "numFactura";
	public static final String VALOR_RECOBRO = "valorRecobro";
	public static final String NOM_SERVICIO = "nomServicio";
	public static final String NUM_FACTURA_ENTIDAD = "numFacturaEntidad";
	public static final String RAZON_SOCIAL = "razonSocial";
	public static final String NUM_AUTORIZACION = "numAutorizacion";
	public static final String ORIGEN_RECOBRO = "origenRecobro";
	public static final String NUM_ENVIO = "numEnvio";
	public static final String FEC_AUDITORIA = "fecAuditoria";
	public static final String CONTRATO_AFIL = "contratoAfil";
	public static final String FEC_PROCESO = "fecProceso";
	public static final String AUDITORIA = "auditoria";
	public static final String TIPO_RECOBRO = "tipoRecobro";
	public static final String ENVIADO_RECOBRO = "enviadoRecobro";
	public static final String COD_MUNICIPIO = "codMunicipio";
	public static final String NIT_IPS = "nitIps";
	public static final String FECHA_RECUPERACION = "fechaRecuperacion";
	public static final String ITEM = "item";
	public static final String FEC_SERVICIO = "fecServicio";
	public static final String CONTRATO_MUNICIPIO = "contratoMunicipio";
	public static final String ID_MUNICIPIO = "idMunicipio";
	public static final String FEC_RECOBRO = "fecRecobro";
	public static final String CLASIFICADO = "clasificado";
	public static final String VALOR_RECUPERADO = "valorRecuperado";
	public static final String NUM_RADICA = "numRadica";
	public static final String OBSERVACIONES = "observaciones";
	public static final String RE_RECOBROS_DETALLE_LIST = "reRecobrosDetalleList";
	public static final String COD_GRUPO = "codGrupo";
	public static final String CANTIDAD = "cantidad";
	public static final String COD_SERVICIO = "codServicio";

}

