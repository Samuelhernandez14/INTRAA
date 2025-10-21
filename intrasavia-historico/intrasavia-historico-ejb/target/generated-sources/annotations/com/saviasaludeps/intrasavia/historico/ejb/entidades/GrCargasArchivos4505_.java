package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(GrCargasArchivos4505.class)
public abstract class GrCargasArchivos4505_ {

	public static volatile SingularAttribute<GrCargasArchivos4505, Date> fecInicialValidacion;
	public static volatile SingularAttribute<GrCargasArchivos4505, String> rutaArchivo;
	public static volatile SingularAttribute<GrCargasArchivos4505, Integer> idCarga;
	public static volatile SingularAttribute<GrCargasArchivos4505, Date> periodoFinal;
	public static volatile SingularAttribute<GrCargasArchivos4505, String> desCargue;
	public static volatile SingularAttribute<GrCargasArchivos4505, String> estadoCarga;
	public static volatile SingularAttribute<GrCargasArchivos4505, Date> periodoInicial;
	public static volatile SingularAttribute<GrCargasArchivos4505, Date> fecCarga;
	public static volatile SingularAttribute<GrCargasArchivos4505, Date> fecFinalValidacion;
	public static volatile ListAttribute<GrCargasArchivos4505, GrCargasArchivos4505Errores> grCargasArchivos4505ErroresList;
	public static volatile ListAttribute<GrCargasArchivos4505, GrCargasArchivos4505Detalles> grCargasArchivos4505DetallesList;
	public static volatile SingularAttribute<GrCargasArchivos4505, String> nomArchivo;
	public static volatile SingularAttribute<GrCargasArchivos4505, String> regimen;
	public static volatile SingularAttribute<GrCargasArchivos4505, Integer> idCargaArchivo4505;

	public static final String FEC_INICIAL_VALIDACION = "fecInicialValidacion";
	public static final String RUTA_ARCHIVO = "rutaArchivo";
	public static final String ID_CARGA = "idCarga";
	public static final String PERIODO_FINAL = "periodoFinal";
	public static final String DES_CARGUE = "desCargue";
	public static final String ESTADO_CARGA = "estadoCarga";
	public static final String PERIODO_INICIAL = "periodoInicial";
	public static final String FEC_CARGA = "fecCarga";
	public static final String FEC_FINAL_VALIDACION = "fecFinalValidacion";
	public static final String GR_CARGAS_ARCHIVOS4505_ERRORES_LIST = "grCargasArchivos4505ErroresList";
	public static final String GR_CARGAS_ARCHIVOS4505_DETALLES_LIST = "grCargasArchivos4505DetallesList";
	public static final String NOM_ARCHIVO = "nomArchivo";
	public static final String REGIMEN = "regimen";
	public static final String ID_CARGA_ARCHIVO4505 = "idCargaArchivo4505";

}

