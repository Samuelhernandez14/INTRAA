package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CmRipsUrgencias.class)
public abstract class CmRipsUrgencias_ {

	public static volatile SingularAttribute<CmRipsUrgencias, String> numFactura;
	public static volatile SingularAttribute<CmRipsUrgencias, MaDestinosUsuario> idDestinoUsuario;
	public static volatile SingularAttribute<CmRipsUrgencias, CoIpsSedes> idIpsSede;
	public static volatile SingularAttribute<CmRipsUrgencias, Integer> idDiagnosticoPpal;
	public static volatile SingularAttribute<CmRipsUrgencias, String> horaIngreso;
	public static volatile SingularAttribute<CmRipsUrgencias, Integer> idRipsUrgencia;
	public static volatile SingularAttribute<CmRipsUrgencias, Integer> idTipoDocumento;
	public static volatile SingularAttribute<CmRipsUrgencias, String> codTipoDocumento;
	public static volatile SingularAttribute<CmRipsUrgencias, Date> fecIngreso;
	public static volatile SingularAttribute<CmRipsUrgencias, Integer> idCausaExt;
	public static volatile SingularAttribute<CmRipsUrgencias, Character> codEstadoSalida;
	public static volatile SingularAttribute<CmRipsUrgencias, String> codHabilitacionSede;
	public static volatile SingularAttribute<CmRipsUrgencias, String> documentoAfiliado;
	public static volatile SingularAttribute<CmRipsUrgencias, String> autorizacion;
	public static volatile SingularAttribute<CmRipsUrgencias, Date> fecSalida;
	public static volatile SingularAttribute<CmRipsUrgencias, MaEstadosSalida> idEstadoSalida;
	public static volatile SingularAttribute<CmRipsUrgencias, String> codCausaExterna;
	public static volatile SingularAttribute<CmRipsUrgencias, Integer> idDiagnosticoRel1;
	public static volatile SingularAttribute<CmRipsUrgencias, Integer> idDiagnosticoRel3;
	public static volatile SingularAttribute<CmRipsUrgencias, String> horaSalida;
	public static volatile SingularAttribute<CmRipsUrgencias, Integer> idDiagnosticoRel2;
	public static volatile SingularAttribute<CmRipsUrgencias, String> codDiagnosticoPrincipal;
	public static volatile SingularAttribute<CmRipsUrgencias, String> codDiagnosticoRelacionado3;
	public static volatile SingularAttribute<CmRipsUrgencias, String> codDiagnosticoRelacionado1;
	public static volatile SingularAttribute<CmRipsUrgencias, String> codDiagnosticoRelacionado2;
	public static volatile SingularAttribute<CmRipsUrgencias, Integer> codDestinoUsuario;
	public static volatile SingularAttribute<CmRipsUrgencias, CmRipsFacturas> idRipsFactura;
	public static volatile SingularAttribute<CmRipsUrgencias, String> causaMuerte;

	public static final String NUM_FACTURA = "numFactura";
	public static final String ID_DESTINO_USUARIO = "idDestinoUsuario";
	public static final String ID_IPS_SEDE = "idIpsSede";
	public static final String ID_DIAGNOSTICO_PPAL = "idDiagnosticoPpal";
	public static final String HORA_INGRESO = "horaIngreso";
	public static final String ID_RIPS_URGENCIA = "idRipsUrgencia";
	public static final String ID_TIPO_DOCUMENTO = "idTipoDocumento";
	public static final String COD_TIPO_DOCUMENTO = "codTipoDocumento";
	public static final String FEC_INGRESO = "fecIngreso";
	public static final String ID_CAUSA_EXT = "idCausaExt";
	public static final String COD_ESTADO_SALIDA = "codEstadoSalida";
	public static final String COD_HABILITACION_SEDE = "codHabilitacionSede";
	public static final String DOCUMENTO_AFILIADO = "documentoAfiliado";
	public static final String AUTORIZACION = "autorizacion";
	public static final String FEC_SALIDA = "fecSalida";
	public static final String ID_ESTADO_SALIDA = "idEstadoSalida";
	public static final String COD_CAUSA_EXTERNA = "codCausaExterna";
	public static final String ID_DIAGNOSTICO_REL1 = "idDiagnosticoRel1";
	public static final String ID_DIAGNOSTICO_REL3 = "idDiagnosticoRel3";
	public static final String HORA_SALIDA = "horaSalida";
	public static final String ID_DIAGNOSTICO_REL2 = "idDiagnosticoRel2";
	public static final String COD_DIAGNOSTICO_PRINCIPAL = "codDiagnosticoPrincipal";
	public static final String COD_DIAGNOSTICO_RELACIONADO3 = "codDiagnosticoRelacionado3";
	public static final String COD_DIAGNOSTICO_RELACIONADO1 = "codDiagnosticoRelacionado1";
	public static final String COD_DIAGNOSTICO_RELACIONADO2 = "codDiagnosticoRelacionado2";
	public static final String COD_DESTINO_USUARIO = "codDestinoUsuario";
	public static final String ID_RIPS_FACTURA = "idRipsFactura";
	public static final String CAUSA_MUERTE = "causaMuerte";

}

