package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Ubicaciones.class)
public abstract class Ubicaciones_ {

	public static volatile SingularAttribute<Ubicaciones, String> descripcion;
	public static volatile SingularAttribute<Ubicaciones, Boolean> cobertura;
	public static volatile SingularAttribute<Ubicaciones, Integer> tipo;
	public static volatile ListAttribute<Ubicaciones, GsAfiliados> gsAfiliadosList1;
	public static volatile SingularAttribute<Ubicaciones, String> nombre;
	public static volatile SingularAttribute<Ubicaciones, String> indicativo;
	public static volatile SingularAttribute<Ubicaciones, String> terminalModifica;
	public static volatile SingularAttribute<Ubicaciones, String> usuarioCrea;
	public static volatile ListAttribute<Ubicaciones, Proveedores> proveedoresList;
	public static volatile SingularAttribute<Ubicaciones, String> terminalCrea;
	public static volatile SingularAttribute<Ubicaciones, Date> fechaHoraCrea;
	public static volatile SingularAttribute<Ubicaciones, Integer> id;
	public static volatile ListAttribute<Ubicaciones, Empresas> empresasList;
	public static volatile ListAttribute<Ubicaciones, GsZonas> gsZonasList;
	public static volatile SingularAttribute<Ubicaciones, String> codigoPostal;
	public static volatile ListAttribute<Ubicaciones, FeProveedores> feProveedoresList;
	public static volatile SingularAttribute<Ubicaciones, Ubicaciones> ubicacionesId;
	public static volatile SingularAttribute<Ubicaciones, String> prefijo;
	public static volatile ListAttribute<Ubicaciones, Ubicaciones> ubicacionesList;
	public static volatile SingularAttribute<Ubicaciones, Integer> gpsProfundidad;
	public static volatile ListAttribute<Ubicaciones, Sedes> sedesList;
	public static volatile SingularAttribute<Ubicaciones, String> gpsCoordenadas;
	public static volatile SingularAttribute<Ubicaciones, ZonasHorarias> zonasHorariasId;
	public static volatile ListAttribute<Ubicaciones, GsAfiliados> gsAfiliadosList;
	public static volatile SingularAttribute<Ubicaciones, Date> fechaHoraModifica;
	public static volatile SingularAttribute<Ubicaciones, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String COBERTURA = "cobertura";
	public static final String TIPO = "tipo";
	public static final String GS_AFILIADOS_LIST1 = "gsAfiliadosList1";
	public static final String NOMBRE = "nombre";
	public static final String INDICATIVO = "indicativo";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PROVEEDORES_LIST = "proveedoresList";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String EMPRESAS_LIST = "empresasList";
	public static final String GS_ZONAS_LIST = "gsZonasList";
	public static final String CODIGO_POSTAL = "codigoPostal";
	public static final String FE_PROVEEDORES_LIST = "feProveedoresList";
	public static final String UBICACIONES_ID = "ubicacionesId";
	public static final String PREFIJO = "prefijo";
	public static final String UBICACIONES_LIST = "ubicacionesList";
	public static final String GPS_PROFUNDIDAD = "gpsProfundidad";
	public static final String SEDES_LIST = "sedesList";
	public static final String GPS_COORDENADAS = "gpsCoordenadas";
	public static final String ZONAS_HORARIAS_ID = "zonasHorariasId";
	public static final String GS_AFILIADOS_LIST = "gsAfiliadosList";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

