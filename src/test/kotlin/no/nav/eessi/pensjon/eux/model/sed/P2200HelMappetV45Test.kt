package no.nav.eessi.pensjon.eux.model.sed

import no.nav.eessi.pensjon.utils.mapJsonToAny
import no.nav.eessi.pensjon.utils.toJsonSkipEmpty
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.skyscreamer.jsonassert.JSONAssert

/**
 * Synthetic CDM 4.5 contract shared with PensionAclTest45.
 * NAV fixture copies are synchronized by sed-acl-mapped-test, not cross-repository CI.
 * The ACL reconstructs sedGVer/sedVer from its explicit CDM version argument.
 * The NAV fixture includes that envelope; no payload properties are filtered.
 * All 150 template leaves have typed assertions, including distinct payment/entitlement end dates.
 * Both conditional bank branches are populated for serialization coverage, not business submission.
 */
@Suppress("DEPRECATION") // The existing serialized mottasbasertpaaitem alias is required by CDM 4.5.
class P2200HelMappetV45Test {
    private fun navJson(): String =
        requireNotNull(javaClass.getResource("/v45/pension/P2200-NAV-EP.json")).readText()

    private val model = mapJsonToAny<P2200>(navJson(), true)
    private val nav = model.navP2200
    private val pensjon = model.pensjon

    @Test
    fun insuredPerson() {
        val pins = nav?.bruker?.person?.pin
        val contact = nav?.bruker?.person?.kontakt
        val birthplace = nav?.bruker?.person?.foedested
        val person = nav?.bruker?.person
        val address = nav?.bruker?.adresse
        val invalidity = nav?.bruker?.uforhet
        val insured = nav?.bruker

        // Mapping (CDM 4.5): $nav.bruker.person.pin[x].identifikator -> P2200.InsuredPerson.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].personalIdentificationNumber
        assertEquals(listOf("Test 2.1.7.1.2 1", "Test 2.1.7.1.2 2"),
            pins?.map { item0 -> item0.identifikator },
            "\$nav.bruker.person.pin[x].identifikator")
        // Mapping (CDM 4.5): $nav.bruker.person.pin[x].land -> P2200.InsuredPerson.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].country.value[x]
        assertEquals(listOf("GB", "GR"),
            pins?.map { item0 -> item0.land },
            "\$nav.bruker.person.pin[x].land")
        // Mapping (CDM 4.5): $nav.bruker.person.pin[x].institusjon.institusjonsnavn -> P2200.InsuredPerson.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].Institution.institutionName
        assertEquals(listOf("Test 2.1.7.1.4.2 1", "Test 2.1.7.1.4.2 2"),
            pins?.map { item0 -> item0.institusjon?.institusjonsnavn },
            "\$nav.bruker.person.pin[x].institusjon.institusjonsnavn")
        // Mapping (CDM 4.5): $nav.bruker.person.pin[x].institusjon.institusjonsid -> P2200.InsuredPerson.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].Institution.institutionID
        assertEquals(listOf("Test 2.1.7.1.4.1 1", "Test 2.1.7.1.4.1 2"),
            pins?.map { item0 -> item0.institusjon?.institusjonsid },
            "\$nav.bruker.person.pin[x].institusjon.institusjonsid")
        // Mapping (CDM 4.5): $nav.bruker.person.pin[x].sektor -> P2200.InsuredPerson.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].sector.value[x]
        assertEquals(listOf("pensjoner", "sykdom"),
            pins?.map { item0 -> item0.sektor },
            "\$nav.bruker.person.pin[x].sektor")
        // Mapping (CDM 4.5): $nav.bruker.far.person.etternavnvedfoedsel -> P2200.InsuredPerson.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.fatherFamilyNameAtBirth
        assertEquals("Test 2.1.8.2 1",
            insured?.far?.person?.etternavnvedfoedsel,
            "\$nav.bruker.far.person.etternavnvedfoedsel")
        // Mapping (CDM 4.5): $nav.bruker.far.person.fornavn -> P2200.InsuredPerson.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.forenameFather
        assertEquals("Test 2.1.8.3 1",
            insured?.far?.person?.fornavn,
            "\$nav.bruker.far.person.fornavn")
        // Mapping (CDM 4.5): $nav.bruker.mor.person.fornavn -> P2200.InsuredPerson.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.forenameMother
        assertEquals("Test 2.1.8.5 1",
            insured?.mor?.person?.fornavn,
            "\$nav.bruker.mor.person.fornavn")
        // Mapping (CDM 4.5): $nav.bruker.person.foedested.by -> P2200.InsuredPerson.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.PlaceBirth.town
        assertEquals("Test 2.1.8.1.1 1",
            birthplace?.by,
            "\$nav.bruker.person.foedested.by")
        // Mapping (CDM 4.5): $nav.bruker.person.foedested.region -> P2200.InsuredPerson.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.PlaceBirth.region
        assertEquals("Test 2.1.8.1.2 1",
            birthplace?.region,
            "\$nav.bruker.person.foedested.region")
        // Mapping (CDM 4.5): $nav.bruker.person.foedested.land -> P2200.InsuredPerson.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.PlaceBirth.country.value[x]
        assertEquals("GB",
            birthplace?.land,
            "\$nav.bruker.person.foedested.land")
        // Mapping (CDM 4.5): $nav.bruker.mor.person.etternavnvedfoedsel -> P2200.InsuredPerson.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.motherFamilyNameAtBirth
        assertEquals("Test 2.1.8.4 1",
            insured?.mor?.person?.etternavnvedfoedsel,
            "\$nav.bruker.mor.person.etternavnvedfoedsel")
        // Mapping (CDM 4.5): $nav.bruker.person.foedselsdato -> P2200.InsuredPerson.PersonIdentification.dateBirth
        assertEquals("2000-04-13",
            person?.foedselsdato,
            "\$nav.bruker.person.foedselsdato")
        // Mapping (CDM 4.5): $nav.bruker.person.etternavnvedfoedsel -> P2200.InsuredPerson.PersonIdentification.familyNameAtBirth
        assertEquals("Test 2.1.5 1",
            person?.etternavnvedfoedsel,
            "\$nav.bruker.person.etternavnvedfoedsel")
        // Mapping (CDM 4.5): $nav.bruker.person.kjoenn -> P2200.InsuredPerson.PersonIdentification.sex.value[x]
        assertEquals("M",
            person?.kjoenn,
            "\$nav.bruker.person.kjoenn")
        // Mapping (CDM 4.5): $nav.bruker.person.etternavn -> P2200.InsuredPerson.PersonIdentification.familyName
        assertEquals("Test 2.1.1 1",
            person?.etternavn,
            "\$nav.bruker.person.etternavn")
        // Mapping (CDM 4.5): $nav.bruker.person.fornavnvedfoedsel -> P2200.InsuredPerson.PersonIdentification.forenameAtBirth
        assertEquals("Test 2.1.6 1",
            person?.fornavnvedfoedsel,
            "\$nav.bruker.person.fornavnvedfoedsel")
        // Mapping (CDM 4.5): $nav.bruker.person.fornavn -> P2200.InsuredPerson.PersonIdentification.forename
        assertEquals("Test 2.1.2 1",
            person?.fornavn,
            "\$nav.bruker.person.fornavn")
        // Mapping (CDM 4.5): $nav.bruker.uforhet.startDatoPensjon -> P2200.InsuredPerson.InvalidityInformation.startDateCommencementInvalidityDeterminedByPension
        assertEquals("2020-04-19",
            invalidity?.startDatoPensjon,
            "\$nav.bruker.uforhet.startDatoPensjon")
        // Mapping (CDM 4.5): $nav.bruker.uforhet.ansvarligTredjepart -> P2200.InsuredPerson.InvalidityInformation.invalidityCausedByLiableThirdPartyIndicator.value[x]
        assertEquals("0",
            invalidity?.ansvarligTredjepart,
            "\$nav.bruker.uforhet.ansvarligTredjepart")
        // Mapping (CDM 4.5): $nav.bruker.uforhet.startdatoLege -> P2200.InsuredPerson.InvalidityInformation.startDateCommencementWorkIncapacityAccordingMedicalStatement
        assertEquals("2020-03-21",
            invalidity?.startdatoLege,
            "\$nav.bruker.uforhet.startdatoLege")
        // Mapping (CDM 4.5): $nav.bruker.uforhet.arbeidsUlykke -> P2200.InsuredPerson.InvalidityInformation.invalidityResultWorkAccidentOccupationalDiseaseIndicator.value[x]
        assertEquals("0",
            invalidity?.arbeidsUlykke,
            "\$nav.bruker.uforhet.arbeidsUlykke")
        // Mapping (CDM 4.5): $nav.bruker.uforhet.bevisstforsaketSoker -> P2200.InsuredPerson.InvalidityInformation.invalidityCausedByInsuredPersonPurposeIndicator.value[x]
        assertEquals("0",
            invalidity?.bevisstforsaketSoker,
            "\$nav.bruker.uforhet.bevisstforsaketSoker")
        // Mapping (CDM 4.5): $nav.bruker.uforhet.militartjenesteUlykke -> P2200.InsuredPerson.InvalidityInformation.invalidityResultConnectedMilitaryServiceIndicator.value[x]
        assertEquals("0",
            invalidity?.militartjenesteUlykke,
            "\$nav.bruker.uforhet.militartjenesteUlykke")
        // Mapping (CDM 4.5): $nav.bruker.person.tidligerefornavn -> P2200.InsuredPerson.AdditionalInformationPerson.AdditionalInformationPerson.previousForename
        assertEquals("Test 2.2.1.3 1",
            person?.tidligerefornavn,
            "\$nav.bruker.person.tidligerefornavn")
        // Mapping (CDM 4.5): $nav.bruker.person.tidligereetternavn -> P2200.InsuredPerson.AdditionalInformationPerson.AdditionalInformationPerson.previousFamilyName
        assertEquals("Test 2.2.1.2 1",
            person?.tidligereetternavn,
            "\$nav.bruker.person.tidligereetternavn")
        // Mapping (CDM 4.5): $nav.bruker.person.statsborgerskap[x].land -> P2200.InsuredPerson.AdditionalInformationPerson.AdditionalInformationPerson.nationality.value[x]
        assertEquals(listOf("GB", "GR"),
            person?.statsborgerskap?.map { item0 -> item0.land },
            "\$nav.bruker.person.statsborgerskap[x].land")
        // Mapping (CDM 4.5): $nav.bruker.adresse.region -> P2200.InsuredPerson.AdditionalInformationPerson.Address.region
        assertEquals("Test 2.2.3.5 1",
            address?.region,
            "\$nav.bruker.adresse.region")
        // Mapping (CDM 4.5): $nav.bruker.adresse.land -> P2200.InsuredPerson.AdditionalInformationPerson.Address.country.value[x]
        assertEquals("GB",
            address?.land,
            "\$nav.bruker.adresse.land")
        // Mapping (CDM 4.5): $nav.bruker.adresse.postnummer -> P2200.InsuredPerson.AdditionalInformationPerson.Address.postalCode
        assertEquals("1029",
            address?.postnummer,
            "\$nav.bruker.adresse.postnummer")
        // Mapping (CDM 4.5): $nav.bruker.adresse.by -> P2200.InsuredPerson.AdditionalInformationPerson.Address.town
        assertEquals("Test 2.2.3.3 1",
            address?.by,
            "\$nav.bruker.adresse.by")
        // Mapping (CDM 4.5): $nav.bruker.adresse.gate -> P2200.InsuredPerson.AdditionalInformationPerson.Address.street
        assertEquals("Test 2.2.3.1 1",
            address?.gate,
            "\$nav.bruker.adresse.gate")
        // Mapping (CDM 4.5): $nav.bruker.adresse.bygning -> P2200.InsuredPerson.AdditionalInformationPerson.Address.buildingName
        assertEquals("Test 2.2.3.2 1",
            address?.bygning,
            "\$nav.bruker.adresse.bygning")
        // Mapping (CDM 4.5): $nav.bruker.person.sivilstand[x].status -> P2200.InsuredPerson.AdditionalInformationPerson.FamilyStatus[x].familyStatus.value[x]
        assertEquals(listOf("enslig", "gift"),
            person?.sivilstand?.map { item0 -> item0.status?.name },
            "\$nav.bruker.person.sivilstand[x].status")
        // Mapping (CDM 4.5): $nav.bruker.person.sivilstand[x].fradato -> P2200.InsuredPerson.AdditionalInformationPerson.FamilyStatus[x].familyStatusDate
        assertEquals(listOf("2020-08-10", "2021-08-10"),
            person?.sivilstand?.map { item0 -> item0.fradato },
            "\$nav.bruker.person.sivilstand[x].fradato")
        // Mapping (CDM 4.5): $nav.bruker.person.kontakt.telefon[x].nummer -> P2200.InsuredPerson.AdditionalInformationPerson.ContactInformationPerson.TelephoneNumbers.TelephoneNumber[x].number
        assertEquals(listOf("Test 2.2.4.1.1.2 1", "Test 2.2.4.1.1.2 2"),
            contact?.telefon?.map { item0 -> item0.nummer },
            "\$nav.bruker.person.kontakt.telefon[x].nummer")
        // Mapping (CDM 4.5): $nav.bruker.person.kontakt.telefon[x].type -> P2200.InsuredPerson.AdditionalInformationPerson.ContactInformationPerson.TelephoneNumbers.TelephoneNumber[x].type.value[x]
        assertEquals(listOf("hjem", "mobil"),
            contact?.telefon?.map { item0 -> item0.type },
            "\$nav.bruker.person.kontakt.telefon[x].type")
        // Mapping (CDM 4.5): $nav.bruker.person.kontakt.email[x].adresse -> P2200.InsuredPerson.AdditionalInformationPerson.ContactInformationPerson.EmailAddresses.EmailAddress[x].email
        assertEquals(listOf("p2200-2.2.4.2.1.1-1@example.invalid", "p2200-2.2.4.2.1.1-2@example.invalid"),
            contact?.email?.map { item0 -> item0.adresse },
            "\$nav.bruker.person.kontakt.email[x].adresse")
    }

    @Test
    fun spouse() {
        val pins = nav?.ektefelle?.person?.pin
        val birthplace = nav?.ektefelle?.person?.foedested
        val person = nav?.ektefelle?.person
        val spouse = nav?.ektefelle

        // Mapping (CDM 4.5): $nav.ektefelle.person.tidligereetternavn -> P2200.Spouse.AdditionalInformationPerson.previousFamilyName
        assertEquals("Test 5.3.2 1",
            person?.tidligereetternavn,
            "\$nav.ektefelle.person.tidligereetternavn")
        // Mapping (CDM 4.5): $nav.ektefelle.person.statsborgerskap[x].land -> P2200.Spouse.AdditionalInformationPerson.nationality.value[x]
        assertEquals(listOf("GB", "GR"),
            person?.statsborgerskap?.map { item0 -> item0.land },
            "\$nav.ektefelle.person.statsborgerskap[x].land")
        // Mapping (CDM 4.5): $nav.ektefelle.person.tidligerefornavn -> P2200.Spouse.AdditionalInformationPerson.previousForename
        assertEquals("Test 5.3.3 1",
            person?.tidligerefornavn,
            "\$nav.ektefelle.person.tidligerefornavn")
        // Mapping (CDM 4.5): $nav.ektefelle.person.pin[x].sektor -> P2200.Spouse.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].sector.value[x]
        assertEquals(listOf("pensjoner", "sykdom"),
            pins?.map { item0 -> item0.sektor },
            "\$nav.ektefelle.person.pin[x].sektor")
        // Mapping (CDM 4.5): $nav.ektefelle.person.pin[x].land -> P2200.Spouse.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].country.value[x]
        assertEquals(listOf("GB", "GR"),
            pins?.map { item0 -> item0.land },
            "\$nav.ektefelle.person.pin[x].land")
        // Mapping (CDM 4.5): $nav.ektefelle.person.pin[x].identifikator -> P2200.Spouse.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].personalIdentificationNumber
        assertEquals(listOf("Test 5.2.7.1.2 1", "Test 5.2.7.1.2 2"),
            pins?.map { item0 -> item0.identifikator },
            "\$nav.ektefelle.person.pin[x].identifikator")
        // Mapping (CDM 4.5): $nav.ektefelle.person.pin[x].institusjon.institusjonsnavn -> P2200.Spouse.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].Institution.institutionName
        assertEquals(listOf("Test 5.2.7.1.4.2 1", "Test 5.2.7.1.4.2 2"),
            pins?.map { item0 -> item0.institusjon?.institusjonsnavn },
            "\$nav.ektefelle.person.pin[x].institusjon.institusjonsnavn")
        // Mapping (CDM 4.5): $nav.ektefelle.person.pin[x].institusjon.institusjonsid -> P2200.Spouse.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].Institution.institutionID
        assertEquals(listOf("Test 5.2.7.1.4.1 1", "Test 5.2.7.1.4.1 2"),
            pins?.map { item0 -> item0.institusjon?.institusjonsid },
            "\$nav.ektefelle.person.pin[x].institusjon.institusjonsid")
        // Mapping (CDM 4.5): $nav.ektefelle.person.foedested.region -> P2200.Spouse.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.PlaceBirth.region
        assertEquals("Test 5.2.8.1.2 1",
            birthplace?.region,
            "\$nav.ektefelle.person.foedested.region")
        // Mapping (CDM 4.5): $nav.ektefelle.person.foedested.by -> P2200.Spouse.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.PlaceBirth.town
        assertEquals("Test 5.2.8.1.1 1",
            birthplace?.by,
            "\$nav.ektefelle.person.foedested.by")
        // Mapping (CDM 4.5): $nav.ektefelle.person.foedested.land -> P2200.Spouse.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.PlaceBirth.country.value[x]
        assertEquals("GB",
            birthplace?.land,
            "\$nav.ektefelle.person.foedested.land")
        // Mapping (CDM 4.5): $nav.ektefelle.mor.person.etternavnvedfoedsel -> P2200.Spouse.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.motherFamilyNameAtBirth
        assertEquals("Test 5.2.8.4 1",
            spouse?.mor?.person?.etternavnvedfoedsel,
            "\$nav.ektefelle.mor.person.etternavnvedfoedsel")
        // Mapping (CDM 4.5): $nav.ektefelle.mor.person.fornavn -> P2200.Spouse.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.forenameMother
        assertEquals("Test 5.2.8.5 1",
            spouse?.mor?.person?.fornavn,
            "\$nav.ektefelle.mor.person.fornavn")
        // Mapping (CDM 4.5): $nav.ektefelle.far.person.fornavn -> P2200.Spouse.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.forenameFather
        assertEquals("Test 5.2.8.3 1",
            spouse?.far?.person?.fornavn,
            "\$nav.ektefelle.far.person.fornavn")
        // Mapping (CDM 4.5): $nav.ektefelle.far.person.etternavnvedfoedsel -> P2200.Spouse.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.fatherFamilyNameAtBirth
        assertEquals("Test 5.2.8.2 1",
            spouse?.far?.person?.etternavnvedfoedsel,
            "\$nav.ektefelle.far.person.etternavnvedfoedsel")
        // Mapping (CDM 4.5): $nav.ektefelle.person.etternavn -> P2200.Spouse.PersonIdentification.familyName
        assertEquals("Test 5.2.1 1",
            person?.etternavn,
            "\$nav.ektefelle.person.etternavn")
        // Mapping (CDM 4.5): $nav.ektefelle.person.fornavnvedfoedsel -> P2200.Spouse.PersonIdentification.forenameAtBirth
        assertEquals("Test 5.2.6 1",
            person?.fornavnvedfoedsel,
            "\$nav.ektefelle.person.fornavnvedfoedsel")
        // Mapping (CDM 4.5): $nav.ektefelle.person.kjoenn -> P2200.Spouse.PersonIdentification.sex.value[x]
        assertEquals("M",
            person?.kjoenn,
            "\$nav.ektefelle.person.kjoenn")
        // Mapping (CDM 4.5): $nav.ektefelle.person.fornavn -> P2200.Spouse.PersonIdentification.forename
        assertEquals("Test 5.2.2 1",
            person?.fornavn,
            "\$nav.ektefelle.person.fornavn")
        // Mapping (CDM 4.5): $nav.ektefelle.person.foedselsdato -> P2200.Spouse.PersonIdentification.dateBirth
        assertEquals("2000-04-08",
            person?.foedselsdato,
            "\$nav.ektefelle.person.foedselsdato")
        // Mapping (CDM 4.5): $nav.ektefelle.person.etternavnvedfoedsel -> P2200.Spouse.PersonIdentification.familyNameAtBirth
        assertEquals("Test 5.2.5 1",
            person?.etternavnvedfoedsel,
            "\$nav.ektefelle.person.etternavnvedfoedsel")
        // Mapping (CDM 4.5): $nav.ektefelle.type -> P2200.Spouse.spouse.value[x]
        assertEquals("ektefelle",
            spouse?.type,
            "\$nav.ektefelle.type")
    }

    @Test
    fun informationPayment() {
        val address = nav?.bruker?.bank?.adresse
        val account = nav?.bruker?.bank?.konto
        val bank = nav?.bruker?.bank

        // Mapping (CDM 4.5): $nav.bruker.bank.konto.innehaver.rolle -> P2200.InformationPayment.paymentTo.value[x]
        assertEquals("forsikret_person",
            account?.innehaver?.rolle,
            "\$nav.bruker.bank.konto.innehaver.rolle")
        // Mapping (CDM 4.5): $nav.bruker.bank.adresse.bygning -> P2200.InformationPayment.BankInformation.NonSEPAAccount.BankAddress.buildingName
        assertEquals("Test 8.2.3.4.2 1",
            address?.bygning,
            "\$nav.bruker.bank.adresse.bygning")
        // Mapping (CDM 4.5): $nav.bruker.bank.adresse.by -> P2200.InformationPayment.BankInformation.NonSEPAAccount.BankAddress.town
        assertEquals("Test 8.2.3.4.3 1",
            address?.by,
            "\$nav.bruker.bank.adresse.by")
        // Mapping (CDM 4.5): $nav.bruker.bank.adresse.region -> P2200.InformationPayment.BankInformation.NonSEPAAccount.BankAddress.region
        assertEquals("Test 8.2.3.4.5 1",
            address?.region,
            "\$nav.bruker.bank.adresse.region")
        // Mapping (CDM 4.5): $nav.bruker.bank.adresse.postkode -> P2200.InformationPayment.BankInformation.NonSEPAAccount.BankAddress.postalCode
        assertEquals("1064",
            address?.postkode,
            "\$nav.bruker.bank.adresse.postkode")
        // Mapping (CDM 4.5): $nav.bruker.bank.adresse.gate -> P2200.InformationPayment.BankInformation.NonSEPAAccount.BankAddress.street
        assertEquals("Test 8.2.3.4.1 1",
            address?.gate,
            "\$nav.bruker.bank.adresse.gate")
        // Mapping (CDM 4.5): $nav.bruker.bank.adresse.land -> P2200.InformationPayment.BankInformation.NonSEPAAccount.BankAddress.country.value[x]
        assertEquals("GB",
            address?.land,
            "\$nav.bruker.bank.adresse.land")
        // Mapping (CDM 4.5): $nav.bruker.bank.konto.kontonr -> P2200.InformationPayment.BankInformation.NonSEPAAccount.accountNumber
        assertEquals("TEST-NOT-AN-ACCOUNT-KONTONR",
            account?.kontonr,
            "\$nav.bruker.bank.konto.kontonr")
        // Mapping (CDM 4.5): $nav.bruker.bank.navn -> P2200.InformationPayment.BankInformation.NonSEPAAccount.bankName
        assertEquals("Test 8.2.3.3 1",
            bank?.navn,
            "\$nav.bruker.bank.navn")
        // Mapping (CDM 4.5): $nav.bruker.bank.konto.ikkesepa.swift -> P2200.InformationPayment.BankInformation.NonSEPAAccount.BICSWIFT
        assertEquals("TESTNONSEPA",
            account?.ikkesepa?.swift,
            "\$nav.bruker.bank.konto.ikkesepa.swift")
        // Mapping (CDM 4.5): $nav.bruker.bank.konto.innehaver.navn -> P2200.InformationPayment.BankInformation.accountHolderName
        assertEquals("Test 8.2.1 1",
            account?.innehaver?.navn,
            "\$nav.bruker.bank.konto.innehaver.navn")
        // Mapping (CDM 4.5): $nav.bruker.bank.konto.sepa.swift -> P2200.InformationPayment.BankInformation.SEPAAccount.BICSWIFT
        assertEquals("TESTSEPA",
            account?.sepa?.swift,
            "\$nav.bruker.bank.konto.sepa.swift")
        // Mapping (CDM 4.5): $nav.bruker.bank.konto.sepa.iban -> P2200.InformationPayment.BankInformation.SEPAAccount.IBAN
        assertEquals("TEST-NOT-AN-ACCOUNT-IBAN",
            account?.sepa?.iban,
            "\$nav.bruker.bank.konto.sepa.iban")
    }

    @Test
    fun insuredPersonBenefitDetails() {
        val benefits = pensjon?.ytelser

        // Mapping (CDM 4.5): $pensjon.ytelser[x].beloep[x].valuta -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].Amount[x].currency.value[x]
        assertEquals(listOf(listOf("NOK", "EUR"), listOf("NOK", "EUR")),
            benefits?.map { item0 -> item0.beloep?.map { item1 -> item1.valuta } },
            "\$pensjon.ytelser[x].beloep[x].valuta")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].beloep[x].annenbetalingshyppighetytelse -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].Amount[x].PleaseFillInFollowingIfPaymentFrequencyOther.otherPaymentFrequency
        assertEquals(listOf(listOf("Test 4.1.9.5.1 1-1", "Test 4.1.9.5.1 1-2"), listOf("Test 4.1.9.5.1 2-1", "Test 4.1.9.5.1 2-2")),
            benefits?.map { item0 -> item0.beloep?.map { item1 -> item1.annenbetalingshyppighetytelse } },
            "\$pensjon.ytelser[x].beloep[x].annenbetalingshyppighetytelse")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].beloep[x].beloep -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].Amount[x].amount
        assertEquals(listOf(listOf("1750.50", "1751.50"), listOf("1752.50", "1753.50")),
            benefits?.map { item0 -> item0.beloep?.map { item1 -> item1.beloep } },
            "\$pensjon.ytelser[x].beloep[x].beloep")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].beloep[x].gjeldendesiden -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].Amount[x].amountEffectiveSince
        assertEquals(listOf(listOf("2020-05-02", "2021-05-02"), listOf("2022-05-02", "2023-05-02")),
            benefits?.map { item0 -> item0.beloep?.map { item1 -> item1.gjeldendesiden } },
            "\$pensjon.ytelser[x].beloep[x].gjeldendesiden")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].beloep[x].betalingshyppighetytelse -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].Amount[x].paymentFrequency.value[x]
        assertEquals(listOf(listOf("99", "03"), listOf("99", "03")),
            benefits?.map { item0 -> item0.beloep?.map { item1 -> item1.betalingshyppighetytelse?.kode } },
            "\$pensjon.ytelser[x].beloep[x].betalingshyppighetytelse")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].institusjon.land -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].Institution.Institution.country.value[x]
        assertEquals(listOf("GB", "GR"),
            benefits?.map { item0 -> item0.institusjon?.land },
            "\$pensjon.ytelser[x].institusjon.land")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].institusjon.institusjonsid -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].Institution.Institution.Institution.institutionID
        assertEquals(listOf("Test 4.1.4.1.4.1 1", "Test 4.1.4.1.4.1 2"),
            benefits?.map { item0 -> item0.institusjon?.institusjonsid },
            "\$pensjon.ytelser[x].institusjon.institusjonsid")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].institusjon.institusjonsnavn -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].Institution.Institution.Institution.institutionName
        assertEquals(listOf("Test 4.1.4.1.4.2 1", "Test 4.1.4.1.4.2 2"),
            benefits?.map { item0 -> item0.institusjon?.institusjonsnavn },
            "\$pensjon.ytelser[x].institusjon.institusjonsnavn")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].pin.identifikator -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].Institution.Institution.personalIdentificationNumber
        assertEquals(listOf("Test 4.1.4.1.2 1", "Test 4.1.4.1.2 2"),
            benefits?.map { item0 -> item0.pin?.identifikator },
            "\$pensjon.ytelser[x].pin.identifikator")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].institusjon.sektor -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].Institution.Institution.sector.value[x]
        assertEquals(listOf("pensjoner", "sykdom"),
            benefits?.map { item0 -> item0.institusjon?.sektor },
            "\$pensjon.ytelser[x].institusjon.sektor")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].institusjon.saksnummer -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].Institution.caseNumber
        assertEquals(listOf("Test 4.1.4.2 1", "Test 4.1.4.2 2"),
            benefits?.map { item0 -> item0.institusjon?.saksnummer },
            "\$pensjon.ytelser[x].institusjon.saksnummer")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].annenytelse -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].PleaseFillInFollowingIfBenefitsOtherBenefits.otherBenefit
        assertEquals(listOf("Test 4.1.2.1 1", "Test 4.1.2.1 2"),
            benefits?.map { item0 -> item0.annenytelse },
            "\$pensjon.ytelser[x].annenytelse")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].startdatoutbetaling -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].startDateBenefitsPayment
        assertEquals(listOf("2020-02-11", "2021-02-11"),
            benefits?.map { item0 -> item0.startdatoutbetaling },
            "\$pensjon.ytelser[x].startdatoutbetaling")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].ytelse -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].benefits.value[x]
        assertEquals(listOf("99", "01"),
            benefits?.map { item0 -> item0.ytelse },
            "\$pensjon.ytelser[x].ytelse")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].basertPaa[x].totalBruttobeloepBostedsbasert -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].ThePensionReceivedBasedOn[x].totalGrossAmountResidenceBasedPension
        assertEquals(listOf(listOf("1870.50", "1871.50"), listOf("1872.50", "1873.50")),
            benefits?.map { item0 -> item0.basertPaa?.map { item1 -> item1.totalBruttobeloepBostedsbasert } },
            "\$pensjon.ytelser[x].basertPaa[x].totalBruttobeloepBostedsbasert")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].basertPaa[x].botidEllerArbeid -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].ThePensionReceivedBasedOn[x].thePensionReceivedBasedOn.value[x]
        assertEquals(listOf(listOf("01", "02"), listOf("01", "02")),
            benefits?.map { item0 -> item0.basertPaa?.map { item1 -> item1.botidEllerArbeid } },
            "\$pensjon.ytelser[x].basertPaa[x].botidEllerArbeid")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].basertPaa[x].totalBruttobeloepArbeidsbasert -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].ThePensionReceivedBasedOn[x].totalGrossAmountWorkRelatedPension
        assertEquals(listOf(listOf("1890.50", "1891.50"), listOf("1892.50", "1893.50")),
            benefits?.map { item0 -> item0.basertPaa?.map { item1 -> item1.totalBruttobeloepArbeidsbasert } },
            "\$pensjon.ytelser[x].basertPaa[x].totalBruttobeloepArbeidsbasert")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].status -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].status.value[x]
        assertEquals(listOf("01", "02"),
            benefits?.map { item0 -> item0.status },
            "\$pensjon.ytelser[x].status")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].sluttdatoRettTilUtbetaling -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].endDateEntitlementBenefits
        assertEquals(listOf("2020-11-17", "2021-11-17"),
            benefits?.map { item0 -> item0.sluttdatoRettTilUtbetaling },
            "\$pensjon.ytelser[x].sluttdatoRettTilUtbetaling")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].sluttdatoutbetaling -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].endDateBenefitsPayment
        assertEquals(listOf("2020-12-18", "2021-12-18"),
            benefits?.map { item0 -> item0.sluttdatoutbetaling },
            "\$pensjon.ytelser[x].sluttdatoutbetaling")
        // Mapping (CDM 4.5): $pensjon.ytelser[x].startdatoretttilytelse -> P2200.InsuredPersonBenefitDetails.BenefitDetails[x].startDateEntitlementBenefits
        assertEquals(listOf("2020-01-19", "2021-01-19"),
            benefits?.map { item0 -> item0.startdatoretttilytelse },
            "\$pensjon.ytelser[x].startdatoretttilytelse")
    }

    @Test
    fun children() {
        val children = nav?.barn

        // Mapping (CDM 4.5): $nav.barn[x].person.fornavnvedfoedsel -> P2200.Children.Child[x].PersonIdentification.forenameAtBirth
        assertEquals(listOf("Test 6.1.1.6 1", "Test 6.1.1.6 2"),
            children?.map { item0 -> item0.person?.fornavnvedfoedsel },
            "\$nav.barn[x].person.fornavnvedfoedsel")
        // Mapping (CDM 4.5): $nav.barn[x].person.pin[x].identifikator -> P2200.Children.Child[x].PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].personalIdentificationNumber
        assertEquals(listOf(listOf("Test 6.1.1.7.1.2 1-1", "Test 6.1.1.7.1.2 1-2"), listOf("Test 6.1.1.7.1.2 2-1", "Test 6.1.1.7.1.2 2-2")),
            children?.map { item0 -> item0.person?.pin?.map { item1 -> item1.identifikator } },
            "\$nav.barn[x].person.pin[x].identifikator")
        // Mapping (CDM 4.5): $nav.barn[x].person.pin[x].sektor -> P2200.Children.Child[x].PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].sector.value[x]
        assertEquals(listOf(listOf("pensjoner", "sykdom"), listOf("pensjoner", "sykdom")),
            children?.map { item0 -> item0.person?.pin?.map { item1 -> item1.sektor } },
            "\$nav.barn[x].person.pin[x].sektor")
        // Mapping (CDM 4.5): $nav.barn[x].person.pin[x].institusjon.institusjonsnavn -> P2200.Children.Child[x].PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].Institution.institutionName
        assertEquals(listOf(listOf("Test 6.1.1.7.1.4.2 1-1", "Test 6.1.1.7.1.4.2 1-2"), listOf("Test 6.1.1.7.1.4.2 2-1", "Test 6.1.1.7.1.4.2 2-2")),
            children?.map { item0 -> item0.person?.pin?.map { item1 -> item1.institusjon?.institusjonsnavn } },
            "\$nav.barn[x].person.pin[x].institusjon.institusjonsnavn")
        // Mapping (CDM 4.5): $nav.barn[x].person.pin[x].institusjon.institusjonsid -> P2200.Children.Child[x].PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].Institution.institutionID
        assertEquals(listOf(listOf("Test 6.1.1.7.1.4.1 1-1", "Test 6.1.1.7.1.4.1 1-2"), listOf("Test 6.1.1.7.1.4.1 2-1", "Test 6.1.1.7.1.4.1 2-2")),
            children?.map { item0 -> item0.person?.pin?.map { item1 -> item1.institusjon?.institusjonsid } },
            "\$nav.barn[x].person.pin[x].institusjon.institusjonsid")
        // Mapping (CDM 4.5): $nav.barn[x].person.pin[x].land -> P2200.Children.Child[x].PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].country.value[x]
        assertEquals(listOf(listOf("GB", "GR"), listOf("GB", "GR")),
            children?.map { item0 -> item0.person?.pin?.map { item1 -> item1.land } },
            "\$nav.barn[x].person.pin[x].land")
        // Mapping (CDM 4.5): $nav.barn[x].person.foedselsdato -> P2200.Children.Child[x].PersonIdentification.dateBirth
        assertEquals(listOf("2000-02-01", "2001-02-01"),
            children?.map { item0 -> item0.person?.foedselsdato },
            "\$nav.barn[x].person.foedselsdato")
        // Mapping (CDM 4.5): $nav.barn[x].person.foedested.region -> P2200.Children.Child[x].PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.PlaceBirth.region
        assertEquals(listOf("Test 6.1.1.8.1.2 1", "Test 6.1.1.8.1.2 2"),
            children?.map { item0 -> item0.person?.foedested?.region },
            "\$nav.barn[x].person.foedested.region")
        // Mapping (CDM 4.5): $nav.barn[x].person.foedested.by -> P2200.Children.Child[x].PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.PlaceBirth.town
        assertEquals(listOf("Test 6.1.1.8.1.1 1", "Test 6.1.1.8.1.1 2"),
            children?.map { item0 -> item0.person?.foedested?.by },
            "\$nav.barn[x].person.foedested.by")
        // Mapping (CDM 4.5): $nav.barn[x].person.foedested.land -> P2200.Children.Child[x].PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.PlaceBirth.country.value[x]
        assertEquals(listOf("GB", "GR"),
            children?.map { item0 -> item0.person?.foedested?.land },
            "\$nav.barn[x].person.foedested.land")
        // Mapping (CDM 4.5): $nav.barn[x].mor.person.fornavn -> P2200.Children.Child[x].PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.forenameMother
        assertEquals(listOf("Test 6.1.1.8.5 1", "Test 6.1.1.8.5 2"),
            children?.map { item0 -> item0.mor?.person?.fornavn },
            "\$nav.barn[x].mor.person.fornavn")
        // Mapping (CDM 4.5): $nav.barn[x].far.person.fornavn -> P2200.Children.Child[x].PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.forenameFather
        assertEquals(listOf("Test 6.1.1.8.3 1", "Test 6.1.1.8.3 2"),
            children?.map { item0 -> item0.far?.person?.fornavn },
            "\$nav.barn[x].far.person.fornavn")
        // Mapping (CDM 4.5): $nav.barn[x].mor.person.etternavnvedfoedsel -> P2200.Children.Child[x].PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.motherFamilyNameAtBirth
        assertEquals(listOf("Test 6.1.1.8.4 1", "Test 6.1.1.8.4 2"),
            children?.map { item0 -> item0.mor?.person?.etternavnvedfoedsel },
            "\$nav.barn[x].mor.person.etternavnvedfoedsel")
        // Mapping (CDM 4.5): $nav.barn[x].far.person.etternavnvedfoedsel -> P2200.Children.Child[x].PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.fatherFamilyNameAtBirth
        assertEquals(listOf("Test 6.1.1.8.2 1", "Test 6.1.1.8.2 2"),
            children?.map { item0 -> item0.far?.person?.etternavnvedfoedsel },
            "\$nav.barn[x].far.person.etternavnvedfoedsel")
        // Mapping (CDM 4.5): $nav.barn[x].person.fornavn -> P2200.Children.Child[x].PersonIdentification.forename
        assertEquals(listOf("Test 6.1.1.2 1", "Test 6.1.1.2 2"),
            children?.map { item0 -> item0.person?.fornavn },
            "\$nav.barn[x].person.fornavn")
        // Mapping (CDM 4.5): $nav.barn[x].person.kjoenn -> P2200.Children.Child[x].PersonIdentification.sex.value[x]
        assertEquals(listOf("M", "K"),
            children?.map { item0 -> item0.person?.kjoenn },
            "\$nav.barn[x].person.kjoenn")
        // Mapping (CDM 4.5): $nav.barn[x].person.etternavn -> P2200.Children.Child[x].PersonIdentification.familyName
        assertEquals(listOf("Test 6.1.1.1 1", "Test 6.1.1.1 2"),
            children?.map { item0 -> item0.person?.etternavn },
            "\$nav.barn[x].person.etternavn")
        // Mapping (CDM 4.5): $nav.barn[x].person.etternavnvedfoedsel -> P2200.Children.Child[x].PersonIdentification.familyNameAtBirth
        assertEquals(listOf("Test 6.1.1.5 1", "Test 6.1.1.5 2"),
            children?.map { item0 -> item0.person?.etternavnvedfoedsel },
            "\$nav.barn[x].person.etternavnvedfoedsel")
        // Mapping (CDM 4.5): $nav.barn[x].person.statsborgerskap[x].land -> P2200.Children.Child[x].AdditionalInformationPerson.nationality.value[x]
        assertEquals(listOf(listOf("GB", "GR"), listOf("GB", "GR")),
            children?.map { item0 -> item0.person?.statsborgerskap?.map { item1 -> item1.land } },
            "\$nav.barn[x].person.statsborgerskap[x].land")
        // Mapping (CDM 4.5): $nav.barn[x].relasjontilbruker43 -> P2200.Children.Child[x].AdditionalInformationPerson.relationshipInsuredPerson.value[x]
        assertEquals(listOf("annet_barn", "eget_barn"),
            children?.map { item0 -> item0.getRelasjontilbruker43() },
            "\$nav.barn[x].relasjontilbruker43")
        // Mapping (CDM 4.5): $nav.barn[x].person.doedsdato -> P2200.Children.Child[x].AdditionalInformationPerson.dateDeath
        assertEquals(listOf("2020-07-15", "2021-07-15"),
            children?.map { item0 -> item0.person?.doedsdato },
            "\$nav.barn[x].person.doedsdato")
        // Mapping (CDM 4.5): $nav.barn[x].opplysningeromannetbarn -> P2200.Children.Child[x].AdditionalInformationPerson.FillInFollowingIfRelationshipInsuredPersonIsOther.specificsOtherChild
        assertEquals(listOf("Test 6.1.2.3.1 1", "Test 6.1.2.3.1 2"),
            children?.map { item0 -> item0.opplysningeromannetbarn },
            "\$nav.barn[x].opplysningeromannetbarn")
    }

    @Test
    fun informationRepresentativeLegalGuardian() {
        val address = nav?.verge?.adresse
        val contact = nav?.verge?.person?.kontakt
        val person = nav?.verge?.person
        val guardian = nav?.verge

        // Mapping (CDM 4.5): $nav.verge.adresse.bygning -> P2200.InformationRepresentativeLegalGuardian.Address.buildingName
        assertEquals("Test 7.4.2 1",
            address?.bygning,
            "\$nav.verge.adresse.bygning")
        // Mapping (CDM 4.5): $nav.verge.adresse.by -> P2200.InformationRepresentativeLegalGuardian.Address.town
        assertEquals("Test 7.4.3 1",
            address?.by,
            "\$nav.verge.adresse.by")
        // Mapping (CDM 4.5): $nav.verge.adresse.land -> P2200.InformationRepresentativeLegalGuardian.Address.country.value[x]
        assertEquals("GB",
            address?.land,
            "\$nav.verge.adresse.land")
        // Mapping (CDM 4.5): $nav.verge.adresse.region -> P2200.InformationRepresentativeLegalGuardian.Address.region
        assertEquals("Test 7.4.5 1",
            address?.region,
            "\$nav.verge.adresse.region")
        // Mapping (CDM 4.5): $nav.verge.adresse.postnummer -> P2200.InformationRepresentativeLegalGuardian.Address.postalCode
        assertEquals("1120",
            address?.postnummer,
            "\$nav.verge.adresse.postnummer")
        // Mapping (CDM 4.5): $nav.verge.adresse.gate -> P2200.InformationRepresentativeLegalGuardian.Address.street
        assertEquals("Test 7.4.1 1",
            address?.gate,
            "\$nav.verge.adresse.gate")
        // Mapping (CDM 4.5): $nav.verge.vergemaal.mandat -> P2200.InformationRepresentativeLegalGuardian.grounds
        assertEquals("Test 7.3 1",
            guardian?.vergemaal?.mandat,
            "\$nav.verge.vergemaal.mandat")
        // Mapping (CDM 4.5): $nav.verge.person.kontakt.email[x].adresse -> P2200.InformationRepresentativeLegalGuardian.ContactInformationPerson.EmailAddresses.EmailAddress[x].email
        assertEquals(listOf("p2200-7.5.2.1.1-1@example.invalid", "p2200-7.5.2.1.1-2@example.invalid"),
            contact?.email?.map { item0 -> item0.adresse },
            "\$nav.verge.person.kontakt.email[x].adresse")
        // Mapping (CDM 4.5): $nav.verge.person.kontakt.telefon[x].nummer -> P2200.InformationRepresentativeLegalGuardian.ContactInformationPerson.TelephoneNumbers.TelephoneNumber[x].number
        assertEquals(listOf("Test 7.5.1.1.2 1", "Test 7.5.1.1.2 2"),
            contact?.telefon?.map { item0 -> item0.nummer },
            "\$nav.verge.person.kontakt.telefon[x].nummer")
        // Mapping (CDM 4.5): $nav.verge.person.kontakt.telefon[x].type -> P2200.InformationRepresentativeLegalGuardian.ContactInformationPerson.TelephoneNumbers.TelephoneNumber[x].type.value[x]
        assertEquals(listOf("hjem", "mobil"),
            contact?.telefon?.map { item0 -> item0.type },
            "\$nav.verge.person.kontakt.telefon[x].type")
        // Mapping (CDM 4.5): $nav.verge.person.fornavn -> P2200.InformationRepresentativeLegalGuardian.forename
        assertEquals("Test 7.2 1",
            person?.fornavn,
            "\$nav.verge.person.fornavn")
        // Mapping (CDM 4.5): $nav.verge.person.etternavn -> P2200.InformationRepresentativeLegalGuardian.familyName
        assertEquals("Test 7.1 1",
            person?.etternavn,
            "\$nav.verge.person.etternavn")
    }

    @Test
    fun insuredPersonEmploymentSelfEmploymentDetails() {
        val employment = pensjon?.bruker?.arbeidsforhold

        // Mapping (CDM 4.5): $pensjon.bruker.arbeidsforhold[x].yrke -> P2200.InsuredPersonEmploymentSelfEmploymentDetails.EmploymentSelfEmploymentDetails[x].occupation
        assertEquals(listOf("Test 3.1.1 1", "Test 3.1.1 2"),
            employment?.map { item0 -> item0.yrke },
            "\$pensjon.bruker.arbeidsforhold[x].yrke")
        // Mapping (CDM 4.5): $pensjon.bruker.arbeidsforhold[x].sluttdato -> P2200.InsuredPersonEmploymentSelfEmploymentDetails.EmploymentSelfEmploymentDetails[x].endDateEmploymentOrSelfEmployment
        assertEquals(listOf("2020-10-05", "2021-10-05"),
            employment?.map { item0 -> item0.sluttdato },
            "\$pensjon.bruker.arbeidsforhold[x].sluttdato")
        // Mapping (CDM 4.5): $pensjon.bruker.arbeidsforhold[x].inntekt[x].betalingshyppighetinntekt -> P2200.InsuredPersonEmploymentSelfEmploymentDetails.EmploymentSelfEmploymentDetails[x].IncomeAmount[x].paymentFrequency.value[x]
        assertEquals(listOf(listOf("99", "03"), listOf("99", "03")),
            employment?.map { item0 -> item0.inntekt?.map { item1 -> item1?.betalingshyppighetinntekt } },
            "\$pensjon.bruker.arbeidsforhold[x].inntekt[x].betalingshyppighetinntekt")
        // Mapping (CDM 4.5): $pensjon.bruker.arbeidsforhold[x].inntekt[x].annenbetalingshyppighetinntekt -> P2200.InsuredPersonEmploymentSelfEmploymentDetails.EmploymentSelfEmploymentDetails[x].IncomeAmount[x].PleaseFillInFollowingIfPaymentFrequencyOther.otherPaymentFrequency
        assertEquals(listOf(listOf("Test 3.1.7.5.1 1-1", "Test 3.1.7.5.1 1-2"), listOf("Test 3.1.7.5.1 2-1", "Test 3.1.7.5.1 2-2")),
            employment?.map { item0 -> item0.inntekt?.map { item1 -> item1?.annenbetalingshyppighetinntekt } },
            "\$pensjon.bruker.arbeidsforhold[x].inntekt[x].annenbetalingshyppighetinntekt")
        // Mapping (CDM 4.5): $pensjon.bruker.arbeidsforhold[x].inntekt[x].beloep -> P2200.InsuredPersonEmploymentSelfEmploymentDetails.EmploymentSelfEmploymentDetails[x].IncomeAmount[x].amount
        assertEquals(listOf(listOf("2320.50", "2321.50"), listOf("2322.50", "2323.50")),
            employment?.map { item0 -> item0.inntekt?.map { item1 -> item1?.beloep } },
            "\$pensjon.bruker.arbeidsforhold[x].inntekt[x].beloep")
        // Mapping (CDM 4.5): $pensjon.bruker.arbeidsforhold[x].inntekt[x].beloeputbetaltsiden -> P2200.InsuredPersonEmploymentSelfEmploymentDetails.EmploymentSelfEmploymentDetails[x].IncomeAmount[x].amountEffectiveSince
        assertEquals(listOf(listOf("2020-08-09", "2021-08-09"), listOf("2022-08-09", "2023-08-09")),
            employment?.map { item0 -> item0.inntekt?.map { item1 -> item1?.beloeputbetaltsiden } },
            "\$pensjon.bruker.arbeidsforhold[x].inntekt[x].beloeputbetaltsiden")
        // Mapping (CDM 4.5): $pensjon.bruker.arbeidsforhold[x].inntekt[x].valuta -> P2200.InsuredPersonEmploymentSelfEmploymentDetails.EmploymentSelfEmploymentDetails[x].IncomeAmount[x].currency.value[x]
        assertEquals(listOf(listOf("NOK", "EUR"), listOf("NOK", "EUR")),
            employment?.map { item0 -> item0.inntekt?.map { item1 -> item1?.valuta } },
            "\$pensjon.bruker.arbeidsforhold[x].inntekt[x].valuta")
        // Mapping (CDM 4.5): $pensjon.bruker.arbeidsforhold[x].planlagtpensjoneringsdato -> P2200.InsuredPersonEmploymentSelfEmploymentDetails.EmploymentSelfEmploymentDetails[x].intendedRetirementDateFromEmploymentOrSelfEmployment
        assertEquals(listOf("2020-11-11", "2021-11-11"),
            employment?.map { item0 -> item0.planlagtpensjoneringsdato },
            "\$pensjon.bruker.arbeidsforhold[x].planlagtpensjoneringsdato")
        // Mapping (CDM 4.5): $pensjon.bruker.arbeidsforhold[x].type -> P2200.InsuredPersonEmploymentSelfEmploymentDetails.EmploymentSelfEmploymentDetails[x].employmentSelfEmployment.value[x]
        assertEquals(listOf("forsikrede_har_fortsatt_inntektsgivende_arbeid", "forsikrede_driver_fortsatt_selvstendig_naerigsvirksomhet"),
            employment?.map { item0 -> item0.type },
            "\$pensjon.bruker.arbeidsforhold[x].type")
        // Mapping (CDM 4.5): $pensjon.bruker.arbeidsforhold[x].arbeidstimerperuke -> P2200.InsuredPersonEmploymentSelfEmploymentDetails.EmploymentSelfEmploymentDetails[x].hoursPerWeek
        assertEquals(listOf("30", "31"),
            employment?.map { item0 -> item0.arbeidstimerperuke },
            "\$pensjon.bruker.arbeidsforhold[x].arbeidstimerperuke")
        // Mapping (CDM 4.5): $pensjon.bruker.arbeidsforhold[x].planlagtstartdato -> P2200.InsuredPersonEmploymentSelfEmploymentDetails.EmploymentSelfEmploymentDetails[x].startDateIntendedEmploymentOrSelfEmployment
        assertEquals(listOf("2020-03-14", "2021-03-14"),
            employment?.map { item0 -> item0.planlagtstartdato },
            "\$pensjon.bruker.arbeidsforhold[x].planlagtstartdato")
    }

    @Test
    fun localCaseNumbers() {
        val cases = nav?.eessisak

        // Mapping (CDM 4.5): $nav.eessisak[x].institusjonsnavn -> P2200.LocalCaseNumbers.LocalCaseNumber[x].Institution.institutionName
        assertEquals(listOf("Test 1.1.3.2 1", "Test 1.1.3.2 2"),
            cases?.map { item0 -> item0.institusjonsnavn },
            "\$nav.eessisak[x].institusjonsnavn")
        // Mapping (CDM 4.5): $nav.eessisak[x].institusjonsid -> P2200.LocalCaseNumbers.LocalCaseNumber[x].Institution.institutionID
        assertEquals(listOf("Test 1.1.3.1 1", "Test 1.1.3.1 2"),
            cases?.map { item0 -> item0.institusjonsid },
            "\$nav.eessisak[x].institusjonsid")
        // Mapping (CDM 4.5): $nav.eessisak[x].saksnummer -> P2200.LocalCaseNumbers.LocalCaseNumber[x].caseNumber
        assertEquals(listOf("Test 1.1.2 1", "Test 1.1.2 2"),
            cases?.map { item0 -> item0.saksnummer },
            "\$nav.eessisak[x].saksnummer")
        // Mapping (CDM 4.5): $nav.eessisak[x].land -> P2200.LocalCaseNumbers.LocalCaseNumber[x].country.value[x]
        assertEquals(listOf("GB", "GR"),
            cases?.map { item0 -> item0.land },
            "\$nav.eessisak[x].land")
    }

    @Test
    fun miscellaneous() {
        // Mapping (CDM 4.5): $pensjon.etterspurtedokumenter -> P2200.Miscellaneous.requestedDocuments
        assertEquals("Test 9.6 1",
            pensjon?.etterspurtedokumenter,
            "\$pensjon.etterspurtedokumenter")
        // Mapping (CDM 4.5): $nav.krav.dato -> P2200.Miscellaneous.dateClaim
        assertEquals("2020-01-20",
            nav?.krav?.dato,
            "\$nav.krav.dato")
        // Mapping (CDM 4.5): $pensjon.ytterligeinformasjon -> P2200.Miscellaneous.additionalInformation
        assertEquals("Test 9.7 1",
            pensjon?.ytterligeinformasjon,
            "\$pensjon.ytterligeinformasjon")
        // Mapping (CDM 4.5): $pensjon.mottaker[x] -> P2200.Miscellaneous.recipientDecision.value[x]
        assertEquals(listOf("forsikret_person", "representant_eller_verge"),
            pensjon?.mottaker?.map { item0 -> item0 },
            "\$pensjon.mottaker[x]")
        // Mapping (CDM 4.5): $pensjon.vedleggandre -> P2200.Miscellaneous.PleaseFillInFollowingIfAttachmentsOther.otherAttachment
        assertEquals("Test 9.5.1 1",
            pensjon?.vedleggandre,
            "\$pensjon.vedleggandre")
        // Mapping (CDM 4.5): $pensjon.trekkgrunnlag[x] -> P2200.Miscellaneous.deductionsGrounds.value[x]
        assertEquals(listOf("987_2009_Art_72_1", "987_2009_Art_72_2"),
            pensjon?.trekkgrunnlag?.map { item0 -> item0 },
            "\$pensjon.trekkgrunnlag[x]")
        // Mapping (CDM 4.5): $pensjon.vedlegg[x] -> P2200.Miscellaneous.attachments.value[x]
        //TODO: P2200 CDM 4.5: shared ACL attachment codes disagree with the versioned
        // field metadata (01 means medical documentation in the ACL, employment certificates
        // in metadata). Confirm the code list and introduce SED/version-aware conversion;
        // these assertions characterize the current mapper, not the disputed business meaning.
        assertEquals(listOf("annet", "medisinsk_dokumentasjon"),
            pensjon?.vedlegg?.map { item0 -> item0 },
            "\$pensjon.vedlegg[x]")
    }

    @Test
    fun completeNavPayloadSurvivesModelRoundTrip() {
        assertEquals("4", model.sedGVer)
        assertEquals("5", model.sedVer)
        JSONAssert.assertEquals(navJson(), model.toJsonSkipEmpty(), true)
    }
}
