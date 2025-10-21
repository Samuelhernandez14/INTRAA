package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(EvdeCampanas.class)
public abstract class EvdeCampanas_ {

	public static volatile SingularAttribute<EvdeCampanas, String> descripcion;
	public static volatile SingularAttribute<EvdeCampanas, Integer> estado;
	public static volatile ListAttribute<EvdeCampanas, EvdeFormularios> evdeFormulariosList;
	public static volatile SingularAttribute<EvdeCampanas, String> nombre;
	public static volatile SingularAttribute<EvdeCampanas, Date> fechaFin;
	public static volatile SingularAttribute<EvdeCampanas, String> terminalModifica;
	public static volatile SingularAttribute<EvdeCampanas, String> usuarioCrea;
	public static volatile SingularAttribute<EvdeCampanas, Date> fechaInicio;
	public static volatile SingularAttribute<EvdeCampanas, String> terminalCrea;
	public static volatile SingularAttribute<EvdeCampanas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<EvdeCampanas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<EvdeCampanas, Integer> id;
	public static volatile SingularAttribute<EvdeCampanas, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String ESTADO = "estado";
	public static final String EVDE_FORMULARIOS_LIST = "evdeFormulariosList";
	public static final String NOMBRE = "nombre";
	public static final String FECHA_FIN = "fechaFin";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String FECHA_INICIO = "fechaInicio";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

