package net.iessochoa.sergiocontreras.rickandmortyapi.ui.screens

import androidx.compose.foundation.pager.PageInfo
import net.iessochoa.sergiocontreras.rickandmortyapi.network.AllInfo
import net.iessochoa.sergiocontreras.rickandmortyapi.network.CharacterResults
import net.iessochoa.sergiocontreras.rickandmortyapi.network.RickAndMortyResponse

data class CharacterScreenUiState (
    val characters: List<RickAndMortyResponse> = emptyList(),
    val pageUI: AllInfo = AllInfo(0,0,null,null),
    val currentState: RequestStatus = RequestStatus.Idle
)

sealed interface RequestStatus{
    object Loading: RequestStatus
    data class Success(val characters: List<CharacterResults>) : RequestStatus
    object ErrorState: RequestStatus
    object Idle: RequestStatus
}