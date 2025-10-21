package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AfAfiliadosDatosAdicionales.class)
public abstract class AfAfiliadosDatosAdicionales_ {

	public static volatile SingularAttribute<AfAfiliadosDatosAdicionales, Date> fecExpedicionDocumentoAfil;
	public static volatile SingularAttribute<AfAfiliadosDatosAdicionales, Date> fecAproximadaParto;
	public static volatile SingularAttribute<AfAfiliadosDatosAdicionales, AfAfiliados> idAfiliado;
	public static volatile SingularAttribute<AfAfiliadosDatosAdicionales, String> cabildo;
	public static volatile SingularAttribute<AfAfiliadosDatosAdicionales, String> direccion;
	public static volatile SingularAttribute<AfAfiliadosDatosAdicionales, String> contratoAfil;
	public static volatile SingularAttribute<AfAfiliadosDatosAdicionales, String> codMunicipioExpedicionDocAfil;
	public static volatile SingularAttribute<AfAfiliadosDatosAdicionales, String> celular;
	public static volatile SingularAttribute<AfAfiliadosDatosAdicionales, String> telefono;
	public static volatile SingularAttribute<AfAfiliadosDatosAdicionales, String> fcReg;
	public static volatile SingularAttribute<AfAfiliadosDatosAdicionales, Integer> idDatosAdicionales;
	public static volatile SingularAttribute<AfAfiliadosDatosAdicionales, Boolean> embarazada;

	public static final String FEC_EXPEDICION_DOCUMENTO_AFIL = "fecExpedicionDocumentoAfil";
	public static final String FEC_APROXIMADA_PARTO = "fecAproximadaParto";
	public static final String ID_AFILIADO = "idAfiliado";
	public static final String CABILDO = "cabildo";
	public static final String DIRECCION = "direccion";
	public static final String CONTRATO_AFIL = "contratoAfil";
	public static final String COD_MUNICIPIO_EXPEDICION_DOC_AFIL = "codMunicipioExpedicionDocAfil";
	public static final String CELULAR = "celular";
	public static final String TELEFONO = "telefono";
	public static final String FC_REG = "fcReg";
	public static final String ID_DATOS_ADICIONALES = "idDatosAdicionales";
	public static final String EMBARAZADA = "embarazada";

}

