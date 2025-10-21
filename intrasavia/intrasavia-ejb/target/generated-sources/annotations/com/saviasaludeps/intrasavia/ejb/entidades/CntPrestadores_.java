package com.saviasaludeps.intrasavia.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CntPrestadores.class)
public abstract class CntPrestadores_ {

	public static volatile SingularAttribute<CntPrestadores, String> nombreRazonSocial;
	public static volatile SingularAttribute<CntPrestadores, String> nivelAtencion;
	public static volatile SingularAttribute<CntPrestadores, String> descTipoDocumento;
	public static volatile ListAttribute<CntPrestadores, CmFacturas> cmFacturasList;
	public static volatile SingularAttribute<CntPrestadores, String> codigoMinSalud;
	public static volatile SingularAttribute<CntPrestadores, String> descClasePrestadorId;
	public static volatile SingularAttribute<CntPrestadores, String> descNaturalezaJuridicaId;
	public static volatile SingularAttribute<CntPrestadores, String> prefijo;
	public static volatile SingularAttribute<CntPrestadores, String> descTipDocumentoRepresentante;
	public static volatile SingularAttribute<CntPrestadores, String> descNivelAtencion;
	public static volatile ListAttribute<CntPrestadores, CmConciliaciones> cmConciliacionesList;
	public static volatile SingularAttribute<CntPrestadores, String> clasePrestadorId;
	public static volatile SingularAttribute<CntPrestadores, String> nombreRepresentanteLegal;
	public static volatile ListAttribute<CntPrestadores, CntPrestadorSedes> cntPrestadorSedesList;
	public static volatile SingularAttribute<CntPrestadores, Integer> tipoDocumento;
	public static volatile SingularAttribute<CntPrestadores, String> naturalezaJuridicaId;
	public static volatile SingularAttribute<CntPrestadores, String> categoriaPrestador;
	public static volatile SingularAttribute<CntPrestadores, String> tipDocumentoRepresentante;
	public static volatile SingularAttribute<CntPrestadores, String> idnumeroDocumento;
	public static volatile SingularAttribute<CntPrestadores, String> digitoDeVerificacion;
	public static volatile SingularAttribute<CntPrestadores, Integer> id;
	public static volatile SingularAttribute<CntPrestadores, String> idnumeroDocumentoRepresentante;
	public static volatile SingularAttribute<CntPrestadores, String> descCategoriaPrestador;

	public static final String NOMBRE_RAZON_SOCIAL = "nombreRazonSocial";
	public static final String NIVEL_ATENCION = "nivelAtencion";
	public static final String DESC_TIPO_DOCUMENTO = "descTipoDocumento";
	public static final String CM_FACTURAS_LIST = "cmFacturasList";
	public static final String CODIGO_MIN_SALUD = "codigoMinSalud";
	public static final String DESC_CLASE_PRESTADOR_ID = "descClasePrestadorId";
	public static final String DESC_NATURALEZA_JURIDICA_ID = "descNaturalezaJuridicaId";
	public static final String PREFIJO = "prefijo";
	public static final String DESC_TIP_DOCUMENTO_REPRESENTANTE = "descTipDocumentoRepresentante";
	public static final String DESC_NIVEL_ATENCION = "descNivelAtencion";
	public static final String CM_CONCILIACIONES_LIST = "cmConciliacionesList";
	public static final String CLASE_PRESTADOR_ID = "clasePrestadorId";
	public static final String NOMBRE_REPRESENTANTE_LEGAL = "nombreRepresentanteLegal";
	public static final String CNT_PRESTADOR_SEDES_LIST = "cntPrestadorSedesList";
	public static final String TIPO_DOCUMENTO = "tipoDocumento";
	public static final String NATURALEZA_JURIDICA_ID = "naturalezaJuridicaId";
	public static final String CATEGORIA_PRESTADOR = "categoriaPrestador";
	public static final String TIP_DOCUMENTO_REPRESENTANTE = "tipDocumentoRepresentante";
	public static final String IDNUMERO_DOCUMENTO = "idnumeroDocumento";
	public static final String DIGITO_DE_VERIFICACION = "digitoDeVerificacion";
	public static final String ID = "id";
	public static final String IDNUMERO_DOCUMENTO_REPRESENTANTE = "idnumeroDocumentoRepresentante";
	public static final String DESC_CATEGORIA_PRESTADOR = "descCategoriaPrestador";

}

