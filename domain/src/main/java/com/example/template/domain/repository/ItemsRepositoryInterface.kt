package com.example.template.domain.repository

import com.example.template.domain.enum.ErrorTypes
import com.example.template.domain.vo.ItemId
import com.example.template.domain.vo.Result

interface ItemsRepositoryInterface {
    suspend fun getAllItems(): Result<List<ItemId>, ErrorTypes>
}