package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigInteger;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmDetallesDiagnosticos.class)
public abstract class CmDetallesDiagnosticos_ {

	public static volatile SingularAttribute<CmDetallesDiagnosticos, String> codDiagnostico;
	public static volatile SingularAttribute<CmDetallesDiagnosticos, MaDiagnosticos> idDiagnosticoPpal;
	public static volatile SingularAttribute<CmDetallesDiagnosticos, Integer> item;
	public static volatile SingularAttribute<CmDetallesDiagnosticos, String> codDiagnosticoRelacionado3;
	public static volatile SingularAttribute<CmDetallesDiagnosticos, BigInteger> numRadica;
	public static volatile SingularAttribute<CmDetallesDiagnosticos, String> codDiagnosticoRelacionado2;
	public static volatile SingularAttribute<CmDetallesDiagnosticos, CmCuentasMedicasDetalles> idCuentaMedicaDetalle;
	public static volatile SingularAttribute<CmDetallesDiagnosticos, Integer> idDetalleDiagnostico;
	public static volatile SingularAttribute<CmDetallesDiagnosticos, MaDiagnosticos> idDiagnosticoRel1;
	public static volatile SingularAttribute<CmDetallesDiagnosticos, MaDiagnosticos> idDiagnosticoRel3;
	public static volatile SingularAttribute<CmDetallesDiagnosticos, String> codDiagnosticoRelacionado;
	public static volatile SingularAttribute<CmDetallesDiagnosticos, MaDiagnosticos> idDiagnosticoRel2;

	public static final String COD_DIAGNOSTICO = "codDiagnostico";
	public static final String ID_DIAGNOSTICO_PPAL = "idDiagnosticoPpal";
	public static final String ITEM = "item";
	public static final String COD_DIAGNOSTICO_RELACIONADO3 = "codDiagnosticoRelacionado3";
	public static final String NUM_RADICA = "numRadica";
	public static final String COD_DIAGNOSTICO_RELACIONADO2 = "codDiagnosticoRelacionado2";
	public static final String ID_CUENTA_MEDICA_DETALLE = "idCuentaMedicaDetalle";
	public static final String ID_DETALLE_DIAGNOSTICO = "idDetalleDiagnostico";
	public static final String ID_DIAGNOSTICO_REL1 = "idDiagnosticoRel1";
	public static final String ID_DIAGNOSTICO_REL3 = "idDiagnosticoRel3";
	public static final String COD_DIAGNOSTICO_RELACIONADO = "codDiagnosticoRelacionado";
	public static final String ID_DIAGNOSTICO_REL2 = "idDiagnosticoRel2";

}

