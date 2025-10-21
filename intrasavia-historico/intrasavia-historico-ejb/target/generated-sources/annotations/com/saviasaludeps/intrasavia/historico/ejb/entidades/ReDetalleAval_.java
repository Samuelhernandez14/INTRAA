package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ReDetalleAval.class)
public abstract class ReDetalleAval_ {

	public static volatile SingularAttribute<ReDetalleAval, String> tipoId;
	public static volatile SingularAttribute<ReDetalleAval, String> apellido2;
	public static volatile SingularAttribute<ReDetalleAval, String> apellido1;
	public static volatile SingularAttribute<ReDetalleAval, Date> fecDocumento;
	public static volatile SingularAttribute<ReDetalleAval, String> numeroId;
	public static volatile SingularAttribute<ReDetalleAval, Long> valorRecobro;
	public static volatile SingularAttribute<ReDetalleAval, String> nombre2;
	public static volatile SingularAttribute<ReDetalleAval, String> nombre1;
	public static volatile SingularAttribute<ReDetalleAval, String> numRecobro;
	public static volatile SingularAttribute<ReDetalleAval, String> tipoPrestacion;
	public static volatile SingularAttribute<ReDetalleAval, Date> fecCompensacion;
	public static volatile SingularAttribute<ReDetalleAval, String> numAval;
	public static volatile SingularAttribute<ReDetalleAval, Integer> idDetalleAval;
	public static volatile SingularAttribute<ReDetalleAval, String> numEnvio;
	public static volatile SingularAttribute<ReDetalleAval, Long> valorNoAcuerdo;
	public static volatile SingularAttribute<ReDetalleAval, Long> valorEnSap;
	public static volatile SingularAttribute<ReDetalleAval, String> sapNumDocumento;
	public static volatile SingularAttribute<ReDetalleAval, Long> valorAceptadoEps;
	public static volatile SingularAttribute<ReDetalleAval, String> sapCompensacion;
	public static volatile SingularAttribute<ReDetalleAval, Long> difCuentamedicaSap;
	public static volatile SingularAttribute<ReDetalleAval, Long> valorTotalObjeciones;
	public static volatile SingularAttribute<ReDetalleAval, String> observacion;
	public static volatile SingularAttribute<ReDetalleAval, Long> valorAceptadoSssa;

	public static final String TIPO_ID = "tipoId";
	public static final String APELLIDO2 = "apellido2";
	public static final String APELLIDO1 = "apellido1";
	public static final String FEC_DOCUMENTO = "fecDocumento";
	public static final String NUMERO_ID = "numeroId";
	public static final String VALOR_RECOBRO = "valorRecobro";
	public static final String NOMBRE2 = "nombre2";
	public static final String NOMBRE1 = "nombre1";
	public static final String NUM_RECOBRO = "numRecobro";
	public static final String TIPO_PRESTACION = "tipoPrestacion";
	public static final String FEC_COMPENSACION = "fecCompensacion";
	public static final String NUM_AVAL = "numAval";
	public static final String ID_DETALLE_AVAL = "idDetalleAval";
	public static final String NUM_ENVIO = "numEnvio";
	public static final String VALOR_NO_ACUERDO = "valorNoAcuerdo";
	public static final String VALOR_EN_SAP = "valorEnSap";
	public static final String SAP_NUM_DOCUMENTO = "sapNumDocumento";
	public static final String VALOR_ACEPTADO_EPS = "valorAceptadoEps";
	public static final String SAP_COMPENSACION = "sapCompensacion";
	public static final String DIF_CUENTAMEDICA_SAP = "difCuentamedicaSap";
	public static final String VALOR_TOTAL_OBJECIONES = "valorTotalObjeciones";
	public static final String OBSERVACION = "observacion";
	public static final String VALOR_ACEPTADO_SSSA = "valorAceptadoSssa";

}

