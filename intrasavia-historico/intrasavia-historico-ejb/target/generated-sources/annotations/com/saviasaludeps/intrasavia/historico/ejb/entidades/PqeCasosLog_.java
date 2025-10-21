package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PqeCasosLog.class)
public abstract class PqeCasosLog_ {

	public static volatile SingularAttribute<PqeCasosLog, Integer> idPqeCasoLog;
	public static volatile SingularAttribute<PqeCasosLog, String> datoAnterior;
	public static volatile SingularAttribute<PqeCasosLog, String> nomCampo;
	public static volatile SingularAttribute<PqeCasosLog, String> datoNuevo;
	public static volatile SingularAttribute<PqeCasosLog, Integer> numCaso;
	public static volatile SingularAttribute<PqeCasosLog, Integer> idLogCaso;
	public static volatile SingularAttribute<PqeCasosLog, String> nomUsuario;
	public static volatile SingularAttribute<PqeCasosLog, Date> fecProceso;
	public static volatile SingularAttribute<PqeCasosLog, PqeCasos> idPqeCaso;

	public static final String ID_PQE_CASO_LOG = "idPqeCasoLog";
	public static final String DATO_ANTERIOR = "datoAnterior";
	public static final String NOM_CAMPO = "nomCampo";
	public static final String DATO_NUEVO = "datoNuevo";
	public static final String NUM_CASO = "numCaso";
	public static final String ID_LOG_CASO = "idLogCaso";
	public static final String NOM_USUARIO = "nomUsuario";
	public static final String FEC_PROCESO = "fecProceso";
	public static final String ID_PQE_CASO = "idPqeCaso";

}

