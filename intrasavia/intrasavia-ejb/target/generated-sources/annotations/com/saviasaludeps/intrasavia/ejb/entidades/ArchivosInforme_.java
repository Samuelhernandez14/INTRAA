package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(ArchivosInforme.class)
public abstract class ArchivosInforme_ {

	public static volatile SingularAttribute<ArchivosInforme, Integer> tipo;
	public static volatile SingularAttribute<ArchivosInforme, HistoricosInforme> historicosInformeId;
	public static volatile SingularAttribute<ArchivosInforme, String> archivo;
	public static volatile SingularAttribute<ArchivosInforme, String> ruta;
	public static volatile SingularAttribute<ArchivosInforme, Date> fechaHoraCrea;
	public static volatile SingularAttribute<ArchivosInforme, Integer> id;

	public static final String TIPO = "tipo";
	public static final String HISTORICOS_INFORME_ID = "historicosInformeId";
	public static final String ARCHIVO = "archivo";
	public static final String RUTA = "ruta";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";

}

