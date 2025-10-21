package com.saviasaludeps.intrasavia.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(FeProveedores.class)
public abstract class FeProveedores_ {

	public static volatile SingularAttribute<FeProveedores, Integer> maeTipoDocumento;
	public static volatile SingularAttribute<FeProveedores, Perfiles> perfilesId;
	public static volatile SingularAttribute<FeProveedores, String> codigoPrestador;
	public static volatile SingularAttribute<FeProveedores, Empresas> empresasId;
	public static volatile SingularAttribute<FeProveedores, Ubicaciones> ubicacionesId;
	public static volatile SingularAttribute<FeProveedores, String> direccion;
	public static volatile SingularAttribute<FeProveedores, String> documento;
	public static volatile SingularAttribute<FeProveedores, Boolean> admin;
	public static volatile SingularAttribute<FeProveedores, Boolean> salud;
	public static volatile SingularAttribute<FeProveedores, String> terminalModifica;
	public static volatile SingularAttribute<FeProveedores, String> razonSocial;
	public static volatile SingularAttribute<FeProveedores, String> usuarioCrea;
	public static volatile SingularAttribute<FeProveedores, String> terminalCrea;
	public static volatile SingularAttribute<FeProveedores, String> nombreComercial;
	public static volatile SingularAttribute<FeProveedores, Date> fechaHoraCrea;
	public static volatile SingularAttribute<FeProveedores, Date> fechaHoraModifica;
	public static volatile ListAttribute<FeProveedores, FeFacturas> feFacturasList;
	public static volatile SingularAttribute<FeProveedores, Integer> id;
	public static volatile SingularAttribute<FeProveedores, String> telefono;
	public static volatile SingularAttribute<FeProveedores, String> correoElectronico;
	public static volatile SingularAttribute<FeProveedores, String> usuarioModifica;

	public static final String MAE_TIPO_DOCUMENTO = "maeTipoDocumento";
	public static final String PERFILES_ID = "perfilesId";
	public static final String CODIGO_PRESTADOR = "codigoPrestador";
	public static final String EMPRESAS_ID = "empresasId";
	public static final String UBICACIONES_ID = "ubicacionesId";
	public static final String DIRECCION = "direccion";
	public static final String DOCUMENTO = "documento";
	public static final String ADMIN = "admin";
	public static final String SALUD = "salud";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String RAZON_SOCIAL = "razonSocial";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String TERMINAL_CREA = "terminalCrea";
	public static final String NOMBRE_COMERCIAL = "nombreComercial";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String FE_FACTURAS_LIST = "feFacturasList";
	public static final String ID = "id";
	public static final String TELEFONO = "telefono";
	public static final String CORREO_ELECTRONICO = "correoElectronico";
	public static final String USUARIO_MODIFICA = "usuarioModifica";

}

