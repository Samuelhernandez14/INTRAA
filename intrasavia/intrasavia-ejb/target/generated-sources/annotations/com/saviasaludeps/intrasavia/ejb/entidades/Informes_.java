package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Informes.class)
public abstract class Informes_ {

	public static volatile SingularAttribute<Informes, String> descripcion;
	public static volatile SingularAttribute<Informes, Integer> tipo;
	public static volatile SingularAttribute<Informes, Integer> estado;
	public static volatile SingularAttribute<Informes, Date> fechaHoraGeneracion;
	public static volatile SingularAttribute<Informes, Date> fechaHoraProgramado;
	public static volatile SingularAttribute<Informes, BasesDatos> basesDatosId;
	public static volatile SingularAttribute<Informes, Empresas> empresasId;
	public static volatile SingularAttribute<Informes, String> nombre;
	public static volatile ListAttribute<Informes, InformesZonas> informesZonasList;
	public static volatile SingularAttribute<Informes, String> terminalModifica;
	public static volatile SingularAttribute<Informes, String> usuarioCrea;
	public static volatile ListAttribute<Informes, Campos> camposList;
	public static volatile SingularAttribute<Informes, Boolean> grafico;
	public static volatile SingularAttribute<Informes, Date> horasPeriodicidad;
	public static volatile SingularAttribute<Informes, String> diasPeriodicidad;
	public static volatile SingularAttribute<Informes, String> terminalCrea;
	public static volatile SingularAttribute<Informes, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Informes, String> preguntas;
	public static volatile SingularAttribute<Informes, Date> fechaHoraModifica;
	public static volatile SingularAttribute<Informes, Integer> id;
	public static volatile ListAttribute<Informes, HistoricosInforme> historicosInformeList;
	public static volatile SingularAttribute<Informes, String> tablas;
	public static volatile SingularAttribute<Informes, String> usuarioModifica;
	public static volatile SingularAttribute<Informes, Boolean> activo;

	public static final String DESCRIPCION = "descripcion";
	public static final String TIPO = "tipo";
	public static final String ESTADO = "estado";
	public static final String FECHA_HORA_GENERACION = "fechaHoraGeneracion";
	public static final String FECHA_HORA_PROGRAMADO = "fechaHoraProgramado";
	public static final String BASES_DATOS_ID = "basesDatosId";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String NOMBRE = "nombre";
	public static final String INFORMES_ZONAS_LIST = "informesZonasList";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String CAMPOS_LIST = "camposList";
	public static final String GRAFICO = "grafico";
	public static final String HORAS_PERIODICIDAD = "horasPeriodicidad";
	public static final String DIAS_PERIODICIDAD = "diasPeriodicidad";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String PREGUNTAS = "preguntas";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String HISTORICOS_INFORME_LIST = "historicosInformeList";
	public static final String TABLAS = "tablas";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";

}

