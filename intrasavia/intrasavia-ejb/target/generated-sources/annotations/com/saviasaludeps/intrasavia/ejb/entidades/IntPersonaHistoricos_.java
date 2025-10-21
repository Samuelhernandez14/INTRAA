package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(IntPersonaHistoricos.class)
public abstract class IntPersonaHistoricos_ {

	public static volatile SingularAttribute<IntPersonaHistoricos, Integer> maeTipoHistorico;
	public static volatile SingularAttribute<IntPersonaHistoricos, String> descripcion;
	public static volatile SingularAttribute<IntPersonaHistoricos, Date> fecha;
	public static volatile SingularAttribute<IntPersonaHistoricos, String> usuarioCrea;
	public static volatile SingularAttribute<IntPersonaHistoricos, String> terminalCrea;
	public static volatile SingularAttribute<IntPersonaHistoricos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<IntPersonaHistoricos, Integer> id;
	public static volatile SingularAttribute<IntPersonaHistoricos, IntPersonas> personasId;

	public static final String MAE_TIPO_HISTORICO = "maeTipoHistorico";
	public static final String DESCRIPCION = "descripcion";
	public static final String FECHA = "fecha";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";

}

