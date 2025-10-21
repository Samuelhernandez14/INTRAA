package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(FiAdjuntos.class)
public abstract class FiAdjuntos_ {

	public static volatile SingularAttribute<FiAdjuntos, Integer> maeTipo;
	public static volatile SingularAttribute<FiAdjuntos, String> usuarioCrea;
	public static volatile SingularAttribute<FiAdjuntos, String> archivo;
	public static volatile SingularAttribute<FiAdjuntos, String> ruta;
	public static volatile SingularAttribute<FiAdjuntos, String> terminalCrea;
	public static volatile SingularAttribute<FiAdjuntos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<FiAdjuntos, FiOrdenes> fiOrdenesId;
	public static volatile SingularAttribute<FiAdjuntos, Integer> id;
	public static volatile SingularAttribute<FiAdjuntos, String> nombre;

	public static final String MAE_TIPO = "maeTipo";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String ARCHIVO = "archivo";
	public static final String RUTA = "ruta";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FI_ORDENES_ID = "fiOrdenesId";
	public static final String ID = "id";
	public static final String NOMBRE = "nombre";

}

