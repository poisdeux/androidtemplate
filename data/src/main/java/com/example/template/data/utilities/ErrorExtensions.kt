package com.example.template.data.utilities

import com.example.template.domain.enum.ErrorTypes
import com.example.template.domain.vo.Result
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import kotlin.coroutines.cancellation.CancellationException

internal suspend fun <S> tryWithNetworkErrorHandling(
    networkConnectivity: NetworkConnectivity,
    block: suspend () -> Result<S, ErrorTypes>
): Result<S, ErrorTypes> {

    return try {
        if (networkConnectivity.isAvailable) {
            block()
        } else {
            Result.Failure(ErrorTypes.NETWORK_DISABLED)
        }
    } catch (_: SocketTimeoutException) {
        Result.Failure(ErrorTypes.CHECK_NETWORK_CONNECTION)
    } catch (_: IOException) {
        Result.Failure(ErrorTypes.CHECK_NETWORK_CONNECTION)
    } catch (httpException: HttpException) {
        Result.Failure(ErrorTypes.BACKEND_ISSUE)
    } catch (_: CancellationException) {
        Result.Failure(ErrorTypes.UNKNOWN)
    } catch (exceptionToHandle: Exception) {
        Result.Failure(ErrorTypes.UNKNOWN)
    }
}