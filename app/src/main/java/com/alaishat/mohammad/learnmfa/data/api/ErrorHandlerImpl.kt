package com.alaishat.mohammad.learnmfa.data.api

import com.alaishat.mohammad.learnmfa.domain.DomainErrorModel
import com.alaishat.mohammad.learnmfa.domain.DomainErrorModel.Companion.NO_INTERNET_ERROR_CODE
import com.alaishat.mohammad.learnmfa.domain.DomainErrorModel.Companion.UNAUTHORIZED_ERROR_CODE
import com.alaishat.mohammad.learnmfa.domain.DomainErrorModel.Companion.UNKNOWN_ERROR_CODE
import com.alaishat.mohammad.learnmfa.R
import com.alaishat.mohammad.learnmfa.domain.ErrorHandler
import retrofit2.HttpException
import java.io.IOException

/**
 * Created by Mohammad Al-Aishat on Feb/11/2025.
 * Learn MFA Project.
 */
class ErrorHandlerImpl(): ErrorHandler {
    companion object {
        val UNKNOWN_ERROR = DomainErrorModel(
            message = "An unknown error occurred",
            code = UNKNOWN_ERROR_CODE,
            details = listOf("Something went wrong. Please try again later"),
            detailsIds = listOf(R.string.something_went_wrong_please_try_again_later)
        )
    }

    override fun exceptionToDomainErrorModel(
        exception: Throwable,
        alternativeDomainErrorModel: DomainErrorModel?,
    ): DomainErrorModel {
        return when (exception) {
            is IOException -> {
                DomainErrorModel(
                    message = "No internet connection",
                    messageId = R.string.no_internet_connection,
                    code = NO_INTERNET_ERROR_CODE,
                    detailsIds = listOf(R.string.check_your_internet_connection_and_try_again)
                )
            }

            is HttpException -> {
                if (exception.code() == UNAUTHORIZED_ERROR_CODE) {
                    DomainErrorModel(
                        message = "Unauthorized Access",
                        messageId = R.string.unauthorized_access,
                        code = UNAUTHORIZED_ERROR_CODE,
                        detailsIds = listOf(R.string.you_are_not_authorized_to_perform_this_action_please_login_again)
                    )
                } else {
                    alternativeDomainErrorModel ?: UNKNOWN_ERROR
                }
            }

            else -> {
                exception.printStackTrace()
                alternativeDomainErrorModel ?: UNKNOWN_ERROR
            }
        }
    }
}
