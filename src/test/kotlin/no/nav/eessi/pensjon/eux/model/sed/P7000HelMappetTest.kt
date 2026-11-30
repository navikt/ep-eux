package no.nav.eessi.pensjon.eux.model.sed

import no.nav.eessi.pensjon.utils.mapJsonToAny
import no.nav.eessi.pensjon.utils.toJsonSkipEmpty
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.skyscreamer.jsonassert.JSONAssert

/**
 * Field numbers come from the v4.4/v4.5 ACL metadata.
 * Synthetic fixture only. Tests JSON <-> P7000, not the cross-repository runtime ACL.
 * Both versions use identical mappings; comments show v4.5.
 * TODOs retain unresolved ACL source paths; model-only assertions are marked explicitly.
 * Every populated collection contains two distinguishable entries.
 */
class P7000HelMappetTest {
    private fun p7000Json(): String =
        requireNotNull(javaClass.getResource("/sed/P7000-HelMappet-NAV.json")).readText()

    @Test
    fun localCaseNumbers() {
        val p7000 = mapJsonToAny<P7000>(p7000Json())
        val nav = p7000.nav
        val navEessisak = nav?.eessisak
        val navEessisakFirst = navEessisak?.getOrNull(0)
        val navEessisakSecond = navEessisak?.getOrNull(1)

        // 1.1.1 country (entry 1)
        // Mapping (ACL v4.5): $nav.eessisak[x].land -> P7000.LocalCaseNumbers.LocalCaseNumber[x].country.value[x]
        assertEquals("NO", navEessisakFirst?.land, "1.1.1 nav.eessisak.0.land")
        // 1.1.1 country (entry 2)
        // Mapping (ACL v4.5): $nav.eessisak[x].land -> P7000.LocalCaseNumbers.LocalCaseNumber[x].country.value[x]
        assertEquals("SE", navEessisakSecond?.land, "1.1.1 nav.eessisak.1.land")
        // 1.1.2 case Number (entry 1)
        // Mapping (ACL v4.5): $nav.eessisak[x].saksnummer -> P7000.LocalCaseNumbers.LocalCaseNumber[x].caseNumber
        assertEquals("1.1.2 Test case Number 1", navEessisakFirst?.saksnummer, "1.1.2 nav.eessisak.0.saksnummer")
        // 1.1.2 case Number (entry 2)
        // Mapping (ACL v4.5): $nav.eessisak[x].saksnummer -> P7000.LocalCaseNumbers.LocalCaseNumber[x].caseNumber
        assertEquals("1.1.2 Test case Number 2", navEessisakSecond?.saksnummer, "1.1.2 nav.eessisak.1.saksnummer")
        // 1.1.3.1 institution ID (entry 1)
        // Mapping (ACL v4.5): $nav.eessisak[x].institusjonsid -> P7000.LocalCaseNumbers.LocalCaseNumber[x].Institution.institutionID
        assertEquals("1.1.3.1 Test institution ID 1", navEessisakFirst?.institusjonsid, "1.1.3.1 nav.eessisak.0.institusjonsid")
        // 1.1.3.1 institution ID (entry 2)
        // Mapping (ACL v4.5): $nav.eessisak[x].institusjonsid -> P7000.LocalCaseNumbers.LocalCaseNumber[x].Institution.institutionID
        assertEquals("1.1.3.1 Test institution ID 2", navEessisakSecond?.institusjonsid, "1.1.3.1 nav.eessisak.1.institusjonsid")
        // 1.1.3.2 institution Name (entry 1)
        // Mapping (ACL v4.5): $nav.eessisak[x].institusjonsnavn -> P7000.LocalCaseNumbers.LocalCaseNumber[x].Institution.institutionName
        assertEquals("1.1.3.2 Test institution Name 1", navEessisakFirst?.institusjonsnavn, "1.1.3.2 nav.eessisak.0.institusjonsnavn")
        // 1.1.3.2 institution Name (entry 2)
        // Mapping (ACL v4.5): $nav.eessisak[x].institusjonsnavn -> P7000.LocalCaseNumbers.LocalCaseNumber[x].Institution.institutionName
        assertEquals("1.1.3.2 Test institution Name 2", navEessisakSecond?.institusjonsnavn, "1.1.3.2 nav.eessisak.1.institusjonsnavn")
    }

    @Test
    fun insuredPerson() {
        val p7000 = mapJsonToAny<P7000>(p7000Json())
        val nav = p7000.nav
        val navBruker = nav?.bruker
        val navBrukerPerson = navBruker?.person
        val navBrukerAdresse = navBruker?.adresse
        val navBrukerPersonPin = navBrukerPerson?.pin
        val navBrukerPersonFoedested = navBrukerPerson?.foedested
        val navBrukerPersonPinFirst = navBrukerPersonPin?.getOrNull(0)
        val navBrukerPersonPinSecond = navBrukerPersonPin?.getOrNull(1)

        // 2.1.1 family Name (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.etternavn -> P7000.InsuredPerson.PersonIdentification.familyName
        assertEquals("2.1.1 Test family Name 1", navBrukerPerson?.etternavn, "2.1.1 nav.bruker.person.etternavn")
        // 2.1.2 forename (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.fornavn -> P7000.InsuredPerson.PersonIdentification.forename
        assertEquals("2.1.2 Test forename 1", navBrukerPerson?.fornavn, "2.1.2 nav.bruker.person.fornavn")
        // 2.1.3 date Birth (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.foedselsdato -> P7000.InsuredPerson.PersonIdentification.dateBirth
        assertEquals("2020-01-02", navBrukerPerson?.foedselsdato, "2.1.3 nav.bruker.person.foedselsdato")
        // 2.1.4 sex (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.kjoenn -> P7000.InsuredPerson.PersonIdentification.sex.value[x]
        assertEquals("K", navBrukerPerson?.kjoenn, "2.1.4 nav.bruker.person.kjoenn")
        // 2.1.5 family Name At Birth (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.etternavnvedfoedsel -> P7000.InsuredPerson.PersonIdentification.familyNameAtBirth
        assertEquals("2.1.5 Test family Name At Birth 1", navBrukerPerson?.etternavnvedfoedsel, "2.1.5 nav.bruker.person.etternavnvedfoedsel")
        // 2.1.6 forename At Birth (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.fornavnvedfoedsel -> P7000.InsuredPerson.PersonIdentification.forenameAtBirth
        assertEquals("2.1.6 Test forename At Birth 1", navBrukerPerson?.fornavnvedfoedsel, "2.1.6 nav.bruker.person.fornavnvedfoedsel")
        // 2.1.7.1.1 country (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.pin[x].land -> P7000.InsuredPerson.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].country.value[x]
        assertEquals("NO", navBrukerPersonPinFirst?.land, "2.1.7.1.1 nav.bruker.person.pin.0.land")
        // 2.1.7.1.1 country (entry 2)
        // Mapping (ACL v4.5): $nav.bruker.person.pin[x].land -> P7000.InsuredPerson.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].country.value[x]
        assertEquals("SE", navBrukerPersonPinSecond?.land, "2.1.7.1.1 nav.bruker.person.pin.1.land")
        // 2.1.7.1.2 personal Identification Number (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.pin[x].identifikator -> P7000.InsuredPerson.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].personalIdentificationNumber
        assertEquals("2.1.7.1.2 Test personal Identification Number 1", navBrukerPersonPinFirst?.identifikator, "2.1.7.1.2 nav.bruker.person.pin.0.identifikator")
        // 2.1.7.1.2 personal Identification Number (entry 2)
        // Mapping (ACL v4.5): $nav.bruker.person.pin[x].identifikator -> P7000.InsuredPerson.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].personalIdentificationNumber
        assertEquals("2.1.7.1.2 Test personal Identification Number 2", navBrukerPersonPinSecond?.identifikator, "2.1.7.1.2 nav.bruker.person.pin.1.identifikator")
        // 2.1.7.1.3 sector (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.pin[x].sektor -> P7000.InsuredPerson.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].sector.value[x]
        assertEquals("pensjoner", navBrukerPersonPinFirst?.sektor, "2.1.7.1.3 nav.bruker.person.pin.0.sektor")
        // 2.1.7.1.3 sector (entry 2)
        // Mapping (ACL v4.5): $nav.bruker.person.pin[x].sektor -> P7000.InsuredPerson.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].sector.value[x]
        assertEquals("pensjoner", navBrukerPersonPinSecond?.sektor, "2.1.7.1.3 nav.bruker.person.pin.1.sektor")
        // 2.1.7.1.4.1 institution ID (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.pin[x].institusjonsid -> P7000.InsuredPerson.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].Institution.institutionID
        assertEquals("2.1.7.1.4.1 Test institution ID 1", navBrukerPersonPinFirst?.institusjonsid, "2.1.7.1.4.1 nav.bruker.person.pin.0.institusjonsid")
        // 2.1.7.1.4.1 institution ID (entry 2)
        // Mapping (ACL v4.5): $nav.bruker.person.pin[x].institusjonsid -> P7000.InsuredPerson.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].Institution.institutionID
        assertEquals("2.1.7.1.4.1 Test institution ID 2", navBrukerPersonPinSecond?.institusjonsid, "2.1.7.1.4.1 nav.bruker.person.pin.1.institusjonsid")
        // 2.1.7.1.4.2 institution Name (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.pin[x].institusjonsnavn -> P7000.InsuredPerson.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].Institution.institutionName
        assertEquals("2.1.7.1.4.2 Test institution Name 1", navBrukerPersonPinFirst?.institusjonsnavn, "2.1.7.1.4.2 nav.bruker.person.pin.0.institusjonsnavn")
        // 2.1.7.1.4.2 institution Name (entry 2)
        // Mapping (ACL v4.5): $nav.bruker.person.pin[x].institusjonsnavn -> P7000.InsuredPerson.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].Institution.institutionName
        assertEquals("2.1.7.1.4.2 Test institution Name 2", navBrukerPersonPinSecond?.institusjonsnavn, "2.1.7.1.4.2 nav.bruker.person.pin.1.institusjonsnavn")
        // 2.1.8.1.1 town (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.foedested.by -> P7000.InsuredPerson.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.PlaceBirth.town
        assertEquals("2.1.8.1.1 Test town 1", navBrukerPersonFoedested?.by, "2.1.8.1.1 nav.bruker.person.foedested.by")
        // 2.1.8.1.2 region (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.foedested.region -> P7000.InsuredPerson.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.PlaceBirth.region
        assertEquals("2.1.8.1.2 Test region 1", navBrukerPersonFoedested?.region, "2.1.8.1.2 nav.bruker.person.foedested.region")
        // 2.1.8.1.3 country (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.foedested.land -> P7000.InsuredPerson.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.PlaceBirth.country.value[x]
        assertEquals("NO", navBrukerPersonFoedested?.land, "2.1.8.1.3 nav.bruker.person.foedested.land")
        // 2.1.8.2 father Family Name At Birth (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.far.person.etternavnvedfoedsel -> P7000.InsuredPerson.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.fatherFamilyNameAtBirth
        assertEquals("2.1.8.2 Test father Family Name At Birth 1", navBruker?.far?.person?.etternavnvedfoedsel, "2.1.8.2 nav.bruker.far.person.etternavnvedfoedsel")
        // 2.1.8.3 forename Father (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.far.person.fornavn -> P7000.InsuredPerson.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.forenameFather
        assertEquals("2.1.8.3 Test forename Father 1", navBruker?.far?.person?.fornavn, "2.1.8.3 nav.bruker.far.person.fornavn")
        // 2.1.8.4 mother Family Name At Birth (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.mor.person.etternavnvedfoedsel -> P7000.InsuredPerson.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.motherFamilyNameAtBirth
        assertEquals("2.1.8.4 Test mother Family Name At Birth 1", navBruker?.mor?.person?.etternavnvedfoedsel, "2.1.8.4 nav.bruker.mor.person.etternavnvedfoedsel")
        // 2.1.8.5 forename Mother (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.mor.person.fornavn -> P7000.InsuredPerson.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.forenameMother
        assertEquals("2.1.8.5 Test forename Mother 1", navBruker?.mor?.person?.fornavn, "2.1.8.5 nav.bruker.mor.person.fornavn")
        // 2.2.1.1 nationality (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.statsborgerskap[x].land -> P7000.InsuredPerson.AdditionalInformationPerson.AdditionalInformationPerson.nationality.value[x]
        assertEquals("NO", navBrukerPerson?.statsborgerskap?.getOrNull(0)?.land, "2.2.1.1 nav.bruker.person.statsborgerskap.0.land")
        // 2.2.1.1 nationality (entry 2)
        // Mapping (ACL v4.5): $nav.bruker.person.statsborgerskap[x].land -> P7000.InsuredPerson.AdditionalInformationPerson.AdditionalInformationPerson.nationality.value[x]
        assertEquals("SE", navBrukerPerson?.statsborgerskap?.getOrNull(1)?.land, "2.2.1.1 nav.bruker.person.statsborgerskap.1.land")
        // 2.2.1.2 previous Family Name (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.tidligereetternavn -> P7000.InsuredPerson.AdditionalInformationPerson.AdditionalInformationPerson.previousFamilyName
        assertEquals("2.2.1.2 Test previous Family Name 1", navBrukerPerson?.tidligereetternavn, "2.2.1.2 nav.bruker.person.tidligereetternavn")
        // 2.2.1.3 previous Forename (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.person.tidligerefornavn -> P7000.InsuredPerson.AdditionalInformationPerson.AdditionalInformationPerson.previousForename
        assertEquals("2.2.1.3 Test previous Forename 1", navBrukerPerson?.tidligerefornavn, "2.2.1.3 nav.bruker.person.tidligerefornavn")
        // 2.2.2.1 street (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.adresse.gate -> P7000.InsuredPerson.AdditionalInformationPerson.Address.street
        assertEquals("2.2.2.1 Test street 1", navBrukerAdresse?.gate, "2.2.2.1 nav.bruker.adresse.gate")
        // 2.2.2.2 building Name (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.adresse.bygning -> P7000.InsuredPerson.AdditionalInformationPerson.Address.buildingName
        assertEquals("2.2.2.2 Test building Name 1", navBrukerAdresse?.bygning, "2.2.2.2 nav.bruker.adresse.bygning")
        // 2.2.2.3 town (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.adresse.by -> P7000.InsuredPerson.AdditionalInformationPerson.Address.town
        assertEquals("2.2.2.3 Test town 1", navBrukerAdresse?.by, "2.2.2.3 nav.bruker.adresse.by")
        // 2.2.2.4 postal Code (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.adresse.postnummer -> P7000.InsuredPerson.AdditionalInformationPerson.Address.postalCode
        assertEquals("0123", navBrukerAdresse?.postnummer, "2.2.2.4 nav.bruker.adresse.postnummer")
        // 2.2.2.5 region (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.adresse.region -> P7000.InsuredPerson.AdditionalInformationPerson.Address.region
        assertEquals("2.2.2.5 Test region 1", navBrukerAdresse?.region, "2.2.2.5 nav.bruker.adresse.region")
        // 2.2.2.6 country (entry 1)
        // Mapping (ACL v4.5): $nav.bruker.adresse.land -> P7000.InsuredPerson.AdditionalInformationPerson.Address.country.value[x]
        assertEquals("NO", navBrukerAdresse?.land, "2.2.2.6 nav.bruker.adresse.land")
    }

    @Test
    fun survivorClaimant() {
        val p7000 = mapJsonToAny<P7000>(p7000Json())
        val pensjon = p7000.pensjon
        val pensjonGjenlevende = pensjon?.gjenlevende
        val pensjonGjenlevendePerson = pensjonGjenlevende?.person
        val pensjonGjenlevendeAdresse = pensjonGjenlevende?.adresse
        val pensjonGjenlevendePersonPin = pensjonGjenlevendePerson?.pin
        val pensjonGjenlevendePersonFoedested = pensjonGjenlevendePerson?.foedested
        val pensjonGjenlevendePersonPinFirst = pensjonGjenlevendePersonPin?.getOrNull(0)
        val pensjonGjenlevendePersonPinSecond = pensjonGjenlevendePersonPin?.getOrNull(1)

        // 3.1.1 family Name (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.etternavn -> P7000.ClaimantSurvivorPension.PersonIdentification.familyName
        assertEquals("3.1.1 Test family Name 1", pensjonGjenlevendePerson?.etternavn, "3.1.1 pensjon.gjenlevende.person.etternavn")
        // 3.1.2 forename (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.fornavn -> P7000.ClaimantSurvivorPension.PersonIdentification.forename
        assertEquals("3.1.2 Test forename 1", pensjonGjenlevendePerson?.fornavn, "3.1.2 pensjon.gjenlevende.person.fornavn")
        // 3.1.3 date Birth (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.foedselsdato -> P7000.ClaimantSurvivorPension.PersonIdentification.dateBirth
        assertEquals("2020-01-02", pensjonGjenlevendePerson?.foedselsdato, "3.1.3 pensjon.gjenlevende.person.foedselsdato")
        // 3.1.4 sex (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.kjoenn -> P7000.ClaimantSurvivorPension.PersonIdentification.sex.value[x]
        assertEquals("K", pensjonGjenlevendePerson?.kjoenn, "3.1.4 pensjon.gjenlevende.person.kjoenn")
        // 3.1.5 family Name At Birth (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.etternavnvedfoedsel -> P7000.ClaimantSurvivorPension.PersonIdentification.familyNameAtBirth
        assertEquals("3.1.5 Test family Name At Birth 1", pensjonGjenlevendePerson?.etternavnvedfoedsel, "3.1.5 pensjon.gjenlevende.person.etternavnvedfoedsel")
        // 3.1.6 Forename at birth (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.fornavnvedfoedsel -> P7000.ClaimantSurvivorPension.PersonIdentification.forenameAtBirth
        assertEquals("3.1.6 Test Forename at birth 1", pensjonGjenlevendePerson?.fornavnvedfoedsel, "3.1.6 pensjon.gjenlevende.person.fornavnvedfoedsel")
        // 3.1.7.1.1 country (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.pin[x].land -> P7000.ClaimantSurvivorPension.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].country.value[x]
        assertEquals("NO", pensjonGjenlevendePersonPinFirst?.land, "3.1.7.1.1 pensjon.gjenlevende.person.pin.0.land")
        // 3.1.7.1.1 country (entry 2)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.pin[x].land -> P7000.ClaimantSurvivorPension.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].country.value[x]
        assertEquals("SE", pensjonGjenlevendePersonPinSecond?.land, "3.1.7.1.1 pensjon.gjenlevende.person.pin.1.land")
        // 3.1.7.1.2 personal Identification Number (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.pin[x].identifikator -> P7000.ClaimantSurvivorPension.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].personalIdentificationNumber
        assertEquals("3.1.7.1.2 Test personal Identification Number 1", pensjonGjenlevendePersonPinFirst?.identifikator, "3.1.7.1.2 pensjon.gjenlevende.person.pin.0.identifikator")
        // 3.1.7.1.2 personal Identification Number (entry 2)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.pin[x].identifikator -> P7000.ClaimantSurvivorPension.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].personalIdentificationNumber
        assertEquals("3.1.7.1.2 Test personal Identification Number 2", pensjonGjenlevendePersonPinSecond?.identifikator, "3.1.7.1.2 pensjon.gjenlevende.person.pin.1.identifikator")
        // 3.1.7.1.3 sector (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.pin[x].institusjon.sektor -> P7000.ClaimantSurvivorPension.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].sector.value[x]
        assertEquals("pensjoner", pensjonGjenlevendePersonPinFirst?.institusjon?.sektor, "3.1.7.1.3 pensjon.gjenlevende.person.pin.0.institusjon.sektor")
        // 3.1.7.1.3 sector (entry 2)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.pin[x].institusjon.sektor -> P7000.ClaimantSurvivorPension.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].sector.value[x]
        assertEquals("pensjoner", pensjonGjenlevendePersonPinSecond?.institusjon?.sektor, "3.1.7.1.3 pensjon.gjenlevende.person.pin.1.institusjon.sektor")
        // 3.1.7.1.4.1 institution ID (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.pin[x].institusjonsid -> P7000.ClaimantSurvivorPension.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].Institution.institutionID
        assertEquals("3.1.7.1.4.1 Test institution ID 1", pensjonGjenlevendePersonPinFirst?.institusjonsid, "3.1.7.1.4.1 pensjon.gjenlevende.person.pin.0.institusjonsid")
        // 3.1.7.1.4.1 institution ID (entry 2)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.pin[x].institusjonsid -> P7000.ClaimantSurvivorPension.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].Institution.institutionID
        assertEquals("3.1.7.1.4.1 Test institution ID 2", pensjonGjenlevendePersonPinSecond?.institusjonsid, "3.1.7.1.4.1 pensjon.gjenlevende.person.pin.1.institusjonsid")
        // 3.1.7.1.4.2 institution Name (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.pin[x].institusjonsnavn -> P7000.ClaimantSurvivorPension.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].Institution.institutionName
        assertEquals("3.1.7.1.4.2 Test institution Name 1", pensjonGjenlevendePersonPinFirst?.institusjonsnavn, "3.1.7.1.4.2 pensjon.gjenlevende.person.pin.0.institusjonsnavn")
        // 3.1.7.1.4.2 institution Name (entry 2)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.pin[x].institusjonsnavn -> P7000.ClaimantSurvivorPension.PersonIdentification.PINPersonInEachInstitution.PersonalIdentificationNumber[x].Institution.institutionName
        assertEquals("3.1.7.1.4.2 Test institution Name 2", pensjonGjenlevendePersonPinSecond?.institusjonsnavn, "3.1.7.1.4.2 pensjon.gjenlevende.person.pin.1.institusjonsnavn")
        // 3.1.8.1.1 town (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.foedested.by -> P7000.ClaimantSurvivorPension.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.PlaceBirth.town
        assertEquals("3.1.8.1.1 Test town 1", pensjonGjenlevendePersonFoedested?.by, "3.1.8.1.1 pensjon.gjenlevende.person.foedested.by")
        // 3.1.8.1.2 region (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.foedested.region -> P7000.ClaimantSurvivorPension.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.PlaceBirth.region
        assertEquals("3.1.8.1.2 Test region 1", pensjonGjenlevendePersonFoedested?.region, "3.1.8.1.2 pensjon.gjenlevende.person.foedested.region")
        // 3.1.8.1.3 country (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.foedested.land -> P7000.ClaimantSurvivorPension.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.PlaceBirth.country.value[x]
        assertEquals("NO", pensjonGjenlevendePersonFoedested?.land, "3.1.8.1.3 pensjon.gjenlevende.person.foedested.land")
        // 3.1.8.2 father Family Name At Birth (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.far.person.etternavnvedfoedsel -> P7000.ClaimantSurvivorPension.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.fatherFamilyNameAtBirth
        assertEquals("3.1.8.2 Test father Family Name At Birth 1", pensjonGjenlevende?.far?.person?.etternavnvedfoedsel, "3.1.8.2 pensjon.gjenlevende.far.person.etternavnvedfoedsel")
        // 3.1.8.3 forename Father (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.far.person.fornavn -> P7000.ClaimantSurvivorPension.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.forenameFather
        assertEquals("3.1.8.3 Test forename Father 1", pensjonGjenlevende?.far?.person?.fornavn, "3.1.8.3 pensjon.gjenlevende.far.person.fornavn")
        // 3.1.8.4 mother Family Name At Birth (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.mor.person.etternavnvedfoedsel -> P7000.ClaimantSurvivorPension.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.motherFamilyNameAtBirth
        assertEquals("3.1.8.4 Test mother Family Name At Birth 1", pensjonGjenlevende?.mor?.person?.etternavnvedfoedsel, "3.1.8.4 pensjon.gjenlevende.mor.person.etternavnvedfoedsel")
        // 3.1.8.5 forename Mother (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.mor.person.fornavn -> P7000.ClaimantSurvivorPension.PersonIdentification.IfPINNotProvidedForEveryInstitutionPleaseProvide.forenameMother
        assertEquals("3.1.8.5 Test forename Mother 1", pensjonGjenlevende?.mor?.person?.fornavn, "3.1.8.5 pensjon.gjenlevende.mor.person.fornavn")
        // 3.2.1.1 nationality (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.statsborgerskap[x].land -> P7000.ClaimantSurvivorPension.AdditionalInformationPerson.AdditionalInformationPerson.nationality.value[x]
        assertEquals("NO", pensjonGjenlevendePerson?.statsborgerskap?.getOrNull(0)?.land, "3.2.1.1 pensjon.gjenlevende.person.statsborgerskap.0.land")
        // 3.2.1.1 nationality (entry 2)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.statsborgerskap[x].land -> P7000.ClaimantSurvivorPension.AdditionalInformationPerson.AdditionalInformationPerson.nationality.value[x]
        assertEquals("SE", pensjonGjenlevendePerson?.statsborgerskap?.getOrNull(1)?.land, "3.2.1.1 pensjon.gjenlevende.person.statsborgerskap.1.land")
        // 3.2.1.2 previous Family Name (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.tidligereetternavn -> P7000.ClaimantSurvivorPension.AdditionalInformationPerson.AdditionalInformationPerson.previousFamilyName
        assertEquals("3.2.1.2 Test previous Family Name 1", pensjonGjenlevendePerson?.tidligereetternavn, "3.2.1.2 pensjon.gjenlevende.person.tidligereetternavn")
        // 3.2.1.3 previous Forename (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.person.tidligerefornavn -> P7000.ClaimantSurvivorPension.AdditionalInformationPerson.AdditionalInformationPerson.previousForename
        assertEquals("3.2.1.3 Test previous Forename 1", pensjonGjenlevendePerson?.tidligerefornavn, "3.2.1.3 pensjon.gjenlevende.person.tidligerefornavn")
        // 3.2.2.1 street (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.adresse.gate -> P7000.ClaimantSurvivorPension.AdditionalInformationPerson.Address.street
        assertEquals("3.2.2.1 Test street 1", pensjonGjenlevendeAdresse?.gate, "3.2.2.1 pensjon.gjenlevende.adresse.gate")
        // 3.2.2.2 building Name (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.adresse.bygning -> P7000.ClaimantSurvivorPension.AdditionalInformationPerson.Address.buildingName
        assertEquals("3.2.2.2 Test building Name 1", pensjonGjenlevendeAdresse?.bygning, "3.2.2.2 pensjon.gjenlevende.adresse.bygning")
        // 3.2.2.3 town (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.adresse.by -> P7000.ClaimantSurvivorPension.AdditionalInformationPerson.Address.town
        assertEquals("3.2.2.3 Test town 1", pensjonGjenlevendeAdresse?.by, "3.2.2.3 pensjon.gjenlevende.adresse.by")
        // 3.2.2.4 postal Code (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.adresse.postnummer -> P7000.ClaimantSurvivorPension.AdditionalInformationPerson.Address.postalCode
        assertEquals("0123", pensjonGjenlevendeAdresse?.postnummer, "3.2.2.4 pensjon.gjenlevende.adresse.postnummer")
        // 3.2.2.5 region (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.adresse.region -> P7000.ClaimantSurvivorPension.AdditionalInformationPerson.Address.region
        assertEquals("3.2.2.5 Test region 1", pensjonGjenlevendeAdresse?.region, "3.2.2.5 pensjon.gjenlevende.adresse.region")
        // 3.2.2.6 country (entry 1)
        // Mapping (ACL v4.5): $pensjon.gjenlevende.adresse.land -> P7000.ClaimantSurvivorPension.AdditionalInformationPerson.Address.country.value[x]
        assertEquals("NO", pensjonGjenlevendeAdresse?.land, "3.2.2.6 pensjon.gjenlevende.adresse.land")
    }

    @Test
    fun tildeltePensjoner() {
        val p7000 = mapJsonToAny<P7000>(p7000Json())
        val awards = p7000.pensjon?.samletVedtak?.tildeltepensjoner
        assertEquals(2, awards?.size, "4.1 pensjon.samletVedtak.tildeltepensjoner size")

        val tildeltpensjon1 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(0)
        // 4.1.1 type Pension (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].pensjonType -> P7000.PensionAwarded.AwardedPensionDecision[x].typePension.value[x]
        assertEquals("01", tildeltpensjon1?.pensjonType, "4.1.1 pensjon.samletVedtak.tildeltepensjoner.0.pensjonType")

        val award2 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(1)
        // 4.1.1 type Pension (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].pensjonType -> P7000.PensionAwarded.AwardedPensionDecision[x].typePension.value[x]
        assertEquals("02", award2?.pensjonType, "4.1.1 pensjon.samletVedtak.tildeltepensjoner.1.pensjonType")

        val award1Institution = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(0)?.institusjon
        // 4.1.2.1.1 country (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].institusjon.land -> P7000.PensionAwarded.AwardedPensionDecision[x].Institution.Institution.country.value[x]
        assertEquals("NO", award1Institution?.land, "4.1.2.1.1 pensjon.samletVedtak.tildeltepensjoner.0.institusjon.land")

        val award2Institution = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(1)?.institusjon
        // 4.1.2.1.1 country (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].institusjon.land -> P7000.PensionAwarded.AwardedPensionDecision[x].Institution.Institution.country.value[x]
        assertEquals("SE", award2Institution?.land, "4.1.2.1.1 pensjon.samletVedtak.tildeltepensjoner.1.institusjon.land")
        // 4.1.2.1.2 personal Identification Number (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].institusjon.personNr -> P7000.PensionAwarded.AwardedPensionDecision[x].Institution.Institution.personalIdentificationNumber
        assertEquals("4.1.2.1.2 Test personal identification number 1", award1Institution?.personNr, "4.1.2.1.2 pensjon.samletVedtak.tildeltepensjoner.0.institusjon.personNr")
        // 4.1.2.1.2 personal Identification Number (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].institusjon.personNr -> P7000.PensionAwarded.AwardedPensionDecision[x].Institution.Institution.personalIdentificationNumber
        assertEquals("4.1.2.1.2 Test personal identification number 2", award2Institution?.personNr, "4.1.2.1.2 pensjon.samletVedtak.tildeltepensjoner.1.institusjon.personNr")
        // 4.1.2.1.3 sector (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].institusjon.sektor -> P7000.PensionAwarded.AwardedPensionDecision[x].Institution.Institution.sector.value[x]
        assertEquals("pensjoner", award1Institution?.sektor, "4.1.2.1.3 pensjon.samletVedtak.tildeltepensjoner.0.institusjon.sektor")
        // 4.1.2.1.3 sector (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].institusjon.sektor -> P7000.PensionAwarded.AwardedPensionDecision[x].Institution.Institution.sector.value[x]
        assertEquals("alle", award2Institution?.sektor, "4.1.2.1.3 pensjon.samletVedtak.tildeltepensjoner.1.institusjon.sektor")
        // 4.1.2.1.4.1 institution ID (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].institusjon.institusjonsid -> P7000.PensionAwarded.AwardedPensionDecision[x].Institution.Institution.Institution.institutionID
        assertEquals("4.1.2.1.4.1 Test institution id 1", award1Institution?.institusjonsid, "4.1.2.1.4.1 pensjon.samletVedtak.tildeltepensjoner.0.institusjon.institusjonsid")
        // 4.1.2.1.4.1 institution ID (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].institusjon.institusjonsid -> P7000.PensionAwarded.AwardedPensionDecision[x].Institution.Institution.Institution.institutionID
        assertEquals("4.1.2.1.4.1 Test institution id 2", award2Institution?.institusjonsid, "4.1.2.1.4.1 pensjon.samletVedtak.tildeltepensjoner.1.institusjon.institusjonsid")
        // 4.1.2.1.4.2 institution Name (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].institusjon.institusjonsnavn -> P7000.PensionAwarded.AwardedPensionDecision[x].Institution.Institution.Institution.institutionName
        assertEquals("4.1.2.1.4.2 Test institution name 1", award1Institution?.institusjonsnavn, "4.1.2.1.4.2 pensjon.samletVedtak.tildeltepensjoner.0.institusjon.institusjonsnavn")
        // 4.1.2.1.4.2 institution Name (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].institusjon.institusjonsnavn -> P7000.PensionAwarded.AwardedPensionDecision[x].Institution.Institution.Institution.institutionName
        assertEquals("4.1.2.1.4.2 Test institution name 2", award2Institution?.institusjonsnavn, "4.1.2.1.4.2 pensjon.samletVedtak.tildeltepensjoner.1.institusjon.institusjonsnavn")
        // 4.1.2.2 case Number (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].institusjon.saksnummer -> P7000.PensionAwarded.AwardedPensionDecision[x].Institution.caseNumber
        assertEquals("4.1.2.2 Test case number 1", award1Institution?.saksnummer, "4.1.2.2 pensjon.samletVedtak.tildeltepensjoner.0.institusjon.saksnummer")
        // 4.1.2.2 case Number (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].institusjon.saksnummer -> P7000.PensionAwarded.AwardedPensionDecision[x].Institution.caseNumber
        assertEquals("4.1.2.2 Test case number 2", award2Institution?.saksnummer, "4.1.2.2 pensjon.samletVedtak.tildeltepensjoner.1.institusjon.saksnummer")
        // 4.1.3 pension Awarded (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].innvilgetPensjon -> P7000.PensionAwarded.AwardedPensionDecision[x].pensionAwarded.value[x]
        assertEquals("01", tildeltpensjon1?.innvilgetPensjon, "4.1.3 pensjon.samletVedtak.tildeltepensjoner.0.innvilgetPensjon")
        // 4.1.3 pension Awarded (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].innvilgetPensjon -> P7000.PensionAwarded.AwardedPensionDecision[x].pensionAwarded.value[x]
        assertEquals("02", award2?.innvilgetPensjon, "4.1.3 pensjon.samletVedtak.tildeltepensjoner.1.innvilgetPensjon")
        // 4.1.4 date When Decision Issued Stated Decision (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].vedtaksDato -> P7000.PensionAwarded.AwardedPensionDecision[x].dateWhenDecisionIssuedStatedDecision
        assertEquals("2020-01-10", tildeltpensjon1?.vedtaksDato, "4.1.4 pensjon.samletVedtak.tildeltepensjoner.0.vedtaksDato")
        // 4.1.4 date When Decision Issued Stated Decision (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].vedtaksDato -> P7000.PensionAwarded.AwardedPensionDecision[x].dateWhenDecisionIssuedStatedDecision
        assertEquals("2021-01-11", award2?.vedtaksDato, "4.1.4 pensjon.samletVedtak.tildeltepensjoner.1.vedtaksDato")
        // 4.1.5 start Date Pension Right (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].startdatoPensjonsRettighet -> P7000.PensionAwarded.AwardedPensionDecision[x].startDatePensionRight
        assertEquals("2020-02-10", tildeltpensjon1?.startdatoPensjonsRettighet, "4.1.5 pensjon.samletVedtak.tildeltepensjoner.0.startdatoPensjonsRettighet")
        // 4.1.5 start Date Pension Right (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].startdatoPensjonsRettighet -> P7000.PensionAwarded.AwardedPensionDecision[x].startDatePensionRight
        assertEquals("2021-02-11", award2?.startdatoPensjonsRettighet, "4.1.5 pensjon.samletVedtak.tildeltepensjoner.1.startdatoPensjonsRettighet")

        val award1Payment1 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(0)?.ytelser?.getOrNull(0)
        // 4.1.6.1 payable From (entry 1-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].startdatoretttilytelse -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].payableFrom
        assertEquals("2020-03-10", award1Payment1?.startdatoretttilytelse, "4.1.6.1 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.0.startdatoretttilytelse")

        val award1Payment2 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(0)?.ytelser?.getOrNull(1)
        // 4.1.6.1 payable From (entry 1-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].startdatoretttilytelse -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].payableFrom
        assertEquals("2020-03-11", award1Payment2?.startdatoretttilytelse, "4.1.6.1 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.1.startdatoretttilytelse")

        val award2Payment1 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(1)?.ytelser?.getOrNull(0)
        // 4.1.6.1 payable From (entry 2-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].startdatoretttilytelse -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].payableFrom
        assertEquals("2021-03-12", award2Payment1?.startdatoretttilytelse, "4.1.6.1 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.0.startdatoretttilytelse")

        val award2Payment2 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(1)?.ytelser?.getOrNull(1)
        // 4.1.6.1 payable From (entry 2-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].startdatoretttilytelse -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].payableFrom
        assertEquals("2021-03-13", award2Payment2?.startdatoretttilytelse, "4.1.6.1 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.1.startdatoretttilytelse")
        // 4.1.6.2 payable To (entry 1-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].sluttdatoUtbetaling -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].payableTo
        assertEquals("2020-04-10", award1Payment1?.sluttdatoutbetaling, "4.1.6.2 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.0.sluttdatoutbetaling")


        val award1Payment1Amount1 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(0)?.ytelser?.getOrNull(0)?.beloep?.getOrNull(0)
        // 4.1.6.3 gross Amount Pension (entry 1-1-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].beloepBrutto -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].grossAmountPension
        assertEquals("3000.50", award1Payment1Amount1?.beloepBrutto, "4.1.6.3 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.0.beloep.0.beloepBrutto")

        val award1Payment1Amount2 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(0)?.ytelser?.getOrNull(0)?.beloep?.getOrNull(1)
        // 4.1.6.3 gross Amount Pension (entry 1-1-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].beloepBrutto -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].grossAmountPension
        assertEquals("3100.50", award1Payment1Amount2?.beloepBrutto, "4.1.6.3 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.0.beloep.1.beloepBrutto")

        val award1Payment2Amount1 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(0)?.ytelser?.getOrNull(1)?.beloep?.getOrNull(0)
        // 4.1.6.3 gross Amount Pension (entry 1-2-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].beloepBrutto -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].grossAmountPension
        assertEquals("3200.50", award1Payment2Amount1?.beloepBrutto, "4.1.6.3 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.1.beloep.0.beloepBrutto")

        val award1Payment2Amount2 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(0)?.ytelser?.getOrNull(1)?.beloep?.getOrNull(1)
        // 4.1.6.3 gross Amount Pension (entry 1-2-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].beloepBrutto -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].grossAmountPension
        assertEquals("3300.50", award1Payment2Amount2?.beloepBrutto, "4.1.6.3 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.1.beloep.1.beloepBrutto")

        val award2Payment1Amount1 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(1)?.ytelser?.getOrNull(0)?.beloep?.getOrNull(0)
        // 4.1.6.3 gross Amount Pension (entry 2-1-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].beloepBrutto -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].grossAmountPension
        assertEquals("3400.50", award2Payment1Amount1?.beloepBrutto, "4.1.6.3 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.0.beloep.0.beloepBrutto")

        val award2Payment1Amount2 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(1)?.ytelser?.getOrNull(0)?.beloep?.getOrNull(1)
        // 4.1.6.3 gross Amount Pension (entry 2-1-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].beloepBrutto -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].grossAmountPension
        assertEquals("3500.50", award2Payment1Amount2?.beloepBrutto, "4.1.6.3 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.0.beloep.1.beloepBrutto")

        val award2Payment2Amount1 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(1)?.ytelser?.getOrNull(1)?.beloep?.getOrNull(0)
        // 4.1.6.3 gross Amount Pension (entry 2-2-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].beloepBrutto -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].grossAmountPension
        assertEquals("3600.50", award2Payment2Amount1?.beloepBrutto, "4.1.6.3 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.1.beloep.0.beloepBrutto")

        val award2Payment2Amount2 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(1)?.ytelser?.getOrNull(1)?.beloep?.getOrNull(1)
        // 4.1.6.3 gross Amount Pension (entry 2-2-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].beloepBrutto -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].grossAmountPension
        assertEquals("3700.50", award2Payment2Amount2?.beloepBrutto, "4.1.6.3 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.1.beloep.1.beloepBrutto")
        // 4.1.6.4 currency (entry 1-1-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].valuta -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].currency.value[x]
        assertEquals("NOK", award1Payment1Amount1?.valuta, "4.1.6.4 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.0.beloep.0.valuta")
        // 4.1.6.4 currency (entry 1-1-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].valuta -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].currency.value[x]
        assertEquals("SEK", award1Payment1Amount2?.valuta, "4.1.6.4 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.0.beloep.1.valuta")
        // 4.1.6.4 currency (entry 1-2-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].valuta -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].currency.value[x]
        assertEquals("NOK", award1Payment2Amount1?.valuta, "4.1.6.4 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.1.beloep.0.valuta")
        // 4.1.6.4 currency (entry 1-2-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].valuta -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].currency.value[x]
        assertEquals("SEK", award1Payment2Amount2?.valuta, "4.1.6.4 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.1.beloep.1.valuta")
        // 4.1.6.4 currency (entry 2-1-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].valuta -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].currency.value[x]
        assertEquals("NOK", award2Payment1Amount1?.valuta, "4.1.6.4 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.0.beloep.0.valuta")
        // 4.1.6.4 currency (entry 2-1-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].valuta -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].currency.value[x]
        assertEquals("SEK", award2Payment1Amount2?.valuta, "4.1.6.4 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.0.beloep.1.valuta")
        // 4.1.6.4 currency (entry 2-2-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].valuta -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].currency.value[x]
        assertEquals("NOK", award2Payment2Amount1?.valuta, "4.1.6.4 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.1.beloep.0.valuta")
        // 4.1.6.4 currency (entry 2-2-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].valuta -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].currency.value[x]
        assertEquals("SEK", award2Payment2Amount2?.valuta, "4.1.6.4 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.1.beloep.1.valuta")
        // 4.1.6.5 payment Frequency (entry 1-1-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].betalingshyppighetytelse -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].paymentFrequency.value[x]
        assertEquals("99", award1Payment1Amount1?.betalingshyppighetytelse?.kode, "4.1.6.5 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.0.beloep.0.betalingshyppighetytelse")
        // 4.1.6.5 payment Frequency (entry 1-1-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].betalingshyppighetytelse -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].paymentFrequency.value[x]
        assertEquals("99", award1Payment1Amount2?.betalingshyppighetytelse?.kode, "4.1.6.5 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.0.beloep.1.betalingshyppighetytelse")
        // 4.1.6.5 payment Frequency (entry 1-2-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].betalingshyppighetytelse -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].paymentFrequency.value[x]
        assertEquals("99", award1Payment2Amount1?.betalingshyppighetytelse?.kode, "4.1.6.5 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.1.beloep.0.betalingshyppighetytelse")
        // 4.1.6.5 payment Frequency (entry 1-2-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].betalingshyppighetytelse -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].paymentFrequency.value[x]
        assertEquals("99", award1Payment2Amount2?.betalingshyppighetytelse?.kode, "4.1.6.5 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.1.beloep.1.betalingshyppighetytelse")
        // 4.1.6.5 payment Frequency (entry 2-1-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].betalingshyppighetytelse -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].paymentFrequency.value[x]
        assertEquals("99", award2Payment1Amount1?.betalingshyppighetytelse?.kode, "4.1.6.5 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.0.beloep.0.betalingshyppighetytelse")
        // 4.1.6.5 payment Frequency (entry 2-1-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].betalingshyppighetytelse -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].paymentFrequency.value[x]
        assertEquals("99", award2Payment1Amount2?.betalingshyppighetytelse?.kode, "4.1.6.5 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.0.beloep.1.betalingshyppighetytelse")
        // 4.1.6.5 payment Frequency (entry 2-2-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].betalingshyppighetytelse -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].paymentFrequency.value[x]
        assertEquals("99", award2Payment2Amount1?.betalingshyppighetytelse?.kode, "4.1.6.5 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.1.beloep.0.betalingshyppighetytelse")
        // 4.1.6.5 payment Frequency (entry 2-2-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].betalingshyppighetytelse -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].paymentFrequency.value[x]
        assertEquals("99", award2Payment2Amount2?.betalingshyppighetytelse?.kode, "4.1.6.5 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.1.beloep.1.betalingshyppighetytelse")
        // 4.1.6.6.1 other Payment Frequency (entry 1-1-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].utbetalingshyppighetAnnen -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].PleaseFillInFollowingIfPaymentFrequencyOther.otherPaymentFrequency
        assertEquals("4.1.6.6.1 Test other payment frequency 1-1-1", award1Payment1Amount1?.utbetalingshyppighetAnnen, "4.1.6.6.1 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.0.beloep.0.utbetalingshyppighetAnnen")
        // 4.1.6.6.1 other Payment Frequency (entry 1-1-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].utbetalingshyppighetAnnen -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].PleaseFillInFollowingIfPaymentFrequencyOther.otherPaymentFrequency
        assertEquals("4.1.6.6.1 Test other payment frequency 1-1-2", award1Payment1Amount2?.utbetalingshyppighetAnnen, "4.1.6.6.1 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.0.beloep.1.utbetalingshyppighetAnnen")
        // 4.1.6.6.1 other Payment Frequency (entry 1-2-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].utbetalingshyppighetAnnen -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].PleaseFillInFollowingIfPaymentFrequencyOther.otherPaymentFrequency
        assertEquals("4.1.6.6.1 Test other payment frequency 1-2-1", award1Payment2Amount1?.utbetalingshyppighetAnnen, "4.1.6.6.1 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.1.beloep.0.utbetalingshyppighetAnnen")
        // 4.1.6.6.1 other Payment Frequency (entry 1-2-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].utbetalingshyppighetAnnen -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].PleaseFillInFollowingIfPaymentFrequencyOther.otherPaymentFrequency
        assertEquals("4.1.6.6.1 Test other payment frequency 1-2-2", award1Payment2Amount2?.utbetalingshyppighetAnnen, "4.1.6.6.1 pensjon.samletVedtak.tildeltepensjoner.0.ytelser.1.beloep.1.utbetalingshyppighetAnnen")
        // 4.1.6.6.1 other Payment Frequency (entry 2-1-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].utbetalingshyppighetAnnen -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].PleaseFillInFollowingIfPaymentFrequencyOther.otherPaymentFrequency
        assertEquals("4.1.6.6.1 Test other payment frequency 2-1-1", award2Payment1Amount1?.utbetalingshyppighetAnnen, "4.1.6.6.1 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.0.beloep.0.utbetalingshyppighetAnnen")
        // 4.1.6.6.1 other Payment Frequency (entry 2-1-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].utbetalingshyppighetAnnen -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].PleaseFillInFollowingIfPaymentFrequencyOther.otherPaymentFrequency
        assertEquals("4.1.6.6.1 Test other payment frequency 2-1-2", award2Payment1Amount2?.utbetalingshyppighetAnnen, "4.1.6.6.1 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.0.beloep.1.utbetalingshyppighetAnnen")
        // 4.1.6.6.1 other Payment Frequency (entry 2-2-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].utbetalingshyppighetAnnen -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].PleaseFillInFollowingIfPaymentFrequencyOther.otherPaymentFrequency
        assertEquals("4.1.6.6.1 Test other payment frequency 2-2-1", award2Payment2Amount1?.utbetalingshyppighetAnnen, "4.1.6.6.1 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.1.beloep.0.utbetalingshyppighetAnnen")
        // 4.1.6.6.1 other Payment Frequency (entry 2-2-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].ytelser[x].beloep[x].utbetalingshyppighetAnnen -> P7000.PensionAwarded.AwardedPensionDecision[x].DetailsPensionPaymentPeriods[x].PleaseFillInFollowingIfPaymentFrequencyOther.otherPaymentFrequency
        assertEquals("4.1.6.6.1 Test other payment frequency 2-2-2", award2Payment2Amount2?.utbetalingshyppighetAnnen, "4.1.6.6.1 pensjon.samletVedtak.tildeltepensjoner.1.ytelser.1.beloep.1.utbetalingshyppighetAnnen")
        // 4.1.7 pension Has Been Reduced In View Of (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].reduksjonsGrunn -> P7000.PensionAwarded.AwardedPensionDecision[x].pensionHasBeenReducedInViewOf.value[x]
        assertEquals("01", tildeltpensjon1?.reduksjonsGrunn, "4.1.7 pensjon.samletVedtak.tildeltepensjoner.0.reduksjonsGrunn")
        // 4.1.7 pension Has Been Reduced In View Of (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].reduksjonsGrunn -> P7000.PensionAwarded.AwardedPensionDecision[x].pensionHasBeenReducedInViewOf.value[x]
        assertEquals("02", award2?.reduksjonsGrunn, "4.1.7 pensjon.samletVedtak.tildeltepensjoner.1.reduksjonsGrunn")
        // 4.1.8.1 time Limits For Review (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].revurderingtidsfrist -> P7000.PensionAwarded.AwardedPensionDecision[x].InformationRightAReview.timeLimitsForReview
        assertEquals("4.1.8.1 Test time limits for review 1", tildeltpensjon1?.revurderingtidsfrist, "4.1.8.1 pensjon.samletVedtak.tildeltepensjoner.0.revurderingtidsfrist")
        // 4.1.8.1 time Limits For Review (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].revurderingtidsfrist -> P7000.PensionAwarded.AwardedPensionDecision[x].InformationRightAReview.timeLimitsForReview
        assertEquals("4.1.8.1 Test time limits for review 2", award2?.revurderingtidsfrist, "4.1.8.1 pensjon.samletVedtak.tildeltepensjoner.1.revurderingtidsfrist")

        val award1ReviewAddress1 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(0)?.adressatForRevurdering?.getOrNull(0)
        // 4.1.8.2.1 where Address Review (entry 1-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].adressatForRevurdering[x].adressatforrevurdering -> P7000.PensionAwarded.AwardedPensionDecision[x].InformationRightAReview.WhereAddressReview[x].whereAddressReview
        assertEquals("4.1.8.2.1 Test where address review 1-1", award1ReviewAddress1?.adressatforrevurdering, "4.1.8.2.1 pensjon.samletVedtak.tildeltepensjoner.0.adressatForRevurdering.0.adressatforrevurdering")

        val award1ReviewAddress2 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(0)?.adressatForRevurdering?.getOrNull(1)
        // 4.1.8.2.1 where Address Review (entry 1-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].adressatForRevurdering[x].adressatforrevurdering -> P7000.PensionAwarded.AwardedPensionDecision[x].InformationRightAReview.WhereAddressReview[x].whereAddressReview
        assertEquals("4.1.8.2.1 Test where address review 1-2", award1ReviewAddress2?.adressatforrevurdering, "4.1.8.2.1 pensjon.samletVedtak.tildeltepensjoner.0.adressatForRevurdering.1.adressatforrevurdering")

        val award2ReviewAddress1 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(1)?.adressatForRevurdering?.getOrNull(0)
        // 4.1.8.2.1 where Address Review (entry 2-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].adressatForRevurdering[x].adressatforrevurdering -> P7000.PensionAwarded.AwardedPensionDecision[x].InformationRightAReview.WhereAddressReview[x].whereAddressReview
        assertEquals("4.1.8.2.1 Test where address review 2-1", award2ReviewAddress1?.adressatforrevurdering, "4.1.8.2.1 pensjon.samletVedtak.tildeltepensjoner.1.adressatForRevurdering.0.adressatforrevurdering")

        val award2ReviewAddress2 = p7000.pensjon?.samletVedtak?.tildeltepensjoner?.getOrNull(1)?.adressatForRevurdering?.getOrNull(1)
        // 4.1.8.2.1 where Address Review (entry 2-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.tildeltepensjoner[x].adressatForRevurdering[x].adressatforrevurdering -> P7000.PensionAwarded.AwardedPensionDecision[x].InformationRightAReview.WhereAddressReview[x].whereAddressReview
        assertEquals("4.1.8.2.1 Test where address review 2-2", award2ReviewAddress2?.adressatforrevurdering, "4.1.8.2.1 pensjon.samletVedtak.tildeltepensjoner.1.adressatForRevurdering.1.adressatforrevurdering")
    }

    @Test
    fun rejectedPensions() {
        val p7000 = mapJsonToAny<P7000>(p7000Json())
        val rejections = p7000.pensjon?.samletVedtak?.avslag
        assertEquals(2, rejections?.size, "5.1 pensjon.samletVedtak.avslag size")

        val rejection1 = p7000.pensjon?.samletVedtak?.avslag?.getOrNull(0)
        // 5.1.1 type Pension (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].pensjonType -> P7000.PensionRejected.RejectedPensionDecision[x].typePension.value[x]
        assertEquals("01", rejection1?.pensjonType, "5.1.1 pensjon.samletVedtak.avslag.0.pensjonType")

        val rejection2 = p7000.pensjon?.samletVedtak?.avslag?.getOrNull(1)
        // 5.1.1 type Pension (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].pensjonType -> P7000.PensionRejected.RejectedPensionDecision[x].typePension.value[x]
        assertEquals("02", rejection2?.pensjonType, "5.1.1 pensjon.samletVedtak.avslag.1.pensjonType")

        val rejection1Pin = p7000.pensjon?.samletVedtak?.avslag?.getOrNull(0)?.pin
        // 5.1.2.1.1 country (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].pin.land -> P7000.PensionRejected.RejectedPensionDecision[x].Institution.Institution.country.value[x]
        assertEquals("NO", rejection1Pin?.land, "5.1.2.1.1 pensjon.samletVedtak.avslag.0.pin.land")

        val rejection2Pin = p7000.pensjon?.samletVedtak?.avslag?.getOrNull(1)?.pin
        // 5.1.2.1.1 country (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].pin.land -> P7000.PensionRejected.RejectedPensionDecision[x].Institution.Institution.country.value[x]
        assertEquals("SE", rejection2Pin?.land, "5.1.2.1.1 pensjon.samletVedtak.avslag.1.pin.land")
        // 5.1.2.1.2 personal Identification Number (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].pin.identifikator -> P7000.PensionRejected.RejectedPensionDecision[x].Institution.Institution.personalIdentificationNumber
        assertEquals("5.1.2.1.2 Test personal identification number 1", rejection1Pin?.identifikator, "5.1.2.1.2 pensjon.samletVedtak.avslag.0.pin.identifikator")
        // 5.1.2.1.2 personal Identification Number (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].pin.identifikator -> P7000.PensionRejected.RejectedPensionDecision[x].Institution.Institution.personalIdentificationNumber
        assertEquals("5.1.2.1.2 Test personal identification number 2", rejection2Pin?.identifikator, "5.1.2.1.2 pensjon.samletVedtak.avslag.1.pin.identifikator")
        // 5.1.2.1.3 sector (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].pin.sektor -> P7000.PensionRejected.RejectedPensionDecision[x].Institution.Institution.sector.value[x]
        assertEquals("pensjoner", rejection1Pin?.sektor, "5.1.2.1.3 pensjon.samletVedtak.avslag.0.pin.sektor")
        // 5.1.2.1.3 sector (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].pin.sektor -> P7000.PensionRejected.RejectedPensionDecision[x].Institution.Institution.sector.value[x]
        assertEquals("alle", rejection2Pin?.sektor, "5.1.2.1.3 pensjon.samletVedtak.avslag.1.pin.sektor")

        val rejection1PinInstitution = p7000.pensjon?.samletVedtak?.avslag?.getOrNull(0)?.pin?.institusjon
        // 5.1.2.1.4.1 institution ID (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].pin.institusjon.institusjonsid -> P7000.PensionRejected.RejectedPensionDecision[x].Institution.Institution.Institution.institutionID
        assertEquals("5.1.2.1.4.1 Test institution id 1", rejection1PinInstitution?.institusjonsid, "5.1.2.1.4.1 pensjon.samletVedtak.avslag.0.pin.institusjon.institusjonsid")

        val rejection2PinInstitution = p7000.pensjon?.samletVedtak?.avslag?.getOrNull(1)?.pin?.institusjon
        // 5.1.2.1.4.1 institution ID (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].pin.institusjon.institusjonsid -> P7000.PensionRejected.RejectedPensionDecision[x].Institution.Institution.Institution.institutionID
        assertEquals("5.1.2.1.4.1 Test institution id 2", rejection2PinInstitution?.institusjonsid, "5.1.2.1.4.1 pensjon.samletVedtak.avslag.1.pin.institusjon.institusjonsid")
        // 5.1.2.1.4.2 institution Name (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].pin.institusjon.institusjonsnavn -> P7000.PensionRejected.RejectedPensionDecision[x].Institution.Institution.Institution.institutionName
        assertEquals("5.1.2.1.4.2 Test institution name 1", rejection1PinInstitution?.institusjonsnavn, "5.1.2.1.4.2 pensjon.samletVedtak.avslag.0.pin.institusjon.institusjonsnavn")
        // 5.1.2.1.4.2 institution Name (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].pin.institusjon.institusjonsnavn -> P7000.PensionRejected.RejectedPensionDecision[x].Institution.Institution.Institution.institutionName
        assertEquals("5.1.2.1.4.2 Test institution name 2", rejection2PinInstitution?.institusjonsnavn, "5.1.2.1.4.2 pensjon.samletVedtak.avslag.1.pin.institusjon.institusjonsnavn")
        // 5.1.2.2 case Number (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].pin.institusjon.saksnummer -> P7000.PensionRejected.RejectedPensionDecision[x].Institution.caseNumber
        assertEquals("5.1.2.2 Test case number 1", rejection1PinInstitution?.saksnummer, "5.1.2.2 pensjon.samletVedtak.avslag.0.pin.institusjon.saksnummer")
        // 5.1.2.2 case Number (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].pin.institusjon.saksnummer -> P7000.PensionRejected.RejectedPensionDecision[x].Institution.caseNumber
        assertEquals("5.1.2.2 Test case number 2", rejection2PinInstitution?.saksnummer, "5.1.2.2 pensjon.samletVedtak.avslag.1.pin.institusjon.saksnummer")
        // 5.1.3 date When Decision Issued Stated Decision (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].dato -> P7000.PensionRejected.RejectedPensionDecision[x].dateWhenDecisionIssuedStatedDecision
        assertEquals("2020-05-10", rejection1?.dato, "5.1.3 pensjon.samletVedtak.avslag.0.dato")
        // 5.1.3 date When Decision Issued Stated Decision (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].dato -> P7000.PensionRejected.RejectedPensionDecision[x].dateWhenDecisionIssuedStatedDecision
        assertEquals("2021-05-11", rejection2?.dato, "5.1.3 pensjon.samletVedtak.avslag.1.dato")
        // 5.1.4 rejection Reasons (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].begrunnelse -> P7000.PensionRejected.RejectedPensionDecision[x].rejectionReasons.value[x]
        assertEquals("01", rejection1?.begrunnelse, "5.1.4 pensjon.samletVedtak.avslag.0.begrunnelse")
        // 5.1.4 rejection Reasons (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].begrunnelse -> P7000.PensionRejected.RejectedPensionDecision[x].rejectionReasons.value[x]
        assertEquals("06", rejection2?.begrunnelse, "5.1.4 pensjon.samletVedtak.avslag.1.begrunnelse")
        // 5.1.5.1 time Limits For Review (entry 1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].tidsfristForRevurdering -> P7000.PensionRejected.RejectedPensionDecision[x].InformationRightAReview.timeLimitsForReview
        assertEquals("5.1.5.1 Test time limits for review 1", rejection1?.tidsfristForRevurdering, "5.1.5.1 pensjon.samletVedtak.avslag.0.tidsfristForRevurdering")
        // 5.1.5.1 time Limits For Review (entry 2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].tidsfristForRevurdering -> P7000.PensionRejected.RejectedPensionDecision[x].InformationRightAReview.timeLimitsForReview
        assertEquals("5.1.5.1 Test time limits for review 2", rejection2?.tidsfristForRevurdering, "5.1.5.1 pensjon.samletVedtak.avslag.1.tidsfristForRevurdering")

        val rejection1ReviewAddress1 = p7000.pensjon?.samletVedtak?.avslag?.getOrNull(0)?.adressatforRevurderingAvslag?.getOrNull(0)
        // 5.1.5.2.1 where Address Review (entry 1-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].adressatforRevurderingAvslag[x].adressatforrevurdering -> P7000.PensionRejected.RejectedPensionDecision[x].InformationRightAReview.WhereAddressReview[x].whereAddressReview
        assertEquals("5.1.5.2.1 Test where address review 1-1", rejection1ReviewAddress1?.adressatforrevurdering, "5.1.5.2.1 pensjon.samletVedtak.avslag.0.adressatforRevurderingAvslag.0.adressatforrevurdering")

        val rejection1ReviewAddress2 = p7000.pensjon?.samletVedtak?.avslag?.getOrNull(0)?.adressatforRevurderingAvslag?.getOrNull(1)
        // 5.1.5.2.1 where Address Review (entry 1-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].adressatforRevurderingAvslag[x].adressatforrevurdering -> P7000.PensionRejected.RejectedPensionDecision[x].InformationRightAReview.WhereAddressReview[x].whereAddressReview
        assertEquals("5.1.5.2.1 Test where address review 1-2", rejection1ReviewAddress2?.adressatforrevurdering, "5.1.5.2.1 pensjon.samletVedtak.avslag.0.adressatforRevurderingAvslag.1.adressatforrevurdering")

        val rejection2ReviewAddress1 = p7000.pensjon?.samletVedtak?.avslag?.getOrNull(1)?.adressatforRevurderingAvslag?.getOrNull(0)
        // 5.1.5.2.1 where Address Review (entry 2-1)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].adressatforRevurderingAvslag[x].adressatforrevurdering -> P7000.PensionRejected.RejectedPensionDecision[x].InformationRightAReview.WhereAddressReview[x].whereAddressReview
        assertEquals("5.1.5.2.1 Test where address review 2-1", rejection2ReviewAddress1?.adressatforrevurdering, "5.1.5.2.1 pensjon.samletVedtak.avslag.1.adressatforRevurderingAvslag.0.adressatforrevurdering")

        val rejection2ReviewAddress2 = p7000.pensjon?.samletVedtak?.avslag?.getOrNull(1)?.adressatforRevurderingAvslag?.getOrNull(1)
        // 5.1.5.2.1 where Address Review (entry 2-2)
        // Mapping (ACL v4.5): $pensjon.samletVedtak.avslag[x].adressatforRevurderingAvslag[x].adressatforrevurdering -> P7000.PensionRejected.RejectedPensionDecision[x].InformationRightAReview.WhereAddressReview[x].whereAddressReview
        assertEquals("5.1.5.2.1 Test where address review 2-2", rejection2ReviewAddress2?.adressatforrevurdering, "5.1.5.2.1 pensjon.samletVedtak.avslag.1.adressatforRevurderingAvslag.1.adressatforrevurdering")
    }

    @Test
    fun summaryNoteMailingDate() {
        val p7000 = mapJsonToAny<P7000>(p7000Json())

        val summary = p7000.pensjon?.samletVedtak
        // 6.1 date
        // Mapping (ACL v4.5): $pensjon.samletVedtak.utsendtDato -> P7000.SummaryNoteHasBeenMailed.date
        assertEquals("2020-06-10", summary?.utsendtDato, "6.1 pensjon.samletVedtak.utsendtDato")
    }

    @Test
    fun supportedFieldsSurviveJsonRoundTrip() {
        val expected = p7000Json()
        val p7000 = mapJsonToAny<P7000>(expected)

        // 1-6 All populated supported fields, including collection sizes and order.
        JSONAssert.assertEquals(expected, p7000.toJsonSkipEmpty(), true)
    }
}
