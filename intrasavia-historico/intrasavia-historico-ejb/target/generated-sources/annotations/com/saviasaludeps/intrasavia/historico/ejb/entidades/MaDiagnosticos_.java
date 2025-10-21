package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(MaDiagnosticos.class)
public abstract class MaDiagnosticos_ {

	public static volatile ListAttribute<MaDiagnosticos, CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList;
	public static volatile ListAttribute<MaDiagnosticos, CtCtcProcedimientos> ctCtcProcedimientosList;
	public static volatile SingularAttribute<MaDiagnosticos, String> estado;
	public static volatile ListAttribute<MaDiagnosticos, CrContactosDatosClinicos> crContactosDatosClinicosList;
	public static volatile ListAttribute<MaDiagnosticos, AuAnexo4> auAnexo4List;
	public static volatile SingularAttribute<MaDiagnosticos, String> codCategoria;
	public static volatile ListAttribute<MaDiagnosticos, CmDetallesDiagnosticos> cmDetallesDiagnosticosList1;
	public static volatile ListAttribute<MaDiagnosticos, CmDetallesDiagnosticos> cmDetallesDiagnosticosList2;
	public static volatile ListAttribute<MaDiagnosticos, CmDetallesDiagnosticos> cmDetallesDiagnosticosList3;
	public static volatile SingularAttribute<MaDiagnosticos, String> limMinEdad;
	public static volatile SingularAttribute<MaDiagnosticos, String> codDiagnostico;
	public static volatile ListAttribute<MaDiagnosticos, AuAnexo3> auAnexo3List;
	public static volatile SingularAttribute<MaDiagnosticos, Integer> caInfantil;
	public static volatile SingularAttribute<MaDiagnosticos, String> medLimMinEdad;
	public static volatile ListAttribute<MaDiagnosticos, CmDetallesDiagnosticos> cmDetallesDiagnosticosList;
	public static volatile ListAttribute<MaDiagnosticos, AuAnexo3> auAnexo3List2;
	public static volatile ListAttribute<MaDiagnosticos, CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList1;
	public static volatile ListAttribute<MaDiagnosticos, AuAnexo3> auAnexo3List1;
	public static volatile SingularAttribute<MaDiagnosticos, Integer> idDiagnostico;
	public static volatile ListAttribute<MaDiagnosticos, CtMipresPrescripcion> ctMipresPrescripcionList;
	public static volatile ListAttribute<MaDiagnosticos, AcAuditoriasEvoluciones> acAuditoriasEvolucionesList;
	public static volatile SingularAttribute<MaDiagnosticos, String> nomDiagnostico;
	public static volatile SingularAttribute<MaDiagnosticos, String> medLimMaxEdad;
	public static volatile ListAttribute<MaDiagnosticos, CrContactosDatosClinicos> crContactosDatosClinicosList1;
	public static volatile ListAttribute<MaDiagnosticos, CrContactosDatosClinicos> crContactosDatosClinicosList2;
	public static volatile ListAttribute<MaDiagnosticos, CtMipresPrescripcion> ctMipresPrescripcionList1;
	public static volatile ListAttribute<MaDiagnosticos, CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList5;
	public static volatile SingularAttribute<MaDiagnosticos, String> daga;
	public static volatile SingularAttribute<MaDiagnosticos, String> limMaxEdad;
	public static volatile ListAttribute<MaDiagnosticos, AfAfiliadosAltoCosto> afAfiliadosAltoCostoList;
	public static volatile ListAttribute<MaDiagnosticos, CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList4;
	public static volatile ListAttribute<MaDiagnosticos, CtCtcMedicamentos> ctCtcMedicamentosList;
	public static volatile ListAttribute<MaDiagnosticos, CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList3;
	public static volatile ListAttribute<MaDiagnosticos, CtMipresPrescripcionTutelas> ctMipresPrescripcionTutelasList2;
	public static volatile SingularAttribute<MaDiagnosticos, String> asterisco;
	public static volatile SingularAttribute<MaDiagnosticos, String> sexo;
	public static volatile ListAttribute<MaDiagnosticos, CtMipresPrescripcion> ctMipresPrescripcionList2;

	public static final String CT_MIPRES_PRESCRIPCION_TUTELAS_LIST = "ctMipresPrescripcionTutelasList";
	public static final String CT_CTC_PROCEDIMIENTOS_LIST = "ctCtcProcedimientosList";
	public static final String ESTADO = "estado";
	public static final String CR_CONTACTOS_DATOS_CLINICOS_LIST = "crContactosDatosClinicosList";
	public static final String AU_ANEXO4_LIST = "auAnexo4List";
	public static final String COD_CATEGORIA = "codCategoria";
	public static final String CM_DETALLES_DIAGNOSTICOS_LIST1 = "cmDetallesDiagnosticosList1";
	public static final String CM_DETALLES_DIAGNOSTICOS_LIST2 = "cmDetallesDiagnosticosList2";
	public static final String CM_DETALLES_DIAGNOSTICOS_LIST3 = "cmDetallesDiagnosticosList3";
	public static final String LIM_MIN_EDAD = "limMinEdad";
	public static final String COD_DIAGNOSTICO = "codDiagnostico";
	public static final String AU_ANEXO3_LIST = "auAnexo3List";
	public static final String CA_INFANTIL = "caInfantil";
	public static final String MED_LIM_MIN_EDAD = "medLimMinEdad";
	public static final String CM_DETALLES_DIAGNOSTICOS_LIST = "cmDetallesDiagnosticosList";
	public static final String AU_ANEXO3_LIST2 = "auAnexo3List2";
	public static final String CT_MIPRES_PRESCRIPCION_TUTELAS_LIST1 = "ctMipresPrescripcionTutelasList1";
	public static final String AU_ANEXO3_LIST1 = "auAnexo3List1";
	public static final String ID_DIAGNOSTICO = "idDiagnostico";
	public static final String CT_MIPRES_PRESCRIPCION_LIST = "ctMipresPrescripcionList";
	public static final String AC_AUDITORIAS_EVOLUCIONES_LIST = "acAuditoriasEvolucionesList";
	public static final String NOM_DIAGNOSTICO = "nomDiagnostico";
	public static final String MED_LIM_MAX_EDAD = "medLimMaxEdad";
	public static final String CR_CONTACTOS_DATOS_CLINICOS_LIST1 = "crContactosDatosClinicosList1";
	public static final String CR_CONTACTOS_DATOS_CLINICOS_LIST2 = "crContactosDatosClinicosList2";
	public static final String CT_MIPRES_PRESCRIPCION_LIST1 = "ctMipresPrescripcionList1";
	public static final String CT_MIPRES_PRESCRIPCION_TUTELAS_LIST5 = "ctMipresPrescripcionTutelasList5";
	public static final String DAGA = "daga";
	public static final String LIM_MAX_EDAD = "limMaxEdad";
	public static final String AF_AFILIADOS_ALTO_COSTO_LIST = "afAfiliadosAltoCostoList";
	public static final String CT_MIPRES_PRESCRIPCION_TUTELAS_LIST4 = "ctMipresPrescripcionTutelasList4";
	public static final String CT_CTC_MEDICAMENTOS_LIST = "ctCtcMedicamentosList";
	public static final String CT_MIPRES_PRESCRIPCION_TUTELAS_LIST3 = "ctMipresPrescripcionTutelasList3";
	public static final String CT_MIPRES_PRESCRIPCION_TUTELAS_LIST2 = "ctMipresPrescripcionTutelasList2";
	public static final String ASTERISCO = "asterisco";
	public static final String SEXO = "sexo";
	public static final String CT_MIPRES_PRESCRIPCION_LIST2 = "ctMipresPrescripcionList2";

}

