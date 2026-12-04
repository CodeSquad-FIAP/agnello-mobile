package com.example.myapplication.data.repository

import com.example.myapplication.data.local.SeedData
import com.example.myapplication.data.local.dao.ProdutoDao
import com.example.myapplication.data.local.entity.Produto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

/**
 * Intermedeia o acesso entre o [ProdutoDao] e a UI.
 *
 * Expõe a listagem reativa do Room e semeia os dados de exemplo
 * ([SeedData.produtos]) somente quando o banco está vazio, na primeira abertura.
 */
class ProdutoRepository(private val dao: ProdutoDao) {

    /** Lista reativa de produtos, atualizada automaticamente quando o banco muda. */
    val produtos: Flow<List<Produto>> = dao.getAllProdutos()

    /** Insere os 5 produtos de exemplo se a tabela estiver vazia. Não faz nada se já houver dados. */
    suspend fun seedIfEmpty() {
        if (dao.getAllProdutos().first().isEmpty()) {
            SeedData.produtos.forEach { dao.insert(it) }
        }
    }
}
