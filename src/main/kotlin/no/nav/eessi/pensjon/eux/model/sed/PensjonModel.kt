package no.nav.eessi.pensjon.eux.model.sed

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.annotation.JsonValue
import java.time.LocalDate

open class MeldingOmPensjon(
	open val melding: String?,
	open val pensjon: Pensjon
)

class MeldingOmPensjonP2000(
	override val melding: String?,
	override val pensjon: P2000Pensjon
) : MeldingOmPensjon(melding, pensjon)

class MeldingOmPensjonP2200(
	override val melding: String?,
	override val pensjon: P2200Pensjon
) : MeldingOmPensjon(melding, pensjon)

@JsonIgnoreProperties(ignoreUnknown = true)
open class Pensjon(
	open val gjenlevende: Bruker? = null, // Brukes fleres steder
		//P2000
	val angitidligstdato: String? = null,
	val utsettelse: List<Utsettelse>? = null,

		//P2XXX
	@JsonProperty("ytelser")
	open val ytelser: List<YtelseFelles>? = null,
	open val forespurtstartdato: String? = null,
	open val kravDato: Krav? = null, //kravDato pkt. 9.1 P2000

		//P3000
	val landspesifikk: Landspesifikk? = null
)

interface YtelseFelles {}

@JsonIgnoreProperties(ignoreUnknown = true)
data class P2000Pensjon(
	override val ytelser: List<YtelserItemP2000>? = null,
	override val gjenlevende: Bruker? = null,
	override val kravDato: Krav? = null,
	override val forespurtstartdato: String? = null,

	val bruker: Bruker? = null,
	//P2XXX
	val vedtak: List<VedtakItem>? = null,
	val vedlegg: List<String> ? = null,
	val vedleggandre: String? = null,

	val etterspurtedokumenter: String? = null,
	val ytterligeinformasjon: String? = null,
	val trekkgrunnlag: List<String> ?= null,
	val mottaker: List<String> ?= null,
	val institusjonennaaikkesoektompensjon: List<String> ?= null
): Pensjon()


//P2000
data class Utsettelse(
	val institusjonsnavn: String? = null,
	val institusjonsid: String? = null,
	val land: String? = null,
	val institusjon: Institusjon? = null,
	val tildato: String? = null,
	@get:JsonInclude(JsonInclude.Include.NON_NULL)
	val landkode: String? = null // ISO3; eux-rina-api converts it to land (ISO2) on write
)

//P2200
@JsonIgnoreProperties(ignoreUnknown = true)
data class P2200Pensjon(
	override val ytelser: List<YtelserItemP2200>? = null,
	//TODO: P2200 CDM 4.5: $pensjon.kravDato and $pensjon.forespurtstartdato have no ACL destinations.
	// P2200.Miscellaneous.dateClaim reads $nav.krav.dato instead. Confirm intended support before
	// populating these model-only fields; use nav.krav.dato for the mapped claim date.
	override val kravDato: Krav? = null,
	override val forespurtstartdato: String? = null,

	val bruker: Bruker? = null,
	//P2XXX
	//TODO: P2200 CDM 4.5: $pensjon.vedtak and $pensjon.institusjonennaaikkesoektompensjon
	// have no template mappings. Confirm whether they belong in P2200; add verified destinations
	// in P2200_v4.5.json and paired fixtures if supported, otherwise document model-only use.
	val vedtak: List<VedtakItemP2200>? = null,
	// Mapping (P2200 CDM 4.5): $pensjon.vedlegg[x] -> P2200.Miscellaneous.attachments.value[x]
	//TODO: P2200 CDM 4.5: vedleggpensjonkoder.properties maps medisinsk_dokumentasjon to 01,
	// but P2200_oversettelser.json labels 01 as employment certificates (and 03 as education).
	// Confirm the CDM code list, then make the ACL attachment conversion version/SED-aware;
	// do not globally change shared codes. Update semantic expectations in both fixture formats.
	val vedlegg: List<String> ? = null,
	val vedleggandre: String? = null,

	val etterspurtedokumenter: String? = null,
	val ytterligeinformasjon: String? = null,
	val trekkgrunnlag: List<String> ?= null,
	val mottaker: List<String> ?= null,
	val institusjonennaaikkesoektompensjon: List<String> ?= null
): Pensjon()

//Institusjon
@JsonIgnoreProperties(ignoreUnknown = true)
data class Institusjon(
        val institusjonsid: String? = null,
        val institusjonsnavn: String? = null,
        val saksnummer: String? = null,
        val sektor: String? = null,
        val land: String? = null,
		val personNr: String? = null,
		val pin: String? = null,
        val utstedelsesDato: String? = null,  //4.1.4.
        @get:JsonInclude(JsonInclude.Include.NON_NULL)
        val landkode: String? = null // ISO3; eux-rina-api converts it to land (ISO2) on write
)

//P2200 - P7000
@JsonIgnoreProperties(ignoreUnknown = true)
data class YtelserItemP2200(
	val institusjon: Institusjon? = null,
	//TODO: P2200 CDM 4.5: legacy $pensjon.ytelser[x].institusjon.pin has no ACL destination.
	// Use pin.identifikator for this version; add a version-aware adapter in the producer if
	// legacy data must be retained, and verify that conflicting PIN values are not silently chosen.
	val pin: PinItem? = null,
	val startdatoutbetaling: String? = null,
	val annenytelse: String? = null,
	//Dette feltet finnes KUN i P2200
	val basertPaa: List<BasertPaa>? = null,
	val ytelse: String? = null,
	val startdatoretttilytelse: String? = null,
	val sluttdatoutbetaling: String? = null,
	// Mapping (P2200 CDM 4.5): $pensjon.ytelser[x].sluttdatoRettTilUtbetaling
	// -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].endDateEntitlementBenefits
	val sluttdatoRettTilUtbetaling: String? = null,
	val beloep: List<BeloepItem>? = null,
	val status: String? = null
	) : YtelseFelles

@JsonIgnoreProperties(ignoreUnknown = true)
data class YtelserItemP2000(
	val institusjon: Institusjon? = null,
	//TODO: P2200 CDM 4.5: legacy $pensjon.ytelser[x].institusjon.pin has no ACL destination.
	// Use pin.identifikator for this version; add a version-aware adapter in the producer if
	// legacy data must be retained, and verify that conflicting PIN values are not silently chosen.
	val pin: PinItem? = null,
	val startdatoutbetaling: String? = null,
	val annenytelse: String? = null,
	val totalBruttobeloepArbeidsbasert: String? = null,
	val botidEllerArbeid: String? = null,
	val totalBruttobeloepBostedsbasert: String? = null,
	val ytelse: String? = null,
	val startdatoretttilytelse: String? = null,
	val sluttdatoutbetaling: String? = null,
	val sluttdatoRettTilUtbetaling: String? = null,
	val beloep: List<BeloepItem>? = null,
	val status: String? = null,
) : YtelseFelles

@JsonIgnoreProperties(ignoreUnknown = true)
data class YtelserItemP2100(
	val startdatoutbetaling: String? = null,
	val beloep: List<BeloepItem>? = null,
	val startdatoretttilytelse: String? = null,
	val status: String? = null,
	val institusjon: Institusjon? = null,
	val sluttdatoRettTilUtbetaling: String? = null,
	val sluttdatoutbetaling: String? = null,
	val annenytelse: String? = null,
	val ytelse: String? = null,
	val retttilytelsevedsykdom: String? = null,
) : YtelseFelles

@JsonIgnoreProperties(ignoreUnknown = true)
data class YtelserItemP7000(
	val beloep: List<BeloepItem>? = null,
	val sluttdatoutbetaling: String? = null,
	val startdatoretttilytelse: String? = null,
	val institusjon: Institusjon? = null,
) : YtelseFelles

@JsonIgnoreProperties(ignoreUnknown = true)
data class BeloepItem(
		val annenbetalingshyppighetytelse: String? = null,
        val betalingshyppighetytelse: Betalingshyppighet? = null,
        val valuta: String? = null,
        val beloep: String? = null,
		val beloepBrutto: String? = null,
        val gjeldendesiden: String? = null,
        val utbetalingshyppighetAnnen: String? = null
)

data class BasertPaa(
	val totalBruttobeloepBostedsbasert: String? = null,
	val totalBruttobeloepArbeidsbasert: String? = null,
	val botidEllerArbeid: String?,
	)

enum class BotidEllerArbeid(@JsonValue val kode: String) {
	botid("01"),
	i_arbeid("02"),
	annet("99")
}
enum class Betalingshyppighet(@JsonValue val kode: String) {
	aarlig("01"),
	kvartalsvis("02"),
	maaned_12_per_aar("03"),
	maaned_13_per_aar("04"),
	maaned_14_per_aar("05"),
	ukentlig("06"),
	annet("99");
}

enum class StatusType(@JsonValue val kode: String) {
	TIL_BEHANDLING("01"),
	INNV("02"),
	AVSL("03"),
	OPPHOER("");

	companion object {
		@JvmStatic
		fun from(s: String): StatusType {
			return StatusType.entries.firstOrNull { it.kode == s } ?: OPPHOER
		}
	}

}

data class KravtypeItem(
        val datoFrist: String? = null,     //6.5.1 i P6000
        val krav: String? = null
)

data class VedtakItem(
	val grunnlag: Grunnlag? = null,
	val virkningsdato: String? = null,
	val ukjent: Ukjent? = null,
	val type: String? = null,  //felt 4.1 Kontekst for overføring (Type pensjon)
	val resultat: String? = null,
	val beregning: List<BeregningItem>? = null,
	val avslagbegrunnelse: List<AvslagbegrunnelseItem>? = null,
	val basertPaa: String? = null,
	val artikkel: String? = null,
	val basertPaaAnnen: String? = null,
	val delvisstans: DelvisstansItem? = null, //2021.09.06, lagt inn grunnet mapping
	val kjoeringsdato: String? = null,
	val begrunnelseAnnen: String ? = null,
	@JsonInclude(JsonInclude.Include.NON_NULL)
	val iverksettelsesTidspunkt: LocalDate ? = null,

)

data class Ukjent(
        val beloepBrutto: BeloepBrutto? = null
)

data class ReduksjonItem(
	val type: String? = null,
	val virkningsdato: List<VirkningsdatoItem>? = null,
	val aarsak: Arsak? = null,
	val artikkeltype: String? = null
)

data class VirkningsdatoItem(
        val startdato: String? = null,
        val sluttdato: String? = null
)

data class Arsak(
        val inntektAnnen: String? = null,
        val annenytelseellerinntekt: String? = null
)

data class Grunnlag(
	val medlemskap: String? = null,
	val opptjening: Opptjening? = null,
	val framtidigtrygdetid: String? = null
)

data class Opptjening(
        val forsikredeAnnen: String? = null
)

data class AvslagbegrunnelseItem(
        val begrunnelse: String? = null,
        val annenbegrunnelse: String? = null
)

data class VedtakItemP2200(
	val mottaker: List<String>? = null,
	val trekkgrunnlag: List<String>? = null
)

data class BeregningItem(
	val valuta: String? = null,
	val beloepBrutto: BeloepBrutto? = null,
	val beloepNetto: BeloepBrutto? = null,
	val periode: Periode? = null,
	val utbetalingshyppighet: String? = null,
	val utbetalingshyppighetAnnen: String? = null
)

data class BeloepBrutto(
        val ytelseskomponentTilleggspensjon: String? = null,
        val beloep: String? = null,
        val ytelseskomponentGrunnpensjon: String? = null,
        val ytelseskomponentAnnen: String? = null
)

data class Periode(
        val fom: String? = null,
        val tom: String? = null,
		val extra: String? = null
)
