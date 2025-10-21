package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(IntAreas.class)
public abstract class IntAreas_ {

	public static volatile SingularAttribute<IntAreas, String> descripcion;
	public static volatile ListAttribute<IntAreas, DailyDaily> dailyDailyList;
	public static volatile SingularAttribute<IntAreas, IntAreas> areasId;
	public static volatile ListAttribute<IntAreas, GpProyectos> gpProyectosList;
	public static volatile SingularAttribute<IntAreas, GnEmpresas> empresasId;
	public static volatile SingularAttribute<IntAreas, Integer> maeTipoArea;
	public static volatile SingularAttribute<IntAreas, String> nombre;
	public static volatile SingularAttribute<IntAreas, String> terminalModifica;
	public static volatile SingularAttribute<IntAreas, String> usuarioCrea;
	public static volatile ListAttribute<IntAreas, DailyDias> dailyDiasList;
	public static volatile SingularAttribute<IntAreas, String> terminalCrea;
	public static volatile ListAttribute<IntAreas, IntAreas> intAreasList;
	public static volatile SingularAttribute<IntAreas, Date> fechaHoraCrea;
	public static volatile ListAttribute<IntAreas, FiOrdenes> fiOrdenesList;
	public static volatile SingularAttribute<IntAreas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<IntAreas, Integer> id;
	public static volatile SingularAttribute<IntAreas, IntPersonas> personasId;
	public static volatile ListAttribute<IntAreas, IntPersonas> intPersonasList;
	public static volatile SingularAttribute<IntAreas, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String DAILY_DAILY_LIST = "dailyDailyList";
	public static final String AREAS_ID = "areasId";
	public static final String GP_PROYECTOS_LIST = "gpProyectosList";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String MAE_TIPO_AREA = "maeTipoArea";
	public static final String NOMBRE = "nombre";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String DAILY_DIAS_LIST = "dailyDiasList";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String INT_AREAS_LIST = "intAreasList";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FI_ORDENES_LIST = "fiOrdenesList";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String INT_PERSONAS_LIST = "intPersonasList";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

