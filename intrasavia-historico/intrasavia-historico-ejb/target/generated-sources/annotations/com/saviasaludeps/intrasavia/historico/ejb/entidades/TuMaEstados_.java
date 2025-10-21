package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(TuMaEstados.class)
public abstract class TuMaEstados_ {

	public static volatile SingularAttribute<TuMaEstados, String> nombre;
	public static volatile SingularAttribute<TuMaEstados, Integer> idMaEstado;
	public static volatile SingularAttribute<TuMaEstados, String> terminalModifica;
	public static volatile SingularAttribute<TuMaEstados, String> usuarioCrea;
	public static volatile SingularAttribute<TuMaEstados, String> estadosAsociados;
	public static volatile SingularAttribute<TuMaEstados, String> terminalCrea;
	public static volatile SingularAttribute<TuMaEstados, Integer> idRolResponsable;
	public static volatile SingularAttribute<TuMaEstados, Date> fechaHoraCrea;
	public static volatile SingularAttribute<TuMaEstados, Date> fechaHoraModifica;
	public static volatile SingularAttribute<TuMaEstados, Integer> id;
	public static volatile SingularAttribute<TuMaEstados, Boolean> repartoAutomatico;
	public static volatile SingularAttribute<TuMaEstados, String> usuarioModifica;
	public static volatile SingularAttribute<TuMaEstados, Boolean> activo;
	public static volatile SingularAttribute<TuMaEstados, Integer> idGrupo;

	public static final String NOMBRE = "nombre";
	public static final String ID_MA_ESTADO = "idMaEstado";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String ESTADOS_ASOCIADOS = "estadosAsociados";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String ID_ROL_RESPONSABLE = "idRolResponsable";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String REPARTO_AUTOMATICO = "repartoAutomatico";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";
	public static final String ID_GRUPO = "idGrupo";

}

