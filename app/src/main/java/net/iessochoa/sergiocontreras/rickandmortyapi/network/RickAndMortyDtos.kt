package net.iessochoa.sergiocontreras.rickandmortyapi.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RickAndMortyResponse(
    @SerialName("info") val pageInfo: AllInfo,
    val results: List<CharacterResults>
)

@Serializable
data class AllInfo(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
)

@Serializable
data class CharacterResults(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val origin: OriginAndLocationInfo,
    val location: OriginAndLocationInfo,
)

@Serializable
data class OriginAndLocationInfo(
    val name: String,
    val url: String
)