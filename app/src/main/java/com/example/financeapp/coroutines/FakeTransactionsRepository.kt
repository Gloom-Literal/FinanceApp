package com.example.financeapp.coroutines

import com.example.financeapp.Transaction
import com.example.financeapp.TransactionType
import kotlinx.coroutines.delay
import java.io.IOException

private const val LOAD_DELAY_MS = 1_500L

private val DEMO_TRANSACTIONS = listOf(
    Transaction(amount = 250, type = TransactionType.EXPENSE, description = "Кофе"),
    Transaction(amount = 1200, type = TransactionType.INCOME, description = "Стипендия"),
    Transaction(amount = 450, type = TransactionType.EXPENSE, description = "Обед"),
)

internal class FakeTransactionsRepository {
    // Репозиторий помнит уже загруженные операции: каждая успешная загрузка добавляет новую запись.
    private val loaded = mutableListOf<Transaction>()

    suspend fun load(shouldFail: Boolean): List<Transaction> {
        delay(LOAD_DELAY_MS)
        if (shouldFail) throw IOException("Учебная ошибка загрузки")

        loaded += DEMO_TRANSACTIONS[loaded.size % DEMO_TRANSACTIONS.size]
        return loaded.toList()
    }
}
