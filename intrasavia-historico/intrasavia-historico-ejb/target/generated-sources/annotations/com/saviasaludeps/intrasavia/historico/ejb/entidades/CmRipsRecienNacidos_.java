package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmRipsRecienNacidos.class)
public abstract class CmRipsRecienNacidos_ {

	public static volatile SingularAttribute<CmRipsRecienNacidos, Date> fecMuerte;
	public static volatile SingularAttribute<CmRipsRecienNacidos, Integer> peso;
	public static volatile SingularAttribute<CmRipsRecienNacidos, Integer> edadGestacion;
	public static volatile SingularAttribute<CmRipsRecienNacidos, Integer> idDiagnostico;
	public static volatile SingularAttribute<CmRipsRecienNacidos, String> numFactura;
	public static volatile SingularAttribute<CmRipsRecienNacidos, CoIpsSedes> idIpsSede;
	public static volatile SingularAttribute<CmRipsRecienNacidos, String> codDiagnostico;
	public static volatile SingularAttribute<CmRipsRecienNacidos, Integer> idRipsRecienNacido;
	public static volatile SingularAttribute<CmRipsRecienNacidos, Date> horaMuerte;
	public static volatile SingularAttribute<CmRipsRecienNacidos, Integer> idTipoDocumento;
	public static volatile SingularAttribute<CmRipsRecienNacidos, String> codTipoDocumento;
	public static volatile SingularAttribute<CmRipsRecienNacidos, Date> fecNacimiento;
	public static volatile SingularAttribute<CmRipsRecienNacidos, String> codControlPrenatal;
	public static volatile SingularAttribute<CmRipsRecienNacidos, String> codGenero;
	public static volatile SingularAttribute<CmRipsRecienNacidos, String> horaNacimiento;
	public static volatile SingularAttribute<CmRipsRecienNacidos, CmRipsFacturas> idRipsFactura;
	public static volatile SingularAttribute<CmRipsRecienNacidos, String> codHabilitacionSede;
	public static volatile SingularAttribute<CmRipsRecienNacidos, String> documentoAfiliado;
	public static volatile SingularAttribute<CmRipsRecienNacidos, String> causaMuerte;

	public static final String FEC_MUERTE = "fecMuerte";
	public static final String PESO = "peso";
	public static final String EDAD_GESTACION = "edadGestacion";
	public static final String ID_DIAGNOSTICO = "idDiagnostico";
	public static final String NUM_FACTURA = "numFactura";
	public static final String ID_IPS_SEDE = "idIpsSede";
	public static final String COD_DIAGNOSTICO = "codDiagnostico";
	public static final String ID_RIPS_RECIEN_NACIDO = "idRipsRecienNacido";
	public static final String HORA_MUERTE = "horaMuerte";
	public static final String ID_TIPO_DOCUMENTO = "idTipoDocumento";
	public static final String COD_TIPO_DOCUMENTO = "codTipoDocumento";
	public static final String FEC_NACIMIENTO = "fecNacimiento";
	public static final String COD_CONTROL_PRENATAL = "codControlPrenatal";
	public static final String COD_GENERO = "codGenero";
	public static final String HORA_NACIMIENTO = "horaNacimiento";
	public static final String ID_RIPS_FACTURA = "idRipsFactura";
	public static final String COD_HABILITACION_SEDE = "codHabilitacionSede";
	public static final String DOCUMENTO_AFILIADO = "documentoAfiliado";
	public static final String CAUSA_MUERTE = "causaMuerte";

}

