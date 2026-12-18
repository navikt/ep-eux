package no.nav.eessi.pensjon.eux.model.buc

open class Organisation(
    val address: Address? = null,
    val activeSince: String? = null,
    val acronym: String? = null,
    val countryCode: String? = null,
    val name: String? = null,
    val id: String? = null,
    val landkode: String? = null // ISO3, only present when fetched with domene=nav
)
