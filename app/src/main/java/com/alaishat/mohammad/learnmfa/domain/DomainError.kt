package com.alaishat.mohammad.learnmfa.domain

import android.content.Context
import androidx.annotation.StringRes

data class DomainErrorModel(
    private val message: String,
    val code: Int,
    val details: List<String> = emptyList(),
    val detailsIds: List<Int>? = null,
    @field:StringRes val messageId: Int? = null,
) {
    fun getTranslatedMessage(context: Context) : String {
        return messageId?.let {
            context.getString(it)
        } ?: message
    }
    companion object {
        const val UNKNOWN_ERROR_CODE = 500
        const val NO_INTERNET_ERROR_CODE = 503
        const val UNAUTHORIZED_ERROR_CODE = 401
    }
}
