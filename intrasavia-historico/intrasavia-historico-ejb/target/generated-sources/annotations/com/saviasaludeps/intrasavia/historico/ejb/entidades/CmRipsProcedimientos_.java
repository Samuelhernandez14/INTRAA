package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmRipsProcedimientos.class)
public abstract class CmRipsProcedimientos_ {

	public static volatile SingularAttribute<CmRipsProcedimientos, Integer> codFinalidadProcedimiento;
	public static volatile SingularAttribute<CmRipsProcedimientos, String> numFactura;
	public static volatile SingularAttribute<CmRipsProcedimientos, CoIpsSedes> idIpsSede;
	public static volatile SingularAttribute<CmRipsProcedimientos, BigDecimal> valorAPagar;
	public static volatile SingularAttribute<CmRipsProcedimientos, Integer> idAmbitoAtencion;
	public static volatile SingularAttribute<CmRipsProcedimientos, Integer> codAmbitoAtencion;
	public static volatile SingularAttribute<CmRipsProcedimientos, Integer> idDiagnosticoPpal;
	public static volatile SingularAttribute<CmRipsProcedimientos, Integer> idTipoDocumento;
	public static volatile SingularAttribute<CmRipsProcedimientos, String> codTipoDocumento;
	public static volatile SingularAttribute<CmRipsProcedimientos, Date> fecProcedimiento;
	public static volatile SingularAttribute<CmRipsProcedimientos, String> codHabilitacionSede;
	public static volatile SingularAttribute<CmRipsProcedimientos, String> documentoAfiliado;
	public static volatile SingularAttribute<CmRipsProcedimientos, Integer> idFinalidadProcedimiento;
	public static volatile SingularAttribute<CmRipsProcedimientos, String> autorizacion;
	public static volatile SingularAttribute<CmRipsProcedimientos, Character> personal;
	public static volatile SingularAttribute<CmRipsProcedimientos, Integer> idRipsProcedimiento;
	public static volatile SingularAttribute<CmRipsProcedimientos, Integer> idDiagnosticoRel1;
	public static volatile SingularAttribute<CmRipsProcedimientos, Integer> idDiagnosticoRel2;
	public static volatile SingularAttribute<CmRipsProcedimientos, String> codDiagnosticoPrincipal;
	public static volatile SingularAttribute<CmRipsProcedimientos, String> codDiagnosticoRelacionado1;
	public static volatile SingularAttribute<CmRipsProcedimientos, String> codDiagnosticoRelacionado2;
	public static volatile SingularAttribute<CmRipsProcedimientos, Character> formaActo;
	public static volatile SingularAttribute<CmRipsProcedimientos, MaServicios> idServicio;
	public static volatile SingularAttribute<CmRipsProcedimientos, String> codServicio;
	public static volatile SingularAttribute<CmRipsProcedimientos, CmRipsFacturas> idRipsFactura;

	public static final String COD_FINALIDAD_PROCEDIMIENTO = "codFinalidadProcedimiento";
	public static final String NUM_FACTURA = "numFactura";
	public static final String ID_IPS_SEDE = "idIpsSede";
	public static final String VALOR_APAGAR = "valorAPagar";
	public static final String ID_AMBITO_ATENCION = "idAmbitoAtencion";
	public static final String COD_AMBITO_ATENCION = "codAmbitoAtencion";
	public static final String ID_DIAGNOSTICO_PPAL = "idDiagnosticoPpal";
	public static final String ID_TIPO_DOCUMENTO = "idTipoDocumento";
	public static final String COD_TIPO_DOCUMENTO = "codTipoDocumento";
	public static final String FEC_PROCEDIMIENTO = "fecProcedimiento";
	public static final String COD_HABILITACION_SEDE = "codHabilitacionSede";
	public static final String DOCUMENTO_AFILIADO = "documentoAfiliado";
	public static final String ID_FINALIDAD_PROCEDIMIENTO = "idFinalidadProcedimiento";
	public static final String AUTORIZACION = "autorizacion";
	public static final String PERSONAL = "personal";
	public static final String ID_RIPS_PROCEDIMIENTO = "idRipsProcedimiento";
	public static final String ID_DIAGNOSTICO_REL1 = "idDiagnosticoRel1";
	public static final String ID_DIAGNOSTICO_REL2 = "idDiagnosticoRel2";
	public static final String COD_DIAGNOSTICO_PRINCIPAL = "codDiagnosticoPrincipal";
	public static final String COD_DIAGNOSTICO_RELACIONADO1 = "codDiagnosticoRelacionado1";
	public static final String COD_DIAGNOSTICO_RELACIONADO2 = "codDiagnosticoRelacionado2";
	public static final String FORMA_ACTO = "formaActo";
	public static final String ID_SERVICIO = "idServicio";
	public static final String COD_SERVICIO = "codServicio";
	public static final String ID_RIPS_FACTURA = "idRipsFactura";

}

