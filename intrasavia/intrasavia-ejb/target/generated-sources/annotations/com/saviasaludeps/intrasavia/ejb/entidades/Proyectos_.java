package com.saviasaludeps.intrasavia.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Proyectos.class)
public abstract class Proyectos_ {

	public static volatile SingularAttribute<Proyectos, String> descripcion;
	public static volatile SingularAttribute<Proyectos, Integer> estado;
	public static volatile SingularAttribute<Proyectos, Areas> areasId;
	public static volatile SingularAttribute<Proyectos, BigDecimal> costo;
	public static volatile SingularAttribute<Proyectos, Empresas> empresasId;
	public static volatile SingularAttribute<Proyectos, String> nombre;
	public static volatile SingularAttribute<Proyectos, Date> fechaFin;
	public static volatile SingularAttribute<Proyectos, Proveedores> proveedoresId;
	public static volatile SingularAttribute<Proyectos, String> terminalModifica;
	public static volatile SingularAttribute<Proyectos, Date> fechaFinReal;
	public static volatile SingularAttribute<Proyectos, String> usuarioCrea;
	public static volatile SingularAttribute<Proyectos, PcContratos> pcContratosId;
	public static volatile SingularAttribute<Proyectos, Date> fechaInicio;
	public static volatile SingularAttribute<Proyectos, String> terminalCrea;
	public static volatile SingularAttribute<Proyectos, Integer> avance;
	public static volatile SingularAttribute<Proyectos, Date> fechaInicioReal;
	public static volatile SingularAttribute<Proyectos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Proyectos, Date> fechaHoraModifica;
	public static volatile SingularAttribute<Proyectos, Integer> id;
	public static volatile SingularAttribute<Proyectos, Personas> personasId;
	public static volatile SingularAttribute<Proyectos, Sistemas> sistemasId;
	public static volatile SingularAttribute<Proyectos, String> usuarioModifica;
	public static volatile ListAttribute<Proyectos, Tareas> tareasList;

	public static final String DESCRIPCION = "descripcion";
	public static final String ESTADO = "estado";
	public static final String AREAS_ID = "areasId";
	public static final String COSTO = "costo";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String NOMBRE = "nombre";
	public static final String FECHA_FIN = "fechaFin";
	public static final String PROVEEDORES_ID = "proveedoresId";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String FECHA_FIN_REAL = "fechaFinReal";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PC_CONTRATOS_ID = "pcContratosId";
	public static final String FECHA_INICIO = "fechaInicio";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String AVANCE = "avance";
	public static final String FECHA_INICIO_REAL = "fechaInicioReal";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String PERSONAS_ID = "personasId";
	public static final String SISTEMAS_ID = "sistemasId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String TAREAS_LIST = "tareasList";

}

