package com.alaishat.mohammad.learnmfa.data.api

import com.alaishat.mohammad.learnmfa.domain.Resource
import com.google.gson.Gson
import retrofit2.HttpException
import retrofit2.Response

val gson = Gson()

/**
 * Created by Mohammad Al-Aishat on Feb/11/2025.
 * Learn MFA Project.
 */
class SafeAPICaller(
    private val errorHandler: ErrorHandlerImpl,
) {
    suspend fun <Data, Domain> safeApiCall(
        apiCall: suspend () -> Response<Data>,
        dataToDomainMapper: (Data) -> Domain,
    ): Resource<Domain> {
        return try {
            val response = apiCall()
            if (response.isSuccessful) {
                Resource.Success(dataToDomainMapper(response.body()!!))
            } else {
                validateResponse(response)
            }
        } catch (e: Exception) {
            Resource.Error(errorHandler.exceptionToDomainErrorModel(e))
        }
    }

    private fun validateResponse(response: Response<*>): Resource.Error {
        // For now, return a generic error. Can be enhanced later with ApiErrorResponse parsing
        return Resource.Error(
            errorHandler.exceptionToDomainErrorModel(
                HttpException(response),
                alternativeDomainErrorModel = null
            )
        )
    }
}
