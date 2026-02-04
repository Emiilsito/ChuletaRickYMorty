package net.iessochoa.sergiocontreras.rickandmortyapi.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import net.iessochoa.sergiocontreras.rickandmortyapi.data.RickAndMortyRepository

class CharacterScreenViewModel: ViewModel() {

    private val _uiState = MutableStateFlow(CharacterScreenUiState())

    val uiState: StateFlow<CharacterScreenUiState> = _uiState.asStateFlow()

    init {fetchCharacters(0)}

    fun fetchCharacters(page: Int){
        viewModelScope.launch {
            try {
                _uiState.update {
                    it.copy(
                        currentState = RequestStatus.Loading
                    )
                }

                val response = RickAndMortyRepository.getCharacterByPage(page)

                _uiState.update {
                    it.copy(
                        currentState = RequestStatus.Success(response.results),
                        pageUI = response.pageInfo
                    )
                }
            } catch (e: Exception){

                e.printStackTrace()
                _uiState.update {
                    it.copy(
                        currentState = RequestStatus.ErrorState
                    )
                }
            }
        }
    }
}