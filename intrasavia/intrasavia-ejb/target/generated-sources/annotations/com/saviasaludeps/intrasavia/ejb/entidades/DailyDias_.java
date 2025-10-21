package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(DailyDias.class)
public abstract class DailyDias_ {

	public static volatile SingularAttribute<DailyDias, Date> fecha;
	public static volatile SingularAttribute<DailyDias, String> terminalModifica;
	public static volatile SingularAttribute<DailyDias, String> usuarioCrea;
	public static volatile SingularAttribute<DailyDias, String> terminalCrea;
	public static volatile ListAttribute<DailyDias, DailyRegistros> dailyRegistrosList;
	public static volatile SingularAttribute<DailyDias, IntAreas> intAreasId;
	public static volatile SingularAttribute<DailyDias, Date> fechaHoraCrea;
	public static volatile SingularAttribute<DailyDias, DailyDaily> dailyDailyId;
	public static volatile SingularAttribute<DailyDias, Integer> id;
	public static volatile SingularAttribute<DailyDias, String> usuarioModifica;

	public static final String FECHA = "fecha";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String DAILY_REGISTROS_LIST = "dailyRegistrosList";
	public static final String INT_AREAS_ID = "intAreasId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String DAILY_DAILY_ID = "dailyDailyId";
	public static final String ID = "id";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

