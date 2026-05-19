package com.example.examenparcial.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examenparcial.model.Character
import com.example.examenparcial.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class CharacterUiState {
    object Loading : CharacterUiState()
    data class Success(val characters: List<Character>) : CharacterUiState()
    data class Error(val message: String) : CharacterUiState()
}

class CharacterViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<CharacterUiState>(CharacterUiState.Loading)
    val uiState: StateFlow<CharacterUiState> = _uiState.asStateFlow()

    init {
        loadCharacters()
    }

    fun loadCharacters() {
        _uiState.value = CharacterUiState.Loading
        viewModelScope.launch {
            try {
                val characters = RetrofitInstance.api.getCharacters()
                _uiState.value = CharacterUiState.Success(characters)
            } catch (e: Exception) {
                _uiState.value = CharacterUiState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}
