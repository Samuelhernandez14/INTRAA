package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PeGestiones.class)
public abstract class PeGestiones_ {

	public static volatile SingularAttribute<PeGestiones, String> descripcion;
	public static volatile SingularAttribute<PeGestiones, Integer> tipo;
	public static volatile SingularAttribute<PeGestiones, String> usuarioCrea;
	public static volatile SingularAttribute<PeGestiones, String> terminalCrea;
	public static volatile SingularAttribute<PeGestiones, Usuarios> usuariosId;
	public static volatile SingularAttribute<PeGestiones, Date> fechaHoraCrea;
	public static volatile SingularAttribute<PeGestiones, PeAfiliadosProgramas> peAfiliadosProgramasId;
	public static volatile SingularAttribute<PeGestiones, Integer> id;
	public static volatile ListAttribute<PeGestiones, PeAdjuntos> peAdjuntosList;

	public static final String DESCRIPCION = "descripcion";
	public static final String TIPO = "tipo";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String USUARIOS_ID = "usuariosId";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String PE_AFILIADOS_PROGRAMAS_ID = "peAfiliadosProgramasId";
	public static final String ID = "id";
	public static final String PE_ADJUNTOS_LIST = "peAdjuntosList";

}

