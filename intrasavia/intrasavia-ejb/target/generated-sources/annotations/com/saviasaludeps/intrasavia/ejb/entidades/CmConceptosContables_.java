package com.saviasaludeps.intrasavia.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmConceptosContables.class)
public abstract class CmConceptosContables_ {

	public static volatile SingularAttribute<CmConceptosContables, String> usuarioCrea;
	public static volatile SingularAttribute<CmConceptosContables, String> terminalCrea;
	public static volatile SingularAttribute<CmConceptosContables, Integer> idConcepto;
	public static volatile SingularAttribute<CmConceptosContables, CmDetalles> cmDetallesId;
	public static volatile SingularAttribute<CmConceptosContables, Date> fechaHoraCrea;
	public static volatile SingularAttribute<CmConceptosContables, String> nombreConcepto;
	public static volatile SingularAttribute<CmConceptosContables, Integer> id;
	public static volatile SingularAttribute<CmConceptosContables, BigDecimal> porcentaje;
	public static volatile SingularAttribute<CmConceptosContables, String> codigoMunicipio;
	public static volatile SingularAttribute<CmConceptosContables, String> municipioAfiliado;

	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String ID_CONCEPTO = "idConcepto";
	public static final String CM_DETALLES_ID = "cmDetallesId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String NOMBRE_CONCEPTO = "nombreConcepto";
	public static final String ID = "id";
	public static final String PORCENTAJE = "porcentaje";
	public static final String CODIGO_MUNICIPIO = "codigoMunicipio";
	public static final String MUNICIPIO_AFILIADO = "municipioAfiliado";

}

