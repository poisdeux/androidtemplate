package com.example.template.data.repositories

import com.example.template.data.datasource.network.services.ApiClientInterface
import com.example.template.data.utilities.NetworkConnectivity
import com.example.template.data.utilities.tryWithNetworkErrorHandling
import com.example.template.domain.enum.ErrorTypes
import com.example.template.domain.repository.ItemsRepositoryInterface
import com.example.template.domain.vo.ItemId
import com.example.template.domain.vo.Result
import javax.inject.Inject

class ItemsRepository @Inject internal constructor(
    private val apiClient: ApiClientInterface,
    private val networkConnectivity: NetworkConnectivity
) : ItemsRepositoryInterface {
    override suspend fun getAllItems(): Result<List<ItemId>, ErrorTypes> {
        return tryWithNetworkErrorHandling(networkConnectivity) {
            Result.Success(apiClient.exampleServiceInterface.allItems().map {
                ItemId(it.id)
            })
        }
    }
}