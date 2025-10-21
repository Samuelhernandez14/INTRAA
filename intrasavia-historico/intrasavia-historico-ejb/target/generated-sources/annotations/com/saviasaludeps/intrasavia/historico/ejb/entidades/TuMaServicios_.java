package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(TuMaServicios.class)
public abstract class TuMaServicios_ {

	public static volatile SingularAttribute<TuMaServicios, String> descripcion;
	public static volatile SingularAttribute<TuMaServicios, Integer> idMaServicio;
	public static volatile SingularAttribute<TuMaServicios, String> codigo;
	public static volatile SingularAttribute<TuMaServicios, Boolean> presentacion;
	public static volatile SingularAttribute<TuMaServicios, String> nombre;
	public static volatile SingularAttribute<TuMaServicios, String> terminalModifica;
	public static volatile SingularAttribute<TuMaServicios, String> usuarioCrea;
	public static volatile SingularAttribute<TuMaServicios, Boolean> medicamentoMarca;
	public static volatile SingularAttribute<TuMaServicios, Date> fechaHoraCrea;
	public static volatile SingularAttribute<TuMaServicios, Date> fechaHoraModifica;
	public static volatile SingularAttribute<TuMaServicios, Integer> id;
	public static volatile SingularAttribute<TuMaServicios, Boolean> cantidad;
	public static volatile SingularAttribute<TuMaServicios, String> usuarioModifica;
	public static volatile SingularAttribute<TuMaServicios, Boolean> ipsDestino;
	public static volatile SingularAttribute<TuMaServicios, String> terminalIp;

	public static final String DESCRIPCION = "descripcion";
	public static final String ID_MA_SERVICIO = "idMaServicio";
	public static final String CODIGO = "codigo";
	public static final String PRESENTACION = "presentacion";
	public static final String NOMBRE = "nombre";
	public static final String TERMINAL_MODIFICA = "terminalModifica";
	public static final String USUARIO_CREA = "usuarioCrea";
	public static final String MEDICAMENTO_MARCA = "medicamentoMarca";
	public static final String FECHA_HORA_CREA = "fechaHoraCrea";
	public static final String FECHA_HORA_MODIFICA = "fechaHoraModifica";
	public static final String ID = "id";
	public static final String CANTIDAD = "cantidad";
	public static final String USUARIO_MODIFICA = "usuarioModifica";
	public static final String IPS_DESTINO = "ipsDestino";
	public static final String TERMINAL_IP = "terminalIp";

}

