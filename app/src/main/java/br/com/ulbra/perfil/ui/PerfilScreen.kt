package br.com.ulbra.perfil.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.ulbra.perfil.ui.components.CardPerfilComponent

@Composable
fun PerfilScreen(modifier: Modifier, viewModel: PerfilViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text("Gerador de perfil", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = uiState.nome,
            onValueChange = viewModel::onNameChange,
            label = { Text("Nome") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = uiState.profissao,
            onValueChange = viewModel::onProfissaoChange,
            label = { Text("Profissao") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = viewModel::gerarPerfil,
            modifier = Modifier.fillMaxWidth(),
            enabled = !uiState.carregando
        ) {
            Text("Gerar Perfil")
        }

        when {
            uiState.carregando -> Box(Modifier.fillMaxWidth(), Alignment.Center) {
                CircularProgressIndicator()
            }
            uiState.perfilGerado ->
                CardPerfilComponent(uiState.nome, uiState.profissao, uiState.fotoUrl)

        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PerfilScreenPreview() {
    PerfilScreen(modifier = Modifier)
}