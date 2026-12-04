package com.example.myapplication.data.local

import com.example.myapplication.data.local.entity.Produto

/**
 * Dados de exemplo (fictícios) para popular o banco local na primeira abertura.
 *
 * Os nomes e preços são inventados, só para demonstração — não são produtos reais
 * da Vinheria Agnello.
 *
 * Atenção: este objeto ainda NÃO é usado por nenhuma tela. A MainActivity.kt hoje
 * é o template do Android Studio e não usa o Room. Para ligar o seed, falta:
 * Repository + ViewModel, uma tela de listagem ligada ao Room e a chamada de
 * seed na primeira abertura (ver "O que ainda falta" no README).
 */
object SeedData {
    val produtos: List<Produto> = listOf(
        Produto(nome = "Cabernet Sauvignon Reserva", tipo = "Tinto", safra = "2022", quantidade = 12, preco = 89.90),
        Produto(nome = "Merlot Suave", tipo = "Tinto", safra = "2021", quantidade = 8, preco = 59.90),
        Produto(nome = "Chardonnay", tipo = "Branco", safra = "2023", quantidade = 15, preco = 74.50),
        Produto(nome = "Espumante Brut", tipo = "Espumante", safra = "NV", quantidade = 20, preco = 99.00),
        Produto(nome = "Rosé da Casa", tipo = "Rosé", safra = "2023", quantidade = 10, preco = 64.90)
    )
}
