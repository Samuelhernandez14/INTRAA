package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Personas.class)
public abstract class Personas_ {

	public static volatile SingularAttribute<Personas, Boolean> modSistemas;
	public static volatile SingularAttribute<Personas, Areas> areasId;
	public static volatile SingularAttribute<Personas, Integer> maeEstado;
	public static volatile SingularAttribute<Personas, Date> fechaNacimiento;
	public static volatile SingularAttribute<Personas, Integer> maeSede;
	public static volatile SingularAttribute<Personas, Empresas> empresasId;
	public static volatile SingularAttribute<Personas, String> documento;
	public static volatile SingularAttribute<Personas, String> nombreCompleto;
	public static volatile ListAttribute<Personas, Areas> areasList;
	public static volatile SingularAttribute<Personas, String> nombres;
	public static volatile SingularAttribute<Personas, String> terminalModifica;
	public static volatile SingularAttribute<Personas, String> usuarioCrea;
	public static volatile ListAttribute<Personas, Proyectos> proyectosList;
	public static volatile SingularAttribute<Personas, String> terminalCrea;
	public static volatile ListAttribute<Personas, Actividades> actividadesList;
	public static volatile SingularAttribute<Personas, String> celular;
	public static volatile SingularAttribute<Personas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Personas, Integer> id;
	public static volatile SingularAttribute<Personas, String> telefono;
	public static volatile SingularAttribute<Personas, Boolean> modProyectos;
	public static volatile ListAttribute<Personas, PcContratoSupervisores> pcContratoSupervisoresList;
	public static volatile ListAttribute<Personas, Tareas> tareasList;
	public static volatile SingularAttribute<Personas, Integer> maeTipoDocumento;
	public static volatile SingularAttribute<Personas, String> apellidos;
	public static volatile ListAttribute<Personas, EvdeFormularioAsignaciones> evdeFormularioAsignacionesList;
	public static volatile SingularAttribute<Personas, Integer> maeTipo;
	public static volatile SingularAttribute<Personas, Boolean> modSolicitudesDesarrollo;
	public static volatile ListAttribute<Personas, EvdeFormularios> evdeFormulariosList;
	public static volatile SingularAttribute<Personas, Boolean> modContratos;
	public static volatile SingularAttribute<Personas, Integer> intCargosId;
	public static volatile SingularAttribute<Personas, Date> fechaIngreso;
	public static volatile ListAttribute<Personas, SistemaModulos> sistemaModulosList;
	public static volatile ListAttribute<Personas, PcContratoSupervisiones> pcContratoSupervisionesList;
	public static volatile SingularAttribute<Personas, Integer> maeCargo;
	public static volatile SingularAttribute<Personas, Usuarios> usuariosId;
	public static volatile ListAttribute<Personas, Sistemas> sistemasList;
	public static volatile SingularAttribute<Personas, Date> fechaHoraModifica;
	public static volatile SingularAttribute<Personas, String> correoElectronico;
	public static volatile SingularAttribute<Personas, Boolean> modEvaluacionDesempeno;
	public static volatile SingularAttribute<Personas, Boolean> usuarioAsignado;
	public static volatile SingularAttribute<Personas, String> usuarioModifica;

	public static final String MOD_SISTEMAS = "modSistemas";
	public static final String AREAS_ID = "areasId";
	public static final String MAE_ESTADO = "maeEstado";
	public static final String FECHA_NACIMIENTO = "fechaNacimiento";
	public static final String MAE_SEDE = "maeSede";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String DOCUMENTO = "documento";
	public static final String NOMBRE_COMPLETO = "nombreCompleto";
	public static final String AREAS_LIST = "areasList";
	public static final String NOMBRES = "nombres";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PROYECTOS_LIST = "proyectosList";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String ACTIVIDADES_LIST = "actividadesList";
	public static final String CELULAR = "celular";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String TELEFONO = "telefono";
	public static final String MOD_PROYECTOS = "modProyectos";
	public static final String PC_CONTRATO_SUPERVISORES_LIST = "pcContratoSupervisoresList";
	public static final String TAREAS_LIST = "tareasList";
	public static final String MAE_TIPO_DOCUMENTO = "maeTipoDocumento";
	public static final String APELLIDOS = "apellidos";
	public static final String EVDE_FORMULARIO_ASIGNACIONES_LIST = "evdeFormularioAsignacionesList";
	public static final String MAE_TIPO = "maeTipo";
	public static final String MOD_SOLICITUDES_DESARROLLO = "modSolicitudesDesarrollo";
	public static final String EVDE_FORMULARIOS_LIST = "evdeFormulariosList";
	public static final String MOD_CONTRATOS = "modContratos";
	public static final String INT_CARGOS_ID = "intCargosId";
	public static final String FECHA_INGRESO = "fechaIngreso";
	public static final String SISTEMA_MODULOS_LIST = "sistemaModulosList";
	public static final String PC_CONTRATO_SUPERVISIONES_LIST = "pcContratoSupervisionesList";
	public static final String MAE_CARGO = "maeCargo";
	public static final String USUARIOS_ID = "usuariosId";
	public static final String SISTEMAS_LIST = "sistemasList";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String CORREO_ELECTRONICO = "correoElectronico";
	public static final String MOD_EVALUACION_DESEMPENO = "modEvaluacionDesempeno";
	public static final String USUARIO_ASIGNADO = "usuarioAsignado";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

