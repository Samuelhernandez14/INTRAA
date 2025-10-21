package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(TuTutelas.class)
public abstract class TuTutelas_ {

	public static volatile SingularAttribute<TuTutelas, Integer> idPais;
	public static volatile SingularAttribute<TuTutelas, Integer> idMunicipio;
	public static volatile SingularAttribute<TuTutelas, Integer> idTutela;
	public static volatile SingularAttribute<TuTutelas, Integer> idDepartamento;
	public static volatile SingularAttribute<TuTutelas, String> terminalModifica;
	public static volatile SingularAttribute<TuTutelas, String> usuarioCrea;
	public static volatile SingularAttribute<TuTutelas, Integer> idEstadoTutelaActual;
	public static volatile SingularAttribute<TuTutelas, Integer> idAfiliado;
	public static volatile SingularAttribute<TuTutelas, String> terminalCrea;
	public static volatile SingularAttribute<TuTutelas, Integer> idEstadoActual;
	public static volatile SingularAttribute<TuTutelas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<TuTutelas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<TuTutelas, Integer> id;
	public static volatile SingularAttribute<TuTutelas, String> numeroRadicado;
	public static volatile SingularAttribute<TuTutelas, String> usuarioModifica;

	public static final String ID_PAIS = "idPais";
	public static final String ID_MUNICIPIO = "idMunicipio";
	public static final String ID_TUTELA = "idTutela";
	public static final String ID_DEPARTAMENTO = "idDepartamento";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String ID_ESTADO_TUTELA_ACTUAL = "idEstadoTutelaActual";
	public static final String ID_AFILIADO = "idAfiliado";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String ID_ESTADO_ACTUAL = "idEstadoActual";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String NUMERO_RADICADO = "numeroRadicado";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

