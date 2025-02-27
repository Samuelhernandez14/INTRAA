/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.saviasaludeps.intrasavia.historico.ejb.entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sgiraldov
 */
@Entity
@Table(name = "gr_cargas_archivos_4505_detalles")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findAll", query = "SELECT g FROM GrCargasArchivos4505Detalles g"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByIdCargaArchivo4505Detalle", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.idCargaArchivo4505Detalle = :idCargaArchivo4505Detalle"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByIdRegistro", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.idRegistro = :idRegistro"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByIdProgramacion", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.idProgramacion = :idProgramacion"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByTipoRegistro", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.tipoRegistro = :tipoRegistro"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByConsecutivo", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.consecutivo = :consecutivo"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByCodigoHabilitacionIps", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.codigoHabilitacionIps = :codigoHabilitacionIps"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByCodTipoDocumento", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.codTipoDocumento = :codTipoDocumento"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByDocumentoAfiliado", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.documentoAfiliado = :documentoAfiliado"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByPrimerApellido", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.primerApellido = :primerApellido"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findBySegundoApellido", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.segundoApellido = :segundoApellido"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByPrimerNombre", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.primerNombre = :primerNombre"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findBySegundoNombre", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.segundoNombre = :segundoNombre"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecNacimiento", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecNacimiento = :fecNacimiento"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findBySexo", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.sexo = :sexo"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByGrupoEtnico", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.grupoEtnico = :grupoEtnico"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByOcupacion", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.ocupacion = :ocupacion"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByNivelEducativo", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.nivelEducativo = :nivelEducativo"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByGestacion", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.gestacion = :gestacion"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findBySifilisGestaCong", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.sifilisGestaCong = :sifilisGestaCong"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByHipertenGestacional", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.hipertenGestacional = :hipertenGestacional"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByHipotiroidismoCong", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.hipotiroidismoCong = :hipotiroidismoCong"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findBySintomaticoRespi", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.sintomaticoRespi = :sintomaticoRespi"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByTuberculosisMulti", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.tuberculosisMulti = :tuberculosisMulti"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByLepra", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.lepra = :lepra"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByObesidadDesnutri", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.obesidadDesnutri = :obesidadDesnutri"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByVictimaMaltrato", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.victimaMaltrato = :victimaMaltrato"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByVictimaViolencia", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.victimaViolencia = :victimaViolencia"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByInfecTrasmSexual", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.infecTrasmSexual = :infecTrasmSexual"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByEnfermedadMental", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.enfermedadMental = :enfermedadMental"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByCancerCervix", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.cancerCervix = :cancerCervix"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByCancerSeno", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.cancerSeno = :cancerSeno"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFluorosisDental", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fluorosisDental = :fluorosisDental"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecPeso", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecPeso = :fecPeso"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByPesoKilogramos", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.pesoKilogramos = :pesoKilogramos"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecTalla", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecTalla = :fecTalla"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByTallaCentimetros", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.tallaCentimetros = :tallaCentimetros"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecProbParto", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecProbParto = :fecProbParto"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByEdadGestaNacer", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.edadGestaNacer = :edadGestaNacer"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByBcg", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.bcg = :bcg"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByHepaBMenorUnAno", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.hepaBMenorUnAno = :hepaBMenorUnAno"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByPentavalente", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.pentavalente = :pentavalente"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByPolio", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.polio = :polio"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByDptMenores5Anos", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.dptMenores5Anos = :dptMenores5Anos"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByRotavirus", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.rotavirus = :rotavirus"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByNeumococo", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.neumococo = :neumococo"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByInfluenzaNinos", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.influenzaNinos = :influenzaNinos"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFiAmaNinos1Ano", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fiAmaNinos1Ano = :fiAmaNinos1Ano"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByHepatitisA", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.hepatitisA = :hepatitisA"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByTripleViralNinos", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.tripleViralNinos = :tripleViralNinos"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByVph", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.vph = :vph"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByTdTt", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.tdTt = :tdTt"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByContPlacaBacte", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.contPlacaBacte = :contPlacaBacte"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecParCesar", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecParCesar = :fecParCesar"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecSalParCesa", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecSalParCesa = :fecSalParCesa"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecConsLacMater", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecConsLacMater = :fecConsLacMater"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecContRecienNacido", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecContRecienNacido = :fecContRecienNacido"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecPlanFamiPriVez", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecPlanFamiPriVez = :fecPlanFamiPriVez"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findBySumiAnticonceptivo", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.sumiAnticonceptivo = :sumiAnticonceptivo"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecSumiAnti", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecSumiAnti = :fecSumiAnti"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecControlPrePriVez", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecControlPrePriVez = :fecControlPrePriVez"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByControlPrenatal", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.controlPrenatal = :controlPrenatal"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecUltimoContPrenatal", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecUltimoContPrenatal = :fecUltimoContPrenatal"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByAcidoFolConPren", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.acidoFolConPren = :acidoFolConPren"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findBySulfaFerConPren", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.sulfaFerConPren = :sulfaFerConPren"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByCarCalConPrena", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.carCalConPrena = :carCalConPrena"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecValAgudezaVisual", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecValAgudezaVisual = :fecValAgudezaVisual"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecConsuOftalmologia", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecConsuOftalmologia = :fecConsuOftalmologia"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecDiagDesnutri", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecDiagDesnutri = :fecDiagDesnutri"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecConVictimaMaltrato", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecConVictimaMaltrato = :fecConVictimaMaltrato"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecConVictimaViolSex", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecConVictimaViolSex = :fecConVictimaViolSex"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecConsultaNutricion", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecConsultaNutricion = :fecConsultaNutricion"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecConsultaPsicologia", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecConsultaPsicologia = :fecConsultaPsicologia"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecConsCreciDesarro", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecConsCreciDesarro = :fecConsCreciDesarro"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findBySulFerrUcm10Anos", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.sulFerrUcm10Anos = :sulFerrUcm10Anos"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByVitamiAUcm10Anos", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.vitamiAUcm10Anos = :vitamiAUcm10Anos"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecConJovenPriVez", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecConJovenPriVez = :fecConJovenPriVez"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecConAdultoPriVez", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecConAdultoPriVez = :fecConAdultoPriVez"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByPreserPacientesIts", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.preserPacientesIts = :preserPacientesIts"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecAsePreTestElisa", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecAsePreTestElisa = :fecAsePreTestElisa"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecAsePosTestElisa", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecAsePosTestElisa = :fecAsePosTestElisa"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByAnDeEsDaSpaBip", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.anDeEsDaSpaBip = :anDeEsDaSpaBip"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecAntHepBGes", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecAntHepBGes = :fecAntHepBGes"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByResHepatitisBGest", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.resHepatitisBGest = :resHepatitisBGest"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecSeroSifilis", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecSeroSifilis = :fecSeroSifilis"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByResSerologiaSifilis", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.resSerologiaSifilis = :resSerologiaSifilis"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecTomaElisaVih", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecTomaElisaVih = :fecTomaElisaVih"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByResultadoElisaVih", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.resultadoElisaVih = :resultadoElisaVih"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecTshNeonatal", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecTshNeonatal = :fecTshNeonatal"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByResulTshNeonatal", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.resulTshNeonatal = :resulTshNeonatal"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByTamizCancerCervix", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.tamizCancerCervix = :tamizCancerCervix"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecCitologia", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecCitologia = :fecCitologia"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByCitologiaBethesda", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.citologiaBethesda = :citologiaBethesda"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByCalidadCervicouter", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.calidadCervicouter = :calidadCervicouter"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByCodHabIpsTomaCc", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.codHabIpsTomaCc = :codHabIpsTomaCc"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecColposcopia", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecColposcopia = :fecColposcopia"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByCodHabIpsTomaCol", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.codHabIpsTomaCol = :codHabIpsTomaCol"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecBiopsiaCervi", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecBiopsiaCervi = :fecBiopsiaCervi"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByResBiopsiaCervical", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.resBiopsiaCervical = :resBiopsiaCervical"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByCodIpsTomaBiCer", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.codIpsTomaBiCer = :codIpsTomaBiCer"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecMamografia", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecMamografia = :fecMamografia"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByResultadoMamografia", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.resultadoMamografia = :resultadoMamografia"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByCodIpsTomaMamog", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.codIpsTomaMamog = :codIpsTomaMamog"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecBiopSenoBacaf", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecBiopSenoBacaf = :fecBiopSenoBacaf"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecResulBiopSeno", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecResulBiopSeno = :fecResulBiopSeno"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByResulBiopsiaSeno", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.resulBiopsiaSeno = :resulBiopsiaSeno"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByCodIpsTomaBioSen", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.codIpsTomaBioSen = :codIpsTomaBioSen"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecHemoglobina", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecHemoglobina = :fecHemoglobina"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByHemoglobina", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.hemoglobina = :hemoglobina"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecGlicemiaBasal", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecGlicemiaBasal = :fecGlicemiaBasal"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecCreatinina", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecCreatinina = :fecCreatinina"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByCreatinina", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.creatinina = :creatinina"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecHemoGlicosi", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecHemoGlicosi = :fecHemoGlicosi"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByHemoglobinaGlicosil", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.hemoglobinaGlicosil = :hemoglobinaGlicosil"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecMicroalbumi", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecMicroalbumi = :fecMicroalbumi"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecTomaHdl", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecTomaHdl = :fecTomaHdl"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecBaciloscoDiag", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecBaciloscoDiag = :fecBaciloscoDiag"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByBaciloscopiaDiag", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.baciloscopiaDiag = :baciloscopiaDiag"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByTrataHipoCongenito", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.trataHipoCongenito = :trataHipoCongenito"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByTrataSifiGesta", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.trataSifiGesta = :trataSifiGesta"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByTraSifiCongenita", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.traSifiCongenita = :traSifiCongenita"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByTratamientoLepra", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.tratamientoLepra = :tratamientoLepra"),
    @NamedQuery(name = "GrCargasArchivos4505Detalles.findByFecFinLeishma", query = "SELECT g FROM GrCargasArchivos4505Detalles g WHERE g.fecFinLeishma = :fecFinLeishma")})
public class GrCargasArchivos4505Detalles implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_carga_archivo_4505_detalle")
    private Integer idCargaArchivo4505Detalle;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_registro")
    private int idRegistro;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_programacion")
    private int idProgramacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "tipo_registro")
    private String tipoRegistro;
    @Basic(optional = false)
    @NotNull
    @Column(name = "consecutivo")
    private long consecutivo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "codigo_habilitacion_ips")
    private String codigoHabilitacionIps;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 3)
    @Column(name = "cod_tipo_documento")
    private String codTipoDocumento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "documento_afiliado")
    private String documentoAfiliado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "primer_apellido")
    private String primerApellido;
    @Size(max = 50)
    @Column(name = "segundo_apellido")
    private String segundoApellido;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "primer_nombre")
    private String primerNombre;
    @Size(max = 50)
    @Column(name = "segundo_nombre")
    private String segundoNombre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fec_nacimiento")
    @Temporal(TemporalType.DATE)
    private Date fecNacimiento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "sexo")
    private String sexo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "grupo_etnico")
    private String grupoEtnico;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "ocupacion")
    private String ocupacion;
    @Size(max = 20)
    @Column(name = "nivel_educativo")
    private String nivelEducativo;
    @Size(max = 20)
    @Column(name = "gestacion")
    private String gestacion;
    @Size(max = 20)
    @Column(name = "sifilis_gesta_cong")
    private String sifilisGestaCong;
    @Size(max = 20)
    @Column(name = "hiperten_gestacional")
    private String hipertenGestacional;
    @Size(max = 20)
    @Column(name = "hipotiroidismo_cong")
    private String hipotiroidismoCong;
    @Size(max = 20)
    @Column(name = "sintomatico_respi")
    private String sintomaticoRespi;
    @Size(max = 20)
    @Column(name = "tuberculosis_multi")
    private String tuberculosisMulti;
    @Size(max = 20)
    @Column(name = "lepra")
    private String lepra;
    @Size(max = 20)
    @Column(name = "obesidad_desnutri")
    private String obesidadDesnutri;
    @Size(max = 20)
    @Column(name = "victima_maltrato")
    private String victimaMaltrato;
    @Size(max = 20)
    @Column(name = "victima_violencia")
    private String victimaViolencia;
    @Size(max = 20)
    @Column(name = "infec_trasm_sexual")
    private String infecTrasmSexual;
    @Size(max = 20)
    @Column(name = "enfermedad_mental")
    private String enfermedadMental;
    @Size(max = 20)
    @Column(name = "cancer_cervix")
    private String cancerCervix;
    @Size(max = 20)
    @Column(name = "cancer_seno")
    private String cancerSeno;
    @Size(max = 20)
    @Column(name = "fluorosis_dental")
    private String fluorosisDental;
    @Column(name = "fec_peso")
    @Temporal(TemporalType.DATE)
    private Date fecPeso;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "peso_kilogramos")
    private BigDecimal pesoKilogramos;
    @Column(name = "fec_talla")
    @Temporal(TemporalType.DATE)
    private Date fecTalla;
    @Column(name = "talla_centimetros")
    private BigDecimal tallaCentimetros;
    @Column(name = "fec_prob_parto")
    @Temporal(TemporalType.DATE)
    private Date fecProbParto;
    @Column(name = "edad_gesta_nacer")
    private Short edadGestaNacer;
    @Size(max = 20)
    @Column(name = "bcg")
    private String bcg;
    @Size(max = 20)
    @Column(name = "hepa_b_menor_un_ano")
    private String hepaBMenorUnAno;
    @Size(max = 20)
    @Column(name = "pentavalente")
    private String pentavalente;
    @Size(max = 20)
    @Column(name = "polio")
    private String polio;
    @Size(max = 20)
    @Column(name = "dpt_menores_5_anos")
    private String dptMenores5Anos;
    @Size(max = 20)
    @Column(name = "rotavirus")
    private String rotavirus;
    @Size(max = 20)
    @Column(name = "neumococo")
    private String neumococo;
    @Size(max = 20)
    @Column(name = "influenza_ninos")
    private String influenzaNinos;
    @Size(max = 20)
    @Column(name = "fi_ama_ninos_1_ano")
    private String fiAmaNinos1Ano;
    @Size(max = 20)
    @Column(name = "hepatitis_a")
    private String hepatitisA;
    @Size(max = 20)
    @Column(name = "triple_viral_ninos")
    private String tripleViralNinos;
    @Size(max = 20)
    @Column(name = "vph")
    private String vph;
    @Size(max = 20)
    @Column(name = "td_tt")
    private String tdTt;
    @Size(max = 20)
    @Column(name = "cont_placa_bacte")
    private String contPlacaBacte;
    @Column(name = "fec_par_cesar")
    @Temporal(TemporalType.DATE)
    private Date fecParCesar;
    @Column(name = "fec_sal_par_cesa")
    @Temporal(TemporalType.DATE)
    private Date fecSalParCesa;
    @Column(name = "fec_cons_lac_mater")
    @Temporal(TemporalType.DATE)
    private Date fecConsLacMater;
    @Column(name = "fec_cont_recien_nacido")
    @Temporal(TemporalType.DATE)
    private Date fecContRecienNacido;
    @Column(name = "fec_plan_fami_pri_vez")
    @Temporal(TemporalType.DATE)
    private Date fecPlanFamiPriVez;
    @Size(max = 20)
    @Column(name = "sumi_anticonceptivo")
    private String sumiAnticonceptivo;
    @Column(name = "fec_sumi_anti")
    @Temporal(TemporalType.DATE)
    private Date fecSumiAnti;
    @Column(name = "fec_control_pre_pri_vez")
    @Temporal(TemporalType.DATE)
    private Date fecControlPrePriVez;
    @Size(max = 20)
    @Column(name = "control_prenatal")
    private String controlPrenatal;
    @Column(name = "fec_ultimo_cont_prenatal")
    @Temporal(TemporalType.DATE)
    private Date fecUltimoContPrenatal;
    @Size(max = 20)
    @Column(name = "acido_fol_con_pren")
    private String acidoFolConPren;
    @Size(max = 20)
    @Column(name = "sulfa_fer_con_pren")
    private String sulfaFerConPren;
    @Size(max = 20)
    @Column(name = "car_cal_con_prena")
    private String carCalConPrena;
    @Column(name = "fec_val_agudeza_visual")
    @Temporal(TemporalType.DATE)
    private Date fecValAgudezaVisual;
    @Column(name = "fec_consu_oftalmologia")
    @Temporal(TemporalType.DATE)
    private Date fecConsuOftalmologia;
    @Column(name = "fec_diag_desnutri")
    @Temporal(TemporalType.DATE)
    private Date fecDiagDesnutri;
    @Column(name = "fec_con_victima_maltrato")
    @Temporal(TemporalType.DATE)
    private Date fecConVictimaMaltrato;
    @Column(name = "fec_con_victima_viol_sex")
    @Temporal(TemporalType.DATE)
    private Date fecConVictimaViolSex;
    @Column(name = "fec_consulta_nutricion")
    @Temporal(TemporalType.DATE)
    private Date fecConsultaNutricion;
    @Column(name = "fec_consulta_psicologia")
    @Temporal(TemporalType.DATE)
    private Date fecConsultaPsicologia;
    @Column(name = "fec_cons_creci_desarro")
    @Temporal(TemporalType.DATE)
    private Date fecConsCreciDesarro;
    @Size(max = 20)
    @Column(name = "sul_ferr_ucm_10_anos")
    private String sulFerrUcm10Anos;
    @Size(max = 20)
    @Column(name = "vitami_a_ucm_10_anos")
    private String vitamiAUcm10Anos;
    @Column(name = "fec_con_joven_pri_vez")
    @Temporal(TemporalType.DATE)
    private Date fecConJovenPriVez;
    @Column(name = "fec_con_adulto_pri_vez")
    @Temporal(TemporalType.DATE)
    private Date fecConAdultoPriVez;
    @Size(max = 20)
    @Column(name = "preser_pacientes_its")
    private String preserPacientesIts;
    @Column(name = "fec_ase_pre_test_elisa")
    @Temporal(TemporalType.DATE)
    private Date fecAsePreTestElisa;
    @Column(name = "fec_ase_pos_test_elisa")
    @Temporal(TemporalType.DATE)
    private Date fecAsePosTestElisa;
    @Size(max = 20)
    @Column(name = "an_de_es_da_spa_bip")
    private String anDeEsDaSpaBip;
    @Column(name = "fec_ant_hep_b_ges")
    @Temporal(TemporalType.DATE)
    private Date fecAntHepBGes;
    @Size(max = 20)
    @Column(name = "res_hepatitis_b_gest")
    private String resHepatitisBGest;
    @Column(name = "fec_sero_sifilis")
    @Temporal(TemporalType.DATE)
    private Date fecSeroSifilis;
    @Size(max = 20)
    @Column(name = "res_serologia_sifilis")
    private String resSerologiaSifilis;
    @Column(name = "fec_toma_elisa_vih")
    @Temporal(TemporalType.DATE)
    private Date fecTomaElisaVih;
    @Size(max = 20)
    @Column(name = "resultado_elisa_vih")
    private String resultadoElisaVih;
    @Column(name = "fec_tsh_neonatal")
    @Temporal(TemporalType.DATE)
    private Date fecTshNeonatal;
    @Size(max = 20)
    @Column(name = "resul_tsh_neonatal")
    private String resulTshNeonatal;
    @Size(max = 20)
    @Column(name = "tamiz_cancer_cervix")
    private String tamizCancerCervix;
    @Column(name = "fec_citologia")
    @Temporal(TemporalType.DATE)
    private Date fecCitologia;
    @Size(max = 20)
    @Column(name = "citologia_bethesda")
    private String citologiaBethesda;
    @Size(max = 20)
    @Column(name = "calidad_cervicouter")
    private String calidadCervicouter;
    @Size(max = 20)
    @Column(name = "cod_hab_ips_toma_cc")
    private String codHabIpsTomaCc;
    @Column(name = "fec_colposcopia")
    @Temporal(TemporalType.DATE)
    private Date fecColposcopia;
    @Size(max = 20)
    @Column(name = "cod_hab_ips_toma_col")
    private String codHabIpsTomaCol;
    @Column(name = "fec_biopsia_cervi")
    @Temporal(TemporalType.DATE)
    private Date fecBiopsiaCervi;
    @Size(max = 20)
    @Column(name = "res_biopsia_cervical")
    private String resBiopsiaCervical;
    @Size(max = 20)
    @Column(name = "cod_ips_toma_bi_cer")
    private String codIpsTomaBiCer;
    @Column(name = "fec_mamografia")
    @Temporal(TemporalType.DATE)
    private Date fecMamografia;
    @Size(max = 20)
    @Column(name = "resultado_mamografia")
    private String resultadoMamografia;
    @Size(max = 20)
    @Column(name = "cod_ips_toma_mamog")
    private String codIpsTomaMamog;
    @Column(name = "fec_biop_seno_bacaf")
    @Temporal(TemporalType.DATE)
    private Date fecBiopSenoBacaf;
    @Column(name = "fec_resul_biop_seno")
    @Temporal(TemporalType.DATE)
    private Date fecResulBiopSeno;
    @Size(max = 20)
    @Column(name = "resul_biopsia_seno")
    private String resulBiopsiaSeno;
    @Size(max = 20)
    @Column(name = "cod_ips_toma_bio_sen")
    private String codIpsTomaBioSen;
    @Column(name = "fec_hemoglobina")
    @Temporal(TemporalType.DATE)
    private Date fecHemoglobina;
    @Column(name = "hemoglobina")
    private BigDecimal hemoglobina;
    @Column(name = "fec_glicemia_basal")
    @Temporal(TemporalType.DATE)
    private Date fecGlicemiaBasal;
    @Column(name = "fec_creatinina")
    @Temporal(TemporalType.DATE)
    private Date fecCreatinina;
    @Column(name = "creatinina")
    private BigDecimal creatinina;
    @Column(name = "fec_hemo_glicosi")
    @Temporal(TemporalType.DATE)
    private Date fecHemoGlicosi;
    @Column(name = "hemoglobina_glicosil")
    private BigDecimal hemoglobinaGlicosil;
    @Column(name = "fec_microalbumi")
    @Temporal(TemporalType.DATE)
    private Date fecMicroalbumi;
    @Column(name = "fec_toma_hdl")
    @Temporal(TemporalType.DATE)
    private Date fecTomaHdl;
    @Column(name = "fec_bacilosco_diag")
    @Temporal(TemporalType.DATE)
    private Date fecBaciloscoDiag;
    @Size(max = 20)
    @Column(name = "baciloscopia_diag")
    private String baciloscopiaDiag;
    @Size(max = 20)
    @Column(name = "trata_hipo_congenito")
    private String trataHipoCongenito;
    @Size(max = 20)
    @Column(name = "trata_sifi_gesta")
    private String trataSifiGesta;
    @Size(max = 20)
    @Column(name = "tra_sifi_congenita")
    private String traSifiCongenita;
    @Size(max = 20)
    @Column(name = "tratamiento_lepra")
    private String tratamientoLepra;
    @Column(name = "fec_fin_leishma")
    @Temporal(TemporalType.DATE)
    private Date fecFinLeishma;
    @JoinColumn(name = "id_ips_sede_cc", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSedeCc;
    @JoinColumn(name = "id_ips_sede_mamog", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSedeMamog;
    @JoinColumn(name = "id_ips_sede", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSede;
    @JoinColumn(name = "id_ips_sede_bio_sen", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSedeBioSen;
    @JoinColumn(name = "id_ips_sede_col", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSedeCol;
    @JoinColumn(name = "id_carga_archivo_4505", referencedColumnName = "id_carga_archivo_4505")
    @ManyToOne(fetch = FetchType.LAZY)
    private GrCargasArchivos4505 idCargaArchivo4505;
    @JoinColumn(name = "id_afiliado", referencedColumnName = "id_afiliado")
    @ManyToOne(fetch = FetchType.LAZY)
    private AfAfiliados idAfiliado;
    @JoinColumn(name = "id_ips_sede_bi_cer", referencedColumnName = "id_ips_sede")
    @ManyToOne(fetch = FetchType.LAZY)
    private CoIpsSedes idIpsSedeBiCer;

    public GrCargasArchivos4505Detalles() {
    }

    public GrCargasArchivos4505Detalles(Integer idCargaArchivo4505Detalle) {
        this.idCargaArchivo4505Detalle = idCargaArchivo4505Detalle;
    }

    public GrCargasArchivos4505Detalles(Integer idCargaArchivo4505Detalle, int idRegistro, int idProgramacion, String tipoRegistro, long consecutivo, String codigoHabilitacionIps, String codTipoDocumento, String documentoAfiliado, String primerApellido, String primerNombre, Date fecNacimiento, String sexo, String grupoEtnico, String ocupacion) {
        this.idCargaArchivo4505Detalle = idCargaArchivo4505Detalle;
        this.idRegistro = idRegistro;
        this.idProgramacion = idProgramacion;
        this.tipoRegistro = tipoRegistro;
        this.consecutivo = consecutivo;
        this.codigoHabilitacionIps = codigoHabilitacionIps;
        this.codTipoDocumento = codTipoDocumento;
        this.documentoAfiliado = documentoAfiliado;
        this.primerApellido = primerApellido;
        this.primerNombre = primerNombre;
        this.fecNacimiento = fecNacimiento;
        this.sexo = sexo;
        this.grupoEtnico = grupoEtnico;
        this.ocupacion = ocupacion;
    }

    public Integer getIdCargaArchivo4505Detalle() {
        return idCargaArchivo4505Detalle;
    }

    public void setIdCargaArchivo4505Detalle(Integer idCargaArchivo4505Detalle) {
        this.idCargaArchivo4505Detalle = idCargaArchivo4505Detalle;
    }

    public int getIdRegistro() {
        return idRegistro;
    }

    public void setIdRegistro(int idRegistro) {
        this.idRegistro = idRegistro;
    }

    public int getIdProgramacion() {
        return idProgramacion;
    }

    public void setIdProgramacion(int idProgramacion) {
        this.idProgramacion = idProgramacion;
    }

    public String getTipoRegistro() {
        return tipoRegistro;
    }

    public void setTipoRegistro(String tipoRegistro) {
        this.tipoRegistro = tipoRegistro;
    }

    public long getConsecutivo() {
        return consecutivo;
    }

    public void setConsecutivo(long consecutivo) {
        this.consecutivo = consecutivo;
    }

    public String getCodigoHabilitacionIps() {
        return codigoHabilitacionIps;
    }

    public void setCodigoHabilitacionIps(String codigoHabilitacionIps) {
        this.codigoHabilitacionIps = codigoHabilitacionIps;
    }

    public String getCodTipoDocumento() {
        return codTipoDocumento;
    }

    public void setCodTipoDocumento(String codTipoDocumento) {
        this.codTipoDocumento = codTipoDocumento;
    }

    public String getDocumentoAfiliado() {
        return documentoAfiliado;
    }

    public void setDocumentoAfiliado(String documentoAfiliado) {
        this.documentoAfiliado = documentoAfiliado;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return segundoNombre;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public Date getFecNacimiento() {
        return fecNacimiento;
    }

    public void setFecNacimiento(Date fecNacimiento) {
        this.fecNacimiento = fecNacimiento;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getGrupoEtnico() {
        return grupoEtnico;
    }

    public void setGrupoEtnico(String grupoEtnico) {
        this.grupoEtnico = grupoEtnico;
    }

    public String getOcupacion() {
        return ocupacion;
    }

    public void setOcupacion(String ocupacion) {
        this.ocupacion = ocupacion;
    }

    public String getNivelEducativo() {
        return nivelEducativo;
    }

    public void setNivelEducativo(String nivelEducativo) {
        this.nivelEducativo = nivelEducativo;
    }

    public String getGestacion() {
        return gestacion;
    }

    public void setGestacion(String gestacion) {
        this.gestacion = gestacion;
    }

    public String getSifilisGestaCong() {
        return sifilisGestaCong;
    }

    public void setSifilisGestaCong(String sifilisGestaCong) {
        this.sifilisGestaCong = sifilisGestaCong;
    }

    public String getHipertenGestacional() {
        return hipertenGestacional;
    }

    public void setHipertenGestacional(String hipertenGestacional) {
        this.hipertenGestacional = hipertenGestacional;
    }

    public String getHipotiroidismoCong() {
        return hipotiroidismoCong;
    }

    public void setHipotiroidismoCong(String hipotiroidismoCong) {
        this.hipotiroidismoCong = hipotiroidismoCong;
    }

    public String getSintomaticoRespi() {
        return sintomaticoRespi;
    }

    public void setSintomaticoRespi(String sintomaticoRespi) {
        this.sintomaticoRespi = sintomaticoRespi;
    }

    public String getTuberculosisMulti() {
        return tuberculosisMulti;
    }

    public void setTuberculosisMulti(String tuberculosisMulti) {
        this.tuberculosisMulti = tuberculosisMulti;
    }

    public String getLepra() {
        return lepra;
    }

    public void setLepra(String lepra) {
        this.lepra = lepra;
    }

    public String getObesidadDesnutri() {
        return obesidadDesnutri;
    }

    public void setObesidadDesnutri(String obesidadDesnutri) {
        this.obesidadDesnutri = obesidadDesnutri;
    }

    public String getVictimaMaltrato() {
        return victimaMaltrato;
    }

    public void setVictimaMaltrato(String victimaMaltrato) {
        this.victimaMaltrato = victimaMaltrato;
    }

    public String getVictimaViolencia() {
        return victimaViolencia;
    }

    public void setVictimaViolencia(String victimaViolencia) {
        this.victimaViolencia = victimaViolencia;
    }

    public String getInfecTrasmSexual() {
        return infecTrasmSexual;
    }

    public void setInfecTrasmSexual(String infecTrasmSexual) {
        this.infecTrasmSexual = infecTrasmSexual;
    }

    public String getEnfermedadMental() {
        return enfermedadMental;
    }

    public void setEnfermedadMental(String enfermedadMental) {
        this.enfermedadMental = enfermedadMental;
    }

    public String getCancerCervix() {
        return cancerCervix;
    }

    public void setCancerCervix(String cancerCervix) {
        this.cancerCervix = cancerCervix;
    }

    public String getCancerSeno() {
        return cancerSeno;
    }

    public void setCancerSeno(String cancerSeno) {
        this.cancerSeno = cancerSeno;
    }

    public String getFluorosisDental() {
        return fluorosisDental;
    }

    public void setFluorosisDental(String fluorosisDental) {
        this.fluorosisDental = fluorosisDental;
    }

    public Date getFecPeso() {
        return fecPeso;
    }

    public void setFecPeso(Date fecPeso) {
        this.fecPeso = fecPeso;
    }

    public BigDecimal getPesoKilogramos() {
        return pesoKilogramos;
    }

    public void setPesoKilogramos(BigDecimal pesoKilogramos) {
        this.pesoKilogramos = pesoKilogramos;
    }

    public Date getFecTalla() {
        return fecTalla;
    }

    public void setFecTalla(Date fecTalla) {
        this.fecTalla = fecTalla;
    }

    public BigDecimal getTallaCentimetros() {
        return tallaCentimetros;
    }

    public void setTallaCentimetros(BigDecimal tallaCentimetros) {
        this.tallaCentimetros = tallaCentimetros;
    }

    public Date getFecProbParto() {
        return fecProbParto;
    }

    public void setFecProbParto(Date fecProbParto) {
        this.fecProbParto = fecProbParto;
    }

    public Short getEdadGestaNacer() {
        return edadGestaNacer;
    }

    public void setEdadGestaNacer(Short edadGestaNacer) {
        this.edadGestaNacer = edadGestaNacer;
    }

    public String getBcg() {
        return bcg;
    }

    public void setBcg(String bcg) {
        this.bcg = bcg;
    }

    public String getHepaBMenorUnAno() {
        return hepaBMenorUnAno;
    }

    public void setHepaBMenorUnAno(String hepaBMenorUnAno) {
        this.hepaBMenorUnAno = hepaBMenorUnAno;
    }

    public String getPentavalente() {
        return pentavalente;
    }

    public void setPentavalente(String pentavalente) {
        this.pentavalente = pentavalente;
    }

    public String getPolio() {
        return polio;
    }

    public void setPolio(String polio) {
        this.polio = polio;
    }

    public String getDptMenores5Anos() {
        return dptMenores5Anos;
    }

    public void setDptMenores5Anos(String dptMenores5Anos) {
        this.dptMenores5Anos = dptMenores5Anos;
    }

    public String getRotavirus() {
        return rotavirus;
    }

    public void setRotavirus(String rotavirus) {
        this.rotavirus = rotavirus;
    }

    public String getNeumococo() {
        return neumococo;
    }

    public void setNeumococo(String neumococo) {
        this.neumococo = neumococo;
    }

    public String getInfluenzaNinos() {
        return influenzaNinos;
    }

    public void setInfluenzaNinos(String influenzaNinos) {
        this.influenzaNinos = influenzaNinos;
    }

    public String getFiAmaNinos1Ano() {
        return fiAmaNinos1Ano;
    }

    public void setFiAmaNinos1Ano(String fiAmaNinos1Ano) {
        this.fiAmaNinos1Ano = fiAmaNinos1Ano;
    }

    public String getHepatitisA() {
        return hepatitisA;
    }

    public void setHepatitisA(String hepatitisA) {
        this.hepatitisA = hepatitisA;
    }

    public String getTripleViralNinos() {
        return tripleViralNinos;
    }

    public void setTripleViralNinos(String tripleViralNinos) {
        this.tripleViralNinos = tripleViralNinos;
    }

    public String getVph() {
        return vph;
    }

    public void setVph(String vph) {
        this.vph = vph;
    }

    public String getTdTt() {
        return tdTt;
    }

    public void setTdTt(String tdTt) {
        this.tdTt = tdTt;
    }

    public String getContPlacaBacte() {
        return contPlacaBacte;
    }

    public void setContPlacaBacte(String contPlacaBacte) {
        this.contPlacaBacte = contPlacaBacte;
    }

    public Date getFecParCesar() {
        return fecParCesar;
    }

    public void setFecParCesar(Date fecParCesar) {
        this.fecParCesar = fecParCesar;
    }

    public Date getFecSalParCesa() {
        return fecSalParCesa;
    }

    public void setFecSalParCesa(Date fecSalParCesa) {
        this.fecSalParCesa = fecSalParCesa;
    }

    public Date getFecConsLacMater() {
        return fecConsLacMater;
    }

    public void setFecConsLacMater(Date fecConsLacMater) {
        this.fecConsLacMater = fecConsLacMater;
    }

    public Date getFecContRecienNacido() {
        return fecContRecienNacido;
    }

    public void setFecContRecienNacido(Date fecContRecienNacido) {
        this.fecContRecienNacido = fecContRecienNacido;
    }

    public Date getFecPlanFamiPriVez() {
        return fecPlanFamiPriVez;
    }

    public void setFecPlanFamiPriVez(Date fecPlanFamiPriVez) {
        this.fecPlanFamiPriVez = fecPlanFamiPriVez;
    }

    public String getSumiAnticonceptivo() {
        return sumiAnticonceptivo;
    }

    public void setSumiAnticonceptivo(String sumiAnticonceptivo) {
        this.sumiAnticonceptivo = sumiAnticonceptivo;
    }

    public Date getFecSumiAnti() {
        return fecSumiAnti;
    }

    public void setFecSumiAnti(Date fecSumiAnti) {
        this.fecSumiAnti = fecSumiAnti;
    }

    public Date getFecControlPrePriVez() {
        return fecControlPrePriVez;
    }

    public void setFecControlPrePriVez(Date fecControlPrePriVez) {
        this.fecControlPrePriVez = fecControlPrePriVez;
    }

    public String getControlPrenatal() {
        return controlPrenatal;
    }

    public void setControlPrenatal(String controlPrenatal) {
        this.controlPrenatal = controlPrenatal;
    }

    public Date getFecUltimoContPrenatal() {
        return fecUltimoContPrenatal;
    }

    public void setFecUltimoContPrenatal(Date fecUltimoContPrenatal) {
        this.fecUltimoContPrenatal = fecUltimoContPrenatal;
    }

    public String getAcidoFolConPren() {
        return acidoFolConPren;
    }

    public void setAcidoFolConPren(String acidoFolConPren) {
        this.acidoFolConPren = acidoFolConPren;
    }

    public String getSulfaFerConPren() {
        return sulfaFerConPren;
    }

    public void setSulfaFerConPren(String sulfaFerConPren) {
        this.sulfaFerConPren = sulfaFerConPren;
    }

    public String getCarCalConPrena() {
        return carCalConPrena;
    }

    public void setCarCalConPrena(String carCalConPrena) {
        this.carCalConPrena = carCalConPrena;
    }

    public Date getFecValAgudezaVisual() {
        return fecValAgudezaVisual;
    }

    public void setFecValAgudezaVisual(Date fecValAgudezaVisual) {
        this.fecValAgudezaVisual = fecValAgudezaVisual;
    }

    public Date getFecConsuOftalmologia() {
        return fecConsuOftalmologia;
    }

    public void setFecConsuOftalmologia(Date fecConsuOftalmologia) {
        this.fecConsuOftalmologia = fecConsuOftalmologia;
    }

    public Date getFecDiagDesnutri() {
        return fecDiagDesnutri;
    }

    public void setFecDiagDesnutri(Date fecDiagDesnutri) {
        this.fecDiagDesnutri = fecDiagDesnutri;
    }

    public Date getFecConVictimaMaltrato() {
        return fecConVictimaMaltrato;
    }

    public void setFecConVictimaMaltrato(Date fecConVictimaMaltrato) {
        this.fecConVictimaMaltrato = fecConVictimaMaltrato;
    }

    public Date getFecConVictimaViolSex() {
        return fecConVictimaViolSex;
    }

    public void setFecConVictimaViolSex(Date fecConVictimaViolSex) {
        this.fecConVictimaViolSex = fecConVictimaViolSex;
    }

    public Date getFecConsultaNutricion() {
        return fecConsultaNutricion;
    }

    public void setFecConsultaNutricion(Date fecConsultaNutricion) {
        this.fecConsultaNutricion = fecConsultaNutricion;
    }

    public Date getFecConsultaPsicologia() {
        return fecConsultaPsicologia;
    }

    public void setFecConsultaPsicologia(Date fecConsultaPsicologia) {
        this.fecConsultaPsicologia = fecConsultaPsicologia;
    }

    public Date getFecConsCreciDesarro() {
        return fecConsCreciDesarro;
    }

    public void setFecConsCreciDesarro(Date fecConsCreciDesarro) {
        this.fecConsCreciDesarro = fecConsCreciDesarro;
    }

    public String getSulFerrUcm10Anos() {
        return sulFerrUcm10Anos;
    }

    public void setSulFerrUcm10Anos(String sulFerrUcm10Anos) {
        this.sulFerrUcm10Anos = sulFerrUcm10Anos;
    }

    public String getVitamiAUcm10Anos() {
        return vitamiAUcm10Anos;
    }

    public void setVitamiAUcm10Anos(String vitamiAUcm10Anos) {
        this.vitamiAUcm10Anos = vitamiAUcm10Anos;
    }

    public Date getFecConJovenPriVez() {
        return fecConJovenPriVez;
    }

    public void setFecConJovenPriVez(Date fecConJovenPriVez) {
        this.fecConJovenPriVez = fecConJovenPriVez;
    }

    public Date getFecConAdultoPriVez() {
        return fecConAdultoPriVez;
    }

    public void setFecConAdultoPriVez(Date fecConAdultoPriVez) {
        this.fecConAdultoPriVez = fecConAdultoPriVez;
    }

    public String getPreserPacientesIts() {
        return preserPacientesIts;
    }

    public void setPreserPacientesIts(String preserPacientesIts) {
        this.preserPacientesIts = preserPacientesIts;
    }

    public Date getFecAsePreTestElisa() {
        return fecAsePreTestElisa;
    }

    public void setFecAsePreTestElisa(Date fecAsePreTestElisa) {
        this.fecAsePreTestElisa = fecAsePreTestElisa;
    }

    public Date getFecAsePosTestElisa() {
        return fecAsePosTestElisa;
    }

    public void setFecAsePosTestElisa(Date fecAsePosTestElisa) {
        this.fecAsePosTestElisa = fecAsePosTestElisa;
    }

    public String getAnDeEsDaSpaBip() {
        return anDeEsDaSpaBip;
    }

    public void setAnDeEsDaSpaBip(String anDeEsDaSpaBip) {
        this.anDeEsDaSpaBip = anDeEsDaSpaBip;
    }

    public Date getFecAntHepBGes() {
        return fecAntHepBGes;
    }

    public void setFecAntHepBGes(Date fecAntHepBGes) {
        this.fecAntHepBGes = fecAntHepBGes;
    }

    public String getResHepatitisBGest() {
        return resHepatitisBGest;
    }

    public void setResHepatitisBGest(String resHepatitisBGest) {
        this.resHepatitisBGest = resHepatitisBGest;
    }

    public Date getFecSeroSifilis() {
        return fecSeroSifilis;
    }

    public void setFecSeroSifilis(Date fecSeroSifilis) {
        this.fecSeroSifilis = fecSeroSifilis;
    }

    public String getResSerologiaSifilis() {
        return resSerologiaSifilis;
    }

    public void setResSerologiaSifilis(String resSerologiaSifilis) {
        this.resSerologiaSifilis = resSerologiaSifilis;
    }

    public Date getFecTomaElisaVih() {
        return fecTomaElisaVih;
    }

    public void setFecTomaElisaVih(Date fecTomaElisaVih) {
        this.fecTomaElisaVih = fecTomaElisaVih;
    }

    public String getResultadoElisaVih() {
        return resultadoElisaVih;
    }

    public void setResultadoElisaVih(String resultadoElisaVih) {
        this.resultadoElisaVih = resultadoElisaVih;
    }

    public Date getFecTshNeonatal() {
        return fecTshNeonatal;
    }

    public void setFecTshNeonatal(Date fecTshNeonatal) {
        this.fecTshNeonatal = fecTshNeonatal;
    }

    public String getResulTshNeonatal() {
        return resulTshNeonatal;
    }

    public void setResulTshNeonatal(String resulTshNeonatal) {
        this.resulTshNeonatal = resulTshNeonatal;
    }

    public String getTamizCancerCervix() {
        return tamizCancerCervix;
    }

    public void setTamizCancerCervix(String tamizCancerCervix) {
        this.tamizCancerCervix = tamizCancerCervix;
    }

    public Date getFecCitologia() {
        return fecCitologia;
    }

    public void setFecCitologia(Date fecCitologia) {
        this.fecCitologia = fecCitologia;
    }

    public String getCitologiaBethesda() {
        return citologiaBethesda;
    }

    public void setCitologiaBethesda(String citologiaBethesda) {
        this.citologiaBethesda = citologiaBethesda;
    }

    public String getCalidadCervicouter() {
        return calidadCervicouter;
    }

    public void setCalidadCervicouter(String calidadCervicouter) {
        this.calidadCervicouter = calidadCervicouter;
    }

    public String getCodHabIpsTomaCc() {
        return codHabIpsTomaCc;
    }

    public void setCodHabIpsTomaCc(String codHabIpsTomaCc) {
        this.codHabIpsTomaCc = codHabIpsTomaCc;
    }

    public Date getFecColposcopia() {
        return fecColposcopia;
    }

    public void setFecColposcopia(Date fecColposcopia) {
        this.fecColposcopia = fecColposcopia;
    }

    public String getCodHabIpsTomaCol() {
        return codHabIpsTomaCol;
    }

    public void setCodHabIpsTomaCol(String codHabIpsTomaCol) {
        this.codHabIpsTomaCol = codHabIpsTomaCol;
    }

    public Date getFecBiopsiaCervi() {
        return fecBiopsiaCervi;
    }

    public void setFecBiopsiaCervi(Date fecBiopsiaCervi) {
        this.fecBiopsiaCervi = fecBiopsiaCervi;
    }

    public String getResBiopsiaCervical() {
        return resBiopsiaCervical;
    }

    public void setResBiopsiaCervical(String resBiopsiaCervical) {
        this.resBiopsiaCervical = resBiopsiaCervical;
    }

    public String getCodIpsTomaBiCer() {
        return codIpsTomaBiCer;
    }

    public void setCodIpsTomaBiCer(String codIpsTomaBiCer) {
        this.codIpsTomaBiCer = codIpsTomaBiCer;
    }

    public Date getFecMamografia() {
        return fecMamografia;
    }

    public void setFecMamografia(Date fecMamografia) {
        this.fecMamografia = fecMamografia;
    }

    public String getResultadoMamografia() {
        return resultadoMamografia;
    }

    public void setResultadoMamografia(String resultadoMamografia) {
        this.resultadoMamografia = resultadoMamografia;
    }

    public String getCodIpsTomaMamog() {
        return codIpsTomaMamog;
    }

    public void setCodIpsTomaMamog(String codIpsTomaMamog) {
        this.codIpsTomaMamog = codIpsTomaMamog;
    }

    public Date getFecBiopSenoBacaf() {
        return fecBiopSenoBacaf;
    }

    public void setFecBiopSenoBacaf(Date fecBiopSenoBacaf) {
        this.fecBiopSenoBacaf = fecBiopSenoBacaf;
    }

    public Date getFecResulBiopSeno() {
        return fecResulBiopSeno;
    }

    public void setFecResulBiopSeno(Date fecResulBiopSeno) {
        this.fecResulBiopSeno = fecResulBiopSeno;
    }

    public String getResulBiopsiaSeno() {
        return resulBiopsiaSeno;
    }

    public void setResulBiopsiaSeno(String resulBiopsiaSeno) {
        this.resulBiopsiaSeno = resulBiopsiaSeno;
    }

    public String getCodIpsTomaBioSen() {
        return codIpsTomaBioSen;
    }

    public void setCodIpsTomaBioSen(String codIpsTomaBioSen) {
        this.codIpsTomaBioSen = codIpsTomaBioSen;
    }

    public Date getFecHemoglobina() {
        return fecHemoglobina;
    }

    public void setFecHemoglobina(Date fecHemoglobina) {
        this.fecHemoglobina = fecHemoglobina;
    }

    public BigDecimal getHemoglobina() {
        return hemoglobina;
    }

    public void setHemoglobina(BigDecimal hemoglobina) {
        this.hemoglobina = hemoglobina;
    }

    public Date getFecGlicemiaBasal() {
        return fecGlicemiaBasal;
    }

    public void setFecGlicemiaBasal(Date fecGlicemiaBasal) {
        this.fecGlicemiaBasal = fecGlicemiaBasal;
    }

    public Date getFecCreatinina() {
        return fecCreatinina;
    }

    public void setFecCreatinina(Date fecCreatinina) {
        this.fecCreatinina = fecCreatinina;
    }

    public BigDecimal getCreatinina() {
        return creatinina;
    }

    public void setCreatinina(BigDecimal creatinina) {
        this.creatinina = creatinina;
    }

    public Date getFecHemoGlicosi() {
        return fecHemoGlicosi;
    }

    public void setFecHemoGlicosi(Date fecHemoGlicosi) {
        this.fecHemoGlicosi = fecHemoGlicosi;
    }

    public BigDecimal getHemoglobinaGlicosil() {
        return hemoglobinaGlicosil;
    }

    public void setHemoglobinaGlicosil(BigDecimal hemoglobinaGlicosil) {
        this.hemoglobinaGlicosil = hemoglobinaGlicosil;
    }

    public Date getFecMicroalbumi() {
        return fecMicroalbumi;
    }

    public void setFecMicroalbumi(Date fecMicroalbumi) {
        this.fecMicroalbumi = fecMicroalbumi;
    }

    public Date getFecTomaHdl() {
        return fecTomaHdl;
    }

    public void setFecTomaHdl(Date fecTomaHdl) {
        this.fecTomaHdl = fecTomaHdl;
    }

    public Date getFecBaciloscoDiag() {
        return fecBaciloscoDiag;
    }

    public void setFecBaciloscoDiag(Date fecBaciloscoDiag) {
        this.fecBaciloscoDiag = fecBaciloscoDiag;
    }

    public String getBaciloscopiaDiag() {
        return baciloscopiaDiag;
    }

    public void setBaciloscopiaDiag(String baciloscopiaDiag) {
        this.baciloscopiaDiag = baciloscopiaDiag;
    }

    public String getTrataHipoCongenito() {
        return trataHipoCongenito;
    }

    public void setTrataHipoCongenito(String trataHipoCongenito) {
        this.trataHipoCongenito = trataHipoCongenito;
    }

    public String getTrataSifiGesta() {
        return trataSifiGesta;
    }

    public void setTrataSifiGesta(String trataSifiGesta) {
        this.trataSifiGesta = trataSifiGesta;
    }

    public String getTraSifiCongenita() {
        return traSifiCongenita;
    }

    public void setTraSifiCongenita(String traSifiCongenita) {
        this.traSifiCongenita = traSifiCongenita;
    }

    public String getTratamientoLepra() {
        return tratamientoLepra;
    }

    public void setTratamientoLepra(String tratamientoLepra) {
        this.tratamientoLepra = tratamientoLepra;
    }

    public Date getFecFinLeishma() {
        return fecFinLeishma;
    }

    public void setFecFinLeishma(Date fecFinLeishma) {
        this.fecFinLeishma = fecFinLeishma;
    }

    public CoIpsSedes getIdIpsSedeCc() {
        return idIpsSedeCc;
    }

    public void setIdIpsSedeCc(CoIpsSedes idIpsSedeCc) {
        this.idIpsSedeCc = idIpsSedeCc;
    }

    public CoIpsSedes getIdIpsSedeMamog() {
        return idIpsSedeMamog;
    }

    public void setIdIpsSedeMamog(CoIpsSedes idIpsSedeMamog) {
        this.idIpsSedeMamog = idIpsSedeMamog;
    }

    public CoIpsSedes getIdIpsSede() {
        return idIpsSede;
    }

    public void setIdIpsSede(CoIpsSedes idIpsSede) {
        this.idIpsSede = idIpsSede;
    }

    public CoIpsSedes getIdIpsSedeBioSen() {
        return idIpsSedeBioSen;
    }

    public void setIdIpsSedeBioSen(CoIpsSedes idIpsSedeBioSen) {
        this.idIpsSedeBioSen = idIpsSedeBioSen;
    }

    public CoIpsSedes getIdIpsSedeCol() {
        return idIpsSedeCol;
    }

    public void setIdIpsSedeCol(CoIpsSedes idIpsSedeCol) {
        this.idIpsSedeCol = idIpsSedeCol;
    }

    public GrCargasArchivos4505 getIdCargaArchivo4505() {
        return idCargaArchivo4505;
    }

    public void setIdCargaArchivo4505(GrCargasArchivos4505 idCargaArchivo4505) {
        this.idCargaArchivo4505 = idCargaArchivo4505;
    }

    public AfAfiliados getIdAfiliado() {
        return idAfiliado;
    }

    public void setIdAfiliado(AfAfiliados idAfiliado) {
        this.idAfiliado = idAfiliado;
    }

    public CoIpsSedes getIdIpsSedeBiCer() {
        return idIpsSedeBiCer;
    }

    public void setIdIpsSedeBiCer(CoIpsSedes idIpsSedeBiCer) {
        this.idIpsSedeBiCer = idIpsSedeBiCer;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCargaArchivo4505Detalle != null ? idCargaArchivo4505Detalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof GrCargasArchivos4505Detalles)) {
            return false;
        }
        GrCargasArchivos4505Detalles other = (GrCargasArchivos4505Detalles) object;
        if ((this.idCargaArchivo4505Detalle == null && other.idCargaArchivo4505Detalle != null) || (this.idCargaArchivo4505Detalle != null && !this.idCargaArchivo4505Detalle.equals(other.idCargaArchivo4505Detalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.saviasaludeps.intrasavia.historico.ejb.entidades.GrCargasArchivos4505Detalles[ idCargaArchivo4505Detalle=" + idCargaArchivo4505Detalle + " ]";
    }
    
}
