package br.com.ulbra.perfil.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PerfilUiState(
    val nome: String = "",
    val profissao: String = "",
    val carregando: Boolean = false,
    val perfilGerado: Boolean = false,
    val fotoUrl: String = ""
)

class PerfilViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PerfilUiState())
    val uiState: StateFlow<PerfilUiState> = _uiState.asStateFlow()

    fun onNameChange(valor: String) {
        _uiState.update { it.copy(nome = valor) }
    }

    fun onProfissaoChange(valor: String) {
        _uiState.update { it.copy(profissao = valor) }
    }

    fun gerarPerfil() {
        viewModelScope.launch {
            _uiState.update { it.copy(carregando = true, perfilGerado = false) }
            delay(2000)  // simula busca na API
            val fotoUrl = "https://i.pravatar.cc/150?u=${_uiState.value.nome}"
            _uiState.update {
                it.copy(carregando = false, perfilGerado = true, fotoUrl = fotoUrl)
            }
        }
    }
}