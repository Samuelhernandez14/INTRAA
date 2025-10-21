package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PqeCasosSeguimiento.class)
public abstract class PqeCasosSeguimiento_ {

	public static volatile SingularAttribute<PqeCasosSeguimiento, Date> fecSolucion;
	public static volatile SingularAttribute<PqeCasosSeguimiento, String> codUsuario;
	public static volatile SingularAttribute<PqeCasosSeguimiento, Integer> numSeguimiento;
	public static volatile SingularAttribute<PqeCasosSeguimiento, String> nomUsuario;
	public static volatile SingularAttribute<PqeCasosSeguimiento, MaEstadosPqrsf> idEstadoPqrsf;
	public static volatile SingularAttribute<PqeCasosSeguimiento, MaMotivosPqrsf> idRespuestaPqrsf;
	public static volatile SingularAttribute<PqeCasosSeguimiento, Date> fecEnvio;
	public static volatile SingularAttribute<PqeCasosSeguimiento, Integer> numCaso;
	public static volatile SingularAttribute<PqeCasosSeguimiento, String> courier;
	public static volatile SingularAttribute<PqeCasosSeguimiento, Date> fecTramite;
	public static volatile SingularAttribute<PqeCasosSeguimiento, String> numGuia;
	public static volatile SingularAttribute<PqeCasosSeguimiento, Integer> idPqeCasoSeguimiento;
	public static volatile SingularAttribute<PqeCasosSeguimiento, String> obsSeguimiento;
	public static volatile SingularAttribute<PqeCasosSeguimiento, String> nomUsuarioRegistra;
	public static volatile SingularAttribute<PqeCasosSeguimiento, Date> fecSeguimiento;
	public static volatile SingularAttribute<PqeCasosSeguimiento, PqeCasos> idPqeCaso;

	public static final String FEC_SOLUCION = "fecSolucion";
	public static final String COD_USUARIO = "codUsuario";
	public static final String NUM_SEGUIMIENTO = "numSeguimiento";
	public static final String NOM_USUARIO = "nomUsuario";
	public static final String ID_ESTADO_PQRSF = "idEstadoPqrsf";
	public static final String ID_RESPUESTA_PQRSF = "idRespuestaPqrsf";
	public static final String FEC_ENVIO = "fecEnvio";
	public static final String NUM_CASO = "numCaso";
	public static final String COURIER = "courier";
	public static final String FEC_TRAMITE = "fecTramite";
	public static final String NUM_GUIA = "numGuia";
	public static final String ID_PQE_CASO_SEGUIMIENTO = "idPqeCasoSeguimiento";
	public static final String OBS_SEGUIMIENTO = "obsSeguimiento";
	public static final String NOM_USUARIO_REGISTRA = "nomUsuarioRegistra";
	public static final String FEC_SEGUIMIENTO = "fecSeguimiento";
	public static final String ID_PQE_CASO = "idPqeCaso";

}

