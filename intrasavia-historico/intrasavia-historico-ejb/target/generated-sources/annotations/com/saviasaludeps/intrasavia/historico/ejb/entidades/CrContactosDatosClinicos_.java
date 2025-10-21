package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigInteger;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(CrContactosDatosClinicos.class)
public abstract class CrContactosDatosClinicos_ {

	public static volatile SingularAttribute<CrContactosDatosClinicos, String> sistemaDigestivo;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> talla;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> nombreMedico;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> frecuenciaRespiratoria;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> presionArterial;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> sistemaNeurologico;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> sistemaRespiratorio;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> conductaRemision;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> neonato;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> codDiagnostico;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> codEspecialidad;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> tipoRemision;
	public static volatile SingularAttribute<CrContactosDatosClinicos, Double> temperatura;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> ayudaDiagnostica;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> frecuenciaCardiaca;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> materna;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> apellidoMedico;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> sistemaCardiovascular;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> documentoMedico;
	public static volatile SingularAttribute<CrContactosDatosClinicos, MaDiagnosticos> idDiagnostico1;
	public static volatile SingularAttribute<CrContactosDatosClinicos, MaDiagnosticos> idDiagnostico2;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> sistemaOsteomuscular;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> registroMedico;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> peso;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> presionArterialDiastolica;
	public static volatile SingularAttribute<CrContactosDatosClinicos, MaDiagnosticos> idDiagnostico;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> obsDatosClinicos;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> sistemaOrgSentidos;
	public static volatile SingularAttribute<CrContactosDatosClinicos, CrContactos> idContacto;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> tratamiento;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> sistemaGenitoUrinario;
	public static volatile SingularAttribute<CrContactosDatosClinicos, Integer> idContactoDatoClinico;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> codDiagnosticoRelacionado1;
	public static volatile SingularAttribute<CrContactosDatosClinicos, BigInteger> numContacto;
	public static volatile SingularAttribute<CrContactosDatosClinicos, String> codDiagnosticoRelacionado2;
	public static volatile SingularAttribute<CrContactosDatosClinicos, MaEspecialidades> idEspecialidad;

	public static final String SISTEMA_DIGESTIVO = "sistemaDigestivo";
	public static final String TALLA = "talla";
	public static final String NOMBRE_MEDICO = "nombreMedico";
	public static final String FRECUENCIA_RESPIRATORIA = "frecuenciaRespiratoria";
	public static final String PRESION_ARTERIAL = "presionArterial";
	public static final String SISTEMA_NEUROLOGICO = "sistemaNeurologico";
	public static final String SISTEMA_RESPIRATORIO = "sistemaRespiratorio";
	public static final String CONDUCTA_REMISION = "conductaRemision";
	public static final String NEONATO = "neonato";
	public static final String COD_DIAGNOSTICO = "codDiagnostico";
	public static final String COD_ESPECIALIDAD = "codEspecialidad";
	public static final String TIPO_REMISION = "tipoRemision";
	public static final String TEMPERATURA = "temperatura";
	public static final String AYUDA_DIAGNOSTICA = "ayudaDiagnostica";
	public static final String FRECUENCIA_CARDIACA = "frecuenciaCardiaca";
	public static final String MATERNA = "materna";
	public static final String APELLIDO_MEDICO = "apellidoMedico";
	public static final String SISTEMA_CARDIOVASCULAR = "sistemaCardiovascular";
	public static final String DOCUMENTO_MEDICO = "documentoMedico";
	public static final String ID_DIAGNOSTICO1 = "idDiagnostico1";
	public static final String ID_DIAGNOSTICO2 = "idDiagnostico2";
	public static final String SISTEMA_OSTEOMUSCULAR = "sistemaOsteomuscular";
	public static final String REGISTRO_MEDICO = "registroMedico";
	public static final String PESO = "peso";
	public static final String PRESION_ARTERIAL_DIASTOLICA = "presionArterialDiastolica";
	public static final String ID_DIAGNOSTICO = "idDiagnostico";
	public static final String OBS_DATOS_CLINICOS = "obsDatosClinicos";
	public static final String SISTEMA_ORG_SENTIDOS = "sistemaOrgSentidos";
	public static final String ID_CONTACTO = "idContacto";
	public static final String TRATAMIENTO = "tratamiento";
	public static final String SISTEMA_GENITO_URINARIO = "sistemaGenitoUrinario";
	public static final String ID_CONTACTO_DATO_CLINICO = "idContactoDatoClinico";
	public static final String COD_DIAGNOSTICO_RELACIONADO1 = "codDiagnosticoRelacionado1";
	public static final String NUM_CONTACTO = "numContacto";
	public static final String COD_DIAGNOSTICO_RELACIONADO2 = "codDiagnosticoRelacionado2";
	public static final String ID_ESPECIALIDAD = "idEspecialidad";

}

