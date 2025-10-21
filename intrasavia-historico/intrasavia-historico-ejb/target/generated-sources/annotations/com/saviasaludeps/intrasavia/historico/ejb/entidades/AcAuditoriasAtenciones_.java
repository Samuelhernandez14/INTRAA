package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AcAuditoriasAtenciones.class)
public abstract class AcAuditoriasAtenciones_ {

	public static volatile SingularAttribute<AcAuditoriasAtenciones, AcAuditorias> idAuditoria;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> usuarioRegistraAtencion;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> patologiaAltoCosto;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> justificacionAltaTemprana;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> camaAtencion;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, BigDecimal> costoCenso;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> diagnosticoMedico;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> codEspecialidad;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> ubicacionAtencion;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, Date> fecProcesoAtencion;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> destino;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> obsAtencion;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> codHabilitacionIps;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, Integer> peso;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, CoIps> idIps;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, MaUsuariosSistema> idUsuarioSistema;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> estanciaProlonga;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, Integer> idAtencion;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, Long> numAuditoria;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> conductaAtencion;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> condicion;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> motivoConsulta;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> altoCosto;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, Date> fecEgresoPaciente;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> altaTemprana;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> descDiagnosticoEgreso;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, Date> fecIngresoPaciente;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, String> indiceCharlson;
	public static volatile SingularAttribute<AcAuditoriasAtenciones, MaEspecialidades> idEspecialidad;

	public static final String ID_AUDITORIA = "idAuditoria";
	public static final String USUARIO_REGISTRA_ATENCION = "usuarioRegistraAtencion";
	public static final String PATOLOGIA_ALTO_COSTO = "patologiaAltoCosto";
	public static final String JUSTIFICACION_ALTA_TEMPRANA = "justificacionAltaTemprana";
	public static final String CAMA_ATENCION = "camaAtencion";
	public static final String COSTO_CENSO = "costoCenso";
	public static final String DIAGNOSTICO_MEDICO = "diagnosticoMedico";
	public static final String COD_ESPECIALIDAD = "codEspecialidad";
	public static final String UBICACION_ATENCION = "ubicacionAtencion";
	public static final String FEC_PROCESO_ATENCION = "fecProcesoAtencion";
	public static final String DESTINO = "destino";
	public static final String OBS_ATENCION = "obsAtencion";
	public static final String COD_HABILITACION_IPS = "codHabilitacionIps";
	public static final String PESO = "peso";
	public static final String ID_IPS = "idIps";
	public static final String ID_USUARIO_SISTEMA = "idUsuarioSistema";
	public static final String ESTANCIA_PROLONGA = "estanciaProlonga";
	public static final String ID_ATENCION = "idAtencion";
	public static final String NUM_AUDITORIA = "numAuditoria";
	public static final String CONDUCTA_ATENCION = "conductaAtencion";
	public static final String CONDICION = "condicion";
	public static final String MOTIVO_CONSULTA = "motivoConsulta";
	public static final String ALTO_COSTO = "altoCosto";
	public static final String FEC_EGRESO_PACIENTE = "fecEgresoPaciente";
	public static final String ALTA_TEMPRANA = "altaTemprana";
	public static final String DESC_DIAGNOSTICO_EGRESO = "descDiagnosticoEgreso";
	public static final String FEC_INGRESO_PACIENTE = "fecIngresoPaciente";
	public static final String INDICE_CHARLSON = "indiceCharlson";
	public static final String ID_ESPECIALIDAD = "idEspecialidad";

}

