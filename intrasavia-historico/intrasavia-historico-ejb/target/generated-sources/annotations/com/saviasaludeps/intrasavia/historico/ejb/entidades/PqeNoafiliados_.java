package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(PqeNoafiliados.class)
public abstract class PqeNoafiliados_ {

	public static volatile SingularAttribute<PqeNoafiliados, String> segundoNombre;
	public static volatile SingularAttribute<PqeNoafiliados, String> primerNombre;
	public static volatile SingularAttribute<PqeNoafiliados, String> primerApellido;
	public static volatile SingularAttribute<PqeNoafiliados, Integer> contratoNoafil;
	public static volatile SingularAttribute<PqeNoafiliados, String> segundoApellido;
	public static volatile SingularAttribute<PqeNoafiliados, String> emailNoafiliado;
	public static volatile SingularAttribute<PqeNoafiliados, Integer> edadNoafiliado;
	public static volatile SingularAttribute<PqeNoafiliados, String> docNoafiliado;
	public static volatile SingularAttribute<PqeNoafiliados, String> dirNoafiliado;
	public static volatile SingularAttribute<PqeNoafiliados, Integer> idPqeNoafiliado;
	public static volatile SingularAttribute<PqeNoafiliados, String> codTipoDocumento;
	public static volatile SingularAttribute<PqeNoafiliados, String> sexoNoafiliado;
	public static volatile ListAttribute<PqeNoafiliados, PqeCasos> pqeCasosList;
	public static volatile SingularAttribute<PqeNoafiliados, String> telNoafiliado;
	public static volatile SingularAttribute<PqeNoafiliados, String> codMunicipio;

	public static final String SEGUNDO_NOMBRE = "segundoNombre";
	public static final String PRIMER_NOMBRE = "primerNombre";
	public static final String PRIMER_APELLIDO = "primerApellido";
	public static final String CONTRATO_NOAFIL = "contratoNoafil";
	public static final String SEGUNDO_APELLIDO = "segundoApellido";
	public static final String EMAIL_NOAFILIADO = "emailNoafiliado";
	public static final String EDAD_NOAFILIADO = "edadNoafiliado";
	public static final String DOC_NOAFILIADO = "docNoafiliado";
	public static final String DIR_NOAFILIADO = "dirNoafiliado";
	public static final String ID_PQE_NOAFILIADO = "idPqeNoafiliado";
	public static final String COD_TIPO_DOCUMENTO = "codTipoDocumento";
	public static final String SEXO_NOAFILIADO = "sexoNoafiliado";
	public static final String PQE_CASOS_LIST = "pqeCasosList";
	public static final String TEL_NOAFILIADO = "telNoafiliado";
	public static final String COD_MUNICIPIO = "codMunicipio";

}

