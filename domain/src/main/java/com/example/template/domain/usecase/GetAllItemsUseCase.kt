package com.example.template.domain.usecase

import com.example.template.domain.enum.ErrorTypes
import com.example.template.domain.repository.ItemsRepositoryInterface
import com.example.template.domain.vo.ItemId
import com.example.template.domain.vo.Result

class GetAllItemsUseCase(
    private val itemsRepository: ItemsRepositoryInterface
) {
    suspend operator fun invoke(): Result<List<ItemId>, ErrorTypes> {
        return itemsRepository.getAllItems()
    }
}