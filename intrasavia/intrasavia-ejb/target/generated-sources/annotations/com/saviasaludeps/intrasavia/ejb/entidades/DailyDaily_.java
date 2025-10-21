package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(DailyDaily.class)
public abstract class DailyDaily_ {

	public static volatile SingularAttribute<DailyDaily, String> terminalModifica;
	public static volatile SingularAttribute<DailyDaily, String> periodicidad;
	public static volatile SingularAttribute<DailyDaily, String> usuarioCrea;
	public static volatile ListAttribute<DailyDaily, DailyDias> dailyDiasList;
	public static volatile SingularAttribute<DailyDaily, String> terminalCrea;
	public static volatile SingularAttribute<DailyDaily, String> dias;
	public static volatile SingularAttribute<DailyDaily, IntAreas> intAreasId;
	public static volatile SingularAttribute<DailyDaily, Date> fechaHoraCrea;
	public static volatile SingularAttribute<DailyDaily, Integer> id;
	public static volatile SingularAttribute<DailyDaily, String> nombre;
	public static volatile SingularAttribute<DailyDaily, String> usuarioModifica;

	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String PERIODICIDAD = "periodicidad";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String DAILY_DIAS_LIST = "dailyDiasList";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String DIAS = "dias";
	public static final String INT_AREAS_ID = "intAreasId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String NOMBRE = "nombre";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

