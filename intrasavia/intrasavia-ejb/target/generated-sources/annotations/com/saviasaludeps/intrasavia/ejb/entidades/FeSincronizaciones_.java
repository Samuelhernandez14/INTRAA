package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(FeSincronizaciones.class)
public abstract class FeSincronizaciones_ {

	public static volatile SingularAttribute<FeSincronizaciones, String> descripcion;
	public static volatile SingularAttribute<FeSincronizaciones, Integer> tipo;
	public static volatile SingularAttribute<FeSincronizaciones, Integer> estado;
	public static volatile SingularAttribute<FeSincronizaciones, Date> fechaHoraReferenciaFinal;
	public static volatile SingularAttribute<FeSincronizaciones, Integer> duracion;
	public static volatile SingularAttribute<FeSincronizaciones, Date> fechaHoraInicio;
	public static volatile SingularAttribute<FeSincronizaciones, Integer> id;
	public static volatile SingularAttribute<FeSincronizaciones, Date> fechaHoraReferenciaInicial;
	public static volatile SingularAttribute<FeSincronizaciones, Integer> registrosNuevos;
	public static volatile SingularAttribute<FeSincronizaciones, Integer> registrosActualizados;
	public static volatile SingularAttribute<FeSincronizaciones, Date> fechaHoraFin;

	public static final String DESCRIPCION = "descripcion";
	public static final String TIPO = "tipo";
	public static final String ESTADO = "estado";
	public static final String FECHA_HORA_REFERENCIA_FINAL = "fechaHoraReferenciaFinal";
	public static final String DURACION = "duracion";
	public static final String FECHA_HORA_INICIO = "fechaHoraInicio";
	public static final String ID = "id";
	public static final String FECHA_HORA_REFERENCIA_INICIAL = "fechaHoraReferenciaInicial";
	public static final String REGISTROS_NUEVOS = "registrosNuevos";
	public static final String REGISTROS_ACTUALIZADOS = "registrosActualizados";
	public static final String FECHA_HORA_FIN = "fechaHoraFin";

}

