package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(RexRecobros.class)
public abstract class RexRecobros_ {

	public static volatile SingularAttribute<RexRecobros, Integer> idRecobro;
	public static volatile ListAttribute<RexRecobros, RexRecobrosDetalles> rexRecobrosDetallesList;
	public static volatile SingularAttribute<RexRecobros, String> conciliado;
	public static volatile SingularAttribute<RexRecobros, String> numFactura;
	public static volatile SingularAttribute<RexRecobros, Long> valorRecobro;
	public static volatile SingularAttribute<RexRecobros, String> nomServicio;
	public static volatile SingularAttribute<RexRecobros, String> numFacturaEntidad;
	public static volatile SingularAttribute<RexRecobros, String> razonSocial;
	public static volatile SingularAttribute<RexRecobros, Long> numAutorizacion;
	public static volatile SingularAttribute<RexRecobros, String> origenRecobro;
	public static volatile SingularAttribute<RexRecobros, Integer> numEnvio;
	public static volatile SingularAttribute<RexRecobros, Date> fecAuditoria;
	public static volatile SingularAttribute<RexRecobros, String> contratoAfil;
	public static volatile SingularAttribute<RexRecobros, Date> fecProceso;
	public static volatile SingularAttribute<RexRecobros, String> auditoria;
	public static volatile SingularAttribute<RexRecobros, String> tipoRecobro;
	public static volatile SingularAttribute<RexRecobros, String> enviadoRecobro;
	public static volatile SingularAttribute<RexRecobros, String> codMunicipio;
	public static volatile SingularAttribute<RexRecobros, String> nitIps;
	public static volatile SingularAttribute<RexRecobros, Date> fechaRecuperacion;
	public static volatile SingularAttribute<RexRecobros, Integer> item;
	public static volatile SingularAttribute<RexRecobros, Date> fecServicio;
	public static volatile SingularAttribute<RexRecobros, Integer> idIps;
	public static volatile SingularAttribute<RexRecobros, String> contratoMunicipio;
	public static volatile SingularAttribute<RexRecobros, MaMunicipios> idMunicipio;
	public static volatile SingularAttribute<RexRecobros, Date> fecRecobro;
	public static volatile SingularAttribute<RexRecobros, String> clasificado;
	public static volatile SingularAttribute<RexRecobros, Long> valorRecuperado;
	public static volatile SingularAttribute<RexRecobros, Integer> idAnexo4;
	public static volatile SingularAttribute<RexRecobros, Long> numRadica;
	public static volatile SingularAttribute<RexRecobros, Integer> idAfiliado;
	public static volatile SingularAttribute<RexRecobros, String> observaciones;
	public static volatile SingularAttribute<RexRecobros, String> codGrupo;
	public static volatile SingularAttribute<RexRecobros, Integer> cantidad;
	public static volatile SingularAttribute<RexRecobros, MaServicios> idServicio;
	public static volatile SingularAttribute<RexRecobros, String> codServicio;

	public static final String ID_RECOBRO = "idRecobro";
	public static final String REX_RECOBROS_DETALLES_LIST = "rexRecobrosDetallesList";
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
	public static final String ID_IPS = "idIps";
	public static final String CONTRATO_MUNICIPIO = "contratoMunicipio";
	public static final String ID_MUNICIPIO = "idMunicipio";
	public static final String FEC_RECOBRO = "fecRecobro";
	public static final String CLASIFICADO = "clasificado";
	public static final String VALOR_RECUPERADO = "valorRecuperado";
	public static final String ID_ANEXO4 = "idAnexo4";
	public static final String NUM_RADICA = "numRadica";
	public static final String ID_AFILIADO = "idAfiliado";
	public static final String OBSERVACIONES = "observaciones";
	public static final String COD_GRUPO = "codGrupo";
	public static final String CANTIDAD = "cantidad";
	public static final String ID_SERVICIO = "idServicio";
	public static final String COD_SERVICIO = "codServicio";

}

