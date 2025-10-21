package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(AsegUbicaciones.class)
public abstract class AsegUbicaciones_ {

	public static volatile SingularAttribute<AsegUbicaciones, String> descripcion;
	public static volatile SingularAttribute<AsegUbicaciones, Boolean> cobertura;
	public static volatile SingularAttribute<AsegUbicaciones, Integer> tipo;
	public static volatile SingularAttribute<AsegUbicaciones, String> codigoPostal;
	public static volatile ListAttribute<AsegUbicaciones, AsegAfiliados> asegAfiliadosList1;
	public static volatile SingularAttribute<AsegUbicaciones, AsegUbicaciones> ubicacionesId;
	public static volatile ListAttribute<AsegUbicaciones, AsegAfiliados> asegAfiliadosList;
	public static volatile SingularAttribute<AsegUbicaciones, String> prefijo;
	public static volatile SingularAttribute<AsegUbicaciones, Integer> gpsProfundidad;
	public static volatile SingularAttribute<AsegUbicaciones, String> gpsCoordenadas;
	public static volatile SingularAttribute<AsegUbicaciones, String> nombre;
	public static volatile SingularAttribute<AsegUbicaciones, Integer> zonasHorariasId;
	public static volatile SingularAttribute<AsegUbicaciones, String> indicativo;
	public static volatile SingularAttribute<AsegUbicaciones, String> terminalModifica;
	public static volatile SingularAttribute<AsegUbicaciones, String> usuarioCrea;
	public static volatile SingularAttribute<AsegUbicaciones, String> terminalCrea;
	public static volatile ListAttribute<AsegUbicaciones, AsegUbicaciones> asegUbicacionesList;
	public static volatile SingularAttribute<AsegUbicaciones, Date> fechaHoraCrea;
	public static volatile SingularAttribute<AsegUbicaciones, Date> fechaHoraModifica;
	public static volatile SingularAttribute<AsegUbicaciones, Integer> id;
	public static volatile ListAttribute<AsegUbicaciones, AsegAfiliados> asegAfiliadosList2;
	public static volatile ListAttribute<AsegUbicaciones, AsegPortabilidades> asegPortabilidadesList;
	public static volatile SingularAttribute<AsegUbicaciones, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String COBERTURA = "cobertura";
	public static final String TIPO = "tipo";
	public static final String CODIGO_POSTAL = "codigoPostal";
	public static final String ASEG_AFILIADOS_LIST1 = "asegAfiliadosList1";
	public static final String UBICACIONES_ID = "ubicacionesId";
	public static final String ASEG_AFILIADOS_LIST = "asegAfiliadosList";
	public static final String PREFIJO = "prefijo";
	public static final String GPS_PROFUNDIDAD = "gpsProfundidad";
	public static final String GPS_COORDENADAS = "gpsCoordenadas";
	public static final String NOMBRE = "nombre";
	public static final String ZONAS_HORARIAS_ID = "zonasHorariasId";
	public static final String INDICATIVO = "indicativo";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String ASEG_UBICACIONES_LIST = "asegUbicacionesList";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String ASEG_AFILIADOS_LIST2 = "asegAfiliadosList2";
	public static final String ASEG_PORTABILIDADES_LIST = "asegPortabilidadesList";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

