package com.saviasaludeps.intrasavia.ejb.entidades;

import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(GpProyectos.class)
public abstract class GpProyectos_ {

	public static volatile SingularAttribute<GpProyectos, String> descripcion;
	public static volatile SingularAttribute<GpProyectos, Integer> estado;
	public static volatile SingularAttribute<GpProyectos, IntAreas> areasId;
	public static volatile SingularAttribute<GpProyectos, GnEmpresas> empresasId;
	public static volatile SingularAttribute<GpProyectos, String> nombre;
	public static volatile ListAttribute<GpProyectos, GpAgrupadores> gpAgrupadoresList;
	public static volatile SingularAttribute<GpProyectos, Boolean> tipoGenerico;
	public static volatile SingularAttribute<GpProyectos, IntProveedores> proveedoresId;
	public static volatile SingularAttribute<GpProyectos, String> terminalModifica;
	public static volatile SingularAttribute<GpProyectos, Date> fechaFinReal;
	public static volatile SingularAttribute<GpProyectos, String> usuarioCrea;
	public static volatile SingularAttribute<GpProyectos, PcContratos> pcContratosId;
	public static volatile SingularAttribute<GpProyectos, Date> fechaInicio;
	public static volatile SingularAttribute<GpProyectos, String> terminalCrea;
	public static volatile SingularAttribute<GpProyectos, Date> fechaInicioReal;
	public static volatile SingularAttribute<GpProyectos, Date> fechaHoraCrea;
	public static volatile SingularAttribute<GpProyectos, Integer> id;
	public static volatile SingularAttribute<GpProyectos, IntSistemas> sistemasId;
	public static volatile SingularAttribute<GpProyectos, BigDecimal> costo;
	public static volatile SingularAttribute<GpProyectos, Date> fechaFin;
	public static volatile SingularAttribute<GpProyectos, IntPersonas> personasIdCrea;
	public static volatile SingularAttribute<GpProyectos, Integer> avance;
	public static volatile SingularAttribute<GpProyectos, Date> fechaHoraModifica;
	public static volatile SingularAttribute<GpProyectos, IntPersonas> personasId;
	public static volatile SingularAttribute<GpProyectos, String> usuarioModifica;

	public static final String DESCRIPCION = "descripcion";
	public static final String ESTADO = "estado";
	public static final String AREAS_ID = "areasId";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String NOMBRE = "nombre";
	public static final String GP_AGRUPADORES_LIST = "gpAgrupadoresList";
	public static final String TIPO_GENERICO = "tipoGenerico";
	public static final String PROVEEDORES_ID = "proveedoresId";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String FECHA_FIN_REAL = "fechaFinReal";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String PC_CONTRATOS_ID = "pcContratosId";
	public static final String FECHA_INICIO = "fechaInicio";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String FECHA_INICIO_REAL = "fechaInicioReal";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String ID = "id";
	public static final String SISTEMAS_ID = "sistemasId";
	public static final String COSTO = "costo";
	public static final String FECHA_FIN = "fechaFin";
	public static final String PERSONAS_ID_CREA = "personasIdCrea";
	public static final String AVANCE = "avance";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String PERSONAS_ID = "personasId";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

