package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Empresas.class)
public abstract class Empresas_ {

	public static volatile SingularAttribute<Empresas, String> descripcion;
	public static volatile ListAttribute<Empresas, Usuarios> usuariosList;
	public static volatile SingularAttribute<Empresas, Integer> contrasenaDiasNotificacion;
	public static volatile SingularAttribute<Empresas, String> receptorContrasena;
	public static volatile ListAttribute<Empresas, Areas> areasList;
	public static volatile SingularAttribute<Empresas, Integer> contrasenaLongitudMaximo;
	public static volatile SingularAttribute<Empresas, String> terminalModifica;
	public static volatile SingularAttribute<Empresas, String> razonSocial;
	public static volatile SingularAttribute<Empresas, String> usuarioCrea;
	public static volatile ListAttribute<Empresas, Proyectos> proyectosList;
	public static volatile ListAttribute<Empresas, Proveedores> proveedoresList;
	public static volatile SingularAttribute<Empresas, Boolean> administradora;
	public static volatile SingularAttribute<Empresas, String> terminalCrea;
	public static volatile SingularAttribute<Empresas, String> nit;
	public static volatile SingularAttribute<Empresas, String> nombreComercial;
	public static volatile SingularAttribute<Empresas, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Empresas, Integer> id;
	public static volatile SingularAttribute<Empresas, String> receptorUsuario;
	public static volatile SingularAttribute<Empresas, String> codigoHabilitacion;
	public static volatile ListAttribute<Empresas, Zonas> zonasList;
	public static volatile ListAttribute<Empresas, CmFacturas> cmFacturasList;
	public static volatile ListAttribute<Empresas, Informes> informesList;
	public static volatile SingularAttribute<Empresas, Integer> contrasenaDiasVencimiento;
	public static volatile SingularAttribute<Empresas, Ubicaciones> ubicacionesId;
	public static volatile ListAttribute<Empresas, FeProveedores> feProveedoresList;
	public static volatile ListAttribute<Empresas, Sedes> sedesList;
	public static volatile SingularAttribute<Empresas, Boolean> activa;
	public static volatile SingularAttribute<Empresas, Integer> contrasenaLongitudMinimo;
	public static volatile ListAttribute<Empresas, Personas> personasList;
	public static volatile SingularAttribute<Empresas, Integer> contrasenaIntentos;
	public static volatile ListAttribute<Empresas, CmCierre> cmCierreList;
	public static volatile ListAttribute<Empresas, Sistemas> sistemasList;
	public static volatile SingularAttribute<Empresas, Date> fechaHoraModifica;
	public static volatile ListAttribute<Empresas, FeFacturas> feFacturasList;
	public static volatile SingularAttribute<Empresas, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String USUARIOS_LIST = "usuariosList";
	public static final String CONTRASENA_DIAS_NOTIFICACION = "contrasenaDiasNotificacion";
	public static final String RECEPTOR_CONTRASENA = "receptorContrasena";
	public static final String AREAS_LIST = "areasList";
	public static final String CONTRASENA_LONGITUD_MAXIMO = "contrasenaLongitudMaximo";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String RAZON_SOCIAL = "razonSocial";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PROYECTOS_LIST = "proyectosList";
	public static final String PROVEEDORES_LIST = "proveedoresList";
	public static final String ADMINISTRADORA = "administradora";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String NIT = "nit";
	public static final String NOMBRE_COMERCIAL = "nombreComercial";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String RECEPTOR_USUARIO = "receptorUsuario";
	public static final String CODIGO_HABILITACION = "codigoHabilitacion";
	public static final String ZONAS_LIST = "zonasList";
	public static final String CM_FACTURAS_LIST = "cmFacturasList";
	public static final String INFORMES_LIST = "informesList";
	public static final String CONTRASENA_DIAS_VENCIMIENTO = "contrasenaDiasVencimiento";
	public static final String UBICACIONES_ID = "ubicacionesId";
	public static final String FE_PROVEEDORES_LIST = "feProveedoresList";
	public static final String SEDES_LIST = "sedesList";
	public static final String ACTIVA = "activa";
	public static final String CONTRASENA_LONGITUD_MINIMO = "contrasenaLongitudMinimo";
	public static final String PERSONAS_LIST = "personasList";
	public static final String CONTRASENA_INTENTOS = "contrasenaIntentos";
	public static final String CM_CIERRE_LIST = "cmCierreList";
	public static final String SISTEMAS_LIST = "sistemasList";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String FE_FACTURAS_LIST = "feFacturasList";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

