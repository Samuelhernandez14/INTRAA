package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(HistoricosInforme.class)
public abstract class HistoricosInforme_ {

	public static volatile SingularAttribute<HistoricosInforme, String> descripcionProceso;
	public static volatile SingularAttribute<HistoricosInforme, Integer> estado;
	public static volatile SingularAttribute<HistoricosInforme, Integer> registrosTotal;
	public static volatile ListAttribute<HistoricosInforme, ArchivosInforme> archivosInformeList;
	public static volatile SingularAttribute<HistoricosInforme, Integer> registros;
	public static volatile SingularAttribute<HistoricosInforme, Date> fechaHoraInicio;
	public static volatile SingularAttribute<HistoricosInforme, Integer> registrosProcesados;
	public static volatile SingularAttribute<HistoricosInforme, String> usuarioCrea;
	public static volatile SingularAttribute<HistoricosInforme, String> terminalCrea;
	public static volatile SingularAttribute<HistoricosInforme, Informes> informesId;
	public static volatile SingularAttribute<HistoricosInforme, Date> fechaHoraCrea;
	public static volatile SingularAttribute<HistoricosInforme, Integer> id;
	public static volatile SingularAttribute<HistoricosInforme, String> nombreInforme;
	public static volatile SingularAttribute<HistoricosInforme, Date> fechaHoraFin;

	public static final String DESCRIPCION_PROCESO = "descripcionProceso";
	public static final String ESTADO = "estado";
	public static final String REGISTROS_TOTAL = "registrosTotal";
	public static final String ARCHIVOS_INFORME_LIST = "archivosInformeList";
	public static final String REGISTROS = "registros";
	public static final String FECHA_HORA_INICIO = "fechaHoraInicio";
	public static final String REGISTROS_PROCESADOS = "registrosProcesados";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String INFORMES_ID = "informesId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String NOMBRE_INFORME = "nombreInforme";
	public static final String FECHA_HORA_FIN = "fechaHoraFin";

}

