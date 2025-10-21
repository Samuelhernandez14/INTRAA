package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmCierre.class)
public abstract class CmCierre_ {

	public static volatile SingularAttribute<CmCierre, Date> fechaHoraFinActualiza;
	public static volatile SingularAttribute<CmCierre, Integer> estado;
	public static volatile SingularAttribute<CmCierre, Date> fechaHasta;
	public static volatile SingularAttribute<CmCierre, Date> fechaDesde;
	public static volatile SingularAttribute<CmCierre, Integer> basesDatosId;
	public static volatile SingularAttribute<CmCierre, Empresas> empresasId;
	public static volatile SingularAttribute<CmCierre, Integer> registros;
	public static volatile SingularAttribute<CmCierre, Date> fechaHoraInicioBk;
	public static volatile SingularAttribute<CmCierre, String> usuarioCrea;
	public static volatile SingularAttribute<CmCierre, Date> fechaHoraInicioActualiza;
	public static volatile SingularAttribute<CmCierre, String> terminalCrea;
	public static volatile SingularAttribute<CmCierre, Date> fechaHoraFinBk;
	public static volatile SingularAttribute<CmCierre, Date> fechaHoraCrea;
	public static volatile SingularAttribute<CmCierre, Integer> id;

	public static final String FECHA_HORA_FIN_ACTUALIZA = "fechaHoraFinActualiza";
	public static final String ESTADO = "estado";
	public static final String FECHA_HASTA = "fechaHasta";
	public static final String FECHA_DESDE = "fechaDesde";
	public static final String BASES_DATOS_ID = "basesDatosId";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String REGISTROS = "registros";
	public static final String FECHA_HORA_INICIO_BK = "fechaHoraInicioBk";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String FECHA_HORA_INICIO_ACTUALIZA = "fechaHoraInicioActualiza";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_FIN_BK = "fechaHoraFinBk";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";

}

