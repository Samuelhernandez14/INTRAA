package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Usuarios.class)
public abstract class Usuarios_ {

	public static volatile ListAttribute<Usuarios, PeGestiones> peGestionesList;
	public static volatile SingularAttribute<Usuarios, Perfiles> perfilesId;
	public static volatile ListAttribute<Usuarios, GsGestiones> gsGestionesList;
	public static volatile SingularAttribute<Usuarios, Empresas> empresasId;
	public static volatile SingularAttribute<Usuarios, Boolean> bloqueado;
	public static volatile SingularAttribute<Usuarios, Date> fechaUltimoIngreso;
	public static volatile ListAttribute<Usuarios, GsSolicitudes> gsSolicitudesList;
	public static volatile SingularAttribute<Usuarios, String> nombre;
	public static volatile ListAttribute<Usuarios, RolesUsuario> rolesUsuarioList;
	public static volatile ListAttribute<Usuarios, PeUsuariosProgramas> peUsuariosProgramasList;
	public static volatile SingularAttribute<Usuarios, String> terminalModifica;
	public static volatile SingularAttribute<Usuarios, String> usuarioCrea;
	public static volatile SingularAttribute<Usuarios, Date> fechaInicio;
	public static volatile SingularAttribute<Usuarios, String> terminalCrea;
	public static volatile ListAttribute<Usuarios, RecobrosTutela> recobrosTutelaList;
	public static volatile SingularAttribute<Usuarios, Zonas> zonasId;
	public static volatile SingularAttribute<Usuarios, String> celular;
	public static volatile SingularAttribute<Usuarios, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Usuarios, String> contrasena;
	public static volatile SingularAttribute<Usuarios, Integer> id;
	public static volatile SingularAttribute<Usuarios, String> telefono;
	public static volatile ListAttribute<Usuarios, RecobrosTutela> recobrosTutelaList1;
	public static volatile ListAttribute<Usuarios, RecobrosTutela> recobrosTutelaList2;
	public static volatile SingularAttribute<Usuarios, Roles> rolesId;
	public static volatile ListAttribute<Usuarios, PeProgramas> peProgramasList;
	public static volatile SingularAttribute<Usuarios, Date> fechaFin;
	public static volatile SingularAttribute<Usuarios, ZonasHorarias> zonasHorariasId;
	public static volatile ListAttribute<Usuarios, PeAfiliadosProgramas> peAfiliadosProgramasList;
	public static volatile ListAttribute<Usuarios, Personas> personasList;
	public static volatile SingularAttribute<Usuarios, String> usuario;
	public static volatile SingularAttribute<Usuarios, Date> fechaHoraModifica;
	public static volatile ListAttribute<Usuarios, GsZonaUsuarios> gsZonaUsuariosList;
	public static volatile SingularAttribute<Usuarios, String> correoElectronico;
	public static volatile SingularAttribute<Usuarios, Integer> intentos;
	public static volatile SingularAttribute<Usuarios, String> usuarioModifica;
	public static volatile SingularAttribute<Usuarios, Boolean> activo;

	public static final String PE_GESTIONES_LIST = "peGestionesList";
	public static final String PERFILES_ID = "perfilesId";
	public static final String GS_GESTIONES_LIST = "gsGestionesList";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String BLOQUEADO = "bloqueado";
	public static final String FECHA_ULTIMO_INGRESO = "fechaUltimoIngreso";
	public static final String GS_SOLICITUDES_LIST = "gsSolicitudesList";
	public static final String NOMBRE = "nombre";
	public static final String ROLES_USUARIO_LIST = "rolesUsuarioList";
	public static final String PE_USUARIOS_PROGRAMAS_LIST = "peUsuariosProgramasList";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String FECHA_INICIO = "fechaInicio";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String RECOBROS_TUTELA_LIST = "recobrosTutelaList";
	public static final String ZONAS_ID = "zonasId";
	public static final String CELULAR = "celular";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String CONTRASENA = "contrasena";
	public static final String ID = "id";
	public static final String TELEFONO = "telefono";
	public static final String RECOBROS_TUTELA_LIST1 = "recobrosTutelaList1";
	public static final String RECOBROS_TUTELA_LIST2 = "recobrosTutelaList2";
	public static final String ROLES_ID = "rolesId";
	public static final String PE_PROGRAMAS_LIST = "peProgramasList";
	public static final String FECHA_FIN = "fechaFin";
	public static final String ZONAS_HORARIAS_ID = "zonasHorariasId";
	public static final String PE_AFILIADOS_PROGRAMAS_LIST = "peAfiliadosProgramasList";
	public static final String PERSONAS_LIST = "personasList";
	public static final String USUARIO = "usuario";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String GS_ZONA_USUARIOS_LIST = "gsZonaUsuariosList";
	public static final String CORREO_ELECTRONICO = "correoElectronico";
	public static final String INTENTOS = "intentos";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String ACTIVO = "activo";

}

