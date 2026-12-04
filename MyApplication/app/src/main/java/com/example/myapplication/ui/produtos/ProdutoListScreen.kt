package com.example.myapplication.ui.produtos

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.local.entity.Produto
import java.util.Locale

/**
 * Lista mínima de produtos lida do Room via [ProdutoViewModel].
 *
 * Só leitura: não há cadastro, edição ou exclusão nesta tela.
 * Enquanto o banco está vazio (antes do seed da primeira abertura terminar),
 * exibe a mensagem de lista vazia.
 */
@Composable
fun ProdutoListScreen(viewModel: ProdutoViewModel, modifier: Modifier = Modifier) {
    val produtos by viewModel.produtos.collectAsState()

    if (produtos.isEmpty()) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Nenhum produto cadastrado.")
        }
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp)
        ) {
            items(produtos, key = { it.id }) { produto ->
                ProdutoItem(produto, Modifier.padding(bottom = 8.dp))
            }
        }
    }
}

@Composable
private fun ProdutoItem(produto: Produto, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(produto.nome, style = MaterialTheme.typography.titleMedium)
            Text(
                "${produto.tipo} • Safra ${produto.safra}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                "${formatPreco(produto.preco)} • ${produto.quantidade} em estoque",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

private fun formatPreco(preco: Double): String =
    String.format(Locale("pt", "BR"), "R$ %.2f", preco)
