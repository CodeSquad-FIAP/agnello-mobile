package com.example.myapplication.ui.produtos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.entity.Produto
import com.example.myapplication.data.repository.ProdutoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Estado da tela de listagem de produtos.
 *
 * Coleta o [Flow] do Room via [ProdutoRepository] e dispara o seed dos dados
 * de exemplo na primeira abertura (só quando o banco está vazio).
 */
class ProdutoViewModel(private val repository: ProdutoRepository) : ViewModel() {

    val produtos: StateFlow<List<Produto>> = repository.produtos
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        viewModelScope.launch { repository.seedIfEmpty() }
    }

    class Factory(private val repository: ProdutoRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(ProdutoViewModel::class.java)) {
                return ProdutoViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
